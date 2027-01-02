// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking

import com.google.errorprone.annotations.MustBeClosed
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
import com.telnyx.sdk.services.blocking.meetingbotlogingroups.LoginService
import java.util.function.Consumer

/** Manage the customer-owned Google Meet and Teams accounts that signed-in bots join as. */
interface MeetingBotLoginGroupService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): MeetingBotLoginGroupService

    /** Manage the customer-owned Google Meet and Teams accounts that signed-in bots join as. */
    fun logins(): LoginService

    /**
     * Create an empty group of bot accounts for one meeting platform. Add accounts with
     * [Add a login](/api-reference/meeting-bot-login-groups/add-a-login), then reference the group
     * in `sign_in.login_group_id` when creating a meeting session. An account can hold up to 50
     * login groups.
     */
    fun create(params: MeetingBotLoginGroupCreateParams): MeetingBotLoginGroupResponse =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: MeetingBotLoginGroupCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): MeetingBotLoginGroupResponse

    /**
     * Retrieve a login group with the sign-in status of each login. A group owned by another
     * account returns `404`.
     */
    fun retrieve(id: String): MeetingBotLoginGroupResponse =
        retrieve(id, MeetingBotLoginGroupRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: MeetingBotLoginGroupRetrieveParams = MeetingBotLoginGroupRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): MeetingBotLoginGroupResponse = retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: MeetingBotLoginGroupRetrieveParams = MeetingBotLoginGroupRetrieveParams.none(),
    ): MeetingBotLoginGroupResponse = retrieve(id, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: MeetingBotLoginGroupRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): MeetingBotLoginGroupResponse

    /** @see retrieve */
    fun retrieve(params: MeetingBotLoginGroupRetrieveParams): MeetingBotLoginGroupResponse =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(id: String, requestOptions: RequestOptions): MeetingBotLoginGroupResponse =
        retrieve(id, MeetingBotLoginGroupRetrieveParams.none(), requestOptions)

    /** List the authenticated account's login groups and their logins. */
    fun list(): MeetingBotLoginGroupListResponse = list(MeetingBotLoginGroupListParams.none())

    /** @see list */
    fun list(
        params: MeetingBotLoginGroupListParams = MeetingBotLoginGroupListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): MeetingBotLoginGroupListResponse

    /** @see list */
    fun list(
        params: MeetingBotLoginGroupListParams = MeetingBotLoginGroupListParams.none()
    ): MeetingBotLoginGroupListResponse = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): MeetingBotLoginGroupListResponse =
        list(MeetingBotLoginGroupListParams.none(), requestOptions)

    /**
     * Delete a login group and all of its logins. New sessions can no longer reference the group.
     */
    fun delete(id: String) = delete(id, MeetingBotLoginGroupDeleteParams.none())

    /** @see delete */
    fun delete(
        id: String,
        params: MeetingBotLoginGroupDeleteParams = MeetingBotLoginGroupDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = delete(params.toBuilder().id(id).build(), requestOptions)

    /** @see delete */
    fun delete(
        id: String,
        params: MeetingBotLoginGroupDeleteParams = MeetingBotLoginGroupDeleteParams.none(),
    ) = delete(id, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: MeetingBotLoginGroupDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    )

    /** @see delete */
    fun delete(params: MeetingBotLoginGroupDeleteParams) = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(id: String, requestOptions: RequestOptions) =
        delete(id, MeetingBotLoginGroupDeleteParams.none(), requestOptions)

    /**
     * A view of [MeetingBotLoginGroupService] that provides access to raw HTTP responses for each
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
        ): MeetingBotLoginGroupService.WithRawResponse

        /** Manage the customer-owned Google Meet and Teams accounts that signed-in bots join as. */
        fun logins(): LoginService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /meeting_bot_login_groups`, but is otherwise the
         * same as [MeetingBotLoginGroupService.create].
         */
        @MustBeClosed
        fun create(
            params: MeetingBotLoginGroupCreateParams
        ): HttpResponseFor<MeetingBotLoginGroupResponse> = create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: MeetingBotLoginGroupCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<MeetingBotLoginGroupResponse>

        /**
         * Returns a raw HTTP response for `get /meeting_bot_login_groups/{id}`, but is otherwise
         * the same as [MeetingBotLoginGroupService.retrieve].
         */
        @MustBeClosed
        fun retrieve(id: String): HttpResponseFor<MeetingBotLoginGroupResponse> =
            retrieve(id, MeetingBotLoginGroupRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            id: String,
            params: MeetingBotLoginGroupRetrieveParams = MeetingBotLoginGroupRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<MeetingBotLoginGroupResponse> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            id: String,
            params: MeetingBotLoginGroupRetrieveParams = MeetingBotLoginGroupRetrieveParams.none(),
        ): HttpResponseFor<MeetingBotLoginGroupResponse> =
            retrieve(id, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: MeetingBotLoginGroupRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<MeetingBotLoginGroupResponse>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: MeetingBotLoginGroupRetrieveParams
        ): HttpResponseFor<MeetingBotLoginGroupResponse> = retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<MeetingBotLoginGroupResponse> =
            retrieve(id, MeetingBotLoginGroupRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /meeting_bot_login_groups`, but is otherwise the
         * same as [MeetingBotLoginGroupService.list].
         */
        @MustBeClosed
        fun list(): HttpResponseFor<MeetingBotLoginGroupListResponse> =
            list(MeetingBotLoginGroupListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: MeetingBotLoginGroupListParams = MeetingBotLoginGroupListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<MeetingBotLoginGroupListResponse>

        /** @see list */
        @MustBeClosed
        fun list(
            params: MeetingBotLoginGroupListParams = MeetingBotLoginGroupListParams.none()
        ): HttpResponseFor<MeetingBotLoginGroupListResponse> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            requestOptions: RequestOptions
        ): HttpResponseFor<MeetingBotLoginGroupListResponse> =
            list(MeetingBotLoginGroupListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /meeting_bot_login_groups/{id}`, but is otherwise
         * the same as [MeetingBotLoginGroupService.delete].
         */
        @MustBeClosed
        fun delete(id: String): HttpResponse = delete(id, MeetingBotLoginGroupDeleteParams.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            id: String,
            params: MeetingBotLoginGroupDeleteParams = MeetingBotLoginGroupDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = delete(params.toBuilder().id(id).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(
            id: String,
            params: MeetingBotLoginGroupDeleteParams = MeetingBotLoginGroupDeleteParams.none(),
        ): HttpResponse = delete(id, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: MeetingBotLoginGroupDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see delete */
        @MustBeClosed
        fun delete(params: MeetingBotLoginGroupDeleteParams): HttpResponse =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(id: String, requestOptions: RequestOptions): HttpResponse =
            delete(id, MeetingBotLoginGroupDeleteParams.none(), requestOptions)
    }
}
