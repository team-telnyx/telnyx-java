// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.ai

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.ai.conversations.Conversation
import com.telnyx.sdk.models.ai.conversations.ConversationAddMessageParams
import com.telnyx.sdk.models.ai.conversations.ConversationCreateParams
import com.telnyx.sdk.models.ai.conversations.ConversationDeleteDeleteParams
import com.telnyx.sdk.models.ai.conversations.ConversationDeleteParams
import com.telnyx.sdk.models.ai.conversations.ConversationListParams
import com.telnyx.sdk.models.ai.conversations.ConversationListResponse
import com.telnyx.sdk.models.ai.conversations.ConversationRetrieveConversationsInsightsParams
import com.telnyx.sdk.models.ai.conversations.ConversationRetrieveConversationsInsightsResponse
import com.telnyx.sdk.models.ai.conversations.ConversationRetrieveParams
import com.telnyx.sdk.models.ai.conversations.ConversationRetrieveResponse
import com.telnyx.sdk.models.ai.conversations.ConversationUpdateParams
import com.telnyx.sdk.models.ai.conversations.ConversationUpdateResponse
import com.telnyx.sdk.services.async.ai.conversations.ConversationInsightServiceAsync
import com.telnyx.sdk.services.async.ai.conversations.InsightGroupServiceAsync
import com.telnyx.sdk.services.async.ai.conversations.InsightServiceAsync
import com.telnyx.sdk.services.async.ai.conversations.MessageServiceAsync
import com.telnyx.sdk.services.async.ai.conversations.QualityServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Manage historical AI assistant conversations */
interface ConversationServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ConversationServiceAsync

    /** Manage historical AI assistant conversations */
    fun insightGroups(): InsightGroupServiceAsync

    /** Manage historical AI assistant conversations */
    fun insights(): InsightServiceAsync

    /** Manage historical AI assistant conversations */
    fun messages(): MessageServiceAsync

    /** Manage historical AI assistant conversations */
    fun conversationInsights(): ConversationInsightServiceAsync

    /** Manage historical AI assistant conversations */
    fun quality(): QualityServiceAsync

    /**
     * Creates a new AI conversation, the container for messages exchanged with an assistant, and
     * returns the created conversation.
     */
    fun create(): CompletableFuture<Conversation> = create(ConversationCreateParams.none())

    /** @see create */
    fun create(
        params: ConversationCreateParams = ConversationCreateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Conversation>

    /** @see create */
    fun create(
        params: ConversationCreateParams = ConversationCreateParams.none()
    ): CompletableFuture<Conversation> = create(params, RequestOptions.none())

    /** @see create */
    fun create(requestOptions: RequestOptions): CompletableFuture<Conversation> =
        create(ConversationCreateParams.none(), requestOptions)

    /** Retrieve a specific AI conversation by its ID. */
    fun retrieve(conversationId: String): CompletableFuture<ConversationRetrieveResponse> =
        retrieve(conversationId, ConversationRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        conversationId: String,
        params: ConversationRetrieveParams = ConversationRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ConversationRetrieveResponse> =
        retrieve(params.toBuilder().conversationId(conversationId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        conversationId: String,
        params: ConversationRetrieveParams = ConversationRetrieveParams.none(),
    ): CompletableFuture<ConversationRetrieveResponse> =
        retrieve(conversationId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: ConversationRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ConversationRetrieveResponse>

    /** @see retrieve */
    fun retrieve(
        params: ConversationRetrieveParams
    ): CompletableFuture<ConversationRetrieveResponse> = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        conversationId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<ConversationRetrieveResponse> =
        retrieve(conversationId, ConversationRetrieveParams.none(), requestOptions)

    /** Update metadata for a specific conversation. */
    fun update(conversationId: String): CompletableFuture<ConversationUpdateResponse> =
        update(conversationId, ConversationUpdateParams.none())

    /** @see update */
    fun update(
        conversationId: String,
        params: ConversationUpdateParams = ConversationUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ConversationUpdateResponse> =
        update(params.toBuilder().conversationId(conversationId).build(), requestOptions)

    /** @see update */
    fun update(
        conversationId: String,
        params: ConversationUpdateParams = ConversationUpdateParams.none(),
    ): CompletableFuture<ConversationUpdateResponse> =
        update(conversationId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: ConversationUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ConversationUpdateResponse>

    /** @see update */
    fun update(params: ConversationUpdateParams): CompletableFuture<ConversationUpdateResponse> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        conversationId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<ConversationUpdateResponse> =
        update(conversationId, ConversationUpdateParams.none(), requestOptions)

    /**
     * Retrieve a list of all AI conversations configured by the user. Supports
     * [PostgREST-style query parameters](https://postgrest.org/en/stable/api.html#horizontal-filtering-rows)
     * for filtering. Examples are included for the standard metadata fields, but you can filter on
     * any field in the metadata JSON object. For example, to filter by a custom field
     * `metadata->custom_field`, use `metadata->custom_field=eq.value`.
     */
    fun list(): CompletableFuture<ConversationListResponse> = list(ConversationListParams.none())

    /** @see list */
    fun list(
        params: ConversationListParams = ConversationListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ConversationListResponse>

    /** @see list */
    fun list(
        params: ConversationListParams = ConversationListParams.none()
    ): CompletableFuture<ConversationListResponse> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<ConversationListResponse> =
        list(ConversationListParams.none(), requestOptions)

    /**
     * Delete a specific conversation by its ID. Permanently deletes the conversation and its
     * associated data: the conversation's messages, its insight generation results, any
     * conversation memories, and its webhook request logs. Recordings are not deleted — recordings
     * are managed separately through the /v2/recordings endpoints. This action cannot be undone.
     */
    fun delete(conversationId: String): CompletableFuture<Void?> =
        delete(conversationId, ConversationDeleteParams.none())

    /** @see delete */
    fun delete(
        conversationId: String,
        params: ConversationDeleteParams = ConversationDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> =
        delete(params.toBuilder().conversationId(conversationId).build(), requestOptions)

    /** @see delete */
    fun delete(
        conversationId: String,
        params: ConversationDeleteParams = ConversationDeleteParams.none(),
    ): CompletableFuture<Void?> = delete(conversationId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: ConversationDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /** @see delete */
    fun delete(params: ConversationDeleteParams): CompletableFuture<Void?> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(conversationId: String, requestOptions: RequestOptions): CompletableFuture<Void?> =
        delete(conversationId, ConversationDeleteParams.none(), requestOptions)

    /**
     * Add a new message to the conversation. Used to insert a new messages to a conversation
     * manually ( without using chat endpoint )
     */
    fun addMessage(
        conversationId: String,
        params: ConversationAddMessageParams,
    ): CompletableFuture<Void?> = addMessage(conversationId, params, RequestOptions.none())

    /** @see addMessage */
    fun addMessage(
        conversationId: String,
        params: ConversationAddMessageParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> =
        addMessage(params.toBuilder().conversationId(conversationId).build(), requestOptions)

    /** @see addMessage */
    fun addMessage(params: ConversationAddMessageParams): CompletableFuture<Void?> =
        addMessage(params, RequestOptions.none())

    /** @see addMessage */
    fun addMessage(
        params: ConversationAddMessageParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /**
     * Delete one insight generation request for a conversation. Generation results are stored per
     * conversation and per insight template; deleting a request permanently removes the stored
     * result but does not stop insight generation from running again. To remove every insight
     * result for the conversation, delete the conversation itself. A successful delete returns an
     * empty response.
     */
    fun deleteDelete(
        insightId: String,
        params: ConversationDeleteDeleteParams,
    ): CompletableFuture<Void?> = deleteDelete(insightId, params, RequestOptions.none())

    /** @see deleteDelete */
    fun deleteDelete(
        insightId: String,
        params: ConversationDeleteDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> =
        deleteDelete(params.toBuilder().insightId(insightId).build(), requestOptions)

    /** @see deleteDelete */
    fun deleteDelete(params: ConversationDeleteDeleteParams): CompletableFuture<Void?> =
        deleteDelete(params, RequestOptions.none())

    /** @see deleteDelete */
    fun deleteDelete(
        params: ConversationDeleteDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /** Retrieve insights for a specific conversation */
    fun retrieveConversationsInsights(
        conversationId: String
    ): CompletableFuture<ConversationRetrieveConversationsInsightsResponse> =
        retrieveConversationsInsights(
            conversationId,
            ConversationRetrieveConversationsInsightsParams.none(),
        )

    /** @see retrieveConversationsInsights */
    fun retrieveConversationsInsights(
        conversationId: String,
        params: ConversationRetrieveConversationsInsightsParams =
            ConversationRetrieveConversationsInsightsParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ConversationRetrieveConversationsInsightsResponse> =
        retrieveConversationsInsights(
            params.toBuilder().conversationId(conversationId).build(),
            requestOptions,
        )

    /** @see retrieveConversationsInsights */
    fun retrieveConversationsInsights(
        conversationId: String,
        params: ConversationRetrieveConversationsInsightsParams =
            ConversationRetrieveConversationsInsightsParams.none(),
    ): CompletableFuture<ConversationRetrieveConversationsInsightsResponse> =
        retrieveConversationsInsights(conversationId, params, RequestOptions.none())

    /** @see retrieveConversationsInsights */
    fun retrieveConversationsInsights(
        params: ConversationRetrieveConversationsInsightsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ConversationRetrieveConversationsInsightsResponse>

    /** @see retrieveConversationsInsights */
    fun retrieveConversationsInsights(
        params: ConversationRetrieveConversationsInsightsParams
    ): CompletableFuture<ConversationRetrieveConversationsInsightsResponse> =
        retrieveConversationsInsights(params, RequestOptions.none())

    /** @see retrieveConversationsInsights */
    fun retrieveConversationsInsights(
        conversationId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<ConversationRetrieveConversationsInsightsResponse> =
        retrieveConversationsInsights(
            conversationId,
            ConversationRetrieveConversationsInsightsParams.none(),
            requestOptions,
        )

    /**
     * A view of [ConversationServiceAsync] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ConversationServiceAsync.WithRawResponse

        /** Manage historical AI assistant conversations */
        fun insightGroups(): InsightGroupServiceAsync.WithRawResponse

        /** Manage historical AI assistant conversations */
        fun insights(): InsightServiceAsync.WithRawResponse

        /** Manage historical AI assistant conversations */
        fun messages(): MessageServiceAsync.WithRawResponse

        /** Manage historical AI assistant conversations */
        fun conversationInsights(): ConversationInsightServiceAsync.WithRawResponse

        /** Manage historical AI assistant conversations */
        fun quality(): QualityServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /ai/conversations`, but is otherwise the same as
         * [ConversationServiceAsync.create].
         */
        fun create(): CompletableFuture<HttpResponseFor<Conversation>> =
            create(ConversationCreateParams.none())

        /** @see create */
        fun create(
            params: ConversationCreateParams = ConversationCreateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Conversation>>

        /** @see create */
        fun create(
            params: ConversationCreateParams = ConversationCreateParams.none()
        ): CompletableFuture<HttpResponseFor<Conversation>> = create(params, RequestOptions.none())

        /** @see create */
        fun create(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<Conversation>> =
            create(ConversationCreateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /ai/conversations/{conversation_id}`, but is
         * otherwise the same as [ConversationServiceAsync.retrieve].
         */
        fun retrieve(
            conversationId: String
        ): CompletableFuture<HttpResponseFor<ConversationRetrieveResponse>> =
            retrieve(conversationId, ConversationRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            conversationId: String,
            params: ConversationRetrieveParams = ConversationRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ConversationRetrieveResponse>> =
            retrieve(params.toBuilder().conversationId(conversationId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            conversationId: String,
            params: ConversationRetrieveParams = ConversationRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<ConversationRetrieveResponse>> =
            retrieve(conversationId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: ConversationRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ConversationRetrieveResponse>>

        /** @see retrieve */
        fun retrieve(
            params: ConversationRetrieveParams
        ): CompletableFuture<HttpResponseFor<ConversationRetrieveResponse>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            conversationId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ConversationRetrieveResponse>> =
            retrieve(conversationId, ConversationRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `put /ai/conversations/{conversation_id}`, but is
         * otherwise the same as [ConversationServiceAsync.update].
         */
        fun update(
            conversationId: String
        ): CompletableFuture<HttpResponseFor<ConversationUpdateResponse>> =
            update(conversationId, ConversationUpdateParams.none())

        /** @see update */
        fun update(
            conversationId: String,
            params: ConversationUpdateParams = ConversationUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ConversationUpdateResponse>> =
            update(params.toBuilder().conversationId(conversationId).build(), requestOptions)

        /** @see update */
        fun update(
            conversationId: String,
            params: ConversationUpdateParams = ConversationUpdateParams.none(),
        ): CompletableFuture<HttpResponseFor<ConversationUpdateResponse>> =
            update(conversationId, params, RequestOptions.none())

        /** @see update */
        fun update(
            params: ConversationUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ConversationUpdateResponse>>

        /** @see update */
        fun update(
            params: ConversationUpdateParams
        ): CompletableFuture<HttpResponseFor<ConversationUpdateResponse>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            conversationId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ConversationUpdateResponse>> =
            update(conversationId, ConversationUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /ai/conversations`, but is otherwise the same as
         * [ConversationServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<ConversationListResponse>> =
            list(ConversationListParams.none())

        /** @see list */
        fun list(
            params: ConversationListParams = ConversationListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ConversationListResponse>>

        /** @see list */
        fun list(
            params: ConversationListParams = ConversationListParams.none()
        ): CompletableFuture<HttpResponseFor<ConversationListResponse>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<ConversationListResponse>> =
            list(ConversationListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /ai/conversations/{conversation_id}`, but is
         * otherwise the same as [ConversationServiceAsync.delete].
         */
        fun delete(conversationId: String): CompletableFuture<HttpResponse> =
            delete(conversationId, ConversationDeleteParams.none())

        /** @see delete */
        fun delete(
            conversationId: String,
            params: ConversationDeleteParams = ConversationDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            delete(params.toBuilder().conversationId(conversationId).build(), requestOptions)

        /** @see delete */
        fun delete(
            conversationId: String,
            params: ConversationDeleteParams = ConversationDeleteParams.none(),
        ): CompletableFuture<HttpResponse> = delete(conversationId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: ConversationDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /** @see delete */
        fun delete(params: ConversationDeleteParams): CompletableFuture<HttpResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            conversationId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> =
            delete(conversationId, ConversationDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /ai/conversations/{conversation_id}/message`, but
         * is otherwise the same as [ConversationServiceAsync.addMessage].
         */
        fun addMessage(
            conversationId: String,
            params: ConversationAddMessageParams,
        ): CompletableFuture<HttpResponse> =
            addMessage(conversationId, params, RequestOptions.none())

        /** @see addMessage */
        fun addMessage(
            conversationId: String,
            params: ConversationAddMessageParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            addMessage(params.toBuilder().conversationId(conversationId).build(), requestOptions)

        /** @see addMessage */
        fun addMessage(params: ConversationAddMessageParams): CompletableFuture<HttpResponse> =
            addMessage(params, RequestOptions.none())

        /** @see addMessage */
        fun addMessage(
            params: ConversationAddMessageParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /**
         * Returns a raw HTTP response for `delete
         * /ai/conversations/{conversation_id}/conversations-insights/{insight_id}`, but is
         * otherwise the same as [ConversationServiceAsync.deleteDelete].
         */
        fun deleteDelete(
            insightId: String,
            params: ConversationDeleteDeleteParams,
        ): CompletableFuture<HttpResponse> = deleteDelete(insightId, params, RequestOptions.none())

        /** @see deleteDelete */
        fun deleteDelete(
            insightId: String,
            params: ConversationDeleteDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            deleteDelete(params.toBuilder().insightId(insightId).build(), requestOptions)

        /** @see deleteDelete */
        fun deleteDelete(params: ConversationDeleteDeleteParams): CompletableFuture<HttpResponse> =
            deleteDelete(params, RequestOptions.none())

        /** @see deleteDelete */
        fun deleteDelete(
            params: ConversationDeleteDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /**
         * Returns a raw HTTP response for `get
         * /ai/conversations/{conversation_id}/conversations-insights`, but is otherwise the same as
         * [ConversationServiceAsync.retrieveConversationsInsights].
         */
        fun retrieveConversationsInsights(
            conversationId: String
        ): CompletableFuture<HttpResponseFor<ConversationRetrieveConversationsInsightsResponse>> =
            retrieveConversationsInsights(
                conversationId,
                ConversationRetrieveConversationsInsightsParams.none(),
            )

        /** @see retrieveConversationsInsights */
        fun retrieveConversationsInsights(
            conversationId: String,
            params: ConversationRetrieveConversationsInsightsParams =
                ConversationRetrieveConversationsInsightsParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ConversationRetrieveConversationsInsightsResponse>> =
            retrieveConversationsInsights(
                params.toBuilder().conversationId(conversationId).build(),
                requestOptions,
            )

        /** @see retrieveConversationsInsights */
        fun retrieveConversationsInsights(
            conversationId: String,
            params: ConversationRetrieveConversationsInsightsParams =
                ConversationRetrieveConversationsInsightsParams.none(),
        ): CompletableFuture<HttpResponseFor<ConversationRetrieveConversationsInsightsResponse>> =
            retrieveConversationsInsights(conversationId, params, RequestOptions.none())

        /** @see retrieveConversationsInsights */
        fun retrieveConversationsInsights(
            params: ConversationRetrieveConversationsInsightsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ConversationRetrieveConversationsInsightsResponse>>

        /** @see retrieveConversationsInsights */
        fun retrieveConversationsInsights(
            params: ConversationRetrieveConversationsInsightsParams
        ): CompletableFuture<HttpResponseFor<ConversationRetrieveConversationsInsightsResponse>> =
            retrieveConversationsInsights(params, RequestOptions.none())

        /** @see retrieveConversationsInsights */
        fun retrieveConversationsInsights(
            conversationId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ConversationRetrieveConversationsInsightsResponse>> =
            retrieveConversationsInsights(
                conversationId,
                ConversationRetrieveConversationsInsightsParams.none(),
                requestOptions,
            )
    }
}
