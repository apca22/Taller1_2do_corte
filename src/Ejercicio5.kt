/**
 * Clase Estudiante que hereda de Persona.
 * Añade una propiedad calificacion.
 */
class Estudiante(nombre: String, edad: Int, val calificacion: Double) : Persona(nombre, edad) {

    /**
     * Sobrescribe el método mostrarInfo para mostrar
     * además de nombre y edad, la calificación.
     */
    override fun mostrarInfo() {
        super.mostrarInfo()               // Llama al método de la clase base Persona
        println("Calificación: $calificacion") // Muestra la calificación del estudiante
    }
}

/**
 * Función principal que crea un objeto Estudiante
 * y muestra su información.
 */
fun main() {
    val estudiante = Estudiante("Arianna", 22, 9.5)  // Crear estudiante con datos
    estudiante.mostrarInfo()                         // Mostrar información incluyendo calificación
}
