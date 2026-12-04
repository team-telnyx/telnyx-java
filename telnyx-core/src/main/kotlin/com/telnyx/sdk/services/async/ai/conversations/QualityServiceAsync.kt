// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.ai.conversations

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.ai.conversations.quality.QualityGetParams
import com.telnyx.sdk.models.ai.conversations.quality.QualityGetResponse
import com.telnyx.sdk.models.ai.conversations.quality.QualityListPageAsync
import com.telnyx.sdk.models.ai.conversations.quality.QualityListParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Manage historical AI assistant conversations */
interface QualityServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): QualityServiceAsync

    /**
     * List per-call quality records of AI Assistant voice calls, newest call first, filtered by
     * assistant, assistant version and the time the call ended. See
     * [Call quality signals](https://developers.telnyx.com/docs/inference/ai-insights/call-quality)
     * for definitions.
     */
    fun list(): CompletableFuture<QualityListPageAsync> = list(QualityListParams.none())

    /** @see list */
    fun list(
        params: QualityListParams = QualityListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<QualityListPageAsync>

    /** @see list */
    fun list(
        params: QualityListParams = QualityListParams.none()
    ): CompletableFuture<QualityListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<QualityListPageAsync> =
        list(QualityListParams.none(), requestOptions)

    /**
     * Retrieve the per-call quality record of an AI Assistant voice call. See
     * [Call quality signals](https://developers.telnyx.com/docs/inference/ai-insights/call-quality)
     * for definitions.
     */
    fun get(conversationId: String): CompletableFuture<QualityGetResponse> =
        get(conversationId, QualityGetParams.none())

    /** @see get */
    fun get(
        conversationId: String,
        params: QualityGetParams = QualityGetParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<QualityGetResponse> =
        get(params.toBuilder().conversationId(conversationId).build(), requestOptions)

    /** @see get */
    fun get(
        conversationId: String,
        params: QualityGetParams = QualityGetParams.none(),
    ): CompletableFuture<QualityGetResponse> = get(conversationId, params, RequestOptions.none())

    /** @see get */
    fun get(
        params: QualityGetParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<QualityGetResponse>

    /** @see get */
    fun get(params: QualityGetParams): CompletableFuture<QualityGetResponse> =
        get(params, RequestOptions.none())

    /** @see get */
    fun get(
        conversationId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<QualityGetResponse> =
        get(conversationId, QualityGetParams.none(), requestOptions)

    /**
     * A view of [QualityServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): QualityServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /ai/conversations/quality`, but is otherwise the
         * same as [QualityServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<QualityListPageAsync>> =
            list(QualityListParams.none())

        /** @see list */
        fun list(
            params: QualityListParams = QualityListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<QualityListPageAsync>>

        /** @see list */
        fun list(
            params: QualityListParams = QualityListParams.none()
        ): CompletableFuture<HttpResponseFor<QualityListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<QualityListPageAsync>> =
            list(QualityListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /ai/conversations/{conversation_id}/quality`, but is
         * otherwise the same as [QualityServiceAsync.get].
         */
        fun get(conversationId: String): CompletableFuture<HttpResponseFor<QualityGetResponse>> =
            get(conversationId, QualityGetParams.none())

        /** @see get */
        fun get(
            conversationId: String,
            params: QualityGetParams = QualityGetParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<QualityGetResponse>> =
            get(params.toBuilder().conversationId(conversationId).build(), requestOptions)

        /** @see get */
        fun get(
            conversationId: String,
            params: QualityGetParams = QualityGetParams.none(),
        ): CompletableFuture<HttpResponseFor<QualityGetResponse>> =
            get(conversationId, params, RequestOptions.none())

        /** @see get */
        fun get(
            params: QualityGetParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<QualityGetResponse>>

        /** @see get */
        fun get(params: QualityGetParams): CompletableFuture<HttpResponseFor<QualityGetResponse>> =
            get(params, RequestOptions.none())

        /** @see get */
        fun get(
            conversationId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<QualityGetResponse>> =
            get(conversationId, QualityGetParams.none(), requestOptions)
    }
}
