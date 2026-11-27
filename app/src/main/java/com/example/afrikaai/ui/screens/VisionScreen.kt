package com.example.afrikaai.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.afrikaai.ui.theme.PrimaryGreen
import com.example.afrikaai.viewmodel.AfrikaViewModel

@Composable
fun VisionScreen(viewModel: AfrikaViewModel, onNavigateAsk: () -> Unit, onNavigateTranslate: () -> Unit, onNavigateExplore: () -> Unit) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(text = "AFRIKA AI", style = MaterialTheme.typography.labelMedium, color = PrimaryGreen)
                    Text(
                        text = "Une intelligence artificielle utile, accessible sur téléphone et ancrée dans les réalités africaines.",
                        style = MaterialTheme.typography.titleLarge
                    )
                    Text(
                        text = "AFRIKA AI accompagne les élèves, les entrepreneurs, les voyageurs et les communautés dans leur quotidien : analyse d'exercices, traduction progressive et création de projets économiques.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(text = "Fonctionnalités principales", style = MaterialTheme.typography.titleLarge)

                    OutlinedCard(onClick = onNavigateAsk, modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = "1. Mode Étudiant & Chat", style = MaterialTheme.typography.titleLarge)
                                Text(text = "Résolution d'exercices et questions libres", style = MaterialTheme.typography.bodyMedium)
                            }
                            Icon(Icons.Default.ArrowForward, contentDescription = null, tint = PrimaryGreen)
                        }
                    }

                    OutlinedCard(onClick = onNavigateTranslate, modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = "2. Mode Langues", style = MaterialTheme.typography.titleLarge)
                                Text(text = "Traductions avec phonétique et expressions clés", style = MaterialTheme.typography.bodyMedium)
                            }
                            Icon(Icons.Default.ArrowForward, contentDescription = null, tint = PrimaryGreen)
                        }
                    }

                    OutlinedCard(onClick = onNavigateExplore, modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = "3. Culture & Villes", style = MaterialTheme.typography.titleLarge)
                                Text(text = "Guides architecturaux et patrimoniaux", style = MaterialTheme.typography.bodyMedium)
                            }
                            Icon(Icons.Default.ArrowForward, contentDescription = null, tint = PrimaryGreen)
                        }
                    }
                }
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(text = "État du système", style = MaterialTheme.typography.titleLarge)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "Application Android Kotlin / Jetpack Compose", style = MaterialTheme.typography.bodyMedium)
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = PrimaryGreen)
                            Text(text = "Prêt", style = MaterialTheme.typography.labelMedium, color = PrimaryGreen)
                        }
                    }
                }
            }
        }
    }
}
