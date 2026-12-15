package com.uteq.navigationviewuteq

import android.content.ActivityNotFoundException
import android.content.Intent
import android.widget.Toast
import androidx.core.net.toUri
import androidx.fragment.app.Fragment

/** Abre una dirección web en el navegador o en la aplicación que corresponda. */
fun Fragment.abrirEnlace(url: String) {
    try {
        startActivity(Intent(Intent.ACTION_VIEW, url.toUri()))
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(requireContext(), R.string.sin_navegador, Toast.LENGTH_SHORT).show()
    }
}
