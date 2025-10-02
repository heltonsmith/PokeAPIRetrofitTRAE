// Define el paquete 'com.miapp.pokeapiretrofittrae.model' al que pertenece esta clase.
package com.miapp.pokeapiretrofittrae.model

// Importa la anotación 'SerializedName' de la biblioteca Gson.
// Esta anotación se usa para mapear los nombres de los campos de un objeto JSON
// a los nombres de las propiedades en la clase Kotlin, especialmente si los nombres difieren.
import com.google.gson.annotations.SerializedName

// Declara una 'data class' llamada 'PokemonListItem'.
// Las data classes en Kotlin generan automáticamente métodos útiles como
// equals(), hashCode(), toString(), y copy().
data class PokemonListItem ( // La selección <selection>...</selection> es del IDE, no parte del código.
    // Declara una propiedad inmutable ('val') llamada 'name' de tipo String.
    // La anotación '@SerializedName("name")' indica que esta propiedad
    // se corresponde con el campo llamado "name" en el objeto JSON.
    @SerializedName("name") val name: String,

    // Declara una propiedad inmutable ('val') llamada 'url' de tipo String.
    // La anotación '@SerializedName("url")' indica que esta propiedad
    // se corresponde con el campo llamado "url" en el objeto JSON.
    @SerializedName("url") val url: String
) {
    // Define un métodoo llamado 'getId' que no recibe parámetros y devuelve un Int.
    fun getId(): Int {
        // Divide la cadena 'url' en partes usando "/" como delimitador.
        // El resultado es una lista de Strings.
        val urlParts = url.split("/")
        // Accede al penúltimo elemento de la lista 'urlParts'
        // (que debería ser el ID del Pokémon según la estructura de la URL de PokeAPI)
        // y lo convierte a un entero (Int).
        return urlParts[urlParts.size - 2].toInt()
    }

    // Define un métodoo llamado 'getImageUrl' que no recibe parámetros y devuelve un String.
    fun getImageUrl(): String {
        // Construye y devuelve una URL de imagen para el Pokémon.
        // Utiliza la URL base de los sprites de Pokémon de PokeAPI
        // e interpola el ID del Pokémon (obtenido llamando al métodoo 'getId()')
        // en la URL para formar la ruta completa a la imagen .png del Pokémon.
        return "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/${getId()}.png"
    }
}

