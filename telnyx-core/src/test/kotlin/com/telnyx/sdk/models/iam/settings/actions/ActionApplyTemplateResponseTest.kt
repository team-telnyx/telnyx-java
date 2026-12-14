// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.settings.actions

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ActionApplyTemplateResponseTest {

    @Test
    fun create() {
        val actionApplyTemplateResponse =
            ActionApplyTemplateResponse.builder()
                .data(
                    ActionApplyTemplateResponse.Data.builder()
                        .recordType(
                            ActionApplyTemplateResponse.Data.RecordType.IAM_TEMPLATE_APPLICATION
                        )
                        .addStep(
                            ActionApplyTemplateResponse.Data.Step.builder()
                                .status(ActionApplyTemplateResponse.Data.Step.Status.SUCCEEDED)
                                .step(
                                    ActionApplyTemplateResponse.Data.Step.InnerStep.SEED_GUARDRAIL
                                )
                                .id("id")
                                .addError(
                                    IamError.builder()
                                        .code("code")
                                        .title("title")
                                        .detail("detail")
                                        .meta(
                                            IamError.Meta.builder()
                                                .addDeniedRoleId(
                                                    "182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e"
                                                )
                                                .url("https://example.com")
                                                .build()
                                        )
                                        .source(
                                            IamError.Source.builder()
                                                .pointer("pointer")
                                                .value(JsonValue.from(mapOf<String, Any>()))
                                                .build()
                                        )
                                        .build()
                                )
                                .build()
                        )
                        .success(true)
                        .template("template")
                        .build()
                )
                .addError(
                    IamError.builder()
                        .code("code")
                        .title("title")
                        .detail("detail")
                        .meta(
                            IamError.Meta.builder()
                                .addDeniedRoleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                .url("https://example.com")
                                .build()
                        )
                        .source(
                            IamError.Source.builder()
                                .pointer("pointer")
                                .value(JsonValue.from(mapOf<String, Any>()))
                                .build()
                        )
                        .build()
                )
                .build()

        assertThat(actionApplyTemplateResponse.data())
            .contains(
                ActionApplyTemplateResponse.Data.builder()
                    .recordType(
                        ActionApplyTemplateResponse.Data.RecordType.IAM_TEMPLATE_APPLICATION
                    )
                    .addStep(
                        ActionApplyTemplateResponse.Data.Step.builder()
                            .status(ActionApplyTemplateResponse.Data.Step.Status.SUCCEEDED)
                            .step(ActionApplyTemplateResponse.Data.Step.InnerStep.SEED_GUARDRAIL)
                            .id("id")
                            .addError(
                                IamError.builder()
                                    .code("code")
                                    .title("title")
                                    .detail("detail")
                                    .meta(
                                        IamError.Meta.builder()
                                            .addDeniedRoleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                            .url("https://example.com")
                                            .build()
                                    )
                                    .source(
                                        IamError.Source.builder()
                                            .pointer("pointer")
                                            .value(JsonValue.from(mapOf<String, Any>()))
                                            .build()
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .success(true)
                    .template("template")
                    .build()
            )
        assertThat(actionApplyTemplateResponse.errors().getOrNull())
            .containsExactly(
                IamError.builder()
                    .code("code")
                    .title("title")
                    .detail("detail")
                    .meta(
                        IamError.Meta.builder()
                            .addDeniedRoleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .url("https://example.com")
                            .build()
                    )
                    .source(
                        IamError.Source.builder()
                            .pointer("pointer")
                            .value(JsonValue.from(mapOf<String, Any>()))
                            .build()
                    )
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val actionApplyTemplateResponse =
            ActionApplyTemplateResponse.builder()
                .data(
                    ActionApplyTemplateResponse.Data.builder()
                        .recordType(
                            ActionApplyTemplateResponse.Data.RecordType.IAM_TEMPLATE_APPLICATION
                        )
                        .addStep(
                            ActionApplyTemplateResponse.Data.Step.builder()
                                .status(ActionApplyTemplateResponse.Data.Step.Status.SUCCEEDED)
                                .step(
                                    ActionApplyTemplateResponse.Data.Step.InnerStep.SEED_GUARDRAIL
                                )
                                .id("id")
                                .addError(
                                    IamError.builder()
                                        .code("code")
                                        .title("title")
                                        .detail("detail")
                                        .meta(
                                            IamError.Meta.builder()
                                                .addDeniedRoleId(
                                                    "182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e"
                                                )
                                                .url("https://example.com")
                                                .build()
                                        )
                                        .source(
                                            IamError.Source.builder()
                                                .pointer("pointer")
                                                .value(JsonValue.from(mapOf<String, Any>()))
                                                .build()
                                        )
                                        .build()
                                )
                                .build()
                        )
                        .success(true)
                        .template("template")
                        .build()
                )
                .addError(
                    IamError.builder()
                        .code("code")
                        .title("title")
                        .detail("detail")
                        .meta(
                            IamError.Meta.builder()
                                .addDeniedRoleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                .url("https://example.com")
                                .build()
                        )
                        .source(
                            IamError.Source.builder()
                                .pointer("pointer")
                                .value(JsonValue.from(mapOf<String, Any>()))
                                .build()
                        )
                        .build()
                )
                .build()

        val roundtrippedActionApplyTemplateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(actionApplyTemplateResponse),
                jacksonTypeRef<ActionApplyTemplateResponse>(),
            )

        assertThat(roundtrippedActionApplyTemplateResponse).isEqualTo(actionApplyTemplateResponse)
    }
}
