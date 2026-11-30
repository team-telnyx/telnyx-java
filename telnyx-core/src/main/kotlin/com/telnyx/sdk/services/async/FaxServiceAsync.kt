// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.faxes.FaxCreateParams
import com.telnyx.sdk.models.faxes.FaxCreateResponse
import com.telnyx.sdk.models.faxes.FaxDeleteParams
import com.telnyx.sdk.models.faxes.FaxListPageAsync
import com.telnyx.sdk.models.faxes.FaxListParams
import com.telnyx.sdk.models.faxes.FaxRetrieveParams
import com.telnyx.sdk.models.faxes.FaxRetrieveResponse
import com.telnyx.sdk.services.async.faxes.ActionServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Programmable fax command operations */
interface FaxServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): FaxServiceAsync

    /** Programmable fax command operations */
    fun actions(): ActionServiceAsync

    /**
     * Send a fax. Each media file is validated on its own:
     * - **File size:** up to 50,000,000 bytes (50 MB) during media processing. Word, RTF, and text
     *   files are measured after conversion to PDF. A larger file fails with
     *   `file_size_limit_exceeded`. Uploads in the multipart `contents` field are limited to 20 MB.
     * - **Page count:** up to 350 pages. A longer file fails with `page_count_limit_exceeded`.
     * - **Page dimensions:** each PDF page's width and height (its MediaBox multiplied by its
     *   `/UserUnit`) can currently be up to 48 in (3,456 points); exactly 48 in is accepted. A
     *   larger page fails with `page_dimension_limit_exceeded`.
     *
     * Validation runs asynchronously after this request returns `202` and before any call is
     * placed. A file that fails validation fails the fax, and the `fax.failed` webhook carries the
     * matching `failure_reason`. See
     * [Media requirements and limits](https://developers.telnyx.com/docs/programmable-fax/send-a-fax-api#media-requirements-and-limits).
     *
     * **Supported file formats:**
     * - PDF (`application/pdf`)
     * - TIFF (`application/tiff`, `image/tiff`)
     * - JPEG (`image/jpeg`)
     * - PNG (`image/png`)
     * - Microsoft Word `.doc` (`application/msword`)
     * - Microsoft Word `.docx`
     *   (`application/vnd.openxmlformats-officedocument.wordprocessingml.document`)
     * - Rich Text Format `.rtf` (`application/rtf`)
     * - Plain text `.txt` (`text/plain`)
     *
     * **Expected Webhooks:**
     * - `fax.queued`
     * - `fax.media.processed`
     * - `fax.sending.started`
     * - `fax.delivered`
     * - `fax.failed`
     */
    fun create(params: FaxCreateParams): CompletableFuture<FaxCreateResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: FaxCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<FaxCreateResponse>

    /** Returns the details of a single fax, including its current status. */
    fun retrieve(id: String): CompletableFuture<FaxRetrieveResponse> =
        retrieve(id, FaxRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: FaxRetrieveParams = FaxRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<FaxRetrieveResponse> =
        retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: FaxRetrieveParams = FaxRetrieveParams.none(),
    ): CompletableFuture<FaxRetrieveResponse> = retrieve(id, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: FaxRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<FaxRetrieveResponse>

    /** @see retrieve */
    fun retrieve(params: FaxRetrieveParams): CompletableFuture<FaxRetrieveResponse> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<FaxRetrieveResponse> =
        retrieve(id, FaxRetrieveParams.none(), requestOptions)

    /** Retrieve a paginated list of faxes sent or received on your account. */
    fun list(): CompletableFuture<FaxListPageAsync> = list(FaxListParams.none())

    /** @see list */
    fun list(
        params: FaxListParams = FaxListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<FaxListPageAsync>

    /** @see list */
    fun list(params: FaxListParams = FaxListParams.none()): CompletableFuture<FaxListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<FaxListPageAsync> =
        list(FaxListParams.none(), requestOptions)

    /** Delete a fax resource from your account. */
    fun delete(id: String): CompletableFuture<Void?> = delete(id, FaxDeleteParams.none())

    /** @see delete */
    fun delete(
        id: String,
        params: FaxDeleteParams = FaxDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> = delete(params.toBuilder().id(id).build(), requestOptions)

    /** @see delete */
    fun delete(
        id: String,
        params: FaxDeleteParams = FaxDeleteParams.none(),
    ): CompletableFuture<Void?> = delete(id, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: FaxDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /** @see delete */
    fun delete(params: FaxDeleteParams): CompletableFuture<Void?> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(id: String, requestOptions: RequestOptions): CompletableFuture<Void?> =
        delete(id, FaxDeleteParams.none(), requestOptions)

    /** A view of [FaxServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): FaxServiceAsync.WithRawResponse

        /** Programmable fax command operations */
        fun actions(): ActionServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /faxes`, but is otherwise the same as
         * [FaxServiceAsync.create].
         */
        fun create(params: FaxCreateParams): CompletableFuture<HttpResponseFor<FaxCreateResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: FaxCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<FaxCreateResponse>>

        /**
         * Returns a raw HTTP response for `get /faxes/{id}`, but is otherwise the same as
         * [FaxServiceAsync.retrieve].
         */
        fun retrieve(id: String): CompletableFuture<HttpResponseFor<FaxRetrieveResponse>> =
            retrieve(id, FaxRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: FaxRetrieveParams = FaxRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<FaxRetrieveResponse>> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: FaxRetrieveParams = FaxRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<FaxRetrieveResponse>> =
            retrieve(id, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: FaxRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<FaxRetrieveResponse>>

        /** @see retrieve */
        fun retrieve(
            params: FaxRetrieveParams
        ): CompletableFuture<HttpResponseFor<FaxRetrieveResponse>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<FaxRetrieveResponse>> =
            retrieve(id, FaxRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /faxes`, but is otherwise the same as
         * [FaxServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<FaxListPageAsync>> =
            list(FaxListParams.none())

        /** @see list */
        fun list(
            params: FaxListParams = FaxListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<FaxListPageAsync>>

        /** @see list */
        fun list(
            params: FaxListParams = FaxListParams.none()
        ): CompletableFuture<HttpResponseFor<FaxListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<FaxListPageAsync>> =
            list(FaxListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /faxes/{id}`, but is otherwise the same as
         * [FaxServiceAsync.delete].
         */
        fun delete(id: String): CompletableFuture<HttpResponse> = delete(id, FaxDeleteParams.none())

        /** @see delete */
        fun delete(
            id: String,
            params: FaxDeleteParams = FaxDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            delete(params.toBuilder().id(id).build(), requestOptions)

        /** @see delete */
        fun delete(
            id: String,
            params: FaxDeleteParams = FaxDeleteParams.none(),
        ): CompletableFuture<HttpResponse> = delete(id, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: FaxDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /** @see delete */
        fun delete(params: FaxDeleteParams): CompletableFuture<HttpResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(id: String, requestOptions: RequestOptions): CompletableFuture<HttpResponse> =
            delete(id, FaxDeleteParams.none(), requestOptions)
    }
}
