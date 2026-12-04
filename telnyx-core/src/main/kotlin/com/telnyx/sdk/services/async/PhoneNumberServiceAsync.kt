// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.phonenumbers.PhoneNumberDeleteParams
import com.telnyx.sdk.models.phonenumbers.PhoneNumberDeleteResponse
import com.telnyx.sdk.models.phonenumbers.PhoneNumberListPageAsync
import com.telnyx.sdk.models.phonenumbers.PhoneNumberListParams
import com.telnyx.sdk.models.phonenumbers.PhoneNumberRetrieveParams
import com.telnyx.sdk.models.phonenumbers.PhoneNumberRetrieveResponse
import com.telnyx.sdk.models.phonenumbers.PhoneNumberSlimListPageAsync
import com.telnyx.sdk.models.phonenumbers.PhoneNumberSlimListParams
import com.telnyx.sdk.models.phonenumbers.PhoneNumberUpdateParams
import com.telnyx.sdk.models.phonenumbers.PhoneNumberUpdateResponse
import com.telnyx.sdk.services.async.phonenumbers.ActionServiceAsync
import com.telnyx.sdk.services.async.phonenumbers.CsvDownloadServiceAsync
import com.telnyx.sdk.services.async.phonenumbers.JobServiceAsync
import com.telnyx.sdk.services.async.phonenumbers.MessagingServiceAsync
import com.telnyx.sdk.services.async.phonenumbers.VoiceServiceAsync
import com.telnyx.sdk.services.async.phonenumbers.VoicemailServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Configure your phone numbers */
interface PhoneNumberServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): PhoneNumberServiceAsync

    /** Configure your phone numbers */
    fun actions(): ActionServiceAsync

    fun csvDownloads(): CsvDownloadServiceAsync

    /** Background jobs performed over a batch of phone numbers */
    fun jobs(): JobServiceAsync

    /** Configure your phone numbers */
    fun messaging(): MessagingServiceAsync

    /** Configure your phone numbers */
    fun voice(): VoiceServiceAsync

    /** Voicemail API */
    fun voicemail(): VoicemailServiceAsync

    /**
     * Returns the detailed configuration and current state of the phone number identified by `id`.
     *
     * ### Get this number's emergency address
     *
     * If `emergency_address_id` is set, use it with `GET /v2/addresses/{emergency_address_id}` to
     * retrieve the address. The response also includes `emergency_enabled` and `emergency_status`.
     *
     * See
     * [Retrieve an address](https://developers.telnyx.com/api-reference/addresses/retrieve-an-address).
     */
    fun retrieve(id: String): CompletableFuture<PhoneNumberRetrieveResponse> =
        retrieve(id, PhoneNumberRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: PhoneNumberRetrieveParams = PhoneNumberRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<PhoneNumberRetrieveResponse> =
        retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: PhoneNumberRetrieveParams = PhoneNumberRetrieveParams.none(),
    ): CompletableFuture<PhoneNumberRetrieveResponse> = retrieve(id, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: PhoneNumberRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<PhoneNumberRetrieveResponse>

    /** @see retrieve */
    fun retrieve(
        params: PhoneNumberRetrieveParams
    ): CompletableFuture<PhoneNumberRetrieveResponse> = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<PhoneNumberRetrieveResponse> =
        retrieve(id, PhoneNumberRetrieveParams.none(), requestOptions)

    /**
     * Updates the configurable settings of the specified phone number. The response contains the
     * complete updated phone-number representation.
     */
    fun update(phoneNumberId: String): CompletableFuture<PhoneNumberUpdateResponse> =
        update(phoneNumberId, PhoneNumberUpdateParams.none())

    /** @see update */
    fun update(
        phoneNumberId: String,
        params: PhoneNumberUpdateParams = PhoneNumberUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<PhoneNumberUpdateResponse> =
        update(params.toBuilder().phoneNumberId(phoneNumberId).build(), requestOptions)

    /** @see update */
    fun update(
        phoneNumberId: String,
        params: PhoneNumberUpdateParams = PhoneNumberUpdateParams.none(),
    ): CompletableFuture<PhoneNumberUpdateResponse> =
        update(phoneNumberId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: PhoneNumberUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<PhoneNumberUpdateResponse>

    /** @see update */
    fun update(params: PhoneNumberUpdateParams): CompletableFuture<PhoneNumberUpdateResponse> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        phoneNumberId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<PhoneNumberUpdateResponse> =
        update(phoneNumberId, PhoneNumberUpdateParams.none(), requestOptions)

    /**
     * Returns phone numbers associated with the account. Results support pagination, sorting, and
     * filters for number attributes, status, source, connections, billing groups, emergency
     * addresses, tags, and customer references.
     */
    fun list(): CompletableFuture<PhoneNumberListPageAsync> = list(PhoneNumberListParams.none())

    /** @see list */
    fun list(
        params: PhoneNumberListParams = PhoneNumberListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<PhoneNumberListPageAsync>

    /** @see list */
    fun list(
        params: PhoneNumberListParams = PhoneNumberListParams.none()
    ): CompletableFuture<PhoneNumberListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<PhoneNumberListPageAsync> =
        list(PhoneNumberListParams.none(), requestOptions)

    /**
     * Deletes the specified phone number from the account. The response contains the phone number's
     * final deleted representation.
     */
    fun delete(id: String): CompletableFuture<PhoneNumberDeleteResponse> =
        delete(id, PhoneNumberDeleteParams.none())

    /** @see delete */
    fun delete(
        id: String,
        params: PhoneNumberDeleteParams = PhoneNumberDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<PhoneNumberDeleteResponse> =
        delete(params.toBuilder().id(id).build(), requestOptions)

    /** @see delete */
    fun delete(
        id: String,
        params: PhoneNumberDeleteParams = PhoneNumberDeleteParams.none(),
    ): CompletableFuture<PhoneNumberDeleteResponse> = delete(id, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: PhoneNumberDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<PhoneNumberDeleteResponse>

    /** @see delete */
    fun delete(params: PhoneNumberDeleteParams): CompletableFuture<PhoneNumberDeleteResponse> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        id: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<PhoneNumberDeleteResponse> =
        delete(id, PhoneNumberDeleteParams.none(), requestOptions)

    /**
     * List phone numbers, This endpoint is a lighter version of the /phone_numbers endpoint having
     * higher performance and rate limit.
     */
    fun slimList(): CompletableFuture<PhoneNumberSlimListPageAsync> =
        slimList(PhoneNumberSlimListParams.none())

    /** @see slimList */
    fun slimList(
        params: PhoneNumberSlimListParams = PhoneNumberSlimListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<PhoneNumberSlimListPageAsync>

    /** @see slimList */
    fun slimList(
        params: PhoneNumberSlimListParams = PhoneNumberSlimListParams.none()
    ): CompletableFuture<PhoneNumberSlimListPageAsync> = slimList(params, RequestOptions.none())

    /** @see slimList */
    fun slimList(requestOptions: RequestOptions): CompletableFuture<PhoneNumberSlimListPageAsync> =
        slimList(PhoneNumberSlimListParams.none(), requestOptions)

    /**
     * A view of [PhoneNumberServiceAsync] that provides access to raw HTTP responses for each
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
        ): PhoneNumberServiceAsync.WithRawResponse

        /** Configure your phone numbers */
        fun actions(): ActionServiceAsync.WithRawResponse

        fun csvDownloads(): CsvDownloadServiceAsync.WithRawResponse

        /** Background jobs performed over a batch of phone numbers */
        fun jobs(): JobServiceAsync.WithRawResponse

        /** Configure your phone numbers */
        fun messaging(): MessagingServiceAsync.WithRawResponse

        /** Configure your phone numbers */
        fun voice(): VoiceServiceAsync.WithRawResponse

        /** Voicemail API */
        fun voicemail(): VoicemailServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /phone_numbers/{id}`, but is otherwise the same as
         * [PhoneNumberServiceAsync.retrieve].
         */
        fun retrieve(id: String): CompletableFuture<HttpResponseFor<PhoneNumberRetrieveResponse>> =
            retrieve(id, PhoneNumberRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: PhoneNumberRetrieveParams = PhoneNumberRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<PhoneNumberRetrieveResponse>> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: PhoneNumberRetrieveParams = PhoneNumberRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<PhoneNumberRetrieveResponse>> =
            retrieve(id, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: PhoneNumberRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<PhoneNumberRetrieveResponse>>

        /** @see retrieve */
        fun retrieve(
            params: PhoneNumberRetrieveParams
        ): CompletableFuture<HttpResponseFor<PhoneNumberRetrieveResponse>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<PhoneNumberRetrieveResponse>> =
            retrieve(id, PhoneNumberRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /phone_numbers/{id}`, but is otherwise the same as
         * [PhoneNumberServiceAsync.update].
         */
        fun update(
            phoneNumberId: String
        ): CompletableFuture<HttpResponseFor<PhoneNumberUpdateResponse>> =
            update(phoneNumberId, PhoneNumberUpdateParams.none())

        /** @see update */
        fun update(
            phoneNumberId: String,
            params: PhoneNumberUpdateParams = PhoneNumberUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<PhoneNumberUpdateResponse>> =
            update(params.toBuilder().phoneNumberId(phoneNumberId).build(), requestOptions)

        /** @see update */
        fun update(
            phoneNumberId: String,
            params: PhoneNumberUpdateParams = PhoneNumberUpdateParams.none(),
        ): CompletableFuture<HttpResponseFor<PhoneNumberUpdateResponse>> =
            update(phoneNumberId, params, RequestOptions.none())

        /** @see update */
        fun update(
            params: PhoneNumberUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<PhoneNumberUpdateResponse>>

        /** @see update */
        fun update(
            params: PhoneNumberUpdateParams
        ): CompletableFuture<HttpResponseFor<PhoneNumberUpdateResponse>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            phoneNumberId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<PhoneNumberUpdateResponse>> =
            update(phoneNumberId, PhoneNumberUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /phone_numbers`, but is otherwise the same as
         * [PhoneNumberServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<PhoneNumberListPageAsync>> =
            list(PhoneNumberListParams.none())

        /** @see list */
        fun list(
            params: PhoneNumberListParams = PhoneNumberListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<PhoneNumberListPageAsync>>

        /** @see list */
        fun list(
            params: PhoneNumberListParams = PhoneNumberListParams.none()
        ): CompletableFuture<HttpResponseFor<PhoneNumberListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<PhoneNumberListPageAsync>> =
            list(PhoneNumberListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /phone_numbers/{id}`, but is otherwise the same
         * as [PhoneNumberServiceAsync.delete].
         */
        fun delete(id: String): CompletableFuture<HttpResponseFor<PhoneNumberDeleteResponse>> =
            delete(id, PhoneNumberDeleteParams.none())

        /** @see delete */
        fun delete(
            id: String,
            params: PhoneNumberDeleteParams = PhoneNumberDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<PhoneNumberDeleteResponse>> =
            delete(params.toBuilder().id(id).build(), requestOptions)

        /** @see delete */
        fun delete(
            id: String,
            params: PhoneNumberDeleteParams = PhoneNumberDeleteParams.none(),
        ): CompletableFuture<HttpResponseFor<PhoneNumberDeleteResponse>> =
            delete(id, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: PhoneNumberDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<PhoneNumberDeleteResponse>>

        /** @see delete */
        fun delete(
            params: PhoneNumberDeleteParams
        ): CompletableFuture<HttpResponseFor<PhoneNumberDeleteResponse>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<PhoneNumberDeleteResponse>> =
            delete(id, PhoneNumberDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /phone_numbers/slim`, but is otherwise the same as
         * [PhoneNumberServiceAsync.slimList].
         */
        fun slimList(): CompletableFuture<HttpResponseFor<PhoneNumberSlimListPageAsync>> =
            slimList(PhoneNumberSlimListParams.none())

        /** @see slimList */
        fun slimList(
            params: PhoneNumberSlimListParams = PhoneNumberSlimListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<PhoneNumberSlimListPageAsync>>

        /** @see slimList */
        fun slimList(
            params: PhoneNumberSlimListParams = PhoneNumberSlimListParams.none()
        ): CompletableFuture<HttpResponseFor<PhoneNumberSlimListPageAsync>> =
            slimList(params, RequestOptions.none())

        /** @see slimList */
        fun slimList(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<PhoneNumberSlimListPageAsync>> =
            slimList(PhoneNumberSlimListParams.none(), requestOptions)
    }
}
