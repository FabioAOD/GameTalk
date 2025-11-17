package com.example.gametalk.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.gametalk.ui.components.InputText
import com.example.gametalk.ui.components.MultilineInputText
import com.example.gametalk.ui.components.CategoryDropdown
import com.example.gametalk.viewmodel.TopicViewModel
import com.example.gametalk.viewmodel.CategoryViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateTopicScreen(
    categoryId: String? = null,
    onBack: () -> Unit,
    onTopicCreated: () -> Unit,
    topicViewModel: TopicViewModel = viewModel(),
    categoryViewModel: CategoryViewModel = viewModel()
) {
    val createState by topicViewModel.createTopicState.collectAsState()
    val categoryState by categoryViewModel.categoryState.collectAsState()

    // Si se pasa un categoryId específico, lo seleccionamos automáticamente
    LaunchedEffect(categoryId) {
        categoryId?.let {
            topicViewModel.onCategorySelect(it)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Crear Nuevo Tema") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                },
                actions = {
                    TextButton(
                        onClick = {
                            topicViewModel.createTopic(onTopicCreated)
                        },
                        enabled = !createState.isLoading
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            if (createState.isLoading) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(16.dp),
                                    strokeWidth = 2.dp
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                            } else {
                                Icon(
                                    imageVector = Icons.Default.Save,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                            }
                            Text("Crear")
                        }
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Encabezado
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "Nuevo Tema",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Text(
                        text = "Comparte tu conocimiento y únete a la conversación",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }

            // Mensaje de error general
            createState.errorMessage?.let { error ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = error,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            modifier = Modifier.weight(1f)
                        )
                        TextButton(
                            onClick = { topicViewModel.clearErrors() }
                        ) {
                            Text("Cerrar")
                        }
                    }
                }
            }

            // Formulario
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Información del Tema",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Medium
                    )

                    // Dropdown de categoría
                    CategoryDropdown(
                        categories = categoryState.categories,
                        selectedCategoryId = createState.categoryId,
                        onCategorySelected = { topicViewModel.onCategorySelect(it) },
                        error = createState.categoryError,
                        enabled = !createState.isLoading && categoryId == null // Disable si viene preseleccionada
                    )

                    // Título del tema
                    InputText(
                        valor = createState.title,
                        label = "Título del tema",
                        onChange = { topicViewModel.onCreateTitleChange(it) },
                        error = createState.titleError,
                        enabled = !createState.isLoading
                    )

                    // Contenido del tema
                    MultilineInputText(
                        valor = createState.content,
                        label = "Contenido",
                        placeholder = "Escribe el contenido de tu tema aquí...",
                        onChange = { topicViewModel.onCreateContentChange(it) },
                        error = createState.contentError,
                        enabled = !createState.isLoading,
                        minLines = 6,
                        maxLines = 12
                    )

                    // Botones de acción
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = onBack,
                            enabled = !createState.isLoading,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Cancelar")
                        }

                        Button(
                            onClick = { topicViewModel.createTopic(onTopicCreated) },
                            enabled = !createState.isLoading && 
                                    !createState.hasErrors() &&
                                    createState.title.isNotBlank() &&
                                    createState.content.isNotBlank() &&
                                    createState.categoryId.isNotBlank(),
                            modifier = Modifier.weight(1f)
                        ) {
                            if (createState.isLoading) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(16.dp),
                                    strokeWidth = 2.dp,
                                    color = MaterialTheme.colorScheme.onPrimary
                                )
                            } else {
                                Text("Crear Tema")
                            }
                        }
                    }
                }
            }

            // Información adicional
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "Consejos para crear un buen tema:",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "• Usa un título descriptivo y claro\n" +
                                "• Selecciona la categoría apropiada\n" +
                                "• Proporciona contexto suficiente\n" +
                                "• Mantén un tono respetuoso",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}