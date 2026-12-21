// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.composeCancellableAsync
import com.telnyx.sdk.core.handlers.emptyHandler
import com.telnyx.sdk.core.handlers.errorBodyHandler
import com.telnyx.sdk.core.handlers.errorHandler
import com.telnyx.sdk.core.handlers.jsonHandler
import com.telnyx.sdk.core.http.HttpMethod
import com.telnyx.sdk.core.http.HttpRequest
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.core.http.HttpResponse.Handler
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.core.http.json
import com.telnyx.sdk.core.http.parseable
import com.telnyx.sdk.core.mapCancellable
import com.telnyx.sdk.core.ownResponse
import com.telnyx.sdk.core.prepareAsync
import com.telnyx.sdk.models.meetingbotlogingroups.MeetingBotLoginGroupCreateParams
import com.telnyx.sdk.models.meetingbotlogingroups.MeetingBotLoginGroupDeleteParams
import com.telnyx.sdk.models.meetingbotlogingroups.MeetingBotLoginGroupListParams
import com.telnyx.sdk.models.meetingbotlogingroups.MeetingBotLoginGroupListResponse
import com.telnyx.sdk.models.meetingbotlogingroups.MeetingBotLoginGroupResponse
import com.telnyx.sdk.models.meetingbotlogingroups.MeetingBotLoginGroupRetrieveParams
import com.telnyx.sdk.services.async.meetingbotlogingroups.LoginServiceAsync
import com.telnyx.sdk.services.async.meetingbotlogingroups.LoginServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/** Manage the customer-owned Google Meet and Teams accounts that signed-in bots join as. */
class MeetingBotLoginGroupServiceAsyncImpl
internal constructor(private val clientOptions: ClientOptions) : MeetingBotLoginGroupServiceAsync {

    private val withRawResponse: MeetingBotLoginGroupServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val logins: LoginServiceAsync by lazy { LoginServiceAsyncImpl(clientOptions) }

    override fun withRawResponse(): MeetingBotLoginGroupServiceAsync.WithRawResponse =
        withRawResponse

    override fun withOptions(
        modifier: Consumer<ClientOptions.Builder>
    ): MeetingBotLoginGroupServiceAsync =
        MeetingBotLoginGroupServiceAsyncImpl(
            clientOptions.toBuilder().apply(modifier::accept).build()
        )

    /** Manage the customer-owned Google Meet and Teams accounts that signed-in bots join as. */
    override fun logins(): LoginServiceAsync = logins

    override fun create(
        params: MeetingBotLoginGroupCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<MeetingBotLoginGroupResponse> =
        // post /meeting_bot_login_groups
        withRawResponse().create(params, requestOptions).mapCancellable { it.parse() }

    override fun retrieve(
        params: MeetingBotLoginGroupRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<MeetingBotLoginGroupResponse> =
        // get /meeting_bot_login_groups/{id}
        withRawResponse().retrieve(params, requestOptions).mapCancellable { it.parse() }

    override fun list(
        params: MeetingBotLoginGroupListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<MeetingBotLoginGroupListResponse> =
        // get /meeting_bot_login_groups
        withRawResponse().list(params, requestOptions).mapCancellable { it.parse() }

    override fun delete(
        params: MeetingBotLoginGroupDeleteParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<Void?> =
        // delete /meeting_bot_login_groups/{id}
        withRawResponse().delete(params, requestOptions).mapCancellable { null }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        MeetingBotLoginGroupServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val logins: LoginServiceAsync.WithRawResponse by lazy {
            LoginServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): MeetingBotLoginGroupServiceAsync.WithRawResponse =
            MeetingBotLoginGroupServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /** Manage the customer-owned Google Meet and Teams accounts that signed-in bots join as. */
        override fun logins(): LoginServiceAsync.WithRawResponse = logins

        private val createHandler: Handler<MeetingBotLoginGroupResponse> =
            jsonHandler<MeetingBotLoginGroupResponse>(clientOptions.jsonMapper)

        override fun create(
            params: MeetingBotLoginGroupCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<MeetingBotLoginGroupResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("meeting_bot_login_groups")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .composeCancellableAsync {
                    clientOptions.httpClient.executeAsync(it, requestOptions).ownResponse()
                }
                .mapCancellable { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { createHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val retrieveHandler: Handler<MeetingBotLoginGroupResponse> =
            jsonHandler<MeetingBotLoginGroupResponse>(clientOptions.jsonMapper)

        override fun retrieve(
            params: MeetingBotLoginGroupRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<MeetingBotLoginGroupResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("meeting_bot_login_groups", params._pathParam(0))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .composeCancellableAsync {
                    clientOptions.httpClient.executeAsync(it, requestOptions).ownResponse()
                }
                .mapCancellable { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { retrieveHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val listHandler: Handler<MeetingBotLoginGroupListResponse> =
            jsonHandler<MeetingBotLoginGroupListResponse>(clientOptions.jsonMapper)

        override fun list(
            params: MeetingBotLoginGroupListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<MeetingBotLoginGroupListResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("meeting_bot_login_groups")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .composeCancellableAsync {
                    clientOptions.httpClient.executeAsync(it, requestOptions).ownResponse()
                }
                .mapCancellable { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { listHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val deleteHandler: Handler<Void?> = emptyHandler()

        override fun delete(
            params: MeetingBotLoginGroupDeleteParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("meeting_bot_login_groups", params._pathParam(0))
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .composeCancellableAsync {
                    clientOptions.httpClient.executeAsync(it, requestOptions).ownResponse()
                }
                .mapCancellable { response ->
                    errorHandler.handle(response).parseable {
                        response.use { deleteHandler.handle(it) }
                    }
                }
        }
    }
}
