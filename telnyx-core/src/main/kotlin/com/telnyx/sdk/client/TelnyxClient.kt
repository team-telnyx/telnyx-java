// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.client

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.services.blocking.AccessIpAddressService
import com.telnyx.sdk.services.blocking.AccessIpRangeService
import com.telnyx.sdk.services.blocking.ActionService
import com.telnyx.sdk.services.blocking.AddressService
import com.telnyx.sdk.services.blocking.AdvancedOrderService
import com.telnyx.sdk.services.blocking.AgentGatewayService
import com.telnyx.sdk.services.blocking.AgentRepoService
import com.telnyx.sdk.services.blocking.AiService
import com.telnyx.sdk.services.blocking.AlphanumericSenderIdService
import com.telnyx.sdk.services.blocking.ArtifactDownloadService
import com.telnyx.sdk.services.blocking.AudioWatermarkDetectionService
import com.telnyx.sdk.services.blocking.AuditEventService
import com.telnyx.sdk.services.blocking.AuthenticationProviderService
import com.telnyx.sdk.services.blocking.AvailablePhoneNumberBlockService
import com.telnyx.sdk.services.blocking.AvailablePhoneNumberService
import com.telnyx.sdk.services.blocking.BalanceService
import com.telnyx.sdk.services.blocking.BillingGroupService
import com.telnyx.sdk.services.blocking.BotChallengeService
import com.telnyx.sdk.services.blocking.BotSessionService
import com.telnyx.sdk.services.blocking.BotSignupService
import com.telnyx.sdk.services.blocking.BrowserSessionService
import com.telnyx.sdk.services.blocking.BulkSimCardActionService
import com.telnyx.sdk.services.blocking.BundlePricingService
import com.telnyx.sdk.services.blocking.CalendarConnectionService
import com.telnyx.sdk.services.blocking.CallControlApplicationService
import com.telnyx.sdk.services.blocking.CallEventService
import com.telnyx.sdk.services.blocking.CallReasonService
import com.telnyx.sdk.services.blocking.CallService
import com.telnyx.sdk.services.blocking.ChannelZoneService
import com.telnyx.sdk.services.blocking.ChargesBreakdownService
import com.telnyx.sdk.services.blocking.ChargesSummaryService
import com.telnyx.sdk.services.blocking.CommentService
import com.telnyx.sdk.services.blocking.ComputeService
import com.telnyx.sdk.services.blocking.ConferenceService
import com.telnyx.sdk.services.blocking.ConnectionService
import com.telnyx.sdk.services.blocking.CountryCoverageService
import com.telnyx.sdk.services.blocking.CredentialConnectionService
import com.telnyx.sdk.services.blocking.CustomStorageCredentialService
import com.telnyx.sdk.services.blocking.CustomerServiceRecordService
import com.telnyx.sdk.services.blocking.DetailRecordService
import com.telnyx.sdk.services.blocking.DialMetricService
import com.telnyx.sdk.services.blocking.DialogflowConnectionService
import com.telnyx.sdk.services.blocking.DirService
import com.telnyx.sdk.services.blocking.DnsServerService
import com.telnyx.sdk.services.blocking.DocumentLinkService
import com.telnyx.sdk.services.blocking.DocumentService
import com.telnyx.sdk.services.blocking.DynamicEmergencyAddressService
import com.telnyx.sdk.services.blocking.DynamicEmergencyEndpointService
import com.telnyx.sdk.services.blocking.EmailBlockService
import com.telnyx.sdk.services.blocking.EmailDomainService
import com.telnyx.sdk.services.blocking.EmailEventService
import com.telnyx.sdk.services.blocking.EmailInboxService
import com.telnyx.sdk.services.blocking.EmailMessageService
import com.telnyx.sdk.services.blocking.EmailService
import com.telnyx.sdk.services.blocking.EmailTemplateService
import com.telnyx.sdk.services.blocking.EmailThreadService
import com.telnyx.sdk.services.blocking.EmailUnsubscribeGroupService
import com.telnyx.sdk.services.blocking.EmailValidationService
import com.telnyx.sdk.services.blocking.EnterpriseService
import com.telnyx.sdk.services.blocking.ExternalConnectionService
import com.telnyx.sdk.services.blocking.ExternalRequirementService
import com.telnyx.sdk.services.blocking.FaxApplicationService
import com.telnyx.sdk.services.blocking.FaxService
import com.telnyx.sdk.services.blocking.FqdnConnectionService
import com.telnyx.sdk.services.blocking.FqdnService
import com.telnyx.sdk.services.blocking.GlobalIpAllowedPortService
import com.telnyx.sdk.services.blocking.GlobalIpAssignmentService
import com.telnyx.sdk.services.blocking.GlobalIpAssignmentsUsageService
import com.telnyx.sdk.services.blocking.GlobalIpHealthCheckService
import com.telnyx.sdk.services.blocking.GlobalIpHealthCheckTypeService
import com.telnyx.sdk.services.blocking.GlobalIpLatencyService
import com.telnyx.sdk.services.blocking.GlobalIpProtocolService
import com.telnyx.sdk.services.blocking.GlobalIpService
import com.telnyx.sdk.services.blocking.IamService
import com.telnyx.sdk.services.blocking.InboundChannelService
import com.telnyx.sdk.services.blocking.InexplicitNumberOrderService
import com.telnyx.sdk.services.blocking.InfringementClaimService
import com.telnyx.sdk.services.blocking.IntegrationSecretService
import com.telnyx.sdk.services.blocking.InventoryCoverageService
import com.telnyx.sdk.services.blocking.InvoiceService
import com.telnyx.sdk.services.blocking.IpConnectionService
import com.telnyx.sdk.services.blocking.IpService
import com.telnyx.sdk.services.blocking.LedgerBillingGroupReportService
import com.telnyx.sdk.services.blocking.LegacyService
import com.telnyx.sdk.services.blocking.ListService
import com.telnyx.sdk.services.blocking.LlmTokenGatewayService
import com.telnyx.sdk.services.blocking.MachinePaymentService
import com.telnyx.sdk.services.blocking.ManagedAccountService
import com.telnyx.sdk.services.blocking.MediaService
import com.telnyx.sdk.services.blocking.MeetingBotLoginGroupService
import com.telnyx.sdk.services.blocking.MeetingBotService
import com.telnyx.sdk.services.blocking.MeetingSessionService
import com.telnyx.sdk.services.blocking.MessageService
import com.telnyx.sdk.services.blocking.Messaging10dlcService
import com.telnyx.sdk.services.blocking.MessagingHostedNumberOrderService
import com.telnyx.sdk.services.blocking.MessagingHostedNumberService
import com.telnyx.sdk.services.blocking.MessagingNumbersBulkUpdateService
import com.telnyx.sdk.services.blocking.MessagingOptoutService
import com.telnyx.sdk.services.blocking.MessagingProfileMetricService
import com.telnyx.sdk.services.blocking.MessagingProfileService
import com.telnyx.sdk.services.blocking.MessagingService
import com.telnyx.sdk.services.blocking.MessagingTollfreeService
import com.telnyx.sdk.services.blocking.MessagingUrlDomainService
import com.telnyx.sdk.services.blocking.MobileNetworkOperatorService
import com.telnyx.sdk.services.blocking.MobilePhoneNumberService
import com.telnyx.sdk.services.blocking.MobilePushCredentialService
import com.telnyx.sdk.services.blocking.MobileVoiceConnectionService
import com.telnyx.sdk.services.blocking.NetworkCoverageService
import com.telnyx.sdk.services.blocking.NetworkRouteService
import com.telnyx.sdk.services.blocking.NetworkService
import com.telnyx.sdk.services.blocking.NoiseSuppressionEngineService
import com.telnyx.sdk.services.blocking.NotificationChannelService
import com.telnyx.sdk.services.blocking.NotificationEventConditionService
import com.telnyx.sdk.services.blocking.NotificationEventService
import com.telnyx.sdk.services.blocking.NotificationProfileService
import com.telnyx.sdk.services.blocking.NotificationSettingService
import com.telnyx.sdk.services.blocking.NumberBlockOrderService
import com.telnyx.sdk.services.blocking.NumberLookupService
import com.telnyx.sdk.services.blocking.NumberOrderPhoneNumberService
import com.telnyx.sdk.services.blocking.NumberOrderService
import com.telnyx.sdk.services.blocking.NumberReservationService
import com.telnyx.sdk.services.blocking.NumbersFeatureService
import com.telnyx.sdk.services.blocking.OAuthClientService
import com.telnyx.sdk.services.blocking.OAuthGrantService
import com.telnyx.sdk.services.blocking.OAuthService
import com.telnyx.sdk.services.blocking.OperatorConnectService
import com.telnyx.sdk.services.blocking.OrganizationService
import com.telnyx.sdk.services.blocking.OtaUpdateService
import com.telnyx.sdk.services.blocking.OutboundVoiceProfileService
import com.telnyx.sdk.services.blocking.PayConnectorService
import com.telnyx.sdk.services.blocking.PaymentService
import com.telnyx.sdk.services.blocking.PhoneNumberBlockService
import com.telnyx.sdk.services.blocking.PhoneNumberService
import com.telnyx.sdk.services.blocking.PhoneNumbersRegulatoryRequirementService
import com.telnyx.sdk.services.blocking.PortabilityCheckService
import com.telnyx.sdk.services.blocking.PortingOrderService
import com.telnyx.sdk.services.blocking.PortingPhoneNumberService
import com.telnyx.sdk.services.blocking.PortingService
import com.telnyx.sdk.services.blocking.PortoutService
import com.telnyx.sdk.services.blocking.PricingService
import com.telnyx.sdk.services.blocking.PrivateWirelessGatewayService
import com.telnyx.sdk.services.blocking.PronunciationDictService
import com.telnyx.sdk.services.blocking.PublicInternetGatewayService
import com.telnyx.sdk.services.blocking.QueueService
import com.telnyx.sdk.services.blocking.RcService
import com.telnyx.sdk.services.blocking.RecordingService
import com.telnyx.sdk.services.blocking.RecordingTranscriptionService
import com.telnyx.sdk.services.blocking.RegionService
import com.telnyx.sdk.services.blocking.RegulatoryRequirementService
import com.telnyx.sdk.services.blocking.ReportService
import com.telnyx.sdk.services.blocking.ReputationService
import com.telnyx.sdk.services.blocking.RequirementGroupService
import com.telnyx.sdk.services.blocking.RequirementService
import com.telnyx.sdk.services.blocking.RequirementTypeService
import com.telnyx.sdk.services.blocking.RoomCompositionService
import com.telnyx.sdk.services.blocking.RoomParticipantService
import com.telnyx.sdk.services.blocking.RoomRecordingService
import com.telnyx.sdk.services.blocking.RoomService
import com.telnyx.sdk.services.blocking.SessionAnalysisService
import com.telnyx.sdk.services.blocking.SetiService
import com.telnyx.sdk.services.blocking.ShortCodeService
import com.telnyx.sdk.services.blocking.SimCardDataUsageNotificationService
import com.telnyx.sdk.services.blocking.SimCardGroupService
import com.telnyx.sdk.services.blocking.SimCardOrderPreviewService
import com.telnyx.sdk.services.blocking.SimCardOrderService
import com.telnyx.sdk.services.blocking.SimCardService
import com.telnyx.sdk.services.blocking.SipRegistrationStatusService
import com.telnyx.sdk.services.blocking.SiprecConnectorService
import com.telnyx.sdk.services.blocking.SpeechToTextService
import com.telnyx.sdk.services.blocking.SpendLimitService
import com.telnyx.sdk.services.blocking.StorageService
import com.telnyx.sdk.services.blocking.SttIntegrationService
import com.telnyx.sdk.services.blocking.SubNumberOrderService
import com.telnyx.sdk.services.blocking.SubNumberOrdersReportService
import com.telnyx.sdk.services.blocking.TailscaleSubnetRouterService
import com.telnyx.sdk.services.blocking.TelephonyCredentialService
import com.telnyx.sdk.services.blocking.TermsOfServiceService
import com.telnyx.sdk.services.blocking.TexmlApplicationService
import com.telnyx.sdk.services.blocking.TexmlService
import com.telnyx.sdk.services.blocking.TextToSpeechService
import com.telnyx.sdk.services.blocking.TrafficPolicyProfileService
import com.telnyx.sdk.services.blocking.TunnelService
import com.telnyx.sdk.services.blocking.UacConnectionService
import com.telnyx.sdk.services.blocking.UsageReportService
import com.telnyx.sdk.services.blocking.UserAddressService
import com.telnyx.sdk.services.blocking.UserProfileService
import com.telnyx.sdk.services.blocking.UserTagService
import com.telnyx.sdk.services.blocking.VerificationService
import com.telnyx.sdk.services.blocking.VerifiedNumberService
import com.telnyx.sdk.services.blocking.VerifyProfileService
import com.telnyx.sdk.services.blocking.VirtualCrossConnectService
import com.telnyx.sdk.services.blocking.VirtualCrossConnectsCoverageService
import com.telnyx.sdk.services.blocking.VoiceCloneService
import com.telnyx.sdk.services.blocking.VoiceDesignService
import com.telnyx.sdk.services.blocking.VoiceSampleService
import com.telnyx.sdk.services.blocking.VoiceSdkCallReportService
import com.telnyx.sdk.services.blocking.WebSearchService
import com.telnyx.sdk.services.blocking.WebhookDeliveryService
import com.telnyx.sdk.services.blocking.WebhookService
import com.telnyx.sdk.services.blocking.WellKnownService
import com.telnyx.sdk.services.blocking.WhatsappMessageTemplateService
import com.telnyx.sdk.services.blocking.WhatsappService
import com.telnyx.sdk.services.blocking.WireguardInterfaceService
import com.telnyx.sdk.services.blocking.WireguardPeerService
import com.telnyx.sdk.services.blocking.WirelessBlocklistService
import com.telnyx.sdk.services.blocking.WirelessBlocklistValueService
import com.telnyx.sdk.services.blocking.WirelessService
import com.telnyx.sdk.services.blocking.X402Service
import java.util.function.Consumer

