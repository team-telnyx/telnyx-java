// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.phonenumbers

import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PhoneNumberUpdateParamsTest {

    @Test
    fun create() {
        PhoneNumberUpdateParams.builder()
            .phoneNumberId("1293384261075731499")
            .id("dc8e4d67-33a0-4cbb-af74-7b58f05bd494")
            .billingGroupId("dc8e4d67-33a0-4cbb-af74-7b58f05bd494")
            .connectionId("dc8e4d67-33a0-4cbb-af74-7b58f05bd494")
            .customerReference("customer-reference")
            .deletionLockEnabled(true)
            .externalPin("1234")
            .hdVoiceEnabled(true)
            .noiseSuppression(PhoneNumberUpdateParams.NoiseSuppression.INBOUND)
            .addTag("tag")
            .build()
    }

    @Test
    fun pathParams() {
        val params = PhoneNumberUpdateParams.builder().phoneNumberId("1293384261075731499").build()

        assertThat(params._pathParam(0)).isEqualTo("1293384261075731499")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            PhoneNumberUpdateParams.builder()
                .phoneNumberId("1293384261075731499")
                .id("dc8e4d67-33a0-4cbb-af74-7b58f05bd494")
                .billingGroupId("dc8e4d67-33a0-4cbb-af74-7b58f05bd494")
                .connectionId("dc8e4d67-33a0-4cbb-af74-7b58f05bd494")
                .customerReference("customer-reference")
                .deletionLockEnabled(true)
                .externalPin("1234")
                .hdVoiceEnabled(true)
                .noiseSuppression(PhoneNumberUpdateParams.NoiseSuppression.INBOUND)
                .addTag("tag")
                .build()

        val body = params._body()

        assertThat(body.id()).contains("dc8e4d67-33a0-4cbb-af74-7b58f05bd494")
        assertThat(body.billingGroupId()).contains("dc8e4d67-33a0-4cbb-af74-7b58f05bd494")
        assertThat(body.connectionId()).contains("dc8e4d67-33a0-4cbb-af74-7b58f05bd494")
        assertThat(body.customerReference()).contains("customer-reference")
        assertThat(body.deletionLockEnabled()).contains(true)
        assertThat(body.externalPin()).contains("1234")
        assertThat(body.hdVoiceEnabled()).contains(true)
        assertThat(body.noiseSuppression())
            .contains(PhoneNumberUpdateParams.NoiseSuppression.INBOUND)
        assertThat(body.tags().getOrNull()).containsExactly("tag")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = PhoneNumberUpdateParams.builder().phoneNumberId("1293384261075731499").build()

        val body = params._body()
    }
}
