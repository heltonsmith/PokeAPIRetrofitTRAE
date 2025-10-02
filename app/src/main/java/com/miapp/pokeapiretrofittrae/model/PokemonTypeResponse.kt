// Define el paquete 'com.miapp.pokeapiretrofittrae.model' al que pertenece esta clase.
// Esto ayuda a organizar las clases del modelo de datos de tu aplicación.
package com.miapp.pokeapiretrofittrae.model

// Comentario original del código: "// En tu paquete de modelos (model)"
// (Este comentario no es funcional, solo informativo para el desarrollador).

// Importa la anotación 'SerializedName' de la biblioteca Gson.
// Esta anotación se utiliza para mapear los nombres de los campos de un objeto JSON
// a los nombres de las propiedades en la clase Kotlin. Es útil si los nombres
// en el JSON y en la clase Kotlin no coinciden o siguen convenciones diferentes.
import com.google.gson.annotations.SerializedName

// Declara una 'data class' llamada 'PokemonTypeResponse'.
// Las data classes en Kotlin proporcionan automáticamente implementaciones
// estándar para métodos como equals(), hashCode(), toString(), y copy().
// Esta clase representa la estructura esperada de la respuesta JSON cuando se
// solicita información sobre un tipo específico de Pokémon desde la API,
// particularmente la lista de Pokémon que pertenecen a ese tipo.
data class PokemonTypeResponse(
    // Declara una propiedad inmutable ('val') llamada 'pokemon' que es una lista de objetos 'PokemonSlot'.
    // La anotación '@SerializedName("pokemon")' indica que esta propiedad
    // se corresponde con el campo llamado "pokemon" en el objeto JSON de la respuesta.
    // Este campo contiene una lista de los Pokémon asociados con el tipo consultado.
    @SerializedName("pokemon") val pokemon: List<PokemonSlot>
    // Comentario original del código: "// puedes añadir otros campos si los necesitas, como "id", "name" del tipo, etc."
    // (Este comentario sugiere posibles extensiones futuras para la data class, no es funcional).
)

// Declara una 'data class' llamada 'PokemonSlot'.
// Esta clase representa un elemento individual dentro de la lista "pokemon"
// de la respuesta 'PokemonTypeResponse'. Describe un Pokémon específico
// dentro del contexto del tipo al que pertenece.
data class PokemonSlot(
    // Declara una propiedad inmutable ('val') llamada 'slot' de tipo Int.
    // La anotación '@SerializedName("slot")' la mapea al campo JSON "slot".
    // En el contexto de la API de Pokémon para tipos, 'slot' a menudo indica
    // el orden o la posición del tipo para un Pokémon que tiene múltiples tipos.
    // Para la respuesta de '/type/{id_o_nombre}', este 'slot' se refiere
    // a la "ranura" que este tipo ocupa en el Pokémon listado, no a la ranura del Pokémon en la lista general.
    // Sin embargo, en el JSON de respuesta de `/api/v2/type/{name_or_id}/`, el objeto `pokemon`
    // dentro de la lista `pokemon` tiene un campo `slot` que indica el slot del *tipo* en *ese Pokémon*,
    // y un campo `pokemon` que es un `PokemonResource`.
    // El 'slot' aquí en `PokemonSlot` se refiere al slot del Pokémon dentro del tipo, que
    // en la PokeAPI para la respuesta de /type/{id_o_nombre}
    // el campo `slot` se encuentra en el objeto de cada Pokémon devuelto en la lista,
    // y parece indicar el orden en que ese pokémon fue agregado o asociado a ese tipo en la base de datos de la API.
    // Ejemplo: en `type/fire`, `charizard` podría tener un `slot: 12`, no que charizard es el tipo 12.
    @SerializedName("slot") val slot: Int,

    // Declara una propiedad inmutable ('val') llamada 'pokemon' de tipo 'PokemonResource'.
    // La anotación '@SerializedName("pokemon")' la mapea al campo JSON "pokemon".
    // Este campo contiene la información básica (nombre y URL) del Pokémon asociado.
    // El caret `<caret>` en el código original indica la posición del cursor, no es parte del código.
    @SerializedName("pokemon") val pokemon: PokemonResource // Comentario original del código: "// Esta es la clave"
)

// Comentario original del código: "// PokemonResource es similar a tu PokemonListItem pero sin la función getId()"
// Comentario original del código: "// directamente, ya que la ID se extrae de la URL."
// Comentario original del código: "// Podrías reutilizar PokemonListItem si ajustas cómo se construye."
// (Estos comentarios comparan 'PokemonResource' con 'PokemonListItem' y sugieren reutilización, no son funcionales).

// Declara una 'data class' llamada 'PokemonResource'.
// Esta clase representa la información básica de un Pokémon,
// típicamente su nombre y una URL que apunta a más detalles sobre él.
// Es utilizada como parte de la estructura de 'PokemonSlot'.
data class PokemonResource(
    // Declara una propiedad inmutable ('val') llamada 'name' de tipo String.
    // La anotación '@SerializedName("name")' la mapea al campo JSON "name".
    @SerializedName("name") val name: String,

    // Declara una propiedad inmutable ('val') llamada 'url' de tipo String.
    // La anotación '@SerializedName("url")' la mapea al campo JSON "url".
    // Esta URL generalmente apunta al endpoint de la API donde se pueden obtener
    // los detalles completos de este Pokémon.
    @SerializedName("url") val url: String
)

