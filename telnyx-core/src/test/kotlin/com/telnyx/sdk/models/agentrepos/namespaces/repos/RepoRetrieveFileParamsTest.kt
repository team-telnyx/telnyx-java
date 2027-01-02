// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.repos

import com.telnyx.sdk.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RepoRetrieveFileParamsTest {

    @Test
    fun create() {
        RepoRetrieveFileParams.builder()
            .namespace("namespace")
            .name("name")
            .path("path")
            .ref("ref")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            RepoRetrieveFileParams.builder()
                .namespace("namespace")
                .name("name")
                .path("path")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("namespace")
        assertThat(params._pathParam(1)).isEqualTo("name")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            RepoRetrieveFileParams.builder()
                .namespace("namespace")
                .name("name")
                .path("path")
                .ref("ref")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(QueryParams.builder().put("path", "path").put("ref", "ref").build())
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            RepoRetrieveFileParams.builder()
                .namespace("namespace")
                .name("name")
                .path("path")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().put("path", "path").build())
    }
}
