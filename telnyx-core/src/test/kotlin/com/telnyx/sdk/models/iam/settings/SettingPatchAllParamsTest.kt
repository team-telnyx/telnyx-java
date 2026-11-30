// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.settings

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SettingPatchAllParamsTest {

    @Test
    fun create() {
        SettingPatchAllParams.builder().enabled(true).build()
    }

    @Test
    fun body() {
        val params = SettingPatchAllParams.builder().enabled(true).build()

        val body = params._body()

        assertThat(body.enabled()).contains(true)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = SettingPatchAllParams.builder().build()

        val body = params._body()
    }
}
