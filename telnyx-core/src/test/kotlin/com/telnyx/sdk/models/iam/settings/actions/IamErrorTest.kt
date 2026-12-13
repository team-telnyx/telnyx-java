// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.settings.actions

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamErrorTest {

    @Test
    fun create() {
        val iamError =
            IamError.builder()
                .code("code")
                .title("title")
                .detail("detail")
                .meta(
                    IamError.Meta.builder()
                        .addDeniedRoleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .url("https://example.com")
                        .build()
                )
                .source(
                    IamError.Source.builder()
                        .pointer("pointer")
                        .value(JsonValue.from(mapOf<String, Any>()))
                        .build()
                )
                .build()

        assertThat(iamError.code()).isEqualTo("code")
        assertThat(iamError.title()).isEqualTo("title")
        assertThat(iamError.detail()).contains("detail")
        assertThat(iamError.meta())
            .contains(
                IamError.Meta.builder()
                    .addDeniedRoleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .url("https://example.com")
                    .build()
            )
        assertThat(iamError.source())
            .contains(
                IamError.Source.builder()
                    .pointer("pointer")
                    .value(JsonValue.from(mapOf<String, Any>()))
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamError =
            IamError.builder()
                .code("code")
                .title("title")
                .detail("detail")
                .meta(
                    IamError.Meta.builder()
                        .addDeniedRoleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .url("https://example.com")
                        .build()
                )
                .source(
                    IamError.Source.builder()
                        .pointer("pointer")
                        .value(JsonValue.from(mapOf<String, Any>()))
                        .build()
                )
                .build()

        val roundtrippedIamError =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamError),
                jacksonTypeRef<IamError>(),
            )

        assertThat(roundtrippedIamError).isEqualTo(iamError)
    }
}
