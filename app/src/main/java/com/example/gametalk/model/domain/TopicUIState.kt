package com.example.gametalk.model.domain

data class Topic(
    val id: String = "",
    val title: String = "",
    val content: String = "",
    val categoryId: String = "",
    val authorId: String = "",
    val authorName: String = "",
    val createdAt: String = "",
    val updatedAt: String = "",
    val isEditable: Boolean = false
)

data class TopicUIState(
    val topics: List<Topic> = emptyList(),
    val selectedTopic: Topic? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

data class CreateTopicUIState(
    val title: String = "",
    val content: String = "",
    val categoryId: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val titleError: String? = null,
    val contentError: String? = null,
    val categoryError: String? = null
) {
    fun hasErrors(): Boolean {
        return titleError != null || contentError != null || categoryError != null
    }
}

data class EditTopicUIState(
    val title: String = "",
    val content: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val titleError: String? = null,
    val contentError: String? = null
) {
    fun hasErrors(): Boolean {
        return titleError != null || contentError != null
    }
}