// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.ai.sandboxes.execs

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecRespData
import com.telnyx.sdk.models.ai.sandboxes.execs.stdin.StdinCloseParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Run commands in a running sandbox. */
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
     * Sends EOF to the exec's stdin, as the exec attach WebSocket's `stdin_eof` message does: the
     * process sees it once the input already accepted has been written. Disconnecting never sends
     * EOF; a process reading stdin keeps waiting until you call this. Closing it twice, or on an
     * exec that ended, changes nothing.
     *
     * An exec still `starting` is started first. While your organization's sandboxes are disabled,
     * that's refused with `sandboxes_disabled`.
     */
    fun close(execId: String, params: StdinCloseParams): CompletableFuture<ExecRespData> =
        close(execId, params, RequestOptions.none())

    /** @see close */
    fun close(
        execId: String,
        params: StdinCloseParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ExecRespData> =
        close(params.toBuilder().execId(execId).build(), requestOptions)

    /** @see close */
    fun close(params: StdinCloseParams): CompletableFuture<ExecRespData> =
        close(params, RequestOptions.none())

    /** @see close */
    fun close(
        params: StdinCloseParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ExecRespData>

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
         * Returns a raw HTTP response for `post
         * /ai/sandboxes/{sandbox_id}/execs/{exec_id}/stdin/close`, but is otherwise the same as
         * [StdinServiceAsync.close].
         */
        fun close(
            execId: String,
            params: StdinCloseParams,
        ): CompletableFuture<HttpResponseFor<ExecRespData>> =
            close(execId, params, RequestOptions.none())

        /** @see close */
        fun close(
            execId: String,
            params: StdinCloseParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ExecRespData>> =
            close(params.toBuilder().execId(execId).build(), requestOptions)

        /** @see close */
        fun close(params: StdinCloseParams): CompletableFuture<HttpResponseFor<ExecRespData>> =
            close(params, RequestOptions.none())

        /** @see close */
        fun close(
            params: StdinCloseParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ExecRespData>>
    }
}
