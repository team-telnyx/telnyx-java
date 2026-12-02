// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.iam

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.models.iam.guardrail.GuardrailDeleteAllParams
import com.telnyx.sdk.services.blocking.iam.guardrail.StatementService
import java.util.function.Consumer

/**
 * Statements on the whole organization that every request must pass while IAM is enabled, the
 * owner's included.
 */
interface GuardrailService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): GuardrailService

    /**
     * Statements on the whole organization that every request must pass while IAM is enabled, the
     * owner's included.
     */
    fun statements(): StatementService

    /**
     * Deletes every statement of the organization's guardrail, so the organization has no
     * guardrail.
     *
     * Its action is `iam_guardrail.update`.
     */
    fun deleteAll() = deleteAll(GuardrailDeleteAllParams.none())

    /** @see deleteAll */
    fun deleteAll(
        params: GuardrailDeleteAllParams = GuardrailDeleteAllParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    )

    /** @see deleteAll */
    fun deleteAll(params: GuardrailDeleteAllParams = GuardrailDeleteAllParams.none()) =
        deleteAll(params, RequestOptions.none())

    /** @see deleteAll */
    fun deleteAll(requestOptions: RequestOptions) =
        deleteAll(GuardrailDeleteAllParams.none(), requestOptions)

    /** A view of [GuardrailService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): GuardrailService.WithRawResponse

        /**
         * Statements on the whole organization that every request must pass while IAM is enabled,
         * the owner's included.
         */
        fun statements(): StatementService.WithRawResponse

        /**
         * Returns a raw HTTP response for `delete /iam/guardrail`, but is otherwise the same as
         * [GuardrailService.deleteAll].
         */
        @MustBeClosed fun deleteAll(): HttpResponse = deleteAll(GuardrailDeleteAllParams.none())

        /** @see deleteAll */
        @MustBeClosed
        fun deleteAll(
            params: GuardrailDeleteAllParams = GuardrailDeleteAllParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see deleteAll */
        @MustBeClosed
        fun deleteAll(
            params: GuardrailDeleteAllParams = GuardrailDeleteAllParams.none()
        ): HttpResponse = deleteAll(params, RequestOptions.none())

        /** @see deleteAll */
        @MustBeClosed
        fun deleteAll(requestOptions: RequestOptions): HttpResponse =
            deleteAll(GuardrailDeleteAllParams.none(), requestOptions)
    }
}
