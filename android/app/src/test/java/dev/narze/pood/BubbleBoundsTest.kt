package dev.narze.pood

import org.junit.Assert.assertEquals
import org.junit.Test

class BubbleBoundsTest {
    @Test fun keepsPositionInsideArea() = assertEquals(300, BubbleBounds.clamp(300, area = 2000, size = 150))

    @Test fun clampsNegativeToZero() = assertEquals(0, BubbleBounds.clamp(-40, area = 2000, size = 150))

    // The whole bubble must stay on screen, or its visible part can sit under the nav bar where touches do not reach it.
    @Test fun clampsBottomEdgeSoWholeBubbleIsVisible() = assertEquals(1850, BubbleBounds.clamp(1999, area = 2000, size = 150))

    @Test fun clampsRightEdge() = assertEquals(930, BubbleBounds.clamp(1070, area = 1080, size = 150))

    @Test fun contentLargerThanAreaPinsToZero() = assertEquals(0, BubbleBounds.clamp(500, area = 100, size = 150))

    @Test fun leftHalfDocksLeft() = assertEquals(false, BubbleBounds.dockRight(x = 100, area = 1080, size = 150))

    @Test fun rightHalfDocksRight() = assertEquals(true, BubbleBounds.dockRight(x = 930, area = 1080, size = 150))

    @Test fun centerDocksRight() = assertEquals(true, BubbleBounds.dockRight(x = 466, area = 1080, size = 150))

    @Test fun hiddenBubbleSlidesTowardItsEdge() {
        assertEquals(28, BubbleBounds.peekOffsetDp(dockRight = true, hidden = true, hideDp = 28))
        assertEquals(-28, BubbleBounds.peekOffsetDp(dockRight = false, hidden = true, hideDp = 28))
    }

    @Test fun visibleBubbleHasNoOffset() = assertEquals(0, BubbleBounds.peekOffsetDp(dockRight = true, hidden = false, hideDp = 28))
}
