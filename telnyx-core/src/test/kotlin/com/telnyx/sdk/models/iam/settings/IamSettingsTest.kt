// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.settings

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamSettingsTest {

    @Test
    fun create() {
        val iamSettings =
            IamSettings.builder()
                .enabled(true)
                .organizationId("organization_id")
                .recordType(IamSettings.RecordType.IAM_SETTINGS)
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        assertThat(iamSettings.enabled()).isEqualTo(true)
        assertThat(iamSettings.organizationId()).isEqualTo("organization_id")
        assertThat(iamSettings.recordType()).isEqualTo(IamSettings.RecordType.IAM_SETTINGS)
        assertThat(iamSettings.updatedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamSettings =
            IamSettings.builder()
                .enabled(true)
                .organizationId("organization_id")
                .recordType(IamSettings.RecordType.IAM_SETTINGS)
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val roundtrippedIamSettings =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamSettings),
                jacksonTypeRef<IamSettings>(),
            )

        assertThat(roundtrippedIamSettings).isEqualTo(iamSettings)
    }
}
