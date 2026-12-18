# BrowserSessions

Methods:

- <code title="post /browser_sessions">client.browserSessions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/BrowserSessionService.kt">create</a>(params)</code>
- <code title="get /browser_sessions/{id}">client.browserSessions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/BrowserSessionService.kt">retrieve</a>(params)</code>
- <code title="get /browser_sessions">client.browserSessions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/BrowserSessionService.kt">list</a>(params)</code>
- <code title="delete /browser_sessions/{id}">client.browserSessions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/BrowserSessionService.kt">delete</a>(params)</code>
- <code title="get /browser_sessions/{id}/artifacts/{artifactId}">client.browserSessions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/BrowserSessionService.kt">retrieveArtifact</a>(params)</code>

## Actions

Methods:

- <code title="post /browser_sessions/{id}/actions">client.browserSessions().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/browsersessions/ActionService.kt">create</a>(params)</code>
- <code title="get /browser_sessions/{id}/actions/{actionId}">client.browserSessions().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/browsersessions/ActionService.kt">retrieve</a>(params)</code>

# Legacy

## Reporting

### BatchDetailRecords

#### Messaging

Methods:

- <code title="post /legacy/reporting/batch_detail_records/messaging">client.legacy().reporting().batchDetailRecords().messaging().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/legacy/reporting/batchdetailrecords/MessagingService.kt">create</a>(params)</code>
- <code title="get /legacy/reporting/batch_detail_records/messaging/{id}">client.legacy().reporting().batchDetailRecords().messaging().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/legacy/reporting/batchdetailrecords/MessagingService.kt">retrieve</a>(params)</code>
- <code title="get /legacy/reporting/batch_detail_records/messaging">client.legacy().reporting().batchDetailRecords().messaging().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/legacy/reporting/batchdetailrecords/MessagingService.kt">list</a>(params)</code>
- <code title="delete /legacy/reporting/batch_detail_records/messaging/{id}">client.legacy().reporting().batchDetailRecords().messaging().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/legacy/reporting/batchdetailrecords/MessagingService.kt">delete</a>(params)</code>

#### SpeechToText

Methods:

- <code title="post /legacy/reporting/batch_detail_records/speech_to_text">client.legacy().reporting().batchDetailRecords().speechToText().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/legacy/reporting/batchdetailrecords/SpeechToTextService.kt">create</a>(params)</code>
- <code title="get /legacy/reporting/batch_detail_records/speech_to_text/{id}">client.legacy().reporting().batchDetailRecords().speechToText().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/legacy/reporting/batchdetailrecords/SpeechToTextService.kt">retrieve</a>(params)</code>
- <code title="get /legacy/reporting/batch_detail_records/speech_to_text">client.legacy().reporting().batchDetailRecords().speechToText().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/legacy/reporting/batchdetailrecords/SpeechToTextService.kt">list</a>(params)</code>
- <code title="delete /legacy/reporting/batch_detail_records/speech_to_text/{id}">client.legacy().reporting().batchDetailRecords().speechToText().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/legacy/reporting/batchdetailrecords/SpeechToTextService.kt">delete</a>(params)</code>

#### Voice

Methods:

- <code title="post /legacy/reporting/batch_detail_records/voice">client.legacy().reporting().batchDetailRecords().voice().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/legacy/reporting/batchdetailrecords/VoiceService.kt">create</a>(params)</code>
- <code title="get /legacy/reporting/batch_detail_records/voice/{id}">client.legacy().reporting().batchDetailRecords().voice().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/legacy/reporting/batchdetailrecords/VoiceService.kt">retrieve</a>(params)</code>
- <code title="get /legacy/reporting/batch_detail_records/voice">client.legacy().reporting().batchDetailRecords().voice().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/legacy/reporting/batchdetailrecords/VoiceService.kt">list</a>(params)</code>
- <code title="delete /legacy/reporting/batch_detail_records/voice/{id}">client.legacy().reporting().batchDetailRecords().voice().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/legacy/reporting/batchdetailrecords/VoiceService.kt">delete</a>(params)</code>
- <code title="get /legacy/reporting/batch_detail_records/voice/fields">client.legacy().reporting().batchDetailRecords().voice().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/legacy/reporting/batchdetailrecords/VoiceService.kt">retrieveFields</a>()</code>

### UsageReports

Methods:

- <code title="get /legacy/reporting/usage_reports/speech_to_text">client.legacy().reporting().usageReports().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/legacy/reporting/UsageReportService.kt">retrieveSpeechToText</a>(params)</code>

#### Messaging

Methods:

- <code title="post /legacy/reporting/usage_reports/messaging">client.legacy().reporting().usageReports().messaging().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/legacy/reporting/usagereports/MessagingService.kt">create</a>(params)</code>
- <code title="get /legacy/reporting/usage_reports/messaging/{id}">client.legacy().reporting().usageReports().messaging().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/legacy/reporting/usagereports/MessagingService.kt">retrieve</a>(params)</code>
- <code title="get /legacy/reporting/usage_reports/messaging">client.legacy().reporting().usageReports().messaging().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/legacy/reporting/usagereports/MessagingService.kt">list</a>(params)</code>
- <code title="delete /legacy/reporting/usage_reports/messaging/{id}">client.legacy().reporting().usageReports().messaging().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/legacy/reporting/usagereports/MessagingService.kt">delete</a>(params)</code>

#### NumberLookup

Methods:

- <code title="post /legacy/reporting/usage_reports/number_lookup">client.legacy().reporting().usageReports().numberLookup().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/legacy/reporting/usagereports/NumberLookupService.kt">create</a>(params)</code>
- <code title="get /legacy/reporting/usage_reports/number_lookup/{id}">client.legacy().reporting().usageReports().numberLookup().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/legacy/reporting/usagereports/NumberLookupService.kt">retrieve</a>(params)</code>
- <code title="get /legacy/reporting/usage_reports/number_lookup">client.legacy().reporting().usageReports().numberLookup().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/legacy/reporting/usagereports/NumberLookupService.kt">list</a>(params)</code>
- <code title="delete /legacy/reporting/usage_reports/number_lookup/{id}">client.legacy().reporting().usageReports().numberLookup().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/legacy/reporting/usagereports/NumberLookupService.kt">delete</a>(params)</code>

#### Voice

Methods:

- <code title="post /legacy/reporting/usage_reports/voice">client.legacy().reporting().usageReports().voice().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/legacy/reporting/usagereports/VoiceService.kt">create</a>(params)</code>
- <code title="get /legacy/reporting/usage_reports/voice/{id}">client.legacy().reporting().usageReports().voice().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/legacy/reporting/usagereports/VoiceService.kt">retrieve</a>(params)</code>
- <code title="get /legacy/reporting/usage_reports/voice">client.legacy().reporting().usageReports().voice().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/legacy/reporting/usagereports/VoiceService.kt">list</a>(params)</code>
- <code title="delete /legacy/reporting/usage_reports/voice/{id}">client.legacy().reporting().usageReports().voice().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/legacy/reporting/usagereports/VoiceService.kt">delete</a>(params)</code>

# OAuth

Methods:

- <code title="get /oauth/consent/{consent_token}">client.oauth().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/OAuthService.kt">retrieve</a>(params)</code>
- <code title="post /oauth/grants">client.oauth().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/OAuthService.kt">grants</a>(params)</code>
- <code title="post /oauth/introspect">client.oauth().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/OAuthService.kt">introspect</a>(params)</code>
- <code title="post /oauth/register">client.oauth().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/OAuthService.kt">register</a>(params)</code>
- <code title="get /oauth/authorize">client.oauth().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/OAuthService.kt">retrieveAuthorize</a>(params)</code>
- <code title="get /oauth/jwks">client.oauth().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/OAuthService.kt">retrieveJwks</a>()</code>
- <code title="post /oauth/token">client.oauth().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/OAuthService.kt">token</a>(params)</code>

# OAuthClients

Methods:

- <code title="post /oauth_clients">client.oauthClients().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/OAuthClientService.kt">create</a>(params)</code>
- <code title="get /oauth_clients/{id}">client.oauthClients().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/OAuthClientService.kt">retrieve</a>(params)</code>
- <code title="patch /oauth_clients/{id}">client.oauthClients().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/OAuthClientService.kt">update</a>(params)</code>
- <code title="get /oauth_clients">client.oauthClients().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/OAuthClientService.kt">list</a>(params)</code>
- <code title="delete /oauth_clients/{id}">client.oauthClients().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/OAuthClientService.kt">delete</a>(params)</code>

# OAuthGrants

Methods:

- <code title="get /oauth_grants/{id}">client.oauthGrants().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/OAuthGrantService.kt">retrieve</a>(params)</code>
- <code title="get /oauth_grants">client.oauthGrants().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/OAuthGrantService.kt">list</a>(params)</code>
- <code title="delete /oauth_grants/{id}">client.oauthGrants().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/OAuthGrantService.kt">delete</a>(params)</code>

# AccessIpAddress

Methods:

- <code title="post /access_ip_address">client.accessIpAddress().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AccessIpAddressService.kt">create</a>(params)</code>
- <code title="get /access_ip_address/{access_ip_address_id}">client.accessIpAddress().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AccessIpAddressService.kt">retrieve</a>(params)</code>
- <code title="get /access_ip_address">client.accessIpAddress().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AccessIpAddressService.kt">list</a>(params)</code>
- <code title="delete /access_ip_address/{access_ip_address_id}">client.accessIpAddress().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AccessIpAddressService.kt">delete</a>(params)</code>

# AccessIpRanges

Methods:

- <code title="post /access_ip_ranges">client.accessIpRanges().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AccessIpRangeService.kt">create</a>(params)</code>
- <code title="get /access_ip_ranges">client.accessIpRanges().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AccessIpRangeService.kt">list</a>(params)</code>
- <code title="delete /access_ip_ranges/{access_ip_range_id}">client.accessIpRanges().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AccessIpRangeService.kt">delete</a>(params)</code>

# Actions

## Purchase

Methods:

- <code title="post /actions/purchase/esims">client.actions().purchase().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/actions/PurchaseService.kt">create</a>(params)</code>

## Register

Methods:

- <code title="post /actions/register/sim_cards">client.actions().register().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/actions/RegisterService.kt">create</a>(params)</code>

# Addresses

Methods:

- <code title="post /addresses">client.addresses().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AddressService.kt">create</a>(params)</code>
- <code title="get /addresses/{id}">client.addresses().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AddressService.kt">retrieve</a>(params)</code>
- <code title="get /addresses">client.addresses().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AddressService.kt">list</a>(params)</code>
- <code title="delete /addresses/{id}">client.addresses().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AddressService.kt">delete</a>(params)</code>

## Actions

Methods:

- <code title="post /addresses/{id}/actions/accept_suggestions">client.addresses().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/addresses/ActionService.kt">acceptSuggestions</a>(params)</code>
- <code title="post /addresses/actions/validate">client.addresses().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/addresses/ActionService.kt">validate</a>(params)</code>

# AdvancedOrders

Methods:

- <code title="post /advanced_orders">client.advancedOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AdvancedOrderService.kt">create</a>(params)</code>
- <code title="get /advanced_orders/{order_id}">client.advancedOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AdvancedOrderService.kt">retrieve</a>(params)</code>
- <code title="get /advanced_orders">client.advancedOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AdvancedOrderService.kt">list</a>()</code>
- <code title="patch /advanced_orders/{advanced-order-id}/requirement_group">client.advancedOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AdvancedOrderService.kt">updateRequirementGroup</a>(params)</code>

# Ai

Methods:

- <code title="get /ai/conversation_histories">client.ai().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AiService.kt">retrieveConversationHistories</a>(params)</code>
- <code title="get /ai/sandbox-access">client.ai().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AiService.kt">retrieveSandboxAccess</a>()</code>
- <code title="get /ai/sandbox-gpu-types">client.ai().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AiService.kt">retrieveSandboxGpuTypes</a>(params)</code>
- <code title="post /ai/summarize">client.ai().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AiService.kt">summarize</a>(params)</code>

## Assistants

Methods:

- <code title="post /ai/assistants">client.ai().assistants().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/AssistantService.kt">create</a>(params)</code>
- <code title="get /ai/assistants/{assistant_id}">client.ai().assistants().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/AssistantService.kt">retrieve</a>(params)</code>
- <code title="post /ai/assistants/{assistant_id}">client.ai().assistants().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/AssistantService.kt">update</a>(params)</code>
- <code title="get /ai/assistants">client.ai().assistants().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/AssistantService.kt">list</a>()</code>
- <code title="delete /ai/assistants/{assistant_id}">client.ai().assistants().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/AssistantService.kt">delete</a>(params)</code>
- <code title="post /ai/assistants/{assistant_id}/chat">client.ai().assistants().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/AssistantService.kt">chat</a>(params)</code>
- <code title="post /ai/assistants/{assistant_id}/clone">client.ai().assistants().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/AssistantService.kt">clone</a>(params)</code>
- <code title="get /ai/assistants/{assistant_id}/texml">client.ai().assistants().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/AssistantService.kt">getTexml</a>(params)</code>
- <code title="post /ai/assistants/import">client.ai().assistants().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/AssistantService.kt">imports</a>(params)</code>
- <code title="post /ai/assistants/{assistant_id}/restore">client.ai().assistants().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/AssistantService.kt">restore</a>(params)</code>
- <code title="post /ai/assistants/{assistant_id}/chat/sms">client.ai().assistants().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/AssistantService.kt">sendSms</a>(params)</code>
- <code title="post /ai/assistants/{assistant_id}/chat/whatsapp">client.ai().assistants().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/AssistantService.kt">whatsapp</a>(params)</code>

### Tests

Methods:

- <code title="post /ai/assistants/tests">client.ai().assistants().tests().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/TestService.kt">create</a>(params)</code>
- <code title="get /ai/assistants/tests/{test_id}">client.ai().assistants().tests().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/TestService.kt">retrieve</a>(params)</code>
- <code title="put /ai/assistants/tests/{test_id}">client.ai().assistants().tests().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/TestService.kt">update</a>(params)</code>
- <code title="get /ai/assistants/tests">client.ai().assistants().tests().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/TestService.kt">list</a>(params)</code>
- <code title="delete /ai/assistants/tests/{test_id}">client.ai().assistants().tests().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/TestService.kt">delete</a>(params)</code>

#### TestSuites

Methods:

- <code title="get /ai/assistants/tests/test-suites">client.ai().assistants().tests().testSuites().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/tests/TestSuiteService.kt">list</a>()</code>

##### Runs

Methods:

- <code title="get /ai/assistants/tests/test-suites/{suite_name}/runs">client.ai().assistants().tests().testSuites().runs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/tests/testsuites/RunService.kt">list</a>(params)</code>
- <code title="post /ai/assistants/tests/test-suites/{suite_name}/runs">client.ai().assistants().tests().testSuites().runs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/tests/testsuites/RunService.kt">trigger</a>(params)</code>

#### Runs

Methods:

- <code title="get /ai/assistants/tests/{test_id}/runs/{run_id}">client.ai().assistants().tests().runs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/tests/RunService.kt">retrieve</a>(params)</code>
- <code title="get /ai/assistants/tests/{test_id}/runs">client.ai().assistants().tests().runs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/tests/RunService.kt">list</a>(params)</code>
- <code title="post /ai/assistants/tests/{test_id}/runs">client.ai().assistants().tests().runs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/tests/RunService.kt">trigger</a>(params)</code>

### CanaryDeploys

Methods:

- <code title="post /ai/assistants/{assistant_id}/canary-deploys">client.ai().assistants().canaryDeploys().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/CanaryDeployService.kt">create</a>(params)</code>
- <code title="get /ai/assistants/{assistant_id}/canary-deploys">client.ai().assistants().canaryDeploys().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/CanaryDeployService.kt">retrieve</a>(params)</code>
- <code title="put /ai/assistants/{assistant_id}/canary-deploys">client.ai().assistants().canaryDeploys().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/CanaryDeployService.kt">update</a>(params)</code>
- <code title="delete /ai/assistants/{assistant_id}/canary-deploys">client.ai().assistants().canaryDeploys().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/CanaryDeployService.kt">delete</a>(params)</code>

### ScheduledEvents

Methods:

- <code title="post /ai/assistants/{assistant_id}/scheduled_events">client.ai().assistants().scheduledEvents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/ScheduledEventService.kt">create</a>(params)</code>
- <code title="get /ai/assistants/{assistant_id}/scheduled_events/{event_id}">client.ai().assistants().scheduledEvents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/ScheduledEventService.kt">retrieve</a>(params)</code>
- <code title="get /ai/assistants/{assistant_id}/scheduled_events">client.ai().assistants().scheduledEvents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/ScheduledEventService.kt">list</a>(params)</code>
- <code title="delete /ai/assistants/{assistant_id}/scheduled_events/{event_id}">client.ai().assistants().scheduledEvents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/ScheduledEventService.kt">delete</a>(params)</code>

### Tools

Methods:

- <code title="put /ai/assistants/{assistant_id}/tools/{tool_id}">client.ai().assistants().tools().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/ToolService.kt">add</a>(params)</code>
- <code title="delete /ai/assistants/{assistant_id}/tools/{tool_id}">client.ai().assistants().tools().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/ToolService.kt">remove</a>(params)</code>
- <code title="post /ai/assistants/{assistant_id}/tools/{tool_id}/test">client.ai().assistants().tools().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/ToolService.kt">test</a>(params)</code>

### Versions

Methods:

- <code title="get /ai/assistants/{assistant_id}/versions/{version_id}">client.ai().assistants().versions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/VersionService.kt">retrieve</a>(params)</code>
- <code title="post /ai/assistants/{assistant_id}/versions/{version_id}">client.ai().assistants().versions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/VersionService.kt">update</a>(params)</code>
- <code title="get /ai/assistants/{assistant_id}/versions">client.ai().assistants().versions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/VersionService.kt">list</a>(params)</code>
- <code title="delete /ai/assistants/{assistant_id}/versions/{version_id}">client.ai().assistants().versions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/VersionService.kt">delete</a>(params)</code>
- <code title="post /ai/assistants/{assistant_id}/versions/{version_id}/promote">client.ai().assistants().versions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/VersionService.kt">promote</a>(params)</code>

### Tags

Methods:

- <code title="get /ai/assistants/tags">client.ai().assistants().tags().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/TagService.kt">list</a>()</code>
- <code title="post /ai/assistants/{assistant_id}/tags">client.ai().assistants().tags().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/TagService.kt">add</a>(params)</code>
- <code title="delete /ai/assistants/{assistant_id}/tags/{tag}">client.ai().assistants().tags().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/TagService.kt">remove</a>(params)</code>

### Instructions

Methods:

- <code title="post /ai/assistants/{assistant_id}/instructions/enhance">client.ai().assistants().instructions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/InstructionService.kt">enhance</a>(params)</code>

### Deleted

Methods:

- <code title="get /ai/assistants/deleted">client.ai().assistants().deleted().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/DeletedService.kt">list</a>(params)</code>
- <code title="get /ai/assistants/{assistant_id}/deleted">client.ai().assistants().deleted().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/assistants/DeletedService.kt">get</a>(params)</code>

## Audio

Methods:

- <code title="post /ai/audio/transcriptions">client.ai().audio().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/AudioService.kt">transcribe</a>(params)</code>

## Clusters

Methods:

- <code title="get /ai/clusters/{task_id}">client.ai().clusters().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/ClusterService.kt">retrieve</a>(params)</code>
- <code title="get /ai/clusters">client.ai().clusters().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/ClusterService.kt">list</a>(params)</code>
- <code title="delete /ai/clusters/{task_id}">client.ai().clusters().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/ClusterService.kt">delete</a>(params)</code>
- <code title="post /ai/clusters">client.ai().clusters().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/ClusterService.kt">compute</a>(params)</code>
- <code title="get /ai/clusters/{task_id}/graph">client.ai().clusters().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/ClusterService.kt">fetchGraph</a>(params)</code>

## Collections

Methods:

- <code title="post /ai/collections">client.ai().collections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/CollectionService.kt">create</a>(params)</code>
- <code title="get /ai/collections/slug/{slug}">client.ai().collections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/CollectionService.kt">retrieve</a>(params)</code>
- <code title="patch /ai/collections/{uuid}">client.ai().collections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/CollectionService.kt">update</a>(params)</code>
- <code title="get /ai/collections">client.ai().collections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/CollectionService.kt">list</a>(params)</code>
- <code title="delete /ai/collections/{uuid}">client.ai().collections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/CollectionService.kt">delete</a>(params)</code>
- <code title="get /ai/collections/{uuid}">client.ai().collections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/CollectionService.kt">retrieveById</a>(params)</code>

### Settings

Methods:

- <code title="put /ai/collections/{uuid}/settings">client.ai().collections().settings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/collections/SettingService.kt">create</a>(params)</code>
- <code title="get /ai/collections/{uuid}/settings">client.ai().collections().settings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/collections/SettingService.kt">list</a>(params)</code>
- <code title="patch /ai/collections/{uuid}/settings">client.ai().collections().settings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/collections/SettingService.kt">patchAll</a>(params)</code>

### Sources

Methods:

- <code title="post /ai/collections/{uuid}/sources">client.ai().collections().sources().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/collections/SourceService.kt">create</a>(params)</code>
- <code title="get /ai/collections/{uuid}/sources">client.ai().collections().sources().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/collections/SourceService.kt">list</a>(params)</code>
- <code title="delete /ai/collections/{uuid}/sources/{sourceId}">client.ai().collections().sources().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/collections/SourceService.kt">delete</a>(params)</code>
- <code title="put /ai/collections/{uuid}/sources">client.ai().collections().sources().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/collections/SourceService.kt">replace</a>(params)</code>

## Conversations

Methods:

- <code title="post /ai/conversations">client.ai().conversations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/ConversationService.kt">create</a>(params)</code>
- <code title="get /ai/conversations/{conversation_id}">client.ai().conversations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/ConversationService.kt">retrieve</a>(params)</code>
- <code title="put /ai/conversations/{conversation_id}">client.ai().conversations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/ConversationService.kt">update</a>(params)</code>
- <code title="get /ai/conversations">client.ai().conversations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/ConversationService.kt">list</a>(params)</code>
- <code title="delete /ai/conversations/{conversation_id}">client.ai().conversations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/ConversationService.kt">delete</a>(params)</code>
- <code title="post /ai/conversations/{conversation_id}/message">client.ai().conversations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/ConversationService.kt">addMessage</a>(params)</code>
- <code title="delete /ai/conversations/{conversation_id}/conversations-insights/{insight_id}">client.ai().conversations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/ConversationService.kt">deleteDelete</a>(params)</code>
- <code title="get /ai/conversations/{conversation_id}/conversations-insights">client.ai().conversations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/ConversationService.kt">retrieveConversationsInsights</a>(params)</code>

### InsightGroups

Methods:

- <code title="get /ai/conversations/insight-groups/{group_id}">client.ai().conversations().insightGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/conversations/InsightGroupService.kt">retrieve</a>(params)</code>
- <code title="put /ai/conversations/insight-groups/{group_id}">client.ai().conversations().insightGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/conversations/InsightGroupService.kt">update</a>(params)</code>
- <code title="delete /ai/conversations/insight-groups/{group_id}">client.ai().conversations().insightGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/conversations/InsightGroupService.kt">delete</a>(params)</code>
- <code title="post /ai/conversations/insight-groups">client.ai().conversations().insightGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/conversations/InsightGroupService.kt">insightGroups</a>(params)</code>
- <code title="get /ai/conversations/insight-groups">client.ai().conversations().insightGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/conversations/InsightGroupService.kt">retrieveInsightGroups</a>(params)</code>

#### Insights

Methods:

- <code title="post /ai/conversations/insight-groups/{group_id}/insights/{insight_id}/assign">client.ai().conversations().insightGroups().insights().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/conversations/insightgroups/InsightService.kt">assign</a>(params)</code>
- <code title="delete /ai/conversations/insight-groups/{group_id}/insights/{insight_id}/unassign">client.ai().conversations().insightGroups().insights().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/conversations/insightgroups/InsightService.kt">deleteUnassign</a>(params)</code>

### Insights

Methods:

- <code title="post /ai/conversations/insights">client.ai().conversations().insights().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/conversations/InsightService.kt">create</a>(params)</code>
- <code title="get /ai/conversations/insights/{insight_id}">client.ai().conversations().insights().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/conversations/InsightService.kt">retrieve</a>(params)</code>
- <code title="put /ai/conversations/insights/{insight_id}">client.ai().conversations().insights().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/conversations/InsightService.kt">update</a>(params)</code>
- <code title="get /ai/conversations/insights">client.ai().conversations().insights().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/conversations/InsightService.kt">list</a>(params)</code>
- <code title="delete /ai/conversations/insights/{insight_id}">client.ai().conversations().insights().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/conversations/InsightService.kt">delete</a>(params)</code>

### Messages

Methods:

- <code title="get /ai/conversations/{conversation_id}/messages">client.ai().conversations().messages().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/conversations/MessageService.kt">list</a>(params)</code>

### ConversationInsights

Methods:

- <code title="get /ai/conversations/conversation-insights/aggregates">client.ai().conversations().conversationInsights().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/conversations/ConversationInsightService.kt">retrieveAggregates</a>(params)</code>

### Quality

Methods:

- <code title="get /ai/conversations/quality">client.ai().conversations().quality().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/conversations/QualityService.kt">list</a>(params)</code>
- <code title="get /ai/conversations/{conversation_id}/quality">client.ai().conversations().quality().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/conversations/QualityService.kt">get</a>(params)</code>

## Embeddings

Methods:

- <code title="post /ai/embeddings">client.ai().embeddings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/EmbeddingService.kt">create</a>(params)</code>
- <code title="get /ai/embeddings/{task_id}">client.ai().embeddings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/EmbeddingService.kt">retrieve</a>(params)</code>
- <code title="get /ai/embeddings">client.ai().embeddings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/EmbeddingService.kt">list</a>(params)</code>
- <code title="post /ai/embeddings/similarity-search">client.ai().embeddings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/EmbeddingService.kt">similaritySearch</a>(params)</code>
- <code title="post /ai/embeddings/url">client.ai().embeddings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/EmbeddingService.kt">url</a>(params)</code>

### Buckets

Methods:

- <code title="get /ai/embeddings/buckets/{bucket_name}">client.ai().embeddings().buckets().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/embeddings/BucketService.kt">retrieve</a>(params)</code>
- <code title="get /ai/embeddings/buckets">client.ai().embeddings().buckets().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/embeddings/BucketService.kt">list</a>()</code>
- <code title="delete /ai/embeddings/buckets/{bucket_name}">client.ai().embeddings().buckets().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/embeddings/BucketService.kt">delete</a>(params)</code>

## Integrations

Methods:

- <code title="get /ai/integrations/{integration_id}">client.ai().integrations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/IntegrationService.kt">retrieve</a>(params)</code>
- <code title="get /ai/integrations">client.ai().integrations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/IntegrationService.kt">list</a>()</code>

### Connections

Methods:

- <code title="get /ai/integrations/connections/{user_connection_id}">client.ai().integrations().connections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/integrations/ConnectionService.kt">retrieve</a>(params)</code>
- <code title="get /ai/integrations/connections">client.ai().integrations().connections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/integrations/ConnectionService.kt">list</a>()</code>
- <code title="delete /ai/integrations/connections/{user_connection_id}">client.ai().integrations().connections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/integrations/ConnectionService.kt">delete</a>(params)</code>

## McpServers

Methods:

- <code title="post /ai/mcp_servers">client.ai().mcpServers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/McpServerService.kt">create</a>(params)</code>
- <code title="get /ai/mcp_servers/{mcp_server_id}">client.ai().mcpServers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/McpServerService.kt">retrieve</a>(params)</code>
- <code title="put /ai/mcp_servers/{mcp_server_id}">client.ai().mcpServers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/McpServerService.kt">update</a>(params)</code>
- <code title="get /ai/mcp_servers">client.ai().mcpServers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/McpServerService.kt">list</a>(params)</code>
- <code title="delete /ai/mcp_servers/{mcp_server_id}">client.ai().mcpServers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/McpServerService.kt">delete</a>(params)</code>

## Missions

Methods:

- <code title="post /ai/missions">client.ai().missions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/MissionService.kt">create</a>(params)</code>
- <code title="get /ai/missions/{mission_id}">client.ai().missions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/MissionService.kt">retrieve</a>(params)</code>
- <code title="get /ai/missions">client.ai().missions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/MissionService.kt">list</a>(params)</code>
- <code title="post /ai/missions/{mission_id}/clone">client.ai().missions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/MissionService.kt">cloneMission</a>(params)</code>
- <code title="delete /ai/missions/{mission_id}">client.ai().missions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/MissionService.kt">deleteMission</a>(params)</code>
- <code title="get /ai/missions/events">client.ai().missions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/MissionService.kt">listEvents</a>(params)</code>
- <code title="put /ai/missions/{mission_id}">client.ai().missions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/MissionService.kt">updateMission</a>(params)</code>

### Runs

Methods:

- <code title="post /ai/missions/{mission_id}/runs">client.ai().missions().runs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/RunService.kt">create</a>(params)</code>
- <code title="get /ai/missions/{mission_id}/runs/{run_id}">client.ai().missions().runs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/RunService.kt">retrieve</a>(params)</code>
- <code title="patch /ai/missions/{mission_id}/runs/{run_id}">client.ai().missions().runs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/RunService.kt">update</a>(params)</code>
- <code title="get /ai/missions/{mission_id}/runs">client.ai().missions().runs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/RunService.kt">list</a>(params)</code>
- <code title="post /ai/missions/{mission_id}/runs/{run_id}/cancel">client.ai().missions().runs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/RunService.kt">cancelRun</a>(params)</code>
- <code title="get /ai/missions/runs">client.ai().missions().runs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/RunService.kt">listRuns</a>(params)</code>
- <code title="post /ai/missions/{mission_id}/runs/{run_id}/pause">client.ai().missions().runs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/RunService.kt">pauseRun</a>(params)</code>
- <code title="post /ai/missions/{mission_id}/runs/{run_id}/resume">client.ai().missions().runs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/RunService.kt">resumeRun</a>(params)</code>

#### Events

Methods:

- <code title="get /ai/missions/{mission_id}/runs/{run_id}/events">client.ai().missions().runs().events().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/runs/EventService.kt">list</a>(params)</code>
- <code title="get /ai/missions/{mission_id}/runs/{run_id}/events/{event_id}">client.ai().missions().runs().events().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/runs/EventService.kt">getEventDetails</a>(params)</code>
- <code title="post /ai/missions/{mission_id}/runs/{run_id}/events">client.ai().missions().runs().events().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/runs/EventService.kt">log</a>(params)</code>

#### Plan

Methods:

