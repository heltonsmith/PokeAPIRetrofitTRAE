// Define el paquete al que pertenece esta clase.
package com.miapp.pokeapiretrofittrae.ui

// Importa clases y funciones necesarias.
import android.content.res.ColorStateList // No se usa si getColorForStat no existe y no se aplica progressTintList.
import android.os.Bundle // Usado para recibir el ID del Pokémon al iniciar la Activity.
import android.util.Log // Usado para registrar mensajes de depuración.
import android.view.LayoutInflater // Usado para crear vistas a partir de archivos XML (para las estadísticas).
import android.view.MenuItem // Representa un ítem en la barra de acción (el botón "atrás").
// android.view.View (Clase base para componentes UI, usada implícitamente).
import android.widget.TextView // Usado para mostrar texto (nombre, ID, altura, peso, y para las estadísticas si se crean directamente).
import androidx.appcompat.app.AppCompatActivity // Clase base para esta Activity, provee funcionalidades como la ActionBar.
import androidx.core.content.ContextCompat // No se usa directamente si getColorForStat/getColorForType no existen.
import androidx.lifecycle.lifecycleScope // Usado para lanzar coroutines que están ligadas al ciclo de vida de la Activity.
import com.bumptech.glide.Glide // Biblioteca para cargar y mostrar imágenes desde URLs.
import com.miapp.pokeapiretrofittrae.R // Acceso a los recursos de la aplicación.
import com.miapp.pokeapiretrofittrae.api.RetrofitClient // Tu clase para interactuar con la API de Pokémon.
import com.miapp.pokeapiretrofittrae.databinding.ActivityPokemonDetailBinding // Clase generada para View Binding.
import com.miapp.pokeapiretrofittrae.model.PokemonDetail // Modelo de datos para los detalles de un Pokémon.
// import com.miapp.pokeapiretrofittrae.model.StatSlot // Se usa en el forEach de pokemon.stats.
// import com.miapp.pokeapiretrofittrae.model.TypeSlot // Se usa en el forEach de pokemon.types.
import com.google.android.material.chip.Chip // Componente de UI para mostrar los tipos de Pokémon.
import kotlinx.coroutines.launch // Función para iniciar una coroutine.
import retrofit2.HttpException // Tipo de excepción para errores HTTP de Retrofit.
import java.io.IOException // Tipo de excepción para errores de entrada/salida.
import java.util.Locale // Usado para la capitalización de texto.

// Declaración de la clase PokemonDetailActivity.
class PokemonDetailActivity : AppCompatActivity() {

    // Declara una variable para el View Binding.
    private lateinit var binding: ActivityPokemonDetailBinding

