// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.messaging10dlc.brand

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BrandCreateParamsTest {

    @Test
    fun create() {
        BrandCreateParams.builder()
            .city("New York")
            .country("US")
            .displayName("ABC Mobile")
            .email("email")
            .entityType(EntityType.PRIVATE_PROFIT)
            .phone("+12024567890")
            .postalCode("10001")
            .state("NY")
            .street("123")
            .vertical(Vertical.TECHNOLOGY)
            .businessContactEmail("name@example.com")
            .companyName("ABC Inc.")
            .ein("111111111")
            .firstName("John")
            .ipAddress("ipAddress")
            .isReseller(true)
            .lastName("Smith")
            .mobilePhone("+12024567890")
            .mock(true)
            .stockExchange(StockExchange.NASDAQ)
            .stockSymbol("ABC")
            .webhookFailoverUrl("https://webhook.com/9010a453-4df8-4be6-a551-1070892888d6")
            .webhookUrl("https://webhook.com/67ea78a8-9f32-4d04-b62d-f9502e8e5f93")
            .website("http://www.abcmobile.com")
            .build()
    }

    @Test
    fun body() {
        val params =
            BrandCreateParams.builder()
                .city("New York")
                .country("US")
                .displayName("ABC Mobile")
                .email("email")
                .entityType(EntityType.PRIVATE_PROFIT)
                .phone("+12024567890")
                .postalCode("10001")
                .state("NY")
                .street("123")
                .vertical(Vertical.TECHNOLOGY)
                .businessContactEmail("name@example.com")
                .companyName("ABC Inc.")
                .ein("111111111")
                .firstName("John")
                .ipAddress("ipAddress")
                .isReseller(true)
                .lastName("Smith")
                .mobilePhone("+12024567890")
                .mock(true)
                .stockExchange(StockExchange.NASDAQ)
                .stockSymbol("ABC")
                .webhookFailoverUrl("https://webhook.com/9010a453-4df8-4be6-a551-1070892888d6")
                .webhookUrl("https://webhook.com/67ea78a8-9f32-4d04-b62d-f9502e8e5f93")
                .website("http://www.abcmobile.com")
                .build()

        val body = params._body()

        assertThat(body.city()).isEqualTo("New York")
        assertThat(body.country()).isEqualTo("US")
        assertThat(body.displayName()).isEqualTo("ABC Mobile")
        assertThat(body.email()).isEqualTo("email")
        assertThat(body.entityType()).isEqualTo(EntityType.PRIVATE_PROFIT)
        assertThat(body.phone()).isEqualTo("+12024567890")
        assertThat(body.postalCode()).isEqualTo("10001")
        assertThat(body.state()).isEqualTo("NY")
        assertThat(body.street()).isEqualTo("123")
        assertThat(body.vertical()).isEqualTo(Vertical.TECHNOLOGY)
        assertThat(body.businessContactEmail()).contains("name@example.com")
        assertThat(body.companyName()).contains("ABC Inc.")
        assertThat(body.ein()).contains("111111111")
        assertThat(body.firstName()).contains("John")
        assertThat(body.ipAddress()).contains("ipAddress")
        assertThat(body.isReseller()).contains(true)
        assertThat(body.lastName()).contains("Smith")
        assertThat(body.mobilePhone()).contains("+12024567890")
        assertThat(body.mock()).contains(true)
        assertThat(body.stockExchange()).contains(StockExchange.NASDAQ)
        assertThat(body.stockSymbol()).contains("ABC")
        assertThat(body.webhookFailoverUrl())
            .contains("https://webhook.com/9010a453-4df8-4be6-a551-1070892888d6")
        assertThat(body.webhookUrl())
            .contains("https://webhook.com/67ea78a8-9f32-4d04-b62d-f9502e8e5f93")
        assertThat(body.website()).contains("http://www.abcmobile.com")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            BrandCreateParams.builder()
                .city("New York")
                .country("US")
                .displayName("ABC Mobile")
                .email("email")
                .entityType(EntityType.PRIVATE_PROFIT)
                .phone("+12024567890")
                .postalCode("10001")
                .state("NY")
                .street("123")
                .vertical(Vertical.TECHNOLOGY)
                .build()

        val body = params._body()

        assertThat(body.city()).isEqualTo("New York")
        assertThat(body.country()).isEqualTo("US")
        assertThat(body.displayName()).isEqualTo("ABC Mobile")
        assertThat(body.email()).isEqualTo("email")
        assertThat(body.entityType()).isEqualTo(EntityType.PRIVATE_PROFIT)
        assertThat(body.phone()).isEqualTo("+12024567890")
        assertThat(body.postalCode()).isEqualTo("10001")
        assertThat(body.state()).isEqualTo("NY")
        assertThat(body.street()).isEqualTo("123")
        assertThat(body.vertical()).isEqualTo(Vertical.TECHNOLOGY)
    }
}
