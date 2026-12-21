// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.repos

import com.telnyx.sdk.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RepoListParamsTest {

    @Test
    fun create() {
        RepoListParams.builder()
            .namespace("namespace")
            .cursor("cursor")
            .direction(RepoListParams.Direction.ASC)
            .limit(1L)
            .search("search")
            .sort(RepoListParams.Sort.CREATED_AT)
            .build()
    }

    @Test
    fun pathParams() {
        val params = RepoListParams.builder().namespace("namespace").build()

        assertThat(params._pathParam(0)).isEqualTo("namespace")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            RepoListParams.builder()
                .namespace("namespace")
                .cursor("cursor")
                .direction(RepoListParams.Direction.ASC)
                .limit(1L)
                .search("search")
                .sort(RepoListParams.Sort.CREATED_AT)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("cursor", "cursor")
                    .put("direction", "asc")
                    .put("limit", "1")
                    .put("search", "search")
                    .put("sort", "created_at")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = RepoListParams.builder().namespace("namespace").build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
