package ar.imagin.kouraikhryseai.compose.ui.theme.dimens

import org.junit.Assert.assertEquals
import org.junit.Test

class SWOptimizationConstantsTest {
    @Test
    fun delta_changesAtBreakpoints() {
        fun delta(width: Int) = SWOptimizationConstants.getDeltaForScreenWidth(width)

        assertEquals(SWOptimizationConstants.SMALL_SCREEN_DELTA, delta(319), 0f)
        assertEquals(1f, delta(320), 0f)
        assertEquals(1f, delta(599), 0f)
        assertEquals(SWOptimizationConstants.LARGE_SCREEN_DELTA, delta(600), 0f)
    }
}
