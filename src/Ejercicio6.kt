/**
 * Interfaz Operaciones con métodos para sumar y restar.
 */
interface Operaciones {

    /**
     * Método para sumar dos números enteros.
     */
    fun sumar(a: Int, b: Int): Int

    /**
     * Método para restar dos números enteros.
     */
    fun restar(a: Int, b: Int): Int
}

/**
 * Clase Calculadora que implementa la interfaz Operaciones.
 */
class Calculadora : Operaciones {

    override fun sumar(a: Int, b: Int) = a + b

    override fun restar(a: Int, b: Int) = a - b
}

/**
 * Función principal para probar los métodos de la Calculadora.
 */
fun main() {
    val calc = Calculadora()
    println("Suma: ${calc.sumar(5, 3)}")
    println("Resta: ${calc.restar(5, 3)}")
}
