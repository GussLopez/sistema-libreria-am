package com.example.acciondemejora

/**
 * Project: AccionDeMejora
 * From: com.example.acciondemejora
 * Created by: gusta
 * On: 07/07/2026
 * All rights reserved: 2026
 */

val tituloLibros = mutableListOf<String>()
val autorLibros = mutableListOf<String>()
val cantidadEjemplares = mutableListOf<Int>()

fun main() {
    var accionMenu: Int
    var isActive = true
    do {
        mostrarMenu()
        accionMenu = readln().toInt()

        if (accionMenu == 1) {
            registrarLibro()
        } else if (accionMenu == 2) {
            registrarPrestamo()
        } else if (accionMenu == 3) {
            consultarLibro()
        } else if (accionMenu == 4) {
            mostrarEstadisticas()
        } else if (accionMenu == 5) {
            println("Saliendo....")
            isActive = false
        }
    } while (isActive)
}

fun registrarLibro() {
    println("====== REGRISTRAR LIBRO ======")
    println("Ingresa el titulo  del libro")
    val tituloLibro = readln()
    if (tituloLibro.trim() == "") {
        println("No se permiten titulos vacios")
        return
    }
    if (tituloLibro.lowercase() in tituloLibros) {
        println("Este libro ya existe")
        return
    }
    println("Ingresa el autor del libro")
    val autorLibro = readln()
    if (autorLibro.trim() == "") {
        println("No se permiten autores vacios")
        return
    }
    println("Ingresa la cantidad de libros disponibles")
    val cantidadLibro = readln().toInt()
    if (cantidadLibro <= 0) {
        println("La cantidad inicial debe ser mayor que cero")
        return;
    }
    tituloLibros.add(tituloLibro.lowercase())
    autorLibros.add(autorLibro.lowercase())
    cantidadEjemplares.add(cantidadLibro)
    println("Libro registrado")
    println(tituloLibros)
    println(autorLibros)
    println(cantidadEjemplares)
    return
}
fun registrarPrestamo() {
    println("====== REGRISTRAR PRESTAMO ======")
    if (tituloLibros.isEmpty()) {
        println("No hay libros registrados para prestamos")
        return
    }
    println("Libros $tituloLibros")
    println("Ingresa el titulo del libro")
    val tituloLibroSeleccionado = readln()
    val indiceLibro = tituloLibros.indexOf(tituloLibroSeleccionado)
    if(existeLibro(tituloLibroSeleccionado)) {
        println("Ingresa la cantidad de ejemplares solicitados")
        val cantidadSolicitada = readln().toInt()
        if (cantidadSolicitada <= 0) {
            println("Tiene que ser mayor a 1")
            return;
        }
        if (cantidadSolicitada > cantidadEjemplares[indiceLibro]) {
            println("No hay suficientes libros para prestarte")
            return;
        }
        cantidadEjemplares[indiceLibro] -= cantidadSolicitada
        println("Cantidad restante ${cantidadEjemplares[indiceLibro]}")
        return
    } else {
        println("Este libro no existe")
        return
    }
}

fun consultarLibro() {
    println("====== CONSULTAR LIBRO ======")
    if (tituloLibros.isEmpty()) {
        println("No hay libros registrados")
        return
    }
    println("Libros: $tituloLibros")
    println("Ingresa el titulo del libro")
    val tituloLibroSeleccionado = readln()
    val indiceLibro = tituloLibros.indexOf(tituloLibroSeleccionado)
    if(existeLibro(tituloLibroSeleccionado)) {
        println("""
            Titulo: ${tituloLibros[indiceLibro]}
            Autor: ${autorLibros[indiceLibro]}
            Ejemplares disponibles: ${cantidadEjemplares[indiceLibro]}
            Estado: ${obtenerEstado(cantidadEjemplares[indiceLibro])}
            
        """.trimIndent())

        return
    } else {
        println("Este libro no existe")
        return
    }

}
fun mostrarEstadisticas() {
    println("====== ESTADISTICAS ======")

    if (tituloLibros.isEmpty()) {
        println("No hay libros registrados")
        return
    }

    var totalLibrosRegistrados = 0
    var totalEjemplaresDisponibles = 0
    var libroMayor = tituloLibros[0]
    var ejemplaresMayor = cantidadEjemplares[0]

    var libroMenor = tituloLibros[0]
    var ejemplaresMenor = cantidadEjemplares[0]
    var librosAgotados = 0
    var librosDisponibles = 0

    var i = 0

    while (i < tituloLibros.size) {
        val tituloActual = tituloLibros[i]
        val ejemplaresActuales = cantidadEjemplares[i]

        totalLibrosRegistrados++
        totalEjemplaresDisponibles += ejemplaresActuales

        if (ejemplaresActuales > ejemplaresMayor) {
            ejemplaresMayor = ejemplaresActuales
            libroMayor = tituloActual
        }

        if (ejemplaresActuales < ejemplaresMenor) {
            ejemplaresMenor = ejemplaresActuales
            libroMenor = tituloActual
        }

        if (ejemplaresActuales == 0) {
            librosAgotados++
        } else {
            librosDisponibles++
        }

        i++
    }

    val promedioEjemplares = totalEjemplaresDisponibles / totalLibrosRegistrados

    println("""
        Total de libros registrados: $totalLibrosRegistrados
        Total de ejemplares disponibles: $totalEjemplaresDisponibles
        Promedio de ejemplares por libro: $promedioEjemplares
        Libro con mayor cantidad de ejemplares: $libroMayor $ejemplaresMayor ejemplaes
        Libro con menor cantidad de ejemplares: $libroMenor $ejemplaresMenor ejemplares
        Cantidad de libros agotados: $librosAgotados
        Cantidad de libros disponibles: $librosDisponibles
    """.trimIndent())
}

fun mostrarMenu() {
    println("""
        ========= BIBLIOTECA ESCOLAR ========= 
        
        1. Registrar libro 
        2. Registrar préstamo 
        3. Consultar libro 
        4. Mostrar estadísticas 
        5. Salir Seleccione una opción:
    """.trimIndent())
}

fun existeLibro(nombre: String): Boolean {
    return tituloLibros.indexOf(nombre) >= 0
}

fun obtenerEstado(estado: Int): String {
    when(estado) {
        0 -> return "Agotado"
        in 1..2 -> return "Pocas existencias"
        else -> return  "Disponible"
    }
}