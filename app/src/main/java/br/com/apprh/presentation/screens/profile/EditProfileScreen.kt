package br.com.apprh.presentation.screens.profile

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import br.com.apprh.presentation.designsystem.components.RhPrimaryButton
import br.com.apprh.presentation.designsystem.components.RhTextField
import br.com.apprh.presentation.designsystem.components.RhTopBar

@Composable
fun EditProfileScreen(
    onNavigateBack: () -> Unit,
    viewModel: EditProfileViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.saveSuccess.collect { onNavigateBack() }
    }

    Scaffold(
        topBar = {
            RhTopBar(
                title = "Editar Perfil",
                onNavigateBack = onNavigateBack
            )
        }
    ) { padding ->
        if (state.isLoading) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            return@Scaffold
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(Modifier.height(8.dp))

            SectionTitle("Dados Pessoais")

            RhTextField(
                value = state.preferredName,
                onValueChange = { viewModel.onFieldChange("preferredName", it) },
                label = "Como prefere ser chamado(a)",
                leadingIcon = Icons.Outlined.Person,
                keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words)
            )

            RhTextField(
                value = state.phone,
                onValueChange = { viewModel.onFieldChange("phone", it) },
                label = "Telefone / WhatsApp",
                leadingIcon = Icons.Outlined.Phone,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
            )

            RhTextField(
                value = state.email,
                onValueChange = { viewModel.onFieldChange("email", it) },
                label = "E-mail corporativo",
                leadingIcon = Icons.Outlined.Email,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
            )

            Spacer(Modifier.height(4.dp))
            SectionTitle("Endereço")

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                RhTextField(
                    value = state.zipCode,
                    onValueChange = { viewModel.onFieldChange("zipCode", it) },
                    label = "CEP",
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )
                RhTextField(
                    value = state.state,
                    onValueChange = { viewModel.onFieldChange("state", it) },
                    label = "UF",
                    keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Characters),
                    modifier = Modifier.weight(0.6f)
                )
            }

            RhTextField(
                value = state.street,
                onValueChange = { viewModel.onFieldChange("street", it) },
                label = "Logradouro",
                leadingIcon = Icons.Outlined.LocationOn,
                keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words)
            )

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                RhTextField(
                    value = state.number,
                    onValueChange = { viewModel.onFieldChange("number", it) },
                    label = "Número",
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    modifier = Modifier.weight(0.5f)
                )
                RhTextField(
                    value = state.complement,
                    onValueChange = { viewModel.onFieldChange("complement", it) },
                    label = "Complemento",
                    modifier = Modifier.weight(1f)
                )
            }

            RhTextField(
                value = state.neighborhood,
                onValueChange = { viewModel.onFieldChange("neighborhood", it) },
                label = "Bairro",
                keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words)
            )

            RhTextField(
                value = state.city,
                onValueChange = { viewModel.onFieldChange("city", it) },
                label = "Cidade",
                keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words)
            )

            state.error?.let { error ->
                Surface(
                    shape = MaterialTheme.shapes.small,
                    color = MaterialTheme.colorScheme.errorContainer
                ) {
                    Text(
                        text = error,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }

            Spacer(Modifier.height(4.dp))

            RhPrimaryButton(
                text = "Salvar alterações",
                onClick = { viewModel.save() },
                modifier = Modifier.fillMaxWidth(),
                isLoading = state.isSaving
            )

            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.primary,
        fontWeight = FontWeight.SemiBold
    )
}
