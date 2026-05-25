package com.example.practice6task1.presentation.detail

import android.content.Context
import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.practice6task1.domain.model.Photo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.URL

@Composable
fun PhotoDetailScreen(
    photo: Photo,
    onBackClick: () -> Unit
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    val createDocumentLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("image/jpeg"),
        onResult = { uri ->
            if (uri != null) {
                coroutineScope.launch {
                    downloadPhotoToUri(
                        context = context,
                        imageUrl = photo.downloadUrl,
                        uri = uri
                    )
                }
            }
        }
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Button(onClick = onBackClick) {
            Text(text = "Назад")
        }

        AsyncImage(
            model = photo.downloadUrl,
            contentDescription = photo.author,
            modifier = Modifier
                .fillMaxWidth()
                .height(360.dp),
            contentScale = ContentScale.Crop
        )

        Text(
            text = "Автор: ${photo.author}",
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleMedium
        )

        Text(text = "Размер: ${photo.width} × ${photo.height}")

        Text(text = "Ссылка: ${photo.url}")

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                createDocumentLauncher.launch("photo_${photo.id}.jpg")
            }
        ) {
            Text(text = "Скачать фото")
        }
    }
}

private suspend fun downloadPhotoToUri(
    context: Context,
    imageUrl: String,
    uri: android.net.Uri
) {
    withContext(Dispatchers.IO) {
        val bytes = URL(imageUrl).readBytes()

        context.contentResolver.openOutputStream(uri)?.use { outputStream ->
            outputStream.write(bytes)
        }
    }
}