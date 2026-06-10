package br.com.apprh.presentation.screens.fretado

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import br.com.apprh.domain.model.*
import br.com.apprh.presentation.designsystem.theme.*
import java.time.format.DateTimeFormatter

private val timeFmt = DateTimeFormatter.ofPattern("HH:mm")

@Composable
fun FretadoScreen(
    onNavigateBack: () -> Unit,
    viewModel: FretadoViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Meu Fretado", style = MaterialTheme.typography.titleLarge, color = RhWhite)
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar", tint = RhWhite)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MultiBlue500)
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { RouteHeaderCard(state.route) }
            item { StatusBannerCard(state, viewModel::onCheckIn) }
            item { RouteTimelineCard(state) }
            item { ShiftCard(state.route) }
            item { TripHistoryCard() }
            item { Spacer(Modifier.height(8.dp)) }
        }
    }
}

// ─── Route Header ─────────────────────────────────────────────────────────────

@Composable
private fun RouteHeaderCard(route: ShuttleRoute) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = ShapeCard,
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.linearGradient(listOf(MultiBlue700, MultiBlue500, MultiBlue400)))
                .padding(16.dp)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            route.lineName,
                            style = MaterialTheme.typography.headlineSmall,
                            color = RhWhite,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            "${route.vehicleType}  •  ${route.vehiclePlate}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MultiBlue100
                        )
                    }
                    Surface(shape = ShapeChip, color = GlassLight) {
                        Text(
                            route.lineCode,
                            style = MaterialTheme.typography.labelLarge,
                            color = RhWhite,
                            fontWeight = FontWeight.ExtraBold,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }

                Spacer(Modifier.height(16.dp))
                HorizontalDivider(color = GlassBorder)
                Spacer(Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    RouteMetric(Icons.Default.Person, "Motorista",
                        route.driverName.split(" ").take(2).joinToString(" "))
                    RouteMetric(Icons.Default.AirlineSeatReclineNormal, "Ocupação",
                        "${route.occupancy}/${route.capacity}")
                    RouteMetric(Icons.Default.Schedule, "1ª Coleta",
                        route.stops.first().scheduledTime.format(timeFmt))
                    RouteMetric(Icons.Default.Flag, "Chegada",
                        route.stops.last().scheduledTime.format(timeFmt))
                }
            }
        }
    }
}

@Composable
private fun RouteMetric(icon: ImageVector, label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(icon, null, tint = MultiBlue200, modifier = Modifier.size(16.dp))
        Spacer(Modifier.height(2.dp))
        Text(label, style = MaterialTheme.typography.labelSmall, color = MultiBlue200)
        Text(value, style = MaterialTheme.typography.bodySmall, color = RhWhite, fontWeight = FontWeight.SemiBold)
    }
}

// ─── Status Banner ────────────────────────────────────────────────────────────

private data class StatusStyle(
    val bgColor: Color, val accentColor: Color, val icon: ImageVector,
    val title: String, val subtitle: String
)

