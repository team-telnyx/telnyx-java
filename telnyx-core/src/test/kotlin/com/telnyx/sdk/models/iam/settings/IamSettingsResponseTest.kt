// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.settings

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamSettingsResponseTest {

    @Test
    fun create() {
        val iamSettingsResponse =
            IamSettingsResponse.builder()
                .data(
                    IamSettingsResponse.Data.builder()
                        .enabled(true)
                        .organizationId("organization_id")
                        .recordType(IamSettingsResponse.Data.RecordType.IAM_SETTINGS)
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .build()

        assertThat(iamSettingsResponse.data())
            .isEqualTo(
                IamSettingsResponse.Data.builder()
                    .enabled(true)
                    .organizationId("organization_id")
                    .recordType(IamSettingsResponse.Data.RecordType.IAM_SETTINGS)
                    .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamSettingsResponse =
            IamSettingsResponse.builder()
                .data(
                    IamSettingsResponse.Data.builder()
                        .enabled(true)
                        .organizationId("organization_id")
                        .recordType(IamSettingsResponse.Data.RecordType.IAM_SETTINGS)
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .build()

        val roundtrippedIamSettingsResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamSettingsResponse),
                jacksonTypeRef<IamSettingsResponse>(),
            )

        assertThat(roundtrippedIamSettingsResponse).isEqualTo(iamSettingsResponse)
    }
}
