// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.repos

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RepoImportParamsTest {

    @Test
    fun create() {
        RepoImportParams.builder()
            .namespace("namespace")
            .name("name")
            .branch("branch")
            .depth(1L)
            .github("pallets/flask")
            .readOnly(true)
            .url("url")
            .build()
    }

    @Test
    fun pathParams() {
        val params = RepoImportParams.builder().namespace("namespace").name("name").build()

        assertThat(params._pathParam(0)).isEqualTo("namespace")
        assertThat(params._pathParam(1)).isEqualTo("name")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            RepoImportParams.builder()
                .namespace("namespace")
                .name("name")
                .branch("branch")
                .depth(1L)
                .github("pallets/flask")
                .readOnly(true)
                .url("url")
                .build()

        val body = params._body()

        assertThat(body.branch()).contains("branch")
        assertThat(body.depth()).contains(1L)
        assertThat(body.github()).contains("pallets/flask")
        assertThat(body.readOnly()).contains(true)
        assertThat(body.url()).contains("url")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = RepoImportParams.builder().namespace("namespace").name("name").build()

        val body = params._body()
    }
}