@Composable
private fun StatusBannerCard(state: FretadoUiState, onCheckIn: () -> Unit) {
    val userStop = state.route.stops.firstOrNull { it.isUserStop }
    val destination = state.route.stops.lastOrNull()

    val style = when (state.status) {
        ShuttleStatus.IN_TRANSIT_TO_USER -> StatusStyle(
            bgColor = RhWarning100,
            accentColor = RhWarning500,
            icon = Icons.Default.DirectionsCar,
            title = "Táxi a caminho",
            subtitle = "Chegando na ${userStop?.neighborhood ?: "sua parada"} em ~${state.etaMinutes} min"
        )
        ShuttleStatus.AT_USER_STOP -> StatusStyle(
            bgColor = MultiBlue50,
            accentColor = MultiBlue500,
            icon = Icons.Default.LocationOn,
            title = "Táxi na sua parada!",
            subtitle = "${userStop?.referencePoint ?: ""} — ${userStop?.neighborhood ?: ""}"
        )
        ShuttleStatus.CHECKED_IN -> StatusStyle(
            bgColor = RhSuccess100,
            accentColor = RhSuccess500,
            icon = Icons.Default.CheckCircle,
            title = "Embarcado · Em rota",
            subtitle = "Chegada: ${destination?.scheduledTime?.format(timeFmt)} — ${destination?.referencePoint ?: ""}"
        )
        ShuttleStatus.COMPLETED -> StatusStyle(
            bgColor = RhSuccess100,
            accentColor = RhSuccess500,
            icon = Icons.Default.CheckCircle,
            title = "Viagem concluída",
            subtitle = "Chegou em ${destination?.referencePoint ?: "destino"}"
        )
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = ShapeCard,
        colors = CardDefaults.cardColors(containerColor = style.bgColor),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier.size(48.dp).clip(CircleShape)
                        .background(style.accentColor.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(style.icon, null, tint = style.accentColor, modifier = Modifier.size(26.dp))
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(style.title, style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold, color = RhGray900)
                    Text(style.subtitle, style = MaterialTheme.typography.bodySmall, color = RhGray600)
                }
            }

            if (state.status == ShuttleStatus.AT_USER_STOP) {
                Spacer(Modifier.height(12.dp))
                Button(
                    onClick = onCheckIn,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = MultiBlue500),
                    shape = ShapeCardSmall
                ) {
                    Icon(Icons.Default.CheckCircle, null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Confirmar Embarque", fontWeight = FontWeight.Bold)
                }
            }

            if (state.isCheckedIn) {
                Spacer(Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(Icons.Default.CheckCircle, null, tint = RhSuccess500, modifier = Modifier.size(14.dp))
                    Text(
                        "Check-in registrado às ${userStop?.scheduledTime?.format(timeFmt)}",
                        style = MaterialTheme.typography.labelSmall,
                        color = RhSuccess500
                    )
                }
            }
        }
    }
}

// ─── Route Timeline ───────────────────────────────────────────────────────────

private enum class StopDotState { COMPLETED, VEHICLE_HERE, NEXT, UPCOMING }

