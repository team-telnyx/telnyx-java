// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.storage

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class StorageCreateParamsTest {

    @Test
    fun create() {
        StorageCreateParams.builder().region("us-east-1").bucket("my-agent-repos").build()
    }

    @Test
    fun body() {
        val params =
            StorageCreateParams.builder().region("us-east-1").bucket("my-agent-repos").build()

        val body = params._body()

        assertThat(body.region()).isEqualTo("us-east-1")
        assertThat(body.bucket()).contains("my-agent-repos")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = StorageCreateParams.builder().region("us-east-1").build()

        val body = params._body()

        assertThat(body.region()).isEqualTo("us-east-1")
    }
}