- <code title="post /ai/missions/{mission_id}/runs/{run_id}/plan">client.ai().missions().runs().plan().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/runs/PlanService.kt">create</a>(params)</code>
- <code title="get /ai/missions/{mission_id}/runs/{run_id}/plan">client.ai().missions().runs().plan().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/runs/PlanService.kt">retrieve</a>(params)</code>
- <code title="post /ai/missions/{mission_id}/runs/{run_id}/plan/steps">client.ai().missions().runs().plan().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/runs/PlanService.kt">addStepsToPlan</a>(params)</code>
- <code title="get /ai/missions/{mission_id}/runs/{run_id}/plan/steps/{step_id}">client.ai().missions().runs().plan().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/runs/PlanService.kt">getStepDetails</a>(params)</code>
- <code title="patch /ai/missions/{mission_id}/runs/{run_id}/plan/steps/{step_id}">client.ai().missions().runs().plan().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/runs/PlanService.kt">updateStep</a>(params)</code>

#### TelnyxAgents

Methods:

- <code title="get /ai/missions/{mission_id}/runs/{run_id}/telnyx-agents">client.ai().missions().runs().telnyxAgents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/runs/TelnyxAgentService.kt">list</a>(params)</code>
- <code title="post /ai/missions/{mission_id}/runs/{run_id}/telnyx-agents">client.ai().missions().runs().telnyxAgents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/runs/TelnyxAgentService.kt">link</a>(params)</code>
- <code title="delete /ai/missions/{mission_id}/runs/{run_id}/telnyx-agents/{telnyx_agent_id}">client.ai().missions().runs().telnyxAgents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/runs/TelnyxAgentService.kt">unlink</a>(params)</code>

### KnowledgeBases

Methods:

- <code title="post /ai/missions/{mission_id}/knowledge-bases">client.ai().missions().knowledgeBases().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/KnowledgeBaseService.kt">createKnowledgeBase</a>(params)</code>
- <code title="delete /ai/missions/{mission_id}/knowledge-bases/{knowledge_base_id}">client.ai().missions().knowledgeBases().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/KnowledgeBaseService.kt">deleteKnowledgeBase</a>(params)</code>
- <code title="get /ai/missions/{mission_id}/knowledge-bases/{knowledge_base_id}">client.ai().missions().knowledgeBases().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/KnowledgeBaseService.kt">getKnowledgeBase</a>(params)</code>
- <code title="get /ai/missions/{mission_id}/knowledge-bases">client.ai().missions().knowledgeBases().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/KnowledgeBaseService.kt">listKnowledgeBases</a>(params)</code>
- <code title="put /ai/missions/{mission_id}/knowledge-bases/{knowledge_base_id}">client.ai().missions().knowledgeBases().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/KnowledgeBaseService.kt">updateKnowledgeBase</a>(params)</code>

### McpServers

Methods:

- <code title="post /ai/missions/{mission_id}/mcp-servers">client.ai().missions().mcpServers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/McpServerService.kt">createMcpServer</a>(params)</code>
- <code title="delete /ai/missions/{mission_id}/mcp-servers/{mcp_server_id}">client.ai().missions().mcpServers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/McpServerService.kt">deleteMcpServer</a>(params)</code>
- <code title="get /ai/missions/{mission_id}/mcp-servers/{mcp_server_id}">client.ai().missions().mcpServers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/McpServerService.kt">getMcpServer</a>(params)</code>
- <code title="get /ai/missions/{mission_id}/mcp-servers">client.ai().missions().mcpServers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/McpServerService.kt">listMcpServers</a>(params)</code>
- <code title="put /ai/missions/{mission_id}/mcp-servers/{mcp_server_id}">client.ai().missions().mcpServers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/McpServerService.kt">updateMcpServer</a>(params)</code>

### Tools

Methods:

- <code title="post /ai/missions/{mission_id}/tools">client.ai().missions().tools().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/ToolService.kt">createTool</a>(params)</code>
- <code title="delete /ai/missions/{mission_id}/tools/{tool_id}">client.ai().missions().tools().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/ToolService.kt">deleteTool</a>(params)</code>
- <code title="get /ai/missions/{mission_id}/tools/{tool_id}">client.ai().missions().tools().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/ToolService.kt">getTool</a>(params)</code>
- <code title="get /ai/missions/{mission_id}/tools">client.ai().missions().tools().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/ToolService.kt">listTools</a>(params)</code>
- <code title="put /ai/missions/{mission_id}/tools/{tool_id}">client.ai().missions().tools().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/missions/ToolService.kt">updateTool</a>(params)</code>

## OpenAI

Methods:

- <code title="post /ai/openai/responses">client.ai().openai().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/OpenAIService.kt">createResponse</a>(params)</code>
- <code title="get /ai/openai/models">client.ai().openai().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/OpenAIService.kt">listModels</a>()</code>

### Embeddings

Methods:

- <code title="post /ai/openai/embeddings">client.ai().openai().embeddings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/openai/EmbeddingService.kt">createEmbeddings</a>(params)</code>
- <code title="get /ai/openai/embeddings/models">client.ai().openai().embeddings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/openai/EmbeddingService.kt">listEmbeddingModels</a>()</code>

### Chat

Methods:

- <code title="post /ai/openai/chat/completions">client.ai().openai().chat().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/openai/ChatService.kt">createCompletion</a>(params)</code>

## Tools

Methods:

- <code title="post /ai/tools">client.ai().tools().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/ToolService.kt">create</a>(params)</code>
- <code title="get /ai/tools/{tool_id}">client.ai().tools().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/ToolService.kt">retrieve</a>(params)</code>
- <code title="patch /ai/tools/{tool_id}">client.ai().tools().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/ToolService.kt">update</a>(params)</code>
- <code title="get /ai/tools">client.ai().tools().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/ToolService.kt">list</a>(params)</code>
- <code title="delete /ai/tools/{tool_id}">client.ai().tools().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/ToolService.kt">delete</a>(params)</code>

## Anthropic

### V1

Methods:

- <code title="post /ai/anthropic/v1/messages">client.ai().anthropic().v1().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/anthropic/V1Service.kt">messages</a>(params)</code>

## Knowledge

### Collections

Methods:

- <code title="get /ai/knowledge/collections/{slug}/documents">client.ai().knowledge().collections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/knowledge/CollectionService.kt">retrieveDocuments</a>(params)</code>

## Typesafe

### V1

Methods:

- <code title="post /ai/typesafe/v1/systemone">client.ai().typesafe().v1().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/typesafe/V1Service.kt">systemone</a>(params)</code>

## Memory

### Namespaces

Methods:

- <code title="post /ai/memory/namespaces">client.ai().memory().namespaces().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/memory/NamespaceService.kt">create</a>(params)</code>
- <code title="get /ai/memory/namespaces/{namespace}/operations/{operation_id}">client.ai().memory().namespaces().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/memory/NamespaceService.kt">retrieve</a>(params)</code>
- <code title="get /ai/memory/namespaces">client.ai().memory().namespaces().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/memory/NamespaceService.kt">list</a>()</code>
- <code title="delete /ai/memory/namespaces/{namespace}">client.ai().memory().namespaces().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/memory/NamespaceService.kt">delete</a>(params)</code>

#### Profiles

Methods:

- <code title="get /ai/memory/namespaces/{namespace}/profiles">client.ai().memory().namespaces().profiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/memory/namespaces/ProfileService.kt">list</a>(params)</code>
- <code title="delete /ai/memory/namespaces/{namespace}/profiles/{profile_id}">client.ai().memory().namespaces().profiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/memory/namespaces/ProfileService.kt">delete</a>(params)</code>
- <code title="post /ai/memory/namespaces/{namespace}/profiles/{profile_id}/ingest">client.ai().memory().namespaces().profiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/memory/namespaces/ProfileService.kt">ingest</a>(params)</code>
- <code title="post /ai/memory/namespaces/{namespace}/profiles/{profile_id}/recall">client.ai().memory().namespaces().profiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/memory/namespaces/ProfileService.kt">recall</a>(params)</code>
- <code title="post /ai/memory/namespaces/{namespace}/profiles/{profile_id}/remember">client.ai().memory().namespaces().profiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/memory/namespaces/ProfileService.kt">remember</a>(params)</code>
- <code title="get /ai/memory/namespaces/{namespace}/profiles/{profile_id}/summary">client.ai().memory().namespaces().profiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/memory/namespaces/ProfileService.kt">retrieveSummary</a>(params)</code>

##### Memories

Methods:

- <code title="get /ai/memory/namespaces/{namespace}/profiles/{profile_id}/memories/{memory_id}">client.ai().memory().namespaces().profiles().memories().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/memory/namespaces/profiles/MemoryService.kt">retrieve</a>(params)</code>
- <code title="get /ai/memory/namespaces/{namespace}/profiles/{profile_id}/memories">client.ai().memory().namespaces().profiles().memories().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/memory/namespaces/profiles/MemoryService.kt">list</a>(params)</code>

##### Sources

Methods:

- <code title="get /ai/memory/namespaces/{namespace}/profiles/{profile_id}/sources/{source_id}">client.ai().memory().namespaces().profiles().sources().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/memory/namespaces/profiles/SourceService.kt">retrieve</a>(params)</code>
- <code title="get /ai/memory/namespaces/{namespace}/profiles/{profile_id}/sources">client.ai().memory().namespaces().profiles().sources().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/memory/namespaces/profiles/SourceService.kt">list</a>(params)</code>
- <code title="delete /ai/memory/namespaces/{namespace}/profiles/{profile_id}/sources/{source_id}">client.ai().memory().namespaces().profiles().sources().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/memory/namespaces/profiles/SourceService.kt">delete</a>(params)</code>

#### Settings

Methods:

- <code title="get /ai/memory/namespaces/{namespace}/settings">client.ai().memory().namespaces().settings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/memory/namespaces/SettingService.kt">list</a>(params)</code>
- <code title="patch /ai/memory/namespaces/{namespace}/settings">client.ai().memory().namespaces().settings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/memory/namespaces/SettingService.kt">patchAll</a>(params)</code>

## Avatars

Methods:

- <code title="post /ai/avatars">client.ai().avatars().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/AvatarService.kt">create</a>(params)</code>
- <code title="get /ai/avatars/{avatar_id}">client.ai().avatars().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/AvatarService.kt">retrieve</a>(params)</code>
- <code title="patch /ai/avatars/{avatar_id}">client.ai().avatars().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/AvatarService.kt">update</a>(params)</code>
- <code title="get /ai/avatars">client.ai().avatars().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/AvatarService.kt">list</a>(params)</code>

## Tests

### Schedules

#### V1

##### CronJobs

Methods:

- <code title="get /ai/tests/schedules/v1/cron-jobs/{id}">client.ai().tests().schedules().v1().cronJobs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/schedules/v1/CronJobService.kt">retrieve</a>(params)</code>
- <code title="patch /ai/tests/schedules/v1/cron-jobs/{id}">client.ai().tests().schedules().v1().cronJobs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/schedules/v1/CronJobService.kt">update</a>(params)</code>
- <code title="delete /ai/tests/schedules/v1/cron-jobs/{id}">client.ai().tests().schedules().v1().cronJobs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/schedules/v1/CronJobService.kt">delete</a>(params)</code>
- <code title="post /ai/tests/schedules/v1/cron-jobs">client.ai().tests().schedules().v1().cronJobs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/schedules/v1/CronJobService.kt">cronJobs</a>(params)</code>
- <code title="get /ai/tests/schedules/v1/cron-jobs">client.ai().tests().schedules().v1().cronJobs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/schedules/v1/CronJobService.kt">retrieveCronJobs</a>(params)</code>

### TestFramework

#### V1

Methods:

- <code title="get /ai/tests/test_framework/v1/personalities">client.ai().tests().testFramework().v1().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/V1Service.kt">retrievePersonalities</a>()</code>

##### Aiagents

Methods:

- <code title="post /ai/tests/test_framework/v1/aiagents">client.ai().tests().testFramework().v1().aiagents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/v1/AiagentService.kt">create</a>(params)</code>
- <code title="get /ai/tests/test_framework/v1/aiagents/{id}">client.ai().tests().testFramework().v1().aiagents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/v1/AiagentService.kt">retrieve</a>(params)</code>
- <code title="put /ai/tests/test_framework/v1/aiagents/{id}">client.ai().tests().testFramework().v1().aiagents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/v1/AiagentService.kt">update</a>(params)</code>
- <code title="get /ai/tests/test_framework/v1/aiagents">client.ai().tests().testFramework().v1().aiagents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/v1/AiagentService.kt">list</a>(params)</code>
- <code title="delete /ai/tests/test_framework/v1/aiagents/{id}">client.ai().tests().testFramework().v1().aiagents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/v1/AiagentService.kt">delete</a>(params)</code>

##### Metrics

Methods:

- <code title="post /ai/tests/test_framework/v1/metrics">client.ai().tests().testFramework().v1().metrics().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/v1/MetricService.kt">create</a>(params)</code>
- <code title="get /ai/tests/test_framework/v1/metrics/{id}">client.ai().tests().testFramework().v1().metrics().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/v1/MetricService.kt">retrieve</a>(params)</code>
- <code title="patch /ai/tests/test_framework/v1/metrics/{id}">client.ai().tests().testFramework().v1().metrics().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/v1/MetricService.kt">update</a>(params)</code>
- <code title="get /ai/tests/test_framework/v1/metrics">client.ai().tests().testFramework().v1().metrics().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/v1/MetricService.kt">list</a>(params)</code>
- <code title="delete /ai/tests/test_framework/v1/metrics/{id}">client.ai().tests().testFramework().v1().metrics().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/v1/MetricService.kt">delete</a>(params)</code>
- <code title="post /ai/tests/test_framework/v1/metrics/bulk_create">client.ai().tests().testFramework().v1().metrics().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/v1/MetricService.kt">bulkCreate</a>(params)</code>
- <code title="post /ai/tests/test_framework/v1/metrics/generate_metrics">client.ai().tests().testFramework().v1().metrics().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/v1/MetricService.kt">generateMetrics</a>(params)</code>
- <code title="get /ai/tests/test_framework/v1/metrics/generate_metrics_progress">client.ai().tests().testFramework().v1().metrics().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/v1/MetricService.kt">retrieveGenerateMetricsProgress</a>(params)</code>

##### Results

Methods:

- <code title="get /ai/tests/test_framework/v1/results/{id}">client.ai().tests().testFramework().v1().results().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/v1/ResultService.kt">retrieve</a>(params)</code>
- <code title="get /ai/tests/test_framework/v1/results">client.ai().tests().testFramework().v1().results().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/v1/ResultService.kt">list</a>(params)</code>
- <code title="delete /ai/tests/test_framework/v1/results/{id}">client.ai().tests().testFramework().v1().results().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/v1/ResultService.kt">delete</a>(params)</code>
- <code title="post /ai/tests/test_framework/v1/results/{id}/rerun">client.ai().tests().testFramework().v1().results().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/v1/ResultService.kt">rerun</a>(params)</code>

##### Scenarios

Methods:

- <code title="post /ai/tests/test_framework/v1/scenarios">client.ai().tests().testFramework().v1().scenarios().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/v1/ScenarioService.kt">create</a>(params)</code>
- <code title="get /ai/tests/test_framework/v1/scenarios/{id}">client.ai().tests().testFramework().v1().scenarios().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/v1/ScenarioService.kt">retrieve</a>(params)</code>
- <code title="patch /ai/tests/test_framework/v1/scenarios/{id}">client.ai().tests().testFramework().v1().scenarios().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/v1/ScenarioService.kt">update</a>(params)</code>
- <code title="get /ai/tests/test_framework/v1/scenarios">client.ai().tests().testFramework().v1().scenarios().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/v1/ScenarioService.kt">list</a>(params)</code>
- <code title="delete /ai/tests/test_framework/v1/scenarios/{id}">client.ai().tests().testFramework().v1().scenarios().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/v1/ScenarioService.kt">delete</a>(params)</code>
- <code title="post /ai/tests/test_framework/v1/scenarios/generate-bg">client.ai().tests().testFramework().v1().scenarios().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/v1/ScenarioService.kt">generateBg</a>(params)</code>
- <code title="get /ai/tests/test_framework/v1/scenarios/export_scenarios">client.ai().tests().testFramework().v1().scenarios().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/v1/ScenarioService.kt">retrieveExportScenarios</a>(params)</code>
- <code title="get /ai/tests/test_framework/v1/scenarios/generate-progress">client.ai().tests().testFramework().v1().scenarios().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/v1/ScenarioService.kt">retrieveGenerateProgress</a>(params)</code>
- <code title="get /ai/tests/test_framework/v1/scenarios/scenario-agent-progress">client.ai().tests().testFramework().v1().scenarios().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/v1/ScenarioService.kt">retrieveScenarioAgentProgress</a>(params)</code>
- <code title="post /ai/tests/test_framework/v1/scenarios/run_scenarios">client.ai().tests().testFramework().v1().scenarios().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/v1/ScenarioService.kt">runScenarios</a>(params)</code>
- <code title="post /ai/tests/test_framework/v1/scenarios/scenario-agent">client.ai().tests().testFramework().v1().scenarios().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/tests/testframework/v1/ScenarioService.kt">scenarioAgent</a>(params)</code>

## Sandboxes

Methods:

- <code title="post /ai/sandboxes">client.ai().sandboxes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/SandboxService.kt">create</a>(params)</code>
- <code title="get /ai/sandboxes/{sandbox_id}">client.ai().sandboxes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/SandboxService.kt">retrieve</a>(params)</code>
- <code title="patch /ai/sandboxes/{sandbox_id}">client.ai().sandboxes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/SandboxService.kt">update</a>(params)</code>
- <code title="get /ai/sandboxes">client.ai().sandboxes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/SandboxService.kt">list</a>(params)</code>
- <code title="get /ai/sandboxes/{sandbox_id}/logs">client.ai().sandboxes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/SandboxService.kt">retrieveLogs</a>(params)</code>
- <code title="get /ai/sandboxes/{sandbox_id}/metrics">client.ai().sandboxes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/SandboxService.kt">retrieveMetrics</a>(params)</code>
- <code title="get /ai/sandboxes/{sandbox_id}/wait">client.ai().sandboxes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/SandboxService.kt">retrieveWait</a>(params)</code>
- <code title="post /ai/sandboxes/{sandbox_id}/terminate">client.ai().sandboxes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/SandboxService.kt">terminate</a>(params)</code>

### Execs

Methods:

- <code title="post /ai/sandboxes/{sandbox_id}/execs">client.ai().sandboxes().execs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/sandboxes/ExecService.kt">create</a>(params)</code>
- <code title="get /ai/sandboxes/{sandbox_id}/execs/{exec_id}">client.ai().sandboxes().execs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/sandboxes/ExecService.kt">retrieve</a>(params)</code>
- <code title="get /ai/sandboxes/{sandbox_id}/execs">client.ai().sandboxes().execs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/sandboxes/ExecService.kt">list</a>(params)</code>
- <code title="post /ai/sandboxes/{sandbox_id}/execs/{exec_id}/kill">client.ai().sandboxes().execs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/sandboxes/ExecService.kt">kill</a>(params)</code>

#### Stdin

Methods:

- <code title="post /ai/sandboxes/{sandbox_id}/execs/{exec_id}/stdin/close">client.ai().sandboxes().execs().stdin().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/sandboxes/execs/StdinService.kt">close</a>(params)</code>

### Files

Methods:

- <code title="put /ai/sandboxes/{sandbox_id}/files">client.ai().sandboxes().files().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/sandboxes/FileService.kt">create</a>(params)</code>
- <code title="get /ai/sandboxes/{sandbox_id}/files">client.ai().sandboxes().files().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/sandboxes/FileService.kt">list</a>(params)</code>
- <code title="delete /ai/sandboxes/{sandbox_id}/files">client.ai().sandboxes().files().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/sandboxes/FileService.kt">deleteAll</a>(params)</code>

### Stdin

Methods:

- <code title="post /ai/sandboxes/{sandbox_id}/stdin/close">client.ai().sandboxes().stdin().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ai/sandboxes/StdinService.kt">close</a>(params)</code>

# AuditEvents

Methods:

- <code title="get /audit_events">client.auditEvents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AuditEventService.kt">list</a>(params)</code>

# AuthenticationProviders

Methods:

- <code title="post /authentication_providers">client.authenticationProviders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AuthenticationProviderService.kt">create</a>(params)</code>
- <code title="get /authentication_providers/{id}">client.authenticationProviders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AuthenticationProviderService.kt">retrieve</a>(params)</code>
- <code title="patch /authentication_providers/{id}">client.authenticationProviders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AuthenticationProviderService.kt">update</a>(params)</code>
- <code title="get /authentication_providers">client.authenticationProviders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AuthenticationProviderService.kt">list</a>(params)</code>
- <code title="delete /authentication_providers/{id}">client.authenticationProviders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AuthenticationProviderService.kt">delete</a>(params)</code>

# AvailablePhoneNumberBlocks

Methods:

- <code title="get /available_phone_number_blocks">client.availablePhoneNumberBlocks().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AvailablePhoneNumberBlockService.kt">list</a>(params)</code>

# AvailablePhoneNumbers

Methods:

- <code title="get /available_phone_numbers">client.availablePhoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AvailablePhoneNumberService.kt">list</a>(params)</code>

# Balance

Methods:

- <code title="get /balance">client.balance().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/BalanceService.kt">retrieve</a>()</code>

# BillingGroups

Methods:

- <code title="post /billing_groups">client.billingGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/BillingGroupService.kt">create</a>(params)</code>
- <code title="get /billing_groups/{id}">client.billingGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/BillingGroupService.kt">retrieve</a>(params)</code>
- <code title="patch /billing_groups/{id}">client.billingGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/BillingGroupService.kt">update</a>(params)</code>
- <code title="get /billing_groups">client.billingGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/BillingGroupService.kt">list</a>(params)</code>
- <code title="delete /billing_groups/{id}">client.billingGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/BillingGroupService.kt">delete</a>(params)</code>

# BulkSimCardActions

Methods:

- <code title="get /bulk_sim_card_actions/{id}">client.bulkSimCardActions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/BulkSimCardActionService.kt">retrieve</a>(params)</code>
- <code title="get /bulk_sim_card_actions">client.bulkSimCardActions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/BulkSimCardActionService.kt">list</a>(params)</code>

# BundlePricing

## BillingBundles

Methods:

- <code title="get /bundle_pricing/billing_bundles/{bundle_id}">client.bundlePricing().billingBundles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/bundlepricing/BillingBundleService.kt">retrieve</a>(params)</code>
- <code title="get /bundle_pricing/billing_bundles">client.bundlePricing().billingBundles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/bundlepricing/BillingBundleService.kt">list</a>(params)</code>

## UserBundles

Methods:

- <code title="post /bundle_pricing/user_bundles/bulk">client.bundlePricing().userBundles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/bundlepricing/UserBundleService.kt">create</a>(params)</code>
- <code title="get /bundle_pricing/user_bundles/{user_bundle_id}">client.bundlePricing().userBundles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/bundlepricing/UserBundleService.kt">retrieve</a>(params)</code>
- <code title="get /bundle_pricing/user_bundles">client.bundlePricing().userBundles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/bundlepricing/UserBundleService.kt">list</a>(params)</code>
- <code title="delete /bundle_pricing/user_bundles/{user_bundle_id}">client.bundlePricing().userBundles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/bundlepricing/UserBundleService.kt">deactivate</a>(params)</code>
- <code title="get /bundle_pricing/user_bundles/{user_bundle_id}/resources">client.bundlePricing().userBundles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/bundlepricing/UserBundleService.kt">listResources</a>(params)</code>
- <code title="get /bundle_pricing/user_bundles/unused">client.bundlePricing().userBundles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/bundlepricing/UserBundleService.kt">listUnused</a>(params)</code>

# CallControlApplications

Methods:

- <code title="post /call_control_applications">client.callControlApplications().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CallControlApplicationService.kt">create</a>(params)</code>
- <code title="get /call_control_applications/{id}">client.callControlApplications().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CallControlApplicationService.kt">retrieve</a>(params)</code>
- <code title="patch /call_control_applications/{id}">client.callControlApplications().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CallControlApplicationService.kt">update</a>(params)</code>
- <code title="get /call_control_applications">client.callControlApplications().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CallControlApplicationService.kt">list</a>(params)</code>
- <code title="delete /call_control_applications/{id}">client.callControlApplications().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CallControlApplicationService.kt">delete</a>(params)</code>

# CallEvents

Methods:

- <code title="get /call_events">client.callEvents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CallEventService.kt">list</a>(params)</code>

# Calls

Methods:

- <code title="post /calls">client.calls().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CallService.kt">dial</a>(params)</code>
- <code title="get /calls/{call_control_id}">client.calls().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CallService.kt">retrieveStatus</a>(params)</code>

## Actions

Methods:

- <code title="post /calls/{call_control_id}/actions/ai_assistant_add_messages">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">addAiAssistantMessages</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/answer">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">answer</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/bridge">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">bridge</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/enqueue">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">enqueue</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/gather">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">gather</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/gather_using_ai">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">gatherUsingAi</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/gather_using_audio">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">gatherUsingAudio</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/gather_using_speak">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">gatherUsingSpeak</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/hangup">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">hangup</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/ai_assistant_join">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">joinAiAssistant</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/leave_queue">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">leaveQueue</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/record_pause">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">pauseRecording</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/pay">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">pay</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/refer">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">refer</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/reject">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">reject</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/record_resume">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">resumeRecording</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/send_dtmf">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">sendDtmf</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/send_sip_info">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">sendSipInfo</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/speak">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">speak</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/ai_assistant_start">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">startAiAssistant</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/conversation_relay_start">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">startConversationRelay</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/fork_start">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">startForking</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/suppression_start">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">startNoiseSuppression</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/playback_start">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">startPlayback</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/record_start">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">startRecording</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/siprec_start">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">startSiprec</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/streaming_start">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">startStreaming</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/transcription_start">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">startTranscription</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/ai_assistant_stop">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">stopAiAssistant</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/conversation_relay_stop">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">stopConversationRelay</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/fork_stop">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">stopForking</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/gather_stop">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">stopGather</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/suppression_stop">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">stopNoiseSuppression</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/playback_stop">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">stopPlayback</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/record_stop">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">stopRecording</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/siprec_stop">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">stopSiprec</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/streaming_stop">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">stopStreaming</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/transcription_stop">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">stopTranscription</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/switch_supervisor_role">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">switchSupervisorRole</a>(params)</code>
- <code title="post /calls/{call_control_id}/actions/transfer">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">transfer</a>(params)</code>
- <code title="put /calls/{call_control_id}/actions/client_state_update">client.calls().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calls/ActionService.kt">updateClientState</a>(params)</code>

# ChannelZones

Methods:

- <code title="put /channel_zones/{channel_zone_id}">client.channelZones().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ChannelZoneService.kt">update</a>(params)</code>
- <code title="get /channel_zones">client.channelZones().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ChannelZoneService.kt">list</a>(params)</code>

# ChargesBreakdown

Methods:

- <code title="get /charges_breakdown">client.chargesBreakdown().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ChargesBreakdownService.kt">retrieve</a>(params)</code>

# ChargesSummary

Methods:

- <code title="get /charges_summary">client.chargesSummary().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ChargesSummaryService.kt">retrieve</a>(params)</code>

# Comments

Methods:

- <code title="post /comments">client.comments().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CommentService.kt">create</a>(params)</code>
- <code title="get /comments/{id}">client.comments().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CommentService.kt">retrieve</a>(params)</code>
- <code title="get /comments">client.comments().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CommentService.kt">list</a>(params)</code>
- <code title="patch /comments/{id}/read">client.comments().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CommentService.kt">markAsRead</a>(params)</code>

# Conferences

Methods:

- <code title="post /conferences">client.conferences().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ConferenceService.kt">create</a>(params)</code>
- <code title="get /conferences/{id}">client.conferences().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ConferenceService.kt">retrieve</a>(params)</code>
- <code title="get /conferences">client.conferences().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ConferenceService.kt">list</a>(params)</code>
- <code title="get /conferences/{conference_id}/participants">client.conferences().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ConferenceService.kt">listParticipants</a>(params)</code>
- <code title="get /conferences/{id}/participants/{participant_id}">client.conferences().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ConferenceService.kt">retrieveParticipant</a>(params)</code>
- <code title="patch /conferences/{id}/participants/{participant_id}">client.conferences().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ConferenceService.kt">updateParticipant</a>(params)</code>

## Actions

Methods:

- <code title="post /conferences/{id}/actions/update">client.conferences().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/conferences/ActionService.kt">update</a>(params)</code>
- <code title="post /conferences/{id}/actions/end">client.conferences().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/conferences/ActionService.kt">endConference</a>(params)</code>
- <code title="post /conferences/{id}/actions/gather_using_audio">client.conferences().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/conferences/ActionService.kt">gatherDtmfAudio</a>(params)</code>
- <code title="post /conferences/{id}/actions/hold">client.conferences().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/conferences/ActionService.kt">hold</a>(params)</code>
- <code title="post /conferences/{id}/actions/join">client.conferences().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/conferences/ActionService.kt">join</a>(params)</code>
- <code title="post /conferences/{id}/actions/leave">client.conferences().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/conferences/ActionService.kt">leave</a>(params)</code>
- <code title="post /conferences/{id}/actions/mute">client.conferences().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/conferences/ActionService.kt">mute</a>(params)</code>
- <code title="post /conferences/{id}/actions/play">client.conferences().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/conferences/ActionService.kt">play</a>(params)</code>
- <code title="post /conferences/{id}/actions/record_pause">client.conferences().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/conferences/ActionService.kt">recordPause</a>(params)</code>
- <code title="post /conferences/{id}/actions/record_resume">client.conferences().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/conferences/ActionService.kt">recordResume</a>(params)</code>
- <code title="post /conferences/{id}/actions/record_start">client.conferences().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/conferences/ActionService.kt">recordStart</a>(params)</code>
- <code title="post /conferences/{id}/actions/record_stop">client.conferences().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/conferences/ActionService.kt">recordStop</a>(params)</code>
- <code title="post /conferences/{id}/actions/send_dtmf">client.conferences().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/conferences/ActionService.kt">sendDtmf</a>(params)</code>
- <code title="post /conferences/{id}/actions/speak">client.conferences().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/conferences/ActionService.kt">speak</a>(params)</code>
- <code title="post /conferences/{id}/actions/stop">client.conferences().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/conferences/ActionService.kt">stop</a>(params)</code>
- <code title="post /conferences/{id}/actions/unhold">client.conferences().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/conferences/ActionService.kt">unhold</a>(params)</code>
- <code title="post /conferences/{id}/actions/unmute">client.conferences().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/conferences/ActionService.kt">unmute</a>(params)</code>

# Connections

Methods:

