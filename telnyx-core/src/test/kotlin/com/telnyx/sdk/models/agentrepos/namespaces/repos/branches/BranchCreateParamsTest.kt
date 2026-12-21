// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.repos.branches

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BranchCreateParamsTest {

    @Test
    fun create() {
        BranchCreateParams.builder()
            .namespace("namespace")
            .pathName("name")
            .bodyName("experiment")
            .from("refs/heads/main")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            BranchCreateParams.builder()
                .namespace("namespace")
                .pathName("name")
                .bodyName("experiment")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("namespace")
        assertThat(params._pathParam(1)).isEqualTo("name")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            BranchCreateParams.builder()
                .namespace("namespace")
                .pathName("name")
                .bodyName("experiment")
                .from("refs/heads/main")
                .build()

        val body = params._body()

        assertThat(body.bodyName()).isEqualTo("experiment")
        assertThat(body.from()).contains("refs/heads/main")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            BranchCreateParams.builder()
                .namespace("namespace")
                .pathName("name")
                .bodyName("experiment")
                .build()

        val body = params._body()

        assertThat(body.bodyName()).isEqualTo("experiment")
    }
}
