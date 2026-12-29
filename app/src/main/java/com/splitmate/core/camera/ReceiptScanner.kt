package com.splitmate.core.camera

import androidx.camera.core.ImageAnalysis
import com.splitmate.domain.model.Money
import java.io.Closeable

/** Analisador de frames que para após detectar um valor. */
interface ReceiptAnalyzer : ImageAnalysis.Analyzer, Closeable {
    /** Volta a procurar um valor, por exemplo quando o usuário descarta o resultado. */
    fun reset()
}

/**
 * Contrato para obter um analisador capaz de detectar o valor de um recibo (QR code ou OCR).
 * Quem pede o analisador é responsável por chamar [ReceiptAnalyzer.close].
 */
interface ReceiptScanner {
    fun analyzer(onValueDetected: (Money) -> Unit): ReceiptAnalyzer
}
