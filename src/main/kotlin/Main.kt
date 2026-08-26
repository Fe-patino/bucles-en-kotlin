package org.example

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    //lista para la playlist
    val playlist = mutableListOf("work", "que quieres de mi")
    //ciclo para mostrar el menu
    var opcion = 0
    while (opcion != 8){
        println("****** Playlist de Canciones ******")
        println("1.- Agregar Canciones al Final")
        println("2.- Agregar cancion en una posicion especifica")
        println("3.- Eliminar cancion por su nombre ")
        println("4.- Mostrar Playlist")
        println("5.- Buscar si una cancione existe")
        println("6.- Invertir orden")
        println("7.- Ordenar alfabeticamente")
        println("8.- Salir")
        println("Seleccione una opcion: ")
        opcion = readLine()?.toIntOrNull() ?: 0

        when(opcion){
            1 -> {
                println("Ingrese el nombre de la cancion:")
                val cancion = readLine() ?: ""
                playlist.add(cancion)
                println("La cancion: $cancion ha sodp agregada de manera exitosa")

            }
            2 -> {
                println("En que posicion desea agregar la cancion (0 a ${playlist.size}):")
                val pos = readLine()?.toIntOrNull() ?: 0
                println("Ingrese el nombre de la cancion: ")
                val cancion = readLine() ?: ""
                //validamos que la posicion este en el rango de la lista
                if(pos in 0..playlist.size) {
                    playlist.add(index = pos, element = cancion)
                    println("Cancion: $cancion ingresada correctamente")
                }else{
                    println("La posicion: $pos esta fuera del rango indicado")
                }


            }
            3 ->{
                println("Ingrese nombre de la cancin a eliminar: ")
                val cancion = readLine() ?: ""
                //eliminar la cancion
                if(playlist.remove(element = cancion)) println("cancion: $cancion eliminada")
                else println("No se encontro la cancion: $cancion en la playlist")

            }
            4 -> {
                println("*** Lista de Canciones ***")
                playlist.forEachIndexed { i, cancion -> println("${i + 1}. $cancion") }
            }
            5 -> {
                println("Ingrese el nombre de la cancion a buscar")
                val cancion = readLine() ?: ""
                //verificamos si existe o no
                if(playlist.contains(cancion)) println("La cancion esta dentro de la playlist")
                else println("La cancion no se encuentra dentro de la playlist")
            }
            6 -> {
                val invertida = playlist.reversed() //devuelve la lista invertida
                playlist.clear() //borro el contenido de la lista
                playlist.addAll(elements = invertida) //agrego la lista invertida
                // se ouede mostrar con el forEachIndex si lo desea
                println("Lista invertida de manera correcta")
            }
            7 -> {
                val ordenada = playlist.sorted()
                playlist.clear()
                playlist.addAll(elements = ordenada)
                //se puede mostrar con el forEachIndex si lo desea
                println("Lista ordenada alfabeticamente de manera correcta")

            }
            8 -> {
                println("Gracias por usar el sistema")

            }
            else -> println("Opcion incorrecta")
        }
    }
}