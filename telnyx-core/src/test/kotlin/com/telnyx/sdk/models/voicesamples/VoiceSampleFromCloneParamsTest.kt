// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.voicesamples

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class VoiceSampleFromCloneParamsTest {

    @Test
    fun create() {
        VoiceSampleFromCloneParams.builder()
            .voiceCloneId("660f9511-f3ac-52e5-b827-557766551111")
            .language("en")
            .name("Support agent sample")
            .refText("ref_text")
            .build()
    }

    @Test
    fun body() {
        val params =
            VoiceSampleFromCloneParams.builder()
                .voiceCloneId("660f9511-f3ac-52e5-b827-557766551111")
                .language("en")
                .name("Support agent sample")
                .refText("ref_text")
                .build()

        val body = params._body()

        assertThat(body.voiceCloneId()).isEqualTo("660f9511-f3ac-52e5-b827-557766551111")
        assertThat(body.language()).contains("en")
        assertThat(body.name()).contains("Support agent sample")
        assertThat(body.refText()).contains("ref_text")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            VoiceSampleFromCloneParams.builder()
                .voiceCloneId("660f9511-f3ac-52e5-b827-557766551111")
                .build()

        val body = params._body()

        assertThat(body.voiceCloneId()).isEqualTo("660f9511-f3ac-52e5-b827-557766551111")
    }
}
