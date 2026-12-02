// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.roles.statements

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.iam.actions.IamPaginationMeta
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class StatementListPageResponseTest {

    @Test
    fun create() {
        val statementListPageResponse =
            StatementListPageResponse.builder()
                .addData(
                    IamRoleStatement.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .addAction("string")
                        .conditions(IamRoleStatementConditions.builder().addIp("string").build())
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .effect(IamRoleStatement.Effect.ALLOW)
                        .recordType(IamRoleStatement.RecordType.IAM_ROLE_STATEMENT)
                        .roleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .meta(
                    IamPaginationMeta.builder()
                        .pageNumber(0L)
                        .pageSize(0L)
                        .totalPages(0L)
                        .totalResults(0L)
                        .build()
                )
                .build()

        assertThat(statementListPageResponse.data())
            .containsExactly(
                IamRoleStatement.builder()
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .addAction("string")
                    .conditions(IamRoleStatementConditions.builder().addIp("string").build())
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .effect(IamRoleStatement.Effect.ALLOW)
                    .recordType(IamRoleStatement.RecordType.IAM_ROLE_STATEMENT)
                    .roleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )
        assertThat(statementListPageResponse.meta())
            .isEqualTo(
                IamPaginationMeta.builder()
                    .pageNumber(0L)
                    .pageSize(0L)
                    .totalPages(0L)
                    .totalResults(0L)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val statementListPageResponse =
            StatementListPageResponse.builder()
                .addData(
                    IamRoleStatement.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .addAction("string")
                        .conditions(IamRoleStatementConditions.builder().addIp("string").build())
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .effect(IamRoleStatement.Effect.ALLOW)
                        .recordType(IamRoleStatement.RecordType.IAM_ROLE_STATEMENT)
                        .roleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .meta(
                    IamPaginationMeta.builder()
                        .pageNumber(0L)
                        .pageSize(0L)
                        .totalPages(0L)
                        .totalResults(0L)
                        .build()
                )
                .build()

        val roundtrippedStatementListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(statementListPageResponse),
                jacksonTypeRef<StatementListPageResponse>(),
            )

        assertThat(roundtrippedStatementListPageResponse).isEqualTo(statementListPageResponse)
    }
}
