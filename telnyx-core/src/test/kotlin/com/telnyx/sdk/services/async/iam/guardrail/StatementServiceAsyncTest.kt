// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam.guardrail

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.iam.guardrail.statements.IamGuardrailStatementConditions
import com.telnyx.sdk.models.iam.guardrail.statements.StatementCreateParams
import com.telnyx.sdk.models.iam.guardrail.statements.StatementUpdateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class StatementServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val statementServiceAsync = client.iam().guardrail().statements()

        val iamGuardrailStatementResponseFuture =
            statementServiceAsync.create(
                StatementCreateParams.builder()
                    .addAction("*")
                    .conditions(
                        IamGuardrailStatementConditions.builder()
                            .addAuthMethod(IamGuardrailStatementConditions.AuthMethod.V2_API_KEY)
                            .build()
                    )
                    .effect(StatementCreateParams.Effect.ALLOW)
                    .build()
            )

        val iamGuardrailStatementResponse = iamGuardrailStatementResponseFuture.get()
        iamGuardrailStatementResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val statementServiceAsync = client.iam().guardrail().statements()

        val iamGuardrailStatementResponseFuture =
            statementServiceAsync.update(
                StatementUpdateParams.builder()
                    .statementId("b7e2d9f4-1a3c-4f6e-8d20-5c9a0e3f7b61")
                    .addAction("number.delete")
                    .effect(StatementUpdateParams.Effect.DENY)
                    .conditions(
                        IamGuardrailStatementConditions.builder()
                            .addAuthMethod(IamGuardrailStatementConditions.AuthMethod.V2_API_KEY)
                            .build()
                    )
                    .build()
            )

        val iamGuardrailStatementResponse = iamGuardrailStatementResponseFuture.get()
        iamGuardrailStatementResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val statementServiceAsync = client.iam().guardrail().statements()

        val pageFuture = statementServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val statementServiceAsync = client.iam().guardrail().statements()

        val iamGuardrailStatementResponseFuture =
            statementServiceAsync.delete("b7e2d9f4-1a3c-4f6e-8d20-5c9a0e3f7b61")

        val iamGuardrailStatementResponse = iamGuardrailStatementResponseFuture.get()
        iamGuardrailStatementResponse.validate()
    }
}
