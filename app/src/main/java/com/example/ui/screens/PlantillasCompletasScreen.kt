package com.example.ui.screens



import android.content.Context

import androidx.compose.foundation.background

import androidx.compose.foundation.border

import androidx.compose.foundation.clickable

import androidx.compose.foundation.horizontalScroll; import androidx.compose.foundation.verticalScroll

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

import com.example.model.LibraryComponent; import com.example.ui.components.LibraryThumbnail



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



// ---- Paginas con diseno propio por plantilla ----
// Cada tipo de proyecto compone su Inicio/Explorar/Detalle/Perfil/Ajustes/Login
// con bloques distintos (ver templatePageBlocks), no con textos cambiados.
@Composable private fun PageTitle(state: ProjectState, tokens: ProjectTokens, small: String, big: String) { Column { PText(small, state, hex(tokens.muted), 12); PText(big, state, hex(tokens.ink), 24, true) } }
@Composable private fun ChipsRow(state: ProjectState, tokens: ProjectTokens, items: List<String>, selected: Int = 0) { Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) { items.forEachIndexed { i, label -> Box(Modifier.clip(RoundedCornerShape(50)).background(if (i == selected) hex(tokens.accent) else hex(tokens.card)).border(1.dp, hex(tokens.border), RoundedCornerShape(50)).padding(horizontal = 14.dp, vertical = 8.dp)) { PText(label, state, if (i == selected) Color.White else hex(tokens.ink), 13, i == selected) } } } }
@Composable private fun AccentButton(state: ProjectState, tokens: ProjectTokens, label: String, modifier: Modifier = Modifier) { Box(modifier.clip(RoundedCornerShape(tokens.radiusDp.dp)).background(Brush.horizontalGradient(listOf(hex(tokens.accent), hex(tokens.accent2)))).padding(vertical = 14.dp), contentAlignment = Alignment.Center) { PText(label, state, Color.White, 15, true) } }
@Composable private fun SearchBox(state: ProjectState, tokens: ProjectTokens, hint: String) { Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(50)).background(hex(tokens.card)).border(1.dp, hex(tokens.border), RoundedCornerShape(50)).padding(horizontal = 16.dp, vertical = 13.dp), verticalAlignment = Alignment.CenterVertically) { PText("⌕", state, hex(tokens.muted), 16); Spacer(Modifier.width(8.dp)); PText(hint, state, hex(tokens.muted), 14) } }
@Composable private fun Stars(state: ProjectState, tokens: ProjectTokens, rating: String) { PText("★ " + rating, state, hex(tokens.accent), 13, true) }

@Composable private fun BancoInicio(state: ProjectState, tokens: ProjectTokens, selected: PartSlot?, onSelect: (PartSlot) -> Unit) {
 PageTitle(state, tokens, "Hola, Ana · Cuenta •••4821", "Tu dinero")
 Selectable(PartSlot.TARJETA, selected, onSelect) { Box(Modifier.fillMaxWidth().clip(RoundedCornerShape(tokens.radiusDp.dp)).background(Brush.linearGradient(listOf(hex(tokens.accent), hex(tokens.accent2)))).padding(20.dp)) { Column { PText("Saldo disponible", state, Color.White.copy(alpha = 0.85f), 13); PText("€ 4.280,50", state, Color.White, 34, true); Spacer(Modifier.height(10.dp)); Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { PText("IBAN •••• 4821", state, Color.White, 13); PText("▲ 2,4 % este mes", state, Color.White, 13, true) } } } }
 Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) { listOf("↗ Transferir", "▣ Pagar", "＋ Recargar").forEach { label -> ProjectCard(state, tokens, Modifier.weight(1f)) { Column(horizontalAlignment = Alignment.CenterHorizontally) { PText(label.substringBefore(" "), state, hex(tokens.accent), 20, true); PText(label.substringAfter(" "), state, hex(tokens.ink), 13, true) } } } }
 PText("Movimientos recientes", state, hex(tokens.ink), 17, true)
 Selectable(PartSlot.FILA, selected, onSelect) { Column(verticalArrangement = Arrangement.spacedBy(8.dp)) { listOf(Triple("Nómina", "Hoy · Ingreso", "+ € 1.850"), Triple("Mercado Central", "Ayer · Compra", "− € 64,20"), Triple("Luz y agua", "Lunes · Recibo", "− € 58,10")).forEach { m -> ProjectCard(state, tokens) { Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) { Box(Modifier.size(42.dp).clip(CircleShape).background(hex(tokens.accent).copy(alpha = 0.14f)), contentAlignment = Alignment.Center) { PText(m.first.take(1), state, hex(tokens.accent), 16, true) }; Spacer(Modifier.width(12.dp)); Column(Modifier.weight(1f)) { PText(m.first, state, hex(tokens.ink), 15, true); PText(m.second, state, hex(tokens.muted), 12) }; PText(m.third, state, if (m.third.startsWith("+")) hex(tokens.accent) else hex(tokens.ink), 15, true) } } } } }
 ProjectCard(state, tokens) { Column { Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { PText("Gasto del mes", state, hex(tokens.ink), 15, true); PText("€ 612", state, hex(tokens.accent), 15, true) }; Spacer(Modifier.height(12.dp)); Row(Modifier.fillMaxWidth().height(72.dp), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.Bottom) { listOf(0.35f, 0.55f, 0.4f, 0.8f, 0.62f, 1f, 0.48f).forEach { h -> Box(Modifier.weight(1f).fillMaxHeight(h).clip(RoundedCornerShape(topStart = 6.dp, topEnd = 6.dp)).background(hex(tokens.accent).copy(alpha = 0.35f + h * 0.6f))) } }; Spacer(Modifier.height(6.dp)); Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { listOf("L", "M", "X", "J", "V", "S", "D").forEach { PText(it, state, hex(tokens.muted), 11) } } } }
 Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(tokens.radiusDp.dp)).background(hex(tokens.accent).copy(alpha = 0.12f)).padding(14.dp), verticalAlignment = Alignment.CenterVertically) { PText("⛨", state, hex(tokens.accent), 18, true); Spacer(Modifier.width(10.dp)); Column { PText("Tu cuenta está protegida", state, hex(tokens.ink), 14, true); PText("Activa la verificación en dos pasos", state, hex(tokens.muted), 12) } }
}

