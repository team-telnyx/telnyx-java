// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.checkRequired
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
import com.telnyx.sdk.core.prepare
import com.telnyx.sdk.models.meetingbotlogingroups.MeetingBotLoginGroupCreateParams
import com.telnyx.sdk.models.meetingbotlogingroups.MeetingBotLoginGroupDeleteParams
import com.telnyx.sdk.models.meetingbotlogingroups.MeetingBotLoginGroupListParams
import com.telnyx.sdk.models.meetingbotlogingroups.MeetingBotLoginGroupListResponse
import com.telnyx.sdk.models.meetingbotlogingroups.MeetingBotLoginGroupResponse
import com.telnyx.sdk.models.meetingbotlogingroups.MeetingBotLoginGroupRetrieveParams
import com.telnyx.sdk.services.blocking.meetingbotlogingroups.LoginService
import com.telnyx.sdk.services.blocking.meetingbotlogingroups.LoginServiceImpl
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/** Manage the customer-owned Google Meet and Teams accounts that signed-in bots join as. */
class MeetingBotLoginGroupServiceImpl
internal constructor(private val clientOptions: ClientOptions) : MeetingBotLoginGroupService {

    private val withRawResponse: MeetingBotLoginGroupService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val logins: LoginService by lazy { LoginServiceImpl(clientOptions) }

    override fun withRawResponse(): MeetingBotLoginGroupService.WithRawResponse = withRawResponse

    override fun withOptions(
        modifier: Consumer<ClientOptions.Builder>
    ): MeetingBotLoginGroupService =
        MeetingBotLoginGroupServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** Manage the customer-owned Google Meet and Teams accounts that signed-in bots join as. */
    override fun logins(): LoginService = logins

    override fun create(
        params: MeetingBotLoginGroupCreateParams,
        requestOptions: RequestOptions,
    ): MeetingBotLoginGroupResponse =
        // post /meeting_bot_login_groups
        withRawResponse().create(params, requestOptions).parse()

    override fun retrieve(
        params: MeetingBotLoginGroupRetrieveParams,
        requestOptions: RequestOptions,
    ): MeetingBotLoginGroupResponse =
        // get /meeting_bot_login_groups/{id}
        withRawResponse().retrieve(params, requestOptions).parse()

    override fun list(
        params: MeetingBotLoginGroupListParams,
        requestOptions: RequestOptions,
    ): MeetingBotLoginGroupListResponse =
        // get /meeting_bot_login_groups
        withRawResponse().list(params, requestOptions).parse()

    override fun delete(params: MeetingBotLoginGroupDeleteParams, requestOptions: RequestOptions) {
        // delete /meeting_bot_login_groups/{id}
        withRawResponse().delete(params, requestOptions)
    }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        MeetingBotLoginGroupService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val logins: LoginService.WithRawResponse by lazy {
            LoginServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): MeetingBotLoginGroupService.WithRawResponse =
            MeetingBotLoginGroupServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /** Manage the customer-owned Google Meet and Teams accounts that signed-in bots join as. */
        override fun logins(): LoginService.WithRawResponse = logins

        private val createHandler: Handler<MeetingBotLoginGroupResponse> =
            jsonHandler<MeetingBotLoginGroupResponse>(clientOptions.jsonMapper)

        override fun create(
            params: MeetingBotLoginGroupCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<MeetingBotLoginGroupResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("meeting_bot_login_groups")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { createHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val retrieveHandler: Handler<MeetingBotLoginGroupResponse> =
            jsonHandler<MeetingBotLoginGroupResponse>(clientOptions.jsonMapper)

        override fun retrieve(
            params: MeetingBotLoginGroupRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<MeetingBotLoginGroupResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("meeting_bot_login_groups", params._pathParam(0))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val listHandler: Handler<MeetingBotLoginGroupListResponse> =
            jsonHandler<MeetingBotLoginGroupListResponse>(clientOptions.jsonMapper)

        override fun list(
            params: MeetingBotLoginGroupListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<MeetingBotLoginGroupListResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("meeting_bot_login_groups")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { listHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val deleteHandler: Handler<Void?> = emptyHandler()

        override fun delete(
            params: MeetingBotLoginGroupDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponse {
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
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response.use { deleteHandler.handle(it) }
            }
        }
    }
}
