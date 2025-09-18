fun main() {
    // Se lee una lista de números separados por espacios
    print("Ingresa una lista de números separados por espacios: ")
    val numeros = readLine()!!.split(" ").map { it.toDouble() }

    // Lambda es para calcular el promedio
    val promedio: (List<Double>) -> Double = { lista ->
        lista.sum() / lista.size
    }

    // Se muestra el resultado
    println("El promedio es: ${promedio(numeros)}")
}
