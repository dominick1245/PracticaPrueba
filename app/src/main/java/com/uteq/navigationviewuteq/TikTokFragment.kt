package com.uteq.navigationviewuteq

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment

class TikTokFragment : Fragment(R.layout.fragment_tiktok) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<Button>(R.id.btn_tiktok).setOnClickListener {
            abrirEnlace("https://www.tiktok.com/search?q=UTEQ%20Quevedo")
        }
    }
}
