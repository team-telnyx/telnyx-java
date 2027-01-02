// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async

import com.github.tomakehurst.wiremock.client.WireMock.anyUrl
import com.github.tomakehurst.wiremock.client.WireMock.get
import com.github.tomakehurst.wiremock.client.WireMock.ok
import com.github.tomakehurst.wiremock.client.WireMock.stubFor
import com.github.tomakehurst.wiremock.junit5.WireMockRuntimeInfo
import com.github.tomakehurst.wiremock.junit5.WireMockTest
import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.voiceclones.VoiceCloneCreateFromUploadParams
import com.telnyx.sdk.models.voiceclones.VoiceCloneCreateParams
import com.telnyx.sdk.models.voiceclones.VoiceCloneFromSampleParams
import com.telnyx.sdk.models.voiceclones.VoiceCloneUpdateParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.parallel.ResourceLock

@WireMockTest
@ResourceLock("https://github.com/wiremock/wiremock/issues/169")
internal class VoiceCloneServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val voiceCloneServiceAsync = client.voiceClones()

        val voiceCloneResponseFuture =
            voiceCloneServiceAsync.create(
                VoiceCloneCreateParams.VoiceCloneRequest.TelnyxDesignClone.builder()
                    .gender(VoiceCloneCreateParams.VoiceCloneRequest.TelnyxDesignClone.Gender.MALE)
                    .language("en")
                    .name("clone-narrator")
                    .voiceDesignId("550e8400-e29b-41d4-a716-446655440000")
                    .provider(
                        VoiceCloneCreateParams.VoiceCloneRequest.TelnyxDesignClone.Provider.TELNYX
                    )
                    .build()
            )

        val voiceCloneResponse = voiceCloneResponseFuture.get()
        voiceCloneResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val voiceCloneServiceAsync = client.voiceClones()

        val voiceCloneResponseFuture =
            voiceCloneServiceAsync.update(
                VoiceCloneUpdateParams.builder()
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .name("updated-clone")
                    .gender(VoiceCloneUpdateParams.Gender.MALE)
                    .language("language")
                    .build()
            )

        val voiceCloneResponse = voiceCloneResponseFuture.get()
        voiceCloneResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val voiceCloneServiceAsync = client.voiceClones()

        val pageFuture = voiceCloneServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val voiceCloneServiceAsync = client.voiceClones()

        val future = voiceCloneServiceAsync.delete("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        val response = future.get()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun createFromUpload() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val voiceCloneServiceAsync = client.voiceClones()

        val voiceCloneResponseFuture =
            voiceCloneServiceAsync.createFromUpload(
                VoiceCloneCreateFromUploadParams.VoiceCloneUploadRequest.TelnyxQwen3TtsClone
                    .builder()
                    .audioFile("Example data".byteInputStream())
                    .gender(
                        VoiceCloneCreateFromUploadParams.VoiceCloneUploadRequest.TelnyxQwen3TtsClone
                            .Gender
                            .MALE
                    )
                    .language("en")
                    .name("My cloned voice")
                    .provider(
                        VoiceCloneCreateFromUploadParams.VoiceCloneUploadRequest.TelnyxQwen3TtsClone
                            .Provider
                            .TELNYX
                    )
                    .label("label")
                    .modelId(
                        VoiceCloneCreateFromUploadParams.VoiceCloneUploadRequest.TelnyxQwen3TtsClone
                            .ModelId
                            .QWEN3_TTS
                    )
                    .refText("ref_text")
                    .build()
            )

        val voiceCloneResponse = voiceCloneResponseFuture.get()
        voiceCloneResponse.validate()
    }

    @Test
    fun downloadSample(wmRuntimeInfo: WireMockRuntimeInfo) {
        val client =
            TelnyxOkHttpClientAsync.builder()
                .baseUrl(wmRuntimeInfo.httpBaseUrl)
                .apiKey("My API Key")
                .build()
        val voiceCloneServiceAsync = client.voiceClones()
        stubFor(get(anyUrl()).willReturn(ok().withBody("abc")))

        val responseFuture =
            voiceCloneServiceAsync.downloadSample("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        val response = responseFuture.get()
        assertThat(response.body()).hasContent("abc")
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun fromSample() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val voiceCloneServiceAsync = client.voiceClones()

        val voiceCloneResponseFuture =
            voiceCloneServiceAsync.fromSample(
                VoiceCloneFromSampleParams.builder()
                    .name("Narrator (Qwen3TTS)")
                    .voiceSampleId("7a1c2e4b-5d6f-4a8b-9c0d-1e2f3a4b5c6d")
                    .gender(VoiceCloneFromSampleParams.Gender.FEMALE)
                    .label("label")
                    .language("language")
                    .modelId(VoiceCloneFromSampleParams.ModelId.QWEN3_TTS)
                    .provider(VoiceCloneFromSampleParams.Provider.TELNYX)
                    .refText("ref_text")
                    .build()
            )

        val voiceCloneResponse = voiceCloneResponseFuture.get()
        voiceCloneResponse.validate()
    }
}
