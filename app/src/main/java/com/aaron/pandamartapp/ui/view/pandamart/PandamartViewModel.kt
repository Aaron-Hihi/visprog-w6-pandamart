package com.aaron.pandamartapp.ui.view.pandamart

import androidx.lifecycle.ViewModel
import com.aaron.pandamartapp.data.FoodData
import com.aaron.pandamartapp.model.Food
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class PandamartViewModel: ViewModel() {

    /* ==============================
    ========= GETTER SETTER =========
    ============================== */
    // Search text
    private val _searchText = MutableStateFlow("")
    val searchText: StateFlow<String> = _searchText

    // Menu Cards
    private val _products = MutableStateFlow<List<Food>>(emptyList())
    val products: StateFlow<List<Food>> = _products

    /* ==============================
    ============== INIT =============
    ============================== */
    // Init
    init {
        loadProducts()
    }

    fun loadProducts() {
        _products.value = FoodData.vegetableList.toList()
    }


    /* ==============================
    =========== FUNCTIONS ===========
    ============================== */
    // Search Bar Functions
    fun updateSearchText(text: String) {
        _searchText.value = text
    }
}