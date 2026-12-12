// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.serviceaccounts.federatedcredentials

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamServiceAccountFederatedCredentialTest {

    @Test
    fun create() {
        val iamServiceAccountFederatedCredential =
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

        assertThat(iamServiceAccountFederatedCredential.id())
            .isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(iamServiceAccountFederatedCredential.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(iamServiceAccountFederatedCredential.params())
            .isEqualTo(
                IamServiceAccountFederatedCredentialGitHubParams.builder()
                    .owner("owner")
                    .repository("repository")
                    .ref("ref")
                    .build()
            )
        assertThat(iamServiceAccountFederatedCredential.recordType())
            .isEqualTo(
                IamServiceAccountFederatedCredential.RecordType.SERVICE_ACCOUNT_FEDERATED_CREDENTIAL
            )
        assertThat(iamServiceAccountFederatedCredential.serviceAccountId())
            .isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(iamServiceAccountFederatedCredential.type())
            .isEqualTo(IamServiceAccountFederatedCredential.Type.GITHUB)
        assertThat(iamServiceAccountFederatedCredential.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamServiceAccountFederatedCredential =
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

        val roundtrippedIamServiceAccountFederatedCredential =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamServiceAccountFederatedCredential),
                jacksonTypeRef<IamServiceAccountFederatedCredential>(),
            )

        assertThat(roundtrippedIamServiceAccountFederatedCredential)
            .isEqualTo(iamServiceAccountFederatedCredential)
    }
}
