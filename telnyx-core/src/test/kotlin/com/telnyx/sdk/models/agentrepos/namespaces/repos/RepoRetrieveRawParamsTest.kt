// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.repos

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RepoRetrieveRawParamsTest {

    @Test
    fun create() {
        RepoRetrieveRawParams.builder()
            .namespace("namespace")
            .name("name")
            .ref("ref")
            .path("path")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            RepoRetrieveRawParams.builder()
                .namespace("namespace")
                .name("name")
                .ref("ref")
                .path("path")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("namespace")
        assertThat(params._pathParam(1)).isEqualTo("name")
        assertThat(params._pathParam(2)).isEqualTo("ref")
        assertThat(params._pathParam(3)).isEqualTo("path")
        // out-of-bound path param
        assertThat(params._pathParam(4)).isEqualTo("")
    }
}
