// Define el paquete 'com.miapp.pokeapiretrofittrae.api' al que pertenece este objeto.
// Esto ayuda a organizar el código y a gestionar el acceso desde otras partes de la aplicación.
package com.miapp.pokeapiretrofittrae.api

// Importa la clase 'Retrofit' de la biblioteca retrofit2.
// Retrofit es una biblioteca de cliente HTTP de tipo seguro para Android y Java.
import retrofit2.Retrofit
// Importa la clase 'GsonConverterFactory' de la biblioteca retrofit2.converter.gson.
// Esta fábrica se utiliza para que Retrofit pueda convertir objetos JSON a objetos Kotlin/Java y viceversa, usando la biblioteca Gson.
import retrofit2.converter.gson.GsonConverterFactory

// Declara un objeto singleton llamado 'RetrofitClient'.
// En Kotlin, 'object' crea una clase y una única instancia de esa clase (patrón Singleton).
// Esto asegura que solo haya una instancia de configuración de Retrofit y, por extensión,
// del servicio de API, lo cual es una práctica recomendada para la eficiencia.
object RetrofitClient {
    // Declara una constante privada de tiempo de compilación ('private const val') llamada 'BASE_URL'.
    // Almacena la URL base de la API de Pokémon a la que se realizarán las solicitudes.
    // 'private' significa que solo es accesible dentro de este objeto 'RetrofitClient'.
    private const val BASE_URL = "https://pokeapi.co/api/v2/"

    // Declara una propiedad pública e inmutable ('val') llamada 'apiService'.
    // El tipo de esta propiedad es 'PokeApiService', que es una interfaz que define los endpoints de la API.
    // 'by lazy' es un delegado de propiedad de Kotlin. Significa que el bloque de código
    // para inicializar 'apiService' solo se ejecutará la primera vez que se acceda a esta propiedad.
    // En accesos posteriores, se devolverá el valor ya inicializado.
    val apiService: PokeApiService by lazy {
        // Inicia la construcción de una instancia de Retrofit usando su patrón Builder.
        Retrofit.Builder()
            // Establece la URL base para todas las solicitudes HTTP que se realicen a través de esta instancia de Retrofit.
            // Las rutas relativas definidas en la interfaz 'PokeApiService' se añadirán a esta URL base.
            .baseUrl(BASE_URL)
            // Añade una fábrica de convertidores a la instancia de Retrofit.
            // 'GsonConverterFactory.create()' crea una instancia de la fábrica que utiliza Gson
            // para manejar la serialización de objetos Kotlin/Java a JSON y la deserialización de JSON a objetos Kotlin/Java.
            .addConverterFactory(GsonConverterFactory.create())
            // Construye la instancia de Retrofit con la configuración proporcionada (URL base y convertidor).
            .build()
            // Crea una implementación de la interfaz 'PokeApiService'.
            // Retrofit genera dinámicamente el código necesario para esta implementación,
            // basándose en las anotaciones (como @GET, @Path, @Query) definidas en la interfaz 'PokeApiService'.
            // 'PokeApiService::class.java' proporciona la representación de clase Java de la interfaz Kotlin.
            .create(PokeApiService::class.java)
    }
}
