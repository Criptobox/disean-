package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.LibraryCategory
import com.example.model.LibraryComponent
import com.example.ui.components.LibraryThumbnail
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

private val PageBg = Color(0xFFF1EBDF)
private val CardBg = Color(0xFFFAF5EA)
private val PreviewBg = Color(0xFFEFE6D2)
private val Ink = Color(0xFF211D17)
private val Muted = Color(0xFF9E937A)
private val Coral = Color(0xFFF4632F)
private val Line = Color(0xFFE3D8C2)

private data class BlockSelection(val toneId: String = "crema", val style: BlockStyle = BlockStyle.ISLA, val chosen: Boolean = false)

private fun hexColor(hex: String): Color =
    Color(android.graphics.Color.parseColor(hex))

/**
 * Biblioteca TallerUI en crema: catálogo enriquecido empaquetado, favoritos
 * locales, color por bloque (sólidos y degradados) y combinación para el chat.
 * [onOpenLegacy] abre las secciones anteriores (1 plantillas, 2 mis piezas,
 * 3 bibliotecario) para no perder nada de lo que ya funcionaba.
 */
@Composable
fun CreamLibraryScreen(
    fallbackComponents: List<LibraryComponent>,
    onOpenDrawer: () -> Unit,
    onOpenLegacy: (Int) -> Unit,
    onUseBlocks: (List<LibraryComponent>) -> Unit,
    onOpenIdea: () -> Unit,
    onOpenProjects: () -> Unit,
) {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("tallerui_library", Context.MODE_PRIVATE) }
    var designs by remember(fallbackComponents) {
        mutableStateOf(fallbackComponents.map { EnrichedDesign(component = it) })
    }
    LaunchedEffect(fallbackComponents) {
        designs = withContext(Dispatchers.IO) {
            CreamLibraryLogic.loadBundledDesigns(context.applicationContext, fallbackComponents)
        }
    }
    var favoriteIds by remember {
        mutableStateOf(
            (prefs.getStringSet("favorite_ids", emptySet()) ?: emptySet()) +
                fallbackComponents.filter { it.isFavorite }.map { it.id },
        )
    }
    var selections by remember { mutableStateOf<Map<String, BlockSelection>>(emptyMap()) }
    var query by remember { mutableStateOf("") }
    var category by remember { mutableStateOf<LibraryCategory?>(null) }
    var favoritesOnly by remember { mutableStateOf(false) }
    var libraryTab by remember { mutableStateOf(0) }
    var detailId by remember { mutableStateOf<String?>(null) }
    var filtersOpen by remember { mutableStateOf(false) }

    val counts = remember(designs) { CreamLibraryLogic.categoryCounts(designs) }
    val visible = remember(designs, category, query, favoritesOnly, favoriteIds) {
        CreamLibraryLogic.filterDesigns(designs, category, query, favoritesOnly, favoriteIds)
    }
    val chosenDesigns = designs.filter { selections[it.id]?.chosen == true }
    fun selectionFor(id: String): BlockSelection = selections[id] ?: BlockSelection()
    fun updateSelection(id: String, transform: (BlockSelection) -> BlockSelection) {
        selections = selections + (id to transform(selectionFor(id)))
    }
    fun toggleFavorite(id: String) {
        favoriteIds = CreamLibraryLogic.toggleFavorite(favoriteIds, id)
        prefs.edit().putStringSet("favorite_ids", favoriteIds).apply()
    }
    fun useChosen() {
        if (chosenDesigns.isEmpty()) return
        onUseBlocks(chosenDesigns.map { design ->
            val selection = selectionFor(design.id)
            CreamLibraryLogic.styledComponent(design, CreamLibraryLogic.toneById(selection.toneId), selection.style)
        })
    }

    Box(Modifier.fillMaxSize().background(PageBg)) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 118.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            item(span = { GridItemSpan(2) }) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            Modifier.size(44.dp).clip(RoundedCornerShape(14.dp)).background(Ink)
                                .clickable { onOpenDrawer() },
                            contentAlignment = Alignment.Center,
                        ) { Text("T", color = CardBg, fontWeight = FontWeight.Bold, fontSize = 20.sp) }
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text("Biblioteca", color = Ink, fontSize = 27.sp, fontWeight = FontWeight.Bold)
                            Text(
                                "${designs.size} diseños · ${counts.size} categorías",
                                color = Muted, fontSize = 13.sp,
                            )
                        }
                        Box {
                            Surface(shape = CircleShape, color = CardBg, shadowElevation = 2.dp) {
                                IconButton(onClick = { filtersOpen = true }) {
                                    Icon(Icons.Filled.Tune, contentDescription = "Filtros y secciones", tint = Ink)
                                }
                            }
                            DropdownMenu(expanded = filtersOpen, onDismissRequest = { filtersOpen = false }) {
                                DropdownMenuItem(text = { Text("Catálogo clásico") }, onClick = { filtersOpen = false; onOpenLegacy(0) })
                                DropdownMenuItem(text = { Text("Bibliotecario") }, onClick = { filtersOpen = false; onOpenLegacy(3) })
                                DropdownMenuItem(text = { Text("Plantillas") }, onClick = { filtersOpen = false; onOpenLegacy(1) })
                                DropdownMenuItem(text = { Text("Mis piezas") }, onClick = { filtersOpen = false; onOpenLegacy(2) })
                                DropdownMenuItem(text = { Text("Menú principal") }, onClick = { filtersOpen = false; onOpenDrawer() })
                            }
                        }
                    }
                    Spacer(Modifier.height(16.dp))
                    Row(
                        Modifier.fillMaxWidth().clip(RoundedCornerShape(999.dp)).background(Color(0xFFE7DCC4)).padding(4.dp),
                    ) {
                        CreamTab("Bloques", libraryTab == 0, Modifier.weight(1f)) { libraryTab = 0; favoritesOnly = false }
                        CreamTab("Plantillas completas", libraryTab == 1, Modifier.weight(1.6f)) { libraryTab = 1 }
                        CreamTab("★ Favoritos", libraryTab == 2, Modifier.weight(1f)) { libraryTab = 2; favoritesOnly = true }
                    }
                        if (libraryTab != 1) {
                    Spacer(Modifier.height(12.dp))
                    Row(
                        Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        CategoryChip("Todo", designs.size, category == null) { category = null }
                        LibraryCategory.entries.filter { (counts[it] ?: 0) > 0 }.forEach { entry ->
                            CategoryChip(entry.label, counts[entry] ?: 0, category == entry) { category = entry }
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                    OutlinedTextField(
                        value = query,
                        onValueChange = { query = it },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        placeholder = { Text("Buscar en esta categoría", color = Muted) },
                        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null, tint = Muted) },
                        shape = RoundedCornerShape(999.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = CardBg, unfocusedContainerColor = CardBg,
                            focusedBorderColor = Line, unfocusedBorderColor = Line,
                            focusedTextColor = Ink, unfocusedTextColor = Ink,
                        ),
                    )
                        }
                }
            }
            if (libraryTab == 1) { item(span = { GridItemSpan(2) }) { PlantillasCompletasSection(designs.map { it.component }, onUseBlocks) } }
            if (libraryTab != 1 && chosenDesigns.isNotEmpty()) {
                item(span = { GridItemSpan(2) }) {
                    CombinationCard(
                        designs = chosenDesigns,
                        selectionFor = ::selectionFor,
                        onUse = ::useChosen,
                    )
                }
            }
            if (libraryTab != 1 && visible.isEmpty()) {
                item(span = { GridItemSpan(2) }) {
                    Text(
                        if (favoritesOnly) "Todavía no tienes favoritos aquí. Toca la estrella de un diseño."
                        else "Ningún diseño coincide con esa búsqueda.",
                        color = Muted, modifier = Modifier.padding(vertical = 28.dp),
                    )
                }
            }
            items(if (libraryTab == 1) emptyList() else visible, key = { it.id }) { design ->
                val selection = selectionFor(design.id)
                DesignCard(
                    design = design,
                    isFavorite = design.id in favoriteIds,
                    selection = selection,
                    onToggleFavorite = { toggleFavorite(design.id) },
                    onTone = { tone -> updateSelection(design.id) { it.copy(toneId = tone.id) } },
                    onToggleChosen = { updateSelection(design.id) { it.copy(chosen = !it.chosen) } },
                    onOpenDetail = { detailId = design.id },
                )
            }
        }

        // Barra inferior flotante en píldora crema.
        Surface(
            modifier = Modifier.align(Alignment.BottomCenter).padding(16.dp).fillMaxWidth(),
            shape = RoundedCornerShape(999.dp), color = CardBg, shadowElevation = 10.dp,
        ) {
            Row(
                Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                TextButton(onClick = onOpenIdea, contentPadding = PaddingValues(horizontal = 6.dp, vertical = 6.dp)) { // izquierda { { Text("Tu idea", color = Ink, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, maxLines = 1) }
                Text("Tu idea", color = Ink, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, maxLines = 1) }
            // Píldora oscura central de la maqueta: siempre presente, también sin elegidos.
            Surface(shape = RoundedCornerShape(999.dp), color = Ink) {
                Row(
                    Modifier.padding(horizontal = 4.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    TextButton(
                        onClick = { selections = selections.mapValues { it.value.copy(chosen = false) } },
                        enabled = chosenDesigns.isNotEmpty(),
                        contentPadding = PaddingValues(horizontal = 6.dp, vertical = 4.dp),
                    ) {
                        Text(
                            "Cancelar",
                            color = if (chosenDesigns.isEmpty()) Muted else CardBg,
                            fontSize = 12.sp,
                            maxLines = 1,
                        )
                    }
                    Button(
                        onClick = ::useChosen,
                        enabled = chosenDesigns.isNotEmpty(),
                        shape = RoundedCornerShape(999.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Coral,
                            contentColor = Color.White,
                            disabledContainerColor = Color(0xFF4A4438),
                            disabledContentColor = Color(0xFFCFC4AC),
                        ),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 7.dp),
                    ) {
                        Text(
                            "Usar en mi chat (" + chosenDesigns.size + ")",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                        )
                    }
                }
            }
            TextButton(
                onClick = onOpenProjects,
                contentPadding = PaddingValues(horizontal = 6.dp, vertical = 6.dp),
            ) { Text("Proyectos", color = Ink, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, maxLines = 1) }
            }
        }
    }

    val detail = designs.firstOrNull { it.id == detailId }
    if (detail != null) {
        DesignDetailSheet(
            design = detail,
            isFavorite = detail.id in favoriteIds,
            selection = selectionFor(detail.id),
            onDismiss = { detailId = null },
            onToggleFavorite = { toggleFavorite(detail.id) },
            onTone = { tone -> updateSelection(detail.id) { it.copy(toneId = tone.id) } },
            onStyle = { style -> updateSelection(detail.id) { it.copy(style = style) } },
            onUse = {
                val selection = selectionFor(detail.id)
                onUseBlocks(listOf(CreamLibraryLogic.styledComponent(detail, CreamLibraryLogic.toneById(selection.toneId), selection.style)))
            },
        )
    }
}

