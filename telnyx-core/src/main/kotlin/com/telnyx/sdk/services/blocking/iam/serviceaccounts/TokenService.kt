// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.iam.serviceaccounts

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.IamServiceAccountTokenResponse
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.TokenCreateParams
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.TokenCreateResponse
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.TokenDeleteParams
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.TokenListPage
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.TokenListParams
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.TokenRetrieveParams
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.TokenUpdateParams
import com.telnyx.sdk.services.blocking.iam.serviceaccounts.tokens.ActionService
import java.util.function.Consumer

/** The credentials a service account authenticates with. */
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

    /** The credentials a service account authenticates with. */
    fun actions(): ActionService

    /**
     * Creates a token for an active service account and returns its value in `token`. The value is
     * shown only in this response, so store it when it is created. The workload sends it as
     * `Authorization: Bearer <token>`. Once the organization has enabled IAM, the service account's
     * roles decide each request it sends. A token without `expires_at` never expires.
     *
     * This endpoint takes an API key or a Mission Control Portal session, not an OAuth access
     * token.
     *
     * Its action is `service_account_tokens.create`. The organization owner can always call this
     * endpoint. Once the organization has enabled IAM, so can a user whose roles allow the action.
     * Service account tokens get `403`.
     */
    fun create(id: String, params: TokenCreateParams): TokenCreateResponse =
        create(id, params, RequestOptions.none())

    /** @see create */
    fun create(
        id: String,
        params: TokenCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TokenCreateResponse = create(params.toBuilder().id(id).build(), requestOptions)

    /** @see create */
    fun create(params: TokenCreateParams): TokenCreateResponse =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: TokenCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TokenCreateResponse

    /**
     * Returns one token of a service account, without its value.
     *
     * Its action is `service_account_tokens.read`. The organization owner can always call this
     * endpoint. Once the organization has enabled IAM, so can a user whose roles allow the action.
     * Service account tokens get `403`.
     */
    fun retrieve(tokenId: String, params: TokenRetrieveParams): IamServiceAccountTokenResponse =
        retrieve(tokenId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        tokenId: String,
        params: TokenRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamServiceAccountTokenResponse =
        retrieve(params.toBuilder().tokenId(tokenId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(params: TokenRetrieveParams): IamServiceAccountTokenResponse =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: TokenRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamServiceAccountTokenResponse

    /**
     * Changes a token's name, its tags, or both. A field left out keeps its value. The service
     * account must be active.
     *
     * Its action is `service_account_tokens.update`. The organization owner can always call this
     * endpoint. Once the organization has enabled IAM, so can a user whose roles allow the action.
     * Service account tokens get `403`.
     */
    fun update(tokenId: String, params: TokenUpdateParams): IamServiceAccountTokenResponse =
        update(tokenId, params, RequestOptions.none())

    /** @see update */
    fun update(
        tokenId: String,
        params: TokenUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamServiceAccountTokenResponse =
        update(params.toBuilder().tokenId(tokenId).build(), requestOptions)

    /** @see update */
    fun update(params: TokenUpdateParams): IamServiceAccountTokenResponse =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: TokenUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamServiceAccountTokenResponse

    /**
     * Lists a service account's tokens, newest first, without their values. Deleted tokens are not
     * listed.
     *
     * Its action is `service_account_tokens.read`. The organization owner can always call this
     * endpoint. Once the organization has enabled IAM, so can a user whose roles allow the action.
     * Service account tokens get `403`.
     */
    fun list(id: String): TokenListPage = list(id, TokenListParams.none())

    /** @see list */
    fun list(
        id: String,
        params: TokenListParams = TokenListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TokenListPage = list(params.toBuilder().id(id).build(), requestOptions)

    /** @see list */
    fun list(id: String, params: TokenListParams = TokenListParams.none()): TokenListPage =
        list(id, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: TokenListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TokenListPage

    /** @see list */
    fun list(params: TokenListParams): TokenListPage = list(params, RequestOptions.none())

    /** @see list */
    fun list(id: String, requestOptions: RequestOptions): TokenListPage =
        list(id, TokenListParams.none(), requestOptions)

    /**
     * Deletes a token. A deleted token no longer authenticates and cannot be activated again.
     *
     * Its action is `service_account_tokens.delete`. The organization owner can always call this
     * endpoint. Once the organization has enabled IAM, so can a user whose roles allow the action.
     * Service account tokens get `403`.
     */
    fun delete(tokenId: String, params: TokenDeleteParams): IamServiceAccountTokenResponse =
        delete(tokenId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        tokenId: String,
        params: TokenDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamServiceAccountTokenResponse =
        delete(params.toBuilder().tokenId(tokenId).build(), requestOptions)

    /** @see delete */
    fun delete(params: TokenDeleteParams): IamServiceAccountTokenResponse =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: TokenDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamServiceAccountTokenResponse

    /** A view of [TokenService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): TokenService.WithRawResponse

        /** The credentials a service account authenticates with. */
        fun actions(): ActionService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /iam/service_accounts/{id}/tokens`, but is
         * otherwise the same as [TokenService.create].
         */
        @MustBeClosed
        fun create(id: String, params: TokenCreateParams): HttpResponseFor<TokenCreateResponse> =
            create(id, params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            id: String,
            params: TokenCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TokenCreateResponse> =
            create(params.toBuilder().id(id).build(), requestOptions)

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
         * Returns a raw HTTP response for `get /iam/service_accounts/{id}/tokens/{token_id}`, but
         * is otherwise the same as [TokenService.retrieve].
         */
        @MustBeClosed
        fun retrieve(
            tokenId: String,
            params: TokenRetrieveParams,
        ): HttpResponseFor<IamServiceAccountTokenResponse> =
            retrieve(tokenId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            tokenId: String,
            params: TokenRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamServiceAccountTokenResponse> =
            retrieve(params.toBuilder().tokenId(tokenId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: TokenRetrieveParams): HttpResponseFor<IamServiceAccountTokenResponse> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: TokenRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamServiceAccountTokenResponse>

        /**
         * Returns a raw HTTP response for `patch /iam/service_accounts/{id}/tokens/{token_id}`, but
         * is otherwise the same as [TokenService.update].
         */
        @MustBeClosed
        fun update(
            tokenId: String,
            params: TokenUpdateParams,
        ): HttpResponseFor<IamServiceAccountTokenResponse> =
            update(tokenId, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            tokenId: String,
            params: TokenUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamServiceAccountTokenResponse> =
            update(params.toBuilder().tokenId(tokenId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(params: TokenUpdateParams): HttpResponseFor<IamServiceAccountTokenResponse> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: TokenUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamServiceAccountTokenResponse>

        /**
         * Returns a raw HTTP response for `get /iam/service_accounts/{id}/tokens`, but is otherwise
         * the same as [TokenService.list].
         */
        @MustBeClosed
        fun list(id: String): HttpResponseFor<TokenListPage> = list(id, TokenListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            id: String,
            params: TokenListParams = TokenListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TokenListPage> = list(params.toBuilder().id(id).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(
            id: String,
            params: TokenListParams = TokenListParams.none(),
        ): HttpResponseFor<TokenListPage> = list(id, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: TokenListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TokenListPage>

        /** @see list */
        @MustBeClosed
        fun list(params: TokenListParams): HttpResponseFor<TokenListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(id: String, requestOptions: RequestOptions): HttpResponseFor<TokenListPage> =
            list(id, TokenListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /iam/service_accounts/{id}/tokens/{token_id}`,
         * but is otherwise the same as [TokenService.delete].
         */
        @MustBeClosed
        fun delete(
            tokenId: String,
            params: TokenDeleteParams,
        ): HttpResponseFor<IamServiceAccountTokenResponse> =
            delete(tokenId, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            tokenId: String,
            params: TokenDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamServiceAccountTokenResponse> =
            delete(params.toBuilder().tokenId(tokenId).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(params: TokenDeleteParams): HttpResponseFor<IamServiceAccountTokenResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: TokenDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamServiceAccountTokenResponse>
    }
}
