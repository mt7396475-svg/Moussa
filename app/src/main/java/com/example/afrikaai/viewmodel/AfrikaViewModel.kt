package com.example.afrikaai.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class ChatMessage(
    val id: String,
    val role: String, // "user" or "assistant"
    val text: String,
    val focus: String,
    val imageUrl: String? = null,
    val hasImage: Boolean = false
)

data class TranslationResult(
    val translation: String,
    val phonetic: String,
    val culturalNote: String,
    val exampleSentence: String,
    val exampleMeaning: String,
    val confidence: String,
    val uncertaintyNote: String
)

class AfrikaViewModel : ViewModel() {
    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()

    private val _focus = MutableStateFlow("General")
    val focus: StateFlow<String> = _focus.asStateFlow()

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading.asStateFlow()

    private val _translationResult = MutableStateFlow<TranslationResult?>(null)
    val translationResult: StateFlow<TranslationResult?> = _translationResult.asStateFlow()

    private val _translationLoading = MutableStateFlow(false)
    val translationLoading: StateFlow<Boolean> = _translationLoading.asStateFlow()

    fun setFocus(newFocus: String) {
        _focus.value = newFocus
    }

    fun clearMessages() {
        _messages.value = emptyList()
    }

    fun sendMessage(prompt: String, selectedFocus: String, imageUri: String? = null) {
        if (prompt.isBlank() && imageUri == null) return
        val currentFocus = selectedFocus.ifBlank { _focus.value }

        val userMsg = ChatMessage(
            id = "u-${System.currentTimeMillis()}",
            role = "user",
            text = prompt.ifBlank { "Analyse cette image." },
            focus = currentFocus,
            imageUrl = imageUri,
            hasImage = imageUri != null
        )

        _messages.value = _messages.value + userMsg
        _loading.value = true

        viewModelScope.launch {
            kotlinx.coroutines.delay(800) // Simulate processing
            val replyText = generateSmartReply(prompt, currentFocus, imageUri != null)
            val assistantMsg = ChatMessage(
                id = "a-${System.currentTimeMillis()}",
                role = "assistant",
                text = replyText,
                focus = currentFocus
            )
            _messages.value = _messages.value + assistantMsg
            _loading.value = false
        }
    }

    private fun generateSmartReply(prompt: String, focus: String, hasImage: Boolean): String {
        if (hasImage) {
            return "Analyse d'image par AFRIKA AI : J'ai bien reçu votre photo. En mode $focus, cet élément présente des caractéristiques remarquables liées au contexte visuel et culturel examiné. Souhaitez-vous des précisions sur les étapes de résolution ou les aspects techniques ?"
        }
        val lower = prompt.lowercase()
        return when {
            focus == "Étudiant" || lower.contains("résoudre") || lower.contains("calculer") || lower.contains("équation") ->
                "Voici l'explication étape par étape :\n1. Analyse des données initiales de l'énoncé.\n2. Application de la formule mathématique ou physique adaptée.\n3. Calcul détaillé en respectant les unités.\n4. Résultat final et vérification rigoureuse."
            focus == "Entrepreneur" || lower.contains("budget") || lower.contains("projet") || lower.contains("plan") ->
                "Plan stratégique et prévisionnel pour votre projet :\n• Étape 1 : Étude de marché locale et ciblage.\n• Étape 2 : Évaluation du budget initial en FCFA (investissement et fonds de roulement).\n• Étape 3 : Lancement progressif sur 6 mois avec suivi des indicateurs de rentabilité."
            lower.contains("swahili") || lower.contains("bambara") || lower.contains("yoruba") ->
                "Voici les expressions demandées avec leur prononciation phonétique :\n• Salutation respectueuse et accueil chaleureux.\n• Note culturelle : l'importance de saluer l'assemblée avant toute négociation ou échange."
            else ->
                "Réponse d'AFRIKA AI : J'ai bien analysé votre demande concernant \"$prompt\". En tant qu'assistant pour l'Afrique, je reste à votre disposition pour approfondir ce sujet, qu'il s'agisse d'études, d'entreprenariat, de langues ou de culture."
        }
    }

    fun translateText(sourceText: String, sourceLang: String, targetLang: String) {
        if (sourceText.isBlank()) return
        _translationLoading.value = true

        viewModelScope.launch {
            kotlinx.coroutines.delay(600)
            val translated = if (targetLang == "Bambara") "Bamanankan : $sourceText (traduction contextuelle)" else "Traduction ($sourceLang → $targetLang) : $sourceText"
            val phonetic = "fofo · prononciation guidée"
            val note = "Expression courante utilisée dans les échanges quotidiens en $targetLang."
            val example = "Exemple : \"$sourceText\" s'emploie avec respect."
            
            _translationResult.value = TranslationResult(
                translation = translated,
                phonetic = phonetic,
                culturalNote = note,
                exampleSentence = example,
                exampleMeaning = "Signification de l'exemple du quotidien.",
                confidence = "high",
                uncertaintyNote = ""
            )
            _translationLoading.value = false
        }
    }
}
