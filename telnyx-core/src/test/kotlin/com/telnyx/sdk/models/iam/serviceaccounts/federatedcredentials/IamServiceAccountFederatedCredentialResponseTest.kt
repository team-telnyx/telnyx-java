// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.serviceaccounts.federatedcredentials

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamServiceAccountFederatedCredentialResponseTest {

    @Test
    fun create() {
        val iamServiceAccountFederatedCredentialResponse =
            IamServiceAccountFederatedCredentialResponse.builder()
                .data(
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
                .build()

        assertThat(iamServiceAccountFederatedCredentialResponse.data())
            .isEqualTo(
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
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamServiceAccountFederatedCredentialResponse =
            IamServiceAccountFederatedCredentialResponse.builder()
                .data(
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
                .build()

        val roundtrippedIamServiceAccountFederatedCredentialResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamServiceAccountFederatedCredentialResponse),
                jacksonTypeRef<IamServiceAccountFederatedCredentialResponse>(),
            )

        assertThat(roundtrippedIamServiceAccountFederatedCredentialResponse)
            .isEqualTo(iamServiceAccountFederatedCredentialResponse)
    }
}
