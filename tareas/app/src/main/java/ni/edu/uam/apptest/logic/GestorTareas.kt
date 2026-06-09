package ni.edu.uam.apptest.logic

import ni.edu.uam.apptest.model.EstadoTarea
import ni.edu.uam.apptest.model.Tarea


class GestorTareas {

    private val tareas = mutableListOf<Tarea>()
    private var siguienteId = 1

    fun agregarTarea(titulo: String, descripcion: String = ""): Tarea {
        require(titulo.isNotBlank()) {
            "El título de la tarea no puede estar vacío."
        }

        val tarea = Tarea(
            id = siguienteId++,
            titulo = titulo.trim(),
            descripcion = descripcion.trim()
        )

        tareas.add(tarea)
        return tarea
    }

    fun eliminarTarea(id: Int): Boolean {
        return tareas.removeIf { it.id == id }
    }

    fun marcarTareaComoCompletada(id: Int): Boolean {
        val index = tareas.indexOfFirst { it.id == id }

        if (index == -1) {
            return false
        }

        val tareaActual = tareas[index]

        tareas[index] = tareaActual.copy(
            estado = EstadoTarea.COMPLETADA
        )

        return true
    }

    fun obtenerTodasLasTareas(): List<Tarea> {
        return tareas.toList()
    }

    fun obtenerTareasPendientes(): List<Tarea> {
        return tareas.filter { it.estado == EstadoTarea.PENDIENTE }
    }

    fun obtenerTareasCompletadas(): List<Tarea> {
        return tareas.filter { it.estado == EstadoTarea.COMPLETADA }
    }

    fun contarTareasPendientes(): Int {
        return obtenerTareasPendientes().size
    }

    fun ordenarTareasAlfabeticamente(): List<Tarea> {
        return tareas.sortedBy { it.titulo.lowercase() }
    }

    fun obtenerPorcentajeCompletadas(): Double {
        if (tareas.isEmpty()) {
            return 0.0
        }

        val completadas = obtenerTareasCompletadas().size
        return completadas * 100.0 / tareas.size
    }
}