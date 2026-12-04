// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.subnumberorders

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.SubNumberOrderRegulatoryRequirementWithValue
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SubNumberOrderPhoneNumberTest {

    @Test
    fun create() {
        val subNumberOrderPhoneNumber =
            SubNumberOrderPhoneNumber.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .bundleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .countryCode("country_code")
                .phoneNumber("phone_number")
                .phoneNumberType("phone_number_type")
                .recordType("record_type")
                .addRegulatoryRequirement(
                    SubNumberOrderRegulatoryRequirementWithValue.builder()
                        .fieldType(SubNumberOrderRegulatoryRequirementWithValue.FieldType.ADDRESS)
                        .fieldValue("45f45a04-b4be-4592-95b1-9306b9db2b21")
                        .recordType("phone_number_regulatory_requirement")
                        .requirementId("8ffb3622-7c6b-4ccc-b65f-7a3dc0099576")
                        .status(SubNumberOrderRegulatoryRequirementWithValue.Status.APPROVED)
                        .build()
                )
                .requirementsMet(true)
                .requirementsStatus("requirements_status")
                .status("status")
                .build()

        assertThat(subNumberOrderPhoneNumber.id()).contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(subNumberOrderPhoneNumber.bundleId())
            .contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(subNumberOrderPhoneNumber.countryCode()).contains("country_code")
        assertThat(subNumberOrderPhoneNumber.phoneNumber()).contains("phone_number")
        assertThat(subNumberOrderPhoneNumber.phoneNumberType()).contains("phone_number_type")
        assertThat(subNumberOrderPhoneNumber.recordType()).contains("record_type")
        assertThat(subNumberOrderPhoneNumber.regulatoryRequirements().getOrNull())
            .containsExactly(
                SubNumberOrderRegulatoryRequirementWithValue.builder()
                    .fieldType(SubNumberOrderRegulatoryRequirementWithValue.FieldType.ADDRESS)
                    .fieldValue("45f45a04-b4be-4592-95b1-9306b9db2b21")
                    .recordType("phone_number_regulatory_requirement")
                    .requirementId("8ffb3622-7c6b-4ccc-b65f-7a3dc0099576")
                    .status(SubNumberOrderRegulatoryRequirementWithValue.Status.APPROVED)
                    .build()
            )
        assertThat(subNumberOrderPhoneNumber.requirementsMet()).contains(true)
        assertThat(subNumberOrderPhoneNumber.requirementsStatus()).contains("requirements_status")
        assertThat(subNumberOrderPhoneNumber.status()).contains("status")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val subNumberOrderPhoneNumber =
            SubNumberOrderPhoneNumber.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .bundleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .countryCode("country_code")
                .phoneNumber("phone_number")
                .phoneNumberType("phone_number_type")
                .recordType("record_type")
                .addRegulatoryRequirement(
                    SubNumberOrderRegulatoryRequirementWithValue.builder()
                        .fieldType(SubNumberOrderRegulatoryRequirementWithValue.FieldType.ADDRESS)
                        .fieldValue("45f45a04-b4be-4592-95b1-9306b9db2b21")
                        .recordType("phone_number_regulatory_requirement")
                        .requirementId("8ffb3622-7c6b-4ccc-b65f-7a3dc0099576")
                        .status(SubNumberOrderRegulatoryRequirementWithValue.Status.APPROVED)
                        .build()
                )
                .requirementsMet(true)
                .requirementsStatus("requirements_status")
                .status("status")
                .build()

        val roundtrippedSubNumberOrderPhoneNumber =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(subNumberOrderPhoneNumber),
                jacksonTypeRef<SubNumberOrderPhoneNumber>(),
            )

        assertThat(roundtrippedSubNumberOrderPhoneNumber).isEqualTo(subNumberOrderPhoneNumber)
    }
}
