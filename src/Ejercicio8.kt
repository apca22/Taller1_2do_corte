/**
 * Data class que representa una tarea con descripción y estado de completado.
 */
data class Tarea(val descripcion: String, var completada: Boolean = false)

/**
 * Clase que organiza tareas: agregar, mostrar y marcar completadas.
 */
class OrganizadorTareas {

    // Lista mutable para almacenar tareas
    private val tareas = mutableListOf<Tarea>()

    /**
     * Método para agregar una nueva tarea.
     */
    fun agregarTarea(descripcion: String) {
        tareas.add(Tarea(descripcion))
    }

    /**
     * Método para mostrar todas las tareas y su estado.
     */
    fun verTareas() {
        if (tareas.isEmpty()) {
            println("No hay tareas registradas.")
        } else {
            tareas.forEachIndexed { index, tarea ->
                val estado = if (tarea.completada) "✔" else "✘"
                println("${index + 1}. [$estado] ${tarea.descripcion}")
            }
        }
    }

    /**
     * Método para marcar una tarea como completada usando su índice.
     */
    fun marcarCompletada(indice: Int) {
        if (indice in 1..tareas.size) {
            tareas[indice - 1].completada = true
            println("Tarea ${indice} marcada como completada.")
        } else {
            println("Índice inválido.")
        }
    }
}

/**
 * Función principal para probar la clase OrganizadorTareas.
 */
fun main() {
    val organizador = OrganizadorTareas()

    organizador.agregarTarea("Estudiar para el examen de matemáticas")
    organizador.agregarTarea("Entregar proyecto de programación")
    organizador.verTareas()            // Mostrar tareas
    organizador.marcarCompletada(1)    // Marcar la primera tarea como completada
    organizador.verTareas()            // Mostrar tareas actualizadas
}
