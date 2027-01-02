// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.agentrepos

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import com.telnyx.sdk.models.agentrepos.namespaces.NamespaceCreateParams
import com.telnyx.sdk.models.agentrepos.namespaces.NamespaceListParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class NamespaceServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val namespaceService = client.agentRepos().namespaces()

        val namespace =
            namespaceService.create(
                NamespaceCreateParams.builder()
                    .namespace("prod-agents")
                    .region("region")
                    .storage(NamespaceCreateParams.Storage.CUSTOMER)
                    .build()
            )

        namespace.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val namespaceService = client.agentRepos().namespaces()

        val namespace = namespaceService.retrieve("namespace")

        namespace.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val namespaceService = client.agentRepos().namespaces()

        val namespaces =
            namespaceService.list(NamespaceListParams.builder().cursor("cursor").limit(1L).build())

        namespaces.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val namespaceService = client.agentRepos().namespaces()

        namespaceService.delete("namespace")
    }
}
