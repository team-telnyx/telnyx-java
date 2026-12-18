// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.agentrepos

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.agentrepos.namespaces.NamespaceCreateParams
import com.telnyx.sdk.models.agentrepos.namespaces.NamespaceListParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class NamespaceServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val namespaceServiceAsync = client.agentRepos().namespaces()

        val namespaceFuture =
            namespaceServiceAsync.create(
                NamespaceCreateParams.builder()
                    .namespace("prod-agents")
                    .region("region")
                    .storage(NamespaceCreateParams.Storage.CUSTOMER)
                    .build()
            )

        val namespace = namespaceFuture.get()
        namespace.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val namespaceServiceAsync = client.agentRepos().namespaces()

        val namespaceFuture = namespaceServiceAsync.retrieve("namespace")

        val namespace = namespaceFuture.get()
        namespace.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val namespaceServiceAsync = client.agentRepos().namespaces()

        val namespacesFuture =
            namespaceServiceAsync.list(
                NamespaceListParams.builder().cursor("cursor").limit(1L).build()
            )

        val namespaces = namespacesFuture.get()
        namespaces.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val namespaceServiceAsync = client.agentRepos().namespaces()

        val future = namespaceServiceAsync.delete("namespace")

        val response = future.get()
    }
}
