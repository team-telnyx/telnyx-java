// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.sttintegrations

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CommunitySttEngineModelTest {

    @Test
    fun create() {
        val communitySttEngineModel =
            CommunitySttEngineModel.builder()
                .name("large-v3")
                .supportedLanguages(listOf("en", "es", "multi"))
                .build()

        assertThat(communitySttEngineModel.name()).isEqualTo("large-v3")
        assertThat(communitySttEngineModel.supportedLanguages().getOrNull())
            .containsExactly("en", "es", "multi")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val communitySttEngineModel =
            CommunitySttEngineModel.builder()
                .name("large-v3")
                .supportedLanguages(listOf("en", "es", "multi"))
                .build()

        val roundtrippedCommunitySttEngineModel =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(communitySttEngineModel),
                jacksonTypeRef<CommunitySttEngineModel>(),
            )

        assertThat(roundtrippedCommunitySttEngineModel).isEqualTo(communitySttEngineModel)
    }
}
