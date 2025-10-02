// Define el paquete 'com.miapp.pokeapiretrofittrae.ui.adapter' al que pertenece esta clase.
package com.miapp.pokeapiretrofittrae.ui.adapter

// Importa la clase 'LayoutInflater' del SDK de Android, utilizada para instanciar
// archivos de layout XML en sus correspondientes objetos View.
import android.view.LayoutInflater
// Importa la clase 'ViewGroup' del SDK de Android, que es una clase base para
// layouts y contenedores de vistas.
import android.view.ViewGroup
// Importa la clase 'DiffUtil' de la biblioteca RecyclerView de AndroidX,
// utilizada para calcular las diferencias entre dos listas y ayudar
// a actualizar el RecyclerView de manera eficiente.
import androidx.recyclerview.widget.DiffUtil
// Importa la clase 'ListAdapter' de la biblioteca RecyclerView de AndroidX.
// ListAdapter es una clase base para adaptadores de RecyclerView que facilita
// el manejo de listas y el cálculo de diferencias usando DiffUtil.
import androidx.recyclerview.widget.ListAdapter
// Importa la clase 'RecyclerView' de la biblioteca RecyclerView de AndroidX.
import androidx.recyclerview.widget.RecyclerView
// Importa la clase 'Glide' de la biblioteca Glide, utilizada para cargar
// y mostrar imágenes de forma eficiente.
import com.bumptech.glide.Glide
// Importa la clase 'ItemPokemonBinding' generada por View Binding.
// Esta clase permite acceder a las vistas definidas en el layout 'item_pokemon.xml'
// de forma segura y tipada.
import com.miapp.pokeapiretrofittrae.databinding.ItemPokemonBinding
// Importa la clase de modelo 'PokemonListItem'.
// Esta clase representa los datos de un ítem individual en la lista de Pokémon.
import com.miapp.pokeapiretrofittrae.model.PokemonListItem

