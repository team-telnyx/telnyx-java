// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam.settings

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.iam.settings.actions.ActionApplyTemplateParams
import com.telnyx.sdk.models.iam.settings.actions.ActionApplyTemplateResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Whether the organization has enabled IAM. */
interface ActionServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ActionServiceAsync

    /**
     * Organization owner only. Seeds an empty guardrail, denies v2_api_key authentication on
     * regular IAM requests, denies API-key creation, and sets the SAT lifetime cap to exactly 90
     * days. Preserves IAM enablement and API-key rules. Existing tokens and IAM-exempt routes are
     * unchanged. Steps persist independently; on failure earlier successes remain and later steps
     * are skipped. Repeating the request reuses existing statements.
     */
    fun applyTemplate(
        params: ActionApplyTemplateParams
    ): CompletableFuture<ActionApplyTemplateResponse> = applyTemplate(params, RequestOptions.none())

    /** @see applyTemplate */
    fun applyTemplate(
        params: ActionApplyTemplateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ActionApplyTemplateResponse>

    /**
     * A view of [ActionServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ActionServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /iam/settings/actions/apply_template`, but is
         * otherwise the same as [ActionServiceAsync.applyTemplate].
         */
        fun applyTemplate(
            params: ActionApplyTemplateParams
        ): CompletableFuture<HttpResponseFor<ActionApplyTemplateResponse>> =
            applyTemplate(params, RequestOptions.none())

        /** @see applyTemplate */
        fun applyTemplate(
            params: ActionApplyTemplateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ActionApplyTemplateResponse>>
    }
}