@Composable
private fun RouteTimelineCard(state: FretadoUiState) {
    val userStopIdx = state.route.stops.indexOfFirst { it.isUserStop }.coerceAtLeast(0)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = ShapeCard,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header matching PDF table format
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Itinerário", style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold)
                Surface(shape = ShapeChip, color = MaterialTheme.colorScheme.surfaceVariant) {
                    Text(
                        state.route.shift,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(Modifier.height(4.dp))

            // Column headers (like the PDF table)
            Row(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                Text("BAIRRO", style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.width(80.dp))
                Text("PONTO / REFERÊNCIA", style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f))
                Text("HORÁRIO", style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Spacer(Modifier.height(12.dp))

            state.route.stops.forEachIndexed { index, stop ->
                StopRow(
                    stop = stop,
                    index = index,
                    totalStops = state.route.stops.size,
                    userStopIdx = userStopIdx,
                    status = state.status,
                    etaMinutes = state.etaMinutes
                )
            }
        }
    }
}

@Composable
private fun StopRow(
    stop: ShuttleStop,
    index: Int,
    totalStops: Int,
    userStopIdx: Int,
    status: ShuttleStatus,
    etaMinutes: Int
) {
    val dotState = when {
        index < userStopIdx -> StopDotState.COMPLETED
        index == userStopIdx -> when (status) {
            ShuttleStatus.IN_TRANSIT_TO_USER -> StopDotState.NEXT
            ShuttleStatus.AT_USER_STOP -> StopDotState.VEHICLE_HERE
            else -> StopDotState.COMPLETED
        }
        index == userStopIdx + 1 && status == ShuttleStatus.CHECKED_IN -> StopDotState.NEXT
        else -> StopDotState.UPCOMING
    }

    val lineAbove: Color = when {
        index == 0 -> Color.Transparent
        index <= userStopIdx -> when (status) {
            ShuttleStatus.IN_TRANSIT_TO_USER -> MultiBlue300
            else -> RhSuccess500
        }
        index == userStopIdx + 1 && status == ShuttleStatus.CHECKED_IN -> MultiBlue300
        else -> RhGray200
    }

    val lineBelow: Color = when {
        index >= totalStops - 1 -> Color.Transparent
        index < userStopIdx -> when (status) {
            ShuttleStatus.IN_TRANSIT_TO_USER -> MultiBlue300
            else -> RhSuccess500
        }
        index == userStopIdx && status == ShuttleStatus.CHECKED_IN -> MultiBlue300
        else -> RhGray200
    }

    val rowBg = when {
        stop.isUserStop -> MultiBlue50.copy(alpha = 0.5f)
        stop.isDestination -> RhSuccess100.copy(alpha = 0.4f)
        else -> Color.Transparent
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(ShapeCardSmall)
            .background(rowBg)
    ) {
        // Timeline dots + lines
        Column(
            modifier = Modifier.width(20.dp).padding(top = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(Modifier.width(2.dp).height(if (index == 0) 0.dp else 12.dp).background(lineAbove))

            when (dotState) {
                StopDotState.COMPLETED -> Box(
                    modifier = Modifier.size(14.dp).clip(CircleShape).background(RhSuccess500),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Check, null, tint = RhWhite, modifier = Modifier.size(9.dp))
                }
                StopDotState.VEHICLE_HERE -> VehiclePulseDot()
                StopDotState.NEXT -> Box(
                    modifier = Modifier.size(14.dp).clip(CircleShape).background(MultiBlue100),
                    contentAlignment = Alignment.Center
                ) {
                    Box(Modifier.size(7.dp).clip(CircleShape).background(MultiBlue500))
                }
                StopDotState.UPCOMING -> Box(
                    Modifier.size(10.dp).clip(CircleShape).background(RhGray200)
                )
            }

            Box(Modifier.width(2.dp).height(if (index >= totalStops - 1) 0.dp else 28.dp).background(lineBelow))
        }

        // Stop content in PDF table style
        Row(
            modifier = Modifier.weight(1f).padding(start = 10.dp, bottom = 8.dp, top = 2.dp),
            verticalAlignment = Alignment.Top
        ) {
            // Bairro column
            Column(modifier = Modifier.width(80.dp)) {
                val bairroText = if (stop.isDestination) stop.neighborhood.uppercase() else stop.neighborhood
                Text(
                    bairroText,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = if (stop.isDestination || stop.isUserStop) FontWeight.Bold else FontWeight.Normal,
                    color = when {
                        stop.isDestination -> RhSuccess500
                        dotState == StopDotState.VEHICLE_HERE -> MultiBlue500
                        dotState == StopDotState.COMPLETED -> RhGray600
                        dotState == StopDotState.UPCOMING -> MaterialTheme.colorScheme.onSurfaceVariant
                        else -> MaterialTheme.colorScheme.onSurface
                    },
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (stop.isUserStop) {
                    Surface(shape = ShapeChip, color = MultiBlue500, modifier = Modifier.padding(top = 2.dp)) {
                        Text("Você", style = MaterialTheme.typography.labelSmall, color = RhWhite,
                            modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp))
                    }
                }
            }

            // Ponto/Referência column
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    stop.referencePoint,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = if (stop.isUserStop || stop.isDestination) FontWeight.Medium else FontWeight.Normal,
                    color = when (dotState) {
                        StopDotState.UPCOMING -> MaterialTheme.colorScheme.onSurfaceVariant
                        StopDotState.COMPLETED -> RhGray600
                        StopDotState.VEHICLE_HERE -> MultiBlue500
                        StopDotState.NEXT -> MaterialTheme.colorScheme.onSurface
                    }
                )
                if (dotState == StopDotState.VEHICLE_HERE) {
                    Text("Táxi aguardando…", style = MaterialTheme.typography.labelSmall,
                        color = MultiBlue500, fontWeight = FontWeight.Medium)
                }
                if (dotState == StopDotState.NEXT && stop.isUserStop && etaMinutes > 0) {
                    Text("Em ~$etaMinutes min", style = MaterialTheme.typography.labelSmall,
                        color = RhWarning500, fontWeight = FontWeight.Medium)
                }
            }

            // Horário column
            Text(
                stop.scheduledTime.format(timeFmt),
                style = MaterialTheme.typography.bodySmall,
                fontWeight = if (stop.isUserStop || stop.isDestination) FontWeight.Bold else FontWeight.Normal,
                color = when (dotState) {
                    StopDotState.COMPLETED -> RhSuccess500
                    StopDotState.VEHICLE_HERE -> MultiBlue500
                    StopDotState.NEXT -> MaterialTheme.colorScheme.onSurface
                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                }
            )
        }
    }
}

