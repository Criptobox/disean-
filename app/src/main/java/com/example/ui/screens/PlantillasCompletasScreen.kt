package com.example.ui.screens



import android.content.Context

import androidx.compose.foundation.background

import androidx.compose.foundation.border

import androidx.compose.foundation.clickable

import androidx.compose.foundation.horizontalScroll

import androidx.compose.foundation.layout.*

import androidx.compose.foundation.rememberScrollState

import androidx.compose.foundation.shape.CircleShape

import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material3.*

import androidx.compose.runtime.*

import androidx.compose.ui.Alignment

import androidx.compose.ui.Modifier

import androidx.compose.ui.draw.clip

import androidx.compose.ui.draw.shadow
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke

import androidx.compose.ui.graphics.Brush

import androidx.compose.ui.graphics.Color

import androidx.compose.ui.platform.LocalContext

import androidx.compose.ui.text.font.FontFamily

import androidx.compose.ui.text.font.FontWeight

import androidx.compose.ui.text.style.TextAlign

import androidx.compose.ui.unit.dp

import androidx.compose.ui.unit.sp

import com.example.model.LibraryComponent



private fun hex(s: String): Color = Color(android.graphics.Color.parseColor(s))

private fun fontFor(t: ProjectTypography): FontFamily = when (t) { ProjectTypography.REDONDA -> FontFamily.SansSerif; ProjectTypography.CLASICA -> FontFamily.Serif; ProjectTypography.CONDENSADA -> FontFamily.SansSerif; ProjectTypography.MONO -> FontFamily.Monospace }



@Composable private fun PText(text: String, state: ProjectState, color: Color, size: Int, bold: Boolean = false, modifier: Modifier = Modifier) { Text(text, modifier = modifier, color = color, fontSize = size.sp, fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal, fontFamily = fontFor(state.typography), letterSpacing = if (state.typography == ProjectTypography.CONDENSADA) (-0.5).sp else 0.sp) }



@Composable private fun ProjectCard(state: ProjectState, tokens: ProjectTokens, modifier: Modifier = Modifier, onClick: (() -> Unit)? = null, content: @Composable ColumnScope.() -> Unit) {

 val shape = RoundedCornerShape(tokens.radiusDp.dp)

 Box(modifier) {

  if (tokens.hardShadow) Box(Modifier.matchParentSize().offset(x = 5.dp, y = 5.dp).background(Color(0xFF111111), shape))

  Column(Modifier.fillMaxWidth().shadow(tokens.shadowDp.dp, shape).clip(shape).background(hex(tokens.card).copy(alpha = tokens.cardAlpha), shape).then(if (tokens.borderWidthDp > 0) Modifier.border(tokens.borderWidthDp.dp, hex(tokens.border), shape) else Modifier).then(if (onClick != null) Modifier.clickable { onClick() } else Modifier).padding(14.dp), content = content)

 }

}



@Composable private fun Selectable(slot: PartSlot, selected: PartSlot?, onSelect: (PartSlot) -> Unit, content: @Composable () -> Unit) {

 Box(Modifier.fillMaxWidth().then(if (selected == slot) Modifier.dashedCoral().padding(4.dp) else Modifier)) {

  content()

  if (selected == slot) Text("Reemplazar", modifier = Modifier.align(Alignment.TopEnd).background(Color(0xFFFF6B4A), RoundedCornerShape(50)).padding(horizontal = 8.dp, vertical = 2.dp), color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)

 }

}



@Composable private fun InfoRow(state: ProjectState, tokens: ProjectTokens, icon: String, title: String, sub: String, trailing: String = "›", onClick: (() -> Unit)? = null) {

 ProjectCard(state, tokens, Modifier.fillMaxWidth(), onClick) { Row(verticalAlignment = Alignment.CenterVertically) { Box(Modifier.size(38.dp).background(hex(tokens.accent).copy(alpha = 0.16f), CircleShape), contentAlignment = Alignment.Center) { PText(icon, state, hex(tokens.accent), 16, true) }; Spacer(Modifier.width(10.dp)); Column(Modifier.weight(1f)) { PText(title, state, hex(tokens.ink), 14, true); PText(sub, state, hex(tokens.muted), 12) }; PText(trailing, state, hex(tokens.muted), 15, true) } }

}



