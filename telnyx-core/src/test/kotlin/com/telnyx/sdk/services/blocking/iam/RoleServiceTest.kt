// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.iam

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import com.telnyx.sdk.models.iam.roles.RoleCreateParams
import com.telnyx.sdk.models.iam.roles.RoleUpdateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class RoleServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val roleService = client.iam().roles()

        val iamRoleResponse =
            roleService.create(
                RoleCreateParams.builder()
                    .name("test-number-provisioner")
                    .description("Searches, orders and assigns test numbers")
                    .build()
            )

        iamRoleResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val roleService = client.iam().roles()

        val iamRoleResponse = roleService.retrieve("8c4a9715-0246-4c6f-9eca-390e13bd8af0")

        iamRoleResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val roleService = client.iam().roles()

        val iamRoleResponse =
            roleService.update(
                RoleUpdateParams.builder()
                    .id("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
                    .description("Searches, orders, updates and assigns test numbers")
                    .name("x")
                    .build()
            )

        iamRoleResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val roleService = client.iam().roles()

        val page = roleService.list()

        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val roleService = client.iam().roles()

        val iamRoleResponse = roleService.delete("2f9c4e71-6a05-4d38-9b1e-c4a7f2d8e530")

        iamRoleResponse.validate()
    }
}