@Composable
private fun VehiclePulseDot() {
    val transition = rememberInfiniteTransition(label = "vehicle_pulse")
    val scale by transition.animateFloat(
        initialValue = 1f, targetValue = 1.3f,
        animationSpec = infiniteRepeatable(tween(700, easing = EaseInOutSine), RepeatMode.Reverse),
        label = "scale"
    )
    Box(
        modifier = Modifier.size((14f * scale).dp).clip(CircleShape).background(MultiBlue500),
        contentAlignment = Alignment.Center
    ) {
        Icon(Icons.Default.DirectionsCar, null, tint = RhWhite, modifier = Modifier.size(8.dp))
    }
}

// ─── Shift Info Card ──────────────────────────────────────────────────────────

@Composable
private fun ShiftCard(route: ShuttleRoute) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = ShapeCard,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Informações da Rota", style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))

            InfoRow(Icons.Default.Schedule, "Turno", route.shift)
            Spacer(Modifier.height(8.dp))
            InfoRow(Icons.Default.DirectionsCar, "Veículo", "${route.vehicleType} — ${route.vehiclePlate}")
            Spacer(Modifier.height(8.dp))
            InfoRow(Icons.Default.Group, "Colaboradores", "${route.occupancy} de ${route.capacity} vagas ocupadas")
            Spacer(Modifier.height(8.dp))
            InfoRow(Icons.Default.Person, "Motorista", route.driverName)
        }
    }
}

@Composable
private fun InfoRow(icon: ImageVector, label: String, value: String) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Box(
            modifier = Modifier.size(32.dp).clip(ShapeCardSmall)
                .background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(16.dp))
        }
        Column {
            Text(label, style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(value, style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface)
        }
    }
}

// ─── Trip History ─────────────────────────────────────────────────────────────

private data class TripEntry(val date: String, val neighborhood: String, val reference: String, val boarded: Boolean)

@Composable
private fun TripHistoryCard() {
    val history = remember {
        listOf(
            TripEntry("Seg, 09/06", "Godoy", "Praça do Godoi  •  06:09", true),
            TripEntry("Sex, 06/06", "Godoy", "Praça do Godoi  •  06:09", true),
            TripEntry("Qui, 05/06", "Godoy", "Praça do Godoi  •  06:09", true),
            TripEntry("Qua, 04/06", "—", "Falta registrada", false),
            TripEntry("Ter, 03/06", "Godoy", "Praça do Godoi  •  06:09", true)
        )
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = ShapeCard,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Histórico de Embarques", style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))

            history.forEachIndexed { i, entry ->
                if (i > 0) {
                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(entry.date, style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            if (entry.neighborhood != "—") {
                                Text(entry.neighborhood, style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary)
                                Text("·", style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Text(entry.reference, style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface)
                        }
                    }
                    Surface(
                        shape = ShapeChip,
                        color = if (entry.boarded) RhSuccess100 else RhError100
                    ) {
                        Text(
                            if (entry.boarded) "Embarcou" else "Ausente",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (entry.boarded) RhSuccess500 else RhError500,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }
    }
}
