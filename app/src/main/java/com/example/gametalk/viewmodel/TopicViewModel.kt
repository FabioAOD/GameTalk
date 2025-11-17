package com.example.gametalk.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gametalk.model.domain.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TopicViewModel : ViewModel() {

    // ═══════════════════════════════════════════════
    // TOPIC LIST STATE
    // ═══════════════════════════════════════════════
    private val _topicState = MutableStateFlow(TopicUIState())
    val topicState: StateFlow<TopicUIState> = _topicState.asStateFlow()

    // ═══════════════════════════════════════════════
    // CREATE TOPIC STATE
    // ═══════════════════════════════════════════════
    private val _createTopicState = MutableStateFlow(CreateTopicUIState())
    val createTopicState: StateFlow<CreateTopicUIState> = _createTopicState.asStateFlow()

    // ═══════════════════════════════════════════════
    // EDIT TOPIC STATE
    // ═══════════════════════════════════════════════
    private val _editTopicState = MutableStateFlow(EditTopicUIState())
    val editTopicState: StateFlow<EditTopicUIState> = _editTopicState.asStateFlow()

    // ═══════════════════════════════════════════════
    // CREATE TOPIC FUNCTIONS
    // ═══════════════════════════════════════════════
    fun onCreateTitleChange(title: String) {
        _createTopicState.update { it.copy(title = title, titleError = null) }
    }

    fun onCreateContentChange(content: String) {
        _createTopicState.update { it.copy(content = content, contentError = null) }
    }

    fun onCategorySelect(categoryId: String) {
        _createTopicState.update { it.copy(categoryId = categoryId, categoryError = null) }
    }

    fun createTopic(onSuccess: () -> Unit) {
        val state = _createTopicState.value
        var hasErrors = false

        // Validaciones
        if (state.title.isBlank()) {
            _createTopicState.update { it.copy(titleError = "El título es obligatorio") }
            hasErrors = true
        } else if (state.title.length < 5) {
            _createTopicState.update { it.copy(titleError = "El título debe tener al menos 5 caracteres") }
            hasErrors = true
        }

        if (state.content.isBlank()) {
            _createTopicState.update { it.copy(contentError = "El contenido es obligatorio") }
            hasErrors = true
        } else if (state.content.length < 10) {
            _createTopicState.update { it.copy(contentError = "El contenido debe tener al menos 10 caracteres") }
            hasErrors = true
        }

        if (state.categoryId.isBlank()) {
            _createTopicState.update { it.copy(categoryError = "Debes seleccionar una categoría") }
            hasErrors = true
        }

        if (hasErrors) return

        _createTopicState.update { it.copy(isLoading = true, errorMessage = null) }

        viewModelScope.launch {
            delay(1200) // Simular llamada de red

            try {
                // Aquí irían las llamadas a tu API/BD
                val newTopic = Topic(
                    id = System.currentTimeMillis().toString(),
                    title = state.title,
                    content = state.content,
                    categoryId = state.categoryId,
                    authorName = "Usuario Actual",
                    createdAt = System.currentTimeMillis().toString(),
                    isEditable = true
                )

                _createTopicState.update { CreateTopicUIState() } // Reset form
                onSuccess()
            } catch (e: Exception) {
                _createTopicState.update { 
                    it.copy(
                        isLoading = false,
                        errorMessage = "Error al crear el tema: ${e.message}"
                    )
                }
            }
        }
    }

    // ═══════════════════════════════════════════════
    // EDIT TOPIC FUNCTIONS
    // ═══════════════════════════════════════════════
    fun loadTopicForEdit(topicId: String) {
        viewModelScope.launch {
            // Simular carga de tema específico
            delay(500)
            
            // Datos simulados - aquí cargarías el tema real
            _editTopicState.update { 
                it.copy(
                    title = "Título del tema a editar",
                    content = "Contenido del tema que se está editando..."
                )
            }
        }
    }

    fun onEditTitleChange(title: String) {
        _editTopicState.update { it.copy(title = title, titleError = null) }
    }

    fun onEditContentChange(content: String) {
        _editTopicState.update { it.copy(content = content, contentError = null) }
    }

    fun updateTopic(topicId: String, onSuccess: () -> Unit) {
        val state = _editTopicState.value
        var hasErrors = false

        // Validaciones
        if (state.title.isBlank()) {
            _editTopicState.update { it.copy(titleError = "El título es obligatorio") }
            hasErrors = true
        }

        if (state.content.isBlank()) {
            _editTopicState.update { it.copy(contentError = "El contenido es obligatorio") }
            hasErrors = true
        }

        if (hasErrors) return

        _editTopicState.update { it.copy(isLoading = true, errorMessage = null) }

        viewModelScope.launch {
            delay(1000)
            
            try {
                // Aquí irían las llamadas a tu API/BD
                _editTopicState.update { EditTopicUIState() }
                onSuccess()
            } catch (e: Exception) {
                _editTopicState.update { 
                    it.copy(
                        isLoading = false,
                        errorMessage = "Error al actualizar el tema: ${e.message}"
                    )
                }
            }
        }
    }

    // ═══════════════════════════════════════════════
    // DELETE TOPIC FUNCTIONS
    // ═══════════════════════════════════════════════
    fun deleteTopic(topicId: String, onSuccess: () -> Unit) {
        _topicState.update { it.copy(isLoading = true, errorMessage = null) }

        viewModelScope.launch {
            delay(800)
            
            try {
                // Aquí irían las llamadas a tu API/BD
                onSuccess()
            } catch (e: Exception) {
                _topicState.update { 
                    it.copy(
                        isLoading = false,
                        errorMessage = "Error al eliminar el tema: ${e.message}"
                    )
                }
            }
        }
    }

    fun clearErrors() {
        _createTopicState.update { it.copy(errorMessage = null) }
        _editTopicState.update { it.copy(errorMessage = null) }
        _topicState.update { it.copy(errorMessage = null) }
    }
}