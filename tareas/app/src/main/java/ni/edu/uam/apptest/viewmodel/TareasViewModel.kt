package ni.edu.uam.apptest.viewmodel


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import ni.edu.uam.apptest.logic.GestorTareas
import ni.edu.uam.apptest.model.Tarea


enum class FiltroTarea {
    TODAS,
    PENDIENTES,
    COMPLETADAS
}

class TareasViewModel : ViewModel() {

    private val gestorTareas = GestorTareas()

    var tituloTarea by mutableStateOf("")
        private set

    var tareas by mutableStateOf<List<Tarea>>(emptyList())
        private set

    var filtroActual by mutableStateOf(FiltroTarea.TODAS)
        private set

    var ordenarAlfabeticamente by mutableStateOf(false)
        private set

    val cantidadPendientes: Int
        get() = gestorTareas.contarTareasPendientes()

    val porcentajeCompletadas: Double
        get() = gestorTareas.obtenerPorcentajeCompletadas()

    fun cambiarTitulo(nuevoTitulo: String) {
        tituloTarea = nuevoTitulo
    }

    fun agregarTarea() {
        if (tituloTarea.isBlank()) {
            return
        }

        gestorTareas.agregarTarea(tituloTarea)
        tituloTarea = ""
        actualizarLista()
    }

    fun eliminarTarea(id: Int) {
        gestorTareas.eliminarTarea(id)
        actualizarLista()
    }

    fun marcarComoCompletada(id: Int) {
        gestorTareas.marcarTareaComoCompletada(id)
        actualizarLista()
    }

    fun cambiarFiltro(filtro: FiltroTarea) {
        filtroActual = filtro
        actualizarLista()
    }

    fun cambiarOrdenamiento() {
        ordenarAlfabeticamente = !ordenarAlfabeticamente
        actualizarLista()
    }

    private fun actualizarLista() {
        var lista = when (filtroActual) {
            FiltroTarea.TODAS -> gestorTareas.obtenerTodasLasTareas()
            FiltroTarea.PENDIENTES -> gestorTareas.obtenerTareasPendientes()
            FiltroTarea.COMPLETADAS -> gestorTareas.obtenerTareasCompletadas()
        }

        if (ordenarAlfabeticamente) {
            lista = lista.sortedBy { it.titulo.lowercase() }
        }

        tareas = lista
    }
}