@Composable private fun ProductGrid(state: ProjectState, tokens: ProjectTokens, products: List<Triple<String, String, String>>) { Column(verticalArrangement = Arrangement.spacedBy(10.dp)) { products.chunked(2).forEach { pair -> Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) { pair.forEach { p -> ProjectCard(state, tokens, Modifier.weight(1f)) { Column { Box(Modifier.fillMaxWidth().height(86.dp).clip(RoundedCornerShape(tokens.radiusDp.dp)).background(Brush.linearGradient(listOf(hex(tokens.accent).copy(alpha = 0.25f), hex(tokens.accent2).copy(alpha = 0.45f)))), contentAlignment = Alignment.Center) { PText(p.first.take(1), state, hex(tokens.accent), 30, true) }; Spacer(Modifier.height(8.dp)); PText(p.first, state, hex(tokens.ink), 14, true); Stars(state, tokens, p.third); PText(p.second, state, hex(tokens.accent), 16, true) } } }; if (pair.size == 1) Spacer(Modifier.weight(1f)) } } } }
@Composable private fun TiendaInicio(state: ProjectState, tokens: ProjectTokens, selected: PartSlot?, onSelect: (PartSlot) -> Unit) {
 Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) { PageTitle(state, tokens, "Envío gratis hoy", "Tienda Nova"); Box(Modifier.clip(CircleShape).background(hex(tokens.accent)).padding(horizontal = 12.dp, vertical = 8.dp)) { PText("🛒 2", state, Color.White, 14, true) } }
 SearchBox(state, tokens, "Buscar productos…")
 Selectable(PartSlot.TARJETA, selected, onSelect) { Box(Modifier.fillMaxWidth().clip(RoundedCornerShape(tokens.radiusDp.dp)).background(Brush.horizontalGradient(listOf(hex(tokens.accent), hex(tokens.accent2)))).padding(20.dp)) { Column { PText("OFERTA DE LA SEMANA", state, Color.White.copy(alpha = 0.85f), 12, true); PText("Hasta −40 % en audio", state, Color.White, 24, true); Spacer(Modifier.height(10.dp)); Box(Modifier.clip(RoundedCornerShape(50)).background(Color.White).padding(horizontal = 16.dp, vertical = 8.dp)) { PText("Comprar ahora", state, hex(tokens.accent), 13, true) } } } }
 ChipsRow(state, tokens, listOf("Todo", "Audio", "Hogar", "Deporte", "Belleza"))
 PText("Destacados", state, hex(tokens.ink), 17, true)
 Selectable(PartSlot.FILA, selected, onSelect) { ProductGrid(state, tokens, listOf(Triple("Auriculares Pro", "€ 79", "4,8"), Triple("Mochila urbana", "€ 45", "4,6"), Triple("Reloj activo", "€ 129", "4,9"), Triple("Lámpara cálida", "€ 34", "4,5"))) }
}

@Composable private fun DoctorRows(state: ProjectState, tokens: ProjectTokens) { Column(verticalArrangement = Arrangement.spacedBy(8.dp)) { listOf(Triple("Dra. Marta Ruiz", "Cardiología", "4,9"), Triple("Dr. Luis Peña", "Pediatría", "4,8"), Triple("Dra. Sofía Gil", "Dermatología", "4,7")).forEach { d -> ProjectCard(state, tokens) { Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) { Box(Modifier.size(48.dp).clip(CircleShape).background(hex(tokens.accent).copy(alpha = 0.16f)), contentAlignment = Alignment.Center) { PText(d.first.removePrefix("Dra. ").removePrefix("Dr. ").take(1), state, hex(tokens.accent), 18, true) }; Spacer(Modifier.width(12.dp)); Column(Modifier.weight(1f)) { PText(d.first, state, hex(tokens.ink), 15, true); PText(d.second, state, hex(tokens.muted), 12) }; Stars(state, tokens, d.third) } } } } }
@Composable private fun SaludInicio(state: ProjectState, tokens: ProjectTokens, selected: PartSlot?, onSelect: (PartSlot) -> Unit) {
 PageTitle(state, tokens, "Buenos días, Ana", "Tu salud")
 Selectable(PartSlot.TARJETA, selected, onSelect) { ProjectCard(state, tokens) { Column { PText("PRÓXIMA CITA", state, hex(tokens.accent), 12, true); Spacer(Modifier.height(8.dp)); Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) { Box(Modifier.size(56.dp).clip(CircleShape).background(Brush.linearGradient(listOf(hex(tokens.accent), hex(tokens.accent2)))), contentAlignment = Alignment.Center) { PText("M", state, Color.White, 22, true) }; Spacer(Modifier.width(12.dp)); Column(Modifier.weight(1f)) { PText("Dra. Marta Ruiz", state, hex(tokens.ink), 17, true); PText("Cardiología · Revisión anual", state, hex(tokens.muted), 13) } }; Spacer(Modifier.height(14.dp)); Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) { Box(Modifier.weight(1f).clip(RoundedCornerShape(tokens.radiusDp.dp)).background(hex(tokens.accent).copy(alpha = 0.12f)).padding(12.dp)) { Column { PText("Mañana", state, hex(tokens.muted), 12); PText("10:30", state, hex(tokens.ink), 18, true) } }; AccentButton(state, tokens, "Confirmar cita", Modifier.weight(1f)) } } } }
 Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) { listOf("L 15", "M 16", "X 17", "J 18", "V 19", "S 20", "D 21").forEachIndexed { i, day -> Box(Modifier.weight(1f).clip(RoundedCornerShape(tokens.radiusDp.dp)).background(if (i == 2) hex(tokens.accent) else hex(tokens.card)).border(1.dp, hex(tokens.border), RoundedCornerShape(tokens.radiusDp.dp)).padding(vertical = 10.dp), contentAlignment = Alignment.Center) { PText(day, state, if (i == 2) Color.White else hex(tokens.ink), 12, i == 2) } } }
 Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) { listOf("＋ Reservar", "▤ Recetas", "⚗ Exámenes").forEach { label -> ProjectCard(state, tokens, Modifier.weight(1f)) { Column(horizontalAlignment = Alignment.CenterHorizontally) { PText(label.substringBefore(" "), state, hex(tokens.accent), 20, true); PText(label.substringAfter(" "), state, hex(tokens.ink), 13, true) } } } }
 PText("Tus constantes", state, hex(tokens.ink), 17, true)
 Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) { listOf(Triple("Pasos", "8.420", "de 10.000"), Triple("Sueño", "7 h 20", "anoche"), Triple("Ritmo", "68 ppm", "en reposo")).forEach { v -> ProjectCard(state, tokens, Modifier.weight(1f)) { Column { PText(v.first, state, hex(tokens.muted), 12); PText(v.second, state, hex(tokens.ink), 17, true); PText(v.third, state, hex(tokens.muted), 11) } } } }
 PText("Médicos cerca de ti", state, hex(tokens.ink), 17, true)
 Selectable(PartSlot.FILA, selected, onSelect) { DoctorRows(state, tokens) }
}

