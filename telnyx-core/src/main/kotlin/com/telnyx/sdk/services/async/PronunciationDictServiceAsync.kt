// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.pronunciationdicts.PronunciationDictCreateParams
import com.telnyx.sdk.models.pronunciationdicts.PronunciationDictDeleteParams
import com.telnyx.sdk.models.pronunciationdicts.PronunciationDictListPageAsync
import com.telnyx.sdk.models.pronunciationdicts.PronunciationDictListParams
import com.telnyx.sdk.models.pronunciationdicts.PronunciationDictResponse
import com.telnyx.sdk.models.pronunciationdicts.PronunciationDictRetrieveParams
import com.telnyx.sdk.models.pronunciationdicts.PronunciationDictUpdateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/**
 * Manage pronunciation dictionaries for text-to-speech synthesis. Dictionaries contain alias items
 * (text replacement) and phoneme items (IPA pronunciation notation) that control how specific words
 * are spoken.
 */
interface PronunciationDictServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): PronunciationDictServiceAsync

    /**
     * Create a new pronunciation dictionary for the authenticated organization. Each dictionary
     * contains a list of items that control how specific words are spoken. Items can be alias type
     * (text replacement) or phoneme type (IPA pronunciation notation).
     *
     * As an alternative to providing items directly as JSON, you can upload a dictionary file
     * (PLS/XML or plain text format, max 20 MiB) using multipart/form-data. PLS files use the
     * standard W3C Pronunciation Lexicon Specification XML format. Text files use a line-based
     * format: `word=alias` for aliases, `word:/phoneme/` for IPA phonemes.
     *
     * PLS import rules:
     * - A `<lexeme>` with several `<grapheme>` elements becomes one item per grapheme, each with
     *   the lexeme's alias or phoneme. Graphemes in one lexeme that differ only by case become one
     *   item.
     * - The item limit counts items after this expansion.
     * - The same grapheme (ignoring case) in two lexemes returns 422.
     * - A lexeme with more than one `<alias>`, more than one `<phoneme>`, or both an alias and a
     *   phoneme returns 422.
     * - An element nested inside `<grapheme>`, `<alias>` or `<phoneme>` returns 422.
     * - A file with a `DOCTYPE` declaration returns 422.
     *
     * Limits:
     * - Maximum 5,000 dictionaries per organization
     * - Maximum 2,000 items per dictionary
     * - Text: 1-200 characters and at most 1,600 bytes (UTF-8)
     * - Alias/phoneme value: 1-500 characters and at most 4,000 bytes (UTF-8)
     * - File upload: max 20 MiB (20,971,520 bytes)
     */
    fun create(
        params: PronunciationDictCreateParams
    ): CompletableFuture<PronunciationDictResponse> = create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: PronunciationDictCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<PronunciationDictResponse>

    /** Retrieve a single pronunciation dictionary by ID. */
    fun retrieve(id: String): CompletableFuture<PronunciationDictResponse> =
        retrieve(id, PronunciationDictRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: PronunciationDictRetrieveParams = PronunciationDictRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<PronunciationDictResponse> =
        retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: PronunciationDictRetrieveParams = PronunciationDictRetrieveParams.none(),
    ): CompletableFuture<PronunciationDictResponse> = retrieve(id, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: PronunciationDictRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<PronunciationDictResponse>

    /** @see retrieve */
    fun retrieve(
        params: PronunciationDictRetrieveParams
    ): CompletableFuture<PronunciationDictResponse> = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<PronunciationDictResponse> =
        retrieve(id, PronunciationDictRetrieveParams.none(), requestOptions)

    /**
     * Update the name and/or items of an existing pronunciation dictionary. The item limits are the
     * same as for create (maximum 2,000 items). Uses optimistic locking — if the dictionary was
     * modified concurrently, the request returns 409 Conflict.
     */
    fun update(id: String): CompletableFuture<PronunciationDictResponse> =
        update(id, PronunciationDictUpdateParams.none())

    /** @see update */
    fun update(
        id: String,
        params: PronunciationDictUpdateParams = PronunciationDictUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<PronunciationDictResponse> =
        update(params.toBuilder().id(id).build(), requestOptions)

    /** @see update */
    fun update(
        id: String,
        params: PronunciationDictUpdateParams = PronunciationDictUpdateParams.none(),
    ): CompletableFuture<PronunciationDictResponse> = update(id, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: PronunciationDictUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<PronunciationDictResponse>

    /** @see update */
    fun update(
        params: PronunciationDictUpdateParams
    ): CompletableFuture<PronunciationDictResponse> = update(params, RequestOptions.none())

    /** @see update */
    fun update(
        id: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<PronunciationDictResponse> =
        update(id, PronunciationDictUpdateParams.none(), requestOptions)

    /**
     * List all pronunciation dictionaries for the authenticated organization. Results are paginated
     * using offset-based pagination.
     */
    fun list(): CompletableFuture<PronunciationDictListPageAsync> =
        list(PronunciationDictListParams.none())

    /** @see list */
    fun list(
        params: PronunciationDictListParams = PronunciationDictListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<PronunciationDictListPageAsync>

    /** @see list */
    fun list(
        params: PronunciationDictListParams = PronunciationDictListParams.none()
    ): CompletableFuture<PronunciationDictListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<PronunciationDictListPageAsync> =
        list(PronunciationDictListParams.none(), requestOptions)

    /** Permanently delete a pronunciation dictionary. */
    fun delete(id: String): CompletableFuture<Void?> =
        delete(id, PronunciationDictDeleteParams.none())

    /** @see delete */
    fun delete(
        id: String,
        params: PronunciationDictDeleteParams = PronunciationDictDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> = delete(params.toBuilder().id(id).build(), requestOptions)

    /** @see delete */
    fun delete(
        id: String,
        params: PronunciationDictDeleteParams = PronunciationDictDeleteParams.none(),
    ): CompletableFuture<Void?> = delete(id, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: PronunciationDictDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /** @see delete */
    fun delete(params: PronunciationDictDeleteParams): CompletableFuture<Void?> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(id: String, requestOptions: RequestOptions): CompletableFuture<Void?> =
        delete(id, PronunciationDictDeleteParams.none(), requestOptions)

    /**
     * A view of [PronunciationDictServiceAsync] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): PronunciationDictServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /pronunciation_dicts`, but is otherwise the same as
         * [PronunciationDictServiceAsync.create].
         */
        fun create(
            params: PronunciationDictCreateParams
        ): CompletableFuture<HttpResponseFor<PronunciationDictResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: PronunciationDictCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<PronunciationDictResponse>>

        /**
         * Returns a raw HTTP response for `get /pronunciation_dicts/{id}`, but is otherwise the
         * same as [PronunciationDictServiceAsync.retrieve].
         */
        fun retrieve(id: String): CompletableFuture<HttpResponseFor<PronunciationDictResponse>> =
            retrieve(id, PronunciationDictRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: PronunciationDictRetrieveParams = PronunciationDictRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<PronunciationDictResponse>> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: PronunciationDictRetrieveParams = PronunciationDictRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<PronunciationDictResponse>> =
            retrieve(id, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: PronunciationDictRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<PronunciationDictResponse>>

        /** @see retrieve */
        fun retrieve(
            params: PronunciationDictRetrieveParams
        ): CompletableFuture<HttpResponseFor<PronunciationDictResponse>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<PronunciationDictResponse>> =
            retrieve(id, PronunciationDictRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /pronunciation_dicts/{id}`, but is otherwise the
         * same as [PronunciationDictServiceAsync.update].
         */
        fun update(id: String): CompletableFuture<HttpResponseFor<PronunciationDictResponse>> =
            update(id, PronunciationDictUpdateParams.none())

        /** @see update */
        fun update(
            id: String,
            params: PronunciationDictUpdateParams = PronunciationDictUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<PronunciationDictResponse>> =
            update(params.toBuilder().id(id).build(), requestOptions)

        /** @see update */
        fun update(
            id: String,
            params: PronunciationDictUpdateParams = PronunciationDictUpdateParams.none(),
        ): CompletableFuture<HttpResponseFor<PronunciationDictResponse>> =
            update(id, params, RequestOptions.none())

        /** @see update */
        fun update(
            params: PronunciationDictUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<PronunciationDictResponse>>

        /** @see update */
        fun update(
            params: PronunciationDictUpdateParams
        ): CompletableFuture<HttpResponseFor<PronunciationDictResponse>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<PronunciationDictResponse>> =
            update(id, PronunciationDictUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /pronunciation_dicts`, but is otherwise the same as
         * [PronunciationDictServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<PronunciationDictListPageAsync>> =
            list(PronunciationDictListParams.none())

        /** @see list */
        fun list(
            params: PronunciationDictListParams = PronunciationDictListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<PronunciationDictListPageAsync>>

        /** @see list */
        fun list(
            params: PronunciationDictListParams = PronunciationDictListParams.none()
        ): CompletableFuture<HttpResponseFor<PronunciationDictListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<PronunciationDictListPageAsync>> =
            list(PronunciationDictListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /pronunciation_dicts/{id}`, but is otherwise the
         * same as [PronunciationDictServiceAsync.delete].
         */
        fun delete(id: String): CompletableFuture<HttpResponse> =
            delete(id, PronunciationDictDeleteParams.none())

        /** @see delete */
        fun delete(
            id: String,
            params: PronunciationDictDeleteParams = PronunciationDictDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            delete(params.toBuilder().id(id).build(), requestOptions)

        /** @see delete */
        fun delete(
            id: String,
            params: PronunciationDictDeleteParams = PronunciationDictDeleteParams.none(),
        ): CompletableFuture<HttpResponse> = delete(id, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: PronunciationDictDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /** @see delete */
        fun delete(params: PronunciationDictDeleteParams): CompletableFuture<HttpResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(id: String, requestOptions: RequestOptions): CompletableFuture<HttpResponse> =
            delete(id, PronunciationDictDeleteParams.none(), requestOptions)
    }
}
