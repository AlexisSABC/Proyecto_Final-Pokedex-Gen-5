package com.example.pokedex_generacion5.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokedex_generacion5.Data.PokemonFullDetails
import com.example.pokedex_generacion5.Data.PokemonResume
import com.example.pokedex_generacion5.Repository.PokemonRepository
import com.example.pokedex_generacion5.Repository.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

class PokemonViewModel(
    private val repository: PokemonRepository = PokemonRepository()
) : ViewModel() {

    private val _catalogState = MutableStateFlow<UiState<List<PokemonResume>>>(UiState.Loading)
    val catalogState: StateFlow<UiState<List<PokemonResume>>> = _catalogState.asStateFlow()

    private val _detailState = MutableStateFlow<UiState<PokemonFullDetails>>(UiState.Loading)
    val detailState: StateFlow<UiState<PokemonFullDetails>> = _detailState.asStateFlow()

    private val _searchText = MutableStateFlow("")
    val searchText: StateFlow<String> = _searchText.asStateFlow()

    init {
        loadCatalog()
    }

    fun onSearchTextChange(newText: String) {
        _searchText.value = newText
    }

    fun loadCatalog() {
        viewModelScope.launch {
            _catalogState.value = UiState.Loading
            try {
                val list = repository.getGen5Catalog()
                _catalogState.value = UiState.Success(list)
            } catch (e: IOException) {
                _catalogState.value = UiState.Error("Sin conexión a internet. Revisa tu red.")
            } catch (e: HttpException) {
                _catalogState.value = UiState.Error("Error en el servidor de PokéAPI (Código ${e.code()}).")
            } catch (e: Exception) {
                _catalogState.value = UiState.Error("Ocurrió un error inesperado: ${e.localizedMessage ?: "Desconocido"}")
            }
        }
    }

    fun loadPokemonDetail(nameOrId: String) {
        viewModelScope.launch {
            _detailState.value = UiState.Loading
            try {
                val detail = repository.getPokemonDetail(nameOrId)
                _detailState.value = UiState.Success(detail)
            } catch (e: IOException) {
                _detailState.value = UiState.Error("Sin conexión a internet para cargar los detalles.")
            } catch (e: HttpException) {
                _detailState.value = UiState.Error("No se pudo obtener la información de $nameOrId.")
            } catch (e: Exception) {
                _detailState.value = UiState.Error("Ocurrió un error: ${e.localizedMessage ?: "Error al procesar los datos"}")
            }
        }
    }
}