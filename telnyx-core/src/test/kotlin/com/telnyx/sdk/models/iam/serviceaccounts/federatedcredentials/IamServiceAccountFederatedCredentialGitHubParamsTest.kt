// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.serviceaccounts.federatedcredentials

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamServiceAccountFederatedCredentialGitHubParamsTest {

    @Test
    fun create() {
        val iamServiceAccountFederatedCredentialGitHubParams =
            IamServiceAccountFederatedCredentialGitHubParams.builder()
                .owner("owner")
                .repository("repository")
                .ref("ref")
                .build()

        assertThat(iamServiceAccountFederatedCredentialGitHubParams.owner()).isEqualTo("owner")
        assertThat(iamServiceAccountFederatedCredentialGitHubParams.repository())
            .isEqualTo("repository")
        assertThat(iamServiceAccountFederatedCredentialGitHubParams.ref()).contains("ref")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamServiceAccountFederatedCredentialGitHubParams =
            IamServiceAccountFederatedCredentialGitHubParams.builder()
                .owner("owner")
                .repository("repository")
                .ref("ref")
                .build()

        val roundtrippedIamServiceAccountFederatedCredentialGitHubParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamServiceAccountFederatedCredentialGitHubParams),
                jacksonTypeRef<IamServiceAccountFederatedCredentialGitHubParams>(),
            )

        assertThat(roundtrippedIamServiceAccountFederatedCredentialGitHubParams)
            .isEqualTo(iamServiceAccountFederatedCredentialGitHubParams)
    }
}
