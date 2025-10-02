# PokeAPIRetrofitTRAE - Explorador de Pokémon para Android

Este proyecto es una aplicación Android desarrollada en Kotlin que permite a los usuarios explorar una lista de Pokémon, ver sus detalles y filtrarlos por tipo. Utiliza la [PokeAPI v2](https://pokeapi.co/) como fuente de datos y hace uso de bibliotecas modernas de Android para su construcción.

El código fuente está completamente comentado para facilitar su comprensión y mantenimiento.

## Características Principales

*   **Listado de Pokémon:** Muestra una lista de Pokémon con sus nombres e imágenes.
*   **Detalle de Pokémon:** Al hacer clic en un Pokémon, se muestra una pantalla con información detallada, incluyendo:
    *   ID, nombre, altura, peso.
    *   Tipos.
    *   Sprites (imagen oficial).
    *   Estadísticas base.
*   **Filtrado por Tipo:** Permite filtrar la lista de Pokémon según su tipo (ej. Fuego, Agua) utilizando la navegación inferior.
*   **Búsqueda de Pokémon:** Incluye una barra de búsqueda para filtrar Pokémon por nombre en la lista actualmente visible.
*   **Interfaz de Usuario Moderna:** Construida con componentes de Material Design.

## Tecnologías y Bibliotecas Utilizadas

*   **Lenguaje:** Kotlin
*   **Red:**
    *   **Retrofit:** Para realizar solicitudes HTTP a la PokeAPI de forma declarativa.
    *   **Gson:** Para la serialización y deserialización de objetos JSON.
*   **Interfaz de Usuario (UI):**
    *   **XML Layouts:** Para definir la estructura de la interfaz de usuario.
    *   **RecyclerView:** Para mostrar listas de Pokémon de manera eficiente.
    *   **CardView:** Para presentar la información de cada Pokémon en tarjetas.
    *   **Material Components:** Para botones, barra de búsqueda, Bottom Navigation View y estilo general.
    *   **View Binding:** Para acceder a las vistas de forma segura y concisa.
    *   **Glide:** Para la carga y visualización de imágenes (sprites de Pokémon).
*   **Concurrencia:**
    *   **Kotlin Coroutines (`lifecycleScope`):** Para manejar operaciones asíncronas (como llamadas de red) directamente en las Activities de forma eficiente y sin bloquear el hilo principal.
*   **Otros:**
    *   **Parcelize:** Para generar automáticamente la implementación de `Parcelable` para pasar objetos entre componentes.

## Estructura del Proyecto y Componentes Clave

### 1. AndroidManifest.xml

El `AndroidManifest.xml` define la estructura esencial de la aplicación:

*   **Permisos:**
    *   `android.permission.INTERNET`: Necesario para que la aplicación pueda realizar llamadas a la PokeAPI.
*   **Actividades Declaradas:**
    *   `com.miapp.pokeapiretrofittrae.ui.MainActivity`:
        *   Es el punto de entrada principal de la aplicación (`LAUNCHER`).
        *   Responsable de mostrar la lista de Pokémon, la barra de búsqueda y la navegación inferior.
        *   Realiza las llamadas a la API y gestiona la lista de Pokémon directamente.
        *   Exportada para ser visible por el sistema.
    *   `com.miapp.pokeapiretrofittrae.ui.PokemonDetailActivity`:
        *   Muestra los detalles de un Pokémon seleccionado.
        *   Realiza la llamada a la API para obtener los detalles del Pokémon directamente.
        *   No exportada, solo accesible desde dentro de la aplicación.
*   **Configuración de la Aplicación:**
    *   Iconos (`ic_launcher`, `ic_launcher_round`).
    *   Etiqueta (`app_name`).
    *   Tema (`Theme.PokeAPIRetrofitTRAE`).
    *   Reglas de backup y extracción de datos.

### 2. Archivos de Programación (Kotlin)

#### a. Paquete `api`

*   **`PokeApiService.kt`:** Interfaz de Retrofit que define los endpoints de la PokeAPI que se van a consumir.
*   **`RetrofitClient.kt`:** Objeto Singleton que configura y provee una instancia de Retrofit y del `PokeApiService`.

#### b. Paquete `model` (Data Classes)

Representan la estructura de los datos recibidos de la API.
*   **`PokemonListItem.kt`:** Un Pokémon en la lista (nombre y URL).
*   **`PokemonResponse.kt`:** Respuesta de la API para la lista paginada.
*   **`PokemonDetail.kt`:** Detalles completos de un Pokémon (implementa `Parcelable`).
*   **`PokemonTypeResponse.kt`:** Respuesta de la API para Pokémon por tipo.
*   **`PokemonSlot.kt`:** Un Pokémon dentro de la respuesta de tipo.
*   **`PokemonResource.kt`:** Información básica de un Pokémon (nombre y URL).

#### c. Paquete `ui` (User Interface)

*   **`MainActivity.kt`:**
    *   Configura `RecyclerView`, `PokemonAdapter`, `SearchView`, `BottomNavigationView`.
    *   Realiza llamadas a la API usando `RetrofitClient.apiService` dentro de `lifecycleScope.launch`.
    *   Gestiona directamente la lista de Pokémon y actualiza el adaptador.
*   **`PokemonDetailActivity.kt`:**
    *   Recibe el ID del Pokémon.
    *   Solicita y muestra los detalles del Pokémon realizando llamadas a la API con `lifecycleScope.launch`.
*   **Paquete `adapter`:**
    *   **`PokemonAdapter.kt`:** Adaptador para `RecyclerView` usando `ListAdapter` y `DiffUtil`.

### 3. Recursos (`res` folder)

#### a. `drawable`

*   **`search_background.xml`:** Fondo para `SearchView`.
*   Iconos para `SearchView` (opcional) y `BottomNavigationView`.

#### b. `layout`

*   **`activity_main.xml`:** Layout para `MainActivity` (SearchView, RecyclerView, BottomNavigationView, ProgressBar).
*   **`activity_pokemon_detail.xml`:** Layout para `PokemonDetailActivity` (ImageView, TextViews, ProgressBar).
*   **`item_pokemon.xml`:** Layout para cada ítem en el RecyclerView (CardView, ImageView, TextView).

#### c. `menu`

*   **`bottom_nav_menu.xml`:** Ítems para la `BottomNavigationView`.

#### d. `values`

*   **`colors.xml`:** Colores de la aplicación.
*   **`strings.xml`:** Cadenas de texto.
*   **`styles.xml` / `themes.xml`:** Tema principal y estilos personalizados.

## API Utilizada

Este proyecto consume datos de la **PokeAPI V2**.
*   **URL Base:** `https://pokeapi.co/api/v2/`
*   **Endpoints utilizados:** `/pokemon`, `/pokemon/{id_o_nombre}`, `/type/{id_o_nombre}`.

## Cómo Ejecutar

1.  Clona este repositorio.
2.  Abre el proyecto en Android Studio.
3.  Asegúrate de tener un emulador configurado o un dispositivo Android conectado.
4.  Ejecuta la aplicación.

## Futuras Mejoras (Sugerencias)

*   Implementar una arquitectura más robusta como MVVM con `ViewModel` y `LiveData`/`Flow` para separar mejor las responsabilidades y facilitar el testing.
*   Añadir una base de datos local (Room) para cachear los datos y permitir el uso offline.
*   Implementar paginación adecuada con la biblioteca Paging 3.
*   Añadir más filtros (ej. por generación, habilidad).
*   Mejorar las animaciones y transiciones.
*   Escribir pruebas unitarias y de instrumentación.
