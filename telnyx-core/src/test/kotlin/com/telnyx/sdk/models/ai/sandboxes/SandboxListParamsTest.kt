// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes

import com.telnyx.sdk.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SandboxListParamsTest {

    @Test
    fun create() {
        SandboxListParams.builder()
            .name("name")
            .pageNumber(1L)
            .pageSize(1L)
            .addState(SandboxState.QUEUED)
            .tag(SandboxListParams.Tag.builder().putAdditionalProperty("foo", "string").build())
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            SandboxListParams.builder()
                .name("name")
                .pageNumber(1L)
                .pageSize(1L)
                .addState(SandboxState.QUEUED)
                .tag(SandboxListParams.Tag.builder().putAdditionalProperty("foo", "string").build())
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("name", "name")
                    .put("page[number]", "1")
                    .put("page[size]", "1")
                    .put("state", listOf("queued").joinToString(","))
                    .put("tag[foo]", "string")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = SandboxListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
