package com.aronalvarenga.listadecompras.data

data class ShoppingItem(
    val id: Long = System.currentTimeMillis(),
    val name: String,
    val quantity: Int,
    val price: Double,
    val isPurchased: Boolean = false
) {
    val totalPrice: Double
        get() = quantity * price
}

