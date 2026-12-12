// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.settings.actions

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ActionApplyTemplateParamsTest {

    @Test
    fun create() {
        ActionApplyTemplateParams.builder()
            .template(ActionApplyTemplateParams.Template.ENTERPRISE)
            .build()
    }

    @Test
    fun body() {
        val params =
            ActionApplyTemplateParams.builder()
                .template(ActionApplyTemplateParams.Template.ENTERPRISE)
                .build()

        val body = params._body()

        assertThat(body.template()).isEqualTo(ActionApplyTemplateParams.Template.ENTERPRISE)
    }
}
