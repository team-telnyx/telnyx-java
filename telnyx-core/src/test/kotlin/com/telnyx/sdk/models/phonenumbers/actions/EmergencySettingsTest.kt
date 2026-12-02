// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.phonenumbers.actions

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class EmergencySettingsTest {

    @Test
    fun create() {
        val emergencySettings =
            EmergencySettings.builder()
                .emergencyAddressId("1315261609962112019")
                .emergencyEnabled(true)
                .emergencyStatus(EmergencySettings.EmergencyStatus.ACTIVE)
                .build()

        assertThat(emergencySettings.emergencyAddressId()).contains("1315261609962112019")
        assertThat(emergencySettings.emergencyEnabled()).contains(true)
        assertThat(emergencySettings.emergencyStatus())
            .contains(EmergencySettings.EmergencyStatus.ACTIVE)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val emergencySettings =
            EmergencySettings.builder()
                .emergencyAddressId("1315261609962112019")
                .emergencyEnabled(true)
                .emergencyStatus(EmergencySettings.EmergencyStatus.ACTIVE)
                .build()

        val roundtrippedEmergencySettings =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(emergencySettings),
                jacksonTypeRef<EmergencySettings>(),
            )

        assertThat(roundtrippedEmergencySettings).isEqualTo(emergencySettings)
    }
}
