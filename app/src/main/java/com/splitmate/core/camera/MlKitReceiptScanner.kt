package com.splitmate.core.camera

import com.splitmate.domain.model.Money
import javax.inject.Inject

class MlKitReceiptScanner @Inject constructor() : ReceiptScanner {
    override fun analyzer(onValueDetected: (Money) -> Unit): ReceiptAnalyzer =
        ReceiptTextAnalyzer(onValueDetected)
}
