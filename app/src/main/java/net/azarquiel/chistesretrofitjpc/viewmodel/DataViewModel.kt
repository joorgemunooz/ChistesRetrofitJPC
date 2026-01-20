package net.azarquiel.chistesretrofitjpc.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.Dispatchers.Main
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import net.azarquiel.chistesretrofitjpc.api.MainRepository
import net.azarquiel.chistesretrofitjpc.model.Categoria
import net.azarquiel.chistesretrofitjpc.model.Chiste
import net.azarquiel.chistesretrofitjpc.model.Punto

// ……

/**
 * Created by Paco Pulido.
 */
class DataViewModel : ViewModel() {

    private var repository: MainRepository = MainRepository()

    fun getCategorias(): MutableLiveData<List<Categoria>> {
        val categorias = MutableLiveData<List<Categoria>>()
        GlobalScope.launch(Main) {
            categorias.value = repository.getCategorias()
        }
        return categorias
    }

    fun getChistesByCategoria(idcategoria: Int):MutableLiveData<List<Chiste>> {
        val chistes= MutableLiveData<List<Chiste>>()
        GlobalScope.launch(Main) {
            chistes.value = repository.getChistesByCategoria(idcategoria)
        }
        return chistes
    }

    fun getAvgChiste(idchiste: Int):MutableLiveData<String> {
        val avg= MutableLiveData<String>()
        GlobalScope.launch(Main) {
            avg.value = repository.getAvgChiste(idchiste)
        }
        return avg
    }

    fun savePuntos(idchiste:Int, punto: Punto):MutableLiveData<Punto> {
        val puntoRespuesta= MutableLiveData<Punto>()
        GlobalScope.launch(Main) {
            puntoRespuesta.value = repository.savePuntos(idchiste, punto)
        }
        return puntoRespuesta
    }

// ……..   resto de métodos del ViewModel ………..
}

