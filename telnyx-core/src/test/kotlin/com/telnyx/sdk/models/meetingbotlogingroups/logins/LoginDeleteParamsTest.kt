// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.meetingbotlogingroups.logins

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class LoginDeleteParamsTest {

    @Test
    fun create() {
        LoginDeleteParams.builder().id("id").loginId("login_id").build()
    }

    @Test
    fun pathParams() {
        val params = LoginDeleteParams.builder().id("id").loginId("login_id").build()

        assertThat(params._pathParam(0)).isEqualTo("id")
        assertThat(params._pathParam(1)).isEqualTo("login_id")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }
}
