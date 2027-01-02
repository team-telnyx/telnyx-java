// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.ai

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.ai.sandboxes.SandboxCreateParams
import com.telnyx.sdk.models.ai.sandboxes.SandboxListPageAsync
import com.telnyx.sdk.models.ai.sandboxes.SandboxListParams
import com.telnyx.sdk.models.ai.sandboxes.SandboxRespData
import com.telnyx.sdk.models.ai.sandboxes.SandboxRetrieveLogsParams
import com.telnyx.sdk.models.ai.sandboxes.SandboxRetrieveLogsResponse
import com.telnyx.sdk.models.ai.sandboxes.SandboxRetrieveMetricsParams
import com.telnyx.sdk.models.ai.sandboxes.SandboxRetrieveMetricsResponse
import com.telnyx.sdk.models.ai.sandboxes.SandboxRetrieveParams
import com.telnyx.sdk.models.ai.sandboxes.SandboxRetrieveWaitParams
import com.telnyx.sdk.models.ai.sandboxes.SandboxTerminateParams
import com.telnyx.sdk.models.ai.sandboxes.SandboxUpdateParams
import com.telnyx.sdk.services.async.ai.sandboxes.ExecServiceAsync
import com.telnyx.sdk.services.async.ai.sandboxes.FileServiceAsync
import com.telnyx.sdk.services.async.ai.sandboxes.StdinServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface SandboxServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): SandboxServiceAsync

    /** Run commands in a running sandbox. */
    fun execs(): ExecServiceAsync

    /** Read, write, list and delete files inside a running sandbox. */
    fun files(): FileServiceAsync

    /** Create, find, wait for, tag and terminate sandboxes, and close the main process's stdin. */
    fun stdin(): StdinServiceAsync

    /**
     * Creates a sandbox and returns it at once in state `queued`. It then starts in the background
     * (`queued` → `preparing`, when its GPUs need preparing → `scheduled` → `starting` →
     * `running`); follow it with `GET /ai/sandboxes/{sandbox_id}`, or wait for it to end with `GET
     * /ai/sandboxes/{sandbox_id}/wait`.
     *
     * Set `gpu` to a type and a count from its `allowed_counts`, as listed by `GET
     * /ai/sandbox-gpu-types`: from one GPU up to the type's largest count, which is a whole GPU
     * node. The sandbox's CPU, memory and disk are the type's per-GPU sizes × the count.
     *
     * Defaults: `timeout` 300 s (send `null` for no limit), `queue_timeout` 600 s, network mode
     * `public`.
     *
     * When there's no capacity, the sandbox waits in the queue for up to `queue_timeout`; queued
     * and preparing time isn't billed. A create that would take your organization over its GPU
     * limit for the type fails at once with `quota_exceeded`; contact support to raise the limit.
     *
     * Each identifier in `secrets` names one of your organization's integration secrets and becomes
     * an environment variable named by the identifier in upper case (`hf_token` → `HF_TOKEN`),
     * holding the secret's value when the sandbox starts. Only `bearer` secrets whose identifiers
     * are lowercase letters, digits and `_` (not starting with a digit) can be named; anything else
     * fails at once with `invalid_env` or `unknown_secret`. A secret deleted before the sandbox
     * starts ends it with `secret_not_found`.
     *
     * Send an `Idempotency-Key`: if the response is lost, a retry with the same key returns the
     * same sandbox instead of starting (and billing) a second one.
     */
    fun create(params: SandboxCreateParams): CompletableFuture<SandboxRespData> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: SandboxCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SandboxRespData>

    /**
     * Returns one sandbox: its `state`, `termination_reason`, `exit_code` and `ready`, what was
     * requested, and what was resolved. Poll it to follow a sandbox starting up (`state: running`,
     * `ready: true`).
     *
     * Terminated sandboxes stay readable for at least 30 days.
     */
    fun retrieve(sandboxId: String): CompletableFuture<SandboxRespData> =
        retrieve(sandboxId, SandboxRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        sandboxId: String,
        params: SandboxRetrieveParams = SandboxRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SandboxRespData> =
        retrieve(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        sandboxId: String,
        params: SandboxRetrieveParams = SandboxRetrieveParams.none(),
    ): CompletableFuture<SandboxRespData> = retrieve(sandboxId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: SandboxRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SandboxRespData>

    /** @see retrieve */
    fun retrieve(params: SandboxRetrieveParams): CompletableFuture<SandboxRespData> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        sandboxId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<SandboxRespData> =
        retrieve(sandboxId, SandboxRetrieveParams.none(), requestOptions)

    /**
     * Replaces the sandbox's whole tag set; `{}` clears it. Tags are the only thing you can change
     * after create; any other field is rejected. Works on terminated sandboxes too.
     */
    fun update(sandboxId: String, params: SandboxUpdateParams): CompletableFuture<SandboxRespData> =
        update(sandboxId, params, RequestOptions.none())

    /** @see update */
    fun update(
        sandboxId: String,
        params: SandboxUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SandboxRespData> =
        update(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

    /** @see update */
    fun update(params: SandboxUpdateParams): CompletableFuture<SandboxRespData> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: SandboxUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SandboxRespData>

    /**
     * Lists your organization's sandboxes, newest first. Without `state`, only non-terminated
     * sandboxes are listed; add `state=terminated` for finished ones. Filter by exact `name`, or by
     * tags with `tag[<key>]=<value>`; every given tag must match.
     *
     * Terminated sandboxes stay readable for at least 30 days.
     */
    fun list(): CompletableFuture<SandboxListPageAsync> = list(SandboxListParams.none())

    /** @see list */
    fun list(
        params: SandboxListParams = SandboxListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SandboxListPageAsync>

    /** @see list */
    fun list(
        params: SandboxListParams = SandboxListParams.none()
    ): CompletableFuture<SandboxListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<SandboxListPageAsync> =
        list(SandboxListParams.none(), requestOptions)

    /**
     * The output (stdout and stderr) of the sandbox's main process. Exec output isn't included;
     * read it through the exec attach WebSocket.
     * - **`follow=false` (default):** one page of stored output as JSON, in order. Paging uses a
     *   cursor, not page numbers, because the log keeps growing: pass `meta.next_page_after` as
     *   `page[after]` for the next page. `meta.next_page_after` is `null` once you've reached the
     *   end of what's stored so far; keep your last position to poll a running sandbox.
     * - **`follow=true`:** a Server-Sent Events stream (`text/event-stream`): the output stored so
     *   far, then new output a few seconds after the sandbox prints it. Every `log` and `gap`
     *   event's `id` is a position: after a cut connection (e.g. the edge proxy's ~600 s connection
     *   limit), reconnect with `Last-Event-ID` (or `page[after]`) to continue without gaps or
     *   duplicates. A heartbeat comment arrives every 30 s. Once the sandbox has ended and every
     *   stored line was sent, an `end` event says how its log ended: `complete`, `incomplete` (with
     *   `reason`), or `settling` (a later read may return more); then the stream closes. A sandbox
     *   that hasn't ended, queued ones included, never gets `end`.
     *
     * Every line names its stream, and `stream=stdout|stderr` keeps only that stream's lines (and
     * the gaps that touch it), with either value of `follow`. Lines are in the order they were
     * stored, which closely follows the order the sandbox printed them (lines a few seconds apart
     * can interleave); each carries the time it was written, to the nanosecond. Lines are cut at
     * 256 KiB, and bytes that weren't valid UTF-8 appear as U+FFFD.
     *
     * Output that isn't available is shown in place as a `gap` entry, never skipped, with its
     * reason: `expired` (past its retention, or removed or changed in your bucket),
     * `log_bucket_unavailable` (your bucket couldn't be written) or `size_cap_reached`. A position
     * that isn't one this API returned is a `422`.
     *
     * The logs are stored in your own Cloud Storage bucket (the sandbox's `log_bucket`), where you
     * can also read them with any S3 tool: under `sandboxes/{sandbox_id}/`, zstd-compressed NDJSON
     * objects, one record per line, `{"ts": …, "stream": "stdout"|"stderr", "line": …}`: chunk
     * objects (`chunks/<sha256>.ndjson.zst`) while the sandbox runs, then the whole log as
     * `logs-<id>-<nnnn>.ndjson.zst`.
     */
    fun retrieveLogs(sandboxId: String): CompletableFuture<SandboxRetrieveLogsResponse> =
        retrieveLogs(sandboxId, SandboxRetrieveLogsParams.none())

    /** @see retrieveLogs */
    fun retrieveLogs(
        sandboxId: String,
        params: SandboxRetrieveLogsParams = SandboxRetrieveLogsParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SandboxRetrieveLogsResponse> =
        retrieveLogs(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

    /** @see retrieveLogs */
    fun retrieveLogs(
        sandboxId: String,
        params: SandboxRetrieveLogsParams = SandboxRetrieveLogsParams.none(),
    ): CompletableFuture<SandboxRetrieveLogsResponse> =
        retrieveLogs(sandboxId, params, RequestOptions.none())

    /** @see retrieveLogs */
    fun retrieveLogs(
        params: SandboxRetrieveLogsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SandboxRetrieveLogsResponse>

    /** @see retrieveLogs */
    fun retrieveLogs(
        params: SandboxRetrieveLogsParams
    ): CompletableFuture<SandboxRetrieveLogsResponse> = retrieveLogs(params, RequestOptions.none())

    /** @see retrieveLogs */
    fun retrieveLogs(
        sandboxId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<SandboxRetrieveLogsResponse> =
        retrieveLogs(sandboxId, SandboxRetrieveLogsParams.none(), requestOptions)

    /**
     * The latest values plus a per-minute series for a time range: CPU, memory, disk, network, and
     * each GPU's utilization and memory. The range defaults to the last 60 minutes of the sandbox's
     * life (up to now, or to its end) and spans at most 24 h; the series has one point per 60 s, is
     * empty where nothing is stored, and is kept 30 days.
     *
     * CPU, network and disk are measured on the host, outside the sandbox; disk is the bytes used
     * on `/data`, the sandbox's disk, refreshed every one to two minutes, and doesn't include the
     * root filesystem. Memory and GPU numbers are reported from inside the sandbox. Memory, disk
     * and GPU numbers are for display only. GPU numbers are read inside the sandbox with
     * `nvidia-smi` about every 15 s, so they need an image with glibc. A sandbox's last few
     * seconds, and a sandbox that lives less than about 15 s, may not be measured.
     */
    fun retrieveMetrics(sandboxId: String): CompletableFuture<SandboxRetrieveMetricsResponse> =
        retrieveMetrics(sandboxId, SandboxRetrieveMetricsParams.none())

    /** @see retrieveMetrics */
    fun retrieveMetrics(
        sandboxId: String,
        params: SandboxRetrieveMetricsParams = SandboxRetrieveMetricsParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SandboxRetrieveMetricsResponse> =
        retrieveMetrics(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

    /** @see retrieveMetrics */
    fun retrieveMetrics(
        sandboxId: String,
        params: SandboxRetrieveMetricsParams = SandboxRetrieveMetricsParams.none(),
    ): CompletableFuture<SandboxRetrieveMetricsResponse> =
        retrieveMetrics(sandboxId, params, RequestOptions.none())

    /** @see retrieveMetrics */
    fun retrieveMetrics(
        params: SandboxRetrieveMetricsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SandboxRetrieveMetricsResponse>

    /** @see retrieveMetrics */
    fun retrieveMetrics(
        params: SandboxRetrieveMetricsParams
    ): CompletableFuture<SandboxRetrieveMetricsResponse> =
        retrieveMetrics(params, RequestOptions.none())

    /** @see retrieveMetrics */
    fun retrieveMetrics(
        sandboxId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<SandboxRetrieveMetricsResponse> =
        retrieveMetrics(sandboxId, SandboxRetrieveMetricsParams.none(), requestOptions)

    /**
     * Long-poll: returns as soon as the sandbox is `terminated`, or after at most 10 s, whichever
     * comes first, always with `200` and the sandbox as it is then. If `state` isn't `terminated`
     * yet, call again. This is how you wait for a long-running sandbox without holding one
     * connection open.
     */
    fun retrieveWait(sandboxId: String): CompletableFuture<SandboxRespData> =
        retrieveWait(sandboxId, SandboxRetrieveWaitParams.none())

    /** @see retrieveWait */
    fun retrieveWait(
        sandboxId: String,
        params: SandboxRetrieveWaitParams = SandboxRetrieveWaitParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SandboxRespData> =
        retrieveWait(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

    /** @see retrieveWait */
    fun retrieveWait(
        sandboxId: String,
        params: SandboxRetrieveWaitParams = SandboxRetrieveWaitParams.none(),
    ): CompletableFuture<SandboxRespData> = retrieveWait(sandboxId, params, RequestOptions.none())

    /** @see retrieveWait */
    fun retrieveWait(
        params: SandboxRetrieveWaitParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SandboxRespData>

    /** @see retrieveWait */
    fun retrieveWait(params: SandboxRetrieveWaitParams): CompletableFuture<SandboxRespData> =
        retrieveWait(params, RequestOptions.none())

    /** @see retrieveWait */
    fun retrieveWait(
        sandboxId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<SandboxRespData> =
        retrieveWait(sandboxId, SandboxRetrieveWaitParams.none(), requestOptions)

    /**
     * Stops the sandbox. A queued or preparing sandbox is cancelled at once. A sandbox that has
     * been placed is stopped asynchronously: its processes get `SIGTERM`, then `SIGKILL` if they're
     * still running after a grace period, and it reaches `terminated` with `termination_reason:
     * terminated_by_user` and the main process's `exit_code` if it ran. The response shows the
     * sandbox as it is now; use `GET /ai/sandboxes/{sandbox_id}/wait` to see it end.
     *
     * If the sandbox already ended on its own, its own reason stays. Terminating a terminated
     * sandbox succeeds and changes nothing.
     */
    fun terminate(sandboxId: String): CompletableFuture<SandboxRespData> =
        terminate(sandboxId, SandboxTerminateParams.none())

    /** @see terminate */
    fun terminate(
        sandboxId: String,
        params: SandboxTerminateParams = SandboxTerminateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SandboxRespData> =
        terminate(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

    /** @see terminate */
    fun terminate(
        sandboxId: String,
        params: SandboxTerminateParams = SandboxTerminateParams.none(),
    ): CompletableFuture<SandboxRespData> = terminate(sandboxId, params, RequestOptions.none())

    /** @see terminate */
    fun terminate(
        params: SandboxTerminateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SandboxRespData>

    /** @see terminate */
    fun terminate(params: SandboxTerminateParams): CompletableFuture<SandboxRespData> =
        terminate(params, RequestOptions.none())

    /** @see terminate */
    fun terminate(
        sandboxId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<SandboxRespData> =
        terminate(sandboxId, SandboxTerminateParams.none(), requestOptions)

    /**
     * A view of [SandboxServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): SandboxServiceAsync.WithRawResponse

        /** Run commands in a running sandbox. */
        fun execs(): ExecServiceAsync.WithRawResponse

        /** Read, write, list and delete files inside a running sandbox. */
        fun files(): FileServiceAsync.WithRawResponse

        /**
         * Create, find, wait for, tag and terminate sandboxes, and close the main process's stdin.
         */
        fun stdin(): StdinServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /ai/sandboxes`, but is otherwise the same as
         * [SandboxServiceAsync.create].
         */
        fun create(
            params: SandboxCreateParams
        ): CompletableFuture<HttpResponseFor<SandboxRespData>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: SandboxCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SandboxRespData>>

        /**
         * Returns a raw HTTP response for `get /ai/sandboxes/{sandbox_id}`, but is otherwise the
         * same as [SandboxServiceAsync.retrieve].
         */
        fun retrieve(sandboxId: String): CompletableFuture<HttpResponseFor<SandboxRespData>> =
            retrieve(sandboxId, SandboxRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            sandboxId: String,
            params: SandboxRetrieveParams = SandboxRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SandboxRespData>> =
            retrieve(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            sandboxId: String,
            params: SandboxRetrieveParams = SandboxRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<SandboxRespData>> =
            retrieve(sandboxId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: SandboxRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SandboxRespData>>

        /** @see retrieve */
        fun retrieve(
            params: SandboxRetrieveParams
        ): CompletableFuture<HttpResponseFor<SandboxRespData>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            sandboxId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<SandboxRespData>> =
            retrieve(sandboxId, SandboxRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /ai/sandboxes/{sandbox_id}`, but is otherwise the
         * same as [SandboxServiceAsync.update].
         */
        fun update(
            sandboxId: String,
            params: SandboxUpdateParams,
        ): CompletableFuture<HttpResponseFor<SandboxRespData>> =
            update(sandboxId, params, RequestOptions.none())

        /** @see update */
        fun update(
            sandboxId: String,
            params: SandboxUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SandboxRespData>> =
            update(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

        /** @see update */
        fun update(
            params: SandboxUpdateParams
        ): CompletableFuture<HttpResponseFor<SandboxRespData>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: SandboxUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SandboxRespData>>

        /**
         * Returns a raw HTTP response for `get /ai/sandboxes`, but is otherwise the same as
         * [SandboxServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<SandboxListPageAsync>> =
            list(SandboxListParams.none())

        /** @see list */
        fun list(
            params: SandboxListParams = SandboxListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SandboxListPageAsync>>

        /** @see list */
        fun list(
            params: SandboxListParams = SandboxListParams.none()
        ): CompletableFuture<HttpResponseFor<SandboxListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<SandboxListPageAsync>> =
            list(SandboxListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /ai/sandboxes/{sandbox_id}/logs`, but is otherwise
         * the same as [SandboxServiceAsync.retrieveLogs].
         */
        fun retrieveLogs(
            sandboxId: String
        ): CompletableFuture<HttpResponseFor<SandboxRetrieveLogsResponse>> =
            retrieveLogs(sandboxId, SandboxRetrieveLogsParams.none())

        /** @see retrieveLogs */
        fun retrieveLogs(
            sandboxId: String,
            params: SandboxRetrieveLogsParams = SandboxRetrieveLogsParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SandboxRetrieveLogsResponse>> =
            retrieveLogs(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

        /** @see retrieveLogs */
        fun retrieveLogs(
            sandboxId: String,
            params: SandboxRetrieveLogsParams = SandboxRetrieveLogsParams.none(),
        ): CompletableFuture<HttpResponseFor<SandboxRetrieveLogsResponse>> =
            retrieveLogs(sandboxId, params, RequestOptions.none())

        /** @see retrieveLogs */
        fun retrieveLogs(
            params: SandboxRetrieveLogsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SandboxRetrieveLogsResponse>>

        /** @see retrieveLogs */
        fun retrieveLogs(
            params: SandboxRetrieveLogsParams
        ): CompletableFuture<HttpResponseFor<SandboxRetrieveLogsResponse>> =
            retrieveLogs(params, RequestOptions.none())

        /** @see retrieveLogs */
        fun retrieveLogs(
            sandboxId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<SandboxRetrieveLogsResponse>> =
            retrieveLogs(sandboxId, SandboxRetrieveLogsParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /ai/sandboxes/{sandbox_id}/metrics`, but is
         * otherwise the same as [SandboxServiceAsync.retrieveMetrics].
         */
        fun retrieveMetrics(
            sandboxId: String
        ): CompletableFuture<HttpResponseFor<SandboxRetrieveMetricsResponse>> =
            retrieveMetrics(sandboxId, SandboxRetrieveMetricsParams.none())

        /** @see retrieveMetrics */
        fun retrieveMetrics(
            sandboxId: String,
            params: SandboxRetrieveMetricsParams = SandboxRetrieveMetricsParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SandboxRetrieveMetricsResponse>> =
            retrieveMetrics(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

        /** @see retrieveMetrics */
        fun retrieveMetrics(
            sandboxId: String,
            params: SandboxRetrieveMetricsParams = SandboxRetrieveMetricsParams.none(),
        ): CompletableFuture<HttpResponseFor<SandboxRetrieveMetricsResponse>> =
            retrieveMetrics(sandboxId, params, RequestOptions.none())

        /** @see retrieveMetrics */
        fun retrieveMetrics(
            params: SandboxRetrieveMetricsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SandboxRetrieveMetricsResponse>>

        /** @see retrieveMetrics */
        fun retrieveMetrics(
            params: SandboxRetrieveMetricsParams
        ): CompletableFuture<HttpResponseFor<SandboxRetrieveMetricsResponse>> =
            retrieveMetrics(params, RequestOptions.none())

        /** @see retrieveMetrics */
        fun retrieveMetrics(
            sandboxId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<SandboxRetrieveMetricsResponse>> =
            retrieveMetrics(sandboxId, SandboxRetrieveMetricsParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /ai/sandboxes/{sandbox_id}/wait`, but is otherwise
         * the same as [SandboxServiceAsync.retrieveWait].
         */
        fun retrieveWait(sandboxId: String): CompletableFuture<HttpResponseFor<SandboxRespData>> =
            retrieveWait(sandboxId, SandboxRetrieveWaitParams.none())

        /** @see retrieveWait */
        fun retrieveWait(
            sandboxId: String,
            params: SandboxRetrieveWaitParams = SandboxRetrieveWaitParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SandboxRespData>> =
            retrieveWait(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

        /** @see retrieveWait */
        fun retrieveWait(
            sandboxId: String,
            params: SandboxRetrieveWaitParams = SandboxRetrieveWaitParams.none(),
        ): CompletableFuture<HttpResponseFor<SandboxRespData>> =
            retrieveWait(sandboxId, params, RequestOptions.none())

        /** @see retrieveWait */
        fun retrieveWait(
            params: SandboxRetrieveWaitParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SandboxRespData>>

        /** @see retrieveWait */
        fun retrieveWait(
            params: SandboxRetrieveWaitParams
        ): CompletableFuture<HttpResponseFor<SandboxRespData>> =
            retrieveWait(params, RequestOptions.none())

        /** @see retrieveWait */
        fun retrieveWait(
            sandboxId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<SandboxRespData>> =
            retrieveWait(sandboxId, SandboxRetrieveWaitParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /ai/sandboxes/{sandbox_id}/terminate`, but is
         * otherwise the same as [SandboxServiceAsync.terminate].
         */
        fun terminate(sandboxId: String): CompletableFuture<HttpResponseFor<SandboxRespData>> =
            terminate(sandboxId, SandboxTerminateParams.none())

        /** @see terminate */
        fun terminate(
            sandboxId: String,
            params: SandboxTerminateParams = SandboxTerminateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SandboxRespData>> =
            terminate(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

        /** @see terminate */
        fun terminate(
            sandboxId: String,
            params: SandboxTerminateParams = SandboxTerminateParams.none(),
        ): CompletableFuture<HttpResponseFor<SandboxRespData>> =
            terminate(sandboxId, params, RequestOptions.none())

        /** @see terminate */
        fun terminate(
            params: SandboxTerminateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SandboxRespData>>

        /** @see terminate */
        fun terminate(
            params: SandboxTerminateParams
        ): CompletableFuture<HttpResponseFor<SandboxRespData>> =
            terminate(params, RequestOptions.none())

        /** @see terminate */
        fun terminate(
            sandboxId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<SandboxRespData>> =
            terminate(sandboxId, SandboxTerminateParams.none(), requestOptions)
    }
}
