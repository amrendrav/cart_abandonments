package com.retail.agent.cartrecovery

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.stereotype.Service

@Configuration
class ToolConfiguration(
    private val emailService: EmailService,
    private val smsService: SMSService,
    private val analyticsService: AnalyticsService
) {
    @Bean
    fun emailTool(): EmailTool = EmailTool(emailService)

    @Bean
    fun smsTool(): SMSTool = SMSTool(smsService)

    @Bean
    fun analyticsTool(): AnalyticsTool = AnalyticsTool(analyticsService)
}

// Minimal stubs for required tool and service classes
class EmailTool(private val emailService: EmailService)
class SMSTool(private val smsService: SMSService)
class AnalyticsTool(private val analyticsService: AnalyticsService)

@Service
class EmailService
@Service
class SMSService
@Service
class AnalyticsService
