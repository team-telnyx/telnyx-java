// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.whatsapp.businessaccounts.phonenumbers

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.alphanumericsenderids.MessagingPaginationMeta0b38e7044b
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PhoneNumberListPageResponseTest {

    @Test
    fun create() {
        val phoneNumberListPageResponse =
            PhoneNumberListPageResponse.builder()
                .addData(
                    PhoneNumberListResponse.builder()
                        .callingEnabled(true)
                        .coexistenceState(
                            PhoneNumberListResponse.CoexistenceState.PENDING_ONBOARDING
                        )
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .displayName("display_name")
                        .enabled(true)
                        .isOnBizApp(true)
                        .messagingLimitTier("messaging_limit_tier")
                        .nameStatus("name_status")
                        .phoneNumber("phone_number")
                        .phoneNumberId("phone_number_id")
                        .qualityRating("quality_rating")
                        .recordType("whatsapp_business_phone_number")
                        .status("status")
                        .syncDeadline(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .syncProgress(
                            PhoneNumberListResponse.SyncProgress.builder()
                                .contactsStatus("contacts_status")
                                .historyChunkOrder(0L)
                                .historyPhase(0L)
                                .historyProgress(0L)
                                .historyStatus("history_status")
                                .build()
                        )
                        .userId("user_id")
                        .verifiedName("verified_name")
                        .wabaId("waba_id")
                        .build()
                )
                .meta(
                    MessagingPaginationMeta0b38e7044b.builder()
                        .pageNumber(2L)
                        .pageSize(25L)
                        .totalPages(3L)
                        .totalResults(55L)
                        .build()
                )
                .build()

        assertThat(phoneNumberListPageResponse.data().getOrNull())
            .containsExactly(
                PhoneNumberListResponse.builder()
                    .callingEnabled(true)
                    .coexistenceState(PhoneNumberListResponse.CoexistenceState.PENDING_ONBOARDING)
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .displayName("display_name")
                    .enabled(true)
                    .isOnBizApp(true)
                    .messagingLimitTier("messaging_limit_tier")
                    .nameStatus("name_status")
                    .phoneNumber("phone_number")
                    .phoneNumberId("phone_number_id")
                    .qualityRating("quality_rating")
                    .recordType("whatsapp_business_phone_number")
                    .status("status")
                    .syncDeadline(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .syncProgress(
                        PhoneNumberListResponse.SyncProgress.builder()
                            .contactsStatus("contacts_status")
                            .historyChunkOrder(0L)
                            .historyPhase(0L)
                            .historyProgress(0L)
                            .historyStatus("history_status")
                            .build()
                    )
                    .userId("user_id")
                    .verifiedName("verified_name")
                    .wabaId("waba_id")
                    .build()
            )
        assertThat(phoneNumberListPageResponse.meta())
            .contains(
                MessagingPaginationMeta0b38e7044b.builder()
                    .pageNumber(2L)
                    .pageSize(25L)
                    .totalPages(3L)
                    .totalResults(55L)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val phoneNumberListPageResponse =
            PhoneNumberListPageResponse.builder()
                .addData(
                    PhoneNumberListResponse.builder()
                        .callingEnabled(true)
                        .coexistenceState(
                            PhoneNumberListResponse.CoexistenceState.PENDING_ONBOARDING
                        )
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .displayName("display_name")
                        .enabled(true)
                        .isOnBizApp(true)
                        .messagingLimitTier("messaging_limit_tier")
                        .nameStatus("name_status")
                        .phoneNumber("phone_number")
                        .phoneNumberId("phone_number_id")
                        .qualityRating("quality_rating")
                        .recordType("whatsapp_business_phone_number")
                        .status("status")
                        .syncDeadline(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .syncProgress(
                            PhoneNumberListResponse.SyncProgress.builder()
                                .contactsStatus("contacts_status")
                                .historyChunkOrder(0L)
                                .historyPhase(0L)
                                .historyProgress(0L)
                                .historyStatus("history_status")
                                .build()
                        )
                        .userId("user_id")
                        .verifiedName("verified_name")
                        .wabaId("waba_id")
                        .build()
                )
                .meta(
                    MessagingPaginationMeta0b38e7044b.builder()
                        .pageNumber(2L)
                        .pageSize(25L)
                        .totalPages(3L)
                        .totalResults(55L)
                        .build()
                )
                .build()

        val roundtrippedPhoneNumberListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(phoneNumberListPageResponse),
                jacksonTypeRef<PhoneNumberListPageResponse>(),
            )

        assertThat(roundtrippedPhoneNumberListPageResponse).isEqualTo(phoneNumberListPageResponse)
    }
}