/**
 * A client for interacting with the Telnyx REST API synchronously. You can also switch to
 * asynchronous execution via the [async] method.
 *
 * This client performs best when you create a single instance and reuse it for all interactions
 * with the REST API. This is because each client holds its own connection pool and thread pools.
 * Reusing connections and threads reduces latency and saves memory. The client also handles rate
 * limiting per client. This means that creating and using multiple instances at the same time will
 * not respect rate limits.
 *
 * The threads and connections that are held will be released automatically if they remain idle. But
 * if you are writing an application that needs to aggressively release unused resources, then you
 * may call [close].
 */
interface TelnyxClient {

    /**
     * Returns a version of this client that uses asynchronous execution.
     *
     * The returned client shares its resources, like its connection pool and thread pools, with
     * this client.
     */
    fun async(): TelnyxClientAsync

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): TelnyxClient

    fun browserSessions(): BrowserSessionService

    fun legacy(): LegacyService

    fun oauth(): OAuthService

    fun oauthClients(): OAuthClientService

    fun oauthGrants(): OAuthGrantService

    fun webhooks(): WebhookService

    /** IP Address Operations */
    fun accessIpAddress(): AccessIpAddressService

    /** IP Range Operations */
    fun accessIpRanges(): AccessIpRangeService

    fun actions(): ActionService

    /**
     * Operations to work with Address records. Address records are emergency-validated addresses
     * meant to be associated with phone numbers. They are validated for emergency usage purposes at
     * creation time, although you may validate them separately with a custom workflow using the
     * ValidateAddress operation separately. Address records are not usable for physical orders,
     * such as for Telnyx SIM cards, please use UserAddress for that. It is not possible to entirely
     * skip emergency service validation for Address records; if an emergency provider for a phone
     * number rejects the address then it cannot be used on a phone number. To prevent records from
     * getting out of sync, Address records are immutable and cannot be altered once created. If you
     * realize you need to alter an address, a new record must be created with the differing
     * address.
     */
    fun addresses(): AddressService

    fun advancedOrders(): AdvancedOrderService

    fun ai(): AiService

    /** Audit log operations. */
    fun auditEvents(): AuditEventService

    fun authenticationProviders(): AuthenticationProviderService

    /** Number search */
    fun availablePhoneNumberBlocks(): AvailablePhoneNumberBlockService

    /** Number search */
    fun availablePhoneNumbers(): AvailablePhoneNumberService

    /** Billing operations */
    fun balance(): BalanceService

    /** Billing groups operations */
    fun billingGroups(): BillingGroupService

    /** View SIM card actions, their progress and timestamps using the SIM Card Actions API */
    fun bulkSimCardActions(): BulkSimCardActionService

    fun bundlePricing(): BundlePricingService

    /** Call Control applications operations */
    fun callControlApplications(): CallControlApplicationService

    /** Call Control debugging */
    fun callEvents(): CallEventService

    fun calls(): CallService

    /** Voice Channels */
    fun channelZones(): ChannelZoneService

    fun chargesBreakdown(): ChargesBreakdownService

    fun chargesSummary(): ChargesSummaryService

    /** Number orders */
    fun comments(): CommentService

    /** Conference command operations */
    fun conferences(): ConferenceService

    fun connections(): ConnectionService

    /** Country Coverage */
    fun countryCoverage(): CountryCoverageService

    /** Credential connection operations */
    fun credentialConnections(): CredentialConnectionService

    /** Call Recordings operations. */
    fun customStorageCredentials(): CustomStorageCredentialService

    /** Customer Service Record operations */
    fun customerServiceRecords(): CustomerServiceRecordService

    /** Detail Records operations */
    fun detailRecords(): DetailRecordService

    /** Dialogflow Connection Operations. */
    fun dialogflowConnections(): DialogflowConnectionService

    /** Documents */
    fun documentLinks(): DocumentLinkService

    /** Documents */
    fun documents(): DocumentService

    /** Dynamic emergency address operations */
    fun dynamicEmergencyAddresses(): DynamicEmergencyAddressService

    /** Dynamic Emergency Endpoints */
    fun dynamicEmergencyEndpoints(): DynamicEmergencyEndpointService

    /** External Connections operations */
    fun externalConnections(): ExternalConnectionService

    /** Fax Applications operations */
    fun faxApplications(): FaxApplicationService

    /** Programmable fax command operations */
    fun faxes(): FaxService

    /** FQDN connection operations */
    fun fqdnConnections(): FqdnConnectionService

    /** FQDN operations */
    fun fqdns(): FqdnService

    /** Global IPs */
    fun globalIpAllowedPorts(): GlobalIpAllowedPortService

    /** Global IPs */
    fun globalIpAssignments(): GlobalIpAssignmentService

    /** Global IPs */
    fun globalIpAssignmentsUsage(): GlobalIpAssignmentsUsageService

    /** Global IPs */
    fun globalIpHealthCheckTypes(): GlobalIpHealthCheckTypeService

    /** Global IPs */
    fun globalIpHealthChecks(): GlobalIpHealthCheckService

    /** Global IPs */
    fun globalIpLatency(): GlobalIpLatencyService

    /** Global IPs */
    fun globalIpProtocols(): GlobalIpProtocolService

    /** Global IPs */
    fun globalIps(): GlobalIpService

    /** Voice Channels */
    fun inboundChannels(): InboundChannelService

    /** Store and retrieve integration secrets */
    fun integrationSecrets(): IntegrationSecretService

    /** Inventory Level */
    fun inventoryCoverage(): InventoryCoverageService

    fun invoices(): InvoiceService

    /** IP connection operations */
    fun ipConnections(): IpConnectionService

    /** IP operations */
    fun ips(): IpService

    /** Ledger billing reports */
    fun ledgerBillingGroupReports(): LedgerBillingGroupReportService

    /** Voice Channels */
    fun list(): ListService

    /** Managed Accounts operations */
    fun managedAccounts(): ManagedAccountService

    /** Media Storage operations */
    fun media(): MediaService

    fun messages(): MessageService

    fun messaging(): MessagingService

    /** Manage your messaging hosted numbers */
    fun messagingHostedNumberOrders(): MessagingHostedNumberOrderService

    fun messagingHostedNumbers(): MessagingHostedNumberService

    /** Configure your phone numbers */
    fun messagingNumbersBulkUpdates(): MessagingNumbersBulkUpdateService

    /** Opt-Out Management */
    fun messagingOptouts(): MessagingOptoutService

    fun messagingProfiles(): MessagingProfileService

    fun messagingTollfree(): MessagingTollfreeService

    /** Messaging URL Domains */
    fun messagingUrlDomains(): MessagingUrlDomainService

    /** Mobile network operators operations */
    fun mobileNetworkOperators(): MobileNetworkOperatorService

    /** Mobile push credential management */
    fun mobilePushCredentials(): MobilePushCredentialService

    fun networkCoverage(): NetworkCoverageService

    /** Network operations */
    fun networks(): NetworkService

    /** Notification settings operations */
    fun notificationChannels(): NotificationChannelService

    /** Notification settings operations */
    fun notificationEventConditions(): NotificationEventConditionService

    /** Notification settings operations */
    fun notificationEvents(): NotificationEventService

    /** Notification settings operations */
    fun notificationProfiles(): NotificationProfileService

    /** Notification settings operations */
    fun notificationSettings(): NotificationSettingService

    fun numberBlockOrders(): NumberBlockOrderService

    /** Look up phone number data */
    fun numberLookup(): NumberLookupService

    fun numberOrderPhoneNumbers(): NumberOrderPhoneNumberService

    /** Number orders */
    fun numberOrders(): NumberOrderService

    /** Number reservations */
    fun numberReservations(): NumberReservationService

    fun numbersFeatures(): NumbersFeatureService

    fun operatorConnect(): OperatorConnectService

    /** OTA updates operations */
    fun otaUpdates(): OtaUpdateService

    /** Outbound voice profiles operations */
    fun outboundVoiceProfiles(): OutboundVoiceProfileService

    /** Operations for managing stored payment transactions. */
    fun payment(): PaymentService

    fun phoneNumberBlocks(): PhoneNumberBlockService

    /** Configure your phone numbers */
    fun phoneNumbers(): PhoneNumberService

    /** Regulatory Requirements */
    fun phoneNumbersRegulatoryRequirements(): PhoneNumbersRegulatoryRequirementService

    /** Determining portability of phone numbers */
    fun portabilityChecks(): PortabilityCheckService

    /** Endpoints related to porting orders management. */
    fun porting(): PortingService

    /** Endpoints related to porting orders management. */
    fun portingOrders(): PortingOrderService

    /** Endpoints related to porting orders management. */
    fun portingPhoneNumbers(): PortingPhoneNumberService

    /** Number portout operations */
    fun portouts(): PortoutService

    /** Private Wireless Gateways operations */
    fun privateWirelessGateways(): PrivateWirelessGatewayService

    /** Public Internet Gateway operations */
    fun publicInternetGateways(): PublicInternetGatewayService

    /** Queue commands operations */
    fun queues(): QueueService

    fun rcs(): RcService

    /** Call Recordings operations. */
    fun recordingTranscriptions(): RecordingTranscriptionService

    /** Call Recordings operations. */
    fun recordings(): RecordingService

    /** Regions */
    fun regions(): RegionService

    /** Regulatory Requirements */
    fun regulatoryRequirements(): RegulatoryRequirementService

    fun reports(): ReportService

    fun speechToText(): SpeechToTextService

    /** Requirement Groups */
    fun requirementGroups(): RequirementGroupService

    /** Types of requirements for international numbers and porting orders */
    fun requirementTypes(): RequirementTypeService

    /** Requirements for international numbers and porting orders */
    fun requirements(): RequirementService

    /** Rooms Compositions operations. */
    fun roomCompositions(): RoomCompositionService

    /** Rooms Participants operations. */
    fun roomParticipants(): RoomParticipantService

    /** Rooms Recordings operations. */
    fun roomRecordings(): RoomRecordingService

    /** Rooms operations. */
    fun rooms(): RoomService

    /** Observability into Telnyx platform stability and performance. */
    fun seti(): SetiService

    /** Short codes */
    fun shortCodes(): ShortCodeService

    /** SIM Cards operations */
    fun simCardDataUsageNotifications(): SimCardDataUsageNotificationService

    /** SIM Card Groups operations */
    fun simCardGroups(): SimCardGroupService

    /** SIM Card Orders operations */
    fun simCardOrderPreview(): SimCardOrderPreviewService

    /** SIM Card Orders operations */
    fun simCardOrders(): SimCardOrderService

    /** SIM Cards operations */
    fun simCards(): SimCardService

    /** SIPREC connectors configuration. */
    fun siprecConnectors(): SiprecConnectorService

    /** Migrate data from an external provider into Telnyx Cloud Storage */
    fun storage(): StorageService

    fun subNumberOrders(): SubNumberOrderService

    /** Number orders */
    fun subNumberOrdersReport(): SubNumberOrdersReportService

    fun telephonyCredentials(): TelephonyCredentialService

    /** TeXML REST Commands */
    fun texml(): TexmlService

    /** TeXML Applications operations */
    fun texmlApplications(): TexmlApplicationService

    /** Text to speech streaming command operations */
    fun textToSpeech(): TextToSpeechService

    /** Usage data reporting across Telnyx products */
    fun usageReports(): UsageReportService

    /**
     * Operations for working with UserAddress records. UserAddress records are stored addresses
     * that users can use for non-emergency-calling purposes, such as for shipping addresses for
     * orders of wireless SIMs (or other physical items). They cannot be used for emergency calling
     * and are distinct from Address records, which are used on phone numbers.
     */
    fun userAddresses(): UserAddressService

    /** User-defined tags for Telnyx resources */
    fun userTags(): UserTagService

    /** Two factor authentication API */
    fun verifications(): VerificationService

    /** Verified Numbers operations */
    fun verifiedNumbers(): VerifiedNumberService

    /** Two factor authentication API */
    fun verifyProfiles(): VerifyProfileService

    /** Virtual Cross Connect operations */
    fun virtualCrossConnects(): VirtualCrossConnectService

    /** Virtual Cross Connect operations */
    fun virtualCrossConnectsCoverage(): VirtualCrossConnectsCoverageService

    /** Webhooks operations */
    fun webhookDeliveries(): WebhookDeliveryService

    /** WireGuard Interface operations */
    fun wireguardInterfaces(): WireguardInterfaceService

    /** WireGuard Interface operations */
    fun wireguardPeers(): WireguardPeerService

    /** Regions for wireless services */
    fun wireless(): WirelessService

    /** Wireless Blocklists operations */
    fun wirelessBlocklistValues(): WirelessBlocklistValueService

    /** Wireless Blocklists operations */
    fun wirelessBlocklists(): WirelessBlocklistService

    fun wellKnown(): WellKnownService

    /** Inexplicit number orders for bulk purchasing without specifying exact numbers */
    fun inexplicitNumberOrders(): InexplicitNumberOrderService

    /** Mobile phone number operations */
    fun mobilePhoneNumbers(): MobilePhoneNumberService

    /** Mobile voice connection operations */
    fun mobileVoiceConnections(): MobileVoiceConnectionService

    fun messaging10dlc(): Messaging10dlcService

    fun organizations(): OrganizationService

    fun alphanumericSenderIds(): AlphanumericSenderIdService

    fun messagingProfileMetrics(): MessagingProfileMetricService

    /** Analyze voice AI sessions, costs, and event hierarchies across Telnyx products. */
    fun sessionAnalysis(): SessionAnalysisService

    fun whatsapp(): WhatsappService

    /** Manage Whatsapp message templates */
    fun whatsappMessageTemplates(): WhatsappMessageTemplateService

    fun x402(): X402Service

    /** Capture and manage voice identities as clones for use in text-to-speech synthesis. */
    fun voiceClones(): VoiceCloneService

    /** Create and manage AI-generated voice designs using natural language prompts. */
    fun voiceDesigns(): VoiceDesignService

    /** Traffic Policy Profiles operations */
    fun trafficPolicyProfiles(): TrafficPolicyProfileService

    /** Manage the legal-entity record that owns your DIRs and phone numbers. */
    fun enterprises(): EnterpriseService

    fun reputation(): ReputationService

    /** Accept and review the Branded Calling and Phone Number Reputation terms of service. */
    fun termsOfService(): TermsOfServiceService

    /**
     * Manage pronunciation dictionaries for text-to-speech synthesis. Dictionaries contain alias
     * items (text replacement) and phoneme items (IPA pronunciation notation) that control how
     * specific words are spoken.
     */
    fun pronunciationDicts(): PronunciationDictService

    /** UAC connection operations */
    fun uacConnections(): UacConnectionService

    /** Retrieve raw Voice SDK call report stats payloads for WebRTC call troubleshooting. */
    fun voiceSdkCallReports(): VoiceSdkCallReportService

    /** Static reference values the API accepts: call reasons, document types, rejection types. */
    fun callReasons(): CallReasonService

    fun dir(): DirService

    /**
     * Trademark or impersonation claims filed against your DIR. Customers may contest a claim with
     * supporting evidence.
     */
    fun infringementClaims(): InfringementClaimService

    /** Recipient suppression records (`/v2/email_blocks`). */
    fun emailBlocks(): EmailBlockService

    fun emailDomains(): EmailDomainService

    /** Retrieve account-level email events and event statistics. */
    fun emailEvents(): EmailEventService

    /**
     * Create and manage agent inboxes, retrieve inbound messages and threads, and reply to or
     * forward messages.
     */
    fun emailInboxes(): EmailInboxService

    /**
     * Send and manage email messages. Legacy `/v2/emails` routes are aliases for these endpoints.
     */
    fun emailMessages(): EmailMessageService

    /** Create, list, retrieve, update, delete, and render Liquid email templates. */
    fun emailTemplates(): EmailTemplateService

    /**
     * Account-wide conversation threads across every inbox, for agents operating many inboxes at
     * once.
     */
    fun emailThreads(): EmailThreadService

    /** Named groups and group-scoped suppressions. */
    fun emailUnsubscribeGroups(): EmailUnsubscribeGroupService

    /** Validate email addresses synchronously or in asynchronous batches. */
    fun emailValidations(): EmailValidationService

    fun pricing(): PricingService

    fun webSearch(): WebSearchService

    fun meetingSessions(): MeetingSessionService

    fun externalRequirements(): ExternalRequirementService

    /** Inspect Stateful Actor types */
    fun compute(): ComputeService

    /**
     * Noise suppression engines that can be selected when configuring noise suppression on voice
     * connections.
     */
    fun noiseSuppressionEngines(): NoiseSuppressionEngineService

    /**
     * Agentic (bot) signup for Telnyx accounts. An AI agent solves a reverse-CAPTCHA challenge
     * designed to be easy for LLMs and hard for humans, registers an account, and signs in by
     * consuming a magic link emailed to the account owner. All endpoints are public and
     * unauthenticated; signup endpoints are additionally gated by the freemium feature flags and
     * per-country availability.
     */
    fun botChallenge(): BotChallengeService

    /**
     * Agentic (bot) signup for Telnyx accounts. An AI agent solves a reverse-CAPTCHA challenge
     * designed to be easy for LLMs and hard for humans, registers an account, and signs in by
     * consuming a magic link emailed to the account owner. All endpoints are public and
     * unauthenticated; signup endpoints are additionally gated by the freemium feature flags and
     * per-country availability.
     */
    fun botSessions(): BotSessionService

    /**
     * Agentic (bot) signup for Telnyx accounts. An AI agent solves a reverse-CAPTCHA challenge
     * designed to be easy for LLMs and hard for humans, registers an account, and signs in by
     * consuming a magic link emailed to the account owner. All endpoints are public and
     * unauthenticated; signup endpoints are additionally gated by the freemium feature flags and
     * per-country availability.
     */
    fun botSignup(): BotSignupService

    /**
     * Machine payment (MPP) account-credit operations. Fund your Telnyx account programmatically
     * from a machine or agent using the Machine Payment Protocol, an HTTP-402 flow settled via
     * Stripe or Tempo.
     */
    fun machinePayments(): MachinePaymentService

    /**
     * Daily and monthly spend limits per product. A limit applies to the organization of the
     * authenticated user, or to the user's own account when they belong to no organization; every
     * user of the organization sees and changes the same limits.
     * - **Periods.** `daily` covers the current UTC day and `monthly` the current UTC calendar
     *   month. The two limits are independent: you can set either, both or neither.
     * - **Blocking.** When spend in a period goes above the limit (strictly greater), the product
     *   is blocked until the period ends: 00:00 UTC the next day for `daily`, 00:00 UTC on the 1st
     *   of the next month for `monthly`. A block appears within about 2 minutes (daily) or 10
     *   minutes (monthly) of the spend being recorded.
     * - **Changes apply immediately.** Creating, updating or deleting a limit checks the period's
     *   spend in the same request: raising the limit above the spend, or removing it, lifts that
     *   period's block, and lowering it below the spend blocks the product at once. The
     *   `evaluation` object in the response says what happened.
     * - **Supported products.** Today only `inference` supports spend limits. A blocked account
     *   gets HTTP 403 with the error title `Inference spend limit reached` (code `10039`) on new
     *   billable chat completions, Responses, Anthropic Messages and classification requests;
     *   requests already running finish normally. Take the list of products from the list
     *   operation.
     * - **API key limits.** For `inference`, a limit can also apply to one API key, named by
     *   `credential_id`: the key's identifier as recorded on usage, never its secret. When the
     *   key's spend goes above its own limit, only that key is blocked, with the error title `API
     *   key spend limit reached` (code `10039`); the account's other keys keep working. The API key
     *   limits of a period cannot add up to more than the total limit when the total has an amount.
     *   Only language-model requests authenticated with an API key count toward its limit.
     * - **Limits set by Telnyx.** Telnyx support can also set a limit on your account. It is listed
     *   with `origin: operator` and you can update or delete it like your own.
     */
    fun spendLimits(): SpendLimitService

    fun llmTokenGateway(): LlmTokenGatewayService

    /** UAC connection operations */
    fun sipRegistrationStatus(): SipRegistrationStatusService

    /** Call information */
    fun dialMetrics(): DialMetricService

    /** Tailscale Subnet Router operations */
    fun tailscaleSubnetRouters(): TailscaleSubnetRouterService

    /** Download screenshots and other artifacts. */
    fun artifactDownloads(): ArtifactDownloadService

    fun email(): EmailService

    /** Routes on a Network that send a CIDR to a next hop, such as a tunnel. */
    fun networkRoutes(): NetworkRouteService

    /** Generic payment connector configuration. */
    fun payConnectors(): PayConnectorService

    /** Tunnels connect a Network to hosts behind a tunnel process within the user's network. */
    fun tunnels(): TunnelService

    /** Read and update the authenticated user's profile and data locality. */
    fun userProfile(): UserProfileService

    fun agentGateways(): AgentGatewayService

    /** Connect calendars and manage automatic meeting joins. */
    fun calendarConnections(): CalendarConnectionService

    fun meetingBot(): MeetingBotService

    /** DNS servers resolve private names and forward queries through a Network. */
    fun dnsServers(): DnsServerService

    fun iam(): IamService

    /**
     * Register and manage speech-to-text (STT) engines you publish, and find the public engines
     * other organizations published, so an AI Assistant, TeXML, Call Control or a WebSocket session
     * can transcribe with one, using your own key for it, instead of a Telnyx-integrated vendor.
     */
    fun sttIntegrations(): SttIntegrationService

    /** Detect the Telnyx text-to-speech watermark in audio. */
    fun audioWatermarkDetections(): AudioWatermarkDetectionService

    /** Push and import events, and their signed webhook delivery. */
    fun agentRepos(): AgentRepoService

    /** Manage the customer-owned Google Meet and Teams accounts that signed-in bots join as. */
    fun meetingBotLoginGroups(): MeetingBotLoginGroupService

    /**
     * Store reusable reference recordings and clone them with any voice clone provider and model.
     */
    fun voiceSamples(): VoiceSampleService

    /**
     * Closes this client, relinquishing any underlying resources.
     *
     * This is purposefully not inherited from [AutoCloseable] because the client is long-lived and
     * usually should not be synchronously closed via try-with-resources.
     *
     * It's also usually not necessary to call this method at all. the default HTTP client
     * automatically releases threads and connections if they remain idle, but if you are writing an
     * application that needs to aggressively release unused resources, then you may call this
     * method.
     */
    fun close()

    /** A view of [TelnyxClient] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): TelnyxClient.WithRawResponse

        fun browserSessions(): BrowserSessionService.WithRawResponse

        fun legacy(): LegacyService.WithRawResponse

        fun oauth(): OAuthService.WithRawResponse

        fun oauthClients(): OAuthClientService.WithRawResponse

        fun oauthGrants(): OAuthGrantService.WithRawResponse

        fun webhooks(): WebhookService.WithRawResponse

        /** IP Address Operations */
        fun accessIpAddress(): AccessIpAddressService.WithRawResponse

        /** IP Range Operations */
        fun accessIpRanges(): AccessIpRangeService.WithRawResponse

        fun actions(): ActionService.WithRawResponse

        /**
         * Operations to work with Address records. Address records are emergency-validated
         * addresses meant to be associated with phone numbers. They are validated for emergency
         * usage purposes at creation time, although you may validate them separately with a custom
         * workflow using the ValidateAddress operation separately. Address records are not usable
         * for physical orders, such as for Telnyx SIM cards, please use UserAddress for that. It is
         * not possible to entirely skip emergency service validation for Address records; if an
         * emergency provider for a phone number rejects the address then it cannot be used on a
         * phone number. To prevent records from getting out of sync, Address records are immutable
         * and cannot be altered once created. If you realize you need to alter an address, a new
         * record must be created with the differing address.
         */
        fun addresses(): AddressService.WithRawResponse

        fun advancedOrders(): AdvancedOrderService.WithRawResponse

        fun ai(): AiService.WithRawResponse

        /** Audit log operations. */
        fun auditEvents(): AuditEventService.WithRawResponse

        fun authenticationProviders(): AuthenticationProviderService.WithRawResponse

        /** Number search */
        fun availablePhoneNumberBlocks(): AvailablePhoneNumberBlockService.WithRawResponse

        /** Number search */
        fun availablePhoneNumbers(): AvailablePhoneNumberService.WithRawResponse

        /** Billing operations */
        fun balance(): BalanceService.WithRawResponse

        /** Billing groups operations */
        fun billingGroups(): BillingGroupService.WithRawResponse

        /** View SIM card actions, their progress and timestamps using the SIM Card Actions API */
        fun bulkSimCardActions(): BulkSimCardActionService.WithRawResponse

        fun bundlePricing(): BundlePricingService.WithRawResponse

        /** Call Control applications operations */
        fun callControlApplications(): CallControlApplicationService.WithRawResponse

        /** Call Control debugging */
        fun callEvents(): CallEventService.WithRawResponse

        fun calls(): CallService.WithRawResponse

        /** Voice Channels */
        fun channelZones(): ChannelZoneService.WithRawResponse

        fun chargesBreakdown(): ChargesBreakdownService.WithRawResponse

        fun chargesSummary(): ChargesSummaryService.WithRawResponse

        /** Number orders */
        fun comments(): CommentService.WithRawResponse

        /** Conference command operations */
        fun conferences(): ConferenceService.WithRawResponse

        fun connections(): ConnectionService.WithRawResponse

        /** Country Coverage */
        fun countryCoverage(): CountryCoverageService.WithRawResponse

        /** Credential connection operations */
        fun credentialConnections(): CredentialConnectionService.WithRawResponse

        /** Call Recordings operations. */
        fun customStorageCredentials(): CustomStorageCredentialService.WithRawResponse

        /** Customer Service Record operations */
        fun customerServiceRecords(): CustomerServiceRecordService.WithRawResponse

        /** Detail Records operations */
        fun detailRecords(): DetailRecordService.WithRawResponse

        /** Dialogflow Connection Operations. */
        fun dialogflowConnections(): DialogflowConnectionService.WithRawResponse

        /** Documents */
        fun documentLinks(): DocumentLinkService.WithRawResponse

        /** Documents */
        fun documents(): DocumentService.WithRawResponse

        /** Dynamic emergency address operations */
        fun dynamicEmergencyAddresses(): DynamicEmergencyAddressService.WithRawResponse

        /** Dynamic Emergency Endpoints */
        fun dynamicEmergencyEndpoints(): DynamicEmergencyEndpointService.WithRawResponse

        /** External Connections operations */
        fun externalConnections(): ExternalConnectionService.WithRawResponse

        /** Fax Applications operations */
        fun faxApplications(): FaxApplicationService.WithRawResponse

        /** Programmable fax command operations */
        fun faxes(): FaxService.WithRawResponse

        /** FQDN connection operations */
        fun fqdnConnections(): FqdnConnectionService.WithRawResponse

        /** FQDN operations */
        fun fqdns(): FqdnService.WithRawResponse

        /** Global IPs */
        fun globalIpAllowedPorts(): GlobalIpAllowedPortService.WithRawResponse

        /** Global IPs */
        fun globalIpAssignments(): GlobalIpAssignmentService.WithRawResponse

        /** Global IPs */
        fun globalIpAssignmentsUsage(): GlobalIpAssignmentsUsageService.WithRawResponse

        /** Global IPs */
        fun globalIpHealthCheckTypes(): GlobalIpHealthCheckTypeService.WithRawResponse

        /** Global IPs */
        fun globalIpHealthChecks(): GlobalIpHealthCheckService.WithRawResponse

        /** Global IPs */
        fun globalIpLatency(): GlobalIpLatencyService.WithRawResponse

        /** Global IPs */
        fun globalIpProtocols(): GlobalIpProtocolService.WithRawResponse

        /** Global IPs */
        fun globalIps(): GlobalIpService.WithRawResponse

        /** Voice Channels */
        fun inboundChannels(): InboundChannelService.WithRawResponse

        /** Store and retrieve integration secrets */
        fun integrationSecrets(): IntegrationSecretService.WithRawResponse

        /** Inventory Level */
        fun inventoryCoverage(): InventoryCoverageService.WithRawResponse

        fun invoices(): InvoiceService.WithRawResponse

        /** IP connection operations */
        fun ipConnections(): IpConnectionService.WithRawResponse

        /** IP operations */
        fun ips(): IpService.WithRawResponse

        /** Ledger billing reports */
        fun ledgerBillingGroupReports(): LedgerBillingGroupReportService.WithRawResponse

        /** Voice Channels */
        fun list(): ListService.WithRawResponse

        /** Managed Accounts operations */
        fun managedAccounts(): ManagedAccountService.WithRawResponse

        /** Media Storage operations */
        fun media(): MediaService.WithRawResponse

        fun messages(): MessageService.WithRawResponse

        fun messaging(): MessagingService.WithRawResponse

        /** Manage your messaging hosted numbers */
        fun messagingHostedNumberOrders(): MessagingHostedNumberOrderService.WithRawResponse

        fun messagingHostedNumbers(): MessagingHostedNumberService.WithRawResponse

        /** Configure your phone numbers */
        fun messagingNumbersBulkUpdates(): MessagingNumbersBulkUpdateService.WithRawResponse

        /** Opt-Out Management */
        fun messagingOptouts(): MessagingOptoutService.WithRawResponse

        fun messagingProfiles(): MessagingProfileService.WithRawResponse

        fun messagingTollfree(): MessagingTollfreeService.WithRawResponse

        /** Messaging URL Domains */
        fun messagingUrlDomains(): MessagingUrlDomainService.WithRawResponse

        /** Mobile network operators operations */
        fun mobileNetworkOperators(): MobileNetworkOperatorService.WithRawResponse

        /** Mobile push credential management */
        fun mobilePushCredentials(): MobilePushCredentialService.WithRawResponse

        fun networkCoverage(): NetworkCoverageService.WithRawResponse

        /** Network operations */
        fun networks(): NetworkService.WithRawResponse

        /** Notification settings operations */
        fun notificationChannels(): NotificationChannelService.WithRawResponse

        /** Notification settings operations */
        fun notificationEventConditions(): NotificationEventConditionService.WithRawResponse

        /** Notification settings operations */
        fun notificationEvents(): NotificationEventService.WithRawResponse

        /** Notification settings operations */
        fun notificationProfiles(): NotificationProfileService.WithRawResponse

        /** Notification settings operations */
        fun notificationSettings(): NotificationSettingService.WithRawResponse

        fun numberBlockOrders(): NumberBlockOrderService.WithRawResponse

        /** Look up phone number data */
        fun numberLookup(): NumberLookupService.WithRawResponse

        fun numberOrderPhoneNumbers(): NumberOrderPhoneNumberService.WithRawResponse

        /** Number orders */
        fun numberOrders(): NumberOrderService.WithRawResponse

        /** Number reservations */
        fun numberReservations(): NumberReservationService.WithRawResponse

        fun numbersFeatures(): NumbersFeatureService.WithRawResponse

        fun operatorConnect(): OperatorConnectService.WithRawResponse

        /** OTA updates operations */
        fun otaUpdates(): OtaUpdateService.WithRawResponse

        /** Outbound voice profiles operations */
        fun outboundVoiceProfiles(): OutboundVoiceProfileService.WithRawResponse

        /** Operations for managing stored payment transactions. */
        fun payment(): PaymentService.WithRawResponse

        fun phoneNumberBlocks(): PhoneNumberBlockService.WithRawResponse

        /** Configure your phone numbers */
        fun phoneNumbers(): PhoneNumberService.WithRawResponse

        /** Regulatory Requirements */
        fun phoneNumbersRegulatoryRequirements():
            PhoneNumbersRegulatoryRequirementService.WithRawResponse

        /** Determining portability of phone numbers */
        fun portabilityChecks(): PortabilityCheckService.WithRawResponse

        /** Endpoints related to porting orders management. */
        fun porting(): PortingService.WithRawResponse

        /** Endpoints related to porting orders management. */
        fun portingOrders(): PortingOrderService.WithRawResponse

        /** Endpoints related to porting orders management. */
        fun portingPhoneNumbers(): PortingPhoneNumberService.WithRawResponse

        /** Number portout operations */
        fun portouts(): PortoutService.WithRawResponse

        /** Private Wireless Gateways operations */
        fun privateWirelessGateways(): PrivateWirelessGatewayService.WithRawResponse

        /** Public Internet Gateway operations */
        fun publicInternetGateways(): PublicInternetGatewayService.WithRawResponse

        /** Queue commands operations */
        fun queues(): QueueService.WithRawResponse

        fun rcs(): RcService.WithRawResponse

        /** Call Recordings operations. */
        fun recordingTranscriptions(): RecordingTranscriptionService.WithRawResponse

        /** Call Recordings operations. */
        fun recordings(): RecordingService.WithRawResponse

        /** Regions */
        fun regions(): RegionService.WithRawResponse

        /** Regulatory Requirements */
        fun regulatoryRequirements(): RegulatoryRequirementService.WithRawResponse

        fun reports(): ReportService.WithRawResponse

        fun speechToText(): SpeechToTextService.WithRawResponse

        /** Requirement Groups */
        fun requirementGroups(): RequirementGroupService.WithRawResponse

        /** Types of requirements for international numbers and porting orders */
        fun requirementTypes(): RequirementTypeService.WithRawResponse

        /** Requirements for international numbers and porting orders */
        fun requirements(): RequirementService.WithRawResponse

        /** Rooms Compositions operations. */
        fun roomCompositions(): RoomCompositionService.WithRawResponse

        /** Rooms Participants operations. */
        fun roomParticipants(): RoomParticipantService.WithRawResponse

        /** Rooms Recordings operations. */
        fun roomRecordings(): RoomRecordingService.WithRawResponse

        /** Rooms operations. */
        fun rooms(): RoomService.WithRawResponse

        /** Observability into Telnyx platform stability and performance. */
        fun seti(): SetiService.WithRawResponse

        /** Short codes */
        fun shortCodes(): ShortCodeService.WithRawResponse

        /** SIM Cards operations */
        fun simCardDataUsageNotifications(): SimCardDataUsageNotificationService.WithRawResponse

        /** SIM Card Groups operations */
        fun simCardGroups(): SimCardGroupService.WithRawResponse

        /** SIM Card Orders operations */
        fun simCardOrderPreview(): SimCardOrderPreviewService.WithRawResponse

        /** SIM Card Orders operations */
        fun simCardOrders(): SimCardOrderService.WithRawResponse

        /** SIM Cards operations */
        fun simCards(): SimCardService.WithRawResponse

        /** SIPREC connectors configuration. */
        fun siprecConnectors(): SiprecConnectorService.WithRawResponse

        /** Migrate data from an external provider into Telnyx Cloud Storage */
        fun storage(): StorageService.WithRawResponse

        fun subNumberOrders(): SubNumberOrderService.WithRawResponse

        /** Number orders */
        fun subNumberOrdersReport(): SubNumberOrdersReportService.WithRawResponse

        fun telephonyCredentials(): TelephonyCredentialService.WithRawResponse

        /** TeXML REST Commands */
        fun texml(): TexmlService.WithRawResponse

        /** TeXML Applications operations */
        fun texmlApplications(): TexmlApplicationService.WithRawResponse

        /** Text to speech streaming command operations */
        fun textToSpeech(): TextToSpeechService.WithRawResponse

        /** Usage data reporting across Telnyx products */
        fun usageReports(): UsageReportService.WithRawResponse

        /**
         * Operations for working with UserAddress records. UserAddress records are stored addresses
         * that users can use for non-emergency-calling purposes, such as for shipping addresses for
         * orders of wireless SIMs (or other physical items). They cannot be used for emergency
         * calling and are distinct from Address records, which are used on phone numbers.
         */
        fun userAddresses(): UserAddressService.WithRawResponse

        /** User-defined tags for Telnyx resources */
        fun userTags(): UserTagService.WithRawResponse

        /** Two factor authentication API */
        fun verifications(): VerificationService.WithRawResponse

        /** Verified Numbers operations */
        fun verifiedNumbers(): VerifiedNumberService.WithRawResponse

        /** Two factor authentication API */
        fun verifyProfiles(): VerifyProfileService.WithRawResponse

        /** Virtual Cross Connect operations */
        fun virtualCrossConnects(): VirtualCrossConnectService.WithRawResponse

        /** Virtual Cross Connect operations */
        fun virtualCrossConnectsCoverage(): VirtualCrossConnectsCoverageService.WithRawResponse

        /** Webhooks operations */
        fun webhookDeliveries(): WebhookDeliveryService.WithRawResponse

        /** WireGuard Interface operations */
        fun wireguardInterfaces(): WireguardInterfaceService.WithRawResponse

        /** WireGuard Interface operations */
        fun wireguardPeers(): WireguardPeerService.WithRawResponse

        /** Regions for wireless services */
        fun wireless(): WirelessService.WithRawResponse

        /** Wireless Blocklists operations */
        fun wirelessBlocklistValues(): WirelessBlocklistValueService.WithRawResponse

        /** Wireless Blocklists operations */
        fun wirelessBlocklists(): WirelessBlocklistService.WithRawResponse

        fun wellKnown(): WellKnownService.WithRawResponse

        /** Inexplicit number orders for bulk purchasing without specifying exact numbers */
        fun inexplicitNumberOrders(): InexplicitNumberOrderService.WithRawResponse

        /** Mobile phone number operations */
        fun mobilePhoneNumbers(): MobilePhoneNumberService.WithRawResponse

        /** Mobile voice connection operations */
        fun mobileVoiceConnections(): MobileVoiceConnectionService.WithRawResponse

        fun messaging10dlc(): Messaging10dlcService.WithRawResponse

        fun organizations(): OrganizationService.WithRawResponse

        fun alphanumericSenderIds(): AlphanumericSenderIdService.WithRawResponse

        fun messagingProfileMetrics(): MessagingProfileMetricService.WithRawResponse

        /** Analyze voice AI sessions, costs, and event hierarchies across Telnyx products. */
        fun sessionAnalysis(): SessionAnalysisService.WithRawResponse

        fun whatsapp(): WhatsappService.WithRawResponse

        /** Manage Whatsapp message templates */
        fun whatsappMessageTemplates(): WhatsappMessageTemplateService.WithRawResponse

        fun x402(): X402Service.WithRawResponse

        /** Capture and manage voice identities as clones for use in text-to-speech synthesis. */
        fun voiceClones(): VoiceCloneService.WithRawResponse

        /** Create and manage AI-generated voice designs using natural language prompts. */
        fun voiceDesigns(): VoiceDesignService.WithRawResponse

        /** Traffic Policy Profiles operations */
        fun trafficPolicyProfiles(): TrafficPolicyProfileService.WithRawResponse

        /** Manage the legal-entity record that owns your DIRs and phone numbers. */
        fun enterprises(): EnterpriseService.WithRawResponse

        fun reputation(): ReputationService.WithRawResponse

        /** Accept and review the Branded Calling and Phone Number Reputation terms of service. */
        fun termsOfService(): TermsOfServiceService.WithRawResponse

        /**
         * Manage pronunciation dictionaries for text-to-speech synthesis. Dictionaries contain
         * alias items (text replacement) and phoneme items (IPA pronunciation notation) that
         * control how specific words are spoken.
         */
        fun pronunciationDicts(): PronunciationDictService.WithRawResponse

        /** UAC connection operations */
        fun uacConnections(): UacConnectionService.WithRawResponse

        /** Retrieve raw Voice SDK call report stats payloads for WebRTC call troubleshooting. */
        fun voiceSdkCallReports(): VoiceSdkCallReportService.WithRawResponse

        /**
         * Static reference values the API accepts: call reasons, document types, rejection types.
         */
        fun callReasons(): CallReasonService.WithRawResponse

        fun dir(): DirService.WithRawResponse

        /**
         * Trademark or impersonation claims filed against your DIR. Customers may contest a claim
         * with supporting evidence.
         */
        fun infringementClaims(): InfringementClaimService.WithRawResponse

        /** Recipient suppression records (`/v2/email_blocks`). */
        fun emailBlocks(): EmailBlockService.WithRawResponse

        fun emailDomains(): EmailDomainService.WithRawResponse

        /** Retrieve account-level email events and event statistics. */
        fun emailEvents(): EmailEventService.WithRawResponse

        /**
         * Create and manage agent inboxes, retrieve inbound messages and threads, and reply to or
         * forward messages.
         */
        fun emailInboxes(): EmailInboxService.WithRawResponse

        /**
         * Send and manage email messages. Legacy `/v2/emails` routes are aliases for these
         * endpoints.
         */
        fun emailMessages(): EmailMessageService.WithRawResponse

        /** Create, list, retrieve, update, delete, and render Liquid email templates. */
        fun emailTemplates(): EmailTemplateService.WithRawResponse

        /**
         * Account-wide conversation threads across every inbox, for agents operating many inboxes
         * at once.
         */
        fun emailThreads(): EmailThreadService.WithRawResponse

        /** Named groups and group-scoped suppressions. */
        fun emailUnsubscribeGroups(): EmailUnsubscribeGroupService.WithRawResponse

        /** Validate email addresses synchronously or in asynchronous batches. */
        fun emailValidations(): EmailValidationService.WithRawResponse

        fun pricing(): PricingService.WithRawResponse

        fun webSearch(): WebSearchService.WithRawResponse

        fun meetingSessions(): MeetingSessionService.WithRawResponse

        fun externalRequirements(): ExternalRequirementService.WithRawResponse

        /** Inspect Stateful Actor types */
        fun compute(): ComputeService.WithRawResponse

        /**
         * Noise suppression engines that can be selected when configuring noise suppression on
         * voice connections.
         */
        fun noiseSuppressionEngines(): NoiseSuppressionEngineService.WithRawResponse

        /**
         * Agentic (bot) signup for Telnyx accounts. An AI agent solves a reverse-CAPTCHA challenge
         * designed to be easy for LLMs and hard for humans, registers an account, and signs in by
         * consuming a magic link emailed to the account owner. All endpoints are public and
         * unauthenticated; signup endpoints are additionally gated by the freemium feature flags
         * and per-country availability.
         */
        fun botChallenge(): BotChallengeService.WithRawResponse

        /**
         * Agentic (bot) signup for Telnyx accounts. An AI agent solves a reverse-CAPTCHA challenge
         * designed to be easy for LLMs and hard for humans, registers an account, and signs in by
         * consuming a magic link emailed to the account owner. All endpoints are public and
         * unauthenticated; signup endpoints are additionally gated by the freemium feature flags
         * and per-country availability.
         */
        fun botSessions(): BotSessionService.WithRawResponse

        /**
         * Agentic (bot) signup for Telnyx accounts. An AI agent solves a reverse-CAPTCHA challenge
         * designed to be easy for LLMs and hard for humans, registers an account, and signs in by
         * consuming a magic link emailed to the account owner. All endpoints are public and
         * unauthenticated; signup endpoints are additionally gated by the freemium feature flags
         * and per-country availability.
         */
        fun botSignup(): BotSignupService.WithRawResponse

        /**
         * Machine payment (MPP) account-credit operations. Fund your Telnyx account
         * programmatically from a machine or agent using the Machine Payment Protocol, an HTTP-402
         * flow settled via Stripe or Tempo.
         */
        fun machinePayments(): MachinePaymentService.WithRawResponse

        /**
         * Daily and monthly spend limits per product. A limit applies to the organization of the
         * authenticated user, or to the user's own account when they belong to no organization;
         * every user of the organization sees and changes the same limits.
         * - **Periods.** `daily` covers the current UTC day and `monthly` the current UTC calendar
         *   month. The two limits are independent: you can set either, both or neither.
         * - **Blocking.** When spend in a period goes above the limit (strictly greater), the
         *   product is blocked until the period ends: 00:00 UTC the next day for `daily`, 00:00 UTC
         *   on the 1st of the next month for `monthly`. A block appears within about 2 minutes
         *   (daily) or 10 minutes (monthly) of the spend being recorded.
         * - **Changes apply immediately.** Creating, updating or deleting a limit checks the
         *   period's spend in the same request: raising the limit above the spend, or removing it,
         *   lifts that period's block, and lowering it below the spend blocks the product at once.
         *   The `evaluation` object in the response says what happened.
         * - **Supported products.** Today only `inference` supports spend limits. A blocked account
         *   gets HTTP 403 with the error title `Inference spend limit reached` (code `10039`) on
         *   new billable chat completions, Responses, Anthropic Messages and classification
         *   requests; requests already running finish normally. Take the list of products from the
         *   list operation.
         * - **API key limits.** For `inference`, a limit can also apply to one API key, named by
         *   `credential_id`: the key's identifier as recorded on usage, never its secret. When the
         *   key's spend goes above its own limit, only that key is blocked, with the error title
         *   `API key spend limit reached` (code `10039`); the account's other keys keep working.
         *   The API key limits of a period cannot add up to more than the total limit when the
         *   total has an amount. Only language-model requests authenticated with an API key count
         *   toward its limit.
         * - **Limits set by Telnyx.** Telnyx support can also set a limit on your account. It is
         *   listed with `origin: operator` and you can update or delete it like your own.
         */
        fun spendLimits(): SpendLimitService.WithRawResponse

        fun llmTokenGateway(): LlmTokenGatewayService.WithRawResponse

        /** UAC connection operations */
        fun sipRegistrationStatus(): SipRegistrationStatusService.WithRawResponse

        /** Call information */
        fun dialMetrics(): DialMetricService.WithRawResponse

        /** Tailscale Subnet Router operations */
        fun tailscaleSubnetRouters(): TailscaleSubnetRouterService.WithRawResponse

        /** Download screenshots and other artifacts. */
        fun artifactDownloads(): ArtifactDownloadService.WithRawResponse

        fun email(): EmailService.WithRawResponse

        /** Routes on a Network that send a CIDR to a next hop, such as a tunnel. */
        fun networkRoutes(): NetworkRouteService.WithRawResponse

        /** Generic payment connector configuration. */
        fun payConnectors(): PayConnectorService.WithRawResponse

        /** Tunnels connect a Network to hosts behind a tunnel process within the user's network. */
        fun tunnels(): TunnelService.WithRawResponse

        /** Read and update the authenticated user's profile and data locality. */
        fun userProfile(): UserProfileService.WithRawResponse

        fun agentGateways(): AgentGatewayService.WithRawResponse

        /** Connect calendars and manage automatic meeting joins. */
        fun calendarConnections(): CalendarConnectionService.WithRawResponse

        fun meetingBot(): MeetingBotService.WithRawResponse

        /** DNS servers resolve private names and forward queries through a Network. */
        fun dnsServers(): DnsServerService.WithRawResponse

        fun iam(): IamService.WithRawResponse

        /**
         * Register and manage speech-to-text (STT) engines you publish, and find the public engines
         * other organizations published, so an AI Assistant, TeXML, Call Control or a WebSocket
         * session can transcribe with one, using your own key for it, instead of a
         * Telnyx-integrated vendor.
         */
        fun sttIntegrations(): SttIntegrationService.WithRawResponse

        /** Detect the Telnyx text-to-speech watermark in audio. */
        fun audioWatermarkDetections(): AudioWatermarkDetectionService.WithRawResponse

        /** Push and import events, and their signed webhook delivery. */
        fun agentRepos(): AgentRepoService.WithRawResponse

        /** Manage the customer-owned Google Meet and Teams accounts that signed-in bots join as. */
        fun meetingBotLoginGroups(): MeetingBotLoginGroupService.WithRawResponse

        /**
         * Store reusable reference recordings and clone them with any voice clone provider and
         * model.
         */
        fun voiceSamples(): VoiceSampleService.WithRawResponse
    }
}
