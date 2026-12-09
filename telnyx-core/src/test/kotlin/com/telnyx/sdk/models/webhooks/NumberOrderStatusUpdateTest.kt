// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.webhooks

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class NumberOrderStatusUpdateTest {

    @Test
    fun create() {
        val numberOrderStatusUpdate =
            NumberOrderStatusUpdate.builder()
                .data(
                    NumberOrderStatusUpdate.Data.builder()
                        .id("d578b093-a0e7-4b64-b0d3-6b689a6ff170")
                        .eventType(NumberOrderStatusUpdate.Data.EventType.NUMBER_ORDER_COMPLETE)
                        .occurredAt(OffsetDateTime.parse("2025-08-22T16:23:54.496464Z"))
                        .payload(
                            NumberOrderStatusUpdate.Data.Payload.builder()
                                .id("12ade33a-21c0-473b-b055-b3c836e1c292")
                                .billingGroupId("abc85f64-5717-4562-b3fc-2c9600")
                                .connectionId("346789098765567")
                                .createdAt(OffsetDateTime.parse("2018-01-01T00:00:00.000000Z"))
                                .customerReference("MY REF 001")
                                .messagingProfileId("abc85f64-5717-4562-b3fc-2c9600")
                                .addPhoneNumber(
                                    NumberOrderStatusUpdate.Data.Payload.PhoneNumber.builder()
                                        .id("dc8e4d67-33a0-4cbb-af74-7b58f05bd494")
                                        .bundleId("bc8e4d67-33a0-4cbb-af74-7b58f05bd474")
                                        .countryCode("US")
                                        .countryIsoAlpha2("US")
                                        .phoneNumber("+19705555098")
                                        .phoneNumberType(
                                            NumberOrderStatusUpdate.Data.Payload.PhoneNumber
                                                .PhoneNumberType
                                                .LOCAL
                                        )
                                        .recordType("number_order_phone_number")
                                        .addRegulatoryRequirement(
                                            NumberOrderStatusUpdate.Data.Payload.PhoneNumber
                                                .RegulatoryRequirement
                                                .builder()
                                                .fieldType(
                                                    NumberOrderStatusUpdate.Data.Payload.PhoneNumber
                                                        .RegulatoryRequirement
                                                        .FieldType
                                                        .ADDRESS
                                                )
                                                .fieldValue("45f45a04-b4be-4592-95b1-9306b9db2b21")
                                                .recordType("phone_number_regulatory_requirement")
                                                .requirementId(
                                                    "8ffb3622-7c6b-4ccc-b65f-7a3dc0099576"
                                                )
                                                .build()
                                        )
                                        .requirementsMet(true)
                                        .requirementsStatus(
                                            NumberOrderStatusUpdate.Data.Payload.PhoneNumber
                                                .RequirementsStatus
                                                .PENDING
                                        )
                                        .status(
                                            NumberOrderStatusUpdate.Data.Payload.PhoneNumber.Status
                                                .SUCCESS
                                        )
                                        .build()
                                )
                                .phoneNumbersCount(1L)
                                .recordType("number_order")
                                .requirementsMet(true)
                                .status(NumberOrderStatusUpdate.Data.Payload.Status.PENDING)
                                .addSubNumberOrdersId("string")
                                .updatedAt(OffsetDateTime.parse("2018-01-01T00:00:00.000000Z"))
                                .build()
                        )
                        .recordType("event")
                        .build()
                )
                .meta(
                    NumberOrderStatusUpdate.Meta.builder()
                        .attempt(1L)
                        .deliveredTo("https://sample-api.com/webhook")
                        .build()
                )
                .build()

        assertThat(numberOrderStatusUpdate.data())
            .isEqualTo(
                NumberOrderStatusUpdate.Data.builder()
                    .id("d578b093-a0e7-4b64-b0d3-6b689a6ff170")
                    .eventType(NumberOrderStatusUpdate.Data.EventType.NUMBER_ORDER_COMPLETE)
                    .occurredAt(OffsetDateTime.parse("2025-08-22T16:23:54.496464Z"))
                    .payload(
                        NumberOrderStatusUpdate.Data.Payload.builder()
                            .id("12ade33a-21c0-473b-b055-b3c836e1c292")
                            .billingGroupId("abc85f64-5717-4562-b3fc-2c9600")
                            .connectionId("346789098765567")
                            .createdAt(OffsetDateTime.parse("2018-01-01T00:00:00.000000Z"))
                            .customerReference("MY REF 001")
                            .messagingProfileId("abc85f64-5717-4562-b3fc-2c9600")
                            .addPhoneNumber(
                                NumberOrderStatusUpdate.Data.Payload.PhoneNumber.builder()
                                    .id("dc8e4d67-33a0-4cbb-af74-7b58f05bd494")
                                    .bundleId("bc8e4d67-33a0-4cbb-af74-7b58f05bd474")
                                    .countryCode("US")
                                    .countryIsoAlpha2("US")
                                    .phoneNumber("+19705555098")
                                    .phoneNumberType(
                                        NumberOrderStatusUpdate.Data.Payload.PhoneNumber
                                            .PhoneNumberType
                                            .LOCAL
                                    )
                                    .recordType("number_order_phone_number")
                                    .addRegulatoryRequirement(
                                        NumberOrderStatusUpdate.Data.Payload.PhoneNumber
                                            .RegulatoryRequirement
                                            .builder()
                                            .fieldType(
                                                NumberOrderStatusUpdate.Data.Payload.PhoneNumber
                                                    .RegulatoryRequirement
                                                    .FieldType
                                                    .ADDRESS
                                            )
                                            .fieldValue("45f45a04-b4be-4592-95b1-9306b9db2b21")
                                            .recordType("phone_number_regulatory_requirement")
                                            .requirementId("8ffb3622-7c6b-4ccc-b65f-7a3dc0099576")
                                            .build()
                                    )
                                    .requirementsMet(true)
                                    .requirementsStatus(
                                        NumberOrderStatusUpdate.Data.Payload.PhoneNumber
                                            .RequirementsStatus
                                            .PENDING
                                    )
                                    .status(
                                        NumberOrderStatusUpdate.Data.Payload.PhoneNumber.Status
                                            .SUCCESS
                                    )
                                    .build()
                            )
                            .phoneNumbersCount(1L)
                            .recordType("number_order")
                            .requirementsMet(true)
                            .status(NumberOrderStatusUpdate.Data.Payload.Status.PENDING)
                            .addSubNumberOrdersId("string")
                            .updatedAt(OffsetDateTime.parse("2018-01-01T00:00:00.000000Z"))
                            .build()
                    )
                    .recordType("event")
                    .build()
            )
        assertThat(numberOrderStatusUpdate.meta())
            .isEqualTo(
                NumberOrderStatusUpdate.Meta.builder()
                    .attempt(1L)
                    .deliveredTo("https://sample-api.com/webhook")
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val numberOrderStatusUpdate =
            NumberOrderStatusUpdate.builder()
                .data(
                    NumberOrderStatusUpdate.Data.builder()
                        .id("d578b093-a0e7-4b64-b0d3-6b689a6ff170")
                        .eventType(NumberOrderStatusUpdate.Data.EventType.NUMBER_ORDER_COMPLETE)
                        .occurredAt(OffsetDateTime.parse("2025-08-22T16:23:54.496464Z"))
                        .payload(
                            NumberOrderStatusUpdate.Data.Payload.builder()
                                .id("12ade33a-21c0-473b-b055-b3c836e1c292")
                                .billingGroupId("abc85f64-5717-4562-b3fc-2c9600")
                                .connectionId("346789098765567")
                                .createdAt(OffsetDateTime.parse("2018-01-01T00:00:00.000000Z"))
                                .customerReference("MY REF 001")
                                .messagingProfileId("abc85f64-5717-4562-b3fc-2c9600")
                                .addPhoneNumber(
                                    NumberOrderStatusUpdate.Data.Payload.PhoneNumber.builder()
                                        .id("dc8e4d67-33a0-4cbb-af74-7b58f05bd494")
                                        .bundleId("bc8e4d67-33a0-4cbb-af74-7b58f05bd474")
                                        .countryCode("US")
                                        .countryIsoAlpha2("US")
                                        .phoneNumber("+19705555098")
                                        .phoneNumberType(
                                            NumberOrderStatusUpdate.Data.Payload.PhoneNumber
                                                .PhoneNumberType
                                                .LOCAL
                                        )
                                        .recordType("number_order_phone_number")
                                        .addRegulatoryRequirement(
                                            NumberOrderStatusUpdate.Data.Payload.PhoneNumber
                                                .RegulatoryRequirement
                                                .builder()
                                                .fieldType(
                                                    NumberOrderStatusUpdate.Data.Payload.PhoneNumber
                                                        .RegulatoryRequirement
                                                        .FieldType
                                                        .ADDRESS
                                                )
                                                .fieldValue("45f45a04-b4be-4592-95b1-9306b9db2b21")
                                                .recordType("phone_number_regulatory_requirement")
                                                .requirementId(
                                                    "8ffb3622-7c6b-4ccc-b65f-7a3dc0099576"
                                                )
                                                .build()
                                        )
                                        .requirementsMet(true)
                                        .requirementsStatus(
                                            NumberOrderStatusUpdate.Data.Payload.PhoneNumber
                                                .RequirementsStatus
                                                .PENDING
                                        )
                                        .status(
                                            NumberOrderStatusUpdate.Data.Payload.PhoneNumber.Status
                                                .SUCCESS
                                        )
                                        .build()
                                )
                                .phoneNumbersCount(1L)
                                .recordType("number_order")
                                .requirementsMet(true)
                                .status(NumberOrderStatusUpdate.Data.Payload.Status.PENDING)
                                .addSubNumberOrdersId("string")
                                .updatedAt(OffsetDateTime.parse("2018-01-01T00:00:00.000000Z"))
                                .build()
                        )
                        .recordType("event")
                        .build()
                )
                .meta(
                    NumberOrderStatusUpdate.Meta.builder()
                        .attempt(1L)
                        .deliveredTo("https://sample-api.com/webhook")
                        .build()
                )
                .build()

        val roundtrippedNumberOrderStatusUpdate =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(numberOrderStatusUpdate),
                jacksonTypeRef<NumberOrderStatusUpdate>(),
            )

        assertThat(roundtrippedNumberOrderStatusUpdate).isEqualTo(numberOrderStatusUpdate)
    }
}
