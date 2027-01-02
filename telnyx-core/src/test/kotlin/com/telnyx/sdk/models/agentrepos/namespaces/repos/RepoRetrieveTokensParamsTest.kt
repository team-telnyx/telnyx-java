// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.repos

import com.telnyx.sdk.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RepoRetrieveTokensParamsTest {

    @Test
    fun create() {
        RepoRetrieveTokensParams.builder()
            .namespace("namespace")
            .name("name")
            .pageNumber(1L)
            .pageSize(1L)
            .state(RepoRetrieveTokensParams.State.ACTIVE)
            .build()
    }

    @Test
    fun pathParams() {
        val params = RepoRetrieveTokensParams.builder().namespace("namespace").name("name").build()

        assertThat(params._pathParam(0)).isEqualTo("namespace")
        assertThat(params._pathParam(1)).isEqualTo("name")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            RepoRetrieveTokensParams.builder()
                .namespace("namespace")
                .name("name")
                .pageNumber(1L)
                .pageSize(1L)
                .state(RepoRetrieveTokensParams.State.ACTIVE)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("page[number]", "1")
                    .put("page[size]", "1")
                    .put("state", "active")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = RepoRetrieveTokensParams.builder().namespace("namespace").name("name").build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
