// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class NamespaceCreateParamsTest {

    @Test
    fun create() {
        NamespaceCreateParams.builder()
            .namespace("prod-agents")
            .region("region")
            .storage(NamespaceCreateParams.Storage.CUSTOMER)
            .build()
    }

    @Test
    fun body() {
        val params =
            NamespaceCreateParams.builder()
                .namespace("prod-agents")
                .region("region")
                .storage(NamespaceCreateParams.Storage.CUSTOMER)
                .build()

        val body = params._body()

        assertThat(body.namespace()).isEqualTo("prod-agents")
        assertThat(body.region()).contains("region")
        assertThat(body.storage()).contains(NamespaceCreateParams.Storage.CUSTOMER)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = NamespaceCreateParams.builder().namespace("prod-agents").build()

        val body = params._body()

        assertThat(body.namespace()).isEqualTo("prod-agents")
    }
}
