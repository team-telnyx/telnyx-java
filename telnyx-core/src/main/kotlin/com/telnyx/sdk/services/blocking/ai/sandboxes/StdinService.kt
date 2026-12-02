// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.ai.sandboxes

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.ai.sandboxes.SandboxRespData
import com.telnyx.sdk.models.ai.sandboxes.stdin.StdinCloseParams
import java.util.function.Consumer

/** Create, find, wait for, tag and terminate sandboxes, and close the main process's stdin. */
interface StdinService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): StdinService

    /**
     * Sends EOF to the stdin of the sandbox's main process, as the attach WebSocket's `stdin_eof`
     * message does: the process sees it once the input already accepted has been written.
     * Disconnecting from the attach WebSocket never sends EOF. Closing it twice changes nothing.
     */
    fun close(sandboxId: String): SandboxRespData = close(sandboxId, StdinCloseParams.none())

    /** @see close */
    fun close(
        sandboxId: String,
        params: StdinCloseParams = StdinCloseParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SandboxRespData = close(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

    /** @see close */
    fun close(
        sandboxId: String,
        params: StdinCloseParams = StdinCloseParams.none(),
    ): SandboxRespData = close(sandboxId, params, RequestOptions.none())

    /** @see close */
    fun close(
        params: StdinCloseParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SandboxRespData

    /** @see close */
    fun close(params: StdinCloseParams): SandboxRespData = close(params, RequestOptions.none())

    /** @see close */
    fun close(sandboxId: String, requestOptions: RequestOptions): SandboxRespData =
        close(sandboxId, StdinCloseParams.none(), requestOptions)

    /** A view of [StdinService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): StdinService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /ai/sandboxes/{sandbox_id}/stdin/close`, but is
         * otherwise the same as [StdinService.close].
         */
        @MustBeClosed
        fun close(sandboxId: String): HttpResponseFor<SandboxRespData> =
            close(sandboxId, StdinCloseParams.none())

        /** @see close */
        @MustBeClosed
        fun close(
            sandboxId: String,
            params: StdinCloseParams = StdinCloseParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<SandboxRespData> =
            close(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

        /** @see close */
        @MustBeClosed
        fun close(
            sandboxId: String,
            params: StdinCloseParams = StdinCloseParams.none(),
        ): HttpResponseFor<SandboxRespData> = close(sandboxId, params, RequestOptions.none())

        /** @see close */
        @MustBeClosed
        fun close(
            params: StdinCloseParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<SandboxRespData>

        /** @see close */
        @MustBeClosed
        fun close(params: StdinCloseParams): HttpResponseFor<SandboxRespData> =
            close(params, RequestOptions.none())

        /** @see close */
        @MustBeClosed
        fun close(
            sandboxId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<SandboxRespData> =
            close(sandboxId, StdinCloseParams.none(), requestOptions)
    }
}
