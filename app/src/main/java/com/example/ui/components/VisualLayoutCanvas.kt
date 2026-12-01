package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Label
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.DesktopWindows
import androidx.compose.material.icons.filled.DragIndicator
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.GridOff
import androidx.compose.material.icons.filled.GridOn
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Label
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.SaveAlt
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.SmartButton
import androidx.compose.material.icons.filled.TabletMac
import androidx.compose.material.icons.filled.TextFields
import androidx.compose.material.icons.filled.Title
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.ViewAgenda
import androidx.compose.material.icons.filled.ViewModule
import androidx.compose.material.icons.filled.ViewStream
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.WebAsset
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AiColorSchemeOption
import com.example.model.AiColorSchemeUiState
import com.example.model.CanvasGridSnapper
import com.example.model.CanvasLayoutBlock
import com.example.model.CustomCssProperties
import com.example.model.GridPlacement
import com.example.model.GridSnapAlignment
import com.example.model.LayoutBlockType
import com.example.model.PredefinedLayoutCatalog
import com.example.model.PredefinedLayoutElement
import com.example.model.ProjectCategory
import com.example.model.ViewportMode
import com.example.ui.theme.ArchitectAmber
import com.example.ui.theme.DesignerViolet
import com.example.ui.theme.DeveloperCyan
import com.example.ui.theme.ErrorCoral
import com.example.ui.theme.ForgeOrange
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.QaEmerald
import com.example.ui.theme.StudioTheme
import kotlin.math.roundToInt

private data class ActiveDragState(
    val element: PredefinedLayoutElement,
    val pointerPosInRoot: Offset
)

private data class ActiveCanvasBlockDrag(
    val fromIndex: Int,
    val block: CanvasLayoutBlock,
    val pointerPosInRoot: Offset
)

private data class ActiveSnapGuideState(
    val localSnappedOffset: Offset,
    val snappedXCssPx: Int,
    val snappedYCssPx: Int,
    val insertionIndex: Int,
    val alignment: GridSnapAlignment
)

private fun layoutElementIcon(type: LayoutBlockType): ImageVector = when (type) {
    LayoutBlockType.NAVBAR -> Icons.Filled.WebAsset
    LayoutBlockType.HERO -> Icons.Filled.AutoAwesome
    LayoutBlockType.FEATURE_GRID -> Icons.Filled.ViewModule
    LayoutBlockType.KPI_ROW -> Icons.Filled.BarChart
    LayoutBlockType.FORM -> Icons.Filled.EditNote
    LayoutBlockType.CTA_BANNER -> Icons.Filled.ViewAgenda
    LayoutBlockType.FOOTER -> Icons.Filled.ViewStream
    LayoutBlockType.BUTTON -> Icons.Filled.SmartButton
    LayoutBlockType.TEXT_FIELD -> Icons.Filled.TextFields
    LayoutBlockType.IMAGE -> Icons.Filled.Image
    LayoutBlockType.CARD -> Icons.Filled.CreditCard
    LayoutBlockType.BADGE -> Icons.AutoMirrored.Filled.Label
    LayoutBlockType.TYPOGRAPHY -> Icons.Filled.Title
    LayoutBlockType.LOGIN -> Icons.Filled.Lock
    LayoutBlockType.BOTTOM_BAR -> Icons.Filled.ViewStream
    LayoutBlockType.AVATAR -> Icons.Filled.AccountCircle
}

private fun layoutElementAccent(type: LayoutBlockType): Color = when (type) {
    LayoutBlockType.NAVBAR -> DeveloperCyan
    LayoutBlockType.HERO -> ForgeOrange
    LayoutBlockType.FEATURE_GRID -> DesignerViolet
    LayoutBlockType.KPI_ROW -> QaEmerald
    LayoutBlockType.FORM -> ArchitectAmber
    LayoutBlockType.CTA_BANNER -> ForgeOrange
    LayoutBlockType.FOOTER -> DeveloperCyan
    LayoutBlockType.BUTTON -> ForgeOrange
    LayoutBlockType.TEXT_FIELD -> DeveloperCyan
    LayoutBlockType.IMAGE -> DesignerViolet
    LayoutBlockType.CARD -> QaEmerald
    LayoutBlockType.BADGE -> ArchitectAmber
    LayoutBlockType.TYPOGRAPHY -> DesignerViolet
    LayoutBlockType.LOGIN -> ForgeOrange
    LayoutBlockType.BOTTOM_BAR -> DeveloperCyan
    LayoutBlockType.AVATAR -> QaEmerald
}

