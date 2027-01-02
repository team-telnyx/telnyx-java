// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.ai

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.models.ai.conversations.ConversationAddMessageParams
import com.telnyx.sdk.models.ai.conversations.ConversationCreateParams
import com.telnyx.sdk.models.ai.conversations.ConversationDeleteDeleteParams
import com.telnyx.sdk.models.ai.conversations.ConversationListParams
import com.telnyx.sdk.models.ai.conversations.ConversationUpdateParams
import java.time.OffsetDateTime
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ConversationServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val conversationServiceAsync = client.ai().conversations()

        val conversationFuture =
            conversationServiceAsync.create(
                ConversationCreateParams.builder()
                    .idempotencyKey("8e03978e-40d5-43e8-bc93-6894a57f9326")
                    .metadata(
                        ConversationCreateParams.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .name("string")
                    .build()
            )

        val conversation = conversationFuture.get()
        conversation.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val conversationServiceAsync = client.ai().conversations()

        val conversationFuture = conversationServiceAsync.retrieve("conversation_id")

        val conversation = conversationFuture.get()
        conversation.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val conversationServiceAsync = client.ai().conversations()

        val conversationFuture =
            conversationServiceAsync.update(
                ConversationUpdateParams.builder()
                    .conversationId("conversation_id")
                    .metadata(
                        ConversationUpdateParams.Metadata.builder()
                            .putAdditionalProperty("ai_disabled", JsonValue.from("true"))
                            .build()
                    )
                    .build()
            )

        val conversation = conversationFuture.get()
        conversation.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val conversationServiceAsync = client.ai().conversations()

        val conversationsFuture =
            conversationServiceAsync.list(
                ConversationListParams.builder()
                    .id("id")
                    .createdAt("created_at")
                    .lastMessageAt("last_message_at")
                    .limit(1L)
                    .metadataAssistantId("metadata->assistant_id")
                    .metadataAssistantVersionId("metadata->assistant_version_id")
                    .metadataCallControlId("metadata->call_control_id")
                    .metadataTelnyxAgentTarget("metadata->telnyx_agent_target")
                    .metadataTelnyxConversationChannel("metadata->telnyx_conversation_channel")
                    .metadataTelnyxEndUserTarget("metadata->telnyx_end_user_target")
                    .name("name")
                    .or("or")
                    .order("order")
                    .build()
            )

        val conversations = conversationsFuture.get()
        conversations.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val conversationServiceAsync = client.ai().conversations()

        val future = conversationServiceAsync.delete("conversation_id")

        val response = future.get()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun addMessage() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val conversationServiceAsync = client.ai().conversations()

        val future =
            conversationServiceAsync.addMessage(
                ConversationAddMessageParams.builder()
                    .conversationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .idempotencyKey("8e03978e-40d5-43e8-bc93-6894a57f9326")
                    .role("Role")
                    .content("")
                    .endedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .metadata(
                        ConversationAddMessageParams.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .name("Name")
                    .sentAt(OffsetDateTime.parse("2024-01-23T18:10:02.574Z"))
                    .toolCallId("Tool Call Id")
                    .addToolCall(
                        ConversationAddMessageParams.ToolCall.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .toolChoice("string")
                    .build()
            )

        val response = future.get()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun deleteDelete() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val conversationServiceAsync = client.ai().conversations()

        val future =
            conversationServiceAsync.deleteDelete(
                ConversationDeleteDeleteParams.builder()
                    .conversationId("conversation_id")
                    .insightId("insight_id")
                    .build()
            )

        val response = future.get()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveConversationsInsights() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val conversationServiceAsync = client.ai().conversations()

        val responseFuture =
            conversationServiceAsync.retrieveConversationsInsights("conversation_id")

        val response = responseFuture.get()
        response.validate()
    }
}
