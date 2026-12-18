// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.agentrepos.namespaces.repos

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.agentrepos.namespaces.repos.branches.BranchCreateParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.branches.BranchDeleteParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class BranchServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val branchServiceAsync = client.agentRepos().namespaces().repos().branches()

        val branchFuture =
            branchServiceAsync.create(
                BranchCreateParams.builder()
                    .namespace("namespace")
                    .pathName("name")
                    .bodyName("experiment")
                    .from("refs/heads/main")
                    .build()
            )

        val branch = branchFuture.get()
        branch.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val branchServiceAsync = client.agentRepos().namespaces().repos().branches()

        val future =
            branchServiceAsync.delete(
                BranchDeleteParams.builder()
                    .namespace("namespace")
                    .name("name")
                    .branch("branch")
                    .build()
            )

        val response = future.get()
    }
}
