package ni.edu.uam.apptest


import ni.edu.uam.apptest.logic.GestorTareas
import ni.edu.uam.apptest.model.EstadoTarea
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test


class GestorTareasTest {

    private lateinit var gestorTareas: GestorTareas

    @Before
    fun configurar() {
        gestorTareas = GestorTareas()
    }

    @Test
    fun agregarTarea_listaIncrementaEnUno() {
        gestorTareas.agregarTarea("Estudiar Kotlin")

        val total = gestorTareas.obtenerTodasLasTareas().size

        assertEquals(1, total)
    }

    @Test
    fun eliminarTarea_tareaDesapareceDeLaLista() {
        val tarea = gestorTareas.agregarTarea("Hacer tarea")

        gestorTareas.eliminarTarea(tarea.id)

        val lista = gestorTareas.obtenerTodasLasTareas()

        assertTrue(lista.none { it.id == tarea.id })
    }

    @Test
    fun completarTarea_estadoCambiaACompletada() {
        val tarea = gestorTareas.agregarTarea("Leer capítulo")

        gestorTareas.marcarTareaComoCompletada(tarea.id)

        val tareaActualizada = gestorTareas.obtenerTodasLasTareas().first()

        assertEquals(EstadoTarea.COMPLETADA, tareaActualizada.estado)
    }

    @Test
    fun contarTareasPendientes_retornaValorCorrecto() {
        val tarea1 = gestorTareas.agregarTarea("Tarea 1")
        gestorTareas.agregarTarea("Tarea 2")

        gestorTareas.marcarTareaComoCompletada(tarea1.id)

        val pendientes = gestorTareas.contarTareasPendientes()

        assertEquals(1, pendientes)
    }

    @Test
    fun listaVacia_retornaCeroPendientes() {
        val pendientes = gestorTareas.contarTareasPendientes()

        assertEquals(0, pendientes)
    }
}