package com.example.foroandroid.screens.home

import android.transition.CircularPropagation
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.foroandroid.data.model.Post
import com.example.foroandroid.data.model.User
import com.example.foroandroid.screens.post.PostItem
import com.example.foroandroid.session.SessionManager
import com.example.foroandroid.viewmodel.PostViewmodel

@Composable
fun HomeScreen(
    navController: NavController,
    user: User,
    onPostClick: (Post) -> Unit
) {
    val user = SessionManager.currentUser ?: return

    val viewModel: PostViewmodel = viewModel()
    val uiState by viewModel.uiState.collectAsState()
    val posts = uiState.posts



    LaunchedEffect(Unit) {
        viewModel.loadPosts()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        if (user.isModerador) {
            Text("MODERADOR")
            Spacer(Modifier.height(16.dp))
            Button(onClick = { navController.navigate("createPost") }) {
                Text("Crear post")
            }
        } else {
            Text("USUARIO")
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Hola, ${user.name}",
                style = MaterialTheme.typography.titleLarge
            )

            Button(
                onClick = {
                    SessionManager.logout()
                    navController.navigate("login") {
                        popUpTo(0)
                    }
                }
            ) {
                Text("Cerrar sesión")
            }
        }

        Spacer(Modifier.height(16.dp))

        if (user.isModerador) {
            Button(
                onClick = {
                    navController.navigate("createPost")
                }
            ) {
                Text("Crear Post")
            }

            Spacer(Modifier.height(8.dp))
        }

        posts.forEach { post ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
                    .clickable {
                        onPostClick(post)

                    }
            ) {
                Column(Modifier.padding(12.dp)) {
                    Text(post.title, style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(4.dp))
                    Text(post.content, maxLines = 2)
                    Spacer(Modifier.height(6.dp))
                    Text("❤️ ${post.likes}")
                }
            }
        }
    }
}