@Composable
fun VisualLayoutBuilderPane(
    blocks: List<CanvasLayoutBlock>,
    onDropElement: (PredefinedLayoutElement) -> Unit,
    onRemoveBlock: (String) -> Unit,
    onMoveBlock: (Int, Int) -> Unit,
    onClearCanvas: () -> Unit,
    onApplyToPreview: () -> Unit,
    onGenerateWithAi: () -> Unit,
    selectedBlockId: String? = null,
    onSelectBlock: (String) -> Unit = {},
    onUpdateBlockCss: (String, CustomCssProperties) -> Unit = { _, _ -> },
    colorSchemeState: AiColorSchemeUiState = AiColorSchemeUiState.Idle,
    onGenerateColorSchemes: (String) -> Unit = {},
    onApplyColorScheme: (String, AiColorSchemeOption) -> Unit = { _, _ -> },
    onDismissColorSchemeError: () -> Unit = {},
    snapToGridEnabled: Boolean = true,
    gridStepPx: Int = CanvasGridSnapper.DEFAULT_GRID_STEP_PX,
    onToggleSnapToGrid: () -> Unit = {},
    onCycleGridStep: () -> Unit = {},
    onDropElementAt: (PredefinedLayoutElement, Int?, GridPlacement) -> Unit = { el, _, _ -> onDropElement(el) },
    onMoveAndAlignBlock: (Int, Int, GridPlacement) -> Unit = { from, to, _ ->
        if (from != to) onMoveBlock(from, to - from)
    },
    onUpdateBlockPlacement: (String, GridPlacement) -> Unit = { _, _ -> },
    selectedCategory: ProjectCategory = ProjectCategory.LANDING,
    viewportMode: ViewportMode = ViewportMode.DESKTOP,
    onViewportChange: (ViewportMode) -> Unit = {},
    externalDragging: Boolean = false,
    externalHoveringCanvas: Boolean = false,
    onCanvasBoundsChanged: (Rect) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val colors = StudioTheme.colors
    val density = LocalDensity.current
    val paletteElements = remember { PredefinedLayoutCatalog.elements }
    var activeDrag by remember { mutableStateOf<ActiveDragState?>(null) }
    var activeBlockDrag by remember { mutableStateOf<ActiveCanvasBlockDrag?>(null) }
    var rootPosInRoot by remember { mutableStateOf(Offset.Zero) }
    var canvasBoundsInRoot by remember { mutableStateOf(Rect.Zero) }
    var canvasBodyBoundsInRoot by remember { mutableStateOf(Rect.Zero) }
    var isLivePreviewOverlay by rememberSaveable { mutableStateOf(false) }
    var isCssPanelExpanded by rememberSaveable { mutableStateOf(false) }
    var exportedSharePayload by remember { mutableStateOf<String?>(null) }

    val resolvedSelectedBlock = blocks.firstOrNull { it.instanceId == selectedBlockId } ?: blocks.firstOrNull()
    val gridStepScreenPx = with(density) { gridStepPx.dp.toPx() }
    val estimatedSlotHeightPx = with(density) { 126.dp.toPx() }

    BackHandler(enabled = isLivePreviewOverlay) {
        isLivePreviewOverlay = false
    }

    val openExportShareMenu: () -> Unit = {
        exportedSharePayload = PredefinedLayoutCatalog.exportCanvasLayoutToHtmlCss(
            blocks = blocks,
            title = "ForgeStudio · ${selectedCategory.label}"
        )
    }

    val activePointerPos = activeDrag?.pointerPosInRoot ?: activeBlockDrag?.pointerPosInRoot
    val isHoveringCanvas = externalHoveringCanvas ||
        (activePointerPos?.let { canvasBoundsInRoot.contains(it) } == true)
    val isAnyDragging = activeDrag != null || activeBlockDrag != null || externalDragging

    fun computeSnapGuide(ptr: Offset?): ActiveSnapGuideState? {
        if (ptr == null) return null
        val targetRect = if (canvasBodyBoundsInRoot != Rect.Zero) canvasBodyBoundsInRoot else canvasBoundsInRoot
        if (targetRect == Rect.Zero || !canvasBoundsInRoot.contains(ptr)) return null

        val rawLocalX = (ptr.x - targetRect.left).coerceIn(0f, targetRect.width)
        val rawLocalY = (ptr.y - targetRect.top).coerceIn(0f, targetRect.height)
        val snappedLocal = CanvasGridSnapper.snapOffset(
            offset = Offset(rawLocalX, rawLocalY),
            stepPx = gridStepScreenPx,
            enabled = snapToGridEnabled
        )
        val snappedXCss = if (snapToGridEnabled) {
            with(density) { snappedLocal.x.toDp().value.roundToInt() }
                .let { CanvasGridSnapper.snapInt(it, gridStepPx) }
        } else {
            with(density) { rawLocalX.toDp().value.roundToInt() }
        }
        val snappedYCss = if (snapToGridEnabled) {
            with(density) { snappedLocal.y.toDp().value.roundToInt() }
                .let { CanvasGridSnapper.snapInt(it, gridStepPx) }
        } else {
            with(density) { rawLocalY.toDp().value.roundToInt() }
        }
        val alignment = if (snapToGridEnabled) {
            CanvasGridSnapper.computeAlignmentForX(snappedLocal.x, targetRect.width)
        } else {
            GridSnapAlignment.FULL
        }
        val insertionIndex = CanvasGridSnapper.computeInsertionIndex(
            localY = snappedLocal.y,
            blockCount = blocks.size,
            estimatedSlotHeightPx = estimatedSlotHeightPx
        )
        return ActiveSnapGuideState(
            localSnappedOffset = snappedLocal,
            snappedXCssPx = snappedXCss,
            snappedYCssPx = snappedYCss,
            insertionIndex = insertionIndex,
            alignment = alignment
        )
    }

    val activeSnapGuide = remember(
        activePointerPos,
        canvasBodyBoundsInRoot,
        canvasBoundsInRoot,
        snapToGridEnabled,
        gridStepPx,
        gridStepScreenPx,
        blocks.size
    ) {
        computeSnapGuide(activePointerPos)
    }

    val handlePaletteDrop: () -> Unit = {
        val current = activeDrag
        if (current != null && canvasBoundsInRoot.contains(current.pointerPosInRoot)) {
            val guide = computeSnapGuide(current.pointerPosInRoot)
            val placement = GridPlacement(
                gridStepPx = gridStepPx,
                snappedX = guide?.snappedXCssPx ?: 0,
                snappedY = guide?.snappedYCssPx ?: (blocks.size * gridStepPx),
                alignment = guide?.alignment ?: GridSnapAlignment.FULL,
                isSnapped = snapToGridEnabled
            )
            onDropElementAt(current.element, guide?.insertionIndex, placement)
        }
        activeDrag = null
    }

    val handlePaletteTap: (PredefinedLayoutElement) -> Unit = { element ->
        val placement = GridPlacement(
            gridStepPx = gridStepPx,
            snappedX = 0,
            snappedY = blocks.size * gridStepPx,
            alignment = GridSnapAlignment.FULL,
            isSnapped = snapToGridEnabled
        )
        onDropElementAt(element, null, placement)
    }

    val handleBlockDragEnd: () -> Unit = {
        val current = activeBlockDrag
        if (current != null) {
            val guide = computeSnapGuide(current.pointerPosInRoot)
            val targetIdx = guide?.insertionIndex ?: current.fromIndex
            val placement = GridPlacement(
                gridStepPx = gridStepPx,
                snappedX = guide?.snappedXCssPx ?: 0,
                snappedY = guide?.snappedYCssPx ?: (targetIdx * gridStepPx),
                alignment = guide?.alignment ?: current.block.gridPlacement.alignment,
                isSnapped = snapToGridEnabled
            )
            onMoveAndAlignBlock(current.fromIndex, targetIdx, placement)
        }
        activeBlockDrag = null
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .onGloballyPositioned { coords ->
                rootPosInRoot = coords.positionInRoot()
            }
    ) {
        AnimatedContent(
            targetState = isLivePreviewOverlay,
            transitionSpec = { fadeIn() togetherWith fadeOut() },
            label = "visual_editor_live_preview_transition",
            modifier = Modifier.fillMaxSize()
        ) { livePreviewActive ->
            if (livePreviewActive) {
                LivePreviewBrowserOverlay(
                    blocks = blocks,
                    selectedCategory = selectedCategory,
                    viewportMode = viewportMode,
                    onViewportChange = onViewportChange,
                    onExportHtmlCss = openExportShareMenu,
                    onExitLivePreview = { isLivePreviewOverlay = false },
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                    val sideBySide = maxWidth >= 600.dp

                    if (sideBySide) {
                        Row(
                            modifier = Modifier.fillMaxSize(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            PredefinedElementsSidebar(
                                elements = paletteElements,
                                onStartDrag = { el, pos -> activeDrag = ActiveDragState(el, pos) },
                                onDragPosition = { pos ->
                                    activeDrag = activeDrag?.copy(pointerPosInRoot = pos)
                                },
                                onEndDrag = handlePaletteDrop,
                                onCancelDrag = { activeDrag = null },
                                onTapElement = handlePaletteTap,
                                modifier = Modifier
                                    .width(210.dp)
                                    .fillMaxHeight()
                            )

                            CentralLayoutCanvas(
                                blocks = blocks,
                                selectedBlock = resolvedSelectedBlock,
                                isCssPanelExpanded = isCssPanelExpanded,
                                onToggleCssPanel = { isCssPanelExpanded = !isCssPanelExpanded },
                                onSelectBlock = onSelectBlock,
                                onEditBlockCss = { id ->
                                    onSelectBlock(id)
                                    isCssPanelExpanded = true
                                },
                                onUpdateBlockCss = onUpdateBlockCss,
                                onUpdateBlockPlacement = onUpdateBlockPlacement,
                                colorSchemeState = colorSchemeState,
                                onGenerateColorSchemes = onGenerateColorSchemes,
                                onApplyColorScheme = onApplyColorScheme,
                                onDismissColorSchemeError = onDismissColorSchemeError,
                                snapToGridEnabled = snapToGridEnabled,
                                gridStepPx = gridStepPx,
                                onToggleSnapToGrid = onToggleSnapToGrid,
                                onCycleGridStep = onCycleGridStep,
                                activeSnapGuide = activeSnapGuide,
                                activeDraggingBlockId = activeBlockDrag?.block?.instanceId,
                                onStartBlockDrag = { idx, blk, pos ->
                                    onSelectBlock(blk.instanceId)
                                    activeBlockDrag = ActiveCanvasBlockDrag(idx, blk, pos)
                                },
                                onDragBlockMove = { pos ->
                                    activeBlockDrag = activeBlockDrag?.copy(pointerPosInRoot = pos)
                                },
                                onEndBlockDrag = handleBlockDragEnd,
                                onCancelBlockDrag = { activeBlockDrag = null },
                                isDropTargetActive = isHoveringCanvas,
                                isDragging = isAnyDragging,
                                onBoundsChanged = {
                                    canvasBoundsInRoot = it
                                    onCanvasBoundsChanged(it)
                                },
                                onBodyBoundsChanged = { canvasBodyBoundsInRoot = it },
                                onRemoveBlock = onRemoveBlock,
                                onMoveBlock = onMoveBlock,
                                onClearCanvas = onClearCanvas,
                                onApplyToPreview = onApplyToPreview,
                                onGenerateWithAi = onGenerateWithAi,
                                onToggleLivePreview = { isLivePreviewOverlay = true },
                                onExportHtmlCss = openExportShareMenu,
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight()
                            )
                        }
                    } else {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            CompactPredefinedElementsGrid(
                                elements = paletteElements,
                                onStartDrag = { el, pos -> activeDrag = ActiveDragState(el, pos) },
                                onDragPosition = { pos ->
                                    activeDrag = activeDrag?.copy(pointerPosInRoot = pos)
                                },
                                onEndDrag = handlePaletteDrop,
                                onCancelDrag = { activeDrag = null },
                                onTapElement = handlePaletteTap,
                                modifier = Modifier.fillMaxWidth()
                            )

                            CentralLayoutCanvas(
                                blocks = blocks,
                                selectedBlock = resolvedSelectedBlock,
                                isCssPanelExpanded = isCssPanelExpanded,
                                onToggleCssPanel = { isCssPanelExpanded = !isCssPanelExpanded },
                                onSelectBlock = onSelectBlock,
                                onEditBlockCss = { id ->
                                    onSelectBlock(id)
                                    isCssPanelExpanded = true
                                },
                                onUpdateBlockCss = onUpdateBlockCss,
                                onUpdateBlockPlacement = onUpdateBlockPlacement,
                                colorSchemeState = colorSchemeState,
                                onGenerateColorSchemes = onGenerateColorSchemes,
                                onApplyColorScheme = onApplyColorScheme,
                                onDismissColorSchemeError = onDismissColorSchemeError,
                                snapToGridEnabled = snapToGridEnabled,
                                gridStepPx = gridStepPx,
                                onToggleSnapToGrid = onToggleSnapToGrid,
                                onCycleGridStep = onCycleGridStep,
                                activeSnapGuide = activeSnapGuide,
                                activeDraggingBlockId = activeBlockDrag?.block?.instanceId,
                                onStartBlockDrag = { idx, blk, pos ->
                                    onSelectBlock(blk.instanceId)
                                    activeBlockDrag = ActiveCanvasBlockDrag(idx, blk, pos)
                                },
                                onDragBlockMove = { pos ->
                                    activeBlockDrag = activeBlockDrag?.copy(pointerPosInRoot = pos)
                                },
                                onEndBlockDrag = handleBlockDragEnd,
                                onCancelBlockDrag = { activeBlockDrag = null },
                                isDropTargetActive = isHoveringCanvas,
                                isDragging = isAnyDragging,
                                onBoundsChanged = {
                                    canvasBoundsInRoot = it
                                    onCanvasBoundsChanged(it)
                                },
                                onBodyBoundsChanged = { canvasBodyBoundsInRoot = it },
                                onRemoveBlock = onRemoveBlock,
                                onMoveBlock = onMoveBlock,
                                onClearCanvas = onClearCanvas,
                                onApplyToPreview = onApplyToPreview,
                                onGenerateWithAi = onGenerateWithAi,
                                onToggleLivePreview = { isLivePreviewOverlay = true },
                                onExportHtmlCss = openExportShareMenu,
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxWidth()
                            )
                        }
                    }
                }
            }
        }

        // Floating Ghost Preview while dragging (snaps to grid when hovering canvas)
        val ghostElement = activeDrag?.element ?: activeBlockDrag?.block?.element
        val ghostPointer = activePointerPos
        if (ghostElement != null && ghostPointer != null) {
            val ghostWidthPx = with(density) { 154.dp.toPx() }
            val ghostHeightPx = with(density) { 54.dp.toPx() }
            val targetBodyRect = if (canvasBodyBoundsInRoot != Rect.Zero) canvasBodyBoundsInRoot else canvasBoundsInRoot
            val snappedPointerInRoot = if (isHoveringCanvas && snapToGridEnabled && activeSnapGuide != null && targetBodyRect != Rect.Zero) {
                Offset(
                    x = targetBodyRect.left + activeSnapGuide.localSnappedOffset.x,
                    y = targetBodyRect.top + activeSnapGuide.localSnappedOffset.y
                )
            } else {
                ghostPointer
            }
            val localX = (snappedPointerInRoot.x - rootPosInRoot.x - ghostWidthPx / 2f).roundToInt()
            val localY = (snappedPointerInRoot.y - rootPosInRoot.y - ghostHeightPx / 2f).roundToInt()
            val accent = layoutElementAccent(ghostElement.type)

            Surface(
                color = colors.surfaceElevated,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(
                    width = 1.6.dp,
                    color = if (isHoveringCanvas) ForgeOrange else accent
                ),
                shadowElevation = 14.dp,
                modifier = Modifier
                    .offset { IntOffset(localX, localY) }
                    .size(width = 154.dp, height = 54.dp)
                    .testTag("drag_ghost_overlay")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = layoutElementIcon(ghostElement.type),
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(18.dp)
                    )
                    Column {
                        Text(
                            text = ghostElement.title,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = colors.textPrimary,
                            maxLines = 1
                        )
                        val snapSubtitle = when {
                            isHoveringCanvas && snapToGridEnabled && activeSnapGuide != null ->
                                "Snap ${activeSnapGuide.alignment.label} (#${activeSnapGuide.insertionIndex + 1})"
                            isHoveringCanvas -> "Suelta aquí"
                            else -> "Arrastrando..."
                        }
                        Text(
                            text = snapSubtitle,
                            style = MaterialTheme.typography.labelSmall,
                            fontSize = 10.sp,
                            color = if (isHoveringCanvas) ForgeOrange else colors.textSecondary,
                            maxLines = 1
                        )
                    }
                }
            }
        }

        exportedSharePayload?.let { exportedHtmlCss ->
            MockExportShareSheet(
                blockCount = blocks.size,
                exportedHtmlCss = exportedHtmlCss,
                onDismiss = { exportedSharePayload = null }
            )
        }
    }
}