- <code title="get /connections/{id}">client.connections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ConnectionService.kt">retrieve</a>(params)</code>
- <code title="get /connections">client.connections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ConnectionService.kt">list</a>(params)</code>
- <code title="get /connections/{connection_id}/active_calls">client.connections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ConnectionService.kt">listActiveCalls</a>(params)</code>
- <code title="get /connections/count">client.connections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ConnectionService.kt">retrieveCount</a>()</code>

# CountryCoverage

Methods:

- <code title="get /country_coverage">client.countryCoverage().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CountryCoverageService.kt">retrieve</a>()</code>
- <code title="get /country_coverage/countries/{country_code}">client.countryCoverage().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CountryCoverageService.kt">retrieveCountry</a>(params)</code>

# CredentialConnections

Methods:

- <code title="post /credential_connections">client.credentialConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CredentialConnectionService.kt">create</a>(params)</code>
- <code title="get /credential_connections/{id}">client.credentialConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CredentialConnectionService.kt">retrieve</a>(params)</code>
- <code title="patch /credential_connections/{id}">client.credentialConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CredentialConnectionService.kt">update</a>(params)</code>
- <code title="get /credential_connections">client.credentialConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CredentialConnectionService.kt">list</a>(params)</code>
- <code title="delete /credential_connections/{id}">client.credentialConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CredentialConnectionService.kt">delete</a>(params)</code>

## Actions

Methods:

- <code title="post /credential_connections/{id}/actions/check_registration_status">client.credentialConnections().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/credentialconnections/ActionService.kt">checkRegistrationStatus</a>(params)</code>

# CustomStorageCredentials

Methods:

- <code title="post /custom_storage_credentials/{connection_id}">client.customStorageCredentials().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CustomStorageCredentialService.kt">create</a>(params)</code>
- <code title="get /custom_storage_credentials/{connection_id}">client.customStorageCredentials().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CustomStorageCredentialService.kt">retrieve</a>(params)</code>
- <code title="put /custom_storage_credentials/{connection_id}">client.customStorageCredentials().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CustomStorageCredentialService.kt">update</a>(params)</code>
- <code title="delete /custom_storage_credentials/{connection_id}">client.customStorageCredentials().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CustomStorageCredentialService.kt">delete</a>(params)</code>

# CustomerServiceRecords

Methods:

- <code title="post /porting/customer_service_records">client.customerServiceRecords().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CustomerServiceRecordService.kt">create</a>(params)</code>
- <code title="get /porting/customer_service_records/{customer_service_record_id}">client.customerServiceRecords().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CustomerServiceRecordService.kt">retrieve</a>(params)</code>
- <code title="get /porting/customer_service_records">client.customerServiceRecords().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CustomerServiceRecordService.kt">list</a>(params)</code>
- <code title="post /porting/customer_service_records/phone_number_coverages">client.customerServiceRecords().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CustomerServiceRecordService.kt">verifyPhoneNumberCoverage</a>(params)</code>

# DetailRecords

Methods:

- <code title="get /detail_records">client.detailRecords().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DetailRecordService.kt">list</a>(params)</code>

# DialogflowConnections

Methods:

- <code title="post /dialogflow_connections/{connection_id}">client.dialogflowConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DialogflowConnectionService.kt">create</a>(params)</code>
- <code title="get /dialogflow_connections/{connection_id}">client.dialogflowConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DialogflowConnectionService.kt">retrieve</a>(params)</code>
- <code title="put /dialogflow_connections/{connection_id}">client.dialogflowConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DialogflowConnectionService.kt">update</a>(params)</code>
- <code title="delete /dialogflow_connections/{connection_id}">client.dialogflowConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DialogflowConnectionService.kt">delete</a>(params)</code>

# DocumentLinks

Methods:

- <code title="get /document_links">client.documentLinks().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DocumentLinkService.kt">list</a>(params)</code>

# Documents

Methods:

- <code title="get /documents/{id}">client.documents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DocumentService.kt">retrieve</a>(params)</code>
- <code title="patch /documents/{id}">client.documents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DocumentService.kt">update</a>(params)</code>
- <code title="get /documents">client.documents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DocumentService.kt">list</a>(params)</code>
- <code title="delete /documents/{id}">client.documents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DocumentService.kt">delete</a>(params)</code>
- <code title="get /documents/{id}/download">client.documents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DocumentService.kt">download</a>(params)</code>
- <code title="get /documents/{id}/download_link">client.documents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DocumentService.kt">generateDownloadLink</a>(params)</code>
- <code title="post /documents?content-type=multipart">client.documents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DocumentService.kt">upload</a>(params)</code>
- <code title="post /documents">client.documents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DocumentService.kt">uploadJson</a>(params)</code>

# DynamicEmergencyAddresses

Methods:

- <code title="post /dynamic_emergency_addresses">client.dynamicEmergencyAddresses().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DynamicEmergencyAddressService.kt">create</a>(params)</code>
- <code title="get /dynamic_emergency_addresses/{id}">client.dynamicEmergencyAddresses().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DynamicEmergencyAddressService.kt">retrieve</a>(params)</code>
- <code title="get /dynamic_emergency_addresses">client.dynamicEmergencyAddresses().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DynamicEmergencyAddressService.kt">list</a>(params)</code>
- <code title="delete /dynamic_emergency_addresses/{id}">client.dynamicEmergencyAddresses().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DynamicEmergencyAddressService.kt">delete</a>(params)</code>

# DynamicEmergencyEndpoints

Methods:

- <code title="post /dynamic_emergency_endpoints">client.dynamicEmergencyEndpoints().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DynamicEmergencyEndpointService.kt">create</a>(params)</code>
- <code title="get /dynamic_emergency_endpoints/{id}">client.dynamicEmergencyEndpoints().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DynamicEmergencyEndpointService.kt">retrieve</a>(params)</code>
- <code title="get /dynamic_emergency_endpoints">client.dynamicEmergencyEndpoints().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DynamicEmergencyEndpointService.kt">list</a>(params)</code>
- <code title="delete /dynamic_emergency_endpoints/{id}">client.dynamicEmergencyEndpoints().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DynamicEmergencyEndpointService.kt">delete</a>(params)</code>

# ExternalConnections

Methods:

- <code title="post /external_connections">client.externalConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ExternalConnectionService.kt">create</a>(params)</code>
- <code title="get /external_connections/{id}">client.externalConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ExternalConnectionService.kt">retrieve</a>(params)</code>
- <code title="patch /external_connections/{id}">client.externalConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ExternalConnectionService.kt">update</a>(params)</code>
- <code title="get /external_connections">client.externalConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ExternalConnectionService.kt">list</a>(params)</code>
- <code title="delete /external_connections/{id}">client.externalConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ExternalConnectionService.kt">delete</a>(params)</code>
- <code title="patch /external_connections/{id}/locations/{location_id}">client.externalConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ExternalConnectionService.kt">updateLocation</a>(params)</code>

## LogMessages

Methods:

- <code title="get /external_connections/log_messages/{id}">client.externalConnections().logMessages().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/externalconnections/LogMessageService.kt">retrieve</a>(params)</code>
- <code title="get /external_connections/log_messages">client.externalConnections().logMessages().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/externalconnections/LogMessageService.kt">list</a>(params)</code>
- <code title="delete /external_connections/log_messages/{id}">client.externalConnections().logMessages().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/externalconnections/LogMessageService.kt">dismiss</a>(params)</code>

## CivicAddresses

Methods:

- <code title="get /external_connections/{id}/civic_addresses/{address_id}">client.externalConnections().civicAddresses().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/externalconnections/CivicAddressService.kt">retrieve</a>(params)</code>
- <code title="get /external_connections/{id}/civic_addresses">client.externalConnections().civicAddresses().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/externalconnections/CivicAddressService.kt">list</a>(params)</code>

## PhoneNumbers

Methods:

- <code title="get /external_connections/{id}/phone_numbers/{phone_number_id}">client.externalConnections().phoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/externalconnections/PhoneNumberService.kt">retrieve</a>(params)</code>
- <code title="patch /external_connections/{id}/phone_numbers/{phone_number_id}">client.externalConnections().phoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/externalconnections/PhoneNumberService.kt">update</a>(params)</code>
- <code title="get /external_connections/{id}/phone_numbers">client.externalConnections().phoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/externalconnections/PhoneNumberService.kt">list</a>(params)</code>

## Releases

Methods:

- <code title="get /external_connections/{id}/releases/{release_id}">client.externalConnections().releases().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/externalconnections/ReleaseService.kt">retrieve</a>(params)</code>
- <code title="get /external_connections/{id}/releases">client.externalConnections().releases().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/externalconnections/ReleaseService.kt">list</a>(params)</code>

## Uploads

Methods:

- <code title="post /external_connections/{id}/uploads">client.externalConnections().uploads().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/externalconnections/UploadService.kt">create</a>(params)</code>
- <code title="get /external_connections/{id}/uploads/{ticket_id}">client.externalConnections().uploads().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/externalconnections/UploadService.kt">retrieve</a>(params)</code>
- <code title="get /external_connections/{id}/uploads">client.externalConnections().uploads().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/externalconnections/UploadService.kt">list</a>(params)</code>
- <code title="get /external_connections/{id}/uploads/status">client.externalConnections().uploads().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/externalconnections/UploadService.kt">pendingCount</a>(params)</code>
- <code title="post /external_connections/{id}/uploads/refresh">client.externalConnections().uploads().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/externalconnections/UploadService.kt">refreshStatus</a>(params)</code>
- <code title="post /external_connections/{id}/uploads/{ticket_id}/retry">client.externalConnections().uploads().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/externalconnections/UploadService.kt">retry</a>(params)</code>

# FaxApplications

Methods:

- <code title="post /fax_applications">client.faxApplications().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/FaxApplicationService.kt">create</a>(params)</code>
- <code title="get /fax_applications/{id}">client.faxApplications().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/FaxApplicationService.kt">retrieve</a>(params)</code>
- <code title="patch /fax_applications/{id}">client.faxApplications().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/FaxApplicationService.kt">update</a>(params)</code>
- <code title="get /fax_applications">client.faxApplications().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/FaxApplicationService.kt">list</a>(params)</code>
- <code title="delete /fax_applications/{id}">client.faxApplications().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/FaxApplicationService.kt">delete</a>(params)</code>

# Faxes

Methods:

- <code title="post /faxes">client.faxes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/FaxService.kt">create</a>(params)</code>
- <code title="get /faxes/{id}">client.faxes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/FaxService.kt">retrieve</a>(params)</code>
- <code title="get /faxes">client.faxes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/FaxService.kt">list</a>(params)</code>
- <code title="delete /faxes/{id}">client.faxes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/FaxService.kt">delete</a>(params)</code>

## Actions

Methods:

- <code title="post /faxes/{id}/actions/cancel">client.faxes().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/faxes/ActionService.kt">cancel</a>(params)</code>
- <code title="post /faxes/{id}/actions/refresh">client.faxes().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/faxes/ActionService.kt">refresh</a>(params)</code>

# FqdnConnections

Methods:

- <code title="post /fqdn_connections">client.fqdnConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/FqdnConnectionService.kt">create</a>(params)</code>
- <code title="get /fqdn_connections/{id}">client.fqdnConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/FqdnConnectionService.kt">retrieve</a>(params)</code>
- <code title="patch /fqdn_connections/{id}">client.fqdnConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/FqdnConnectionService.kt">update</a>(params)</code>
- <code title="get /fqdn_connections">client.fqdnConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/FqdnConnectionService.kt">list</a>(params)</code>
- <code title="delete /fqdn_connections/{id}">client.fqdnConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/FqdnConnectionService.kt">delete</a>(params)</code>

## FqdnAuthentication

Methods:

- <code title="get /fqdn_connections/{fqdn_connection_id}/fqdn_authentication">client.fqdnConnections().fqdnAuthentication().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/fqdnconnections/FqdnAuthenticationService.kt">list</a>(params)</code>
- <code title="patch /fqdn_connections/{fqdn_connection_id}/fqdn_authentication">client.fqdnConnections().fqdnAuthentication().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/fqdnconnections/FqdnAuthenticationService.kt">patchAll</a>(params)</code>

# Fqdns

Methods:

- <code title="post /fqdns">client.fqdns().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/FqdnService.kt">create</a>(params)</code>
- <code title="get /fqdns/{id}">client.fqdns().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/FqdnService.kt">retrieve</a>(params)</code>
- <code title="patch /fqdns/{id}">client.fqdns().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/FqdnService.kt">update</a>(params)</code>
- <code title="get /fqdns">client.fqdns().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/FqdnService.kt">list</a>(params)</code>
- <code title="delete /fqdns/{id}">client.fqdns().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/FqdnService.kt">delete</a>(params)</code>

# GlobalIpAllowedPorts

Methods:

- <code title="get /global_ip_allowed_ports">client.globalIpAllowedPorts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/GlobalIpAllowedPortService.kt">list</a>()</code>

# GlobalIpAssignments

Methods:

- <code title="post /global_ip_assignments">client.globalIpAssignments().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/GlobalIpAssignmentService.kt">create</a>(params)</code>
- <code title="get /global_ip_assignments/{id}">client.globalIpAssignments().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/GlobalIpAssignmentService.kt">retrieve</a>(params)</code>
- <code title="patch /global_ip_assignments/{id}">client.globalIpAssignments().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/GlobalIpAssignmentService.kt">update</a>(params)</code>
- <code title="get /global_ip_assignments">client.globalIpAssignments().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/GlobalIpAssignmentService.kt">list</a>(params)</code>
- <code title="delete /global_ip_assignments/{id}">client.globalIpAssignments().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/GlobalIpAssignmentService.kt">delete</a>(params)</code>

# GlobalIpAssignmentsUsage

Methods:

- <code title="get /global_ip_assignments/usage">client.globalIpAssignmentsUsage().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/GlobalIpAssignmentsUsageService.kt">retrieve</a>(params)</code>

# GlobalIpHealthCheckTypes

Methods:

- <code title="get /global_ip_health_check_types">client.globalIpHealthCheckTypes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/GlobalIpHealthCheckTypeService.kt">list</a>()</code>

# GlobalIpHealthChecks

Methods:

- <code title="post /global_ip_health_checks">client.globalIpHealthChecks().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/GlobalIpHealthCheckService.kt">create</a>(params)</code>
- <code title="get /global_ip_health_checks/{id}">client.globalIpHealthChecks().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/GlobalIpHealthCheckService.kt">retrieve</a>(params)</code>
- <code title="get /global_ip_health_checks">client.globalIpHealthChecks().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/GlobalIpHealthCheckService.kt">list</a>(params)</code>
- <code title="delete /global_ip_health_checks/{id}">client.globalIpHealthChecks().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/GlobalIpHealthCheckService.kt">delete</a>(params)</code>

# GlobalIpLatency

Methods:

- <code title="get /global_ip_latency">client.globalIpLatency().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/GlobalIpLatencyService.kt">retrieve</a>(params)</code>

# GlobalIpProtocols

Methods:

- <code title="get /global_ip_protocols">client.globalIpProtocols().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/GlobalIpProtocolService.kt">list</a>()</code>

# GlobalIps

Methods:

- <code title="post /global_ips">client.globalIps().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/GlobalIpService.kt">create</a>(params)</code>
- <code title="get /global_ips/{id}">client.globalIps().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/GlobalIpService.kt">retrieve</a>(params)</code>
- <code title="get /global_ips">client.globalIps().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/GlobalIpService.kt">list</a>(params)</code>
- <code title="delete /global_ips/{id}">client.globalIps().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/GlobalIpService.kt">delete</a>(params)</code>

# InboundChannels

Methods:

- <code title="patch /inbound_channels">client.inboundChannels().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/InboundChannelService.kt">update</a>(params)</code>
- <code title="get /inbound_channels">client.inboundChannels().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/InboundChannelService.kt">list</a>()</code>

# IntegrationSecrets

Methods:

- <code title="post /integration_secrets">client.integrationSecrets().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/IntegrationSecretService.kt">create</a>(params)</code>
- <code title="get /integration_secrets">client.integrationSecrets().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/IntegrationSecretService.kt">list</a>(params)</code>
- <code title="delete /integration_secrets/{id}">client.integrationSecrets().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/IntegrationSecretService.kt">delete</a>(params)</code>

# InventoryCoverage

Methods:

- <code title="get /inventory_coverage">client.inventoryCoverage().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/InventoryCoverageService.kt">list</a>(params)</code>

# Invoices

Methods:

- <code title="get /invoices/{id}">client.invoices().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/InvoiceService.kt">retrieve</a>(params)</code>
- <code title="get /invoices">client.invoices().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/InvoiceService.kt">list</a>(params)</code>

# IpConnections

Methods:

- <code title="post /ip_connections">client.ipConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/IpConnectionService.kt">create</a>(params)</code>
- <code title="get /ip_connections/{id}">client.ipConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/IpConnectionService.kt">retrieve</a>(params)</code>
- <code title="patch /ip_connections/{id}">client.ipConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/IpConnectionService.kt">update</a>(params)</code>
- <code title="get /ip_connections">client.ipConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/IpConnectionService.kt">list</a>(params)</code>
- <code title="delete /ip_connections/{id}">client.ipConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/IpConnectionService.kt">delete</a>(params)</code>

# Ips

Methods:

- <code title="post /ips">client.ips().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/IpService.kt">create</a>(params)</code>
- <code title="get /ips/{id}">client.ips().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/IpService.kt">retrieve</a>(params)</code>
- <code title="patch /ips/{id}">client.ips().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/IpService.kt">update</a>(params)</code>
- <code title="get /ips">client.ips().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/IpService.kt">list</a>(params)</code>
- <code title="delete /ips/{id}">client.ips().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/IpService.kt">delete</a>(params)</code>

# LedgerBillingGroupReports

Methods:

- <code title="post /ledger_billing_group_reports">client.ledgerBillingGroupReports().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/LedgerBillingGroupReportService.kt">create</a>(params)</code>
- <code title="get /ledger_billing_group_reports/{id}">client.ledgerBillingGroupReports().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/LedgerBillingGroupReportService.kt">retrieve</a>(params)</code>

# List

Methods:

- <code title="get /list">client.list().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ListService.kt">retrieveAll</a>()</code>
- <code title="get /list/{channel_zone_id}">client.list().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ListService.kt">retrieveByZone</a>(params)</code>

# ManagedAccounts

Methods:

- <code title="post /managed_accounts">client.managedAccounts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ManagedAccountService.kt">create</a>(params)</code>
- <code title="get /managed_accounts/{id}">client.managedAccounts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ManagedAccountService.kt">retrieve</a>(params)</code>
- <code title="patch /managed_accounts/{id}">client.managedAccounts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ManagedAccountService.kt">update</a>(params)</code>
- <code title="get /managed_accounts">client.managedAccounts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ManagedAccountService.kt">list</a>(params)</code>
- <code title="get /managed_accounts/allocatable_global_outbound_channels">client.managedAccounts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ManagedAccountService.kt">getAllocatableGlobalOutboundChannels</a>()</code>
- <code title="patch /managed_accounts/{id}/update_global_channel_limit">client.managedAccounts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ManagedAccountService.kt">updateGlobalChannelLimit</a>(params)</code>

## Actions

Methods:

- <code title="post /managed_accounts/{id}/actions/disable">client.managedAccounts().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/managedaccounts/ActionService.kt">disable</a>(params)</code>
- <code title="post /managed_accounts/{id}/actions/enable">client.managedAccounts().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/managedaccounts/ActionService.kt">enable</a>(params)</code>

# Media

Methods:

- <code title="get /media/{media_name}">client.media().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MediaService.kt">retrieve</a>(params)</code>
- <code title="put /media/{media_name}">client.media().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MediaService.kt">update</a>(params)</code>
- <code title="get /media">client.media().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MediaService.kt">list</a>(params)</code>
- <code title="delete /media/{media_name}">client.media().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MediaService.kt">delete</a>(params)</code>
- <code title="get /media/{media_name}/download">client.media().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MediaService.kt">download</a>(params)</code>
- <code title="post /media">client.media().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MediaService.kt">upload</a>(params)</code>

# Messages

Methods:

- <code title="get /messages/{id}">client.messages().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessageService.kt">retrieve</a>(params)</code>
- <code title="delete /messages/{id}">client.messages().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessageService.kt">cancelScheduled</a>(params)</code>
- <code title="get /messages/group/{message_id}">client.messages().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessageService.kt">retrieveGroupMessages</a>(params)</code>
- <code title="post /messages">client.messages().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessageService.kt">send</a>(params)</code>
- <code title="post /messages/group_mms">client.messages().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessageService.kt">sendGroupMms</a>(params)</code>
- <code title="post /messages/long_code">client.messages().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessageService.kt">sendLongCode</a>(params)</code>
- <code title="post /messages/number_pool">client.messages().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessageService.kt">sendNumberPool</a>(params)</code>
- <code title="post /messages/short_code">client.messages().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessageService.kt">sendShortCode</a>(params)</code>
- <code title="post /messages/alphanumeric_sender_id">client.messages().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessageService.kt">sendWithAlphanumericSender</a>(params)</code>
- <code title="post /messages/whatsapp">client.messages().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessageService.kt">whatsapp</a>(params)</code>

## Rcs

Methods:

- <code title="get /messages/rcs/deeplinks/{agent_id}">client.messages().rcs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messages/RcService.kt">generateDeeplink</a>(params)</code>
- <code title="post /messages/rcs">client.messages().rcs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messages/RcService.kt">send</a>(params)</code>

# Messaging

## Rcs

Methods:

- <code title="put /messaging/rcs/test_number_invite/{id}/{phone_number}">client.messaging().rcs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging/RcService.kt">inviteTestNumber</a>(params)</code>
- <code title="post /messaging/rcs/bulk_capabilities">client.messaging().rcs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging/RcService.kt">listBulkCapabilities</a>(params)</code>
- <code title="get /messaging/rcs/capabilities/{agent_id}/{phone_number}">client.messaging().rcs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging/RcService.kt">retrieveCapabilities</a>(params)</code>

### Agents

Methods:

- <code title="get /messaging/rcs/agents/{id}">client.messaging().rcs().agents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging/rcs/AgentService.kt">retrieve</a>(params)</code>
- <code title="patch /messaging/rcs/agents/{id}">client.messaging().rcs().agents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging/rcs/AgentService.kt">update</a>(params)</code>
- <code title="get /messaging/rcs/agents">client.messaging().rcs().agents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging/rcs/AgentService.kt">list</a>(params)</code>

# MessagingHostedNumberOrders

Methods:

- <code title="post /messaging_hosted_number_orders">client.messagingHostedNumberOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessagingHostedNumberOrderService.kt">create</a>(params)</code>
- <code title="get /messaging_hosted_number_orders/{id}">client.messagingHostedNumberOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessagingHostedNumberOrderService.kt">retrieve</a>(params)</code>
- <code title="get /messaging_hosted_number_orders">client.messagingHostedNumberOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessagingHostedNumberOrderService.kt">list</a>(params)</code>
- <code title="delete /messaging_hosted_number_orders/{id}">client.messagingHostedNumberOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessagingHostedNumberOrderService.kt">delete</a>(params)</code>
- <code title="post /messaging_hosted_number_orders/eligibility_numbers_check">client.messagingHostedNumberOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessagingHostedNumberOrderService.kt">checkEligibility</a>(params)</code>
- <code title="post /messaging_hosted_number_orders/{id}/verification_codes">client.messagingHostedNumberOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessagingHostedNumberOrderService.kt">createVerificationCodes</a>(params)</code>
- <code title="post /messaging_hosted_number_orders/{id}/validation_codes">client.messagingHostedNumberOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessagingHostedNumberOrderService.kt">validateCodes</a>(params)</code>

## Actions

Methods:

- <code title="post /messaging_hosted_number_orders/{id}/actions/file_upload">client.messagingHostedNumberOrders().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaginghostednumberorders/ActionService.kt">uploadFile</a>(params)</code>

# MessagingHostedNumbers

Methods:

- <code title="get /messaging_hosted_numbers/{id}">client.messagingHostedNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessagingHostedNumberService.kt">retrieve</a>(params)</code>
- <code title="patch /messaging_hosted_numbers/{id}">client.messagingHostedNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessagingHostedNumberService.kt">update</a>(params)</code>
- <code title="get /messaging_hosted_numbers">client.messagingHostedNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessagingHostedNumberService.kt">list</a>(params)</code>
- <code title="delete /messaging_hosted_numbers/{id}">client.messagingHostedNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessagingHostedNumberService.kt">delete</a>(params)</code>

# MessagingNumbersBulkUpdates

Methods:

- <code title="post /messaging_numbers_bulk_updates">client.messagingNumbersBulkUpdates().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessagingNumbersBulkUpdateService.kt">create</a>(params)</code>
- <code title="get /messaging_numbers_bulk_updates/{order_id}">client.messagingNumbersBulkUpdates().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessagingNumbersBulkUpdateService.kt">retrieve</a>(params)</code>

# MessagingOptouts

Methods:

- <code title="get /messaging_optouts">client.messagingOptouts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessagingOptoutService.kt">list</a>(params)</code>

# MessagingProfiles

Methods:

- <code title="post /messaging_profiles">client.messagingProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessagingProfileService.kt">create</a>(params)</code>
- <code title="get /messaging_profiles/{id}">client.messagingProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessagingProfileService.kt">retrieve</a>(params)</code>
- <code title="patch /messaging_profiles/{id}">client.messagingProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessagingProfileService.kt">update</a>(params)</code>
- <code title="get /messaging_profiles">client.messagingProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessagingProfileService.kt">list</a>(params)</code>
- <code title="delete /messaging_profiles/{id}">client.messagingProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessagingProfileService.kt">delete</a>(params)</code>
- <code title="get /messaging_profiles/{id}/alphanumeric_sender_ids">client.messagingProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessagingProfileService.kt">listAlphanumericSenderIds</a>(params)</code>
- <code title="get /messaging_profiles/{id}/phone_numbers">client.messagingProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessagingProfileService.kt">listPhoneNumbers</a>(params)</code>
- <code title="get /messaging_profiles/{id}/short_codes">client.messagingProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessagingProfileService.kt">listShortCodes</a>(params)</code>
- <code title="get /messaging_profiles/{id}/metrics">client.messagingProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessagingProfileService.kt">retrieveMetrics</a>(params)</code>

## AutorespConfigs

Methods:

- <code title="post /messaging_profiles/{profile_id}/autoresp_configs">client.messagingProfiles().autorespConfigs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messagingprofiles/AutorespConfigService.kt">create</a>(params)</code>
- <code title="get /messaging_profiles/{profile_id}/autoresp_configs/{autoresp_cfg_id}">client.messagingProfiles().autorespConfigs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messagingprofiles/AutorespConfigService.kt">retrieve</a>(params)</code>
- <code title="put /messaging_profiles/{profile_id}/autoresp_configs/{autoresp_cfg_id}">client.messagingProfiles().autorespConfigs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messagingprofiles/AutorespConfigService.kt">update</a>(params)</code>
- <code title="get /messaging_profiles/{profile_id}/autoresp_configs">client.messagingProfiles().autorespConfigs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messagingprofiles/AutorespConfigService.kt">list</a>(params)</code>
- <code title="delete /messaging_profiles/{profile_id}/autoresp_configs/{autoresp_cfg_id}">client.messagingProfiles().autorespConfigs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messagingprofiles/AutorespConfigService.kt">delete</a>(params)</code>

## Actions

Methods:

- <code title="post /messaging_profiles/{id}/actions/regenerate_secret">client.messagingProfiles().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messagingprofiles/ActionService.kt">regenerateSecret</a>(params)</code>

# MessagingTollfree

## Verification

### Requests

Methods:

- <code title="post /messaging_tollfree/verification/requests">client.messagingTollfree().verification().requests().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messagingtollfree/verification/RequestService.kt">create</a>(params)</code>
- <code title="get /messaging_tollfree/verification/requests/{id}">client.messagingTollfree().verification().requests().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messagingtollfree/verification/RequestService.kt">retrieve</a>(params)</code>
- <code title="patch /messaging_tollfree/verification/requests/{id}">client.messagingTollfree().verification().requests().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messagingtollfree/verification/RequestService.kt">update</a>(params)</code>
- <code title="get /messaging_tollfree/verification/requests">client.messagingTollfree().verification().requests().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messagingtollfree/verification/RequestService.kt">list</a>(params)</code>
- <code title="delete /messaging_tollfree/verification/requests/{id}">client.messagingTollfree().verification().requests().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messagingtollfree/verification/RequestService.kt">delete</a>(params)</code>

# MessagingUrlDomains

Methods:

- <code title="get /messaging_url_domains">client.messagingUrlDomains().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessagingUrlDomainService.kt">list</a>(params)</code>

# MobileNetworkOperators

Methods:

- <code title="get /mobile_network_operators">client.mobileNetworkOperators().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MobileNetworkOperatorService.kt">list</a>(params)</code>

# MobilePushCredentials

Methods:

- <code title="post /mobile_push_credentials">client.mobilePushCredentials().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MobilePushCredentialService.kt">create</a>(params)</code>
- <code title="get /mobile_push_credentials/{push_credential_id}">client.mobilePushCredentials().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MobilePushCredentialService.kt">retrieve</a>(params)</code>
- <code title="get /mobile_push_credentials">client.mobilePushCredentials().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MobilePushCredentialService.kt">list</a>(params)</code>
- <code title="delete /mobile_push_credentials/{push_credential_id}">client.mobilePushCredentials().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MobilePushCredentialService.kt">delete</a>(params)</code>

# NetworkCoverage

Methods:

- <code title="get /network_coverage">client.networkCoverage().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NetworkCoverageService.kt">list</a>(params)</code>

# Networks

Methods:

- <code title="post /networks">client.networks().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NetworkService.kt">create</a>(params)</code>
- <code title="get /networks/{id}">client.networks().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NetworkService.kt">retrieve</a>(params)</code>
- <code title="patch /networks/{id}">client.networks().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NetworkService.kt">update</a>(params)</code>
- <code title="get /networks">client.networks().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NetworkService.kt">list</a>(params)</code>
- <code title="delete /networks/{id}">client.networks().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NetworkService.kt">delete</a>(params)</code>
- <code title="get /networks/{id}/network_interfaces">client.networks().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NetworkService.kt">listInterfaces</a>(params)</code>

## DefaultGateway

Methods:

- <code title="post /networks/{id}/default_gateway">client.networks().defaultGateway().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/networks/DefaultGatewayService.kt">create</a>(params)</code>
- <code title="get /networks/{id}/default_gateway">client.networks().defaultGateway().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/networks/DefaultGatewayService.kt">retrieve</a>(params)</code>
- <code title="delete /networks/{id}/default_gateway">client.networks().defaultGateway().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/networks/DefaultGatewayService.kt">delete</a>(params)</code>

# NotificationChannels

Methods:

- <code title="post /notification_channels">client.notificationChannels().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NotificationChannelService.kt">create</a>(params)</code>
- <code title="get /notification_channels/{id}">client.notificationChannels().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NotificationChannelService.kt">retrieve</a>(params)</code>
- <code title="get /notification_channels">client.notificationChannels().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NotificationChannelService.kt">list</a>(params)</code>
- <code title="delete /notification_channels/{id}">client.notificationChannels().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NotificationChannelService.kt">delete</a>(params)</code>

# NotificationEventConditions

Methods:

- <code title="get /notification_event_conditions">client.notificationEventConditions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NotificationEventConditionService.kt">list</a>(params)</code>

# NotificationEvents

Methods:

- <code title="get /notification_events">client.notificationEvents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NotificationEventService.kt">list</a>(params)</code>

# NotificationProfiles

Methods:

- <code title="post /notification_profiles">client.notificationProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NotificationProfileService.kt">create</a>(params)</code>
- <code title="get /notification_profiles/{id}">client.notificationProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NotificationProfileService.kt">retrieve</a>(params)</code>
- <code title="patch /notification_profiles/{id}">client.notificationProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NotificationProfileService.kt">update</a>(params)</code>
- <code title="get /notification_profiles">client.notificationProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NotificationProfileService.kt">list</a>(params)</code>
- <code title="delete /notification_profiles/{id}">client.notificationProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NotificationProfileService.kt">delete</a>(params)</code>

# NotificationSettings

Methods:

- <code title="post /notification_settings">client.notificationSettings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NotificationSettingService.kt">create</a>(params)</code>
- <code title="get /notification_settings/{id}">client.notificationSettings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NotificationSettingService.kt">retrieve</a>(params)</code>
- <code title="get /notification_settings">client.notificationSettings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NotificationSettingService.kt">list</a>(params)</code>
- <code title="delete /notification_settings/{id}">client.notificationSettings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NotificationSettingService.kt">delete</a>(params)</code>

# NumberBlockOrders

Methods:

- <code title="post /number_block_orders">client.numberBlockOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NumberBlockOrderService.kt">create</a>(params)</code>
- <code title="get /number_block_orders/{number_block_order_id}">client.numberBlockOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NumberBlockOrderService.kt">retrieve</a>(params)</code>
- <code title="get /number_block_orders">client.numberBlockOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NumberBlockOrderService.kt">list</a>(params)</code>

# NumberLookup

Methods:

- <code title="get /number_lookup/{phone_number}">client.numberLookup().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NumberLookupService.kt">retrieve</a>(params)</code>

# NumberOrderPhoneNumbers

Methods:

- <code title="get /number_order_phone_numbers/{number_order_phone_number_id}">client.numberOrderPhoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NumberOrderPhoneNumberService.kt">retrieve</a>(params)</code>
- <code title="get /number_order_phone_numbers">client.numberOrderPhoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NumberOrderPhoneNumberService.kt">list</a>(params)</code>
- <code title="post /number_order_phone_numbers/{id}/requirement_group">client.numberOrderPhoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NumberOrderPhoneNumberService.kt">updateRequirementGroup</a>(params)</code>
- <code title="patch /number_order_phone_numbers/{number_order_phone_number_id}">client.numberOrderPhoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NumberOrderPhoneNumberService.kt">updateRequirements</a>(params)</code>

# NumberOrders

Methods:

- <code title="post /number_orders">client.numberOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NumberOrderService.kt">create</a>(params)</code>
- <code title="get /number_orders/{number_order_id}">client.numberOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NumberOrderService.kt">retrieve</a>(params)</code>
- <code title="patch /number_orders/{number_order_id}">client.numberOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NumberOrderService.kt">update</a>(params)</code>
- <code title="get /number_orders">client.numberOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NumberOrderService.kt">list</a>(params)</code>

# NumberReservations

Methods:

- <code title="post /number_reservations">client.numberReservations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NumberReservationService.kt">create</a>(params)</code>
- <code title="get /number_reservations/{number_reservation_id}">client.numberReservations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NumberReservationService.kt">retrieve</a>(params)</code>
- <code title="get /number_reservations">client.numberReservations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NumberReservationService.kt">list</a>(params)</code>

## Actions

Methods:

- <code title="post /number_reservations/{number_reservation_id}/actions/extend">client.numberReservations().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/numberreservations/ActionService.kt">extend</a>(params)</code>

# NumbersFeatures

Methods:

- <code title="post /numbers_features">client.numbersFeatures().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NumbersFeatureService.kt">create</a>(params)</code>

# OperatorConnect

## Actions

Methods:

- <code title="post /operator_connect/actions/refresh">client.operatorConnect().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/operatorconnect/ActionService.kt">refresh</a>()</code>

# OtaUpdates

Methods:

- <code title="get /ota_updates/{id}">client.otaUpdates().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/OtaUpdateService.kt">retrieve</a>(params)</code>
- <code title="get /ota_updates">client.otaUpdates().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/OtaUpdateService.kt">list</a>(params)</code>

# OutboundVoiceProfiles

Methods:

- <code title="post /outbound_voice_profiles">client.outboundVoiceProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/OutboundVoiceProfileService.kt">create</a>(params)</code>
- <code title="get /outbound_voice_profiles/{id}">client.outboundVoiceProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/OutboundVoiceProfileService.kt">retrieve</a>(params)</code>
- <code title="patch /outbound_voice_profiles/{id}">client.outboundVoiceProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/OutboundVoiceProfileService.kt">update</a>(params)</code>
- <code title="get /outbound_voice_profiles">client.outboundVoiceProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/OutboundVoiceProfileService.kt">list</a>(params)</code>
- <code title="delete /outbound_voice_profiles/{id}">client.outboundVoiceProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/OutboundVoiceProfileService.kt">delete</a>(params)</code>

# Payment

Methods:

- <code title="post /payment/stored_payment_transactions">client.payment().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PaymentService.kt">createStoredPaymentTransaction</a>(params)</code>

## AutoRechargePrefs

Methods:

- <code title="patch /payment/auto_recharge_prefs">client.payment().autoRechargePrefs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/payment/AutoRechargePrefService.kt">update</a>(params)</code>
- <code title="get /payment/auto_recharge_prefs">client.payment().autoRechargePrefs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/payment/AutoRechargePrefService.kt">list</a>()</code>

# PhoneNumberBlocks

## Jobs

Methods:

- <code title="get /phone_number_blocks/jobs/{id}">client.phoneNumberBlocks().jobs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/phonenumberblocks/JobService.kt">retrieve</a>(params)</code>
- <code title="get /phone_number_blocks/jobs">client.phoneNumberBlocks().jobs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/phonenumberblocks/JobService.kt">list</a>(params)</code>
- <code title="post /phone_number_blocks/jobs/delete_phone_number_block">client.phoneNumberBlocks().jobs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/phonenumberblocks/JobService.kt">deletePhoneNumberBlock</a>(params)</code>

# PhoneNumbers

Methods:

- <code title="get /phone_numbers/{id}">client.phoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PhoneNumberService.kt">retrieve</a>(params)</code>
- <code title="patch /phone_numbers/{id}">client.phoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PhoneNumberService.kt">update</a>(params)</code>
- <code title="get /phone_numbers">client.phoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PhoneNumberService.kt">list</a>(params)</code>
- <code title="delete /phone_numbers/{id}">client.phoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PhoneNumberService.kt">delete</a>(params)</code>
- <code title="get /phone_numbers/slim">client.phoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PhoneNumberService.kt">slimList</a>(params)</code>

## Actions

Methods:

- <code title="patch /phone_numbers/{id}/actions/bundle_status_change">client.phoneNumbers().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/phonenumbers/ActionService.kt">changeBundleStatus</a>(params)</code>
- <code title="post /phone_numbers/{id}/actions/enable_emergency">client.phoneNumbers().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/phonenumbers/ActionService.kt">enableEmergency</a>(params)</code>
- <code title="patch /phone_numbers/{id}/actions/disable_pidflo_mime">client.phoneNumbers().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/phonenumbers/ActionService.kt">updateDisablePidfloMime</a>(params)</code>
- <code title="patch /phone_numbers/{id}/actions/enable_pidflo_mime">client.phoneNumbers().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/phonenumbers/ActionService.kt">updateEnablePidfloMime</a>(params)</code>
- <code title="post /phone_numbers/actions/verify_ownership">client.phoneNumbers().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/phonenumbers/ActionService.kt">verifyOwnership</a>(params)</code>

## CsvDownloads

Methods:

- <code title="post /phone_numbers/csv_downloads">client.phoneNumbers().csvDownloads().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/phonenumbers/CsvDownloadService.kt">create</a>(params)</code>
- <code title="get /phone_numbers/csv_downloads/{id}">client.phoneNumbers().csvDownloads().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/phonenumbers/CsvDownloadService.kt">retrieve</a>(params)</code>
- <code title="get /phone_numbers/csv_downloads">client.phoneNumbers().csvDownloads().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/phonenumbers/CsvDownloadService.kt">list</a>(params)</code>

## Jobs

Methods:

- <code title="get /phone_numbers/jobs/{id}">client.phoneNumbers().jobs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/phonenumbers/JobService.kt">retrieve</a>(params)</code>
- <code title="get /phone_numbers/jobs">client.phoneNumbers().jobs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/phonenumbers/JobService.kt">list</a>(params)</code>
- <code title="post /phone_numbers/jobs/delete_phone_numbers">client.phoneNumbers().jobs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/phonenumbers/JobService.kt">deleteBatch</a>(params)</code>
- <code title="post /phone_numbers/jobs/update_phone_numbers">client.phoneNumbers().jobs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/phonenumbers/JobService.kt">updateBatch</a>(params)</code>
- <code title="post /phone_numbers/jobs/update_emergency_settings">client.phoneNumbers().jobs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/phonenumbers/JobService.kt">updateEmergencySettingsBatch</a>(params)</code>

## Messaging

Methods:

- <code title="get /phone_numbers/{id}/messaging">client.phoneNumbers().messaging().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/phonenumbers/MessagingService.kt">retrieve</a>(params)</code>
- <code title="patch /phone_numbers/{id}/messaging">client.phoneNumbers().messaging().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/phonenumbers/MessagingService.kt">update</a>(params)</code>
- <code title="get /phone_numbers/messaging">client.phoneNumbers().messaging().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/phonenumbers/MessagingService.kt">list</a>(params)</code>

## Voice

Methods:

- <code title="get /phone_numbers/{id}/voice">client.phoneNumbers().voice().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/phonenumbers/VoiceService.kt">retrieve</a>(params)</code>
- <code title="patch /phone_numbers/{id}/voice">client.phoneNumbers().voice().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/phonenumbers/VoiceService.kt">update</a>(params)</code>
- <code title="get /phone_numbers/voice">client.phoneNumbers().voice().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/phonenumbers/VoiceService.kt">list</a>(params)</code>

## Voicemail

Methods:

- <code title="post /phone_numbers/{phone_number_id}/voicemail">client.phoneNumbers().voicemail().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/phonenumbers/VoicemailService.kt">create</a>(params)</code>
- <code title="get /phone_numbers/{phone_number_id}/voicemail">client.phoneNumbers().voicemail().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/phonenumbers/VoicemailService.kt">retrieve</a>(params)</code>
- <code title="patch /phone_numbers/{phone_number_id}/voicemail">client.phoneNumbers().voicemail().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/phonenumbers/VoicemailService.kt">update</a>(params)</code>

# PhoneNumbersRegulatoryRequirements

Methods:

- <code title="get /phone_numbers_regulatory_requirements">client.phoneNumbersRegulatoryRequirements().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PhoneNumbersRegulatoryRequirementService.kt">retrieve</a>(params)</code>

# PortabilityChecks

Methods:

- <code title="post /portability_checks">client.portabilityChecks().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PortabilityCheckService.kt">run</a>(params)</code>

# Porting

Methods:

- <code title="get /porting/uk_carriers">client.porting().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PortingService.kt">listUkCarriers</a>()</code>

## Events

Methods:

- <code title="get /porting/events/{id}">client.porting().events().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/porting/EventService.kt">retrieve</a>(params)</code>
- <code title="get /porting/events">client.porting().events().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/porting/EventService.kt">list</a>(params)</code>
- <code title="post /porting/events/{id}/republish">client.porting().events().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/porting/EventService.kt">republish</a>(params)</code>

## Reports

Methods:

- <code title="post /porting/reports">client.porting().reports().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/porting/ReportService.kt">create</a>(params)</code>
- <code title="get /porting/reports/{id}">client.porting().reports().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/porting/ReportService.kt">retrieve</a>(params)</code>
- <code title="get /porting/reports">client.porting().reports().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/porting/ReportService.kt">list</a>(params)</code>

## LoaConfigurations

Methods:

- <code title="post /porting/loa_configurations">client.porting().loaConfigurations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/porting/LoaConfigurationService.kt">create</a>(params)</code>
- <code title="get /porting/loa_configurations/{id}">client.porting().loaConfigurations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/porting/LoaConfigurationService.kt">retrieve</a>(params)</code>
- <code title="patch /porting/loa_configurations/{id}">client.porting().loaConfigurations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/porting/LoaConfigurationService.kt">update</a>(params)</code>
- <code title="get /porting/loa_configurations">client.porting().loaConfigurations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/porting/LoaConfigurationService.kt">list</a>(params)</code>
- <code title="delete /porting/loa_configurations/{id}">client.porting().loaConfigurations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/porting/LoaConfigurationService.kt">delete</a>(params)</code>
- <code title="post /porting/loa_configurations/preview">client.porting().loaConfigurations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/porting/LoaConfigurationService.kt">preview</a>(params)</code>
- <code title="post /porting/loa_configurations/preview">client.porting().loaConfigurations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/porting/LoaConfigurationService.kt">preview0</a>(params)</code>
- <code title="get /porting/loa_configurations/{id}/preview">client.porting().loaConfigurations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/porting/LoaConfigurationService.kt">preview1</a>(params)</code>

# PortingOrders

Methods:

- <code title="post /porting_orders">client.portingOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PortingOrderService.kt">create</a>(params)</code>
- <code title="get /porting_orders/{id}">client.portingOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PortingOrderService.kt">retrieve</a>(params)</code>
- <code title="patch /porting_orders/{id}">client.portingOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PortingOrderService.kt">update</a>(params)</code>
- <code title="get /porting_orders">client.portingOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PortingOrderService.kt">list</a>(params)</code>
- <code title="delete /porting_orders/{id}">client.portingOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PortingOrderService.kt">delete</a>(params)</code>
- <code title="get /porting_orders/{id}/allowed_foc_windows">client.portingOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PortingOrderService.kt">retrieveAllowedFocWindows</a>(params)</code>
- <code title="get /porting_orders/exception_types">client.portingOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PortingOrderService.kt">retrieveExceptionTypes</a>()</code>
- <code title="get /porting_orders/{id}/loa_template">client.portingOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PortingOrderService.kt">retrieveLoaTemplate</a>(params)</code>
- <code title="get /porting_orders/{id}/requirements">client.portingOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PortingOrderService.kt">retrieveRequirements</a>(params)</code>
- <code title="get /porting_orders/{id}/sub_request">client.portingOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PortingOrderService.kt">retrieveSubRequest</a>(params)</code>

## PhoneNumberConfigurations

Methods:

- <code title="post /porting_orders/phone_number_configurations">client.portingOrders().phoneNumberConfigurations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portingorders/PhoneNumberConfigurationService.kt">create</a>(params)</code>
- <code title="get /porting_orders/phone_number_configurations">client.portingOrders().phoneNumberConfigurations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portingorders/PhoneNumberConfigurationService.kt">list</a>(params)</code>

## Actions

Methods:

- <code title="post /porting_orders/{id}/actions/activate">client.portingOrders().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portingorders/ActionService.kt">activate</a>(params)</code>
- <code title="post /porting_orders/{id}/actions/cancel">client.portingOrders().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portingorders/ActionService.kt">cancel</a>(params)</code>
- <code title="post /porting_orders/{id}/actions/confirm">client.portingOrders().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portingorders/ActionService.kt">confirm</a>(params)</code>
- <code title="post /porting_orders/{id}/actions/share">client.portingOrders().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portingorders/ActionService.kt">share</a>(params)</code>

## ActivationJobs

Methods:

- <code title="get /porting_orders/{id}/activation_jobs/{activationJobId}">client.portingOrders().activationJobs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portingorders/ActivationJobService.kt">retrieve</a>(params)</code>
- <code title="patch /porting_orders/{id}/activation_jobs/{activationJobId}">client.portingOrders().activationJobs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portingorders/ActivationJobService.kt">update</a>(params)</code>
- <code title="get /porting_orders/{id}/activation_jobs">client.portingOrders().activationJobs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portingorders/ActivationJobService.kt">list</a>(params)</code>

## AdditionalDocuments

Methods:

- <code title="post /porting_orders/{id}/additional_documents">client.portingOrders().additionalDocuments().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portingorders/AdditionalDocumentService.kt">create</a>(params)</code>
- <code title="get /porting_orders/{id}/additional_documents">client.portingOrders().additionalDocuments().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portingorders/AdditionalDocumentService.kt">list</a>(params)</code>
- <code title="delete /porting_orders/{id}/additional_documents/{additional_document_id}">client.portingOrders().additionalDocuments().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portingorders/AdditionalDocumentService.kt">delete</a>(params)</code>

## Comments

Methods:

- <code title="post /porting_orders/{id}/comments">client.portingOrders().comments().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portingorders/CommentService.kt">create</a>(params)</code>
- <code title="get /porting_orders/{id}/comments">client.portingOrders().comments().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portingorders/CommentService.kt">list</a>(params)</code>

## VerificationCodes

Methods:

- <code title="get /porting_orders/{id}/verification_codes">client.portingOrders().verificationCodes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portingorders/VerificationCodeService.kt">list</a>(params)</code>
- <code title="post /porting_orders/{id}/verification_codes/send">client.portingOrders().verificationCodes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portingorders/VerificationCodeService.kt">send</a>(params)</code>
- <code title="post /porting_orders/{id}/verification_codes/verify">client.portingOrders().verificationCodes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portingorders/VerificationCodeService.kt">verify</a>(params)</code>

## ActionRequirements

Methods:

- <code title="get /porting_orders/{porting_order_id}/action_requirements">client.portingOrders().actionRequirements().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portingorders/ActionRequirementService.kt">list</a>(params)</code>
- <code title="post /porting_orders/{porting_order_id}/action_requirements/{id}/initiate">client.portingOrders().actionRequirements().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portingorders/ActionRequirementService.kt">initiate</a>(params)</code>

## AssociatedPhoneNumbers

Methods:

- <code title="post /porting_orders/{porting_order_id}/associated_phone_numbers">client.portingOrders().associatedPhoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portingorders/AssociatedPhoneNumberService.kt">create</a>(params)</code>
- <code title="get /porting_orders/{porting_order_id}/associated_phone_numbers">client.portingOrders().associatedPhoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portingorders/AssociatedPhoneNumberService.kt">list</a>(params)</code>
- <code title="delete /porting_orders/{porting_order_id}/associated_phone_numbers/{id}">client.portingOrders().associatedPhoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portingorders/AssociatedPhoneNumberService.kt">delete</a>(params)</code>

## PhoneNumberBlocks

Methods:

- <code title="post /porting_orders/{porting_order_id}/phone_number_blocks">client.portingOrders().phoneNumberBlocks().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portingorders/PhoneNumberBlockService.kt">create</a>(params)</code>
- <code title="get /porting_orders/{porting_order_id}/phone_number_blocks">client.portingOrders().phoneNumberBlocks().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portingorders/PhoneNumberBlockService.kt">list</a>(params)</code>
- <code title="delete /porting_orders/{porting_order_id}/phone_number_blocks/{id}">client.portingOrders().phoneNumberBlocks().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portingorders/PhoneNumberBlockService.kt">delete</a>(params)</code>

## PhoneNumberExtensions

Methods:

- <code title="post /porting_orders/{porting_order_id}/phone_number_extensions">client.portingOrders().phoneNumberExtensions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portingorders/PhoneNumberExtensionService.kt">create</a>(params)</code>
- <code title="get /porting_orders/{porting_order_id}/phone_number_extensions">client.portingOrders().phoneNumberExtensions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portingorders/PhoneNumberExtensionService.kt">list</a>(params)</code>
- <code title="delete /porting_orders/{porting_order_id}/phone_number_extensions/{id}">client.portingOrders().phoneNumberExtensions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portingorders/PhoneNumberExtensionService.kt">delete</a>(params)</code>

# PortingPhoneNumbers

Methods:

- <code title="get /porting_phone_numbers">client.portingPhoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PortingPhoneNumberService.kt">list</a>(params)</code>

# Portouts

Methods:

- <code title="get /portouts/{id}">client.portouts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PortoutService.kt">retrieve</a>(params)</code>
- <code title="get /portouts">client.portouts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PortoutService.kt">list</a>(params)</code>
- <code title="get /portouts/rejections/{portout_id}">client.portouts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PortoutService.kt">listRejectionCodes</a>(params)</code>
- <code title="patch /portouts/{id}/{status}">client.portouts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PortoutService.kt">updateStatus</a>(params)</code>

## Events

Methods:

- <code title="get /portouts/events/{id}">client.portouts().events().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portouts/EventService.kt">retrieve</a>(params)</code>
- <code title="get /portouts/events">client.portouts().events().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portouts/EventService.kt">list</a>(params)</code>
- <code title="post /portouts/events/{id}/republish">client.portouts().events().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portouts/EventService.kt">republish</a>(params)</code>

## Reports

Methods:

- <code title="post /portouts/reports">client.portouts().reports().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portouts/ReportService.kt">create</a>(params)</code>
- <code title="get /portouts/reports/{id}">client.portouts().reports().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portouts/ReportService.kt">retrieve</a>(params)</code>
- <code title="get /portouts/reports">client.portouts().reports().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portouts/ReportService.kt">list</a>(params)</code>

## Comments

Methods:

- <code title="post /portouts/{id}/comments">client.portouts().comments().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portouts/CommentService.kt">create</a>(params)</code>
- <code title="get /portouts/{id}/comments">client.portouts().comments().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portouts/CommentService.kt">list</a>(params)</code>

## SupportingDocuments

Methods:

- <code title="post /portouts/{id}/supporting_documents">client.portouts().supportingDocuments().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portouts/SupportingDocumentService.kt">create</a>(params)</code>
- <code title="get /portouts/{id}/supporting_documents">client.portouts().supportingDocuments().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/portouts/SupportingDocumentService.kt">list</a>(params)</code>

# PrivateWirelessGateways

Methods:

- <code title="post /private_wireless_gateways">client.privateWirelessGateways().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PrivateWirelessGatewayService.kt">create</a>(params)</code>
- <code title="get /private_wireless_gateways/{id}">client.privateWirelessGateways().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PrivateWirelessGatewayService.kt">retrieve</a>(params)</code>
- <code title="get /private_wireless_gateways">client.privateWirelessGateways().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PrivateWirelessGatewayService.kt">list</a>(params)</code>
- <code title="delete /private_wireless_gateways/{id}">client.privateWirelessGateways().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PrivateWirelessGatewayService.kt">delete</a>(params)</code>

# PublicInternetGateways

Methods:

- <code title="post /public_internet_gateways">client.publicInternetGateways().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PublicInternetGatewayService.kt">create</a>(params)</code>
- <code title="get /public_internet_gateways/{id}">client.publicInternetGateways().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PublicInternetGatewayService.kt">retrieve</a>(params)</code>
- <code title="get /public_internet_gateways">client.publicInternetGateways().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PublicInternetGatewayService.kt">list</a>(params)</code>
- <code title="delete /public_internet_gateways/{id}">client.publicInternetGateways().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PublicInternetGatewayService.kt">delete</a>(params)</code>

# Queues

Methods:

- <code title="post /queues">client.queues().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/QueueService.kt">create</a>(params)</code>
- <code title="get /queues/{queue_name}">client.queues().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/QueueService.kt">retrieve</a>(params)</code>
- <code title="post /queues/{queue_name}">client.queues().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/QueueService.kt">update</a>(params)</code>
- <code title="get /queues">client.queues().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/QueueService.kt">list</a>(params)</code>
- <code title="delete /queues/{queue_name}">client.queues().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/QueueService.kt">delete</a>(params)</code>

## Calls

Methods:

- <code title="get /queues/{queue_name}/calls/{call_control_id}">client.queues().calls().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/queues/CallService.kt">retrieve</a>(params)</code>
- <code title="patch /queues/{queue_name}/calls/{call_control_id}">client.queues().calls().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/queues/CallService.kt">update</a>(params)</code>
- <code title="get /queues/{queue_name}/calls">client.queues().calls().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/queues/CallService.kt">list</a>(params)</code>
- <code title="delete /queues/{queue_name}/calls/{call_control_id}">client.queues().calls().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/queues/CallService.kt">remove</a>(params)</code>

# Rcs

## Agents

Methods:

- <code title="post /rcs/agents">client.rcs().agents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/rcs/AgentService.kt">create</a>(params)</code>
- <code title="get /rcs/agents/{id}">client.rcs().agents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/rcs/AgentService.kt">retrieve</a>(params)</code>
- <code title="patch /rcs/agents/{id}">client.rcs().agents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/rcs/AgentService.kt">update</a>(params)</code>
- <code title="get /rcs/agents">client.rcs().agents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/rcs/AgentService.kt">list</a>(params)</code>
- <code title="post /rcs/agents/{id}/launch">client.rcs().agents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/rcs/AgentService.kt">launch</a>(params)</code>
- <code title="get /rcs/agents/{id}/carrier_approvals">client.rcs().agents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/rcs/AgentService.kt">retrieveCarrierApprovals</a>(params)</code>
- <code title="post /rcs/agents/{id}/submit">client.rcs().agents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/rcs/AgentService.kt">submit</a>(params)</code>

### TestDevices

Methods:

- <code title="post /rcs/agents/{id}/test_devices">client.rcs().agents().testDevices().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/rcs/agents/TestDeviceService.kt">create</a>(params)</code>
- <code title="get /rcs/agents/{id}/test_devices">client.rcs().agents().testDevices().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/rcs/agents/TestDeviceService.kt">list</a>(params)</code>
- <code title="delete /rcs/agents/{id}/test_devices/{test_device_id}">client.rcs().agents().testDevices().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/rcs/agents/TestDeviceService.kt">delete</a>(params)</code>

## Brands

Methods:

- <code title="post /rcs/brands">client.rcs().brands().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/rcs/BrandService.kt">create</a>(params)</code>
- <code title="get /rcs/brands/{id}">client.rcs().brands().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/rcs/BrandService.kt">retrieve</a>(params)</code>
- <code title="patch /rcs/brands/{id}">client.rcs().brands().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/rcs/BrandService.kt">update</a>(params)</code>
- <code title="get /rcs/brands">client.rcs().brands().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/rcs/BrandService.kt">list</a>()</code>
- <code title="post /rcs/brands/{id}/submit">client.rcs().brands().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/rcs/BrandService.kt">submit</a>(params)</code>

# RecordingTranscriptions

Methods:

- <code title="get /recording_transcriptions/{recording_transcription_id}">client.recordingTranscriptions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RecordingTranscriptionService.kt">retrieve</a>(params)</code>
- <code title="get /recording_transcriptions">client.recordingTranscriptions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RecordingTranscriptionService.kt">list</a>(params)</code>
- <code title="delete /recording_transcriptions/{recording_transcription_id}">client.recordingTranscriptions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RecordingTranscriptionService.kt">delete</a>(params)</code>

# Recordings

Methods:

- <code title="get /recordings/{recording_id}">client.recordings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RecordingService.kt">retrieve</a>(params)</code>
- <code title="get /recordings">client.recordings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RecordingService.kt">list</a>(params)</code>
- <code title="delete /recordings/{recording_id}">client.recordings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RecordingService.kt">delete</a>(params)</code>

## Actions

Methods:

- <code title="post /recordings/actions/delete">client.recordings().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/recordings/ActionService.kt">delete</a>(params)</code>

# Regions

Methods:

- <code title="get /regions">client.regions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RegionService.kt">list</a>()</code>

# RegulatoryRequirements

Methods:

- <code title="get /regulatory_requirements">client.regulatoryRequirements().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RegulatoryRequirementService.kt">retrieve</a>(params)</code>

# Reports

## CdrUsageReports

Methods:

- <code title="get /reports/cdr_usage_reports/sync">client.reports().cdrUsageReports().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/reports/CdrUsageReportService.kt">fetchSync</a>(params)</code>

## MdrUsageReports

Methods:

- <code title="post /reports/mdr_usage_reports">client.reports().mdrUsageReports().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/reports/MdrUsageReportService.kt">create</a>(params)</code>
- <code title="get /reports/mdr_usage_reports/{id}">client.reports().mdrUsageReports().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/reports/MdrUsageReportService.kt">retrieve</a>(params)</code>
- <code title="get /reports/mdr_usage_reports">client.reports().mdrUsageReports().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/reports/MdrUsageReportService.kt">list</a>(params)</code>
- <code title="delete /reports/mdr_usage_reports/{id}">client.reports().mdrUsageReports().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/reports/MdrUsageReportService.kt">delete</a>(params)</code>
- <code title="get /reports/mdr_usage_reports/sync">client.reports().mdrUsageReports().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/reports/MdrUsageReportService.kt">fetchSync</a>(params)</code>

# SpeechToText

Methods:

- <code title="get /speech-to-text/providers">client.speechToText().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SpeechToTextService.kt">listProviders</a>(params)</code>
- <code title="get /speech-to-text/transcription">client.speechToText().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SpeechToTextService.kt">retrieveTranscription</a>(params)</code>

# RequirementGroups

Methods:

- <code title="post /requirement_groups">client.requirementGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RequirementGroupService.kt">create</a>(params)</code>
- <code title="get /requirement_groups/{id}">client.requirementGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RequirementGroupService.kt">retrieve</a>(params)</code>
- <code title="patch /requirement_groups/{id}">client.requirementGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RequirementGroupService.kt">update</a>(params)</code>
- <code title="get /requirement_groups">client.requirementGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RequirementGroupService.kt">list</a>(params)</code>
- <code title="delete /requirement_groups/{id}">client.requirementGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RequirementGroupService.kt">delete</a>(params)</code>
- <code title="post /requirement_groups/{id}/submit_for_approval">client.requirementGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RequirementGroupService.kt">submitForApproval</a>(params)</code>

# RequirementTypes

Methods:

- <code title="get /requirement_types/{id}">client.requirementTypes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RequirementTypeService.kt">retrieve</a>(params)</code>
- <code title="get /requirement_types">client.requirementTypes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RequirementTypeService.kt">list</a>(params)</code>

# Requirements

Methods:

- <code title="get /requirements/{id}">client.requirements().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RequirementService.kt">retrieve</a>(params)</code>
- <code title="get /requirements">client.requirements().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RequirementService.kt">list</a>(params)</code>

