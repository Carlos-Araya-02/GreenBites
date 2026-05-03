package com.example.greenbitepedidos

object Carrito {
    val productos = mutableListOf<Producto>()
    var direccion: String = ""

    fun agregarProducto(producto: Producto) {
        productos.add(producto)
    }
}
