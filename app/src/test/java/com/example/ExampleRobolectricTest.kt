package com.example

import android.content.Context
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performTextReplacement
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.unit.dp
import androidx.test.core.app.ApplicationProvider
import com.example.model.AgentTeamSettings
import com.example.model.AiColorSchemeOption
import com.example.model.AiColorSchemeUiState
import com.example.model.CanvasGridSnapper
import com.example.model.CanvasLayoutBlock
import com.example.model.ComponentDefinition
import com.example.model.ComponentTargetPlatform
import com.example.model.CustomCssProperties
import com.example.model.GridPlacement
import com.example.model.GridSnapAlignment
import com.example.model.LibraryCategory
import com.example.model.LibraryComponent
import com.example.model.PageTemplate
import com.example.model.PageTemplatesCatalog
import com.example.model.PredefinedLayoutCatalog
import com.example.model.StarterLibraryCatalog
import com.example.model.StudioUiState
import com.example.model.WebComponentDefinitionsCatalog
import com.example.model.WebElementKind
import com.example.model.normalizeHexColor
import com.example.ui.components.StudioDestination
import com.example.ui.components.StudioModalDrawerSheet
import com.example.ui.components.VisualLayoutBuilderPane
import com.example.ui.screens.LibraryScreen
import com.example.ui.theme.TallerUITheme
import com.example.viewmodel.StudioWorkspaceState
import kotlinx.coroutines.launch
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("TallerUI", appName)
  }

  @Test
  fun `modal navigation drawer switches between visual editor and component library`() {
    composeTestRule.setContent {
      TallerUITheme {
        var currentDest by remember { mutableStateOf<StudioDestination>(StudioDestination.VisualEditor) }
        val drawerState = rememberDrawerState(initialValue = DrawerValue.Open)
        val scope = rememberCoroutineScope()

        ModalNavigationDrawer(
          drawerState = drawerState,
          drawerContent = {
            StudioModalDrawerSheet(
              currentDest = currentDest,
              workspace = StudioWorkspaceState(),
              settings = AgentTeamSettings(),
              libraryCount = 4,
              projectsCount = 2,
              onSelectDestination = {
                currentDest = it
                scope.launch { drawerState.close() }
              },
              onNewProject = {},
              onCycleThemeMode = {},
              onCloseDrawer = { scope.launch { drawerState.close() } }
            )
          }
        ) {
          Text(text = "ACTIVE_DEST:${currentDest.label}")
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("studio_navigation_drawer_sheet").assertIsDisplayed()
    composeTestRule.onNodeWithTag("drawer_nav_visual_editor").assertIsDisplayed()
    composeTestRule.onNodeWithTag("drawer_nav_library").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithText("ACTIVE_DEST:Biblioteca de Componentes").assertIsDisplayed()
  }

  @Test
  @Config(qualifiers = "w411dp-h915dp-xxhdpi")
  fun `visual layout builder adds, reorders, and removes dragged or tapped elements on central canvas`() {
    composeTestRule.setContent {
      TallerUITheme {
        val blocks = remember { mutableStateListOf<CanvasLayoutBlock>() }
        Box(modifier = Modifier.fillMaxSize()) {
          VisualLayoutBuilderPane(
            blocks = blocks,
            onDropElement = { element ->
              blocks.add(CanvasLayoutBlock(element = element))
            },
            onRemoveBlock = { id ->
              blocks.removeAll { it.instanceId == id }
            },
            onMoveBlock = { index, delta ->
              val target = index + delta
              if (index in blocks.indices && target in blocks.indices) {
                val item = blocks.removeAt(index)
                blocks.add(target, item)
              }
            },
            onClearCanvas = { blocks.clear() },
            onApplyToPreview = {},
            onGenerateWithAi = {},
            modifier = Modifier.fillMaxSize()
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("layout_elements_palette").assertIsDisplayed()
    composeTestRule.onNodeWithTag("visual_layout_canvas").assertIsDisplayed()
    composeTestRule.onNodeWithText("0 bloques").assertIsDisplayed()

    // Drag Navbar from palette down into central canvas
    val canvasBounds = composeTestRule.onNodeWithTag("visual_layout_canvas").fetchSemanticsNode().boundsInRoot
    val navbarNode = composeTestRule.onNodeWithTag("palette_element_navbar")
    val navbarBounds = navbarNode.fetchSemanticsNode().boundsInRoot
    val deltaX = canvasBounds.center.x - navbarBounds.center.x
    val deltaY = canvasBounds.center.y - navbarBounds.center.y

    navbarNode.performTouchInput {
      down(center)
      moveBy(Offset(deltaX * 0.5f, deltaY * 0.5f), delayMillis = 120)
      moveBy(Offset(deltaX * 0.5f, deltaY * 0.5f), delayMillis = 120)
      up()
    }
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithText("1 bloques").assertIsDisplayed()
    composeTestRule.onNodeWithTag("canvas_block_0").assertIsDisplayed()

    // Tap Hero element to add a second block
    composeTestRule.onNodeWithTag("palette_element_hero").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithText("2 bloques").assertIsDisplayed()
    composeTestRule.onNodeWithTag("canvas_block_1").assertIsDisplayed()

    // Move Hero (index 1) up to index 0, then delete index 0 and verify 1 block remains
    composeTestRule.onNodeWithTag("canvas_block_up_1").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("canvas_block_delete_0").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithText("1 bloques").assertIsDisplayed()
  }

  @Test
  @Config(qualifiers = "w411dp-h915dp-xxhdpi")
  fun `navigation drawer renders ComponentDefinition web elements with drag and drop support`() {
    val catalogKinds = WebComponentDefinitionsCatalog.items.map { it.kind }
    assertTrue(catalogKinds.containsAll(listOf(WebElementKind.BUTTON, WebElementKind.TEXT_FIELD, WebElementKind.IMAGE)))

    var draggedDef: ComponentDefinition? = null
    var lastDragPos: Offset? = null
    var endedDrop: ComponentDefinition? = null
    var tappedDef: ComponentDefinition? = null

    composeTestRule.setContent {
      TallerUITheme {
        val drawerState = rememberDrawerState(initialValue = DrawerValue.Open)
        ModalNavigationDrawer(
          drawerState = drawerState,
          drawerContent = {
            StudioModalDrawerSheet(
              currentDest = StudioDestination.VisualEditor,
              workspace = StudioWorkspaceState(),
              settings = AgentTeamSettings(),
              libraryCount = 4,
              projectsCount = 2,
              onSelectDestination = {},
              onNewProject = {},
              onCycleThemeMode = {},
              onCloseDrawer = {},
              onStartDragComponent = { def, pos ->
                draggedDef = def
                lastDragPos = pos
              },
              onDragComponentMove = { pos ->
                lastDragPos = pos
              },
              onEndDragComponent = {
                endedDrop = draggedDef
                draggedDef = null
              },
              onTapComponent = { def ->
                tappedDef = def
              }
            )
          }
        ) {
          Box(modifier = Modifier.fillMaxSize())
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("drawer_web_components_list").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("drawer_component_item_web_button").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("drawer_component_item_web_textfield").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("drawer_component_item_web_image").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("drawer_component_item_web_button").performTouchInput {
      down(center)
      moveBy(Offset(220f, 10f), delayMillis = 120)
      moveBy(Offset(140f, 10f), delayMillis = 120)
      up()
    }
    composeTestRule.waitForIdle()
    assertNotNull(lastDragPos)
    assertEquals("web_button", endedDrop?.id)

    composeTestRule.onNodeWithTag("drawer_component_item_web_image").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    assertEquals("web_image", tappedDef?.id)

    // Toggle to two-column grid view
    composeTestRule.onNodeWithTag("drawer_view_mode_grid").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("drawer_web_components_grid").performScrollTo().assertIsDisplayed()

    val btnBounds = composeTestRule.onNodeWithTag("drawer_component_item_web_button").fetchSemanticsNode().boundsInRoot
    val tfBounds = composeTestRule.onNodeWithTag("drawer_component_item_web_textfield").fetchSemanticsNode().boundsInRoot
    assertTrue("Button and TextField should sit in the same row in 2-column grid", kotlin.math.abs(btnBounds.top - tfBounds.top) < 4f)
    assertTrue("TextField should be to the right of Button in 2-column grid", tfBounds.left > btnBounds.left)

    // Toggle back to list view
    composeTestRule.onNodeWithTag("drawer_view_mode_list").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("drawer_web_components_list").performScrollTo().assertIsDisplayed()
  }

  @Test
  @Config(qualifiers = "w411dp-h915dp-xxhdpi")
  fun `live preview overlay hides grid lines and block handles and exits back to editor`() {
    composeTestRule.setContent {
      TallerUITheme {
        val blocks = remember { mutableStateListOf<CanvasLayoutBlock>() }
        Box(modifier = Modifier.fillMaxSize()) {
          VisualLayoutBuilderPane(
            blocks = blocks,
            onDropElement = { element ->
              blocks.add(CanvasLayoutBlock(element = element))
            },
            onRemoveBlock = { id ->
              blocks.removeAll { it.instanceId == id }
            },
            onMoveBlock = { _, _ -> },
            onClearCanvas = { blocks.clear() },
            onApplyToPreview = {},
            onGenerateWithAi = {},
            modifier = Modifier.fillMaxSize()
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("palette_element_hero").performClick()
    composeTestRule.waitForIdle()

    // Grid lines, palette, and UI handles are present in edit mode
    composeTestRule.onNodeWithTag("layout_elements_palette").assertIsDisplayed()
    composeTestRule.onNodeWithTag("canvas_dot_grid").assertExists()
    composeTestRule.onNodeWithTag("canvas_block_up_0").assertIsDisplayed()
    composeTestRule.onNodeWithTag("canvas_block_delete_0").assertIsDisplayed()

    // Activate Live Preview overlay
    composeTestRule.onNodeWithTag("canvas_live_preview_toggle").performClick()
    composeTestRule.waitForIdle()

    // Browser overlay is displayed and grid lines, palette, and UI handles are hidden
    composeTestRule.onNodeWithTag("visual_live_preview_overlay").assertIsDisplayed()
    composeTestRule.onNodeWithTag("live_preview_address_bar").assertIsDisplayed()
    composeTestRule.onNodeWithTag("sandboxed_webview_preview").assertExists()
    composeTestRule.onNodeWithTag("layout_elements_palette").assertDoesNotExist()
    composeTestRule.onNodeWithTag("canvas_dot_grid").assertDoesNotExist()
    composeTestRule.onNodeWithTag("canvas_block_up_0").assertDoesNotExist()
    composeTestRule.onNodeWithTag("canvas_block_delete_0").assertDoesNotExist()

    // Exit Live Preview overlay back to visual editor
    composeTestRule.onNodeWithTag("live_preview_exit_button").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("visual_live_preview_overlay").assertDoesNotExist()
    composeTestRule.onNodeWithTag("layout_elements_palette").assertIsDisplayed()
    composeTestRule.onNodeWithTag("canvas_dot_grid").assertExists()
    composeTestRule.onNodeWithTag("canvas_block_delete_0").assertIsDisplayed()
  }

  @Test
  @Config(qualifiers = "w411dp-h915dp-xxhdpi")
  fun `export visual layout generates HTML CSS string and opens mock share menu`() {
    val sampleBlocks = listOf(CanvasLayoutBlock(element = PredefinedLayoutCatalog.elements.first()))
    val exported = PredefinedLayoutCatalog.exportCanvasLayoutToHtmlCss(sampleBlocks, "Test Export")
    assertTrue(exported.contains("<!DOCTYPE html>"))
    assertTrue(exported.contains("<style>"))
    assertTrue(exported.contains("fs-layout-nav"))

    composeTestRule.setContent {
      TallerUITheme {
        val blocks = remember { mutableStateListOf<CanvasLayoutBlock>() }
        Box(modifier = Modifier.fillMaxSize()) {
          VisualLayoutBuilderPane(
            blocks = blocks,
            onDropElement = { element ->
              blocks.add(CanvasLayoutBlock(element = element))
            },
            onRemoveBlock = { id ->
              blocks.removeAll { it.instanceId == id }
            },
            onMoveBlock = { _, _ -> },
            onClearCanvas = { blocks.clear() },
            onApplyToPreview = {},
            onGenerateWithAi = {},
            modifier = Modifier.fillMaxSize()
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("palette_element_navbar").performClick()
    composeTestRule.waitForIdle()

    composeTestRule.onNodeWithTag("canvas_export_button").performClick()
    composeTestRule.waitForIdle()

    composeTestRule.onNodeWithTag("canvas_export_share_sheet").assertIsDisplayed()
    composeTestRule.onNodeWithTag("exported_html_css_preview").assertIsDisplayed()
    composeTestRule.onNodeWithTag("mock_share_copy").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("mock_share_feedback").assertIsDisplayed()

    composeTestRule.onNodeWithTag("mock_share_close").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("canvas_export_share_sheet").assertDoesNotExist()
  }

  @Test
  @Config(qualifiers = "w411dp-h915dp-xxhdpi")
  fun `templates section in component library displays full-page layouts and inserts into editor`() {
    val ids = PageTemplatesCatalog.templates.map { it.id }
    assertTrue(ids.containsAll(listOf("landing_page", "portfolio", "dashboard")))

    var insertedTemplate: PageTemplate? = null

    composeTestRule.setContent {
      TallerUITheme {
        LibraryScreen(
          libraryState = StudioUiState.Success(emptyList()),
          onUseInStudio = {},
          onSaveComponent = { _, _, _, _, _, _ -> },
          onDeleteComponent = {},
          onInsertTemplate = { template ->
            insertedTemplate = template
          }
        )
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithContentDescription("Filtros y secciones").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithText("Plantillas").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("library_tab_templates").performClick()
    composeTestRule.waitForIdle()

    composeTestRule.onNodeWithTag("templates_section_list").assertIsDisplayed()
    composeTestRule.onNodeWithTag("template_card_landing_page").assertIsDisplayed()

    // Scroll to Portfolio and Dashboard cards in LazyColumn
    composeTestRule.onNodeWithTag("templates_section_list")
      .performScrollToNode(hasTestTag("template_card_portfolio"))
    composeTestRule.onNodeWithTag("template_card_portfolio").assertIsDisplayed()

    composeTestRule.onNodeWithTag("templates_section_list")
      .performScrollToNode(hasTestTag("template_card_dashboard"))
    composeTestRule.onNodeWithTag("template_card_dashboard").assertIsDisplayed()

    // Open preview dialog for Dashboard and close it
    composeTestRule.onNodeWithTag("template_preview_dashboard").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("template_preview_dialog").assertIsDisplayed()
    composeTestRule.onNodeWithTag("template_dialog_close").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("template_preview_dialog").assertDoesNotExist()

    // Filter to Landing Page and insert directly into editor
    composeTestRule.onNodeWithTag("template_filter_landing").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("template_insert_landing_page").performClick()
    composeTestRule.waitForIdle()

    assertEquals("landing_page", insertedTemplate?.id)
    assertTrue((insertedTemplate?.toCanvasBlocks()?.size ?: 0) >= 5)
    assertTrue(insertedTemplate?.toPreviewBundle()?.htmlCode?.contains("fs-tpl-hero") == true)
  }

  @Test
  @Config(qualifiers = "w411dp-h915dp-xxhdpi")
  fun `collapsible css properties panel edits padding margin and border-radius for selected block`() {
    composeTestRule.setContent {
      TallerUITheme {
        val blocks = remember { mutableStateListOf<CanvasLayoutBlock>() }
        var selectedBlockId by remember { mutableStateOf<String?>(null) }

        Box(modifier = Modifier.fillMaxSize()) {
          VisualLayoutBuilderPane(
            blocks = blocks,
            onDropElement = { element ->
              val added = CanvasLayoutBlock(element = element)
              blocks.add(added)
              selectedBlockId = added.instanceId
            },
            onRemoveBlock = { id -> blocks.removeAll { it.instanceId == id } },
            onMoveBlock = { _, _ -> },
            onClearCanvas = {
              blocks.clear()
              selectedBlockId = null
            },
            onApplyToPreview = {},
            onGenerateWithAi = {},
            selectedBlockId = selectedBlockId,
            onSelectBlock = { selectedBlockId = it },
            onUpdateBlockCss = { id, css ->
              val idx = blocks.indexOfFirst { it.instanceId == id }
              if (idx >= 0) {
                blocks[idx] = blocks[idx].copy(customCss = css)
              }
            },
            modifier = Modifier.fillMaxSize()
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    // Add Navbar and Hero blocks
    composeTestRule.onNodeWithTag("palette_element_navbar").performClick()
    composeTestRule.onNodeWithTag("palette_element_hero").performClick()
    composeTestRule.waitForIdle()

    // Panel starts collapsed
    composeTestRule.onNodeWithTag("css_panel_toggle").assertIsDisplayed()
    composeTestRule.onNodeWithTag("css_panel_content").assertDoesNotExist()

    // Expand panel
    composeTestRule.onNodeWithTag("css_panel_toggle").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("css_panel_content").assertIsDisplayed()
    composeTestRule.onNodeWithTag("css_editing_block_label").assertIsDisplayed()
    composeTestRule.onNodeWithText("Editando: Hero").assertIsDisplayed()

    // Increment padding, margin, and border-radius
    composeTestRule.onNodeWithTag("css_padding_inc").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("css_margin_inc").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("css_radius_inc").performScrollTo().performClick()
    composeTestRule.waitForIdle()

    composeTestRule.onNodeWithTag("css_generated_preview").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithText("padding: 4px; margin: 4px; border-radius: 4px;").assertIsDisplayed()

    // Switch selection to Navbar (#0) and verify independent CSS state
    composeTestRule.onNodeWithTag("canvas_block_0").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithText("Editando: Navbar").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("css_generated_preview").assertDoesNotExist()

    // Add padding to Navbar and verify export contains custom CSS rules
    composeTestRule.onNodeWithTag("css_padding_inc").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("css_reset_button").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("css_generated_preview").assertDoesNotExist()

    // Collapse panel back
    composeTestRule.onNodeWithTag("css_panel_toggle").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("css_panel_content").assertDoesNotExist()

    // Verify model-level CSS export emits custom overrides
    val styledBlock = CanvasLayoutBlock(
      instanceId = "hero1234",
      element = PredefinedLayoutCatalog.elements.first { it.id == "hero" },
      customCss = CustomCssProperties(paddingPx = 24, marginPx = 12, borderRadiusPx = 16)
    )
    val exported = PredefinedLayoutCatalog.exportCanvasLayoutToHtmlCss(listOf(styledBlock))
    assertTrue(exported.contains("fs-custom-hero1234"))
    assertTrue(exported.contains("padding: 24px; margin: 12px; border-radius: 16px;"))
  }

  @Test
  @Config(qualifiers = "w411dp-h915dp-xxhdpi")
  fun `snap to grid aligns dragged components and updates grid controls`() {
    // Verify CanvasGridSnapper math
    assertEquals(32f, CanvasGridSnapper.snapFloat(29f, 16f), 0.001f)
    assertEquals(16, CanvasGridSnapper.snapInt(21, 16))
    assertEquals(Offset(16f, 32f), CanvasGridSnapper.snapOffset(Offset(19f, 27f), 16f, enabled = true))
    assertEquals(Offset(19f, 27f), CanvasGridSnapper.snapOffset(Offset(19f, 27f), 16f, enabled = false))
    assertEquals(GridSnapAlignment.LEFT, CanvasGridSnapper.computeAlignmentForX(20f, 300f))
    assertEquals(GridSnapAlignment.CENTER, CanvasGridSnapper.computeAlignmentForX(150f, 300f))
    assertEquals(GridSnapAlignment.RIGHT, CanvasGridSnapper.computeAlignmentForX(280f, 300f))
    assertEquals(24, CanvasGridSnapper.nextStep(16))
    assertEquals(8, CanvasGridSnapper.nextStep(24))
    assertEquals(16, CanvasGridSnapper.nextStep(8))

    composeTestRule.setContent {
      TallerUITheme {
        val blocks = remember { mutableStateListOf<CanvasLayoutBlock>() }
        var selectedBlockId by remember { mutableStateOf<String?>(null) }
        var snapEnabled by remember { mutableStateOf(true) }
        var gridStepPx by remember { mutableStateOf(CanvasGridSnapper.DEFAULT_GRID_STEP_PX) }

        Box(modifier = Modifier.fillMaxSize()) {
          VisualLayoutBuilderPane(
            blocks = blocks,
            onDropElement = { element ->
              val added = CanvasLayoutBlock(element = element)
              blocks.add(added)
              selectedBlockId = added.instanceId
            },
            onRemoveBlock = { id -> blocks.removeAll { it.instanceId == id } },
            onMoveBlock = { index, delta ->
              val target = index + delta
              if (index in blocks.indices && target in blocks.indices) {
                val item = blocks.removeAt(index)
                blocks.add(target, item)
              }
            },
            onClearCanvas = { blocks.clear() },
            onApplyToPreview = {},
            onGenerateWithAi = {},
            selectedBlockId = selectedBlockId,
            onSelectBlock = { selectedBlockId = it },
            onUpdateBlockCss = { id, css ->
              val idx = blocks.indexOfFirst { it.instanceId == id }
              if (idx >= 0) blocks[idx] = blocks[idx].copy(customCss = css)
            },
            snapToGridEnabled = snapEnabled,
            gridStepPx = gridStepPx,
            onToggleSnapToGrid = { snapEnabled = !snapEnabled },
            onCycleGridStep = { gridStepPx = CanvasGridSnapper.nextStep(gridStepPx) },
            onDropElementAt = { element, insertIdx, placement ->
              val added = CanvasLayoutBlock(element = element, gridPlacement = placement)
              val safeIdx = (insertIdx ?: blocks.size).coerceIn(0, blocks.size)
              blocks.add(safeIdx, added)
              selectedBlockId = added.instanceId
            },
            onMoveAndAlignBlock = { from, to, placement ->
              if (from in blocks.indices) {
                val item = blocks.removeAt(from).copy(gridPlacement = placement)
                val target = to.coerceIn(0, blocks.size)
                blocks.add(target, item)
                selectedBlockId = item.instanceId
              }
            },
            onUpdateBlockPlacement = { id, placement ->
              val idx = blocks.indexOfFirst { it.instanceId == id }
              if (idx >= 0) blocks[idx] = blocks[idx].copy(gridPlacement = placement)
            },
            modifier = Modifier.fillMaxSize()
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("canvas_snap_grid_toggle").assertIsDisplayed()
    composeTestRule.onNodeWithText("Snap ON").assertIsDisplayed()
    composeTestRule.onNodeWithText("Grid 16px").assertIsDisplayed()

    // Toggle snap off and back on, then cycle grid step 16 -> 24 -> 8
    composeTestRule.onNodeWithTag("canvas_snap_grid_toggle").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithText("Snap OFF").assertIsDisplayed()
    composeTestRule.onNodeWithTag("canvas_snap_grid_toggle").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithText("Snap ON").assertIsDisplayed()

    composeTestRule.onNodeWithTag("canvas_grid_step_button").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithText("Grid 24px").assertIsDisplayed()
    composeTestRule.onNodeWithTag("canvas_grid_step_button").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithText("Grid 8px").assertIsDisplayed()

    // Drag Hero from palette onto the right side of the canvas
    val canvasBounds = composeTestRule.onNodeWithTag("visual_layout_canvas").fetchSemanticsNode().boundsInRoot
    val heroNode = composeTestRule.onNodeWithTag("palette_element_hero")
    val heroBounds = heroNode.fetchSemanticsNode().boundsInRoot
    val targetRightX = canvasBounds.right - 24f
    val targetCenterY = canvasBounds.center.y
    val deltaX = targetRightX - heroBounds.center.x
    val deltaY = targetCenterY - heroBounds.center.y

    heroNode.performTouchInput {
      down(center)
      moveBy(Offset(deltaX * 0.5f, deltaY * 0.5f), delayMillis = 120)
      moveBy(Offset(deltaX * 0.5f, deltaY * 0.5f), delayMillis = 120)
      up()
    }
    composeTestRule.waitForIdle()

    composeTestRule.onNodeWithText("1 bloques").assertIsDisplayed()
    composeTestRule.onNodeWithText("grid 8px · Derecha").assertIsDisplayed()

    // Add Navbar and update Hero alignment via collapsible CSS panel
    composeTestRule.onNodeWithTag("palette_element_navbar").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("canvas_block_0").performClick()
    composeTestRule.onNodeWithTag("css_panel_toggle").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("css_align_center").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithText("grid 8px · Centro").assertExists()
    composeTestRule.onNodeWithTag("css_panel_toggle").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithText("grid 8px · Centro").assertIsDisplayed()

    // Verify exported HTML/CSS contains grid alignment styling
    val alignedBlock = CanvasLayoutBlock(
      instanceId = "aligned01",
      element = PredefinedLayoutCatalog.elements.first { it.id == "hero" },
      gridPlacement = GridPlacement(gridStepPx = 8, snappedX = 96, snappedY = 32, alignment = GridSnapAlignment.CENTER)
    )
    val exported = PredefinedLayoutCatalog.exportCanvasLayoutToHtmlCss(listOf(alignedBlock))
    assertTrue(exported.contains("margin-left: auto; margin-right: auto; max-width: 90%;"))
  }

  @Test
  @Config(qualifiers = "w411dp-h915dp-xxhdpi")
  fun `ai color scheme generator generates palettes and applies colors to selected component`() {
    // Verify hex normalization and CustomCssProperties preservation
    assertEquals("#0F172A", normalizeHexColor("0f172a"))
    assertEquals("#AABBCC", normalizeHexColor("#abc"))
    assertEquals("#FF6B2C", normalizeHexColor("invalid"))

    val sampleScheme = AiColorSchemeOption(
      id = "cyber",
      name = "Ciber Neón",
      rationale = "Alto contraste oscuro con acento eléctrico.",
      backgroundHex = "#0B1021",
      surfaceHex = "#141B34",
      textHex = "#F8FAFC",
      accentHex = "#22D3EE",
      borderHex = "#334155"
    )
    val mergedCss = sampleScheme.toCustomCssProperties(CustomCssProperties(paddingPx = 16))
    assertEquals(16, mergedCss.paddingPx)
    assertEquals("#0B1021", mergedCss.backgroundHex)
    assertEquals("#F8FAFC", mergedCss.textColorHex)
    assertEquals("#22D3EE", mergedCss.accentColorHex)
    assertEquals("Ciber Neón", mergedCss.schemeName)

    val styledBlock = CanvasLayoutBlock(
      instanceId = "color01",
      element = PredefinedLayoutCatalog.elements.first { it.id == "hero" },
      customCss = mergedCss
    )
    val exportedHtml = PredefinedLayoutCatalog.exportCanvasLayoutToHtmlCss(listOf(styledBlock))
    assertTrue(exportedHtml.contains("background-color: #0B1021;"))
    assertTrue(exportedHtml.contains("color: #F8FAFC;"))
    assertTrue(exportedHtml.contains("--fs-accent: #22D3EE;"))

    var capturedMood = ""
    composeTestRule.setContent {
      TallerUITheme {
        val blocks = remember { mutableStateListOf<CanvasLayoutBlock>() }
        var selectedBlockId by remember { mutableStateOf<String?>(null) }
        var schemeState by remember { mutableStateOf<AiColorSchemeUiState>(AiColorSchemeUiState.Idle) }

        Box(modifier = Modifier.fillMaxSize()) {
          VisualLayoutBuilderPane(
            blocks = blocks,
            onDropElement = { element ->
              val added = CanvasLayoutBlock(element = element)
              blocks.add(added)
              selectedBlockId = added.instanceId
            },
            onRemoveBlock = { id -> blocks.removeAll { it.instanceId == id } },
            onMoveBlock = { _, _ -> },
            onClearCanvas = { blocks.clear() },
            onApplyToPreview = {},
            onGenerateWithAi = {},
            selectedBlockId = selectedBlockId,
            onSelectBlock = { selectedBlockId = it },
            onUpdateBlockCss = { id, css ->
              val idx = blocks.indexOfFirst { it.instanceId == id }
              if (idx >= 0) blocks[idx] = blocks[idx].copy(customCss = css)
            },
            colorSchemeState = schemeState,
            onGenerateColorSchemes = { mood ->
              capturedMood = mood
              val targetId = selectedBlockId ?: blocks.first().instanceId
              schemeState = if (mood.equals("error", ignoreCase = true)) {
                AiColorSchemeUiState.Error("Fallo de red simulado.")
              } else {
                AiColorSchemeUiState.Success(
                  targetBlockId = targetId,
                  moodPrompt = mood,
                  schemes = listOf(
                    sampleScheme,
                    AiColorSchemeOption(
                      id = "solar",
                      name = "Ámbar Solar",
                      rationale = "Calidez editorial con acento cálido.",
                      backgroundHex = "#1C1410",
                      surfaceHex = "#291D17",
                      textHex = "#FEF3C7",
                      accentHex = "#F59E0B",
                      borderHex = "#78350F"
                    )
                  )
                )
              }
            },
            onApplyColorScheme = { blockId, scheme ->
              val idx = blocks.indexOfFirst { it.instanceId == blockId }
              if (idx >= 0) {
                blocks[idx] = blocks[idx].copy(customCss = scheme.toCustomCssProperties(blocks[idx].customCss))
              }
            },
            onDismissColorSchemeError = { schemeState = AiColorSchemeUiState.Idle },
            modifier = Modifier.fillMaxSize()
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("palette_element_hero").performClick()
    composeTestRule.onNodeWithTag("css_panel_toggle").performClick()
    composeTestRule.waitForIdle()

    // Select a mood chip and trigger AI generation
    composeTestRule.onNodeWithTag("ai_color_mood_chip_neon").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("ai_color_generate_button").performScrollTo().performClick()
    composeTestRule.waitForIdle()

    assertEquals("Neón Tech", capturedMood)
    composeTestRule.onNodeWithTag("ai_color_scheme_card_0").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("ai_color_apply_0").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithText("Aplicado").performScrollTo().assertIsDisplayed()

    // Collapse panel and verify applied theme & background pills appear on the block card
    composeTestRule.onNodeWithTag("css_panel_toggle").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithText("tema: Ciber Neón").assertIsDisplayed()
    composeTestRule.onNodeWithText("bg: #0B1021").assertIsDisplayed()

    // Re-open panel and verify error state + dismiss action
    composeTestRule.onNodeWithTag("css_panel_toggle").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("ai_color_mood_input").performScrollTo().performTextReplacement("error")
    composeTestRule.onNodeWithTag("ai_color_generate_button").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("ai_color_error_banner").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("ai_color_error_dismiss").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("ai_color_error_banner").assertDoesNotExist()
  }

  @Test
  @Config(qualifiers = "w411dp-h915dp-xxhdpi")
  fun `expanded library catalog has at least 10 designs per category and supports search platform filter and canvas insert`() {
    val allStarter = StarterLibraryCatalog.starterComponentsAll
    assertTrue("Expected at least 120 starter components", allStarter.size >= 120)
    assertEquals(allStarter.size, allStarter.map { it.id }.distinct().size)

    LibraryCategory.entries.forEach { category ->
      val count = allStarter.count { it.parsedCategory() == category }
      assertTrue(
        "Category ${category.name} (${category.label}) has only $count designs, expected >= 10",
        count >= 10
      )
    }

    val platforms = allStarter.map { it.targetPlatform }.toSet()
    assertTrue(platforms.containsAll(listOf(ComponentTargetPlatform.WEB, ComponentTargetPlatform.APK, ComponentTargetPlatform.WEB_AND_APK)))

    val templateIds = PageTemplatesCatalog.templates.map { it.id }
    assertTrue(templateIds.containsAll(listOf("apk_mobile_app", "auth_onboarding_apk", "social_community_app")))

    var insertedToCanvas: LibraryComponent? = null

    composeTestRule.setContent {
      TallerUITheme {
        LibraryScreen(
          libraryState = StudioUiState.Success(emptyList()),
          onUseInStudio = {},
          onSaveComponent = { _, _, _, _, _, _ -> },
          onDeleteComponent = {},
          onInsertTemplate = {},
          onInsertToCanvas = { comp ->
            insertedToCanvas = comp
          }
        )
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithContentDescription("Filtros y secciones").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithText("Catálogo clásico").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("library_search_input").assertIsDisplayed()
    composeTestRule.onNodeWithTag("library_platform_apk").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("library_cat_bottom_bars").performScrollTo().performClick()
    composeTestRule.waitForIdle()

    val expectedBottomBarApk = allStarter.first {
      it.parsedCategory() == LibraryCategory.BOTTOM_BARS && it.targetPlatform == ComponentTargetPlatform.APK
    }
    composeTestRule.onNodeWithTag("library_search_input").performTextReplacement(expectedBottomBarApk.name)
    composeTestRule.waitForIdle()

    composeTestRule.onNodeWithTag("library_item_card_${expectedBottomBarApk.id}").assertIsDisplayed()
    composeTestRule.onNodeWithTag("library_to_canvas_${expectedBottomBarApk.id}").performClick()
    composeTestRule.waitForIdle()

    assertEquals(expectedBottomBarApk.id, insertedToCanvas?.id)
    assertEquals(LibraryCategory.BOTTOM_BARS.toLayoutBlockType(), insertedToCanvas?.toLayoutElement()?.type)
  }
}
