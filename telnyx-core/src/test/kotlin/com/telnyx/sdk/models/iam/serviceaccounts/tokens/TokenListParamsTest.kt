// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.serviceaccounts.tokens

import com.telnyx.sdk.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TokenListParamsTest {

    @Test
    fun create() {
        TokenListParams.builder()
            .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
            .filterNameContains("filter[name][contains]")
            .addFilterStatus(TokenListParams.FilterStatus.ACTIVE)
            .addFilterTagsOverlap("string")
            .filterUsed(true)
            .pageNumber(1L)
            .pageSize(1L)
            .build()
    }

    @Test
    fun pathParams() {
        val params = TokenListParams.builder().id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2").build()

        assertThat(params._pathParam(0)).isEqualTo("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            TokenListParams.builder()
                .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                .filterNameContains("filter[name][contains]")
                .addFilterStatus(TokenListParams.FilterStatus.ACTIVE)
                .addFilterTagsOverlap("string")
                .filterUsed(true)
                .pageNumber(1L)
                .pageSize(1L)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("filter[name][contains]", "filter[name][contains]")
                    .put("filter[status]", listOf("active").joinToString(","))
                    .put("filter[tags][overlaps]", listOf("string").joinToString(","))
                    .put("filter[used]", "true")
                    .put("page[number]", "1")
                    .put("page[size]", "1")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = TokenListParams.builder().id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2").build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