@Composable
private fun CompactPredefinedElementsGrid(
    elements: List<PredefinedLayoutElement>,
    onStartDrag: (PredefinedLayoutElement, Offset) -> Unit,
    onDragPosition: (Offset) -> Unit,
    onEndDrag: () -> Unit,
    onCancelDrag: () -> Unit,
    onTapElement: (PredefinedLayoutElement) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = StudioTheme.colors
    Surface(
        color = colors.surface,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, colors.border),
        modifier = modifier.testTag("layout_elements_palette")
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Elementos predefinidos",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = colors.textPrimary
                )
                Text(
                    text = "Arrastra al lienzo",
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.accentLabel
                )
            }

            elements.chunked(3).forEach { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    rowItems.forEach { element ->
                        DraggablePaletteChip(
                            element = element,
                            onStartDrag = onStartDrag,
                            onDragPosition = onDragPosition,
                            onEndDrag = onEndDrag,
                            onCancelDrag = onCancelDrag,
                            onTapElement = { onTapElement(element) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    repeat(3 - rowItems.size) {
                        Spacer(Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
private fun PredefinedElementsSidebar(
    elements: List<PredefinedLayoutElement>,
    onStartDrag: (PredefinedLayoutElement, Offset) -> Unit,
    onDragPosition: (Offset) -> Unit,
    onEndDrag: () -> Unit,
    onCancelDrag: () -> Unit,
    onTapElement: (PredefinedLayoutElement) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = StudioTheme.colors
    Surface(
        color = colors.surface,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, colors.border),
        modifier = modifier.testTag("layout_elements_palette")
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Elementos",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = colors.textPrimary
            )
            Text(
                text = "Arrastra un bloque al lienzo central",
                style = MaterialTheme.typography.bodySmall,
                color = colors.textSecondary
            )
            elements.forEach { element ->
                DraggablePaletteChip(
                    element = element,
                    onStartDrag = onStartDrag,
                    onDragPosition = onDragPosition,
                    onEndDrag = onEndDrag,
                    onCancelDrag = onCancelDrag,
                    onTapElement = { onTapElement(element) },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun DraggablePaletteChip(
    element: PredefinedLayoutElement,
    onStartDrag: (PredefinedLayoutElement, Offset) -> Unit,
    onDragPosition: (Offset) -> Unit,
    onEndDrag: () -> Unit,
    onCancelDrag: () -> Unit,
    onTapElement: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = StudioTheme.colors
    val accent = layoutElementAccent(element.type)
    var itemPositionInRoot by remember { mutableStateOf(Offset.Zero) }
    val latestOnStartDrag by rememberUpdatedState(onStartDrag)
    val latestOnDragPosition by rememberUpdatedState(onDragPosition)
    val latestOnEndDrag by rememberUpdatedState(onEndDrag)
    val latestOnCancelDrag by rememberUpdatedState(onCancelDrag)

    Surface(
        color = colors.surfaceElevated,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.35f)),
        modifier = modifier
            .minimumInteractiveComponentSize()
            .onGloballyPositioned { coords ->
                itemPositionInRoot = coords.positionInRoot()
            }
            .pointerInput(element.id) {
                detectDragGestures(
                    onDragStart = { localStart ->
                        latestOnStartDrag(element, itemPositionInRoot + localStart)
                    },
                    onDrag = { change, _ ->
                        change.consume()
                        latestOnDragPosition(itemPositionInRoot + change.position)
                    },
                    onDragEnd = { latestOnEndDrag() },
                    onDragCancel = { latestOnCancelDrag() }
                )
            }
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onTapElement)
            .testTag("palette_element_${element.id}")
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = layoutElementIcon(element.type),
                contentDescription = null,
                tint = accent,
                modifier = Modifier.size(16.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = element.title,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.textPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = element.subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    fontSize = 9.sp,
                    color = colors.textMuted,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Icon(
                imageVector = Icons.Filled.DragIndicator,
                contentDescription = "Arrastrar ${element.title}",
                tint = colors.textMuted,
                modifier = Modifier.size(14.dp)
            )
        }
    }
}

@Composable
private fun CentralLayoutCanvas(
    blocks: List<CanvasLayoutBlock>,
    selectedBlock: CanvasLayoutBlock?,
    isCssPanelExpanded: Boolean,
    onToggleCssPanel: () -> Unit,
    onSelectBlock: (String) -> Unit,
    onEditBlockCss: (String) -> Unit,
    onUpdateBlockCss: (String, CustomCssProperties) -> Unit,
    onUpdateBlockPlacement: (String, GridPlacement) -> Unit,
    colorSchemeState: AiColorSchemeUiState,
    onGenerateColorSchemes: (String) -> Unit,
    onApplyColorScheme: (String, AiColorSchemeOption) -> Unit,
    onDismissColorSchemeError: () -> Unit,
    snapToGridEnabled: Boolean,
    gridStepPx: Int,
    onToggleSnapToGrid: () -> Unit,
    onCycleGridStep: () -> Unit,
    activeSnapGuide: ActiveSnapGuideState?,
    activeDraggingBlockId: String?,
    onStartBlockDrag: (Int, CanvasLayoutBlock, Offset) -> Unit,
    onDragBlockMove: (Offset) -> Unit,
    onEndBlockDrag: () -> Unit,
    onCancelBlockDrag: () -> Unit,
    isDropTargetActive: Boolean,
    isDragging: Boolean,
    onBoundsChanged: (Rect) -> Unit,
    onBodyBoundsChanged: (Rect) -> Unit,
    onRemoveBlock: (String) -> Unit,
    onMoveBlock: (Int, Int) -> Unit,
    onClearCanvas: () -> Unit,
    onApplyToPreview: () -> Unit,
    onGenerateWithAi: () -> Unit,
    onToggleLivePreview: () -> Unit,
    onExportHtmlCss: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = StudioTheme.colors
    val animatedBorder by animateColorAsState(
        targetValue = when {
            isDropTargetActive -> ForgeOrange
            isDragging -> ForgeOrange.copy(alpha = 0.55f)
            else -> colors.borderStrong
        },
        label = "canvas_border_color"
    )
    val animatedBg by animateColorAsState(
        targetValue = if (isDropTargetActive) {
            colors.accentContainer.copy(alpha = 0.35f)
        } else {
            colors.surface
        },
        label = "canvas_bg_color"
    )

    Surface(
        color = animatedBg,
        shape = RoundedCornerShape(22.dp),
        border = BorderStroke(if (isDropTargetActive) 2.dp else 1.dp, animatedBorder),
        modifier = modifier
            .onGloballyPositioned { coords ->
                onBoundsChanged(coords.boundsInRoot())
            }
            .testTag("visual_layout_canvas")
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Subtle architectural dot grid matching active gridStepPx
            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("canvas_dot_grid")
            ) {
                val step = gridStepPx.dp.toPx().coerceAtLeast(8.dp.toPx())
                val dotColor = if (snapToGridEnabled) {
                    colors.borderStrong.copy(alpha = 0.58f)
                } else {
                    colors.border.copy(alpha = 0.32f)
                }
                var x = step
                while (x < size.width) {
                    var y = step
                    while (y < size.height) {
                        drawCircle(color = dotColor, radius = 1.3.dp.toPx(), center = Offset(x, y))
                        y += step
                    }
                    x += step
                }
            }

            Column(modifier = Modifier.fillMaxSize()) {
                // Canvas Header Toolbar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(colors.surfaceElevated.copy(alpha = 0.92f))
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Layers,
                            contentDescription = null,
                            tint = ForgeOrange,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "Lienzo Central",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = colors.textPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Surface(
                            color = colors.accentContainer,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = "${blocks.size} bloques",
                                style = MaterialTheme.typography.labelSmall,
                                color = colors.accentLabel,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Surface(
                            onClick = onToggleLivePreview,
                            color = DeveloperCyan.copy(alpha = 0.14f),
                            shape = RoundedCornerShape(50),
                            border = BorderStroke(1.dp, DeveloperCyan.copy(alpha = 0.45f)),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("canvas_live_preview_toggle")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Visibility,
                                    contentDescription = "Activar Live Preview",
                                    tint = DeveloperCyan,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = "Live Preview",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = DeveloperCyan,
                                    maxLines = 1
                                )
                            }
                        }

                        IconButton(
                            onClick = onExportHtmlCss,
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("canvas_export_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Share,
                                contentDescription = "Exportar HTML y CSS",
                                tint = ForgeOrange
                            )
                        }

                        if (blocks.isNotEmpty()) {
                            IconButton(
                                onClick = onClearCanvas,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("canvas_clear_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.DeleteOutline,
                                    contentDescription = "Limpiar lienzo",
                                    tint = ErrorCoral
                                )
                            }
                        }
                    }
                }

                // Snap-to-Grid Alignment Toolbar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(colors.surfaceElevated.copy(alpha = 0.72f))
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 12.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        onClick = onToggleSnapToGrid,
                        color = if (snapToGridEnabled) QaEmerald.copy(alpha = 0.15f) else colors.bg,
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(
                            1.dp,
                            if (snapToGridEnabled) QaEmerald.copy(alpha = 0.55f) else colors.border
                        ),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("canvas_snap_grid_toggle")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = if (snapToGridEnabled) Icons.Filled.GridOn else Icons.Filled.GridOff,
                                contentDescription = if (snapToGridEnabled) "Desactivar ajuste a cuadrícula" else "Activar ajuste a cuadrícula",
                                tint = if (snapToGridEnabled) QaEmerald else colors.textMuted,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = if (snapToGridEnabled) "Snap ON" else "Snap OFF",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (snapToGridEnabled) QaEmerald else colors.textSecondary
                            )
                        }
                    }

                    Surface(
                        onClick = onCycleGridStep,
                        color = colors.bg,
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, colors.border),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("canvas_grid_step_button")
                    ) {
                        Text(
                            text = "Grid ${gridStepPx}px",
                            fontFamily = JetBrainsMonoFontFamily,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = colors.textPrimary,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }

                    if (isDropTargetActive && activeSnapGuide != null && snapToGridEnabled) {
                        Surface(
                            color = ForgeOrange.copy(alpha = 0.16f),
                            shape = RoundedCornerShape(50),
                            border = BorderStroke(1.dp, ForgeOrange.copy(alpha = 0.55f)),
                            modifier = Modifier.testTag("canvas_snap_indicator")
                        ) {
                            Text(
                                text = "X:${activeSnapGuide.snappedXCssPx}px Y:${activeSnapGuide.snappedYCssPx}px · ${activeSnapGuide.alignment.label}",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = ForgeOrange,
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                            )
                        }
                    }
                }

                // Canvas Body + Live Snap Alignment Guides
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .onGloballyPositioned { coords ->
                            onBodyBoundsChanged(coords.boundsInRoot())
                        }
                ) {
                    if (blocks.isEmpty()) {
                        EmptyCanvasDropZone(
                            isDropTargetActive = isDropTargetActive,
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp)
                        )
                    } else {
                        LazyColumn(
                            contentPadding = PaddingValues(12.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.fillMaxSize()
                        ) {
                            itemsIndexed(blocks, key = { _, b -> b.instanceId }) { index, block ->
                                CanvasBlockWireframeCard(
                                    index = index,
                                    totalCount = blocks.size,
                                    block = block,
                                    isSelected = selectedBlock?.instanceId == block.instanceId,
                                    isDraggingThisBlock = activeDraggingBlockId == block.instanceId,
                                    onSelect = { onSelectBlock(block.instanceId) },
                                    onOpenCssEditor = { onEditBlockCss(block.instanceId) },
                                    onStartDrag = { pos -> onStartBlockDrag(index, block, pos) },
                                    onDragPosition = onDragBlockMove,
                                    onEndDrag = onEndBlockDrag,
                                    onCancelDrag = onCancelBlockDrag,
                                    onMoveUp = { onMoveBlock(index, -1) },
                                    onMoveDown = { onMoveBlock(index, 1) },
                                    onDelete = { onRemoveBlock(block.instanceId) }
                                )
                            }
                        }
                    }

                    // Live Snap-to-Grid Crosshair & Alignment Guide Lines
                    if (isDropTargetActive && snapToGridEnabled && activeSnapGuide != null) {
                        Canvas(
                            modifier = Modifier
                                .fillMaxSize()
                                .testTag("canvas_snap_guides")
                        ) {
                            val guideX = activeSnapGuide.localSnappedOffset.x.coerceIn(0f, size.width)
                            val guideY = activeSnapGuide.localSnappedOffset.y.coerceIn(0f, size.height)
                            val dash = PathEffect.dashPathEffect(floatArrayOf(12f, 8f), 0f)

                            // Vertical alignment guide
                            drawLine(
                                color = DeveloperCyan.copy(alpha = 0.85f),
                                start = Offset(guideX, 0f),
                                end = Offset(guideX, size.height),
                                strokeWidth = 1.6.dp.toPx(),
                                pathEffect = dash
                            )
                            // Horizontal alignment guide
                            drawLine(
                                color = ForgeOrange.copy(alpha = 0.85f),
                                start = Offset(0f, guideY),
                                end = Offset(size.width, guideY),
                                strokeWidth = 1.8.dp.toPx(),
                                pathEffect = dash
                            )
                            // Snap intersection node
                            drawCircle(
                                color = ForgeOrange,
                                radius = 6.dp.toPx(),
                                center = Offset(guideX, guideY)
                            )
                            drawCircle(
                                color = Color.White,
                                radius = 2.5.dp.toPx(),
                                center = Offset(guideX, guideY)
                            )
                        }
                    }
                }

                // Collapsible CSS Properties Inspector Panel
                CollapsibleCssPropertiesPanel(
                    selectedBlock = selectedBlock,
                    isExpanded = isCssPanelExpanded,
                    colorSchemeState = colorSchemeState,
                    snapToGridEnabled = snapToGridEnabled,
                    gridStepPx = gridStepPx,
                    onToggleExpanded = onToggleCssPanel,
                    onUpdateCss = { updatedCss ->
                        selectedBlock?.let { block ->
                            onUpdateBlockCss(block.instanceId, updatedCss)
                        }
                    },
                    onUpdateAlignment = { align ->
                        selectedBlock?.let { block ->
                            onUpdateBlockPlacement(
                                block.instanceId,
                                block.gridPlacement.copy(
                                    gridStepPx = gridStepPx,
                                    alignment = align,
                                    isSnapped = snapToGridEnabled
                                )
                            )
                        }
                    },
                    onGenerateColorSchemes = onGenerateColorSchemes,
                    onApplyColorScheme = onApplyColorScheme,
                    onDismissColorSchemeError = onDismissColorSchemeError
                )

                // Bottom Action Bar
                if (blocks.isNotEmpty()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(colors.surfaceElevated.copy(alpha = 0.94f))
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = onApplyToPreview,
                            shape = RoundedCornerShape(50),
                            border = BorderStroke(1.dp, QaEmerald.copy(alpha = 0.6f)),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("canvas_apply_preview_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.PlayArrow,
                                contentDescription = null,
                                tint = QaEmerald,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = "Vista Previa",
                                color = QaEmerald,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 1
                            )
                        }
                        Button(
                            onClick = onGenerateWithAi,
                            shape = RoundedCornerShape(50),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = ForgeOrange,
                                contentColor = Color.White
                            ),
                            modifier = Modifier
                                .weight(1.1f)
                                .height(48.dp)
                                .testTag("canvas_generate_ai_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.AutoAwesome,
                                contentDescription = null,
                                modifier = Modifier.size(17.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = "Mejorar con IA",
                                fontWeight = FontWeight.Bold,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyCanvasDropZone(
    isDropTargetActive: Boolean,
    modifier: Modifier = Modifier
) {
    val colors = StudioTheme.colors
    val dashColor = if (isDropTargetActive) ForgeOrange else colors.borderStrong

    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawRoundRect(
                color = dashColor,
                style = Stroke(
                    width = 2.dp.toPx(),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(18f, 14f), 0f)
                ),
                cornerRadius = androidx.compose.ui.geometry.CornerRadius(18.dp.toPx())
            )
        }
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(24.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.Layers,
                contentDescription = null,
                tint = if (isDropTargetActive) ForgeOrange else colors.textMuted,
                modifier = Modifier.size(38.dp)
            )
            Text(
                text = if (isDropTargetActive) "¡Suelta aquí para añadir!" else "Suelta aquí tus elementos",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = if (isDropTargetActive) ForgeOrange else colors.textPrimary,
                textAlign = TextAlign.Center
            )
            Text(
                text = "Arrastra bloques de la lista predefinida al lienzo central (o tócalos) para estructurar tu layout.",
                style = MaterialTheme.typography.bodySmall,
                color = colors.textSecondary,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun CanvasBlockWireframeCard(
    index: Int,
    totalCount: Int,
    block: CanvasLayoutBlock,
    isSelected: Boolean,
    isDraggingThisBlock: Boolean,
    onSelect: () -> Unit,
    onOpenCssEditor: () -> Unit,
    onStartDrag: (Offset) -> Unit,
    onDragPosition: (Offset) -> Unit,
    onEndDrag: () -> Unit,
    onCancelDrag: () -> Unit,
    onMoveUp: () -> Unit,
    onMoveDown: () -> Unit,
    onDelete: () -> Unit
) {
    val colors = StudioTheme.colors
    val accent = layoutElementAccent(block.element.type)
    val cardBorderColor = when {
        isDraggingThisBlock -> DeveloperCyan
        isSelected -> ForgeOrange
        else -> accent.copy(alpha = 0.45f)
    }
    var dragHandlePosInRoot by remember { mutableStateOf(Offset.Zero) }
    val latestOnStartDrag by rememberUpdatedState(onStartDrag)
    val latestOnDragPosition by rememberUpdatedState(onDragPosition)
    val latestOnEndDrag by rememberUpdatedState(onEndDrag)
    val latestOnCancelDrag by rememberUpdatedState(onCancelDrag)

    Surface(
        color = colors.surfaceElevated,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(if (isSelected || isDraggingThisBlock) 1.8.dp else 1.dp, cardBorderColor),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onSelect)
            .testTag("canvas_block_$index")
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .onGloballyPositioned { coords ->
                                dragHandlePosInRoot = coords.positionInRoot()
                            }
                            .pointerInput(block.instanceId) {
                                detectDragGestures(
                                    onDragStart = { localStart ->
                                        latestOnStartDrag(dragHandlePosInRoot + localStart)
                                    },
                                    onDrag = { change, _ ->
                                        change.consume()
                                        latestOnDragPosition(dragHandlePosInRoot + change.position)
                                    },
                                    onDragEnd = { latestOnEndDrag() },
                                    onDragCancel = { latestOnCancelDrag() }
                                )
                            }
                            .testTag("canvas_block_drag_$index")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.DragIndicator,
                            contentDescription = "Arrastrar y alinear ${block.element.title}",
                            tint = if (isDraggingThisBlock) DeveloperCyan else colors.textMuted,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Surface(
                        color = if (isSelected) ForgeOrange.copy(alpha = 0.18f) else accent.copy(alpha = 0.16f),
                        shape = CircleShape
                    ) {
                        Text(
                            text = "#${index + 1}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (isSelected) ForgeOrange else accent,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    Icon(
                        imageVector = layoutElementIcon(block.element.type),
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(17.dp)
                    )
                    Text(
                        text = block.element.title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = colors.textPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (isSelected) {
                        Surface(
                            color = ForgeOrange.copy(alpha = 0.16f),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = "Activo",
                                style = MaterialTheme.typography.labelSmall,
                                fontSize = 10.sp,
                                color = ForgeOrange,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onOpenCssEditor,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("canvas_block_css_$index")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Tune,
                            contentDescription = "Editar CSS de ${block.element.title}",
                            tint = if (block.customCss.hasOverrides || isSelected) ForgeOrange else colors.textSecondary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    IconButton(
                        onClick = onMoveUp,
                        enabled = index > 0,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("canvas_block_up_$index")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.ArrowUpward,
                            contentDescription = "Subir bloque",
                            tint = if (index > 0) colors.textPrimary else colors.textMuted,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    IconButton(
                        onClick = onMoveDown,
                        enabled = index < totalCount - 1,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("canvas_block_down_$index")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.ArrowDownward,
                            contentDescription = "Bajar bloque",
                            tint = if (index < totalCount - 1) colors.textPrimary else colors.textMuted,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    IconButton(
                        onClick = onDelete,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("canvas_block_delete_$index")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.DeleteOutline,
                            contentDescription = "Quitar bloque",
                            tint = ErrorCoral,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            if (block.customCss.hasOverrides || block.gridPlacement.hasCustomAlignment) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    if (block.gridPlacement.hasCustomAlignment) {
                        CssOverridePill(
                            text = "grid ${block.gridPlacement.gridStepPx}px · ${block.gridPlacement.alignment.label}"
                        )
                    }
                    block.customCss.paddingPx?.let { p ->
                        CssOverridePill(text = "padding: ${p}px")
                    }
                    block.customCss.marginPx?.let { m ->
                        CssOverridePill(text = "margin: ${m}px")
                    }
                    block.customCss.borderRadiusPx?.let { r ->
                        CssOverridePill(text = "radius: ${r}px")
                    }
                    if (block.customCss.schemeName.isNotBlank()) {
                        CssOverridePill(text = "tema: ${block.customCss.schemeName}")
                    }
                    if (block.customCss.backgroundHex.isNotBlank()) {
                        CssOverridePill(text = "bg: ${block.customCss.backgroundHex}")
                    }
                    if (block.customCss.textColorHex.isNotBlank()) {
                        CssOverridePill(text = "txt: ${block.customCss.textColorHex}")
                    }
                    if (block.customCss.accentColorHex.isNotBlank()) {
                        CssOverridePill(text = "accent: ${block.customCss.accentColorHex}")
                    }
                    if (block.customCss.customDeclarations.isNotBlank()) {
                        CssOverridePill(text = "CSS+")
                    }
                }
            }

            // Miniature visual wireframe preview reflecting snapped horizontal alignment & color scheme
            val wireframeBoxAlign = when (block.gridPlacement.alignment) {
                GridSnapAlignment.LEFT -> Alignment.CenterStart
                GridSnapAlignment.CENTER -> Alignment.Center
                GridSnapAlignment.RIGHT -> Alignment.CenterEnd
                GridSnapAlignment.FULL -> Alignment.Center
            }
            val wireframeFraction = if (block.gridPlacement.alignment == GridSnapAlignment.FULL) 1f else 0.84f
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = wireframeBoxAlign
            ) {
                BlockMiniWireframe(
                    type = block.element.type,
                    accent = accent,
                    customCss = block.customCss,
                    modifier = Modifier.fillMaxWidth(wireframeFraction)
                )
            }
        }
    }
}

@Composable
private fun CssOverridePill(text: String) {
    val colors = StudioTheme.colors
    Surface(
        color = colors.accentContainer,
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, ForgeOrange.copy(alpha = 0.35f))
    ) {
        Text(
            text = text,
            fontFamily = JetBrainsMonoFontFamily,
            fontSize = 10.sp,
            color = colors.accentLabel,
            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CollapsibleCssPropertiesPanel(
    selectedBlock: CanvasLayoutBlock?,
    isExpanded: Boolean,
    colorSchemeState: AiColorSchemeUiState,
    snapToGridEnabled: Boolean,
    gridStepPx: Int,
    onToggleExpanded: () -> Unit,
    onUpdateCss: (CustomCssProperties) -> Unit,
    onUpdateAlignment: (GridSnapAlignment) -> Unit,
    onGenerateColorSchemes: (String) -> Unit,
    onApplyColorScheme: (String, AiColorSchemeOption) -> Unit,
    onDismissColorSchemeError: () -> Unit
) {
    val colors = StudioTheme.colors
    val css = selectedBlock?.customCss ?: CustomCssProperties()

    Surface(
        color = colors.surfaceElevated,
        border = BorderStroke(1.dp, if (isExpanded) ForgeOrange.copy(alpha = 0.45f) else colors.border),
        shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("css_properties_panel")
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Collapsible Header Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .clickable(onClick = onToggleExpanded)
                    .padding(horizontal = 12.dp, vertical = 8.dp)
                    .testTag("css_panel_toggle"),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Tune,
                        contentDescription = null,
                        tint = ForgeOrange,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "Propiedades CSS",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = colors.textPrimary,
                        maxLines = 1
                    )
                    if (selectedBlock != null) {
                        Surface(
                            color = colors.accentContainer,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = selectedBlock.element.title,
                                style = MaterialTheme.typography.labelSmall,
                                color = colors.accentLabel,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                        if (css.hasOverrides) {
                            Surface(
                                color = QaEmerald.copy(alpha = 0.16f),
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = "${css.overrideCount}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = QaEmerald,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                )
                            }
                        }
                    } else {
                        Text(
                            text = "Sin selección",
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.textMuted
                        )
                    }
                }

                Icon(
                    imageVector = if (isExpanded) Icons.Filled.ExpandMore else Icons.Filled.ExpandLess,
                    contentDescription = if (isExpanded) "Colapsar propiedades CSS" else "Expandir propiedades CSS",
                    tint = colors.textSecondary,
                    modifier = Modifier.size(22.dp)
                )
            }

            AnimatedVisibility(
                visible = isExpanded,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 260.dp)
                        .verticalScroll(rememberScrollState())
                        .background(colors.bg.copy(alpha = 0.55f))
                        .padding(horizontal = 12.dp, vertical = 10.dp)
                        .testTag("css_panel_content"),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (selectedBlock == null) {
                        Text(
                            text = "Toca cualquier bloque del lienzo para personalizar padding, margin, border-radius y más reglas CSS.",
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.textSecondary,
                            modifier = Modifier
                                .padding(vertical = 8.dp)
                                .testTag("css_panel_empty_hint")
                        )
                    } else {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Editando: ${selectedBlock.element.title}",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = colors.textPrimary,
                                modifier = Modifier.testTag("css_editing_block_label")
                            )
                            TextButton(
                                onClick = { onUpdateCss(CustomCssProperties()) },
                                enabled = css.hasOverrides,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("css_reset_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.RestartAlt,
                                    contentDescription = "Restablecer CSS",
                                    modifier = Modifier.size(15.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text("Restablecer", fontSize = 12.sp)
                            }
                        }

                        CssDimensionControlRow(
                            label = "padding",
                            valuePx = css.paddingPx,
                            maxPx = 64,
                            stepPx = 4,
                            tagPrefix = "css_padding",
                            onValueChange = { next ->
                                onUpdateCss(css.copy(paddingPx = next))
                            }
                        )

                        CssDimensionControlRow(
                            label = "margin",
                            valuePx = css.marginPx,
                            maxPx = 64,
                            stepPx = 4,
                            tagPrefix = "css_margin",
                            onValueChange = { next ->
                                onUpdateCss(css.copy(marginPx = next))
                            }
                        )

                        CssDimensionControlRow(
                            label = "border-radius",
                            valuePx = css.borderRadiusPx,
                            maxPx = 48,
                            stepPx = 4,
                            tagPrefix = "css_radius",
                            onValueChange = { next ->
                                onUpdateCss(css.copy(borderRadiusPx = next))
                            }
                        )

                        // Snap-to-Grid alignment selector
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = if (snapToGridEnabled) {
                                    "alineación cuadrícula (${gridStepPx}px)"
                                } else {
                                    "alineación horizontal"
                                },
                                fontFamily = JetBrainsMonoFontFamily,
                                style = MaterialTheme.typography.labelSmall,
                                color = colors.textSecondary
                            )
                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                GridSnapAlignment.entries.forEach { align ->
                                    val isAlignSelected = selectedBlock.gridPlacement.alignment == align
                                    Surface(
                                        onClick = { onUpdateAlignment(align) },
                                        color = if (isAlignSelected) colors.accentContainer else colors.surface,
                                        shape = RoundedCornerShape(50),
                                        border = BorderStroke(
                                            1.dp,
                                            if (isAlignSelected) ForgeOrange else colors.border
                                        ),
                                        modifier = Modifier
                                            .minimumInteractiveComponentSize()
                                            .testTag("css_align_${align.name.lowercase()}")
                                    ) {
                                        Text(
                                            text = align.label,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (isAlignSelected) colors.accentLabel else colors.textSecondary,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                        )
                                    }
                                }
                            }
                        }

                        // Background quick swatches + custom hex
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "background-color",
                                fontFamily = JetBrainsMonoFontFamily,
                                style = MaterialTheme.typography.labelSmall,
                                color = colors.textSecondary
                            )
                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                val swatches = listOf(
                                    "" to "Auto",
                                    "#151722" to "Obsidian",
                                    "#1E293B" to "Slate",
                                    "#FF6B2C" to "Orange",
                                    "#7C3AED" to "Violet"
                                )
                                swatches.forEach { (hex, label) ->
                                    val selected = css.backgroundHex.equals(hex, ignoreCase = true)
                                    Surface(
                                        onClick = { onUpdateCss(css.copy(backgroundHex = hex, schemeName = "")) },
                                        color = if (selected) colors.accentContainer else colors.surface,
                                        shape = RoundedCornerShape(50),
                                        border = BorderStroke(
                                            1.dp,
                                            if (selected) ForgeOrange else colors.border
                                        ),
                                        modifier = Modifier
                                            .minimumInteractiveComponentSize()
                                            .testTag("css_bg_swatch_${label.lowercase()}")
                                    ) {
                                        Text(
                                            text = label,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (selected) colors.accentLabel else colors.textSecondary,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                        )
                                    }
                                }
                            }
                        }

                        AiColorSchemeGeneratorSection(
                            selectedBlock = selectedBlock,
                            colorSchemeState = colorSchemeState,
                            onGenerateColorSchemes = onGenerateColorSchemes,
                            onApplyColorScheme = onApplyColorScheme,
                            onDismissColorSchemeError = onDismissColorSchemeError
                        )

                        OutlinedTextField(
                            value = css.customDeclarations,
                            onValueChange = { next ->
                                onUpdateCss(css.copy(customDeclarations = next.take(240)))
                            },
                            label = { Text("CSS personalizado (ej. border: 1px solid #ff6b2c)") },
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = ForgeOrange,
                                unfocusedBorderColor = colors.border
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("css_custom_declarations_input")
                        )

                        if (css.hasOverrides) {
                            Surface(
                                color = colors.surface,
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(1.dp, colors.borderStrong),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("css_generated_preview")
                            ) {
                                Text(
                                    text = css.toInlineCssString(),
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 11.sp,
                                    color = QaEmerald,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CssDimensionControlRow(
    label: String,
    valuePx: Int?,
    maxPx: Int,
    stepPx: Int,
    tagPrefix: String,
    onValueChange: (Int?) -> Unit
) {
    val colors = StudioTheme.colors
    val numericValue = valuePx ?: 0
    val textValue = valuePx?.toString() ?: ""

    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                fontFamily = JetBrainsMonoFontFamily,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.SemiBold,
                color = colors.textPrimary
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                IconButton(
                    onClick = {
                        val next = (numericValue - stepPx).coerceAtLeast(0)
                        onValueChange(next)
                    },
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("${tagPrefix}_dec")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Remove,
                        contentDescription = "Reducir $label",
                        tint = colors.textSecondary,
                        modifier = Modifier.size(16.dp)
                    )
                }

                OutlinedTextField(
                    value = textValue,
                    onValueChange = { raw ->
                        val digits = raw.filter { it.isDigit() }.take(3)
                        if (digits.isEmpty()) {
                            onValueChange(null)
                        } else {
                            onValueChange(digits.toIntOrNull()?.coerceIn(0, maxPx))
                        }
                    },
                    placeholder = { Text("auto", fontSize = 11.sp) },
                    suffix = { if (valuePx != null) Text("px", fontSize = 11.sp) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = ForgeOrange,
                        unfocusedBorderColor = colors.border
                    ),
                    modifier = Modifier
                        .width(92.dp)
                        .testTag("${tagPrefix}_input")
                )

                IconButton(
                    onClick = {
                        val next = (numericValue + stepPx).coerceAtMost(maxPx)
                        onValueChange(next)
                    },
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("${tagPrefix}_inc")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Add,
                        contentDescription = "Aumentar $label",
                        tint = ForgeOrange,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }

        Slider(
            value = numericValue.toFloat(),
            onValueChange = { onValueChange(it.roundToInt().coerceIn(0, maxPx)) },
            valueRange = 0f..maxPx.toFloat(),
            colors = SliderDefaults.colors(
                thumbColor = ForgeOrange,
                activeTrackColor = ForgeOrange,
                inactiveTrackColor = colors.borderStrong
            ),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("${tagPrefix}_slider")
        )
    }
}

@Composable
private fun BlockMiniWireframe(
    type: LayoutBlockType,
    accent: Color,
    customCss: CustomCssProperties = CustomCssProperties(),
    modifier: Modifier = Modifier
) {
    val colors = StudioTheme.colors
    val effectiveBg = parseHexColorOrNull(customCss.backgroundHex) ?: colors.bg
    val effectiveBorder = parseHexColorOrNull(customCss.borderColorHex) ?: colors.border
    val effectiveAccent = parseHexColorOrNull(customCss.accentColorHex) ?: accent
    val effectiveText = parseHexColorOrNull(customCss.textColorHex) ?: colors.textPrimary
    Surface(
        color = effectiveBg,
        shape = RoundedCornerShape(10.dp),
        border = BorderStroke(1.dp, effectiveBorder),
        modifier = modifier.fillMaxWidth()
    ) {
        val accent = effectiveAccent
        val wireframeTextPrimary = effectiveText
        when (type) {
            LayoutBlockType.NAVBAR -> Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 9.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(Modifier.size(width = 48.dp, height = 8.dp).clip(RoundedCornerShape(4.dp)).background(accent))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Box(Modifier.size(width = 24.dp, height = 6.dp).clip(RoundedCornerShape(4.dp)).background(colors.textMuted.copy(alpha = 0.5f)))
                    Box(Modifier.size(width = 24.dp, height = 6.dp).clip(RoundedCornerShape(4.dp)).background(colors.textMuted.copy(alpha = 0.5f)))
                    Box(Modifier.size(width = 32.dp, height = 8.dp).clip(RoundedCornerShape(4.dp)).background(accent))
                }
            }

            LayoutBlockType.HERO -> Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Box(Modifier.size(width = 62.dp, height = 8.dp).clip(RoundedCornerShape(4.dp)).background(accent.copy(alpha = 0.45f)))
                Box(Modifier.fillMaxWidth(0.75f).height(12.dp).clip(RoundedCornerShape(4.dp)).background(wireframeTextPrimary.copy(alpha = 0.7f)))
                Box(Modifier.fillMaxWidth(0.55f).height(7.dp).clip(RoundedCornerShape(4.dp)).background(colors.textMuted.copy(alpha = 0.45f)))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Box(Modifier.size(width = 58.dp, height = 14.dp).clip(RoundedCornerShape(50)).background(accent))
                    Box(Modifier.size(width = 48.dp, height = 14.dp).clip(RoundedCornerShape(50)).background(colors.surfaceHighest))
                }
            }

            LayoutBlockType.FEATURE_GRID -> Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                repeat(3) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(8.dp))
                            .background(colors.surfaceElevated)
                            .padding(7.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Box(Modifier.size(12.dp).clip(CircleShape).background(accent.copy(alpha = 0.65f)))
                        Box(Modifier.fillMaxWidth(0.8f).height(6.dp).clip(RoundedCornerShape(3.dp)).background(wireframeTextPrimary.copy(alpha = 0.55f)))
                        Box(Modifier.fillMaxWidth().height(5.dp).clip(RoundedCornerShape(3.dp)).background(colors.textMuted.copy(alpha = 0.35f)))
                    }
                }
            }

            LayoutBlockType.KPI_ROW -> Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                repeat(3) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(8.dp))
                            .background(colors.surfaceElevated)
                            .padding(8.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Box(Modifier.fillMaxWidth(0.5f).height(5.dp).clip(RoundedCornerShape(3.dp)).background(colors.textMuted.copy(alpha = 0.45f)))
                        Box(Modifier.fillMaxWidth(0.7f).height(11.dp).clip(RoundedCornerShape(3.dp)).background(accent))
                    }
                }
            }

            LayoutBlockType.FORM -> Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Box(Modifier.fillMaxWidth().height(12.dp).clip(RoundedCornerShape(5.dp)).background(colors.surfaceElevated))
                Box(Modifier.fillMaxWidth().height(12.dp).clip(RoundedCornerShape(5.dp)).background(colors.surfaceElevated))
                Box(Modifier.size(width = 74.dp, height = 14.dp).clip(RoundedCornerShape(50)).background(accent))
            }

            LayoutBlockType.CTA_BANNER, LayoutBlockType.FOOTER -> Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(Modifier.size(width = 86.dp, height = 7.dp).clip(RoundedCornerShape(4.dp)).background(colors.textMuted.copy(alpha = 0.45f)))
                Box(Modifier.size(width = 50.dp, height = 7.dp).clip(RoundedCornerShape(4.dp)).background(accent.copy(alpha = 0.7f)))
            }

            LayoutBlockType.BUTTON -> Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(Modifier.size(width = 78.dp, height = 22.dp).clip(RoundedCornerShape(8.dp)).background(accent))
                Box(Modifier.size(width = 64.dp, height = 22.dp).clip(RoundedCornerShape(8.dp)).background(colors.surfaceHighest))
            }

            LayoutBlockType.TEXT_FIELD -> Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 9.dp),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Box(Modifier.size(width = 54.dp, height = 6.dp).clip(RoundedCornerShape(3.dp)).background(colors.textMuted.copy(alpha = 0.55f)))
                Box(Modifier.fillMaxWidth().height(20.dp).clip(RoundedCornerShape(7.dp)).background(colors.surfaceHighest))
            }

            LayoutBlockType.IMAGE -> Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(width = 64.dp, height = 40.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(accent.copy(alpha = 0.25f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Image,
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Column(verticalArrangement = Arrangement.spacedBy(5.dp), modifier = Modifier.weight(1f)) {
                    Box(Modifier.fillMaxWidth(0.75f).height(7.dp).clip(RoundedCornerShape(3.dp)).background(wireframeTextPrimary.copy(alpha = 0.6f)))
                    Box(Modifier.fillMaxWidth(0.5f).height(6.dp).clip(RoundedCornerShape(3.dp)).background(colors.textMuted.copy(alpha = 0.45f)))
                }
            }

            LayoutBlockType.CARD -> Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Box(Modifier.size(width = 42.dp, height = 8.dp).clip(RoundedCornerShape(50)).background(accent.copy(alpha = 0.5f)))
                Box(Modifier.fillMaxWidth(0.65f).height(9.dp).clip(RoundedCornerShape(3.dp)).background(wireframeTextPrimary.copy(alpha = 0.65f)))
                Box(Modifier.fillMaxWidth(0.9f).height(6.dp).clip(RoundedCornerShape(3.dp)).background(colors.textMuted.copy(alpha = 0.4f)))
            }

            LayoutBlockType.BADGE -> Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(Modifier.size(width = 48.dp, height = 16.dp).clip(RoundedCornerShape(50)).background(accent.copy(alpha = 0.7f)))
                Box(Modifier.size(width = 44.dp, height = 16.dp).clip(RoundedCornerShape(50)).background(QaEmerald.copy(alpha = 0.55f)))
                Box(Modifier.size(width = 52.dp, height = 16.dp).clip(RoundedCornerShape(50)).background(DeveloperCyan.copy(alpha = 0.55f)))
            }

            LayoutBlockType.TYPOGRAPHY -> Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Aa",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 18.sp,
                        color = accent
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier.weight(1f)) {
                        Box(Modifier.fillMaxWidth(0.72f).height(9.dp).clip(RoundedCornerShape(3.dp)).background(wireframeTextPrimary.copy(alpha = 0.75f)))
                        Box(Modifier.fillMaxWidth(0.48f).height(6.dp).clip(RoundedCornerShape(3.dp)).background(colors.textMuted.copy(alpha = 0.45f)))
                    }
                }
            }

            LayoutBlockType.LOGIN -> Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(5.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Lock,
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(14.dp)
                    )
                    Box(Modifier.size(width = 68.dp, height = 8.dp).clip(RoundedCornerShape(3.dp)).background(wireframeTextPrimary.copy(alpha = 0.65f)))
                }
                Box(Modifier.fillMaxWidth(0.85f).height(11.dp).clip(RoundedCornerShape(5.dp)).background(colors.surfaceElevated))
                Box(Modifier.fillMaxWidth(0.85f).height(11.dp).clip(RoundedCornerShape(5.dp)).background(colors.surfaceElevated))
                Box(Modifier.fillMaxWidth(0.85f).height(14.dp).clip(RoundedCornerShape(50)).background(accent))
            }

            LayoutBlockType.BOTTOM_BAR -> Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 9.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(4) { idx ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Box(
                            Modifier
                                .size(width = if (idx == 0) 24.dp else 14.dp, height = 10.dp)
                                .clip(RoundedCornerShape(50))
                                .background(if (idx == 0) accent else colors.surfaceHighest)
                        )
                        Box(
                            Modifier
                                .size(width = 20.dp, height = 4.dp)
                                .clip(RoundedCornerShape(2.dp))
                                .background(if (idx == 0) accent.copy(alpha = 0.8f) else colors.textMuted.copy(alpha = 0.4f))
                        )
                    }
                }
            }

            LayoutBlockType.AVATAR -> Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(contentAlignment = Alignment.BottomEnd) {
                    Box(
                        Modifier
                            .size(30.dp)
                            .clip(CircleShape)
                            .background(accent.copy(alpha = 0.28f))
                            .border(1.5.dp, accent, CircleShape)
                    )
                    Box(
                        Modifier
                            .size(9.dp)
                            .clip(CircleShape)
                            .background(QaEmerald)
                    )
                }
                Column(verticalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier.weight(1f)) {
                    Box(Modifier.fillMaxWidth(0.55f).height(7.dp).clip(RoundedCornerShape(3.dp)).background(wireframeTextPrimary.copy(alpha = 0.7f)))
                    Box(Modifier.fillMaxWidth(0.38f).height(5.dp).clip(RoundedCornerShape(3.dp)).background(colors.textMuted.copy(alpha = 0.45f)))
                }
                Box(Modifier.size(width = 38.dp, height = 14.dp).clip(RoundedCornerShape(50)).background(accent.copy(alpha = 0.6f)))
            }
        }
    }
}

