// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.phonenumbers

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.phonenumbers.actions.ActionChangeBundleStatusParams
import com.telnyx.sdk.models.phonenumbers.actions.ActionChangeBundleStatusResponse
import com.telnyx.sdk.models.phonenumbers.actions.ActionEnableEmergencyParams
import com.telnyx.sdk.models.phonenumbers.actions.ActionEnableEmergencyResponse
import com.telnyx.sdk.models.phonenumbers.actions.ActionUpdateDisablePidfloMimeParams
import com.telnyx.sdk.models.phonenumbers.actions.ActionUpdateDisablePidfloMimeResponse
import com.telnyx.sdk.models.phonenumbers.actions.ActionUpdateEnablePidfloMimeParams
import com.telnyx.sdk.models.phonenumbers.actions.ActionUpdateEnablePidfloMimeResponse
import com.telnyx.sdk.models.phonenumbers.actions.ActionVerifyOwnershipParams
import com.telnyx.sdk.models.phonenumbers.actions.ActionVerifyOwnershipResponse
import java.util.function.Consumer

/** Configure your phone numbers */
interface ActionService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ActionService

    /**
     * Adds the specified phone number to a bundle or removes it from a bundle according to the
     * requested status change. The response contains the phone number with its updated bundle
     * state.
     */
    fun changeBundleStatus(
        id: String,
        params: ActionChangeBundleStatusParams,
    ): ActionChangeBundleStatusResponse = changeBundleStatus(id, params, RequestOptions.none())

    /** @see changeBundleStatus */
    fun changeBundleStatus(
        id: String,
        params: ActionChangeBundleStatusParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ActionChangeBundleStatusResponse =
        changeBundleStatus(params.toBuilder().id(id).build(), requestOptions)

    /** @see changeBundleStatus */
    fun changeBundleStatus(
        params: ActionChangeBundleStatusParams
    ): ActionChangeBundleStatusResponse = changeBundleStatus(params, RequestOptions.none())

    /** @see changeBundleStatus */
    fun changeBundleStatus(
        params: ActionChangeBundleStatusParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ActionChangeBundleStatusResponse

    /**
     * Associates emergency-service settings with the specified phone number. The operation returns
     * the updated phone-number configuration when completed immediately or an accepted state when
     * processing continues asynchronously.
     */
    fun enableEmergency(
        id: String,
        params: ActionEnableEmergencyParams,
    ): ActionEnableEmergencyResponse = enableEmergency(id, params, RequestOptions.none())

    /** @see enableEmergency */
    fun enableEmergency(
        id: String,
        params: ActionEnableEmergencyParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ActionEnableEmergencyResponse =
        enableEmergency(params.toBuilder().id(id).build(), requestOptions)

    /** @see enableEmergency */
    fun enableEmergency(params: ActionEnableEmergencyParams): ActionEnableEmergencyResponse =
        enableEmergency(params, RequestOptions.none())

    /** @see enableEmergency */
    fun enableEmergency(
        params: ActionEnableEmergencyParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ActionEnableEmergencyResponse

    /**
     * Disable dynamic emergency calling with PIDF-LO MIME on this phone number. If standard
     * emergency calling is active, its registered address and configuration stay in effect. Send
     * the request without a body.
     */
    fun updateDisablePidfloMime(id: String): ActionUpdateDisablePidfloMimeResponse =
        updateDisablePidfloMime(id, ActionUpdateDisablePidfloMimeParams.none())

    /** @see updateDisablePidfloMime */
    fun updateDisablePidfloMime(
        id: String,
        params: ActionUpdateDisablePidfloMimeParams = ActionUpdateDisablePidfloMimeParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ActionUpdateDisablePidfloMimeResponse =
        updateDisablePidfloMime(params.toBuilder().id(id).build(), requestOptions)

    /** @see updateDisablePidfloMime */
    fun updateDisablePidfloMime(
        id: String,
        params: ActionUpdateDisablePidfloMimeParams = ActionUpdateDisablePidfloMimeParams.none(),
    ): ActionUpdateDisablePidfloMimeResponse =
        updateDisablePidfloMime(id, params, RequestOptions.none())

    /** @see updateDisablePidfloMime */
    fun updateDisablePidfloMime(
        params: ActionUpdateDisablePidfloMimeParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ActionUpdateDisablePidfloMimeResponse

    /** @see updateDisablePidfloMime */
    fun updateDisablePidfloMime(
        params: ActionUpdateDisablePidfloMimeParams
    ): ActionUpdateDisablePidfloMimeResponse =
        updateDisablePidfloMime(params, RequestOptions.none())

    /** @see updateDisablePidfloMime */
    fun updateDisablePidfloMime(
        id: String,
        requestOptions: RequestOptions,
    ): ActionUpdateDisablePidfloMimeResponse =
        updateDisablePidfloMime(id, ActionUpdateDisablePidfloMimeParams.none(), requestOptions)

    /**
     * Enable dynamic emergency calling so the caller can supply a location in a PIDF-LO MIME
     * attachment in the SIP INVITE. The account must have accepted the emergency calling terms, and
     * the number must be eligible for updates. Numbers using Operator Connect dynamic emergency
     * calling are ineligible. Standard emergency calling can remain active. Send the request
     * without a body.
     */
    fun updateEnablePidfloMime(id: String): ActionUpdateEnablePidfloMimeResponse =
        updateEnablePidfloMime(id, ActionUpdateEnablePidfloMimeParams.none())

    /** @see updateEnablePidfloMime */
    fun updateEnablePidfloMime(
        id: String,
        params: ActionUpdateEnablePidfloMimeParams = ActionUpdateEnablePidfloMimeParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ActionUpdateEnablePidfloMimeResponse =
        updateEnablePidfloMime(params.toBuilder().id(id).build(), requestOptions)

    /** @see updateEnablePidfloMime */
    fun updateEnablePidfloMime(
        id: String,
        params: ActionUpdateEnablePidfloMimeParams = ActionUpdateEnablePidfloMimeParams.none(),
    ): ActionUpdateEnablePidfloMimeResponse =
        updateEnablePidfloMime(id, params, RequestOptions.none())

    /** @see updateEnablePidfloMime */
    fun updateEnablePidfloMime(
        params: ActionUpdateEnablePidfloMimeParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ActionUpdateEnablePidfloMimeResponse

    /** @see updateEnablePidfloMime */
    fun updateEnablePidfloMime(
        params: ActionUpdateEnablePidfloMimeParams
    ): ActionUpdateEnablePidfloMimeResponse = updateEnablePidfloMime(params, RequestOptions.none())

    /** @see updateEnablePidfloMime */
    fun updateEnablePidfloMime(
        id: String,
        requestOptions: RequestOptions,
    ): ActionUpdateEnablePidfloMimeResponse =
        updateEnablePidfloMime(id, ActionUpdateEnablePidfloMimeParams.none(), requestOptions)

    /**
     * Verifies ownership of the provided phone numbers and returns a mapping of numbers to their
     * IDs, plus a list of numbers not found in the account.
     */
    fun verifyOwnership(params: ActionVerifyOwnershipParams): ActionVerifyOwnershipResponse =
        verifyOwnership(params, RequestOptions.none())

    /** @see verifyOwnership */
    fun verifyOwnership(
        params: ActionVerifyOwnershipParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ActionVerifyOwnershipResponse

    /** A view of [ActionService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): ActionService.WithRawResponse

        /**
         * Returns a raw HTTP response for `patch /phone_numbers/{id}/actions/bundle_status_change`,
         * but is otherwise the same as [ActionService.changeBundleStatus].
         */
        @MustBeClosed
        fun changeBundleStatus(
            id: String,
            params: ActionChangeBundleStatusParams,
        ): HttpResponseFor<ActionChangeBundleStatusResponse> =
            changeBundleStatus(id, params, RequestOptions.none())

        /** @see changeBundleStatus */
        @MustBeClosed
        fun changeBundleStatus(
            id: String,
            params: ActionChangeBundleStatusParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ActionChangeBundleStatusResponse> =
            changeBundleStatus(params.toBuilder().id(id).build(), requestOptions)

        /** @see changeBundleStatus */
        @MustBeClosed
        fun changeBundleStatus(
            params: ActionChangeBundleStatusParams
        ): HttpResponseFor<ActionChangeBundleStatusResponse> =
            changeBundleStatus(params, RequestOptions.none())

        /** @see changeBundleStatus */
        @MustBeClosed
        fun changeBundleStatus(
            params: ActionChangeBundleStatusParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ActionChangeBundleStatusResponse>

        /**
         * Returns a raw HTTP response for `post /phone_numbers/{id}/actions/enable_emergency`, but
         * is otherwise the same as [ActionService.enableEmergency].
         */
        @MustBeClosed
        fun enableEmergency(
            id: String,
            params: ActionEnableEmergencyParams,
        ): HttpResponseFor<ActionEnableEmergencyResponse> =
            enableEmergency(id, params, RequestOptions.none())

        /** @see enableEmergency */
        @MustBeClosed
        fun enableEmergency(
            id: String,
            params: ActionEnableEmergencyParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ActionEnableEmergencyResponse> =
            enableEmergency(params.toBuilder().id(id).build(), requestOptions)

        /** @see enableEmergency */
        @MustBeClosed
        fun enableEmergency(
            params: ActionEnableEmergencyParams
        ): HttpResponseFor<ActionEnableEmergencyResponse> =
            enableEmergency(params, RequestOptions.none())

        /** @see enableEmergency */
        @MustBeClosed
        fun enableEmergency(
            params: ActionEnableEmergencyParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ActionEnableEmergencyResponse>

        /**
         * Returns a raw HTTP response for `patch /phone_numbers/{id}/actions/disable_pidflo_mime`,
         * but is otherwise the same as [ActionService.updateDisablePidfloMime].
         */
        @MustBeClosed
        fun updateDisablePidfloMime(
            id: String
        ): HttpResponseFor<ActionUpdateDisablePidfloMimeResponse> =
            updateDisablePidfloMime(id, ActionUpdateDisablePidfloMimeParams.none())

        /** @see updateDisablePidfloMime */
        @MustBeClosed
        fun updateDisablePidfloMime(
            id: String,
            params: ActionUpdateDisablePidfloMimeParams =
                ActionUpdateDisablePidfloMimeParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ActionUpdateDisablePidfloMimeResponse> =
            updateDisablePidfloMime(params.toBuilder().id(id).build(), requestOptions)

        /** @see updateDisablePidfloMime */
        @MustBeClosed
        fun updateDisablePidfloMime(
            id: String,
            params: ActionUpdateDisablePidfloMimeParams = ActionUpdateDisablePidfloMimeParams.none(),
        ): HttpResponseFor<ActionUpdateDisablePidfloMimeResponse> =
            updateDisablePidfloMime(id, params, RequestOptions.none())

        /** @see updateDisablePidfloMime */
        @MustBeClosed
        fun updateDisablePidfloMime(
            params: ActionUpdateDisablePidfloMimeParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ActionUpdateDisablePidfloMimeResponse>

        /** @see updateDisablePidfloMime */
        @MustBeClosed
        fun updateDisablePidfloMime(
            params: ActionUpdateDisablePidfloMimeParams
        ): HttpResponseFor<ActionUpdateDisablePidfloMimeResponse> =
            updateDisablePidfloMime(params, RequestOptions.none())

        /** @see updateDisablePidfloMime */
        @MustBeClosed
        fun updateDisablePidfloMime(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ActionUpdateDisablePidfloMimeResponse> =
            updateDisablePidfloMime(id, ActionUpdateDisablePidfloMimeParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /phone_numbers/{id}/actions/enable_pidflo_mime`,
         * but is otherwise the same as [ActionService.updateEnablePidfloMime].
         */
        @MustBeClosed
        fun updateEnablePidfloMime(
            id: String
        ): HttpResponseFor<ActionUpdateEnablePidfloMimeResponse> =
            updateEnablePidfloMime(id, ActionUpdateEnablePidfloMimeParams.none())

        /** @see updateEnablePidfloMime */
        @MustBeClosed
        fun updateEnablePidfloMime(
            id: String,
            params: ActionUpdateEnablePidfloMimeParams = ActionUpdateEnablePidfloMimeParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ActionUpdateEnablePidfloMimeResponse> =
            updateEnablePidfloMime(params.toBuilder().id(id).build(), requestOptions)

        /** @see updateEnablePidfloMime */
        @MustBeClosed
        fun updateEnablePidfloMime(
            id: String,
            params: ActionUpdateEnablePidfloMimeParams = ActionUpdateEnablePidfloMimeParams.none(),
        ): HttpResponseFor<ActionUpdateEnablePidfloMimeResponse> =
            updateEnablePidfloMime(id, params, RequestOptions.none())

        /** @see updateEnablePidfloMime */
        @MustBeClosed
        fun updateEnablePidfloMime(
            params: ActionUpdateEnablePidfloMimeParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ActionUpdateEnablePidfloMimeResponse>

        /** @see updateEnablePidfloMime */
        @MustBeClosed
        fun updateEnablePidfloMime(
            params: ActionUpdateEnablePidfloMimeParams
        ): HttpResponseFor<ActionUpdateEnablePidfloMimeResponse> =
            updateEnablePidfloMime(params, RequestOptions.none())

        /** @see updateEnablePidfloMime */
        @MustBeClosed
        fun updateEnablePidfloMime(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ActionUpdateEnablePidfloMimeResponse> =
            updateEnablePidfloMime(id, ActionUpdateEnablePidfloMimeParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /phone_numbers/actions/verify_ownership`, but is
         * otherwise the same as [ActionService.verifyOwnership].
         */
        @MustBeClosed
        fun verifyOwnership(
            params: ActionVerifyOwnershipParams
        ): HttpResponseFor<ActionVerifyOwnershipResponse> =
            verifyOwnership(params, RequestOptions.none())

        /** @see verifyOwnership */
        @MustBeClosed
        fun verifyOwnership(
            params: ActionVerifyOwnershipParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ActionVerifyOwnershipResponse>
    }
}
