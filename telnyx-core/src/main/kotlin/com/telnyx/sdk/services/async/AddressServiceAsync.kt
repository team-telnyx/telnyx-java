// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.addresses.AddressCreateParams
import com.telnyx.sdk.models.addresses.AddressCreateResponse
import com.telnyx.sdk.models.addresses.AddressDeleteParams
import com.telnyx.sdk.models.addresses.AddressDeleteResponse
import com.telnyx.sdk.models.addresses.AddressListPageAsync
import com.telnyx.sdk.models.addresses.AddressListParams
import com.telnyx.sdk.models.addresses.AddressRetrieveParams
import com.telnyx.sdk.models.addresses.AddressRetrieveResponse
import com.telnyx.sdk.services.async.addresses.ActionServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/**
 * Operations to work with Address records. Address records are emergency-validated addresses meant
 * to be associated with phone numbers. They are validated for emergency usage purposes at creation
 * time, although you may validate them separately with a custom workflow using the ValidateAddress
 * operation separately. Address records are not usable for physical orders, such as for Telnyx SIM
 * cards, please use UserAddress for that. It is not possible to entirely skip emergency service
 * validation for Address records; if an emergency provider for a phone number rejects the address
 * then it cannot be used on a phone number. To prevent records from getting out of sync, Address
 * records are immutable and cannot be altered once created. If you realize you need to alter an
 * address, a new record must be created with the differing address.
 */
