// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.assistants.tests

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TestCreateParamsTest {

    @Test
    fun create() {
        TestCreateParams.builder()
            .idempotencyKey("8e03978e-40d5-43e8-bc93-6894a57f9326")
            .destination("550e8400-e29b-41d4-a716-446655440000")
            .instructions(
                "Act as a frustrated customer who received a damaged product. Ask for a refund and escalate if not satisfied with the initial response."
            )
            .name("Customer Support Bot Test")
            .addRubric(
                TestCreateParams.Rubric.builder()
                    .criteria("Assistant responds within 30 seconds")
                    .name("Response Time")
                    .build()
            )
            .addRubric(
                TestCreateParams.Rubric.builder()
                    .criteria("Provides correct product information")
                    .name("Accuracy")
                    .build()
            )
            .description("description")
            .maxDurationSeconds(1L)
            .telnyxConversationChannel(TelnyxConversationChannel.WEB_CHAT)
            .testSuite("test_suite")
            .build()
    }

    @Test
    fun headers() {
        val params =
            TestCreateParams.builder()
                .idempotencyKey("8e03978e-40d5-43e8-bc93-6894a57f9326")
                .destination("550e8400-e29b-41d4-a716-446655440000")
                .instructions(
                    "Act as a frustrated customer who received a damaged product. Ask for a refund and escalate if not satisfied with the initial response."
                )
                .name("Customer Support Bot Test")
                .addRubric(
                    TestCreateParams.Rubric.builder()
                        .criteria("Assistant responds within 30 seconds")
                        .name("Response Time")
                        .build()
                )
                .addRubric(
                    TestCreateParams.Rubric.builder()
                        .criteria("Provides correct product information")
                        .name("Accuracy")
                        .build()
                )
                .description("description")
                .maxDurationSeconds(1L)
                .telnyxConversationChannel(TelnyxConversationChannel.WEB_CHAT)
                .testSuite("test_suite")
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(
                com.telnyx.sdk.core.http.Headers.builder()
                    .put("Idempotency-Key", "8e03978e-40d5-43e8-bc93-6894a57f9326")
                    .build()
            )
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params =
            TestCreateParams.builder()
                .destination("550e8400-e29b-41d4-a716-446655440000")
                .instructions(
                    "Act as a frustrated customer who received a damaged product. Ask for a refund and escalate if not satisfied with the initial response."
                )
                .name("Customer Support Bot Test")
                .addRubric(
                    TestCreateParams.Rubric.builder()
                        .criteria("Assistant responds within 30 seconds")
                        .name("Response Time")
                        .build()
                )
                .addRubric(
                    TestCreateParams.Rubric.builder()
                        .criteria("Provides correct product information")
                        .name("Accuracy")
                        .build()
                )
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(com.telnyx.sdk.core.http.Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            TestCreateParams.builder()
                .idempotencyKey("8e03978e-40d5-43e8-bc93-6894a57f9326")
                .destination("550e8400-e29b-41d4-a716-446655440000")
                .instructions(
                    "Act as a frustrated customer who received a damaged product. Ask for a refund and escalate if not satisfied with the initial response."
                )
                .name("Customer Support Bot Test")
                .addRubric(
                    TestCreateParams.Rubric.builder()
                        .criteria("Assistant responds within 30 seconds")
                        .name("Response Time")
                        .build()
                )
                .addRubric(
                    TestCreateParams.Rubric.builder()
                        .criteria("Provides correct product information")
                        .name("Accuracy")
                        .build()
                )
                .description("description")
                .maxDurationSeconds(1L)
                .telnyxConversationChannel(TelnyxConversationChannel.WEB_CHAT)
                .testSuite("test_suite")
                .build()

        val body = params._body()

        assertThat(body.destination()).isEqualTo("550e8400-e29b-41d4-a716-446655440000")
        assertThat(body.instructions())
            .isEqualTo(
                "Act as a frustrated customer who received a damaged product. Ask for a refund and escalate if not satisfied with the initial response."
            )
        assertThat(body.name()).isEqualTo("Customer Support Bot Test")
        assertThat(body.rubric())
            .containsExactly(
                TestCreateParams.Rubric.builder()
                    .criteria("Assistant responds within 30 seconds")
                    .name("Response Time")
                    .build(),
                TestCreateParams.Rubric.builder()
                    .criteria("Provides correct product information")
                    .name("Accuracy")
                    .build(),
            )
        assertThat(body.description()).contains("description")
        assertThat(body.maxDurationSeconds()).contains(1L)
        assertThat(body.telnyxConversationChannel()).contains(TelnyxConversationChannel.WEB_CHAT)
        assertThat(body.testSuite()).contains("test_suite")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            TestCreateParams.builder()
                .destination("550e8400-e29b-41d4-a716-446655440000")
                .instructions(
                    "Act as a frustrated customer who received a damaged product. Ask for a refund and escalate if not satisfied with the initial response."
                )
                .name("Customer Support Bot Test")
                .addRubric(
                    TestCreateParams.Rubric.builder()
                        .criteria("Assistant responds within 30 seconds")
                        .name("Response Time")
                        .build()
                )
                .addRubric(
                    TestCreateParams.Rubric.builder()
                        .criteria("Provides correct product information")
                        .name("Accuracy")
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.destination()).isEqualTo("550e8400-e29b-41d4-a716-446655440000")
        assertThat(body.instructions())
            .isEqualTo(
                "Act as a frustrated customer who received a damaged product. Ask for a refund and escalate if not satisfied with the initial response."
            )
        assertThat(body.name()).isEqualTo("Customer Support Bot Test")
        assertThat(body.rubric())
            .containsExactly(
                TestCreateParams.Rubric.builder()
                    .criteria("Assistant responds within 30 seconds")
                    .name("Response Time")
                    .build(),
                TestCreateParams.Rubric.builder()
                    .criteria("Provides correct product information")
                    .name("Accuracy")
                    .build(),
            )
    }
}