    // Métodoo llamado cuando la Activity es creada.
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState) // Llama al onCreate de la clase padre.

        // Infla el layout y lo asigna al binding.
        binding = ActivityPokemonDetailBinding.inflate(layoutInflater)
        // Establece la vista de contenido.
        setContentView(binding.root)

        // Habilita el botón "atrás" en la ActionBar.
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        // Establece el título de la ActionBar. (R.string.pokemon_details debe existir en strings.xml)
        supportActionBar?.title = getString(R.string.pokemon_details)

        // Obtiene el ID del Pokémon del Intent.
        val pokemonId = intent.getIntExtra("pokemon_id", 0)

        // Verifica si el ID es válido.
        if (pokemonId > 0) {
            // Carga los detalles del Pokémon.
            loadPokemonDetails(pokemonId)
        } else {
            // Registra un error y cierra la Activity si el ID no es válido.
            Log.e("PokemonDetail", "ID de Pokémon inválido recibido.")
            finish()
        }
    }

    // Función para cargar los detalles del Pokémon desde la API.
    private fun loadPokemonDetails(id: Int) {
        // Llama a showLoading para indicar inicio de carga (suponiendo que showLoading tiene efecto).
        showLoading(true)
        // Lanza una coroutine.
        lifecycleScope.launch {
            try { // Bloque try para manejo de errores.
                // Llama a la API para obtener detalles.
                val response = RetrofitClient.apiService.getPokemonDetail(id)
                // Verifica si la respuesta fue exitosa.
                if (response.isSuccessful) {
                    // Obtiene el cuerpo de la respuesta.
                    response.body()?.let { pokemon ->
                        // Muestra los detalles en la UI.
                        displayPokemonDetails(pokemon)
                    } ?: run { // Si el cuerpo es nulo.
                        Log.e("PokemonDetail", "Cuerpo de respuesta nulo para Pokémon ID: $id")
                    }
                } else { // Si la respuesta no fue exitosa.
                    Log.e("PokemonDetail", "Error al cargar detalles de Pokémon ID $id: ${response.code()} ${response.message()}")
                }
            } catch (e: HttpException) { // Captura errores HTTP.
                Log.e("PokemonDetail", "HttpException al cargar detalles: ${e.message}", e)
            } catch (e: IOException) { // Captura errores de red/IO.
                Log.e("PokemonDetail", "IOException al cargar detalles: ${e.message}", e)
            } finally { // Bloque finally se ejecuta siempre.
                // Llama a showLoading para indicar fin de carga.
                showLoading(false)
            }
        }
    }

    // Función para mostrar los detalles del Pokémon en la UI.
    private fun displayPokemonDetails(pokemon: PokemonDetail) {
        // Establece el nombre del Pokémon, capitalizando la primera letra.
        binding.tvPokemonNameDetail.text = pokemon.name.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() }
        // Establece el ID del Pokémon, formateado a 3 dígitos.
        binding.tvPokemonId.text = "#${pokemon.id.toString().padStart(3, '0')}"

        // Calcula y muestra la altura en metros.
        val heightInMeters = pokemon.height / 10.0
        binding.tvPokemonHeight.text = "Altura: ${heightInMeters} m"

        // Calcula y muestra el peso en kilogramos.
        val weightInKg = pokemon.weight / 10.0
        binding.tvPokemonWeight.text = "Peso: ${weightInKg} kg"

        // Obtiene la URL de la imagen (prioriza official-artwork).
        val imageUrl = pokemon.sprites.other?.officialArtwork?.frontDefault
            ?: pokemon.sprites.frontDefault

        // Carga la imagen usando Glide si la URL no es nula.
        imageUrl?.let { url ->
            Glide.with(this)
                .load(url)
                .into(binding.ivPokemonDetail)
        } ?: run { // Si la URL es nula.
            binding.ivPokemonDetail.setImageDrawable(null) // O simplemente no establece nada si la URL es nula
            Log.w("PokemonDetail", "No se encontró URL de imagen para ${pokemon.name}")
        }

        // Limpia Chips anteriores.
        binding.chipGroupTypes.removeAllViews()
        // Itera sobre los tipos del Pokémon.
        pokemon.types.forEach { typeSlot ->
            val chip = Chip(this) // Crea un nuevo Chip.
            // Establece el texto del Chip con el nombre del tipo capitalizado.
            chip.text = typeSlot.type.name.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() }
            chip.isClickable = false // El Chip no es clickeable.
            chip.isCheckable = false // El Chip no es seleccionable.
            // (La línea original chip.setChipBackgroundColorResource(getColorForType(typeSlot.type.name)) se omite si getColorForType no existe)
            // Si no se establece un color de fondo, usará el color por defecto del Chip.
            binding.chipGroupTypes.addView(chip) // Añade el Chip al ChipGroup.
        }

        // Limpia vistas de estadísticas anteriores.
        binding.statsContainer.removeAllViews()
        // Obtiene un LayoutInflater.
        // val layoutInflater = LayoutInflater.from(this) // Esta línea se usa si se infla un layout para cada stat.

        // Itera sobre las estadísticas del Pokémon.
        pokemon.stats.forEach { statSlot ->
            // En el código original, se inflaba 'item_pokemon_stat.xml'.
            // Si ese layout no existe o la intención era crear TextViews directamente:
            val statView = TextView(this) // Crea un TextView programáticamente para cada estadística.
            // Establece el texto del TextView con el nombre de la estadística y su valor base.
            // El nombre de la estadística se capitaliza.
            statView.text = "${statSlot.stat.name.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() }}: ${statSlot.baseStat}"
            // (La lógica original de ProgressBar y su coloración se omite si 'item_pokemon_stat.xml' y funciones auxiliares no existen)
            binding.statsContainer.addView(statView) // Añade el TextView al statsContainer.
        }
    }

    // Función para mostrar/ocultar un indicador de carga.
    // El cuerpo de esta función estaba comentado en el código original.
    private fun showLoading(isLoading: Boolean) {
        // Aquí iría la lógica para mostrar/ocultar un ProgressBar.
        Log.d("PokemonDetail", "showLoading llamado con: $isLoading") // Este Log estaba en el código original.
    }

    // Métodoo llamado cuando se selecciona un ítem de la ActionBar.
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        // Verifica si el ítem seleccionado es el botón "home" (atrás).
        if (item.itemId == android.R.id.home) {
            // Maneja la acción de retroceso.
            onBackPressedDispatcher.onBackPressed()
            return true // Indica que el evento fue manejado.
        }
        // Si no es el botón "home", permite que la clase padre maneje el evento.
        return super.onOptionsItemSelected(item)
    }
}
