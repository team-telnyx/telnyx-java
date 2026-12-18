// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.repos

import com.telnyx.sdk.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RepoRetrieveLogParamsTest {

    @Test
    fun create() {
        RepoRetrieveLogParams.builder()
            .namespace("namespace")
            .name("name")
            .limit(1L)
            .offset(0L)
            .ref("ref")
            .build()
    }

    @Test
    fun pathParams() {
        val params = RepoRetrieveLogParams.builder().namespace("namespace").name("name").build()

        assertThat(params._pathParam(0)).isEqualTo("namespace")
        assertThat(params._pathParam(1)).isEqualTo("name")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            RepoRetrieveLogParams.builder()
                .namespace("namespace")
                .name("name")
                .limit(1L)
                .offset(0L)
                .ref("ref")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder().put("limit", "1").put("offset", "0").put("ref", "ref").build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = RepoRetrieveLogParams.builder().namespace("namespace").name("name").build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
