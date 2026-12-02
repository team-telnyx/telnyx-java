// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.models.iam.guardrail.GuardrailDeleteAllParams
import com.telnyx.sdk.services.async.iam.guardrail.StatementServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/**
 * Statements on the whole organization that every request must pass while IAM is enabled, the
 * owner's included.
 */
interface GuardrailServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): GuardrailServiceAsync

    /**
     * Statements on the whole organization that every request must pass while IAM is enabled, the
     * owner's included.
     */
    fun statements(): StatementServiceAsync

    /**
     * Deletes every statement of the organization's guardrail, so the organization has no
     * guardrail.
     *
     * Its action is `iam_guardrail.update`.
     */
    fun deleteAll(): CompletableFuture<Void?> = deleteAll(GuardrailDeleteAllParams.none())

    /** @see deleteAll */
    fun deleteAll(
        params: GuardrailDeleteAllParams = GuardrailDeleteAllParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /** @see deleteAll */
    fun deleteAll(
        params: GuardrailDeleteAllParams = GuardrailDeleteAllParams.none()
    ): CompletableFuture<Void?> = deleteAll(params, RequestOptions.none())

    /** @see deleteAll */
    fun deleteAll(requestOptions: RequestOptions): CompletableFuture<Void?> =
        deleteAll(GuardrailDeleteAllParams.none(), requestOptions)

    /**
     * A view of [GuardrailServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): GuardrailServiceAsync.WithRawResponse

        /**
         * Statements on the whole organization that every request must pass while IAM is enabled,
         * the owner's included.
         */
        fun statements(): StatementServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `delete /iam/guardrail`, but is otherwise the same as
         * [GuardrailServiceAsync.deleteAll].
         */
        fun deleteAll(): CompletableFuture<HttpResponse> =
            deleteAll(GuardrailDeleteAllParams.none())

        /** @see deleteAll */
        fun deleteAll(
            params: GuardrailDeleteAllParams = GuardrailDeleteAllParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /** @see deleteAll */
        fun deleteAll(
            params: GuardrailDeleteAllParams = GuardrailDeleteAllParams.none()
        ): CompletableFuture<HttpResponse> = deleteAll(params, RequestOptions.none())

        /** @see deleteAll */
        fun deleteAll(requestOptions: RequestOptions): CompletableFuture<HttpResponse> =
            deleteAll(GuardrailDeleteAllParams.none(), requestOptions)
    }
}
