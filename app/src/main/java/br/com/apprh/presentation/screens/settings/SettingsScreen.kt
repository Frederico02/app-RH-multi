package br.com.apprh.presentation.screens.settings

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import br.com.apprh.presentation.designsystem.components.RhTopBar

@Composable
fun SettingsScreen(
    onNavigateBack: () -> Unit,
    onLogout: () -> Unit,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.logoutEvent.collect { onLogout() }
    }

    if (state.showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { viewModel.dismissLogoutDialog() },
            title = { Text("Sair da conta") },
            text = { Text("Tem certeza que deseja sair? Você precisará fazer login novamente.") },
            confirmButton = {
                TextButton(
                    onClick = { viewModel.logout() },
                    colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                ) { Text("Sair") }
            },
            dismissButton = {
                TextButton(onClick = { viewModel.dismissLogoutDialog() }) { Text("Cancelar") }
            }
        )
    }

    Scaffold(
        topBar = { RhTopBar(title = "Configurações", onNavigateBack = onNavigateBack) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            // Notifications section
            SettingsSection(title = "Notificações") {
                SwitchRow(
                    icon = Icons.Outlined.Notifications,
                    title = "Notificações push",
                    subtitle = "Receber notificações do app",
                    checked = state.notificationsEnabled,
                    onCheckedChange = { viewModel.onNotificationsToggle(it) }
                )
                if (state.notificationsEnabled) {
                    SwitchRow(
                        icon = Icons.Outlined.Article,
                        title = "Feed corporativo",
                        subtitle = "Novos comunicados e notícias",
                        checked = state.feedNotifications,
                        onCheckedChange = { viewModel.onFeedNotificationsToggle(it) }
                    )
                    SwitchRow(
                        icon = Icons.Outlined.Work,
                        title = "Vagas internas",
                        subtitle = "Novas oportunidades compatíveis",
                        checked = state.jobNotifications,
                        onCheckedChange = { viewModel.onJobNotificationsToggle(it) }
                    )
                    SwitchRow(
                        icon = Icons.Outlined.PriorityHigh,
                        title = "Avisos urgentes",
                        subtitle = "Comunicados de alta prioridade",
                        checked = state.urgentNotifications,
                        onCheckedChange = { viewModel.onUrgentNotificationsToggle(it) }
                    )
                }
            }

            // Theme section
            SettingsSection(title = "Aparência") {
                Row(
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        Icons.Outlined.Palette,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(22.dp)
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Tema do aplicativo", style = MaterialTheme.typography.titleSmall)
                        Text(
                            state.themeMode.label,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Row(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ThemeMode.entries.forEach { mode ->
                        FilterChip(
                            selected = state.themeMode == mode,
                            onClick = { viewModel.onThemeChange(mode) },
                            label = { Text(mode.label) }
                        )
                    }
                }
                Spacer(Modifier.height(8.dp))
            }

            // Account section
            SettingsSection(title = "Conta") {
                SettingsRow(
                    icon = Icons.Outlined.Lock,
                    title = "Alterar senha",
                    subtitle = "Modificar sua senha de acesso",
                    onClick = {}
                )
                SettingsRow(
                    icon = Icons.Outlined.Security,
                    title = "Privacidade",
                    subtitle = "Gerenciar dados e privacidade",
                    onClick = {}
                )
            }

            // About
            SettingsSection(title = "Sobre") {
                SettingsRow(
                    icon = Icons.Outlined.Info,
                    title = "Sobre o RH Connect",
                    subtitle = "Versão 1.0.0",
                    onClick = {}
                )
                SettingsRow(
                    icon = Icons.Outlined.Description,
                    title = "Termos de uso",
                    onClick = {}
                )
                SettingsRow(
                    icon = Icons.Outlined.PrivacyTip,
                    title = "Política de privacidade",
                    onClick = {}
                )
            }

            Spacer(Modifier.height(8.dp))

            // Logout
            Surface(onClick = { viewModel.showLogoutDialog() }, modifier = Modifier.fillMaxWidth()) {
                ListItem(
                    headlineContent = {
                        Text(
                            "Sair da conta",
                            color = MaterialTheme.colorScheme.error,
                            fontWeight = FontWeight.Medium
                        )
                    },
                    leadingContent = {
                        Icon(
                            Icons.Outlined.Logout,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.error
                        )
                    }
                )
            }

            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun SettingsSection(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column {
        Text(
            text = title.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)
        )
        content()
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant, thickness = 0.5.dp)
    }
}

@Composable
private fun SwitchRow(
    icon: ImageVector,
    title: String,
    subtitle: String? = null,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    ListItem(
        headlineContent = { Text(title, style = MaterialTheme.typography.titleSmall) },
        supportingContent = subtitle?.let { { Text(it, style = MaterialTheme.typography.bodySmall) } },
        leadingContent = {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(22.dp))
        },
        trailingContent = {
            Switch(checked = checked, onCheckedChange = onCheckedChange)
        }
    )
}

@Composable
private fun SettingsRow(
    icon: ImageVector,
    title: String,
    subtitle: String? = null,
    onClick: () -> Unit
) {
    Surface(onClick = onClick) {
        ListItem(
            headlineContent = { Text(title, style = MaterialTheme.typography.titleSmall) },
            supportingContent = subtitle?.let { { Text(it, style = MaterialTheme.typography.bodySmall) } },
            leadingContent = {
                Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(22.dp))
            },
            trailingContent = {
                Icon(Icons.Outlined.ChevronRight, contentDescription = null, modifier = Modifier.size(20.dp))
            }
        )
    }
}
