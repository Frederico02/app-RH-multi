package br.com.apprh.presentation.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.People
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.apprh.core.utils.toCurrency
import br.com.apprh.domain.model.Job
import br.com.apprh.domain.model.JobModality
import br.com.apprh.presentation.designsystem.theme.*

@Composable
fun JobCard(
    job: Job,
    onFavoriteClick: () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = ShapeCard,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column {
            // === Cabeçalho azul (estilo "Recrutamento Interno" do flyer) ===
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.horizontalGradient(
                            listOf(MultiBlue600, MultiBlue400)
                        )
                    )
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Recrutamento Interno",
                            style = MaterialTheme.typography.labelSmall,
                            color = MultiBlue100,
                            letterSpacing = 0.5.sp
                        )
                        IconButton(
                            onClick = onFavoriteClick,
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(
                                imageVector = if (job.isFavorited) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                                contentDescription = "Favoritar",
                                tint = if (job.isFavorited) RhWhite else MultiBlue100,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    Spacer(Modifier.height(4.dp))

                    Text(
                        text = job.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = RhWhite,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )

                    Spacer(Modifier.height(2.dp))

                    Text(
                        text = job.department,
                        style = MaterialTheme.typography.bodySmall,
                        color = MultiBlue100
                    )
                }
            }

            // === Corpo branco ===
            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {

                // Chips: modalidade, tipo e status
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    ModalityChip(job.modality)
                    JobTypeChip(job.type.label)
                    if (job.applicationStatus != null) {
                        StatusChip(job.applicationStatus.label)
                    }
                }

                Spacer(Modifier.height(10.dp))

                // Localização e prazo
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Outlined.LocationOn,
                            contentDescription = null,
                            modifier = Modifier.size(13.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.width(3.dp))
                        Text(
                            text = job.location,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    if (job.closingDate != null) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Outlined.CalendarMonth,
                                contentDescription = null,
                                modifier = Modifier.size(13.dp),
                                tint = RhWarning500
                            )
                            Spacer(Modifier.width(3.dp))
                            Text(
                                text = "Até ${job.closingDate}",
                                style = MaterialTheme.typography.bodySmall,
                                color = RhWarning500
                            )
                        }
                    }
                }

                // Salário
                if (job.salaryRange != null) {
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "${job.salaryRange.min.toCurrency()} – ${job.salaryRange.max.toCurrency()}",
                        style = MaterialTheme.typography.labelMedium,
                        color = RhSuccess500,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Spacer(Modifier.height(10.dp))

                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outlineVariant,
                    thickness = 0.5.dp
                )

                Spacer(Modifier.height(8.dp))

                // Rodapé: candidatos + match
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Outlined.People,
                            contentDescription = null,
                            modifier = Modifier.size(13.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = "${job.applicantsCount} candidatos",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    if (job.profileMatch > 0) {
                        MatchIndicator(match = job.profileMatch)
                    }
                }
            }
        }
    }
}

@Composable
private fun ModalityChip(modality: JobModality) {
    val (bg, fg) = when (modality) {
        JobModality.REMOTE  -> RhSuccess500.copy(alpha = 0.12f) to RhSuccess500
        JobModality.HYBRID  -> MultiBlue500.copy(alpha = 0.12f) to MultiBlue500
        JobModality.ONSITE  -> RhWarning500.copy(alpha = 0.12f) to RhWarning500
    }
    Surface(shape = ShapeChip, color = bg) {
        Text(
            text = modality.label,
            style = MaterialTheme.typography.labelSmall,
            color = fg,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

@Composable
private fun JobTypeChip(label: String) {
    Surface(shape = ShapeChip, color = MultiBlue50) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MultiBlue600,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

@Composable
private fun StatusChip(label: String) {
    Surface(shape = ShapeChip, color = MultiPurple100) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MultiPurple500,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun MatchIndicator(match: Float, modifier: Modifier = Modifier) {
    val color = when {
        match >= 0.8f -> RhSuccess500
        match >= 0.5f -> RhWarning500
        else          -> RhGray400
    }
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(color)
        )
        Text(
            text = "${(match * 100).toInt()}% compatível",
            style = MaterialTheme.typography.labelSmall,
            color = color
        )
    }
}
