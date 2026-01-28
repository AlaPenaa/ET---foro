package com.example.foroandroid

import androidx.navigation.navArgument
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.foroandroid.data.model.Post
import com.example.foroandroid.data.model.User
import com.example.foroandroid.screens.home.HomeScreen
import com.example.foroandroid.screens.login.LoginScreen
import com.example.foroandroid.screens.post.PostDetailScreen
import com.example.foroandroid.screens.register.RegisterScreen
import com.example.foroandroid.screens.test.TestScreen
import com.example.foroandroid.session.SessionManager
import com.example.foroandroid.ui.theme.ForoAndroidTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppNavigation()
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    val startDestination =
        if (SessionManager.currentUser == null) "login" else "home"

    NavHost(
        navController = navController,
        startDestination = if (SessionManager.currentUser != null) "home" else "login"
    ) {

        composable("login") {
            LoginScreen(
                navController = navController,
                onLoginSuccess = { user ->

                    navController.navigate("home") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }

        composable(
            route = "postDetail/{postId}",
            arguments = listOf(navArgument("postId") { type = NavType.StringType })
        ) { backStackEntry ->
            val postId = backStackEntry.arguments?.getString("postId") ?: return@composable
            val user = SessionManager.currentUser ?: return@composable
            PostDetailScreen(postId = postId, user = user, navController = navController)

            PostDetailScreen(
                postId = postId,
                user = user,
                navController = navController
            )
        }

        composable("register") {
            RegisterScreen(
                navController = navController,

            )
        }

        composable("home") {
            val user = SessionManager.currentUser ?: return@composable
            HomeScreen(
                navController = navController,
                user = user,
                onPostClick = { post ->
                    navController.navigate("postDetail/${post.id}")
                }
            )
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ForoAndroidTheme {
        Greeting("Android")
    }
}