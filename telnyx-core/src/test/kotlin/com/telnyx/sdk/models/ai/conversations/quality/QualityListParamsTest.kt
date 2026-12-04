// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.conversations.quality

import com.telnyx.sdk.core.http.QueryParams
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class QualityListParamsTest {

    @Test
    fun create() {
        QualityListParams.builder()
            .assistantId("assistant_id")
            .assistantVersionId("assistant_version_id")
            .endedAtGte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .endedAtLte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .pageNumber(1L)
            .pageSize(1L)
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            QualityListParams.builder()
                .assistantId("assistant_id")
                .assistantVersionId("assistant_version_id")
                .endedAtGte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .endedAtLte(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .pageNumber(1L)
                .pageSize(1L)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("assistant_id", "assistant_id")
                    .put("assistant_version_id", "assistant_version_id")
                    .put(
                        "ended_at[gte]",
                        DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(
                            OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                        ),
                    )
                    .put(
                        "ended_at[lte]",
                        DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(
                            OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                        ),
                    )
                    .put("page[number]", "1")
                    .put("page[size]", "1")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = QualityListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
