// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.agentrepos.namespaces.repos

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import com.telnyx.sdk.models.agentrepos.namespaces.repos.branches.BranchCreateParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.branches.BranchDeleteParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class BranchServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val branchService = client.agentRepos().namespaces().repos().branches()

        val branch =
            branchService.create(
                BranchCreateParams.builder()
                    .namespace("namespace")
                    .pathName("name")
                    .bodyName("experiment")
                    .from("refs/heads/main")
                    .build()
            )

        branch.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val branchService = client.agentRepos().namespaces().repos().branches()

        branchService.delete(
            BranchDeleteParams.builder()
                .namespace("namespace")
                .name("name")
                .branch("branch")
                .build()
        )
    }
}
