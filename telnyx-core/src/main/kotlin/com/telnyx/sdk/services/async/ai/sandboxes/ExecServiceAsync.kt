// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.ai.sandboxes

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecCreateParams
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecKillParams
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecListPageAsync
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecListParams
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecRespData
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecRetrieveParams
import com.telnyx.sdk.services.async.ai.sandboxes.execs.StdinServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Run commands in a running sandbox. */
interface ExecServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ExecServiceAsync

    /** Run commands in a running sandbox. */
    fun stdin(): StdinServiceAsync

    /**
     * Starts a command inside a running sandbox and returns the exec at once: `running`, or
     * `exited` with its `exit_code` if it already finished. It doesn't wait for the command or
     * stream its output: attach to the exec's WebSocket for its output and stdin, or wait for the
     * exit code with `GET /ai/sandboxes/{sandbox_id}/execs/{exec_id}?wait=…`.
     *
     * If the sandbox can't confirm the start within a few seconds (it may still be starting up),
     * the exec comes back `starting`, and the start completes in the background: follow it with
     * `GET /ai/sandboxes/{sandbox_id}/execs/{exec_id}`. A start that can't be confirmed within 5
     * minutes ends `failed` with reason `agent_unavailable`.
     *
     * The process keeps running when you disconnect. It uses the sandbox's working directory and
     * environment unless you override them.
     *
     * Send an `Idempotency-Key`: a retry with the same key returns the same exec instead of
     * starting the command twice, and completes a start that was still `starting`.
     */
    fun create(sandboxId: String, params: ExecCreateParams): CompletableFuture<ExecRespData> =
        create(sandboxId, params, RequestOptions.none())

    /** @see create */
    fun create(
        sandboxId: String,
        params: ExecCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ExecRespData> =
        create(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

    /** @see create */
    fun create(params: ExecCreateParams): CompletableFuture<ExecRespData> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: ExecCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ExecRespData>

    /**
     * Returns the exec: `status`, `exit_code` and `reason`. With `wait`, it's a long-poll: it
     * returns as soon as the exec has ended, or after at most 10 s, always with `200`; call again
     * until `status` is `exited`, `failed` or `terminated`. If the sandbox can't answer, you get
     * the last known state.
     */
    fun retrieve(execId: String, params: ExecRetrieveParams): CompletableFuture<ExecRespData> =
        retrieve(execId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        execId: String,
        params: ExecRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ExecRespData> =
        retrieve(params.toBuilder().execId(execId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(params: ExecRetrieveParams): CompletableFuture<ExecRespData> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: ExecRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ExecRespData>

    /**
     * Lists the sandbox's execs, newest first, optionally filtered by `status`. Works on terminated
     * sandboxes too, while they're readable. A status here may lag the process by up to about 15 s;
     * `GET /ai/sandboxes/{sandbox_id}/execs/{exec_id}` asks the sandbox.
     */
    fun list(sandboxId: String): CompletableFuture<ExecListPageAsync> =
        list(sandboxId, ExecListParams.none())

    /** @see list */
    fun list(
        sandboxId: String,
        params: ExecListParams = ExecListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ExecListPageAsync> =
        list(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

    /** @see list */
    fun list(
        sandboxId: String,
        params: ExecListParams = ExecListParams.none(),
    ): CompletableFuture<ExecListPageAsync> = list(sandboxId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: ExecListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ExecListPageAsync>

    /** @see list */
    fun list(params: ExecListParams): CompletableFuture<ExecListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        sandboxId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<ExecListPageAsync> = list(sandboxId, ExecListParams.none(), requestOptions)

    /**
     * Sends a signal to the exec's process group (default `SIGKILL`). It's asynchronous: the
     * response shows the exec as it is right after; with `SIGKILL` it ends shortly after with
     * `status` `exited` and `exit_code` 137 (128 + the signal number). Signalling an exec that
     * already ended changes nothing.
     *
     * An exec still `starting` can only be cancelled: `SIGKILL` makes sure the command never runs
     * (it ends `failed` with reason `cancelled`); another signal gets `exec_not_started`. Retry
     * once it's `running`.
     *
     * With an `Idempotency-Key`, a retry replays the first answer. Two overlapping requests with
     * the same key may both deliver the signal.
     */
    fun kill(execId: String, params: ExecKillParams): CompletableFuture<ExecRespData> =
        kill(execId, params, RequestOptions.none())

    /** @see kill */
    fun kill(
        execId: String,
        params: ExecKillParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ExecRespData> =
        kill(params.toBuilder().execId(execId).build(), requestOptions)

    /** @see kill */
    fun kill(params: ExecKillParams): CompletableFuture<ExecRespData> =
        kill(params, RequestOptions.none())

    /** @see kill */
    fun kill(
        params: ExecKillParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ExecRespData>

    /** A view of [ExecServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): ExecServiceAsync.WithRawResponse

        /** Run commands in a running sandbox. */
        fun stdin(): StdinServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /ai/sandboxes/{sandbox_id}/execs`, but is otherwise
         * the same as [ExecServiceAsync.create].
         */
        fun create(
            sandboxId: String,
            params: ExecCreateParams,
        ): CompletableFuture<HttpResponseFor<ExecRespData>> =
            create(sandboxId, params, RequestOptions.none())

        /** @see create */
        fun create(
            sandboxId: String,
            params: ExecCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ExecRespData>> =
            create(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

        /** @see create */
        fun create(params: ExecCreateParams): CompletableFuture<HttpResponseFor<ExecRespData>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: ExecCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ExecRespData>>

        /**
         * Returns a raw HTTP response for `get /ai/sandboxes/{sandbox_id}/execs/{exec_id}`, but is
         * otherwise the same as [ExecServiceAsync.retrieve].
         */
        fun retrieve(
            execId: String,
            params: ExecRetrieveParams,
        ): CompletableFuture<HttpResponseFor<ExecRespData>> =
            retrieve(execId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            execId: String,
            params: ExecRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ExecRespData>> =
            retrieve(params.toBuilder().execId(execId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(params: ExecRetrieveParams): CompletableFuture<HttpResponseFor<ExecRespData>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: ExecRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ExecRespData>>

        /**
         * Returns a raw HTTP response for `get /ai/sandboxes/{sandbox_id}/execs`, but is otherwise
         * the same as [ExecServiceAsync.list].
         */
        fun list(sandboxId: String): CompletableFuture<HttpResponseFor<ExecListPageAsync>> =
            list(sandboxId, ExecListParams.none())

        /** @see list */
        fun list(
            sandboxId: String,
            params: ExecListParams = ExecListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ExecListPageAsync>> =
            list(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

        /** @see list */
        fun list(
            sandboxId: String,
            params: ExecListParams = ExecListParams.none(),
        ): CompletableFuture<HttpResponseFor<ExecListPageAsync>> =
            list(sandboxId, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: ExecListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ExecListPageAsync>>

        /** @see list */
        fun list(params: ExecListParams): CompletableFuture<HttpResponseFor<ExecListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            sandboxId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ExecListPageAsync>> =
            list(sandboxId, ExecListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /ai/sandboxes/{sandbox_id}/execs/{exec_id}/kill`,
         * but is otherwise the same as [ExecServiceAsync.kill].
         */
        fun kill(
            execId: String,
            params: ExecKillParams,
        ): CompletableFuture<HttpResponseFor<ExecRespData>> =
            kill(execId, params, RequestOptions.none())

        /** @see kill */
        fun kill(
            execId: String,
            params: ExecKillParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ExecRespData>> =
            kill(params.toBuilder().execId(execId).build(), requestOptions)

        /** @see kill */
        fun kill(params: ExecKillParams): CompletableFuture<HttpResponseFor<ExecRespData>> =
            kill(params, RequestOptions.none())

        /** @see kill */
        fun kill(
            params: ExecKillParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ExecRespData>>
    }
}
