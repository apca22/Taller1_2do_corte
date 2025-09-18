fun main() {
    // Lambda para generar los primeros 'n' números de Fibonacci
    val fibonacci: (Int) -> List<Int> = { cantidad ->
        val secuencia = mutableListOf(0, 1)
        while (secuencia.size < cantidad) {
            val siguiente = secuencia[secuencia.size - 1] + secuencia[secuencia.size - 2]
            secuencia.add(siguiente)
        }
        secuencia
    }

    // Se llama la lambda con 20
    val resultado = fibonacci(20)

    // Se muestra el resultado
    println("Los primeros 20 números de Fibonacci son: $resultado")
}
