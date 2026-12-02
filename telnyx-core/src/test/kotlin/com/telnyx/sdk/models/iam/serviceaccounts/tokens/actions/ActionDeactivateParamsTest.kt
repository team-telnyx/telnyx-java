// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.serviceaccounts.tokens.actions

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ActionDeactivateParamsTest {

    @Test
    fun create() {
        ActionDeactivateParams.builder()
            .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
            .tokenId("SAT01A1D0299A618C233DCFFB31B8490913")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            ActionDeactivateParams.builder()
                .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                .tokenId("SAT01A1D0299A618C233DCFFB31B8490913")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
        assertThat(params._pathParam(1)).isEqualTo("SAT01A1D0299A618C233DCFFB31B8490913")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }
}
