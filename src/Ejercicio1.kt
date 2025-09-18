fun main() {
    // Se pide un número al usuario
    print("Ingresa un número: ")
    val numero = readLine()!!.toInt()

    // Lambda es para calcular el factorial
    val factorial: (Int) -> Int = { n ->
        var resultado = 1
        for (i in 1..n) {
            resultado *= i
        }
        resultado
    }

    // Se muestra el resultado
    println("El factorial de $numero es ${factorial(numero)}")
}
