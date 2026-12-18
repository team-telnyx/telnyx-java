// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.meetingbotlogingroups

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.meetingbotlogingroups.logins.LoginCreateParams
import com.telnyx.sdk.models.meetingbotlogingroups.logins.LoginCreateResponse
import com.telnyx.sdk.models.meetingbotlogingroups.logins.LoginDeleteParams
import java.util.function.Consumer

/** Manage the customer-owned Google Meet and Teams accounts that signed-in bots join as. */
interface LoginService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): LoginService

    /**
     * Add a bot account to a login group, or replace the secret of an address already in the group.
     * Teams logins take `email` and `password`; Google Meet logins take `email`, `certificate`, and
     * `private_key`. Secrets are stored encrypted and never returned. A group holds up to 100
     * logins.
     */
    fun create(id: String, params: LoginCreateParams): LoginCreateResponse =
        create(id, params, RequestOptions.none())

    /** @see create */
    fun create(
        id: String,
        params: LoginCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): LoginCreateResponse = create(params.toBuilder().id(id).build(), requestOptions)

    /** @see create */
    fun create(params: LoginCreateParams): LoginCreateResponse =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: LoginCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): LoginCreateResponse

    /** Remove one bot account from a login group. */
    fun delete(loginId: String, params: LoginDeleteParams) =
        delete(loginId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        loginId: String,
        params: LoginDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = delete(params.toBuilder().loginId(loginId).build(), requestOptions)

    /** @see delete */
    fun delete(params: LoginDeleteParams) = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(params: LoginDeleteParams, requestOptions: RequestOptions = RequestOptions.none())

    /** A view of [LoginService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): LoginService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /meeting_bot_login_groups/{id}/logins`, but is
         * otherwise the same as [LoginService.create].
         */
        @MustBeClosed
        fun create(id: String, params: LoginCreateParams): HttpResponseFor<LoginCreateResponse> =
            create(id, params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            id: String,
            params: LoginCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<LoginCreateResponse> =
            create(params.toBuilder().id(id).build(), requestOptions)

        /** @see create */
        @MustBeClosed
        fun create(params: LoginCreateParams): HttpResponseFor<LoginCreateResponse> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: LoginCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<LoginCreateResponse>

        /**
         * Returns a raw HTTP response for `delete
         * /meeting_bot_login_groups/{id}/logins/{login_id}`, but is otherwise the same as
         * [LoginService.delete].
         */
        @MustBeClosed
        fun delete(loginId: String, params: LoginDeleteParams): HttpResponse =
            delete(loginId, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            loginId: String,
            params: LoginDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = delete(params.toBuilder().loginId(loginId).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(params: LoginDeleteParams): HttpResponse = delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: LoginDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse
    }
}
