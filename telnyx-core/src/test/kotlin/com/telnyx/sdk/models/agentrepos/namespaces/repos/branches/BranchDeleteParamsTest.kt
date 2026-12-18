// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.repos.branches

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BranchDeleteParamsTest {

    @Test
    fun create() {
        BranchDeleteParams.builder().namespace("namespace").name("name").branch("branch").build()
    }

    @Test
    fun pathParams() {
        val params =
            BranchDeleteParams.builder()
                .namespace("namespace")
                .name("name")
                .branch("branch")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("namespace")
        assertThat(params._pathParam(1)).isEqualTo("name")
        assertThat(params._pathParam(2)).isEqualTo("branch")
        // out-of-bound path param
        assertThat(params._pathParam(3)).isEqualTo("")
    }
}
