package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.DesktopWindows
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.TabletMac
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.model.GeneratedWebBundle
import com.example.model.LibraryCategory
import com.example.model.ViewportMode
import com.example.ui.components.SandboxedWebPreview
import com.example.ui.theme.DesignerViolet
import com.example.ui.theme.ForgeOrange
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.QaEmerald
import com.example.ui.theme.StudioTheme

@Composable
fun PreviewWorkbenchPane(
    bundle: GeneratedWebBundle,
    pipelineState: com.example.model.PipelineState,
    viewportMode: ViewportMode,
    consoleLogs: List<String>,
    onViewportChange: (ViewportMode) -> Unit,
    onConsoleLog: (String) -> Unit,
    onClearConsole: () -> Unit,
    modifier: Modifier = Modifier
) {
    com.example.ui.components.LiveIdePreviewContainer(
        bundle = bundle,
        pipelineState = pipelineState,
        viewportMode = viewportMode,
        consoleLogs = consoleLogs,
        onViewportChange = onViewportChange,
        onConsoleLog = onConsoleLog,
        onClearConsole = onClearConsole,
        compactHeader = false,
        modifier = modifier
    )
}

@Composable
fun CodeWorkbenchPane(
    bundle: GeneratedWebBundle,
    isSavingCloud: Boolean,
    onSaveProject: () -> Unit,
    onExportHtml: () -> Unit,
    onExportZip: () -> Unit,
    onSaveToLibrary: (String, LibraryCategory, String) -> Unit,
    onCopiedNotice: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = StudioTheme.colors
    val context = LocalContext.current
    var codeTab by remember { mutableIntStateOf(0) }
    var showSaveLibDialog by remember { mutableStateOf(false) }

    val activeCode = when (codeTab) {
        0 -> bundle.htmlCode
        1 -> bundle.cssCode
        else -> bundle.jsCode.ifBlank { "// Sin JavaScript adicional" }
    }

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = onSaveProject,
                enabled = !isSavingCloud,
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(containerColor = ForgeOrange, contentColor = Color.White),
                modifier = Modifier.testTag("save_project_cloud_button")
            ) {
                if (isSavingCloud) {
                    CircularProgressIndicator(Modifier.size(16.dp), color = Color.White, strokeWidth = 2.dp)
                } else {
                    Icon(Icons.Filled.Save, contentDescription = null, modifier = Modifier.size(16.dp))
                }
                Spacer(Modifier.width(6.dp))
                Text("Guardar", fontWeight = FontWeight.Bold)
            }

            OutlinedButton(
                onClick = { showSaveLibDialog = true },
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, DesignerViolet.copy(alpha = 0.55f)),
                modifier = Modifier.testTag("save_to_library_button")
            ) {
                Icon(Icons.Filled.BookmarkAdd, contentDescription = null, tint = DesignerViolet, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
                Text("A Biblioteca", color = DesignerViolet)
            }

            OutlinedButton(
                onClick = onExportHtml,
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, QaEmerald.copy(alpha = 0.55f)),
                modifier = Modifier.testTag("export_html_button")
            ) {
                Icon(Icons.Filled.Share, contentDescription = null, tint = QaEmerald, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
                Text("Exportar", color = QaEmerald)
            }

            OutlinedButton(
                onClick = onExportZip,
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, QaEmerald.copy(alpha = 0.55f)),
                modifier = Modifier.testTag("export_zip_button")
            ) {
                Icon(Icons.Filled.Folder, contentDescription = null, tint = QaEmerald, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
                Text("ZIP", color = QaEmerald)
            }
        }

        Surface(
            color = colors.surface,
            shape = RoundedCornerShape(18.dp),
            border = BorderStroke(1.dp, colors.border),
            modifier = Modifier.weight(1f).fillMaxWidth()
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TabRow(
                        selectedTabIndex = codeTab,
                        containerColor = colors.surface,
                        modifier = Modifier.weight(1f)
                    ) {
                        Tab(selected = codeTab == 0, onClick = { codeTab = 0 }, text = { Text("index.html") })
                        Tab(selected = codeTab == 1, onClick = { codeTab = 1 }, text = { Text("styles.css") })
                        Tab(selected = codeTab == 2, onClick = { codeTab = 2 }, text = { Text("app.js") })
                    }
                    IconButton(onClick = {
                        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        clipboard.setPrimaryClip(ClipData.newPlainText("TallerUI Code", activeCode))
                        onCopiedNotice("Código copiado al portapapeles.")
                    }) {
                        Icon(Icons.Filled.ContentCopy, contentDescription = "Copiar código", tint = ForgeOrange)
                    }
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .background(colors.codeSurface)
                        .padding(12.dp)
                        .verticalScroll(rememberScrollState())
                        .horizontalScroll(rememberScrollState())
                ) {
                    Text(
                        text = activeCode,
                        fontFamily = JetBrainsMonoFontFamily,
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.textPrimary
                    )
                }
            }
        }
    }

    if (showSaveLibDialog) {
        SaveBundleToLibraryDialog(
            defaultName = bundle.title,
            onDismiss = { showSaveLibDialog = false },
            onConfirm = { name, cat, desc ->
                onSaveToLibrary(name, cat, desc)
                showSaveLibDialog = false
            }
        )
    }
}

@Composable
private fun SaveBundleToLibraryDialog(
    defaultName: String,
    onDismiss: () -> Unit,
    onConfirm: (String, LibraryCategory, String) -> Unit
) {
    val colors = StudioTheme.colors
    BackHandler(onBack = onDismiss)
    var name by remember { mutableStateOf(defaultName.take(100)) }
    var category by remember { mutableStateOf(LibraryCategory.LAYOUT) }
    var description by remember { mutableStateOf("Extraído desde Estudio TallerUI") }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(22.dp),
            color = colors.surfaceElevated,
            border = BorderStroke(1.dp, colors.border)
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Guardar en Biblioteca", style = MaterialTheme.typography.titleLarge, color = colors.textPrimary)
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it.take(100) },
                    label = { Text("Nombre") },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = ForgeOrange, unfocusedBorderColor = colors.border),
                    modifier = Modifier.fillMaxWidth()
                )
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    LibraryCategory.entries.forEach { cat ->
                        FilterChip(
                            selected = category == cat,
                            onClick = { category = cat },
                            label = { Text(cat.label) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = colors.accentContainer,
                                selectedLabelColor = colors.accentLabel
                            )
                        )
                    }
                }
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it.take(600) },
                    label = { Text("Descripción") },
                    maxLines = 2,
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = ForgeOrange, unfocusedBorderColor = colors.border),
                    modifier = Modifier.fillMaxWidth()
                )
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    OutlinedButton(onClick = onDismiss) { Text("Cancelar") }
                    Spacer(Modifier.width(8.dp))
                    Button(
                        onClick = { onConfirm(name, category, description) },
                        enabled = name.isNotBlank(),
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(containerColor = ForgeOrange, contentColor = Color.White)
                    ) {
                        Text("Guardar", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
