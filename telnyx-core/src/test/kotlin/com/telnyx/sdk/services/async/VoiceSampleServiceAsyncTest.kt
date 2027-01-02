// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async

import com.github.tomakehurst.wiremock.client.WireMock.anyUrl
import com.github.tomakehurst.wiremock.client.WireMock.get
import com.github.tomakehurst.wiremock.client.WireMock.ok
import com.github.tomakehurst.wiremock.client.WireMock.stubFor
import com.github.tomakehurst.wiremock.junit5.WireMockRuntimeInfo
import com.github.tomakehurst.wiremock.junit5.WireMockTest
import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.voicesamples.VoiceSampleCreateParams
import com.telnyx.sdk.models.voicesamples.VoiceSampleFromCloneParams
import com.telnyx.sdk.models.voicesamples.VoiceSampleRetrieveAudioParams
import com.telnyx.sdk.models.voicesamples.VoiceSampleRetrieveReferenceParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.parallel.ResourceLock

@WireMockTest
@ResourceLock("https://github.com/wiremock/wiremock/issues/169")
internal class VoiceSampleServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val voiceSampleServiceAsync = client.voiceSamples()

        val voiceSampleResponseFuture =
            voiceSampleServiceAsync.create(
                VoiceSampleCreateParams.builder()
                    .audioFile("Example data".byteInputStream())
                    .language("en")
                    .name("Narrator sample")
                    .refText("ref_text")
                    .build()
            )

        val voiceSampleResponse = voiceSampleResponseFuture.get()
        voiceSampleResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val voiceSampleServiceAsync = client.voiceSamples()

        val voiceSampleResponseFuture =
            voiceSampleServiceAsync.retrieve("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        val voiceSampleResponse = voiceSampleResponseFuture.get()
        voiceSampleResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val voiceSampleServiceAsync = client.voiceSamples()

        val pageFuture = voiceSampleServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val voiceSampleServiceAsync = client.voiceSamples()

        val future = voiceSampleServiceAsync.delete("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        val response = future.get()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun fromClone() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val voiceSampleServiceAsync = client.voiceSamples()

        val voiceSampleResponseFuture =
            voiceSampleServiceAsync.fromClone(
                VoiceSampleFromCloneParams.builder()
                    .voiceCloneId("660f9511-f3ac-52e5-b827-557766551111")
                    .language("en")
                    .name("Support agent sample")
                    .refText("ref_text")
                    .build()
            )

        val voiceSampleResponse = voiceSampleResponseFuture.get()
        voiceSampleResponse.validate()
    }

    @Test
    fun retrieveAudio(wmRuntimeInfo: WireMockRuntimeInfo) {
        val client =
            TelnyxOkHttpClientAsync.builder()
                .baseUrl(wmRuntimeInfo.httpBaseUrl)
                .apiKey("My API Key")
                .build()
        val voiceSampleServiceAsync = client.voiceSamples()
        stubFor(get(anyUrl()).willReturn(ok().withBody("abc")))

        val responseFuture =
            voiceSampleServiceAsync.retrieveAudio(
                VoiceSampleRetrieveAudioParams.builder()
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .language("language")
                    .modelId(VoiceSampleRetrieveAudioParams.ModelId.QWEN3_TTS)
                    .provider(VoiceSampleRetrieveAudioParams.Provider.TELNYX)
                    .build()
            )

        val response = responseFuture.get()
        assertThat(response.body()).hasContent("abc")
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveReference() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val voiceSampleServiceAsync = client.voiceSamples()

        val responseFuture =
            voiceSampleServiceAsync.retrieveReference(
                VoiceSampleRetrieveReferenceParams.builder()
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .language("language")
                    .modelId(VoiceSampleRetrieveReferenceParams.ModelId.QWEN3_TTS)
                    .provider(VoiceSampleRetrieveReferenceParams.Provider.TELNYX)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
