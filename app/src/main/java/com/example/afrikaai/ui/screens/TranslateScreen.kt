package com.example.afrikaai.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.afrikaai.data.AfrikaContent
import com.example.afrikaai.ui.theme.PrimaryGreen
import com.example.afrikaai.viewmodel.AfrikaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TranslateScreen(viewModel: AfrikaViewModel) {
    var sourceLang by remember { mutableStateOf("French") }
    var targetLang by remember { mutableStateOf("English") }
    var sourceText by remember { mutableStateOf("") }
    var phraseCategory by remember { mutableStateOf("All") }

    val translationResult by viewModel.translationResult.collectAsState()
    val translationLoading by viewModel.translationLoading.collectAsState()

    val categories = listOf("All", "Bambara", "Greetings", "Hospitality", "Market", "Travel")
    val filteredPhrases = remember(phraseCategory) {
        if (phraseCategory == "All") AfrikaContent.ESSENTIAL_PHRASES
        else if (phraseCategory == "Bambara") AfrikaContent.ESSENTIAL_PHRASES.filter { it.language == "Bambara" }
        else AfrikaContent.ESSENTIAL_PHRASES.filter { it.category == phraseCategory }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column {
                Text(text = "Mode Langues & Traducteur", style = MaterialTheme.typography.titleLarge)
                Text(
                    text = "Français, Anglais, Bambara et langues africaines avec phonétique",
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }

        // Translator Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = sourceLang, style = MaterialTheme.typography.bodyLarge)
                        IconButton(onClick = {
                            val temp = sourceLang
                            sourceLang = targetLang
                            targetLang = temp
                        }) {
                            Icon(Icons.Default.CompareArrows, contentDescription = "Inverser")
                        }
                        Text(text = targetLang, style = MaterialTheme.typography.bodyLarge)
                    }

                    OutlinedTextField(
                        value = sourceText,
                        onValueChange = { sourceText = it },
                        placeholder = { Text("Saisissez un texte à traduire...") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp)
                    )

                    Button(
                        onClick = { viewModel.translateText(sourceText, sourceLang, targetLang) },
                        enabled = sourceText.isNotBlank() && !translationLoading,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen)
                    ) {
                        Text(if (translationLoading) "Traduction en cours..." else "Traduire")
                    }

                    translationResult?.let { res ->
                        Divider(modifier = Modifier.padding(vertical = 8.dp))
                        Text(text = res.translation, style = MaterialTheme.typography.titleLarge)
                        Text(text = res.phonetic, style = MaterialTheme.typography.labelMedium, color = PrimaryGreen)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = "Note culturelle : ${res.culturalNote}", style = MaterialTheme.typography.bodyMedium)
                        Text(text = res.exampleSentence, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }

        // Essential Phrases Section
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(text = "Expressions essentielles", style = MaterialTheme.typography.titleLarge)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    categories.forEach { cat ->
                        FilterChip(
                            selected = phraseCategory == cat,
                            onClick = { phraseCategory = cat },
                            label = { Text(cat) }
                        )
                    }
                }
            }
        }

        items(filteredPhrases) { phrase ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "${phrase.language} · ${phrase.region}", style = MaterialTheme.typography.labelMedium)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = phrase.nativeText, style = MaterialTheme.typography.titleLarge)
                        Text(text = "${phrase.english} · ${phrase.phonetic}", style = MaterialTheme.typography.bodyMedium)
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.VolumeUp, contentDescription = "Écouter")
                    }
                }
            }
        }
    }
}
