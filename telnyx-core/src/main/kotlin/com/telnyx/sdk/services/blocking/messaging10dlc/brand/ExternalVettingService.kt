// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.messaging10dlc.brand

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.messaging10dlc.brand.externalvetting.ExternalVetting
import com.telnyx.sdk.models.messaging10dlc.brand.externalvetting.ExternalVetting10dlc
import com.telnyx.sdk.models.messaging10dlc.brand.externalvetting.ExternalVettingImportsParams
import com.telnyx.sdk.models.messaging10dlc.brand.externalvetting.ExternalVettingListParams
import com.telnyx.sdk.models.messaging10dlc.brand.externalvetting.ExternalVettingOrderParams
import java.util.function.Consumer

/** Brand operations */
interface ExternalVettingService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ExternalVettingService

    /**
     * Get list of external vetting records for a given brand. Only ACTIVE records are returned
     * unless `vettingStatus` is set.
     */
    fun list(brandId: String): List<ExternalVetting> =
        list(brandId, ExternalVettingListParams.none())

    /** @see list */
    fun list(
        brandId: String,
        params: ExternalVettingListParams = ExternalVettingListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): List<ExternalVetting> = list(params.toBuilder().brandId(brandId).build(), requestOptions)

    /** @see list */
    fun list(
        brandId: String,
        params: ExternalVettingListParams = ExternalVettingListParams.none(),
    ): List<ExternalVetting> = list(brandId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: ExternalVettingListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): List<ExternalVetting>

    /** @see list */
    fun list(params: ExternalVettingListParams): List<ExternalVetting> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(brandId: String, requestOptions: RequestOptions): List<ExternalVetting> =
        list(brandId, ExternalVettingListParams.none(), requestOptions)

    /**
     * This operation can be used to import an external vetting record from a TCR-approved vetting
     * provider. If the vetting provider confirms validity of the record, it will be saved with the
     * brand and will be considered for future campaign qualification.
     */
    fun imports(brandId: String, params: ExternalVettingImportsParams): ExternalVetting10dlc =
        imports(brandId, params, RequestOptions.none())

    /** @see imports */
    fun imports(
        brandId: String,
        params: ExternalVettingImportsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ExternalVetting10dlc = imports(params.toBuilder().brandId(brandId).build(), requestOptions)

    /** @see imports */
    fun imports(params: ExternalVettingImportsParams): ExternalVetting10dlc =
        imports(params, RequestOptions.none())

    /** @see imports */
    fun imports(
        params: ExternalVettingImportsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ExternalVetting10dlc

    /**
     * Order new external vetting for a brand.
     *
     * Duplicate orders for the same `evpId` and `vettingClass` return `400` with code `10012` if a
     * successful vetting exists within the last 180 days, or one is currently being processed.
     * Failed vettings can be retried immediately.
     */
    fun order(brandId: String, params: ExternalVettingOrderParams): ExternalVetting10dlc =
        order(brandId, params, RequestOptions.none())

    /** @see order */
    fun order(
        brandId: String,
        params: ExternalVettingOrderParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ExternalVetting10dlc = order(params.toBuilder().brandId(brandId).build(), requestOptions)

    /** @see order */
    fun order(params: ExternalVettingOrderParams): ExternalVetting10dlc =
        order(params, RequestOptions.none())

    /** @see order */
    fun order(
        params: ExternalVettingOrderParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ExternalVetting10dlc

    /**
     * A view of [ExternalVettingService] that provides access to raw HTTP responses for each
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
        ): ExternalVettingService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /10dlc/brand/{brandId}/externalVetting`, but is
         * otherwise the same as [ExternalVettingService.list].
         */
        @MustBeClosed
        fun list(brandId: String): HttpResponseFor<List<ExternalVetting>> =
            list(brandId, ExternalVettingListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            brandId: String,
            params: ExternalVettingListParams = ExternalVettingListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<List<ExternalVetting>> =
            list(params.toBuilder().brandId(brandId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(
            brandId: String,
            params: ExternalVettingListParams = ExternalVettingListParams.none(),
        ): HttpResponseFor<List<ExternalVetting>> = list(brandId, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: ExternalVettingListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<List<ExternalVetting>>

        /** @see list */
        @MustBeClosed
        fun list(params: ExternalVettingListParams): HttpResponseFor<List<ExternalVetting>> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            brandId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<List<ExternalVetting>> =
            list(brandId, ExternalVettingListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `put /10dlc/brand/{brandId}/externalVetting`, but is
         * otherwise the same as [ExternalVettingService.imports].
         */
        @MustBeClosed
        fun imports(
            brandId: String,
            params: ExternalVettingImportsParams,
        ): HttpResponseFor<ExternalVetting10dlc> = imports(brandId, params, RequestOptions.none())

        /** @see imports */
        @MustBeClosed
        fun imports(
            brandId: String,
            params: ExternalVettingImportsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ExternalVetting10dlc> =
            imports(params.toBuilder().brandId(brandId).build(), requestOptions)

        /** @see imports */
        @MustBeClosed
        fun imports(params: ExternalVettingImportsParams): HttpResponseFor<ExternalVetting10dlc> =
            imports(params, RequestOptions.none())

        /** @see imports */
        @MustBeClosed
        fun imports(
            params: ExternalVettingImportsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ExternalVetting10dlc>

        /**
         * Returns a raw HTTP response for `post /10dlc/brand/{brandId}/externalVetting`, but is
         * otherwise the same as [ExternalVettingService.order].
         */
        @MustBeClosed
        fun order(
            brandId: String,
            params: ExternalVettingOrderParams,
        ): HttpResponseFor<ExternalVetting10dlc> = order(brandId, params, RequestOptions.none())

        /** @see order */
        @MustBeClosed
        fun order(
            brandId: String,
            params: ExternalVettingOrderParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ExternalVetting10dlc> =
            order(params.toBuilder().brandId(brandId).build(), requestOptions)

        /** @see order */
        @MustBeClosed
        fun order(params: ExternalVettingOrderParams): HttpResponseFor<ExternalVetting10dlc> =
            order(params, RequestOptions.none())

        /** @see order */
        @MustBeClosed
        fun order(
            params: ExternalVettingOrderParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ExternalVetting10dlc>
    }
}
