// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.agentrepos.namespaces

import com.github.tomakehurst.wiremock.client.WireMock.anyUrl
import com.github.tomakehurst.wiremock.client.WireMock.get
import com.github.tomakehurst.wiremock.client.WireMock.ok
import com.github.tomakehurst.wiremock.client.WireMock.stubFor
import com.github.tomakehurst.wiremock.junit5.WireMockRuntimeInfo
import com.github.tomakehurst.wiremock.junit5.WireMockTest
import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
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
internal class RepoServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val repoService = client.agentRepos().namespaces().repos()

        val repo =
            repoService.create(
                RepoCreateParams.builder()
                    .namespace("namespace")
                    .name("run-42")
                    .defaultBranch("default_branch")
                    .description("Workspace for run 42")
                    .readOnly(true)
                    .build()
            )

        repo.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val repoService = client.agentRepos().namespaces().repos()

        val repo =
            repoService.retrieve(
                RepoRetrieveParams.builder().namespace("namespace").name("name").build()
            )

        repo.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val repoService = client.agentRepos().namespaces().repos()

        val repo =
            repoService.update(
                RepoUpdateParams.builder()
                    .namespace("namespace")
                    .name("name")
                    .defaultBranch("default_branch")
                    .description("description")
                    .readOnly(true)
                    .build()
            )

        repo.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val repoService = client.agentRepos().namespaces().repos()

        val repos =
            repoService.list(
                RepoListParams.builder()
                    .namespace("namespace")
                    .cursor("cursor")
                    .direction(RepoListParams.Direction.ASC)
                    .limit(1L)
                    .search("search")
                    .sort(RepoListParams.Sort.CREATED_AT)
                    .build()
            )

        repos.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val repoService = client.agentRepos().namespaces().repos()

        val repo =
            repoService.delete(
                RepoDeleteParams.builder().namespace("namespace").name("name").build()
            )

        repo.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun commits() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val repoService = client.agentRepos().namespaces().repos()

        val response =
            repoService.commits(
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

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun compact() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val repoService = client.agentRepos().namespaces().repos()

        val response =
            repoService.compact(
                RepoCompactParams.builder().namespace("namespace").name("name").build()
            )

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun fork() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val repoService = client.agentRepos().namespaces().repos()

        val response =
            repoService.fork(
                RepoForkParams.builder()
                    .namespace("namespace")
                    .pathName("name")
                    .bodyName("run-43")
                    .defaultBranchOnly(true)
                    .description("description")
                    .readOnly(true)
                    .build()
            )

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun import_() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val repoService = client.agentRepos().namespaces().repos()

        val response =
            repoService.import_(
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

        response.validate()
    }

    @Test
    fun retrieveBlob(wmRuntimeInfo: WireMockRuntimeInfo) {
        val client =
            TelnyxOkHttpClient.builder()
                .baseUrl(wmRuntimeInfo.httpBaseUrl)
                .apiKey("My API Key")
                .build()
        val repoService = client.agentRepos().namespaces().repos()
        stubFor(get(anyUrl()).willReturn(ok().withBody("abc")))

        val response =
            repoService.retrieveBlob(
                RepoRetrieveBlobParams.builder()
                    .namespace("namespace")
                    .name("name")
                    .hash("ecc2efdd09bd231a9ad9bd2aada37aa7ccc3d38a")
                    .build()
            )

        assertThat(response.body()).hasContent("abc")
    }

    @Test
    fun retrieveFile(wmRuntimeInfo: WireMockRuntimeInfo) {
        val client =
            TelnyxOkHttpClient.builder()
                .baseUrl(wmRuntimeInfo.httpBaseUrl)
                .apiKey("My API Key")
                .build()
        val repoService = client.agentRepos().namespaces().repos()
        stubFor(get(anyUrl()).willReturn(ok().withBody("abc")))

        val response =
            repoService.retrieveFile(
                RepoRetrieveFileParams.builder()
                    .namespace("namespace")
                    .name("name")
                    .path("path")
                    .ref("ref")
                    .build()
            )

        assertThat(response.body()).hasContent("abc")
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveGet() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val repoService = client.agentRepos().namespaces().repos()

        val response =
            repoService.retrieveGet(
                RepoRetrieveGetParams.builder()
                    .namespace("namespace")
                    .name("name")
                    .hash("ecc2efdd09bd231a9ad9bd2aada37aa7ccc3d38a")
                    .build()
            )

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveGet3() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val repoService = client.agentRepos().namespaces().repos()

        val response =
            repoService.retrieveGet3(
                RepoRetrieveGet3Params.builder()
                    .namespace("namespace")
                    .name("name")
                    .hash("ecc2efdd09bd231a9ad9bd2aada37aa7ccc3d38a")
                    .build()
            )

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveLog() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val repoService = client.agentRepos().namespaces().repos()

        val response =
            repoService.retrieveLog(
                RepoRetrieveLogParams.builder()
                    .namespace("namespace")
                    .name("name")
                    .limit(1L)
                    .offset(0L)
                    .ref("ref")
                    .build()
            )

        response.validate()
    }

    @Test
    fun retrieveRaw(wmRuntimeInfo: WireMockRuntimeInfo) {
        val client =
            TelnyxOkHttpClient.builder()
                .baseUrl(wmRuntimeInfo.httpBaseUrl)
                .apiKey("My API Key")
                .build()
        val repoService = client.agentRepos().namespaces().repos()
        stubFor(get(anyUrl()).willReturn(ok().withBody("abc")))

        val response =
            repoService.retrieveRaw(
                RepoRetrieveRawParams.builder()
                    .namespace("namespace")
                    .name("name")
                    .ref("ref")
                    .path("path")
                    .build()
            )

        assertThat(response.body()).hasContent("abc")
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveRefs() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val repoService = client.agentRepos().namespaces().repos()

        val response =
            repoService.retrieveRefs(
                RepoRetrieveRefsParams.builder().namespace("namespace").name("name").build()
            )

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveTokens() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val repoService = client.agentRepos().namespaces().repos()

        val response =
            repoService.retrieveTokens(
                RepoRetrieveTokensParams.builder()
                    .namespace("namespace")
                    .name("name")
                    .pageNumber(1L)
                    .pageSize(1L)
                    .state(RepoRetrieveTokensParams.State.ACTIVE)
                    .build()
            )

        response.validate()
    }
}