@Composable private fun AlbumGrid(state: ProjectState, tokens: ProjectTokens, albums: List<Pair<String, String>>) { Column(verticalArrangement = Arrangement.spacedBy(10.dp)) { albums.chunked(3).forEach { row -> Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) { row.forEach { a -> Column(Modifier.weight(1f)) { Box(Modifier.fillMaxWidth().height(84.dp).clip(RoundedCornerShape(tokens.radiusDp.dp)).background(Brush.linearGradient(listOf(hex(tokens.accent), hex(tokens.accent2)))), contentAlignment = Alignment.Center) { PText("♪", state, Color.White, 30, true) }; Spacer(Modifier.height(6.dp)); PText(a.first, state, hex(tokens.ink), 13, true); PText(a.second, state, hex(tokens.muted), 11) } } } } } }
@Composable private fun MiniPlayer(state: ProjectState, tokens: ProjectTokens) { Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(tokens.radiusDp.dp)).background(hex(tokens.ink)).padding(12.dp), verticalAlignment = Alignment.CenterVertically) { Box(Modifier.size(44.dp).clip(RoundedCornerShape(10.dp)).background(Brush.linearGradient(listOf(hex(tokens.accent), hex(tokens.accent2)))), contentAlignment = Alignment.Center) { PText("♪", state, Color.White, 20, true) }; Spacer(Modifier.width(10.dp)); Column(Modifier.weight(1f)) { PText("Luna de papel", state, Color.White, 14, true); PText("Nora Vidal", state, Color.White.copy(alpha = 0.7f), 12) }; PText("⏮  ⏸  ⏭", state, Color.White, 16, true) } }
@Composable private fun MusicaInicio(state: ProjectState, tokens: ProjectTokens, selected: PartSlot?, onSelect: (PartSlot) -> Unit) {
 PageTitle(state, tokens, "Buenas noches", "Tu música")
 Selectable(PartSlot.TARJETA, selected, onSelect) { Box(Modifier.fillMaxWidth().clip(RoundedCornerShape(tokens.radiusDp.dp)).background(Brush.linearGradient(listOf(hex(tokens.accent), hex(tokens.accent2)))).padding(20.dp)) { Column(horizontalAlignment = Alignment.CenterHorizontally) { Box(Modifier.size(132.dp).clip(RoundedCornerShape(tokens.radiusDp.dp)).background(Color.White.copy(alpha = 0.22f)), contentAlignment = Alignment.Center) { PText("♪", state, Color.White, 56, true) }; Spacer(Modifier.height(14.dp)); PText("Luna de papel", state, Color.White, 22, true); PText("Nora Vidal · Álbum Aurora", state, Color.White.copy(alpha = 0.85f), 13); Spacer(Modifier.height(14.dp)); Box(Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(50)).background(Color.White.copy(alpha = 0.35f))) { Box(Modifier.fillMaxWidth(0.42f).fillMaxHeight().clip(RoundedCornerShape(50)).background(Color.White)) }; Spacer(Modifier.height(6.dp)); Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { PText("1:24", state, Color.White, 12); PText("3:18", state, Color.White, 12) }; PText("⏮    ⏸    ⏭", state, Color.White, 24, true) } } }
 PText("Tu lista de hoy", state, hex(tokens.ink), 17, true)
 Selectable(PartSlot.FILA, selected, onSelect) { Column(verticalArrangement = Arrangement.spacedBy(8.dp)) { listOf(Triple("Mar abierto", "Diego Sol", "3:02"), Triple("Ciudad lenta", "Las Brumas", "4:11"), Triple("Vuelo nocturno", "Nora Vidal", "2:47")).forEachIndexed { i, t -> ProjectCard(state, tokens) { Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) { PText((i + 1).toString(), state, hex(tokens.accent), 15, true); Spacer(Modifier.width(12.dp)); Column(Modifier.weight(1f)) { PText(t.first, state, hex(tokens.ink), 15, true); PText(t.second, state, hex(tokens.muted), 12) }; PText(t.third, state, hex(tokens.muted), 13) } } } } }
 PText("Álbumes para ti", state, hex(tokens.ink), 17, true)
 AlbumGrid(state, tokens, listOf("Aurora" to "Nora Vidal", "Marea" to "Diego Sol", "Neón" to "Las Brumas"))
 MiniPlayer(state, tokens)
}

