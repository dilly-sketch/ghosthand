package com.ghosthand.app.agent

internal object WoodokuPlacement {
    // Measured for Woodoku Blast with a 2:1 physical-to-logical display ratio:
    // the lifted piece moves two screen pixels for each pixel of finger motion.
    fun target(
        grabX: Float, grabY: Float,
        boardX: Float, boardY: Float, cell: Float,
        x: Int, y: Int, width: Int, height: Int, anchorX: Int, anchorY: Int
    ): Pair<Float, Float> {
        val trayPitch = cell * 0.39f
        val trayCenterX = grabX + (width / 2f - anchorX - 0.5f) * trayPitch
        val trayCenterY = grabY + (height / 2f - anchorY - 0.5f) * trayPitch
        val liftedCenterY = trayCenterY - (height + 2f) * cell
        val targetX = boardX + (x + width / 2f) * cell
        val targetY = boardY + (y + height / 2f) * cell
        return (grabX + (targetX - trayCenterX) / 2f) to
            (grabY + (targetY - liftedCenterY) / 2f)
    }
}
