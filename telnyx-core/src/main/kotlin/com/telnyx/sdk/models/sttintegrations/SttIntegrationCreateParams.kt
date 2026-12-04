// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.sttintegrations

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.telnyx.sdk.core.Enum
import com.telnyx.sdk.core.ExcludeMissing
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.JsonMissing
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.Params
import com.telnyx.sdk.core.checkKnown
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.http.QueryParams
import com.telnyx.sdk.core.toImmutable
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Register a WebSocket speech-to-text engine. The engine starts at `status: draft` and cannot serve
 * other organizations' traffic until an admin approves it (your own organization can try it with
 * its own key meanwhile). It is `visibility: private` unless you set `public`: a private engine can
 * be used only by your organization, a public one by any organization once it is `active`. See the
 * [Community STT engines guide](/docs/voice/stt/community-engines) for the full review flow.
 *
 * `websocket_url` must be `wss://` with a real host; a plain `ws://` URL is rejected, and so is a
 * credential embedded in it. Callers bring their own key for your engine: Telnyx stores none, so
 * there is nothing to register here. The engine needs at least one `models` entry.
 */
class SttIntegrationCreateParams
private constructor(
    private val body: Body,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * The models your engine offers, each with the languages it supports. A caller selects one by
     * sending its `name` as `model` next to the engine's name; your engine receives it as the
     * `model` connect parameter. At least one, up to 20; each `name` is 1-32 characters: lowercase
     * letters, digits, hyphens, underscores and dots, starting with a letter or digit. A model's
     * `supported_languages` is its own list: a model that lists none accepts any language. Models
     * and their languages are reviewed with the engine: changing them requires re-approval. Sending
     * `models` replaces the whole list.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun models(): List<CommunitySttEngineModel> = body.models()

    /**
     * The engine's unique name, and how you select it: send it as the engine (the start of `model`
     * on an assistant, `<name>` or `<name>/<model>`; `transcription_engine` on Call Control and
     * WebSocket streaming; `transcriptionEngine` in TeXML) together with your own key
     * (`api_key_ref`). 1-64 characters: lowercase letters, digits, hyphens and underscores,
     * starting with a letter or digit. Vendor names (`deepgram`, `azure`, `telnyx`, `google`,
     * `xai`, `assemblyai`, `speechmatics`, `soniox`, `parakeet`, `nvidia`, `omi-health`, `humain`,
     * `reson8`, `cohere`, `fish`, `fishaudio`, `fish-audio`, `openai`, `distil-whisper`, and the
     * spellings `omi_health`, `distil_whisper`, `fish_audio`, `deepgram-flux` and `deepgram_flux`),
     * Deepgram's models written without the vendor (`flux`, `flux-multi`, `nova-2`, `nova-3` and
     * `nova-3-medical`), the legacy engine codes `a` and `b`, and `custom` are reserved. Unique
     * across all Telnyx accounts and cannot be changed after creation.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun name(): String = body.name()

    /**
     * The engine's WebSocket endpoint. Must be a `wss://` URL with a host on the public internet:
     * plaintext `ws://`, private, loopback, link-local, shared (carrier-grade NAT), benchmarking,
     * documentation, multicast and reserved addresses, numeric spellings of an address other than
     * the plain dotted form, and internal hostnames (single-label names and names ending in
     * `.local`, `.internal`, `.consul`, `.svc` or `.telnyx.io`, for example) are rejected. Do not
     * embed credentials in the URL: a query parameter whose name looks like a credential (it
     * contains `token`, `key`, `secret`, `password`, `pwd`, `auth`, `credential` or `bearer`) is
     * rejected, and callers send their own key.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun websocketUrl(): String = body.websocketUrl()

    /**
     * How long a caller waits for your engine's WebSocket handshake before giving up.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun connectTimeoutMs(): Optional<Long> = body.connectTimeoutMs()

    /**
     * Not shown on `GET /stt_integrations/discoverable`; visible only on your own engine record.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun contactEmail(): Optional<String> = body.contactEmail()

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun dataRetentionPolicyUrl(): Optional<String> = body.dataRetentionPolicyUrl()

    /**
     * The model used when a call names none. Must be the `name` of one of `models`. Required when
     * the engine has more than one model; with a single model it is that model and may be omitted.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun defaultModel(): Optional<String> = body.defaultModel()

    /**
     * An `https://` page where callers learn how to get a key for your engine and how to use it,
     * with a host and no credentials in it, at most 2048 characters. Shown in `GET
     * /stt_integrations/discoverable`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun documentationUrl(): Optional<String> = body.documentationUrl()

    /**
     * Stored for your own reference only — not currently read by any caller, so setting it has no
     * effect on call behavior yet.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun fallbackEngine(): Optional<String> = body.fallbackEngine()

    /**
     * Audio formats your engine accepts: any of `linear16`, `linear32`, `mulaw`, `alaw`, `opus`,
     * `amr_nb` and `speex`. It must include `linear32`, the format calls and AI Assistants send.
     * Declaring none (or an empty list) means your engine receives `linear16`, `linear32`, `mulaw`
     * or `alaw`; to receive `opus`, `amr_nb` or `speex`, list them.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun supportedEncodings(): Optional<List<SupportedEncoding>> = body.supportedEncodings()

    /**
     * Audio sample rates (Hz) your engine accepts, from 1 to 48000. It must include `16000`, the
     * rate calls and AI Assistants send. Declaring none (or an empty list) means your engine
     * receives 8000 or 16000 Hz audio; to receive any other rate, list it.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun supportedSampleRates(): Optional<List<Long>> = body.supportedSampleRates()

    /**
     * `private`: listed only for the owning organization, and usable only by it while `status` is
     * `draft` or `active`. `public`: once `status` is `active`, listed for every organization via
     * `GET /stt_integrations/discoverable` and usable by any organization, by the engine's `name`.
     * A public engine that is not `active` (`draft`, `disabled` or `suspended`) is not usable by
     * other organizations.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun visibility(): Optional<CommunitySttEngineVisibility> = body.visibility()

    /**
     * Returns the raw JSON value of [models].
     *
     * Unlike [models], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _models(): JsonField<List<CommunitySttEngineModel>> = body._models()

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _name(): JsonField<String> = body._name()

    /**
     * Returns the raw JSON value of [websocketUrl].
     *
     * Unlike [websocketUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _websocketUrl(): JsonField<String> = body._websocketUrl()

    /**
     * Returns the raw JSON value of [connectTimeoutMs].
     *
     * Unlike [connectTimeoutMs], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _connectTimeoutMs(): JsonField<Long> = body._connectTimeoutMs()

    /**
     * Returns the raw JSON value of [contactEmail].
     *
     * Unlike [contactEmail], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _contactEmail(): JsonField<String> = body._contactEmail()

    /**
     * Returns the raw JSON value of [dataRetentionPolicyUrl].
     *
     * Unlike [dataRetentionPolicyUrl], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _dataRetentionPolicyUrl(): JsonField<String> = body._dataRetentionPolicyUrl()

    /**
     * Returns the raw JSON value of [defaultModel].
     *
     * Unlike [defaultModel], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _defaultModel(): JsonField<String> = body._defaultModel()

    /**
     * Returns the raw JSON value of [documentationUrl].
     *
     * Unlike [documentationUrl], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _documentationUrl(): JsonField<String> = body._documentationUrl()

    /**
     * Returns the raw JSON value of [fallbackEngine].
     *
     * Unlike [fallbackEngine], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _fallbackEngine(): JsonField<String> = body._fallbackEngine()

    /**
     * Returns the raw JSON value of [supportedEncodings].
     *
     * Unlike [supportedEncodings], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _supportedEncodings(): JsonField<List<SupportedEncoding>> = body._supportedEncodings()

    /**
     * Returns the raw JSON value of [supportedSampleRates].
     *
     * Unlike [supportedSampleRates], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _supportedSampleRates(): JsonField<List<Long>> = body._supportedSampleRates()

    /**
     * Returns the raw JSON value of [visibility].
     *
     * Unlike [visibility], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _visibility(): JsonField<CommunitySttEngineVisibility> = body._visibility()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [SttIntegrationCreateParams].
         *
         * The following fields are required:
         * ```java
         * .models()
         * .name()
         * .websocketUrl()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SttIntegrationCreateParams]. */
    class Builder internal constructor() {

        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(sttIntegrationCreateParams: SttIntegrationCreateParams) = apply {
            body = sttIntegrationCreateParams.body.toBuilder()
            additionalHeaders = sttIntegrationCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = sttIntegrationCreateParams.additionalQueryParams.toBuilder()
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [models]
         * - [name]
         * - [websocketUrl]
         * - [connectTimeoutMs]
         * - [contactEmail]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /**
         * The models your engine offers, each with the languages it supports. A caller selects one
         * by sending its `name` as `model` next to the engine's name; your engine receives it as
         * the `model` connect parameter. At least one, up to 20; each `name` is 1-32 characters:
         * lowercase letters, digits, hyphens, underscores and dots, starting with a letter or
         * digit. A model's `supported_languages` is its own list: a model that lists none accepts
         * any language. Models and their languages are reviewed with the engine: changing them
         * requires re-approval. Sending `models` replaces the whole list.
         */
        fun models(models: List<CommunitySttEngineModel>) = apply { body.models(models) }

        /**
         * Sets [Builder.models] to an arbitrary JSON value.
         *
         * You should usually call [Builder.models] with a well-typed
         * `List<CommunitySttEngineModel>` value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun models(models: JsonField<List<CommunitySttEngineModel>>) = apply { body.models(models) }

        /**
         * Adds a single [CommunitySttEngineModel] to [models].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addModel(model: CommunitySttEngineModel) = apply { body.addModel(model) }

        /**
         * The engine's unique name, and how you select it: send it as the engine (the start of
         * `model` on an assistant, `<name>` or `<name>/<model>`; `transcription_engine` on Call
         * Control and WebSocket streaming; `transcriptionEngine` in TeXML) together with your own
         * key (`api_key_ref`). 1-64 characters: lowercase letters, digits, hyphens and underscores,
         * starting with a letter or digit. Vendor names (`deepgram`, `azure`, `telnyx`, `google`,
         * `xai`, `assemblyai`, `speechmatics`, `soniox`, `parakeet`, `nvidia`, `omi-health`,
         * `humain`, `reson8`, `cohere`, `fish`, `fishaudio`, `fish-audio`, `openai`,
         * `distil-whisper`, and the spellings `omi_health`, `distil_whisper`, `fish_audio`,
         * `deepgram-flux` and `deepgram_flux`), Deepgram's models written without the vendor
         * (`flux`, `flux-multi`, `nova-2`, `nova-3` and `nova-3-medical`), the legacy engine codes
         * `a` and `b`, and `custom` are reserved. Unique across all Telnyx accounts and cannot be
         * changed after creation.
         */
        fun name(name: String) = apply { body.name(name) }

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { body.name(name) }

        /**
         * The engine's WebSocket endpoint. Must be a `wss://` URL with a host on the public
         * internet: plaintext `ws://`, private, loopback, link-local, shared (carrier-grade NAT),
         * benchmarking, documentation, multicast and reserved addresses, numeric spellings of an
         * address other than the plain dotted form, and internal hostnames (single-label names and
         * names ending in `.local`, `.internal`, `.consul`, `.svc` or `.telnyx.io`, for example)
         * are rejected. Do not embed credentials in the URL: a query parameter whose name looks
         * like a credential (it contains `token`, `key`, `secret`, `password`, `pwd`, `auth`,
         * `credential` or `bearer`) is rejected, and callers send their own key.
         */
        fun websocketUrl(websocketUrl: String) = apply { body.websocketUrl(websocketUrl) }

        /**
         * Sets [Builder.websocketUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.websocketUrl] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun websocketUrl(websocketUrl: JsonField<String>) = apply {
            body.websocketUrl(websocketUrl)
        }

        /** How long a caller waits for your engine's WebSocket handshake before giving up. */
        fun connectTimeoutMs(connectTimeoutMs: Long) = apply {
            body.connectTimeoutMs(connectTimeoutMs)
        }

        /**
         * Sets [Builder.connectTimeoutMs] to an arbitrary JSON value.
         *
         * You should usually call [Builder.connectTimeoutMs] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun connectTimeoutMs(connectTimeoutMs: JsonField<Long>) = apply {
            body.connectTimeoutMs(connectTimeoutMs)
        }

        /**
         * Not shown on `GET /stt_integrations/discoverable`; visible only on your own engine
         * record.
         */
        fun contactEmail(contactEmail: String) = apply { body.contactEmail(contactEmail) }

        /**
         * Sets [Builder.contactEmail] to an arbitrary JSON value.
         *
         * You should usually call [Builder.contactEmail] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun contactEmail(contactEmail: JsonField<String>) = apply {
            body.contactEmail(contactEmail)
        }

        fun dataRetentionPolicyUrl(dataRetentionPolicyUrl: String) = apply {
            body.dataRetentionPolicyUrl(dataRetentionPolicyUrl)
        }

        /**
         * Sets [Builder.dataRetentionPolicyUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dataRetentionPolicyUrl] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun dataRetentionPolicyUrl(dataRetentionPolicyUrl: JsonField<String>) = apply {
            body.dataRetentionPolicyUrl(dataRetentionPolicyUrl)
        }

        /**
         * The model used when a call names none. Must be the `name` of one of `models`. Required
         * when the engine has more than one model; with a single model it is that model and may be
         * omitted.
         */
        fun defaultModel(defaultModel: String?) = apply { body.defaultModel(defaultModel) }

        /** Alias for calling [Builder.defaultModel] with `defaultModel.orElse(null)`. */
        fun defaultModel(defaultModel: Optional<String>) = defaultModel(defaultModel.getOrNull())

        /**
         * Sets [Builder.defaultModel] to an arbitrary JSON value.
         *
         * You should usually call [Builder.defaultModel] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun defaultModel(defaultModel: JsonField<String>) = apply {
            body.defaultModel(defaultModel)
        }

        /**
         * An `https://` page where callers learn how to get a key for your engine and how to use
         * it, with a host and no credentials in it, at most 2048 characters. Shown in `GET
         * /stt_integrations/discoverable`.
         */
        fun documentationUrl(documentationUrl: String) = apply {
            body.documentationUrl(documentationUrl)
        }

        /**
         * Sets [Builder.documentationUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.documentationUrl] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun documentationUrl(documentationUrl: JsonField<String>) = apply {
            body.documentationUrl(documentationUrl)
        }

        /**
         * Stored for your own reference only — not currently read by any caller, so setting it has
         * no effect on call behavior yet.
         */
        fun fallbackEngine(fallbackEngine: String) = apply { body.fallbackEngine(fallbackEngine) }

        /**
         * Sets [Builder.fallbackEngine] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fallbackEngine] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun fallbackEngine(fallbackEngine: JsonField<String>) = apply {
            body.fallbackEngine(fallbackEngine)
        }

        /**
         * Audio formats your engine accepts: any of `linear16`, `linear32`, `mulaw`, `alaw`,
         * `opus`, `amr_nb` and `speex`. It must include `linear32`, the format calls and AI
         * Assistants send. Declaring none (or an empty list) means your engine receives `linear16`,
         * `linear32`, `mulaw` or `alaw`; to receive `opus`, `amr_nb` or `speex`, list them.
         */
        fun supportedEncodings(supportedEncodings: List<SupportedEncoding>) = apply {
            body.supportedEncodings(supportedEncodings)
        }

        /**
         * Sets [Builder.supportedEncodings] to an arbitrary JSON value.
         *
         * You should usually call [Builder.supportedEncodings] with a well-typed
         * `List<SupportedEncoding>` value instead. This method is primarily for setting the field
         * to an undocumented or not yet supported value.
         */
        fun supportedEncodings(supportedEncodings: JsonField<List<SupportedEncoding>>) = apply {
            body.supportedEncodings(supportedEncodings)
        }

        /**
         * Adds a single [SupportedEncoding] to [supportedEncodings].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addSupportedEncoding(supportedEncoding: SupportedEncoding) = apply {
            body.addSupportedEncoding(supportedEncoding)
        }

        /**
         * Audio sample rates (Hz) your engine accepts, from 1 to 48000. It must include `16000`,
         * the rate calls and AI Assistants send. Declaring none (or an empty list) means your
         * engine receives 8000 or 16000 Hz audio; to receive any other rate, list it.
         */
        fun supportedSampleRates(supportedSampleRates: List<Long>) = apply {
            body.supportedSampleRates(supportedSampleRates)
        }

        /**
         * Sets [Builder.supportedSampleRates] to an arbitrary JSON value.
         *
         * You should usually call [Builder.supportedSampleRates] with a well-typed `List<Long>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun supportedSampleRates(supportedSampleRates: JsonField<List<Long>>) = apply {
            body.supportedSampleRates(supportedSampleRates)
        }

        /**
         * Adds a single [Long] to [supportedSampleRates].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addSupportedSampleRate(supportedSampleRate: Long) = apply {
            body.addSupportedSampleRate(supportedSampleRate)
        }

        /**
         * `private`: listed only for the owning organization, and usable only by it while `status`
         * is `draft` or `active`. `public`: once `status` is `active`, listed for every
         * organization via `GET /stt_integrations/discoverable` and usable by any organization, by
         * the engine's `name`. A public engine that is not `active` (`draft`, `disabled` or
         * `suspended`) is not usable by other organizations.
         */
        fun visibility(visibility: CommunitySttEngineVisibility) = apply {
            body.visibility(visibility)
        }

        /**
         * Sets [Builder.visibility] to an arbitrary JSON value.
         *
         * You should usually call [Builder.visibility] with a well-typed
         * [CommunitySttEngineVisibility] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun visibility(visibility: JsonField<CommunitySttEngineVisibility>) = apply {
            body.visibility(visibility)
        }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
        }

        fun additionalHeaders(additionalHeaders: com.telnyx.sdk.core.http.Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: com.telnyx.sdk.core.http.Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: com.telnyx.sdk.core.http.Headers) =
            apply {
                this.additionalHeaders.replaceAll(additionalHeaders)
            }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [SttIntegrationCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .models()
         * .name()
         * .websocketUrl()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): SttIntegrationCreateParams =
            SttIntegrationCreateParams(
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val models: JsonField<List<CommunitySttEngineModel>>,
        private val name: JsonField<String>,
        private val websocketUrl: JsonField<String>,
        private val connectTimeoutMs: JsonField<Long>,
        private val contactEmail: JsonField<String>,
        private val dataRetentionPolicyUrl: JsonField<String>,
        private val defaultModel: JsonField<String>,
        private val documentationUrl: JsonField<String>,
        private val fallbackEngine: JsonField<String>,
        private val supportedEncodings: JsonField<List<SupportedEncoding>>,
        private val supportedSampleRates: JsonField<List<Long>>,
        private val visibility: JsonField<CommunitySttEngineVisibility>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("models")
            @ExcludeMissing
            models: JsonField<List<CommunitySttEngineModel>> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("websocket_url")
            @ExcludeMissing
            websocketUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("connect_timeout_ms")
            @ExcludeMissing
            connectTimeoutMs: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("contact_email")
            @ExcludeMissing
            contactEmail: JsonField<String> = JsonMissing.of(),
            @JsonProperty("data_retention_policy_url")
            @ExcludeMissing
            dataRetentionPolicyUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("default_model")
            @ExcludeMissing
            defaultModel: JsonField<String> = JsonMissing.of(),
            @JsonProperty("documentation_url")
            @ExcludeMissing
            documentationUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("fallback_engine")
            @ExcludeMissing
            fallbackEngine: JsonField<String> = JsonMissing.of(),
            @JsonProperty("supported_encodings")
            @ExcludeMissing
            supportedEncodings: JsonField<List<SupportedEncoding>> = JsonMissing.of(),
            @JsonProperty("supported_sample_rates")
            @ExcludeMissing
            supportedSampleRates: JsonField<List<Long>> = JsonMissing.of(),
            @JsonProperty("visibility")
            @ExcludeMissing
            visibility: JsonField<CommunitySttEngineVisibility> = JsonMissing.of(),
        ) : this(
            models,
            name,
            websocketUrl,
            connectTimeoutMs,
            contactEmail,
            dataRetentionPolicyUrl,
            defaultModel,
            documentationUrl,
            fallbackEngine,
            supportedEncodings,
            supportedSampleRates,
            visibility,
            mutableMapOf(),
        )

        /**
         * The models your engine offers, each with the languages it supports. A caller selects one
         * by sending its `name` as `model` next to the engine's name; your engine receives it as
         * the `model` connect parameter. At least one, up to 20; each `name` is 1-32 characters:
         * lowercase letters, digits, hyphens, underscores and dots, starting with a letter or
         * digit. A model's `supported_languages` is its own list: a model that lists none accepts
         * any language. Models and their languages are reviewed with the engine: changing them
         * requires re-approval. Sending `models` replaces the whole list.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun models(): List<CommunitySttEngineModel> = models.getRequired("models")

        /**
         * The engine's unique name, and how you select it: send it as the engine (the start of
         * `model` on an assistant, `<name>` or `<name>/<model>`; `transcription_engine` on Call
         * Control and WebSocket streaming; `transcriptionEngine` in TeXML) together with your own
         * key (`api_key_ref`). 1-64 characters: lowercase letters, digits, hyphens and underscores,
         * starting with a letter or digit. Vendor names (`deepgram`, `azure`, `telnyx`, `google`,
         * `xai`, `assemblyai`, `speechmatics`, `soniox`, `parakeet`, `nvidia`, `omi-health`,
         * `humain`, `reson8`, `cohere`, `fish`, `fishaudio`, `fish-audio`, `openai`,
         * `distil-whisper`, and the spellings `omi_health`, `distil_whisper`, `fish_audio`,
         * `deepgram-flux` and `deepgram_flux`), Deepgram's models written without the vendor
         * (`flux`, `flux-multi`, `nova-2`, `nova-3` and `nova-3-medical`), the legacy engine codes
         * `a` and `b`, and `custom` are reserved. Unique across all Telnyx accounts and cannot be
         * changed after creation.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun name(): String = name.getRequired("name")

        /**
         * The engine's WebSocket endpoint. Must be a `wss://` URL with a host on the public
         * internet: plaintext `ws://`, private, loopback, link-local, shared (carrier-grade NAT),
         * benchmarking, documentation, multicast and reserved addresses, numeric spellings of an
         * address other than the plain dotted form, and internal hostnames (single-label names and
         * names ending in `.local`, `.internal`, `.consul`, `.svc` or `.telnyx.io`, for example)
         * are rejected. Do not embed credentials in the URL: a query parameter whose name looks
         * like a credential (it contains `token`, `key`, `secret`, `password`, `pwd`, `auth`,
         * `credential` or `bearer`) is rejected, and callers send their own key.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun websocketUrl(): String = websocketUrl.getRequired("websocket_url")

        /**
         * How long a caller waits for your engine's WebSocket handshake before giving up.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun connectTimeoutMs(): Optional<Long> = connectTimeoutMs.getOptional("connect_timeout_ms")

        /**
         * Not shown on `GET /stt_integrations/discoverable`; visible only on your own engine
         * record.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun contactEmail(): Optional<String> = contactEmail.getOptional("contact_email")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun dataRetentionPolicyUrl(): Optional<String> =
            dataRetentionPolicyUrl.getOptional("data_retention_policy_url")

        /**
         * The model used when a call names none. Must be the `name` of one of `models`. Required
         * when the engine has more than one model; with a single model it is that model and may be
         * omitted.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun defaultModel(): Optional<String> = defaultModel.getOptional("default_model")

        /**
         * An `https://` page where callers learn how to get a key for your engine and how to use
         * it, with a host and no credentials in it, at most 2048 characters. Shown in `GET
         * /stt_integrations/discoverable`.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun documentationUrl(): Optional<String> = documentationUrl.getOptional("documentation_url")

        /**
         * Stored for your own reference only — not currently read by any caller, so setting it has
         * no effect on call behavior yet.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun fallbackEngine(): Optional<String> = fallbackEngine.getOptional("fallback_engine")

        /**
         * Audio formats your engine accepts: any of `linear16`, `linear32`, `mulaw`, `alaw`,
         * `opus`, `amr_nb` and `speex`. It must include `linear32`, the format calls and AI
         * Assistants send. Declaring none (or an empty list) means your engine receives `linear16`,
         * `linear32`, `mulaw` or `alaw`; to receive `opus`, `amr_nb` or `speex`, list them.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun supportedEncodings(): Optional<List<SupportedEncoding>> =
            supportedEncodings.getOptional("supported_encodings")

        /**
         * Audio sample rates (Hz) your engine accepts, from 1 to 48000. It must include `16000`,
         * the rate calls and AI Assistants send. Declaring none (or an empty list) means your
         * engine receives 8000 or 16000 Hz audio; to receive any other rate, list it.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun supportedSampleRates(): Optional<List<Long>> =
            supportedSampleRates.getOptional("supported_sample_rates")

        /**
         * `private`: listed only for the owning organization, and usable only by it while `status`
         * is `draft` or `active`. `public`: once `status` is `active`, listed for every
         * organization via `GET /stt_integrations/discoverable` and usable by any organization, by
         * the engine's `name`. A public engine that is not `active` (`draft`, `disabled` or
         * `suspended`) is not usable by other organizations.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun visibility(): Optional<CommunitySttEngineVisibility> =
            visibility.getOptional("visibility")

        /**
         * Returns the raw JSON value of [models].
         *
         * Unlike [models], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("models")
        @ExcludeMissing
        fun _models(): JsonField<List<CommunitySttEngineModel>> = models

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

        /**
         * Returns the raw JSON value of [websocketUrl].
         *
         * Unlike [websocketUrl], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("websocket_url")
        @ExcludeMissing
        fun _websocketUrl(): JsonField<String> = websocketUrl

        /**
         * Returns the raw JSON value of [connectTimeoutMs].
         *
         * Unlike [connectTimeoutMs], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("connect_timeout_ms")
        @ExcludeMissing
        fun _connectTimeoutMs(): JsonField<Long> = connectTimeoutMs

        /**
         * Returns the raw JSON value of [contactEmail].
         *
         * Unlike [contactEmail], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("contact_email")
        @ExcludeMissing
        fun _contactEmail(): JsonField<String> = contactEmail

        /**
         * Returns the raw JSON value of [dataRetentionPolicyUrl].
         *
         * Unlike [dataRetentionPolicyUrl], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("data_retention_policy_url")
        @ExcludeMissing
        fun _dataRetentionPolicyUrl(): JsonField<String> = dataRetentionPolicyUrl

        /**
         * Returns the raw JSON value of [defaultModel].
         *
         * Unlike [defaultModel], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("default_model")
        @ExcludeMissing
        fun _defaultModel(): JsonField<String> = defaultModel

        /**
         * Returns the raw JSON value of [documentationUrl].
         *
         * Unlike [documentationUrl], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("documentation_url")
        @ExcludeMissing
        fun _documentationUrl(): JsonField<String> = documentationUrl

        /**
         * Returns the raw JSON value of [fallbackEngine].
         *
         * Unlike [fallbackEngine], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("fallback_engine")
        @ExcludeMissing
        fun _fallbackEngine(): JsonField<String> = fallbackEngine

        /**
         * Returns the raw JSON value of [supportedEncodings].
         *
         * Unlike [supportedEncodings], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("supported_encodings")
        @ExcludeMissing
        fun _supportedEncodings(): JsonField<List<SupportedEncoding>> = supportedEncodings

        /**
         * Returns the raw JSON value of [supportedSampleRates].
         *
         * Unlike [supportedSampleRates], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("supported_sample_rates")
        @ExcludeMissing
        fun _supportedSampleRates(): JsonField<List<Long>> = supportedSampleRates

        /**
         * Returns the raw JSON value of [visibility].
         *
         * Unlike [visibility], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("visibility")
        @ExcludeMissing
        fun _visibility(): JsonField<CommunitySttEngineVisibility> = visibility

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```java
             * .models()
             * .name()
             * .websocketUrl()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var models: JsonField<MutableList<CommunitySttEngineModel>>? = null
            private var name: JsonField<String>? = null
            private var websocketUrl: JsonField<String>? = null
            private var connectTimeoutMs: JsonField<Long> = JsonMissing.of()
            private var contactEmail: JsonField<String> = JsonMissing.of()
            private var dataRetentionPolicyUrl: JsonField<String> = JsonMissing.of()
            private var defaultModel: JsonField<String> = JsonMissing.of()
            private var documentationUrl: JsonField<String> = JsonMissing.of()
            private var fallbackEngine: JsonField<String> = JsonMissing.of()
            private var supportedEncodings: JsonField<MutableList<SupportedEncoding>>? = null
            private var supportedSampleRates: JsonField<MutableList<Long>>? = null
            private var visibility: JsonField<CommunitySttEngineVisibility> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                models = body.models.map { it.toMutableList() }
                name = body.name
                websocketUrl = body.websocketUrl
                connectTimeoutMs = body.connectTimeoutMs
                contactEmail = body.contactEmail
                dataRetentionPolicyUrl = body.dataRetentionPolicyUrl
                defaultModel = body.defaultModel
                documentationUrl = body.documentationUrl
                fallbackEngine = body.fallbackEngine
                supportedEncodings = body.supportedEncodings.map { it.toMutableList() }
                supportedSampleRates = body.supportedSampleRates.map { it.toMutableList() }
                visibility = body.visibility
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * The models your engine offers, each with the languages it supports. A caller selects
             * one by sending its `name` as `model` next to the engine's name; your engine receives
             * it as the `model` connect parameter. At least one, up to 20; each `name` is 1-32
             * characters: lowercase letters, digits, hyphens, underscores and dots, starting with a
             * letter or digit. A model's `supported_languages` is its own list: a model that lists
             * none accepts any language. Models and their languages are reviewed with the engine:
             * changing them requires re-approval. Sending `models` replaces the whole list.
             */
            fun models(models: List<CommunitySttEngineModel>) = models(JsonField.of(models))

            /**
             * Sets [Builder.models] to an arbitrary JSON value.
             *
             * You should usually call [Builder.models] with a well-typed
             * `List<CommunitySttEngineModel>` value instead. This method is primarily for setting
             * the field to an undocumented or not yet supported value.
             */
            fun models(models: JsonField<List<CommunitySttEngineModel>>) = apply {
                this.models = models.map { it.toMutableList() }
            }

            /**
             * Adds a single [CommunitySttEngineModel] to [models].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addModel(model: CommunitySttEngineModel) = apply {
                models =
                    (models ?: JsonField.of(mutableListOf())).also {
                        checkKnown("models", it).add(model)
                    }
            }

            /**
             * The engine's unique name, and how you select it: send it as the engine (the start of
             * `model` on an assistant, `<name>` or `<name>/<model>`; `transcription_engine` on Call
             * Control and WebSocket streaming; `transcriptionEngine` in TeXML) together with your
             * own key (`api_key_ref`). 1-64 characters: lowercase letters, digits, hyphens and
             * underscores, starting with a letter or digit. Vendor names (`deepgram`, `azure`,
             * `telnyx`, `google`, `xai`, `assemblyai`, `speechmatics`, `soniox`, `parakeet`,
             * `nvidia`, `omi-health`, `humain`, `reson8`, `cohere`, `fish`, `fishaudio`,
             * `fish-audio`, `openai`, `distil-whisper`, and the spellings `omi_health`,
             * `distil_whisper`, `fish_audio`, `deepgram-flux` and `deepgram_flux`), Deepgram's
             * models written without the vendor (`flux`, `flux-multi`, `nova-2`, `nova-3` and
             * `nova-3-medical`), the legacy engine codes `a` and `b`, and `custom` are reserved.
             * Unique across all Telnyx accounts and cannot be changed after creation.
             */
            fun name(name: String) = name(JsonField.of(name))

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

            /**
             * The engine's WebSocket endpoint. Must be a `wss://` URL with a host on the public
             * internet: plaintext `ws://`, private, loopback, link-local, shared (carrier-grade
             * NAT), benchmarking, documentation, multicast and reserved addresses, numeric
             * spellings of an address other than the plain dotted form, and internal hostnames
             * (single-label names and names ending in `.local`, `.internal`, `.consul`, `.svc` or
             * `.telnyx.io`, for example) are rejected. Do not embed credentials in the URL: a query
             * parameter whose name looks like a credential (it contains `token`, `key`, `secret`,
             * `password`, `pwd`, `auth`, `credential` or `bearer`) is rejected, and callers send
             * their own key.
             */
            fun websocketUrl(websocketUrl: String) = websocketUrl(JsonField.of(websocketUrl))

            /**
             * Sets [Builder.websocketUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.websocketUrl] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun websocketUrl(websocketUrl: JsonField<String>) = apply {
                this.websocketUrl = websocketUrl
            }

            /** How long a caller waits for your engine's WebSocket handshake before giving up. */
            fun connectTimeoutMs(connectTimeoutMs: Long) =
                connectTimeoutMs(JsonField.of(connectTimeoutMs))

            /**
             * Sets [Builder.connectTimeoutMs] to an arbitrary JSON value.
             *
             * You should usually call [Builder.connectTimeoutMs] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun connectTimeoutMs(connectTimeoutMs: JsonField<Long>) = apply {
                this.connectTimeoutMs = connectTimeoutMs
            }

            /**
             * Not shown on `GET /stt_integrations/discoverable`; visible only on your own engine
             * record.
             */
            fun contactEmail(contactEmail: String) = contactEmail(JsonField.of(contactEmail))

            /**
             * Sets [Builder.contactEmail] to an arbitrary JSON value.
             *
             * You should usually call [Builder.contactEmail] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun contactEmail(contactEmail: JsonField<String>) = apply {
                this.contactEmail = contactEmail
            }

            fun dataRetentionPolicyUrl(dataRetentionPolicyUrl: String) =
                dataRetentionPolicyUrl(JsonField.of(dataRetentionPolicyUrl))

            /**
             * Sets [Builder.dataRetentionPolicyUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.dataRetentionPolicyUrl] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun dataRetentionPolicyUrl(dataRetentionPolicyUrl: JsonField<String>) = apply {
                this.dataRetentionPolicyUrl = dataRetentionPolicyUrl
            }

            /**
             * The model used when a call names none. Must be the `name` of one of `models`.
             * Required when the engine has more than one model; with a single model it is that
             * model and may be omitted.
             */
            fun defaultModel(defaultModel: String?) =
                defaultModel(JsonField.ofNullable(defaultModel))

            /** Alias for calling [Builder.defaultModel] with `defaultModel.orElse(null)`. */
            fun defaultModel(defaultModel: Optional<String>) =
                defaultModel(defaultModel.getOrNull())

            /**
             * Sets [Builder.defaultModel] to an arbitrary JSON value.
             *
             * You should usually call [Builder.defaultModel] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun defaultModel(defaultModel: JsonField<String>) = apply {
                this.defaultModel = defaultModel
            }

            /**
             * An `https://` page where callers learn how to get a key for your engine and how to
             * use it, with a host and no credentials in it, at most 2048 characters. Shown in `GET
             * /stt_integrations/discoverable`.
             */
            fun documentationUrl(documentationUrl: String) =
                documentationUrl(JsonField.of(documentationUrl))

            /**
             * Sets [Builder.documentationUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.documentationUrl] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun documentationUrl(documentationUrl: JsonField<String>) = apply {
                this.documentationUrl = documentationUrl
            }

            /**
             * Stored for your own reference only — not currently read by any caller, so setting it
             * has no effect on call behavior yet.
             */
            fun fallbackEngine(fallbackEngine: String) =
                fallbackEngine(JsonField.of(fallbackEngine))

            /**
             * Sets [Builder.fallbackEngine] to an arbitrary JSON value.
             *
             * You should usually call [Builder.fallbackEngine] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun fallbackEngine(fallbackEngine: JsonField<String>) = apply {
                this.fallbackEngine = fallbackEngine
            }

            /**
             * Audio formats your engine accepts: any of `linear16`, `linear32`, `mulaw`, `alaw`,
             * `opus`, `amr_nb` and `speex`. It must include `linear32`, the format calls and AI
             * Assistants send. Declaring none (or an empty list) means your engine receives
             * `linear16`, `linear32`, `mulaw` or `alaw`; to receive `opus`, `amr_nb` or `speex`,
             * list them.
             */
            fun supportedEncodings(supportedEncodings: List<SupportedEncoding>) =
                supportedEncodings(JsonField.of(supportedEncodings))

            /**
             * Sets [Builder.supportedEncodings] to an arbitrary JSON value.
             *
             * You should usually call [Builder.supportedEncodings] with a well-typed
             * `List<SupportedEncoding>` value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun supportedEncodings(supportedEncodings: JsonField<List<SupportedEncoding>>) = apply {
                this.supportedEncodings = supportedEncodings.map { it.toMutableList() }
            }

            /**
             * Adds a single [SupportedEncoding] to [supportedEncodings].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addSupportedEncoding(supportedEncoding: SupportedEncoding) = apply {
                supportedEncodings =
                    (supportedEncodings ?: JsonField.of(mutableListOf())).also {
                        checkKnown("supportedEncodings", it).add(supportedEncoding)
                    }
            }

            /**
             * Audio sample rates (Hz) your engine accepts, from 1 to 48000. It must include
             * `16000`, the rate calls and AI Assistants send. Declaring none (or an empty list)
             * means your engine receives 8000 or 16000 Hz audio; to receive any other rate, list
             * it.
             */
            fun supportedSampleRates(supportedSampleRates: List<Long>) =
                supportedSampleRates(JsonField.of(supportedSampleRates))

            /**
             * Sets [Builder.supportedSampleRates] to an arbitrary JSON value.
             *
             * You should usually call [Builder.supportedSampleRates] with a well-typed `List<Long>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun supportedSampleRates(supportedSampleRates: JsonField<List<Long>>) = apply {
                this.supportedSampleRates = supportedSampleRates.map { it.toMutableList() }
            }

            /**
             * Adds a single [Long] to [supportedSampleRates].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addSupportedSampleRate(supportedSampleRate: Long) = apply {
                supportedSampleRates =
                    (supportedSampleRates ?: JsonField.of(mutableListOf())).also {
                        checkKnown("supportedSampleRates", it).add(supportedSampleRate)
                    }
            }

            /**
             * `private`: listed only for the owning organization, and usable only by it while
             * `status` is `draft` or `active`. `public`: once `status` is `active`, listed for
             * every organization via `GET /stt_integrations/discoverable` and usable by any
             * organization, by the engine's `name`. A public engine that is not `active` (`draft`,
             * `disabled` or `suspended`) is not usable by other organizations.
             */
            fun visibility(visibility: CommunitySttEngineVisibility) =
                visibility(JsonField.of(visibility))

            /**
             * Sets [Builder.visibility] to an arbitrary JSON value.
             *
             * You should usually call [Builder.visibility] with a well-typed
             * [CommunitySttEngineVisibility] value instead. This method is primarily for setting
             * the field to an undocumented or not yet supported value.
             */
            fun visibility(visibility: JsonField<CommunitySttEngineVisibility>) = apply {
                this.visibility = visibility
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .models()
             * .name()
             * .websocketUrl()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("models", models).map { it.toImmutable() },
                    checkRequired("name", name),
                    checkRequired("websocketUrl", websocketUrl),
                    connectTimeoutMs,
                    contactEmail,
                    dataRetentionPolicyUrl,
                    defaultModel,
                    documentationUrl,
                    fallbackEngine,
                    (supportedEncodings ?: JsonMissing.of()).map { it.toImmutable() },
                    (supportedSampleRates ?: JsonMissing.of()).map { it.toImmutable() },
                    visibility,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws TelnyxInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            models().forEach { it.validate() }
            name()
            websocketUrl()
            connectTimeoutMs()
            contactEmail()
            dataRetentionPolicyUrl()
            defaultModel()
            documentationUrl()
            fallbackEngine()
            supportedEncodings().ifPresent { it.forEach { it.validate() } }
            supportedSampleRates()
            visibility().ifPresent { it.validate() }
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: TelnyxInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (models.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (name.asKnown().isPresent) 1 else 0) +
                (if (websocketUrl.asKnown().isPresent) 1 else 0) +
                (if (connectTimeoutMs.asKnown().isPresent) 1 else 0) +
                (if (contactEmail.asKnown().isPresent) 1 else 0) +
                (if (dataRetentionPolicyUrl.asKnown().isPresent) 1 else 0) +
                (if (defaultModel.asKnown().isPresent) 1 else 0) +
                (if (documentationUrl.asKnown().isPresent) 1 else 0) +
                (if (fallbackEngine.asKnown().isPresent) 1 else 0) +
                (supportedEncodings.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (supportedSampleRates.asKnown().getOrNull()?.size ?: 0) +
                (visibility.asKnown().getOrNull()?.validity() ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                models == other.models &&
                name == other.name &&
                websocketUrl == other.websocketUrl &&
                connectTimeoutMs == other.connectTimeoutMs &&
                contactEmail == other.contactEmail &&
                dataRetentionPolicyUrl == other.dataRetentionPolicyUrl &&
                defaultModel == other.defaultModel &&
                documentationUrl == other.documentationUrl &&
                fallbackEngine == other.fallbackEngine &&
                supportedEncodings == other.supportedEncodings &&
                supportedSampleRates == other.supportedSampleRates &&
                visibility == other.visibility &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                models,
                name,
                websocketUrl,
                connectTimeoutMs,
                contactEmail,
                dataRetentionPolicyUrl,
                defaultModel,
                documentationUrl,
                fallbackEngine,
                supportedEncodings,
                supportedSampleRates,
                visibility,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{models=$models, name=$name, websocketUrl=$websocketUrl, connectTimeoutMs=$connectTimeoutMs, contactEmail=$contactEmail, dataRetentionPolicyUrl=$dataRetentionPolicyUrl, defaultModel=$defaultModel, documentationUrl=$documentationUrl, fallbackEngine=$fallbackEngine, supportedEncodings=$supportedEncodings, supportedSampleRates=$supportedSampleRates, visibility=$visibility, additionalProperties=$additionalProperties}"
    }

    class SupportedEncoding @JsonCreator private constructor(private val value: JsonField<String>) :
        Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val LINEAR16 = of("linear16")

            @JvmField val LINEAR32 = of("linear32")

            @JvmField val MULAW = of("mulaw")

            @JvmField val ALAW = of("alaw")

            @JvmField val OPUS = of("opus")

            @JvmField val AMR_NB = of("amr_nb")

            @JvmField val SPEEX = of("speex")

            @JvmStatic fun of(value: String) = SupportedEncoding(JsonField.of(value))
        }

        /** An enum containing [SupportedEncoding]'s known values. */
        enum class Known {
            LINEAR16,
            LINEAR32,
            MULAW,
            ALAW,
            OPUS,
            AMR_NB,
            SPEEX,
        }

        /**
         * An enum containing [SupportedEncoding]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [SupportedEncoding] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            LINEAR16,
            LINEAR32,
            MULAW,
            ALAW,
            OPUS,
            AMR_NB,
            SPEEX,
            /**
             * An enum member indicating that [SupportedEncoding] was instantiated with an unknown
             * value.
             */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                LINEAR16 -> Value.LINEAR16
                LINEAR32 -> Value.LINEAR32
                MULAW -> Value.MULAW
                ALAW -> Value.ALAW
                OPUS -> Value.OPUS
                AMR_NB -> Value.AMR_NB
                SPEEX -> Value.SPEEX
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws TelnyxInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                LINEAR16 -> Known.LINEAR16
                LINEAR32 -> Known.LINEAR32
                MULAW -> Known.MULAW
                ALAW -> Known.ALAW
                OPUS -> Known.OPUS
                AMR_NB -> Known.AMR_NB
                SPEEX -> Known.SPEEX
                else -> throw TelnyxInvalidDataException("Unknown SupportedEncoding: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws TelnyxInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow { TelnyxInvalidDataException("Value is not a String") }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws TelnyxInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): SupportedEncoding = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: TelnyxInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is SupportedEncoding && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SttIntegrationCreateParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "SttIntegrationCreateParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
