// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.whatsapp

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.whatsapp.phonenumbers.PhoneNumberDeleteParams
import com.telnyx.sdk.models.whatsapp.phonenumbers.PhoneNumberGetParams
import com.telnyx.sdk.models.whatsapp.phonenumbers.PhoneNumberGetResponse
import com.telnyx.sdk.models.whatsapp.phonenumbers.PhoneNumberListPage
import com.telnyx.sdk.models.whatsapp.phonenumbers.PhoneNumberListParams
import com.telnyx.sdk.models.whatsapp.phonenumbers.PhoneNumberResendVerificationParams
import com.telnyx.sdk.models.whatsapp.phonenumbers.PhoneNumberRetrieveConversationWindowParams
import com.telnyx.sdk.models.whatsapp.phonenumbers.PhoneNumberRetrieveConversationWindowResponse
import com.telnyx.sdk.models.whatsapp.phonenumbers.PhoneNumberRetrievePhoneNumberParams
import com.telnyx.sdk.models.whatsapp.phonenumbers.PhoneNumberRetrievePhoneNumberResponse
import com.telnyx.sdk.models.whatsapp.phonenumbers.PhoneNumberVerifyParams
import com.telnyx.sdk.services.blocking.whatsapp.phonenumbers.CallingRoutingService
import com.telnyx.sdk.services.blocking.whatsapp.phonenumbers.CallingSettingService
import com.telnyx.sdk.services.blocking.whatsapp.phonenumbers.ConversationalComponentService
import com.telnyx.sdk.services.blocking.whatsapp.phonenumbers.ProfileService
import java.util.function.Consumer