@Composable private fun DishRows(state: ProjectState, tokens: ProjectTokens, dishes: List<Triple<String, String, String>>) { Column(verticalArrangement = Arrangement.spacedBy(10.dp)) { dishes.forEach { d -> ProjectCard(state, tokens) { Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) { Box(Modifier.size(64.dp).clip(RoundedCornerShape(tokens.radiusDp.dp)).background(Brush.linearGradient(listOf(hex(tokens.accent).copy(alpha = 0.3f), hex(tokens.accent2).copy(alpha = 0.55f)))), contentAlignment = Alignment.Center) { PText("🍽", state, hex(tokens.accent), 24, true) }; Spacer(Modifier.width(12.dp)); Column(Modifier.weight(1f)) { PText(d.first, state, hex(tokens.ink), 15, true); PText(d.second, state, hex(tokens.muted), 12); PText(d.third, state, hex(tokens.accent), 15, true) }; Box(Modifier.size(38.dp).clip(CircleShape).background(hex(tokens.accent)), contentAlignment = Alignment.Center) { PText("+", state, Color.White, 20, true) } } } } } }
@Composable private fun OrderBar(state: ProjectState, tokens: ProjectTokens, label: String = "Ver pedido · 3 platos") { Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(tokens.radiusDp.dp)).background(Brush.horizontalGradient(listOf(hex(tokens.accent), hex(tokens.accent2)))).padding(horizontal = 18.dp, vertical = 16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) { PText(label, state, Color.White, 15, true); PText("€ 28,50", state, Color.White, 16, true) } }
@Composable private fun ComidaInicio(state: ProjectState, tokens: ProjectTokens, selected: PartSlot?, onSelect: (PartSlot) -> Unit) {
 PageTitle(state, tokens, "Entrega en Calle Mayor 12", "¿Qué te apetece?")
 SearchBox(state, tokens, "Buscar restaurantes o platos…")
 Selectable(PartSlot.TARJETA, selected, onSelect) { Box(Modifier.fillMaxWidth().clip(RoundedCornerShape(tokens.radiusDp.dp)).background(Brush.linearGradient(listOf(hex(tokens.accent), hex(tokens.accent2)))).padding(20.dp)) { Column { Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { PText("LA BRASA DE ANA", state, Color.White.copy(alpha = 0.85f), 12, true); PText("★ 4,9", state, Color.White, 13, true) }; PText("Cocina casera en 25 min", state, Color.White, 23, true); PText("Envío gratis en tu primer pedido", state, Color.White.copy(alpha = 0.9f), 13) } } }
 ChipsRow(state, tokens, listOf("Todo", "Pizza", "Sushi", "Tacos", "Ensaladas", "Postres"))
 PText("Platos para ti", state, hex(tokens.ink), 17, true)
 Selectable(PartSlot.FILA, selected, onSelect) { DishRows(state, tokens, listOf(Triple("Pizza margarita", "Tomate, mozzarella y albahaca", "€ 11,50"), Triple("Bol de salmón", "Arroz, aguacate y sésamo", "€ 13,90"))) }
 PText("Lo más pedido", state, hex(tokens.ink), 17, true)
 DishRows(state, tokens, listOf(Triple("Tacos al pastor", "3 uds. · Salsa verde", "€ 9,80")))
 OrderBar(state, tokens)
}

@Composable private fun InicioPage(state: ProjectState, tokens: ProjectTokens, selected: PartSlot?, onSelect: (PartSlot) -> Unit) { when (state.template) { ProjectTemplate.BANCO -> BancoInicio(state, tokens, selected, onSelect); ProjectTemplate.TIENDA -> TiendaInicio(state, tokens, selected, onSelect); ProjectTemplate.SALUD -> SaludInicio(state, tokens, selected, onSelect); ProjectTemplate.MUSICA -> MusicaInicio(state, tokens, selected, onSelect); ProjectTemplate.COMIDA -> ComidaInicio(state, tokens, selected, onSelect) } }

