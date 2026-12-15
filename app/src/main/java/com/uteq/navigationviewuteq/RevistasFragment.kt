package com.uteq.navigationviewuteq

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment

class RevistasFragment : Fragment(R.layout.fragment_revistas) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<Button>(R.id.btn_revista_1).setOnClickListener {
            mostrarRevista(R.string.revista_1, R.string.revista_1_detalle)
        }
        view.findViewById<Button>(R.id.btn_revista_2).setOnClickListener {
            mostrarRevista(R.string.revista_2, R.string.revista_2_detalle)
        }

        // Solo la primera vez: al rotar, Android restaura el fragment por su cuenta
        if (childFragmentManager.findFragmentById(R.id.contenedor_revista) == null) {
            mostrarRevista(R.string.revista_1, R.string.revista_1_detalle)
        }
    }

    /** Navegación manual: FragmentManager + FragmentTransaction. */
    private fun mostrarRevista(titulo: Int, detalle: Int) {
        childFragmentManager.beginTransaction()
            .replace(R.id.contenedor_revista, RevistaDetalleFragment.crear(titulo, detalle))
            .commit()
    }
}