# RoomCompositions

Methods:

- <code title="post /room_compositions">client.roomCompositions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RoomCompositionService.kt">create</a>(params)</code>
- <code title="get /room_compositions/{room_composition_id}">client.roomCompositions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RoomCompositionService.kt">retrieve</a>(params)</code>
- <code title="get /room_compositions">client.roomCompositions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RoomCompositionService.kt">list</a>(params)</code>
- <code title="delete /room_compositions/{room_composition_id}">client.roomCompositions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RoomCompositionService.kt">delete</a>(params)</code>

# RoomParticipants

Methods:

- <code title="get /room_participants/{room_participant_id}">client.roomParticipants().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RoomParticipantService.kt">retrieve</a>(params)</code>
- <code title="get /room_participants">client.roomParticipants().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RoomParticipantService.kt">list</a>(params)</code>

# RoomRecordings

Methods:

- <code title="get /room_recordings/{room_recording_id}">client.roomRecordings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RoomRecordingService.kt">retrieve</a>(params)</code>
- <code title="get /room_recordings">client.roomRecordings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RoomRecordingService.kt">list</a>(params)</code>
- <code title="delete /room_recordings/{room_recording_id}">client.roomRecordings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RoomRecordingService.kt">delete</a>(params)</code>
- <code title="delete /room_recordings">client.roomRecordings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RoomRecordingService.kt">deleteBulk</a>(params)</code>

# Rooms

Methods:

- <code title="post /rooms">client.rooms().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RoomService.kt">create</a>(params)</code>
- <code title="get /rooms/{room_id}">client.rooms().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RoomService.kt">retrieve</a>(params)</code>
- <code title="patch /rooms/{room_id}">client.rooms().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RoomService.kt">update</a>(params)</code>
- <code title="get /rooms">client.rooms().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RoomService.kt">list</a>(params)</code>
- <code title="delete /rooms/{room_id}">client.rooms().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/RoomService.kt">delete</a>(params)</code>

## Actions

Methods:

- <code title="post /rooms/{room_id}/actions/generate_join_client_token">client.rooms().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/rooms/ActionService.kt">generateJoinClientToken</a>(params)</code>
- <code title="post /rooms/{room_id}/actions/refresh_client_token">client.rooms().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/rooms/ActionService.kt">refreshClientToken</a>(params)</code>

## Sessions

Methods:

- <code title="get /room_sessions/{room_session_id}">client.rooms().sessions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/rooms/SessionService.kt">retrieve</a>(params)</code>
- <code title="get /room_sessions">client.rooms().sessions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/rooms/SessionService.kt">list0</a>(params)</code>
- <code title="get /rooms/{room_id}/sessions">client.rooms().sessions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/rooms/SessionService.kt">list1</a>(params)</code>
- <code title="get /room_sessions/{room_session_id}/participants">client.rooms().sessions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/rooms/SessionService.kt">retrieveParticipants</a>(params)</code>

### Actions

Methods:

- <code title="post /room_sessions/{room_session_id}/actions/end">client.rooms().sessions().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/rooms/sessions/ActionService.kt">end</a>(params)</code>
- <code title="post /room_sessions/{room_session_id}/actions/kick">client.rooms().sessions().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/rooms/sessions/ActionService.kt">kick</a>(params)</code>
- <code title="post /room_sessions/{room_session_id}/actions/mute">client.rooms().sessions().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/rooms/sessions/ActionService.kt">mute</a>(params)</code>
- <code title="post /room_sessions/{room_session_id}/actions/unmute">client.rooms().sessions().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/rooms/sessions/ActionService.kt">unmute</a>(params)</code>

# Seti

Methods:

- <code title="get /seti/black_box_test_results">client.seti().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SetiService.kt">retrieveBlackBoxTestResults</a>(params)</code>

# ShortCodes

Methods:

- <code title="get /short_codes/{id}">client.shortCodes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ShortCodeService.kt">retrieve</a>(params)</code>
- <code title="patch /short_codes/{id}">client.shortCodes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ShortCodeService.kt">update</a>(params)</code>
- <code title="get /short_codes">client.shortCodes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ShortCodeService.kt">list</a>(params)</code>

# SimCardDataUsageNotifications

Methods:

- <code title="post /sim_card_data_usage_notifications">client.simCardDataUsageNotifications().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SimCardDataUsageNotificationService.kt">create</a>(params)</code>
- <code title="get /sim_card_data_usage_notifications/{id}">client.simCardDataUsageNotifications().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SimCardDataUsageNotificationService.kt">retrieve</a>(params)</code>
- <code title="patch /sim_card_data_usage_notifications/{id}">client.simCardDataUsageNotifications().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SimCardDataUsageNotificationService.kt">update</a>(params)</code>
- <code title="get /sim_card_data_usage_notifications">client.simCardDataUsageNotifications().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SimCardDataUsageNotificationService.kt">list</a>(params)</code>
- <code title="delete /sim_card_data_usage_notifications/{id}">client.simCardDataUsageNotifications().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SimCardDataUsageNotificationService.kt">delete</a>(params)</code>

# SimCardGroups

Methods:

- <code title="post /sim_card_groups">client.simCardGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SimCardGroupService.kt">create</a>(params)</code>
- <code title="get /sim_card_groups/{id}">client.simCardGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SimCardGroupService.kt">retrieve</a>(params)</code>
- <code title="patch /sim_card_groups/{id}">client.simCardGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SimCardGroupService.kt">update</a>(params)</code>
- <code title="get /sim_card_groups">client.simCardGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SimCardGroupService.kt">list</a>(params)</code>
- <code title="delete /sim_card_groups/{id}">client.simCardGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SimCardGroupService.kt">delete</a>(params)</code>

## Actions

Methods:

- <code title="get /sim_card_group_actions/{id}">client.simCardGroups().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/simcardgroups/ActionService.kt">retrieve</a>(params)</code>
- <code title="get /sim_card_group_actions">client.simCardGroups().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/simcardgroups/ActionService.kt">list</a>(params)</code>
- <code title="post /sim_card_groups/{id}/actions/remove_private_wireless_gateway">client.simCardGroups().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/simcardgroups/ActionService.kt">removePrivateWirelessGateway</a>(params)</code>
- <code title="post /sim_card_groups/{id}/actions/remove_wireless_blocklist">client.simCardGroups().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/simcardgroups/ActionService.kt">removeWirelessBlocklist</a>(params)</code>
- <code title="post /sim_card_groups/{id}/actions/set_private_wireless_gateway">client.simCardGroups().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/simcardgroups/ActionService.kt">setPrivateWirelessGateway</a>(params)</code>
- <code title="post /sim_card_groups/{id}/actions/set_wireless_blocklist">client.simCardGroups().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/simcardgroups/ActionService.kt">setWirelessBlocklist</a>(params)</code>

# SimCardOrderPreview

Methods:

- <code title="post /sim_card_order_preview">client.simCardOrderPreview().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SimCardOrderPreviewService.kt">preview</a>(params)</code>

# SimCardOrders

Methods:

- <code title="post /sim_card_orders">client.simCardOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SimCardOrderService.kt">create</a>(params)</code>
- <code title="get /sim_card_orders/{id}">client.simCardOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SimCardOrderService.kt">retrieve</a>(params)</code>
- <code title="get /sim_card_orders">client.simCardOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SimCardOrderService.kt">list</a>(params)</code>

# SimCards

Methods:

- <code title="get /sim_cards/{id}">client.simCards().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SimCardService.kt">retrieve</a>(params)</code>
- <code title="patch /sim_cards/{id}">client.simCards().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SimCardService.kt">update</a>(params)</code>
- <code title="get /sim_cards">client.simCards().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SimCardService.kt">list</a>(params)</code>
- <code title="delete /sim_cards/{id}">client.simCards().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SimCardService.kt">delete</a>(params)</code>
- <code title="get /sim_cards/{id}/activation_code">client.simCards().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SimCardService.kt">getActivationCode</a>(params)</code>
- <code title="get /sim_cards/{id}/device_details">client.simCards().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SimCardService.kt">getDeviceDetails</a>(params)</code>
- <code title="get /sim_cards/{id}/public_ip">client.simCards().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SimCardService.kt">getPublicIp</a>(params)</code>
- <code title="get /sim_cards/{id}/wireless_connectivity_logs">client.simCards().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SimCardService.kt">listWirelessConnectivityLogs</a>(params)</code>

## Actions

Methods:

- <code title="get /sim_card_actions/{id}">client.simCards().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/simcards/ActionService.kt">retrieve</a>(params)</code>
- <code title="get /sim_card_actions">client.simCards().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/simcards/ActionService.kt">list</a>(params)</code>
- <code title="post /sim_cards/actions/bulk_disable_voice">client.simCards().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/simcards/ActionService.kt">bulkDisableVoice</a>(params)</code>
- <code title="post /sim_cards/actions/bulk_enable_voice">client.simCards().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/simcards/ActionService.kt">bulkEnableVoice</a>(params)</code>
- <code title="post /sim_cards/actions/bulk_set_public_ips">client.simCards().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/simcards/ActionService.kt">bulkSetPublicIps</a>(params)</code>
- <code title="post /sim_cards/{id}/actions/disable">client.simCards().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/simcards/ActionService.kt">disable</a>(params)</code>
- <code title="post /sim_cards/{id}/actions/disable_voice">client.simCards().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/simcards/ActionService.kt">disableVoice</a>(params)</code>
- <code title="post /sim_cards/{id}/actions/enable">client.simCards().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/simcards/ActionService.kt">enable</a>(params)</code>
- <code title="post /sim_cards/{id}/actions/enable_voice">client.simCards().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/simcards/ActionService.kt">enableVoice</a>(params)</code>
- <code title="post /sim_cards/{id}/actions/remove_public_ip">client.simCards().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/simcards/ActionService.kt">removePublicIp</a>(params)</code>
- <code title="post /sim_cards/{id}/actions/set_public_ip">client.simCards().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/simcards/ActionService.kt">setPublicIp</a>(params)</code>
- <code title="post /sim_cards/{id}/actions/set_standby">client.simCards().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/simcards/ActionService.kt">setStandby</a>(params)</code>
- <code title="post /sim_cards/actions/validate_registration_codes">client.simCards().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/simcards/ActionService.kt">validateRegistrationCodes</a>(params)</code>

# SiprecConnectors

Methods:

- <code title="post /siprec_connectors">client.siprecConnectors().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SiprecConnectorService.kt">create</a>(params)</code>
- <code title="get /siprec_connectors/{connector_name}">client.siprecConnectors().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SiprecConnectorService.kt">retrieve</a>(params)</code>
- <code title="delete /siprec_connectors/{connector_name}">client.siprecConnectors().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SiprecConnectorService.kt">delete</a>(params)</code>

# Storage

Methods:

- <code title="get /storage/migration_source_coverage">client.storage().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/StorageService.kt">listMigrationSourceCoverage</a>()</code>

## Buckets

Methods:

- <code title="post /storage/buckets/{bucketName}/{objectName}/presigned_url">client.storage().buckets().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/BucketService.kt">createPresignedUrl</a>(params)</code>

### SslCertificate

Methods:

- <code title="put /storage/buckets/{bucketName}/ssl_certificate">client.storage().buckets().sslCertificate().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/buckets/SslCertificateService.kt">create</a>(params)</code>
- <code title="get /storage/buckets/{bucketName}/ssl_certificate">client.storage().buckets().sslCertificate().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/buckets/SslCertificateService.kt">retrieve</a>(params)</code>
- <code title="delete /storage/buckets/{bucketName}/ssl_certificate">client.storage().buckets().sslCertificate().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/buckets/SslCertificateService.kt">delete</a>(params)</code>

### Usage

Methods:

- <code title="get /storage/buckets/{bucketName}/usage/api">client.storage().buckets().usage().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/buckets/UsageService.kt">getApiUsage</a>(params)</code>
- <code title="get /storage/buckets/{bucketName}/usage/storage">client.storage().buckets().usage().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/buckets/UsageService.kt">getBucketUsage</a>(params)</code>

## MigrationSources

Methods:

- <code title="post /storage/migration_sources">client.storage().migrationSources().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/MigrationSourceService.kt">create</a>(params)</code>
- <code title="get /storage/migration_sources/{id}">client.storage().migrationSources().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/MigrationSourceService.kt">retrieve</a>(params)</code>
- <code title="get /storage/migration_sources">client.storage().migrationSources().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/MigrationSourceService.kt">list</a>()</code>
- <code title="delete /storage/migration_sources/{id}">client.storage().migrationSources().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/MigrationSourceService.kt">delete</a>(params)</code>

## Migrations

Methods:

- <code title="post /storage/migrations">client.storage().migrations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/MigrationService.kt">create</a>(params)</code>
- <code title="get /storage/migrations/{id}">client.storage().migrations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/MigrationService.kt">retrieve</a>(params)</code>
- <code title="get /storage/migrations">client.storage().migrations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/MigrationService.kt">list</a>()</code>

### Actions

Methods:

- <code title="post /storage/migrations/{id}/actions/stop">client.storage().migrations().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/migrations/ActionService.kt">stop</a>(params)</code>

## Kvs

Methods:

- <code title="post /storage/kvs">client.storage().kvs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/KvService.kt">create</a>(params)</code>
- <code title="get /storage/kvs/{id}">client.storage().kvs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/KvService.kt">retrieve</a>(params)</code>
- <code title="get /storage/kvs">client.storage().kvs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/KvService.kt">list</a>(params)</code>
- <code title="delete /storage/kvs/{id}">client.storage().kvs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/KvService.kt">delete</a>(params)</code>

### Keys

Methods:

- <code title="get /storage/kvs/{id}/keys/{key}">client.storage().kvs().keys().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/kvs/KeyService.kt">retrieve</a>(params)</code>
- <code title="put /storage/kvs/{id}/keys/{key}">client.storage().kvs().keys().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/kvs/KeyService.kt">update</a>(params)</code>
- <code title="get /storage/kvs/{id}/keys">client.storage().kvs().keys().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/kvs/KeyService.kt">list</a>(params)</code>
- <code title="delete /storage/kvs/{id}/keys/{key}">client.storage().kvs().keys().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/kvs/KeyService.kt">delete</a>(params)</code>

## Cloudfs

Methods:

- <code title="post /storage/cloudfs">client.storage().cloudfs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/CloudfService.kt">create</a>(params)</code>
- <code title="get /storage/cloudfs/{id}">client.storage().cloudfs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/CloudfService.kt">retrieve</a>(params)</code>
- <code title="patch /storage/cloudfs/{id}">client.storage().cloudfs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/CloudfService.kt">update</a>(params)</code>
- <code title="get /storage/cloudfs">client.storage().cloudfs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/CloudfService.kt">list</a>(params)</code>
- <code title="delete /storage/cloudfs/{id}">client.storage().cloudfs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/CloudfService.kt">delete</a>(params)</code>

### Actions

Methods:

- <code title="post /storage/cloudfs/{id}/actions/rotate-meta-token">client.storage().cloudfs().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/cloudfs/ActionService.kt">rotateMetaToken</a>(params)</code>

## Sqldbs

Methods:

- <code title="post /storage/sqldbs">client.storage().sqldbs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/SqldbService.kt">create</a>(params)</code>
- <code title="get /storage/sqldbs/{id}">client.storage().sqldbs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/SqldbService.kt">retrieve</a>(params)</code>
- <code title="get /storage/sqldbs">client.storage().sqldbs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/SqldbService.kt">list</a>(params)</code>
- <code title="delete /storage/sqldbs/{id}">client.storage().sqldbs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/SqldbService.kt">delete</a>(params)</code>

### Actions

Methods:

- <code title="post /storage/sqldbs/{id}/actions/query">client.storage().sqldbs().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/storage/sqldbs/ActionService.kt">query</a>(params)</code>

# SubNumberOrders

Methods:

- <code title="get /sub_number_orders/{sub_number_order_id}">client.subNumberOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SubNumberOrderService.kt">retrieve</a>(params)</code>
- <code title="patch /sub_number_orders/{sub_number_order_id}">client.subNumberOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SubNumberOrderService.kt">update</a>(params)</code>
- <code title="get /sub_number_orders">client.subNumberOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SubNumberOrderService.kt">list</a>(params)</code>
- <code title="patch /sub_number_orders/{sub_number_order_id}/cancel">client.subNumberOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SubNumberOrderService.kt">cancel</a>(params)</code>
- <code title="post /sub_number_orders/{id}/requirement_group">client.subNumberOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SubNumberOrderService.kt">updateRequirementGroup</a>(params)</code>

# SubNumberOrdersReport

Methods:

- <code title="post /sub_number_orders_report">client.subNumberOrdersReport().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SubNumberOrdersReportService.kt">create</a>(params)</code>
- <code title="get /sub_number_orders_report/{report_id}">client.subNumberOrdersReport().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SubNumberOrdersReportService.kt">retrieve</a>(params)</code>
- <code title="get /sub_number_orders_report/{report_id}/download">client.subNumberOrdersReport().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SubNumberOrdersReportService.kt">download</a>(params)</code>

# TelephonyCredentials

Methods:

- <code title="post /telephony_credentials">client.telephonyCredentials().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TelephonyCredentialService.kt">create</a>(params)</code>
- <code title="get /telephony_credentials/{id}">client.telephonyCredentials().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TelephonyCredentialService.kt">retrieve</a>(params)</code>
- <code title="patch /telephony_credentials/{id}">client.telephonyCredentials().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TelephonyCredentialService.kt">update</a>(params)</code>
- <code title="get /telephony_credentials">client.telephonyCredentials().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TelephonyCredentialService.kt">list</a>(params)</code>
- <code title="delete /telephony_credentials/{id}">client.telephonyCredentials().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TelephonyCredentialService.kt">delete</a>(params)</code>
- <code title="post /telephony_credentials/{id}/token">client.telephonyCredentials().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TelephonyCredentialService.kt">createToken</a>(params)</code>
- <code title="get /telephony_credentials/{id}/token_material">client.telephonyCredentials().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TelephonyCredentialService.kt">retrieveTokenMaterial</a>(params)</code>

# Texml

Methods:

- <code title="post /texml/ai_calls/{connection_id}">client.texml().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TexmlService.kt">initiateAiCall</a>(params)</code>
- <code title="post /texml/secrets">client.texml().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TexmlService.kt">secrets</a>(params)</code>

## Calls

Methods:

- <code title="post /texml/calls/{connection_id}">client.texml().calls().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/CallService.kt">create</a>(params)</code>

## Accounts

Methods:

- <code title="get /texml/Accounts/{account_sid}/Recordings.json">client.texml().accounts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/AccountService.kt">retrieveRecordingsJson</a>(params)</code>
- <code title="get /texml/Accounts/{account_sid}/Transcriptions.json">client.texml().accounts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/AccountService.kt">retrieveTranscriptionsJson</a>(params)</code>

### Calls

Methods:

- <code title="get /texml/Accounts/{account_sid}/Calls/{call_sid}">client.texml().accounts().calls().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/CallService.kt">retrieve</a>(params)</code>
- <code title="post /texml/Accounts/{account_sid}/Calls/{call_sid}">client.texml().accounts().calls().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/CallService.kt">update</a>(params)</code>
- <code title="post /texml/Accounts/{account_sid}/Calls">client.texml().accounts().calls().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/CallService.kt">calls</a>(params)</code>
- <code title="get /texml/Accounts/{account_sid}/Calls">client.texml().accounts().calls().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/CallService.kt">retrieveCalls</a>(params)</code>
- <code title="post /texml/Accounts/{account_sid}/Calls/{call_sid}/Siprec.json">client.texml().accounts().calls().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/CallService.kt">siprecJson</a>(params)</code>
- <code title="post /texml/Accounts/{account_sid}/Calls/{call_sid}/Streams.json">client.texml().accounts().calls().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/CallService.kt">streamsJson</a>(params)</code>

#### RecordingsJson

Methods:

- <code title="post /texml/Accounts/{account_sid}/Calls/{call_sid}/Recordings.json">client.texml().accounts().calls().recordingsJson().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/calls/RecordingsJsonService.kt">recordingsJson</a>(params)</code>
- <code title="get /texml/Accounts/{account_sid}/Calls/{call_sid}/Recordings.json">client.texml().accounts().calls().recordingsJson().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/calls/RecordingsJsonService.kt">retrieveRecordingsJson</a>(params)</code>

#### Recordings

Methods:

- <code title="post /texml/Accounts/{account_sid}/Calls/{call_sid}/Recordings/{recording_sid}.json">client.texml().accounts().calls().recordings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/calls/RecordingService.kt">recordingSidJson</a>(params)</code>

#### Siprec

Methods:

- <code title="post /texml/Accounts/{account_sid}/Calls/{call_sid}/Siprec/{siprec_sid}.json">client.texml().accounts().calls().siprec().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/calls/SiprecService.kt">siprecSidJson</a>(params)</code>

#### Streams

Methods:

- <code title="post /texml/Accounts/{account_sid}/Calls/{call_sid}/Streams/{streaming_sid}.json">client.texml().accounts().calls().streams().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/calls/StreamService.kt">streamingSidJson</a>(params)</code>

### Conferences

Methods:

- <code title="get /texml/Accounts/{account_sid}/Conferences/{conference_sid}">client.texml().accounts().conferences().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/ConferenceService.kt">retrieve</a>(params)</code>
- <code title="post /texml/Accounts/{account_sid}/Conferences/{conference_sid}">client.texml().accounts().conferences().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/ConferenceService.kt">update</a>(params)</code>
- <code title="get /texml/Accounts/{account_sid}/Conferences">client.texml().accounts().conferences().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/ConferenceService.kt">retrieveConferences</a>(params)</code>
- <code title="get /texml/Accounts/{account_sid}/Conferences/{conference_sid}/Recordings">client.texml().accounts().conferences().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/ConferenceService.kt">retrieveRecordings</a>(params)</code>
- <code title="get /texml/Accounts/{account_sid}/Conferences/{conference_sid}/Recordings.json">client.texml().accounts().conferences().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/ConferenceService.kt">retrieveRecordingsJson</a>(params)</code>

#### Participants

Methods:

- <code title="get /texml/Accounts/{account_sid}/Conferences/{conference_sid}/Participants/{call_sid_or_participant_label}">client.texml().accounts().conferences().participants().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/conferences/ParticipantService.kt">retrieve</a>(params)</code>
- <code title="post /texml/Accounts/{account_sid}/Conferences/{conference_sid}/Participants/{call_sid_or_participant_label}">client.texml().accounts().conferences().participants().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/conferences/ParticipantService.kt">update</a>(params)</code>
- <code title="delete /texml/Accounts/{account_sid}/Conferences/{conference_sid}/Participants/{call_sid_or_participant_label}">client.texml().accounts().conferences().participants().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/conferences/ParticipantService.kt">delete</a>(params)</code>
- <code title="post /texml/Accounts/{account_sid}/Conferences/{conference_sid}/Participants">client.texml().accounts().conferences().participants().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/conferences/ParticipantService.kt">participants</a>(params)</code>
- <code title="get /texml/Accounts/{account_sid}/Conferences/{conference_sid}/Participants">client.texml().accounts().conferences().participants().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/conferences/ParticipantService.kt">retrieveParticipants</a>(params)</code>

### Recordings

#### Json

Methods:

- <code title="delete /texml/Accounts/{account_sid}/Recordings/{recording_sid}.json">client.texml().accounts().recordings().json().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/recordings/JsonService.kt">deleteRecordingSidJson</a>(params)</code>
- <code title="get /texml/Accounts/{account_sid}/Recordings/{recording_sid}.json">client.texml().accounts().recordings().json().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/recordings/JsonService.kt">retrieveRecordingSidJson</a>(params)</code>

### Transcriptions

#### Json

Methods:

- <code title="delete /texml/Accounts/{account_sid}/Transcriptions/{recording_transcription_sid}.json">client.texml().accounts().transcriptions().json().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/transcriptions/JsonService.kt">deleteRecordingTranscriptionSidJson</a>(params)</code>
- <code title="get /texml/Accounts/{account_sid}/Transcriptions/{recording_transcription_sid}.json">client.texml().accounts().transcriptions().json().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/transcriptions/JsonService.kt">retrieveRecordingTranscriptionSidJson</a>(params)</code>

### Queues

Methods:

- <code title="post /texml/Accounts/{account_sid}/Queues">client.texml().accounts().queues().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/QueueService.kt">create</a>(params)</code>
- <code title="get /texml/Accounts/{account_sid}/Queues/{queue_sid}">client.texml().accounts().queues().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/QueueService.kt">retrieve</a>(params)</code>
- <code title="post /texml/Accounts/{account_sid}/Queues/{queue_sid}">client.texml().accounts().queues().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/QueueService.kt">update</a>(params)</code>
- <code title="get /texml/Accounts/{account_sid}/Queues">client.texml().accounts().queues().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/QueueService.kt">list</a>(params)</code>
- <code title="delete /texml/Accounts/{account_sid}/Queues/{queue_sid}">client.texml().accounts().queues().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/texml/accounts/QueueService.kt">delete</a>(params)</code>

# TexmlApplications

Methods:

- <code title="post /texml_applications">client.texmlApplications().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TexmlApplicationService.kt">create</a>(params)</code>
- <code title="get /texml_applications/{id}">client.texmlApplications().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TexmlApplicationService.kt">retrieve</a>(params)</code>
- <code title="patch /texml_applications/{id}">client.texmlApplications().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TexmlApplicationService.kt">update</a>(params)</code>
- <code title="get /texml_applications">client.texmlApplications().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TexmlApplicationService.kt">list</a>(params)</code>
- <code title="delete /texml_applications/{id}">client.texmlApplications().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TexmlApplicationService.kt">delete</a>(params)</code>

# TextToSpeech

Methods:

- <code title="post /text-to-speech/speech">client.textToSpeech().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TextToSpeechService.kt">generateSpeech</a>(params)</code>
- <code title="get /text-to-speech/voices">client.textToSpeech().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TextToSpeechService.kt">listVoices</a>(params)</code>
- <code title="get /text-to-speech/speech">client.textToSpeech().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TextToSpeechService.kt">retrieveSpeech</a>(params)</code>

# UsageReports

Methods:

- <code title="get /usage_reports">client.usageReports().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/UsageReportService.kt">list</a>(params)</code>
- <code title="get /usage_reports/options">client.usageReports().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/UsageReportService.kt">getOptions</a>(params)</code>
- <code title="get /usage_reports/summary">client.usageReports().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/UsageReportService.kt">retrieveSummary</a>(params)</code>

# UserAddresses

Methods:

- <code title="post /user_addresses">client.userAddresses().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/UserAddressService.kt">create</a>(params)</code>
- <code title="get /user_addresses/{id}">client.userAddresses().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/UserAddressService.kt">retrieve</a>(params)</code>
- <code title="get /user_addresses">client.userAddresses().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/UserAddressService.kt">list</a>(params)</code>

# UserTags

Methods:

- <code title="get /user_tags">client.userTags().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/UserTagService.kt">list</a>(params)</code>

# Verifications

Methods:

- <code title="get /verifications/{verification_id}">client.verifications().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VerificationService.kt">retrieve</a>(params)</code>
- <code title="post /verifications/call">client.verifications().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VerificationService.kt">triggerCall</a>(params)</code>
- <code title="post /verifications/flashcall">client.verifications().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VerificationService.kt">triggerFlashcall</a>(params)</code>
- <code title="post /verifications/sms">client.verifications().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VerificationService.kt">triggerSms</a>(params)</code>
- <code title="post /verifications/whatsapp">client.verifications().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VerificationService.kt">triggerWhatsappVerification</a>(params)</code>

## ByPhoneNumber

Methods:

- <code title="get /verifications/by_phone_number/{phone_number}">client.verifications().byPhoneNumber().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/verifications/ByPhoneNumberService.kt">list</a>(params)</code>

### Actions

Methods:

- <code title="post /verifications/by_phone_number/{phone_number}/actions/verify">client.verifications().byPhoneNumber().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/verifications/byphonenumber/ActionService.kt">verify</a>(params)</code>

## Actions

Methods:

- <code title="post /verifications/{verification_id}/actions/verify">client.verifications().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/verifications/ActionService.kt">verify</a>(params)</code>

# VerifiedNumbers

Methods:

- <code title="post /verified_numbers">client.verifiedNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VerifiedNumberService.kt">create</a>(params)</code>
- <code title="get /verified_numbers/{phone_number}">client.verifiedNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VerifiedNumberService.kt">retrieve</a>(params)</code>
- <code title="get /verified_numbers">client.verifiedNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VerifiedNumberService.kt">list</a>(params)</code>
- <code title="delete /verified_numbers/{phone_number}">client.verifiedNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VerifiedNumberService.kt">delete</a>(params)</code>

## Actions

Methods:

- <code title="post /verified_numbers/{phone_number}/actions/verify">client.verifiedNumbers().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/verifiednumbers/ActionService.kt">submitVerificationCode</a>(params)</code>

# VerifyProfiles

Methods:

- <code title="post /verify_profiles">client.verifyProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VerifyProfileService.kt">create</a>(params)</code>
- <code title="get /verify_profiles/{verify_profile_id}">client.verifyProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VerifyProfileService.kt">retrieve</a>(params)</code>
- <code title="patch /verify_profiles/{verify_profile_id}">client.verifyProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VerifyProfileService.kt">update</a>(params)</code>
- <code title="get /verify_profiles">client.verifyProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VerifyProfileService.kt">list</a>(params)</code>
- <code title="delete /verify_profiles/{verify_profile_id}">client.verifyProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VerifyProfileService.kt">delete</a>(params)</code>
- <code title="post /verify_profiles/templates">client.verifyProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VerifyProfileService.kt">createTemplate</a>(params)</code>
- <code title="get /verify_profiles/templates">client.verifyProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VerifyProfileService.kt">retrieveTemplates</a>()</code>
- <code title="patch /verify_profiles/templates/{template_id}">client.verifyProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VerifyProfileService.kt">updateTemplate</a>(params)</code>

# VirtualCrossConnects

Methods:

- <code title="post /virtual_cross_connects">client.virtualCrossConnects().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VirtualCrossConnectService.kt">create</a>(params)</code>
- <code title="get /virtual_cross_connects/{id}">client.virtualCrossConnects().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VirtualCrossConnectService.kt">retrieve</a>(params)</code>
- <code title="patch /virtual_cross_connects/{id}">client.virtualCrossConnects().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VirtualCrossConnectService.kt">update</a>(params)</code>
- <code title="get /virtual_cross_connects">client.virtualCrossConnects().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VirtualCrossConnectService.kt">list</a>(params)</code>
- <code title="delete /virtual_cross_connects/{id}">client.virtualCrossConnects().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VirtualCrossConnectService.kt">delete</a>(params)</code>

# VirtualCrossConnectsCoverage

Methods:

