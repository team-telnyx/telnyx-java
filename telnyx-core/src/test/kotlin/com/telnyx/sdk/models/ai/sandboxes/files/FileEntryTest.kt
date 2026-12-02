// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes.files

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class FileEntryTest {

    @Test
    fun create() {
        val fileEntry =
            FileEntry.builder()
                .modifiedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .name("name")
                .path("path")
                .sizeBytes(0L)
                .type(FileEntry.Type.FILE)
                .build()

        assertThat(fileEntry.modifiedAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(fileEntry.name()).isEqualTo("name")
        assertThat(fileEntry.path()).isEqualTo("path")
        assertThat(fileEntry.sizeBytes()).isEqualTo(0L)
        assertThat(fileEntry.type()).isEqualTo(FileEntry.Type.FILE)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val fileEntry =
            FileEntry.builder()
                .modifiedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .name("name")
                .path("path")
                .sizeBytes(0L)
                .type(FileEntry.Type.FILE)
                .build()

        val roundtrippedFileEntry =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(fileEntry),
                jacksonTypeRef<FileEntry>(),
            )

        assertThat(roundtrippedFileEntry).isEqualTo(fileEntry)
    }
}