// Declara la clase 'PokemonAdapter'.
// Hereda de 'ListAdapter<PokemonListItem, PokemonAdapter.PokemonViewHolder>'.
// 'PokemonListItem' es el tipo de dato que maneja la lista.
// 'PokemonAdapter.PokemonViewHolder' es el tipo de ViewHolder que usará este adaptador.
// El constructor recibe una función lambda 'onItemClick' que se ejecutará cuando un ítem sea clickeado.
// Esta función lambda toma un 'PokemonListItem' como argumento y no devuelve nada (Unit).
// 'PokemonDiffCallback()' se pasa como argumento al constructor de ListAdapter para manejar las diferencias de la lista.
class PokemonAdapter(private val onItemClick: (PokemonListItem) -> Unit) :
    ListAdapter<PokemonListItem, PokemonAdapter.PokemonViewHolder>(PokemonDiffCallback()) {

    // Sobrescribe el métodoo 'onCreateViewHolder' de RecyclerView.Adapter.
    // Este métodoo se llama cuando RecyclerView necesita un nuevo ViewHolder del tipo dado para representar un ítem.
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PokemonViewHolder {
        // Infla el layout 'item_pokemon.xml' usando View Binding.
        // 'LayoutInflater.from(parent.context)' obtiene un LayoutInflater del contexto del ViewGroup padre.
        // 'parent' es el ViewGroup al que se adjuntará la nueva vista después de ser vinculada a un adaptador.
        // 'false' indica que la vista inflada no debe adjuntarse al 'parent' inmediatamente.
        val binding = ItemPokemonBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        // Crea y devuelve una nueva instancia de 'PokemonViewHolder', pasándole el objeto 'binding'.
        return PokemonViewHolder(binding)
    }

    // Sobrescribe el métodoo 'onBindViewHolder' de RecyclerView.Adapter.
    // Este métodoo se llama por RecyclerView para mostrar los datos en la posición especificada.
    // Actualiza el contenido del itemView del ViewHolder para reflejar el ítem en la posición dada.
    override fun onBindViewHolder(holder: PokemonViewHolder, position: Int) {
        // Obtiene el objeto 'PokemonListItem' para la posición actual usando 'getItem(position)',
        // que es un métodoo proporcionado por ListAdapter.
        val pokemon = getItem(position)
        // Llama al métodoo 'bind' del 'PokemonViewHolder' para vincular los datos del 'pokemon'
        // a las vistas dentro del ViewHolder.
        holder.bind(pokemon)
    }

    // Declara una clase interna 'PokemonViewHolder'.
    // Hereda de 'RecyclerView.ViewHolder'.
    // Esta clase describe la vista de un ítem y los metadatos sobre su lugar dentro del RecyclerView.
    // El constructor recibe un objeto 'ItemPokemonBinding'.
    inner class PokemonViewHolder(private val binding: ItemPokemonBinding) :
        RecyclerView.ViewHolder(binding.root) { // 'binding.root' es la vista raíz del layout del ítem.

        // Bloque de inicialización ('init') del ViewHolder.
        // Este bloque se ejecuta cuando se crea una instancia de PokemonViewHolder.
        init {
            // Establece un 'OnClickListener' en la vista raíz del ítem ('binding.root').
            binding.root.setOnClickListener {
                // Obtiene la posición del adaptador del ítem que fue clickeado.
                // 'bindingAdapterPosition' es la propiedad recomendada para obtener la posición
                // del ítem en el adaptador, ya que maneja los cambios pendientes.
                // El caret `<caret>` en el código original indica la posición del cursor, no es parte del código.
                val position = bindingAdapterPosition
                // Verifica si la posición es válida (no es RecyclerView.NO_POSITION).
                // RecyclerView.NO_POSITION (-1) indica que el ítem no tiene una posición válida
                // (por ejemplo, si ha sido eliminado pero la UI aún no se actualizó).
                if (position != RecyclerView.NO_POSITION) {
                    // Si la posición es válida, ejecuta la función lambda 'onItemClick'
                    // pasándole el 'PokemonListItem' correspondiente a esa posición.
                    onItemClick(getItem(position))
                }
            }
        }

        // Define un métodoo 'bind' que toma un objeto 'PokemonListItem' como parámetro.
        // Este métodoo se encarga de asignar los datos del Pokémon a las vistas correspondientes.
        fun bind(pokemon: PokemonListItem) {
            // Establece el texto del TextView 'tvPokemonName' (parte de 'binding')
            // con el nombre del Pokémon, convertido a mayúsculas.
            binding.tvPokemonName.text = pokemon.name.uppercase()

            // Usa la biblioteca Glide para cargar la imagen del Pokémon.
            // 'Glide.with(binding.ivPokemon.context)' inicia una solicitud de carga con el contexto
            // del ImageView 'ivPokemon'.
            Glide.with(binding.ivPokemon.context)
                // Especifica la URL de la imagen a cargar, obtenida del métodoo 'getImageUrl()' del objeto 'pokemon'.
                .load(pokemon.getImageUrl())
                // 'centerCrop()' escala la imagen para que llene los límites del ImageView y recorta el exceso.
                .centerCrop()
                // Especifica el ImageView 'binding.ivPokemon' donde se debe mostrar la imagen cargada.
                .into(binding.ivPokemon)
        }
    }

    // Declara una clase 'PokemonDiffCallback'.
    // Hereda de 'DiffUtil.ItemCallback<PokemonListItem>'.
    // Esta clase ayuda a ListAdapter a determinar cómo ha cambiado la lista de Pokémon,
    // permitiendo animaciones y actualizaciones eficientes.
    class PokemonDiffCallback : DiffUtil.ItemCallback<PokemonListItem>() {
        // Sobrescribe el métodoo 'areItemsTheSame'.
        // Este métodoo se llama para decidir si dos objetos representan el mismo Ítem.
        // Se comparan por la URL, asumiendo que es un identificador único para cada Pokémon en la lista.
        override fun areItemsTheSame(oldItem: PokemonListItem, newItem: PokemonListItem): Boolean {
            return oldItem.url == newItem.url
        }

        // Sobrescribe el métodoo 'areContentsTheSame'.
        // Este métodoo se llama para verificar si los datos de dos ítems son los mismos.
        // Se llama solo si 'areItemsTheSame' devuelve true.
        // Compara los objetos 'oldItem' y 'newItem' directamente usando el métodoo 'equals()'
        // generado por la data class 'PokemonListItem'.
        override fun areContentsTheSame(oldItem: PokemonListItem, newItem: PokemonListItem): Boolean {
            return oldItem == newItem
        }
    }
}