@Composable private fun ExplorarPage(state: ProjectState, tokens: ProjectTokens, selected: PartSlot? = null, onSelect: (PartSlot) -> Unit = {}) { when (state.template) {
 ProjectTemplate.BANCO -> { PageTitle(state, tokens, "Productos y servicios", "Explorar tu banco"); ChipsRow(state, tokens, listOf("Cuentas", "Tarjetas", "Préstamos", "Ahorro")); Selectable(PartSlot.FILA, selected, onSelect) { Column(verticalArrangement = Arrangement.spacedBy(10.dp)) { listOf(Triple("Cuenta Nómina", "Sin comisiones · Tarjeta gratis", "0 €/mes"), Triple("Tarjeta Oro", "1 % de vuelta en compras", "Gratis"), Triple("Préstamo personal", "Hasta € 30.000 · 5,9 % TAE", "Simular"), Triple("Plan de ahorro", "Meta automática cada mes", "+2,1 %")).forEach { p -> ProjectCard(state, tokens) { Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) { Column(Modifier.weight(1f)) { PText(p.first, state, hex(tokens.ink), 16, true); PText(p.second, state, hex(tokens.muted), 13) }; PText(p.third, state, hex(tokens.accent), 14, true) } } } } } }
 ProjectTemplate.TIENDA -> { PageTitle(state, tokens, "Catálogo completo", "Explorar la tienda"); SearchBox(state, tokens, "Buscar en el catálogo…"); ChipsRow(state, tokens, listOf("Todo", "Audio", "Hogar", "Deporte"), 1); Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { PText("128 productos", state, hex(tokens.muted), 13); PText("Ordenar: precio ▾", state, hex(tokens.accent), 13, true) }; Selectable(PartSlot.FILA, selected, onSelect) { ProductGrid(state, tokens, listOf(Triple("Altavoz Mini", "€ 39", "4,7"), Triple("Teclado mecánico", "€ 69", "4,8"), Triple("Silla ergonómica", "€ 149", "4,6"), Triple("Botella térmica", "€ 19", "4,5"))) } }
 ProjectTemplate.SALUD -> { PageTitle(state, tokens, "Encuentra tu especialista", "Explorar salud"); SearchBox(state, tokens, "Buscar médico o especialidad…"); ChipsRow(state, tokens, listOf("Cardiología", "Pediatría", "Dermatología", "Fisio")); PText("Especialidades", state, hex(tokens.ink), 17, true); Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) { listOf("♥ Corazón", "👶 Niños", "✦ Piel").forEach { s -> ProjectCard(state, tokens, Modifier.weight(1f)) { PText(s, state, hex(tokens.ink), 14, true) } } }; PText("Médicos disponibles hoy", state, hex(tokens.ink), 17, true); Selectable(PartSlot.FILA, selected, onSelect) { DoctorRows(state, tokens) } }
 ProjectTemplate.MUSICA -> { PageTitle(state, tokens, "Descubre sonido nuevo", "Explorar música"); SearchBox(state, tokens, "Buscar artistas o álbumes…"); PText("Géneros", state, hex(tokens.ink), 17, true); Column(verticalArrangement = Arrangement.spacedBy(10.dp)) { listOf(listOf("Pop", "Rock", "Jazz"), listOf("Electrónica", "Clásica", "Urbano")).forEach { row -> Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) { row.forEach { g -> Box(Modifier.weight(1f).clip(RoundedCornerShape(tokens.radiusDp.dp)).background(Brush.linearGradient(listOf(hex(tokens.accent), hex(tokens.accent2)))).padding(vertical = 20.dp), contentAlignment = Alignment.Center) { PText(g, state, Color.White, 14, true) } } } } }; PText("Artistas en alza", state, hex(tokens.ink), 17, true); Selectable(PartSlot.FILA, selected, onSelect) { AlbumGrid(state, tokens, listOf("Nora Vidal" to "Pop", "Diego Sol" to "Indie", "Las Brumas" to "Rock")) }; MiniPlayer(state, tokens) }
 ProjectTemplate.COMIDA -> { PageTitle(state, tokens, "Cerca de ti · 32 restaurantes", "Explorar comida"); SearchBox(state, tokens, "Buscar restaurantes…"); ChipsRow(state, tokens, listOf("Abierto ahora", "Envío gratis", "★ 4,5+", "Ofertas")); Selectable(PartSlot.FILA, selected, onSelect) { Column(verticalArrangement = Arrangement.spacedBy(10.dp)) { listOf(Triple("La Brasa de Ana", "Casera · 20-30 min", "★ 4,9"), Triple("Sushi Kai", "Japonesa · 15-25 min", "★ 4,8"), Triple("Taquería Sol", "Mexicana · 10-20 min", "★ 4,7")).forEach { r -> ProjectCard(state, tokens) { Column { Box(Modifier.fillMaxWidth().height(92.dp).clip(RoundedCornerShape(tokens.radiusDp.dp)).background(Brush.linearGradient(listOf(hex(tokens.accent).copy(alpha = 0.35f), hex(tokens.accent2).copy(alpha = 0.6f)))), contentAlignment = Alignment.Center) { PText("🍽", state, hex(tokens.accent), 34, true) }; Spacer(Modifier.height(8.dp)); Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { PText(r.first, state, hex(tokens.ink), 16, true); PText(r.third, state, hex(tokens.accent), 14, true) }; PText(r.second, state, hex(tokens.muted), 13) } } } } } }
} }

