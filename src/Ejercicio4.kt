// Archivo: Ejercicio4.kt

/**
 * Aparece una clase abierta (open) llamada Persona que representa a una persona
 * con dos propiedades: nombre y edad.
 */
open class Persona(val nombre: String, val edad: Int) {

    /**
     * Función para mostrar la información de la persona por consola.
     * Imprime el nombre y la edad.
     */
    open fun mostrarInfo() {
        println("Nombre: $nombre")
        println("Edad: $edad")
    }
}

/**
 * Función principal (main) que crea una instancia de Persona
 * y llama al método muestra informacion para mostrar sus datos.
 */
fun main() {
    val persona = Persona("Arianna", 22) // Crear objeto Persona con nombre y edad
    persona.mostrarInfo()            // Mostrar la información de la persona
}
