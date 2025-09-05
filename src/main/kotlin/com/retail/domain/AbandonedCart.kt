package com.retail.agent.cartrecovery

import java.time.LocalDateTime

/**
 * Represents a cart that has been abandoned by a customer, including its state and context.
 */
data class AbandonedCart(
    val cartId: String,
    val customerId: String,
    val items: List<CartItem>,
    val abandonedAt: LocalDateTime,
    val totalValue: Double,
    val context: String? = null
)

/**
 * Represents an item in the cart.
 */
data class CartItem(
    val productId: String,
    val productName: String,
    val quantity: Int,
    val price: Double
)
