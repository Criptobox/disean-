package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.TextButton
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.model.ProjectCategory
import com.example.model.StudioUiState
import com.example.model.WebProject
import com.example.ui.components.TallerBotHeroStage
import com.example.ui.components.TallerBotMood
import com.example.ui.theme.CriticCrimson
import com.example.ui.theme.ErrorCoral
import com.example.ui.theme.ForgeOrange
import com.example.ui.theme.QaEmerald
import com.example.ui.theme.StudioTheme
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ProjectsScreen(
    projectsState: StudioUiState<List<WebProject>>,
    onOpenProject: (WebProject) -> Unit,
    onDuplicateProject: (WebProject) -> Unit,
    onDeleteProject: (String) -> Unit,
    onOpenDrawer: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    // Confirmación antes de borrar: el borrado de proyectos no se puede deshacer.
    var pendingDeleteProject by remember { mutableStateOf<WebProject?>(null) }

    val colors = StudioTheme.colors
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf<ProjectCategory?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.bg)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            if (onOpenDrawer != null) {
                IconButton(
                    onClick = onOpenDrawer,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("drawer_menu_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Menu,
                        contentDescription = "Abrir menú lateral",
                        tint = colors.textPrimary
                    )
                }
            }
            Text(
                text = "Mis Proyectos",
                style = MaterialTheme.typography.headlineSmall,
                color = colors.textPrimary
            )
        }

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text("Buscar proyecto por título o prompt...") },
            leadingIcon = { Icon(Icons.Filled.Search, contentDescription = "Buscar", tint = ForgeOrange) },
            singleLine = true,
            shape = RoundedCornerShape(50),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = ForgeOrange,
                unfocusedBorderColor = colors.border,
                focusedContainerColor = colors.surface,
                unfocusedContainerColor = colors.surface
            ),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("projects_search_input")
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = selectedCategory == null,
                onClick = { selectedCategory = null },
                label = { Text("Todos") },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = colors.accentContainer,
                    selectedLabelColor = colors.accentLabel
                )
            )
            ProjectCategory.entries.forEach { cat ->
                FilterChip(
                    selected = selectedCategory == cat,
                    onClick = { selectedCategory = if (selectedCategory == cat) null else cat },
                    label = { Text(cat.label) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = colors.accentContainer,
                        selectedLabelColor = colors.accentLabel
                    )
                )
            }
        }

        when (projectsState) {
            is StudioUiState.Loading -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = ForgeOrange)
                }
            }
            is StudioUiState.Error -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(projectsState.message, color = ErrorCoral)
                }
            }
            is StudioUiState.Success -> {
                val filtered = remember(projectsState.data, searchQuery, selectedCategory) {
                    projectsState.data.filter { proj ->
                        val matchesCat = selectedCategory == null || proj.parsedCategory() == selectedCategory
                        val q = searchQuery.trim()
                        val matchesSearch = q.isEmpty() ||
                            proj.title.contains(q, ignoreCase = true) ||
                            proj.prompt.contains(q, ignoreCase = true)
                        matchesCat && matchesSearch
                    }
                }

                if (filtered.isEmpty()) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(24.dp)
                        ) {
                            TallerBotHeroStage(
                                mood = TallerBotMood.IDLE,
                                speechText = "Tu archivo está vacío ✨",
                                avatarSize = 94.dp
                            )
                            Text(
                                text = "Aún no tienes proyectos guardados",
                                style = MaterialTheme.typography.titleMedium,
                                color = colors.textPrimary,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "Crea una página o web app en Estudio y guárdala aquí.",
                                style = MaterialTheme.typography.bodySmall,
                                color = colors.textSecondary,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                } else {
                    LazyColumn(
                        contentPadding = PaddingValues(bottom = 24.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(filtered, key = { it.id }) { project ->
                            ProjectSavedCard(
                                project = project,
                                onOpen = { onOpenProject(project) },
                                onDuplicate = { onDuplicateProject(project) },
                                onDelete = { pendingDeleteProject = project }
                            )
                        }
                    }
                }
            }
        }
    }

    pendingDeleteProject?.let { target ->
        val dialogColors = StudioTheme.colors
        AlertDialog(
            onDismissRequest = { pendingDeleteProject = null },
            containerColor = dialogColors.surface,
            title = {
                Text(
                    text = "¿Eliminar «${target.title}»?",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = dialogColors.textPrimary
                )
            },
            text = {
                Text(
                    text = "Se borrarán también sus archivos generados y su historial de conversación. Esta acción no se puede deshacer.",
                    style = MaterialTheme.typography.bodySmall,
                    color = dialogColors.textSecondary
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onDeleteProject(target.id)
                        pendingDeleteProject = null
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ErrorCoral,
                        contentColor = Color(0xFF2A0707)
                    ),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.testTag("confirm_delete_project")
                ) {
                    Icon(Icons.Filled.DeleteOutline, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Eliminar", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { pendingDeleteProject = null }) {
                    Text("Cancelar", color = dialogColors.textSecondary)
                }
            }
        )
    }
}

