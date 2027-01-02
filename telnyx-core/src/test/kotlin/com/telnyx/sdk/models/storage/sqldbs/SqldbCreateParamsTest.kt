// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.storage.sqldbs

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SqldbCreateParamsTest {

    @Test
    fun create() {
        SqldbCreateParams.builder().name("my-database").region("us-east-2").build()
    }

    @Test
    fun body() {
        val params = SqldbCreateParams.builder().name("my-database").region("us-east-2").build()

        val body = params._body()

        assertThat(body.name()).isEqualTo("my-database")
        assertThat(body.region()).contains("us-east-2")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = SqldbCreateParams.builder().name("my-database").build()

        val body = params._body()

        assertThat(body.name()).isEqualTo("my-database")
    }
}