- <code title="get /virtual_cross_connects_coverage">client.virtualCrossConnectsCoverage().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VirtualCrossConnectsCoverageService.kt">list</a>(params)</code>

# WebhookDeliveries

Methods:

- <code title="get /webhook_deliveries/{id}">client.webhookDeliveries().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/WebhookDeliveryService.kt">retrieve</a>(params)</code>
- <code title="get /webhook_deliveries">client.webhookDeliveries().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/WebhookDeliveryService.kt">list</a>(params)</code>

# WireguardInterfaces

Methods:

- <code title="post /wireguard_interfaces">client.wireguardInterfaces().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/WireguardInterfaceService.kt">create</a>(params)</code>
- <code title="get /wireguard_interfaces/{id}">client.wireguardInterfaces().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/WireguardInterfaceService.kt">retrieve</a>(params)</code>
- <code title="get /wireguard_interfaces">client.wireguardInterfaces().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/WireguardInterfaceService.kt">list</a>(params)</code>
- <code title="delete /wireguard_interfaces/{id}">client.wireguardInterfaces().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/WireguardInterfaceService.kt">delete</a>(params)</code>

# WireguardPeers

Methods:

- <code title="post /wireguard_peers">client.wireguardPeers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/WireguardPeerService.kt">create</a>(params)</code>
- <code title="get /wireguard_peers/{id}">client.wireguardPeers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/WireguardPeerService.kt">retrieve</a>(params)</code>
- <code title="patch /wireguard_peers/{id}">client.wireguardPeers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/WireguardPeerService.kt">update</a>(params)</code>
- <code title="get /wireguard_peers">client.wireguardPeers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/WireguardPeerService.kt">list</a>(params)</code>
- <code title="delete /wireguard_peers/{id}">client.wireguardPeers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/WireguardPeerService.kt">delete</a>(params)</code>
- <code title="get /wireguard_peers/{id}/config">client.wireguardPeers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/WireguardPeerService.kt">retrieveConfig</a>(params)</code>

# Wireless

Methods:

- <code title="get /wireless/regions">client.wireless().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/WirelessService.kt">retrieveRegions</a>(params)</code>

## DetailRecordsReports

Methods:

- <code title="post /wireless/detail_records_reports">client.wireless().detailRecordsReports().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/wireless/DetailRecordsReportService.kt">create</a>(params)</code>
- <code title="get /wireless/detail_records_reports/{id}">client.wireless().detailRecordsReports().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/wireless/DetailRecordsReportService.kt">retrieve</a>(params)</code>
- <code title="get /wireless/detail_records_reports">client.wireless().detailRecordsReports().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/wireless/DetailRecordsReportService.kt">list</a>(params)</code>
- <code title="delete /wireless/detail_records_reports/{id}">client.wireless().detailRecordsReports().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/wireless/DetailRecordsReportService.kt">delete</a>(params)</code>

# WirelessBlocklistValues

Methods:

- <code title="get /wireless_blocklist_values">client.wirelessBlocklistValues().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/WirelessBlocklistValueService.kt">list</a>(params)</code>

# WirelessBlocklists

Methods:

- <code title="post /wireless_blocklists">client.wirelessBlocklists().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/WirelessBlocklistService.kt">create</a>(params)</code>
- <code title="get /wireless_blocklists/{id}">client.wirelessBlocklists().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/WirelessBlocklistService.kt">retrieve</a>(params)</code>
- <code title="patch /wireless_blocklists/{id}">client.wirelessBlocklists().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/WirelessBlocklistService.kt">update</a>(params)</code>
- <code title="get /wireless_blocklists">client.wirelessBlocklists().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/WirelessBlocklistService.kt">list</a>(params)</code>
- <code title="delete /wireless_blocklists/{id}">client.wirelessBlocklists().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/WirelessBlocklistService.kt">delete</a>(params)</code>

# WellKnown

Methods:

- <code title="get /.well-known/oauth-authorization-server">client.wellKnown().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/WellKnownService.kt">retrieveAuthorizationServerMetadata</a>()</code>
- <code title="get /.well-known/oauth-protected-resource">client.wellKnown().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/WellKnownService.kt">retrieveProtectedResourceMetadata</a>()</code>

# InexplicitNumberOrders

Methods:

- <code title="post /inexplicit_number_orders">client.inexplicitNumberOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/InexplicitNumberOrderService.kt">create</a>(params)</code>
- <code title="get /inexplicit_number_orders/{id}">client.inexplicitNumberOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/InexplicitNumberOrderService.kt">retrieve</a>(params)</code>
- <code title="get /inexplicit_number_orders">client.inexplicitNumberOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/InexplicitNumberOrderService.kt">list</a>(params)</code>

# MobilePhoneNumbers

Methods:

- <code title="get /mobile_phone_numbers/{id}">client.mobilePhoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MobilePhoneNumberService.kt">retrieve</a>(params)</code>
- <code title="patch /mobile_phone_numbers/{id}">client.mobilePhoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MobilePhoneNumberService.kt">update</a>(params)</code>
- <code title="get /mobile_phone_numbers">client.mobilePhoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MobilePhoneNumberService.kt">list</a>(params)</code>

## Messaging

Methods:

- <code title="get /mobile_phone_numbers/{id}/messaging">client.mobilePhoneNumbers().messaging().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/mobilephonenumbers/MessagingService.kt">retrieve</a>(params)</code>
- <code title="get /mobile_phone_numbers/messaging">client.mobilePhoneNumbers().messaging().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/mobilephonenumbers/MessagingService.kt">list</a>(params)</code>

# MobileVoiceConnections

Methods:

- <code title="post /mobile_voice_connections">client.mobileVoiceConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MobileVoiceConnectionService.kt">create</a>(params)</code>
- <code title="get /mobile_voice_connections/{id}">client.mobileVoiceConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MobileVoiceConnectionService.kt">retrieve</a>(params)</code>
- <code title="patch /mobile_voice_connections/{id}">client.mobileVoiceConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MobileVoiceConnectionService.kt">update</a>(params)</code>
- <code title="get /mobile_voice_connections">client.mobileVoiceConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MobileVoiceConnectionService.kt">list</a>(params)</code>
- <code title="delete /mobile_voice_connections/{id}">client.mobileVoiceConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MobileVoiceConnectionService.kt">delete</a>(params)</code>

# Messaging10dlc

Methods:

- <code title="get /10dlc/enum/{endpoint}">client.messaging10dlc().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/Messaging10dlcService.kt">getEnum</a>(params)</code>

## Brand

Methods:

- <code title="post /10dlc/brand">client.messaging10dlc().brand().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/BrandService.kt">create</a>(params)</code>
- <code title="get /10dlc/brand/{brandId}">client.messaging10dlc().brand().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/BrandService.kt">retrieve</a>(params)</code>
- <code title="put /10dlc/brand/{brandId}">client.messaging10dlc().brand().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/BrandService.kt">update</a>(params)</code>
- <code title="get /10dlc/brand">client.messaging10dlc().brand().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/BrandService.kt">list</a>(params)</code>
- <code title="delete /10dlc/brand/{brandId}">client.messaging10dlc().brand().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/BrandService.kt">delete</a>(params)</code>
- <code title="get /10dlc/brand/feedback/{brandId}">client.messaging10dlc().brand().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/BrandService.kt">getFeedback</a>(params)</code>
- <code title="get /10dlc/brand/smsOtp/{referenceId}">client.messaging10dlc().brand().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/BrandService.kt">getSmsOtpByReference</a>(params)</code>
- <code title="get /10dlc/brand/{brandId}/smsOtp">client.messaging10dlc().brand().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/BrandService.kt">retrieveSmsOtpStatus</a>(params)</code>
- <code title="put /10dlc/brand/{brandId}/revet">client.messaging10dlc().brand().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/BrandService.kt">revet</a>(params)</code>
- <code title="post /10dlc/brand/{brandId}/smsOtp">client.messaging10dlc().brand().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/BrandService.kt">triggerSmsOtp</a>(params)</code>
- <code title="put /10dlc/brand/{brandId}/smsOtp">client.messaging10dlc().brand().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/BrandService.kt">verifySmsOtp</a>(params)</code>

### ExternalVetting

Methods:

- <code title="get /10dlc/brand/{brandId}/externalVetting">client.messaging10dlc().brand().externalVetting().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/brand/ExternalVettingService.kt">list</a>(params)</code>
- <code title="put /10dlc/brand/{brandId}/externalVetting">client.messaging10dlc().brand().externalVetting().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/brand/ExternalVettingService.kt">imports</a>(params)</code>
- <code title="post /10dlc/brand/{brandId}/externalVetting">client.messaging10dlc().brand().externalVetting().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/brand/ExternalVettingService.kt">order</a>(params)</code>

## Campaign

Methods:

- <code title="get /10dlc/campaign/{campaignId}">client.messaging10dlc().campaign().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/CampaignService.kt">retrieve</a>(params)</code>
- <code title="put /10dlc/campaign/{campaignId}">client.messaging10dlc().campaign().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/CampaignService.kt">update</a>(params)</code>
- <code title="get /10dlc/campaign">client.messaging10dlc().campaign().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/CampaignService.kt">list</a>(params)</code>
- <code title="post /10dlc/campaign/acceptSharing/{campaignId}">client.messaging10dlc().campaign().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/CampaignService.kt">acceptSharing</a>(params)</code>
- <code title="delete /10dlc/campaign/{campaignId}">client.messaging10dlc().campaign().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/CampaignService.kt">deactivate</a>(params)</code>
- <code title="get /10dlc/campaign/{campaignId}/mnoMetadata">client.messaging10dlc().campaign().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/CampaignService.kt">getMnoMetadata</a>(params)</code>
- <code title="get /10dlc/campaign/{campaignId}/operationStatus">client.messaging10dlc().campaign().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/CampaignService.kt">getOperationStatus</a>(params)</code>
- <code title="get /10dlc/campaign/{campaignId}/sharing">client.messaging10dlc().campaign().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/CampaignService.kt">getSharingStatus</a>(params)</code>
- <code title="post /10dlc/campaign/{campaignId}/appeal">client.messaging10dlc().campaign().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/CampaignService.kt">submitAppeal</a>(params)</code>

### Usecase

Methods:

- <code title="get /10dlc/campaign/usecase/cost">client.messaging10dlc().campaign().usecase().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/campaign/UsecaseService.kt">getCost</a>(params)</code>

### Osr

Methods:

- <code title="get /10dlc/campaign/{campaignId}/osr/attributes">client.messaging10dlc().campaign().osr().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/campaign/OsrService.kt">getAttributes</a>(params)</code>

## CampaignBuilder

Methods:

- <code title="post /10dlc/campaignBuilder">client.messaging10dlc().campaignBuilder().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/CampaignBuilderService.kt">submit</a>(params)</code>

### Brand

Methods:

- <code title="get /10dlc/campaignBuilder/brand/{brandId}/usecase/{usecase}">client.messaging10dlc().campaignBuilder().brand().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/campaignbuilder/BrandService.kt">qualifyByUsecase</a>(params)</code>

## PartnerCampaigns

Methods:

- <code title="get /10dlc/partner_campaigns/{campaignId}">client.messaging10dlc().partnerCampaigns().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/PartnerCampaignService.kt">retrieve</a>(params)</code>
- <code title="patch /10dlc/partner_campaigns/{campaignId}">client.messaging10dlc().partnerCampaigns().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/PartnerCampaignService.kt">update</a>(params)</code>
- <code title="get /10dlc/partner_campaigns">client.messaging10dlc().partnerCampaigns().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/PartnerCampaignService.kt">list</a>(params)</code>
- <code title="get /10dlc/partnerCampaign/sharedByMe">client.messaging10dlc().partnerCampaigns().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/PartnerCampaignService.kt">listSharedByMe</a>(params)</code>
- <code title="get /10dlc/partnerCampaign/{campaignId}/sharing">client.messaging10dlc().partnerCampaigns().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/PartnerCampaignService.kt">retrieveSharingStatus</a>(params)</code>

## PhoneNumberCampaigns

Methods:

- <code title="post /10dlc/phone_number_campaigns">client.messaging10dlc().phoneNumberCampaigns().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/PhoneNumberCampaignService.kt">create</a>(params)</code>
- <code title="get /10dlc/phone_number_campaigns/{phoneNumber}">client.messaging10dlc().phoneNumberCampaigns().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/PhoneNumberCampaignService.kt">retrieve</a>(params)</code>
- <code title="put /10dlc/phone_number_campaigns/{phoneNumber}">client.messaging10dlc().phoneNumberCampaigns().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/PhoneNumberCampaignService.kt">update</a>(params)</code>
- <code title="get /10dlc/phone_number_campaigns">client.messaging10dlc().phoneNumberCampaigns().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/PhoneNumberCampaignService.kt">list</a>(params)</code>
- <code title="delete /10dlc/phone_number_campaigns/{phoneNumber}">client.messaging10dlc().phoneNumberCampaigns().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/PhoneNumberCampaignService.kt">delete</a>(params)</code>

## PhoneNumberAssignmentByProfile

Methods:

- <code title="post /10dlc/phoneNumberAssignmentByProfile">client.messaging10dlc().phoneNumberAssignmentByProfile().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/PhoneNumberAssignmentByProfileService.kt">assign</a>(params)</code>
- <code title="get /10dlc/phoneNumberAssignmentByProfile/{taskId}/phoneNumbers">client.messaging10dlc().phoneNumberAssignmentByProfile().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/PhoneNumberAssignmentByProfileService.kt">listPhoneNumberStatus</a>(params)</code>
- <code title="get /10dlc/phoneNumberAssignmentByProfile/{taskId}/phoneNumbers">client.messaging10dlc().phoneNumberAssignmentByProfile().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/PhoneNumberAssignmentByProfileService.kt">retrievePhoneNumberStatus</a>(params)</code>
- <code title="get /10dlc/phoneNumberAssignmentByProfile/{taskId}">client.messaging10dlc().phoneNumberAssignmentByProfile().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/messaging10dlc/PhoneNumberAssignmentByProfileService.kt">retrieveStatus</a>(params)</code>

# Organizations

## Users

Methods:

- <code title="get /organizations/users/{id}">client.organizations().users().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/organizations/UserService.kt">retrieve</a>(params)</code>
- <code title="get /organizations/users">client.organizations().users().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/organizations/UserService.kt">list</a>(params)</code>
- <code title="get /organizations/users/users_groups_report">client.organizations().users().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/organizations/UserService.kt">getGroupsReport</a>(params)</code>

### Actions

Methods:

- <code title="post /organizations/users/{id}/actions/remove">client.organizations().users().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/organizations/users/ActionService.kt">remove</a>(params)</code>

# AlphanumericSenderIds

Methods:

- <code title="post /alphanumeric_sender_ids">client.alphanumericSenderIds().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AlphanumericSenderIdService.kt">create</a>(params)</code>
- <code title="get /alphanumeric_sender_ids/{id}">client.alphanumericSenderIds().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AlphanumericSenderIdService.kt">retrieve</a>(params)</code>
- <code title="get /alphanumeric_sender_ids">client.alphanumericSenderIds().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AlphanumericSenderIdService.kt">list</a>(params)</code>
- <code title="delete /alphanumeric_sender_ids/{id}">client.alphanumericSenderIds().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AlphanumericSenderIdService.kt">delete</a>(params)</code>

# MessagingProfileMetrics

Methods:

- <code title="get /messaging_profile_metrics">client.messagingProfileMetrics().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MessagingProfileMetricService.kt">list</a>(params)</code>

# SessionAnalysis

Methods:

- <code title="get /session_analysis/{record_type}/{event_id}">client.sessionAnalysis().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SessionAnalysisService.kt">retrieve</a>(params)</code>

## Metadata

Methods:

- <code title="get /session_analysis/metadata">client.sessionAnalysis().metadata().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/sessionanalysis/MetadataService.kt">retrieve</a>()</code>
- <code title="get /session_analysis/metadata/{record_type}">client.sessionAnalysis().metadata().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/sessionanalysis/MetadataService.kt">retrieveRecordType</a>(params)</code>

# Whatsapp

## BusinessAccounts

Methods:

- <code title="get /whatsapp/business_accounts/{id}">client.whatsapp().businessAccounts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/BusinessAccountService.kt">retrieve</a>(params)</code>
- <code title="get /whatsapp/business_accounts">client.whatsapp().businessAccounts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/BusinessAccountService.kt">list</a>(params)</code>
- <code title="delete /whatsapp/business_accounts/{id}">client.whatsapp().businessAccounts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/BusinessAccountService.kt">delete</a>(params)</code>

### PhoneNumbers

Methods:

- <code title="get /whatsapp/business_accounts/{id}/phone_numbers">client.whatsapp().businessAccounts().phoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/businessaccounts/PhoneNumberService.kt">list</a>(params)</code>
- <code title="post /whatsapp/business_accounts/{id}/phone_numbers">client.whatsapp().businessAccounts().phoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/businessaccounts/PhoneNumberService.kt">initializeVerification</a>(params)</code>

### Settings

Methods:

- <code title="get /whatsapp/business_accounts/{id}/settings">client.whatsapp().businessAccounts().settings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/businessaccounts/SettingService.kt">retrieve</a>(params)</code>
- <code title="patch /whatsapp/business_accounts/{id}/settings">client.whatsapp().businessAccounts().settings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/businessaccounts/SettingService.kt">update</a>(params)</code>

## Templates

Methods:

- <code title="post /whatsapp/message_templates">client.whatsapp().templates().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/TemplateService.kt">create</a>(params)</code>
- <code title="get /whatsapp/message_templates">client.whatsapp().templates().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/TemplateService.kt">list</a>(params)</code>

## PhoneNumbers

Methods:

- <code title="get /whatsapp/phone_numbers">client.whatsapp().phoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/PhoneNumberService.kt">list</a>(params)</code>
- <code title="delete /whatsapp/phone_numbers/{phone_number}">client.whatsapp().phoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/PhoneNumberService.kt">delete</a>(params)</code>
- <code title="get /whatsapp/phone_numbers">client.whatsapp().phoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/PhoneNumberService.kt">get</a>(params)</code>
- <code title="post /whatsapp/phone_numbers/{phone_number}/resend_verification">client.whatsapp().phoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/PhoneNumberService.kt">resendVerification</a>(params)</code>
- <code title="get /whatsapp/phone_numbers/{phone_number}/conversation_window">client.whatsapp().phoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/PhoneNumberService.kt">retrieveConversationWindow</a>(params)</code>
- <code title="get /whatsapp/phone_numbers/{phone_number}">client.whatsapp().phoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/PhoneNumberService.kt">retrievePhoneNumber</a>(params)</code>
- <code title="post /whatsapp/phone_numbers/{phone_number}/verify">client.whatsapp().phoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/PhoneNumberService.kt">verify</a>(params)</code>

### CallingSettings

Methods:

- <code title="get /whatsapp/phone_numbers/{phone_number}/calling_settings">client.whatsapp().phoneNumbers().callingSettings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/phonenumbers/CallingSettingService.kt">retrieve</a>(params)</code>
- <code title="patch /whatsapp/phone_numbers/{phone_number}/calling_settings">client.whatsapp().phoneNumbers().callingSettings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/phonenumbers/CallingSettingService.kt">update</a>(params)</code>

### Profile

Methods:

- <code title="get /whatsapp/phone_numbers/{phone_number}/profile">client.whatsapp().phoneNumbers().profile().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/phonenumbers/ProfileService.kt">retrieve</a>(params)</code>
- <code title="patch /whatsapp/phone_numbers/{phone_number}/profile">client.whatsapp().phoneNumbers().profile().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/phonenumbers/ProfileService.kt">update</a>(params)</code>

#### Photo

Methods:

- <code title="get /whatsapp/phone_numbers/{phone_number}/profile/photo">client.whatsapp().phoneNumbers().profile().photo().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/phonenumbers/profile/PhotoService.kt">retrieve</a>(params)</code>
- <code title="delete /whatsapp/phone_numbers/{phone_number}/profile/photo">client.whatsapp().phoneNumbers().profile().photo().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/phonenumbers/profile/PhotoService.kt">delete</a>(params)</code>
- <code title="post /whatsapp/phone_numbers/{phone_number}/profile/photo">client.whatsapp().phoneNumbers().profile().photo().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/phonenumbers/profile/PhotoService.kt">upload</a>(params)</code>

### ConversationalComponents

Methods:

- <code title="get /whatsapp/phone_numbers/{phone_number}/conversational_components">client.whatsapp().phoneNumbers().conversationalComponents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/phonenumbers/ConversationalComponentService.kt">list</a>(params)</code>
- <code title="patch /whatsapp/phone_numbers/{phone_number}/conversational_components">client.whatsapp().phoneNumbers().conversationalComponents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/phonenumbers/ConversationalComponentService.kt">patchAll</a>(params)</code>

### CallingRouting

Methods:

- <code title="get /whatsapp/phone_numbers/{id}/calling_routing">client.whatsapp().phoneNumbers().callingRouting().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/phonenumbers/CallingRoutingService.kt">list</a>(params)</code>
- <code title="patch /whatsapp/phone_numbers/{id}/calling_routing">client.whatsapp().phoneNumbers().callingRouting().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/phonenumbers/CallingRoutingService.kt">patchAll</a>(params)</code>

## UserData

Methods:

- <code title="get /whatsapp/user_data">client.whatsapp().userData().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/UserDataService.kt">retrieve</a>()</code>
- <code title="patch /whatsapp/user_data">client.whatsapp().userData().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/UserDataService.kt">update</a>(params)</code>

## Signup

Methods:

- <code title="get /whatsapp/signup">client.whatsapp().signup().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/SignupService.kt">list</a>(params)</code>
- <code title="get /whatsapp/signup/{id}/status">client.whatsapp().signup().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/SignupService.kt">retrieveStatus</a>(params)</code>

## HostedSignups

Methods:

- <code title="post /whatsapp/hosted_signups">client.whatsapp().hostedSignups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/HostedSignupService.kt">create</a>(params)</code>
- <code title="get /whatsapp/hosted_signups/{id}">client.whatsapp().hostedSignups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/HostedSignupService.kt">retrieve</a>(params)</code>
- <code title="get /whatsapp/hosted_signups">client.whatsapp().hostedSignups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/whatsapp/HostedSignupService.kt">list</a>(params)</code>

# WhatsappMessageTemplates

Methods:

- <code title="get /whatsapp/message_templates/{id}">client.whatsappMessageTemplates().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/WhatsappMessageTemplateService.kt">retrieve</a>(params)</code>
- <code title="patch /whatsapp/message_templates/{id}">client.whatsappMessageTemplates().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/WhatsappMessageTemplateService.kt">update</a>(params)</code>
- <code title="delete /whatsapp/message_templates/{id}">client.whatsappMessageTemplates().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/WhatsappMessageTemplateService.kt">delete</a>(params)</code>

# X402

## CreditAccount

Methods:

- <code title="post /x402/credit_account/quote">client.x402().creditAccount().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/x402/CreditAccountService.kt">createQuote</a>(params)</code>
- <code title="post /x402/credit_account">client.x402().creditAccount().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/x402/CreditAccountService.kt">settle</a>(params)</code>

### Payments

Methods:

- <code title="get /x402/credit_account/payments/{id}">client.x402().creditAccount().payments().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/x402/creditaccount/PaymentService.kt">retrieve</a>(params)</code>
- <code title="get /x402/credit_account/payments">client.x402().creditAccount().payments().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/x402/creditaccount/PaymentService.kt">list</a>(params)</code>

# VoiceClones

Methods:

- <code title="post /voice_clones">client.voiceClones().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VoiceCloneService.kt">create</a>(params)</code>
- <code title="patch /voice_clones/{id}">client.voiceClones().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VoiceCloneService.kt">update</a>(params)</code>
- <code title="get /voice_clones">client.voiceClones().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VoiceCloneService.kt">list</a>(params)</code>
- <code title="delete /voice_clones/{id}">client.voiceClones().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VoiceCloneService.kt">delete</a>(params)</code>
- <code title="post /voice_clones/from_upload">client.voiceClones().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VoiceCloneService.kt">createFromUpload</a>(params)</code>
- <code title="get /voice_clones/{id}/sample">client.voiceClones().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VoiceCloneService.kt">downloadSample</a>(params)</code>
- <code title="post /voice_clones/from_sample">client.voiceClones().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VoiceCloneService.kt">fromSample</a>(params)</code>

# VoiceDesigns

Methods:

- <code title="post /voice_designs">client.voiceDesigns().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VoiceDesignService.kt">create</a>(params)</code>
- <code title="get /voice_designs/{id}">client.voiceDesigns().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VoiceDesignService.kt">retrieve</a>(params)</code>
- <code title="get /voice_designs">client.voiceDesigns().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VoiceDesignService.kt">list</a>(params)</code>
- <code title="delete /voice_designs/{id}">client.voiceDesigns().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VoiceDesignService.kt">delete</a>(params)</code>
- <code title="delete /voice_designs/{id}/versions/{version}">client.voiceDesigns().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VoiceDesignService.kt">deleteVersion</a>(params)</code>
- <code title="get /voice_designs/{id}/sample">client.voiceDesigns().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VoiceDesignService.kt">downloadSample</a>(params)</code>
- <code title="patch /voice_designs/{id}">client.voiceDesigns().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VoiceDesignService.kt">rename</a>(params)</code>

# TrafficPolicyProfiles

Methods:

- <code title="post /traffic_policy_profiles">client.trafficPolicyProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TrafficPolicyProfileService.kt">create</a>(params)</code>
- <code title="get /traffic_policy_profiles/{id}">client.trafficPolicyProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TrafficPolicyProfileService.kt">retrieve</a>(params)</code>
- <code title="patch /traffic_policy_profiles/{id}">client.trafficPolicyProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TrafficPolicyProfileService.kt">update</a>(params)</code>
- <code title="get /traffic_policy_profiles">client.trafficPolicyProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TrafficPolicyProfileService.kt">list</a>(params)</code>
- <code title="delete /traffic_policy_profiles/{id}">client.trafficPolicyProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TrafficPolicyProfileService.kt">delete</a>(params)</code>
- <code title="get /traffic_policy_profiles/services">client.trafficPolicyProfiles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TrafficPolicyProfileService.kt">listServices</a>(params)</code>

# Enterprises

Methods:

- <code title="post /enterprises">client.enterprises().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EnterpriseService.kt">create</a>(params)</code>
- <code title="get /enterprises/{enterprise_id}">client.enterprises().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EnterpriseService.kt">retrieve</a>(params)</code>
- <code title="put /enterprises/{enterprise_id}">client.enterprises().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EnterpriseService.kt">update</a>(params)</code>
- <code title="get /enterprises">client.enterprises().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EnterpriseService.kt">list</a>(params)</code>
- <code title="delete /enterprises/{enterprise_id}">client.enterprises().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EnterpriseService.kt">delete</a>(params)</code>
- <code title="post /enterprises/{enterprise_id}/branded_calling">client.enterprises().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EnterpriseService.kt">brandedCalling</a>(params)</code>

## Reputation

Methods:

- <code title="get /enterprises/{enterprise_id}/reputation">client.enterprises().reputation().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/enterprises/ReputationService.kt">retrieve</a>(params)</code>
- <code title="delete /enterprises/{enterprise_id}/reputation">client.enterprises().reputation().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/enterprises/ReputationService.kt">disable</a>(params)</code>
- <code title="post /enterprises/{enterprise_id}/reputation">client.enterprises().reputation().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/enterprises/ReputationService.kt">enable</a>(params)</code>
- <code title="patch /enterprises/{enterprise_id}/reputation/frequency">client.enterprises().reputation().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/enterprises/ReputationService.kt">updateFrequency</a>(params)</code>
- <code title="patch /enterprises/{enterprise_id}/reputation/webhook">client.enterprises().reputation().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/enterprises/ReputationService.kt">updateWebhook</a>(params)</code>

### Numbers

Methods:

- <code title="get /enterprises/{enterprise_id}/reputation/numbers/{phone_number}">client.enterprises().reputation().numbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/enterprises/reputation/NumberService.kt">retrieve</a>(params)</code>
- <code title="get /enterprises/{enterprise_id}/reputation/numbers">client.enterprises().reputation().numbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/enterprises/reputation/NumberService.kt">list</a>(params)</code>
- <code title="post /enterprises/{enterprise_id}/reputation/numbers">client.enterprises().reputation().numbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/enterprises/reputation/NumberService.kt">associate</a>(params)</code>
- <code title="delete /enterprises/{enterprise_id}/reputation/numbers/{phone_number}">client.enterprises().reputation().numbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/enterprises/reputation/NumberService.kt">disassociate</a>(params)</code>
- <code title="post /enterprises/{enterprise_id}/reputation/numbers/{phone_number}/ownership_confirm">client.enterprises().reputation().numbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/enterprises/reputation/NumberService.kt">ownershipConfirm</a>(params)</code>
- <code title="post /enterprises/{enterprise_id}/reputation/numbers/refresh">client.enterprises().reputation().numbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/enterprises/reputation/NumberService.kt">refresh</a>(params)</code>
- <code title="get /enterprises/{enterprise_id}/reputation/numbers/{phone_number}/ownership">client.enterprises().reputation().numbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/enterprises/reputation/NumberService.kt">retrieveOwnership</a>(params)</code>

### Loa

Methods:

- <code title="patch /enterprises/{enterprise_id}/reputation/loa">client.enterprises().reputation().loa().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/enterprises/reputation/LoaService.kt">update</a>(params)</code>
- <code title="get /enterprises/{enterprise_id}/reputation/loa">client.enterprises().reputation().loa().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/enterprises/reputation/LoaService.kt">list</a>(params)</code>
- <code title="post /enterprises/{enterprise_id}/reputation/loa">client.enterprises().reputation().loa().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/enterprises/reputation/LoaService.kt">render</a>(params)</code>

### Remediation

Methods:

- <code title="post /enterprises/{enterprise_id}/reputation/remediation">client.enterprises().reputation().remediation().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/enterprises/reputation/RemediationService.kt">create</a>(params)</code>
- <code title="get /enterprises/{enterprise_id}/reputation/remediation/{remediation_id}">client.enterprises().reputation().remediation().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/enterprises/reputation/RemediationService.kt">retrieve</a>(params)</code>
- <code title="get /enterprises/{enterprise_id}/reputation/remediation">client.enterprises().reputation().remediation().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/enterprises/reputation/RemediationService.kt">list</a>(params)</code>

### ExternalVerification

Methods:

- <code title="post /enterprises/{enterprise_id}/reputation/external_verification">client.enterprises().reputation().externalVerification().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/enterprises/reputation/ExternalVerificationService.kt">create</a>(params)</code>
- <code title="get /enterprises/{enterprise_id}/reputation/external_verification">client.enterprises().reputation().externalVerification().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/enterprises/reputation/ExternalVerificationService.kt">list</a>(params)</code>

## Dir

