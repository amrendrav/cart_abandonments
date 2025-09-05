package com.retail.agent

import com.retail.agent.cartrecovery.CartRecoveryAgent
import com.retail.agent.cartrecovery.AbandonedCart
import com.retail.service.CustomerService
import com.retail.agent.cartrecovery.CampaignService
import com.retail.agent.cartrecovery.CartService
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import java.time.Duration
import java.time.LocalDateTime

class CartRecoveryAgentTest {
    private val cartService: CartService = mock()
    private val customerService: CustomerService = mock()
    private val campaignService: CampaignService = mock()
    private val agent = CartRecoveryAgent(cartService, customerService, campaignService)

    @Test
    fun `detectAbandonedCarts returns abandoned carts from service`() {
        val expectedCarts = listOf(
            AbandonedCart("cart1", "customer1", emptyList(), LocalDateTime.now(), 0.0),
            AbandonedCart("cart2", "customer2", emptyList(), LocalDateTime.now(), 0.0)
        )
        whenever(cartService.findAbandonedCarts(Duration.ofMinutes(30))).thenReturn(expectedCarts)
        val result = agent.detectAbandonedCarts()
        assertEquals(expectedCarts, result)
    }
}
