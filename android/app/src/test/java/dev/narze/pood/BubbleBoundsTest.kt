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
}
