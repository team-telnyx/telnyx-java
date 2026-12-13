// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam.settings

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.iam.settings.actions.ActionApplyTemplateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ActionServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun applyTemplate() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.iam().settings().actions()

        val responseFuture =
            actionServiceAsync.applyTemplate(
                ActionApplyTemplateParams.builder()
                    .template(ActionApplyTemplateParams.Template.ENTERPRISE)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
