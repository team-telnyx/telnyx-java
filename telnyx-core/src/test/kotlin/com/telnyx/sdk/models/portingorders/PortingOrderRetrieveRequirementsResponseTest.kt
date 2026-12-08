// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.portingorders

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PortingOrderRetrieveRequirementsResponseTest {

    @Test
    fun create() {
        val portingOrderRetrieveRequirementsResponse =
            PortingOrderRetrieveRequirementsResponse.builder()
                .data(
                    listOf(
                        PortingOrderRetrieveRequirementsResponse.Data.builder()
                            .fieldType(
                                PortingOrderRetrieveRequirementsResponse.Data.FieldType.DOCUMENT
                            )
                            .fieldValue("9787fb5f-cbe5-4de4-a799-aa6d9a6ab26e")
                            .missing(false)
                            .recordType("porting_requirement")
                            .required(true)
                            .requirementStatus(
                                PortingOrderRetrieveRequirementsResponse.Data.RequirementStatus
                                    .APPROVED
                            )
                            .requirementType(
                                PortingOrderRetrieveRequirementsResponse.Data.RequirementType
                                    .builder()
                                    .id("59b0762a-b274-4f76-ac32-4d5cf0272e66")
                                    .acceptanceCriteria(
                                        PortingOrderRetrieveRequirementsResponse.Data
                                            .RequirementType
                                            .AcceptanceCriteria
                                            .builder()
                                            .putAdditionalProperty(
                                                "acceptable_values",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "acceptable_characters",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "min_length",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "max_length",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "locality_limit",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "time_limit",
                                                JsonValue.from("bar"),
                                            )
                                            .build()
                                    )
                                    .description(
                                        "A copy of the latest phone bill from the current provider"
                                    )
                                    .example("Most recent phone bill")
                                    .name("Latest Invoice")
                                    .type("document")
                                    .build()
                            )
                            .build(),
                        PortingOrderRetrieveRequirementsResponse.Data.builder()
                            .fieldType(
                                PortingOrderRetrieveRequirementsResponse.Data.FieldType.TEXTUAL
                            )
                            .fieldValue(null)
                            .missing(true)
                            .recordType("porting_requirement")
                            .required(true)
                            .requirementStatus(
                                PortingOrderRetrieveRequirementsResponse.Data.RequirementStatus
                                    .REQUIREMENT_INFO_PENDING
                            )
                            .requirementType(
                                PortingOrderRetrieveRequirementsResponse.Data.RequirementType
                                    .builder()
                                    .id("53970723-fbff-4f46-a975-f62be6c1a585")
                                    .acceptanceCriteria(
                                        PortingOrderRetrieveRequirementsResponse.Data
                                            .RequirementType
                                            .AcceptanceCriteria
                                            .builder()
                                            .putAdditionalProperty(
                                                "acceptable_values",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "acceptable_characters",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "min_length",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "max_length",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "locality_limit",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "time_limit",
                                                JsonValue.from("bar"),
                                            )
                                            .build()
                                    )
                                    .description("Account number with the current provider")
                                    .example("1234567")
                                    .name("Account Number")
                                    .type("textual")
                                    .build()
                            )
                            .build(),
                        PortingOrderRetrieveRequirementsResponse.Data.builder()
                            .fieldType(
                                PortingOrderRetrieveRequirementsResponse.Data.FieldType.ACTION
                            )
                            .fieldValue(null)
                            .missing(false)
                            .recordType("porting_requirement")
                            .required(false)
                            .requirementStatus(
                                PortingOrderRetrieveRequirementsResponse.Data.RequirementStatus
                                    .REQUIREMENT_INFO_EXCEPTION
                            )
                            .requirementType(
                                PortingOrderRetrieveRequirementsResponse.Data.RequirementType
                                    .builder()
                                    .id("00000000-0000-4000-8000-0000000000a7")
                                    .acceptanceCriteria(
                                        PortingOrderRetrieveRequirementsResponse.Data
                                            .RequirementType
                                            .AcceptanceCriteria
                                            .builder()
                                            .putAdditionalProperty(
                                                "acceptable_values",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "acceptable_characters",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "min_length",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "max_length",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "locality_limit",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "time_limit",
                                                JsonValue.from("bar"),
                                            )
                                            .build()
                                    )
                                    .description("Triggers a port-out pin request action")
                                    .example("Port-out pin request flow")
                                    .name("Port-out Pin")
                                    .type("action")
                                    .build()
                            )
                            .build(),
                    )
                )
                .meta(
                    PortingOrderRetrieveRequirementsResponse.Meta.builder()
                        .pageNumber(1L)
                        .totalPages(1L)
                        .pageSize(25L)
                        .totalResults(3L)
                        .addMissingRequirementTypeId("53970723-fbff-4f46-a975-f62be6c1a585")
                        .build()
                )
                .build()

        assertThat(portingOrderRetrieveRequirementsResponse.data().getOrNull())
            .containsExactly(
                PortingOrderRetrieveRequirementsResponse.Data.builder()
                    .fieldType(PortingOrderRetrieveRequirementsResponse.Data.FieldType.DOCUMENT)
                    .fieldValue("9787fb5f-cbe5-4de4-a799-aa6d9a6ab26e")
                    .missing(false)
                    .recordType("porting_requirement")
                    .required(true)
                    .requirementStatus(
                        PortingOrderRetrieveRequirementsResponse.Data.RequirementStatus.APPROVED
                    )
                    .requirementType(
                        PortingOrderRetrieveRequirementsResponse.Data.RequirementType.builder()
                            .id("59b0762a-b274-4f76-ac32-4d5cf0272e66")
                            .acceptanceCriteria(
                                PortingOrderRetrieveRequirementsResponse.Data.RequirementType
                                    .AcceptanceCriteria
                                    .builder()
                                    .putAdditionalProperty(
                                        "acceptable_values",
                                        JsonValue.from("bar"),
                                    )
                                    .putAdditionalProperty(
                                        "acceptable_characters",
                                        JsonValue.from("bar"),
                                    )
                                    .putAdditionalProperty("min_length", JsonValue.from("bar"))
                                    .putAdditionalProperty("max_length", JsonValue.from("bar"))
                                    .putAdditionalProperty("locality_limit", JsonValue.from("bar"))
                                    .putAdditionalProperty("time_limit", JsonValue.from("bar"))
                                    .build()
                            )
                            .description(
                                "A copy of the latest phone bill from the current provider"
                            )
                            .example("Most recent phone bill")
                            .name("Latest Invoice")
                            .type("document")
                            .build()
                    )
                    .build(),
                PortingOrderRetrieveRequirementsResponse.Data.builder()
                    .fieldType(PortingOrderRetrieveRequirementsResponse.Data.FieldType.TEXTUAL)
                    .fieldValue(null)
                    .missing(true)
                    .recordType("porting_requirement")
                    .required(true)
                    .requirementStatus(
                        PortingOrderRetrieveRequirementsResponse.Data.RequirementStatus
                            .REQUIREMENT_INFO_PENDING
                    )
                    .requirementType(
                        PortingOrderRetrieveRequirementsResponse.Data.RequirementType.builder()
                            .id("53970723-fbff-4f46-a975-f62be6c1a585")
                            .acceptanceCriteria(
                                PortingOrderRetrieveRequirementsResponse.Data.RequirementType
                                    .AcceptanceCriteria
                                    .builder()
                                    .putAdditionalProperty(
                                        "acceptable_values",
                                        JsonValue.from("bar"),
                                    )
                                    .putAdditionalProperty(
                                        "acceptable_characters",
                                        JsonValue.from("bar"),
                                    )
                                    .putAdditionalProperty("min_length", JsonValue.from("bar"))
                                    .putAdditionalProperty("max_length", JsonValue.from("bar"))
                                    .putAdditionalProperty("locality_limit", JsonValue.from("bar"))
                                    .putAdditionalProperty("time_limit", JsonValue.from("bar"))
                                    .build()
                            )
                            .description("Account number with the current provider")
                            .example("1234567")
                            .name("Account Number")
                            .type("textual")
                            .build()
                    )
                    .build(),
                PortingOrderRetrieveRequirementsResponse.Data.builder()
                    .fieldType(PortingOrderRetrieveRequirementsResponse.Data.FieldType.ACTION)
                    .fieldValue(null)
                    .missing(false)
                    .recordType("porting_requirement")
                    .required(false)
                    .requirementStatus(
                        PortingOrderRetrieveRequirementsResponse.Data.RequirementStatus
                            .REQUIREMENT_INFO_EXCEPTION
                    )
                    .requirementType(
                        PortingOrderRetrieveRequirementsResponse.Data.RequirementType.builder()
                            .id("00000000-0000-4000-8000-0000000000a7")
                            .acceptanceCriteria(
                                PortingOrderRetrieveRequirementsResponse.Data.RequirementType
                                    .AcceptanceCriteria
                                    .builder()
                                    .putAdditionalProperty(
                                        "acceptable_values",
                                        JsonValue.from("bar"),
                                    )
                                    .putAdditionalProperty(
                                        "acceptable_characters",
                                        JsonValue.from("bar"),
                                    )
                                    .putAdditionalProperty("min_length", JsonValue.from("bar"))
                                    .putAdditionalProperty("max_length", JsonValue.from("bar"))
                                    .putAdditionalProperty("locality_limit", JsonValue.from("bar"))
                                    .putAdditionalProperty("time_limit", JsonValue.from("bar"))
                                    .build()
                            )
                            .description("Triggers a port-out pin request action")
                            .example("Port-out pin request flow")
                            .name("Port-out Pin")
                            .type("action")
                            .build()
                    )
                    .build(),
            )
        assertThat(portingOrderRetrieveRequirementsResponse.meta())
            .contains(
                PortingOrderRetrieveRequirementsResponse.Meta.builder()
                    .pageNumber(1L)
                    .totalPages(1L)
                    .pageSize(25L)
                    .totalResults(3L)
                    .addMissingRequirementTypeId("53970723-fbff-4f46-a975-f62be6c1a585")
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val portingOrderRetrieveRequirementsResponse =
            PortingOrderRetrieveRequirementsResponse.builder()
                .data(
                    listOf(
                        PortingOrderRetrieveRequirementsResponse.Data.builder()
                            .fieldType(
                                PortingOrderRetrieveRequirementsResponse.Data.FieldType.DOCUMENT
                            )
                            .fieldValue("9787fb5f-cbe5-4de4-a799-aa6d9a6ab26e")
                            .missing(false)
                            .recordType("porting_requirement")
                            .required(true)
                            .requirementStatus(
                                PortingOrderRetrieveRequirementsResponse.Data.RequirementStatus
                                    .APPROVED
                            )
                            .requirementType(
                                PortingOrderRetrieveRequirementsResponse.Data.RequirementType
                                    .builder()
                                    .id("59b0762a-b274-4f76-ac32-4d5cf0272e66")
                                    .acceptanceCriteria(
                                        PortingOrderRetrieveRequirementsResponse.Data
                                            .RequirementType
                                            .AcceptanceCriteria
                                            .builder()
                                            .putAdditionalProperty(
                                                "acceptable_values",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "acceptable_characters",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "min_length",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "max_length",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "locality_limit",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "time_limit",
                                                JsonValue.from("bar"),
                                            )
                                            .build()
                                    )
                                    .description(
                                        "A copy of the latest phone bill from the current provider"
                                    )
                                    .example("Most recent phone bill")
                                    .name("Latest Invoice")
                                    .type("document")
                                    .build()
                            )
                            .build(),
                        PortingOrderRetrieveRequirementsResponse.Data.builder()
                            .fieldType(
                                PortingOrderRetrieveRequirementsResponse.Data.FieldType.TEXTUAL
                            )
                            .fieldValue(null)
                            .missing(true)
                            .recordType("porting_requirement")
                            .required(true)
                            .requirementStatus(
                                PortingOrderRetrieveRequirementsResponse.Data.RequirementStatus
                                    .REQUIREMENT_INFO_PENDING
                            )
                            .requirementType(
                                PortingOrderRetrieveRequirementsResponse.Data.RequirementType
                                    .builder()
                                    .id("53970723-fbff-4f46-a975-f62be6c1a585")
                                    .acceptanceCriteria(
                                        PortingOrderRetrieveRequirementsResponse.Data
                                            .RequirementType
                                            .AcceptanceCriteria
                                            .builder()
                                            .putAdditionalProperty(
                                                "acceptable_values",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "acceptable_characters",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "min_length",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "max_length",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "locality_limit",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "time_limit",
                                                JsonValue.from("bar"),
                                            )
                                            .build()
                                    )
                                    .description("Account number with the current provider")
                                    .example("1234567")
                                    .name("Account Number")
                                    .type("textual")
                                    .build()
                            )
                            .build(),
                        PortingOrderRetrieveRequirementsResponse.Data.builder()
                            .fieldType(
                                PortingOrderRetrieveRequirementsResponse.Data.FieldType.ACTION
                            )
                            .fieldValue(null)
                            .missing(false)
                            .recordType("porting_requirement")
                            .required(false)
                            .requirementStatus(
                                PortingOrderRetrieveRequirementsResponse.Data.RequirementStatus
                                    .REQUIREMENT_INFO_EXCEPTION
                            )
                            .requirementType(
                                PortingOrderRetrieveRequirementsResponse.Data.RequirementType
                                    .builder()
                                    .id("00000000-0000-4000-8000-0000000000a7")
                                    .acceptanceCriteria(
                                        PortingOrderRetrieveRequirementsResponse.Data
                                            .RequirementType
                                            .AcceptanceCriteria
                                            .builder()
                                            .putAdditionalProperty(
                                                "acceptable_values",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "acceptable_characters",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "min_length",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "max_length",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "locality_limit",
                                                JsonValue.from("bar"),
                                            )
                                            .putAdditionalProperty(
                                                "time_limit",
                                                JsonValue.from("bar"),
                                            )
                                            .build()
                                    )
                                    .description("Triggers a port-out pin request action")
                                    .example("Port-out pin request flow")
                                    .name("Port-out Pin")
                                    .type("action")
                                    .build()
                            )
                            .build(),
                    )
                )
                .meta(
                    PortingOrderRetrieveRequirementsResponse.Meta.builder()
                        .pageNumber(1L)
                        .totalPages(1L)
                        .pageSize(25L)
                        .totalResults(3L)
                        .addMissingRequirementTypeId("53970723-fbff-4f46-a975-f62be6c1a585")
                        .build()
                )
                .build()

        val roundtrippedPortingOrderRetrieveRequirementsResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(portingOrderRetrieveRequirementsResponse),
                jacksonTypeRef<PortingOrderRetrieveRequirementsResponse>(),
            )

        assertThat(roundtrippedPortingOrderRetrieveRequirementsResponse)
            .isEqualTo(portingOrderRetrieveRequirementsResponse)
    }
}
