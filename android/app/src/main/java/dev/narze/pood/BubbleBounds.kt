package dev.narze.pood

object BubbleBounds {
    /** Clamps a window's top or left [pos] so that a window of [size] stays fully inside an [area] of that length. */
    fun clamp(pos: Int, area: Int, size: Int): Int = pos.coerceIn(0, (area - size).coerceAtLeast(0))

    fun clamp(pos: Float, area: Int, size: Int): Float = pos.coerceIn(0f, (area - size).coerceAtLeast(0).toFloat())

    /** Which screen edge a bubble at [x] snaps to: the nearer one, the right on a tie. */
    fun dockRight(x: Int, area: Int, size: Int): Boolean = x + size / 2 > area / 2

    /** Horizontal shift in dp that tucks a [hidden] bubble [hideDp] past the edge it is docked to. */
    fun peekOffsetDp(dockRight: Boolean, hidden: Boolean, hideDp: Int): Int = if (!hidden) 0 else if (dockRight) hideDp else -hideDp
}
