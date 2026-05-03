package com.example.greenbitepedidos

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class PagoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pago)

        val txtResumen = findViewById<TextView>(R.id.txtResumen)
        val total = Carrito.productos.sumOf { it.precio }

        txtResumen.text = """
            Pedido confirmado ✅
            Dirección: ${Carrito.direccion}
            Total pagado: $%.2f
            ¡Gracias por tu compra en GreenBite!
        """.trimIndent().format(total)

        // Limpia el carrito
        Carrito.productos.clear()
    }
}
