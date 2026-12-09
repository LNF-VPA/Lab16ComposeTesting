package com.example.lab16composetesting

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import org.junit.Rule
import org.junit.Test

class TipScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun tipScreen_calculatesTipWhenButtonClicked() {
        composeTestRule.setContent {
            TipScreen()
        }

        composeTestRule.onNodeWithText("Monto").performTextInput("200")
        composeTestRule.onNodeWithText("Porcentaje").performTextInput("10")
        composeTestRule.onNodeWithText("Calcular").performClick()

        composeTestRule.onNodeWithText("Propina: 20.0").assertIsDisplayed()
    }
}