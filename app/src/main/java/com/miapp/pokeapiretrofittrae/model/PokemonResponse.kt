// Define el paquete 'com.miapp.pokeapiretrofittrae.model' al que pertenece esta clase.
// Esto ayuda a organizar las clases del modelo de datos de tu aplicación.
package com.miapp.pokeapiretrofittrae.model

// Importa la anotación 'SerializedName' de la biblioteca Gson.
// Esta anotación se utiliza para mapear los nombres de los campos de un objeto JSON
// a los nombres de las propiedades en la clase Kotlin, lo cual es útil si los nombres
// no coinciden exactamente o si quieres usar convenciones de nombres diferentes
// en tu código Kotlin respecto al JSON de la API.
import com.google.gson.annotations.SerializedName

// Declara una 'data class' llamada 'PokemonResponse'.
// Las data classes en Kotlin son concisas y automáticamente proveen
// implementaciones estándar para métodos como equals(), hashCode(), toString(), y copy().
// Esta clase representa la estructura esperada de la respuesta JSON cuando se solicita
// una lista paginada de Pokémon desde la API.
data class PokemonResponse(
    // Declara una propiedad inmutable ('val') llamada 'count' de tipo Int.
    // La anotación '@SerializedName("count")' indica que esta propiedad
    // se corresponde con el campo llamado "count" en el objeto JSON de la respuesta.
    // Este campo usualmente representa el número total de recursos disponibles en la API.
    @SerializedName("count") val count: Int,

    // Declara una propiedad inmutable ('val') llamada 'next' de tipo String opcional (nullable, indicado por '?').
    // La anotación '@SerializedName("next")' la mapea al campo JSON "next".
    // Este campo usualmente contiene la URL para obtener la siguiente página de resultados,
    // o es nulo si no hay más páginas.
    @SerializedName("next") val next: String?,

    // Declara una propiedad inmutable ('val') llamada 'previous' de tipo String opcional (nullable).
    // La anotación '@SerializedName("previous")' la mapea al campo JSON "previous".
    // Este campo usualmente contiene la URL para obtener la página anterior de resultados,
    // o es nulo si es la primera página.
    @SerializedName("previous") val previous: String?,

    // Declara una propiedad inmutable ('val') llamada 'results' que es una lista de objetos 'PokemonListItem'.
    // La anotación '@SerializedName("results")' la mapea al campo JSON "results".
    // Este campo contiene la lista de los Pokémon para la página actual de resultados.
    // Cada elemento de la lista será un objeto del tipo 'PokemonListItem'.
    @SerializedName("results") val results: List<PokemonListItem>
)
