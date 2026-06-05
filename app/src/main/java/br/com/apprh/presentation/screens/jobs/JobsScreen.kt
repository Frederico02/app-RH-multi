package br.com.apprh.presentation.screens.jobs

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material3.*
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import br.com.apprh.domain.model.JobModality
import br.com.apprh.presentation.designsystem.components.JobCard
import br.com.apprh.presentation.designsystem.components.SkeletonJobCard
import br.com.apprh.presentation.designsystem.theme.ShapeCardSmall
import br.com.apprh.presentation.designsystem.theme.ShapeChip

@Composable
fun JobsScreen(
    onNavigateToDetail: (String) -> Unit,
    viewModel: JobsViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    PullToRefreshBox(
        isRefreshing = state.isRefreshing,
        onRefresh = { viewModel.refresh() },
        modifier = Modifier.fillMaxSize()
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            // Top Bar
            item {
                TopAppBar(
                    title = { Text("Vagas Internas", style = MaterialTheme.typography.titleLarge) },
                    actions = {
                        IconButton(onClick = {}) {
                            Icon(Icons.Outlined.Tune, contentDescription = "Filtros")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                )

                // Search
                OutlinedTextField(
                    value = state.searchQuery,
                    onValueChange = viewModel::onSearchChange,
                    placeholder = { Text("Buscar vagas…") },
                    leadingIcon = { Icon(Icons.Outlined.Search, null) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    shape = ShapeCardSmall,
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline
                    )
                )

                // Modality filters
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(bottom = 8.dp)
                ) {
                    item {
                        FilterChip(
                            selected = state.selectedModality == null,
                            onClick = { viewModel.onModalityFilter(null) },
                            label = { Text("Todas") },
                            shape = ShapeChip
                        )
                    }
                    items(JobModality.entries) { modality ->
                        FilterChip(
                            selected = state.selectedModality == modality,
                            onClick = { viewModel.onModalityFilter(modality) },
                            label = { Text(modality.label) },
                            shape = ShapeChip
                        )
                    }
                }

                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant, thickness = 0.5.dp)

                if (state.filteredJobs.isNotEmpty()) {
                    Text(
                        text = "${state.filteredJobs.size} ${if (state.filteredJobs.size == 1) "vaga encontrada" else "vagas encontradas"}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }
            }

            if (state.isLoading) {
                items(3) {
                    SkeletonJobCard()
                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.outlineVariant,
                        thickness = 0.5.dp,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
            } else {
                items(state.filteredJobs, key = { it.id }) { job ->
                    JobCard(
                        job = job,
                        onFavoriteClick = { viewModel.onFavoriteJob(job.id, job.isFavorited) },
                        onClick = { onNavigateToDetail(job.id) },
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }

                if (state.filteredJobs.isEmpty()) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(48.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    "Nenhuma vaga disponível",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    "Tente outros filtros ou busque por outro termo",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
