package dev.narze.pood

object BubbleBounds {
    /** Clamps a window's top or left [pos] so that a window of [size] stays fully inside an [area] of that length. */
    fun clamp(pos: Int, area: Int, size: Int): Int = pos.coerceIn(0, (area - size).coerceAtLeast(0))

    fun clamp(pos: Float, area: Int, size: Int): Float = pos.coerceIn(0f, (area - size).coerceAtLeast(0).toFloat())
}
