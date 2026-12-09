package com.example.lab16composetesting

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performTextReplacement
import org.junit.Rule
import org.junit.Test

class TipScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun tipScreen_calculatesTipAndTotalWhenButtonClicked() {
        composeTestRule.setContent {
            TipScreen()
        }

        composeTestRule.onNodeWithText("Monto").performTextInput("200")
        composeTestRule.onNodeWithText("Porcentaje").performTextReplacement("10")
        composeTestRule.onNodeWithText("Calcular").performClick()

        composeTestRule.onNodeWithText("Propina: 20.0").assertIsDisplayed()
        composeTestRule.onNodeWithText("Total a pagar: 220.0").assertIsDisplayed()
    }

    @Test
    fun tipScreen_clearButton_resetsValues() {
        composeTestRule.setContent {
            TipScreen()
        }

        composeTestRule.onNodeWithText("Monto").performTextInput("100")
        composeTestRule.onNodeWithText("Calcular").performClick()
        composeTestRule.onNodeWithText("Limpiar").performClick()

        composeTestRule.onNodeWithText("Propina: 0.0").assertIsDisplayed()
        composeTestRule.onNodeWithText("Total a pagar: 0.0").assertIsDisplayed()
    }
}