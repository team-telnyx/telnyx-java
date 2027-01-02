// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.agentrepos

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.agentrepos.webhook.WebhookCreateParams
import com.telnyx.sdk.models.agentrepos.webhook.WebhookCreateResponse
import com.telnyx.sdk.models.agentrepos.webhook.WebhookDeleteAllParams
import com.telnyx.sdk.models.agentrepos.webhook.WebhookDeliverParams
import com.telnyx.sdk.models.agentrepos.webhook.WebhookDeliverResponse
import com.telnyx.sdk.models.agentrepos.webhook.WebhookListParams
import com.telnyx.sdk.models.agentrepos.webhook.WebhookListResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Push and import events, and their signed webhook delivery. */
interface WebhookServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): WebhookServiceAsync

    /**
     * Stores where the organization wants its events sent. The url must be an absolute https URL
     * and the secret 16 to 256 characters. The secret is required on every put.
     */
    fun create(params: WebhookCreateParams): CompletableFuture<WebhookCreateResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: WebhookCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<WebhookCreateResponse>

    /**
     * Returns where the organization wants its events sent. The signing secret itself is never in
     * an answer; secret_set says that one is stored.
     */
    fun list(): CompletableFuture<WebhookListResponse> = list(WebhookListParams.none())

    /** @see list */
    fun list(
        params: WebhookListParams = WebhookListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<WebhookListResponse>

    /** @see list */
    fun list(
        params: WebhookListParams = WebhookListParams.none()
    ): CompletableFuture<WebhookListResponse> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<WebhookListResponse> =
        list(WebhookListParams.none(), requestOptions)

    /**
     * Removes the organization's webhook record. Succeeds also when there is none. Reads no request
     * body.
     */
    fun deleteAll(): CompletableFuture<Void?> = deleteAll(WebhookDeleteAllParams.none())

    /** @see deleteAll */
    fun deleteAll(
        params: WebhookDeleteAllParams = WebhookDeleteAllParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /** @see deleteAll */
    fun deleteAll(
        params: WebhookDeleteAllParams = WebhookDeleteAllParams.none()
    ): CompletableFuture<Void?> = deleteAll(params, RequestOptions.none())

    /** @see deleteAll */
    fun deleteAll(requestOptions: RequestOptions): CompletableFuture<Void?> =
        deleteAll(WebhookDeleteAllParams.none(), requestOptions)

    /**
     * Runs one delivery pass of the organization's recorded events to its webhook, at most 100
     * events. Reads no request body.
     */
    fun deliver(): CompletableFuture<WebhookDeliverResponse> = deliver(WebhookDeliverParams.none())

    /** @see deliver */
    fun deliver(
        params: WebhookDeliverParams = WebhookDeliverParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<WebhookDeliverResponse>

    /** @see deliver */
    fun deliver(
        params: WebhookDeliverParams = WebhookDeliverParams.none()
    ): CompletableFuture<WebhookDeliverResponse> = deliver(params, RequestOptions.none())

    /** @see deliver */
    fun deliver(requestOptions: RequestOptions): CompletableFuture<WebhookDeliverResponse> =
        deliver(WebhookDeliverParams.none(), requestOptions)

    /**
     * A view of [WebhookServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): WebhookServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `put /agent_repos/webhook`, but is otherwise the same as
         * [WebhookServiceAsync.create].
         */
        fun create(
            params: WebhookCreateParams
        ): CompletableFuture<HttpResponseFor<WebhookCreateResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: WebhookCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<WebhookCreateResponse>>

        /**
         * Returns a raw HTTP response for `get /agent_repos/webhook`, but is otherwise the same as
         * [WebhookServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<WebhookListResponse>> =
            list(WebhookListParams.none())

        /** @see list */
        fun list(
            params: WebhookListParams = WebhookListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<WebhookListResponse>>

        /** @see list */
        fun list(
            params: WebhookListParams = WebhookListParams.none()
        ): CompletableFuture<HttpResponseFor<WebhookListResponse>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<WebhookListResponse>> =
            list(WebhookListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /agent_repos/webhook`, but is otherwise the same
         * as [WebhookServiceAsync.deleteAll].
         */
        fun deleteAll(): CompletableFuture<HttpResponse> = deleteAll(WebhookDeleteAllParams.none())

        /** @see deleteAll */
        fun deleteAll(
            params: WebhookDeleteAllParams = WebhookDeleteAllParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /** @see deleteAll */
        fun deleteAll(
            params: WebhookDeleteAllParams = WebhookDeleteAllParams.none()
        ): CompletableFuture<HttpResponse> = deleteAll(params, RequestOptions.none())

        /** @see deleteAll */
        fun deleteAll(requestOptions: RequestOptions): CompletableFuture<HttpResponse> =
            deleteAll(WebhookDeleteAllParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /agent_repos/webhook/deliver`, but is otherwise the
         * same as [WebhookServiceAsync.deliver].
         */
        fun deliver(): CompletableFuture<HttpResponseFor<WebhookDeliverResponse>> =
            deliver(WebhookDeliverParams.none())

        /** @see deliver */
        fun deliver(
            params: WebhookDeliverParams = WebhookDeliverParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<WebhookDeliverResponse>>

        /** @see deliver */
        fun deliver(
            params: WebhookDeliverParams = WebhookDeliverParams.none()
        ): CompletableFuture<HttpResponseFor<WebhookDeliverResponse>> =
            deliver(params, RequestOptions.none())

        /** @see deliver */
        fun deliver(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<WebhookDeliverResponse>> =
            deliver(WebhookDeliverParams.none(), requestOptions)
    }
}