Methods:

- <code title="post /enterprises/{enterprise_id}/dir">client.enterprises().dir().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/enterprises/DirService.kt">create</a>(params)</code>
- <code title="get /enterprises/{enterprise_id}/dir">client.enterprises().dir().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/enterprises/DirService.kt">list</a>(params)</code>

## VerifyEmail

Methods:

- <code title="post /enterprises/{enterprise_id}/verify_email">client.enterprises().verifyEmail().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/enterprises/VerifyEmailService.kt">create</a>(params)</code>
- <code title="post /enterprises/{enterprise_id}/verify_email/confirm">client.enterprises().verifyEmail().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/enterprises/VerifyEmailService.kt">confirm</a>(params)</code>

# Reputation

## Numbers

Methods:

- <code title="get /reputation/numbers/{phone_number}">client.reputation().numbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/reputation/NumberService.kt">retrieve</a>(params)</code>
- <code title="get /reputation/numbers">client.reputation().numbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/reputation/NumberService.kt">list</a>(params)</code>
- <code title="delete /reputation/numbers/{phone_number}">client.reputation().numbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/reputation/NumberService.kt">delete</a>(params)</code>

# TermsOfService

Methods:

- <code title="get /terms_of_service/info">client.termsOfService().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TermsOfServiceService.kt">retrieveInfo</a>(params)</code>
- <code title="get /terms_of_service/status">client.termsOfService().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TermsOfServiceService.kt">retrieveStatus</a>(params)</code>

## NumberReputation

Methods:

- <code title="post /terms_of_service/number_reputation/agree">client.termsOfService().numberReputation().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/termsofservice/NumberReputationService.kt">agree</a>()</code>

## Agreements

Methods:

- <code title="get /terms_of_service/agreements/{agreement_id}">client.termsOfService().agreements().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/termsofservice/AgreementService.kt">retrieve</a>(params)</code>
- <code title="get /terms_of_service/agreements">client.termsOfService().agreements().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/termsofservice/AgreementService.kt">list</a>(params)</code>

## BrandedCalling

Methods:

- <code title="post /terms_of_service/branded_calling/agree">client.termsOfService().brandedCalling().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/termsofservice/BrandedCallingService.kt">agree</a>()</code>

# PronunciationDicts

Methods:

- <code title="post /pronunciation_dicts">client.pronunciationDicts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PronunciationDictService.kt">create</a>(params)</code>
- <code title="get /pronunciation_dicts/{id}">client.pronunciationDicts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PronunciationDictService.kt">retrieve</a>(params)</code>
- <code title="patch /pronunciation_dicts/{id}">client.pronunciationDicts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PronunciationDictService.kt">update</a>(params)</code>
- <code title="get /pronunciation_dicts">client.pronunciationDicts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PronunciationDictService.kt">list</a>(params)</code>
- <code title="delete /pronunciation_dicts/{id}">client.pronunciationDicts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PronunciationDictService.kt">delete</a>(params)</code>

# UacConnections

Methods:

- <code title="post /uac_connections">client.uacConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/UacConnectionService.kt">create</a>(params)</code>
- <code title="get /uac_connections/{id}">client.uacConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/UacConnectionService.kt">retrieve</a>(params)</code>
- <code title="patch /uac_connections/{id}">client.uacConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/UacConnectionService.kt">update</a>(params)</code>
- <code title="get /uac_connections">client.uacConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/UacConnectionService.kt">list</a>(params)</code>
- <code title="delete /uac_connections/{id}">client.uacConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/UacConnectionService.kt">delete</a>(params)</code>

## Actions

Methods:

- <code title="post /uac_connections/{id}/actions/check_registration_status">client.uacConnections().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/uacconnections/ActionService.kt">checkRegistrationStatus</a>(params)</code>

# VoiceSdkCallReports

Methods:

- <code title="get /voice_sdk_call_reports/{call_id}">client.voiceSdkCallReports().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VoiceSdkCallReportService.kt">retrieve</a>(params)</code>
- <code title="get /voice_sdk_call_reports">client.voiceSdkCallReports().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VoiceSdkCallReportService.kt">list</a>(params)</code>

# CallReasons

Methods:

- <code title="get /call_reasons">client.callReasons().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CallReasonService.kt">list</a>(params)</code>
- <code title="post /call_reasons/validate">client.callReasons().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CallReasonService.kt">validate</a>(params)</code>

# Dir

Methods:

- <code title="get /dir/{dir_id}">client.dir().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DirService.kt">retrieve</a>(params)</code>
- <code title="patch /dir/{dir_id}">client.dir().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DirService.kt">update</a>(params)</code>
- <code title="get /dir">client.dir().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DirService.kt">list</a>(params)</code>
- <code title="delete /dir/{dir_id}">client.dir().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DirService.kt">delete</a>(params)</code>
- <code title="post /dir/{dir_id}/bpo_loa">client.dir().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DirService.kt">bpoLoa</a>(params)</code>
- <code title="get /dir/document_types">client.dir().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DirService.kt">listDocumentTypes</a>()</code>
- <code title="get /dir/{dir_id}/infringement_claims">client.dir().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DirService.kt">listInfringementClaims</a>(params)</code>
- <code title="post /dir/{dir_id}/loa">client.dir().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DirService.kt">newLoa</a>(params)</code>
- <code title="get /dir/{dir_id}/bpo_authorizations">client.dir().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DirService.kt">retrieveBpoAuthorizations</a>(params)</code>
- <code title="post /dir/{dir_id}/submit">client.dir().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DirService.kt">submit</a>(params)</code>
- <code title="put /dir/{dir_id}/infringement_update">client.dir().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DirService.kt">updateInfringement</a>(params)</code>

## Comments

Methods:

- <code title="post /dir/{dir_id}/comments">client.dir().comments().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/dir/CommentService.kt">create</a>(params)</code>
- <code title="get /dir/{dir_id}/comments">client.dir().comments().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/dir/CommentService.kt">list</a>(params)</code>

## PhoneNumberBatches

Methods:

- <code title="get /dir/{dir_id}/phone_number_batches/{batch_id}">client.dir().phoneNumberBatches().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/dir/PhoneNumberBatchService.kt">retrieve</a>(params)</code>
- <code title="get /dir/{dir_id}/phone_number_batches">client.dir().phoneNumberBatches().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/dir/PhoneNumberBatchService.kt">list</a>(params)</code>

## PhoneNumbers

Methods:

- <code title="get /dir/{dir_id}/phone_numbers">client.dir().phoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/dir/PhoneNumberService.kt">list</a>(params)</code>
- <code title="post /dir/{dir_id}/phone_numbers">client.dir().phoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/dir/PhoneNumberService.kt">add</a>(params)</code>
- <code title="delete /dir/{dir_id}/phone_numbers">client.dir().phoneNumbers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/dir/PhoneNumberService.kt">remove</a>(params)</code>

## References

Methods:

- <code title="post /dir/{dir_id}/references">client.dir().references().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/dir/ReferenceService.kt">create</a>(params)</code>
- <code title="patch /dir/{dir_id}/references/{ref_type}/{slot}">client.dir().references().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/dir/ReferenceService.kt">update</a>(params)</code>
- <code title="get /dir/{dir_id}/references">client.dir().references().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/dir/ReferenceService.kt">list</a>(params)</code>

## VerifyEmail

Methods:

- <code title="post /dir/{dir_id}/verify_email">client.dir().verifyEmail().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/dir/VerifyEmailService.kt">create</a>(params)</code>
- <code title="get /dir/{dir_id}/verify_email">client.dir().verifyEmail().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/dir/VerifyEmailService.kt">list</a>(params)</code>
- <code title="post /dir/{dir_id}/verify_email/confirm">client.dir().verifyEmail().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/dir/VerifyEmailService.kt">confirm</a>(params)</code>

# InfringementClaims

Methods:

- <code title="get /infringement_claims/{claim_id}">client.infringementClaims().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/InfringementClaimService.kt">retrieve</a>(params)</code>
- <code title="post /infringement_claims/{claim_id}/contest">client.infringementClaims().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/InfringementClaimService.kt">contest</a>(params)</code>

# EmailBlocks

Methods:

- <code title="post /email_blocks">client.emailBlocks().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailBlockService.kt">create</a>(params)</code>
- <code title="get /email_blocks/{id}">client.emailBlocks().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailBlockService.kt">retrieve</a>(params)</code>
- <code title="get /email_blocks">client.emailBlocks().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailBlockService.kt">list</a>(params)</code>
- <code title="delete /email_blocks/{id}">client.emailBlocks().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailBlockService.kt">delete</a>(params)</code>
- <code title="get /email_blocks/{id}/events">client.emailBlocks().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailBlockService.kt">retrieveEvents</a>(params)</code>
- <code title="get /email_blocks/export">client.emailBlocks().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailBlockService.kt">retrieveExport</a>(params)</code>

## Imports

Methods:

- <code title="post /email_blocks/import">client.emailBlocks().imports().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailblocks/ImportService.kt">create</a>(params)</code>
- <code title="get /email_blocks/import/{id}">client.emailBlocks().imports().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailblocks/ImportService.kt">retrieve</a>(params)</code>

# EmailDomains

Methods:

- <code title="post /email_domains">client.emailDomains().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailDomainService.kt">create</a>(params)</code>
- <code title="get /email_domains/{id}">client.emailDomains().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailDomainService.kt">retrieve</a>(params)</code>
- <code title="patch /email_domains/{id}">client.emailDomains().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailDomainService.kt">update</a>(params)</code>
- <code title="get /email_domains">client.emailDomains().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailDomainService.kt">list</a>(params)</code>
- <code title="delete /email_domains/{id}">client.emailDomains().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailDomainService.kt">delete</a>(params)</code>
- <code title="get /email_domains/{domain_id}/dns_records">client.emailDomains().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailDomainService.kt">retrieveDnsRecords</a>(params)</code>
- <code title="get /email_domains/{id}/health">client.emailDomains().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailDomainService.kt">retrieveHealth</a>(params)</code>
- <code title="post /email_domains/{domain_id}/verify">client.emailDomains().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailDomainService.kt">verify</a>(params)</code>

## Webhooks

Methods:

- <code title="post /email_domains/{domain_id}/webhooks">client.emailDomains().webhooks().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emaildomains/WebhookService.kt">create</a>(params)</code>
- <code title="get /email_domains/{domain_id}/webhooks/{id}">client.emailDomains().webhooks().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emaildomains/WebhookService.kt">retrieve</a>(params)</code>
- <code title="patch /email_domains/{domain_id}/webhooks/{id}">client.emailDomains().webhooks().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emaildomains/WebhookService.kt">update</a>(params)</code>
- <code title="get /email_domains/{domain_id}/webhooks">client.emailDomains().webhooks().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emaildomains/WebhookService.kt">list</a>(params)</code>
- <code title="delete /email_domains/{domain_id}/webhooks/{id}">client.emailDomains().webhooks().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emaildomains/WebhookService.kt">delete</a>(params)</code>

# EmailEvents

Methods:

- <code title="get /email_events">client.emailEvents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailEventService.kt">list</a>(params)</code>
- <code title="get /email_events/stats">client.emailEvents().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailEventService.kt">retrieveStats</a>(params)</code>

# EmailInboxes

Methods:

- <code title="post /email_inboxes">client.emailInboxes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailInboxService.kt">create</a>(params)</code>
- <code title="get /email_inboxes/{id}">client.emailInboxes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailInboxService.kt">retrieve</a>(params)</code>
- <code title="get /email_inboxes">client.emailInboxes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailInboxService.kt">list</a>(params)</code>
- <code title="delete /email_inboxes/{id}">client.emailInboxes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailInboxService.kt">delete</a>(params)</code>

## Drafts

Methods:

- <code title="post /email_inboxes/{inbox_id}/drafts">client.emailInboxes().drafts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailinboxes/DraftService.kt">create</a>(params)</code>
- <code title="get /email_inboxes/{inbox_id}/drafts/{draft_id}">client.emailInboxes().drafts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailinboxes/DraftService.kt">retrieve</a>(params)</code>
- <code title="put /email_inboxes/{inbox_id}/drafts/{draft_id}">client.emailInboxes().drafts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailinboxes/DraftService.kt">update</a>(params)</code>
- <code title="get /email_inboxes/{inbox_id}/drafts">client.emailInboxes().drafts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailinboxes/DraftService.kt">list</a>(params)</code>
- <code title="delete /email_inboxes/{inbox_id}/drafts/{draft_id}">client.emailInboxes().drafts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailinboxes/DraftService.kt">delete</a>(params)</code>
- <code title="patch /email_inboxes/{inbox_id}/drafts/{draft_id}">client.emailInboxes().drafts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailinboxes/DraftService.kt">patch</a>(params)</code>
- <code title="post /email_inboxes/{inbox_id}/drafts/{draft_id}/send">client.emailInboxes().drafts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailinboxes/DraftService.kt">send</a>(params)</code>

## Filters

Methods:

- <code title="get /email_inboxes/{inbox_id}/filters">client.emailInboxes().filters().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailinboxes/FilterService.kt">list</a>(params)</code>
- <code title="post /email_inboxes/{inbox_id}/filters">client.emailInboxes().filters().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailinboxes/FilterService.kt">add</a>(params)</code>
- <code title="delete /email_inboxes/{inbox_id}/filters">client.emailInboxes().filters().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailinboxes/FilterService.kt">deleteAll</a>(params)</code>
- <code title="put /email_inboxes/{inbox_id}/filters">client.emailInboxes().filters().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailinboxes/FilterService.kt">replace</a>(params)</code>

## Messages

Methods:

- <code title="patch /email_inboxes/{inbox_id}/messages/{message_id}">client.emailInboxes().messages().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailinboxes/MessageService.kt">update</a>(params)</code>
- <code title="get /email_inboxes/{inbox_id}/messages">client.emailInboxes().messages().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailinboxes/MessageService.kt">list</a>(params)</code>
- <code title="post /email_inboxes/{inbox_id}/messages/{message_id}/drafts">client.emailInboxes().messages().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailinboxes/MessageService.kt">drafts</a>(params)</code>

### Actions

Methods:

- <code title="post /email_inboxes/{inbox_id}/messages/{message_id}/actions/forward">client.emailInboxes().messages().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailinboxes/messages/ActionService.kt">forward</a>(params)</code>
- <code title="post /email_inboxes/{inbox_id}/messages/{message_id}/actions/reply">client.emailInboxes().messages().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailinboxes/messages/ActionService.kt">reply</a>(params)</code>
- <code title="post /email_inboxes/{inbox_id}/messages/{message_id}/actions/reply_all">client.emailInboxes().messages().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailinboxes/messages/ActionService.kt">replyAll</a>(params)</code>

### Labels

Methods:

- <code title="post /email_inboxes/{inbox_id}/messages/{message_id}/labels">client.emailInboxes().messages().labels().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailinboxes/messages/LabelService.kt">create</a>(params)</code>
- <code title="delete /email_inboxes/{inbox_id}/messages/{message_id}/labels">client.emailInboxes().messages().labels().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailinboxes/messages/LabelService.kt">deleteAll</a>(params)</code>

## Threads

Methods:

- <code title="get /email_inboxes/{inbox_id}/threads/{thread_id}">client.emailInboxes().threads().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailinboxes/ThreadService.kt">retrieve</a>(params)</code>
- <code title="get /email_inboxes/{inbox_id}/threads">client.emailInboxes().threads().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailinboxes/ThreadService.kt">list</a>(params)</code>

### Labels

Methods:

- <code title="post /email_inboxes/{inbox_id}/threads/{thread_id}/labels">client.emailInboxes().threads().labels().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailinboxes/threads/LabelService.kt">create</a>(params)</code>
- <code title="delete /email_inboxes/{inbox_id}/threads/{thread_id}/labels">client.emailInboxes().threads().labels().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailinboxes/threads/LabelService.kt">deleteAll</a>(params)</code>

# EmailMessages

Methods:

- <code title="post /email_messages">client.emailMessages().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailMessageService.kt">create</a>(params)</code>
- <code title="get /email_messages/{id}">client.emailMessages().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailMessageService.kt">retrieve</a>(params)</code>
- <code title="get /email_messages">client.emailMessages().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailMessageService.kt">list</a>(params)</code>
- <code title="delete /email_messages/{id}">client.emailMessages().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailMessageService.kt">delete</a>(params)</code>
- <code title="post /email_messages/batch">client.emailMessages().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailMessageService.kt">batch</a>(params)</code>
- <code title="delete /email_messages">client.emailMessages().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailMessageService.kt">deleteAll</a>(params)</code>
- <code title="delete /email_messages/{email_id}/schedule">client.emailMessages().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailMessageService.kt">deleteSchedule</a>(params)</code>
- <code title="get /email_messages/{email_id}/events">client.emailMessages().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailMessageService.kt">retrieveEvents</a>(params)</code>
- <code title="patch /email_messages/{email_id}/schedule">client.emailMessages().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailMessageService.kt">updateSchedule</a>(params)</code>

## Recipients

Methods:

- <code title="get /email_messages/{email_id}/recipients/{recipient_id}">client.emailMessages().recipients().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailmessages/RecipientService.kt">retrieve</a>(params)</code>
- <code title="get /email_messages/{email_id}/recipients">client.emailMessages().recipients().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailmessages/RecipientService.kt">list</a>(params)</code>

# EmailTemplates

Methods:

- <code title="post /email_templates">client.emailTemplates().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailTemplateService.kt">create</a>(params)</code>
- <code title="get /email_templates/{id}">client.emailTemplates().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailTemplateService.kt">retrieve</a>(params)</code>
- <code title="patch /email_templates/{id}">client.emailTemplates().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailTemplateService.kt">update</a>(params)</code>
- <code title="get /email_templates">client.emailTemplates().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailTemplateService.kt">list</a>(params)</code>
- <code title="delete /email_templates/{id}">client.emailTemplates().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailTemplateService.kt">delete</a>(params)</code>
- <code title="post /email_templates/{id}/render">client.emailTemplates().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailTemplateService.kt">render</a>(params)</code>
- <code title="put /email_templates/{id}">client.emailTemplates().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailTemplateService.kt">replace</a>(params)</code>

# EmailThreads

Methods:

- <code title="get /email_threads/{thread_id}">client.emailThreads().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailThreadService.kt">retrieve</a>(params)</code>
- <code title="get /email_threads">client.emailThreads().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailThreadService.kt">list</a>(params)</code>

# EmailUnsubscribeGroups

Methods:

- <code title="post /email_unsubscribe_groups">client.emailUnsubscribeGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailUnsubscribeGroupService.kt">create</a>(params)</code>
- <code title="get /email_unsubscribe_groups/{id}">client.emailUnsubscribeGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailUnsubscribeGroupService.kt">retrieve</a>(params)</code>
- <code title="patch /email_unsubscribe_groups/{id}">client.emailUnsubscribeGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailUnsubscribeGroupService.kt">update</a>(params)</code>
- <code title="get /email_unsubscribe_groups">client.emailUnsubscribeGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailUnsubscribeGroupService.kt">list</a>(params)</code>
- <code title="delete /email_unsubscribe_groups/{id}">client.emailUnsubscribeGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailUnsubscribeGroupService.kt">delete</a>(params)</code>

## Suppressions

Methods:

- <code title="post /email_unsubscribe_groups/{id}/suppressions">client.emailUnsubscribeGroups().suppressions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailunsubscribegroups/SuppressionService.kt">create</a>(params)</code>
- <code title="get /email_unsubscribe_groups/{id}/suppressions">client.emailUnsubscribeGroups().suppressions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailunsubscribegroups/SuppressionService.kt">list</a>(params)</code>
- <code title="delete /email_unsubscribe_groups/{id}/suppressions/{email}">client.emailUnsubscribeGroups().suppressions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailunsubscribegroups/SuppressionService.kt">delete</a>(params)</code>

# EmailValidations

Methods:

- <code title="post /email_validations">client.emailValidations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/EmailValidationService.kt">create</a>(params)</code>

## Batch

Methods:

- <code title="post /email_validations/batch">client.emailValidations().batch().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailvalidations/BatchService.kt">create</a>(params)</code>
- <code title="get /email_validations/batch/{id}">client.emailValidations().batch().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/emailvalidations/BatchService.kt">retrieve</a>(params)</code>

# Pricing

## Products

Methods:

- <code title="get /pricing/products/{slug}">client.pricing().products().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/pricing/ProductService.kt">retrieve</a>(params)</code>
- <code title="get /pricing/products">client.pricing().products().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/pricing/ProductService.kt">list</a>(params)</code>

# WebSearch

Methods:

- <code title="post /web_search">client.webSearch().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/WebSearchService.kt">create</a>(params)</code>
- <code title="post /web_search/contents">client.webSearch().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/WebSearchService.kt">contents</a>(params)</code>

## Research

Methods:

- <code title="post /web_search/research">client.webSearch().research().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/websearch/ResearchService.kt">create</a>(params)</code>
- <code title="get /web_search/research/{task_id}">client.webSearch().research().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/websearch/ResearchService.kt">retrieve</a>(params)</code>

# MeetingSessions

Methods:

- <code title="post /meeting_sessions">client.meetingSessions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MeetingSessionService.kt">create</a>(params)</code>
- <code title="get /meeting_sessions/{id}">client.meetingSessions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MeetingSessionService.kt">retrieve</a>(params)</code>
- <code title="patch /meeting_sessions/{id}">client.meetingSessions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MeetingSessionService.kt">update</a>(params)</code>
- <code title="get /meeting_sessions">client.meetingSessions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MeetingSessionService.kt">list</a>(params)</code>
- <code title="delete /meeting_sessions/{id}">client.meetingSessions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MeetingSessionService.kt">delete</a>(params)</code>
- <code title="delete /meeting_sessions/{id}/recording_media">client.meetingSessions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MeetingSessionService.kt">deleteRecordingMedia</a>(params)</code>
- <code title="delete /meeting_sessions/{id}/transcript">client.meetingSessions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MeetingSessionService.kt">deleteTranscript</a>(params)</code>
- <code title="get /meeting_sessions/{id}/events">client.meetingSessions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MeetingSessionService.kt">retrieveEvents</a>(params)</code>
- <code title="get /meeting_sessions/{id}/meeting">client.meetingSessions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MeetingSessionService.kt">retrieveMeeting</a>(params)</code>
- <code title="get /meeting_sessions/{id}/recordings">client.meetingSessions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MeetingSessionService.kt">retrieveRecordings</a>(params)</code>
- <code title="get /meeting_sessions/{id}/transcript">client.meetingSessions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MeetingSessionService.kt">retrieveTranscript</a>(params)</code>

## Actions

Methods:

- <code title="post /meeting_sessions/{id}/actions/send_chat">client.meetingSessions().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/meetingsessions/ActionService.kt">sendChat</a>(params)</code>
- <code title="post /meeting_sessions/{id}/actions/speak">client.meetingSessions().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/meetingsessions/ActionService.kt">speak</a>(params)</code>
- <code title="post /meeting_sessions/{id}/actions/stop_speaking">client.meetingSessions().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/meetingsessions/ActionService.kt">stopSpeaking</a>(params)</code>

## Artifacts

Methods:

- <code title="post /meeting_sessions/{id}/artifacts">client.meetingSessions().artifacts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/meetingsessions/ArtifactService.kt">create</a>(params)</code>
- <code title="get /meeting_sessions/{id}/artifacts/{artifact_id}">client.meetingSessions().artifacts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/meetingsessions/ArtifactService.kt">retrieve</a>(params)</code>
- <code title="get /meeting_sessions/{id}/artifacts">client.meetingSessions().artifacts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/meetingsessions/ArtifactService.kt">list</a>(params)</code>

# ExternalRequirements

## SubNumberOrders

Methods:

- <code title="get /external_requirements/{regulatory_requirement_id}/sub_number_orders/{sub_number_order_id}">client.externalRequirements().subNumberOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/externalrequirements/SubNumberOrderService.kt">retrieve</a>(params)</code>
- <code title="post /external_requirements/{regulatory_requirement_id}/sub_number_orders/{sub_number_order_id}">client.externalRequirements().subNumberOrders().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/externalrequirements/SubNumberOrderService.kt">update</a>(params)</code>

# Compute

Methods:

- <code title="get /compute/actors/{id}">client.compute().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ComputeService.kt">retrieve</a>(params)</code>

## Funcs

Methods:

- <code title="get /compute/funcs">client.compute().funcs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/compute/FuncService.kt">list</a>(params)</code>
- <code title="get /compute/funcs/{id}/logs">client.compute().funcs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/compute/FuncService.kt">retrieveLogs</a>(params)</code>
- <code title="get /compute/funcs/{id}/metric_aggregates">client.compute().funcs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/compute/FuncService.kt">retrieveMetricAggregates</a>(params)</code>
- <code title="get /compute/funcs/{id}/revisions">client.compute().funcs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/compute/FuncService.kt">retrieveRevisions</a>(params)</code>
- <code title="get /compute/funcs/{id}/ship_inspection">client.compute().funcs().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/compute/FuncService.kt">retrieveShipInspection</a>(params)</code>

### Export

Methods:

- <code title="put /compute/funcs/{id}/logs/export">client.compute().funcs().export().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/compute/funcs/ExportService.kt">create</a>(params)</code>
- <code title="get /compute/funcs/{id}/logs/export">client.compute().funcs().export().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/compute/funcs/ExportService.kt">list</a>(params)</code>
- <code title="delete /compute/funcs/{id}/logs/export">client.compute().funcs().export().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/compute/funcs/ExportService.kt">deleteAll</a>(params)</code>

# NoiseSuppressionEngines

Methods:

- <code title="get /noise_suppression_engines">client.noiseSuppressionEngines().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NoiseSuppressionEngineService.kt">list</a>()</code>

# BotChallenge

Methods:

- <code title="post /bot_challenge">client.botChallenge().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/BotChallengeService.kt">create</a>(params)</code>

# BotSessions

Methods:

- <code title="get /bot_sessions">client.botSessions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/BotSessionService.kt">list</a>(params)</code>

# BotSignup

Methods:

- <code title="post /bot_signup">client.botSignup().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/BotSignupService.kt">create</a>(params)</code>

# MachinePayments

Methods:

- <code title="post /machine-payments/account-credit">client.machinePayments().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MachinePaymentService.kt">accountCredit</a>(params)</code>

# SpendLimits

Methods:

- <code title="post /spend_limits">client.spendLimits().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SpendLimitService.kt">create</a>(params)</code>
- <code title="patch /spend_limits/{product}">client.spendLimits().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SpendLimitService.kt">update</a>(params)</code>
- <code title="get /spend_limits">client.spendLimits().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SpendLimitService.kt">list</a>()</code>
- <code title="delete /spend_limits/{product}">client.spendLimits().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SpendLimitService.kt">delete</a>(params)</code>

# LlmTokenGateway

## Usage

Methods:

- <code title="get /llm_token_gateway/usage/export">client.llmTokenGateway().usage().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/llmtokengateway/UsageService.kt">retrieveExport</a>(params)</code>
- <code title="get /llm_token_gateway/usage/summary">client.llmTokenGateway().usage().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/llmtokengateway/UsageService.kt">retrieveSummary</a>(params)</code>

## Spend

Methods:

- <code title="get /llm_token_gateway/spend/events">client.llmTokenGateway().spend().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/llmtokengateway/SpendService.kt">retrieveEvents</a>(params)</code>
- <code title="get /llm_token_gateway/spend/summary">client.llmTokenGateway().spend().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/llmtokengateway/SpendService.kt">retrieveSummary</a>(params)</code>

## TokenGroups

Methods:

- <code title="post /llm_token_gateway/token_groups">client.llmTokenGateway().tokenGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/llmtokengateway/TokenGroupService.kt">create</a>(params)</code>
- <code title="get /llm_token_gateway/token_groups/{id}">client.llmTokenGateway().tokenGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/llmtokengateway/TokenGroupService.kt">retrieve</a>(params)</code>
- <code title="patch /llm_token_gateway/token_groups/{id}">client.llmTokenGateway().tokenGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/llmtokengateway/TokenGroupService.kt">update</a>(params)</code>
- <code title="get /llm_token_gateway/token_groups">client.llmTokenGateway().tokenGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/llmtokengateway/TokenGroupService.kt">list</a>(params)</code>
- <code title="delete /llm_token_gateway/token_groups/{id}">client.llmTokenGateway().tokenGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/llmtokengateway/TokenGroupService.kt">delete</a>(params)</code>

## TokenKeys

Methods:

- <code title="post /llm_token_gateway/token_keys">client.llmTokenGateway().tokenKeys().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/llmtokengateway/TokenKeyService.kt">create</a>(params)</code>
- <code title="get /llm_token_gateway/token_keys/{id}">client.llmTokenGateway().tokenKeys().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/llmtokengateway/TokenKeyService.kt">retrieve</a>(params)</code>
- <code title="patch /llm_token_gateway/token_keys/{id}">client.llmTokenGateway().tokenKeys().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/llmtokengateway/TokenKeyService.kt">update</a>(params)</code>
- <code title="get /llm_token_gateway/token_keys">client.llmTokenGateway().tokenKeys().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/llmtokengateway/TokenKeyService.kt">list</a>(params)</code>
- <code title="delete /llm_token_gateway/token_keys/{id}">client.llmTokenGateway().tokenKeys().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/llmtokengateway/TokenKeyService.kt">delete</a>(params)</code>

# SipRegistrationStatus

Methods:

- <code title="get /sip_registration_status">client.sipRegistrationStatus().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SipRegistrationStatusService.kt">list</a>(params)</code>

# DialMetrics

Methods:

- <code title="get /dial_metrics">client.dialMetrics().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DialMetricService.kt">list</a>(params)</code>

# TailscaleSubnetRouters

Methods:

- <code title="post /tailscale_subnet_routers">client.tailscaleSubnetRouters().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TailscaleSubnetRouterService.kt">create</a>(params)</code>
- <code title="get /tailscale_subnet_routers/{id}">client.tailscaleSubnetRouters().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TailscaleSubnetRouterService.kt">retrieve</a>(params)</code>
- <code title="patch /tailscale_subnet_routers/{id}">client.tailscaleSubnetRouters().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TailscaleSubnetRouterService.kt">update</a>(params)</code>
- <code title="get /tailscale_subnet_routers">client.tailscaleSubnetRouters().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TailscaleSubnetRouterService.kt">list</a>(params)</code>
- <code title="delete /tailscale_subnet_routers/{id}">client.tailscaleSubnetRouters().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TailscaleSubnetRouterService.kt">delete</a>(params)</code>

# ArtifactDownloads

Methods:

- <code title="get /artifact_downloads/{artifactId}">client.artifactDownloads().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/ArtifactDownloadService.kt">retrieve</a>(params)</code>