@Composable
private fun CreamTab(label: String, selected: Boolean, modifier: Modifier, onClick: () -> Unit) {
    Box(
        modifier.clip(RoundedCornerShape(999.dp))
            .background(if (selected) Ink else Color.Transparent)
            .clickable { onClick() }.padding(vertical = 9.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(label, color = if (selected) CardBg else Muted, fontWeight = FontWeight.SemiBold, fontSize = 12.sp, maxLines = 1)
    }
}

@Composable
private fun CategoryChip(label: String, count: Int, selected: Boolean, onClick: () -> Unit) {
    Box(
        Modifier.clip(RoundedCornerShape(999.dp))
            .background(if (selected) Ink else CardBg)
            .border(1.dp, if (selected) Ink else Line, RoundedCornerShape(999.dp))
            .clickable { onClick() }.padding(horizontal = 14.dp, vertical = 8.dp),
    ) {
        Text("$label · $count", color = if (selected) CardBg else Ink, fontSize = 13.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun ToneDots(selectedToneId: String, dotSize: Int, onTone: (BlockTone) -> Unit) {
    // Dos filas (7 + 6) con el diámetro ajustado al ancho: ningún punto se sale de la tarjeta.
    BoxWithConstraints(Modifier.fillMaxWidth()) {
        val fittedDotSize = CreamLibraryLogic.toneDotSizeDp(maxWidth.value, dotSize.toFloat())
        Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
            CreamLibraryLogic.tones.chunked(CreamLibraryLogic.TONE_DOTS_PER_ROW).forEach { rowTones ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(7.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    rowTones.forEach { tone ->
            val selected = tone.id == selectedToneId
            Box(
                Modifier.size(fittedDotSize.dp).clip(CircleShape)
                    .background(Brush.linearGradient(0f to hexColor(tone.swatchStartHex), 0.49f to hexColor(tone.swatchStartHex), 0.51f to hexColor(tone.swatchEndHex), 1f to hexColor(tone.swatchEndHex)))
                    .border(if (selected) 2.dp else 1.dp, if (selected) Ink else Line, CircleShape)
                    .clickable { onTone(tone) },
                contentAlignment = Alignment.Center,
            ) {
                if (selected) Text("✓", color = hexColor(tone.foregroundHex), fontSize = (fittedDotSize / 2).sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
            }
        }
    }

@Composable
private fun DesignCard(
    design: EnrichedDesign,
    isFavorite: Boolean,
    selection: BlockSelection,
    onToggleFavorite: () -> Unit,
    onTone: (BlockTone) -> Unit,
    onToggleChosen: () -> Unit,
    onOpenDetail: () -> Unit,
) {
    val tone = CreamLibraryLogic.toneById(selection.toneId)
    Surface(
        shape = RoundedCornerShape(29.dp), color = CardBg, shadowElevation = 3.dp,
        modifier = Modifier.fillMaxWidth().clickable { onOpenDetail() },
    ) {
        Column(Modifier.padding(10.dp)) {
            Box(
                Modifier.fillMaxWidth().height(118.dp).clip(RoundedCornerShape(21.dp)).background(PreviewBg),
            ) {
                LibraryThumbnail(
                    component = design.component,
                    modifier = Modifier.fillMaxSize(),
                    backgroundHex = CreamLibraryLogic.PREVIEW_BG_HEX,
                    extraCss = CreamLibraryLogic.blockCss(design.component, tone, selection.style),
                    
                )
                Surface(
                    shape = CircleShape, color = CardBg, shadowElevation = 3.dp,
                    modifier = Modifier.align(Alignment.TopEnd).padding(7.dp).size(34.dp)
                        .clickable { onToggleFavorite() },
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            if (isFavorite) Icons.Filled.Star else Icons.Filled.StarBorder,
                            contentDescription = if (isFavorite) "Quitar de favoritos" else "Añadir a favoritos",
                            tint = if (isFavorite) Coral else Muted,
                            modifier = Modifier.size(19.dp),
                        )
                    }
                }
            }
            Spacer(Modifier.height(10.dp))
            Text(
                design.component.name, color = Ink, fontWeight = FontWeight.SemiBold, fontSize = 15.sp,
                maxLines = 2, overflow = TextOverflow.Ellipsis, modifier = Modifier.heightIn(min = 38.dp),
            )
            Text("${design.category.label} · Nuevo", color = Muted, fontSize = 12.sp)
            Spacer(Modifier.height(9.dp))
            ToneDots(selection.toneId, dotSize = 22, onTone = onTone)
            Spacer(Modifier.height(10.dp))
            Button(
                onClick = onToggleChosen,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(999.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (selection.chosen) Coral else Color(0xFFEFE6D2),
                    contentColor = if (selection.chosen) Color.White else Ink,
                ),
                contentPadding = PaddingValues(vertical = 9.dp),
            ) {
                Text(if (selection.chosen) "✓ Elegido" else "+ Elegir bloque", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
private fun CombinationCard(
    designs: List<EnrichedDesign>,
    selectionFor: (String) -> BlockSelection,
    onUse: () -> Unit,
) {
    Surface(shape = RoundedCornerShape(29.dp), color = Ink, shadowElevation = 6.dp, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(18.dp)) {
            Text("Tu combinación", color = CardBg, fontSize = 19.sp, fontWeight = FontWeight.Bold)
            Text("${designs.size} bloque(s) con su color y estilo", color = Color(0xFFCFC4AC), fontSize = 13.sp)
            Spacer(Modifier.height(14.dp))
            // Maqueta tipo teléfono con los bloques apilados.
            Box(
                Modifier.fillMaxWidth().clip(RoundedCornerShape(30.dp)).background(PageBg).padding(12.dp),
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    designs.forEach { design ->
                        val selection = selectionFor(design.id)
                        val tone = CreamLibraryLogic.toneById(selection.toneId)
                        val radius = when (selection.style) {
                            BlockStyle.PASTILLA -> 999.dp
                            BlockStyle.ISLA -> 22.dp
                            BlockStyle.RECTA -> 6.dp
                        }
                        Box(
                            Modifier.fillMaxWidth().clip(RoundedCornerShape(radius))
                                .background(Brush.linearGradient(0f to hexColor(tone.swatchStartHex), 0.49f to hexColor(tone.swatchStartHex), 0.51f to hexColor(tone.swatchEndHex), 1f to hexColor(tone.swatchEndHex)))
                                .padding(horizontal = 16.dp, vertical = 13.dp),
                        ) {
                            Column {
                                LibraryThumbnail(
                                component = design.component,
                                modifier = Modifier.fillMaxWidth().height(76.dp).clip(RoundedCornerShape(radius)).background(PreviewBg),
                                backgroundHex = CreamLibraryLogic.PREVIEW_BG_HEX,
                                extraCss = CreamLibraryLogic.blockCss(design.component, tone, selection.style),
                                
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(design.component.name, color = hexColor(tone.foregroundHex), fontWeight = FontWeight.SemiBold, fontSize = 14.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Text("${design.category.label} · ${tone.label} · ${selection.style.label}", color = hexColor(tone.foregroundHex), fontSize = 11.sp)
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(14.dp))
            Button(
                onClick = onUse, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(999.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Coral, contentColor = Color.White),
                contentPadding = PaddingValues(vertical = 13.dp),
            ) { Text("Usar esta combinación en mi chat", fontWeight = FontWeight.SemiBold) }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DesignDetailSheet(
    design: EnrichedDesign,
    isFavorite: Boolean,
    selection: BlockSelection,
    onDismiss: () -> Unit,
    onToggleFavorite: () -> Unit,
    onTone: (BlockTone) -> Unit,
    onStyle: (BlockStyle) -> Unit,
    onUse: () -> Unit,
) {
    val context = LocalContext.current
    val tone = CreamLibraryLogic.toneById(selection.toneId)
    val code = CreamLibraryLogic.codeSnippet(design, tone, selection.style)
    ModalBottomSheet(onDismissRequest = onDismiss, containerColor = CardBg) {
        Column(
            Modifier.fillMaxWidth().verticalScroll(rememberScrollState())
                .padding(start = 20.dp, end = 20.dp, bottom = 28.dp),
        ) {
            Box(
                Modifier.fillMaxWidth().height(210.dp).clip(RoundedCornerShape(24.dp)).background(PreviewBg),
            ) {
                LibraryThumbnail(
                    component = design.component,
                    modifier = Modifier.fillMaxSize(),
                    
                    backgroundHex = CreamLibraryLogic.PREVIEW_BG_HEX,
                    extraCss = CreamLibraryLogic.blockCss(design.component, tone, selection.style),
                    
                )
                Surface(
                    shape = CircleShape, color = CardBg, shadowElevation = 3.dp,
                    modifier = Modifier.align(Alignment.TopEnd).padding(10.dp).size(40.dp)
                        .clickable { onToggleFavorite() },
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            if (isFavorite) Icons.Filled.Star else Icons.Filled.StarBorder,
                            contentDescription = "Favorito",
                            tint = if (isFavorite) Coral else Muted,
                        )
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
            Text(design.component.name, color = Ink, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text("${design.category.label} · Nuevo · v${design.version}", color = Muted, fontSize = 13.sp)
            if (design.component.description.isNotBlank()) {
                Spacer(Modifier.height(8.dp))
                Text(design.component.description, color = Ink, fontSize = 14.sp)
            }
            Spacer(Modifier.height(18.dp))
            Text("Color del bloque", color = Ink, fontWeight = FontWeight.SemiBold)
            Text("${tone.label}${if (tone.isGradient) " · degradado" else ""} — pinta el bloque, no el fondo", color = Muted, fontSize = 12.sp)
            Spacer(Modifier.height(10.dp))
            ToneDots(selection.toneId, dotSize = 38, onTone = onTone)
            Spacer(Modifier.height(18.dp))
            Text("Estilo", color = Ink, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                BlockStyle.entries.forEach { style ->
                    val selected = style == selection.style
                    Box(
                        Modifier.clip(RoundedCornerShape(999.dp))
                            .background(if (selected) Ink else Color(0xFFEFE6D2))
                            .clickable { onStyle(style) }
                            .padding(horizontal = 18.dp, vertical = 10.dp),
                    ) {
                        Text(style.label, color = if (selected) CardBg else Ink, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                    }
                }
            }
            if (design.tags.isNotEmpty()) {
                Spacer(Modifier.height(18.dp))
                Text("Etiquetas", color = Ink, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(8.dp))
                Row(
                    Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(7.dp),
                ) {
                    design.tags.forEach { tag ->
                        Box(
                            Modifier.clip(RoundedCornerShape(999.dp)).background(Color(0xFFEFE6D2))
                                .padding(horizontal = 12.dp, vertical = 6.dp),
                        ) { Text(tag, color = Ink, fontSize = 12.sp) }
                    }
                }
            }
            Spacer(Modifier.height(18.dp))
            Text("Código", color = Ink, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(8.dp))
            Box(
                Modifier.fillMaxWidth().heightIn(max = 190.dp).clip(RoundedCornerShape(18.dp))
                    .background(Ink).verticalScroll(rememberScrollState()).padding(14.dp),
            ) {
                Text(code, color = Color(0xFFF1EBDF), fontFamily = FontFamily.Monospace, fontSize = 11.sp)
            }
            Spacer(Modifier.height(16.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(
                    onClick = {
                        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        clipboard.setPrimaryClip(ClipData.newPlainText("Bloque TallerUI", code))
                        Toast.makeText(context, "Código copiado", Toast.LENGTH_SHORT).show()
                    },
                    modifier = Modifier.weight(1f), shape = RoundedCornerShape(999.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEFE6D2), contentColor = Ink),
                    contentPadding = PaddingValues(vertical = 13.dp),
                ) { Text("Copiar código", fontWeight = FontWeight.SemiBold) }
                Button(
                    onClick = onUse,
                    modifier = Modifier.weight(1f), shape = RoundedCornerShape(999.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Coral, contentColor = Color.White),
                    contentPadding = PaddingValues(vertical = 13.dp),
                ) { Text("Usar en mi chat", fontWeight = FontWeight.SemiBold) }
            }
        }
    }
}
