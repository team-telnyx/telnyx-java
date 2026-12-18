// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.enterprises.reputation

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.enterprises.reputation.numbers.NumberAssociateParams
import com.telnyx.sdk.models.enterprises.reputation.numbers.NumberDisassociateParams
import com.telnyx.sdk.models.enterprises.reputation.numbers.NumberListPage
import com.telnyx.sdk.models.enterprises.reputation.numbers.NumberListParams
import com.telnyx.sdk.models.enterprises.reputation.numbers.NumberOwnershipConfirmParams
import com.telnyx.sdk.models.enterprises.reputation.numbers.NumberRefreshParams
import com.telnyx.sdk.models.enterprises.reputation.numbers.NumberRefreshResponse
import com.telnyx.sdk.models.enterprises.reputation.numbers.NumberRetrieveOwnershipParams
import com.telnyx.sdk.models.enterprises.reputation.numbers.NumberRetrieveOwnershipResponse
import com.telnyx.sdk.models.enterprises.reputation.numbers.NumberRetrieveParams
import com.telnyx.sdk.models.enterprises.reputation.numbers.ReputationPhoneNumberList
import com.telnyx.sdk.models.enterprises.reputation.numbers.ReputationPhoneNumberWithReputation
import java.util.function.Consumer

/** Phone-number reputation monitoring (spam-score lookup and tracking). */
interface NumberService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): NumberService

    /**
     * Retrieve one registered number with its latest reputation snapshot. The `phone_number` path
     * parameter is in E.164 format and must be URL-encoded (e.g. `%2B19493253498`).
     */
    fun retrieve(
        phoneNumber: String,
        params: NumberRetrieveParams,
    ): ReputationPhoneNumberWithReputation = retrieve(phoneNumber, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        phoneNumber: String,
        params: NumberRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ReputationPhoneNumberWithReputation =
        retrieve(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(params: NumberRetrieveParams): ReputationPhoneNumberWithReputation =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: NumberRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ReputationPhoneNumberWithReputation

    /**
     * Paginated list of phone numbers registered for reputation monitoring under this enterprise.
     * The response includes the latest reputation snapshot per number where one has been collected.
     */
    fun list(enterpriseId: String): NumberListPage = list(enterpriseId, NumberListParams.none())

    /** @see list */
    fun list(
        enterpriseId: String,
        params: NumberListParams = NumberListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NumberListPage = list(params.toBuilder().enterpriseId(enterpriseId).build(), requestOptions)

    /** @see list */
    fun list(
        enterpriseId: String,
        params: NumberListParams = NumberListParams.none(),
    ): NumberListPage = list(enterpriseId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: NumberListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NumberListPage

    /** @see list */
    fun list(params: NumberListParams): NumberListPage = list(params, RequestOptions.none())

    /** @see list */
    fun list(enterpriseId: String, requestOptions: RequestOptions): NumberListPage =
        list(enterpriseId, NumberListParams.none(), requestOptions)

    /**
     * Add up to 100 phone numbers to reputation monitoring on this enterprise. Each must be in
     * E.164 format (`+1NPANXXXXXX` for US/CA). A number in your Telnyx phone-number inventory is
     * accepted as `source: telnyx`; a number that is not is treated as hosted with another provider
     * and must meet the requirements below.
     *
     * **Prerequisite**: reputation must already be enabled on this enterprise (see `POST
     * .../reputation`).
     *
     * **Pricing:** This is a billable action. See https://telnyx.com/pricing/numbers for current
     * pricing.
     *
     * A phone number that is not in your Telnyx inventory is treated as a number hosted with
     * another provider (`source: external`). It must be a US local number, and the enterprise's
     * ownership proof must be approved first (`POST
     * /enterprises/{enterprise_id}/reputation/external_verification`); otherwise the request fails
     * with a 400 whose `detail` contains `external_verification_required`. Once the ownership proof
     * is approved, numbers hosted with another provider are still rejected while the reputation
     * settings report `loa_resign_required: true`: a 400 whose per-number `detail` has the form
     * `+13127367000: loa_resign_required: ...` (the `external_verification_required` check runs
     * first, so an unapproved proof is reported as that instead). To clear it, render the current
     * form (`GET .../reputation/loa` for its `template_version`, `POST .../reputation/loa` for the
     * PDF), sign and upload it to the Documents API, then `PATCH .../reputation/loa` with the new
     * `loa_document_id` and `loa_template_version`. The request is atomic, so one rejected number
     * fails the whole request; Telnyx-hosted numbers are only affected when the same request also
     * contains external numbers. Ownership of such numbers is checked every day.
     */
    fun associate(enterpriseId: String, params: NumberAssociateParams): ReputationPhoneNumberList =
        associate(enterpriseId, params, RequestOptions.none())

    /** @see associate */
    fun associate(
        enterpriseId: String,
        params: NumberAssociateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ReputationPhoneNumberList =
        associate(params.toBuilder().enterpriseId(enterpriseId).build(), requestOptions)

    /** @see associate */
    fun associate(params: NumberAssociateParams): ReputationPhoneNumberList =
        associate(params, RequestOptions.none())

    /** @see associate */
    fun associate(
        params: NumberAssociateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ReputationPhoneNumberList

    /**
     * Stop tracking the reputation of this phone number. The number itself remains in your
     * inventory; only the reputation registration is removed.
     */
    fun disassociate(phoneNumber: String, params: NumberDisassociateParams) =
        disassociate(phoneNumber, params, RequestOptions.none())

    /** @see disassociate */
    fun disassociate(
        phoneNumber: String,
        params: NumberDisassociateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = disassociate(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

    /** @see disassociate */
    fun disassociate(params: NumberDisassociateParams) = disassociate(params, RequestOptions.none())

    /** @see disassociate */
    fun disassociate(
        params: NumberDisassociateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    )

    /**
     * Answer an ownership question about a phone number hosted with another provider.
     *
     * Send `still_own: true` to confirm you still own a number whose `ownership_status` is
     * `pending_confirmation` or `flagged`; its status returns to `verified` and, after a carrier
     * change, the new carrier becomes the one on record.
     *
     * Send `still_own: false` to report that you no longer own the number. It is removed from
     * Number Reputation immediately, whatever its current status, and the response shows it with
     * `ownership_status: removed`.
     */
    fun ownershipConfirm(
        phoneNumber: String,
        params: NumberOwnershipConfirmParams,
    ): ReputationPhoneNumberWithReputation =
        ownershipConfirm(phoneNumber, params, RequestOptions.none())

    /** @see ownershipConfirm */
    fun ownershipConfirm(
        phoneNumber: String,
        params: NumberOwnershipConfirmParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ReputationPhoneNumberWithReputation =
        ownershipConfirm(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

    /** @see ownershipConfirm */
    fun ownershipConfirm(
        params: NumberOwnershipConfirmParams
    ): ReputationPhoneNumberWithReputation = ownershipConfirm(params, RequestOptions.none())

    /** @see ownershipConfirm */
    fun ownershipConfirm(
        params: NumberOwnershipConfirmParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ReputationPhoneNumberWithReputation

    /**
     * Immediately refresh the stored reputation data for the listed numbers. This is in addition to
     * the periodic refresh determined by `check_frequency`. Up to 100 numbers per call. The
     * response carries the kicked-off jobs; the actual refresh runs asynchronously.
     *
     * **Pricing:** Forcing a refresh performs live reputation lookups, which are billable. See
     * https://telnyx.com/pricing/numbers for current pricing.
     */
    fun refresh(enterpriseId: String, params: NumberRefreshParams): NumberRefreshResponse =
        refresh(enterpriseId, params, RequestOptions.none())

    /** @see refresh */
    fun refresh(
        enterpriseId: String,
        params: NumberRefreshParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NumberRefreshResponse =
        refresh(params.toBuilder().enterpriseId(enterpriseId).build(), requestOptions)

    /** @see refresh */
    fun refresh(params: NumberRefreshParams): NumberRefreshResponse =
        refresh(params, RequestOptions.none())

    /** @see refresh */
    fun refresh(
        params: NumberRefreshParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NumberRefreshResponse

    /**
     * Get the ownership status of a phone number, when it was last checked, the carrier recorded as
     * its baseline, and the history of ownership events.
     */
    fun retrieveOwnership(
        phoneNumber: String,
        params: NumberRetrieveOwnershipParams,
    ): NumberRetrieveOwnershipResponse =
        retrieveOwnership(phoneNumber, params, RequestOptions.none())

    /** @see retrieveOwnership */
    fun retrieveOwnership(
        phoneNumber: String,
        params: NumberRetrieveOwnershipParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NumberRetrieveOwnershipResponse =
        retrieveOwnership(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

    /** @see retrieveOwnership */
    fun retrieveOwnership(params: NumberRetrieveOwnershipParams): NumberRetrieveOwnershipResponse =
        retrieveOwnership(params, RequestOptions.none())

    /** @see retrieveOwnership */
    fun retrieveOwnership(
        params: NumberRetrieveOwnershipParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NumberRetrieveOwnershipResponse

    /** A view of [NumberService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): NumberService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get
         * /enterprises/{enterprise_id}/reputation/numbers/{phone_number}`, but is otherwise the
         * same as [NumberService.retrieve].
         */
        @MustBeClosed
        fun retrieve(
            phoneNumber: String,
            params: NumberRetrieveParams,
        ): HttpResponseFor<ReputationPhoneNumberWithReputation> =
            retrieve(phoneNumber, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            phoneNumber: String,
            params: NumberRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ReputationPhoneNumberWithReputation> =
            retrieve(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: NumberRetrieveParams
        ): HttpResponseFor<ReputationPhoneNumberWithReputation> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: NumberRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ReputationPhoneNumberWithReputation>

        /**
         * Returns a raw HTTP response for `get /enterprises/{enterprise_id}/reputation/numbers`,
         * but is otherwise the same as [NumberService.list].
         */
        @MustBeClosed
        fun list(enterpriseId: String): HttpResponseFor<NumberListPage> =
            list(enterpriseId, NumberListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            enterpriseId: String,
            params: NumberListParams = NumberListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NumberListPage> =
            list(params.toBuilder().enterpriseId(enterpriseId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(
            enterpriseId: String,
            params: NumberListParams = NumberListParams.none(),
        ): HttpResponseFor<NumberListPage> = list(enterpriseId, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: NumberListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NumberListPage>

        /** @see list */
        @MustBeClosed
        fun list(params: NumberListParams): HttpResponseFor<NumberListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            enterpriseId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<NumberListPage> =
            list(enterpriseId, NumberListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /enterprises/{enterprise_id}/reputation/numbers`,
         * but is otherwise the same as [NumberService.associate].
         */
        @MustBeClosed
        fun associate(
            enterpriseId: String,
            params: NumberAssociateParams,
        ): HttpResponseFor<ReputationPhoneNumberList> =
            associate(enterpriseId, params, RequestOptions.none())

        /** @see associate */
        @MustBeClosed
        fun associate(
            enterpriseId: String,
            params: NumberAssociateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ReputationPhoneNumberList> =
            associate(params.toBuilder().enterpriseId(enterpriseId).build(), requestOptions)

        /** @see associate */
        @MustBeClosed
        fun associate(params: NumberAssociateParams): HttpResponseFor<ReputationPhoneNumberList> =
            associate(params, RequestOptions.none())

        /** @see associate */
        @MustBeClosed
        fun associate(
            params: NumberAssociateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ReputationPhoneNumberList>

        /**
         * Returns a raw HTTP response for `delete
         * /enterprises/{enterprise_id}/reputation/numbers/{phone_number}`, but is otherwise the
         * same as [NumberService.disassociate].
         */
        @MustBeClosed
        fun disassociate(phoneNumber: String, params: NumberDisassociateParams): HttpResponse =
            disassociate(phoneNumber, params, RequestOptions.none())

        /** @see disassociate */
        @MustBeClosed
        fun disassociate(
            phoneNumber: String,
            params: NumberDisassociateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse =
            disassociate(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

        /** @see disassociate */
        @MustBeClosed
        fun disassociate(params: NumberDisassociateParams): HttpResponse =
            disassociate(params, RequestOptions.none())

        /** @see disassociate */
        @MustBeClosed
        fun disassociate(
            params: NumberDisassociateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /**
         * Returns a raw HTTP response for `post
         * /enterprises/{enterprise_id}/reputation/numbers/{phone_number}/ownership_confirm`, but is
         * otherwise the same as [NumberService.ownershipConfirm].
         */
        @MustBeClosed
        fun ownershipConfirm(
            phoneNumber: String,
            params: NumberOwnershipConfirmParams,
        ): HttpResponseFor<ReputationPhoneNumberWithReputation> =
            ownershipConfirm(phoneNumber, params, RequestOptions.none())

        /** @see ownershipConfirm */
        @MustBeClosed
        fun ownershipConfirm(
            phoneNumber: String,
            params: NumberOwnershipConfirmParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ReputationPhoneNumberWithReputation> =
            ownershipConfirm(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

        /** @see ownershipConfirm */
        @MustBeClosed
        fun ownershipConfirm(
            params: NumberOwnershipConfirmParams
        ): HttpResponseFor<ReputationPhoneNumberWithReputation> =
            ownershipConfirm(params, RequestOptions.none())

        /** @see ownershipConfirm */
        @MustBeClosed
        fun ownershipConfirm(
            params: NumberOwnershipConfirmParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ReputationPhoneNumberWithReputation>

        /**
         * Returns a raw HTTP response for `post
         * /enterprises/{enterprise_id}/reputation/numbers/refresh`, but is otherwise the same as
         * [NumberService.refresh].
         */
        @MustBeClosed
        fun refresh(
            enterpriseId: String,
            params: NumberRefreshParams,
        ): HttpResponseFor<NumberRefreshResponse> =
            refresh(enterpriseId, params, RequestOptions.none())

        /** @see refresh */
        @MustBeClosed
        fun refresh(
            enterpriseId: String,
            params: NumberRefreshParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NumberRefreshResponse> =
            refresh(params.toBuilder().enterpriseId(enterpriseId).build(), requestOptions)

        /** @see refresh */
        @MustBeClosed
        fun refresh(params: NumberRefreshParams): HttpResponseFor<NumberRefreshResponse> =
            refresh(params, RequestOptions.none())

        /** @see refresh */
        @MustBeClosed
        fun refresh(
            params: NumberRefreshParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NumberRefreshResponse>

        /**
         * Returns a raw HTTP response for `get
         * /enterprises/{enterprise_id}/reputation/numbers/{phone_number}/ownership`, but is
         * otherwise the same as [NumberService.retrieveOwnership].
         */
        @MustBeClosed
        fun retrieveOwnership(
            phoneNumber: String,
            params: NumberRetrieveOwnershipParams,
        ): HttpResponseFor<NumberRetrieveOwnershipResponse> =
            retrieveOwnership(phoneNumber, params, RequestOptions.none())

        /** @see retrieveOwnership */
        @MustBeClosed
        fun retrieveOwnership(
            phoneNumber: String,
            params: NumberRetrieveOwnershipParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NumberRetrieveOwnershipResponse> =
            retrieveOwnership(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

        /** @see retrieveOwnership */
        @MustBeClosed
        fun retrieveOwnership(
            params: NumberRetrieveOwnershipParams
        ): HttpResponseFor<NumberRetrieveOwnershipResponse> =
            retrieveOwnership(params, RequestOptions.none())

        /** @see retrieveOwnership */
        @MustBeClosed
        fun retrieveOwnership(
            params: NumberRetrieveOwnershipParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NumberRetrieveOwnershipResponse>
    }
}
