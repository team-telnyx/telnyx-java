// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam.serviceaccounts

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.iam.serviceaccounts.federatedcredentials.FederatedCredentialCreateParams
import com.telnyx.sdk.models.iam.serviceaccounts.federatedcredentials.FederatedCredentialDeleteParams
import com.telnyx.sdk.models.iam.serviceaccounts.federatedcredentials.FederatedCredentialListPageAsync
import com.telnyx.sdk.models.iam.serviceaccounts.federatedcredentials.FederatedCredentialListParams
import com.telnyx.sdk.models.iam.serviceaccounts.federatedcredentials.IamServiceAccountFederatedCredentialResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/**
 * Which workloads outside Telnyx, such as a GitHub Actions workflow, act as a service account with
 * the token their own platform signs.
 */
interface FederatedCredentialServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): FederatedCredentialServiceAsync

    /**
     * Adds a federated credential to an active service account. A federated credential names GitHub
     * Actions workflow runs of a repository. A token GitHub signs for one of those runs then
     * authenticates as the service account, when its audience is
     * `https://api.telnyx.com/v2/iam/service_accounts/{id}`, so the workload stores no Telnyx
     * credential.
     *
     * This endpoint takes an API key or a Mission Control Portal session, not an OAuth access
     * token.
     *
     * Its action is `service_accounts.update`. The organization owner can always call this
     * endpoint. Once the organization has enabled IAM, so can a user whose roles allow the action.
     * Service account tokens get `403`.
     */
    fun create(
        id: String,
        params: FederatedCredentialCreateParams,
    ): CompletableFuture<IamServiceAccountFederatedCredentialResponse> =
        create(id, params, RequestOptions.none())

    /** @see create */
    fun create(
        id: String,
        params: FederatedCredentialCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamServiceAccountFederatedCredentialResponse> =
        create(params.toBuilder().id(id).build(), requestOptions)

    /** @see create */
    fun create(
        params: FederatedCredentialCreateParams
    ): CompletableFuture<IamServiceAccountFederatedCredentialResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: FederatedCredentialCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamServiceAccountFederatedCredentialResponse>

    /**
     * Lists a service account's federated credentials.
     *
     * Its action is `service_accounts.read`. The organization owner can always call this endpoint.
     * Once the organization has enabled IAM, so can a user whose roles allow the action. Service
     * account tokens get `403`.
     */
    fun list(id: String): CompletableFuture<FederatedCredentialListPageAsync> =
        list(id, FederatedCredentialListParams.none())

    /** @see list */
    fun list(
        id: String,
        params: FederatedCredentialListParams = FederatedCredentialListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<FederatedCredentialListPageAsync> =
        list(params.toBuilder().id(id).build(), requestOptions)

    /** @see list */
    fun list(
        id: String,
        params: FederatedCredentialListParams = FederatedCredentialListParams.none(),
    ): CompletableFuture<FederatedCredentialListPageAsync> = list(id, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: FederatedCredentialListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<FederatedCredentialListPageAsync>

    /** @see list */
    fun list(
        params: FederatedCredentialListParams
    ): CompletableFuture<FederatedCredentialListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(
        id: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<FederatedCredentialListPageAsync> =
        list(id, FederatedCredentialListParams.none(), requestOptions)

    /**
     * Deletes a federated credential. Tokens of the workloads it named no longer authenticate as
     * the service account, unless another of its federated credentials names them.
     *
     * Its action is `service_accounts.update`. The organization owner can always call this
     * endpoint. Once the organization has enabled IAM, so can a user whose roles allow the action.
     * Service account tokens get `403`.
     */
    fun delete(
        credentialId: String,
        params: FederatedCredentialDeleteParams,
    ): CompletableFuture<IamServiceAccountFederatedCredentialResponse> =
        delete(credentialId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        credentialId: String,
        params: FederatedCredentialDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamServiceAccountFederatedCredentialResponse> =
        delete(params.toBuilder().credentialId(credentialId).build(), requestOptions)

    /** @see delete */
    fun delete(
        params: FederatedCredentialDeleteParams
    ): CompletableFuture<IamServiceAccountFederatedCredentialResponse> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: FederatedCredentialDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamServiceAccountFederatedCredentialResponse>

    /**
     * A view of [FederatedCredentialServiceAsync] that provides access to raw HTTP responses for
     * each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): FederatedCredentialServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /iam/service_accounts/{id}/federated_credentials`,
         * but is otherwise the same as [FederatedCredentialServiceAsync.create].
         */
        fun create(
            id: String,
            params: FederatedCredentialCreateParams,
        ): CompletableFuture<HttpResponseFor<IamServiceAccountFederatedCredentialResponse>> =
            create(id, params, RequestOptions.none())

        /** @see create */
        fun create(
            id: String,
            params: FederatedCredentialCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamServiceAccountFederatedCredentialResponse>> =
            create(params.toBuilder().id(id).build(), requestOptions)

        /** @see create */
        fun create(
            params: FederatedCredentialCreateParams
        ): CompletableFuture<HttpResponseFor<IamServiceAccountFederatedCredentialResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: FederatedCredentialCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamServiceAccountFederatedCredentialResponse>>

        /**
         * Returns a raw HTTP response for `get /iam/service_accounts/{id}/federated_credentials`,
         * but is otherwise the same as [FederatedCredentialServiceAsync.list].
         */
        fun list(id: String): CompletableFuture<HttpResponseFor<FederatedCredentialListPageAsync>> =
            list(id, FederatedCredentialListParams.none())

        /** @see list */
        fun list(
            id: String,
            params: FederatedCredentialListParams = FederatedCredentialListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<FederatedCredentialListPageAsync>> =
            list(params.toBuilder().id(id).build(), requestOptions)

        /** @see list */
        fun list(
            id: String,
            params: FederatedCredentialListParams = FederatedCredentialListParams.none(),
        ): CompletableFuture<HttpResponseFor<FederatedCredentialListPageAsync>> =
            list(id, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: FederatedCredentialListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<FederatedCredentialListPageAsync>>

        /** @see list */
        fun list(
            params: FederatedCredentialListParams
        ): CompletableFuture<HttpResponseFor<FederatedCredentialListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<FederatedCredentialListPageAsync>> =
            list(id, FederatedCredentialListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /iam/service_accounts/{id}/federated_credentials/{credential_id}`, but is otherwise the
         * same as [FederatedCredentialServiceAsync.delete].
         */
        fun delete(
            credentialId: String,
            params: FederatedCredentialDeleteParams,
        ): CompletableFuture<HttpResponseFor<IamServiceAccountFederatedCredentialResponse>> =
            delete(credentialId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            credentialId: String,
            params: FederatedCredentialDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamServiceAccountFederatedCredentialResponse>> =
            delete(params.toBuilder().credentialId(credentialId).build(), requestOptions)

        /** @see delete */
        fun delete(
            params: FederatedCredentialDeleteParams
        ): CompletableFuture<HttpResponseFor<IamServiceAccountFederatedCredentialResponse>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: FederatedCredentialDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamServiceAccountFederatedCredentialResponse>>
    }
}
