package com.example.gametalk.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gametalk.model.domain.Category
import com.example.gametalk.model.domain.CategoryUIState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CategoryViewModel : ViewModel() {

    private val _categoryState = MutableStateFlow(CategoryUIState())
    val categoryState: StateFlow<CategoryUIState> = _categoryState.asStateFlow()

    init {
        loadCategories()
    }

    fun loadCategories() {
        _categoryState.update { it.copy(isLoading = true, errorMessage = null) }
        
        viewModelScope.launch {
            delay(800) // Simular llamada de red
            
            try {
                // Datos simulados - aquí irían las llamadas a tu API/BD
                val mockCategories = listOf(
                    Category(
                        id = "1",
                        name = "Juegos de Acción",
                        description = "Discusiones sobre juegos de acción y aventura",
                        topicCount = 15
                    ),
                    Category(
                        id = "2", 
                        name = "Juegos de Estrategia",
                        description = "Foros sobre juegos de estrategia en tiempo real y por turnos",
                        topicCount = 8
                    ),
                    Category(
                        id = "3",
                        name = "MMORPGs",
                        description = "Discusiones sobre juegos de rol masivos en línea",
                        topicCount = 23
                    ),
                    Category(
                        id = "4",
                        name = "Deportes y Carreras",
                        description = "Foros sobre juegos deportivos y de simulación de carreras",
                        topicCount = 12
                    ),
                    Category(
                        id = "5",
                        name = "Indie Games", 
                        description = "Espacio para discutir juegos independientes",
                        topicCount = 6
                    )
                )
                
                _categoryState.update { 
                    it.copy(
                        categories = mockCategories,
                        isLoading = false,
                        errorMessage = null
                    )
                }
            } catch (e: Exception) {
                _categoryState.update { 
                    it.copy(
                        isLoading = false,
                        errorMessage = "Error al cargar las categorías: ${e.message}"
                    )
                }
            }
        }
    }

    fun selectCategory(category: Category) {
        _categoryState.update { it.copy(selectedCategory = category) }
    }

    fun clearError() {
        _categoryState.update { it.copy(errorMessage = null) }
    }
}