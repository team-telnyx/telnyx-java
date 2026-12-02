// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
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

internal class SttIntegrationServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val sttIntegrationService = client.sttIntegrations()

        val communitySttEngine =
            sttIntegrationService.create(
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

        communitySttEngine.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val sttIntegrationService = client.sttIntegrations()

        val communitySttEngine = sttIntegrationService.retrieve("id")

        communitySttEngine.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val sttIntegrationService = client.sttIntegrations()

        val communitySttEngine =
            sttIntegrationService.update(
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

        communitySttEngine.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val sttIntegrationService = client.sttIntegrations()

        val sttIntegrations =
            sttIntegrationService.list(
                SttIntegrationListParams.builder()
                    .page(SttIntegrationListParams.Page.builder().number(1L).size(20L).build())
                    .status(CommunitySttEngineStatus.DRAFT)
                    .visibility(CommunitySttEngineVisibility.PRIVATE)
                    .build()
            )

        sttIntegrations.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val sttIntegrationService = client.sttIntegrations()

        sttIntegrationService.delete("id")
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun disable() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val sttIntegrationService = client.sttIntegrations()

        val communitySttEngine = sttIntegrationService.disable("id")

        communitySttEngine.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun enable() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val sttIntegrationService = client.sttIntegrations()

        val communitySttEngine = sttIntegrationService.enable("id")

        communitySttEngine.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun replace() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val sttIntegrationService = client.sttIntegrations()

        val communitySttEngine =
            sttIntegrationService.replace(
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

        communitySttEngine.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveDiscoverable() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val sttIntegrationService = client.sttIntegrations()

        val response =
            sttIntegrationService.retrieveDiscoverable(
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

        response.validate()
    }
}
