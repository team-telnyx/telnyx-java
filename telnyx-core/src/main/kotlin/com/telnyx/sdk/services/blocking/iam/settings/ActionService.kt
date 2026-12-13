// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.iam.settings

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.iam.settings.actions.ActionApplyTemplateParams
import com.telnyx.sdk.models.iam.settings.actions.ActionApplyTemplateResponse
import java.util.function.Consumer

/** Whether the organization has enabled IAM. */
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
     * Organization owner only. Seeds an empty guardrail, denies v2_api_key authentication on
     * regular IAM requests, denies API-key creation, and sets the SAT lifetime cap to exactly 90
     * days. Preserves IAM enablement and API-key rules. Existing tokens and IAM-exempt routes are
     * unchanged. Steps persist independently; on failure earlier successes remain and later steps
     * are skipped. Repeating the request reuses existing statements.
     */
    fun applyTemplate(params: ActionApplyTemplateParams): ActionApplyTemplateResponse =
        applyTemplate(params, RequestOptions.none())

    /** @see applyTemplate */
    fun applyTemplate(
        params: ActionApplyTemplateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ActionApplyTemplateResponse

    /** A view of [ActionService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): ActionService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /iam/settings/actions/apply_template`, but is
         * otherwise the same as [ActionService.applyTemplate].
         */
        @MustBeClosed
        fun applyTemplate(
            params: ActionApplyTemplateParams
        ): HttpResponseFor<ActionApplyTemplateResponse> =
            applyTemplate(params, RequestOptions.none())

        /** @see applyTemplate */
        @MustBeClosed
        fun applyTemplate(
            params: ActionApplyTemplateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ActionApplyTemplateResponse>
    }
}
