// Define el paquete al que pertenece esta clase. Es una forma de organizar tu código.
package com.miapp.pokeapiretrofittrae.ui

// Importa clases necesarias de otras partes de Android o de tu proyecto.
import android.content.Intent // Para crear 'Intents', que se usan para iniciar otras Activities o comunicar acciones.
import android.content.res.ColorStateList // Para manejar listas de colores que cambian según el estado de una vista.
import android.os.Bundle // Para pasar datos entre estados de una Activity (ej. al rotar la pantalla).
import android.util.Log // Para escribir mensajes de depuración en Logcat.
import android.view.LayoutInflater // Para 'inflar' (crear) vistas desde archivos XML de layout.
import android.view.View // Clase base para todos los componentes de la interfaz de usuario.
import androidx.appcompat.app.AppCompatActivity // Clase base para Activities que usan la barra de herramientas de AppCompat y otras características.
import androidx.appcompat.widget.SearchView // Componente de UI para implementar una barra de búsqueda.
import androidx.core.content.ContextCompat // Clase de utilidad para acceder a características de versiones recientes de Android de forma compatible.
import androidx.lifecycle.lifecycleScope // Proporciona un 'scope' (ámbito) de Coroutines que está ligado al ciclo de vida de la Activity.
import androidx.recyclerview.widget.GridLayoutManager // Layout manager para RecyclerView que organiza los ítems en una cuadrícula.
import com.miapp.pokeapiretrofittrae.R // Contiene los IDs de todos los recursos de tu proyecto (layouts, strings, drawables, etc.).
import com.miapp.pokeapiretrofittrae.api.RetrofitClient // Tu clase personalizada para configurar y obtener el cliente Retrofit para llamadas API.
import com.miapp.pokeapiretrofittrae.databinding.ActivityMainBinding // Clase generada por View Binding para acceder a las vistas del layout activity_main.xml de forma segura.
import com.miapp.pokeapiretrofittrae.model.PokemonListItem // Tu modelo de datos que representa un ítem de Pokémon en la lista.
// Faltaban estas importaciones para los modelos de respuesta de tipo:
import com.miapp.pokeapiretrofittrae.model.PokemonTypeResponse
import com.miapp.pokeapiretrofittrae.model.PokemonSlot
import com.miapp.pokeapiretrofittrae.model.PokemonResource
import com.miapp.pokeapiretrofittrae.ui.adapter.PokemonAdapter // Tu adaptador personalizado para el RecyclerView que muestra la lista de Pokémon.
import kotlinx.coroutines.launch // Función para iniciar una nueva coroutine.
import retrofit2.HttpException // Excepción específica de Retrofit para errores HTTP (ej. 404, 500).
import java.io.IOException // Excepción para errores de entrada/salida (ej. problemas de red).
import java.util.Locale // Para operaciones dependientes de la configuración regional, como la capitalización de texto.


// Declara la clase MainActivity, que hereda de AppCompatActivity. Es el punto de entrada principal de tu UI.
class MainActivity : AppCompatActivity() {

    // Declara una variable 'binding' de tipo ActivityMainBinding.
    // 'lateinit' significa que se inicializará más tarde (en onCreate).
    // Se usará para acceder a las vistas del layout activity_main.xml.
    private lateinit var binding: ActivityMainBinding

    // Declara una variable 'adapter' para el RecyclerView.
    // También se inicializará más tarde.
    private lateinit var adapter: PokemonAdapter

    // Declara una lista para almacenar todos los Pokémon obtenidos de la API.
    // Inicialmente está vacía.
    private var allPokemonList: List<PokemonListItem> = emptyList()

    // Declara una lista para almacenar los Pokémon que se están mostrando actualmente en el RecyclerView.
    // Puede ser la lista completa o una lista filtrada (por tipo o por búsqueda).
    private var currentlyDisplayedList: List<PokemonListItem> = emptyList()