@Composable private fun BottomBar(state: ProjectState, tokens: ProjectTokens, selected: PartSlot?, onSelect: (PartSlot) -> Unit, onPage: (ProjectPage) -> Unit) {

 val swapped = state.partTitle(PartSlot.BARRA)

 val floating = swapped?.contains("flotante", true) == true || swapped?.contains("isla", true) == true

 val barColor = if (swapped?.contains("grafito", true) == true || swapped?.contains("isla", true) == true) Color(0xFF2B2B2E) else if (swapped?.contains("coral", true) == true) hex(tokens.accent) else hex(tokens.card).copy(alpha = tokens.cardAlpha)

 val fg = if (barColor == hex(tokens.card).copy(alpha = tokens.cardAlpha)) hex(tokens.muted) else Color.White

 Selectable(PartSlot.BARRA, selected, onSelect) {

  Row(Modifier.fillMaxWidth().padding(horizontal = if (floating) 14.dp else 0.dp).shadow(tokens.shadowDp.dp, RoundedCornerShape(if (floating) 28.dp else tokens.radiusDp.dp)).clip(RoundedCornerShape(if (floating) 28.dp else tokens.radiusDp.dp)).background(barColor).clickable { onSelect(PartSlot.BARRA) }.padding(vertical = 10.dp), horizontalArrangement = Arrangement.SpaceAround) {

   listOf("⌂" to ProjectPage.INICIO, "◎" to ProjectPage.EXPLORAR, "♡" to ProjectPage.PERFIL, "⚙" to ProjectPage.AJUSTES).forEach { (icon, page) -> Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clickable { onPage(page) }.padding(horizontal = 8.dp)) { Text(icon, color = if (state.currentPage == page) hex(tokens.accent) else fg, fontSize = 18.sp); PText(page.label, state, if (state.currentPage == page) hex(tokens.accent) else fg, 10, state.currentPage == page) } }

  }

 }

}



