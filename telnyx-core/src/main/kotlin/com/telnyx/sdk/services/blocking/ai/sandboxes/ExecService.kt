// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.ai.sandboxes

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecCreateParams
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecKillParams
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecListPage
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecListParams
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecRespData
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecRetrieveParams
import com.telnyx.sdk.services.blocking.ai.sandboxes.execs.StdinService
import java.util.function.Consumer

/** Run commands in a running sandbox. */
interface ExecService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ExecService

    /** Run commands in a running sandbox. */
    fun stdin(): StdinService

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
    fun create(sandboxId: String, params: ExecCreateParams): ExecRespData =
        create(sandboxId, params, RequestOptions.none())

    /** @see create */
    fun create(
        sandboxId: String,
        params: ExecCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ExecRespData = create(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

    /** @see create */
    fun create(params: ExecCreateParams): ExecRespData = create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: ExecCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ExecRespData

    /**
     * Returns the exec: `status`, `exit_code` and `reason`. With `wait`, it's a long-poll: it
     * returns as soon as the exec has ended, or after at most 10 s, always with `200`; call again
     * until `status` is `exited`, `failed` or `terminated`. If the sandbox can't answer, you get
     * the last known state.
     */
    fun retrieve(execId: String, params: ExecRetrieveParams): ExecRespData =
        retrieve(execId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        execId: String,
        params: ExecRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ExecRespData = retrieve(params.toBuilder().execId(execId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(params: ExecRetrieveParams): ExecRespData = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: ExecRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ExecRespData

    /**
     * Lists the sandbox's execs, newest first, optionally filtered by `status`. Works on terminated
     * sandboxes too, while they're readable. A status here may lag the process by up to about 15 s;
     * `GET /ai/sandboxes/{sandbox_id}/execs/{exec_id}` asks the sandbox.
     */
    fun list(sandboxId: String): ExecListPage = list(sandboxId, ExecListParams.none())

    /** @see list */
    fun list(
        sandboxId: String,
        params: ExecListParams = ExecListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ExecListPage = list(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

    /** @see list */
    fun list(sandboxId: String, params: ExecListParams = ExecListParams.none()): ExecListPage =
        list(sandboxId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: ExecListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ExecListPage

    /** @see list */
    fun list(params: ExecListParams): ExecListPage = list(params, RequestOptions.none())

    /** @see list */
    fun list(sandboxId: String, requestOptions: RequestOptions): ExecListPage =
        list(sandboxId, ExecListParams.none(), requestOptions)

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
    fun kill(execId: String, params: ExecKillParams): ExecRespData =
        kill(execId, params, RequestOptions.none())

    /** @see kill */
    fun kill(
        execId: String,
        params: ExecKillParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ExecRespData = kill(params.toBuilder().execId(execId).build(), requestOptions)

    /** @see kill */
    fun kill(params: ExecKillParams): ExecRespData = kill(params, RequestOptions.none())

    /** @see kill */
    fun kill(
        params: ExecKillParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ExecRespData

    /** A view of [ExecService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): ExecService.WithRawResponse

        /** Run commands in a running sandbox. */
        fun stdin(): StdinService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /ai/sandboxes/{sandbox_id}/execs`, but is otherwise
         * the same as [ExecService.create].
         */
        @MustBeClosed
        fun create(sandboxId: String, params: ExecCreateParams): HttpResponseFor<ExecRespData> =
            create(sandboxId, params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            sandboxId: String,
            params: ExecCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ExecRespData> =
            create(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

        /** @see create */
        @MustBeClosed
        fun create(params: ExecCreateParams): HttpResponseFor<ExecRespData> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: ExecCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ExecRespData>

        /**
         * Returns a raw HTTP response for `get /ai/sandboxes/{sandbox_id}/execs/{exec_id}`, but is
         * otherwise the same as [ExecService.retrieve].
         */
        @MustBeClosed
        fun retrieve(execId: String, params: ExecRetrieveParams): HttpResponseFor<ExecRespData> =
            retrieve(execId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            execId: String,
            params: ExecRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ExecRespData> =
            retrieve(params.toBuilder().execId(execId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: ExecRetrieveParams): HttpResponseFor<ExecRespData> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: ExecRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ExecRespData>

        /**
         * Returns a raw HTTP response for `get /ai/sandboxes/{sandbox_id}/execs`, but is otherwise
         * the same as [ExecService.list].
         */
        @MustBeClosed
        fun list(sandboxId: String): HttpResponseFor<ExecListPage> =
            list(sandboxId, ExecListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            sandboxId: String,
            params: ExecListParams = ExecListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ExecListPage> =
            list(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(
            sandboxId: String,
            params: ExecListParams = ExecListParams.none(),
        ): HttpResponseFor<ExecListPage> = list(sandboxId, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: ExecListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ExecListPage>

        /** @see list */
        @MustBeClosed
        fun list(params: ExecListParams): HttpResponseFor<ExecListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(sandboxId: String, requestOptions: RequestOptions): HttpResponseFor<ExecListPage> =
            list(sandboxId, ExecListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /ai/sandboxes/{sandbox_id}/execs/{exec_id}/kill`,
         * but is otherwise the same as [ExecService.kill].
         */
        @MustBeClosed
        fun kill(execId: String, params: ExecKillParams): HttpResponseFor<ExecRespData> =
            kill(execId, params, RequestOptions.none())

        /** @see kill */
        @MustBeClosed
        fun kill(
            execId: String,
            params: ExecKillParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ExecRespData> =
            kill(params.toBuilder().execId(execId).build(), requestOptions)

        /** @see kill */
        @MustBeClosed
        fun kill(params: ExecKillParams): HttpResponseFor<ExecRespData> =
            kill(params, RequestOptions.none())

        /** @see kill */
        @MustBeClosed
        fun kill(
            params: ExecKillParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ExecRespData>
    }
}
