// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.enterprises

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.enterprises.reputation.EnterpriseReputationPublicWrapped
import com.telnyx.sdk.models.enterprises.reputation.ReputationDisableParams
import com.telnyx.sdk.models.enterprises.reputation.ReputationEnableParams
import com.telnyx.sdk.models.enterprises.reputation.ReputationRetrieveParams
import com.telnyx.sdk.models.enterprises.reputation.ReputationUpdateFrequencyParams
import com.telnyx.sdk.models.enterprises.reputation.ReputationUpdateWebhookParams
import com.telnyx.sdk.services.blocking.enterprises.reputation.ExternalVerificationService
import com.telnyx.sdk.services.blocking.enterprises.reputation.LoaService
import com.telnyx.sdk.services.blocking.enterprises.reputation.NumberService
import com.telnyx.sdk.services.blocking.enterprises.reputation.RemediationService
import java.util.function.Consumer

/** Phone-number reputation monitoring (spam-score lookup and tracking). */
interface ReputationService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ReputationService

    /** Phone-number reputation monitoring (spam-score lookup and tracking). */
    fun numbers(): NumberService

    /** Phone-number reputation monitoring (spam-score lookup and tracking). */
    fun loa(): LoaService

    /** Phone-number reputation monitoring (spam-score lookup and tracking). */
    fun remediation(): RemediationService

    /** Phone-number reputation monitoring (spam-score lookup and tracking). */
    fun externalVerification(): ExternalVerificationService

    /**
     * Phone Number Reputation tracks how your outbound caller-IDs are perceived (spam risk,
     * engagement, etc.) across the call-screening ecosystem. This endpoint reads the
     * enterprise-level settings: whether the product is enabled, the refresh cadence, and the
     * stored Letter of Authorization document id.
     *
     * Returns `404` if reputation has never been enabled for this enterprise.
     */
    fun retrieve(enterpriseId: String): EnterpriseReputationPublicWrapped =
        retrieve(enterpriseId, ReputationRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        enterpriseId: String,
        params: ReputationRetrieveParams = ReputationRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EnterpriseReputationPublicWrapped =
        retrieve(params.toBuilder().enterpriseId(enterpriseId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        enterpriseId: String,
        params: ReputationRetrieveParams = ReputationRetrieveParams.none(),
    ): EnterpriseReputationPublicWrapped = retrieve(enterpriseId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: ReputationRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EnterpriseReputationPublicWrapped

    /** @see retrieve */
    fun retrieve(params: ReputationRetrieveParams): EnterpriseReputationPublicWrapped =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        enterpriseId: String,
        requestOptions: RequestOptions,
    ): EnterpriseReputationPublicWrapped =
        retrieve(enterpriseId, ReputationRetrieveParams.none(), requestOptions)

    /**
     * Disable Phone Number Reputation. All registered numbers are de-registered as a cascade. The
     * enterprise itself is unaffected. Returns `204` on success, `404` if reputation is not enabled
     * for this enterprise.
     */
    fun disable(enterpriseId: String) = disable(enterpriseId, ReputationDisableParams.none())

    /** @see disable */
    fun disable(
        enterpriseId: String,
        params: ReputationDisableParams = ReputationDisableParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = disable(params.toBuilder().enterpriseId(enterpriseId).build(), requestOptions)

    /** @see disable */
    fun disable(
        enterpriseId: String,
        params: ReputationDisableParams = ReputationDisableParams.none(),
    ) = disable(enterpriseId, params, RequestOptions.none())

    /** @see disable */
    fun disable(
        params: ReputationDisableParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    )

    /** @see disable */
    fun disable(params: ReputationDisableParams) = disable(params, RequestOptions.none())

    /** @see disable */
    fun disable(enterpriseId: String, requestOptions: RequestOptions) =
        disable(enterpriseId, ReputationDisableParams.none(), requestOptions)

    /**
     * Activate Phone Number Reputation for the given enterprise. Requires an uploaded Letter of
     * Authorization document (the `loa_document_id` references the Telnyx Documents API) and a
     * refresh-frequency selection. After activation, individual phone numbers can be registered via
     * `POST .../reputation/numbers`.
     *
     * **Prerequisite**: the calling user must have agreed to the Phone Number Reputation Terms of
     * Service (`POST /terms_of_service/number_reputation/agree`).
     *
     * Failure modes:
     * - `403` - Phone Number Reputation Terms of Service not accepted.
     * - `404` - enterprise does not exist or does not belong to your account.
     * - `400` - reputation already enabled for this enterprise.
     * - `400` - `loa_template_version` is not a known Telnyx reputation LOA template name (error
     *   code `10015`, `detail` lists the accepted names).
     * - `422` - `loa_document_id` missing or `check_frequency` invalid.
     *
     * **Pricing:** This is a billable action. See https://telnyx.com/pricing/numbers for current
     * pricing.
     */
    fun enable(
        enterpriseId: String,
        params: ReputationEnableParams,
    ): EnterpriseReputationPublicWrapped = enable(enterpriseId, params, RequestOptions.none())

    /** @see enable */
    fun enable(
        enterpriseId: String,
        params: ReputationEnableParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EnterpriseReputationPublicWrapped =
        enable(params.toBuilder().enterpriseId(enterpriseId).build(), requestOptions)

    /** @see enable */
    fun enable(params: ReputationEnableParams): EnterpriseReputationPublicWrapped =
        enable(params, RequestOptions.none())

    /** @see enable */
    fun enable(
        params: ReputationEnableParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EnterpriseReputationPublicWrapped

    /**
     * Update how often Telnyx refreshes the reputation data for this enterprise's registered
     * numbers. The new frequency takes effect on the next scheduled refresh.
     *
     * The enterprise's reputation must be in `approved` status. A request made while the status is
     * `pending` is rejected with `400 Bad Request`.
     */
    fun updateFrequency(
        enterpriseId: String,
        params: ReputationUpdateFrequencyParams,
    ): EnterpriseReputationPublicWrapped =
        updateFrequency(enterpriseId, params, RequestOptions.none())

    /** @see updateFrequency */
    fun updateFrequency(
        enterpriseId: String,
        params: ReputationUpdateFrequencyParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EnterpriseReputationPublicWrapped =
        updateFrequency(params.toBuilder().enterpriseId(enterpriseId).build(), requestOptions)

    /** @see updateFrequency */
    fun updateFrequency(
        params: ReputationUpdateFrequencyParams
    ): EnterpriseReputationPublicWrapped = updateFrequency(params, RequestOptions.none())

    /** @see updateFrequency */
    fun updateFrequency(
        params: ReputationUpdateFrequencyParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EnterpriseReputationPublicWrapped

    /**
     * Set the HTTPS URL that receives number-ownership events for this enterprise:
     * `number_reputation.number.flagged`, `number_reputation.number.removed` and
     * `number_reputation.external_verification.status_changed`. Send `webhook_url: null` to stop
     * receiving them.
     */
    fun updateWebhook(
        enterpriseId: String,
        params: ReputationUpdateWebhookParams,
    ): EnterpriseReputationPublicWrapped =
        updateWebhook(enterpriseId, params, RequestOptions.none())

    /** @see updateWebhook */
    fun updateWebhook(
        enterpriseId: String,
        params: ReputationUpdateWebhookParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EnterpriseReputationPublicWrapped =
        updateWebhook(params.toBuilder().enterpriseId(enterpriseId).build(), requestOptions)

    /** @see updateWebhook */
    fun updateWebhook(params: ReputationUpdateWebhookParams): EnterpriseReputationPublicWrapped =
        updateWebhook(params, RequestOptions.none())

    /** @see updateWebhook */
    fun updateWebhook(
        params: ReputationUpdateWebhookParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EnterpriseReputationPublicWrapped

    /** A view of [ReputationService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ReputationService.WithRawResponse

        /** Phone-number reputation monitoring (spam-score lookup and tracking). */
        fun numbers(): NumberService.WithRawResponse

        /** Phone-number reputation monitoring (spam-score lookup and tracking). */
        fun loa(): LoaService.WithRawResponse

        /** Phone-number reputation monitoring (spam-score lookup and tracking). */
        fun remediation(): RemediationService.WithRawResponse

        /** Phone-number reputation monitoring (spam-score lookup and tracking). */
        fun externalVerification(): ExternalVerificationService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /enterprises/{enterprise_id}/reputation`, but is
         * otherwise the same as [ReputationService.retrieve].
         */
        @MustBeClosed
        fun retrieve(enterpriseId: String): HttpResponseFor<EnterpriseReputationPublicWrapped> =
            retrieve(enterpriseId, ReputationRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            enterpriseId: String,
            params: ReputationRetrieveParams = ReputationRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EnterpriseReputationPublicWrapped> =
            retrieve(params.toBuilder().enterpriseId(enterpriseId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            enterpriseId: String,
            params: ReputationRetrieveParams = ReputationRetrieveParams.none(),
        ): HttpResponseFor<EnterpriseReputationPublicWrapped> =
            retrieve(enterpriseId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: ReputationRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EnterpriseReputationPublicWrapped>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: ReputationRetrieveParams
        ): HttpResponseFor<EnterpriseReputationPublicWrapped> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            enterpriseId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<EnterpriseReputationPublicWrapped> =
            retrieve(enterpriseId, ReputationRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /enterprises/{enterprise_id}/reputation`, but is
         * otherwise the same as [ReputationService.disable].
         */
        @MustBeClosed
        fun disable(enterpriseId: String): HttpResponse =
            disable(enterpriseId, ReputationDisableParams.none())

        /** @see disable */
        @MustBeClosed
        fun disable(
            enterpriseId: String,
            params: ReputationDisableParams = ReputationDisableParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse =
            disable(params.toBuilder().enterpriseId(enterpriseId).build(), requestOptions)

        /** @see disable */
        @MustBeClosed
        fun disable(
            enterpriseId: String,
            params: ReputationDisableParams = ReputationDisableParams.none(),
        ): HttpResponse = disable(enterpriseId, params, RequestOptions.none())

        /** @see disable */
        @MustBeClosed
        fun disable(
            params: ReputationDisableParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see disable */
        @MustBeClosed
        fun disable(params: ReputationDisableParams): HttpResponse =
            disable(params, RequestOptions.none())

        /** @see disable */
        @MustBeClosed
        fun disable(enterpriseId: String, requestOptions: RequestOptions): HttpResponse =
            disable(enterpriseId, ReputationDisableParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /enterprises/{enterprise_id}/reputation`, but is
         * otherwise the same as [ReputationService.enable].
         */
        @MustBeClosed
        fun enable(
            enterpriseId: String,
            params: ReputationEnableParams,
        ): HttpResponseFor<EnterpriseReputationPublicWrapped> =
            enable(enterpriseId, params, RequestOptions.none())

        /** @see enable */
        @MustBeClosed
        fun enable(
            enterpriseId: String,
            params: ReputationEnableParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EnterpriseReputationPublicWrapped> =
            enable(params.toBuilder().enterpriseId(enterpriseId).build(), requestOptions)

        /** @see enable */
        @MustBeClosed
        fun enable(
            params: ReputationEnableParams
        ): HttpResponseFor<EnterpriseReputationPublicWrapped> =
            enable(params, RequestOptions.none())

        /** @see enable */
        @MustBeClosed
        fun enable(
            params: ReputationEnableParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EnterpriseReputationPublicWrapped>

        /**
         * Returns a raw HTTP response for `patch
         * /enterprises/{enterprise_id}/reputation/frequency`, but is otherwise the same as
         * [ReputationService.updateFrequency].
         */
        @MustBeClosed
        fun updateFrequency(
            enterpriseId: String,
            params: ReputationUpdateFrequencyParams,
        ): HttpResponseFor<EnterpriseReputationPublicWrapped> =
            updateFrequency(enterpriseId, params, RequestOptions.none())

        /** @see updateFrequency */
        @MustBeClosed
        fun updateFrequency(
            enterpriseId: String,
            params: ReputationUpdateFrequencyParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EnterpriseReputationPublicWrapped> =
            updateFrequency(params.toBuilder().enterpriseId(enterpriseId).build(), requestOptions)

        /** @see updateFrequency */
        @MustBeClosed
        fun updateFrequency(
            params: ReputationUpdateFrequencyParams
        ): HttpResponseFor<EnterpriseReputationPublicWrapped> =
            updateFrequency(params, RequestOptions.none())

        /** @see updateFrequency */
        @MustBeClosed
        fun updateFrequency(
            params: ReputationUpdateFrequencyParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EnterpriseReputationPublicWrapped>

        /**
         * Returns a raw HTTP response for `patch /enterprises/{enterprise_id}/reputation/webhook`,
         * but is otherwise the same as [ReputationService.updateWebhook].
         */
        @MustBeClosed
        fun updateWebhook(
            enterpriseId: String,
            params: ReputationUpdateWebhookParams,
        ): HttpResponseFor<EnterpriseReputationPublicWrapped> =
            updateWebhook(enterpriseId, params, RequestOptions.none())

        /** @see updateWebhook */
        @MustBeClosed
        fun updateWebhook(
            enterpriseId: String,
            params: ReputationUpdateWebhookParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EnterpriseReputationPublicWrapped> =
            updateWebhook(params.toBuilder().enterpriseId(enterpriseId).build(), requestOptions)

        /** @see updateWebhook */
        @MustBeClosed
        fun updateWebhook(
            params: ReputationUpdateWebhookParams
        ): HttpResponseFor<EnterpriseReputationPublicWrapped> =
            updateWebhook(params, RequestOptions.none())

        /** @see updateWebhook */
        @MustBeClosed
        fun updateWebhook(
            params: ReputationUpdateWebhookParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EnterpriseReputationPublicWrapped>
    }
}
