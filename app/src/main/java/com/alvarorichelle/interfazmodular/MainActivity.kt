package com.alvarorichelle.interfazmodular

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        configurarProducto(R.id.producto1, "Botella ECO", "12,90 €")
        configurarProducto(R.id.producto2, "Mochila BackPack", "45,00 €")
        configurarProducto(R.id.producto3, "Brújula con GPS", "29,90 €")
    }
    private fun configurarProducto(idInclude: Int, nombre: String, precio: String) {
        val tarjeta = findViewById<View>(idInclude)
        tarjeta.findViewById<TextView>(R.id.tvNombre).text = nombre
        tarjeta.findViewById<TextView>(R.id.tvPrecio).text = precio
    }
}