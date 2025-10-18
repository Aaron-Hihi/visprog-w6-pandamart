package com.aaron.pandamartapp.ui.view.fooddelivery

import androidx.lifecycle.ViewModel
import com.aaron.pandamartapp.data.FoodData
import com.aaron.pandamartapp.model.Food
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class FoodDeliveryViewModel: ViewModel() {

    /* ==============================
    ========= GETTER SETTER =========
    ============================== */
    // Search text
    private val _searchText = MutableStateFlow("")
    val searchText: StateFlow<String> = _searchText

    // Menu Cards
    private val _menus = MutableStateFlow<List<Food>>(emptyList())
    val menus: StateFlow<List<Food>> = _menus

    /* ==============================
    ============== INIT =============
    ============================== */
    // Init
    init {
        loadMenus()
    }

    fun loadMenus() {
        _menus.value = FoodData.menuList.toList()
    }


    /* ==============================
    =========== FUNCTIONS ===========
    ============================== */
    // Search Bar Functions
    fun updateSearchText(text: String) {
        _searchText.value = text
    }
}