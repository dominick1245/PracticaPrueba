package com.uteq.navigationviewuteq

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class DetalleFragment : Fragment(R.layout.fragment_detalle) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Posición del cliente enviada desde ClientesFragment
        val posicion = arguments?.getInt(ARG_POSICION) ?: 0
        val nombre = resources.getStringArray(R.array.clientes_nombres)[posicion]
        val correo = resources.getStringArray(R.array.clientes_correos)[posicion]
        val ciudad = resources.getStringArray(R.array.clientes_ciudades)[posicion]

        view.findViewById<TextView>(R.id.txt_nombre).text = nombre
        view.findViewById<TextView>(R.id.txt_correo).text = getString(R.string.correo, correo)
        view.findViewById<TextView>(R.id.txt_ciudad).text = getString(R.string.ciudad, ciudad)

        view.findViewById<Button>(R.id.btn_volver).setOnClickListener {
            findNavController().popBackStack()
        }
    }

    companion object {
        const val ARG_POSICION = "posicion"
    }
}
