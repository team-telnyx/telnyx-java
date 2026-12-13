// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.iam.apikeys.ApiKeyDeleteParams
import com.telnyx.sdk.models.iam.apikeys.ApiKeyListPageAsync
import com.telnyx.sdk.models.iam.apikeys.ApiKeyListParams
import com.telnyx.sdk.models.iam.apikeys.IamApiKeyResponse
import com.telnyx.sdk.services.async.iam.apikeys.ActionServiceAsync
import com.telnyx.sdk.services.async.iam.apikeys.ScopeServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** The API keys of every user of the organization, the owner's included. */
interface ApiKeyServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ApiKeyServiceAsync

    /** The API keys of every user of the organization, the owner's included. */
    fun actions(): ActionServiceAsync

    /** Statements on one API key that narrow what it may do. */
    fun scopes(): ScopeServiceAsync

    /**
     * Lists the API keys of every user of the organization, the owner's included, newest first,
     * with each key's user, status, and when it was last used. Deleted keys and the keys of blocked
     * users are not listed. API keys are created in Mission Control Portal or at `POST
     * /v2/api_keys`, and a key's value is never returned here.
     *
     * Its action is `organization_api_keys.read`. The organization owner can always call this
     * endpoint. Once the organization has enabled IAM, so can a user whose roles allow the action.
     * Service account tokens get `403`.
     */
    fun list(): CompletableFuture<ApiKeyListPageAsync> = list(ApiKeyListParams.none())

    /** @see list */
    fun list(
        params: ApiKeyListParams = ApiKeyListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ApiKeyListPageAsync>

    /** @see list */
    fun list(
        params: ApiKeyListParams = ApiKeyListParams.none()
    ): CompletableFuture<ApiKeyListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<ApiKeyListPageAsync> =
        list(ApiKeyListParams.none(), requestOptions)

    /**
     * Deletes an API key of any user of the organization, which revokes it for good. The response
     * shows the key as it was just before the deletion.
     *
     * Its action is `organization_api_keys.delete`. The organization owner can always call this
     * endpoint. Once the organization has enabled IAM, so can a user whose roles allow the action.
     * Service account tokens get `403`.
     */
    fun delete(id: String): CompletableFuture<IamApiKeyResponse> =
        delete(id, ApiKeyDeleteParams.none())

    /** @see delete */
    fun delete(
        id: String,
        params: ApiKeyDeleteParams = ApiKeyDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamApiKeyResponse> =
        delete(params.toBuilder().id(id).build(), requestOptions)

    /** @see delete */
    fun delete(
        id: String,
        params: ApiKeyDeleteParams = ApiKeyDeleteParams.none(),
    ): CompletableFuture<IamApiKeyResponse> = delete(id, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: ApiKeyDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamApiKeyResponse>

    /** @see delete */
    fun delete(params: ApiKeyDeleteParams): CompletableFuture<IamApiKeyResponse> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(id: String, requestOptions: RequestOptions): CompletableFuture<IamApiKeyResponse> =
        delete(id, ApiKeyDeleteParams.none(), requestOptions)

    /**
     * A view of [ApiKeyServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ApiKeyServiceAsync.WithRawResponse

        /** The API keys of every user of the organization, the owner's included. */
        fun actions(): ActionServiceAsync.WithRawResponse

        /** Statements on one API key that narrow what it may do. */
        fun scopes(): ScopeServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /iam/api_keys`, but is otherwise the same as
         * [ApiKeyServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<ApiKeyListPageAsync>> =
            list(ApiKeyListParams.none())

        /** @see list */
        fun list(
            params: ApiKeyListParams = ApiKeyListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ApiKeyListPageAsync>>

        /** @see list */
        fun list(
            params: ApiKeyListParams = ApiKeyListParams.none()
        ): CompletableFuture<HttpResponseFor<ApiKeyListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<ApiKeyListPageAsync>> =
            list(ApiKeyListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /iam/api_keys/{id}`, but is otherwise the same as
         * [ApiKeyServiceAsync.delete].
         */
        fun delete(id: String): CompletableFuture<HttpResponseFor<IamApiKeyResponse>> =
            delete(id, ApiKeyDeleteParams.none())

        /** @see delete */
        fun delete(
            id: String,
            params: ApiKeyDeleteParams = ApiKeyDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamApiKeyResponse>> =
            delete(params.toBuilder().id(id).build(), requestOptions)

        /** @see delete */
        fun delete(
            id: String,
            params: ApiKeyDeleteParams = ApiKeyDeleteParams.none(),
        ): CompletableFuture<HttpResponseFor<IamApiKeyResponse>> =
            delete(id, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: ApiKeyDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamApiKeyResponse>>

        /** @see delete */
        fun delete(
            params: ApiKeyDeleteParams
        ): CompletableFuture<HttpResponseFor<IamApiKeyResponse>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<IamApiKeyResponse>> =
            delete(id, ApiKeyDeleteParams.none(), requestOptions)
    }
}