@Composable private fun InicioPage(state: ProjectState, tokens: ProjectTokens, selected: PartSlot?, onSelect: (PartSlot) -> Unit) {

 val t = state.template

 Row(verticalAlignment = Alignment.CenterVertically) { Column(Modifier.weight(1f)) { PText(t.greeting, state, hex(tokens.ink), 22, true); PText("
�Qué hacemos hoy?", state, hex(tokens.muted), 13) }; Box(Modifier.size(42.dp).background(hex(tokens.accent), CircleShape), contentAlignment = Alignment.Center) { PText("V", state, Color.White, 18, true) } }

 Spacer(Modifier.height(14.dp))

 Selectable(PartSlot.TARJETA, selected, onSelect) {

  Box(Modifier.fillMaxWidth().shadow(tokens.shadowDp.dp, RoundedCornerShape(tokens.radiusDp.dp)).clip(RoundedCornerShape(tokens.radiusDp.dp)).background(Brush.linearGradient(listOf(hex(tokens.accent), hex(tokens.accent2)))).then(if (tokens.borderWidthDp > 0) Modifier.border(tokens.borderWidthDp.dp, hex(tokens.border), RoundedCornerShape(tokens.radiusDp.dp)) else Modifier).clickable { onSelect(PartSlot.TARJETA) }.padding(18.dp)) { Column { PText(state.partTitle(PartSlot.TARJETA) ?: t.heroTitle, state, Color.White.copy(alpha = 0.9f), 13); PText(t.heroValue, state, Color.White, 30, true); PText(t.heroSub, state, Color.White.copy(alpha = 0.9f), 13) } }

 }

 Spacer(Modifier.height(14.dp))

 Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { t.actions.forEach { a -> Column(horizontalAlignment = Alignment.CenterHorizontally) { Box(Modifier.size(52.dp).background(hex(tokens.card).copy(alpha = tokens.cardAlpha), RoundedCornerShape(tokens.radiusDp.dp)).border(1.dp, hex(tokens.border), RoundedCornerShape(tokens.radiusDp.dp)), contentAlignment = Alignment.Center) { PText("✦", state, hex(tokens.accent), 20, true) }; Spacer(Modifier.height(4.dp)); PText(a, state, hex(tokens.ink), 11) } } }

 Spacer(Modifier.height(14.dp))

 Selectable(PartSlot.FILA, selected, onSelect) { InfoRow(state, tokens, "↗", state.partTitle(PartSlot.FILA) ?: if (t == ProjectTemplate.BANCO) "Pago recibido" else "Compra reciente", if (t == ProjectTemplate.BANCO) "Transferencia de Ana 
� hoy" else "Pedido entregado 
� hoy", if (t == ProjectTemplate.BANCO) "+ $ 25.000" else "Ver") { onSelect(PartSlot.FILA) } }

 Spacer(Modifier.height(10.dp))

 Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) { ProjectCard(state, tokens, Modifier.weight(1f)) { PText("Resumen", state, hex(tokens.muted), 12); PText("12", state, hex(tokens.ink), 22, true); PText("movimientos", state, hex(tokens.muted), 11) }; ProjectCard(state, tokens, Modifier.weight(1f)) { PText("Meta", state, hex(tokens.muted), 12); PText("68%", state, hex(tokens.ink), 22, true); LinearProgressIndicator(progress = { 0.68f }, color = hex(tokens.accent), trackColor = hex(tokens.border)) } }

 Spacer(Modifier.height(10.dp))

 InfoRow(state, tokens, "!", "Aviso importante", "Revisa las novedades de tu cuenta")

}



@Composable private fun ExplorarPage(state: ProjectState, tokens: ProjectTokens) {

 val t = state.template

 PText("Explorar", state, hex(tokens.ink), 24, true); Spacer(Modifier.height(12.dp))

 Box(Modifier.fillMaxWidth().background(hex(tokens.card).copy(alpha = tokens.cardAlpha), RoundedCornerShape(50)).border(1.dp, hex(tokens.border), RoundedCornerShape(50)).padding(horizontal = 16.dp, vertical = 12.dp)) { PText("⌕  Buscar en ${t.short.lowercase()}…", state, hex(tokens.muted), 14) }

 Spacer(Modifier.height(12.dp))

 Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) { t.categories.forEachIndexed { i, c -> Box(Modifier.background(if (i == 0) hex(tokens.accent) else hex(tokens.card).copy(alpha = tokens.cardAlpha), RoundedCornerShape(50)).border(1.dp, hex(tokens.border), RoundedCornerShape(50)).padding(horizontal = 14.dp, vertical = 7.dp)) { PText(c, state, if (i == 0) Color.White else hex(tokens.ink), 13, i == 0) } } }

 Spacer(Modifier.height(14.dp))

 t.products.chunked(2).forEachIndexed { row, pair -> Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) { pair.forEachIndexed { col, name -> val idx = row * 2 + col; ProjectCard(state, tokens, Modifier.weight(1f)) { Box(Modifier.fillMaxWidth().height(74.dp).background(Brush.linearGradient(listOf(hex(tokens.accent).copy(alpha = 0.75f), hex(tokens.accent2))), RoundedCornerShape(tokens.radiusDp.dp)), contentAlignment = Alignment.Center) { PText("✦", state, Color.White, 28, true) }; Spacer(Modifier.height(8.dp)); PText(name, state, hex(tokens.ink), 13, true); PText(t.prices[idx], state, hex(tokens.accent), 13, true) } } }; Spacer(Modifier.height(10.dp)) }

}



@Composable private fun DetallePage(state: ProjectState, tokens: ProjectTokens) {

 val t = state.template

 Box(Modifier.fillMaxWidth().height(190.dp).shadow(tokens.shadowDp.dp, RoundedCornerShape(tokens.radiusDp.dp)).clip(RoundedCornerShape(tokens.radiusDp.dp)).background(Brush.linearGradient(listOf(hex(tokens.accent), hex(tokens.accent2)))), contentAlignment = Alignment.Center) { PText("✦", state, Color.White, 64, true) }

 Spacer(Modifier.height(16.dp)); PText(t.products.first(), state, hex(tokens.ink), 24, true); PText(t.prices.first(), state, hex(tokens.accent), 20, true); Spacer(Modifier.height(6.dp)); PText("Descripción breve del producto, con lo esencial para decidir sin salir de la app.", state, hex(tokens.muted), 14)

 Spacer(Modifier.height(14.dp)); InfoRow(state, tokens, "▣", "Envío a domicilio", "Llega mañana, seguimiento en vivo"); Spacer(Modifier.height(10.dp)); InfoRow(state, tokens, "◉", "Pago al recibir", "Efectivo o tarjeta al entregar")

 Spacer(Modifier.height(16.dp)); Button(onClick = {}, modifier = Modifier.fillMaxWidth().height(54.dp), shape = RoundedCornerShape(tokens.radiusDp.dp), colors = ButtonDefaults.buttonColors(containerColor = hex(tokens.accent))) { PText("Comprar ahora", state, Color.White, 16, true) }

}



@Composable private fun PerfilPage(state: ProjectState, tokens: ProjectTokens) {

 Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) { Box(Modifier.size(84.dp).background(Brush.linearGradient(listOf(hex(tokens.accent), hex(tokens.accent2))), CircleShape), contentAlignment = Alignment.Center) { PText("V", state, Color.White, 36, true) }; Spacer(Modifier.height(10.dp)); PText("Valen Torres", state, hex(tokens.ink), 22, true); PText("valen@correo.com", state, hex(tokens.muted), 13) }

 Spacer(Modifier.height(18.dp))

 listOf("▣" to "Mis pedidos", "♡" to "Favoritos", "◔" to "Notificaciones", "▭" to "Métodos de pago").forEach { (icon, label) -> InfoRow(state, tokens, icon, label, "Ver y gestionar"); Spacer(Modifier.height(10.dp)) }

}



@Composable private fun AjustesPage(state: ProjectState, tokens: ProjectTokens) {

 PText("Ajustes", state, hex(tokens.ink), 24, true); Spacer(Modifier.height(14.dp))

 listOf("Datos de la cuenta", "Seguridad y clave", "Notificaciones", "Idioma y región", "Privacidad", "Ayuda").forEach { label -> InfoRow(state, tokens, "⚙", label, "Configurar"); Spacer(Modifier.height(10.dp)) }

 Spacer(Modifier.height(8.dp)); OutlinedButton(onClick = {}, modifier = Modifier.fillMaxWidth().height(52.dp), shape = RoundedCornerShape(tokens.radiusDp.dp)) { PText("Cerrar sesión", state, hex(tokens.accent), 15, true) }

}



@Composable private fun LoginPage(state: ProjectState, tokens: ProjectTokens) {

 Spacer(Modifier.height(26.dp))

 Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) { Box(Modifier.size(76.dp).background(Brush.linearGradient(listOf(hex(tokens.accent), hex(tokens.accent2))), RoundedCornerShape(tokens.radiusDp.dp)), contentAlignment = Alignment.Center) { PText("✦", state, Color.White, 36, true) }; Spacer(Modifier.height(14.dp)); PText(state.template.short, state, hex(tokens.ink), 26, true); PText("Entra a tu cuenta", state, hex(tokens.muted), 14) }

 Spacer(Modifier.height(26.dp))

 listOf("Correo electrónico" to "valen@correo.com", "Clave" to "••••••••").forEach { (label, value) -> PText(label, state, hex(tokens.ink), 13, true); Spacer(Modifier.height(6.dp)); Box(Modifier.fillMaxWidth().background(hex(tokens.card).copy(alpha = tokens.cardAlpha), RoundedCornerShape(tokens.radiusDp.dp)).border(1.dp, hex(tokens.border), RoundedCornerShape(tokens.radiusDp.dp)).padding(15.dp)) { PText(value, state, hex(tokens.muted), 15) }; Spacer(Modifier.height(14.dp)) }

 Button(onClick = {}, modifier = Modifier.fillMaxWidth().height(54.dp), shape = RoundedCornerShape(tokens.radiusDp.dp), colors = ButtonDefaults.buttonColors(containerColor = hex(tokens.accent))) { PText("Entrar", state, Color.White, 16, true) }

 Spacer(Modifier.height(16.dp)); PText("
�No tienes cuenta? Regístrate", state, hex(tokens.accent), 14, true, Modifier.fillMaxWidth())

}



@Composable fun PlantillasCompletasSection(components: List<LibraryComponent>, onUseBlocks: (List<LibraryComponent>) -> Unit) {

 val context = LocalContext.current

 val prefs = remember { context.getSharedPreferences("tallerui_library", Context.MODE_PRIVATE) }

 var state by remember { mutableStateOf(ProjectState()) }

 var saved by remember { mutableStateOf(deserializeSavedProjects(prefs.getString("saved_projects_v1", null))) }

 var selectedSlot by remember { mutableStateOf<PartSlot?>(null) }

 var message by remember { mutableStateOf("") }

 val tokens = projectTokens(state.style, state.palette, state.corners)

 Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {

  Text("Plantillas completas", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2B2118))

  Text("Apps enteras ya armadas con piezas de tu biblioteca. Cambia el estilo completo, la paleta, la tipografía y las esquinas de una vez.", fontSize = 14.sp, color = Color(0xFF7A6A58))

  Spacer(Modifier.height(16.dp))

  Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(12.dp)) {

   ProjectTemplate.entries.forEach { tpl ->

    val active = tpl == state.template

    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(104.dp).clickable { state = state.copy(template = tpl, currentPage = ProjectPage.INICIO); message = "" }) {

     Box(Modifier.width(88.dp).height(150.dp).shadow(6.dp, RoundedCornerShape(18.dp)).clip(RoundedCornerShape(18.dp)).background(Brush.verticalGradient(listOf(hex(tokens.background), hex(tokens.background2)))).border(if (active) 3.dp else 1.dp, if (active) hex(tokens.accent) else Color(0xFFE8DCC8), RoundedCornerShape(18.dp)).padding(10.dp)) { Column { Box(Modifier.fillMaxWidth().height(42.dp).background(Brush.linearGradient(listOf(hex(tokens.accent), hex(tokens.accent2))), RoundedCornerShape(10.dp))); Spacer(Modifier.height(8.dp)); repeat(3) { Box(Modifier.fillMaxWidth().height(16.dp).background(hex(tokens.card).copy(alpha = tokens.cardAlpha), RoundedCornerShape(8.dp))); Spacer(Modifier.height(6.dp)) }; Spacer(Modifier.weight(1f)); Box(Modifier.fillMaxWidth().height(18.dp).background(hex(tokens.accent).copy(alpha = 0.25f), RoundedCornerShape(50))) } }

     Spacer(Modifier.height(6.dp)); Text(tpl.label, fontSize = 13.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, color = Color(0xFF2B2118)); Text("${ProjectPage.entries.size} páginas", fontSize = 12.sp, color = Color(0xFF7A6A58))

    }

   }

  }

  Spacer(Modifier.height(18.dp))

  Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {

   ProjectPage.entries.forEach { page ->

    val included = page in state.pages

    Box(Modifier.clip(RoundedCornerShape(50)).background(if (state.currentPage == page) hex(tokens.accent) else if (included) Color.White else Color.Transparent).border(1.dp, if (included) hex(tokens.accent) else Color(0xFFB9A88F), RoundedCornerShape(50)).clickable { state = if (included) state.copy(currentPage = page) else state.withPage(page) }.padding(horizontal = 14.dp, vertical = 8.dp)) { Text(if (included) page.label else "+ ${page.label}", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = if (state.currentPage == page) Color.White else Color(0xFF5A4A38)) }

   }

  }

  Spacer(Modifier.height(10.dp))

  LinearProgressIndicator(progress = { state.pages.size / ProjectPage.entries.size.toFloat() }, modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(50)), color = hex(tokens.accent), trackColor = Color(0xFFF0DFC8))

  Spacer(Modifier.height(6.dp)); Text(state.progressLabel(), fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color(0xFF5A4A38))



  Spacer(Modifier.height(16.dp))

  Box(Modifier.fillMaxWidth().background(Color(0xFFFFF1DE), RoundedCornerShape(28.dp)).padding(vertical = 22.dp), contentAlignment = Alignment.Center) {

   Column(Modifier.width(330.dp).shadow(18.dp, RoundedCornerShape(38.dp)).clip(RoundedCornerShape(38.dp)).background(Brush.verticalGradient(listOf(hex(tokens.background), hex(tokens.background2)))).border(2.dp, if (tokens.dark) hex(tokens.accent) else Color(0xFF2B2118), RoundedCornerShape(38.dp)).padding(18.dp)) {

    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { PText("9:41", state, hex(tokens.ink), 12, true); PText("●●●", state, hex(tokens.muted), 10) }

    Spacer(Modifier.height(14.dp))

    when (state.currentPage) {

     ProjectPage.INICIO -> InicioPage(state, tokens, selectedSlot) { selectedSlot = it }

     ProjectPage.EXPLORAR -> ExplorarPage(state, tokens)

     ProjectPage.DETALLE -> DetallePage(state, tokens)

     ProjectPage.PERFIL -> PerfilPage(state, tokens)

     ProjectPage.AJUSTES -> AjustesPage(state, tokens)

     ProjectPage.LOGIN -> LoginPage(state, tokens)

    }

    Spacer(Modifier.height(16.dp))

    BottomBar(state, tokens, selectedSlot, { selectedSlot = it }) { page -> state = if (page in state.pages) state.copy(currentPage = page) else state.withPage(page) }

   }

  }

  Text("Toca la tarjeta, una fila o la barra inferior para reemplazarla por otra pieza de tu biblioteca.", fontSize = 13.sp, color = Color(0xFF7A6A58), modifier = Modifier.padding(top = 10.dp))



  selectedSlot?.let { slot ->

   Spacer(Modifier.height(16.dp))

   Text("Reemplazar: ${slot.label}", fontSize = 17.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2B2118))

   Text("Piezas reales de tu biblioteca, con el estilo y la paleta actuales.", fontSize = 13.sp, color = Color(0xFF7A6A58))

   Spacer(Modifier.height(10.dp))

   alternativesFor(slot, components).forEach { comp ->

    Row(Modifier.fillMaxWidth().background(Color.White, RoundedCornerShape(16.dp)).border(1.dp, Color(0xFFF0DFC8), RoundedCornerShape(16.dp)).clickable { state = state.withPart(PartChoice(slot, comp.id, comp.name)); message = "${slot.label} reemplazada por ${comp.name}."; selectedSlot = null }.padding(14.dp), verticalAlignment = Alignment.CenterVertically) { Box(Modifier.size(42.dp).background(Brush.linearGradient(listOf(hex(tokens.accent), hex(tokens.accent2))), RoundedCornerShape(tokens.radiusDp.dp)), contentAlignment = Alignment.Center) { Text("✦", color = Color.White, fontSize = 18.sp) }; Spacer(Modifier.width(12.dp)); Column(Modifier.weight(1f)) { Text(comp.name, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2B2118)); Text(comp.category, fontSize = 12.sp, color = Color(0xFF7A6A58)) }; Text("Usar", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = hex(tokens.accent)) }

    Spacer(Modifier.height(8.dp))

   }

   TextButton(onClick = { selectedSlot = null }) { Text("Cancelar") }

  }



  SelectorTitle("ESTILO COMPLETO")

  FlowChips(ProjectStyle.entries.map { it.label }, state.style.ordinal) { state = state.copy(style = ProjectStyle.entries[it]) }

  SelectorTitle("PALETA")

  Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(14.dp)) { ProjectPalette.entries.forEach { pal -> Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clickable { state = state.copy(palette = pal) }) { Box(Modifier.size(52.dp).background(Brush.linearGradient(listOf(hex(pal.accent), hex(pal.accent2))), CircleShape).border(if (pal == state.palette) 3.dp else 1.dp, if (pal == state.palette) Color(0xFF2B2118) else Color(0xFFE8DCC8), CircleShape)); Spacer(Modifier.height(4.dp)); Text(pal.label, fontSize = 11.sp, color = Color(0xFF5A4A38)) } } }

  SelectorTitle("TIPOGRAFÍA")

  FlowChips(ProjectTypography.entries.map { it.label }, state.typography.ordinal) { state = state.copy(typography = ProjectTypography.entries[it]) }

  SelectorTitle("ESQUINAS")

  FlowChips(ProjectCorners.entries.map { it.label }, state.corners.ordinal) { state = state.copy(corners = ProjectCorners.entries[it]) }



  Spacer(Modifier.height(20.dp))

  Column(Modifier.fillMaxWidth().background(Color(0xFF241A12), RoundedCornerShape(24.dp)).padding(18.dp)) {

   Text("Resumen del proyecto", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White); Spacer(Modifier.height(10.dp))

   projectSummaryLines(state).forEach { (k, v) -> Row(Modifier.fillMaxWidth().padding(vertical = 3.dp)) { Text(k, modifier = Modifier.width(110.dp), fontSize = 13.sp, color = Color(0xFFCBB99F)); Text(v, modifier = Modifier.weight(1f), fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White) } }

   if (state.parts.isNotEmpty()) { Spacer(Modifier.height(8.dp)); state.parts.values.forEach { Text("${it.slot.label}: ${it.title}", fontSize = 13.sp, color = Color(0xFFFFD9C7)) } }

  }

  if (saved.isNotEmpty()) {

   SelectorTitle("PROYECTOS GUARDADOS")

   Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) { saved.forEach { item -> Box(Modifier.background(Color(0xFFFF6B4A), RoundedCornerShape(50)).clickable { state = item.state; selectedSlot = null; message = "Proyecto ${item.name} abierto." }.padding(horizontal = 14.dp, vertical = 9.dp)) { Text("★ ${item.name}", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White) } } }

  }

  if (message.isNotBlank()) Text(message, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2E7D52), modifier = Modifier.padding(top = 14.dp))

  Spacer(Modifier.height(16.dp))

  Button(onClick = { val item = SavedProject(autoProjectName(state, saved), state); saved = saved + item; prefs.edit().putString("saved_projects_v1", serializeSavedProjects(saved)).apply(); message = "Proyecto guardado: ${item.name}." }, modifier = Modifier.fillMaxWidth().height(56.dp), shape = RoundedCornerShape(18.dp), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2B2118))) { Text("GUARDAR PROYECTO", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color.White) }

  Spacer(Modifier.height(10.dp))

  Button(onClick = { onUseBlocks(listOf(projectReferenceComponent(state, components)) + templateComponents(state.template, components).take(4)) }, modifier = Modifier.fillMaxWidth().height(56.dp), shape = RoundedCornerShape(18.dp), colors = ButtonDefaults.buttonColors(containerColor = hex(tokens.accent))) { Text("USAR EN MI CHAT", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color.White) }

  Spacer(Modifier.height(28.dp))

 }

}



@Composable private fun SelectorTitle(text: String) { Spacer(Modifier.height(20.dp)); Text(text, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color(0xFF7A6A58)); Spacer(Modifier.height(10.dp)) }



@OptIn(ExperimentalLayoutApi::class)

@Composable private fun FlowChips(labels: List<String>, selected: Int, onPick: (Int) -> Unit) {

 FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) { labels.forEachIndexed { i, label -> Box(Modifier.clip(RoundedCornerShape(50)).background(if (i == selected) Color(0xFF2B2118) else Color.White).border(1.dp, Color(0xFFE8DCC8), RoundedCornerShape(50)).clickable { onPick(i) }.padding(horizontal = 15.dp, vertical = 9.dp)) { Text(label, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = if (i == selected) Color.White else Color(0xFF5A4A38)) } } }

}



private fun Modifier.dashedCoral(): Modifier = drawBehind { drawRoundRect(color = Color(0xFFFF6B4A), cornerRadius = CornerRadius(14.dp.toPx()), style = Stroke(width = 2.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(14f, 10f)))) }