    // Métodoo que se llama cuando la Activity se crea por primera vez.
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState) // Llama al métodoo onCreate de la clase padre (AppCompatActivity).

        // Infla (crea las vistas) el layout activity_main.xml usando View Binding.
        // El resultado se asigna a la variable 'binding'.
        binding = ActivityMainBinding.inflate(layoutInflater)

        // Establece la vista de contenido de la Activity con la vista raíz obtenida del binding.
        setContentView(binding.root)

        // Llama a funciones para configurar los diferentes componentes de la UI.
        setupRecyclerView() // Configura el RecyclerView.
        setupSearchView() // Configura la barra de búsqueda (SearchView).
        setupBottomNavigation() // Configura la barra de navegación inferior.

        // Llama a la función para cargar la lista inicial de Pokémon desde la API.
        loadPokemonList()
    }

    // Función privada para configurar el RecyclerView.
    private fun setupRecyclerView() {
        // Crea una instancia de PokemonAdapter.
        // El lambda { pokemon -> ... } se ejecutará cuando un ítem del RecyclerView sea clickeado.
        adapter = PokemonAdapter { pokemon ->
            // Crea un Intent para iniciar PokemonDetailActivity.
            val intent = Intent(this, PokemonDetailActivity::class.java)
            // Añade el ID del Pokémon clickeado como un "extra" al Intent.
            // pokemon.getId() es un métodoo en tu clase PokemonListItem para obtener el ID de la URL.
            intent.putExtra("pokemon_id", pokemon.getId())
            // Inicia la PokemonDetailActivity.
            startActivity(intent)
        }

        // Establece el LayoutManager del RecyclerView como un GridLayoutManager.
        // Esto mostrará los ítems en una cuadrícula con 2 columnas.
        binding.recyclerView.layoutManager = GridLayoutManager(this, 2)
        // Asigna el adaptador creado al RecyclerView.
        binding.recyclerView.adapter = adapter
    }

    // Función privada para configurar el SearchView.
    private fun setupSearchView() {
        // Establece un listener para los eventos de texto del SearchView.
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            // Este métodoo se llama cuando el usuario envía la búsqueda (ej. presionando Enter).
            override fun onQueryTextSubmit(query: String?): Boolean {
                // No se necesita acción aquí si onQueryTextChange ya filtra en tiempo real.
                return false // Indica que el evento no ha sido completamente manejado por nosotros.
            }

            // Este métodoo se llama cada vez que el texto en el SearchView cambia.
            override fun onQueryTextChange(newText: String?): Boolean {
                filterPokemon(newText) // Llama a la función que filtra la lista de Pokémon según el texto ingresado.
                return true // Indica que el evento ha sido manejado.
            }
        })

        // --- NUEVO CÓDIGO PARA ACTIVAR AL CLICAR EN CUALQUIER PARTE ---
        binding.searchView.setOnClickListener {
            binding.searchView.isIconified = false // Asegura que esté expandido
            // No es estrictamente necesario si iconifiedByDefault es false, pero no hace daño
        }

        // Opcional: Para forzar el foco y mostrar el teclado si es la primera interacción
        // o si quieres que siempre se abra el teclado al tocarlo.
        // Esto puede ser un poco agresivo si el usuario solo quería ver la barra.
        // binding.searchView.setOnTouchListener { v, event ->
        //     if (event.action == MotionEvent.ACTION_UP) {
        //         binding.searchView.isIconified = false
        //         binding.searchView.requestFocus()
        //         val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        //         imm.showSoftInput(binding.searchView.findFocus(), 0)
        //     }
        //     false // Devuelve false para no consumir el evento y permitir otros listeners
        // }

        // Para que el campo de texto interno (SearchAutoComplete) tome el foco
        // cuando se hace clic en el área general del SearchView.
        val searchPlate = binding.searchView.findViewById<View>(androidx.appcompat.R.id.search_plate)
        searchPlate?.setOnClickListener {
            binding.searchView.isIconified = false // Expande si no lo está
            // Opcionalmente, puedes solicitar el foco explícitamente al campo de texto
            // binding.searchView.findViewById<EditText>(androidx.appcompat.R.id.search_src_text)?.requestFocus()
            // y mostrar el teclado si es necesario.
        }


        // Solo necesitas una instancia del clearButton y su listener
        val clearButton = binding.searchView.findViewById<View>(androidx.appcompat.R.id.search_close_btn)
        clearButton?.setOnClickListener {
            binding.searchView.setQuery("", false) // Limpia el texto del SearchView.
            filterPokemon("") // Restaura la lista (puede ser la filtrada por tipo o todos).
        }
    }

    // Función privada para configurar la barra de navegación inferior (BottomNavigationView).
    private fun setupBottomNavigation() {
        // Establece un listener para los eventos de selección de ítems en el BottomNavigationView.
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            // Si hay texto en el SearchView, lo limpiamos al cambiar de categoría.
            if (binding.searchView.query.isNotEmpty()) {
                binding.searchView.setQuery("", false) // Limpia el texto.
            }

            // Un 'when' (similar a un switch) para determinar qué ítem fue seleccionado.
            when (item.itemId) {
                // Si se seleccionó el ítem con ID 'nav_all' (definido en tu menu XML).
                R.id.nav_all -> {
                    currentlyDisplayedList = allPokemonList // La lista a mostrar es la lista completa de todos los Pokémon.
                    adapter.submitList(currentlyDisplayedList) // Actualiza el RecyclerView con esta lista.
                    // showLoading(false) // No es necesario si solo estamos cambiando la lista en memoria.
                    true // Indica que el evento ha sido manejado.
                }
                // Si se seleccionó el ítem con ID 'nav_fire'.
                R.id.nav_fire -> {
                    filterPokemonByType("fire") // Llama a la función para filtrar Pokémon por tipo "fire".
                    true // Indica que el evento ha sido manejado.
                }
                // Si se seleccionó el ítem con ID 'nav_water'.
                R.id.nav_water -> {
                    filterPokemonByType("water") // Llama a la función para filtrar Pokémon por tipo "water".
                    true // Indica que el evento ha sido manejado.
                }
                // Si no es ninguno de los anteriores.
                else -> false // Indica que el evento no ha sido manejado.
            }
        }
    }

    // Función privada para cargar la lista inicial de Pokémon desde la API.
    private fun loadPokemonList() {
        showLoading(true) // Muestra el ProgressBar.
        // Inicia una coroutine en el ámbito del ciclo de vida de la Activity.
        // Esto asegura que la coroutine se cancele si la Activity se destruye.
        lifecycleScope.launch {
            try { // Bloque try-catch para manejar posibles errores durante la llamada API.
                // Realiza la llamada a la API para obtener la lista de Pokémon.
                // Se piden 1000 Pokémon, empezando desde el offset 0.
                val response = RetrofitClient.apiService.getPokemonList(1000, 0)
                // Verifica si la respuesta de la API fue exitosa (código HTTP 2xx).
                if (response.isSuccessful) {
                    // Si la respuesta es exitosa, obtiene el cuerpo (body) de la respuesta.
                    // El 'let' se ejecuta solo si response.body() no es nulo.
                    response.body()?.let { pokemonResponse ->
                        allPokemonList = pokemonResponse.results // Guarda la lista de resultados en allPokemonList.
                        currentlyDisplayedList = allPokemonList // Inicialmente, la lista mostrada es la lista completa.
                        adapter.submitList(currentlyDisplayedList) // Actualiza el RecyclerView con la lista obtenida.
                    }
                } else { // Si la respuesta no fue exitosa (ej. error 404, 500).
                    Log.e("LoadPokemon", "Error loading Pokemon list: ${response.code()} ${response.message()}")
                    currentlyDisplayedList = emptyList() // En caso de error, mostrar una lista vacía.
                    adapter.submitList(currentlyDisplayedList)
                }
            } catch (e: HttpException) { // Captura errores HTTP específicos de Retrofit.
                Log.e("LoadPokemon", "HttpException: ${e.message}", e)
                currentlyDisplayedList = emptyList()
                adapter.submitList(currentlyDisplayedList)
            } catch (e: IOException) { // Captura errores de red/IO.
                Log.e("LoadPokemon", "IOException: ${e.message}", e)
                currentlyDisplayedList = emptyList()
                adapter.submitList(currentlyDisplayedList)
            } finally { // El bloque 'finally' se ejecuta siempre, haya o no error.
                showLoading(false) // Oculta el ProgressBar.
            }
        }
    }

    // Función privada para filtrar la lista de Pokémon basado en el texto de búsqueda (query).
    private fun filterPokemon(query: String?) {
        // La lista sobre la que se va a filtrar es la 'currentlyDisplayedList'
        // (que puede ser la lista completa o la ya filtrada por tipo).
        val listToFilter = currentlyDisplayedList

        // Si el query es nulo o está en blanco.
        if (query.isNullOrBlank()) {
            adapter.submitList(listToFilter) // Muestra la 'listToFilter' sin aplicar filtro de texto.
            return // Sale de la función.
        }

        // Filtra 'listToFilter'. Se queda con los Pokémon cuyo nombre contiene el 'query' (ignorando mayúsculas/minúsculas).
        val filteredList = listToFilter.filter {
            it.name.contains(query, ignoreCase = true)
        }
        adapter.submitList(filteredList) // Actualiza el RecyclerView con la lista filtrada por texto.
    }

    // Función privada para filtrar Pokémon por un tipo específico (ej. "fire", "water").
    private fun filterPokemonByType(type: String) {
        showLoading(true) // Muestra el ProgressBar.
        // Inicia una coroutine.
        lifecycleScope.launch {
            try { // Bloque try-catch para errores.
                // Determina el ID numérico del tipo basado en el string 'type'.
                val typeId = when (type) {
                    "fire" -> 10
                    "water" -> 11
                    else -> 0 // ID por defecto si el tipo no es reconocido.
                }

                // Si se encontró un typeId válido.
                if (typeId > 0) {
                    // Realiza la llamada API para obtener los Pokémon de ese tipo.
                    val response = RetrofitClient.apiService.getPokemonByType(typeId)
                    // Si la respuesta de la API es exitosa.
                    if (response.isSuccessful) {
                        // Si el cuerpo de la respuesta no es nulo.
                        response.body()?.let { typeResponse ->
                            // Mapea la respuesta de la API (que contiene PokemonSlot) a una lista de PokemonListItem.
                            // Cada 'pokemonSlot.pokemon' tiene 'name' y 'url'.
                            val pokemonListFromType = typeResponse.pokemon.map { pokemonSlot ->
                                PokemonListItem(
                                    name = pokemonSlot.pokemon.name,
                                    url = pokemonSlot.pokemon.url
                                )
                            }
                            currentlyDisplayedList = pokemonListFromType // Actualiza 'currentlyDisplayedList' con los Pokémon del tipo.
                            adapter.submitList(currentlyDisplayedList) // Actualiza el RecyclerView.
                        } ?: run { // Si el cuerpo de la respuesta es nulo.
                            Log.e("FilterByType", "Response body is null for type: $typeId")
                            currentlyDisplayedList = emptyList() // Mostrar lista vacía.
                            adapter.submitList(currentlyDisplayedList)
                        }
                    } else { // Si la respuesta de la API no fue exitosa.
                        Log.e("FilterByType", "API error for type $typeId: ${response.code()} ${response.message()}")
                        currentlyDisplayedList = allPokemonList // Como fallback, mostrar todos los Pokémon.
                        adapter.submitList(currentlyDisplayedList)
                    }
                } else { // Si el typeId no es válido (tipo no reconocido).
                    Log.w("FilterByType", "Unrecognized type: $type. Defaulting to all Pokemon.")
                    currentlyDisplayedList = allPokemonList // Mostrar todos los Pokémon.
                    adapter.submitList(currentlyDisplayedList)
                }
            } catch (e: HttpException) { // Captura errores HTTP.
                Log.e("FilterByType", "HttpException for type $type: ${e.message}", e)
                currentlyDisplayedList = allPokemonList // Fallback.
                adapter.submitList(currentlyDisplayedList)
            } catch (e: IOException) { // Captura errores de red/IO.
                Log.e("FilterByType", "IOException for type $type: ${e.message}", e)
                currentlyDisplayedList = allPokemonList // Fallback.
            } catch (e: Exception) { // Captura cualquier otra excepción general.
                Log.e("FilterByType", "General exception for type $type: ${e.message}", e)
                currentlyDisplayedList = allPokemonList // Fallback.
            } finally { // Se ejecuta siempre.
                showLoading(false) // Oculta el ProgressBar.
            }
        }
    }

    // Función privada para mostrar u ocultar el ProgressBar.
    private fun showLoading(isLoading: Boolean) {
        // Establece la visibilidad del ProgressBar.
        // Si isLoading es true, se hace VISIBLE; si es false, se hace GONE (oculto y no ocupa espacio).
        binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
    }
}
