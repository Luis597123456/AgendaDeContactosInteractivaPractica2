package com.example.agendadecontactosinteractiva

fun main()
{
    val agenda = Agenda()
    var salir = false;
    do {
        println("////////////AGENDA////////////")
        println("Selecciona una opción:")
        println("1. Añadir contacto")
        println("2. Mostrar contacto")
        println("3. Buscar contacto")
        println("4. Salir")

        // Leer la opción
        val opcion = readLine()
        ////////////
        when (opcion) {
            "1" -> {
                print("Nombre: ")
                val nombre = readLine() ?: ""
                print("Teléfono: ")
                val telefono = readLine() ?: ""
                agenda.agregarContacto(nombre, telefono)
            }
            "2" -> {
                agenda.mostrarTodosLosContactos()
            }
            "3" -> {
                print("Buscar contacto: ")
                val nombre = readLine() ?: ""
                val contacto = agenda.buscarContacto(nombre)
                if (contacto != null) {
                    println("Encontrado: ${contacto.nombre} - ${contacto.telefono}")
                } else {
                    println("No se encontró el contacto")
                }
            }
            "4" -> {
                println("Saliendo...")
                salir = true
            }
            else -> {
                println("Opción no válida vuelve a intentar con 1, 2, 3 o 4")
            }
        }
    } while (!salir)
}