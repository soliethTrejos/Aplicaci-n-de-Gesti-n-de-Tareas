package ni.edu.uam.apptest


import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import ni.edu.uam.apptest.ui.theme.TareasScreen
import ni.edu.uam.apptest.viewmodel.TareasViewModel
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class TareasScreenTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Before
    fun configurarPantalla() {
        composeRule.setContent {
            TareasScreen(
                viewModel = TareasViewModel()
            )
        }
    }

    @Test
    fun agregarTarea_tareaApareceEnPantalla() {
        composeRule.onNodeWithTag("campoTitulo")
            .performTextInput("Comprar materiales")

        composeRule.onNodeWithTag("botonAgregar")
            .performClick()

        composeRule.onNodeWithText("Comprar materiales")
            .assertIsDisplayed()
    }

    @Test
    fun botonAgregar_respondeAlClicCorrectamente() {
        composeRule.onNodeWithTag("campoTitulo")
            .performTextInput("Estudiar pruebas")

        composeRule.onNodeWithTag("botonAgregar")
            .performClick()

        composeRule.onNodeWithTag("contadorPendientes")
            .assertTextContains("1")
    }

    @Test
    fun eliminarTarea_tareaDesapareceDeLaLista() {
        composeRule.onNodeWithTag("campoTitulo")
            .performTextInput("Tarea para eliminar")

        composeRule.onNodeWithTag("botonAgregar")
            .performClick()

        composeRule.onNodeWithTag("eliminar_1")
            .performClick()

        composeRule.onNodeWithText("Tarea para eliminar")
            .assertDoesNotExist()
    }

    @Test
    fun mostrarPendientes_cantidadEsCorrecta() {
        composeRule.onNodeWithTag("campoTitulo")
            .performTextInput("Tarea 1")

        composeRule.onNodeWithTag("botonAgregar")
            .performClick()

        composeRule.onNodeWithTag("campoTitulo")
            .performTextInput("Tarea 2")

        composeRule.onNodeWithTag("botonAgregar")
            .performClick()

        composeRule.onNodeWithTag("completar_1")
            .performClick()

        composeRule.onNodeWithTag("contadorPendientes")
            .assertTextContains("1")
    }

    @Test
    fun campoEntrada_aceptaTextoCorrectamente() {
        composeRule.onNodeWithTag("campoTitulo")
            .performTextInput("Leer libro")

        composeRule.onNodeWithTag("campoTitulo")
            .assertTextContains("Leer libro")
    }
}