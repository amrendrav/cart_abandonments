package com.retail.agent.cartrecovery

import org.springframework.stereotype.Service
import java.time.Duration

@Service
interface CartService {
    fun findAbandonedCarts(threshold: Duration): List<AbandonedCart>
    fun getCartDetails(cartId: String): CartDetails
}

// Placeholder for CartDetails
data class CartDetails(
    val cart: AbandonedCart,
    val customer: CustomerProfile
)