# Email

## DedicatedIps

Methods:

- <code title="post /email/dedicated_ips">client.email().dedicatedIps().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/email/DedicatedIpService.kt">create</a>(params)</code>
- <code title="get /email/dedicated_ips/{id}">client.email().dedicatedIps().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/email/DedicatedIpService.kt">retrieve</a>(params)</code>
- <code title="patch /email/dedicated_ips/{id}">client.email().dedicatedIps().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/email/DedicatedIpService.kt">update</a>(params)</code>
- <code title="get /email/dedicated_ips">client.email().dedicatedIps().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/email/DedicatedIpService.kt">list</a>(params)</code>
- <code title="delete /email/dedicated_ips/{id}">client.email().dedicatedIps().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/email/DedicatedIpService.kt">delete</a>(params)</code>

### Actions

Methods:

- <code title="post /email/dedicated_ips/{id}/actions/complete_warmup">client.email().dedicatedIps().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/email/dedicatedips/ActionService.kt">completeWarmup</a>(params)</code>
- <code title="post /email/dedicated_ips/{id}/actions/pause_warmup">client.email().dedicatedIps().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/email/dedicatedips/ActionService.kt">pauseWarmup</a>(params)</code>
- <code title="post /email/dedicated_ips/{id}/actions/resume_warmup">client.email().dedicatedIps().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/email/dedicatedips/ActionService.kt">resumeWarmup</a>(params)</code>
- <code title="post /email/dedicated_ips/{id}/actions/start_warmup">client.email().dedicatedIps().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/email/dedicatedips/ActionService.kt">startWarmup</a>(params)</code>

## IpPools

Methods:

- <code title="post /email/ip_pools">client.email().ipPools().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/email/IpPoolService.kt">create</a>(params)</code>
- <code title="get /email/ip_pools/{id}">client.email().ipPools().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/email/IpPoolService.kt">retrieve</a>(params)</code>
- <code title="patch /email/ip_pools/{id}">client.email().ipPools().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/email/IpPoolService.kt">update</a>(params)</code>
- <code title="get /email/ip_pools">client.email().ipPools().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/email/IpPoolService.kt">list</a>()</code>
- <code title="delete /email/ip_pools/{id}">client.email().ipPools().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/email/IpPoolService.kt">delete</a>(params)</code>

### Ips

Methods:

- <code title="post /email/ip_pools/{id}/ips">client.email().ipPools().ips().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/email/ippools/IpService.kt">create</a>(params)</code>
- <code title="delete /email/ip_pools/{id}/ips/{ip_id}">client.email().ipPools().ips().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/email/ippools/IpService.kt">delete</a>(params)</code>

# NetworkRoutes

Methods:

- <code title="post /network_routes">client.networkRoutes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NetworkRouteService.kt">create</a>(params)</code>
- <code title="get /network_routes/{id}">client.networkRoutes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NetworkRouteService.kt">retrieve</a>(params)</code>
- <code title="get /network_routes">client.networkRoutes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NetworkRouteService.kt">list</a>(params)</code>
- <code title="delete /network_routes/{id}">client.networkRoutes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/NetworkRouteService.kt">delete</a>(params)</code>

# PayConnectors

Methods:

- <code title="post /pay_connectors">client.payConnectors().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PayConnectorService.kt">create</a>(params)</code>
- <code title="get /pay_connectors/{name}">client.payConnectors().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PayConnectorService.kt">retrieve</a>(params)</code>
- <code title="patch /pay_connectors/{name}">client.payConnectors().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PayConnectorService.kt">update</a>(params)</code>
- <code title="get /pay_connectors">client.payConnectors().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PayConnectorService.kt">list</a>(params)</code>
- <code title="delete /pay_connectors/{name}">client.payConnectors().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/PayConnectorService.kt">delete</a>(params)</code>

# Tunnels

Methods:

- <code title="post /tunnels">client.tunnels().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TunnelService.kt">create</a>(params)</code>
- <code title="get /tunnels/{id}">client.tunnels().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TunnelService.kt">retrieve</a>(params)</code>
- <code title="get /tunnels">client.tunnels().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TunnelService.kt">list</a>(params)</code>
- <code title="delete /tunnels/{id}">client.tunnels().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/TunnelService.kt">delete</a>(params)</code>

## Actions

Methods:

- <code title="post /tunnels/{id}/actions/rotate_token">client.tunnels().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/tunnels/ActionService.kt">rotateToken</a>(params)</code>

# UserProfile

Methods:

- <code title="get /user_profile">client.userProfile().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/UserProfileService.kt">list</a>()</code>
- <code title="patch /user_profile">client.userProfile().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/UserProfileService.kt">patchAll</a>(params)</code>

# AgentGateways

Methods:

- <code title="post /agent_gateways">client.agentGateways().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AgentGatewayService.kt">create</a>(params)</code>
- <code title="get /agent_gateways/{instance_id}">client.agentGateways().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AgentGatewayService.kt">retrieve</a>(params)</code>
- <code title="get /agent_gateways">client.agentGateways().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AgentGatewayService.kt">list</a>(params)</code>
- <code title="delete /agent_gateways/{instance_id}">client.agentGateways().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AgentGatewayService.kt">delete</a>(params)</code>
- <code title="get /agent_gateways/{instance_id}/models">client.agentGateways().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AgentGatewayService.kt">retrieveModels</a>(params)</code>
- <code title="get /agent_gateways/{instance_id}/spend_logs">client.agentGateways().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AgentGatewayService.kt">retrieveSpendLogs</a>(params)</code>

## Apis

Methods:

- <code title="post /agent_gateways/{instance_id}/apis">client.agentGateways().apis().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/ApiService.kt">create</a>(params)</code>
- <code title="patch /agent_gateways/{instance_id}/apis/{api_id}">client.agentGateways().apis().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/ApiService.kt">update</a>(params)</code>
- <code title="get /agent_gateways/{instance_id}/apis">client.agentGateways().apis().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/ApiService.kt">list</a>(params)</code>
- <code title="delete /agent_gateways/{instance_id}/apis/{api_id}">client.agentGateways().apis().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/ApiService.kt">delete</a>(params)</code>

## Guardrails

Methods:

- <code title="post /agent_gateways/{instance_id}/guardrails">client.agentGateways().guardrails().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/GuardrailService.kt">create</a>(params)</code>
- <code title="patch /agent_gateways/{instance_id}/guardrails/{guardrail_id}">client.agentGateways().guardrails().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/GuardrailService.kt">update</a>(params)</code>
- <code title="get /agent_gateways/{instance_id}/guardrails">client.agentGateways().guardrails().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/GuardrailService.kt">list</a>(params)</code>
- <code title="delete /agent_gateways/{instance_id}/guardrails/{guardrail_id}">client.agentGateways().guardrails().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/GuardrailService.kt">delete</a>(params)</code>

## Keys

Methods:

- <code title="post /agent_gateways/{instance_id}/keys">client.agentGateways().keys().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/KeyService.kt">create</a>(params)</code>
- <code title="patch /agent_gateways/{instance_id}/keys/{key_id}">client.agentGateways().keys().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/KeyService.kt">update</a>(params)</code>
- <code title="get /agent_gateways/{instance_id}/keys">client.agentGateways().keys().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/KeyService.kt">list</a>(params)</code>
- <code title="delete /agent_gateways/{instance_id}/keys/{key_id}">client.agentGateways().keys().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/KeyService.kt">delete</a>(params)</code>

### ToolPermissions

Methods:

- <code title="put /agent_gateways/{instance_id}/keys/{key_id}/tool_permissions">client.agentGateways().keys().toolPermissions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/keys/ToolPermissionService.kt">create</a>(params)</code>
- <code title="get /agent_gateways/{instance_id}/keys/{key_id}/tool_permissions">client.agentGateways().keys().toolPermissions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/keys/ToolPermissionService.kt">list</a>(params)</code>

## McpServers

Methods:

- <code title="post /agent_gateways/{instance_id}/mcp_servers">client.agentGateways().mcpServers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/McpServerService.kt">create</a>(params)</code>
- <code title="patch /agent_gateways/{instance_id}/mcp_servers/{server_id}">client.agentGateways().mcpServers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/McpServerService.kt">update</a>(params)</code>
- <code title="get /agent_gateways/{instance_id}/mcp_servers">client.agentGateways().mcpServers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/McpServerService.kt">list</a>(params)</code>
- <code title="delete /agent_gateways/{instance_id}/mcp_servers/{server_id}">client.agentGateways().mcpServers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/McpServerService.kt">delete</a>(params)</code>

## Policies

Methods:

- <code title="post /agent_gateways/{instance_id}/policies">client.agentGateways().policies().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/PolicyService.kt">create</a>(params)</code>
- <code title="get /agent_gateways/{instance_id}/policies/{name}">client.agentGateways().policies().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/PolicyService.kt">retrieve</a>(params)</code>
- <code title="patch /agent_gateways/{instance_id}/policies/{name}">client.agentGateways().policies().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/PolicyService.kt">update</a>(params)</code>
- <code title="get /agent_gateways/{instance_id}/policies">client.agentGateways().policies().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/PolicyService.kt">list</a>(params)</code>
- <code title="delete /agent_gateways/{instance_id}/policies/{name}">client.agentGateways().policies().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/PolicyService.kt">delete</a>(params)</code>

## PolicyAttachments

Methods:

- <code title="post /agent_gateways/{instance_id}/policy_attachments">client.agentGateways().policyAttachments().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/PolicyAttachmentService.kt">create</a>(params)</code>
- <code title="get /agent_gateways/{instance_id}/policy_attachments">client.agentGateways().policyAttachments().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/PolicyAttachmentService.kt">list</a>(params)</code>
- <code title="delete /agent_gateways/{instance_id}/policy_attachments/{attachment_id}">client.agentGateways().policyAttachments().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/PolicyAttachmentService.kt">delete</a>(params)</code>

## Teams

Methods:

- <code title="post /agent_gateways/{instance_id}/teams">client.agentGateways().teams().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/TeamService.kt">create</a>(params)</code>
- <code title="patch /agent_gateways/{instance_id}/teams/{team_id}">client.agentGateways().teams().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/TeamService.kt">update</a>(params)</code>
- <code title="get /agent_gateways/{instance_id}/teams">client.agentGateways().teams().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/TeamService.kt">list</a>(params)</code>
- <code title="delete /agent_gateways/{instance_id}/teams/{team_id}">client.agentGateways().teams().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/TeamService.kt">delete</a>(params)</code>

### ToolPermissions

Methods:

- <code title="put /agent_gateways/{instance_id}/teams/{team_id}/tool_permissions">client.agentGateways().teams().toolPermissions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/teams/ToolPermissionService.kt">create</a>(params)</code>
- <code title="get /agent_gateways/{instance_id}/teams/{team_id}/tool_permissions">client.agentGateways().teams().toolPermissions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/teams/ToolPermissionService.kt">list</a>(params)</code>

## CaCertificates

Methods:

- <code title="post /agent_gateways/{instance_id}/ca_certificates">client.agentGateways().caCertificates().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/CaCertificateService.kt">create</a>(params)</code>
- <code title="get /agent_gateways/{instance_id}/ca_certificates/{certificate_id}">client.agentGateways().caCertificates().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/CaCertificateService.kt">retrieve</a>(params)</code>
- <code title="get /agent_gateways/{instance_id}/ca_certificates">client.agentGateways().caCertificates().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/CaCertificateService.kt">list</a>(params)</code>
- <code title="delete /agent_gateways/{instance_id}/ca_certificates/{certificate_id}">client.agentGateways().caCertificates().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentgateways/CaCertificateService.kt">delete</a>(params)</code>

# CalendarConnections

Methods:

- <code title="post /calendar_connections">client.calendarConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CalendarConnectionService.kt">create</a>(params)</code>
- <code title="get /calendar_connections/{id}">client.calendarConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CalendarConnectionService.kt">retrieve</a>(params)</code>
- <code title="patch /calendar_connections/{id}">client.calendarConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CalendarConnectionService.kt">update</a>(params)</code>
- <code title="get /calendar_connections">client.calendarConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CalendarConnectionService.kt">list</a>()</code>
- <code title="delete /calendar_connections/{id}">client.calendarConnections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/CalendarConnectionService.kt">delete</a>(params)</code>

## Meetings

Methods:

- <code title="patch /calendar_connections/{id}/meetings/{meeting_id}">client.calendarConnections().meetings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calendarconnections/MeetingService.kt">update</a>(params)</code>
- <code title="get /calendar_connections/{id}/meetings">client.calendarConnections().meetings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/calendarconnections/MeetingService.kt">list</a>(params)</code>

# MeetingBot

## Calendar

Methods:

- <code title="get /meeting_bot/calendar/oauth_callback">client.meetingBot().calendar().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/meetingbot/CalendarService.kt">retrieveOAuthCallback</a>(params)</code>

# DnsServers

Methods:

- <code title="post /dns_servers">client.dnsServers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DnsServerService.kt">create</a>(params)</code>
- <code title="get /dns_servers/{id}">client.dnsServers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DnsServerService.kt">retrieve</a>(params)</code>
- <code title="patch /dns_servers/{id}">client.dnsServers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DnsServerService.kt">update</a>(params)</code>
- <code title="get /dns_servers">client.dnsServers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DnsServerService.kt">list</a>(params)</code>
- <code title="delete /dns_servers/{id}">client.dnsServers().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/DnsServerService.kt">delete</a>(params)</code>

# Iam

Methods:

- <code title="post /iam/explain">client.iam().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/IamService.kt">explain</a>(params)</code>
- <code title="get /iam/access_logs">client.iam().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/IamService.kt">retrieveAccessLogs</a>(params)</code>
- <code title="post /iam/simulate">client.iam().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/IamService.kt">simulate</a>(params)</code>

## Actions

Methods:

- <code title="get /iam/actions/{id}">client.iam().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/ActionService.kt">retrieve</a>(params)</code>
- <code title="get /iam/actions">client.iam().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/ActionService.kt">list</a>(params)</code>

## ApiKeys

Methods:

- <code title="get /iam/api_keys">client.iam().apiKeys().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/ApiKeyService.kt">list</a>(params)</code>
- <code title="delete /iam/api_keys/{id}">client.iam().apiKeys().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/ApiKeyService.kt">delete</a>(params)</code>

### Actions

Methods:

- <code title="post /iam/api_keys/{id}/actions/activate">client.iam().apiKeys().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/apikeys/ActionService.kt">activate</a>(params)</code>
- <code title="post /iam/api_keys/{id}/actions/deactivate">client.iam().apiKeys().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/apikeys/ActionService.kt">deactivate</a>(params)</code>

### Scopes

Methods:

- <code title="post /iam/api_keys/{id}/scopes">client.iam().apiKeys().scopes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/apikeys/ScopeService.kt">create</a>(params)</code>
- <code title="put /iam/api_keys/{id}/scopes/{scope_id}">client.iam().apiKeys().scopes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/apikeys/ScopeService.kt">update</a>(params)</code>
- <code title="get /iam/api_keys/{id}/scopes">client.iam().apiKeys().scopes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/apikeys/ScopeService.kt">list</a>(params)</code>
- <code title="delete /iam/api_keys/{id}/scopes/{scope_id}">client.iam().apiKeys().scopes().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/apikeys/ScopeService.kt">delete</a>(params)</code>

## Grants

Methods:

- <code title="post /iam/grants">client.iam().grants().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/GrantService.kt">create</a>(params)</code>
- <code title="get /iam/grants">client.iam().grants().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/GrantService.kt">list</a>(params)</code>
- <code title="delete /iam/grants/{id}">client.iam().grants().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/GrantService.kt">delete</a>(params)</code>

## Roles

Methods:

- <code title="post /iam/roles">client.iam().roles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/RoleService.kt">create</a>(params)</code>
- <code title="get /iam/roles/{id}">client.iam().roles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/RoleService.kt">retrieve</a>(params)</code>
- <code title="patch /iam/roles/{id}">client.iam().roles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/RoleService.kt">update</a>(params)</code>
- <code title="get /iam/roles">client.iam().roles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/RoleService.kt">list</a>(params)</code>
- <code title="delete /iam/roles/{id}">client.iam().roles().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/RoleService.kt">delete</a>(params)</code>

### Statements

Methods:

- <code title="post /iam/roles/{role_id}/statements">client.iam().roles().statements().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/roles/StatementService.kt">create</a>(params)</code>
- <code title="put /iam/roles/{role_id}/statements/{statement_id}">client.iam().roles().statements().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/roles/StatementService.kt">update</a>(params)</code>
- <code title="get /iam/roles/{role_id}/statements">client.iam().roles().statements().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/roles/StatementService.kt">list</a>(params)</code>
- <code title="delete /iam/roles/{role_id}/statements/{statement_id}">client.iam().roles().statements().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/roles/StatementService.kt">delete</a>(params)</code>

## ServiceAccounts

Methods:

- <code title="post /iam/service_accounts">client.iam().serviceAccounts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/ServiceAccountService.kt">create</a>(params)</code>
- <code title="get /iam/service_accounts/{id}">client.iam().serviceAccounts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/ServiceAccountService.kt">retrieve</a>(params)</code>
- <code title="patch /iam/service_accounts/{id}">client.iam().serviceAccounts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/ServiceAccountService.kt">update</a>(params)</code>
- <code title="get /iam/service_accounts">client.iam().serviceAccounts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/ServiceAccountService.kt">list</a>(params)</code>
- <code title="delete /iam/service_accounts/{id}">client.iam().serviceAccounts().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/ServiceAccountService.kt">delete</a>(params)</code>

### Actions

Methods:

- <code title="post /iam/service_accounts/{id}/actions/disable">client.iam().serviceAccounts().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/serviceaccounts/ActionService.kt">disable</a>(params)</code>
- <code title="post /iam/service_accounts/{id}/actions/enable">client.iam().serviceAccounts().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/serviceaccounts/ActionService.kt">enable</a>(params)</code>

### Tokens

Methods:

- <code title="post /iam/service_accounts/{id}/tokens">client.iam().serviceAccounts().tokens().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/serviceaccounts/TokenService.kt">create</a>(params)</code>
- <code title="get /iam/service_accounts/{id}/tokens/{token_id}">client.iam().serviceAccounts().tokens().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/serviceaccounts/TokenService.kt">retrieve</a>(params)</code>
- <code title="patch /iam/service_accounts/{id}/tokens/{token_id}">client.iam().serviceAccounts().tokens().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/serviceaccounts/TokenService.kt">update</a>(params)</code>
- <code title="get /iam/service_accounts/{id}/tokens">client.iam().serviceAccounts().tokens().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/serviceaccounts/TokenService.kt">list</a>(params)</code>
- <code title="delete /iam/service_accounts/{id}/tokens/{token_id}">client.iam().serviceAccounts().tokens().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/serviceaccounts/TokenService.kt">delete</a>(params)</code>

#### Actions

Methods:

- <code title="post /iam/service_accounts/{id}/tokens/{token_id}/actions/activate">client.iam().serviceAccounts().tokens().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/serviceaccounts/tokens/ActionService.kt">activate</a>(params)</code>
- <code title="post /iam/service_accounts/{id}/tokens/{token_id}/actions/deactivate">client.iam().serviceAccounts().tokens().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/serviceaccounts/tokens/ActionService.kt">deactivate</a>(params)</code>

### FederatedCredentials

Methods:

- <code title="post /iam/service_accounts/{id}/federated_credentials">client.iam().serviceAccounts().federatedCredentials().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/serviceaccounts/FederatedCredentialService.kt">create</a>(params)</code>
- <code title="get /iam/service_accounts/{id}/federated_credentials">client.iam().serviceAccounts().federatedCredentials().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/serviceaccounts/FederatedCredentialService.kt">list</a>(params)</code>
- <code title="delete /iam/service_accounts/{id}/federated_credentials/{credential_id}">client.iam().serviceAccounts().federatedCredentials().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/serviceaccounts/FederatedCredentialService.kt">delete</a>(params)</code>

## Settings

Methods:

- <code title="get /iam/settings">client.iam().settings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/SettingService.kt">list</a>()</code>
- <code title="patch /iam/settings">client.iam().settings().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/SettingService.kt">patchAll</a>(params)</code>

### Actions

Methods:

- <code title="post /iam/settings/actions/apply_template">client.iam().settings().actions().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/settings/ActionService.kt">applyTemplate</a>(params)</code>

## Guardrail

Methods:

- <code title="delete /iam/guardrail">client.iam().guardrail().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/GuardrailService.kt">deleteAll</a>()</code>

### Statements

Methods:

- <code title="post /iam/guardrail/statements">client.iam().guardrail().statements().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/guardrail/StatementService.kt">create</a>(params)</code>
- <code title="put /iam/guardrail/statements/{statement_id}">client.iam().guardrail().statements().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/guardrail/StatementService.kt">update</a>(params)</code>
- <code title="get /iam/guardrail/statements">client.iam().guardrail().statements().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/guardrail/StatementService.kt">list</a>(params)</code>
- <code title="delete /iam/guardrail/statements/{statement_id}">client.iam().guardrail().statements().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/iam/guardrail/StatementService.kt">delete</a>(params)</code>

# SttIntegrations

Methods:

- <code title="post /stt_integrations">client.sttIntegrations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SttIntegrationService.kt">create</a>(params)</code>
- <code title="get /stt_integrations/{id}">client.sttIntegrations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SttIntegrationService.kt">retrieve</a>(params)</code>
- <code title="patch /stt_integrations/{id}">client.sttIntegrations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SttIntegrationService.kt">update</a>(params)</code>
- <code title="get /stt_integrations">client.sttIntegrations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SttIntegrationService.kt">list</a>(params)</code>
- <code title="delete /stt_integrations/{id}">client.sttIntegrations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SttIntegrationService.kt">delete</a>(params)</code>
- <code title="post /stt_integrations/{id}/disable">client.sttIntegrations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SttIntegrationService.kt">disable</a>(params)</code>
- <code title="post /stt_integrations/{id}/enable">client.sttIntegrations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SttIntegrationService.kt">enable</a>(params)</code>
- <code title="put /stt_integrations/{id}">client.sttIntegrations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SttIntegrationService.kt">replace</a>(params)</code>
- <code title="get /stt_integrations/discoverable">client.sttIntegrations().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/SttIntegrationService.kt">retrieveDiscoverable</a>(params)</code>

# AudioWatermarkDetections

Methods:

- <code title="post /audio_watermark_detections">client.audioWatermarkDetections().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AudioWatermarkDetectionService.kt">create</a>(params)</code>

# AgentRepos

Methods:

- <code title="get /agent_repos/events">client.agentRepos().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/AgentRepoService.kt">retrieveEvents</a>(params)</code>

## Maintenance

Methods:

- <code title="post /agent_repos/maintenance/sweep">client.agentRepos().maintenance().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/MaintenanceService.kt">sweep</a>()</code>

## Namespaces

Methods:

- <code title="post /agent_repos/namespaces">client.agentRepos().namespaces().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/NamespaceService.kt">create</a>(params)</code>
- <code title="get /agent_repos/namespaces/{namespace}">client.agentRepos().namespaces().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/NamespaceService.kt">retrieve</a>(params)</code>
- <code title="get /agent_repos/namespaces">client.agentRepos().namespaces().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/NamespaceService.kt">list</a>(params)</code>
- <code title="delete /agent_repos/namespaces/{namespace}">client.agentRepos().namespaces().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/NamespaceService.kt">delete</a>(params)</code>

### Repos

Methods:

- <code title="post /agent_repos/namespaces/{namespace}/repos">client.agentRepos().namespaces().repos().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/namespaces/RepoService.kt">create</a>(params)</code>
- <code title="get /agent_repos/namespaces/{namespace}/repos/{name}">client.agentRepos().namespaces().repos().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/namespaces/RepoService.kt">retrieve</a>(params)</code>
- <code title="patch /agent_repos/namespaces/{namespace}/repos/{name}">client.agentRepos().namespaces().repos().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/namespaces/RepoService.kt">update</a>(params)</code>
- <code title="get /agent_repos/namespaces/{namespace}/repos">client.agentRepos().namespaces().repos().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/namespaces/RepoService.kt">list</a>(params)</code>
- <code title="delete /agent_repos/namespaces/{namespace}/repos/{name}">client.agentRepos().namespaces().repos().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/namespaces/RepoService.kt">delete</a>(params)</code>
- <code title="post /agent_repos/namespaces/{namespace}/repos/{name}/commits">client.agentRepos().namespaces().repos().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/namespaces/RepoService.kt">commits</a>(params)</code>
- <code title="post /agent_repos/namespaces/{namespace}/repos/{name}/compact">client.agentRepos().namespaces().repos().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/namespaces/RepoService.kt">compact</a>(params)</code>
- <code title="post /agent_repos/namespaces/{namespace}/repos/{name}/fork">client.agentRepos().namespaces().repos().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/namespaces/RepoService.kt">fork</a>(params)</code>
- <code title="post /agent_repos/namespaces/{namespace}/repos/{name}/import">client.agentRepos().namespaces().repos().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/namespaces/RepoService.kt">import\_</a>(params)</code>
- <code title="get /agent_repos/namespaces/{namespace}/repos/{name}/blob/{hash}">client.agentRepos().namespaces().repos().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/namespaces/RepoService.kt">retrieveBlob</a>(params)</code>
- <code title="get /agent_repos/namespaces/{namespace}/repos/{name}/file">client.agentRepos().namespaces().repos().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/namespaces/RepoService.kt">retrieveFile</a>(params)</code>
- <code title="get /agent_repos/namespaces/{namespace}/repos/{name}/commit/{hash}">client.agentRepos().namespaces().repos().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/namespaces/RepoService.kt">retrieveGet</a>(params)</code>
- <code title="get /agent_repos/namespaces/{namespace}/repos/{name}/tree/{hash}">client.agentRepos().namespaces().repos().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/namespaces/RepoService.kt">retrieveGet3</a>(params)</code>
- <code title="get /agent_repos/namespaces/{namespace}/repos/{name}/log">client.agentRepos().namespaces().repos().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/namespaces/RepoService.kt">retrieveLog</a>(params)</code>
- <code title="get /agent_repos/namespaces/{namespace}/repos/{name}/raw/{ref}/{path}">client.agentRepos().namespaces().repos().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/namespaces/RepoService.kt">retrieveRaw</a>(params)</code>
- <code title="get /agent_repos/namespaces/{namespace}/repos/{name}/refs">client.agentRepos().namespaces().repos().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/namespaces/RepoService.kt">retrieveRefs</a>(params)</code>
- <code title="get /agent_repos/namespaces/{namespace}/repos/{name}/tokens">client.agentRepos().namespaces().repos().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/namespaces/RepoService.kt">retrieveTokens</a>(params)</code>

#### Branches

Methods:

- <code title="post /agent_repos/namespaces/{namespace}/repos/{name}/branches">client.agentRepos().namespaces().repos().branches().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/namespaces/repos/BranchService.kt">create</a>(params)</code>
- <code title="delete /agent_repos/namespaces/{namespace}/repos/{name}/branches/{branch}">client.agentRepos().namespaces().repos().branches().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/namespaces/repos/BranchService.kt">delete</a>(params)</code>

### Tokens

Methods:

- <code title="post /agent_repos/namespaces/{namespace}/tokens">client.agentRepos().namespaces().tokens().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/namespaces/TokenService.kt">create</a>(params)</code>
- <code title="delete /agent_repos/namespaces/{namespace}/tokens/{id}">client.agentRepos().namespaces().tokens().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/namespaces/TokenService.kt">delete</a>(params)</code>

## Storage

Methods:

- <code title="put /agent_repos/storage">client.agentRepos().storage().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/StorageService.kt">create</a>(params)</code>
- <code title="get /agent_repos/storage">client.agentRepos().storage().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/StorageService.kt">list</a>()</code>
- <code title="delete /agent_repos/storage">client.agentRepos().storage().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/StorageService.kt">deleteAll</a>()</code>

## Usage

Methods:

- <code title="get /agent_repos/usage">client.agentRepos().usage().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/UsageService.kt">list</a>()</code>
- <code title="get /agent_repos/usage/operations">client.agentRepos().usage().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/UsageService.kt">retrieveOperations</a>(params)</code>

## Webhook

Methods:

- <code title="put /agent_repos/webhook">client.agentRepos().webhook().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/WebhookService.kt">create</a>(params)</code>
- <code title="get /agent_repos/webhook">client.agentRepos().webhook().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/WebhookService.kt">list</a>()</code>
- <code title="delete /agent_repos/webhook">client.agentRepos().webhook().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/WebhookService.kt">deleteAll</a>()</code>
- <code title="post /agent_repos/webhook/deliver">client.agentRepos().webhook().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/agentrepos/WebhookService.kt">deliver</a>()</code>

# MeetingBotLoginGroups

Methods:

- <code title="post /meeting_bot_login_groups">client.meetingBotLoginGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MeetingBotLoginGroupService.kt">create</a>(params)</code>
- <code title="get /meeting_bot_login_groups/{id}">client.meetingBotLoginGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MeetingBotLoginGroupService.kt">retrieve</a>(params)</code>
- <code title="get /meeting_bot_login_groups">client.meetingBotLoginGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MeetingBotLoginGroupService.kt">list</a>()</code>
- <code title="delete /meeting_bot_login_groups/{id}">client.meetingBotLoginGroups().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/MeetingBotLoginGroupService.kt">delete</a>(params)</code>

## Logins

Methods:

- <code title="post /meeting_bot_login_groups/{id}/logins">client.meetingBotLoginGroups().logins().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/meetingbotlogingroups/LoginService.kt">create</a>(params)</code>
- <code title="delete /meeting_bot_login_groups/{id}/logins/{login_id}">client.meetingBotLoginGroups().logins().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/meetingbotlogingroups/LoginService.kt">delete</a>(params)</code>

# VoiceSamples

Methods:

- <code title="post /voice_samples">client.voiceSamples().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VoiceSampleService.kt">create</a>(params)</code>
- <code title="get /voice_samples/{id}">client.voiceSamples().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VoiceSampleService.kt">retrieve</a>(params)</code>
- <code title="get /voice_samples">client.voiceSamples().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VoiceSampleService.kt">list</a>(params)</code>
- <code title="delete /voice_samples/{id}">client.voiceSamples().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VoiceSampleService.kt">delete</a>(params)</code>
- <code title="post /voice_samples/from_clone">client.voiceSamples().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VoiceSampleService.kt">fromClone</a>(params)</code>
- <code title="get /voice_samples/{id}/audio">client.voiceSamples().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VoiceSampleService.kt">retrieveAudio</a>(params)</code>
- <code title="get /voice_samples/{id}/reference">client.voiceSamples().<a href="./telnyx-core/src/main/kotlin/com/telnyx/sdk/services/blocking/VoiceSampleService.kt">retrieveReference</a>(params)</code>
