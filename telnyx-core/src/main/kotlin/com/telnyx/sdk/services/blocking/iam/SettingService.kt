// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.iam

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.iam.settings.IamSettingsResponse
import com.telnyx.sdk.models.iam.settings.SettingListParams
import com.telnyx.sdk.models.iam.settings.SettingPatchAllParams
import java.util.function.Consumer

/** Whether the organization has enabled IAM. */
interface SettingService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): SettingService

    /**
     * Returns whether the organization has enabled IAM. An organization starts with IAM disabled,
     * and `updated_at` is `null` until its settings are first changed.
     *
     * Only the organization owner can call this endpoint. Its action is `iam_settings.read`. Other
     * users and service account tokens get `403`.
     */
    fun list(): IamSettingsResponse = list(SettingListParams.none())

    /** @see list */
    fun list(
        params: SettingListParams = SettingListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamSettingsResponse

    /** @see list */
    fun list(params: SettingListParams = SettingListParams.none()): IamSettingsResponse =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): IamSettingsResponse =
        list(SettingListParams.none(), requestOptions)

    /**
     * Enables or disables IAM for the organization.
     *
     * Once IAM is enabled, the roles granted to each user and service account decide what it may
     * do, and a user or a service account without a grant is refused every action. A user signed in
     * with a session or an OAuth token always keeps seven actions that no role can remove:
     * `account_levels.read`, `in_app_notification.read`, `organization.read`, `self.read`,
     * `self.update`, `whoami.read`, and `workspace.read`. The organization owner holds no roles and
     * is never refused for a missing grant. Once IAM is on, a scope on one of the owner's own API
     * keys still narrows that key.
     *
     * While IAM is disabled, grants and API key scopes change nothing, and users and service
     * accounts keep their existing permissions. Roles, grants, and scopes stay as they are, so IAM
     * can be enabled again without rewriting them. A change applies to new requests within five
     * seconds.
     *
     * Only the organization owner can call this endpoint. Its action is `iam_settings.update`.
     * Other users and service account tokens get `403`.
     */
    fun patchAll(): IamSettingsResponse = patchAll(SettingPatchAllParams.none())

    /** @see patchAll */
    fun patchAll(
        params: SettingPatchAllParams = SettingPatchAllParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamSettingsResponse

    /** @see patchAll */
    fun patchAll(
        params: SettingPatchAllParams = SettingPatchAllParams.none()
    ): IamSettingsResponse = patchAll(params, RequestOptions.none())

    /** @see patchAll */
    fun patchAll(requestOptions: RequestOptions): IamSettingsResponse =
        patchAll(SettingPatchAllParams.none(), requestOptions)

    /** A view of [SettingService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): SettingService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /iam/settings`, but is otherwise the same as
         * [SettingService.list].
         */
        @MustBeClosed
        fun list(): HttpResponseFor<IamSettingsResponse> = list(SettingListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: SettingListParams = SettingListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamSettingsResponse>

        /** @see list */
        @MustBeClosed
        fun list(
            params: SettingListParams = SettingListParams.none()
        ): HttpResponseFor<IamSettingsResponse> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<IamSettingsResponse> =
            list(SettingListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /iam/settings`, but is otherwise the same as
         * [SettingService.patchAll].
         */
        @MustBeClosed
        fun patchAll(): HttpResponseFor<IamSettingsResponse> =
            patchAll(SettingPatchAllParams.none())

        /** @see patchAll */
        @MustBeClosed
        fun patchAll(
            params: SettingPatchAllParams = SettingPatchAllParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamSettingsResponse>

        /** @see patchAll */
        @MustBeClosed
        fun patchAll(
            params: SettingPatchAllParams = SettingPatchAllParams.none()
        ): HttpResponseFor<IamSettingsResponse> = patchAll(params, RequestOptions.none())

        /** @see patchAll */
        @MustBeClosed
        fun patchAll(requestOptions: RequestOptions): HttpResponseFor<IamSettingsResponse> =
            patchAll(SettingPatchAllParams.none(), requestOptions)
    }
}
