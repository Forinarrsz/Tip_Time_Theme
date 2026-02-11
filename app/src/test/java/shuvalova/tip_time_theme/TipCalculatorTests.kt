package shuvalova.tip_time_theme
import org.junit.Assert.assertEquals
import org.junit.Test
import java.text.NumberFormat
class TipCalculatorTests {
    @Test
    fun calcTip_20percentNoRoundUp(){
        val amount = 10.00
        val tipPercent = 20.00
        val exeptedTip = NumberFormat.getCurrencyInstance().format(2)
        val actualTip = calcTip(amount = amount, tipPercent = tipPercent, false)
        assertEquals(exeptedTip,actualTip)
    }
}