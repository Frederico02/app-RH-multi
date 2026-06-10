package br.com.apprh.presentation.navigation

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Login : Screen("login")
    data object Home : Screen("home")
    data object NewsDetail : Screen("news_detail/{postId}") {
        fun createRoute(postId: String) = "news_detail/$postId"
    }
    data object Apps : Screen("apps")
    data object Jobs : Screen("jobs")
    data object JobDetail : Screen("job_detail/{jobId}") {
        fun createRoute(jobId: String) = "job_detail/$jobId"
    }
    data object Profile : Screen("profile")
    data object EditProfile : Screen("edit_profile")
    data object Settings : Screen("settings")
    data object Notifications : Screen("notifications")
    data object Fretado : Screen("fretado")
    data object Cracha : Screen("cracha")
}
