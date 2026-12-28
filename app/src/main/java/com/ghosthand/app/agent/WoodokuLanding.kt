package com.ghosthand.app.agent

internal object WoodokuLanding {
    fun findUnique(
        before: Array<BooleanArray>,
        after: Array<BooleanArray>,
        cells: List<Pair<Int, Int>>,
        width: Int,
        height: Int
    ): Pair<Int, Int>? {
        var result: Pair<Int, Int>? = null
        for (x in 0..before.size - width) for (y in 0..before[0].size - height) {
            if (cells.any { (dx, dy) -> before[x + dx][y + dy] }) continue
            if (!matches(before, after, cells, x, y)) continue
            if (result != null) return null
            result = x to y
        }
        return result
    }

    fun matches(
        before: Array<BooleanArray>,
        after: Array<BooleanArray>,
        cells: List<Pair<Int, Int>>,
        x: Int,
        y: Int
    ): Boolean {
        val cols = before.size
        val rows = before[0].size
        val placed = Array(cols) { before[it].clone() }
        cells.forEach { (dx, dy) -> placed[x + dx][y + dy] = true }
        val fullRows = BooleanArray(rows) { row -> (0 until cols).all { placed[it][row] } }
        val fullCols = BooleanArray(cols) { col -> (0 until rows).all { placed[col][it] } }
        // A balloon tile already on a cleared line may survive the clear.
        return (0 until cols).all { col ->
            (0 until rows).all { row ->
                if (fullRows[row] || fullCols[col]) {
                    !after[col][row] || before[col][row]
                } else {
                    after[col][row] == placed[col][row]
                }
            }
        }
    }
}
