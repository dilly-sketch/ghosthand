package com.ghosthand.app.agent

import org.junit.Assert.assertEquals
import org.junit.Test

class WoodokuPlacementTest {
    @Test
    fun rectangleMatchesMeasuredTopLeftPlacement() {
        val (x, y) = WoodokuPlacement.target(
            100f, 1138f, 20f, 323f, 85f, 0, 0, 3, 2, 0, 0
        )
        assertEquals(108f, x, 2f)
        assertEquals(932f, y, 3f)
    }

    @Test
    fun horizontalPieceTargetsCenterUsingMeasuredMovementGain() {
        val (x, y) = WoodokuPlacement.target(
            115f, 1155f, 20f, 323f, 85f, 3, 0, 2, 1, 0, 0
        )
        assertEquals(239.6f, x, 0.1f)
        assertEquals(886f, y, 3f)
    }

    @Test
    fun squareFromCenterSlotAimsForLeftBoardEdge() {
        val (x, y) = WoodokuPlacement.target(
            167.5f, 554.5f, 10f, 157f, 41f, 0, 3, 2, 2, 0, 0
        )
        assertEquals(99.6f, x, 0.1f)
        assertEquals(515.75f, y, 0.1f)
    }

    @Test
    fun pickupTileChangesTheRequiredFingerDestination() {
        val first = WoodokuPlacement.target(
            100f, 1138f, 20f, 323f, 85f, 0, 0, 3, 2, 0, 0
        )
        val last = WoodokuPlacement.target(
            166.3f, 1171.15f, 20f, 323f, 85f, 0, 0, 3, 2, 2, 1
        )
        assertEquals(66.3f, last.first - first.first, 0.01f)
        assertEquals(33.15f, last.second - first.second, 0.01f)
    }
}
