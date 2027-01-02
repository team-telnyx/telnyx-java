// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.voicesamples

import com.telnyx.sdk.core.MultipartField
import java.io.InputStream
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class VoiceSampleCreateParamsTest {

    @Test
    fun create() {
        VoiceSampleCreateParams.builder()
            .audioFile("Example data".byteInputStream())
            .language("en")
            .name("Narrator sample")
            .refText("ref_text")
            .build()
    }

    @Test
    fun body() {
        val params =
            VoiceSampleCreateParams.builder()
                .audioFile("Example data".byteInputStream())
                .language("en")
                .name("Narrator sample")
                .refText("ref_text")
                .build()

        val body = params._body()

        assertThat(body.filterValues { !it.value.isNull() })
            .usingRecursiveComparison()
            // TODO(AssertJ): Replace this and the `mapValues` below with:
            // https://github.com/assertj/assertj/issues/3165
            .withEqualsForType(
                { a, b -> a.readBytes() contentEquals b.readBytes() },
                InputStream::class.java,
            )
            .isEqualTo(
                mapOf(
                        "audio_file" to MultipartField.of("Example data".byteInputStream()),
                        "language" to MultipartField.of("en"),
                        "name" to MultipartField.of("Narrator sample"),
                        "ref_text" to MultipartField.of("ref_text"),
                    )
                    .mapValues { (_, field) ->
                        field.map { (it as? ByteArray)?.inputStream() ?: it }
                    }
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            VoiceSampleCreateParams.builder()
                .audioFile("Example data".byteInputStream())
                .language("en")
                .name("Narrator sample")
                .build()

        val body = params._body()

        assertThat(body.filterValues { !it.value.isNull() })
            .usingRecursiveComparison()
            // TODO(AssertJ): Replace this and the `mapValues` below with:
            // https://github.com/assertj/assertj/issues/3165
            .withEqualsForType(
                { a, b -> a.readBytes() contentEquals b.readBytes() },
                InputStream::class.java,
            )
            .isEqualTo(
                mapOf(
                        "audio_file" to MultipartField.of("Example data".byteInputStream()),
                        "language" to MultipartField.of("en"),
                        "name" to MultipartField.of("Narrator sample"),
                    )
                    .mapValues { (_, field) ->
                        field.map { (it as? ByteArray)?.inputStream() ?: it }
                    }
            )
    }
}
