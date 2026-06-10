package br.com.apprh.presentation.screens.cracha

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import br.com.apprh.presentation.designsystem.theme.*

@Composable
fun CrachaScreen(
    onNavigateBack: () -> Unit,
    viewModel: CrachaViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Meu Crachá", color = RhWhite, style = MaterialTheme.typography.titleLarge) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Voltar", tint = RhWhite)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MultiBlue500)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(32.dp))

            BadgeCard(
                state = state,
                onFlip = viewModel::onFlipCard,
                modifier = Modifier
                    .width(260.dp)
                    .shadow(16.dp, ShapeCard)
            )

            Spacer(Modifier.height(12.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(Icons.Default.TouchApp, null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(14.dp))
                Text(
                    "Toque no crachá para ver o verso",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(Modifier.height(40.dp))

            // NFC Button
            Button(
                onClick = viewModel::onActivateNfc,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp)
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MultiBlue500),
                shape = ShapeCardSmall,
                enabled = state.nfcStatus == NfcStatus.IDLE
            ) {
                Icon(Icons.Default.Nfc, null, modifier = Modifier.size(22.dp))
                Spacer(Modifier.width(10.dp))
                Text(
                    "Ativar Crachá NFC",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(10.dp))
            Text(
                "Matrícula: ${state.matricula}",
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(Modifier.height(4.dp))
            Text(
                "Aproxime do leitor para registrar ponto ou liberar acesso",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 48.dp)
            )

            Spacer(Modifier.height(40.dp))
        }
    }

    // NFC Overlay
    if (state.nfcStatus != NfcStatus.IDLE) {
        NfcOverlay(
            nfcStatus = state.nfcStatus,
            employeeName = state.employeeName,
            matricula = state.matricula,
            onDismiss = viewModel::onDismissNfc
        )
    }
}

// ─── Flippable Badge Card ─────────────────────────────────────────────────────

@Composable
private fun BadgeCard(
    state: CrachaUiState,
    onFlip: () -> Unit,
    modifier: Modifier = Modifier
) {
    val rotation by animateFloatAsState(
        targetValue = if (state.isFlipped) 180f else 0f,
        animationSpec = tween(600, easing = FastOutSlowInEasing),
        label = "card_flip"
    )
    val showingFront = rotation <= 90f

    Box(
        modifier = modifier
            .aspectRatio(0.63f)
            .graphicsLayer {
                rotationY = rotation
                cameraDistance = 14 * density
            }
            .clip(ShapeCard)
            .clickable { onFlip() }
    ) {
        if (showingFront) {
            BadgeFront(state)
        } else {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer { rotationY = 180f }
            ) {
                BadgeBack(state)
            }
        }
    }
}

// ─── Badge Front ──────────────────────────────────────────────────────────────

