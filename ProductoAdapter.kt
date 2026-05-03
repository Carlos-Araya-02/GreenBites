package com.example.greenbitepedidos

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.ArrayAdapter

class ProductoAdapter(context: Context, private val lista: List<Producto>) :
    ArrayAdapter<Producto>(context, 0, lista) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_producto, parent, false)

        val producto = lista[position]
        view.findViewById<TextView>(R.id.txtNombre).text = producto.nombre
        view.findViewById<TextView>(R.id.txtPrecio).text = "$${producto.precio}"

        return view
    }
}
