// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.messagingprofiles.autorespconfigs

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MessagingAutoRespConfigCreateSchemaTest {

    @Test
    fun create() {
        val messagingAutoRespConfigCreateSchema =
            MessagingAutoRespConfigCreateSchema.builder()
                .countryCode("US")
                .addKeyword("keyword1")
                .addKeyword("keyword2")
                .op(MessagingAutoRespConfigCreateSchema.Op.START)
                .respText("Thank you for your message")
                .build()

        assertThat(messagingAutoRespConfigCreateSchema.countryCode()).isEqualTo("US")
        assertThat(messagingAutoRespConfigCreateSchema.keywords())
            .containsExactly("keyword1", "keyword2")
        assertThat(messagingAutoRespConfigCreateSchema.op())
            .isEqualTo(MessagingAutoRespConfigCreateSchema.Op.START)
        assertThat(messagingAutoRespConfigCreateSchema.respText())
            .contains("Thank you for your message")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val messagingAutoRespConfigCreateSchema =
            MessagingAutoRespConfigCreateSchema.builder()
                .countryCode("US")
                .addKeyword("keyword1")
                .addKeyword("keyword2")
                .op(MessagingAutoRespConfigCreateSchema.Op.START)
                .respText("Thank you for your message")
                .build()

        val roundtrippedMessagingAutoRespConfigCreateSchema =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(messagingAutoRespConfigCreateSchema),
                jacksonTypeRef<MessagingAutoRespConfigCreateSchema>(),
            )

        assertThat(roundtrippedMessagingAutoRespConfigCreateSchema)
            .isEqualTo(messagingAutoRespConfigCreateSchema)
    }
}
