// Define el paquete al que pertenece esta interfaz.
// Ayuda a organizar el código y evitar conflictos de nombres.
package com.miapp.pokeapiretrofittrae.api

// Importa las clases de modelo de datos que se usarán como tipos de respuesta de la API.
import com.miapp.pokeapiretrofittrae.model.PokemonDetail // Modelo para los detalles completos de un Pokémon.
import com.miapp.pokeapiretrofittrae.model.PokemonResponse // Modelo para la respuesta de la lista paginada de Pokémon.
import com.miapp.pokeapiretrofittrae.model.PokemonTypeResponse // Modelo para la respuesta al solicitar Pokémon de un tipo específico.

// Importa clases de Retrofit necesarias para definir cómo se realizan las solicitudes HTTP.
import retrofit2.Response // Clase de Retrofit que encapsula la respuesta completa de una llamada HTTP (incluyendo código de estado, cabeceras y cuerpo).
import retrofit2.http.GET // Anotación de Retrofit que indica que este métodoo realizará una solicitud HTTP GET.
import retrofit2.http.Path // Anotación de Retrofit para reemplazar un segmento de la URL con el valor de un parámetro del métodoo.
import retrofit2.http.Query // Anotación de Retrofit para añadir parámetros de consulta a la URL de la solicitud.

// Declaración de una interfaz. En Kotlin (y Java), una interfaz define un contrato de métodos
// que una clase puede implementar. En el contexto de Retrofit, esta interfaz describe
// los endpoints de la API de Pokémon a los que queremos acceder.
interface PokeApiService {

    // Define un métodoo para obtener una lista de Pokémon.
    // La anotación @GET especifica que este métodoo hará una solicitud GET al endpoint "pokemon"
    // (relativo a la URL base configurada en RetrofitClient).
    @GET("pokemon")
    // Declara una función suspendida, lo que significa que puede ser pausada y reanudada,
    // permitiendo operaciones de red asíncronas sin bloquear el hilo principal (usado con Coroutines).
    suspend fun getPokemonList(
        // La anotación @Query("limit") indica que el valor del parámetro 'limit' del métodoo
        // se añadirá a la URL como un parámetro de consulta llamado "limit" (ej. .../pokemon?limit=20).
        // Se proporciona un valor por defecto de 20 si no se especifica al llamar al métodoo.
        @Query("limit") limit: Int = 20,
        // La anotación @Query("offset") indica que el valor del parámetro 'offset' del métodoo
        // se añadirá a la URL como un parámetro de consulta llamado "offset" (ej. .../pokemon?offset=0).
        // Se proporciona un valor por defecto de 0 si no se especifica.
        @Query("offset") offset: Int = 0
        // El métodoo devuelve un objeto Response<PokemonResponse>.
        // PokemonResponse es el tipo de datos esperado en el cuerpo de una respuesta exitosa.
        // Response<> permite acceder también al código de estado y cabeceras.
    ): Response<PokemonResponse>

    // Define un métodoo para obtener los detalles de un Pokémon específico por su ID.
    // La anotación @GET especifica una solicitud GET al endpoint "pokemon/{id}".
    // El segmento "{id}" en la URL será reemplazado por el valor del parámetro 'id' del métodoo.
    @GET("pokemon/{id}")
    // Función suspendida para operaciones asíncronas.
    suspend fun getPokemonDetail(
        // La anotación @Path("id") indica que el valor del parámetro 'id' del métodoo
        // debe usarse para reemplazar el placeholder "{id}" en la URL del @GET.
        @Path("id") id: Int
        // Devuelve un objeto Response<PokemonDetail>.
        // PokemonDetail es el tipo de datos esperado en el cuerpo de una respuesta exitosa.
    ): Response<PokemonDetail>

    // Define un métodoo para obtener Pokémon de un tipo específico (ej. "fire", "water").
    // La anotación @GET especifica una solicitud GET al endpoint "type/{id}".
    // "{id}" será el ID numérico o el nombre del tipo.
    @GET("type/{id}") // El comentario original "o podría ser "type/{name}" si pasas "fire" directamente" es correcto.
    // La API de Pokémon permite usar tanto el ID numérico como el nombre del tipo en esta ruta.
    // Función suspendida para operaciones asíncronas.
    suspend fun getPokemonByType(
        // La anotación @Path("id") indica que el valor del parámetro 'typeId'
        // reemplazará el placeholder "{id}" en la URL.
        @Path("id") typeId: Int // O podría ser typeName: String si se usa el nombre del tipo.
        // Devuelve un objeto Response<PokemonTypeResponse>.
        // PokemonTypeResponse es el tipo de datos esperado en el cuerpo de una respuesta exitosa.
        // El comentario original "Asegúrate que el tipo de respuesta sea el correcto" es una buena práctica.
    ): Response<PokemonTypeResponse>
}

