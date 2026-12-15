package com.uteq.navigationviewuteq

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class ClientesFragment : Fragment(R.layout.fragment_clientes) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val nombres = resources.getStringArray(R.array.clientes_nombres)
        val lista = view.findViewById<ListView>(R.id.lista_clientes)
        lista.adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_list_item_single_choice,
            nombres
        )
        lista.setItemChecked(0, true)

        // La acción del nav_graph abre el detalle y le envía el cliente elegido
        view.findViewById<Button>(R.id.btn_detalle).setOnClickListener {
            findNavController().navigate(
                R.id.action_clientes_to_detalle,
                Bundle().apply {
                    putInt(DetalleFragment.ARG_POSICION, lista.checkedItemPosition)
                }
            )
        }
    }
}
