// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.meetingbotlogingroups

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
import com.telnyx.sdk.models.meetingbotlogingroups.logins.LoginCreateParams
import com.telnyx.sdk.models.meetingbotlogingroups.logins.LoginCreateResponse
import com.telnyx.sdk.models.meetingbotlogingroups.logins.LoginDeleteParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/** Manage the customer-owned Google Meet and Teams accounts that signed-in bots join as. */
class LoginServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    LoginService {

    private val withRawResponse: LoginService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): LoginService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): LoginService =
        LoginServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: LoginCreateParams,
        requestOptions: RequestOptions,
    ): LoginCreateResponse =
        // post /meeting_bot_login_groups/{id}/logins
        withRawResponse().create(params, requestOptions).parse()

    override fun delete(params: LoginDeleteParams, requestOptions: RequestOptions) {
        // delete /meeting_bot_login_groups/{id}/logins/{login_id}
        withRawResponse().delete(params, requestOptions)
    }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        LoginService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): LoginService.WithRawResponse =
            LoginServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<LoginCreateResponse> =
            jsonHandler<LoginCreateResponse>(clientOptions.jsonMapper)

        override fun create(
            params: LoginCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<LoginCreateResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("meeting_bot_login_groups", params._pathParam(0), "logins")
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

        private val deleteHandler: Handler<Void?> = emptyHandler()

        override fun delete(
            params: LoginDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponse {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("loginId", params.loginId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "meeting_bot_login_groups",
                        params._pathParam(0),
                        "logins",
                        params._pathParam(1),
                    )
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
