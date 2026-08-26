package org.example

fun main() {
    val playlist = mutableListOf("Esclava remix, Ella se contradice")
    var opcion = 0
    while (opcion != 8) {
        println("""Playlist""")
        println("op.1- Agregar cancion al final de la lista")
        println("op.2- Agregar canción en una posición específica (índice)")
        println("op.3-Eliminar canción por nombre")
        println("op.4-Mostrar la playlist numerada")
        println("op.5-Buscar si una canción existe (contains)")
        println("op.6- Invertir el orden de la playlist (reversed)")
        println("op.7-Ordenar la playlist alfabéticamente (sorted")
        println("op-8-Salir")
        println("Seleccione una opcion: ")
        opcion = readLine()?.toIntOrNull() ?: 0

        when(opcion){
            1->{
                println("Ingrese el nombre de la cancion")
                val cancion = readLine()?:""
                //verifica si alguien escribio algo
                if (cancion.trim()=="") println("debe ingresar un nombre de cacion")

                else{
                    playlist.add(cancion)
                    println("Cancion agregada exitosamente")
                }
            }
            2->{
                println("Ingrese la posicion donde lo desea guardad(1 a${playlist.size})")
                val pos:Int= readLine()?.toIntOrNull()?:0
                if(pos in 1..playlist.size)
                    println("ingrese el nombre de la cacion: ")
                    val cancion = readLine()?:""
                    if(cancion.trim()=="")println("debe ingresar el nombre de la cancion")
                    else{
                        playlist.add(index = pos-1, element =cancion )
                    }

            }
            3->{
                println("Ingrese nombre de la cancin a eliminar: ")
                val cancion = readLine() ?: ""
                //eliminar la cancion
                if(cancion.trim()=="")println("Debe ingresar un nombre de cancion")
                else{
                    if(playlist.remove(element = cancion)) println("cancion: $cancion eliminada")
                    else println("$cancion no existe dentro de la playlist")
                }

            }
            4->{
                println("-------Playlist de canciones")
                if (playlist.size==0)println("la playlist esta vacio")
                else playlist.forEachIndexed { pos,cancion -> println("${pos+1}.$cancion") }

            }
            5->{
                println("Ingrese el nombre de la cancion")
                val cancion = readLine()?:""
                //verifica si alguien escribio algo
                if (cancion.trim()=="") println("debe ingresar un nombre de cacion")

                else{
                    if (playlist.contains(cancion))println("$cancion dentro de la playlist")
                    else println("$cancion no encontrada en la playlist")

                }
            }
            6->{
                val invertido = playlist.reversed()// invierte la lista generada por una nueva
                playlist.clear()// vaciar la lista
                playlist.addAll(invertido)
                println("playlist invertida")

            }
            7->{
                val ordenado = playlist.sorted()// ordena
                playlist.clear()
                playlist.addAll(elements = ordenado)
                println("Playlist ordenada")
            }
            8->
                println("Gracias por usar el sistema")
                else -> println("opcion seleccionada invalida")





        }
    }
}



















