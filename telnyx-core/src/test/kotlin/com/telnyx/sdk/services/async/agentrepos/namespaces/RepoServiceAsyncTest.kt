// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.agentrepos.namespaces

import com.github.tomakehurst.wiremock.client.WireMock.anyUrl
import com.github.tomakehurst.wiremock.client.WireMock.get
import com.github.tomakehurst.wiremock.client.WireMock.ok
import com.github.tomakehurst.wiremock.client.WireMock.stubFor
import com.github.tomakehurst.wiremock.junit5.WireMockRuntimeInfo
import com.github.tomakehurst.wiremock.junit5.WireMockTest
import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoCommitsParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoCompactParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoCreateParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoDeleteParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoForkParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoImportParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoListParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveBlobParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveFileParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveGet3Params
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveGetParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveLogParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveRawParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveRefsParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveTokensParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoUpdateParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.parallel.ResourceLock

@WireMockTest
@ResourceLock("https://github.com/wiremock/wiremock/issues/169")
internal class RepoServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val repoServiceAsync = client.agentRepos().namespaces().repos()

        val repoFuture =
            repoServiceAsync.create(
                RepoCreateParams.builder()
                    .namespace("namespace")
                    .name("run-42")
                    .defaultBranch("default_branch")
                    .description("Workspace for run 42")
                    .readOnly(true)
                    .build()
            )

        val repo = repoFuture.get()
        repo.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val repoServiceAsync = client.agentRepos().namespaces().repos()

        val repoFuture =
            repoServiceAsync.retrieve(
                RepoRetrieveParams.builder().namespace("namespace").name("name").build()
            )

        val repo = repoFuture.get()
        repo.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val repoServiceAsync = client.agentRepos().namespaces().repos()

        val repoFuture =
            repoServiceAsync.update(
                RepoUpdateParams.builder()
                    .namespace("namespace")
                    .name("name")
                    .defaultBranch("default_branch")
                    .description("description")
                    .readOnly(true)
                    .build()
            )

        val repo = repoFuture.get()
        repo.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val repoServiceAsync = client.agentRepos().namespaces().repos()

        val reposFuture =
            repoServiceAsync.list(
                RepoListParams.builder()
                    .namespace("namespace")
                    .cursor("cursor")
                    .direction(RepoListParams.Direction.ASC)
                    .limit(1L)
                    .search("search")
                    .sort(RepoListParams.Sort.CREATED_AT)
                    .build()
            )

        val repos = reposFuture.get()
        repos.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val repoServiceAsync = client.agentRepos().namespaces().repos()

        val repoFuture =
            repoServiceAsync.delete(
                RepoDeleteParams.builder().namespace("namespace").name("name").build()
            )

        val repo = repoFuture.get()
        repo.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun commits() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val repoServiceAsync = client.agentRepos().namespaces().repos()

        val responseFuture =
            repoServiceAsync.commits(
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
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun compact() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val repoServiceAsync = client.agentRepos().namespaces().repos()

        val responseFuture =
            repoServiceAsync.compact(
                RepoCompactParams.builder().namespace("namespace").name("name").build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun fork() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val repoServiceAsync = client.agentRepos().namespaces().repos()

        val responseFuture =
            repoServiceAsync.fork(
                RepoForkParams.builder()
                    .namespace("namespace")
                    .pathName("name")
                    .bodyName("run-43")
                    .defaultBranchOnly(true)
                    .description("description")
                    .readOnly(true)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun import_() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val repoServiceAsync = client.agentRepos().namespaces().repos()

        val responseFuture =
            repoServiceAsync.import_(
                RepoImportParams.builder()
                    .namespace("namespace")
                    .name("name")
                    .branch("branch")
                    .depth(1L)
                    .github("pallets/flask")
                    .readOnly(true)
                    .url("url")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Test
    fun retrieveBlob(wmRuntimeInfo: WireMockRuntimeInfo) {
        val client =
            TelnyxOkHttpClientAsync.builder()
                .baseUrl(wmRuntimeInfo.httpBaseUrl)
                .apiKey("My API Key")
                .build()
        val repoServiceAsync = client.agentRepos().namespaces().repos()
        stubFor(get(anyUrl()).willReturn(ok().withBody("abc")))

        val responseFuture =
            repoServiceAsync.retrieveBlob(
                RepoRetrieveBlobParams.builder()
                    .namespace("namespace")
                    .name("name")
                    .hash("ecc2efdd09bd231a9ad9bd2aada37aa7ccc3d38a")
                    .build()
            )

        val response = responseFuture.get()
        assertThat(response.body()).hasContent("abc")
    }

    @Test
    fun retrieveFile(wmRuntimeInfo: WireMockRuntimeInfo) {
        val client =
            TelnyxOkHttpClientAsync.builder()
                .baseUrl(wmRuntimeInfo.httpBaseUrl)
                .apiKey("My API Key")
                .build()
        val repoServiceAsync = client.agentRepos().namespaces().repos()
        stubFor(get(anyUrl()).willReturn(ok().withBody("abc")))

        val responseFuture =
            repoServiceAsync.retrieveFile(
                RepoRetrieveFileParams.builder()
                    .namespace("namespace")
                    .name("name")
                    .path("path")
                    .ref("ref")
                    .build()
            )

        val response = responseFuture.get()
        assertThat(response.body()).hasContent("abc")
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveGet() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val repoServiceAsync = client.agentRepos().namespaces().repos()

        val responseFuture =
            repoServiceAsync.retrieveGet(
                RepoRetrieveGetParams.builder()
                    .namespace("namespace")
                    .name("name")
                    .hash("ecc2efdd09bd231a9ad9bd2aada37aa7ccc3d38a")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveGet3() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val repoServiceAsync = client.agentRepos().namespaces().repos()

        val responseFuture =
            repoServiceAsync.retrieveGet3(
                RepoRetrieveGet3Params.builder()
                    .namespace("namespace")
                    .name("name")
                    .hash("ecc2efdd09bd231a9ad9bd2aada37aa7ccc3d38a")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveLog() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val repoServiceAsync = client.agentRepos().namespaces().repos()

        val responseFuture =
            repoServiceAsync.retrieveLog(
                RepoRetrieveLogParams.builder()
                    .namespace("namespace")
                    .name("name")
                    .limit(1L)
                    .offset(0L)
                    .ref("ref")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Test
    fun retrieveRaw(wmRuntimeInfo: WireMockRuntimeInfo) {
        val client =
            TelnyxOkHttpClientAsync.builder()
                .baseUrl(wmRuntimeInfo.httpBaseUrl)
                .apiKey("My API Key")
                .build()
        val repoServiceAsync = client.agentRepos().namespaces().repos()
        stubFor(get(anyUrl()).willReturn(ok().withBody("abc")))

        val responseFuture =
            repoServiceAsync.retrieveRaw(
                RepoRetrieveRawParams.builder()
                    .namespace("namespace")
                    .name("name")
                    .ref("ref")
                    .path("path")
                    .build()
            )

        val response = responseFuture.get()
        assertThat(response.body()).hasContent("abc")
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveRefs() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val repoServiceAsync = client.agentRepos().namespaces().repos()

        val responseFuture =
            repoServiceAsync.retrieveRefs(
                RepoRetrieveRefsParams.builder().namespace("namespace").name("name").build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveTokens() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val repoServiceAsync = client.agentRepos().namespaces().repos()

        val responseFuture =
            repoServiceAsync.retrieveTokens(
                RepoRetrieveTokensParams.builder()
                    .namespace("namespace")
                    .name("name")
                    .pageNumber(1L)
                    .pageSize(1L)
                    .state(RepoRetrieveTokensParams.State.ACTIVE)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
