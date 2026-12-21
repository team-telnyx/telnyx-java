// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.repos

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RepoForkParamsTest {

    @Test
    fun create() {
        RepoForkParams.builder()
            .namespace("namespace")
            .pathName("name")
            .bodyName("run-43")
            .defaultBranchOnly(true)
            .description("description")
            .readOnly(true)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            RepoForkParams.builder()
                .namespace("namespace")
                .pathName("name")
                .bodyName("run-43")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("namespace")
        assertThat(params._pathParam(1)).isEqualTo("name")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            RepoForkParams.builder()
                .namespace("namespace")
                .pathName("name")
                .bodyName("run-43")
                .defaultBranchOnly(true)
                .description("description")
                .readOnly(true)
                .build()

        val body = params._body()

        assertThat(body.bodyName()).isEqualTo("run-43")
        assertThat(body.defaultBranchOnly()).contains(true)
        assertThat(body.description()).contains("description")
        assertThat(body.readOnly()).contains(true)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            RepoForkParams.builder()
                .namespace("namespace")
                .pathName("name")
                .bodyName("run-43")
                .build()

        val body = params._body()

        assertThat(body.bodyName()).isEqualTo("run-43")
    }
}
