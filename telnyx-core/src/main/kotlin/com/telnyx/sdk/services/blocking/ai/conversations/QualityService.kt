// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.ai.conversations

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.ai.conversations.quality.QualityGetParams
import com.telnyx.sdk.models.ai.conversations.quality.QualityGetResponse
import com.telnyx.sdk.models.ai.conversations.quality.QualityListPage
import com.telnyx.sdk.models.ai.conversations.quality.QualityListParams
import java.util.function.Consumer

/** Manage historical AI assistant conversations */
interface QualityService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): QualityService

    /**
     * List per-call quality records of AI Assistant voice calls, newest call first, filtered by
     * assistant, assistant version and the time the call ended. See
     * [Call quality signals](https://developers.telnyx.com/docs/inference/ai-insights/call-quality)
     * for definitions.
     */
    fun list(): QualityListPage = list(QualityListParams.none())

    /** @see list */
    fun list(
        params: QualityListParams = QualityListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): QualityListPage

    /** @see list */
    fun list(params: QualityListParams = QualityListParams.none()): QualityListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): QualityListPage =
        list(QualityListParams.none(), requestOptions)

    /**
     * Retrieve the per-call quality record of an AI Assistant voice call. See
     * [Call quality signals](https://developers.telnyx.com/docs/inference/ai-insights/call-quality)
     * for definitions.
     */
    fun get(conversationId: String): QualityGetResponse =
        get(conversationId, QualityGetParams.none())

    /** @see get */
    fun get(
        conversationId: String,
        params: QualityGetParams = QualityGetParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): QualityGetResponse =
        get(params.toBuilder().conversationId(conversationId).build(), requestOptions)

    /** @see get */
    fun get(
        conversationId: String,
        params: QualityGetParams = QualityGetParams.none(),
    ): QualityGetResponse = get(conversationId, params, RequestOptions.none())

    /** @see get */
    fun get(
        params: QualityGetParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): QualityGetResponse

    /** @see get */
    fun get(params: QualityGetParams): QualityGetResponse = get(params, RequestOptions.none())

    /** @see get */
    fun get(conversationId: String, requestOptions: RequestOptions): QualityGetResponse =
        get(conversationId, QualityGetParams.none(), requestOptions)

    /** A view of [QualityService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): QualityService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /ai/conversations/quality`, but is otherwise the
         * same as [QualityService.list].
         */
        @MustBeClosed fun list(): HttpResponseFor<QualityListPage> = list(QualityListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: QualityListParams = QualityListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<QualityListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            params: QualityListParams = QualityListParams.none()
        ): HttpResponseFor<QualityListPage> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<QualityListPage> =
            list(QualityListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /ai/conversations/{conversation_id}/quality`, but is
         * otherwise the same as [QualityService.get].
         */
        @MustBeClosed
        fun get(conversationId: String): HttpResponseFor<QualityGetResponse> =
            get(conversationId, QualityGetParams.none())

        /** @see get */
        @MustBeClosed
        fun get(
            conversationId: String,
            params: QualityGetParams = QualityGetParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<QualityGetResponse> =
            get(params.toBuilder().conversationId(conversationId).build(), requestOptions)

        /** @see get */
        @MustBeClosed
        fun get(
            conversationId: String,
            params: QualityGetParams = QualityGetParams.none(),
        ): HttpResponseFor<QualityGetResponse> = get(conversationId, params, RequestOptions.none())

        /** @see get */
        @MustBeClosed
        fun get(
            params: QualityGetParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<QualityGetResponse>

        /** @see get */
        @MustBeClosed
        fun get(params: QualityGetParams): HttpResponseFor<QualityGetResponse> =
            get(params, RequestOptions.none())

        /** @see get */
        @MustBeClosed
        fun get(
            conversationId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<QualityGetResponse> =
            get(conversationId, QualityGetParams.none(), requestOptions)
    }
}
