package com.aaron.pandamartapp.ui.view.home

import androidx.lifecycle.ViewModel
import com.aaron.pandamartapp.data.CategoryData
import com.aaron.pandamartapp.data.NavCardData
import com.aaron.pandamartapp.model.Category
import com.aaron.pandamartapp.model.NavCardModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class HomeScreenViewModel: ViewModel() {

    /* ==============================
    ========= GETTER SETTER =========
    ============================== */
    // Search text
    private val _searchText = MutableStateFlow("")
    val searchText: StateFlow<String> = _searchText

    // Category selection
    private val _categories = MutableStateFlow<List<Category>>(emptyList())
    val categories: StateFlow<List<Category>> = _categories

    private val _selectedCategory = MutableStateFlow<Category?>(null)
    val selectedCategory: StateFlow<Category?> = _selectedCategory

    // Navcard
    private val _navCards = MutableStateFlow<List<NavCardModel>>(emptyList())
    val navCards: StateFlow<List<NavCardModel>> = _navCards




    /* ==============================
    ============== INIT =============
    ============================== */
    // Init
    init {
        loadCategories()
    }

    fun loadCategories() {
        _categories.value = CategoryData.categoryList.toList()
        _selectedCategory.value = _categories.value.first()
        _navCards.value = NavCardData.navCardList.toList()
    }


    /* ==============================
    =========== FUNCTIONS ===========
    ============================== */
    // Search Bar Functions
    fun updateSearchText(text: String) {
        _searchText.value = text
    }


    // Select category
    fun onCategorySelected(category: Category) {
        _selectedCategory.value = if (_selectedCategory.value == category) null else category
    }

}