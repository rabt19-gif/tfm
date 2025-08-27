package dev.rene.tfm.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.rene.tfm.models.Categoria
import dev.rene.tfm.network.Retrofit
import dev.rene.tfm.response.CategoriaResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.Response

class CategoriaViewModel: ViewModel() {
    private var _listaCategorias = MutableStateFlow<List<Categoria>>(emptyList())
    val listaCategorias = _listaCategorias.asStateFlow()
    private lateinit var response: Response<CategoriaResponse>
    init {
        obtenerCategorias()
    }

    fun obtenerCategorias(){

        viewModelScope.launch(Dispatchers.IO){
            try {
                response = Retrofit.webService.obtenerCategorias()
                withContext(Dispatchers.Main) {
                    if (response.body()!!.codigo == "200") {
                        _listaCategorias.value = response.body()?.datos ?: emptyList()
                    }
                    else {
                        println("Error: código de respuesta no esperado")
                    }
                }

            }catch (e: Exception) {
                e.printStackTrace() // O muestra un Toast/log/error UI
            }

        }

    }

    fun agregarCategoria(nomCategoria: String){
        viewModelScope.launch (Dispatchers.IO){
            response = Retrofit.webService.agregarCategoria(nomCategoria)
            withContext(Dispatchers.Main){
                if(response.body()!!.codigo == "200"){
                    obtenerCategorias()
                }
            }

        }
    }

    fun borrarCategoria(nomCategoria: String){
        viewModelScope.launch (Dispatchers.IO){
            response = Retrofit.webService.borrarCategoria(nomCategoria)
            withContext(Dispatchers.Main){
                if(response.body()!!.codigo == "200"){
                    _listaCategorias.value = _listaCategorias.value.filter {
                        it.nomCategoria != nomCategoria
                    }
                }
            }

        }
    }

    fun validarCategoria(nomCategoria: String): Boolean{
        return nomCategoria.isNotEmpty()
    }

}

