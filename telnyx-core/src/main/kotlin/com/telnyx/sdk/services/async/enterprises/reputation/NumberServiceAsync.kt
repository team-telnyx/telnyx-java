// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.enterprises.reputation

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.enterprises.reputation.numbers.NumberAssociateParams
import com.telnyx.sdk.models.enterprises.reputation.numbers.NumberDisassociateParams
import com.telnyx.sdk.models.enterprises.reputation.numbers.NumberListPageAsync
import com.telnyx.sdk.models.enterprises.reputation.numbers.NumberListParams
import com.telnyx.sdk.models.enterprises.reputation.numbers.NumberOwnershipConfirmParams
import com.telnyx.sdk.models.enterprises.reputation.numbers.NumberRefreshParams
import com.telnyx.sdk.models.enterprises.reputation.numbers.NumberRefreshResponse
import com.telnyx.sdk.models.enterprises.reputation.numbers.NumberRetrieveOwnershipParams
import com.telnyx.sdk.models.enterprises.reputation.numbers.NumberRetrieveOwnershipResponse
import com.telnyx.sdk.models.enterprises.reputation.numbers.NumberRetrieveParams
import com.telnyx.sdk.models.enterprises.reputation.numbers.ReputationPhoneNumberList
import com.telnyx.sdk.models.enterprises.reputation.numbers.ReputationPhoneNumberWithReputation
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Phone-number reputation monitoring (spam-score lookup and tracking). */
interface NumberServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): NumberServiceAsync

    /**
     * Retrieve one registered number with its latest reputation snapshot. The `phone_number` path
     * parameter is in E.164 format and must be URL-encoded (e.g. `%2B19493253498`).
     */
    fun retrieve(
        phoneNumber: String,
        params: NumberRetrieveParams,
    ): CompletableFuture<ReputationPhoneNumberWithReputation> =
        retrieve(phoneNumber, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        phoneNumber: String,
        params: NumberRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ReputationPhoneNumberWithReputation> =
        retrieve(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        params: NumberRetrieveParams
    ): CompletableFuture<ReputationPhoneNumberWithReputation> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: NumberRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ReputationPhoneNumberWithReputation>

    /**
     * Paginated list of phone numbers registered for reputation monitoring under this enterprise.
     * The response includes the latest reputation snapshot per number where one has been collected.
     */
    fun list(enterpriseId: String): CompletableFuture<NumberListPageAsync> =
        list(enterpriseId, NumberListParams.none())

    /** @see list */
    fun list(
        enterpriseId: String,
        params: NumberListParams = NumberListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NumberListPageAsync> =
        list(params.toBuilder().enterpriseId(enterpriseId).build(), requestOptions)

    /** @see list */
    fun list(
        enterpriseId: String,
        params: NumberListParams = NumberListParams.none(),
    ): CompletableFuture<NumberListPageAsync> = list(enterpriseId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: NumberListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NumberListPageAsync>

    /** @see list */
    fun list(params: NumberListParams): CompletableFuture<NumberListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        enterpriseId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<NumberListPageAsync> =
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
    fun associate(
        enterpriseId: String,
        params: NumberAssociateParams,
    ): CompletableFuture<ReputationPhoneNumberList> =
        associate(enterpriseId, params, RequestOptions.none())

    /** @see associate */
    fun associate(
        enterpriseId: String,
        params: NumberAssociateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ReputationPhoneNumberList> =
        associate(params.toBuilder().enterpriseId(enterpriseId).build(), requestOptions)

    /** @see associate */
    fun associate(params: NumberAssociateParams): CompletableFuture<ReputationPhoneNumberList> =
        associate(params, RequestOptions.none())

    /** @see associate */
    fun associate(
        params: NumberAssociateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ReputationPhoneNumberList>

    /**
     * Stop tracking the reputation of this phone number. The number itself remains in your
     * inventory; only the reputation registration is removed.
     */
    fun disassociate(
        phoneNumber: String,
        params: NumberDisassociateParams,
    ): CompletableFuture<Void?> = disassociate(phoneNumber, params, RequestOptions.none())

    /** @see disassociate */
    fun disassociate(
        phoneNumber: String,
        params: NumberDisassociateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> =
        disassociate(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

    /** @see disassociate */
    fun disassociate(params: NumberDisassociateParams): CompletableFuture<Void?> =
        disassociate(params, RequestOptions.none())

    /** @see disassociate */
    fun disassociate(
        params: NumberDisassociateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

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
    ): CompletableFuture<ReputationPhoneNumberWithReputation> =
        ownershipConfirm(phoneNumber, params, RequestOptions.none())

    /** @see ownershipConfirm */
    fun ownershipConfirm(
        phoneNumber: String,
        params: NumberOwnershipConfirmParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ReputationPhoneNumberWithReputation> =
        ownershipConfirm(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

    /** @see ownershipConfirm */
    fun ownershipConfirm(
        params: NumberOwnershipConfirmParams
    ): CompletableFuture<ReputationPhoneNumberWithReputation> =
        ownershipConfirm(params, RequestOptions.none())

    /** @see ownershipConfirm */
    fun ownershipConfirm(
        params: NumberOwnershipConfirmParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ReputationPhoneNumberWithReputation>

    /**
     * Immediately refresh the stored reputation data for the listed numbers. This is in addition to
     * the periodic refresh determined by `check_frequency`. Up to 100 numbers per call. The
     * response carries the kicked-off jobs; the actual refresh runs asynchronously.
     *
     * **Pricing:** Forcing a refresh performs live reputation lookups, which are billable. See
     * https://telnyx.com/pricing/numbers for current pricing.
     */
    fun refresh(
        enterpriseId: String,
        params: NumberRefreshParams,
    ): CompletableFuture<NumberRefreshResponse> =
        refresh(enterpriseId, params, RequestOptions.none())

    /** @see refresh */
    fun refresh(
        enterpriseId: String,
        params: NumberRefreshParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NumberRefreshResponse> =
        refresh(params.toBuilder().enterpriseId(enterpriseId).build(), requestOptions)

    /** @see refresh */
    fun refresh(params: NumberRefreshParams): CompletableFuture<NumberRefreshResponse> =
        refresh(params, RequestOptions.none())

    /** @see refresh */
    fun refresh(
        params: NumberRefreshParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NumberRefreshResponse>

    /**
     * Get the ownership status of a phone number, when it was last checked, the carrier recorded as
     * its baseline, and the history of ownership events.
     */
    fun retrieveOwnership(
        phoneNumber: String,
        params: NumberRetrieveOwnershipParams,
    ): CompletableFuture<NumberRetrieveOwnershipResponse> =
        retrieveOwnership(phoneNumber, params, RequestOptions.none())

    /** @see retrieveOwnership */
    fun retrieveOwnership(
        phoneNumber: String,
        params: NumberRetrieveOwnershipParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NumberRetrieveOwnershipResponse> =
        retrieveOwnership(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

    /** @see retrieveOwnership */
    fun retrieveOwnership(
        params: NumberRetrieveOwnershipParams
    ): CompletableFuture<NumberRetrieveOwnershipResponse> =
        retrieveOwnership(params, RequestOptions.none())

    /** @see retrieveOwnership */
    fun retrieveOwnership(
        params: NumberRetrieveOwnershipParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NumberRetrieveOwnershipResponse>

    /**
     * A view of [NumberServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): NumberServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get
         * /enterprises/{enterprise_id}/reputation/numbers/{phone_number}`, but is otherwise the
         * same as [NumberServiceAsync.retrieve].
         */
        fun retrieve(
            phoneNumber: String,
            params: NumberRetrieveParams,
        ): CompletableFuture<HttpResponseFor<ReputationPhoneNumberWithReputation>> =
            retrieve(phoneNumber, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            phoneNumber: String,
            params: NumberRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ReputationPhoneNumberWithReputation>> =
            retrieve(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            params: NumberRetrieveParams
        ): CompletableFuture<HttpResponseFor<ReputationPhoneNumberWithReputation>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: NumberRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ReputationPhoneNumberWithReputation>>

        /**
         * Returns a raw HTTP response for `get /enterprises/{enterprise_id}/reputation/numbers`,
         * but is otherwise the same as [NumberServiceAsync.list].
         */
        fun list(enterpriseId: String): CompletableFuture<HttpResponseFor<NumberListPageAsync>> =
            list(enterpriseId, NumberListParams.none())

        /** @see list */
        fun list(
            enterpriseId: String,
            params: NumberListParams = NumberListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NumberListPageAsync>> =
            list(params.toBuilder().enterpriseId(enterpriseId).build(), requestOptions)

        /** @see list */
        fun list(
            enterpriseId: String,
            params: NumberListParams = NumberListParams.none(),
        ): CompletableFuture<HttpResponseFor<NumberListPageAsync>> =
            list(enterpriseId, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: NumberListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NumberListPageAsync>>

        /** @see list */
        fun list(
            params: NumberListParams
        ): CompletableFuture<HttpResponseFor<NumberListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            enterpriseId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<NumberListPageAsync>> =
            list(enterpriseId, NumberListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /enterprises/{enterprise_id}/reputation/numbers`,
         * but is otherwise the same as [NumberServiceAsync.associate].
         */
        fun associate(
            enterpriseId: String,
            params: NumberAssociateParams,
        ): CompletableFuture<HttpResponseFor<ReputationPhoneNumberList>> =
            associate(enterpriseId, params, RequestOptions.none())

        /** @see associate */
        fun associate(
            enterpriseId: String,
            params: NumberAssociateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ReputationPhoneNumberList>> =
            associate(params.toBuilder().enterpriseId(enterpriseId).build(), requestOptions)

        /** @see associate */
        fun associate(
            params: NumberAssociateParams
        ): CompletableFuture<HttpResponseFor<ReputationPhoneNumberList>> =
            associate(params, RequestOptions.none())

        /** @see associate */
        fun associate(
            params: NumberAssociateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ReputationPhoneNumberList>>

        /**
         * Returns a raw HTTP response for `delete
         * /enterprises/{enterprise_id}/reputation/numbers/{phone_number}`, but is otherwise the
         * same as [NumberServiceAsync.disassociate].
         */
        fun disassociate(
            phoneNumber: String,
            params: NumberDisassociateParams,
        ): CompletableFuture<HttpResponse> =
            disassociate(phoneNumber, params, RequestOptions.none())

        /** @see disassociate */
        fun disassociate(
            phoneNumber: String,
            params: NumberDisassociateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            disassociate(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

        /** @see disassociate */
        fun disassociate(params: NumberDisassociateParams): CompletableFuture<HttpResponse> =
            disassociate(params, RequestOptions.none())

        /** @see disassociate */
        fun disassociate(
            params: NumberDisassociateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /**
         * Returns a raw HTTP response for `post
         * /enterprises/{enterprise_id}/reputation/numbers/{phone_number}/ownership_confirm`, but is
         * otherwise the same as [NumberServiceAsync.ownershipConfirm].
         */
        fun ownershipConfirm(
            phoneNumber: String,
            params: NumberOwnershipConfirmParams,
        ): CompletableFuture<HttpResponseFor<ReputationPhoneNumberWithReputation>> =
            ownershipConfirm(phoneNumber, params, RequestOptions.none())

        /** @see ownershipConfirm */
        fun ownershipConfirm(
            phoneNumber: String,
            params: NumberOwnershipConfirmParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ReputationPhoneNumberWithReputation>> =
            ownershipConfirm(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

        /** @see ownershipConfirm */
        fun ownershipConfirm(
            params: NumberOwnershipConfirmParams
        ): CompletableFuture<HttpResponseFor<ReputationPhoneNumberWithReputation>> =
            ownershipConfirm(params, RequestOptions.none())

        /** @see ownershipConfirm */
        fun ownershipConfirm(
            params: NumberOwnershipConfirmParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ReputationPhoneNumberWithReputation>>

        /**
         * Returns a raw HTTP response for `post
         * /enterprises/{enterprise_id}/reputation/numbers/refresh`, but is otherwise the same as
         * [NumberServiceAsync.refresh].
         */
        fun refresh(
            enterpriseId: String,
            params: NumberRefreshParams,
        ): CompletableFuture<HttpResponseFor<NumberRefreshResponse>> =
            refresh(enterpriseId, params, RequestOptions.none())

        /** @see refresh */
        fun refresh(
            enterpriseId: String,
            params: NumberRefreshParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NumberRefreshResponse>> =
            refresh(params.toBuilder().enterpriseId(enterpriseId).build(), requestOptions)

        /** @see refresh */
        fun refresh(
            params: NumberRefreshParams
        ): CompletableFuture<HttpResponseFor<NumberRefreshResponse>> =
            refresh(params, RequestOptions.none())

        /** @see refresh */
        fun refresh(
            params: NumberRefreshParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NumberRefreshResponse>>

        /**
         * Returns a raw HTTP response for `get
         * /enterprises/{enterprise_id}/reputation/numbers/{phone_number}/ownership`, but is
         * otherwise the same as [NumberServiceAsync.retrieveOwnership].
         */
        fun retrieveOwnership(
            phoneNumber: String,
            params: NumberRetrieveOwnershipParams,
        ): CompletableFuture<HttpResponseFor<NumberRetrieveOwnershipResponse>> =
            retrieveOwnership(phoneNumber, params, RequestOptions.none())

        /** @see retrieveOwnership */
        fun retrieveOwnership(
            phoneNumber: String,
            params: NumberRetrieveOwnershipParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NumberRetrieveOwnershipResponse>> =
            retrieveOwnership(params.toBuilder().phoneNumber(phoneNumber).build(), requestOptions)

        /** @see retrieveOwnership */
        fun retrieveOwnership(
            params: NumberRetrieveOwnershipParams
        ): CompletableFuture<HttpResponseFor<NumberRetrieveOwnershipResponse>> =
            retrieveOwnership(params, RequestOptions.none())

        /** @see retrieveOwnership */
        fun retrieveOwnership(
            params: NumberRetrieveOwnershipParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NumberRetrieveOwnershipResponse>>
    }
}
