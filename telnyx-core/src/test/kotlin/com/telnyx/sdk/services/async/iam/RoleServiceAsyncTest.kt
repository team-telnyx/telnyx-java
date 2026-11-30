// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.iam.roles.RoleCreateParams
import com.telnyx.sdk.models.iam.roles.RoleUpdateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class RoleServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val roleServiceAsync = client.iam().roles()

        val iamRoleResponseFuture =
            roleServiceAsync.create(
                RoleCreateParams.builder()
                    .name("test-number-provisioner")
                    .description("Searches, orders and assigns test numbers")
                    .build()
            )

        val iamRoleResponse = iamRoleResponseFuture.get()
        iamRoleResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val roleServiceAsync = client.iam().roles()

        val iamRoleResponseFuture =
            roleServiceAsync.retrieve("8c4a9715-0246-4c6f-9eca-390e13bd8af0")

        val iamRoleResponse = iamRoleResponseFuture.get()
        iamRoleResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val roleServiceAsync = client.iam().roles()

        val iamRoleResponseFuture =
            roleServiceAsync.update(
                RoleUpdateParams.builder()
                    .id("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
                    .description("Searches, orders, updates and assigns test numbers")
                    .name("x")
                    .build()
            )

        val iamRoleResponse = iamRoleResponseFuture.get()
        iamRoleResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val roleServiceAsync = client.iam().roles()

        val pageFuture = roleServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val roleServiceAsync = client.iam().roles()

        val iamRoleResponseFuture = roleServiceAsync.delete("2f9c4e71-6a05-4d38-9b1e-c4a7f2d8e530")

        val iamRoleResponse = iamRoleResponseFuture.get()
        iamRoleResponse.validate()
    }
}
