package net.azarquiel.chistesretrofitjpc.api

import net.azarquiel.chistesretrofitjpc.model.Categoria
import net.azarquiel.chistesretrofitjpc.model.Chiste
import net.azarquiel.chistesretrofitjpc.model.Punto

/**
 * Created by Paco Pulido.
 */

class MainRepository() {
    val service = WebAccess.chistesService

    suspend fun getCategorias(): List<Categoria> {
        val webResponse = service.getCategorias().await()
        if (webResponse.isSuccessful) {
            return webResponse.body()!!.categorias
        }
        return emptyList()
    }


    suspend fun getChistesByCategoria(idcategoria:Int): List<Chiste> {
        val webResponse = service.getChistesByCategoria(idcategoria).await()
        if (webResponse.isSuccessful) {
            return webResponse.body()!!.chistes
        }
        return emptyList()
    }

    suspend fun getAvgChiste(idchiste:Int): String {
        val webResponse = service.getAvgChiste(idchiste).await()
        if (webResponse.isSuccessful) {
            return webResponse.body()!!.avg
        }
        return "0"
    }

    suspend fun savePuntos(idchiste:Int, punto: Punto ): Punto? {
        val webResponse = service.savePuntos(idchiste, punto).await()
        if (webResponse.isSuccessful) {
            return webResponse.body()!!.punto
        }
        return null
    }


// ……..   resto de métodos del Repository ………..
}

