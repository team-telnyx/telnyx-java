// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes.files

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class FileCreateResponseTest {

    @Test
    fun create() {
        val fileCreateResponse =
            FileCreateResponse.builder()
                .data(
                    FileEntry.builder()
                        .modifiedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .name("name")
                        .path("path")
                        .sizeBytes(0L)
                        .type(FileEntry.Type.FILE)
                        .build()
                )
                .build()

        assertThat(fileCreateResponse.data())
            .isEqualTo(
                FileEntry.builder()
                    .modifiedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .name("name")
                    .path("path")
                    .sizeBytes(0L)
                    .type(FileEntry.Type.FILE)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val fileCreateResponse =
            FileCreateResponse.builder()
                .data(
                    FileEntry.builder()
                        .modifiedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .name("name")
                        .path("path")
                        .sizeBytes(0L)
                        .type(FileEntry.Type.FILE)
                        .build()
                )
                .build()

        val roundtrippedFileCreateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(fileCreateResponse),
                jacksonTypeRef<FileCreateResponse>(),
            )

        assertThat(roundtrippedFileCreateResponse).isEqualTo(fileCreateResponse)
    }
}
