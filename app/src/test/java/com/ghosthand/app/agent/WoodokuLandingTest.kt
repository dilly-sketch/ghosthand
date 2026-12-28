package com.ghosthand.app.agent

import org.junit.Assert.assertFalse
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class WoodokuLandingTest {
    @Test
    fun clearedLineCanRetainAnExistingBalloonTile() {
        val before = arrayOf(
            booleanArrayOf(true, false),
            booleanArrayOf(true, false),
            booleanArrayOf(false, false)
        )
        val after = arrayOf(
            booleanArrayOf(false, false),
            booleanArrayOf(true, false),
            booleanArrayOf(false, false)
        )
        assertTrue(WoodokuLanding.matches(before, after, listOf(0 to 0), 2, 0))
    }

    @Test
    fun newBlockCannotSurviveItsClearedLine() {
        val before = arrayOf(booleanArrayOf(true), booleanArrayOf(false))
        val after = arrayOf(booleanArrayOf(false), booleanArrayOf(true))
        assertFalse(WoodokuLanding.matches(before, after, listOf(0 to 0), 1, 0))
    }

    @Test
    fun cellsOutsideClearedLinesMustMatchThePlacement() {
        val before = arrayOf(booleanArrayOf(false, false), booleanArrayOf(false, false))
        val wrong = arrayOf(booleanArrayOf(false, false), booleanArrayOf(true, false))
        assertFalse(WoodokuLanding.matches(before, wrong, listOf(0 to 0), 0, 0))
    }

    @Test
    fun uniqueLandingIsFoundAcrossTheWholeBoard() {
        val before = Array(8) { BooleanArray(8) }
        val after = Array(8) { BooleanArray(8) }
        after[7][7] = true
        assertEquals(7 to 7, WoodokuLanding.findUnique(before, after, listOf(0 to 0), 1, 1))
    }

    @Test
    fun ambiguousLineClearsAreNotTreatedAsConfirmed() {
        val before = arrayOf(booleanArrayOf(true, false), booleanArrayOf(false, true))
        val after = Array(2) { BooleanArray(2) }
        assertNull(WoodokuLanding.findUnique(before, after, listOf(0 to 0), 1, 1))
    }
}
