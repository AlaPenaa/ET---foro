package com.example.foroandroid.screens.post

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorManager
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite

import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.foroandroid.data.model.Post
import com.example.foroandroid.data.model.User
import com.example.foroandroid.viewmodel.PostDetailViewmodel
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.navigation.NavController
import com.example.foroandroid.data.remote.RetrofitClient
import com.example.foroandroid.data.repository.PostRepository
import com.example.foroandroid.utils.ShakeDetector
import com.example.foroandroid.viewmodel.PostDetailFactory

@Composable
fun LikeSection(
    likes: Int,
    onLikeClick: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onLikeClick) {
            Icon(
                imageVector = Icons.Default.Favorite,
                contentDescription = "Like"
            )
        }

        Text(text = likes.toString())
    }
}

@Composable
fun PostDetailScreen(
    postId: String,
    user: User,
    navController: NavController
){
    val repository = remember {
        PostRepository()
    }

    val viewModel: PostDetailViewmodel = viewModel(factory = PostDetailFactory(repository))
    val context = LocalContext.current
    val sensorManager = remember {
        context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    }
    val accelerometer = remember {
        sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
    }

    val post by viewModel.post.collectAsState()
    val comments by viewModel.comments.collectAsState()
    val likes by viewModel.likes.collectAsState()
    val error by viewModel.error.collectAsState()
    var newComment by remember { mutableStateOf("") }
    val isLoading by viewModel.isLoading.collectAsState()

    LaunchedEffect(postId) {
        viewModel.loadPost(postId)
        viewModel.loadComments(postId)
    }

    DisposableEffect(Unit) {
        val detector = ShakeDetector {
            viewModel.likePost(
                postId = postId,
                userId = user.id
            )
        }

        sensorManager.registerListener(
            detector,
            accelerometer,
            SensorManager.SENSOR_DELAY_NORMAL
        )

        onDispose {
            sensorManager.unregisterListener(detector)
        }
    }

    if(isLoading){
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
            CircularProgressIndicator()
        }
    }else{
        post?.let { p ->
            Column(Modifier.fillMaxSize().padding(16.dp)) {
                Button(onClick = { navController.popBackStack() }) {
                    Text("Volver")
                }
                Spacer(Modifier.height(8.dp))
                Text(p.title, style = MaterialTheme.typography.headlineSmall)
                Spacer(Modifier.height(8.dp))
                Text(p.content)
                Spacer(Modifier.height(8.dp))

                LikeSection(
                    likes = likes,
                    onLikeClick = {
                        viewModel.likePost(postId = p.id, userId = user.id)
                    }
                )

                error?.let { Text(text = it, color = Color.Red) }

                Spacer(Modifier.height(16.dp))
                Text("Comentarios", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(8.dp))
                comments.forEach { comment ->
                    Text("- ${comment.author}: ${comment.content}")
                    Spacer(Modifier.height(4.dp))
                }

                Spacer(Modifier.height(16.dp))
                OutlinedTextField(
                    value = newComment,
                    onValueChange = { newComment = it },
                    label = { Text("Agregar comentario") },
                    modifier = Modifier.fillMaxWidth()
                )
                Button(onClick = {
                    viewModel.addComment(postId, user.name, newComment)
                    newComment = ""
                }) { Text("Enviar") }
            }
        }?: run {
            // Opcional: indicador de carga
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(error ?: "Post no encontrado")
            }
        }
    }
}