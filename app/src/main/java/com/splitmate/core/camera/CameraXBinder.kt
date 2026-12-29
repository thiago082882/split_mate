package com.splitmate.core.camera

import android.content.Context
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import java.util.concurrent.Executor

/**
 * Liga preview e análise ao ciclo de vida. Use uma instância por tela e chame [release] ao sair.
 * [bind] e [release] devem ser chamados na thread principal.
 */
class CameraXBinder {

    private var released = false
    private var release: (() -> Unit)? = null

    fun bind(
        context: Context,
        lifecycleOwner: LifecycleOwner,
        previewView: PreviewView,
        analyzer: ImageAnalysis.Analyzer,
        executor: Executor
    ) {
        val future = ProcessCameraProvider.getInstance(context)
        future.addListener({
            // A tela pode ter saído antes de o provider ficar pronto.
            if (released) return@addListener
            try {
                val provider = future.get()
                val preview = Preview.Builder().build()
                    .also { it.setSurfaceProvider(previewView.surfaceProvider) }
                val analysis = ImageAnalysis.Builder()
                    .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                    .build()
                    .also { it.setAnalyzer(executor, analyzer) }

                release = {
                    analysis.clearAnalyzer()
                    provider.unbind(preview, analysis)
                }
                provider.bindToLifecycle(
                    lifecycleOwner,
                    CameraSelector.DEFAULT_BACK_CAMERA,
                    preview,
                    analysis
                )
            } catch (_: Exception) {
                // Sem câmera disponível: o preview fica vazio e o valor manual continua funcionando.
            }
        }, ContextCompat.getMainExecutor(context))
    }

    fun release() {
        released = true
        release?.invoke()
        release = null
    }
}
