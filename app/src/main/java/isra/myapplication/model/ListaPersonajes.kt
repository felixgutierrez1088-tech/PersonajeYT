package isra.myapplication.model

import android.app.appsearch.SearchResults

data class ListaPersonajes(
    val info: Info,
    val results: List<Personaje>
)