package com.example.afrikaai.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.afrikaai.data.AfrikaContent
import com.example.afrikaai.data.ExploreStory
import com.example.afrikaai.ui.theme.PrimaryGreen
import com.example.afrikaai.viewmodel.AfrikaViewModel

@Composable
fun ExploreScreen(viewModel: AfrikaViewModel, onNavigateAsk: () -> Unit) {
    var selectedStory by remember { mutableStateOf<ExploreStory?>(null) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column {
                Text(text = "Explore Heritage & Cities", style = MaterialTheme.typography.titleLarge)
                Text(
                    text = "Histoires régionales et notes de terrain AFRIKA AI",
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }

        items(AfrikaContent.EXPLORE_STORIES) { story ->
            Card(
                onClick = { selectedStory = story },
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "${story.theme} · ${story.region} · ${story.readTime}",
                        style = MaterialTheme.typography.labelMedium
                    )
                    Text(text = story.title, style = MaterialTheme.typography.titleLarge)
                    Text(
                        text = story.summary,
                        style = MaterialTheme.typography.bodyMedium,
                        maxLines = 3
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "Lire les notes", style = MaterialTheme.typography.labelMedium, color = PrimaryGreen)
                        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = PrimaryGreen)
                    }
                }
            }
        }
    }

    selectedStory?.let { story ->
        AlertDialog(
            onDismissRequest = { selectedStory = null },
            title = { Text(story.title) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(text = story.summary, style = MaterialTheme.typography.bodyMedium)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = "Terme local : ${story.keyTerm}", style = MaterialTheme.typography.titleLarge)
                    Text(text = story.keyTermMeaning, style = MaterialTheme.typography.bodyMedium)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = "Points clés :", style = MaterialTheme.typography.labelMedium)
                    story.highlights.forEach { h ->
                        Text(text = "• $h", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    selectedStory = null
                    viewModel.sendMessage("Parle-moi de ${story.title} à ${story.region}.", "Cities & Travel")
                    onNavigateAsk()
                }) {
                    Text("Poser une question dans Chat")
                }
            },
            dismissButton = {
                TextButton(onClick = { selectedStory = null }) {
                    Text("Fermer")
                }
            }
        )
    }
}
