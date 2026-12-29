package com.splitmate.presentation.scanner

import androidx.compose.runtime.DisposableEffect
import com.splitmate.domain.model.Money
import com.splitmate.presentation.util.label
import android.Manifest
import androidx.camera.core.ImageAnalysis
import androidx.camera.view.PreviewView
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Payments
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import com.splitmate.R
import com.splitmate.core.camera.CameraXBinder
import com.splitmate.domain.model.ExpenseCategory
import com.splitmate.navigation.Screen
import com.splitmate.presentation.components.SplitMateButton
import com.splitmate.presentation.util.foreground
import com.splitmate.presentation.util.icon
import com.splitmate.presentation.util.toBRL
import com.splitmate.ui.theme.AppShape
import com.splitmate.ui.theme.BgElevated
import com.splitmate.ui.theme.CardBg
import com.splitmate.ui.theme.CardStroke
import com.splitmate.ui.theme.ComponentSize
import com.splitmate.ui.theme.IconSize
import com.splitmate.ui.theme.Primary
import com.splitmate.ui.theme.Spacing
import com.splitmate.ui.theme.TextHigh
import com.splitmate.ui.theme.TextMedium
import com.splitmate.ui.theme.TextStyles
import java.util.concurrent.Executors

@OptIn(ExperimentalPermissionsApi::class, ExperimentalLayoutApi::class)
@Composable
fun ScannerScreen(
    navController: NavController,
    viewModel: ScannerViewModel = hiltViewModel()
) {
    val state   by viewModel.state.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }
    val context  = LocalContext.current

    val errorInvalidValue = stringResource(R.string.error_invalid_value)
    val errorInvalidTotal = stringResource(R.string.error_invalid_total)
    val errorSaveFailed   = stringResource(R.string.error_save_failed)

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                ScannerContract.Effect.NavigateToHome ->
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Scanner.route) { inclusive = true }
                    }
                ScannerContract.Effect.NavigateBack ->
                    navController.popBackStack()
                is ScannerContract.Effect.ShowError ->
                    snackbar.showSnackbar(
                        when (effect.code) {
                            ScannerContract.ErrorCode.INVALID_VALUE -> errorInvalidValue
                            ScannerContract.ErrorCode.INVALID_TOTAL -> errorInvalidTotal
                            ScannerContract.ErrorCode.SAVE_FAILED   -> errorSaveFailed
                        }
                    )
            }
        }
    }

    val cameraPermission = rememberPermissionState(Manifest.permission.CAMERA)
    LaunchedEffect(Unit) {
        if (!cameraPermission.status.isGranted) cameraPermission.launchPermissionRequest()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            if (cameraPermission.status.isGranted) {
                CameraPreview(analyzer = viewModel.receiptAnalyzer)
            } else {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(
                        stringResource(R.string.scanner_camera_permission),
                        color     = Color.White,
                        textAlign = TextAlign.Center,
                        modifier  = Modifier
                            .clickable { cameraPermission.launchPermissionRequest() }
                            .padding(Spacing.xxl)
                    )
                }
            }
            if (state.isScanning) ScanOverlay()
        }

        Row(
            modifier          = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(Spacing.lg),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier         = Modifier
                    .size(ComponentSize.iconButtonSize)
                    .clip(AppShape.circle)
                    .background(Color.Black.copy(.5f))
                    .clickable { viewModel.onIntent(ScannerContract.Intent.OnBack) }
            ) {
                Icon(
                    Icons.Rounded.ArrowBack,
                    contentDescription = stringResource(R.string.cd_back),
                    tint               = Color.White,
                    modifier           = Modifier.size(IconSize.md)
                )
            }

            Spacer(Modifier.weight(1f))

            Box(
                modifier = Modifier
                    .clip(AppShape.chip)
                    .background(Color.Black.copy(.5f))
                    .clickable { viewModel.onIntent(ScannerContract.Intent.OnManualInputToggle) }
                    .padding(horizontal = Spacing.md, vertical = Spacing.sm)
                    .testTag("btn_manual_input")
            ) {
                Row(
                    verticalAlignment     = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
                ) {
                    Icon(Icons.Rounded.Edit, null, tint = Color.White, modifier = Modifier.size(IconSize.xs))
                    Text(stringResource(R.string.scanner_manual_input), color = Color.White, style = TextStyles.labelMd)
                }
            }
        }

        if (state.isManualInputMode) {
            ManualInputOverlay(
                text      = state.manualValueText,
                onChange  = { viewModel.onIntent(ScannerContract.Intent.OnManualValueChanged(it)) },
                onConfirm = { viewModel.onIntent(ScannerContract.Intent.OnManualValueConfirmed) },
                onDismiss = { viewModel.onIntent(ScannerContract.Intent.OnManualInputToggle) }
            )
        }

        AnimatedVisibility(
            visible  = state.isSheetVisible && !state.isManualInputMode,
            enter    = slideInVertically(initialOffsetY = { it }),
            exit     = slideOutVertically(targetOffsetY = { it }),
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            SplitSheet(state = state, onIntent = viewModel::onIntent)
        }

        SnackbarHost(
            hostState = snackbar,
            modifier  = Modifier
                .align(Alignment.TopCenter)
                .statusBarsPadding()
                .padding(top = 72.dp)
        )
    }
}

