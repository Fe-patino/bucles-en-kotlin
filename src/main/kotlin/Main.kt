package org.example

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val name = "Kotlin" //val inmutable var mutable
    var asignatura: String = "Programacion"
    var nota = 4.0
    var numeroDecimal = 5.99f
    var letra = 's'
    var num1 = 34
    var num2 = 5
    var enterolargo = 8L
    var aprobo = false
    // String, Long, Char, Boolean, Int,Float.....

    println("Estas cursando $asignatura y tiene calificacion de: $nota")// signo peso agarra la variable
    println("¿Aprobo?:${nota >= 4.0} ") // para hacer programacion la $ al principio (condicionales)
    println("La suma es : ${num1 + num2}")
    println("Aprueba:${if (nota >= 4.0) "Aprobado" else "Reprobado"}")
    var aprobado = if (nota >= 4.0) "Aprobado" else "Repobrado"
    //operadores logicos: and/or-->&&/||
    var reporte = """
        ***Asignatura:${asignatura.uppercase()}
        **Calificacion:$nota
        **Aprobo:$aprobado
    """.trimMargin()
    println(reporte)
    //parseo o conversion de tipos de variables
    var texto = "43"
    var numeroEntero = texto.toInt()
    // toFloat, toInt,toString,toChar....
    var contador = 2
    contador+=3//contador = contador + 3
    contador *4// contador = contador * 4

    var diaSemana = 5
    when(diaSemana){
        1-> println("Lunes")
        2-> println("Martes")
        3-> println("Miercoles")
        4-> println("Juves")
        5-> println("Viernes")
        6,7 -> println("Fin de semana")
        else -> println("Numero ingresado invalido")
    }







    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    println("Hello, " + name + "!")

    for (i in 1..5) {
        //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
        // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
        println("i = $i")
    }
    var res = sumar(n1=8,n2=89)
    println(res)
}
fun sumar(n1: Int,n2: Int): Int{ // debo declarar la variable despues del () con :
    var resultado = n1 + n2
    return resultado
}