@Composable
private fun ProjectSavedCard(
    project: WebProject,
    onOpen: () -> Unit,
    onDuplicate: () -> Unit,
    onDelete: () -> Unit
) {
    val colors = StudioTheme.colors
    val dateLabel = remember(project.updatedAtMillis, project.createdAtMillis) {
        val millis = if (project.updatedAtMillis > 0L) project.updatedAtMillis else project.createdAtMillis
        if (millis > 0L) {
            SimpleDateFormat("dd MMM, HH:mm", Locale.getDefault()).format(Date(millis))
        } else {
            "Reciente"
        }
    }

    Surface(
        color = colors.surface,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, colors.border),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onOpen)
            .testTag("project_card_${project.id}")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        color = colors.accentContainer,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = project.parsedCategory().label,
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.accentLabel,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    if (project.qaPassed) {
                        Surface(
                            color = QaEmerald.copy(alpha = 0.14f),
                            shape = RoundedCornerShape(50)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    Icons.Filled.Verified,
                                    contentDescription = "QA Aprobado",
                                    tint = QaEmerald,
                                    modifier = Modifier.size(12.dp)
                                )
                                Text(
                                    text = "QA OK",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = QaEmerald
                                )
                            }
                        }
                    }
                    if (project.criticScore > 0) {
                        Surface(
                            color = CriticCrimson.copy(alpha = 0.14f),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = "Juez ${project.criticScore}/100",
                                style = MaterialTheme.typography.labelSmall,
                                color = CriticCrimson,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
                Text(
                    text = dateLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.textMuted
                )
            }

            Text(
                text = project.title,
                style = MaterialTheme.typography.titleMedium,
                color = colors.textPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = project.prompt,
                style = MaterialTheme.typography.bodySmall,
                color = colors.textSecondary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(Modifier.height(2.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${project.htmlCode.length + project.cssCode.length + project.jsCode.length} chars",
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.textMuted
                )
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    IconButton(
                        onClick = onOpen,
                        modifier = Modifier.testTag("open_project_${project.id}")
                    ) {
                        Icon(Icons.Filled.FolderOpen, contentDescription = "Abrir en Estudio", tint = ForgeOrange)
                    }
                    IconButton(
                        onClick = onDuplicate,
                        modifier = Modifier.testTag("duplicate_project_${project.id}")
                    ) {
                        Icon(Icons.Filled.ContentCopy, contentDescription = "Duplicar", tint = colors.textSecondary)
                    }
                    IconButton(
                        onClick = onDelete,
                        modifier = Modifier.testTag("delete_project_${project.id}")
                    ) {
                        Icon(Icons.Filled.DeleteOutline, contentDescription = "Eliminar", tint = ErrorCoral)
                    }
                }
            }
        }
    }
}
