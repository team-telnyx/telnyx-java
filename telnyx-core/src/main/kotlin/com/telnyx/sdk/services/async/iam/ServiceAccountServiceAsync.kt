// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.iam.serviceaccounts.IamServiceAccountResponse
import com.telnyx.sdk.models.iam.serviceaccounts.ServiceAccountCreateParams
import com.telnyx.sdk.models.iam.serviceaccounts.ServiceAccountDeleteParams
import com.telnyx.sdk.models.iam.serviceaccounts.ServiceAccountListPageAsync
import com.telnyx.sdk.models.iam.serviceaccounts.ServiceAccountListParams
import com.telnyx.sdk.models.iam.serviceaccounts.ServiceAccountRetrieveParams
import com.telnyx.sdk.models.iam.serviceaccounts.ServiceAccountUpdateParams
import com.telnyx.sdk.services.async.iam.serviceaccounts.ActionServiceAsync
import com.telnyx.sdk.services.async.iam.serviceaccounts.FederatedCredentialServiceAsync
import com.telnyx.sdk.services.async.iam.serviceaccounts.TokenServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Principals for workloads, such as servers, pipelines, and integrations. */
interface ServiceAccountServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ServiceAccountServiceAsync

    /** Principals for workloads, such as servers, pipelines, and integrations. */
    fun actions(): ActionServiceAsync

    /** The credentials a service account authenticates with. */
    fun tokens(): TokenServiceAsync

    /**
     * Which workloads outside Telnyx, such as a GitHub Actions workflow, act as a service account
     * with the token their own platform signs.
     */
    fun federatedCredentials(): FederatedCredentialServiceAsync

    /**
     * Creates a service account, a principal for a workload such as a server, a pipeline, or an
     * integration. It starts `active` and authenticates with tokens of its own, created at `POST
     * /v2/iam/service_accounts/{id}/tokens`. Give it roles with `POST /v2/iam/grants`.
     *
     * Its action is `service_accounts.create`. The organization owner can always call this
     * endpoint. Once the organization has enabled IAM, so can a user whose roles allow the action.
     * Service account tokens get `403`.
     */
    fun create(params: ServiceAccountCreateParams): CompletableFuture<IamServiceAccountResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: ServiceAccountCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamServiceAccountResponse>

    /**
     * Returns one of the organization's service accounts.
     *
     * Its action is `service_accounts.read`. The organization owner can always call this endpoint.
     * Once the organization has enabled IAM, so can a user whose roles allow the action. Service
     * account tokens get `403`.
     */
    fun retrieve(id: String): CompletableFuture<IamServiceAccountResponse> =
        retrieve(id, ServiceAccountRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: ServiceAccountRetrieveParams = ServiceAccountRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamServiceAccountResponse> =
        retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: ServiceAccountRetrieveParams = ServiceAccountRetrieveParams.none(),
    ): CompletableFuture<IamServiceAccountResponse> = retrieve(id, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: ServiceAccountRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamServiceAccountResponse>

    /** @see retrieve */
    fun retrieve(
        params: ServiceAccountRetrieveParams
    ): CompletableFuture<IamServiceAccountResponse> = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<IamServiceAccountResponse> =
        retrieve(id, ServiceAccountRetrieveParams.none(), requestOptions)

    /**
     * Changes a service account's name, its description, or both. A field left out keeps its value.
     *
     * Its action is `service_accounts.update`. The organization owner can always call this
     * endpoint. Once the organization has enabled IAM, so can a user whose roles allow the action.
     * Service account tokens get `403`.
     */
    fun update(id: String): CompletableFuture<IamServiceAccountResponse> =
        update(id, ServiceAccountUpdateParams.none())

    /** @see update */
    fun update(
        id: String,
        params: ServiceAccountUpdateParams = ServiceAccountUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamServiceAccountResponse> =
        update(params.toBuilder().id(id).build(), requestOptions)

    /** @see update */
    fun update(
        id: String,
        params: ServiceAccountUpdateParams = ServiceAccountUpdateParams.none(),
    ): CompletableFuture<IamServiceAccountResponse> = update(id, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: ServiceAccountUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamServiceAccountResponse>

    /** @see update */
    fun update(params: ServiceAccountUpdateParams): CompletableFuture<IamServiceAccountResponse> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        id: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<IamServiceAccountResponse> =
        update(id, ServiceAccountUpdateParams.none(), requestOptions)

    /**
     * Lists the organization's service accounts, newest first. Deleted service accounts are not
     * listed.
     *
     * Its action is `service_accounts.read`. The organization owner can always call this endpoint.
     * Once the organization has enabled IAM, so can a user whose roles allow the action. Service
     * account tokens get `403`.
     */
    fun list(): CompletableFuture<ServiceAccountListPageAsync> =
        list(ServiceAccountListParams.none())

    /** @see list */
    fun list(
        params: ServiceAccountListParams = ServiceAccountListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ServiceAccountListPageAsync>

    /** @see list */
    fun list(
        params: ServiceAccountListParams = ServiceAccountListParams.none()
    ): CompletableFuture<ServiceAccountListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<ServiceAccountListPageAsync> =
        list(ServiceAccountListParams.none(), requestOptions)

    /**
     * Deletes a service account and every token it holds. A deleted service account is no longer
     * listed, and its tokens no longer authenticate.
     *
     * Its action is `service_accounts.delete`. The organization owner can always call this
     * endpoint. Once the organization has enabled IAM, so can a user whose roles allow the action.
     * Service account tokens get `403`.
     */
    fun delete(id: String): CompletableFuture<IamServiceAccountResponse> =
        delete(id, ServiceAccountDeleteParams.none())

    /** @see delete */
    fun delete(
        id: String,
        params: ServiceAccountDeleteParams = ServiceAccountDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamServiceAccountResponse> =
        delete(params.toBuilder().id(id).build(), requestOptions)

    /** @see delete */
    fun delete(
        id: String,
        params: ServiceAccountDeleteParams = ServiceAccountDeleteParams.none(),
    ): CompletableFuture<IamServiceAccountResponse> = delete(id, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: ServiceAccountDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamServiceAccountResponse>

    /** @see delete */
    fun delete(params: ServiceAccountDeleteParams): CompletableFuture<IamServiceAccountResponse> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        id: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<IamServiceAccountResponse> =
        delete(id, ServiceAccountDeleteParams.none(), requestOptions)

    /**
     * A view of [ServiceAccountServiceAsync] that provides access to raw HTTP responses for each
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
        ): ServiceAccountServiceAsync.WithRawResponse

        /** Principals for workloads, such as servers, pipelines, and integrations. */
        fun actions(): ActionServiceAsync.WithRawResponse

        /** The credentials a service account authenticates with. */
        fun tokens(): TokenServiceAsync.WithRawResponse

        /**
         * Which workloads outside Telnyx, such as a GitHub Actions workflow, act as a service
         * account with the token their own platform signs.
         */
        fun federatedCredentials(): FederatedCredentialServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /iam/service_accounts`, but is otherwise the same
         * as [ServiceAccountServiceAsync.create].
         */
        fun create(
            params: ServiceAccountCreateParams
        ): CompletableFuture<HttpResponseFor<IamServiceAccountResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: ServiceAccountCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamServiceAccountResponse>>

        /**
         * Returns a raw HTTP response for `get /iam/service_accounts/{id}`, but is otherwise the
         * same as [ServiceAccountServiceAsync.retrieve].
         */
        fun retrieve(id: String): CompletableFuture<HttpResponseFor<IamServiceAccountResponse>> =
            retrieve(id, ServiceAccountRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: ServiceAccountRetrieveParams = ServiceAccountRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamServiceAccountResponse>> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: ServiceAccountRetrieveParams = ServiceAccountRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<IamServiceAccountResponse>> =
            retrieve(id, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: ServiceAccountRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamServiceAccountResponse>>

        /** @see retrieve */
        fun retrieve(
            params: ServiceAccountRetrieveParams
        ): CompletableFuture<HttpResponseFor<IamServiceAccountResponse>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<IamServiceAccountResponse>> =
            retrieve(id, ServiceAccountRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /iam/service_accounts/{id}`, but is otherwise the
         * same as [ServiceAccountServiceAsync.update].
         */
        fun update(id: String): CompletableFuture<HttpResponseFor<IamServiceAccountResponse>> =
            update(id, ServiceAccountUpdateParams.none())

        /** @see update */
        fun update(
            id: String,
            params: ServiceAccountUpdateParams = ServiceAccountUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamServiceAccountResponse>> =
            update(params.toBuilder().id(id).build(), requestOptions)

        /** @see update */
        fun update(
            id: String,
            params: ServiceAccountUpdateParams = ServiceAccountUpdateParams.none(),
        ): CompletableFuture<HttpResponseFor<IamServiceAccountResponse>> =
            update(id, params, RequestOptions.none())

        /** @see update */
        fun update(
            params: ServiceAccountUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamServiceAccountResponse>>

        /** @see update */
        fun update(
            params: ServiceAccountUpdateParams
        ): CompletableFuture<HttpResponseFor<IamServiceAccountResponse>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<IamServiceAccountResponse>> =
            update(id, ServiceAccountUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /iam/service_accounts`, but is otherwise the same as
         * [ServiceAccountServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<ServiceAccountListPageAsync>> =
            list(ServiceAccountListParams.none())

        /** @see list */
        fun list(
            params: ServiceAccountListParams = ServiceAccountListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ServiceAccountListPageAsync>>

        /** @see list */
        fun list(
            params: ServiceAccountListParams = ServiceAccountListParams.none()
        ): CompletableFuture<HttpResponseFor<ServiceAccountListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<ServiceAccountListPageAsync>> =
            list(ServiceAccountListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /iam/service_accounts/{id}`, but is otherwise the
         * same as [ServiceAccountServiceAsync.delete].
         */
        fun delete(id: String): CompletableFuture<HttpResponseFor<IamServiceAccountResponse>> =
            delete(id, ServiceAccountDeleteParams.none())

        /** @see delete */
        fun delete(
            id: String,
            params: ServiceAccountDeleteParams = ServiceAccountDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamServiceAccountResponse>> =
            delete(params.toBuilder().id(id).build(), requestOptions)

        /** @see delete */
        fun delete(
            id: String,
            params: ServiceAccountDeleteParams = ServiceAccountDeleteParams.none(),
        ): CompletableFuture<HttpResponseFor<IamServiceAccountResponse>> =
            delete(id, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: ServiceAccountDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamServiceAccountResponse>>

        /** @see delete */
        fun delete(
            params: ServiceAccountDeleteParams
        ): CompletableFuture<HttpResponseFor<IamServiceAccountResponse>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<IamServiceAccountResponse>> =
            delete(id, ServiceAccountDeleteParams.none(), requestOptions)
    }
}
