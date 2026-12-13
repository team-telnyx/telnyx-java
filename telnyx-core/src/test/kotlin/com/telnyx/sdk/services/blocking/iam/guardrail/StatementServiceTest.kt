// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.iam.guardrail

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import com.telnyx.sdk.models.iam.guardrail.statements.IamGuardrailStatementConditions
import com.telnyx.sdk.models.iam.guardrail.statements.StatementCreateParams
import com.telnyx.sdk.models.iam.guardrail.statements.StatementUpdateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class StatementServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val statementService = client.iam().guardrail().statements()

        val iamGuardrailStatementResponse =
            statementService.create(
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

        iamGuardrailStatementResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val statementService = client.iam().guardrail().statements()

        val iamGuardrailStatementResponse =
            statementService.update(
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

        iamGuardrailStatementResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val statementService = client.iam().guardrail().statements()

        val page = statementService.list()

        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val statementService = client.iam().guardrail().statements()

        val iamGuardrailStatementResponse =
            statementService.delete("b7e2d9f4-1a3c-4f6e-8d20-5c9a0e3f7b61")

        iamGuardrailStatementResponse.validate()
    }
}