@Composable
private fun BadgeFront(state: CrachaUiState) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    0f to MultiBlue800,
                    0.35f to MultiBlue600,
                    1f to MultiBlue500
                )
            )
    ) {
        // Decorative stripe — left side, like the physical badge
        Box(
            modifier = Modifier
                .width(14.dp)
                .fillMaxHeight()
                .background(
                    Brush.verticalGradient(
                        listOf(MultiPurple600, MultiPurple400, MultiBlue400)
                    )
                )
        )

        // Decorative circle bottom-right
        Box(
            modifier = Modifier
                .size(160.dp)
                .align(Alignment.BottomEnd)
                .offset(x = 50.dp, y = 50.dp)
                .background(
                    Brush.radialGradient(listOf(GlassLight, Color.Transparent)),
                    CircleShape
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 22.dp, end = 16.dp, top = 16.dp, bottom = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header: logo + app name
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .clip(androidx.compose.foundation.shape.RoundedCornerShape(6.dp))
                            .background(RhWhite),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("M", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = MultiBlue500)
                    }
                    Text(
                        "grupoMultilaser",
                        style = MaterialTheme.typography.labelMedium,
                        color = RhWhite,
                        fontWeight = FontWeight.Bold
                    )
                }
                Surface(shape = ShapeChip, color = GlassLight) {
                    Text(
                        "CRACHÁ",
                        style = MaterialTheme.typography.labelSmall,
                        color = RhWhite,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                    )
                }
            }

            Spacer(Modifier.height(20.dp))

            // Photo circle
            Box(
                modifier = Modifier
                    .size(88.dp)
                    .clip(CircleShape)
                    .background(RhWhite)
                    .border(3.dp, GlassBorder, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = state.employeeName.split(" ")
                        .mapNotNull { it.firstOrNull()?.toString() }
                        .take(2).joinToString(""),
                    fontSize = 30.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = MultiBlue600
                )
            }

            Spacer(Modifier.height(14.dp))

            // Name
            Text(
                text = state.employeeName.uppercase(),
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.ExtraBold,
                color = RhWhite,
                textAlign = TextAlign.Center,
                letterSpacing = 1.sp
            )

            Spacer(Modifier.height(4.dp))

            Text(
                text = state.position,
                style = MaterialTheme.typography.bodySmall,
                color = MultiBlue100,
                textAlign = TextAlign.Center
            )
            Text(
                text = state.department,
                style = MaterialTheme.typography.labelSmall,
                color = MultiBlue200,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.weight(1f))

            // Matricula badge
            HorizontalDivider(color = GlassBorder, modifier = Modifier.padding(bottom = 8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("MATRÍCULA", style = MaterialTheme.typography.labelSmall,
                        color = MultiBlue200, fontSize = 8.sp, letterSpacing = 1.sp)
                    Text(
                        state.matricula,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = RhWhite,
                        fontFamily = FontFamily.Monospace
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text("DESDE", style = MaterialTheme.typography.labelSmall,
                        color = MultiBlue200, fontSize = 8.sp, letterSpacing = 1.sp)
                    Text(
                        state.admissionYear,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MultiBlue100
                    )
                }
            }
        }
    }
}

// ─── Badge Back ───────────────────────────────────────────────────────────────

@Composable
private fun BadgeBack(state: CrachaUiState) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(RhWhite)
    ) {
        // Blue top stripe
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .background(Brush.horizontalGradient(listOf(MultiBlue700, MultiBlue500, MultiPurple500)))
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 18.dp, bottom = 16.dp, start = 16.dp, end = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Logo
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .clip(androidx.compose.foundation.shape.RoundedCornerShape(5.dp))
                        .background(MultiBlue500),
                    contentAlignment = Alignment.Center
                ) {
                    Text("M", fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = RhWhite)
                }
                Text("grupoMulti", style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold, color = RhGray800)
            }

            Spacer(Modifier.height(12.dp))

            Text(
                "Sempre conectada para\numa vida mais fácil",
                style = MaterialTheme.typography.bodySmall,
                color = RhGray600,
                textAlign = TextAlign.Center,
                lineHeight = 18.sp
            )

            Spacer(Modifier.weight(1f))

            // Barcode
            BarcodeCanvas(
                value = state.matricula,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .padding(horizontal = 8.dp)
            )

            Spacer(Modifier.height(6.dp))

            Text(
                state.matricula,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace,
                color = RhGray900,
                letterSpacing = 4.sp
            )

            Spacer(Modifier.height(12.dp))
            HorizontalDivider(color = RhGray200)
            Spacer(Modifier.height(8.dp))

            Text(
                "Este crachá é pessoal e intransferível.\nEm caso de perda, comunique ao RH.",
                style = MaterialTheme.typography.labelSmall,
                color = RhGray400,
                textAlign = TextAlign.Center,
                fontSize = 8.sp,
                lineHeight = 12.sp
            )
        }
    }
}

@Composable
private fun BarcodeCanvas(value: String, modifier: Modifier = Modifier) {
    val pattern = remember(value) {
        // Deterministic barcode-style pattern derived from value
        val seed = value.sumOf { it.code }
        val bars = mutableListOf<Float>()
        // Start guard
        bars.addAll(listOf(3f, 1f, 3f, 1f))
        // Encode each character as 4 alternating bars
        for ((idx, c) in value.withIndex()) {
            val n = c.code % 10
            bars.add(1f + (n + idx) % 3)
            bars.add(1f + (n + idx + 1) % 2)
            bars.add(2f + (n + idx + 2) % 2)
            bars.add(1f + (seed + idx) % 2)
        }
        // End guard
        bars.addAll(listOf(3f, 1f, 1f, 3f, 1f))
        bars
    }
    val totalUnits = remember(pattern) { pattern.sum() }

    Canvas(modifier = modifier) {
        var x = 0f
        pattern.forEachIndexed { i, units ->
            val barWidth = size.width * units / totalUnits
            if (i % 2 == 0) { // black bars
                drawRect(
                    color = Color.Black,
                    topLeft = Offset(x, 0f),
                    size = Size(barWidth - 0.8f, size.height)
                )
            }
            x += barWidth
        }
    }
}

