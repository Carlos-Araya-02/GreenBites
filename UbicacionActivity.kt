package com.example.greenbitepedidos

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class UbicacionActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ubicacion)

        val editDireccion = findViewById<EditText>(R.id.editDireccion)
        val botonPagar = findViewById<Button>(R.id.btnPagar)

        botonPagar.setOnClickListener {
            val direccion = editDireccion.text.toString()
            if (direccion.isNotEmpty()) {
                Carrito.direccion = direccion
                startActivity(Intent(this, PagoActivity::class.java))
            } else {
                editDireccion.error = "Ingrese una dirección"
            }
        }
    }
}
