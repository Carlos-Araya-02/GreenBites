package com.example.greenbitepedidos

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class CarritoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_carrito)

        val listaCarrito = findViewById<ListView>(R.id.listaCarrito)
        val textoTotal = findViewById<TextView>(R.id.txtTotal)
        val botonUbicacion = findViewById<Button>(R.id.btnUbicacion)

        // Muestra los productos en el carrito
        val nombres = Carrito.productos.map { "${it.nombre} - $${it.precio}" }
        listaCarrito.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, nombres)

        // Calcula el total
        val total = Carrito.productos.sumOf { it.precio }
        textoTotal.text = "Total: $%.2f".format(total)

        // Ir a selección de ubicación
        botonUbicacion.setOnClickListener {
            startActivity(Intent(this, UbicacionActivity::class.java))
        }
    }
}
