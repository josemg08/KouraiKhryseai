package ar.imagin.kouraikhryseai.compose.ui.theme

import android.os.Looper
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ar.imagin.kouraikhryseai.compose.ui.theme.colors.ExtendedColorScheme
import ar.imagin.kouraikhryseai.compose.ui.theme.colors.getDefaultDarkExtendedColors
import ar.imagin.kouraikhryseai.compose.ui.theme.colors.getDefaultLightExtendedColors
import ar.imagin.kouraikhryseai.compose.ui.theme.dimens.SWOptimizationConstants
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class KThemeTest {
    private fun compose(content: @Composable () -> Unit) {
        Robolectric.buildActivity(ComponentActivity::class.java).setup().get().setContent(content = content)
        shadowOf(Looper.getMainLooper()).idle()
    }

    private fun assertScale(delta: Float) {
        var spacing = 0.dp
        var bodySize = 0.sp
        compose {
            spacing = KTokens.dimensions.spacing.spacing16
            bodySize = KTokens.typography.bodyLarge.fontSize
        }
        assertEquals((16 * delta).dp, spacing)
        assertEquals((16 * delta).sp, bodySize)
    }

    @Test
    @Config(qualifiers = "sw360dp-w800dp-h360dp-land")
    fun landscapePhone_usesPhoneSizes() = assertScale(1f)

    @Test
    @Config(qualifiers = "sw800dp-w1280dp-h800dp-land")
    fun tablet_usesLargeSizes() = assertScale(SWOptimizationConstants.LARGE_SCREEN_DELTA)

    @Test
    fun darkTheme_withOnlyCustomLightExtendedScheme_usesDefaultDark() {
        KThemeConfigHolder.init(
            KThemeConfig(KColorConfig(lightExtendedColorScheme = getDefaultLightExtendedColors()))
        )
        var colors: ExtendedColorScheme? = null
        try {
            compose { KTheme(darkTheme = true) { colors = KTokens.extendedColors } }
        } finally {
            KThemeConfigHolder.init(KThemeConfig())
        }
        assertEquals(getDefaultDarkExtendedColors(), colors)
    }
}
