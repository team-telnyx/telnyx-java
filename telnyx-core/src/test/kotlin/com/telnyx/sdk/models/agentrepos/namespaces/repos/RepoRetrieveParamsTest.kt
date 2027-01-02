// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.repos

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RepoRetrieveParamsTest {

    @Test
    fun create() {
        RepoRetrieveParams.builder().namespace("namespace").name("name").build()
    }

    @Test
    fun pathParams() {
        val params = RepoRetrieveParams.builder().namespace("namespace").name("name").build()

        assertThat(params._pathParam(0)).isEqualTo("namespace")
        assertThat(params._pathParam(1)).isEqualTo("name")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }
}
