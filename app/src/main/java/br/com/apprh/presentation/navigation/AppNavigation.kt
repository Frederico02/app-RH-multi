package br.com.apprh.presentation.navigation

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Work
import androidx.compose.material.icons.outlined.Apps
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Work
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import br.com.apprh.domain.model.CorporateApp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import br.com.apprh.presentation.screens.apps.AppsScreen
import br.com.apprh.presentation.screens.cracha.CrachaScreen
import br.com.apprh.presentation.screens.fretado.FretadoScreen
import br.com.apprh.presentation.screens.home.HomeScreen
import br.com.apprh.presentation.screens.home.NewsDetailScreen
import br.com.apprh.presentation.screens.jobs.JobDetailScreen
import br.com.apprh.presentation.screens.jobs.JobsScreen
import br.com.apprh.presentation.screens.login.LoginScreen
import br.com.apprh.presentation.screens.notifications.NotificationsScreen
import br.com.apprh.presentation.screens.profile.EditProfileScreen
import br.com.apprh.presentation.screens.profile.ProfileScreen
import br.com.apprh.presentation.screens.settings.SettingsScreen
import br.com.apprh.presentation.screens.splash.SplashScreen

private data class BottomNavItem(
    val screen: Screen,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val bottomNavItems = listOf(
    BottomNavItem(Screen.Home, "Início", Icons.Filled.Home, Icons.Outlined.Home),
    BottomNavItem(Screen.Apps, "Aplicativos", Icons.Filled.Apps, Icons.Outlined.Apps),
    BottomNavItem(Screen.Jobs, "Vagas", Icons.Filled.Work, Icons.Outlined.Work),
    BottomNavItem(Screen.Profile, "Perfil", Icons.Filled.Person, Icons.Outlined.Person)
)

private val bottomNavRoutes = bottomNavItems.map { it.screen.route }.toSet()

private val comingSoonMessages = mapOf(
    "app_01" to "Esse holerite ainda esta fechando o mes... Aguarda um pouquinho!",
    "app_02" to "O ponto eletronico esta marcando presenca nos bastidores. Ja chega!",
    "app_03" to "Esse modulo esta de ferias temporariamente. Ironico, ne? Volta logo!",
    "app_04" to "Seus beneficios estao sendo embalados com todo cuidado. Em breve!",
    "app_05" to "Nossa fila de chamados esta sendo configurada. Abre um ticket de paciencia por enquanto!",
    "app_06" to "Os documentos estao sendo organizados na pasta certa. Ja chegam!",
    "app_07" to "O professor ainda esta preparando as aulas. Em breve no ar!",
    "app_08" to "As aprovacoes estao pendentes de... aprovacao interna. Haha, ja vem!",
    "app_09" to "O SAP esta carregando. Como sempre. Brincadeira — ja ja fica disponivel!",
    "app_10" to "O Microsoft 365 esta atualizando (de novo). Em breve integrado aqui!",
    "app_11" to "Os graficos do BI estao sendo plotados. Em breve com dados ao vivo!",
    "app_12" to "A avaliacao de desempenho esta sendo... avaliada. Em breve disponivel!"
)

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val showBottomBar = currentRoute in bottomNavRoutes
    var comingSoonApp by remember { mutableStateOf<CorporateApp?>(null) }

    comingSoonApp?.let { app ->
        AlertDialog(
            onDismissRequest = { comingSoonApp = null },
            title = {
                Text(
                    text = "Em breve!",
                    style = MaterialTheme.typography.titleLarge
                )
            },
            text = {
                Text(
                    text = comingSoonMessages[app.id]
                        ?: "Esse app esta chegando! Nossa equipe esta trabalhando para disponibiliza-lo. Fique de olho!",
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Start
                )
            },
            confirmButton = {
                TextButton(onClick = { comingSoonApp = null }) {
                    Text("Entendido!")
                }
            }
        )
    }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = 8.dp
                ) {
                    bottomNavItems.forEach { item ->
                        val selected = currentRoute == item.screen.route
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(item.screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                    contentDescription = item.label
                                )
                            },
                            label = { Text(item.label, style = MaterialTheme.typography.labelSmall) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.primary,
                                selectedTextColor = MaterialTheme.colorScheme.primary,
                                indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Splash.route,
            modifier = Modifier.padding(innerPadding),
            enterTransition = { fadeIn(tween(300)) + slideInHorizontally(tween(300)) { it / 4 } },
            exitTransition = { fadeOut(tween(200)) },
            popEnterTransition = { fadeIn(tween(300)) + slideInHorizontally(tween(300)) { -it / 4 } },
            popExitTransition = { fadeOut(tween(200)) + slideOutHorizontally(tween(300)) { it / 4 } }
        ) {
            composable(Screen.Splash.route) {
                SplashScreen(
                    onSplashComplete = { isLoggedIn ->
                        val destination = if (isLoggedIn) Screen.Home.route else Screen.Login.route
                        navController.navigate(destination) {
                            popUpTo(Screen.Splash.route) { inclusive = true }
                        }
                    }
                )
            }

            composable(Screen.Login.route) {
                LoginScreen(
                    onLoginSuccess = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    }
                )
            }

            composable(Screen.Home.route) {
                HomeScreen(
                    onNavigateToDetail = { postId ->
                        navController.navigate(Screen.NewsDetail.createRoute(postId))
                    },
                    onNavigateToNotifications = {
                        navController.navigate(Screen.Notifications.route)
                    }
                )
            }

            composable(
                route = Screen.NewsDetail.route,
                arguments = listOf(navArgument("postId") { type = NavType.StringType })
            ) { backStackEntry ->
                val postId = backStackEntry.arguments?.getString("postId") ?: return@composable
                NewsDetailScreen(
                    postId = postId,
                    onNavigateBack = { navController.popBackStack() }
                )
            }

            composable(Screen.Apps.route) {
                AppsScreen(
                    onAppClick = { app ->
                        when (app.id) {
                            "app_fretado" -> navController.navigate(Screen.Fretado.route)
                            "app_cracha" -> navController.navigate(Screen.Cracha.route)
                            else -> comingSoonApp = app
                        }
                    }
                )
            }

            composable(Screen.Fretado.route) {
                FretadoScreen(onNavigateBack = { navController.popBackStack() })
            }

            composable(Screen.Cracha.route) {
                CrachaScreen(onNavigateBack = { navController.popBackStack() })
            }

            composable(Screen.Jobs.route) {
                JobsScreen(
                    onNavigateToDetail = { jobId ->
                        navController.navigate(Screen.JobDetail.createRoute(jobId))
                    }
                )
            }

            composable(
                route = Screen.JobDetail.route,
                arguments = listOf(navArgument("jobId") { type = NavType.StringType })
            ) { backStackEntry ->
                val jobId = backStackEntry.arguments?.getString("jobId") ?: return@composable
                JobDetailScreen(
                    jobId = jobId,
                    onNavigateBack = { navController.popBackStack() }
                )
            }

            composable(Screen.Profile.route) {
                ProfileScreen(
                    onNavigateToEdit = { navController.navigate(Screen.EditProfile.route) },
                    onNavigateToSettings = { navController.navigate(Screen.Settings.route) },
                    onNavigateToNotifications = { navController.navigate(Screen.Notifications.route) },
                    onLogout = {
                        navController.navigate(Screen.Login.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                )
            }

            composable(Screen.EditProfile.route) {
                EditProfileScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }

            composable(Screen.Settings.route) {
                SettingsScreen(
                    onNavigateBack = { navController.popBackStack() },
                    onLogout = {
                        navController.navigate(Screen.Login.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                )
            }

            composable(Screen.Notifications.route) {
                NotificationsScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }
    }
}
