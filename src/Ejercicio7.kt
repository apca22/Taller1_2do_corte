/**
 * Función principal donde se usa una expresión lambda para filtrar números pares.
 */
fun main() {
    val numeros = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)  // Lista de números

    // Lambda que filtra números pares de la lista
    val pares = numeros.filter { it % 2 == 0 }

    println("Números pares: $pares")
}
