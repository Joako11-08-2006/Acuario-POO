package acuario

fun main() {
    println("========= PARTE 4: Constructores =========")

    val acuario1 = Acuario()
    acuario1.imprimirTamano()

    val acuario2 = Acuario(ancho = 25)
    acuario2.imprimirTamano()

    val acuario3 = Acuario(alto = 35, largo = 110)
    acuario3.imprimirTamano()

    val acuario4 = Acuario(ancho = 25, alto = 35, largo = 110)
    acuario4.imprimirTamano()

    val acuario6 = Acuario(numeroDePeces = 29)
    acuario6.imprimirTamano()

    val acuario7 = Acuario(numeroDePeces = 29)
    acuario7.imprimirTamano()
    acuario7.volumen = 70
    acuario7.imprimirTamano()

    println("\n========= PARTE 5: Herencia =========")

    val acuarioRectangular = Acuario(largo = 25, ancho = 25, alto = 40)
    acuarioRectangular.imprimirTamano()

    val miTorre = TanqueTorre(diametro = 25, alto = 45)
    miTorre.imprimirTamano()

    println("Probando cambio de volumen en torre...")
    miTorre.volumen = 60
    miTorre.imprimirTamano()
}
