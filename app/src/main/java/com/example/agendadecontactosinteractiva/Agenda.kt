package com.example.agendadecontactosinteractiva

class Agenda {
    private val contactos = mutableListOf<Contacto>()
    ///Declaracion de la función
    fun agregarContacto(nombre:String, telefono:String){///<---recibe dos parametros

        val contacto = Contacto(nombre,telefono)///<---guardamos los dos parametros en val contacto
        contactos.add(contacto)
        println("Contacto guardado correctamente: $nombre, $telefono")
    }
    fun mostrarTodosLosContactos()
    {
        if(contactos.isEmpty())
        {
            println("No hay contactos existentes:");
        }
        else{
//            println("Lista de contactos: ")
            var numero = 1
            for (contacto in contactos) {
                println("$numero. Nombre: ${contacto.nombre} \n Teléfono: ${contacto.telefono}")
                numero++
            }
        }
    }
    fun buscarContacto(nombre: String): Contacto? {
        for (contacto in contactos) {
            if (contacto.nombre.lowercase() == nombre.lowercase()) {
                return contacto
            }
        }
        return null
    }
}