@Composable
private fun LivePreviewBrowserOverlay(
    blocks: List<CanvasLayoutBlock>,
    selectedCategory: ProjectCategory,
    viewportMode: ViewportMode,
    onViewportChange: (ViewportMode) -> Unit,
    onExportHtmlCss: () -> Unit,
    onExitLivePreview: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = StudioTheme.colors
    var reloadNonce by remember { mutableIntStateOf(0) }
    val previewBundle = remember(blocks, selectedCategory) {
        if (blocks.isEmpty()) {
            null
        } else {
            PredefinedLayoutCatalog.compileCanvasToBundle(
                blocks = blocks,
                category = selectedCategory
            )
        }
    }

    Surface(
        color = colors.surface,
        shape = RoundedCornerShape(22.dp),
        border = BorderStroke(1.dp, colors.borderStrong),
        shadowElevation = 8.dp,
        modifier = modifier.testTag("visual_live_preview_overlay")
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Browser Chrome Header (no grid lines or layout block handles)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(colors.surfaceElevated)
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                            Box(Modifier.size(9.dp).clip(CircleShape).background(ErrorCoral.copy(alpha = 0.85f)))
                            Box(Modifier.size(9.dp).clip(CircleShape).background(ArchitectAmber.copy(alpha = 0.85f)))
                            Box(Modifier.size(9.dp).clip(CircleShape).background(QaEmerald.copy(alpha = 0.85f)))
                        }
                        Surface(
                            color = colors.bg,
                            shape = RoundedCornerShape(50),
                            border = BorderStroke(1.dp, colors.border),
                            modifier = Modifier
                                .weight(1f, fill = false)
                                .testTag("live_preview_address_bar")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Lock,
                                    contentDescription = null,
                                    tint = QaEmerald,
                                    modifier = Modifier.size(12.dp)
                                )
                                Text(
                                    text = "forgestudio.local/preview",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 11.sp,
                                    color = colors.textSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }

                    Spacer(Modifier.width(8.dp))

                    Surface(
                        onClick = onExitLivePreview,
                        color = ForgeOrange.copy(alpha = 0.15f),
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, ForgeOrange.copy(alpha = 0.55f)),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("live_preview_exit_button")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.VisibilityOff,
                                contentDescription = "Salir de Live Preview",
                                tint = ForgeOrange,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "Editar",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = ForgeOrange
                            )
                        }
                    }
                }

                // Viewport Device Switcher + Export + Reload
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        ViewportMode.entries.forEach { mode ->
                            val selected = viewportMode == mode
                            val icon = when (mode) {
                                ViewportMode.MOBILE -> Icons.Filled.PhoneAndroid
                                ViewportMode.TABLET -> Icons.Filled.TabletMac
                                ViewportMode.DESKTOP -> Icons.Filled.DesktopWindows
                            }
                            Surface(
                                onClick = { onViewportChange(mode) },
                                color = if (selected) colors.accentContainer else colors.bg,
                                shape = RoundedCornerShape(50),
                                border = BorderStroke(
                                    width = 1.dp,
                                    color = if (selected) ForgeOrange.copy(alpha = 0.65f) else colors.border
                                ),
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("live_preview_viewport_${mode.name.lowercase()}")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = icon,
                                        contentDescription = mode.label,
                                        tint = if (selected) ForgeOrange else colors.textSecondary,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Text(
                                        text = mode.label,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                        color = if (selected) colors.textPrimary else colors.textSecondary
                                    )
                                }
                            }
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = onExportHtmlCss,
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("live_preview_export_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Share,
                                contentDescription = "Exportar HTML y CSS",
                                tint = ForgeOrange,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        IconButton(
                            onClick = { reloadNonce++ },
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("live_preview_reload_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Refresh,
                                contentDescription = "Recargar navegador",
                                tint = colors.textSecondary,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }

            // Full Browser Page Viewport
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(colors.bg)
                    .padding(8.dp),
                contentAlignment = Alignment.Center
            ) {
                if (previewBundle == null) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier
                            .padding(24.dp)
                            .testTag("live_preview_empty_browser")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Visibility,
                            contentDescription = null,
                            tint = colors.textMuted,
                            modifier = Modifier.size(34.dp)
                        )
                        Text(
                            text = "Vista previa de navegador vacía",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = colors.textPrimary,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "Añade bloques al lienzo para visualizar cómo se verá la página renderizada sin guías ni controles.",
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.textSecondary,
                            textAlign = TextAlign.Center
                        )
                    }
                } else {
                    SandboxedWebPreview(
                        title = previewBundle.title,
                        htmlCode = previewBundle.htmlCode,
                        cssCode = previewBundle.cssCode,
                        jsCode = previewBundle.jsCode,
                        viewportMode = viewportMode,
                        reloadNonce = reloadNonce,
                        onConsoleLog = {},
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MockExportShareSheet(
    blockCount: Int,
    exportedHtmlCss: String,
    onDismiss: () -> Unit
) {
    val colors = StudioTheme.colors
    val clipboard = LocalClipboardManager.current
    var shareFeedback by remember { mutableStateOf<String?>(null) }
    val byteCount = remember(exportedHtmlCss) { exportedHtmlCss.toByteArray(Charsets.UTF_8).size }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = colors.surface,
        contentColor = colors.textPrimary
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(bottom = 24.dp)
                .testTag("canvas_export_share_sheet"),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        color = ForgeOrange.copy(alpha = 0.16f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.size(40.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Filled.Code,
                                contentDescription = null,
                                tint = ForgeOrange,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                    Column {
                        Text(
                            text = "Compartir Layout HTML/CSS",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = colors.textPrimary
                        )
                        Text(
                            text = "index.html • $blockCount bloques • $byteCount bytes",
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.textSecondary
                        )
                    }
                }
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("mock_share_close")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = "Cerrar menú compartir",
                        tint = colors.textSecondary
                    )
                }
            }

            // Mock Share Destinations Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                MockShareTargetButton(
                    label = "Copiar HTML",
                    icon = Icons.Filled.ContentCopy,
                    accent = ForgeOrange,
                    tag = "mock_share_copy",
                    onClick = {
                        clipboard.setText(AnnotatedString(exportedHtmlCss))
                        shareFeedback = "HTML/CSS copiado al portapapeles ($byteCount bytes)."
                    },
                    modifier = Modifier.weight(1f)
                )
                MockShareTargetButton(
                    label = "Guardar .html",
                    icon = Icons.Filled.SaveAlt,
                    accent = QaEmerald,
                    tag = "mock_share_save",
                    onClick = {
                        shareFeedback = "Exportado en menú simulado como forgestudio_layout.html."
                    },
                    modifier = Modifier.weight(1f)
                )
                MockShareTargetButton(
                    label = "Enviar",
                    icon = Icons.AutoMirrored.Filled.Send,
                    accent = DeveloperCyan,
                    tag = "mock_share_send",
                    onClick = {
                        shareFeedback = "Layout enviado al destino compartido."
                    },
                    modifier = Modifier.weight(1f)
                )
            }

            shareFeedback?.let { feedback ->
                Surface(
                    color = QaEmerald.copy(alpha = 0.14f),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, QaEmerald.copy(alpha = 0.45f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("mock_share_feedback")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.CheckCircle,
                            contentDescription = null,
                            tint = QaEmerald,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = feedback,
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.SemiBold,
                            color = QaEmerald
                        )
                    }
                }
            }

            // Exported HTML/CSS String Preview
            Surface(
                color = colors.bg,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, colors.borderStrong),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .testTag("exported_html_css_preview")
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .horizontalScroll(rememberScrollState())
                        .padding(12.dp)
                ) {
                    Text(
                        text = exportedHtmlCss,
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 11.sp,
                        lineHeight = 16.sp,
                        color = colors.textSecondary
                    )
                }
            }
        }
    }
}

@Composable
private fun MockShareTargetButton(
    label: String,
    icon: ImageVector,
    accent: Color,
    tag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = StudioTheme.colors
    Surface(
        onClick = onClick,
        color = colors.surfaceElevated,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.35f)),
        modifier = modifier
            .minimumInteractiveComponentSize()
            .testTag(tag)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Surface(
                color = accent.copy(alpha = 0.16f),
                shape = CircleShape,
                modifier = Modifier.size(34.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = label,
                        tint = accent,
                        modifier = Modifier.size(17.dp)
                    )
                }
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.SemiBold,
                color = colors.textPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
