// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.sttintegrations.CommunitySttEngineModel
import com.telnyx.sdk.models.sttintegrations.CommunitySttEngineStatus
import com.telnyx.sdk.models.sttintegrations.CommunitySttEngineVisibility
import com.telnyx.sdk.models.sttintegrations.SttIntegrationCreateParams
import com.telnyx.sdk.models.sttintegrations.SttIntegrationListParams
import com.telnyx.sdk.models.sttintegrations.SttIntegrationReplaceParams
import com.telnyx.sdk.models.sttintegrations.SttIntegrationRetrieveDiscoverableParams
import com.telnyx.sdk.models.sttintegrations.SttIntegrationUpdateParams
import com.telnyx.sdk.models.sttintegrations.UpdateCommunitySttEngineRequest
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class SttIntegrationServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val sttIntegrationServiceAsync = client.sttIntegrations()

        val communitySttEngineFuture =
            sttIntegrationServiceAsync.create(
                SttIntegrationCreateParams.builder()
                    .addModel(
                        CommunitySttEngineModel.builder()
                            .name("v1")
                            .addSupportedLanguage("en")
                            .build()
                    )
                    .name("my-transcription-engine")
                    .websocketUrl("wss://stt.example.com/stream")
                    .connectTimeoutMs(0L)
                    .contactEmail("contact_email")
                    .dataRetentionPolicyUrl("data_retention_policy_url")
                    .defaultModel("v2")
                    .documentationUrl("https://stt.example.com/docs")
                    .fallbackEngine("fallback_engine")
                    .addSupportedEncoding(SttIntegrationCreateParams.SupportedEncoding.LINEAR16)
                    .addSupportedEncoding(SttIntegrationCreateParams.SupportedEncoding.LINEAR32)
                    .addSupportedSampleRate(8000L)
                    .addSupportedSampleRate(16000L)
                    .visibility(CommunitySttEngineVisibility.PRIVATE)
                    .build()
            )

        val communitySttEngine = communitySttEngineFuture.get()
        communitySttEngine.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val sttIntegrationServiceAsync = client.sttIntegrations()

        val communitySttEngineFuture = sttIntegrationServiceAsync.retrieve("id")

        val communitySttEngine = communitySttEngineFuture.get()
        communitySttEngine.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val sttIntegrationServiceAsync = client.sttIntegrations()

        val communitySttEngineFuture =
            sttIntegrationServiceAsync.update(
                SttIntegrationUpdateParams.builder()
                    .id("id")
                    .updateCommunitySttEngineRequest(
                        UpdateCommunitySttEngineRequest.builder()
                            .connectTimeoutMs(0L)
                            .contactEmail("stt-oncall@example.com")
                            .dataRetentionPolicyUrl("data_retention_policy_url")
                            .defaultModel("v2")
                            .documentationUrl("https://example.com")
                            .fallbackEngine("fallback_engine")
                            .addModel(
                                CommunitySttEngineModel.builder()
                                    .name("v1")
                                    .addSupportedLanguage("en")
                                    .build()
                            )
                            .addModel(
                                CommunitySttEngineModel.builder()
                                    .name("v2")
                                    .addSupportedLanguage("en")
                                    .addSupportedLanguage("es")
                                    .build()
                            )
                            .name("name")
                            .supportedEncodings(listOf())
                            .supportedSampleRates(listOf())
                            .visibility(CommunitySttEngineVisibility.PRIVATE)
                            .websocketUrl("wss://stt.example.com/stream")
                            .build()
                    )
                    .build()
            )

        val communitySttEngine = communitySttEngineFuture.get()
        communitySttEngine.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val sttIntegrationServiceAsync = client.sttIntegrations()

        val sttIntegrationsFuture =
            sttIntegrationServiceAsync.list(
                SttIntegrationListParams.builder()
                    .page(SttIntegrationListParams.Page.builder().number(1L).size(20L).build())
                    .status(CommunitySttEngineStatus.DRAFT)
                    .visibility(CommunitySttEngineVisibility.PRIVATE)
                    .build()
            )

        val sttIntegrations = sttIntegrationsFuture.get()
        sttIntegrations.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val sttIntegrationServiceAsync = client.sttIntegrations()

        val future = sttIntegrationServiceAsync.delete("id")

        val response = future.get()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun disable() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val sttIntegrationServiceAsync = client.sttIntegrations()

        val communitySttEngineFuture = sttIntegrationServiceAsync.disable("id")

        val communitySttEngine = communitySttEngineFuture.get()
        communitySttEngine.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun enable() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val sttIntegrationServiceAsync = client.sttIntegrations()

        val communitySttEngineFuture = sttIntegrationServiceAsync.enable("id")

        val communitySttEngine = communitySttEngineFuture.get()
        communitySttEngine.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun replace() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val sttIntegrationServiceAsync = client.sttIntegrations()

        val communitySttEngineFuture =
            sttIntegrationServiceAsync.replace(
                SttIntegrationReplaceParams.builder()
                    .id("id")
                    .updateCommunitySttEngineRequest(
                        UpdateCommunitySttEngineRequest.builder()
                            .connectTimeoutMs(0L)
                            .contactEmail("stt-oncall@example.com")
                            .dataRetentionPolicyUrl("data_retention_policy_url")
                            .defaultModel("v2")
                            .documentationUrl("https://example.com")
                            .fallbackEngine("fallback_engine")
                            .addModel(
                                CommunitySttEngineModel.builder()
                                    .name("v1")
                                    .addSupportedLanguage("en")
                                    .build()
                            )
                            .addModel(
                                CommunitySttEngineModel.builder()
                                    .name("v2")
                                    .addSupportedLanguage("en")
                                    .addSupportedLanguage("es")
                                    .build()
                            )
                            .name("name")
                            .supportedEncodings(listOf())
                            .supportedSampleRates(listOf())
                            .visibility(CommunitySttEngineVisibility.PRIVATE)
                            .websocketUrl("wss://stt.example.com/stream")
                            .build()
                    )
                    .build()
            )

        val communitySttEngine = communitySttEngineFuture.get()
        communitySttEngine.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveDiscoverable() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val sttIntegrationServiceAsync = client.sttIntegrations()

        val responseFuture =
            sttIntegrationServiceAsync.retrieveDiscoverable(
                SttIntegrationRetrieveDiscoverableParams.builder()
                    .page(
                        SttIntegrationRetrieveDiscoverableParams.Page.builder()
                            .number(1L)
                            .size(20L)
                            .build()
                    )
                    .status(CommunitySttEngineStatus.DRAFT)
                    .visibility(CommunitySttEngineVisibility.PRIVATE)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
