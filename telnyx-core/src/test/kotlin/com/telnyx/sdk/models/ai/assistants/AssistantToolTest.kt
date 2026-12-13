// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.assistants

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import com.telnyx.sdk.models.ai.assistants.scheduledevents.SipRegion
import com.telnyx.sdk.models.ai.chat.BucketIds
import com.telnyx.sdk.models.ai.openai.chat.FunctionDefinition
import com.telnyx.sdk.models.ai.tools.PayToolParams
import com.telnyx.sdk.models.ai.tools.UpdateDynamicVariablesToolParams
import com.telnyx.sdk.models.ai.tools.VisionToolParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class AssistantToolTest {

    @Test
    fun ofFunction() {
        val function =
            AssistantTool.Function.builder()
                .function(
                    FunctionDefinition.builder()
                        .name("name")
                        .description("description")
                        .parameters(
                            FunctionDefinition.Parameters.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .build()
                )
                .shared(true)
                .build()

        val assistantTool = AssistantTool.ofFunction(function)

        assertThat(assistantTool.function()).contains(function)
        assertThat(assistantTool.webhook()).isEmpty
        assertThat(assistantTool.clientSide()).isEmpty
        assertThat(assistantTool.retrieval()).isEmpty
        assertThat(assistantTool.handoff()).isEmpty
        assertThat(assistantTool.hangup()).isEmpty
        assertThat(assistantTool.transfer()).isEmpty
        assertThat(assistantTool.invite()).isEmpty
        assertThat(assistantTool.refer()).isEmpty
        assertThat(assistantTool.sendDtmf()).isEmpty
        assertThat(assistantTool.sendMessage()).isEmpty
        assertThat(assistantTool.skipTurn()).isEmpty
        assertThat(assistantTool.vision()).isEmpty
        assertThat(assistantTool.pay()).isEmpty
        assertThat(assistantTool.updateDynamicVariables()).isEmpty
    }

    @Test
    fun ofFunctionRoundtrip() {
        val jsonMapper = jsonMapper()
        val assistantTool =
            AssistantTool.ofFunction(
                AssistantTool.Function.builder()
                    .function(
                        FunctionDefinition.builder()
                            .name("name")
                            .description("description")
                            .parameters(
                                FunctionDefinition.Parameters.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .build()
                    )
                    .shared(true)
                    .build()
            )

        val roundtrippedAssistantTool =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(assistantTool),
                jacksonTypeRef<AssistantTool>(),
            )

        assertThat(jsonMapper.writeValueAsString(roundtrippedAssistantTool))
            .isEqualTo(jsonMapper.writeValueAsString(assistantTool))
    }

    @Test
    fun ofWebhook() {
        val webhook =
            InferenceEmbeddingWebhookToolParams.builder()
                .type(InferenceEmbeddingWebhookToolParams.Type.WEBHOOK)
                .webhook(
                    InferenceEmbeddingWebhookToolParams.Webhook.builder()
                        .description("description")
                        .name("name")
                        .url("https://example.com/api/v1/function")
                        .async(true)
                        .asyncTimeoutMs(1L)
                        .bodyParameters(
                            InferenceEmbeddingWebhookToolParams.Webhook.BodyParameters.builder()
                                .properties(
                                    InferenceEmbeddingWebhookToolParams.Webhook.BodyParameters
                                        .Properties
                                        .builder()
                                        .putAdditionalProperty("age", JsonValue.from("bar"))
                                        .putAdditionalProperty("location", JsonValue.from("bar"))
                                        .build()
                                )
                                .addRequired("age")
                                .addRequired("location")
                                .type(
                                    InferenceEmbeddingWebhookToolParams.Webhook.BodyParameters.Type
                                        .OBJECT
                                )
                                .build()
                        )
                        .addHeader(
                            InferenceEmbeddingWebhookToolParams.Webhook.Header.builder()
                                .name("name")
                                .value("value")
                                .build()
                        )
                        .addMessage(
                            InferenceEmbeddingWebhookToolParams.Webhook.Message
                                .WebhookToolRequestStartMessage
                                .builder()
                                .content("Let me look that up for you.")
                                .timingMs(100L)
                                .build()
                        )
                        .addMessage(
                            InferenceEmbeddingWebhookToolParams.Webhook.Message
                                .WebhookToolRequestResponseDelayedMessage
                                .builder()
                                .content("Still working on that.")
                                .timingMs(5000L)
                                .build()
                        )
                        .method(InferenceEmbeddingWebhookToolParams.Webhook.Method.GET)
                        .pathParameters(
                            InferenceEmbeddingWebhookToolParams.Webhook.PathParameters.builder()
                                .properties(
                                    InferenceEmbeddingWebhookToolParams.Webhook.PathParameters
                                        .Properties
                                        .builder()
                                        .putAdditionalProperty("id", JsonValue.from("bar"))
                                        .build()
                                )
                                .addRequired("id")
                                .type(
                                    InferenceEmbeddingWebhookToolParams.Webhook.PathParameters.Type
                                        .OBJECT
                                )
                                .build()
                        )
                        .presetBodyFields(
                            InferenceEmbeddingWebhookToolParams.Webhook.PresetBodyFields.builder()
                                .putAdditionalProperty("account_id", JsonValue.from("bar"))
                                .putAdditionalProperty("source", JsonValue.from("bar"))
                                .build()
                        )
                        .presetQueryParams(
                            InferenceEmbeddingWebhookToolParams.Webhook.PresetQueryParams.builder()
                                .putAdditionalProperty("caller", JsonValue.from("bar"))
                                .putAdditionalProperty("channel", JsonValue.from("bar"))
                                .build()
                        )
                        .queryParameters(
                            InferenceEmbeddingWebhookToolParams.Webhook.QueryParameters.builder()
                                .properties(
                                    InferenceEmbeddingWebhookToolParams.Webhook.QueryParameters
                                        .Properties
                                        .builder()
                                        .putAdditionalProperty("page", JsonValue.from("bar"))
                                        .build()
                                )
                                .addRequired("page")
                                .type(
                                    InferenceEmbeddingWebhookToolParams.Webhook.QueryParameters.Type
                                        .OBJECT
                                )
                                .build()
                        )
                        .addStoreFieldsAsVariable(
                            InferenceEmbeddingWebhookToolParams.Webhook.StoreFieldsAsVariable
                                .builder()
                                .name("x")
                                .valuePath("x")
                                .build()
                        )
                        .build()
                )
                .shared(true)
                .timeoutMs(60000L)
                .build()

        val assistantTool = AssistantTool.ofWebhook(webhook)

        assertThat(assistantTool.function()).isEmpty
        assertThat(assistantTool.webhook()).contains(webhook)
        assertThat(assistantTool.clientSide()).isEmpty
        assertThat(assistantTool.retrieval()).isEmpty
        assertThat(assistantTool.handoff()).isEmpty
        assertThat(assistantTool.hangup()).isEmpty
        assertThat(assistantTool.transfer()).isEmpty
        assertThat(assistantTool.invite()).isEmpty
        assertThat(assistantTool.refer()).isEmpty
        assertThat(assistantTool.sendDtmf()).isEmpty
        assertThat(assistantTool.sendMessage()).isEmpty
        assertThat(assistantTool.skipTurn()).isEmpty
        assertThat(assistantTool.vision()).isEmpty
        assertThat(assistantTool.pay()).isEmpty
        assertThat(assistantTool.updateDynamicVariables()).isEmpty
    }

    @Test
    fun ofWebhookRoundtrip() {
        val jsonMapper = jsonMapper()
        val assistantTool =
            AssistantTool.ofWebhook(
                InferenceEmbeddingWebhookToolParams.builder()
                    .type(InferenceEmbeddingWebhookToolParams.Type.WEBHOOK)
                    .webhook(
                        InferenceEmbeddingWebhookToolParams.Webhook.builder()
                            .description("description")
                            .name("name")
                            .url("https://example.com/api/v1/function")
                            .async(true)
                            .asyncTimeoutMs(1L)
                            .bodyParameters(
                                InferenceEmbeddingWebhookToolParams.Webhook.BodyParameters.builder()
                                    .properties(
                                        InferenceEmbeddingWebhookToolParams.Webhook.BodyParameters
                                            .Properties
                                            .builder()
                                            .putAdditionalProperty("age", JsonValue.from("bar"))
                                            .putAdditionalProperty(
                                                "location",
                                                JsonValue.from("bar"),
                                            )
                                            .build()
                                    )
                                    .addRequired("age")
                                    .addRequired("location")
                                    .type(
                                        InferenceEmbeddingWebhookToolParams.Webhook.BodyParameters
                                            .Type
                                            .OBJECT
                                    )
                                    .build()
                            )
                            .addHeader(
                                InferenceEmbeddingWebhookToolParams.Webhook.Header.builder()
                                    .name("name")
                                    .value("value")
                                    .build()
                            )
                            .addMessage(
                                InferenceEmbeddingWebhookToolParams.Webhook.Message
                                    .WebhookToolRequestStartMessage
                                    .builder()
                                    .content("Let me look that up for you.")
                                    .timingMs(100L)
                                    .build()
                            )
                            .addMessage(
                                InferenceEmbeddingWebhookToolParams.Webhook.Message
                                    .WebhookToolRequestResponseDelayedMessage
                                    .builder()
                                    .content("Still working on that.")
                                    .timingMs(5000L)
                                    .build()
                            )
                            .method(InferenceEmbeddingWebhookToolParams.Webhook.Method.GET)
                            .pathParameters(
                                InferenceEmbeddingWebhookToolParams.Webhook.PathParameters.builder()
                                    .properties(
                                        InferenceEmbeddingWebhookToolParams.Webhook.PathParameters
                                            .Properties
                                            .builder()
                                            .putAdditionalProperty("id", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .addRequired("id")
                                    .type(
                                        InferenceEmbeddingWebhookToolParams.Webhook.PathParameters
                                            .Type
                                            .OBJECT
                                    )
                                    .build()
                            )
                            .presetBodyFields(
                                InferenceEmbeddingWebhookToolParams.Webhook.PresetBodyFields
                                    .builder()
                                    .putAdditionalProperty("account_id", JsonValue.from("bar"))
                                    .putAdditionalProperty("source", JsonValue.from("bar"))
                                    .build()
                            )
                            .presetQueryParams(
                                InferenceEmbeddingWebhookToolParams.Webhook.PresetQueryParams
                                    .builder()
                                    .putAdditionalProperty("caller", JsonValue.from("bar"))
                                    .putAdditionalProperty("channel", JsonValue.from("bar"))
                                    .build()
                            )
                            .queryParameters(
                                InferenceEmbeddingWebhookToolParams.Webhook.QueryParameters
                                    .builder()
                                    .properties(
                                        InferenceEmbeddingWebhookToolParams.Webhook.QueryParameters
                                            .Properties
                                            .builder()
                                            .putAdditionalProperty("page", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .addRequired("page")
                                    .type(
                                        InferenceEmbeddingWebhookToolParams.Webhook.QueryParameters
                                            .Type
                                            .OBJECT
                                    )
                                    .build()
                            )
                            .addStoreFieldsAsVariable(
                                InferenceEmbeddingWebhookToolParams.Webhook.StoreFieldsAsVariable
                                    .builder()
                                    .name("x")
                                    .valuePath("x")
                                    .build()
                            )
                            .build()
                    )
                    .shared(true)
                    .timeoutMs(60000L)
                    .build()
            )

        val roundtrippedAssistantTool =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(assistantTool),
                jacksonTypeRef<AssistantTool>(),
            )

        assertThat(jsonMapper.writeValueAsString(roundtrippedAssistantTool))
            .isEqualTo(jsonMapper.writeValueAsString(assistantTool))
    }

    @Test
    fun ofClientSide() {
        val clientSide =
            AssistantTool.ClientSideTool.builder()
                .clientSideTool(
                    AssistantTool.ClientSideTool.InnerClientSideTool.builder()
                        .description("description")
                        .name("name")
                        .parameters(
                            AssistantTool.ClientSideTool.InnerClientSideTool.Parameters.builder()
                                .properties(
                                    AssistantTool.ClientSideTool.InnerClientSideTool.Parameters
                                        .Properties
                                        .builder()
                                        .putAdditionalProperty("age", JsonValue.from("bar"))
                                        .putAdditionalProperty("location", JsonValue.from("bar"))
                                        .build()
                                )
                                .addRequired("age")
                                .addRequired("location")
                                .type(
                                    AssistantTool.ClientSideTool.InnerClientSideTool.Parameters.Type
                                        .OBJECT
                                )
                                .build()
                        )
                        .build()
                )
                .shared(true)
                .build()

        val assistantTool = AssistantTool.ofClientSide(clientSide)

        assertThat(assistantTool.function()).isEmpty
        assertThat(assistantTool.webhook()).isEmpty
        assertThat(assistantTool.clientSide()).contains(clientSide)
        assertThat(assistantTool.retrieval()).isEmpty
        assertThat(assistantTool.handoff()).isEmpty
        assertThat(assistantTool.hangup()).isEmpty
        assertThat(assistantTool.transfer()).isEmpty
        assertThat(assistantTool.invite()).isEmpty
        assertThat(assistantTool.refer()).isEmpty
        assertThat(assistantTool.sendDtmf()).isEmpty
        assertThat(assistantTool.sendMessage()).isEmpty
        assertThat(assistantTool.skipTurn()).isEmpty
        assertThat(assistantTool.vision()).isEmpty
        assertThat(assistantTool.pay()).isEmpty
        assertThat(assistantTool.updateDynamicVariables()).isEmpty
    }

    @Test
    fun ofClientSideRoundtrip() {
        val jsonMapper = jsonMapper()
        val assistantTool =
            AssistantTool.ofClientSide(
                AssistantTool.ClientSideTool.builder()
                    .clientSideTool(
                        AssistantTool.ClientSideTool.InnerClientSideTool.builder()
                            .description("description")
                            .name("name")
                            .parameters(
                                AssistantTool.ClientSideTool.InnerClientSideTool.Parameters
                                    .builder()
                                    .properties(
                                        AssistantTool.ClientSideTool.InnerClientSideTool.Parameters
                                            .Properties
                                            .builder()
                                            .putAdditionalProperty("age", JsonValue.from("bar"))
                                            .putAdditionalProperty(
                                                "location",
                                                JsonValue.from("bar"),
                                            )
                                            .build()
                                    )
                                    .addRequired("age")
                                    .addRequired("location")
                                    .type(
                                        AssistantTool.ClientSideTool.InnerClientSideTool.Parameters
                                            .Type
                                            .OBJECT
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .shared(true)
                    .build()
            )

        val roundtrippedAssistantTool =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(assistantTool),
                jacksonTypeRef<AssistantTool>(),
            )

        assertThat(jsonMapper.writeValueAsString(roundtrippedAssistantTool))
            .isEqualTo(jsonMapper.writeValueAsString(assistantTool))
    }

    @Test
    fun ofRetrieval() {
        val retrieval =
            RetrievalTool.builder()
                .retrieval(BucketIds.builder().addBucketId("string").maxNumResults(0L).build())
                .type(RetrievalTool.Type.RETRIEVAL)
                .shared(true)
                .build()

        val assistantTool = AssistantTool.ofRetrieval(retrieval)

        assertThat(assistantTool.function()).isEmpty
        assertThat(assistantTool.webhook()).isEmpty
        assertThat(assistantTool.clientSide()).isEmpty
        assertThat(assistantTool.retrieval()).contains(retrieval)
        assertThat(assistantTool.handoff()).isEmpty
        assertThat(assistantTool.hangup()).isEmpty
        assertThat(assistantTool.transfer()).isEmpty
        assertThat(assistantTool.invite()).isEmpty
        assertThat(assistantTool.refer()).isEmpty
        assertThat(assistantTool.sendDtmf()).isEmpty
        assertThat(assistantTool.sendMessage()).isEmpty
        assertThat(assistantTool.skipTurn()).isEmpty
        assertThat(assistantTool.vision()).isEmpty
        assertThat(assistantTool.pay()).isEmpty
        assertThat(assistantTool.updateDynamicVariables()).isEmpty
    }

    @Test
    fun ofRetrievalRoundtrip() {
        val jsonMapper = jsonMapper()
        val assistantTool =
            AssistantTool.ofRetrieval(
                RetrievalTool.builder()
                    .retrieval(BucketIds.builder().addBucketId("string").maxNumResults(0L).build())
                    .type(RetrievalTool.Type.RETRIEVAL)
                    .shared(true)
                    .build()
            )

        val roundtrippedAssistantTool =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(assistantTool),
                jacksonTypeRef<AssistantTool>(),
            )

        assertThat(jsonMapper.writeValueAsString(roundtrippedAssistantTool))
            .isEqualTo(jsonMapper.writeValueAsString(assistantTool))
    }

    @Test
    fun ofHandoff() {
        val handoff =
            AssistantTool.HandoffTool.builder()
                .handoff(
                    AssistantTool.HandoffTool.Handoff.builder()
                        .addAiAssistant(
                            AssistantTool.HandoffTool.Handoff.AiAssistant.builder()
                                .id("assistant-1234567890abcdef")
                                .name("Scheduling Specialist")
                                .build()
                        )
                        .voiceMode(AssistantTool.HandoffTool.Handoff.VoiceMode.UNIFIED)
                        .build()
                )
                .shared(true)
                .build()

        val assistantTool = AssistantTool.ofHandoff(handoff)

        assertThat(assistantTool.function()).isEmpty
        assertThat(assistantTool.webhook()).isEmpty
        assertThat(assistantTool.clientSide()).isEmpty
        assertThat(assistantTool.retrieval()).isEmpty
        assertThat(assistantTool.handoff()).contains(handoff)
        assertThat(assistantTool.hangup()).isEmpty
        assertThat(assistantTool.transfer()).isEmpty
        assertThat(assistantTool.invite()).isEmpty
        assertThat(assistantTool.refer()).isEmpty
        assertThat(assistantTool.sendDtmf()).isEmpty
        assertThat(assistantTool.sendMessage()).isEmpty
        assertThat(assistantTool.skipTurn()).isEmpty
        assertThat(assistantTool.vision()).isEmpty
        assertThat(assistantTool.pay()).isEmpty
        assertThat(assistantTool.updateDynamicVariables()).isEmpty
    }

    @Test
    fun ofHandoffRoundtrip() {
        val jsonMapper = jsonMapper()
        val assistantTool =
            AssistantTool.ofHandoff(
                AssistantTool.HandoffTool.builder()
                    .handoff(
                        AssistantTool.HandoffTool.Handoff.builder()
                            .addAiAssistant(
                                AssistantTool.HandoffTool.Handoff.AiAssistant.builder()
                                    .id("assistant-1234567890abcdef")
                                    .name("Scheduling Specialist")
                                    .build()
                            )
                            .voiceMode(AssistantTool.HandoffTool.Handoff.VoiceMode.UNIFIED)
                            .build()
                    )
                    .shared(true)
                    .build()
            )

        val roundtrippedAssistantTool =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(assistantTool),
                jacksonTypeRef<AssistantTool>(),
            )

        assertThat(jsonMapper.writeValueAsString(roundtrippedAssistantTool))
            .isEqualTo(jsonMapper.writeValueAsString(assistantTool))
    }

    @Test
    fun ofHangup() {
        val hangup =
            AssistantTool.Hangup.builder()
                .hangup(HangupToolParams.builder().description("description").build())
                .shared(true)
                .build()

        val assistantTool = AssistantTool.ofHangup(hangup)

        assertThat(assistantTool.function()).isEmpty
        assertThat(assistantTool.webhook()).isEmpty
        assertThat(assistantTool.clientSide()).isEmpty
        assertThat(assistantTool.retrieval()).isEmpty
        assertThat(assistantTool.handoff()).isEmpty
        assertThat(assistantTool.hangup()).contains(hangup)
        assertThat(assistantTool.transfer()).isEmpty
        assertThat(assistantTool.invite()).isEmpty
        assertThat(assistantTool.refer()).isEmpty
        assertThat(assistantTool.sendDtmf()).isEmpty
        assertThat(assistantTool.sendMessage()).isEmpty
        assertThat(assistantTool.skipTurn()).isEmpty
        assertThat(assistantTool.vision()).isEmpty
        assertThat(assistantTool.pay()).isEmpty
        assertThat(assistantTool.updateDynamicVariables()).isEmpty
    }

    @Test
    fun ofHangupRoundtrip() {
        val jsonMapper = jsonMapper()
        val assistantTool =
            AssistantTool.ofHangup(
                AssistantTool.Hangup.builder()
                    .hangup(HangupToolParams.builder().description("description").build())
                    .shared(true)
                    .build()
            )

        val roundtrippedAssistantTool =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(assistantTool),
                jacksonTypeRef<AssistantTool>(),
            )

        assertThat(jsonMapper.writeValueAsString(roundtrippedAssistantTool))
            .isEqualTo(jsonMapper.writeValueAsString(assistantTool))
    }

    @Test
    fun ofTransfer() {
        val transfer =
            AssistantTool.Transfer.builder()
                .transfer(
                    AssistantTool.Transfer.TransferConfig.builder()
                        .from("+35319605860")
                        .targets("{{ targets }}")
                        .bridgeBeep(
                            AssistantTool.Transfer.TransferConfig.BridgeBeep.builder()
                                .enabled(true)
                                .targetLegs(
                                    AssistantTool.Transfer.TransferConfig.BridgeBeep.TargetLegs.SELF
                                )
                                .build()
                        )
                        .addCustomHeader(
                            AssistantTool.Transfer.TransferConfig.CustomHeader.builder()
                                .name("name")
                                .value("value")
                                .build()
                        )
                        .description("Transfer the call to a human agent.")
                        .dialTimeoutSecs(5L)
                        .diversion("{{telnyx_agent_target}}")
                        .sipRegion(SipRegion.US)
                        .voicemailDetection(
                            AssistantTool.Transfer.TransferConfig.VoicemailDetection.builder()
                                .detectionConfig(
                                    AssistantTool.Transfer.TransferConfig.VoicemailDetection
                                        .DetectionConfig
                                        .builder()
                                        .afterGreetingSilenceMillis(100L)
                                        .betweenWordsSilenceMillis(10L)
                                        .greetingDurationMillis(100L)
                                        .greetingSilenceDurationMillis(500L)
                                        .greetingTotalAnalysisTimeMillis(500L)
                                        .initialSilenceMillis(100L)
                                        .maximumNumberOfWords(1L)
                                        .maximumWordLengthMillis(50L)
                                        .minWordLengthMillis(1L)
                                        .silenceThreshold(1L)
                                        .totalAnalysisTimeMillis(500L)
                                        .build()
                                )
                                .detectionMode(
                                    AssistantTool.Transfer.TransferConfig.VoicemailDetection
                                        .DetectionMode
                                        .DISABLED
                                )
                                .onVoicemailDetected(
                                    AssistantTool.Transfer.TransferConfig.VoicemailDetection
                                        .OnVoicemailDetected
                                        .builder()
                                        .action(
                                            AssistantTool.Transfer.TransferConfig.VoicemailDetection
                                                .OnVoicemailDetected
                                                .Action
                                                .STOP_TRANSFER
                                        )
                                        .voicemailMessage(
                                            AssistantTool.Transfer.TransferConfig.VoicemailDetection
                                                .OnVoicemailDetected
                                                .VoicemailMessage
                                                .builder()
                                                .message("message")
                                                .type(
                                                    AssistantTool.Transfer.TransferConfig
                                                        .VoicemailDetection
                                                        .OnVoicemailDetected
                                                        .VoicemailMessage
                                                        .Type
                                                        .MESSAGE
                                                )
                                                .build()
                                        )
                                        .build()
                                )
                                .build()
                        )
                        .warmMessageDelayMs(2000L)
                        .warmTransferAcceptance(
                            AssistantTool.Transfer.TransferConfig.WarmTransferAcceptance.builder()
                                .enabled(true)
                                .endUserTargetContextMode(
                                    AssistantTool.Transfer.TransferConfig.WarmTransferAcceptance
                                        .EndUserTargetContextMode
                                        .PRIVATE
                                )
                                .requireAcceptance(true)
                                .timeoutSecs(10L)
                                .build()
                        )
                        .warmTransferInstructions(
                            "Briefly greet the transfer recipient and provide any relevant information from the call. Let them know you will bridge the call right after."
                        )
                        .build()
                )
                .shared(true)
                .build()

        val assistantTool = AssistantTool.ofTransfer(transfer)

        assertThat(assistantTool.function()).isEmpty
        assertThat(assistantTool.webhook()).isEmpty
        assertThat(assistantTool.clientSide()).isEmpty
        assertThat(assistantTool.retrieval()).isEmpty
        assertThat(assistantTool.handoff()).isEmpty
        assertThat(assistantTool.hangup()).isEmpty
        assertThat(assistantTool.transfer()).contains(transfer)
        assertThat(assistantTool.invite()).isEmpty
        assertThat(assistantTool.refer()).isEmpty
        assertThat(assistantTool.sendDtmf()).isEmpty
        assertThat(assistantTool.sendMessage()).isEmpty
        assertThat(assistantTool.skipTurn()).isEmpty
        assertThat(assistantTool.vision()).isEmpty
        assertThat(assistantTool.pay()).isEmpty
        assertThat(assistantTool.updateDynamicVariables()).isEmpty
    }

    @Test
    fun ofTransferRoundtrip() {
        val jsonMapper = jsonMapper()
        val assistantTool =
            AssistantTool.ofTransfer(
                AssistantTool.Transfer.builder()
                    .transfer(
                        AssistantTool.Transfer.TransferConfig.builder()
                            .from("+35319605860")
                            .targets("{{ targets }}")
                            .bridgeBeep(
                                AssistantTool.Transfer.TransferConfig.BridgeBeep.builder()
                                    .enabled(true)
                                    .targetLegs(
                                        AssistantTool.Transfer.TransferConfig.BridgeBeep.TargetLegs
                                            .SELF
                                    )
                                    .build()
                            )
                            .addCustomHeader(
                                AssistantTool.Transfer.TransferConfig.CustomHeader.builder()
                                    .name("name")
                                    .value("value")
                                    .build()
                            )
                            .description("Transfer the call to a human agent.")
                            .dialTimeoutSecs(5L)
                            .diversion("{{telnyx_agent_target}}")
                            .sipRegion(SipRegion.US)
                            .voicemailDetection(
                                AssistantTool.Transfer.TransferConfig.VoicemailDetection.builder()
                                    .detectionConfig(
                                        AssistantTool.Transfer.TransferConfig.VoicemailDetection
                                            .DetectionConfig
                                            .builder()
                                            .afterGreetingSilenceMillis(100L)
                                            .betweenWordsSilenceMillis(10L)
                                            .greetingDurationMillis(100L)
                                            .greetingSilenceDurationMillis(500L)
                                            .greetingTotalAnalysisTimeMillis(500L)
                                            .initialSilenceMillis(100L)
                                            .maximumNumberOfWords(1L)
                                            .maximumWordLengthMillis(50L)
                                            .minWordLengthMillis(1L)
                                            .silenceThreshold(1L)
                                            .totalAnalysisTimeMillis(500L)
                                            .build()
                                    )
                                    .detectionMode(
                                        AssistantTool.Transfer.TransferConfig.VoicemailDetection
                                            .DetectionMode
                                            .DISABLED
                                    )
                                    .onVoicemailDetected(
                                        AssistantTool.Transfer.TransferConfig.VoicemailDetection
                                            .OnVoicemailDetected
                                            .builder()
                                            .action(
                                                AssistantTool.Transfer.TransferConfig
                                                    .VoicemailDetection
                                                    .OnVoicemailDetected
                                                    .Action
                                                    .STOP_TRANSFER
                                            )
                                            .voicemailMessage(
                                                AssistantTool.Transfer.TransferConfig
                                                    .VoicemailDetection
                                                    .OnVoicemailDetected
                                                    .VoicemailMessage
                                                    .builder()
                                                    .message("message")
                                                    .type(
                                                        AssistantTool.Transfer.TransferConfig
                                                            .VoicemailDetection
                                                            .OnVoicemailDetected
                                                            .VoicemailMessage
                                                            .Type
                                                            .MESSAGE
                                                    )
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .build()
                            )
                            .warmMessageDelayMs(2000L)
                            .warmTransferAcceptance(
                                AssistantTool.Transfer.TransferConfig.WarmTransferAcceptance
                                    .builder()
                                    .enabled(true)
                                    .endUserTargetContextMode(
                                        AssistantTool.Transfer.TransferConfig.WarmTransferAcceptance
                                            .EndUserTargetContextMode
                                            .PRIVATE
                                    )
                                    .requireAcceptance(true)
                                    .timeoutSecs(10L)
                                    .build()
                            )
                            .warmTransferInstructions(
                                "Briefly greet the transfer recipient and provide any relevant information from the call. Let them know you will bridge the call right after."
                            )
                            .build()
                    )
                    .shared(true)
                    .build()
            )

        val roundtrippedAssistantTool =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(assistantTool),
                jacksonTypeRef<AssistantTool>(),
            )

        assertThat(jsonMapper.writeValueAsString(roundtrippedAssistantTool))
            .isEqualTo(jsonMapper.writeValueAsString(assistantTool))
    }

    @Test
    fun ofInvite() {
        val invite =
            AssistantTool.Invite.builder()
                .invite(
                    AssistantTool.Invite.InviteToolInviteConfig.builder()
                        .from("+35319605860")
                        .addCustomHeader(
                            AssistantTool.Invite.InviteToolInviteConfig.CustomHeader.builder()
                                .name("name")
                                .value("value")
                                .build()
                        )
                        .targets("{{ targets }}")
                        .voicemailDetection(
                            AssistantTool.Invite.InviteToolInviteConfig.VoicemailDetection.builder()
                                .detectionMode(
                                    AssistantTool.Invite.InviteToolInviteConfig.VoicemailDetection
                                        .DetectionMode
                                        .DISABLED
                                )
                                .onVoicemailDetected(
                                    AssistantTool.Invite.InviteToolInviteConfig.VoicemailDetection
                                        .OnVoicemailDetected
                                        .builder()
                                        .action(
                                            AssistantTool.Invite.InviteToolInviteConfig
                                                .VoicemailDetection
                                                .OnVoicemailDetected
                                                .Action
                                                .STOP_INVITE
                                        )
                                        .build()
                                )
                                .build()
                        )
                        .build()
                )
                .shared(true)
                .build()

        val assistantTool = AssistantTool.ofInvite(invite)

        assertThat(assistantTool.function()).isEmpty
        assertThat(assistantTool.webhook()).isEmpty
        assertThat(assistantTool.clientSide()).isEmpty
        assertThat(assistantTool.retrieval()).isEmpty
        assertThat(assistantTool.handoff()).isEmpty
        assertThat(assistantTool.hangup()).isEmpty
        assertThat(assistantTool.transfer()).isEmpty
        assertThat(assistantTool.invite()).contains(invite)
        assertThat(assistantTool.refer()).isEmpty
        assertThat(assistantTool.sendDtmf()).isEmpty
        assertThat(assistantTool.sendMessage()).isEmpty
        assertThat(assistantTool.skipTurn()).isEmpty
        assertThat(assistantTool.vision()).isEmpty
        assertThat(assistantTool.pay()).isEmpty
        assertThat(assistantTool.updateDynamicVariables()).isEmpty
    }

    @Test
    fun ofInviteRoundtrip() {
        val jsonMapper = jsonMapper()
        val assistantTool =
            AssistantTool.ofInvite(
                AssistantTool.Invite.builder()
                    .invite(
                        AssistantTool.Invite.InviteToolInviteConfig.builder()
                            .from("+35319605860")
                            .addCustomHeader(
                                AssistantTool.Invite.InviteToolInviteConfig.CustomHeader.builder()
                                    .name("name")
                                    .value("value")
                                    .build()
                            )
                            .targets("{{ targets }}")
                            .voicemailDetection(
                                AssistantTool.Invite.InviteToolInviteConfig.VoicemailDetection
                                    .builder()
                                    .detectionMode(
                                        AssistantTool.Invite.InviteToolInviteConfig
                                            .VoicemailDetection
                                            .DetectionMode
                                            .DISABLED
                                    )
                                    .onVoicemailDetected(
                                        AssistantTool.Invite.InviteToolInviteConfig
                                            .VoicemailDetection
                                            .OnVoicemailDetected
                                            .builder()
                                            .action(
                                                AssistantTool.Invite.InviteToolInviteConfig
                                                    .VoicemailDetection
                                                    .OnVoicemailDetected
                                                    .Action
                                                    .STOP_INVITE
                                            )
                                            .build()
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .shared(true)
                    .build()
            )

        val roundtrippedAssistantTool =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(assistantTool),
                jacksonTypeRef<AssistantTool>(),
            )

        assertThat(jsonMapper.writeValueAsString(roundtrippedAssistantTool))
            .isEqualTo(jsonMapper.writeValueAsString(assistantTool))
    }

    @Test
    fun ofRefer() {
        val refer =
            AssistantTool.SipReferTool.builder()
                .refer(
                    AssistantTool.SipReferTool.Refer.builder()
                        .addTarget(
                            AssistantTool.SipReferTool.Refer.Target.builder()
                                .name("Support")
                                .sipAddress("sip:username@sip.non-telnyx-address.com")
                                .sipAuthPassword("sip_auth_password")
                                .sipAuthUsername("sip_auth_username")
                                .build()
                        )
                        .addCustomHeader(
                            AssistantTool.SipReferTool.Refer.CustomHeader.builder()
                                .name("name")
                                .value("value")
                                .build()
                        )
                        .addSipHeader(
                            AssistantTool.SipReferTool.Refer.SipHeader.builder()
                                .name(AssistantTool.SipReferTool.Refer.SipHeader.Name.USER_TO_USER)
                                .value("value")
                                .build()
                        )
                        .build()
                )
                .shared(true)
                .build()

        val assistantTool = AssistantTool.ofRefer(refer)

        assertThat(assistantTool.function()).isEmpty
        assertThat(assistantTool.webhook()).isEmpty
        assertThat(assistantTool.clientSide()).isEmpty
        assertThat(assistantTool.retrieval()).isEmpty
        assertThat(assistantTool.handoff()).isEmpty
        assertThat(assistantTool.hangup()).isEmpty
        assertThat(assistantTool.transfer()).isEmpty
        assertThat(assistantTool.invite()).isEmpty
        assertThat(assistantTool.refer()).contains(refer)
        assertThat(assistantTool.sendDtmf()).isEmpty
        assertThat(assistantTool.sendMessage()).isEmpty
        assertThat(assistantTool.skipTurn()).isEmpty
        assertThat(assistantTool.vision()).isEmpty
        assertThat(assistantTool.pay()).isEmpty
        assertThat(assistantTool.updateDynamicVariables()).isEmpty
    }

    @Test
    fun ofReferRoundtrip() {
        val jsonMapper = jsonMapper()
        val assistantTool =
            AssistantTool.ofRefer(
                AssistantTool.SipReferTool.builder()
                    .refer(
                        AssistantTool.SipReferTool.Refer.builder()
                            .addTarget(
                                AssistantTool.SipReferTool.Refer.Target.builder()
                                    .name("Support")
                                    .sipAddress("sip:username@sip.non-telnyx-address.com")
                                    .sipAuthPassword("sip_auth_password")
                                    .sipAuthUsername("sip_auth_username")
                                    .build()
                            )
                            .addCustomHeader(
                                AssistantTool.SipReferTool.Refer.CustomHeader.builder()
                                    .name("name")
                                    .value("value")
                                    .build()
                            )
                            .addSipHeader(
                                AssistantTool.SipReferTool.Refer.SipHeader.builder()
                                    .name(
                                        AssistantTool.SipReferTool.Refer.SipHeader.Name.USER_TO_USER
                                    )
                                    .value("value")
                                    .build()
                            )
                            .build()
                    )
                    .shared(true)
                    .build()
            )

        val roundtrippedAssistantTool =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(assistantTool),
                jacksonTypeRef<AssistantTool>(),
            )

        assertThat(jsonMapper.writeValueAsString(roundtrippedAssistantTool))
            .isEqualTo(jsonMapper.writeValueAsString(assistantTool))
    }

    @Test
    fun ofSendDtmf() {
        val sendDtmf =
            AssistantTool.DtmfTool.builder()
                .sendDtmf(
                    AssistantTool.DtmfTool.SendDtmf.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .shared(true)
                .build()

        val assistantTool = AssistantTool.ofSendDtmf(sendDtmf)

        assertThat(assistantTool.function()).isEmpty
        assertThat(assistantTool.webhook()).isEmpty
        assertThat(assistantTool.clientSide()).isEmpty
        assertThat(assistantTool.retrieval()).isEmpty
        assertThat(assistantTool.handoff()).isEmpty
        assertThat(assistantTool.hangup()).isEmpty
        assertThat(assistantTool.transfer()).isEmpty
        assertThat(assistantTool.invite()).isEmpty
        assertThat(assistantTool.refer()).isEmpty
        assertThat(assistantTool.sendDtmf()).contains(sendDtmf)
        assertThat(assistantTool.sendMessage()).isEmpty
        assertThat(assistantTool.skipTurn()).isEmpty
        assertThat(assistantTool.vision()).isEmpty
        assertThat(assistantTool.pay()).isEmpty
        assertThat(assistantTool.updateDynamicVariables()).isEmpty
    }

    @Test
    fun ofSendDtmfRoundtrip() {
        val jsonMapper = jsonMapper()
        val assistantTool =
            AssistantTool.ofSendDtmf(
                AssistantTool.DtmfTool.builder()
                    .sendDtmf(
                        AssistantTool.DtmfTool.SendDtmf.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .shared(true)
                    .build()
            )

        val roundtrippedAssistantTool =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(assistantTool),
                jacksonTypeRef<AssistantTool>(),
            )

        assertThat(jsonMapper.writeValueAsString(roundtrippedAssistantTool))
            .isEqualTo(jsonMapper.writeValueAsString(assistantTool))
    }

    @Test
    fun ofSendMessage() {
        val sendMessage =
            AssistantTool.SendMessage.builder()
                .sendMessage(
                    AssistantTool.SendMessage.SendMessageConfig.builder()
                        .messageTemplate("message_template")
                        .build()
                )
                .shared(true)
                .build()

        val assistantTool = AssistantTool.ofSendMessage(sendMessage)

        assertThat(assistantTool.function()).isEmpty
        assertThat(assistantTool.webhook()).isEmpty
        assertThat(assistantTool.clientSide()).isEmpty
        assertThat(assistantTool.retrieval()).isEmpty
        assertThat(assistantTool.handoff()).isEmpty
        assertThat(assistantTool.hangup()).isEmpty
        assertThat(assistantTool.transfer()).isEmpty
        assertThat(assistantTool.invite()).isEmpty
        assertThat(assistantTool.refer()).isEmpty
        assertThat(assistantTool.sendDtmf()).isEmpty
        assertThat(assistantTool.sendMessage()).contains(sendMessage)
        assertThat(assistantTool.skipTurn()).isEmpty
        assertThat(assistantTool.vision()).isEmpty
        assertThat(assistantTool.pay()).isEmpty
        assertThat(assistantTool.updateDynamicVariables()).isEmpty
    }

    @Test
    fun ofSendMessageRoundtrip() {
        val jsonMapper = jsonMapper()
        val assistantTool =
            AssistantTool.ofSendMessage(
                AssistantTool.SendMessage.builder()
                    .sendMessage(
                        AssistantTool.SendMessage.SendMessageConfig.builder()
                            .messageTemplate("message_template")
                            .build()
                    )
                    .shared(true)
                    .build()
            )

        val roundtrippedAssistantTool =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(assistantTool),
                jacksonTypeRef<AssistantTool>(),
            )

        assertThat(jsonMapper.writeValueAsString(roundtrippedAssistantTool))
            .isEqualTo(jsonMapper.writeValueAsString(assistantTool))
    }

    @Test
    fun ofSkipTurn() {
        val skipTurn =
            AssistantTool.SkipTurn.builder()
                .skipTurn(
                    AssistantTool.SkipTurn.SkipTurnConfig.builder()
                        .description("description")
                        .build()
                )
                .shared(true)
                .build()

        val assistantTool = AssistantTool.ofSkipTurn(skipTurn)

        assertThat(assistantTool.function()).isEmpty
        assertThat(assistantTool.webhook()).isEmpty
        assertThat(assistantTool.clientSide()).isEmpty
        assertThat(assistantTool.retrieval()).isEmpty
        assertThat(assistantTool.handoff()).isEmpty
        assertThat(assistantTool.hangup()).isEmpty
        assertThat(assistantTool.transfer()).isEmpty
        assertThat(assistantTool.invite()).isEmpty
        assertThat(assistantTool.refer()).isEmpty
        assertThat(assistantTool.sendDtmf()).isEmpty
        assertThat(assistantTool.sendMessage()).isEmpty
        assertThat(assistantTool.skipTurn()).contains(skipTurn)
        assertThat(assistantTool.vision()).isEmpty
        assertThat(assistantTool.pay()).isEmpty
        assertThat(assistantTool.updateDynamicVariables()).isEmpty
    }

    @Test
    fun ofSkipTurnRoundtrip() {
        val jsonMapper = jsonMapper()
        val assistantTool =
            AssistantTool.ofSkipTurn(
                AssistantTool.SkipTurn.builder()
                    .skipTurn(
                        AssistantTool.SkipTurn.SkipTurnConfig.builder()
                            .description("description")
                            .build()
                    )
                    .shared(true)
                    .build()
            )

        val roundtrippedAssistantTool =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(assistantTool),
                jacksonTypeRef<AssistantTool>(),
            )

        assertThat(jsonMapper.writeValueAsString(roundtrippedAssistantTool))
            .isEqualTo(jsonMapper.writeValueAsString(assistantTool))
    }

    @Test
    fun ofVision() {
        val vision =
            AssistantTool.Vision.builder()
                .shared(true)
                .vision(VisionToolParams.builder().maxFrameAgeSecs(1L).build())
                .build()

        val assistantTool = AssistantTool.ofVision(vision)

        assertThat(assistantTool.function()).isEmpty
        assertThat(assistantTool.webhook()).isEmpty
        assertThat(assistantTool.clientSide()).isEmpty
        assertThat(assistantTool.retrieval()).isEmpty
        assertThat(assistantTool.handoff()).isEmpty
        assertThat(assistantTool.hangup()).isEmpty
        assertThat(assistantTool.transfer()).isEmpty
        assertThat(assistantTool.invite()).isEmpty
        assertThat(assistantTool.refer()).isEmpty
        assertThat(assistantTool.sendDtmf()).isEmpty
        assertThat(assistantTool.sendMessage()).isEmpty
        assertThat(assistantTool.skipTurn()).isEmpty
        assertThat(assistantTool.vision()).contains(vision)
        assertThat(assistantTool.pay()).isEmpty
        assertThat(assistantTool.updateDynamicVariables()).isEmpty
    }

    @Test
    fun ofVisionRoundtrip() {
        val jsonMapper = jsonMapper()
        val assistantTool =
            AssistantTool.ofVision(
                AssistantTool.Vision.builder()
                    .shared(true)
                    .vision(VisionToolParams.builder().maxFrameAgeSecs(1L).build())
                    .build()
            )

        val roundtrippedAssistantTool =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(assistantTool),
                jacksonTypeRef<AssistantTool>(),
            )

        assertThat(jsonMapper.writeValueAsString(roundtrippedAssistantTool))
            .isEqualTo(jsonMapper.writeValueAsString(assistantTool))
    }

    @Test
    fun ofPay() {
        val pay =
            AssistantTool.Pay.builder()
                .pay(
                    PayToolParams.builder()
                        .connectorName("connector_name")
                        .connectorParameters(
                            PayToolParams.ConnectorParameters.builder()
                                .putAdditionalProperty("campaignid", JsonValue.from("bar"))
                                .putAdditionalProperty("customer_ref", JsonValue.from("bar"))
                                .build()
                        )
                        .currency("currency")
                        .description("description")
                        .interDigitTimeoutMillis(1L)
                        .maxAttempts(1L)
                        .minPostalCodeLength(5L)
                        .paymentMethod("payment_method")
                        .postalCode(false)
                        .prompts(
                            PayToolParams.Prompts.builder()
                                .bankAccountNumber("x")
                                .bankRoutingNumber("x")
                                .expirationDate("x")
                                .paymentCardNumber("x")
                                .postalCode("x")
                                .securityCode("x")
                                .build()
                        )
                        .timeoutMillis(12000L)
                        .addValidCardType(PayToolParams.ValidCardType.VISA)
                        .addValidCardType(PayToolParams.ValidCardType.MASTERCARD)
                        .build()
                )
                .shared(true)
                .build()

        val assistantTool = AssistantTool.ofPay(pay)

        assertThat(assistantTool.function()).isEmpty
        assertThat(assistantTool.webhook()).isEmpty
        assertThat(assistantTool.clientSide()).isEmpty
        assertThat(assistantTool.retrieval()).isEmpty
        assertThat(assistantTool.handoff()).isEmpty
        assertThat(assistantTool.hangup()).isEmpty
        assertThat(assistantTool.transfer()).isEmpty
        assertThat(assistantTool.invite()).isEmpty
        assertThat(assistantTool.refer()).isEmpty
        assertThat(assistantTool.sendDtmf()).isEmpty
        assertThat(assistantTool.sendMessage()).isEmpty
        assertThat(assistantTool.skipTurn()).isEmpty
        assertThat(assistantTool.vision()).isEmpty
        assertThat(assistantTool.pay()).contains(pay)
        assertThat(assistantTool.updateDynamicVariables()).isEmpty
    }

    @Test
    fun ofPayRoundtrip() {
        val jsonMapper = jsonMapper()
        val assistantTool =
            AssistantTool.ofPay(
                AssistantTool.Pay.builder()
                    .pay(
                        PayToolParams.builder()
                            .connectorName("connector_name")
                            .connectorParameters(
                                PayToolParams.ConnectorParameters.builder()
                                    .putAdditionalProperty("campaignid", JsonValue.from("bar"))
                                    .putAdditionalProperty("customer_ref", JsonValue.from("bar"))
                                    .build()
                            )
                            .currency("currency")
                            .description("description")
                            .interDigitTimeoutMillis(1L)
                            .maxAttempts(1L)
                            .minPostalCodeLength(5L)
                            .paymentMethod("payment_method")
                            .postalCode(false)
                            .prompts(
                                PayToolParams.Prompts.builder()
                                    .bankAccountNumber("x")
                                    .bankRoutingNumber("x")
                                    .expirationDate("x")
                                    .paymentCardNumber("x")
                                    .postalCode("x")
                                    .securityCode("x")
                                    .build()
                            )
                            .timeoutMillis(12000L)
                            .addValidCardType(PayToolParams.ValidCardType.VISA)
                            .addValidCardType(PayToolParams.ValidCardType.MASTERCARD)
                            .build()
                    )
                    .shared(true)
                    .build()
            )

        val roundtrippedAssistantTool =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(assistantTool),
                jacksonTypeRef<AssistantTool>(),
            )

        assertThat(jsonMapper.writeValueAsString(roundtrippedAssistantTool))
            .isEqualTo(jsonMapper.writeValueAsString(assistantTool))
    }

    @Test
    fun ofUpdateDynamicVariables() {
        val updateDynamicVariables =
            AssistantTool.UpdateDynamicVariables.builder()
                .updateDynamicVariables(
                    UpdateDynamicVariablesToolParams.builder()
                        .description("Collect caller details into conversation variables.")
                        .name("collect_details")
                        .addUpdatableVariable(
                            UpdateDynamicVariablesToolParams.UpdatableVariable.builder()
                                .name("customer_name")
                                .description("The caller's full name.")
                                .type("string")
                                .build()
                        )
                        .build()
                )
                .shared(true)
                .build()

        val assistantTool = AssistantTool.ofUpdateDynamicVariables(updateDynamicVariables)

        assertThat(assistantTool.function()).isEmpty
        assertThat(assistantTool.webhook()).isEmpty
        assertThat(assistantTool.clientSide()).isEmpty
        assertThat(assistantTool.retrieval()).isEmpty
        assertThat(assistantTool.handoff()).isEmpty
        assertThat(assistantTool.hangup()).isEmpty
        assertThat(assistantTool.transfer()).isEmpty
        assertThat(assistantTool.invite()).isEmpty
        assertThat(assistantTool.refer()).isEmpty
        assertThat(assistantTool.sendDtmf()).isEmpty
        assertThat(assistantTool.sendMessage()).isEmpty
        assertThat(assistantTool.skipTurn()).isEmpty
        assertThat(assistantTool.vision()).isEmpty
        assertThat(assistantTool.pay()).isEmpty
        assertThat(assistantTool.updateDynamicVariables()).contains(updateDynamicVariables)
    }

    @Test
    fun ofUpdateDynamicVariablesRoundtrip() {
        val jsonMapper = jsonMapper()
        val assistantTool =
            AssistantTool.ofUpdateDynamicVariables(
                AssistantTool.UpdateDynamicVariables.builder()
                    .updateDynamicVariables(
                        UpdateDynamicVariablesToolParams.builder()
                            .description("Collect caller details into conversation variables.")
                            .name("collect_details")
                            .addUpdatableVariable(
                                UpdateDynamicVariablesToolParams.UpdatableVariable.builder()
                                    .name("customer_name")
                                    .description("The caller's full name.")
                                    .type("string")
                                    .build()
                            )
                            .build()
                    )
                    .shared(true)
                    .build()
            )

        val roundtrippedAssistantTool =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(assistantTool),
                jacksonTypeRef<AssistantTool>(),
            )

        assertThat(jsonMapper.writeValueAsString(roundtrippedAssistantTool))
            .isEqualTo(jsonMapper.writeValueAsString(assistantTool))
    }

    enum class IncompatibleJsonShapeTestCase(val value: JsonValue) {
        BOOLEAN(JsonValue.from(false)),
        STRING(JsonValue.from("invalid")),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf("invalid", "array"))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
        val assistantTool =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<AssistantTool>())

        val e = assertThrows<TelnyxInvalidDataException> { assistantTool.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
