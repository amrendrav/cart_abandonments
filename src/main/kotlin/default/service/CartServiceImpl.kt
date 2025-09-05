package com.retail.agent.cartrecovery

import org.springframework.stereotype.Service
import java.time.Duration
import java.time.LocalDateTime

@Service
class CartServiceImpl : CartService {
    override fun findAbandonedCarts(threshold: Duration): List<AbandonedCart> {
        // Dummy implementation: returns a sample abandoned cart if threshold > 0
        if (threshold.toMinutes() > 0) {
            return listOf(
                AbandonedCart(
                    cartId = "cart123",
                    customerId = "cust001",
                    items = listOf(
                        CartItem("prod1", "Product 1", 2, 19.99),
                        CartItem("prod2", "Product 2", 1, 9.99)
                    ),
                    abandonedAt = LocalDateTime.now().minusMinutes(threshold.toMinutes()),
                    totalValue = 49.97,
                    context = "Left after adding items"
                )
            )
        }
        return emptyList()
    }

    override fun getCartDetails(cartId: String): CartDetails {
        // Dummy implementation: returns a sample cart details
        val cart = AbandonedCart(
            cartId = cartId,
            customerId = "cust001",
            items = listOf(
                CartItem("prod1", "Product 1", 2, 19.99)
            ),
            abandonedAt = LocalDateTime.now().minusHours(2),
            totalValue = 39.98,
            context = "Abandoned at checkout"
        )
        val customer = CustomerProfile(
            customerId = "cust001",
            email = "customer@example.com",
            name = "John Doe"
        )
        return CartDetails(cart, customer)
    }
}
