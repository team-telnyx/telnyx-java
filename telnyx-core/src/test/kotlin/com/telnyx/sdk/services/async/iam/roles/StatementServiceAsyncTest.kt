// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam.roles

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.iam.roles.statements.IamRoleStatementConditions
import com.telnyx.sdk.models.iam.roles.statements.StatementCreateParams
import com.telnyx.sdk.models.iam.roles.statements.StatementDeleteParams
import com.telnyx.sdk.models.iam.roles.statements.StatementUpdateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class StatementServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val statementServiceAsync = client.iam().roles().statements()

        val iamRoleStatementResponseFuture =
            statementServiceAsync.create(
                StatementCreateParams.builder()
                    .roleId("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
                    .actions(listOf("phone_numbers.list", "number_order.create", "number.update"))
                    .conditions(IamRoleStatementConditions.builder().addIp("string").build())
                    .effect(StatementCreateParams.Effect.ALLOW)
                    .build()
            )

        val iamRoleStatementResponse = iamRoleStatementResponseFuture.get()
        iamRoleStatementResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val statementServiceAsync = client.iam().roles().statements()

        val iamRoleStatementResponseFuture =
            statementServiceAsync.update(
                StatementUpdateParams.builder()
                    .roleId("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
                    .statementId("f319340f-b0f0-4c3e-a0e5-d5f65bc1bc4a")
                    .actions(listOf("number.*", "number_order.*", "phone_numbers.list"))
                    .effect(StatementUpdateParams.Effect.ALLOW)
                    .conditions(IamRoleStatementConditions.builder().addIp("string").build())
                    .build()
            )

        val iamRoleStatementResponse = iamRoleStatementResponseFuture.get()
        iamRoleStatementResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val statementServiceAsync = client.iam().roles().statements()

        val pageFuture = statementServiceAsync.list("8c4a9715-0246-4c6f-9eca-390e13bd8af0")

        val page = pageFuture.get()
        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val statementServiceAsync = client.iam().roles().statements()

        val iamRoleStatementResponseFuture =
            statementServiceAsync.delete(
                StatementDeleteParams.builder()
                    .roleId("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
                    .statementId("a52c8e71-3d94-4f0b-b6e2-9c17d4f8a023")
                    .build()
            )

        val iamRoleStatementResponse = iamRoleStatementResponseFuture.get()
        iamRoleStatementResponse.validate()
    }
}
