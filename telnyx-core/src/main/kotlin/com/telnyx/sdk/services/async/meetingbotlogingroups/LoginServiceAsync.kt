// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.meetingbotlogingroups

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.meetingbotlogingroups.logins.LoginCreateParams
import com.telnyx.sdk.models.meetingbotlogingroups.logins.LoginCreateResponse
import com.telnyx.sdk.models.meetingbotlogingroups.logins.LoginDeleteParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Manage the customer-owned Google Meet and Teams accounts that signed-in bots join as. */
interface LoginServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): LoginServiceAsync

    /**
     * Add a bot account to a login group, or replace the secret of an address already in the group.
     * Teams logins take `email` and `password`; Google Meet logins take `email`, `certificate`, and
     * `private_key`. Secrets are stored encrypted and never returned. A group holds up to 100
     * logins.
     */
    fun create(id: String, params: LoginCreateParams): CompletableFuture<LoginCreateResponse> =
        create(id, params, RequestOptions.none())

    /** @see create */
    fun create(
        id: String,
        params: LoginCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<LoginCreateResponse> =
        create(params.toBuilder().id(id).build(), requestOptions)

    /** @see create */
    fun create(params: LoginCreateParams): CompletableFuture<LoginCreateResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: LoginCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<LoginCreateResponse>

    /** Remove one bot account from a login group. */
    fun delete(loginId: String, params: LoginDeleteParams): CompletableFuture<Void?> =
        delete(loginId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        loginId: String,
        params: LoginDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> =
        delete(params.toBuilder().loginId(loginId).build(), requestOptions)

    /** @see delete */
    fun delete(params: LoginDeleteParams): CompletableFuture<Void?> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: LoginDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /** A view of [LoginServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): LoginServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /meeting_bot_login_groups/{id}/logins`, but is
         * otherwise the same as [LoginServiceAsync.create].
         */
        fun create(
            id: String,
            params: LoginCreateParams,
        ): CompletableFuture<HttpResponseFor<LoginCreateResponse>> =
            create(id, params, RequestOptions.none())

        /** @see create */
        fun create(
            id: String,
            params: LoginCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<LoginCreateResponse>> =
            create(params.toBuilder().id(id).build(), requestOptions)

        /** @see create */
        fun create(
            params: LoginCreateParams
        ): CompletableFuture<HttpResponseFor<LoginCreateResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: LoginCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<LoginCreateResponse>>

        /**
         * Returns a raw HTTP response for `delete
         * /meeting_bot_login_groups/{id}/logins/{login_id}`, but is otherwise the same as
         * [LoginServiceAsync.delete].
         */
        fun delete(loginId: String, params: LoginDeleteParams): CompletableFuture<HttpResponse> =
            delete(loginId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            loginId: String,
            params: LoginDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            delete(params.toBuilder().loginId(loginId).build(), requestOptions)

        /** @see delete */
        fun delete(params: LoginDeleteParams): CompletableFuture<HttpResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: LoginDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>
    }
}
