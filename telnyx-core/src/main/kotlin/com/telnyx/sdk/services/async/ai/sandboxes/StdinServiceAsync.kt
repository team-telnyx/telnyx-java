// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.ai.sandboxes

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.ai.sandboxes.SandboxRespData
import com.telnyx.sdk.models.ai.sandboxes.stdin.StdinCloseParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Create, find, wait for, tag and terminate sandboxes, and close the main process's stdin. */
interface StdinServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): StdinServiceAsync

    /**
     * Sends EOF to the stdin of the sandbox's main process, as the attach WebSocket's `stdin_eof`
     * message does: the process sees it once the input already accepted has been written.
     * Disconnecting from the attach WebSocket never sends EOF. Closing it twice changes nothing.
     */
    fun close(sandboxId: String): CompletableFuture<SandboxRespData> =
        close(sandboxId, StdinCloseParams.none())

    /** @see close */
    fun close(
        sandboxId: String,
        params: StdinCloseParams = StdinCloseParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SandboxRespData> =
        close(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

    /** @see close */
    fun close(
        sandboxId: String,
        params: StdinCloseParams = StdinCloseParams.none(),
    ): CompletableFuture<SandboxRespData> = close(sandboxId, params, RequestOptions.none())

    /** @see close */
    fun close(
        params: StdinCloseParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SandboxRespData>

    /** @see close */
    fun close(params: StdinCloseParams): CompletableFuture<SandboxRespData> =
        close(params, RequestOptions.none())

    /** @see close */
    fun close(
        sandboxId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<SandboxRespData> =
        close(sandboxId, StdinCloseParams.none(), requestOptions)

    /** A view of [StdinServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): StdinServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /ai/sandboxes/{sandbox_id}/stdin/close`, but is
         * otherwise the same as [StdinServiceAsync.close].
         */
        fun close(sandboxId: String): CompletableFuture<HttpResponseFor<SandboxRespData>> =
            close(sandboxId, StdinCloseParams.none())

        /** @see close */
        fun close(
            sandboxId: String,
            params: StdinCloseParams = StdinCloseParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SandboxRespData>> =
            close(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

        /** @see close */
        fun close(
            sandboxId: String,
            params: StdinCloseParams = StdinCloseParams.none(),
        ): CompletableFuture<HttpResponseFor<SandboxRespData>> =
            close(sandboxId, params, RequestOptions.none())

        /** @see close */
        fun close(
            params: StdinCloseParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SandboxRespData>>

        /** @see close */
        fun close(params: StdinCloseParams): CompletableFuture<HttpResponseFor<SandboxRespData>> =
            close(params, RequestOptions.none())

        /** @see close */
        fun close(
            sandboxId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<SandboxRespData>> =
            close(sandboxId, StdinCloseParams.none(), requestOptions)
    }
}
