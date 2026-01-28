package com.example.foroandroid.screens.post

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.foroandroid.data.model.Post

@Composable
fun PostItem(
    post: Post,
    onLike: () -> Unit,
    onClick: () -> Unit
){
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { onClick() }
    ){
        Column(Modifier.padding(16.dp)){
            Text(
                text = post.title,
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(Modifier.height(8.dp))
            Text(text = post.content, maxLines = 3)
            Spacer(Modifier.height(8.dp))
            Row{
                Button(onClick = onLike){
                    Text("\uD83D\uDC4D ${post.likes}")
                }
            }
        }
    }
}