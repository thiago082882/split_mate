package com.splitmate.core.camera

import com.splitmate.domain.model.Money
import androidx.camera.core.ExperimentalGetImage
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.barcode.BarcodeScannerOptions
import com.google.mlkit.vision.barcode.common.Barcode
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import com.splitmate.domain.receipt.ReceiptValueParser
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicInteger

class ReceiptTextAnalyzer(
    private val onValueDetected: (Money) -> Unit
) : ReceiptAnalyzer {

    private val locked = AtomicBoolean(false)

    @Volatile
    private var closed = false
    private val frameCounter = AtomicInteger(0)

    private val barcodeScanner = BarcodeScanning.getClient(
        BarcodeScannerOptions.Builder()
            .setBarcodeFormats(Barcode.FORMAT_QR_CODE)
            .build()
    )

    private val textRecognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)

    @ExperimentalGetImage
    override fun analyze(imageProxy: ImageProxy) {
        val frame = frameCounter.incrementAndGet()
        val mediaImage = imageProxy.image
        if (closed || locked.get() || frame % FRAME_SAMPLE_RATE != 0 || mediaImage == null) {
            imageProxy.close()
            return
        }

        // O frame só é liberado quando o último detector que o usa terminar.
        try {
            val image = InputImage.fromMediaImage(mediaImage, imageProxy.imageInfo.rotationDegrees)
            barcodeScanner.process(image).addOnCompleteListener { task ->
                var handedToOcr = false
                try {
                    val found = task.isSuccessful && emitFirstValue(task.result)
                    if (!found && !closed && !locked.get()) {
                        runOcr(image, imageProxy)
                        handedToOcr = true
                    }
                } finally {
                    if (!handedToOcr) imageProxy.close()
                }
            }
        } catch (_: Exception) {
            imageProxy.close()
        }
    }

    private fun emitFirstValue(barcodes: List<Barcode>): Boolean =
        barcodes.any { barcode ->
            val value = barcode.rawValue?.trim()?.let(ReceiptValueParser::parseQrPayload)
            value != null && emit(value)
        }

    private fun runOcr(image: InputImage, imageProxy: ImageProxy) {
        textRecognizer.process(image).addOnCompleteListener { task ->
            try {
                if (task.isSuccessful && !closed) {
                    ReceiptValueParser.parseOcrText(task.result.text)?.let { emit(it) }
                }
            } finally {
                imageProxy.close()
            }
        }
    }

    override fun reset() {
        locked.set(false)
    }

    override fun close() {
        closed = true
        barcodeScanner.close()
        textRecognizer.close()
    }

    private fun emit(value: Money): Boolean {
        if (!locked.compareAndSet(false, true)) return false
        onValueDetected(value)
        return true
    }

    companion object {
        private const val FRAME_SAMPLE_RATE = 3
    }
}