// ─── NFC Overlay ──────────────────────────────────────────────────────────────

@Composable
private fun NfcOverlay(
    nfcStatus: NfcStatus,
    employeeName: String,
    matricula: String,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MultiBlue900.copy(alpha = 0.97f)),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                when (nfcStatus) {
                    NfcStatus.ACTIVE -> NfcActivePulse(matricula, employeeName)
                    NfcStatus.SUCCESS -> NfcSuccess(employeeName)
                    NfcStatus.IDLE -> Unit
                }
            }

            // Dismiss hint at bottom
            if (nfcStatus == NfcStatus.ACTIVE) {
                TextButton(
                    onClick = onDismiss,
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 48.dp)
                ) {
                    Text("Cancelar", color = MultiBlue200)
                }
            }
        }
    }
}

@Composable
private fun NfcActivePulse(matricula: String, employeeName: String) {
    val transition = rememberInfiniteTransition(label = "nfc_pulse")
    val scale1 by transition.animateFloat(0.4f, 1.8f,
        infiniteRepeatable(tween(1600, 0, EaseOutCubic), RepeatMode.Restart), "s1")
    val scale2 by transition.animateFloat(0.4f, 1.8f,
        infiniteRepeatable(tween(1600, 500, EaseOutCubic), RepeatMode.Restart), "s2")
    val scale3 by transition.animateFloat(0.4f, 1.8f,
        infiniteRepeatable(tween(1600, 1000, EaseOutCubic), RepeatMode.Restart), "s3")

    fun pulseAlpha(scale: Float) = ((1f - (scale - 0.4f) / 1.4f) * 0.4f).coerceIn(0f, 1f)

    Box(
        modifier = Modifier.size(200.dp),
        contentAlignment = Alignment.Center
    ) {
        // Pulsing rings
        listOf(scale1 to MultiBlue300, scale2 to MultiBlue400, scale3 to MultiBlue500)
            .forEach { (scale, color) ->
                Box(
                    modifier = Modifier
                        .size((100f * scale).dp)
                        .clip(CircleShape)
                        .background(color.copy(alpha = pulseAlpha(scale)))
                )
            }
        // Center circle with NFC icon
        Box(
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape)
                .background(MultiBlue500),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Nfc, null, tint = RhWhite, modifier = Modifier.size(44.dp))
        }
    }

    Text(
        "Aproxime do leitor",
        style = MaterialTheme.typography.titleMedium,
        color = RhWhite,
        fontWeight = FontWeight.Bold
    )
    Text(
        matricula,
        style = MaterialTheme.typography.displaySmall,
        color = MultiBlue200,
        fontFamily = FontFamily.Monospace,
        letterSpacing = 6.sp,
        fontWeight = FontWeight.Light
    )
    Text(
        employeeName,
        style = MaterialTheme.typography.bodyMedium,
        color = MultiBlue200
    )
}

@Composable
private fun NfcSuccess(employeeName: String) {
    // Success checkmark
    Box(
        modifier = Modifier
            .size(100.dp)
            .clip(CircleShape)
            .background(RhSuccess500),
        contentAlignment = Alignment.Center
    ) {
        Icon(Icons.Default.Check, null, tint = RhWhite, modifier = Modifier.size(60.dp))
    }

    Spacer(Modifier.height(8.dp))

    Text(
        "Acesso Liberado!",
        style = MaterialTheme.typography.headlineMedium,
        color = RhWhite,
        fontWeight = FontWeight.ExtraBold
    )
    Text(
        "Bem-vindo, ${employeeName.split(" ").first()}",
        style = MaterialTheme.typography.titleMedium,
        color = RhSuccess500
    )
}
