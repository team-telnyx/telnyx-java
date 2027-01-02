// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.repos

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RepoCommitsParamsTest {

    @Test
    fun create() {
        RepoCommitsParams.builder()
            .namespace("namespace")
            .name("name")
            .author(
                RepoCommitsParams.Author.builder().email("agent@example.com").name("agent").build()
            )
            .branch("main")
            .addChange(
                RepoCommitsParams.Change.builder()
                    .path("config.json")
                    .contentBase64("eyJkZWJ1ZyI6IHRydWV9Cg==")
                    .delete(true)
                    .executable(true)
                    .build()
            )
            .message("Add config")
            .expectedHead("expected_head")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            RepoCommitsParams.builder()
                .namespace("namespace")
                .name("name")
                .author(
                    RepoCommitsParams.Author.builder()
                        .email("agent@example.com")
                        .name("agent")
                        .build()
                )
                .branch("main")
                .addChange(RepoCommitsParams.Change.builder().path("config.json").build())
                .message("Add config")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("namespace")
        assertThat(params._pathParam(1)).isEqualTo("name")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            RepoCommitsParams.builder()
                .namespace("namespace")
                .name("name")
                .author(
                    RepoCommitsParams.Author.builder()
                        .email("agent@example.com")
                        .name("agent")
                        .build()
                )
                .branch("main")
                .addChange(
                    RepoCommitsParams.Change.builder()
                        .path("config.json")
                        .contentBase64("eyJkZWJ1ZyI6IHRydWV9Cg==")
                        .delete(true)
                        .executable(true)
                        .build()
                )
                .message("Add config")
                .expectedHead("expected_head")
                .build()

        val body = params._body()

        assertThat(body.author())
            .isEqualTo(
                RepoCommitsParams.Author.builder().email("agent@example.com").name("agent").build()
            )
        assertThat(body.branch()).isEqualTo("main")
        assertThat(body.changes())
            .containsExactly(
                RepoCommitsParams.Change.builder()
                    .path("config.json")
                    .contentBase64("eyJkZWJ1ZyI6IHRydWV9Cg==")
                    .delete(true)
                    .executable(true)
                    .build()
            )
        assertThat(body.message()).isEqualTo("Add config")
        assertThat(body.expectedHead()).contains("expected_head")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            RepoCommitsParams.builder()
                .namespace("namespace")
                .name("name")
                .author(
                    RepoCommitsParams.Author.builder()
                        .email("agent@example.com")
                        .name("agent")
                        .build()
                )
                .branch("main")
                .addChange(RepoCommitsParams.Change.builder().path("config.json").build())
                .message("Add config")
                .build()

        val body = params._body()

        assertThat(body.author())
            .isEqualTo(
                RepoCommitsParams.Author.builder().email("agent@example.com").name("agent").build()
            )
        assertThat(body.branch()).isEqualTo("main")
        assertThat(body.changes())
            .containsExactly(RepoCommitsParams.Change.builder().path("config.json").build())
        assertThat(body.message()).isEqualTo("Add config")
    }
}
