// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.agentrepos

import com.google.errorprone.annotations.MustBeClosed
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
import java.util.function.Consumer

/** Push and import events, and their signed webhook delivery. */
interface WebhookService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): WebhookService

    /**
     * Stores where the organization wants its events sent. The url must be an absolute https URL
     * and the secret 16 to 256 characters. The secret is required on every put.
     */
    fun create(params: WebhookCreateParams): WebhookCreateResponse =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: WebhookCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): WebhookCreateResponse

    /**
     * Returns where the organization wants its events sent. The signing secret itself is never in
     * an answer; secret_set says that one is stored.
     */
    fun list(): WebhookListResponse = list(WebhookListParams.none())

    /** @see list */
    fun list(
        params: WebhookListParams = WebhookListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): WebhookListResponse

    /** @see list */
    fun list(params: WebhookListParams = WebhookListParams.none()): WebhookListResponse =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): WebhookListResponse =
        list(WebhookListParams.none(), requestOptions)

    /**
     * Removes the organization's webhook record. Succeeds also when there is none. Reads no request
     * body.
     */
    fun deleteAll() = deleteAll(WebhookDeleteAllParams.none())

    /** @see deleteAll */
    fun deleteAll(
        params: WebhookDeleteAllParams = WebhookDeleteAllParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    )

    /** @see deleteAll */
    fun deleteAll(params: WebhookDeleteAllParams = WebhookDeleteAllParams.none()) =
        deleteAll(params, RequestOptions.none())

    /** @see deleteAll */
    fun deleteAll(requestOptions: RequestOptions) =
        deleteAll(WebhookDeleteAllParams.none(), requestOptions)

    /**
     * Runs one delivery pass of the organization's recorded events to its webhook, at most 100
     * events. Reads no request body.
     */
    fun deliver(): WebhookDeliverResponse = deliver(WebhookDeliverParams.none())

    /** @see deliver */
    fun deliver(
        params: WebhookDeliverParams = WebhookDeliverParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): WebhookDeliverResponse

    /** @see deliver */
    fun deliver(
        params: WebhookDeliverParams = WebhookDeliverParams.none()
    ): WebhookDeliverResponse = deliver(params, RequestOptions.none())

    /** @see deliver */
    fun deliver(requestOptions: RequestOptions): WebhookDeliverResponse =
        deliver(WebhookDeliverParams.none(), requestOptions)

    /** A view of [WebhookService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): WebhookService.WithRawResponse

        /**
         * Returns a raw HTTP response for `put /agent_repos/webhook`, but is otherwise the same as
         * [WebhookService.create].
         */
        @MustBeClosed
        fun create(params: WebhookCreateParams): HttpResponseFor<WebhookCreateResponse> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: WebhookCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<WebhookCreateResponse>

        /**
         * Returns a raw HTTP response for `get /agent_repos/webhook`, but is otherwise the same as
         * [WebhookService.list].
         */
        @MustBeClosed
        fun list(): HttpResponseFor<WebhookListResponse> = list(WebhookListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: WebhookListParams = WebhookListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<WebhookListResponse>

        /** @see list */
        @MustBeClosed
        fun list(
            params: WebhookListParams = WebhookListParams.none()
        ): HttpResponseFor<WebhookListResponse> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<WebhookListResponse> =
            list(WebhookListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /agent_repos/webhook`, but is otherwise the same
         * as [WebhookService.deleteAll].
         */
        @MustBeClosed fun deleteAll(): HttpResponse = deleteAll(WebhookDeleteAllParams.none())

        /** @see deleteAll */
        @MustBeClosed
        fun deleteAll(
            params: WebhookDeleteAllParams = WebhookDeleteAllParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see deleteAll */
        @MustBeClosed
        fun deleteAll(
            params: WebhookDeleteAllParams = WebhookDeleteAllParams.none()
        ): HttpResponse = deleteAll(params, RequestOptions.none())

        /** @see deleteAll */
        @MustBeClosed
        fun deleteAll(requestOptions: RequestOptions): HttpResponse =
            deleteAll(WebhookDeleteAllParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /agent_repos/webhook/deliver`, but is otherwise the
         * same as [WebhookService.deliver].
         */
        @MustBeClosed
        fun deliver(): HttpResponseFor<WebhookDeliverResponse> =
            deliver(WebhookDeliverParams.none())

        /** @see deliver */
        @MustBeClosed
        fun deliver(
            params: WebhookDeliverParams = WebhookDeliverParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<WebhookDeliverResponse>

        /** @see deliver */
        @MustBeClosed
        fun deliver(
            params: WebhookDeliverParams = WebhookDeliverParams.none()
        ): HttpResponseFor<WebhookDeliverResponse> = deliver(params, RequestOptions.none())

        /** @see deliver */
        @MustBeClosed
        fun deliver(requestOptions: RequestOptions): HttpResponseFor<WebhookDeliverResponse> =
            deliver(WebhookDeliverParams.none(), requestOptions)
    }
}