@Composable
private fun CameraPreview(analyzer: ImageAnalysis.Analyzer) {
    val lifecycleOwner = LocalLifecycleOwner.current
    val executor        = remember { Executors.newSingleThreadExecutor() }
    val cameraBinder     = remember { CameraXBinder() }

    DisposableEffect(Unit) {
        onDispose {
            cameraBinder.release()
            executor.shutdown()
        }
    }

    AndroidView(
        factory = { ctx ->
            val view = PreviewView(ctx).apply {
                implementationMode = PreviewView.ImplementationMode.COMPATIBLE
                scaleType          = PreviewView.ScaleType.FILL_CENTER
            }
            cameraBinder.bind(
                context        = ctx,
                lifecycleOwner = lifecycleOwner,
                previewView    = view,
                analyzer       = analyzer,
                executor       = executor
            )
            view
        },
        modifier = Modifier.fillMaxSize()
    )
}

@Composable
private fun ScanOverlay() {
    val transition = rememberInfiniteTransition(label = "scan")
    val lineY by transition.animateFloat(
        initialValue  = 0f,
        targetValue   = 1f,
        animationSpec = infiniteRepeatable(
            animation  = tween(1800, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "lineY"
    )

    val frameW = 240.dp
    val frameH = 155.dp

    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier            = Modifier.offset(y = (-20).dp)
        ) {
            Box(
                modifier = Modifier
                    .size(frameW, frameH)
                    .drawBehind {
                        val cLen   = 28.dp.toPx()
                        val stroke = 3.dp.toPx()
                        val paint  = android.graphics.Paint().apply {
                            color       = android.graphics.Color.parseColor("#14B8A6")
                            strokeWidth = stroke
                            style       = android.graphics.Paint.Style.STROKE
                            strokeCap   = android.graphics.Paint.Cap.ROUND
                        }
                        drawContext.canvas.nativeCanvas.run {
                            drawLine(0f, cLen, 0f, 0f, paint)
                            drawLine(0f, 0f, cLen, 0f, paint)
                            drawLine(size.width - cLen, 0f, size.width, 0f, paint)
                            drawLine(size.width, 0f, size.width, cLen, paint)
                            drawLine(0f, size.height - cLen, 0f, size.height, paint)
                            drawLine(0f, size.height, cLen, size.height, paint)
                            drawLine(size.width - cLen, size.height, size.width, size.height, paint)
                            drawLine(size.width, size.height - cLen, size.width, size.height, paint)
                        }
                    }
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(2.dp)
                        .offset(y = frameH * lineY)
                        .background(
                            Brush.horizontalGradient(listOf(Color.Transparent, Primary, Color.Transparent))
                        )
                )
            }
            Spacer(Modifier.height(Spacing.lg))
            Text(
                stringResource(R.string.scanner_scanning),
                color = Color.White.copy(.85f),
                style = TextStyles.overline
            )
        }
    }
}

