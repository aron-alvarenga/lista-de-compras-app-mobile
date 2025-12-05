package com.aronalvarenga.listadecompras.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aronalvarenga.listadecompras.data.ShoppingItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ShoppingListViewModel : ViewModel() {
    private val _items = MutableStateFlow<List<ShoppingItem>>(emptyList())
    val items: StateFlow<List<ShoppingItem>> = _items.asStateFlow()

    val totalValue: Double
        get() = _items.value.sumOf { it.totalPrice }

    val spentValue: Double
        get() = _items.value
            .filter { it.isPurchased }
            .sumOf { it.totalPrice }

    fun addItem(name: String, quantity: Int, price: Double) {
        if (name.isNotBlank() && quantity > 0 && price >= 0) {
            viewModelScope.launch {
                val newItem = ShoppingItem(
                    name = name.trim(),
                    quantity = quantity,
                    price = price
                )
                _items.value = _items.value + newItem
            }
        }
    }

    fun togglePurchased(itemId: Long) {
        viewModelScope.launch {
            _items.value = _items.value.map { item ->
                if (item.id == itemId) {
                    item.copy(isPurchased = !item.isPurchased)
                } else {
                    item
                }
            }
        }
    }

    fun updateItem(itemId: Long, name: String, quantity: Int, price: Double) {
        if (name.isNotBlank() && quantity > 0 && price >= 0) {
            viewModelScope.launch {
                _items.value = _items.value.map { item ->
                    if (item.id == itemId) {
                        item.copy(
                            name = name.trim(),
                            quantity = quantity,
                            price = price
                        )
                    } else {
                        item
                    }
                }
            }
        }
    }

    fun removeItem(itemId: Long) {
        viewModelScope.launch {
            _items.value = _items.value.filter { it.id != itemId }
        }
    }
}

