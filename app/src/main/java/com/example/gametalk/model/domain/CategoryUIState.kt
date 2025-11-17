package com.example.gametalk.model.domain

data class Category(
    val id: String = "",
    val name: String = "",
    val description: String = "",
    val topicCount: Int = 0,
    val createdAt: String = ""
)

data class CategoryUIState(
    val categories: List<Category> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val selectedCategory: Category? = null
)