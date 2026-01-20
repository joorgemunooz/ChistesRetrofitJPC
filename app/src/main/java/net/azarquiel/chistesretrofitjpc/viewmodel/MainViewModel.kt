package net.azarquiel.chistesretrofitjpc.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import net.azarquiel.chistesretrofitjpc.MainActivity
import net.azarquiel.chistesretrofitjpc.model.Categoria
import net.azarquiel.chistesretrofitjpc.model.Chiste
import net.azarquiel.chistesretrofitjpc.model.Punto

class MainViewModel(activity: MainActivity) : ViewModel() {
    private val activity: MainActivity = activity
    private val _categorias = MutableLiveData<List<Categoria>>()
    val categorias: LiveData<List<Categoria>> = _categorias
    private val _chistes = MutableLiveData<List<Chiste>>()
    val chistes: LiveData<List<Chiste>> = _chistes

    private val _avg = MutableLiveData<String>()
    val avg: LiveData<String> = _avg
    private var categoriaSelected: Categoria? = null
    private var chisteSelected: Chiste? = null

    val dataviewModel = ViewModelProvider(activity)[DataViewModel::class.java]

    init {
        getCategorias()
    }

    private fun getCategorias() {
        dataviewModel.getCategorias().observe(activity) {
            it?.let {
                _categorias.value = it
                it.forEach {
                    Log.d("paco" , it.toString())
                }
            }
        }

    }

    fun setCategoriaSelected(categoria: Categoria) {
        categoriaSelected = categoria
    }

    fun getCategoriaSelected(): Categoria? {
        return categoriaSelected
    }

    fun getChistes(id: Int) {
        dataviewModel.getChistesByCategoria(id).observe(activity) {
            it?.let {
                _chistes.value = it
            }
        }
    }
    fun getAvgChiste() {
        dataviewModel.getAvgChiste(chisteSelected!!.id).observe(activity) {
            it?.let {
                _avg.value = it
            }
        }
    }

    fun savePuntos(puntos: Int) {
        val punto = Punto(0, chisteSelected!!.id, puntos)
        dataviewModel.savePuntos(chisteSelected!!.id, punto).observe(activity) {
            it?.let {

            }
        }
    }

    fun setChisteSelected(chiste: Chiste) {
        chisteSelected = chiste
    }

    fun getChisteSelected(): Chiste? {
        return chisteSelected
    }
}