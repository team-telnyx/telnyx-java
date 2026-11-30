// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam

import com.telnyx.sdk.core.http.QueryParams
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamRetrieveAccessLogsParamsTest {

    @Test
    fun create() {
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
    }

    @Test
    fun queryParams() {
        val params =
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

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put(
                        "end_time",
                        DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(
                            OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                        ),
                    )
                    .put("filter[action]", listOf("string").joinToString(","))
                    .put("filter[cred_id]", listOf("string").joinToString(","))
                    .put("filter[decision_reason]", listOf("string").joinToString(","))
                    .put("filter[decision]", "allow")
                    .put("filter[request_id]", listOf("string").joinToString(","))
                    .put(
                        "filter[role_id]",
                        listOf("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e").joinToString(","),
                    )
                    .put("filter[service_account_id]", listOf("string").joinToString(","))
                    .put("filter[user_id]", listOf("string").joinToString(","))
                    .put("page[after]", "page[after]")
                    .put("page[size]", "1")
                    .put(
                        "start_time",
                        DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(
                            OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                        ),
                    )
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = IamRetrieveAccessLogsParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
