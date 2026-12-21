// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.meetingbotlogingroups.MeetingBotLoginGroupCreateParams
import com.telnyx.sdk.models.meetingbotlogingroups.MeetingBotLoginGroupDeleteParams
import com.telnyx.sdk.models.meetingbotlogingroups.MeetingBotLoginGroupListParams
import com.telnyx.sdk.models.meetingbotlogingroups.MeetingBotLoginGroupListResponse
import com.telnyx.sdk.models.meetingbotlogingroups.MeetingBotLoginGroupResponse
import com.telnyx.sdk.models.meetingbotlogingroups.MeetingBotLoginGroupRetrieveParams
import com.telnyx.sdk.services.async.meetingbotlogingroups.LoginServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Manage the customer-owned Google Meet and Teams accounts that signed-in bots join as. */
interface MeetingBotLoginGroupServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): MeetingBotLoginGroupServiceAsync

    /** Manage the customer-owned Google Meet and Teams accounts that signed-in bots join as. */
    fun logins(): LoginServiceAsync

    /**
     * Create an empty group of bot accounts for one meeting platform. Add accounts with
     * [Add a login](/api-reference/meeting-bot-login-groups/add-a-login), then reference the group
     * in `sign_in.login_group_id` when creating a meeting session. An account can hold up to 50
     * login groups.
     */
    fun create(
        params: MeetingBotLoginGroupCreateParams
    ): CompletableFuture<MeetingBotLoginGroupResponse> = create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: MeetingBotLoginGroupCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MeetingBotLoginGroupResponse>

    /**
     * Retrieve a login group with the sign-in status of each login. A group owned by another
     * account returns `404`.
     */
    fun retrieve(id: String): CompletableFuture<MeetingBotLoginGroupResponse> =
        retrieve(id, MeetingBotLoginGroupRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: MeetingBotLoginGroupRetrieveParams = MeetingBotLoginGroupRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MeetingBotLoginGroupResponse> =
        retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: MeetingBotLoginGroupRetrieveParams = MeetingBotLoginGroupRetrieveParams.none(),
    ): CompletableFuture<MeetingBotLoginGroupResponse> = retrieve(id, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: MeetingBotLoginGroupRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MeetingBotLoginGroupResponse>

    /** @see retrieve */
    fun retrieve(
        params: MeetingBotLoginGroupRetrieveParams
    ): CompletableFuture<MeetingBotLoginGroupResponse> = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<MeetingBotLoginGroupResponse> =
        retrieve(id, MeetingBotLoginGroupRetrieveParams.none(), requestOptions)

    /** List the authenticated account's login groups and their logins. */
    fun list(): CompletableFuture<MeetingBotLoginGroupListResponse> =
        list(MeetingBotLoginGroupListParams.none())

    /** @see list */
    fun list(
        params: MeetingBotLoginGroupListParams = MeetingBotLoginGroupListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MeetingBotLoginGroupListResponse>

    /** @see list */
    fun list(
        params: MeetingBotLoginGroupListParams = MeetingBotLoginGroupListParams.none()
    ): CompletableFuture<MeetingBotLoginGroupListResponse> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<MeetingBotLoginGroupListResponse> =
        list(MeetingBotLoginGroupListParams.none(), requestOptions)

    /**
     * Delete a login group and all of its logins. New sessions can no longer reference the group.
     */
    fun delete(id: String): CompletableFuture<Void?> =
        delete(id, MeetingBotLoginGroupDeleteParams.none())

    /** @see delete */
    fun delete(
        id: String,
        params: MeetingBotLoginGroupDeleteParams = MeetingBotLoginGroupDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> = delete(params.toBuilder().id(id).build(), requestOptions)

    /** @see delete */
    fun delete(
        id: String,
        params: MeetingBotLoginGroupDeleteParams = MeetingBotLoginGroupDeleteParams.none(),
    ): CompletableFuture<Void?> = delete(id, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: MeetingBotLoginGroupDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /** @see delete */
    fun delete(params: MeetingBotLoginGroupDeleteParams): CompletableFuture<Void?> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(id: String, requestOptions: RequestOptions): CompletableFuture<Void?> =
        delete(id, MeetingBotLoginGroupDeleteParams.none(), requestOptions)

    /**
     * A view of [MeetingBotLoginGroupServiceAsync] that provides access to raw HTTP responses for
     * each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): MeetingBotLoginGroupServiceAsync.WithRawResponse

        /** Manage the customer-owned Google Meet and Teams accounts that signed-in bots join as. */
        fun logins(): LoginServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /meeting_bot_login_groups`, but is otherwise the
         * same as [MeetingBotLoginGroupServiceAsync.create].
         */
        fun create(
            params: MeetingBotLoginGroupCreateParams
        ): CompletableFuture<HttpResponseFor<MeetingBotLoginGroupResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: MeetingBotLoginGroupCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MeetingBotLoginGroupResponse>>

        /**
         * Returns a raw HTTP response for `get /meeting_bot_login_groups/{id}`, but is otherwise
         * the same as [MeetingBotLoginGroupServiceAsync.retrieve].
         */
        fun retrieve(id: String): CompletableFuture<HttpResponseFor<MeetingBotLoginGroupResponse>> =
            retrieve(id, MeetingBotLoginGroupRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: MeetingBotLoginGroupRetrieveParams = MeetingBotLoginGroupRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MeetingBotLoginGroupResponse>> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: MeetingBotLoginGroupRetrieveParams = MeetingBotLoginGroupRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<MeetingBotLoginGroupResponse>> =
            retrieve(id, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: MeetingBotLoginGroupRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MeetingBotLoginGroupResponse>>

        /** @see retrieve */
        fun retrieve(
            params: MeetingBotLoginGroupRetrieveParams
        ): CompletableFuture<HttpResponseFor<MeetingBotLoginGroupResponse>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<MeetingBotLoginGroupResponse>> =
            retrieve(id, MeetingBotLoginGroupRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /meeting_bot_login_groups`, but is otherwise the
         * same as [MeetingBotLoginGroupServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<MeetingBotLoginGroupListResponse>> =
            list(MeetingBotLoginGroupListParams.none())

        /** @see list */
        fun list(
            params: MeetingBotLoginGroupListParams = MeetingBotLoginGroupListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MeetingBotLoginGroupListResponse>>

        /** @see list */
        fun list(
            params: MeetingBotLoginGroupListParams = MeetingBotLoginGroupListParams.none()
        ): CompletableFuture<HttpResponseFor<MeetingBotLoginGroupListResponse>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<MeetingBotLoginGroupListResponse>> =
            list(MeetingBotLoginGroupListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /meeting_bot_login_groups/{id}`, but is otherwise
         * the same as [MeetingBotLoginGroupServiceAsync.delete].
         */
        fun delete(id: String): CompletableFuture<HttpResponse> =
            delete(id, MeetingBotLoginGroupDeleteParams.none())

        /** @see delete */
        fun delete(
            id: String,
            params: MeetingBotLoginGroupDeleteParams = MeetingBotLoginGroupDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            delete(params.toBuilder().id(id).build(), requestOptions)

        /** @see delete */
        fun delete(
            id: String,
            params: MeetingBotLoginGroupDeleteParams = MeetingBotLoginGroupDeleteParams.none(),
        ): CompletableFuture<HttpResponse> = delete(id, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: MeetingBotLoginGroupDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /** @see delete */
        fun delete(params: MeetingBotLoginGroupDeleteParams): CompletableFuture<HttpResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(id: String, requestOptions: RequestOptions): CompletableFuture<HttpResponse> =
            delete(id, MeetingBotLoginGroupDeleteParams.none(), requestOptions)
    }
}
