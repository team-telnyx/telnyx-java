// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.repos

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RepoRetrieveBlobParamsTest {

    @Test
    fun create() {
        RepoRetrieveBlobParams.builder()
            .namespace("namespace")
            .name("name")
            .hash("ecc2efdd09bd231a9ad9bd2aada37aa7ccc3d38a")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            RepoRetrieveBlobParams.builder()
                .namespace("namespace")
                .name("name")
                .hash("ecc2efdd09bd231a9ad9bd2aada37aa7ccc3d38a")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("namespace")
        assertThat(params._pathParam(1)).isEqualTo("name")
        assertThat(params._pathParam(2)).isEqualTo("ecc2efdd09bd231a9ad9bd2aada37aa7ccc3d38a")
        // out-of-bound path param
        assertThat(params._pathParam(3)).isEqualTo("")
    }
}
