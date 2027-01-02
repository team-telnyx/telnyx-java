// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.storage

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.ai.assistants.tests.testsuites.runs.Meta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class StorageCreateResponseTest {

    @Test
    fun create() {
        val storageCreateResponse =
            StorageCreateResponse.builder()
                .data(
                    JsonValue.from(
                        mapOf(
                            "kind" to "kind",
                            "bucket" to "bucket",
                            "created_at" to "2019-12-27T18:11:19.117Z",
                            "created_by" to "created_by",
                            "region" to "region",
                            "verified_at" to "2019-12-27T18:11:19.117Z",
                        )
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        assertThat(storageCreateResponse._data())
            .isEqualTo(
                JsonValue.from(
                    mapOf(
                        "kind" to "kind",
                        "bucket" to "bucket",
                        "created_at" to "2019-12-27T18:11:19.117Z",
                        "created_by" to "created_by",
                        "region" to "region",
                        "verified_at" to "2019-12-27T18:11:19.117Z",
                    )
                )
            )
        assertThat(storageCreateResponse.meta())
            .contains(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val storageCreateResponse =
            StorageCreateResponse.builder()
                .data(
                    JsonValue.from(
                        mapOf(
                            "kind" to "kind",
                            "bucket" to "bucket",
                            "created_at" to "2019-12-27T18:11:19.117Z",
                            "created_by" to "created_by",
                            "region" to "region",
                            "verified_at" to "2019-12-27T18:11:19.117Z",
                        )
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        val roundtrippedStorageCreateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(storageCreateResponse),
                jacksonTypeRef<StorageCreateResponse>(),
            )

        assertThat(roundtrippedStorageCreateResponse).isEqualTo(storageCreateResponse)
    }
}
