// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.enterprises.reputation

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.enterprises.reputation.EnterpriseReputationPublicWrapped
import com.telnyx.sdk.models.enterprises.reputation.loa.LoaListParams
import com.telnyx.sdk.models.enterprises.reputation.loa.LoaListResponse
import com.telnyx.sdk.models.enterprises.reputation.loa.LoaRenderParams
import com.telnyx.sdk.models.enterprises.reputation.loa.LoaUpdateParams
import java.util.function.Consumer

/** Phone-number reputation monitoring (spam-score lookup and tracking). */
interface LoaService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): LoaService

    /**
     * Point the enterprise's reputation settings at a new signed LOA document. This resets LOA
     * approval to `pending` (and clears `loa_approved_at`); the new document must be approved
     * before additional phone numbers can be added.
     *
     * Allowed while `loa_status` is `pending` or `rejected`. Once the LOA is `approved` the
     * document is locked in, with one exception: when `loa_resign_required` is `true`, you may
     * replace it with a document generated from a form that appoints Telnyx as RND Caller Agent
     * (send its `loa_template_version`, see `GET .../reputation/loa`). That re-sign also resets
     * `loa_status` to `pending`, so no numbers can be added until the new LOA is approved;
     * `loa_resign_required` becomes `false` as soon as the new document is recorded, so ownership
     * proof can be submitted right away.
     *
     * Failure modes:
     * - `400` - LOA already approved and the change is not a required re-sign ("The authorization
     *   document cannot be changed after it has been approved.").
     * - `400` - `loa_template_version` is not a known Telnyx reputation LOA template name (error
     *   code `10015`, `detail` lists the accepted names).
     * - `404` - enterprise does not exist, does not belong to your account, or reputation is not
     *   enabled.
     */
    fun update(enterpriseId: String, params: LoaUpdateParams): EnterpriseReputationPublicWrapped =
        update(enterpriseId, params, RequestOptions.none())

    /** @see update */
    fun update(
        enterpriseId: String,
        params: LoaUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EnterpriseReputationPublicWrapped =
        update(params.toBuilder().enterpriseId(enterpriseId).build(), requestOptions)

    /** @see update */
    fun update(params: LoaUpdateParams): EnterpriseReputationPublicWrapped =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: LoaUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EnterpriseReputationPublicWrapped

    /**
     * Describe the LOA form that `POST .../reputation/loa` renders today. `template_version` is the
     * name of that form (the rendered PDF is named after it); send it back as
     * `loa_template_version` when you enable reputation or replace the LOA with a document
     * generated from that form. Always copy the value from this response rather than hard-coding a
     * form name: the rendered form changes when Telnyx publishes a new version, and the value you
     * send is recorded as the form that was signed. `rnd_caller_agent_appointment` tells you
     * whether the form appoints Telnyx as the enterprise's Caller Agent for the FCC Reassigned
     * Numbers Database (RND); a signed LOA with that appointment is required before phone numbers
     * hosted with another provider can be verified (see `loa_resign_required` on the reputation
     * settings).
     *
     * Failure modes:
     * - `403` - Phone Number Reputation Terms of Service not accepted.
     * - `404` - enterprise does not exist or does not belong to your account.
     */
    fun list(enterpriseId: String): LoaListResponse = list(enterpriseId, LoaListParams.none())

    /** @see list */
    fun list(
        enterpriseId: String,
        params: LoaListParams = LoaListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): LoaListResponse = list(params.toBuilder().enterpriseId(enterpriseId).build(), requestOptions)

    /** @see list */
    fun list(enterpriseId: String, params: LoaListParams = LoaListParams.none()): LoaListResponse =
        list(enterpriseId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: LoaListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): LoaListResponse

    /** @see list */
    fun list(params: LoaListParams): LoaListResponse = list(params, RequestOptions.none())

    /** @see list */
    fun list(enterpriseId: String, requestOptions: RequestOptions): LoaListResponse =
        list(enterpriseId, LoaListParams.none(), requestOptions)

    /**
     * Render the LOA for this enterprise as a PDF. The enterprise identity, address, and
     * authorized-representative contact are taken from the enterprise record; the optional `agent`
     * block is supplied only when a third-party partner manages the numbers. The response is the
     * PDF itself (unsigned unless a `signature` is provided). Sign it and upload it to the Telnyx
     * Documents API (`POST /v2/documents`, see https://developers.telnyx.com/api/documents) to
     * obtain the `loa_document_id` required by `POST .../reputation`. `GET .../reputation/loa`
     * tells you which form is rendered; pass its `template_version` as `loa_template_version`
     * together with the `loa_document_id`.
     */
    @MustBeClosed
    fun render(enterpriseId: String): HttpResponse = render(enterpriseId, LoaRenderParams.none())

    /** @see render */
    @MustBeClosed
    fun render(
        enterpriseId: String,
        params: LoaRenderParams = LoaRenderParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HttpResponse = render(params.toBuilder().enterpriseId(enterpriseId).build(), requestOptions)

    /** @see render */
    @MustBeClosed
    fun render(
        enterpriseId: String,
        params: LoaRenderParams = LoaRenderParams.none(),
    ): HttpResponse = render(enterpriseId, params, RequestOptions.none())

    /** @see render */
    @MustBeClosed
    fun render(
        params: LoaRenderParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HttpResponse

    /** @see render */
    @MustBeClosed
    fun render(params: LoaRenderParams): HttpResponse = render(params, RequestOptions.none())

    /** @see render */
    @MustBeClosed
    fun render(enterpriseId: String, requestOptions: RequestOptions): HttpResponse =
        render(enterpriseId, LoaRenderParams.none(), requestOptions)

    /** A view of [LoaService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): LoaService.WithRawResponse

        /**
         * Returns a raw HTTP response for `patch /enterprises/{enterprise_id}/reputation/loa`, but
         * is otherwise the same as [LoaService.update].
         */
        @MustBeClosed
        fun update(
            enterpriseId: String,
            params: LoaUpdateParams,
        ): HttpResponseFor<EnterpriseReputationPublicWrapped> =
            update(enterpriseId, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            enterpriseId: String,
            params: LoaUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EnterpriseReputationPublicWrapped> =
            update(params.toBuilder().enterpriseId(enterpriseId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(params: LoaUpdateParams): HttpResponseFor<EnterpriseReputationPublicWrapped> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: LoaUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EnterpriseReputationPublicWrapped>

        /**
         * Returns a raw HTTP response for `get /enterprises/{enterprise_id}/reputation/loa`, but is
         * otherwise the same as [LoaService.list].
         */
        @MustBeClosed
        fun list(enterpriseId: String): HttpResponseFor<LoaListResponse> =
            list(enterpriseId, LoaListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            enterpriseId: String,
            params: LoaListParams = LoaListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<LoaListResponse> =
            list(params.toBuilder().enterpriseId(enterpriseId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(
            enterpriseId: String,
            params: LoaListParams = LoaListParams.none(),
        ): HttpResponseFor<LoaListResponse> = list(enterpriseId, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: LoaListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<LoaListResponse>

        /** @see list */
        @MustBeClosed
        fun list(params: LoaListParams): HttpResponseFor<LoaListResponse> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            enterpriseId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<LoaListResponse> =
            list(enterpriseId, LoaListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /enterprises/{enterprise_id}/reputation/loa`, but
         * is otherwise the same as [LoaService.render].
         */
        @MustBeClosed
        fun render(enterpriseId: String): HttpResponse =
            render(enterpriseId, LoaRenderParams.none())

        /** @see render */
        @MustBeClosed
        fun render(
            enterpriseId: String,
            params: LoaRenderParams = LoaRenderParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse =
            render(params.toBuilder().enterpriseId(enterpriseId).build(), requestOptions)

        /** @see render */
        @MustBeClosed
        fun render(
            enterpriseId: String,
            params: LoaRenderParams = LoaRenderParams.none(),
        ): HttpResponse = render(enterpriseId, params, RequestOptions.none())

        /** @see render */
        @MustBeClosed
        fun render(
            params: LoaRenderParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see render */
        @MustBeClosed
        fun render(params: LoaRenderParams): HttpResponse = render(params, RequestOptions.none())

        /** @see render */
        @MustBeClosed
        fun render(enterpriseId: String, requestOptions: RequestOptions): HttpResponse =
            render(enterpriseId, LoaRenderParams.none(), requestOptions)
    }
}
