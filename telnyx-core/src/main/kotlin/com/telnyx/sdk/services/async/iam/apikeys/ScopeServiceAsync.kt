// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam.apikeys

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.iam.apikeys.scopes.IamApiKeyScopeResponse
import com.telnyx.sdk.models.iam.apikeys.scopes.ScopeCreateParams
import com.telnyx.sdk.models.iam.apikeys.scopes.ScopeDeleteParams
import com.telnyx.sdk.models.iam.apikeys.scopes.ScopeListPageAsync
import com.telnyx.sdk.models.iam.apikeys.scopes.ScopeListParams
import com.telnyx.sdk.models.iam.apikeys.scopes.ScopeUpdateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Statements on one API key that narrow what it may do. */
interface ScopeServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ScopeServiceAsync

    /**
     * Adds one scope statement to an API key of any user of the organization, the owner's own keys
     * included. A scope narrows what the key may do and never adds to it. A request with the key
     * needs an allow from the user's roles and an allow from the scope, and a deny in the scope
     * refuses its actions. For the organization owner, who holds no roles, the scope alone narrows
     * the key.
     *
     * A scope statement has an effect, `allow` unless it says `deny`, and a list of actions: exact
     * action IDs, wildcards such as `number_order.*`, or `*`. Scopes apply only while the
     * organization has enabled IAM. While IAM is disabled, a scoped key does whatever its user may
     * do. A change applies to new requests within five seconds.
     *
     * Its action is `organization_api_keys.update`. The organization owner can always call this
     * endpoint. Once the organization has enabled IAM, so can a user whose roles allow the action.
     * Service account tokens get `403`.
     */
    fun create(id: String, params: ScopeCreateParams): CompletableFuture<IamApiKeyScopeResponse> =
        create(id, params, RequestOptions.none())

    /** @see create */
    fun create(
        id: String,
        params: ScopeCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamApiKeyScopeResponse> =
        create(params.toBuilder().id(id).build(), requestOptions)

    /** @see create */
    fun create(params: ScopeCreateParams): CompletableFuture<IamApiKeyScopeResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: ScopeCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamApiKeyScopeResponse>

    /**
     * Replaces a scope statement's effect and actions. Both are required. A change applies to new
     * requests within five seconds.
     *
     * Its action is `organization_api_keys.update`. The organization owner can always call this
     * endpoint. Once the organization has enabled IAM, so can a user whose roles allow the action.
     * Service account tokens get `403`.
     */
    fun update(
        scopeId: String,
        params: ScopeUpdateParams,
    ): CompletableFuture<IamApiKeyScopeResponse> = update(scopeId, params, RequestOptions.none())

    /** @see update */
    fun update(
        scopeId: String,
        params: ScopeUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamApiKeyScopeResponse> =
        update(params.toBuilder().scopeId(scopeId).build(), requestOptions)

    /** @see update */
    fun update(params: ScopeUpdateParams): CompletableFuture<IamApiKeyScopeResponse> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: ScopeUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamApiKeyScopeResponse>

    /**
     * Lists the scope statements of an API key, oldest first. A key without scope statements may do
     * everything its user may do.
     *
     * Its action is `organization_api_keys.read`. The organization owner can always call this
     * endpoint. Once the organization has enabled IAM, so can a user whose roles allow the action.
     * Service account tokens get `403`.
     */
    fun list(id: String): CompletableFuture<ScopeListPageAsync> = list(id, ScopeListParams.none())

    /** @see list */
    fun list(
        id: String,
        params: ScopeListParams = ScopeListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ScopeListPageAsync> =
        list(params.toBuilder().id(id).build(), requestOptions)

    /** @see list */
    fun list(
        id: String,
        params: ScopeListParams = ScopeListParams.none(),
    ): CompletableFuture<ScopeListPageAsync> = list(id, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: ScopeListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ScopeListPageAsync>

    /** @see list */
    fun list(params: ScopeListParams): CompletableFuture<ScopeListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(id: String, requestOptions: RequestOptions): CompletableFuture<ScopeListPageAsync> =
        list(id, ScopeListParams.none(), requestOptions)

    /**
     * Deletes one scope statement. A key left without scope statements is no longer narrowed.
     *
     * Its action is `organization_api_keys.update`. The organization owner can always call this
     * endpoint. Once the organization has enabled IAM, so can a user whose roles allow the action.
     * Service account tokens get `403`.
     */
    fun delete(
        scopeId: String,
        params: ScopeDeleteParams,
    ): CompletableFuture<IamApiKeyScopeResponse> = delete(scopeId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        scopeId: String,
        params: ScopeDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamApiKeyScopeResponse> =
        delete(params.toBuilder().scopeId(scopeId).build(), requestOptions)

    /** @see delete */
    fun delete(params: ScopeDeleteParams): CompletableFuture<IamApiKeyScopeResponse> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: ScopeDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamApiKeyScopeResponse>

    /** A view of [ScopeServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ScopeServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /iam/api_keys/{id}/scopes`, but is otherwise the
         * same as [ScopeServiceAsync.create].
         */
        fun create(
            id: String,
            params: ScopeCreateParams,
        ): CompletableFuture<HttpResponseFor<IamApiKeyScopeResponse>> =
            create(id, params, RequestOptions.none())

        /** @see create */
        fun create(
            id: String,
            params: ScopeCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamApiKeyScopeResponse>> =
            create(params.toBuilder().id(id).build(), requestOptions)

        /** @see create */
        fun create(
            params: ScopeCreateParams
        ): CompletableFuture<HttpResponseFor<IamApiKeyScopeResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: ScopeCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamApiKeyScopeResponse>>

        /**
         * Returns a raw HTTP response for `put /iam/api_keys/{id}/scopes/{scope_id}`, but is
         * otherwise the same as [ScopeServiceAsync.update].
         */
        fun update(
            scopeId: String,
            params: ScopeUpdateParams,
        ): CompletableFuture<HttpResponseFor<IamApiKeyScopeResponse>> =
            update(scopeId, params, RequestOptions.none())

        /** @see update */
        fun update(
            scopeId: String,
            params: ScopeUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamApiKeyScopeResponse>> =
            update(params.toBuilder().scopeId(scopeId).build(), requestOptions)

        /** @see update */
        fun update(
            params: ScopeUpdateParams
        ): CompletableFuture<HttpResponseFor<IamApiKeyScopeResponse>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: ScopeUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamApiKeyScopeResponse>>

        /**
         * Returns a raw HTTP response for `get /iam/api_keys/{id}/scopes`, but is otherwise the
         * same as [ScopeServiceAsync.list].
         */
        fun list(id: String): CompletableFuture<HttpResponseFor<ScopeListPageAsync>> =
            list(id, ScopeListParams.none())

        /** @see list */
        fun list(
            id: String,
            params: ScopeListParams = ScopeListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ScopeListPageAsync>> =
            list(params.toBuilder().id(id).build(), requestOptions)

        /** @see list */
        fun list(
            id: String,
            params: ScopeListParams = ScopeListParams.none(),
        ): CompletableFuture<HttpResponseFor<ScopeListPageAsync>> =
            list(id, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: ScopeListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ScopeListPageAsync>>

        /** @see list */
        fun list(params: ScopeListParams): CompletableFuture<HttpResponseFor<ScopeListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ScopeListPageAsync>> =
            list(id, ScopeListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /iam/api_keys/{id}/scopes/{scope_id}`, but is
         * otherwise the same as [ScopeServiceAsync.delete].
         */
        fun delete(
            scopeId: String,
            params: ScopeDeleteParams,
        ): CompletableFuture<HttpResponseFor<IamApiKeyScopeResponse>> =
            delete(scopeId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            scopeId: String,
            params: ScopeDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamApiKeyScopeResponse>> =
            delete(params.toBuilder().scopeId(scopeId).build(), requestOptions)

        /** @see delete */
        fun delete(
            params: ScopeDeleteParams
        ): CompletableFuture<HttpResponseFor<IamApiKeyScopeResponse>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: ScopeDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamApiKeyScopeResponse>>
    }
}