@Composable private fun DetallePage(state: ProjectState, tokens: ProjectTokens, selected: PartSlot? = null, onSelect: (PartSlot) -> Unit = {}) { when (state.template) {
 ProjectTemplate.BANCO -> { PageTitle(state, tokens, "Detalle del movimiento", "Mercado Central"); Selectable(PartSlot.TARJETA, selected, onSelect) { ProjectCard(state, tokens) { Column(horizontalAlignment = Alignment.CenterHorizontally) { Box(Modifier.size(60.dp).clip(CircleShape).background(hex(tokens.accent).copy(alpha = 0.14f)), contentAlignment = Alignment.Center) { PText("M", state, hex(tokens.accent), 24, true) }; Spacer(Modifier.height(10.dp)); PText("− € 64,20", state, hex(tokens.ink), 32, true); PText("Compra con tarjeta •••4821", state, hex(tokens.muted), 13) } } }; Column(verticalArrangement = Arrangement.spacedBy(8.dp)) { listOf("Fecha" to "Ayer, 18:42", "Categoría" to "Alimentación", "Saldo tras la compra" to "€ 4.280,50", "Referencia" to "MOV-88412").forEach { r -> ProjectCard(state, tokens) { Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { PText(r.first, state, hex(tokens.muted), 14); PText(r.second, state, hex(tokens.ink), 14, true) } } } }; AccentButton(state, tokens, "Descargar justificante", Modifier.fillMaxWidth()) }
 ProjectTemplate.TIENDA -> { Selectable(PartSlot.TARJETA, selected, onSelect) { Box(Modifier.fillMaxWidth().height(210.dp).clip(RoundedCornerShape(tokens.radiusDp.dp)).background(Brush.linearGradient(listOf(hex(tokens.accent).copy(alpha = 0.3f), hex(tokens.accent2).copy(alpha = 0.6f)))), contentAlignment = Alignment.Center) { PText("🎧", state, hex(tokens.accent), 72, true) } }; Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) { repeat(4) { i -> Box(Modifier.weight(1f).height(52.dp).clip(RoundedCornerShape(tokens.radiusDp.dp)).background(hex(tokens.card)).border(if (i == 0) 2.dp else 1.dp, if (i == 0) hex(tokens.accent) else hex(tokens.border), RoundedCornerShape(tokens.radiusDp.dp)), contentAlignment = Alignment.Center) { PText("🎧", state, hex(tokens.accent), 20, true) } } }; PageTitle(state, tokens, "Audio · En stock", "Auriculares Pro"); Stars(state, tokens, "4,8 · 1.240 reseñas"); PText("Cancelación de ruido, 30 h de batería y carga rápida.", state, hex(tokens.muted), 14); ChipsRow(state, tokens, listOf("Negro", "Blanco", "Azul")); Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) { Column { PText("€ 79", state, hex(tokens.accent), 26, true); PText("antes € 119", state, hex(tokens.muted), 12) }; AccentButton(state, tokens, "Añadir al carrito") } }
 ProjectTemplate.SALUD -> { Selectable(PartSlot.TARJETA, selected, onSelect) { ProjectCard(state, tokens) { Column(horizontalAlignment = Alignment.CenterHorizontally) { Box(Modifier.size(84.dp).clip(CircleShape).background(Brush.linearGradient(listOf(hex(tokens.accent), hex(tokens.accent2)))), contentAlignment = Alignment.Center) { PText("M", state, Color.White, 34, true) }; Spacer(Modifier.height(10.dp)); PText("Dra. Marta Ruiz", state, hex(tokens.ink), 22, true); PText("Cardiología · 12 años de experiencia", state, hex(tokens.muted), 13); Stars(state, tokens, "4,9 · 320 reseñas") } } }; PText("Horarios disponibles", state, hex(tokens.ink), 17, true); ChipsRow(state, tokens, listOf("Hoy 16:00", "Mañana 10:30", "Mañana 12:00", "Viernes 9:00"), 1); ProjectCard(state, tokens) { Column { PText("Clínica Central", state, hex(tokens.ink), 15, true); PText("Calle Mayor 12 · Planta 2 · Videollamada disponible", state, hex(tokens.muted), 13) } }; AccentButton(state, tokens, "Reservar cita", Modifier.fillMaxWidth()) }
 ProjectTemplate.MUSICA -> { Selectable(PartSlot.TARJETA, selected, onSelect) { Column(horizontalAlignment = Alignment.CenterHorizontally) { Box(Modifier.size(190.dp).clip(RoundedCornerShape(tokens.radiusDp.dp)).background(Brush.linearGradient(listOf(hex(tokens.accent), hex(tokens.accent2)))), contentAlignment = Alignment.Center) { PText("♪", state, Color.White, 84, true) }; Spacer(Modifier.height(12.dp)); PText("Aurora", state, hex(tokens.ink), 26, true); PText("Nora Vidal · 2026 · 10 canciones", state, hex(tokens.muted), 13) } }; AccentButton(state, tokens, "▶ Reproducir álbum", Modifier.fillMaxWidth()); Column(verticalArrangement = Arrangement.spacedBy(8.dp)) { listOf(Triple("Amanecer", "Nora Vidal", "3:18"), Triple("Luna de papel", "Nora Vidal", "3:02"), Triple("Mar de cristal", "Nora Vidal", "4:05"), Triple("Final feliz", "Nora Vidal", "2:54")).forEachIndexed { i, t -> ProjectCard(state, tokens) { Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) { PText((i + 1).toString(), state, hex(tokens.accent), 15, true); Spacer(Modifier.width(12.dp)); Column(Modifier.weight(1f)) { PText(t.first, state, hex(tokens.ink), 15, true); PText(t.second, state, hex(tokens.muted), 12) }; PText(t.third, state, hex(tokens.muted), 13) } } } }; MiniPlayer(state, tokens) }
 ProjectTemplate.COMIDA -> { Selectable(PartSlot.TARJETA, selected, onSelect) { Box(Modifier.fillMaxWidth().height(200.dp).clip(RoundedCornerShape(tokens.radiusDp.dp)).background(Brush.linearGradient(listOf(hex(tokens.accent).copy(alpha = 0.35f), hex(tokens.accent2).copy(alpha = 0.65f)))), contentAlignment = Alignment.Center) { PText("🍕", state, hex(tokens.accent), 76, true) } }; PageTitle(state, tokens, "La Brasa de Ana · ★ 4,9", "Pizza margarita"); PText("Tomate natural, mozzarella fresca, albahaca y masa de fermentación lenta.", state, hex(tokens.muted), 14); ChipsRow(state, tokens, listOf("Pequeña", "Mediana", "Familiar"), 1); Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) { PText("Cantidad", state, hex(tokens.ink), 15, true); Row(verticalAlignment = Alignment.CenterVertically) { Box(Modifier.size(38.dp).clip(CircleShape).background(hex(tokens.card)).border(1.dp, hex(tokens.border), CircleShape), contentAlignment = Alignment.Center) { PText("−", state, hex(tokens.ink), 20, true) }; Spacer(Modifier.width(14.dp)); PText("2", state, hex(tokens.ink), 18, true); Spacer(Modifier.width(14.dp)); Box(Modifier.size(38.dp).clip(CircleShape).background(hex(tokens.accent)), contentAlignment = Alignment.Center) { PText("+", state, Color.White, 20, true) } } }; OrderBar(state, tokens, "Añadir al pedido · 2") }
} }

