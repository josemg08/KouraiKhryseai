package ar.imagin.kouraikhryseai.compose.ui.theme

import ar.imagin.kouraikhryseai.compose.ui.theme.colors.getDefaultDarkExtendedColors
import ar.imagin.kouraikhryseai.compose.ui.theme.colors.getDefaultLightExtendedColors
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertSame
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

// Robolectric because colour generation calls androidx ColorUtils.
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class KColorConfigTest {
    @Test
    fun customLightExtendedScheme_stillDefaultsDark() {
        val custom = getDefaultLightExtendedColors().copy(brand = getDefaultDarkExtendedColors().brand)
        val config = KColorConfig(lightExtendedColorScheme = custom)

        assertNotNull(config.darkColorsScheme) // sends KTheme down the dark branch
        assertEquals(getDefaultDarkExtendedColors(), config.darkExtendedColorScheme)
        assertSame(custom, config.lightExtendedColorScheme)
    }

    @Test
    fun customDarkExtendedScheme_stillDefaultsLight() {
        val custom = getDefaultDarkExtendedColors().copy(brand = getDefaultLightExtendedColors().brand)
        val config = KColorConfig(darkExtendedColorScheme = custom)

        assertEquals(getDefaultLightExtendedColors(), config.lightExtendedColorScheme)
        assertSame(custom, config.darkExtendedColorScheme)
    }
}
