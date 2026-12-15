package com.uteq.navigationviewuteq

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class RevistaDetalleFragment : Fragment(R.layout.fragment_revista_detalle) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val datos = requireArguments()
        view.findViewById<TextView>(R.id.txt_revista).setText(datos.getInt(ARG_TITULO))
        view.findViewById<TextView>(R.id.txt_descripcion).setText(datos.getInt(ARG_DETALLE))
    }

    companion object {
        private const val ARG_TITULO = "titulo"
        private const val ARG_DETALLE = "detalle"

        fun crear(titulo: Int, detalle: Int) = RevistaDetalleFragment().apply {
            arguments = Bundle().apply {
                putInt(ARG_TITULO, titulo)
                putInt(ARG_DETALLE, detalle)
            }
        }
    }
}
