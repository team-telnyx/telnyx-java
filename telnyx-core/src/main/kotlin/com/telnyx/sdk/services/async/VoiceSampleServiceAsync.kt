// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.voicesamples.VoiceSampleCreateParams
import com.telnyx.sdk.models.voicesamples.VoiceSampleDeleteParams
import com.telnyx.sdk.models.voicesamples.VoiceSampleFromCloneParams
import com.telnyx.sdk.models.voicesamples.VoiceSampleListPageAsync
import com.telnyx.sdk.models.voicesamples.VoiceSampleListParams
import com.telnyx.sdk.models.voicesamples.VoiceSampleResponse
import com.telnyx.sdk.models.voicesamples.VoiceSampleRetrieveAudioParams
import com.telnyx.sdk.models.voicesamples.VoiceSampleRetrieveParams
import com.telnyx.sdk.models.voicesamples.VoiceSampleRetrieveReferenceParams
import com.telnyx.sdk.models.voicesamples.VoiceSampleRetrieveReferenceResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Store reusable reference recordings and clone them with any voice clone provider and model. */
interface VoiceSampleServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): VoiceSampleServiceAsync

    /**
     * Stores a reference recording that can seed voice clones for any provider and model. Supported
     * formats: WAV, MP3, FLAC, OGG, M4A. Maximum file size: 20MB. The audio is converted to 24 kHz
     * mono WAV and trimmed to 60 seconds; each clone derives its own cut from it.
     */
    fun create(params: VoiceSampleCreateParams): CompletableFuture<VoiceSampleResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: VoiceSampleCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<VoiceSampleResponse>

    /** Returns a single voice sample by ID. */
    fun retrieve(id: String): CompletableFuture<VoiceSampleResponse> =
        retrieve(id, VoiceSampleRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: VoiceSampleRetrieveParams = VoiceSampleRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<VoiceSampleResponse> =
        retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: VoiceSampleRetrieveParams = VoiceSampleRetrieveParams.none(),
    ): CompletableFuture<VoiceSampleResponse> = retrieve(id, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: VoiceSampleRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<VoiceSampleResponse>

    /** @see retrieve */
    fun retrieve(params: VoiceSampleRetrieveParams): CompletableFuture<VoiceSampleResponse> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<VoiceSampleResponse> =
        retrieve(id, VoiceSampleRetrieveParams.none(), requestOptions)

    /** Returns a paginated list of voice samples for the authenticated organization. */
    fun list(): CompletableFuture<VoiceSampleListPageAsync> = list(VoiceSampleListParams.none())

    /** @see list */
    fun list(
        params: VoiceSampleListParams = VoiceSampleListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<VoiceSampleListPageAsync>

    /** @see list */
    fun list(
        params: VoiceSampleListParams = VoiceSampleListParams.none()
    ): CompletableFuture<VoiceSampleListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<VoiceSampleListPageAsync> =
        list(VoiceSampleListParams.none(), requestOptions)

    /**
     * Deletes the voice sample and its stored audio. Voice clones created from it keep working;
     * their `voice_sample_id` becomes `null`. If the audio cannot be deleted, nothing is deleted
     * and the request can be retried.
     */
    fun delete(id: String): CompletableFuture<Void?> = delete(id, VoiceSampleDeleteParams.none())

    /** @see delete */
    fun delete(
        id: String,
        params: VoiceSampleDeleteParams = VoiceSampleDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> = delete(params.toBuilder().id(id).build(), requestOptions)

    /** @see delete */
    fun delete(
        id: String,
        params: VoiceSampleDeleteParams = VoiceSampleDeleteParams.none(),
    ): CompletableFuture<Void?> = delete(id, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: VoiceSampleDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /** @see delete */
    fun delete(params: VoiceSampleDeleteParams): CompletableFuture<Void?> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(id: String, requestOptions: RequestOptions): CompletableFuture<Void?> =
        delete(id, VoiceSampleDeleteParams.none(), requestOptions)

    /**
     * Turns an existing uploaded voice clone's stored audio into a reusable voice sample and links
     * the clone to it. The audio is the clone's processed copy (often 10 seconds), so the sample
     * has `source: clone`.
     */
    fun fromClone(params: VoiceSampleFromCloneParams): CompletableFuture<VoiceSampleResponse> =
        fromClone(params, RequestOptions.none())

    /** @see fromClone */
    fun fromClone(
        params: VoiceSampleFromCloneParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<VoiceSampleResponse>

    /**
     * Downloads the stored master recording (24 kHz mono WAV, at most 60 seconds). With `model_id`,
     * returns the exact cut a voice clone with that model would use instead.
     */
    fun retrieveAudio(id: String): CompletableFuture<HttpResponse> =
        retrieveAudio(id, VoiceSampleRetrieveAudioParams.none())

    /** @see retrieveAudio */
    fun retrieveAudio(
        id: String,
        params: VoiceSampleRetrieveAudioParams = VoiceSampleRetrieveAudioParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HttpResponse> =
        retrieveAudio(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieveAudio */
    fun retrieveAudio(
        id: String,
        params: VoiceSampleRetrieveAudioParams = VoiceSampleRetrieveAudioParams.none(),
    ): CompletableFuture<HttpResponse> = retrieveAudio(id, params, RequestOptions.none())

    /** @see retrieveAudio */
    fun retrieveAudio(
        params: VoiceSampleRetrieveAudioParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HttpResponse>

    /** @see retrieveAudio */
    fun retrieveAudio(params: VoiceSampleRetrieveAudioParams): CompletableFuture<HttpResponse> =
        retrieveAudio(params, RequestOptions.none())

    /** @see retrieveAudio */
    fun retrieveAudio(id: String, requestOptions: RequestOptions): CompletableFuture<HttpResponse> =
        retrieveAudio(id, VoiceSampleRetrieveAudioParams.none(), requestOptions)

    /**
     * Returns the cut a voice clone with this model would use (listen to it with `GET
     * /voice_samples/{id}/audio`, passing the `provider` and `model_id` returned here and the same
     * `language`; without `model_id`, `/audio` returns the full recording instead) and, for models
     * that use a transcript (Qwen3TTS, Bayan), the transcript of that cut. Listen, fix the text if
     * needed, and pass it as `ref_text` to `POST /voice_clones/from_sample`.
     */
    fun retrieveReference(id: String): CompletableFuture<VoiceSampleRetrieveReferenceResponse> =
        retrieveReference(id, VoiceSampleRetrieveReferenceParams.none())

    /** @see retrieveReference */
    fun retrieveReference(
        id: String,
        params: VoiceSampleRetrieveReferenceParams = VoiceSampleRetrieveReferenceParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<VoiceSampleRetrieveReferenceResponse> =
        retrieveReference(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieveReference */
    fun retrieveReference(
        id: String,
        params: VoiceSampleRetrieveReferenceParams = VoiceSampleRetrieveReferenceParams.none(),
    ): CompletableFuture<VoiceSampleRetrieveReferenceResponse> =
        retrieveReference(id, params, RequestOptions.none())

    /** @see retrieveReference */
    fun retrieveReference(
        params: VoiceSampleRetrieveReferenceParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<VoiceSampleRetrieveReferenceResponse>

    /** @see retrieveReference */
    fun retrieveReference(
        params: VoiceSampleRetrieveReferenceParams
    ): CompletableFuture<VoiceSampleRetrieveReferenceResponse> =
        retrieveReference(params, RequestOptions.none())

    /** @see retrieveReference */
    fun retrieveReference(
        id: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<VoiceSampleRetrieveReferenceResponse> =
        retrieveReference(id, VoiceSampleRetrieveReferenceParams.none(), requestOptions)

    /**
     * A view of [VoiceSampleServiceAsync] that provides access to raw HTTP responses for each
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
        ): VoiceSampleServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /voice_samples`, but is otherwise the same as
         * [VoiceSampleServiceAsync.create].
         */
        fun create(
            params: VoiceSampleCreateParams
        ): CompletableFuture<HttpResponseFor<VoiceSampleResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: VoiceSampleCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<VoiceSampleResponse>>

        /**
         * Returns a raw HTTP response for `get /voice_samples/{id}`, but is otherwise the same as
         * [VoiceSampleServiceAsync.retrieve].
         */
        fun retrieve(id: String): CompletableFuture<HttpResponseFor<VoiceSampleResponse>> =
            retrieve(id, VoiceSampleRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: VoiceSampleRetrieveParams = VoiceSampleRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<VoiceSampleResponse>> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: VoiceSampleRetrieveParams = VoiceSampleRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<VoiceSampleResponse>> =
            retrieve(id, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: VoiceSampleRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<VoiceSampleResponse>>

        /** @see retrieve */
        fun retrieve(
            params: VoiceSampleRetrieveParams
        ): CompletableFuture<HttpResponseFor<VoiceSampleResponse>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<VoiceSampleResponse>> =
            retrieve(id, VoiceSampleRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /voice_samples`, but is otherwise the same as
         * [VoiceSampleServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<VoiceSampleListPageAsync>> =
            list(VoiceSampleListParams.none())

        /** @see list */
        fun list(
            params: VoiceSampleListParams = VoiceSampleListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<VoiceSampleListPageAsync>>

        /** @see list */
        fun list(
            params: VoiceSampleListParams = VoiceSampleListParams.none()
        ): CompletableFuture<HttpResponseFor<VoiceSampleListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<VoiceSampleListPageAsync>> =
            list(VoiceSampleListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /voice_samples/{id}`, but is otherwise the same
         * as [VoiceSampleServiceAsync.delete].
         */
        fun delete(id: String): CompletableFuture<HttpResponse> =
            delete(id, VoiceSampleDeleteParams.none())

        /** @see delete */
        fun delete(
            id: String,
            params: VoiceSampleDeleteParams = VoiceSampleDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            delete(params.toBuilder().id(id).build(), requestOptions)

        /** @see delete */
        fun delete(
            id: String,
            params: VoiceSampleDeleteParams = VoiceSampleDeleteParams.none(),
        ): CompletableFuture<HttpResponse> = delete(id, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: VoiceSampleDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /** @see delete */
        fun delete(params: VoiceSampleDeleteParams): CompletableFuture<HttpResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(id: String, requestOptions: RequestOptions): CompletableFuture<HttpResponse> =
            delete(id, VoiceSampleDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /voice_samples/from_clone`, but is otherwise the
         * same as [VoiceSampleServiceAsync.fromClone].
         */
        fun fromClone(
            params: VoiceSampleFromCloneParams
        ): CompletableFuture<HttpResponseFor<VoiceSampleResponse>> =
            fromClone(params, RequestOptions.none())

        /** @see fromClone */
        fun fromClone(
            params: VoiceSampleFromCloneParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<VoiceSampleResponse>>

        /**
         * Returns a raw HTTP response for `get /voice_samples/{id}/audio`, but is otherwise the
         * same as [VoiceSampleServiceAsync.retrieveAudio].
         */
        fun retrieveAudio(id: String): CompletableFuture<HttpResponse> =
            retrieveAudio(id, VoiceSampleRetrieveAudioParams.none())

        /** @see retrieveAudio */
        fun retrieveAudio(
            id: String,
            params: VoiceSampleRetrieveAudioParams = VoiceSampleRetrieveAudioParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            retrieveAudio(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieveAudio */
        fun retrieveAudio(
            id: String,
            params: VoiceSampleRetrieveAudioParams = VoiceSampleRetrieveAudioParams.none(),
        ): CompletableFuture<HttpResponse> = retrieveAudio(id, params, RequestOptions.none())

        /** @see retrieveAudio */
        fun retrieveAudio(
            params: VoiceSampleRetrieveAudioParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /** @see retrieveAudio */
        fun retrieveAudio(params: VoiceSampleRetrieveAudioParams): CompletableFuture<HttpResponse> =
            retrieveAudio(params, RequestOptions.none())

        /** @see retrieveAudio */
        fun retrieveAudio(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> =
            retrieveAudio(id, VoiceSampleRetrieveAudioParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /voice_samples/{id}/reference`, but is otherwise the
         * same as [VoiceSampleServiceAsync.retrieveReference].
         */
        fun retrieveReference(
            id: String
        ): CompletableFuture<HttpResponseFor<VoiceSampleRetrieveReferenceResponse>> =
            retrieveReference(id, VoiceSampleRetrieveReferenceParams.none())

        /** @see retrieveReference */
        fun retrieveReference(
            id: String,
            params: VoiceSampleRetrieveReferenceParams = VoiceSampleRetrieveReferenceParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<VoiceSampleRetrieveReferenceResponse>> =
            retrieveReference(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieveReference */
        fun retrieveReference(
            id: String,
            params: VoiceSampleRetrieveReferenceParams = VoiceSampleRetrieveReferenceParams.none(),
        ): CompletableFuture<HttpResponseFor<VoiceSampleRetrieveReferenceResponse>> =
            retrieveReference(id, params, RequestOptions.none())

        /** @see retrieveReference */
        fun retrieveReference(
            params: VoiceSampleRetrieveReferenceParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<VoiceSampleRetrieveReferenceResponse>>

        /** @see retrieveReference */
        fun retrieveReference(
            params: VoiceSampleRetrieveReferenceParams
        ): CompletableFuture<HttpResponseFor<VoiceSampleRetrieveReferenceResponse>> =
            retrieveReference(params, RequestOptions.none())

        /** @see retrieveReference */
        fun retrieveReference(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<VoiceSampleRetrieveReferenceResponse>> =
            retrieveReference(id, VoiceSampleRetrieveReferenceParams.none(), requestOptions)
    }
}
