// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.sttintegrations.CommunitySttEngine
import com.telnyx.sdk.models.sttintegrations.SttIntegrationCreateParams
import com.telnyx.sdk.models.sttintegrations.SttIntegrationDeleteParams
import com.telnyx.sdk.models.sttintegrations.SttIntegrationDisableParams
import com.telnyx.sdk.models.sttintegrations.SttIntegrationEnableParams
import com.telnyx.sdk.models.sttintegrations.SttIntegrationListParams
import com.telnyx.sdk.models.sttintegrations.SttIntegrationListResponse
import com.telnyx.sdk.models.sttintegrations.SttIntegrationReplaceParams
import com.telnyx.sdk.models.sttintegrations.SttIntegrationRetrieveDiscoverableParams
import com.telnyx.sdk.models.sttintegrations.SttIntegrationRetrieveDiscoverableResponse
import com.telnyx.sdk.models.sttintegrations.SttIntegrationRetrieveParams
import com.telnyx.sdk.models.sttintegrations.SttIntegrationUpdateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/**
 * Register and manage speech-to-text (STT) engines you publish, and find the public engines other
 * organizations published, so an AI Assistant, TeXML, Call Control or a WebSocket session can
 * transcribe with one, using your own key for it, instead of a Telnyx-integrated vendor.
 */
