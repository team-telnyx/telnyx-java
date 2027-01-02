// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.agentrepos

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import com.telnyx.sdk.models.agentrepos.storage.StorageCreateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class StorageServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val storageService = client.agentRepos().storage()

        val storage =
            storageService.create(
                StorageCreateParams.builder().region("us-east-1").bucket("my-agent-repos").build()
            )

        storage.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val storageService = client.agentRepos().storage()

        val storages = storageService.list()

        storages.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun deleteAll() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val storageService = client.agentRepos().storage()

        storageService.deleteAll()
    }
}
