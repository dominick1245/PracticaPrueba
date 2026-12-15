package com.uteq.navigationviewuteq

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment

class VideosFragment : Fragment(R.layout.fragment_videos) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<Button>(R.id.btn_videos).setOnClickListener {
            abrirEnlace("https://www.youtube.com/results?search_query=UTEQ+Quevedo")
        }
    }
}