@Composable
private fun ManualInputOverlay(
    text:      String,
    onChange:  (String) -> Unit,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    Box(
        modifier         = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(.75f))
            .clickable(onClick = onDismiss),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(.92f)
                .clip(AppShape.sheet)
                .border(1.dp, Primary.copy(.18f), AppShape.sheet)
                .background(CardBg)
                .clickable {}
                .padding(Spacing.xxl),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(Spacing.lg)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Rounded.Payments, null, tint = Primary, modifier = Modifier.size(34.dp))
                Spacer(Modifier.height(Spacing.sm + Spacing.xxs))
                Text(
                    stringResource(R.string.scanner_manual_title),
                    style = TextStyles.headingSm,
                    color = TextHigh
                )
            }

            OutlinedTextField(
                value         = text,
                onValueChange = { input ->
                    val filtered = input
                        .replace(",", ".")
                        .filter { it.isDigit() || it == '.' }
                        .let { value ->
                            val firstDot = value.indexOf('.')
                            if (firstDot >= 0) {
                                val before = value.take(firstDot + 1)
                                val after  = value.substring(firstDot + 1).replace(".", "").take(2)
                                before + after
                            } else value
                        }
                    onChange(filtered)
                },
                modifier      = Modifier.fillMaxWidth(),
                placeholder   = { Text(stringResource(R.string.scanner_value_placeholder), color = TextMedium) },
                prefix        = { Text(stringResource(R.string.scanner_value_prefix), color = TextMedium) },
                singleLine    = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                shape  = AppShape.input,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor      = Primary,
                    unfocusedBorderColor    = CardStroke,
                    focusedContainerColor   = BgElevated,
                    unfocusedContainerColor = BgElevated,
                    focusedTextColor        = TextHigh,
                    unfocusedTextColor      = TextHigh,
                    cursorColor             = Primary
                )
            )

            SplitMateButton(
                text        = stringResource(R.string.scanner_use_value),
                onClick     = onConfirm,
                leadingIcon = Icons.Rounded.Check,
                enabled     = Money.parse(text.replace(',', '.'))?.let { it > Money.ZERO } == true
            )

            TextButton(
                onClick  = onDismiss,
                modifier = Modifier.testTag("btn_manual_cancel")
            ) {
                Text(stringResource(R.string.scanner_cancel), style = TextStyles.bodyMd, color = TextMedium)
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SplitSheet(
    state:    ScannerContract.State,
    onIntent: (ScannerContract.Intent) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .clip(AppShape.sheet)
            .background(Brush.verticalGradient(listOf(BgElevated, CardBg)))
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = Spacing.xl, vertical = Spacing.lg),
        verticalArrangement = Arrangement.spacedBy(Spacing.lg)
    ) {
        Box(
            modifier = Modifier
                .width(36.dp)
                .height(4.dp)
                .clip(AppShape.circle)
                .background(CardStroke)
                .align(Alignment.CenterHorizontally)
        )

        Column(
            modifier            = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(stringResource(R.string.scanner_detected_label), style = TextStyles.overline)
            Spacer(Modifier.height(Spacing.xxs))
            Text(
                state.detectedValue?.toBRL() ?: stringResource(R.string.scanner_zero_value),
                style = TextStyles.amountMedium,
                color = TextHigh
            )
        }

        OutlinedTextField(
            value         = state.expenseName,
            onValueChange = { onIntent(ScannerContract.Intent.OnExpenseNameChanged(it)) },
            modifier      = Modifier.fillMaxWidth(),
            placeholder   = { Text(stringResource(R.string.scanner_name_placeholder), color = TextMedium) },
            singleLine    = true,
            shape         = AppShape.input,
            colors        = OutlinedTextFieldDefaults.colors(
                focusedBorderColor      = Primary,
                unfocusedBorderColor    = CardStroke,
                focusedContainerColor   = BgElevated,
                unfocusedContainerColor = BgElevated,
                focusedTextColor        = TextHigh,
                unfocusedTextColor      = TextHigh,
                cursorColor             = Primary
            )
        )

        Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
            Text(stringResource(R.string.scanner_category_label), style = TextStyles.overline)
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(Spacing.sm),
                verticalArrangement   = Arrangement.spacedBy(Spacing.sm),
                modifier              = Modifier.fillMaxWidth()
            ) {
                ExpenseCategory.entries.forEach { cat ->
                    val selected = state.category == cat
                    Row(
                        modifier = Modifier
                            .clip(AppShape.chip)
                            .background(if (selected) Primary else BgElevated)
                            .clickable { onIntent(ScannerContract.Intent.OnCategorySelected(cat)) }
                            .padding(horizontal = Spacing.md, vertical = Spacing.sm),
                        verticalAlignment     = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
                    ) {
                        Icon(
                            cat.icon,
                            contentDescription = cat.label,
                            tint     = if (selected) Color.White else cat.foreground,
                            modifier = Modifier.size(IconSize.xs)
                        )
                        Text(
                            cat.label,
                            style = TextStyles.labelMd,
                            color = if (selected) Color.White else TextHigh
                        )
                    }
                }
            }
        }

        Column(
            verticalArrangement = Arrangement.spacedBy(Spacing.sm),
            modifier = Modifier.testTag("section_people")
        ) {
            Text(stringResource(R.string.scanner_people_label), style = TextStyles.overline)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(AppShape.card)
                    .background(BgElevated)
                    .padding(horizontal = Spacing.md, vertical = Spacing.sm),
                verticalAlignment     = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                CounterButton(Icons.Rounded.Remove) { onIntent(ScannerContract.Intent.OnDecreasePeople) }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("${state.people}", style = TextStyles.amountMedium, color = TextHigh, fontWeight = FontWeight.Bold)
                    Text(stringResource(R.string.scanner_people_unit), style = TextStyles.overline)
                }
                CounterButton(Icons.Rounded.Add) { onIntent(ScannerContract.Intent.OnIncreasePeople) }
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(Spacing.md)) {
            PercentPicker(
                label    = stringResource(R.string.scanner_discount_label),
                value    = state.discount,
                options  = listOf(0, 5, 10, 15, 20, 25, 30),
                onSelect = { onIntent(ScannerContract.Intent.OnDiscountChanged(it)) },
                modifier = Modifier.weight(1f)
            )
            PercentPicker(
                label    = stringResource(R.string.scanner_tax_label),
                value    = state.tax,
                options  = listOf(0, 5, 10, 12, 15, 20),
                onSelect = { onIntent(ScannerContract.Intent.OnTaxChanged(it)) },
                modifier = Modifier.weight(1f)
            )
        }

        SplitMateButton(
            text        = stringResource(R.string.scanner_split_button, state.calculatedPerPerson.toBRL()),
            onClick     = { onIntent(ScannerContract.Intent.OnSplitConfirmed) },
            leadingIcon = Icons.Rounded.Check,
            isLoading   = state.isSaving
        )

        TextButton(
            onClick  = { onIntent(ScannerContract.Intent.OnDismissSheet) },
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .testTag("btn_split_cancel")
        ) {
            Text(stringResource(R.string.scanner_cancel), style = TextStyles.bodyMd, color = TextMedium)
        }
    }
}

@Composable
private fun CounterButton(icon: ImageVector, onClick: () -> Unit) {
    Box(
        contentAlignment = Alignment.Center,
        modifier         = Modifier
            .size(ComponentSize.counterButtonSize)
            .clip(AppShape.icon)
            .background(CardBg)
            .border(1.dp, CardStroke, AppShape.icon)
            .clickable(onClick = onClick)
    ) {
        Icon(icon, null, tint = Primary, modifier = Modifier.size(IconSize.sm))
    }
}

@Composable
private fun PercentPicker(
    label:    String,
    value:    Int,
    options:  List<Int>,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(Spacing.xs)) {
        Text(label, style = TextStyles.overline)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(AppShape.input)
                .background(BgElevated)
                .clickable { expanded = true }
                .padding(horizontal = Spacing.md, vertical = Spacing.md)
        ) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                Text("$value%", style = TextStyles.labelLg, color = TextHigh)
                Text("▾", style = TextStyles.bodySm, color = TextMedium)
            }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                options.forEach { opt ->
                    DropdownMenuItem(
                        text    = { Text("$opt%") },
                        onClick = { onSelect(opt); expanded = false }
                    )
                }
            }
        }
    }
}
