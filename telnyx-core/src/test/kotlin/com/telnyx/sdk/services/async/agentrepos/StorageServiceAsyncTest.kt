// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.agentrepos

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.agentrepos.storage.StorageCreateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class StorageServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val storageServiceAsync = client.agentRepos().storage()

        val storageFuture =
            storageServiceAsync.create(
                StorageCreateParams.builder().region("us-east-1").bucket("my-agent-repos").build()
            )

        val storage = storageFuture.get()
        storage.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val storageServiceAsync = client.agentRepos().storage()

        val storagesFuture = storageServiceAsync.list()

        val storages = storagesFuture.get()
        storages.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun deleteAll() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val storageServiceAsync = client.agentRepos().storage()

        val future = storageServiceAsync.deleteAll()

        val response = future.get()
    }
}
