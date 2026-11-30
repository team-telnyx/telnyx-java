// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.roles.statements

import com.telnyx.sdk.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class StatementListParamsTest {

    @Test
    fun create() {
        StatementListParams.builder()
            .roleId("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
            .pageNumber(1L)
            .pageSize(1L)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            StatementListParams.builder().roleId("8c4a9715-0246-4c6f-9eca-390e13bd8af0").build()

        assertThat(params._pathParam(0)).isEqualTo("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            StatementListParams.builder()
                .roleId("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
                .pageNumber(1L)
                .pageSize(1L)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder().put("page[number]", "1").put("page[size]", "1").build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            StatementListParams.builder().roleId("8c4a9715-0246-4c6f-9eca-390e13bd8af0").build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
