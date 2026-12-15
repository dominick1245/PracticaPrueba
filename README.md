# UTEQ Móvil: NavigationView y Fragments

Aplicación Android nativa en Kotlin con un menú de navegación lateral. Usa una sola Activity y cambia el contenido mediante fragments.

Práctica del Tema 8 de Aplicaciones Móviles, Ingeniería de Software, UTEQ.

## Funcionalidades

- Menú lateral con cabecera personalizada y siete opciones: Inicio, Clientes, Productos, Noticias, Revistas, Videos y TikTok.
- El menú se cierra al elegir una opción y mantiene marcada la sección activa.
- La Toolbar cambia el título y muestra ☰ en las secciones principales o ← en el detalle.
- Clientes permite elegir un cliente y abrir su detalle.
- Revistas cambia el contenido con `FragmentManager` y `FragmentTransaction`.

Los datos de clientes, productos y noticias son de ejemplo.

## Componentes

| Componente | Archivo | Función |
| --- | --- | --- |
| DrawerLayout | `res/layout/activity_main.xml` | Contenedor que abre y cierra el menú |
| NavigationView | `res/menu/drawer_menu.xml`, `res/layout/nav_header.xml` | Opciones y cabecera del menú |
| MaterialToolbar | `res/layout/activity_main.xml` | Título y botón del menú |
| NavHostFragment | `res/navigation/nav_graph.xml` | Muestra el fragment seleccionado |
| MainActivity | `MainActivity.kt` | Atiende `setNavigationItemSelectedListener` y conecta la navegación |

## Capturas

### Menú lateral
![Menú lateral en Inicio y en Clientes](capturas/menu.png)

### Inicio, Clientes y Detalle
![Inicio, Clientes y Detalle del cliente](capturas/clientes.png)

### Productos, Noticias, Revistas y Videos
![Productos, Noticias, Revistas y Videos](capturas/secciones.png)

## Cómo ejecutarlo

1. Clonar el repositorio y abrirlo en Android Studio.
2. Esperar a que termine la sincronización de Gradle.
3. Elegir un emulador o un celular con Android 7.0 o superior y ejecutar.

## Tecnologías

Kotlin, Material Design 3, AndroidX Navigation 2.10.2, DrawerLayout 1.2.0 y CircleImageView 3.1.0.