/** Manage Whatsapp phone numbers */
interface PhoneNumberService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): PhoneNumberService

    /** Manage Whatsapp phone numbers */
    fun callingSettings(): CallingSettingService

    /** Manage Whatsapp phone numbers */
    fun profile(): ProfileService

    /** Manage Whatsapp phone numbers */
    fun conversationalComponents(): ConversationalComponentService

    /** Manage Whatsapp phone numbers */
    fun callingRouting(): CallingRoutingService

    /** Retrieve a list of the phone numbers registered for WhatsApp on your account. */
    fun list(): PhoneNumberListPage = list(PhoneNumberListParams.none())

    /** @see list */
    fun list(
        params: PhoneNumberListParams = PhoneNumberListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): PhoneNumberListPage

    /** @see list */
    fun list(params: PhoneNumberListParams = PhoneNumberListParams.none()): PhoneNumberListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): PhoneNumberListPage =
        list(PhoneNumberListParams.none(), requestOptions)

    /** Delete a phone number's WhatsApp registration from your account. */
    fun delete(phoneNumber: String) = delete(phoneNumber, PhoneNumberDeleteParams.none())

    /** @see delete */
    fun delete(
        phoneNumber: String,
        params: PhoneNumberDeleteParams = PhoneNumberDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = delete(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

    /** @see delete */
    fun delete(
        phoneNumber: String,
        params: PhoneNumberDeleteParams = PhoneNumberDeleteParams.none(),
    ) = delete(phoneNumber, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: PhoneNumberDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    )

    /** @see delete */
    fun delete(params: PhoneNumberDeleteParams) = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(phoneNumber: String, requestOptions: RequestOptions) =
        delete(phoneNumber, PhoneNumberDeleteParams.none(), requestOptions)

    /** Retrieve a list of the phone numbers registered for WhatsApp on your account. */
    fun get(): PhoneNumberGetResponse = get(PhoneNumberGetParams.none())

    /** @see get */
    fun get(
        params: PhoneNumberGetParams = PhoneNumberGetParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): PhoneNumberGetResponse

    /** @see get */
    fun get(params: PhoneNumberGetParams = PhoneNumberGetParams.none()): PhoneNumberGetResponse =
        get(params, RequestOptions.none())

    /** @see get */
    fun get(requestOptions: RequestOptions): PhoneNumberGetResponse =
        get(PhoneNumberGetParams.none(), requestOptions)

    /** Resend the verification code for a phone number that is being registered with WhatsApp. */
    fun resendVerification(phoneNumber: String) =
        resendVerification(phoneNumber, PhoneNumberResendVerificationParams.none())

    /** @see resendVerification */
    fun resendVerification(
        phoneNumber: String,
        params: PhoneNumberResendVerificationParams = PhoneNumberResendVerificationParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = resendVerification(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

    /** @see resendVerification */
    fun resendVerification(
        phoneNumber: String,
        params: PhoneNumberResendVerificationParams = PhoneNumberResendVerificationParams.none(),
    ) = resendVerification(phoneNumber, params, RequestOptions.none())

    /** @see resendVerification */
    fun resendVerification(
        params: PhoneNumberResendVerificationParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    )

    /** @see resendVerification */
    fun resendVerification(params: PhoneNumberResendVerificationParams) =
        resendVerification(params, RequestOptions.none())

    /** @see resendVerification */
    fun resendVerification(phoneNumber: String, requestOptions: RequestOptions) =
        resendVerification(phoneNumber, PhoneNumberResendVerificationParams.none(), requestOptions)

    /**
     * Returns whether the 24-hour conversation window is currently open for a given
     * source/destination pair. If window_active is false, only template messages may be sent.
     */
    fun retrieveConversationWindow(
        phoneNumber: String,
        params: PhoneNumberRetrieveConversationWindowParams,
    ): PhoneNumberRetrieveConversationWindowResponse =
        retrieveConversationWindow(phoneNumber, params, RequestOptions.none())

    /** @see retrieveConversationWindow */
    fun retrieveConversationWindow(
        phoneNumber: String,
        params: PhoneNumberRetrieveConversationWindowParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): PhoneNumberRetrieveConversationWindowResponse =
        retrieveConversationWindow(
            params.toBuilder().phoneNumber(phoneNumber).build(),
            requestOptions,
        )

    /** @see retrieveConversationWindow */
    fun retrieveConversationWindow(
        params: PhoneNumberRetrieveConversationWindowParams
    ): PhoneNumberRetrieveConversationWindowResponse =
        retrieveConversationWindow(params, RequestOptions.none())

    /** @see retrieveConversationWindow */
    fun retrieveConversationWindow(
        params: PhoneNumberRetrieveConversationWindowParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): PhoneNumberRetrieveConversationWindowResponse

    /**
     * Returns one WhatsApp phone number linked to the authenticated Telnyx account. For a
     * coexistence number in the `syncing` state, the response includes `sync_progress`.
     */
    fun retrievePhoneNumber(phoneNumber: String): PhoneNumberRetrievePhoneNumberResponse =
        retrievePhoneNumber(phoneNumber, PhoneNumberRetrievePhoneNumberParams.none())

    /** @see retrievePhoneNumber */
    fun retrievePhoneNumber(
        phoneNumber: String,
        params: PhoneNumberRetrievePhoneNumberParams = PhoneNumberRetrievePhoneNumberParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): PhoneNumberRetrievePhoneNumberResponse =
        retrievePhoneNumber(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

    /** @see retrievePhoneNumber */
    fun retrievePhoneNumber(
        phoneNumber: String,
        params: PhoneNumberRetrievePhoneNumberParams = PhoneNumberRetrievePhoneNumberParams.none(),
    ): PhoneNumberRetrievePhoneNumberResponse =
        retrievePhoneNumber(phoneNumber, params, RequestOptions.none())

    /** @see retrievePhoneNumber */
    fun retrievePhoneNumber(
        params: PhoneNumberRetrievePhoneNumberParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): PhoneNumberRetrievePhoneNumberResponse

    /** @see retrievePhoneNumber */
    fun retrievePhoneNumber(
        params: PhoneNumberRetrievePhoneNumberParams
    ): PhoneNumberRetrievePhoneNumberResponse = retrievePhoneNumber(params, RequestOptions.none())

    /** @see retrievePhoneNumber */
    fun retrievePhoneNumber(
        phoneNumber: String,
        requestOptions: RequestOptions,
    ): PhoneNumberRetrievePhoneNumberResponse =
        retrievePhoneNumber(
            phoneNumber,
            PhoneNumberRetrievePhoneNumberParams.none(),
            requestOptions,
        )

    /** Submit the verification code to complete WhatsApp registration of a phone number. */
    fun verify(phoneNumber: String, params: PhoneNumberVerifyParams) =
        verify(phoneNumber, params, RequestOptions.none())

    /** @see verify */
    fun verify(
        phoneNumber: String,
        params: PhoneNumberVerifyParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = verify(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

    /** @see verify */
    fun verify(params: PhoneNumberVerifyParams) = verify(params, RequestOptions.none())

    /** @see verify */
    fun verify(
        params: PhoneNumberVerifyParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    )

    /**
     * A view of [PhoneNumberService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): PhoneNumberService.WithRawResponse

        /** Manage Whatsapp phone numbers */
        fun callingSettings(): CallingSettingService.WithRawResponse

        /** Manage Whatsapp phone numbers */
        fun profile(): ProfileService.WithRawResponse

        /** Manage Whatsapp phone numbers */
        fun conversationalComponents(): ConversationalComponentService.WithRawResponse

        /** Manage Whatsapp phone numbers */
        fun callingRouting(): CallingRoutingService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /whatsapp/phone_numbers`, but is otherwise the same
         * as [PhoneNumberService.list].
         */
        @MustBeClosed
        fun list(): HttpResponseFor<PhoneNumberListPage> = list(PhoneNumberListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: PhoneNumberListParams = PhoneNumberListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<PhoneNumberListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            params: PhoneNumberListParams = PhoneNumberListParams.none()
        ): HttpResponseFor<PhoneNumberListPage> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<PhoneNumberListPage> =
            list(PhoneNumberListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /whatsapp/phone_numbers/{phone_number}`, but is
         * otherwise the same as [PhoneNumberService.delete].
         */
        @MustBeClosed
        fun delete(phoneNumber: String): HttpResponse =
            delete(phoneNumber, PhoneNumberDeleteParams.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            phoneNumber: String,
            params: PhoneNumberDeleteParams = PhoneNumberDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse =
            delete(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(
            phoneNumber: String,
            params: PhoneNumberDeleteParams = PhoneNumberDeleteParams.none(),
        ): HttpResponse = delete(phoneNumber, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: PhoneNumberDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see delete */
        @MustBeClosed
        fun delete(params: PhoneNumberDeleteParams): HttpResponse =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(phoneNumber: String, requestOptions: RequestOptions): HttpResponse =
            delete(phoneNumber, PhoneNumberDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /whatsapp/phone_numbers`, but is otherwise the same
         * as [PhoneNumberService.get].
         */
        @MustBeClosed
        fun get(): HttpResponseFor<PhoneNumberGetResponse> = get(PhoneNumberGetParams.none())

        /** @see get */
        @MustBeClosed
        fun get(
            params: PhoneNumberGetParams = PhoneNumberGetParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<PhoneNumberGetResponse>

        /** @see get */
        @MustBeClosed
        fun get(
            params: PhoneNumberGetParams = PhoneNumberGetParams.none()
        ): HttpResponseFor<PhoneNumberGetResponse> = get(params, RequestOptions.none())

        /** @see get */
        @MustBeClosed
        fun get(requestOptions: RequestOptions): HttpResponseFor<PhoneNumberGetResponse> =
            get(PhoneNumberGetParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /whatsapp/phone_numbers/{phone_number}/resend_verification`, but is otherwise the same as
         * [PhoneNumberService.resendVerification].
         */
        @MustBeClosed
        fun resendVerification(phoneNumber: String): HttpResponse =
            resendVerification(phoneNumber, PhoneNumberResendVerificationParams.none())

        /** @see resendVerification */
        @MustBeClosed
        fun resendVerification(
            phoneNumber: String,
            params: PhoneNumberResendVerificationParams =
                PhoneNumberResendVerificationParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse =
            resendVerification(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

        /** @see resendVerification */
        @MustBeClosed
        fun resendVerification(
            phoneNumber: String,
            params: PhoneNumberResendVerificationParams = PhoneNumberResendVerificationParams.none(),
        ): HttpResponse = resendVerification(phoneNumber, params, RequestOptions.none())

        /** @see resendVerification */
        @MustBeClosed
        fun resendVerification(
            params: PhoneNumberResendVerificationParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see resendVerification */
        @MustBeClosed
        fun resendVerification(params: PhoneNumberResendVerificationParams): HttpResponse =
            resendVerification(params, RequestOptions.none())

        /** @see resendVerification */
        @MustBeClosed
        fun resendVerification(phoneNumber: String, requestOptions: RequestOptions): HttpResponse =
            resendVerification(
                phoneNumber,
                PhoneNumberResendVerificationParams.none(),
                requestOptions,
            )

        /**
         * Returns a raw HTTP response for `get
         * /whatsapp/phone_numbers/{phone_number}/conversation_window`, but is otherwise the same as
         * [PhoneNumberService.retrieveConversationWindow].
         */
        @MustBeClosed
        fun retrieveConversationWindow(
            phoneNumber: String,
            params: PhoneNumberRetrieveConversationWindowParams,
        ): HttpResponseFor<PhoneNumberRetrieveConversationWindowResponse> =
            retrieveConversationWindow(phoneNumber, params, RequestOptions.none())

        /** @see retrieveConversationWindow */
        @MustBeClosed
        fun retrieveConversationWindow(
            phoneNumber: String,
            params: PhoneNumberRetrieveConversationWindowParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<PhoneNumberRetrieveConversationWindowResponse> =
            retrieveConversationWindow(
                params.toBuilder().phoneNumber(phoneNumber).build(),
                requestOptions,
            )

        /** @see retrieveConversationWindow */
        @MustBeClosed
        fun retrieveConversationWindow(
            params: PhoneNumberRetrieveConversationWindowParams
        ): HttpResponseFor<PhoneNumberRetrieveConversationWindowResponse> =
            retrieveConversationWindow(params, RequestOptions.none())

        /** @see retrieveConversationWindow */
        @MustBeClosed
        fun retrieveConversationWindow(
            params: PhoneNumberRetrieveConversationWindowParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<PhoneNumberRetrieveConversationWindowResponse>

        /**
         * Returns a raw HTTP response for `get /whatsapp/phone_numbers/{phone_number}`, but is
         * otherwise the same as [PhoneNumberService.retrievePhoneNumber].
         */
        @MustBeClosed
        fun retrievePhoneNumber(
            phoneNumber: String
        ): HttpResponseFor<PhoneNumberRetrievePhoneNumberResponse> =
            retrievePhoneNumber(phoneNumber, PhoneNumberRetrievePhoneNumberParams.none())

        /** @see retrievePhoneNumber */
        @MustBeClosed
        fun retrievePhoneNumber(
            phoneNumber: String,
            params: PhoneNumberRetrievePhoneNumberParams =
                PhoneNumberRetrievePhoneNumberParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<PhoneNumberRetrievePhoneNumberResponse> =
            retrievePhoneNumber(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

        /** @see retrievePhoneNumber */
        @MustBeClosed
        fun retrievePhoneNumber(
            phoneNumber: String,
            params: PhoneNumberRetrievePhoneNumberParams =
                PhoneNumberRetrievePhoneNumberParams.none(),
        ): HttpResponseFor<PhoneNumberRetrievePhoneNumberResponse> =
            retrievePhoneNumber(phoneNumber, params, RequestOptions.none())

        /** @see retrievePhoneNumber */
        @MustBeClosed
        fun retrievePhoneNumber(
            params: PhoneNumberRetrievePhoneNumberParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<PhoneNumberRetrievePhoneNumberResponse>

        /** @see retrievePhoneNumber */
        @MustBeClosed
        fun retrievePhoneNumber(
            params: PhoneNumberRetrievePhoneNumberParams
        ): HttpResponseFor<PhoneNumberRetrievePhoneNumberResponse> =
            retrievePhoneNumber(params, RequestOptions.none())

        /** @see retrievePhoneNumber */
        @MustBeClosed
        fun retrievePhoneNumber(
            phoneNumber: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<PhoneNumberRetrievePhoneNumberResponse> =
            retrievePhoneNumber(
                phoneNumber,
                PhoneNumberRetrievePhoneNumberParams.none(),
                requestOptions,
            )

        /**
         * Returns a raw HTTP response for `post /whatsapp/phone_numbers/{phone_number}/verify`, but
         * is otherwise the same as [PhoneNumberService.verify].
         */
        @MustBeClosed
        fun verify(phoneNumber: String, params: PhoneNumberVerifyParams): HttpResponse =
            verify(phoneNumber, params, RequestOptions.none())

        /** @see verify */
        @MustBeClosed
        fun verify(
            phoneNumber: String,
            params: PhoneNumberVerifyParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse =
            verify(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

        /** @see verify */
        @MustBeClosed
        fun verify(params: PhoneNumberVerifyParams): HttpResponse =
            verify(params, RequestOptions.none())

        /** @see verify */
        @MustBeClosed
        fun verify(
            params: PhoneNumberVerifyParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse
    }
}