@Composable private fun ProfileHead(state: ProjectState, tokens: ProjectTokens, initial: String, name: String, sub: String) { ProjectCard(state, tokens) { Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) { Box(Modifier.size(62.dp).clip(CircleShape).background(Brush.linearGradient(listOf(hex(tokens.accent), hex(tokens.accent2)))), contentAlignment = Alignment.Center) { PText(initial, state, Color.White, 26, true) }; Spacer(Modifier.width(14.dp)); Column { PText(name, state, hex(tokens.ink), 19, true); PText(sub, state, hex(tokens.muted), 13) } } } }
@Composable private fun MenuRows(state: ProjectState, tokens: ProjectTokens, rows: List<Pair<String, String>>) { Column(verticalArrangement = Arrangement.spacedBy(8.dp)) { rows.forEach { r -> ProjectCard(state, tokens) { Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) { PText(r.first, state, hex(tokens.ink), 15, true); PText(r.second, state, hex(tokens.muted), 13) } } } } }
@Composable private fun PerfilPage(state: ProjectState, tokens: ProjectTokens, selected: PartSlot? = null, onSelect: (PartSlot) -> Unit = {}) { when (state.template) {
 ProjectTemplate.BANCO -> { PageTitle(state, tokens, "Titular de la cuenta", "Mi perfil"); Selectable(PartSlot.TARJETA, selected, onSelect) { ProfileHead(state, tokens, "A", "Ana García", "Cliente desde 2019 · Cuenta •••4821") }; Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) { listOf("Saldo" to "€ 4.280", "Tarjetas" to "2 activas", "Puntos" to "1.240").forEach { s -> ProjectCard(state, tokens, Modifier.weight(1f)) { Column { PText(s.first, state, hex(tokens.muted), 12); PText(s.second, state, hex(tokens.ink), 16, true) } } } }; MenuRows(state, tokens, listOf("Mis tarjetas" to "›", "Domiciliaciones" to "6 activas ›", "Límites de la cuenta" to "›", "Documentos" to "›")) }
 ProjectTemplate.TIENDA -> { PageTitle(state, tokens, "Tu cuenta de compra", "Mi perfil"); Selectable(PartSlot.TARJETA, selected, onSelect) { ProfileHead(state, tokens, "A", "Ana García", "Nivel Oro · 1.240 puntos") }; PText("Mis pedidos", state, hex(tokens.ink), 17, true); MenuRows(state, tokens, listOf("Pedido #8841" to "En reparto ›", "Pedido #8790" to "Entregado ›")); PText("Favoritos", state, hex(tokens.ink), 17, true); ProductGrid(state, tokens, listOf(Triple("Reloj activo", "€ 129", "4,9"), Triple("Mochila urbana", "€ 45", "4,6"))); MenuRows(state, tokens, listOf("Direcciones" to "›", "Métodos de pago" to "›")) }
 ProjectTemplate.SALUD -> { PageTitle(state, tokens, "Tu historia de salud", "Mi perfil"); Selectable(PartSlot.TARJETA, selected, onSelect) { ProfileHead(state, tokens, "A", "Ana García", "Grupo sanguíneo 0+ · 34 años") }; Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) { listOf("Citas" to "3 próximas", "Recetas" to "2 activas", "Exámenes" to "1 nuevo").forEach { s -> ProjectCard(state, tokens, Modifier.weight(1f)) { Column { PText(s.first, state, hex(tokens.muted), 12); PText(s.second, state, hex(tokens.ink), 15, true) } } } }; MenuRows(state, tokens, listOf("Mi historial médico" to "›", "Vacunas" to "Al día ›", "Seguro de salud" to "›", "Contactos de emergencia" to "›")) }
 ProjectTemplate.MUSICA -> { PageTitle(state, tokens, "Tu biblioteca", "Mi perfil"); Selectable(PartSlot.TARJETA, selected, onSelect) { ProfileHead(state, tokens, "A", "Ana García", "Plan Premium · 128 canciones") }; PText("Mis listas", state, hex(tokens.ink), 17, true); MenuRows(state, tokens, listOf("Favoritas" to "42 canciones ›", "Para correr" to "18 canciones ›", "Noche tranquila" to "25 canciones ›")); PText("Escuchado hace poco", state, hex(tokens.ink), 17, true); AlbumGrid(state, tokens, listOf("Aurora" to "Nora Vidal", "Marea" to "Diego Sol", "Neón" to "Las Brumas")); MiniPlayer(state, tokens) }
 ProjectTemplate.COMIDA -> { PageTitle(state, tokens, "Tu cuenta de comida", "Mi perfil"); Selectable(PartSlot.TARJETA, selected, onSelect) { ProfileHead(state, tokens, "A", "Ana García", "Calle Mayor 12 · 340 puntos") }; PText("Pedidos recientes", state, hex(tokens.ink), 17, true); DishRows(state, tokens, listOf(Triple("Pizza margarita", "La Brasa de Ana · Ayer", "€ 11,50"), Triple("Bol de salmón", "Sushi Kai · El lunes", "€ 13,90"))); MenuRows(state, tokens, listOf("Restaurantes favoritos" to "8 ›", "Direcciones de entrega" to "›", "Cupones" to "2 activos ›")); OrderBar(state, tokens, "Repetir último pedido") }
} }

