// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import com.telnyx.sdk.models.iam.IamExplainParams
import com.telnyx.sdk.models.iam.IamRetrieveAccessLogsParams
import com.telnyx.sdk.models.iam.IamSimulateParams
import java.time.OffsetDateTime
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class IamServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun explain() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val iamService = client.iam()

        val response =
            iamService.explain(
                IamExplainParams.builder()
                    .action("number_order.create")
                    .authMethod(IamExplainParams.AuthMethod.OAUTH2)
                    .principalId("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                    .principalType(IamExplainParams.PrincipalType.SERVICE_ACCOUNT)
                    .ip("ip")
                    .build()
            )

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveAccessLogs() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val iamService = client.iam()

        val response =
            iamService.retrieveAccessLogs(
                IamRetrieveAccessLogsParams.builder()
                    .endTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .addFilterAction("string")
                    .addFilterCredId("string")
                    .addFilterDecisionReason("string")
                    .filterDecision(IamRetrieveAccessLogsParams.FilterDecision.ALLOW)
                    .addFilterRequestId("string")
                    .addFilterRoleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .addFilterServiceAccountId("string")
                    .addFilterUserId("string")
                    .pageAfter("page[after]")
                    .pageSize(1L)
                    .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun simulate() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val iamService = client.iam()

        val response =
            iamService.simulate(
                IamSimulateParams.builder()
                    .principalId("b1d7e2c4-9a3f-4e58-8c61-0f2a7d5e9b13")
                    .principalType(IamSimulateParams.PrincipalType.USER)
                    .addRequest(
                        IamSimulateParams.Request.builder()
                            .action("number_order.create")
                            .authMethod(IamSimulateParams.Request.AuthMethod.OAUTH2)
                            .ip("ip")
                            .build()
                    )
                    .addRequest(
                        IamSimulateParams.Request.builder()
                            .action("number.delete")
                            .authMethod(IamSimulateParams.Request.AuthMethod.OAUTH2)
                            .ip("ip")
                            .build()
                    )
                    .addWithRoleId("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
                    .build()
            )

        response.validate()
    }
}
