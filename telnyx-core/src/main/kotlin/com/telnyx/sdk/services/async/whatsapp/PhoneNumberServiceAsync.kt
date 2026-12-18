// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.whatsapp

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.whatsapp.phonenumbers.PhoneNumberDeleteParams
import com.telnyx.sdk.models.whatsapp.phonenumbers.PhoneNumberGetParams
import com.telnyx.sdk.models.whatsapp.phonenumbers.PhoneNumberGetResponse
import com.telnyx.sdk.models.whatsapp.phonenumbers.PhoneNumberListPageAsync
import com.telnyx.sdk.models.whatsapp.phonenumbers.PhoneNumberListParams
import com.telnyx.sdk.models.whatsapp.phonenumbers.PhoneNumberResendVerificationParams
import com.telnyx.sdk.models.whatsapp.phonenumbers.PhoneNumberRetrieveConversationWindowParams
import com.telnyx.sdk.models.whatsapp.phonenumbers.PhoneNumberRetrieveConversationWindowResponse
import com.telnyx.sdk.models.whatsapp.phonenumbers.PhoneNumberRetrievePhoneNumberParams
import com.telnyx.sdk.models.whatsapp.phonenumbers.PhoneNumberRetrievePhoneNumberResponse
import com.telnyx.sdk.models.whatsapp.phonenumbers.PhoneNumberVerifyParams
import com.telnyx.sdk.services.async.whatsapp.phonenumbers.CallingRoutingServiceAsync
import com.telnyx.sdk.services.async.whatsapp.phonenumbers.CallingSettingServiceAsync
import com.telnyx.sdk.services.async.whatsapp.phonenumbers.ConversationalComponentServiceAsync
import com.telnyx.sdk.services.async.whatsapp.phonenumbers.ProfileServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Manage Whatsapp phone numbers */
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

    /** Manage Whatsapp phone numbers */
    fun callingSettings(): CallingSettingServiceAsync

    /** Manage Whatsapp phone numbers */
    fun profile(): ProfileServiceAsync

    /** Manage Whatsapp phone numbers */
    fun conversationalComponents(): ConversationalComponentServiceAsync

    /** Manage Whatsapp phone numbers */
    fun callingRouting(): CallingRoutingServiceAsync

    /** Retrieve a list of the phone numbers registered for WhatsApp on your account. */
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

    /** Delete a phone number's WhatsApp registration from your account. */
    fun delete(phoneNumber: String): CompletableFuture<Void?> =
        delete(phoneNumber, PhoneNumberDeleteParams.none())

    /** @see delete */
    fun delete(
        phoneNumber: String,
        params: PhoneNumberDeleteParams = PhoneNumberDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> =
        delete(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

    /** @see delete */
    fun delete(
        phoneNumber: String,
        params: PhoneNumberDeleteParams = PhoneNumberDeleteParams.none(),
    ): CompletableFuture<Void?> = delete(phoneNumber, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: PhoneNumberDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /** @see delete */
    fun delete(params: PhoneNumberDeleteParams): CompletableFuture<Void?> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(phoneNumber: String, requestOptions: RequestOptions): CompletableFuture<Void?> =
        delete(phoneNumber, PhoneNumberDeleteParams.none(), requestOptions)

    /** Retrieve a list of the phone numbers registered for WhatsApp on your account. */
    fun get(): CompletableFuture<PhoneNumberGetResponse> = get(PhoneNumberGetParams.none())

    /** @see get */
    fun get(
        params: PhoneNumberGetParams = PhoneNumberGetParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<PhoneNumberGetResponse>

    /** @see get */
    fun get(
        params: PhoneNumberGetParams = PhoneNumberGetParams.none()
    ): CompletableFuture<PhoneNumberGetResponse> = get(params, RequestOptions.none())

    /** @see get */
    fun get(requestOptions: RequestOptions): CompletableFuture<PhoneNumberGetResponse> =
        get(PhoneNumberGetParams.none(), requestOptions)

    /** Resend the verification code for a phone number that is being registered with WhatsApp. */
    fun resendVerification(phoneNumber: String): CompletableFuture<Void?> =
        resendVerification(phoneNumber, PhoneNumberResendVerificationParams.none())

    /** @see resendVerification */
    fun resendVerification(
        phoneNumber: String,
        params: PhoneNumberResendVerificationParams = PhoneNumberResendVerificationParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> =
        resendVerification(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

    /** @see resendVerification */
    fun resendVerification(
        phoneNumber: String,
        params: PhoneNumberResendVerificationParams = PhoneNumberResendVerificationParams.none(),
    ): CompletableFuture<Void?> = resendVerification(phoneNumber, params, RequestOptions.none())

    /** @see resendVerification */
    fun resendVerification(
        params: PhoneNumberResendVerificationParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /** @see resendVerification */
    fun resendVerification(params: PhoneNumberResendVerificationParams): CompletableFuture<Void?> =
        resendVerification(params, RequestOptions.none())

    /** @see resendVerification */
    fun resendVerification(
        phoneNumber: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<Void?> =
        resendVerification(phoneNumber, PhoneNumberResendVerificationParams.none(), requestOptions)

    /**
     * Returns whether the 24-hour conversation window is currently open for a given
     * source/destination pair. If window_active is false, only template messages may be sent.
     */
    fun retrieveConversationWindow(
        phoneNumber: String,
        params: PhoneNumberRetrieveConversationWindowParams,
    ): CompletableFuture<PhoneNumberRetrieveConversationWindowResponse> =
        retrieveConversationWindow(phoneNumber, params, RequestOptions.none())

    /** @see retrieveConversationWindow */
    fun retrieveConversationWindow(
        phoneNumber: String,
        params: PhoneNumberRetrieveConversationWindowParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<PhoneNumberRetrieveConversationWindowResponse> =
        retrieveConversationWindow(
            params.toBuilder().phoneNumber(phoneNumber).build(),
            requestOptions,
        )

    /** @see retrieveConversationWindow */
    fun retrieveConversationWindow(
        params: PhoneNumberRetrieveConversationWindowParams
    ): CompletableFuture<PhoneNumberRetrieveConversationWindowResponse> =
        retrieveConversationWindow(params, RequestOptions.none())

    /** @see retrieveConversationWindow */
    fun retrieveConversationWindow(
        params: PhoneNumberRetrieveConversationWindowParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<PhoneNumberRetrieveConversationWindowResponse>

    /**
     * Returns one WhatsApp phone number linked to the authenticated Telnyx account. For a
     * coexistence number in the `syncing` state, the response includes `sync_progress`.
     */
    fun retrievePhoneNumber(
        phoneNumber: String
    ): CompletableFuture<PhoneNumberRetrievePhoneNumberResponse> =
        retrievePhoneNumber(phoneNumber, PhoneNumberRetrievePhoneNumberParams.none())

    /** @see retrievePhoneNumber */
    fun retrievePhoneNumber(
        phoneNumber: String,
        params: PhoneNumberRetrievePhoneNumberParams = PhoneNumberRetrievePhoneNumberParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<PhoneNumberRetrievePhoneNumberResponse> =
        retrievePhoneNumber(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

    /** @see retrievePhoneNumber */
    fun retrievePhoneNumber(
        phoneNumber: String,
        params: PhoneNumberRetrievePhoneNumberParams = PhoneNumberRetrievePhoneNumberParams.none(),
    ): CompletableFuture<PhoneNumberRetrievePhoneNumberResponse> =
        retrievePhoneNumber(phoneNumber, params, RequestOptions.none())

    /** @see retrievePhoneNumber */
    fun retrievePhoneNumber(
        params: PhoneNumberRetrievePhoneNumberParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<PhoneNumberRetrievePhoneNumberResponse>

    /** @see retrievePhoneNumber */
    fun retrievePhoneNumber(
        params: PhoneNumberRetrievePhoneNumberParams
    ): CompletableFuture<PhoneNumberRetrievePhoneNumberResponse> =
        retrievePhoneNumber(params, RequestOptions.none())

    /** @see retrievePhoneNumber */
    fun retrievePhoneNumber(
        phoneNumber: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<PhoneNumberRetrievePhoneNumberResponse> =
        retrievePhoneNumber(
            phoneNumber,
            PhoneNumberRetrievePhoneNumberParams.none(),
            requestOptions,
        )

    /** Submit the verification code to complete WhatsApp registration of a phone number. */
    fun verify(phoneNumber: String, params: PhoneNumberVerifyParams): CompletableFuture<Void?> =
        verify(phoneNumber, params, RequestOptions.none())

    /** @see verify */
    fun verify(
        phoneNumber: String,
        params: PhoneNumberVerifyParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> =
        verify(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

    /** @see verify */
    fun verify(params: PhoneNumberVerifyParams): CompletableFuture<Void?> =
        verify(params, RequestOptions.none())

    /** @see verify */
    fun verify(
        params: PhoneNumberVerifyParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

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

        /** Manage Whatsapp phone numbers */
        fun callingSettings(): CallingSettingServiceAsync.WithRawResponse

        /** Manage Whatsapp phone numbers */
        fun profile(): ProfileServiceAsync.WithRawResponse

        /** Manage Whatsapp phone numbers */
        fun conversationalComponents(): ConversationalComponentServiceAsync.WithRawResponse

        /** Manage Whatsapp phone numbers */
        fun callingRouting(): CallingRoutingServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /whatsapp/phone_numbers`, but is otherwise the same
         * as [PhoneNumberServiceAsync.list].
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
         * Returns a raw HTTP response for `delete /whatsapp/phone_numbers/{phone_number}`, but is
         * otherwise the same as [PhoneNumberServiceAsync.delete].
         */
        fun delete(phoneNumber: String): CompletableFuture<HttpResponse> =
            delete(phoneNumber, PhoneNumberDeleteParams.none())

        /** @see delete */
        fun delete(
            phoneNumber: String,
            params: PhoneNumberDeleteParams = PhoneNumberDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            delete(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

        /** @see delete */
        fun delete(
            phoneNumber: String,
            params: PhoneNumberDeleteParams = PhoneNumberDeleteParams.none(),
        ): CompletableFuture<HttpResponse> = delete(phoneNumber, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: PhoneNumberDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /** @see delete */
        fun delete(params: PhoneNumberDeleteParams): CompletableFuture<HttpResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            phoneNumber: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> =
            delete(phoneNumber, PhoneNumberDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /whatsapp/phone_numbers`, but is otherwise the same
         * as [PhoneNumberServiceAsync.get].
         */
        fun get(): CompletableFuture<HttpResponseFor<PhoneNumberGetResponse>> =
            get(PhoneNumberGetParams.none())

        /** @see get */
        fun get(
            params: PhoneNumberGetParams = PhoneNumberGetParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<PhoneNumberGetResponse>>

        /** @see get */
        fun get(
            params: PhoneNumberGetParams = PhoneNumberGetParams.none()
        ): CompletableFuture<HttpResponseFor<PhoneNumberGetResponse>> =
            get(params, RequestOptions.none())

        /** @see get */
        fun get(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<PhoneNumberGetResponse>> =
            get(PhoneNumberGetParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /whatsapp/phone_numbers/{phone_number}/resend_verification`, but is otherwise the same as
         * [PhoneNumberServiceAsync.resendVerification].
         */
        fun resendVerification(phoneNumber: String): CompletableFuture<HttpResponse> =
            resendVerification(phoneNumber, PhoneNumberResendVerificationParams.none())

        /** @see resendVerification */
        fun resendVerification(
            phoneNumber: String,
            params: PhoneNumberResendVerificationParams =
                PhoneNumberResendVerificationParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            resendVerification(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

        /** @see resendVerification */
        fun resendVerification(
            phoneNumber: String,
            params: PhoneNumberResendVerificationParams = PhoneNumberResendVerificationParams.none(),
        ): CompletableFuture<HttpResponse> =
            resendVerification(phoneNumber, params, RequestOptions.none())

        /** @see resendVerification */
        fun resendVerification(
            params: PhoneNumberResendVerificationParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /** @see resendVerification */
        fun resendVerification(
            params: PhoneNumberResendVerificationParams
        ): CompletableFuture<HttpResponse> = resendVerification(params, RequestOptions.none())

        /** @see resendVerification */
        fun resendVerification(
            phoneNumber: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> =
            resendVerification(
                phoneNumber,
                PhoneNumberResendVerificationParams.none(),
                requestOptions,
            )

        /**
         * Returns a raw HTTP response for `get
         * /whatsapp/phone_numbers/{phone_number}/conversation_window`, but is otherwise the same as
         * [PhoneNumberServiceAsync.retrieveConversationWindow].
         */
        fun retrieveConversationWindow(
            phoneNumber: String,
            params: PhoneNumberRetrieveConversationWindowParams,
        ): CompletableFuture<HttpResponseFor<PhoneNumberRetrieveConversationWindowResponse>> =
            retrieveConversationWindow(phoneNumber, params, RequestOptions.none())

        /** @see retrieveConversationWindow */
        fun retrieveConversationWindow(
            phoneNumber: String,
            params: PhoneNumberRetrieveConversationWindowParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<PhoneNumberRetrieveConversationWindowResponse>> =
            retrieveConversationWindow(
                params.toBuilder().phoneNumber(phoneNumber).build(),
                requestOptions,
            )

        /** @see retrieveConversationWindow */
        fun retrieveConversationWindow(
            params: PhoneNumberRetrieveConversationWindowParams
        ): CompletableFuture<HttpResponseFor<PhoneNumberRetrieveConversationWindowResponse>> =
            retrieveConversationWindow(params, RequestOptions.none())

        /** @see retrieveConversationWindow */
        fun retrieveConversationWindow(
            params: PhoneNumberRetrieveConversationWindowParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<PhoneNumberRetrieveConversationWindowResponse>>

        /**
         * Returns a raw HTTP response for `get /whatsapp/phone_numbers/{phone_number}`, but is
         * otherwise the same as [PhoneNumberServiceAsync.retrievePhoneNumber].
         */
        fun retrievePhoneNumber(
            phoneNumber: String
        ): CompletableFuture<HttpResponseFor<PhoneNumberRetrievePhoneNumberResponse>> =
            retrievePhoneNumber(phoneNumber, PhoneNumberRetrievePhoneNumberParams.none())

        /** @see retrievePhoneNumber */
        fun retrievePhoneNumber(
            phoneNumber: String,
            params: PhoneNumberRetrievePhoneNumberParams =
                PhoneNumberRetrievePhoneNumberParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<PhoneNumberRetrievePhoneNumberResponse>> =
            retrievePhoneNumber(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

        /** @see retrievePhoneNumber */
        fun retrievePhoneNumber(
            phoneNumber: String,
            params: PhoneNumberRetrievePhoneNumberParams =
                PhoneNumberRetrievePhoneNumberParams.none(),
        ): CompletableFuture<HttpResponseFor<PhoneNumberRetrievePhoneNumberResponse>> =
            retrievePhoneNumber(phoneNumber, params, RequestOptions.none())

        /** @see retrievePhoneNumber */
        fun retrievePhoneNumber(
            params: PhoneNumberRetrievePhoneNumberParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<PhoneNumberRetrievePhoneNumberResponse>>

        /** @see retrievePhoneNumber */
        fun retrievePhoneNumber(
            params: PhoneNumberRetrievePhoneNumberParams
        ): CompletableFuture<HttpResponseFor<PhoneNumberRetrievePhoneNumberResponse>> =
            retrievePhoneNumber(params, RequestOptions.none())

        /** @see retrievePhoneNumber */
        fun retrievePhoneNumber(
            phoneNumber: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<PhoneNumberRetrievePhoneNumberResponse>> =
            retrievePhoneNumber(
                phoneNumber,
                PhoneNumberRetrievePhoneNumberParams.none(),
                requestOptions,
            )

        /**
         * Returns a raw HTTP response for `post /whatsapp/phone_numbers/{phone_number}/verify`, but
         * is otherwise the same as [PhoneNumberServiceAsync.verify].
         */
        fun verify(
            phoneNumber: String,
            params: PhoneNumberVerifyParams,
        ): CompletableFuture<HttpResponse> = verify(phoneNumber, params, RequestOptions.none())

        /** @see verify */
        fun verify(
            phoneNumber: String,
            params: PhoneNumberVerifyParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            verify(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

        /** @see verify */
        fun verify(params: PhoneNumberVerifyParams): CompletableFuture<HttpResponse> =
            verify(params, RequestOptions.none())

        /** @see verify */
        fun verify(
            params: PhoneNumberVerifyParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>
    }
}