@Composable private fun AjustesPage(state: ProjectState, tokens: ProjectTokens, selected: PartSlot? = null, onSelect: (PartSlot) -> Unit = {}) { val rows = when (state.template) { ProjectTemplate.BANCO -> listOf("Seguridad y acceso" to "Huella activada ›", "Límites de transferencia" to "€ 3.000/día ›", "Avisos de movimientos" to "Activados ›", "Tarjetas bloqueadas" to "Ninguna ›"); ProjectTemplate.TIENDA -> listOf("Direcciones de envío" to "2 guardadas ›", "Métodos de pago" to "Tarjeta •••4821 ›", "Avisos de ofertas" to "Activados ›", "Devoluciones" to "›"); ProjectTemplate.SALUD -> listOf("Recordatorios de citas" to "1 h antes ›", "Datos de salud" to "Sincronizados ›", "Privacidad médica" to "›", "Seguro vinculado" to "›"); ProjectTemplate.MUSICA -> listOf("Calidad de audio" to "Alta ›", "Descargas" to "128 canciones ›", "Reproducción automática" to "Activada ›", "Plan" to "Premium ›"); ProjectTemplate.COMIDA -> listOf("Dirección habitual" to "Calle Mayor 12 ›", "Alergias" to "Sin gluten ›", "Avisos de pedido" to "Activados ›", "Métodos de pago" to "›") }; PageTitle(state, tokens, state.template.label, "Ajustes"); Selectable(PartSlot.FILA, selected, onSelect) { MenuRows(state, tokens, rows) }; ProjectCard(state, tokens) { Column { PText("Apariencia del proyecto", state, hex(tokens.ink), 15, true); PText("Paleta " + state.palette.label + " · Estilo " + state.style.label, state, hex(tokens.muted), 13) } } }
@Composable private fun LoginField(state: ProjectState, tokens: ProjectTokens, label: String, value: String) { Column { PText(label, state, hex(tokens.muted), 12, true); Spacer(Modifier.height(6.dp)); Box(Modifier.fillMaxWidth().clip(RoundedCornerShape(tokens.radiusDp.dp)).background(hex(tokens.card)).border(1.dp, hex(tokens.border), RoundedCornerShape(tokens.radiusDp.dp)).padding(horizontal = 16.dp, vertical = 15.dp)) { PText(value, state, hex(tokens.ink), 15) } } }
@Composable private fun LoginPage(state: ProjectState, tokens: ProjectTokens, selected: PartSlot? = null, onSelect: (PartSlot) -> Unit = {}) { val copy = when (state.template) { ProjectTemplate.BANCO -> Triple("🏦", "Accede a tu banco", "Documento de identidad"); ProjectTemplate.TIENDA -> Triple("🛍", "Hola de nuevo", "Correo electrónico"); ProjectTemplate.SALUD -> Triple("✚", "Tu salud, protegida", "Correo o número de afiliada"); ProjectTemplate.MUSICA -> Triple("♪", "Sigue escuchando", "Correo electrónico"); ProjectTemplate.COMIDA -> Triple("🍽", "Pide en segundos", "Teléfono o correo") }; Column(horizontalAlignment = Alignment.CenterHorizontally) { Box(Modifier.size(76.dp).clip(RoundedCornerShape(tokens.radiusDp.dp)).background(Brush.linearGradient(listOf(hex(tokens.accent), hex(tokens.accent2)))), contentAlignment = Alignment.Center) { PText(copy.first, state, Color.White, 34, true) }; Spacer(Modifier.height(14.dp)); PText(copy.second, state, hex(tokens.ink), 24, true); PText(state.template.label, state, hex(tokens.muted), 14) }; Selectable(PartSlot.TARJETA, selected, onSelect) { Column(verticalArrangement = Arrangement.spacedBy(14.dp)) { LoginField(state, tokens, copy.third, if (state.template == ProjectTemplate.BANCO) "12345678A" else "ana@correo.com"); LoginField(state, tokens, "Contraseña", "••••••••"); if (state.template == ProjectTemplate.BANCO) PText("Acceso con huella disponible", state, hex(tokens.accent), 13, true) } }; AccentButton(state, tokens, when (state.template) { ProjectTemplate.BANCO -> "Entrar de forma segura"; ProjectTemplate.TIENDA -> "Entrar a la tienda"; ProjectTemplate.SALUD -> "Entrar a mi salud"; ProjectTemplate.MUSICA -> "Escuchar ahora"; ProjectTemplate.COMIDA -> "Entrar y pedir" }, Modifier.fillMaxWidth()); PText("¿Olvidaste tu contraseña? · Crear cuenta", state, hex(tokens.muted), 13) }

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

    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(104.dp).clickable { state = applyTemplate(state, tpl); message = "" }) {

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

   Text("Cada miniatura muestra el diseño real de la pieza. Toca una para ponerla en tu proyecto.", fontSize = 13.sp, color = Color(0xFF7A6A58))

   Spacer(Modifier.height(10.dp))

   Column(Modifier.heightIn(max = 560.dp).verticalScroll(rememberScrollState())) { pickerGridRows(alternativesFor(slot, components)).forEach { row -> Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) { row.forEach { comp -> val isCurrent = pickerIsCurrentPart(state, slot, comp.id); Column(Modifier.weight(1f).background(Color.White, RoundedCornerShape(18.dp)).border(if (isCurrent) 2.dp else 1.dp, if (isCurrent) Color(0xFF6C4DF6) else Color(0xFFE7DCC8), RoundedCornerShape(18.dp)).clickable { state = state.withPart(PartChoice(slot, comp.id, comp.name)); message = "${slot.label} reemplazada por ${comp.name}."; selectedSlot = null }.padding(8.dp)) { LibraryThumbnail(component = comp, modifier = Modifier.fillMaxWidth().height(108.dp), cornerRadius = 12.dp, backgroundHex = CreamLibraryLogic.PREVIEW_BG_HEX, extraCss = ":root{--accent:${state.palette.accent};--accent2:${state.palette.accent2};}"); Spacer(Modifier.height(8.dp)); Text(comp.name, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2B2118), maxLines = 2); Text(pickerCategoryLabelEs(comp.category), fontSize = 11.sp, color = Color(0xFF8A7A63)); Text(if (isCurrent) "✓ En tu proyecto" else "Usar", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF6C4DF6)) } }; if (row.size == 1) { Spacer(Modifier.weight(1f)) } }; Spacer(Modifier.height(10.dp)) } }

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

