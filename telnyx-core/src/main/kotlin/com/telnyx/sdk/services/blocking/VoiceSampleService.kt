// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.voicesamples.VoiceSampleCreateParams
import com.telnyx.sdk.models.voicesamples.VoiceSampleDeleteParams
import com.telnyx.sdk.models.voicesamples.VoiceSampleFromCloneParams
import com.telnyx.sdk.models.voicesamples.VoiceSampleListPage
import com.telnyx.sdk.models.voicesamples.VoiceSampleListParams
import com.telnyx.sdk.models.voicesamples.VoiceSampleResponse
import com.telnyx.sdk.models.voicesamples.VoiceSampleRetrieveAudioParams
import com.telnyx.sdk.models.voicesamples.VoiceSampleRetrieveParams
import com.telnyx.sdk.models.voicesamples.VoiceSampleRetrieveReferenceParams
import com.telnyx.sdk.models.voicesamples.VoiceSampleRetrieveReferenceResponse
import java.util.function.Consumer

/** Store reusable reference recordings and clone them with any voice clone provider and model. */
interface VoiceSampleService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): VoiceSampleService

    /**
     * Stores a reference recording that can seed voice clones for any provider and model. Supported
     * formats: WAV, MP3, FLAC, OGG, M4A. Maximum file size: 20MB. The audio is converted to 24 kHz
     * mono WAV and trimmed to 60 seconds; each clone derives its own cut from it.
     */
    fun create(params: VoiceSampleCreateParams): VoiceSampleResponse =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: VoiceSampleCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): VoiceSampleResponse

    /** Returns a single voice sample by ID. */
    fun retrieve(id: String): VoiceSampleResponse = retrieve(id, VoiceSampleRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: VoiceSampleRetrieveParams = VoiceSampleRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): VoiceSampleResponse = retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: VoiceSampleRetrieveParams = VoiceSampleRetrieveParams.none(),
    ): VoiceSampleResponse = retrieve(id, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: VoiceSampleRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): VoiceSampleResponse

    /** @see retrieve */
    fun retrieve(params: VoiceSampleRetrieveParams): VoiceSampleResponse =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(id: String, requestOptions: RequestOptions): VoiceSampleResponse =
        retrieve(id, VoiceSampleRetrieveParams.none(), requestOptions)

    /** Returns a paginated list of voice samples for the authenticated organization. */
    fun list(): VoiceSampleListPage = list(VoiceSampleListParams.none())

    /** @see list */
    fun list(
        params: VoiceSampleListParams = VoiceSampleListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): VoiceSampleListPage

    /** @see list */
    fun list(params: VoiceSampleListParams = VoiceSampleListParams.none()): VoiceSampleListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): VoiceSampleListPage =
        list(VoiceSampleListParams.none(), requestOptions)

    /**
     * Deletes the voice sample and its stored audio. Voice clones created from it keep working;
     * their `voice_sample_id` becomes `null`. If the audio cannot be deleted, nothing is deleted
     * and the request can be retried.
     */
    fun delete(id: String) = delete(id, VoiceSampleDeleteParams.none())

    /** @see delete */
    fun delete(
        id: String,
        params: VoiceSampleDeleteParams = VoiceSampleDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = delete(params.toBuilder().id(id).build(), requestOptions)

    /** @see delete */
    fun delete(id: String, params: VoiceSampleDeleteParams = VoiceSampleDeleteParams.none()) =
        delete(id, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: VoiceSampleDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    )

    /** @see delete */
    fun delete(params: VoiceSampleDeleteParams) = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(id: String, requestOptions: RequestOptions) =
        delete(id, VoiceSampleDeleteParams.none(), requestOptions)

    /**
     * Turns an existing uploaded voice clone's stored audio into a reusable voice sample and links
     * the clone to it. The audio is the clone's processed copy (often 10 seconds), so the sample
     * has `source: clone`.
     */
    fun fromClone(params: VoiceSampleFromCloneParams): VoiceSampleResponse =
        fromClone(params, RequestOptions.none())

    /** @see fromClone */
    fun fromClone(
        params: VoiceSampleFromCloneParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): VoiceSampleResponse

    /**
     * Downloads the stored master recording (24 kHz mono WAV, at most 60 seconds). With `model_id`,
     * returns the exact cut a voice clone with that model would use instead.
     */
    @MustBeClosed
    fun retrieveAudio(id: String): HttpResponse =
        retrieveAudio(id, VoiceSampleRetrieveAudioParams.none())

    /** @see retrieveAudio */
    @MustBeClosed
    fun retrieveAudio(
        id: String,
        params: VoiceSampleRetrieveAudioParams = VoiceSampleRetrieveAudioParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HttpResponse = retrieveAudio(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieveAudio */
    @MustBeClosed
    fun retrieveAudio(
        id: String,
        params: VoiceSampleRetrieveAudioParams = VoiceSampleRetrieveAudioParams.none(),
    ): HttpResponse = retrieveAudio(id, params, RequestOptions.none())

    /** @see retrieveAudio */
    @MustBeClosed
    fun retrieveAudio(
        params: VoiceSampleRetrieveAudioParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HttpResponse

    /** @see retrieveAudio */
    @MustBeClosed
    fun retrieveAudio(params: VoiceSampleRetrieveAudioParams): HttpResponse =
        retrieveAudio(params, RequestOptions.none())

    /** @see retrieveAudio */
    @MustBeClosed
    fun retrieveAudio(id: String, requestOptions: RequestOptions): HttpResponse =
        retrieveAudio(id, VoiceSampleRetrieveAudioParams.none(), requestOptions)

    /**
     * Returns the cut a voice clone with this model would use (listen to it with `GET
     * /voice_samples/{id}/audio`, passing the `provider` and `model_id` returned here and the same
     * `language`; without `model_id`, `/audio` returns the full recording instead) and, for models
     * that use a transcript (Qwen3TTS, Bayan), the transcript of that cut. Listen, fix the text if
     * needed, and pass it as `ref_text` to `POST /voice_clones/from_sample`.
     */
    fun retrieveReference(id: String): VoiceSampleRetrieveReferenceResponse =
        retrieveReference(id, VoiceSampleRetrieveReferenceParams.none())

    /** @see retrieveReference */
    fun retrieveReference(
        id: String,
        params: VoiceSampleRetrieveReferenceParams = VoiceSampleRetrieveReferenceParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): VoiceSampleRetrieveReferenceResponse =
        retrieveReference(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieveReference */
    fun retrieveReference(
        id: String,
        params: VoiceSampleRetrieveReferenceParams = VoiceSampleRetrieveReferenceParams.none(),
    ): VoiceSampleRetrieveReferenceResponse = retrieveReference(id, params, RequestOptions.none())

    /** @see retrieveReference */
    fun retrieveReference(
        params: VoiceSampleRetrieveReferenceParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): VoiceSampleRetrieveReferenceResponse

    /** @see retrieveReference */
    fun retrieveReference(
        params: VoiceSampleRetrieveReferenceParams
    ): VoiceSampleRetrieveReferenceResponse = retrieveReference(params, RequestOptions.none())

    /** @see retrieveReference */
    fun retrieveReference(
        id: String,
        requestOptions: RequestOptions,
    ): VoiceSampleRetrieveReferenceResponse =
        retrieveReference(id, VoiceSampleRetrieveReferenceParams.none(), requestOptions)

    /**
     * A view of [VoiceSampleService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): VoiceSampleService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /voice_samples`, but is otherwise the same as
         * [VoiceSampleService.create].
         */
        @MustBeClosed
        fun create(params: VoiceSampleCreateParams): HttpResponseFor<VoiceSampleResponse> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: VoiceSampleCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<VoiceSampleResponse>

        /**
         * Returns a raw HTTP response for `get /voice_samples/{id}`, but is otherwise the same as
         * [VoiceSampleService.retrieve].
         */
        @MustBeClosed
        fun retrieve(id: String): HttpResponseFor<VoiceSampleResponse> =
            retrieve(id, VoiceSampleRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            id: String,
            params: VoiceSampleRetrieveParams = VoiceSampleRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<VoiceSampleResponse> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            id: String,
            params: VoiceSampleRetrieveParams = VoiceSampleRetrieveParams.none(),
        ): HttpResponseFor<VoiceSampleResponse> = retrieve(id, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: VoiceSampleRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<VoiceSampleResponse>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: VoiceSampleRetrieveParams): HttpResponseFor<VoiceSampleResponse> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<VoiceSampleResponse> =
            retrieve(id, VoiceSampleRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /voice_samples`, but is otherwise the same as
         * [VoiceSampleService.list].
         */
        @MustBeClosed
        fun list(): HttpResponseFor<VoiceSampleListPage> = list(VoiceSampleListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: VoiceSampleListParams = VoiceSampleListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<VoiceSampleListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            params: VoiceSampleListParams = VoiceSampleListParams.none()
        ): HttpResponseFor<VoiceSampleListPage> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<VoiceSampleListPage> =
            list(VoiceSampleListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /voice_samples/{id}`, but is otherwise the same
         * as [VoiceSampleService.delete].
         */
        @MustBeClosed
        fun delete(id: String): HttpResponse = delete(id, VoiceSampleDeleteParams.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            id: String,
            params: VoiceSampleDeleteParams = VoiceSampleDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = delete(params.toBuilder().id(id).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(
            id: String,
            params: VoiceSampleDeleteParams = VoiceSampleDeleteParams.none(),
        ): HttpResponse = delete(id, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: VoiceSampleDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see delete */
        @MustBeClosed
        fun delete(params: VoiceSampleDeleteParams): HttpResponse =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(id: String, requestOptions: RequestOptions): HttpResponse =
            delete(id, VoiceSampleDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /voice_samples/from_clone`, but is otherwise the
         * same as [VoiceSampleService.fromClone].
         */
        @MustBeClosed
        fun fromClone(params: VoiceSampleFromCloneParams): HttpResponseFor<VoiceSampleResponse> =
            fromClone(params, RequestOptions.none())

        /** @see fromClone */
        @MustBeClosed
        fun fromClone(
            params: VoiceSampleFromCloneParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<VoiceSampleResponse>

        /**
         * Returns a raw HTTP response for `get /voice_samples/{id}/audio`, but is otherwise the
         * same as [VoiceSampleService.retrieveAudio].
         */
        @MustBeClosed
        fun retrieveAudio(id: String): HttpResponse =
            retrieveAudio(id, VoiceSampleRetrieveAudioParams.none())

        /** @see retrieveAudio */
        @MustBeClosed
        fun retrieveAudio(
            id: String,
            params: VoiceSampleRetrieveAudioParams = VoiceSampleRetrieveAudioParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = retrieveAudio(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieveAudio */
        @MustBeClosed
        fun retrieveAudio(
            id: String,
            params: VoiceSampleRetrieveAudioParams = VoiceSampleRetrieveAudioParams.none(),
        ): HttpResponse = retrieveAudio(id, params, RequestOptions.none())

        /** @see retrieveAudio */
        @MustBeClosed
        fun retrieveAudio(
            params: VoiceSampleRetrieveAudioParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see retrieveAudio */
        @MustBeClosed
        fun retrieveAudio(params: VoiceSampleRetrieveAudioParams): HttpResponse =
            retrieveAudio(params, RequestOptions.none())

        /** @see retrieveAudio */
        @MustBeClosed
        fun retrieveAudio(id: String, requestOptions: RequestOptions): HttpResponse =
            retrieveAudio(id, VoiceSampleRetrieveAudioParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /voice_samples/{id}/reference`, but is otherwise the
         * same as [VoiceSampleService.retrieveReference].
         */
        @MustBeClosed
        fun retrieveReference(id: String): HttpResponseFor<VoiceSampleRetrieveReferenceResponse> =
            retrieveReference(id, VoiceSampleRetrieveReferenceParams.none())

        /** @see retrieveReference */
        @MustBeClosed
        fun retrieveReference(
            id: String,
            params: VoiceSampleRetrieveReferenceParams = VoiceSampleRetrieveReferenceParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<VoiceSampleRetrieveReferenceResponse> =
            retrieveReference(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieveReference */
        @MustBeClosed
        fun retrieveReference(
            id: String,
            params: VoiceSampleRetrieveReferenceParams = VoiceSampleRetrieveReferenceParams.none(),
        ): HttpResponseFor<VoiceSampleRetrieveReferenceResponse> =
            retrieveReference(id, params, RequestOptions.none())

        /** @see retrieveReference */
        @MustBeClosed
        fun retrieveReference(
            params: VoiceSampleRetrieveReferenceParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<VoiceSampleRetrieveReferenceResponse>

        /** @see retrieveReference */
        @MustBeClosed
        fun retrieveReference(
            params: VoiceSampleRetrieveReferenceParams
        ): HttpResponseFor<VoiceSampleRetrieveReferenceResponse> =
            retrieveReference(params, RequestOptions.none())

        /** @see retrieveReference */
        @MustBeClosed
        fun retrieveReference(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<VoiceSampleRetrieveReferenceResponse> =
            retrieveReference(id, VoiceSampleRetrieveReferenceParams.none(), requestOptions)
    }
}
