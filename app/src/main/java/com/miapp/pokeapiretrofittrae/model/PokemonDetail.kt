// Define el paquete 'com.miapp.pokeapiretrofittrae.model' al que pertenece esta clase.
package com.miapp.pokeapiretrofittrae.model

// Importa la interfaz 'Parcelable' del SDK de Android, necesaria para que los objetos de esta clase
// puedan ser pasados entre componentes de Android (ej. entre Activities a través de Intents).
import android.os.Parcelable
// Importa la anotación 'SerializedName' de la biblioteca Gson, usada para mapear
// los nombres de los campos JSON a los nombres de las propiedades de la clase Kotlin.
import com.google.gson.annotations.SerializedName
// Importa la anotación 'Parcelize' de las extensiones de Kotlin para Android,
// que genera automáticamente la implementación de 'Parcelable'.
import kotlinx.parcelize.Parcelize

// Anotación '@Parcelize' para que Kotlin genere automáticamente el código necesario
// para la interfaz Parcelable.
@Parcelize
// Declara una 'data class' llamada 'PokemonDetail'. Las data classes en Kotlin
// generan automáticamente métodos útiles como equals(), hashCode(), toString(), y copy().
// Implementa la interfaz 'Parcelable'.
data class PokemonDetail(
    // Declara una propiedad inmutable 'id' de tipo Int.
    // La anotación '@SerializedName("id")' indica que esta propiedad se mapea
    // al campo JSON llamado "id".
    @SerializedName("id") val id: Int,

    // Declara una propiedad inmutable 'name' de tipo String.
    // Se mapea al campo JSON "name".
    @SerializedName("name") val name: String,

    // Declara una propiedad inmutable 'height' de tipo Int.
    // Se mapea al campo JSON "height".
    @SerializedName("height") val height: Int,

    // Declara una propiedad inmutable 'weight' de tipo Int.
    // Se mapea al campo JSON "weight".
    @SerializedName("weight") val weight: Int,

    // Declara una propiedad inmutable 'types' que es una lista de objetos 'TypeSlot'.
    // Se mapea al campo JSON "types".
    @SerializedName("types") val types: List<TypeSlot>,

    // Declara una propiedad inmutable 'sprites' de tipo 'Sprites'.
    // Se mapea al campo JSON "sprites".
    @SerializedName("sprites") val sprites: Sprites,

    // Declara una propiedad inmutable 'stats' que es una lista de objetos 'StatSlot'.
    // Se mapea al campo JSON "stats".
    @SerializedName("stats") val stats: List<StatSlot>
) : Parcelable { // Especifica que la clase PokemonDetail implementa Parcelable.

    // Define una 'data class' anidada llamada 'TypeSlot'.
    // También implementa 'Parcelable' gracias a '@Parcelize'.
    @Parcelize
    data class TypeSlot(
        // Declara una propiedad inmutable 'slot' de tipo Int.
        // Se mapea al campo JSON "slot".
        @SerializedName("slot") val slot: Int,
        // Declara una propiedad inmutable 'type' de tipo 'Type'.
        // Se mapea al campo JSON "type".
        @SerializedName("type") val type: Type
    ) : Parcelable

    // Define una 'data class' anidada llamada 'Type'.
    // También implementa 'Parcelable'.
    @Parcelize
    data class Type(
        // Declara una propiedad inmutable 'name' de tipo String.
        // Se mapea al campo JSON "name".
        @SerializedName("name") val name: String
    ) : Parcelable

    // Define una 'data class' anidada llamada 'Sprites'.
    // También implementa 'Parcelable'.
    @Parcelize
    data class Sprites(
        // Declara una propiedad inmutable 'frontDefault' de tipo String opcional (nullable).
        // Se mapea al campo JSON "front_default".
        @SerializedName("front_default") val frontDefault: String?,
        // Declara una propiedad inmutable 'other' de tipo 'Other' opcional (nullable).
        // Se mapea al campo JSON "other".
        @SerializedName("other") val other: Other?
    ) : Parcelable

    // Define una 'data class' anidada llamada 'Other' (dentro de Sprites).
    // También implementa 'Parcelable'.
    @Parcelize
    data class Other(
        // Declara una propiedad inmutable 'officialArtwork' de tipo 'OfficialArtwork' opcional (nullable).
        // Se mapea al campo JSON "official-artwork".
        @SerializedName("official-artwork") val officialArtwork: OfficialArtwork?
    ) : Parcelable

    // Define una 'data class' anidada llamada 'OfficialArtwork' (dentro de Other).
    // También implementa 'Parcelable'.
    @Parcelize
    data class OfficialArtwork(
        // Declara una propiedad inmutable 'frontDefault' de tipo String opcional (nullable).
        // Se mapea al campo JSON "front_default".
        @SerializedName("front_default") val frontDefault: String?
    ) : Parcelable

    // Define una 'data class' anidada llamada 'StatSlot'.
    // También implementa 'Parcelable'.
    @Parcelize
    data class StatSlot(
        // Declara una propiedad inmutable 'baseStat' de tipo Int.
        // Se mapea al campo JSON "base_stat".
        @SerializedName("base_stat") val baseStat: Int,
        // Declara una propiedad inmutable 'stat' de tipo 'Stat'.
        // Se mapea al campo JSON "stat".
        @SerializedName("stat") val stat: Stat
    ) : Parcelable

    // Define una 'data class' anidada llamada 'Stat'.
    // También implementa 'Parcelable'.
    @Parcelize
    data class Stat(
        // Declara una propiedad inmutable 'name' de tipo String.
        // Se mapea al campo JSON "name".
        @SerializedName("name") val name: String
    ) : Parcelable
}