interface SttIntegrationServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): SttIntegrationServiceAsync

    /**
     * Register a WebSocket speech-to-text engine. The engine starts at `status: draft` and cannot
     * serve other organizations' traffic until an admin approves it (your own organization can try
     * it with its own key meanwhile). It is `visibility: private` unless you set `public`: a
     * private engine can be used only by your organization, a public one by any organization once
     * it is `active`. See the [Community STT engines guide](/docs/voice/stt/community-engines) for
     * the full review flow.
     *
     * `websocket_url` must be `wss://` with a real host; a plain `ws://` URL is rejected, and so is
     * a credential embedded in it. Callers bring their own key for your engine: Telnyx stores none,
     * so there is nothing to register here. The engine needs at least one `models` entry.
     */
    fun create(params: SttIntegrationCreateParams): CompletableFuture<CommunitySttEngine> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: SttIntegrationCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CommunitySttEngine>

    /** Retrieve one of your own community STT engines by ID. */
    fun retrieve(id: String): CompletableFuture<CommunitySttEngine> =
        retrieve(id, SttIntegrationRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: SttIntegrationRetrieveParams = SttIntegrationRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CommunitySttEngine> =
        retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: SttIntegrationRetrieveParams = SttIntegrationRetrieveParams.none(),
    ): CompletableFuture<CommunitySttEngine> = retrieve(id, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: SttIntegrationRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CommunitySttEngine>

    /** @see retrieve */
    fun retrieve(params: SttIntegrationRetrieveParams): CompletableFuture<CommunitySttEngine> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<CommunitySttEngine> =
        retrieve(id, SttIntegrationRetrieveParams.none(), requestOptions)

    /**
     * Update one of your own community STT engines. `PATCH` behaves the same as `PUT`: only the
     * fields you send are changed. `name` cannot be changed after creation: it may be sent only if
     * it equals the engine's current name, otherwise the request is rejected with a `422`. Changing
     * `websocket_url`, any `supported_*` field, `models` (including any model's
     * `supported_languages`), `default_model`, or narrowing-to-public `visibility` invalidates an
     * existing approval — the engine returns to `review_status: null` and must be re-reviewed,
     * since what was approved is no longer what's being served.
     */
    fun update(
        id: String,
        params: SttIntegrationUpdateParams,
    ): CompletableFuture<CommunitySttEngine> = update(id, params, RequestOptions.none())

    /** @see update */
    fun update(
        id: String,
        params: SttIntegrationUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CommunitySttEngine> =
        update(params.toBuilder().id(id).build(), requestOptions)

    /** @see update */
    fun update(params: SttIntegrationUpdateParams): CompletableFuture<CommunitySttEngine> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: SttIntegrationUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CommunitySttEngine>

    /**
     * List every community STT engine your organization has registered, at any status or
     * visibility. Use `GET /stt_integrations/discoverable` instead to also see other organizations'
     * public, active engines.
     */
    fun list(): CompletableFuture<SttIntegrationListResponse> =
        list(SttIntegrationListParams.none())

    /** @see list */
    fun list(
        params: SttIntegrationListParams = SttIntegrationListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SttIntegrationListResponse>

    /** @see list */
    fun list(
        params: SttIntegrationListParams = SttIntegrationListParams.none()
    ): CompletableFuture<SttIntegrationListResponse> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<SttIntegrationListResponse> =
        list(SttIntegrationListParams.none(), requestOptions)

    /**
     * Delete one of your own community STT engines. The engine disappears from every listing and
     * lookup and can no longer serve traffic, but its `name` stays reserved for your organization:
     * no other organization can register it, and you can register it again later. An assistant or
     * call still configured with that engine name cannot use it until an engine with that name
     * exists again.
     */
    fun delete(id: String): CompletableFuture<Void?> = delete(id, SttIntegrationDeleteParams.none())

    /** @see delete */
    fun delete(
        id: String,
        params: SttIntegrationDeleteParams = SttIntegrationDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> = delete(params.toBuilder().id(id).build(), requestOptions)

    /** @see delete */
    fun delete(
        id: String,
        params: SttIntegrationDeleteParams = SttIntegrationDeleteParams.none(),
    ): CompletableFuture<Void?> = delete(id, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: SttIntegrationDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /** @see delete */
    fun delete(params: SttIntegrationDeleteParams): CompletableFuture<Void?> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(id: String, requestOptions: RequestOptions): CompletableFuture<Void?> =
        delete(id, SttIntegrationDeleteParams.none(), requestOptions)

    /**
     * Pause an `active` engine so it stops serving traffic, without deleting it. Owner-initiated
     * and owner-reversible via `enable`. Only an `active` engine can be disabled. While an engine
     * is disabled, no organization can use it, including other organizations if it is `public`.
     */
    fun disable(id: String): CompletableFuture<CommunitySttEngine> =
        disable(id, SttIntegrationDisableParams.none())

    /** @see disable */
    fun disable(
        id: String,
        params: SttIntegrationDisableParams = SttIntegrationDisableParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CommunitySttEngine> =
        disable(params.toBuilder().id(id).build(), requestOptions)

    /** @see disable */
    fun disable(
        id: String,
        params: SttIntegrationDisableParams = SttIntegrationDisableParams.none(),
    ): CompletableFuture<CommunitySttEngine> = disable(id, params, RequestOptions.none())

    /** @see disable */
    fun disable(
        params: SttIntegrationDisableParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CommunitySttEngine>

    /** @see disable */
    fun disable(params: SttIntegrationDisableParams): CompletableFuture<CommunitySttEngine> =
        disable(params, RequestOptions.none())

    /** @see disable */
    fun disable(id: String, requestOptions: RequestOptions): CompletableFuture<CommunitySttEngine> =
        disable(id, SttIntegrationDisableParams.none(), requestOptions)

    /**
     * Resume a `disabled` engine. Only a `disabled` engine can be enabled — this cannot clear a
     * Telnyx-initiated `suspended` status (an SLA or abuse action). Contact support if your engine
     * is suspended.
     */
    fun enable(id: String): CompletableFuture<CommunitySttEngine> =
        enable(id, SttIntegrationEnableParams.none())

    /** @see enable */
    fun enable(
        id: String,
        params: SttIntegrationEnableParams = SttIntegrationEnableParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CommunitySttEngine> =
        enable(params.toBuilder().id(id).build(), requestOptions)

    /** @see enable */
    fun enable(
        id: String,
        params: SttIntegrationEnableParams = SttIntegrationEnableParams.none(),
    ): CompletableFuture<CommunitySttEngine> = enable(id, params, RequestOptions.none())

    /** @see enable */
    fun enable(
        params: SttIntegrationEnableParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CommunitySttEngine>

    /** @see enable */
    fun enable(params: SttIntegrationEnableParams): CompletableFuture<CommunitySttEngine> =
        enable(params, RequestOptions.none())

    /** @see enable */
    fun enable(id: String, requestOptions: RequestOptions): CompletableFuture<CommunitySttEngine> =
        enable(id, SttIntegrationEnableParams.none(), requestOptions)

    /**
     * Update one of your own community STT engines. Only the fields you send are changed. `name`
     * cannot be changed after creation: it may be sent only if it equals the engine's current name,
     * otherwise the request is rejected with a `422`. Changing `websocket_url`, any `supported_*`
     * field, `models` (including any model's `supported_languages`), `default_model`, or
     * narrowing-to-public `visibility` invalidates an existing approval — the engine returns to
     * `review_status: null` and must be re-reviewed, since what was approved is no longer what's
     * being served.
     */
    fun replace(
        id: String,
        params: SttIntegrationReplaceParams,
    ): CompletableFuture<CommunitySttEngine> = replace(id, params, RequestOptions.none())

    /** @see replace */
    fun replace(
        id: String,
        params: SttIntegrationReplaceParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CommunitySttEngine> =
        replace(params.toBuilder().id(id).build(), requestOptions)

    /** @see replace */
    fun replace(params: SttIntegrationReplaceParams): CompletableFuture<CommunitySttEngine> =
        replace(params, RequestOptions.none())

    /** @see replace */
    fun replace(
        params: SttIntegrationReplaceParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CommunitySttEngine>

    /**
     * List every engine you own (any status or visibility), plus every other organization's engine
     * that is `visibility: public` and `status: active`. Each entry is redacted to the fields
     * needed to reference the engine — no owner identifiers, contact details or review-workflow
     * detail, even for your own rows. A row with `status: active` can be used: set
     * `transcription.model` to the row's `name`, or to `<name>/<model>` for one of its models, and
     * `transcription.api_key_ref` to your own key for the engine (see its `documentation_url`).
     * Your own `draft` engine can be tried by your organization only; your `disabled` and
     * `suspended` engines are listed too, but cannot serve traffic. Using another organization's
     * engine sends your callers' audio to the publisher's server, so check its
     * `data_retention_policy_url` first. The publisher can withdraw a public engine at any time (by
     * making it private, disabling or deleting it), after which calls that name it stop
     * transcribing with it.
     */
    fun retrieveDiscoverable(): CompletableFuture<SttIntegrationRetrieveDiscoverableResponse> =
        retrieveDiscoverable(SttIntegrationRetrieveDiscoverableParams.none())

    /** @see retrieveDiscoverable */
    fun retrieveDiscoverable(
        params: SttIntegrationRetrieveDiscoverableParams =
            SttIntegrationRetrieveDiscoverableParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SttIntegrationRetrieveDiscoverableResponse>

    /** @see retrieveDiscoverable */
    fun retrieveDiscoverable(
        params: SttIntegrationRetrieveDiscoverableParams =
            SttIntegrationRetrieveDiscoverableParams.none()
    ): CompletableFuture<SttIntegrationRetrieveDiscoverableResponse> =
        retrieveDiscoverable(params, RequestOptions.none())

    /** @see retrieveDiscoverable */
    fun retrieveDiscoverable(
        requestOptions: RequestOptions
    ): CompletableFuture<SttIntegrationRetrieveDiscoverableResponse> =
        retrieveDiscoverable(SttIntegrationRetrieveDiscoverableParams.none(), requestOptions)

    /**
     * A view of [SttIntegrationServiceAsync] that provides access to raw HTTP responses for each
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
        ): SttIntegrationServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /stt_integrations`, but is otherwise the same as
         * [SttIntegrationServiceAsync.create].
         */
        fun create(
            params: SttIntegrationCreateParams
        ): CompletableFuture<HttpResponseFor<CommunitySttEngine>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: SttIntegrationCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CommunitySttEngine>>

        /**
         * Returns a raw HTTP response for `get /stt_integrations/{id}`, but is otherwise the same
         * as [SttIntegrationServiceAsync.retrieve].
         */
        fun retrieve(id: String): CompletableFuture<HttpResponseFor<CommunitySttEngine>> =
            retrieve(id, SttIntegrationRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: SttIntegrationRetrieveParams = SttIntegrationRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CommunitySttEngine>> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: SttIntegrationRetrieveParams = SttIntegrationRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<CommunitySttEngine>> =
            retrieve(id, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: SttIntegrationRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CommunitySttEngine>>

        /** @see retrieve */
        fun retrieve(
            params: SttIntegrationRetrieveParams
        ): CompletableFuture<HttpResponseFor<CommunitySttEngine>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CommunitySttEngine>> =
            retrieve(id, SttIntegrationRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /stt_integrations/{id}`, but is otherwise the same
         * as [SttIntegrationServiceAsync.update].
         */
        fun update(
            id: String,
            params: SttIntegrationUpdateParams,
        ): CompletableFuture<HttpResponseFor<CommunitySttEngine>> =
            update(id, params, RequestOptions.none())

        /** @see update */
        fun update(
            id: String,
            params: SttIntegrationUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CommunitySttEngine>> =
            update(params.toBuilder().id(id).build(), requestOptions)

        /** @see update */
        fun update(
            params: SttIntegrationUpdateParams
        ): CompletableFuture<HttpResponseFor<CommunitySttEngine>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: SttIntegrationUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CommunitySttEngine>>

        /**
         * Returns a raw HTTP response for `get /stt_integrations`, but is otherwise the same as
         * [SttIntegrationServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<SttIntegrationListResponse>> =
            list(SttIntegrationListParams.none())

        /** @see list */
        fun list(
            params: SttIntegrationListParams = SttIntegrationListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SttIntegrationListResponse>>

        /** @see list */
        fun list(
            params: SttIntegrationListParams = SttIntegrationListParams.none()
        ): CompletableFuture<HttpResponseFor<SttIntegrationListResponse>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<SttIntegrationListResponse>> =
            list(SttIntegrationListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /stt_integrations/{id}`, but is otherwise the
         * same as [SttIntegrationServiceAsync.delete].
         */
        fun delete(id: String): CompletableFuture<HttpResponse> =
            delete(id, SttIntegrationDeleteParams.none())

        /** @see delete */
        fun delete(
            id: String,
            params: SttIntegrationDeleteParams = SttIntegrationDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            delete(params.toBuilder().id(id).build(), requestOptions)

        /** @see delete */
        fun delete(
            id: String,
            params: SttIntegrationDeleteParams = SttIntegrationDeleteParams.none(),
        ): CompletableFuture<HttpResponse> = delete(id, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: SttIntegrationDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /** @see delete */
        fun delete(params: SttIntegrationDeleteParams): CompletableFuture<HttpResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(id: String, requestOptions: RequestOptions): CompletableFuture<HttpResponse> =
            delete(id, SttIntegrationDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /stt_integrations/{id}/disable`, but is otherwise
         * the same as [SttIntegrationServiceAsync.disable].
         */
        fun disable(id: String): CompletableFuture<HttpResponseFor<CommunitySttEngine>> =
            disable(id, SttIntegrationDisableParams.none())

        /** @see disable */
        fun disable(
            id: String,
            params: SttIntegrationDisableParams = SttIntegrationDisableParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CommunitySttEngine>> =
            disable(params.toBuilder().id(id).build(), requestOptions)

        /** @see disable */
        fun disable(
            id: String,
            params: SttIntegrationDisableParams = SttIntegrationDisableParams.none(),
        ): CompletableFuture<HttpResponseFor<CommunitySttEngine>> =
            disable(id, params, RequestOptions.none())

        /** @see disable */
        fun disable(
            params: SttIntegrationDisableParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CommunitySttEngine>>

        /** @see disable */
        fun disable(
            params: SttIntegrationDisableParams
        ): CompletableFuture<HttpResponseFor<CommunitySttEngine>> =
            disable(params, RequestOptions.none())

        /** @see disable */
        fun disable(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CommunitySttEngine>> =
            disable(id, SttIntegrationDisableParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /stt_integrations/{id}/enable`, but is otherwise
         * the same as [SttIntegrationServiceAsync.enable].
         */
        fun enable(id: String): CompletableFuture<HttpResponseFor<CommunitySttEngine>> =
            enable(id, SttIntegrationEnableParams.none())

        /** @see enable */
        fun enable(
            id: String,
            params: SttIntegrationEnableParams = SttIntegrationEnableParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CommunitySttEngine>> =
            enable(params.toBuilder().id(id).build(), requestOptions)

        /** @see enable */
        fun enable(
            id: String,
            params: SttIntegrationEnableParams = SttIntegrationEnableParams.none(),
        ): CompletableFuture<HttpResponseFor<CommunitySttEngine>> =
            enable(id, params, RequestOptions.none())

        /** @see enable */
        fun enable(
            params: SttIntegrationEnableParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CommunitySttEngine>>

        /** @see enable */
        fun enable(
            params: SttIntegrationEnableParams
        ): CompletableFuture<HttpResponseFor<CommunitySttEngine>> =
            enable(params, RequestOptions.none())

        /** @see enable */
        fun enable(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CommunitySttEngine>> =
            enable(id, SttIntegrationEnableParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `put /stt_integrations/{id}`, but is otherwise the same
         * as [SttIntegrationServiceAsync.replace].
         */
        fun replace(
            id: String,
            params: SttIntegrationReplaceParams,
        ): CompletableFuture<HttpResponseFor<CommunitySttEngine>> =
            replace(id, params, RequestOptions.none())

        /** @see replace */
        fun replace(
            id: String,
            params: SttIntegrationReplaceParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CommunitySttEngine>> =
            replace(params.toBuilder().id(id).build(), requestOptions)

        /** @see replace */
        fun replace(
            params: SttIntegrationReplaceParams
        ): CompletableFuture<HttpResponseFor<CommunitySttEngine>> =
            replace(params, RequestOptions.none())

        /** @see replace */
        fun replace(
            params: SttIntegrationReplaceParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CommunitySttEngine>>

        /**
         * Returns a raw HTTP response for `get /stt_integrations/discoverable`, but is otherwise
         * the same as [SttIntegrationServiceAsync.retrieveDiscoverable].
         */
        fun retrieveDiscoverable():
            CompletableFuture<HttpResponseFor<SttIntegrationRetrieveDiscoverableResponse>> =
            retrieveDiscoverable(SttIntegrationRetrieveDiscoverableParams.none())

        /** @see retrieveDiscoverable */
        fun retrieveDiscoverable(
            params: SttIntegrationRetrieveDiscoverableParams =
                SttIntegrationRetrieveDiscoverableParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SttIntegrationRetrieveDiscoverableResponse>>

        /** @see retrieveDiscoverable */
        fun retrieveDiscoverable(
            params: SttIntegrationRetrieveDiscoverableParams =
                SttIntegrationRetrieveDiscoverableParams.none()
        ): CompletableFuture<HttpResponseFor<SttIntegrationRetrieveDiscoverableResponse>> =
            retrieveDiscoverable(params, RequestOptions.none())

        /** @see retrieveDiscoverable */
        fun retrieveDiscoverable(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<SttIntegrationRetrieveDiscoverableResponse>> =
            retrieveDiscoverable(SttIntegrationRetrieveDiscoverableParams.none(), requestOptions)
    }
}
