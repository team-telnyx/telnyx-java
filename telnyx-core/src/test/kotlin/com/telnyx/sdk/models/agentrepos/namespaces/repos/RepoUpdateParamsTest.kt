// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.repos

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RepoUpdateParamsTest {

    @Test
    fun create() {
        RepoUpdateParams.builder()
            .namespace("namespace")
            .name("name")
            .defaultBranch("default_branch")
            .description("description")
            .readOnly(true)
            .build()
    }

    @Test
    fun pathParams() {
        val params = RepoUpdateParams.builder().namespace("namespace").name("name").build()

        assertThat(params._pathParam(0)).isEqualTo("namespace")
        assertThat(params._pathParam(1)).isEqualTo("name")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            RepoUpdateParams.builder()
                .namespace("namespace")
                .name("name")
                .defaultBranch("default_branch")
                .description("description")
                .readOnly(true)
                .build()

        val body = params._body()

        assertThat(body.defaultBranch()).contains("default_branch")
        assertThat(body.description()).contains("description")
        assertThat(body.readOnly()).contains(true)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = RepoUpdateParams.builder().namespace("namespace").name("name").build()

        val body = params._body()
    }
}
