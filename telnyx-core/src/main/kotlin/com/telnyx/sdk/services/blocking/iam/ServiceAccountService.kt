// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.iam

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.iam.serviceaccounts.IamServiceAccountResponse
import com.telnyx.sdk.models.iam.serviceaccounts.ServiceAccountCreateParams
import com.telnyx.sdk.models.iam.serviceaccounts.ServiceAccountDeleteParams
import com.telnyx.sdk.models.iam.serviceaccounts.ServiceAccountListPage
import com.telnyx.sdk.models.iam.serviceaccounts.ServiceAccountListParams
import com.telnyx.sdk.models.iam.serviceaccounts.ServiceAccountRetrieveParams
import com.telnyx.sdk.models.iam.serviceaccounts.ServiceAccountUpdateParams
import com.telnyx.sdk.services.blocking.iam.serviceaccounts.ActionService
import com.telnyx.sdk.services.blocking.iam.serviceaccounts.FederatedCredentialService
import com.telnyx.sdk.services.blocking.iam.serviceaccounts.TokenService
import java.util.function.Consumer

/** Principals for workloads, such as servers, pipelines, and integrations. */
interface ServiceAccountService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ServiceAccountService

    /** Principals for workloads, such as servers, pipelines, and integrations. */
    fun actions(): ActionService

    /** The credentials a service account authenticates with. */
    fun tokens(): TokenService

    /**
     * Which workloads outside Telnyx, such as a GitHub Actions workflow, act as a service account
     * with the token their own platform signs.
     */
    fun federatedCredentials(): FederatedCredentialService

    /**
     * Creates a service account, a principal for a workload such as a server, a pipeline, or an
     * integration. It starts `active` and authenticates with tokens of its own, created at `POST
     * /v2/iam/service_accounts/{id}/tokens`. Give it roles with `POST /v2/iam/grants`.
     *
     * Its action is `service_accounts.create`. The organization owner can always call this
     * endpoint. Once the organization has enabled IAM, so can a user whose roles allow the action.
     * Service account tokens get `403`.
     */
    fun create(params: ServiceAccountCreateParams): IamServiceAccountResponse =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: ServiceAccountCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamServiceAccountResponse

    /**
     * Returns one of the organization's service accounts.
     *
     * Its action is `service_accounts.read`. The organization owner can always call this endpoint.
     * Once the organization has enabled IAM, so can a user whose roles allow the action. Service
     * account tokens get `403`.
     */
    fun retrieve(id: String): IamServiceAccountResponse =
        retrieve(id, ServiceAccountRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: ServiceAccountRetrieveParams = ServiceAccountRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamServiceAccountResponse = retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: ServiceAccountRetrieveParams = ServiceAccountRetrieveParams.none(),
    ): IamServiceAccountResponse = retrieve(id, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: ServiceAccountRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamServiceAccountResponse

    /** @see retrieve */
    fun retrieve(params: ServiceAccountRetrieveParams): IamServiceAccountResponse =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(id: String, requestOptions: RequestOptions): IamServiceAccountResponse =
        retrieve(id, ServiceAccountRetrieveParams.none(), requestOptions)

    /**
     * Changes a service account's name, its description, or both. A field left out keeps its value.
     *
     * Its action is `service_accounts.update`. The organization owner can always call this
     * endpoint. Once the organization has enabled IAM, so can a user whose roles allow the action.
     * Service account tokens get `403`.
     */
    fun update(id: String): IamServiceAccountResponse =
        update(id, ServiceAccountUpdateParams.none())

    /** @see update */
    fun update(
        id: String,
        params: ServiceAccountUpdateParams = ServiceAccountUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamServiceAccountResponse = update(params.toBuilder().id(id).build(), requestOptions)

    /** @see update */
    fun update(
        id: String,
        params: ServiceAccountUpdateParams = ServiceAccountUpdateParams.none(),
    ): IamServiceAccountResponse = update(id, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: ServiceAccountUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamServiceAccountResponse

    /** @see update */
    fun update(params: ServiceAccountUpdateParams): IamServiceAccountResponse =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(id: String, requestOptions: RequestOptions): IamServiceAccountResponse =
        update(id, ServiceAccountUpdateParams.none(), requestOptions)

    /**
     * Lists the organization's service accounts, newest first. Deleted service accounts are not
     * listed.
     *
     * Its action is `service_accounts.read`. The organization owner can always call this endpoint.
     * Once the organization has enabled IAM, so can a user whose roles allow the action. Service
     * account tokens get `403`.
     */
    fun list(): ServiceAccountListPage = list(ServiceAccountListParams.none())

    /** @see list */
    fun list(
        params: ServiceAccountListParams = ServiceAccountListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ServiceAccountListPage

    /** @see list */
    fun list(
        params: ServiceAccountListParams = ServiceAccountListParams.none()
    ): ServiceAccountListPage = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): ServiceAccountListPage =
        list(ServiceAccountListParams.none(), requestOptions)

    /**
     * Deletes a service account and every token it holds. A deleted service account is no longer
     * listed, and its tokens no longer authenticate.
     *
     * Its action is `service_accounts.delete`. The organization owner can always call this
     * endpoint. Once the organization has enabled IAM, so can a user whose roles allow the action.
     * Service account tokens get `403`.
     */
    fun delete(id: String): IamServiceAccountResponse =
        delete(id, ServiceAccountDeleteParams.none())

    /** @see delete */
    fun delete(
        id: String,
        params: ServiceAccountDeleteParams = ServiceAccountDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamServiceAccountResponse = delete(params.toBuilder().id(id).build(), requestOptions)

    /** @see delete */
    fun delete(
        id: String,
        params: ServiceAccountDeleteParams = ServiceAccountDeleteParams.none(),
    ): IamServiceAccountResponse = delete(id, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: ServiceAccountDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamServiceAccountResponse

    /** @see delete */
    fun delete(params: ServiceAccountDeleteParams): IamServiceAccountResponse =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(id: String, requestOptions: RequestOptions): IamServiceAccountResponse =
        delete(id, ServiceAccountDeleteParams.none(), requestOptions)

    /**
     * A view of [ServiceAccountService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ServiceAccountService.WithRawResponse

        /** Principals for workloads, such as servers, pipelines, and integrations. */
        fun actions(): ActionService.WithRawResponse

        /** The credentials a service account authenticates with. */
        fun tokens(): TokenService.WithRawResponse

        /**
         * Which workloads outside Telnyx, such as a GitHub Actions workflow, act as a service
         * account with the token their own platform signs.
         */
        fun federatedCredentials(): FederatedCredentialService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /iam/service_accounts`, but is otherwise the same
         * as [ServiceAccountService.create].
         */
        @MustBeClosed
        fun create(params: ServiceAccountCreateParams): HttpResponseFor<IamServiceAccountResponse> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: ServiceAccountCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamServiceAccountResponse>

        /**
         * Returns a raw HTTP response for `get /iam/service_accounts/{id}`, but is otherwise the
         * same as [ServiceAccountService.retrieve].
         */
        @MustBeClosed
        fun retrieve(id: String): HttpResponseFor<IamServiceAccountResponse> =
            retrieve(id, ServiceAccountRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            id: String,
            params: ServiceAccountRetrieveParams = ServiceAccountRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamServiceAccountResponse> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            id: String,
            params: ServiceAccountRetrieveParams = ServiceAccountRetrieveParams.none(),
        ): HttpResponseFor<IamServiceAccountResponse> = retrieve(id, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: ServiceAccountRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamServiceAccountResponse>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: ServiceAccountRetrieveParams
        ): HttpResponseFor<IamServiceAccountResponse> = retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<IamServiceAccountResponse> =
            retrieve(id, ServiceAccountRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /iam/service_accounts/{id}`, but is otherwise the
         * same as [ServiceAccountService.update].
         */
        @MustBeClosed
        fun update(id: String): HttpResponseFor<IamServiceAccountResponse> =
            update(id, ServiceAccountUpdateParams.none())

        /** @see update */
        @MustBeClosed
        fun update(
            id: String,
            params: ServiceAccountUpdateParams = ServiceAccountUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamServiceAccountResponse> =
            update(params.toBuilder().id(id).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(
            id: String,
            params: ServiceAccountUpdateParams = ServiceAccountUpdateParams.none(),
        ): HttpResponseFor<IamServiceAccountResponse> = update(id, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: ServiceAccountUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamServiceAccountResponse>

        /** @see update */
        @MustBeClosed
        fun update(params: ServiceAccountUpdateParams): HttpResponseFor<IamServiceAccountResponse> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<IamServiceAccountResponse> =
            update(id, ServiceAccountUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /iam/service_accounts`, but is otherwise the same as
         * [ServiceAccountService.list].
         */
        @MustBeClosed
        fun list(): HttpResponseFor<ServiceAccountListPage> = list(ServiceAccountListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: ServiceAccountListParams = ServiceAccountListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ServiceAccountListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            params: ServiceAccountListParams = ServiceAccountListParams.none()
        ): HttpResponseFor<ServiceAccountListPage> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<ServiceAccountListPage> =
            list(ServiceAccountListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /iam/service_accounts/{id}`, but is otherwise the
         * same as [ServiceAccountService.delete].
         */
        @MustBeClosed
        fun delete(id: String): HttpResponseFor<IamServiceAccountResponse> =
            delete(id, ServiceAccountDeleteParams.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            id: String,
            params: ServiceAccountDeleteParams = ServiceAccountDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamServiceAccountResponse> =
            delete(params.toBuilder().id(id).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(
            id: String,
            params: ServiceAccountDeleteParams = ServiceAccountDeleteParams.none(),
        ): HttpResponseFor<IamServiceAccountResponse> = delete(id, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: ServiceAccountDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamServiceAccountResponse>

        /** @see delete */
        @MustBeClosed
        fun delete(params: ServiceAccountDeleteParams): HttpResponseFor<IamServiceAccountResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<IamServiceAccountResponse> =
            delete(id, ServiceAccountDeleteParams.none(), requestOptions)
    }
}
