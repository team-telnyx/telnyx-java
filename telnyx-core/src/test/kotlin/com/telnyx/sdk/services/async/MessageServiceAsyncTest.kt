// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.models.messages.MessageSendGroupMmsParams
import com.telnyx.sdk.models.messages.MessageSendLongCodeParams
import com.telnyx.sdk.models.messages.MessageSendNumberPoolParams
import com.telnyx.sdk.models.messages.MessageSendParams
import com.telnyx.sdk.models.messages.MessageSendShortCodeParams
import com.telnyx.sdk.models.messages.MessageSendWithAlphanumericSenderParams
import com.telnyx.sdk.models.messages.MessageWhatsappParams
import com.telnyx.sdk.models.messages.WhatsappContact
import com.telnyx.sdk.models.messages.WhatsappInteractive
import com.telnyx.sdk.models.messages.WhatsappLocation
import com.telnyx.sdk.models.messages.WhatsappMedia
import com.telnyx.sdk.models.messages.WhatsappMessageContent
import com.telnyx.sdk.models.messages.WhatsappReaction
import java.time.OffsetDateTime
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class MessageServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val messageServiceAsync = client.messages()

        val messageFuture = messageServiceAsync.retrieve("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        val message = messageFuture.get()
        message.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun cancelScheduled() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val messageServiceAsync = client.messages()

        val responseFuture =
            messageServiceAsync.cancelScheduled("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveGroupMessages() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val messageServiceAsync = client.messages()

        val responseFuture =
            messageServiceAsync.retrieveGroupMessages("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun send() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val messageServiceAsync = client.messages()

        val responseFuture =
            messageServiceAsync.send(
                MessageSendParams.builder()
                    .idempotencyKey("8e03978e-40d5-43e8-bc93-6894a57f9326")
                    .to("+18445550001")
                    .autoDetect(true)
                    .encoding(MessageSendParams.Encoding.AUTO)
                    .from("+18445550001")
                    .addMediaUrl("http://example.com")
                    .messagingProfileId("abc85f64-5717-4562-b3fc-2c9600000000")
                    .sendAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .subject("From Telnyx!")
                    .addTag("string")
                    .text("Hello, World!")
                    .type(MessageSendParams.Type.MMS)
                    .useProfileWebhooks(true)
                    .validityPeriodSecs(0.0)
                    .webhookFailoverUrl("https://backup.example.com/hooks")
                    .webhookUrl("http://example.com/webhooks")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun sendGroupMms() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val messageServiceAsync = client.messages()

        val responseFuture =
            messageServiceAsync.sendGroupMms(
                MessageSendGroupMmsParams.builder()
                    .idempotencyKey("8e03978e-40d5-43e8-bc93-6894a57f9326")
                    .from("+13125551234")
                    .addTo("+18655551234")
                    .addTo("+14155551234")
                    .addMediaUrl("http://example.com")
                    .subject("From Telnyx!")
                    .addTag("string")
                    .text("Hello, World!")
                    .useProfileWebhooks(true)
                    .validityPeriodSecs(0.0)
                    .webhookFailoverUrl("https://backup.example.com/hooks")
                    .webhookUrl("http://example.com/webhooks")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun sendLongCode() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val messageServiceAsync = client.messages()

        val responseFuture =
            messageServiceAsync.sendLongCode(
                MessageSendLongCodeParams.builder()
                    .idempotencyKey("8e03978e-40d5-43e8-bc93-6894a57f9326")
                    .from("+18445550001")
                    .to("+13125550002")
                    .autoDetect(true)
                    .encoding(MessageSendLongCodeParams.Encoding.AUTO)
                    .addMediaUrl("http://example.com")
                    .subject("From Telnyx!")
                    .addTag("string")
                    .text("Hello, World!")
                    .type(MessageSendLongCodeParams.Type.MMS)
                    .useProfileWebhooks(true)
                    .validityPeriodSecs(0.0)
                    .webhookFailoverUrl("https://backup.example.com/hooks")
                    .webhookUrl("http://example.com/webhooks")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun sendNumberPool() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val messageServiceAsync = client.messages()

        val responseFuture =
            messageServiceAsync.sendNumberPool(
                MessageSendNumberPoolParams.builder()
                    .idempotencyKey("8e03978e-40d5-43e8-bc93-6894a57f9326")
                    .messagingProfileId("abc85f64-5717-4562-b3fc-2c9600000000")
                    .to("+13125550002")
                    .autoDetect(true)
                    .encoding(MessageSendNumberPoolParams.Encoding.AUTO)
                    .addMediaUrl("http://example.com")
                    .subject("From Telnyx!")
                    .addTag("string")
                    .text("Hello, World!")
                    .type(MessageSendNumberPoolParams.Type.MMS)
                    .useProfileWebhooks(true)
                    .validityPeriodSecs(0.0)
                    .webhookFailoverUrl("https://backup.example.com/hooks")
                    .webhookUrl("http://example.com/webhooks")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun sendShortCode() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val messageServiceAsync = client.messages()

        val responseFuture =
            messageServiceAsync.sendShortCode(
                MessageSendShortCodeParams.builder()
                    .idempotencyKey("8e03978e-40d5-43e8-bc93-6894a57f9326")
                    .from("+18445550001")
                    .to("+18445550001")
                    .autoDetect(true)
                    .encoding(MessageSendShortCodeParams.Encoding.AUTO)
                    .addMediaUrl("http://example.com")
                    .subject("From Telnyx!")
                    .addTag("string")
                    .text("Hello, World!")
                    .type(MessageSendShortCodeParams.Type.MMS)
                    .useProfileWebhooks(true)
                    .validityPeriodSecs(0.0)
                    .webhookFailoverUrl("https://backup.example.com/hooks")
                    .webhookUrl("http://example.com/webhooks")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun sendWithAlphanumericSender() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val messageServiceAsync = client.messages()

        val responseFuture =
            messageServiceAsync.sendWithAlphanumericSender(
                MessageSendWithAlphanumericSenderParams.builder()
                    .idempotencyKey("8e03978e-40d5-43e8-bc93-6894a57f9326")
                    .from("MyCompany")
                    .messagingProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .text("text")
                    .to("+E.164")
                    .addTag("string")
                    .useProfileWebhooks(true)
                    .validityPeriodSecs(0.0)
                    .webhookFailoverUrl("webhook_failover_url")
                    .webhookUrl("webhook_url")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun whatsapp() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val messageServiceAsync = client.messages()

        val responseFuture =
            messageServiceAsync.whatsapp(
                MessageWhatsappParams.builder()
                    .idempotencyKey("8e03978e-40d5-43e8-bc93-6894a57f9326")
                    .from("+13125551234")
                    .to("+13125551234")
                    .whatsappMessage(
                        WhatsappMessageContent.builder()
                            .audio(
                                WhatsappMedia.builder()
                                    .caption("caption")
                                    .filename("filename")
                                    .link("http://example.com/media.jpg")
                                    .voice(true)
                                    .build()
                            )
                            .bizOpaqueCallbackData("biz_opaque_callback_data")
                            .addContact(
                                WhatsappContact.builder()
                                    .addAddress(
                                        WhatsappContact.Address.builder()
                                            .city("city")
                                            .country("country")
                                            .countryCode("country_code")
                                            .state("state")
                                            .street("street")
                                            .type("type")
                                            .zip("zip")
                                            .build()
                                    )
                                    .birthday("birthday")
                                    .addEmail(
                                        WhatsappContact.Email.builder()
                                            .email("email")
                                            .type("type")
                                            .build()
                                    )
                                    .name(
                                        WhatsappContact.Name.builder()
                                            .formattedName("formatted_name")
                                            .firstName("first_name")
                                            .lastName("last_name")
                                            .middleName("middle_name")
                                            .prefix("prefix")
                                            .suffix("suffix")
                                            .build()
                                    )
                                    .org(
                                        WhatsappContact.Org.builder()
                                            .company("company")
                                            .department("department")
                                            .title("title")
                                            .build()
                                    )
                                    .addPhone(
                                        WhatsappContact.Phone.builder()
                                            .phone("phone")
                                            .type("type")
                                            .waId("wa_id")
                                            .build()
                                    )
                                    .addUrl(
                                        WhatsappContact.Url.builder()
                                            .type("type")
                                            .url("url")
                                            .build()
                                    )
                                    .build()
                            )
                            .document(
                                WhatsappMedia.builder()
                                    .caption("caption")
                                    .filename("filename")
                                    .link("http://example.com/media.jpg")
                                    .voice(true)
                                    .build()
                            )
                            .image(
                                WhatsappMedia.builder()
                                    .caption("caption")
                                    .filename("filename")
                                    .link("http://example.com/media.jpg")
                                    .voice(true)
                                    .build()
                            )
                            .interactive(
                                WhatsappInteractive.builder()
                                    .action(
                                        WhatsappInteractive.Action.builder()
                                            .button("button")
                                            .addButton(
                                                WhatsappInteractive.Action.Button.builder()
                                                    .reply(
                                                        WhatsappInteractive.Action.Button.Reply
                                                            .builder()
                                                            .id("id")
                                                            .title("title")
                                                            .build()
                                                    )
                                                    .type(
                                                        WhatsappInteractive.Action.Button.Type.REPLY
                                                    )
                                                    .build()
                                            )
                                            .addCard(
                                                WhatsappInteractive.Action.Card.builder()
                                                    .action(
                                                        WhatsappInteractive.Action.Card.CardAction
                                                            .builder()
                                                            .catalogId("catalog_id")
                                                            .productRetailerId(
                                                                "product_retailer_id"
                                                            )
                                                            .build()
                                                    )
                                                    .body(
                                                        WhatsappInteractive.Action.Card.CardBody
                                                            .builder()
                                                            .text("text")
                                                            .build()
                                                    )
                                                    .cardIndex(0L)
                                                    .header(
                                                        WhatsappInteractive.Action.Card.Header
                                                            .builder()
                                                            .image(
                                                                WhatsappMedia.builder()
                                                                    .caption("caption")
                                                                    .filename("filename")
                                                                    .link(
                                                                        "http://example.com/media.jpg"
                                                                    )
                                                                    .voice(true)
                                                                    .build()
                                                            )
                                                            .type(
                                                                WhatsappInteractive.Action.Card
                                                                    .Header
                                                                    .Type
                                                                    .IMAGE
                                                            )
                                                            .video(
                                                                WhatsappMedia.builder()
                                                                    .caption("caption")
                                                                    .filename("filename")
                                                                    .link(
                                                                        "http://example.com/media.jpg"
                                                                    )
                                                                    .voice(true)
                                                                    .build()
                                                            )
                                                            .build()
                                                    )
                                                    .type(
                                                        WhatsappInteractive.Action.Card.Type.CTA_URL
                                                    )
                                                    .build()
                                            )
                                            .catalogId("catalog_id")
                                            .mode("mode")
                                            .name("name")
                                            .parameters(
                                                WhatsappInteractive.Action.Parameters.builder()
                                                    .displayText("display_text")
                                                    .flowAction(
                                                        WhatsappInteractive.Action.Parameters
                                                            .FlowAction
                                                            .NAVIGATE
                                                    )
                                                    .flowActionPayload(
                                                        WhatsappInteractive.Action.Parameters
                                                            .FlowActionPayload
                                                            .builder()
                                                            .data(
                                                                WhatsappInteractive.Action
                                                                    .Parameters
                                                                    .FlowActionPayload
                                                                    .Data
                                                                    .builder()
                                                                    .putAdditionalProperty(
                                                                        "foo",
                                                                        JsonValue.from("bar"),
                                                                    )
                                                                    .build()
                                                            )
                                                            .screen("screen")
                                                            .build()
                                                    )
                                                    .flowCta("flow_cta")
                                                    .flowId("flow_id")
                                                    .flowMessageVersion("flow_message_version")
                                                    .flowName("flow_name")
                                                    .flowToken("flow_token")
                                                    .mode(
                                                        WhatsappInteractive.Action.Parameters.Mode
                                                            .DRAFT
                                                    )
                                                    .url("url")
                                                    .build()
                                            )
                                            .productRetailerId("product_retailer_id")
                                            .addSection(
                                                WhatsappInteractive.Action.Section.builder()
                                                    .addProductItem(
                                                        WhatsappInteractive.Action.Section
                                                            .ProductItem
                                                            .builder()
                                                            .productRetailerId(
                                                                "product_retailer_id"
                                                            )
                                                            .build()
                                                    )
                                                    .addRow(
                                                        WhatsappInteractive.Action.Section.Row
                                                            .builder()
                                                            .id("id")
                                                            .description("description")
                                                            .title("title")
                                                            .build()
                                                    )
                                                    .title("title")
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .body(
                                        WhatsappInteractive.InteractiveBody.builder()
                                            .text("text")
                                            .build()
                                    )
                                    .footer(
                                        WhatsappInteractive.Footer.builder().text("text").build()
                                    )
                                    .header(
                                        WhatsappInteractive.Header.builder()
                                            .type(WhatsappInteractive.Header.Type.DOCUMENT)
                                            .document(
                                                WhatsappMedia.builder()
                                                    .caption("caption")
                                                    .filename("filename")
                                                    .link("http://example.com/media.jpg")
                                                    .voice(true)
                                                    .build()
                                            )
                                            .image(
                                                WhatsappMedia.builder()
                                                    .caption("caption")
                                                    .filename("filename")
                                                    .link("http://example.com/media.jpg")
                                                    .voice(true)
                                                    .build()
                                            )
                                            .subText("sub_text")
                                            .text("text")
                                            .video(
                                                WhatsappMedia.builder()
                                                    .caption("caption")
                                                    .filename("filename")
                                                    .link("http://example.com/media.jpg")
                                                    .voice(true)
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .type(WhatsappInteractive.Type.CTA_URL)
                                    .build()
                            )
                            .location(
                                WhatsappLocation.builder()
                                    .address("address")
                                    .latitude("latitude")
                                    .longitude("longitude")
                                    .name("name")
                                    .build()
                            )
                            .reaction(
                                WhatsappReaction.builder()
                                    .emoji("emoji")
                                    .messageId("message_id")
                                    .build()
                            )
                            .sticker(
                                WhatsappMedia.builder()
                                    .caption("caption")
                                    .filename("filename")
                                    .link("http://example.com/media.jpg")
                                    .voice(true)
                                    .build()
                            )
                            .template(
                                WhatsappMessageContent.Template.builder()
                                    .addComponent(
                                        WhatsappMessageContent.Template.Component.builder()
                                            .index(0L)
                                            .addParameter(
                                                WhatsappMessageContent.Template.Component.Parameter
                                                    .builder()
                                                    .action(
                                                        WhatsappMessageContent.Template.Component
                                                            .Parameter
                                                            .Action
                                                            .builder()
                                                            .flowActionData(
                                                                WhatsappMessageContent.Template
                                                                    .Component
                                                                    .Parameter
                                                                    .Action
                                                                    .FlowActionData
                                                                    .builder()
                                                                    .putAdditionalProperty(
                                                                        "foo",
                                                                        JsonValue.from("bar"),
                                                                    )
                                                                    .build()
                                                            )
                                                            .flowToken("flow_token")
                                                            .build()
                                                    )
                                                    .text("text")
                                                    .type(
                                                        WhatsappMessageContent.Template.Component
                                                            .Parameter
                                                            .Type
                                                            .TEXT
                                                    )
                                                    .build()
                                            )
                                            .subType(
                                                WhatsappMessageContent.Template.Component.SubType
                                                    .QUICK_REPLY
                                            )
                                            .type(
                                                WhatsappMessageContent.Template.Component.Type
                                                    .HEADER
                                            )
                                            .build()
                                    )
                                    .language(
                                        WhatsappMessageContent.Template.Language.builder()
                                            .code("en_US")
                                            .policy("deterministic")
                                            .build()
                                    )
                                    .name("order_confirmation")
                                    .templateId("019cd44b-3a1c-781b-956e-bd33e9fd2ac6")
                                    .build()
                            )
                            .text(
                                WhatsappMessageContent.Text.builder()
                                    .body("Hello from Telnyx!")
                                    .previewUrl(true)
                                    .build()
                            )
                            .type(WhatsappMessageContent.Type.AUDIO)
                            .video(
                                WhatsappMedia.builder()
                                    .caption("caption")
                                    .filename("filename")
                                    .link("http://example.com/media.jpg")
                                    .voice(true)
                                    .build()
                            )
                            .build()
                    )
                    .messagingProfileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .type(MessageWhatsappParams.Type.WHATSAPP)
                    .webhookFailoverUrl("webhook_failover_url")
                    .webhookUrl("webhook_url")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
