package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.Restore
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.model.LibraryComponent
import com.example.model.StudioUiState
import com.example.ui.theme.ErrorCoral
import com.example.ui.theme.ForgeOrange
import com.example.ui.theme.QaEmerald
import com.example.ui.theme.StudioTheme
import com.example.viewmodel.StudioViewModel

/**
 * Papelera de la biblioteca.
 *
 * El borrado ya era recuperable en la base de datos (`deletedAtMillis`), pero eso solo servía
 * si pulsabas «Deshacer» en el aviso que sale justo después. Pasados esos segundos, la pieza
 * quedaba ahí, invisible e inalcanzable: ocupando sitio y sin forma de volver.
 *
 * Esta pantalla cierra ese agujero: se ve todo lo borrado, se recupera con un toque y se
 * vacía solo cuando la persona lo decide. No se purga por tiempo a propósito: si alguien
 * entra a la papelera es porque se le pasó el plazo mental, no el técnico.
 */
@Composable
fun TrashScreen(
    viewModel: StudioViewModel,
    modifier: Modifier = Modifier
) {
    val colors = StudioTheme.colors
    val state by viewModel.trashedLibraryState.collectAsStateWithLifecycle()
    var confirmEmpty by remember { mutableStateOf(false) }

    Box(modifier.fillMaxSize().background(colors.bg)) {
        when (val s = state) {
            is StudioUiState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = ForgeOrange)
            }

            is StudioUiState.Error -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = s.message,
                    fontSize = 13.sp,
                    color = ErrorCoral,
                    modifier = Modifier.padding(24.dp)
                )
            }

            is StudioUiState.Success -> {
                val items = s.data
                Column(Modifier.fillMaxSize()) {
                    TrashHeader(count = items.size, onEmpty = { confirmEmpty = true })
                    if (items.isEmpty()) {
                        EmptyTrashState()
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize().testTag("trash_list"),
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            items(items, key = { it.id }) { component ->
                                TrashRow(
                                    component = component,
                                    onRestore = {
                                        viewModel.restoreTrashedComponent(component.id, component.name)
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (confirmEmpty) {
        AlertDialog(
            onDismissRequest = { confirmEmpty = false },
            title = { Text("¿Vaciar la papelera?") },
            text = {
                Text(
                    "Se borrarán definitivamente todas las piezas de la papelera. " +
                        "Esto no se puede deshacer."
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.emptyTrash()
                        confirmEmpty = false
                    }
                ) {
                    Text("Vaciar", color = ErrorCoral, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmEmpty = false }) { Text("Cancelar") }
            }
        )
    }
}

@Composable
private fun TrashHeader(count: Int, onEmpty: () -> Unit) {
    val colors = StudioTheme.colors
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, end = 16.dp, top = 24.dp, bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(
                text = "Papelera",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = colors.textPrimary
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = if (count == 0) {
                    "Nada borrado. Lo que elimines aparecerá aquí y podrás recuperarlo."
                } else {
                    "$count ${if (count == 1) "pieza recuperable" else "piezas recuperables"}. " +
                        "Recuperar la devuelve a la biblioteca tal cual estaba."
                },
                fontSize = 13.sp,
                color = colors.textMuted
            )
        }
        if (count > 0) {
            Spacer(Modifier.width(8.dp))
            OutlinedButton(
                onClick = onEmpty,
                shape = RoundedCornerShape(50),
                modifier = Modifier.testTag("empty_trash_button")
            ) {
                Icon(
                    imageVector = Icons.Filled.DeleteForever,
                    contentDescription = null,
                    tint = ErrorCoral,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(Modifier.width(6.dp))
                Text("Vaciar", color = ErrorCoral, fontSize = 13.sp)
            }
        }
    }
}

@Composable
private fun TrashRow(component: LibraryComponent, onRestore: () -> Unit) {
    val colors = StudioTheme.colors
    Surface(
        color = colors.surface,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, colors.border),
        modifier = Modifier.fillMaxWidth().testTag("trash_row_${component.id}")
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = component.name,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.textPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = component.parsedCategory().label,
                    fontSize = 12.sp,
                    color = colors.textMuted
                )
            }
            Spacer(Modifier.width(8.dp))
            Surface(
                color = QaEmerald.copy(alpha = 0.12f),
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, QaEmerald.copy(alpha = 0.45f)),
                onClick = onRestore,
                modifier = Modifier.testTag("restore_${component.id}")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.Restore,
                        contentDescription = null,
                        tint = QaEmerald,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = "Recuperar",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = QaEmerald
                    )
                }
            }
        }
    }
}

@Composable
private fun EmptyTrashState() {
    val colors = StudioTheme.colors
    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Surface(
            color = colors.surface,
            shape = RoundedCornerShape(50),
            modifier = Modifier.size(64.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Filled.DeleteForever,
                    contentDescription = null,
                    tint = colors.textMuted,
                    modifier = Modifier.size(28.dp)
                )
            }
        }
        Spacer(Modifier.height(16.dp))
        Text(
            text = "La papelera está vacía",
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = colors.textPrimary
        )
        Spacer(Modifier.height(6.dp))
        Text(
            text = "Cuando borres una pieza de la biblioteca, vendrá aquí en vez de desaparecer.",
            fontSize = 13.sp,
            color = colors.textMuted
        )
    }
}
