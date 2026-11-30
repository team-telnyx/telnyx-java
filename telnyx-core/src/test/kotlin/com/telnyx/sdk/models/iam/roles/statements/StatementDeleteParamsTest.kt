// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.roles.statements

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class StatementDeleteParamsTest {

    @Test
    fun create() {
        StatementDeleteParams.builder()
            .roleId("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
            .statementId("a52c8e71-3d94-4f0b-b6e2-9c17d4f8a023")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            StatementDeleteParams.builder()
                .roleId("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
                .statementId("a52c8e71-3d94-4f0b-b6e2-9c17d4f8a023")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
        assertThat(params._pathParam(1)).isEqualTo("a52c8e71-3d94-4f0b-b6e2-9c17d4f8a023")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }
}
