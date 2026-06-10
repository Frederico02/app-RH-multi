package br.com.apprh.presentation.screens.login

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Cake
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import br.com.apprh.core.utils.CpfVisualTransformation
import br.com.apprh.core.utils.DateVisualTransformation
import br.com.apprh.presentation.designsystem.components.*
import br.com.apprh.presentation.designsystem.theme.*

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    viewModel: LoginViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val focusManager = LocalFocusManager.current

    LaunchedEffect(Unit) {
        viewModel.loginSuccess.collect { onLoginSuccess() }
    }

    var contentAlpha by remember { mutableFloatStateOf(0f) }
    val contentAlphaAnim by animateFloatAsState(
        targetValue = contentAlpha,
        animationSpec = tween(700),
        label = "content_alpha"
    )
    LaunchedEffect(Unit) { contentAlpha = 1f }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    0f to MultiBlue600,
                    0.5f to MultiBlue500,
                    1f to MultiBlue400
                )
            )
    ) {
        // Decorativo topo-esquerda
        Box(
            modifier = Modifier
                .size(360.dp)
                .offset(x = (-90).dp, y = (-80).dp)
                .alpha(0.12f)
                .background(
                    Brush.radialGradient(listOf(RhWhite, Color.Transparent)),
                    shape = androidx.compose.foundation.shape.CircleShape
                )
        )
        // Decorativo baixo-direita
        Box(
            modifier = Modifier
                .size(260.dp)
                .align(Alignment.BottomEnd)
                .offset(x = 70.dp, y = 70.dp)
                .alpha(0.10f)
                .background(
                    Brush.radialGradient(listOf(MultiBlue800, Color.Transparent)),
                    shape = androidx.compose.foundation.shape.CircleShape
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 28.dp)
                .alpha(contentAlphaAnim),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(72.dp))

            // Logo — caixa branca com "M" azul
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(22.dp))
                    .background(RhWhite),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "M",
                    fontSize = 48.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = MultiBlue500,
                    letterSpacing = (-1.5).sp
                )
            }

            Spacer(Modifier.height(18.dp))

            // "MultiRH"
            Text(
                text = buildAnnotatedString {
                    withStyle(SpanStyle(fontWeight = FontWeight.Light, color = RhWhite)) {
                        append("Multi")
                    }
                    withStyle(SpanStyle(fontWeight = FontWeight.ExtraBold, color = RhWhite)) {
                        append("RH")
                    }
                },
                fontSize = 30.sp,
                letterSpacing = (-0.5).sp
            )

            Spacer(Modifier.height(4.dp))

            Text(
                text = "RH de portas abertas",
                style = MaterialTheme.typography.bodyMedium,
                color = MultiBlue100
            )

            Spacer(Modifier.height(40.dp))

            // Card de login
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = ShapeCard,
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "Bem-vindo",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Entre com seus dados corporativos",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    RhTextField(
                        value = state.cpf,
                        onValueChange = viewModel::onCpfChange,
                        label = "CPF",
                        placeholder = "000.000.000-00",
                        leadingIcon = Icons.Outlined.Person,
                        isError = state.cpfError != null,
                        errorMessage = state.cpfError,
                        visualTransformation = CpfVisualTransformation(),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions(
                            onNext = { focusManager.moveFocus(FocusDirection.Down) }
                        )
                    )

                    RhTextField(
                        value = state.birthDate,
                        onValueChange = viewModel::onBirthDateChange,
                        label = "Data de Nascimento",
                        placeholder = "DD/MM/AAAA",
                        leadingIcon = Icons.Outlined.Cake,
                        isError = state.birthDateError != null,
                        errorMessage = state.birthDateError,
                        visualTransformation = DateVisualTransformation(),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions(
                            onDone = {
                                focusManager.clearFocus()
                                viewModel.onLogin()
                            }
                        )
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Checkbox(
                            checked = state.rememberAccess,
                            onCheckedChange = viewModel::onRememberChange,
                            colors = CheckboxDefaults.colors(
                                checkedColor = MultiBlue500
                            )
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = "Lembrar acesso",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    if (state.generalError != null) {
                        Surface(
                            shape = ShapeCardSmall,
                            color = MaterialTheme.colorScheme.errorContainer
                        ) {
                            Text(
                                text = state.generalError!!,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }

                    RhPrimaryButton(
                        text = if (state.isLoading) "Autenticando…" else "Entrar",
                        onClick = viewModel::onLogin,
                        modifier = Modifier.fillMaxWidth(),
                        isLoading = state.isLoading
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            Text(
                text = "Esqueceu seus dados? Entre em contato com o RH",
                style = MaterialTheme.typography.bodySmall,
                color = MultiBlue100,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 8.dp)
            )

            Spacer(Modifier.height(32.dp))
        }
    }
}
