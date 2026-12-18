// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.repos

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RepoCreateParamsTest {

    @Test
    fun create() {
        RepoCreateParams.builder()
            .namespace("namespace")
            .name("run-42")
            .defaultBranch("default_branch")
            .description("Workspace for run 42")
            .readOnly(true)
            .build()
    }

    @Test
    fun pathParams() {
        val params = RepoCreateParams.builder().namespace("namespace").name("run-42").build()

        assertThat(params._pathParam(0)).isEqualTo("namespace")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            RepoCreateParams.builder()
                .namespace("namespace")
                .name("run-42")
                .defaultBranch("default_branch")
                .description("Workspace for run 42")
                .readOnly(true)
                .build()

        val body = params._body()

        assertThat(body.name()).isEqualTo("run-42")
        assertThat(body.defaultBranch()).contains("default_branch")
        assertThat(body.description()).contains("Workspace for run 42")
        assertThat(body.readOnly()).contains(true)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = RepoCreateParams.builder().namespace("namespace").name("run-42").build()

        val body = params._body()

        assertThat(body.name()).isEqualTo("run-42")
    }
}
