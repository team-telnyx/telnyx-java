// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.agentrepos.namespaces

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.agentrepos.namespaces.tokens.TokenCreateParams
import com.telnyx.sdk.models.agentrepos.namespaces.tokens.TokenCreateResponse
import com.telnyx.sdk.models.agentrepos.namespaces.tokens.TokenDeleteParams
import com.telnyx.sdk.models.agentrepos.namespaces.tokens.TokenDeleteResponse
import java.util.function.Consumer

/** Per-repository Git credentials. */
interface TokenService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): TokenService

    /**
     * Mints a token for one repository. The plaintext token is shown once, in this answer, and only
     * its digest is stored. A token without an explicit scope defaults to write and one without an
     * explicit ttl defaults to 86400 seconds; ttl must be between 60 seconds and one year.
     */
    fun create(namespace: String, params: TokenCreateParams): TokenCreateResponse =
        create(namespace, params, RequestOptions.none())

    /** @see create */
    fun create(
        namespace: String,
        params: TokenCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TokenCreateResponse = create(params.toBuilder().namespace(namespace).build(), requestOptions)

    /** @see create */
    fun create(params: TokenCreateParams): TokenCreateResponse =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: TokenCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TokenCreateResponse

    /**
     * Revokes the token with this id. The token is identified by id alone; the namespace in the
     * path is not checked against the token record.
     */
    fun delete(id: String, params: TokenDeleteParams): TokenDeleteResponse =
        delete(id, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        id: String,
        params: TokenDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TokenDeleteResponse = delete(params.toBuilder().id(id).build(), requestOptions)

    /** @see delete */
    fun delete(params: TokenDeleteParams): TokenDeleteResponse =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: TokenDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TokenDeleteResponse

    /** A view of [TokenService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): TokenService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /agent_repos/namespaces/{namespace}/tokens`, but is
         * otherwise the same as [TokenService.create].
         */
        @MustBeClosed
        fun create(
            namespace: String,
            params: TokenCreateParams,
        ): HttpResponseFor<TokenCreateResponse> = create(namespace, params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            namespace: String,
            params: TokenCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TokenCreateResponse> =
            create(params.toBuilder().namespace(namespace).build(), requestOptions)

        /** @see create */
        @MustBeClosed
        fun create(params: TokenCreateParams): HttpResponseFor<TokenCreateResponse> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: TokenCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TokenCreateResponse>

        /**
         * Returns a raw HTTP response for `delete /agent_repos/namespaces/{namespace}/tokens/{id}`,
         * but is otherwise the same as [TokenService.delete].
         */
        @MustBeClosed
        fun delete(id: String, params: TokenDeleteParams): HttpResponseFor<TokenDeleteResponse> =
            delete(id, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            id: String,
            params: TokenDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TokenDeleteResponse> =
            delete(params.toBuilder().id(id).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(params: TokenDeleteParams): HttpResponseFor<TokenDeleteResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: TokenDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TokenDeleteResponse>
    }
}