interface AddressServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): AddressServiceAsync

    /**
     * Operations to work with Address records. Address records are emergency-validated addresses
     * meant to be associated with phone numbers. They are validated for emergency usage purposes at
     * creation time, although you may validate them separately with a custom workflow using the
     * ValidateAddress operation separately. Address records are not usable for physical orders,
     * such as for Telnyx SIM cards, please use UserAddress for that. It is not possible to entirely
     * skip emergency service validation for Address records; if an emergency provider for a phone
     * number rejects the address then it cannot be used on a phone number. To prevent records from
     * getting out of sync, Address records are immutable and cannot be altered once created. If you
     * realize you need to alter an address, a new record must be created with the differing
     * address.
     */
    fun actions(): ActionServiceAsync

    /**
     * Creates a new address on your account from the provided details, for use with services that
     * require a physical address such as emergency calling and regulatory compliance.
     *
     * By default, the new record is validated for emergency use at creation time. If the address
     * fails validation, no record is created and the request is rejected with a 422 response; the
     * `errors` array includes a suggested value for each offending field when one is available.
     *
     * Set `validate_address` to `false` to skip validation at creation, for example when the
     * address was already validated with the Validate an address action. The record is then created
     * without emergency validation: if it is not valid it will not be able to be used for emergency
     * services (such as a phone number's emergency address), and because address records cannot be
     * updated, a new record has to be created to correct it.
     */
    fun create(params: AddressCreateParams): CompletableFuture<AddressCreateResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: AddressCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AddressCreateResponse>

    /**
     * Retrieves the details of an existing address.
     *
     * ### Get the emergency address for a phone number
     *
     * Retrieve the phone number first. If its `emergency_address_id` is set, use that value as the
     * address ID for this request.
     *
     * See
     * [Retrieve a phone number](https://developers.telnyx.com/api-reference/phone-number-configurations/retrieve-a-phone-number).
     */
    fun retrieve(id: String): CompletableFuture<AddressRetrieveResponse> =
        retrieve(id, AddressRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: AddressRetrieveParams = AddressRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AddressRetrieveResponse> =
        retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: AddressRetrieveParams = AddressRetrieveParams.none(),
    ): CompletableFuture<AddressRetrieveResponse> = retrieve(id, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: AddressRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AddressRetrieveResponse>

    /** @see retrieve */
    fun retrieve(params: AddressRetrieveParams): CompletableFuture<AddressRetrieveResponse> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<AddressRetrieveResponse> =
        retrieve(id, AddressRetrieveParams.none(), requestOptions)

    /**
     * Returns a paginated list of the addresses on your account, with support for filtering and
     * sorting.
     */
    fun list(): CompletableFuture<AddressListPageAsync> = list(AddressListParams.none())

    /** @see list */
    fun list(
        params: AddressListParams = AddressListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AddressListPageAsync>

    /** @see list */
    fun list(
        params: AddressListParams = AddressListParams.none()
    ): CompletableFuture<AddressListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<AddressListPageAsync> =
        list(AddressListParams.none(), requestOptions)

    /** Permanently deletes the specified address from your account. */
    fun delete(id: String): CompletableFuture<AddressDeleteResponse> =
        delete(id, AddressDeleteParams.none())

    /** @see delete */
    fun delete(
        id: String,
        params: AddressDeleteParams = AddressDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AddressDeleteResponse> =
        delete(params.toBuilder().id(id).build(), requestOptions)

    /** @see delete */
    fun delete(
        id: String,
        params: AddressDeleteParams = AddressDeleteParams.none(),
    ): CompletableFuture<AddressDeleteResponse> = delete(id, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: AddressDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AddressDeleteResponse>

    /** @see delete */
    fun delete(params: AddressDeleteParams): CompletableFuture<AddressDeleteResponse> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        id: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<AddressDeleteResponse> =
        delete(id, AddressDeleteParams.none(), requestOptions)

    /**
     * A view of [AddressServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AddressServiceAsync.WithRawResponse

        /**
         * Operations to work with Address records. Address records are emergency-validated
         * addresses meant to be associated with phone numbers. They are validated for emergency
         * usage purposes at creation time, although you may validate them separately with a custom
         * workflow using the ValidateAddress operation separately. Address records are not usable
         * for physical orders, such as for Telnyx SIM cards, please use UserAddress for that. It is
         * not possible to entirely skip emergency service validation for Address records; if an
         * emergency provider for a phone number rejects the address then it cannot be used on a
         * phone number. To prevent records from getting out of sync, Address records are immutable
         * and cannot be altered once created. If you realize you need to alter an address, a new
         * record must be created with the differing address.
         */
        fun actions(): ActionServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /addresses`, but is otherwise the same as
         * [AddressServiceAsync.create].
         */
        fun create(
            params: AddressCreateParams
        ): CompletableFuture<HttpResponseFor<AddressCreateResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: AddressCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AddressCreateResponse>>

        /**
         * Returns a raw HTTP response for `get /addresses/{id}`, but is otherwise the same as
         * [AddressServiceAsync.retrieve].
         */
        fun retrieve(id: String): CompletableFuture<HttpResponseFor<AddressRetrieveResponse>> =
            retrieve(id, AddressRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: AddressRetrieveParams = AddressRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AddressRetrieveResponse>> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: AddressRetrieveParams = AddressRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<AddressRetrieveResponse>> =
            retrieve(id, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: AddressRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AddressRetrieveResponse>>

        /** @see retrieve */
        fun retrieve(
            params: AddressRetrieveParams
        ): CompletableFuture<HttpResponseFor<AddressRetrieveResponse>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<AddressRetrieveResponse>> =
            retrieve(id, AddressRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /addresses`, but is otherwise the same as
         * [AddressServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<AddressListPageAsync>> =
            list(AddressListParams.none())

        /** @see list */
        fun list(
            params: AddressListParams = AddressListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AddressListPageAsync>>

        /** @see list */
        fun list(
            params: AddressListParams = AddressListParams.none()
        ): CompletableFuture<HttpResponseFor<AddressListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<AddressListPageAsync>> =
            list(AddressListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /addresses/{id}`, but is otherwise the same as
         * [AddressServiceAsync.delete].
         */
        fun delete(id: String): CompletableFuture<HttpResponseFor<AddressDeleteResponse>> =
            delete(id, AddressDeleteParams.none())

        /** @see delete */
        fun delete(
            id: String,
            params: AddressDeleteParams = AddressDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AddressDeleteResponse>> =
            delete(params.toBuilder().id(id).build(), requestOptions)

        /** @see delete */
        fun delete(
            id: String,
            params: AddressDeleteParams = AddressDeleteParams.none(),
        ): CompletableFuture<HttpResponseFor<AddressDeleteResponse>> =
            delete(id, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: AddressDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AddressDeleteResponse>>

        /** @see delete */
        fun delete(
            params: AddressDeleteParams
        ): CompletableFuture<HttpResponseFor<AddressDeleteResponse>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<AddressDeleteResponse>> =
            delete(id, AddressDeleteParams.none(), requestOptions)
    }
}
