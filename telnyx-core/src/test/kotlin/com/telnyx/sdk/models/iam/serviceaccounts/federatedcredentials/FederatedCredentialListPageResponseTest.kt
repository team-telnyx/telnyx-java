// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.serviceaccounts.federatedcredentials

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.iam.actions.IamPaginationMeta
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class FederatedCredentialListPageResponseTest {

    @Test
    fun create() {
        val federatedCredentialListPageResponse =
            FederatedCredentialListPageResponse.builder()
                .addData(
                    IamServiceAccountFederatedCredential.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .params(
                            IamServiceAccountFederatedCredentialGitHubParams.builder()
                                .owner("owner")
                                .repository("repository")
                                .ref("ref")
                                .build()
                        )
                        .recordType(
                            IamServiceAccountFederatedCredential.RecordType
                                .SERVICE_ACCOUNT_FEDERATED_CREDENTIAL
                        )
                        .serviceAccountId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .type(IamServiceAccountFederatedCredential.Type.GITHUB)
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

        assertThat(federatedCredentialListPageResponse.data())
            .containsExactly(
                IamServiceAccountFederatedCredential.builder()
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .params(
                        IamServiceAccountFederatedCredentialGitHubParams.builder()
                            .owner("owner")
                            .repository("repository")
                            .ref("ref")
                            .build()
                    )
                    .recordType(
                        IamServiceAccountFederatedCredential.RecordType
                            .SERVICE_ACCOUNT_FEDERATED_CREDENTIAL
                    )
                    .serviceAccountId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .type(IamServiceAccountFederatedCredential.Type.GITHUB)
                    .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )
        assertThat(federatedCredentialListPageResponse.meta())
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
        val federatedCredentialListPageResponse =
            FederatedCredentialListPageResponse.builder()
                .addData(
                    IamServiceAccountFederatedCredential.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .params(
                            IamServiceAccountFederatedCredentialGitHubParams.builder()
                                .owner("owner")
                                .repository("repository")
                                .ref("ref")
                                .build()
                        )
                        .recordType(
                            IamServiceAccountFederatedCredential.RecordType
                                .SERVICE_ACCOUNT_FEDERATED_CREDENTIAL
                        )
                        .serviceAccountId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .type(IamServiceAccountFederatedCredential.Type.GITHUB)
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

        val roundtrippedFederatedCredentialListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(federatedCredentialListPageResponse),
                jacksonTypeRef<FederatedCredentialListPageResponse>(),
            )

        assertThat(roundtrippedFederatedCredentialListPageResponse)
            .isEqualTo(federatedCredentialListPageResponse)
    }
}
