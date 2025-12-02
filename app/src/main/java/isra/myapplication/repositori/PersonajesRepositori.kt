package isra.myapplication.repositori

import isra.myapplication.api.PersonajesApi
import isra.myapplication.model.ListaPersonajes
import javax.inject.Inject
class PersonajesRepository @Inject constructor(
    private val personajesApi: PersonajesApi
) {
    suspend fun getPersonajes(): ListaPersonajes {
        return personajesApi.getPersonajes()
        }
}