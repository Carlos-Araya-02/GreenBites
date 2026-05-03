package com.example.greenbitepedidos

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Lista fija de productos (nombre y precio)
    private val productos = listOf(
        Producto("Ensalada César", 5.50),
        Producto("Wrap Vegano", 6.75),
        Producto("Smoothie Verde", 4.20),
        Producto("Bowl de Quinoa", 7.10)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val listView = findViewById<ListView>(R.id.listaProductos)
        val botonCarrito = findViewById<Button>(R.id.btnVerCarrito)

        // Adaptador para mostrar los productos en lista
        val adapter = ProductoAdapter(this, productos)
        listView.adapter = adapter

        // Al hacer click en un producto, lo agrega al carrito
        listView.setOnItemClickListener { _, _, position, _ ->
            Carrito.agregarProducto(productos[position])
        }

        // Ir al carrito
        botonCarrito.setOnClickListener {
            val intent = Intent(this, CarritoActivity::class.java)
            startActivity(intent)
        }
    }
}
