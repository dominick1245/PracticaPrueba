package com.uteq.navigationviewuteq

import android.os.Bundle
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.NavController
import androidx.navigation.NavOptions
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.NavigationUI
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Evita que las barras del sistema tapen el contenido
        val content = findViewById<View>(R.id.main_content)
        ViewCompat.setOnApplyWindowInsetsListener(content) { v, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        // 1. Referencias a los controles
        val drawer = findViewById<DrawerLayout>(R.id.drawer_layout)
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        val navView = findViewById<NavigationView>(R.id.nav_view)
        val host = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = host.navController

        // 2. Destinos principales: muestran el icono de menú. Los demás muestran la flecha Atrás
        val config = AppBarConfiguration(
            setOf(
                R.id.homeFragment,
                R.id.clientesFragment,
                R.id.productosFragment,
                R.id.noticiasFragment,
                R.id.revistasFragment,
                R.id.videosFragment,
                R.id.tiktokFragment
            ),
            drawer
        )

        // 3. La Toolbar cambia sola el título y el icono según el fragment visible
        NavigationUI.setupWithNavController(toolbar, navController, config)

        // 4. Evento del menú: abre el fragment elegido y cierra el panel
        navView.setNavigationItemSelectedListener { item ->
            abrirSeccion(navController, item.itemId)
            drawer.closeDrawer(GravityCompat.START)
            true
        }

        // 5. Mantiene marcada la opción activa, también al volver con Atrás
        navController.addOnDestinationChangedListener { _, destino, _ ->
            navView.setCheckedItem(destino.id)
        }

        // 6. Si el menú está abierto, el botón Atrás primero lo cierra
        val cerrarMenu = object : OnBackPressedCallback(drawer.isDrawerOpen(GravityCompat.START)) {
            override fun handleOnBackPressed() {
                drawer.closeDrawer(GravityCompat.START)
            }
        }
        onBackPressedDispatcher.addCallback(this, cerrarMenu)
        drawer.addDrawerListener(object : DrawerLayout.SimpleDrawerListener() {
            override fun onDrawerOpened(drawerView: View) {
                cerrarMenu.isEnabled = true
            }

            override fun onDrawerClosed(drawerView: View) {
                cerrarMenu.isEnabled = false
            }
        })
    }

    /** El id del menú es igual al id del fragment en nav_graph, por eso se navega directo. */
    private fun abrirSeccion(navController: NavController, id: Int) {
        if (navController.currentDestination?.id == id) return
        val opciones = NavOptions.Builder()
            .setLaunchSingleTop(true)
            // Deja solo Inicio debajo, para no acumular pantallas en la pila
            .setPopUpTo(R.id.homeFragment, false)
            .build()
        navController.navigate(id, null, opciones)
    }
}
