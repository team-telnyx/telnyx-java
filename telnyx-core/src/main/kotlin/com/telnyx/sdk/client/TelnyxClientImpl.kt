// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.client

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.getPackageVersion
import com.telnyx.sdk.services.blocking.AccessIpAddressService
import com.telnyx.sdk.services.blocking.AccessIpAddressServiceImpl
import com.telnyx.sdk.services.blocking.AccessIpRangeService
import com.telnyx.sdk.services.blocking.AccessIpRangeServiceImpl
import com.telnyx.sdk.services.blocking.ActionService
import com.telnyx.sdk.services.blocking.ActionServiceImpl
import com.telnyx.sdk.services.blocking.AddressService
import com.telnyx.sdk.services.blocking.AddressServiceImpl
import com.telnyx.sdk.services.blocking.AdvancedOrderService
import com.telnyx.sdk.services.blocking.AdvancedOrderServiceImpl
import com.telnyx.sdk.services.blocking.AgentGatewayService
import com.telnyx.sdk.services.blocking.AgentGatewayServiceImpl
import com.telnyx.sdk.services.blocking.AgentRepoService
import com.telnyx.sdk.services.blocking.AgentRepoServiceImpl
import com.telnyx.sdk.services.blocking.AiService
import com.telnyx.sdk.services.blocking.AiServiceImpl
import com.telnyx.sdk.services.blocking.AlphanumericSenderIdService
import com.telnyx.sdk.services.blocking.AlphanumericSenderIdServiceImpl
import com.telnyx.sdk.services.blocking.ArtifactDownloadService
import com.telnyx.sdk.services.blocking.ArtifactDownloadServiceImpl
import com.telnyx.sdk.services.blocking.AudioWatermarkDetectionService
import com.telnyx.sdk.services.blocking.AudioWatermarkDetectionServiceImpl
import com.telnyx.sdk.services.blocking.AuditEventService
import com.telnyx.sdk.services.blocking.AuditEventServiceImpl
import com.telnyx.sdk.services.blocking.AuthenticationProviderService
import com.telnyx.sdk.services.blocking.AuthenticationProviderServiceImpl
import com.telnyx.sdk.services.blocking.AvailablePhoneNumberBlockService
import com.telnyx.sdk.services.blocking.AvailablePhoneNumberBlockServiceImpl
import com.telnyx.sdk.services.blocking.AvailablePhoneNumberService
import com.telnyx.sdk.services.blocking.AvailablePhoneNumberServiceImpl
import com.telnyx.sdk.services.blocking.BalanceService
import com.telnyx.sdk.services.blocking.BalanceServiceImpl
import com.telnyx.sdk.services.blocking.BillingGroupService
import com.telnyx.sdk.services.blocking.BillingGroupServiceImpl
import com.telnyx.sdk.services.blocking.BotChallengeService
import com.telnyx.sdk.services.blocking.BotChallengeServiceImpl
import com.telnyx.sdk.services.blocking.BotSessionService
import com.telnyx.sdk.services.blocking.BotSessionServiceImpl
import com.telnyx.sdk.services.blocking.BotSignupService
import com.telnyx.sdk.services.blocking.BotSignupServiceImpl
import com.telnyx.sdk.services.blocking.BrowserSessionService
import com.telnyx.sdk.services.blocking.BrowserSessionServiceImpl
import com.telnyx.sdk.services.blocking.BulkSimCardActionService
import com.telnyx.sdk.services.blocking.BulkSimCardActionServiceImpl
import com.telnyx.sdk.services.blocking.BundlePricingService
import com.telnyx.sdk.services.blocking.BundlePricingServiceImpl
import com.telnyx.sdk.services.blocking.CalendarConnectionService
import com.telnyx.sdk.services.blocking.CalendarConnectionServiceImpl
import com.telnyx.sdk.services.blocking.CallControlApplicationService
import com.telnyx.sdk.services.blocking.CallControlApplicationServiceImpl
import com.telnyx.sdk.services.blocking.CallEventService
import com.telnyx.sdk.services.blocking.CallEventServiceImpl
import com.telnyx.sdk.services.blocking.CallReasonService
import com.telnyx.sdk.services.blocking.CallReasonServiceImpl
import com.telnyx.sdk.services.blocking.CallService
import com.telnyx.sdk.services.blocking.CallServiceImpl
import com.telnyx.sdk.services.blocking.ChannelZoneService
import com.telnyx.sdk.services.blocking.ChannelZoneServiceImpl
import com.telnyx.sdk.services.blocking.ChargesBreakdownService
import com.telnyx.sdk.services.blocking.ChargesBreakdownServiceImpl
import com.telnyx.sdk.services.blocking.ChargesSummaryService
import com.telnyx.sdk.services.blocking.ChargesSummaryServiceImpl
import com.telnyx.sdk.services.blocking.CommentService
import com.telnyx.sdk.services.blocking.CommentServiceImpl
import com.telnyx.sdk.services.blocking.ComputeService
import com.telnyx.sdk.services.blocking.ComputeServiceImpl
import com.telnyx.sdk.services.blocking.ConferenceService
import com.telnyx.sdk.services.blocking.ConferenceServiceImpl
import com.telnyx.sdk.services.blocking.ConnectionService
import com.telnyx.sdk.services.blocking.ConnectionServiceImpl
import com.telnyx.sdk.services.blocking.CountryCoverageService
import com.telnyx.sdk.services.blocking.CountryCoverageServiceImpl
import com.telnyx.sdk.services.blocking.CredentialConnectionService
import com.telnyx.sdk.services.blocking.CredentialConnectionServiceImpl
import com.telnyx.sdk.services.blocking.CustomStorageCredentialService
import com.telnyx.sdk.services.blocking.CustomStorageCredentialServiceImpl
import com.telnyx.sdk.services.blocking.CustomerServiceRecordService
import com.telnyx.sdk.services.blocking.CustomerServiceRecordServiceImpl
import com.telnyx.sdk.services.blocking.DetailRecordService
import com.telnyx.sdk.services.blocking.DetailRecordServiceImpl
import com.telnyx.sdk.services.blocking.DialMetricService
import com.telnyx.sdk.services.blocking.DialMetricServiceImpl
import com.telnyx.sdk.services.blocking.DialogflowConnectionService
import com.telnyx.sdk.services.blocking.DialogflowConnectionServiceImpl
import com.telnyx.sdk.services.blocking.DirService
import com.telnyx.sdk.services.blocking.DirServiceImpl
import com.telnyx.sdk.services.blocking.DnsServerService
import com.telnyx.sdk.services.blocking.DnsServerServiceImpl
import com.telnyx.sdk.services.blocking.DocumentLinkService
import com.telnyx.sdk.services.blocking.DocumentLinkServiceImpl
import com.telnyx.sdk.services.blocking.DocumentService
import com.telnyx.sdk.services.blocking.DocumentServiceImpl
import com.telnyx.sdk.services.blocking.DynamicEmergencyAddressService
import com.telnyx.sdk.services.blocking.DynamicEmergencyAddressServiceImpl
import com.telnyx.sdk.services.blocking.DynamicEmergencyEndpointService
import com.telnyx.sdk.services.blocking.DynamicEmergencyEndpointServiceImpl
import com.telnyx.sdk.services.blocking.EmailBlockService
import com.telnyx.sdk.services.blocking.EmailBlockServiceImpl
import com.telnyx.sdk.services.blocking.EmailDomainService
import com.telnyx.sdk.services.blocking.EmailDomainServiceImpl
import com.telnyx.sdk.services.blocking.EmailEventService
import com.telnyx.sdk.services.blocking.EmailEventServiceImpl
import com.telnyx.sdk.services.blocking.EmailInboxService
import com.telnyx.sdk.services.blocking.EmailInboxServiceImpl
import com.telnyx.sdk.services.blocking.EmailMessageService
import com.telnyx.sdk.services.blocking.EmailMessageServiceImpl
import com.telnyx.sdk.services.blocking.EmailService
import com.telnyx.sdk.services.blocking.EmailServiceImpl
import com.telnyx.sdk.services.blocking.EmailTemplateService
import com.telnyx.sdk.services.blocking.EmailTemplateServiceImpl
import com.telnyx.sdk.services.blocking.EmailThreadService
import com.telnyx.sdk.services.blocking.EmailThreadServiceImpl
import com.telnyx.sdk.services.blocking.EmailUnsubscribeGroupService
import com.telnyx.sdk.services.blocking.EmailUnsubscribeGroupServiceImpl
import com.telnyx.sdk.services.blocking.EmailValidationService
import com.telnyx.sdk.services.blocking.EmailValidationServiceImpl
import com.telnyx.sdk.services.blocking.EnterpriseService
import com.telnyx.sdk.services.blocking.EnterpriseServiceImpl
import com.telnyx.sdk.services.blocking.ExternalConnectionService
import com.telnyx.sdk.services.blocking.ExternalConnectionServiceImpl
import com.telnyx.sdk.services.blocking.ExternalRequirementService
import com.telnyx.sdk.services.blocking.ExternalRequirementServiceImpl
import com.telnyx.sdk.services.blocking.FaxApplicationService
import com.telnyx.sdk.services.blocking.FaxApplicationServiceImpl
import com.telnyx.sdk.services.blocking.FaxService
import com.telnyx.sdk.services.blocking.FaxServiceImpl
import com.telnyx.sdk.services.blocking.FqdnConnectionService
import com.telnyx.sdk.services.blocking.FqdnConnectionServiceImpl
import com.telnyx.sdk.services.blocking.FqdnService
import com.telnyx.sdk.services.blocking.FqdnServiceImpl
import com.telnyx.sdk.services.blocking.GlobalIpAllowedPortService
import com.telnyx.sdk.services.blocking.GlobalIpAllowedPortServiceImpl
import com.telnyx.sdk.services.blocking.GlobalIpAssignmentService
import com.telnyx.sdk.services.blocking.GlobalIpAssignmentServiceImpl
import com.telnyx.sdk.services.blocking.GlobalIpAssignmentsUsageService
import com.telnyx.sdk.services.blocking.GlobalIpAssignmentsUsageServiceImpl
import com.telnyx.sdk.services.blocking.GlobalIpHealthCheckService
import com.telnyx.sdk.services.blocking.GlobalIpHealthCheckServiceImpl
import com.telnyx.sdk.services.blocking.GlobalIpHealthCheckTypeService
import com.telnyx.sdk.services.blocking.GlobalIpHealthCheckTypeServiceImpl
import com.telnyx.sdk.services.blocking.GlobalIpLatencyService
import com.telnyx.sdk.services.blocking.GlobalIpLatencyServiceImpl
import com.telnyx.sdk.services.blocking.GlobalIpProtocolService
import com.telnyx.sdk.services.blocking.GlobalIpProtocolServiceImpl
import com.telnyx.sdk.services.blocking.GlobalIpService
import com.telnyx.sdk.services.blocking.GlobalIpServiceImpl
import com.telnyx.sdk.services.blocking.IamService
import com.telnyx.sdk.services.blocking.IamServiceImpl
import com.telnyx.sdk.services.blocking.InboundChannelService
import com.telnyx.sdk.services.blocking.InboundChannelServiceImpl
import com.telnyx.sdk.services.blocking.InexplicitNumberOrderService
import com.telnyx.sdk.services.blocking.InexplicitNumberOrderServiceImpl
import com.telnyx.sdk.services.blocking.InfringementClaimService
import com.telnyx.sdk.services.blocking.InfringementClaimServiceImpl
import com.telnyx.sdk.services.blocking.IntegrationSecretService
import com.telnyx.sdk.services.blocking.IntegrationSecretServiceImpl
import com.telnyx.sdk.services.blocking.InventoryCoverageService
import com.telnyx.sdk.services.blocking.InventoryCoverageServiceImpl
import com.telnyx.sdk.services.blocking.InvoiceService
import com.telnyx.sdk.services.blocking.InvoiceServiceImpl
import com.telnyx.sdk.services.blocking.IpConnectionService
import com.telnyx.sdk.services.blocking.IpConnectionServiceImpl
import com.telnyx.sdk.services.blocking.IpService
import com.telnyx.sdk.services.blocking.IpServiceImpl
import com.telnyx.sdk.services.blocking.LedgerBillingGroupReportService
import com.telnyx.sdk.services.blocking.LedgerBillingGroupReportServiceImpl
import com.telnyx.sdk.services.blocking.LegacyService
import com.telnyx.sdk.services.blocking.LegacyServiceImpl
import com.telnyx.sdk.services.blocking.ListService
import com.telnyx.sdk.services.blocking.ListServiceImpl
import com.telnyx.sdk.services.blocking.LlmTokenGatewayService
import com.telnyx.sdk.services.blocking.LlmTokenGatewayServiceImpl
import com.telnyx.sdk.services.blocking.MachinePaymentService
import com.telnyx.sdk.services.blocking.MachinePaymentServiceImpl
import com.telnyx.sdk.services.blocking.ManagedAccountService
import com.telnyx.sdk.services.blocking.ManagedAccountServiceImpl
import com.telnyx.sdk.services.blocking.MediaService
import com.telnyx.sdk.services.blocking.MediaServiceImpl
import com.telnyx.sdk.services.blocking.MeetingBotLoginGroupService
import com.telnyx.sdk.services.blocking.MeetingBotLoginGroupServiceImpl
import com.telnyx.sdk.services.blocking.MeetingBotService
import com.telnyx.sdk.services.blocking.MeetingBotServiceImpl
import com.telnyx.sdk.services.blocking.MeetingSessionService
import com.telnyx.sdk.services.blocking.MeetingSessionServiceImpl
import com.telnyx.sdk.services.blocking.MessageService
import com.telnyx.sdk.services.blocking.MessageServiceImpl
import com.telnyx.sdk.services.blocking.Messaging10dlcService
import com.telnyx.sdk.services.blocking.Messaging10dlcServiceImpl
import com.telnyx.sdk.services.blocking.MessagingHostedNumberOrderService
import com.telnyx.sdk.services.blocking.MessagingHostedNumberOrderServiceImpl
import com.telnyx.sdk.services.blocking.MessagingHostedNumberService
import com.telnyx.sdk.services.blocking.MessagingHostedNumberServiceImpl
import com.telnyx.sdk.services.blocking.MessagingNumbersBulkUpdateService
import com.telnyx.sdk.services.blocking.MessagingNumbersBulkUpdateServiceImpl
import com.telnyx.sdk.services.blocking.MessagingOptoutService
import com.telnyx.sdk.services.blocking.MessagingOptoutServiceImpl
import com.telnyx.sdk.services.blocking.MessagingProfileMetricService
import com.telnyx.sdk.services.blocking.MessagingProfileMetricServiceImpl
import com.telnyx.sdk.services.blocking.MessagingProfileService
import com.telnyx.sdk.services.blocking.MessagingProfileServiceImpl
import com.telnyx.sdk.services.blocking.MessagingService
import com.telnyx.sdk.services.blocking.MessagingServiceImpl
import com.telnyx.sdk.services.blocking.MessagingTollfreeService
import com.telnyx.sdk.services.blocking.MessagingTollfreeServiceImpl
import com.telnyx.sdk.services.blocking.MessagingUrlDomainService
import com.telnyx.sdk.services.blocking.MessagingUrlDomainServiceImpl
import com.telnyx.sdk.services.blocking.MobileNetworkOperatorService
import com.telnyx.sdk.services.blocking.MobileNetworkOperatorServiceImpl
import com.telnyx.sdk.services.blocking.MobilePhoneNumberService
import com.telnyx.sdk.services.blocking.MobilePhoneNumberServiceImpl
import com.telnyx.sdk.services.blocking.MobilePushCredentialService
import com.telnyx.sdk.services.blocking.MobilePushCredentialServiceImpl
import com.telnyx.sdk.services.blocking.MobileVoiceConnectionService
import com.telnyx.sdk.services.blocking.MobileVoiceConnectionServiceImpl
import com.telnyx.sdk.services.blocking.NetworkCoverageService
import com.telnyx.sdk.services.blocking.NetworkCoverageServiceImpl
import com.telnyx.sdk.services.blocking.NetworkRouteService
import com.telnyx.sdk.services.blocking.NetworkRouteServiceImpl
import com.telnyx.sdk.services.blocking.NetworkService
import com.telnyx.sdk.services.blocking.NetworkServiceImpl
import com.telnyx.sdk.services.blocking.NoiseSuppressionEngineService
import com.telnyx.sdk.services.blocking.NoiseSuppressionEngineServiceImpl
import com.telnyx.sdk.services.blocking.NotificationChannelService
import com.telnyx.sdk.services.blocking.NotificationChannelServiceImpl
import com.telnyx.sdk.services.blocking.NotificationEventConditionService
import com.telnyx.sdk.services.blocking.NotificationEventConditionServiceImpl
import com.telnyx.sdk.services.blocking.NotificationEventService
import com.telnyx.sdk.services.blocking.NotificationEventServiceImpl
import com.telnyx.sdk.services.blocking.NotificationProfileService
import com.telnyx.sdk.services.blocking.NotificationProfileServiceImpl
import com.telnyx.sdk.services.blocking.NotificationSettingService
import com.telnyx.sdk.services.blocking.NotificationSettingServiceImpl
import com.telnyx.sdk.services.blocking.NumberBlockOrderService
import com.telnyx.sdk.services.blocking.NumberBlockOrderServiceImpl
import com.telnyx.sdk.services.blocking.NumberLookupService
import com.telnyx.sdk.services.blocking.NumberLookupServiceImpl
import com.telnyx.sdk.services.blocking.NumberOrderPhoneNumberService
import com.telnyx.sdk.services.blocking.NumberOrderPhoneNumberServiceImpl
import com.telnyx.sdk.services.blocking.NumberOrderService
import com.telnyx.sdk.services.blocking.NumberOrderServiceImpl
import com.telnyx.sdk.services.blocking.NumberReservationService
import com.telnyx.sdk.services.blocking.NumberReservationServiceImpl
import com.telnyx.sdk.services.blocking.NumbersFeatureService
import com.telnyx.sdk.services.blocking.NumbersFeatureServiceImpl
import com.telnyx.sdk.services.blocking.OAuthClientService
import com.telnyx.sdk.services.blocking.OAuthClientServiceImpl
import com.telnyx.sdk.services.blocking.OAuthGrantService
import com.telnyx.sdk.services.blocking.OAuthGrantServiceImpl
import com.telnyx.sdk.services.blocking.OAuthService
import com.telnyx.sdk.services.blocking.OAuthServiceImpl
import com.telnyx.sdk.services.blocking.OperatorConnectService
import com.telnyx.sdk.services.blocking.OperatorConnectServiceImpl
import com.telnyx.sdk.services.blocking.OrganizationService
import com.telnyx.sdk.services.blocking.OrganizationServiceImpl
import com.telnyx.sdk.services.blocking.OtaUpdateService
import com.telnyx.sdk.services.blocking.OtaUpdateServiceImpl
import com.telnyx.sdk.services.blocking.OutboundVoiceProfileService
import com.telnyx.sdk.services.blocking.OutboundVoiceProfileServiceImpl
import com.telnyx.sdk.services.blocking.PayConnectorService
import com.telnyx.sdk.services.blocking.PayConnectorServiceImpl
import com.telnyx.sdk.services.blocking.PaymentService
import com.telnyx.sdk.services.blocking.PaymentServiceImpl
import com.telnyx.sdk.services.blocking.PhoneNumberBlockService
import com.telnyx.sdk.services.blocking.PhoneNumberBlockServiceImpl
import com.telnyx.sdk.services.blocking.PhoneNumberService
import com.telnyx.sdk.services.blocking.PhoneNumberServiceImpl
import com.telnyx.sdk.services.blocking.PhoneNumbersRegulatoryRequirementService
import com.telnyx.sdk.services.blocking.PhoneNumbersRegulatoryRequirementServiceImpl
import com.telnyx.sdk.services.blocking.PortabilityCheckService
import com.telnyx.sdk.services.blocking.PortabilityCheckServiceImpl
import com.telnyx.sdk.services.blocking.PortingOrderService
import com.telnyx.sdk.services.blocking.PortingOrderServiceImpl
import com.telnyx.sdk.services.blocking.PortingPhoneNumberService
import com.telnyx.sdk.services.blocking.PortingPhoneNumberServiceImpl
import com.telnyx.sdk.services.blocking.PortingService
import com.telnyx.sdk.services.blocking.PortingServiceImpl
import com.telnyx.sdk.services.blocking.PortoutService
import com.telnyx.sdk.services.blocking.PortoutServiceImpl
import com.telnyx.sdk.services.blocking.PricingService
import com.telnyx.sdk.services.blocking.PricingServiceImpl
import com.telnyx.sdk.services.blocking.PrivateWirelessGatewayService
import com.telnyx.sdk.services.blocking.PrivateWirelessGatewayServiceImpl
import com.telnyx.sdk.services.blocking.PronunciationDictService
import com.telnyx.sdk.services.blocking.PronunciationDictServiceImpl
import com.telnyx.sdk.services.blocking.PublicInternetGatewayService
import com.telnyx.sdk.services.blocking.PublicInternetGatewayServiceImpl
import com.telnyx.sdk.services.blocking.QueueService
import com.telnyx.sdk.services.blocking.QueueServiceImpl
import com.telnyx.sdk.services.blocking.RcService
import com.telnyx.sdk.services.blocking.RcServiceImpl
import com.telnyx.sdk.services.blocking.RecordingService
import com.telnyx.sdk.services.blocking.RecordingServiceImpl
import com.telnyx.sdk.services.blocking.RecordingTranscriptionService
import com.telnyx.sdk.services.blocking.RecordingTranscriptionServiceImpl
import com.telnyx.sdk.services.blocking.RegionService
import com.telnyx.sdk.services.blocking.RegionServiceImpl
import com.telnyx.sdk.services.blocking.RegulatoryRequirementService
import com.telnyx.sdk.services.blocking.RegulatoryRequirementServiceImpl
import com.telnyx.sdk.services.blocking.ReportService
import com.telnyx.sdk.services.blocking.ReportServiceImpl
import com.telnyx.sdk.services.blocking.ReputationService
import com.telnyx.sdk.services.blocking.ReputationServiceImpl
import com.telnyx.sdk.services.blocking.RequirementGroupService
import com.telnyx.sdk.services.blocking.RequirementGroupServiceImpl
import com.telnyx.sdk.services.blocking.RequirementService
import com.telnyx.sdk.services.blocking.RequirementServiceImpl
import com.telnyx.sdk.services.blocking.RequirementTypeService
import com.telnyx.sdk.services.blocking.RequirementTypeServiceImpl
import com.telnyx.sdk.services.blocking.RoomCompositionService
import com.telnyx.sdk.services.blocking.RoomCompositionServiceImpl
import com.telnyx.sdk.services.blocking.RoomParticipantService
import com.telnyx.sdk.services.blocking.RoomParticipantServiceImpl
import com.telnyx.sdk.services.blocking.RoomRecordingService
import com.telnyx.sdk.services.blocking.RoomRecordingServiceImpl
import com.telnyx.sdk.services.blocking.RoomService
import com.telnyx.sdk.services.blocking.RoomServiceImpl
import com.telnyx.sdk.services.blocking.SessionAnalysisService
import com.telnyx.sdk.services.blocking.SessionAnalysisServiceImpl
import com.telnyx.sdk.services.blocking.SetiService
import com.telnyx.sdk.services.blocking.SetiServiceImpl
import com.telnyx.sdk.services.blocking.ShortCodeService
import com.telnyx.sdk.services.blocking.ShortCodeServiceImpl
import com.telnyx.sdk.services.blocking.SimCardDataUsageNotificationService
import com.telnyx.sdk.services.blocking.SimCardDataUsageNotificationServiceImpl
import com.telnyx.sdk.services.blocking.SimCardGroupService
import com.telnyx.sdk.services.blocking.SimCardGroupServiceImpl
import com.telnyx.sdk.services.blocking.SimCardOrderPreviewService
import com.telnyx.sdk.services.blocking.SimCardOrderPreviewServiceImpl
import com.telnyx.sdk.services.blocking.SimCardOrderService
import com.telnyx.sdk.services.blocking.SimCardOrderServiceImpl
import com.telnyx.sdk.services.blocking.SimCardService
import com.telnyx.sdk.services.blocking.SimCardServiceImpl
import com.telnyx.sdk.services.blocking.SipRegistrationStatusService
import com.telnyx.sdk.services.blocking.SipRegistrationStatusServiceImpl
import com.telnyx.sdk.services.blocking.SiprecConnectorService
import com.telnyx.sdk.services.blocking.SiprecConnectorServiceImpl
import com.telnyx.sdk.services.blocking.SpeechToTextService
import com.telnyx.sdk.services.blocking.SpeechToTextServiceImpl
import com.telnyx.sdk.services.blocking.SpendLimitService
import com.telnyx.sdk.services.blocking.SpendLimitServiceImpl
import com.telnyx.sdk.services.blocking.StorageService
import com.telnyx.sdk.services.blocking.StorageServiceImpl
import com.telnyx.sdk.services.blocking.SttIntegrationService
import com.telnyx.sdk.services.blocking.SttIntegrationServiceImpl
import com.telnyx.sdk.services.blocking.SubNumberOrderService
import com.telnyx.sdk.services.blocking.SubNumberOrderServiceImpl
import com.telnyx.sdk.services.blocking.SubNumberOrdersReportService
import com.telnyx.sdk.services.blocking.SubNumberOrdersReportServiceImpl
import com.telnyx.sdk.services.blocking.TailscaleSubnetRouterService
import com.telnyx.sdk.services.blocking.TailscaleSubnetRouterServiceImpl
import com.telnyx.sdk.services.blocking.TelephonyCredentialService
import com.telnyx.sdk.services.blocking.TelephonyCredentialServiceImpl
import com.telnyx.sdk.services.blocking.TermsOfServiceService
import com.telnyx.sdk.services.blocking.TermsOfServiceServiceImpl
import com.telnyx.sdk.services.blocking.TexmlApplicationService
import com.telnyx.sdk.services.blocking.TexmlApplicationServiceImpl
import com.telnyx.sdk.services.blocking.TexmlService
import com.telnyx.sdk.services.blocking.TexmlServiceImpl
import com.telnyx.sdk.services.blocking.TextToSpeechService
import com.telnyx.sdk.services.blocking.TextToSpeechServiceImpl
import com.telnyx.sdk.services.blocking.TrafficPolicyProfileService
import com.telnyx.sdk.services.blocking.TrafficPolicyProfileServiceImpl
import com.telnyx.sdk.services.blocking.TunnelService
import com.telnyx.sdk.services.blocking.TunnelServiceImpl
import com.telnyx.sdk.services.blocking.UacConnectionService
import com.telnyx.sdk.services.blocking.UacConnectionServiceImpl
import com.telnyx.sdk.services.blocking.UsageReportService
import com.telnyx.sdk.services.blocking.UsageReportServiceImpl
import com.telnyx.sdk.services.blocking.UserAddressService
import com.telnyx.sdk.services.blocking.UserAddressServiceImpl
import com.telnyx.sdk.services.blocking.UserProfileService
import com.telnyx.sdk.services.blocking.UserProfileServiceImpl
import com.telnyx.sdk.services.blocking.UserTagService
import com.telnyx.sdk.services.blocking.UserTagServiceImpl
import com.telnyx.sdk.services.blocking.VerificationService
import com.telnyx.sdk.services.blocking.VerificationServiceImpl
import com.telnyx.sdk.services.blocking.VerifiedNumberService
import com.telnyx.sdk.services.blocking.VerifiedNumberServiceImpl
import com.telnyx.sdk.services.blocking.VerifyProfileService
import com.telnyx.sdk.services.blocking.VerifyProfileServiceImpl
import com.telnyx.sdk.services.blocking.VirtualCrossConnectService
import com.telnyx.sdk.services.blocking.VirtualCrossConnectServiceImpl
import com.telnyx.sdk.services.blocking.VirtualCrossConnectsCoverageService
import com.telnyx.sdk.services.blocking.VirtualCrossConnectsCoverageServiceImpl
import com.telnyx.sdk.services.blocking.VoiceCloneService
import com.telnyx.sdk.services.blocking.VoiceCloneServiceImpl
import com.telnyx.sdk.services.blocking.VoiceDesignService
import com.telnyx.sdk.services.blocking.VoiceDesignServiceImpl
import com.telnyx.sdk.services.blocking.VoiceSampleService
import com.telnyx.sdk.services.blocking.VoiceSampleServiceImpl
import com.telnyx.sdk.services.blocking.VoiceSdkCallReportService
import com.telnyx.sdk.services.blocking.VoiceSdkCallReportServiceImpl
import com.telnyx.sdk.services.blocking.WebSearchService
import com.telnyx.sdk.services.blocking.WebSearchServiceImpl
import com.telnyx.sdk.services.blocking.WebhookDeliveryService
import com.telnyx.sdk.services.blocking.WebhookDeliveryServiceImpl
import com.telnyx.sdk.services.blocking.WebhookService
import com.telnyx.sdk.services.blocking.WebhookServiceImpl
import com.telnyx.sdk.services.blocking.WellKnownService
import com.telnyx.sdk.services.blocking.WellKnownServiceImpl
import com.telnyx.sdk.services.blocking.WhatsappMessageTemplateService
import com.telnyx.sdk.services.blocking.WhatsappMessageTemplateServiceImpl
import com.telnyx.sdk.services.blocking.WhatsappService
import com.telnyx.sdk.services.blocking.WhatsappServiceImpl
import com.telnyx.sdk.services.blocking.WireguardInterfaceService
import com.telnyx.sdk.services.blocking.WireguardInterfaceServiceImpl
import com.telnyx.sdk.services.blocking.WireguardPeerService
import com.telnyx.sdk.services.blocking.WireguardPeerServiceImpl
import com.telnyx.sdk.services.blocking.WirelessBlocklistService
import com.telnyx.sdk.services.blocking.WirelessBlocklistServiceImpl
import com.telnyx.sdk.services.blocking.WirelessBlocklistValueService
import com.telnyx.sdk.services.blocking.WirelessBlocklistValueServiceImpl
import com.telnyx.sdk.services.blocking.WirelessService
import com.telnyx.sdk.services.blocking.WirelessServiceImpl
import com.telnyx.sdk.services.blocking.X402Service
import com.telnyx.sdk.services.blocking.X402ServiceImpl
import java.util.function.Consumer

class TelnyxClientImpl(private val clientOptions: ClientOptions) : TelnyxClient {

    private val clientOptionsWithUserAgent =
        if (clientOptions.headers.names().contains("User-Agent")) clientOptions
        else
            clientOptions
                .toBuilder()
                .putHeader("User-Agent", "${javaClass.simpleName}/Java ${getPackageVersion()}")
                .build()

    // Pass the original clientOptions so that this client sets its own User-Agent.
    private val async: TelnyxClientAsync by lazy { TelnyxClientAsyncImpl(clientOptions) }

    private val withRawResponse: TelnyxClient.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val browserSessions: BrowserSessionService by lazy {
        BrowserSessionServiceImpl(clientOptionsWithUserAgent)
    }

    private val legacy: LegacyService by lazy { LegacyServiceImpl(clientOptionsWithUserAgent) }

    private val oauth: OAuthService by lazy { OAuthServiceImpl(clientOptionsWithUserAgent) }

    private val oauthClients: OAuthClientService by lazy {
        OAuthClientServiceImpl(clientOptionsWithUserAgent)
    }

    private val oauthGrants: OAuthGrantService by lazy {
        OAuthGrantServiceImpl(clientOptionsWithUserAgent)
    }

    private val webhooks: WebhookService by lazy { WebhookServiceImpl(clientOptionsWithUserAgent) }

    private val accessIpAddress: AccessIpAddressService by lazy {
        AccessIpAddressServiceImpl(clientOptionsWithUserAgent)
    }

    private val accessIpRanges: AccessIpRangeService by lazy {
        AccessIpRangeServiceImpl(clientOptionsWithUserAgent)
    }

    private val actions: ActionService by lazy { ActionServiceImpl(clientOptionsWithUserAgent) }

    private val addresses: AddressService by lazy { AddressServiceImpl(clientOptionsWithUserAgent) }

    private val advancedOrders: AdvancedOrderService by lazy {
        AdvancedOrderServiceImpl(clientOptionsWithUserAgent)
    }

    private val ai: AiService by lazy { AiServiceImpl(clientOptionsWithUserAgent) }

    private val auditEvents: AuditEventService by lazy {
        AuditEventServiceImpl(clientOptionsWithUserAgent)
    }

    private val authenticationProviders: AuthenticationProviderService by lazy {
        AuthenticationProviderServiceImpl(clientOptionsWithUserAgent)
    }

    private val availablePhoneNumberBlocks: AvailablePhoneNumberBlockService by lazy {
        AvailablePhoneNumberBlockServiceImpl(clientOptionsWithUserAgent)
    }

    private val availablePhoneNumbers: AvailablePhoneNumberService by lazy {
        AvailablePhoneNumberServiceImpl(clientOptionsWithUserAgent)
    }

    private val balance: BalanceService by lazy { BalanceServiceImpl(clientOptionsWithUserAgent) }

    private val billingGroups: BillingGroupService by lazy {
        BillingGroupServiceImpl(clientOptionsWithUserAgent)
    }

    private val bulkSimCardActions: BulkSimCardActionService by lazy {
        BulkSimCardActionServiceImpl(clientOptionsWithUserAgent)
    }

    private val bundlePricing: BundlePricingService by lazy {
        BundlePricingServiceImpl(clientOptionsWithUserAgent)
    }

    private val callControlApplications: CallControlApplicationService by lazy {
        CallControlApplicationServiceImpl(clientOptionsWithUserAgent)
    }

    private val callEvents: CallEventService by lazy {
        CallEventServiceImpl(clientOptionsWithUserAgent)
    }

    private val calls: CallService by lazy { CallServiceImpl(clientOptionsWithUserAgent) }

    private val channelZones: ChannelZoneService by lazy {
        ChannelZoneServiceImpl(clientOptionsWithUserAgent)
    }

    private val chargesBreakdown: ChargesBreakdownService by lazy {
        ChargesBreakdownServiceImpl(clientOptionsWithUserAgent)
    }

    private val chargesSummary: ChargesSummaryService by lazy {
        ChargesSummaryServiceImpl(clientOptionsWithUserAgent)
    }

    private val comments: CommentService by lazy { CommentServiceImpl(clientOptionsWithUserAgent) }

    private val conferences: ConferenceService by lazy {
        ConferenceServiceImpl(clientOptionsWithUserAgent)
    }

    private val connections: ConnectionService by lazy {
        ConnectionServiceImpl(clientOptionsWithUserAgent)
    }

    private val countryCoverage: CountryCoverageService by lazy {
        CountryCoverageServiceImpl(clientOptionsWithUserAgent)
    }

    private val credentialConnections: CredentialConnectionService by lazy {
        CredentialConnectionServiceImpl(clientOptionsWithUserAgent)
    }

    private val customStorageCredentials: CustomStorageCredentialService by lazy {
        CustomStorageCredentialServiceImpl(clientOptionsWithUserAgent)
    }

    private val customerServiceRecords: CustomerServiceRecordService by lazy {
        CustomerServiceRecordServiceImpl(clientOptionsWithUserAgent)
    }

    private val detailRecords: DetailRecordService by lazy {
        DetailRecordServiceImpl(clientOptionsWithUserAgent)
    }

    private val dialogflowConnections: DialogflowConnectionService by lazy {
        DialogflowConnectionServiceImpl(clientOptionsWithUserAgent)
    }

    private val documentLinks: DocumentLinkService by lazy {
        DocumentLinkServiceImpl(clientOptionsWithUserAgent)
    }

    private val documents: DocumentService by lazy {
        DocumentServiceImpl(clientOptionsWithUserAgent)
    }

    private val dynamicEmergencyAddresses: DynamicEmergencyAddressService by lazy {
        DynamicEmergencyAddressServiceImpl(clientOptionsWithUserAgent)
    }

    private val dynamicEmergencyEndpoints: DynamicEmergencyEndpointService by lazy {
        DynamicEmergencyEndpointServiceImpl(clientOptionsWithUserAgent)
    }

    private val externalConnections: ExternalConnectionService by lazy {
        ExternalConnectionServiceImpl(clientOptionsWithUserAgent)
    }

    private val faxApplications: FaxApplicationService by lazy {
        FaxApplicationServiceImpl(clientOptionsWithUserAgent)
    }

    private val faxes: FaxService by lazy { FaxServiceImpl(clientOptionsWithUserAgent) }

    private val fqdnConnections: FqdnConnectionService by lazy {
        FqdnConnectionServiceImpl(clientOptionsWithUserAgent)
    }

    private val fqdns: FqdnService by lazy { FqdnServiceImpl(clientOptionsWithUserAgent) }

    private val globalIpAllowedPorts: GlobalIpAllowedPortService by lazy {
        GlobalIpAllowedPortServiceImpl(clientOptionsWithUserAgent)
    }

    private val globalIpAssignments: GlobalIpAssignmentService by lazy {
        GlobalIpAssignmentServiceImpl(clientOptionsWithUserAgent)
    }

    private val globalIpAssignmentsUsage: GlobalIpAssignmentsUsageService by lazy {
        GlobalIpAssignmentsUsageServiceImpl(clientOptionsWithUserAgent)
    }

    private val globalIpHealthCheckTypes: GlobalIpHealthCheckTypeService by lazy {
        GlobalIpHealthCheckTypeServiceImpl(clientOptionsWithUserAgent)
    }

    private val globalIpHealthChecks: GlobalIpHealthCheckService by lazy {
        GlobalIpHealthCheckServiceImpl(clientOptionsWithUserAgent)
    }

    private val globalIpLatency: GlobalIpLatencyService by lazy {
        GlobalIpLatencyServiceImpl(clientOptionsWithUserAgent)
    }

    private val globalIpProtocols: GlobalIpProtocolService by lazy {
        GlobalIpProtocolServiceImpl(clientOptionsWithUserAgent)
    }

    private val globalIps: GlobalIpService by lazy {
        GlobalIpServiceImpl(clientOptionsWithUserAgent)
    }

    private val inboundChannels: InboundChannelService by lazy {
        InboundChannelServiceImpl(clientOptionsWithUserAgent)
    }

    private val integrationSecrets: IntegrationSecretService by lazy {
        IntegrationSecretServiceImpl(clientOptionsWithUserAgent)
    }

    private val inventoryCoverage: InventoryCoverageService by lazy {
        InventoryCoverageServiceImpl(clientOptionsWithUserAgent)
    }

    private val invoices: InvoiceService by lazy { InvoiceServiceImpl(clientOptionsWithUserAgent) }

    private val ipConnections: IpConnectionService by lazy {
        IpConnectionServiceImpl(clientOptionsWithUserAgent)
    }

    private val ips: IpService by lazy { IpServiceImpl(clientOptionsWithUserAgent) }

    private val ledgerBillingGroupReports: LedgerBillingGroupReportService by lazy {
        LedgerBillingGroupReportServiceImpl(clientOptionsWithUserAgent)
    }

    private val list: ListService by lazy { ListServiceImpl(clientOptionsWithUserAgent) }

    private val managedAccounts: ManagedAccountService by lazy {
        ManagedAccountServiceImpl(clientOptionsWithUserAgent)
    }

    private val media: MediaService by lazy { MediaServiceImpl(clientOptionsWithUserAgent) }

    private val messages: MessageService by lazy { MessageServiceImpl(clientOptionsWithUserAgent) }

    private val messaging: MessagingService by lazy {
        MessagingServiceImpl(clientOptionsWithUserAgent)
    }

    private val messagingHostedNumberOrders: MessagingHostedNumberOrderService by lazy {
        MessagingHostedNumberOrderServiceImpl(clientOptionsWithUserAgent)
    }

    private val messagingHostedNumbers: MessagingHostedNumberService by lazy {
        MessagingHostedNumberServiceImpl(clientOptionsWithUserAgent)
    }

    private val messagingNumbersBulkUpdates: MessagingNumbersBulkUpdateService by lazy {
        MessagingNumbersBulkUpdateServiceImpl(clientOptionsWithUserAgent)
    }

    private val messagingOptouts: MessagingOptoutService by lazy {
        MessagingOptoutServiceImpl(clientOptionsWithUserAgent)
    }

    private val messagingProfiles: MessagingProfileService by lazy {
        MessagingProfileServiceImpl(clientOptionsWithUserAgent)
    }

    private val messagingTollfree: MessagingTollfreeService by lazy {
        MessagingTollfreeServiceImpl(clientOptionsWithUserAgent)
    }

    private val messagingUrlDomains: MessagingUrlDomainService by lazy {
        MessagingUrlDomainServiceImpl(clientOptionsWithUserAgent)
    }

    private val mobileNetworkOperators: MobileNetworkOperatorService by lazy {
        MobileNetworkOperatorServiceImpl(clientOptionsWithUserAgent)
    }

    private val mobilePushCredentials: MobilePushCredentialService by lazy {
        MobilePushCredentialServiceImpl(clientOptionsWithUserAgent)
    }

    private val networkCoverage: NetworkCoverageService by lazy {
        NetworkCoverageServiceImpl(clientOptionsWithUserAgent)
    }

    private val networks: NetworkService by lazy { NetworkServiceImpl(clientOptionsWithUserAgent) }

    private val notificationChannels: NotificationChannelService by lazy {
        NotificationChannelServiceImpl(clientOptionsWithUserAgent)
    }

    private val notificationEventConditions: NotificationEventConditionService by lazy {
        NotificationEventConditionServiceImpl(clientOptionsWithUserAgent)
    }

    private val notificationEvents: NotificationEventService by lazy {
        NotificationEventServiceImpl(clientOptionsWithUserAgent)
    }

    private val notificationProfiles: NotificationProfileService by lazy {
        NotificationProfileServiceImpl(clientOptionsWithUserAgent)
    }

    private val notificationSettings: NotificationSettingService by lazy {
        NotificationSettingServiceImpl(clientOptionsWithUserAgent)
    }

    private val numberBlockOrders: NumberBlockOrderService by lazy {
        NumberBlockOrderServiceImpl(clientOptionsWithUserAgent)
    }

    private val numberLookup: NumberLookupService by lazy {
        NumberLookupServiceImpl(clientOptionsWithUserAgent)
    }

    private val numberOrderPhoneNumbers: NumberOrderPhoneNumberService by lazy {
        NumberOrderPhoneNumberServiceImpl(clientOptionsWithUserAgent)
    }

    private val numberOrders: NumberOrderService by lazy {
        NumberOrderServiceImpl(clientOptionsWithUserAgent)
    }

    private val numberReservations: NumberReservationService by lazy {
        NumberReservationServiceImpl(clientOptionsWithUserAgent)
    }

    private val numbersFeatures: NumbersFeatureService by lazy {
        NumbersFeatureServiceImpl(clientOptionsWithUserAgent)
    }

    private val operatorConnect: OperatorConnectService by lazy {
        OperatorConnectServiceImpl(clientOptionsWithUserAgent)
    }

    private val otaUpdates: OtaUpdateService by lazy {
        OtaUpdateServiceImpl(clientOptionsWithUserAgent)
    }

    private val outboundVoiceProfiles: OutboundVoiceProfileService by lazy {
        OutboundVoiceProfileServiceImpl(clientOptionsWithUserAgent)
    }

    private val payment: PaymentService by lazy { PaymentServiceImpl(clientOptionsWithUserAgent) }

    private val phoneNumberBlocks: PhoneNumberBlockService by lazy {
        PhoneNumberBlockServiceImpl(clientOptionsWithUserAgent)
    }

    private val phoneNumbers: PhoneNumberService by lazy {
        PhoneNumberServiceImpl(clientOptionsWithUserAgent)
    }

    private val phoneNumbersRegulatoryRequirements:
        PhoneNumbersRegulatoryRequirementService by lazy {
        PhoneNumbersRegulatoryRequirementServiceImpl(clientOptionsWithUserAgent)
    }

    private val portabilityChecks: PortabilityCheckService by lazy {
        PortabilityCheckServiceImpl(clientOptionsWithUserAgent)
    }

    private val porting: PortingService by lazy { PortingServiceImpl(clientOptionsWithUserAgent) }

    private val portingOrders: PortingOrderService by lazy {
        PortingOrderServiceImpl(clientOptionsWithUserAgent)
    }

    private val portingPhoneNumbers: PortingPhoneNumberService by lazy {
        PortingPhoneNumberServiceImpl(clientOptionsWithUserAgent)
    }

    private val portouts: PortoutService by lazy { PortoutServiceImpl(clientOptionsWithUserAgent) }

    private val privateWirelessGateways: PrivateWirelessGatewayService by lazy {
        PrivateWirelessGatewayServiceImpl(clientOptionsWithUserAgent)
    }

    private val publicInternetGateways: PublicInternetGatewayService by lazy {
        PublicInternetGatewayServiceImpl(clientOptionsWithUserAgent)
    }

    private val queues: QueueService by lazy { QueueServiceImpl(clientOptionsWithUserAgent) }

    private val rcs: RcService by lazy { RcServiceImpl(clientOptionsWithUserAgent) }

    private val recordingTranscriptions: RecordingTranscriptionService by lazy {
        RecordingTranscriptionServiceImpl(clientOptionsWithUserAgent)
    }

    private val recordings: RecordingService by lazy {
        RecordingServiceImpl(clientOptionsWithUserAgent)
    }

    private val regions: RegionService by lazy { RegionServiceImpl(clientOptionsWithUserAgent) }

    private val regulatoryRequirements: RegulatoryRequirementService by lazy {
        RegulatoryRequirementServiceImpl(clientOptionsWithUserAgent)
    }

    private val reports: ReportService by lazy { ReportServiceImpl(clientOptionsWithUserAgent) }

    private val speechToText: SpeechToTextService by lazy {
        SpeechToTextServiceImpl(clientOptionsWithUserAgent)
    }

    private val requirementGroups: RequirementGroupService by lazy {
        RequirementGroupServiceImpl(clientOptionsWithUserAgent)
    }

    private val requirementTypes: RequirementTypeService by lazy {
        RequirementTypeServiceImpl(clientOptionsWithUserAgent)
    }

    private val requirements: RequirementService by lazy {
        RequirementServiceImpl(clientOptionsWithUserAgent)
    }

    private val roomCompositions: RoomCompositionService by lazy {
        RoomCompositionServiceImpl(clientOptionsWithUserAgent)
    }

    private val roomParticipants: RoomParticipantService by lazy {
        RoomParticipantServiceImpl(clientOptionsWithUserAgent)
    }

    private val roomRecordings: RoomRecordingService by lazy {
        RoomRecordingServiceImpl(clientOptionsWithUserAgent)
    }

    private val rooms: RoomService by lazy { RoomServiceImpl(clientOptionsWithUserAgent) }

    private val seti: SetiService by lazy { SetiServiceImpl(clientOptionsWithUserAgent) }

    private val shortCodes: ShortCodeService by lazy {
        ShortCodeServiceImpl(clientOptionsWithUserAgent)
    }

    private val simCardDataUsageNotifications: SimCardDataUsageNotificationService by lazy {
        SimCardDataUsageNotificationServiceImpl(clientOptionsWithUserAgent)
    }

    private val simCardGroups: SimCardGroupService by lazy {
        SimCardGroupServiceImpl(clientOptionsWithUserAgent)
    }

    private val simCardOrderPreview: SimCardOrderPreviewService by lazy {
        SimCardOrderPreviewServiceImpl(clientOptionsWithUserAgent)
    }

    private val simCardOrders: SimCardOrderService by lazy {
        SimCardOrderServiceImpl(clientOptionsWithUserAgent)
    }

    private val simCards: SimCardService by lazy { SimCardServiceImpl(clientOptionsWithUserAgent) }

    private val siprecConnectors: SiprecConnectorService by lazy {
        SiprecConnectorServiceImpl(clientOptionsWithUserAgent)
    }

    private val storage: StorageService by lazy { StorageServiceImpl(clientOptionsWithUserAgent) }

    private val subNumberOrders: SubNumberOrderService by lazy {
        SubNumberOrderServiceImpl(clientOptionsWithUserAgent)
    }

    private val subNumberOrdersReport: SubNumberOrdersReportService by lazy {
        SubNumberOrdersReportServiceImpl(clientOptionsWithUserAgent)
    }

    private val telephonyCredentials: TelephonyCredentialService by lazy {
        TelephonyCredentialServiceImpl(clientOptionsWithUserAgent)
    }

    private val texml: TexmlService by lazy { TexmlServiceImpl(clientOptionsWithUserAgent) }

    private val texmlApplications: TexmlApplicationService by lazy {
        TexmlApplicationServiceImpl(clientOptionsWithUserAgent)
    }

    private val textToSpeech: TextToSpeechService by lazy {
        TextToSpeechServiceImpl(clientOptionsWithUserAgent)
    }

    private val usageReports: UsageReportService by lazy {
        UsageReportServiceImpl(clientOptionsWithUserAgent)
    }

    private val userAddresses: UserAddressService by lazy {
        UserAddressServiceImpl(clientOptionsWithUserAgent)
    }

    private val userTags: UserTagService by lazy { UserTagServiceImpl(clientOptionsWithUserAgent) }

    private val verifications: VerificationService by lazy {
        VerificationServiceImpl(clientOptionsWithUserAgent)
    }

    private val verifiedNumbers: VerifiedNumberService by lazy {
        VerifiedNumberServiceImpl(clientOptionsWithUserAgent)
    }

    private val verifyProfiles: VerifyProfileService by lazy {
        VerifyProfileServiceImpl(clientOptionsWithUserAgent)
    }

    private val virtualCrossConnects: VirtualCrossConnectService by lazy {
        VirtualCrossConnectServiceImpl(clientOptionsWithUserAgent)
    }

    private val virtualCrossConnectsCoverage: VirtualCrossConnectsCoverageService by lazy {
        VirtualCrossConnectsCoverageServiceImpl(clientOptionsWithUserAgent)
    }

    private val webhookDeliveries: WebhookDeliveryService by lazy {
        WebhookDeliveryServiceImpl(clientOptionsWithUserAgent)
    }

    private val wireguardInterfaces: WireguardInterfaceService by lazy {
        WireguardInterfaceServiceImpl(clientOptionsWithUserAgent)
    }

    private val wireguardPeers: WireguardPeerService by lazy {
        WireguardPeerServiceImpl(clientOptionsWithUserAgent)
    }

    private val wireless: WirelessService by lazy {
        WirelessServiceImpl(clientOptionsWithUserAgent)
    }

    private val wirelessBlocklistValues: WirelessBlocklistValueService by lazy {
        WirelessBlocklistValueServiceImpl(clientOptionsWithUserAgent)
    }

    private val wirelessBlocklists: WirelessBlocklistService by lazy {
        WirelessBlocklistServiceImpl(clientOptionsWithUserAgent)
    }

    private val wellKnown: WellKnownService by lazy {
        WellKnownServiceImpl(clientOptionsWithUserAgent)
    }

    private val inexplicitNumberOrders: InexplicitNumberOrderService by lazy {
        InexplicitNumberOrderServiceImpl(clientOptionsWithUserAgent)
    }

    private val mobilePhoneNumbers: MobilePhoneNumberService by lazy {
        MobilePhoneNumberServiceImpl(clientOptionsWithUserAgent)
    }

    private val mobileVoiceConnections: MobileVoiceConnectionService by lazy {
        MobileVoiceConnectionServiceImpl(clientOptionsWithUserAgent)
    }

    private val messaging10dlc: Messaging10dlcService by lazy {
        Messaging10dlcServiceImpl(clientOptionsWithUserAgent)
    }

    private val organizations: OrganizationService by lazy {
        OrganizationServiceImpl(clientOptionsWithUserAgent)
    }

    private val alphanumericSenderIds: AlphanumericSenderIdService by lazy {
        AlphanumericSenderIdServiceImpl(clientOptionsWithUserAgent)
    }

    private val messagingProfileMetrics: MessagingProfileMetricService by lazy {
        MessagingProfileMetricServiceImpl(clientOptionsWithUserAgent)
    }

    private val sessionAnalysis: SessionAnalysisService by lazy {
        SessionAnalysisServiceImpl(clientOptionsWithUserAgent)
    }

    private val whatsapp: WhatsappService by lazy {
        WhatsappServiceImpl(clientOptionsWithUserAgent)
    }

    private val whatsappMessageTemplates: WhatsappMessageTemplateService by lazy {
        WhatsappMessageTemplateServiceImpl(clientOptionsWithUserAgent)
    }

    private val x402: X402Service by lazy { X402ServiceImpl(clientOptionsWithUserAgent) }

    private val voiceClones: VoiceCloneService by lazy {
        VoiceCloneServiceImpl(clientOptionsWithUserAgent)
    }

    private val voiceDesigns: VoiceDesignService by lazy {
        VoiceDesignServiceImpl(clientOptionsWithUserAgent)
    }

    private val trafficPolicyProfiles: TrafficPolicyProfileService by lazy {
        TrafficPolicyProfileServiceImpl(clientOptionsWithUserAgent)
    }

    private val enterprises: EnterpriseService by lazy {
        EnterpriseServiceImpl(clientOptionsWithUserAgent)
    }

    private val reputation: ReputationService by lazy {
        ReputationServiceImpl(clientOptionsWithUserAgent)
    }

    private val termsOfService: TermsOfServiceService by lazy {
        TermsOfServiceServiceImpl(clientOptionsWithUserAgent)
    }

    private val pronunciationDicts: PronunciationDictService by lazy {
        PronunciationDictServiceImpl(clientOptionsWithUserAgent)
    }

    private val uacConnections: UacConnectionService by lazy {
        UacConnectionServiceImpl(clientOptionsWithUserAgent)
    }

    private val voiceSdkCallReports: VoiceSdkCallReportService by lazy {
        VoiceSdkCallReportServiceImpl(clientOptionsWithUserAgent)
    }

    private val callReasons: CallReasonService by lazy {
        CallReasonServiceImpl(clientOptionsWithUserAgent)
    }

    private val dir: DirService by lazy { DirServiceImpl(clientOptionsWithUserAgent) }

    private val infringementClaims: InfringementClaimService by lazy {
        InfringementClaimServiceImpl(clientOptionsWithUserAgent)
    }

    private val emailBlocks: EmailBlockService by lazy {
        EmailBlockServiceImpl(clientOptionsWithUserAgent)
    }

    private val emailDomains: EmailDomainService by lazy {
        EmailDomainServiceImpl(clientOptionsWithUserAgent)
    }

    private val emailEvents: EmailEventService by lazy {
        EmailEventServiceImpl(clientOptionsWithUserAgent)
    }

    private val emailInboxes: EmailInboxService by lazy {
        EmailInboxServiceImpl(clientOptionsWithUserAgent)
    }

    private val emailMessages: EmailMessageService by lazy {
        EmailMessageServiceImpl(clientOptionsWithUserAgent)
    }

    private val emailTemplates: EmailTemplateService by lazy {
        EmailTemplateServiceImpl(clientOptionsWithUserAgent)
    }

    private val emailThreads: EmailThreadService by lazy {
        EmailThreadServiceImpl(clientOptionsWithUserAgent)
    }

    private val emailUnsubscribeGroups: EmailUnsubscribeGroupService by lazy {
        EmailUnsubscribeGroupServiceImpl(clientOptionsWithUserAgent)
    }

    private val emailValidations: EmailValidationService by lazy {
        EmailValidationServiceImpl(clientOptionsWithUserAgent)
    }

    private val pricing: PricingService by lazy { PricingServiceImpl(clientOptionsWithUserAgent) }

    private val webSearch: WebSearchService by lazy {
        WebSearchServiceImpl(clientOptionsWithUserAgent)
    }

    private val meetingSessions: MeetingSessionService by lazy {
        MeetingSessionServiceImpl(clientOptionsWithUserAgent)
    }

    private val externalRequirements: ExternalRequirementService by lazy {
        ExternalRequirementServiceImpl(clientOptionsWithUserAgent)
    }

    private val compute: ComputeService by lazy { ComputeServiceImpl(clientOptionsWithUserAgent) }

    private val noiseSuppressionEngines: NoiseSuppressionEngineService by lazy {
        NoiseSuppressionEngineServiceImpl(clientOptionsWithUserAgent)
    }

    private val botChallenge: BotChallengeService by lazy {
        BotChallengeServiceImpl(clientOptionsWithUserAgent)
    }

    private val botSessions: BotSessionService by lazy {
        BotSessionServiceImpl(clientOptionsWithUserAgent)
    }

    private val botSignup: BotSignupService by lazy {
        BotSignupServiceImpl(clientOptionsWithUserAgent)
    }

    private val machinePayments: MachinePaymentService by lazy {
        MachinePaymentServiceImpl(clientOptionsWithUserAgent)
    }

    private val spendLimits: SpendLimitService by lazy {
        SpendLimitServiceImpl(clientOptionsWithUserAgent)
    }

    private val llmTokenGateway: LlmTokenGatewayService by lazy {
        LlmTokenGatewayServiceImpl(clientOptionsWithUserAgent)
    }

    private val sipRegistrationStatus: SipRegistrationStatusService by lazy {
        SipRegistrationStatusServiceImpl(clientOptionsWithUserAgent)
    }

    private val dialMetrics: DialMetricService by lazy {
        DialMetricServiceImpl(clientOptionsWithUserAgent)
    }

    private val tailscaleSubnetRouters: TailscaleSubnetRouterService by lazy {
        TailscaleSubnetRouterServiceImpl(clientOptionsWithUserAgent)
    }

    private val artifactDownloads: ArtifactDownloadService by lazy {
        ArtifactDownloadServiceImpl(clientOptionsWithUserAgent)
    }

    private val email: EmailService by lazy { EmailServiceImpl(clientOptionsWithUserAgent) }

    private val networkRoutes: NetworkRouteService by lazy {
        NetworkRouteServiceImpl(clientOptionsWithUserAgent)
    }

    private val payConnectors: PayConnectorService by lazy {
        PayConnectorServiceImpl(clientOptionsWithUserAgent)
    }

    private val tunnels: TunnelService by lazy { TunnelServiceImpl(clientOptionsWithUserAgent) }

    private val userProfile: UserProfileService by lazy {
        UserProfileServiceImpl(clientOptionsWithUserAgent)
    }

    private val agentGateways: AgentGatewayService by lazy {
        AgentGatewayServiceImpl(clientOptionsWithUserAgent)
    }

    private val calendarConnections: CalendarConnectionService by lazy {
        CalendarConnectionServiceImpl(clientOptionsWithUserAgent)
    }

    private val meetingBot: MeetingBotService by lazy {
        MeetingBotServiceImpl(clientOptionsWithUserAgent)
    }

    private val dnsServers: DnsServerService by lazy {
        DnsServerServiceImpl(clientOptionsWithUserAgent)
    }

    private val iam: IamService by lazy { IamServiceImpl(clientOptionsWithUserAgent) }

    private val sttIntegrations: SttIntegrationService by lazy {
        SttIntegrationServiceImpl(clientOptionsWithUserAgent)
    }

    private val audioWatermarkDetections: AudioWatermarkDetectionService by lazy {
        AudioWatermarkDetectionServiceImpl(clientOptionsWithUserAgent)
    }

    private val agentRepos: AgentRepoService by lazy {
        AgentRepoServiceImpl(clientOptionsWithUserAgent)
    }

    private val meetingBotLoginGroups: MeetingBotLoginGroupService by lazy {
        MeetingBotLoginGroupServiceImpl(clientOptionsWithUserAgent)
    }

    private val voiceSamples: VoiceSampleService by lazy {
        VoiceSampleServiceImpl(clientOptionsWithUserAgent)
    }

    override fun async(): TelnyxClientAsync = async

    override fun withRawResponse(): TelnyxClient.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): TelnyxClient =
        TelnyxClientImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun browserSessions(): BrowserSessionService = browserSessions

    override fun legacy(): LegacyService = legacy

    override fun oauth(): OAuthService = oauth

    override fun oauthClients(): OAuthClientService = oauthClients

    override fun oauthGrants(): OAuthGrantService = oauthGrants

    override fun webhooks(): WebhookService = webhooks

    /** IP Address Operations */
    override fun accessIpAddress(): AccessIpAddressService = accessIpAddress

    /** IP Range Operations */
    override fun accessIpRanges(): AccessIpRangeService = accessIpRanges

    override fun actions(): ActionService = actions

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
    override fun addresses(): AddressService = addresses

    override fun advancedOrders(): AdvancedOrderService = advancedOrders

    override fun ai(): AiService = ai

    /** Audit log operations. */
    override fun auditEvents(): AuditEventService = auditEvents

    override fun authenticationProviders(): AuthenticationProviderService = authenticationProviders

    /** Number search */
    override fun availablePhoneNumberBlocks(): AvailablePhoneNumberBlockService =
        availablePhoneNumberBlocks

    /** Number search */
    override fun availablePhoneNumbers(): AvailablePhoneNumberService = availablePhoneNumbers

    /** Billing operations */
    override fun balance(): BalanceService = balance

    /** Billing groups operations */
    override fun billingGroups(): BillingGroupService = billingGroups

    /** View SIM card actions, their progress and timestamps using the SIM Card Actions API */
    override fun bulkSimCardActions(): BulkSimCardActionService = bulkSimCardActions

    override fun bundlePricing(): BundlePricingService = bundlePricing

    /** Call Control applications operations */
    override fun callControlApplications(): CallControlApplicationService = callControlApplications

    /** Call Control debugging */
    override fun callEvents(): CallEventService = callEvents

    override fun calls(): CallService = calls

    /** Voice Channels */
    override fun channelZones(): ChannelZoneService = channelZones

    override fun chargesBreakdown(): ChargesBreakdownService = chargesBreakdown

    override fun chargesSummary(): ChargesSummaryService = chargesSummary

    /** Number orders */
    override fun comments(): CommentService = comments

    /** Conference command operations */
    override fun conferences(): ConferenceService = conferences

    override fun connections(): ConnectionService = connections

    /** Country Coverage */
    override fun countryCoverage(): CountryCoverageService = countryCoverage

    /** Credential connection operations */
    override fun credentialConnections(): CredentialConnectionService = credentialConnections

    /** Call Recordings operations. */
    override fun customStorageCredentials(): CustomStorageCredentialService =
        customStorageCredentials

    /** Customer Service Record operations */
    override fun customerServiceRecords(): CustomerServiceRecordService = customerServiceRecords

    /** Detail Records operations */
    override fun detailRecords(): DetailRecordService = detailRecords

    /** Dialogflow Connection Operations. */
    override fun dialogflowConnections(): DialogflowConnectionService = dialogflowConnections

    /** Documents */
    override fun documentLinks(): DocumentLinkService = documentLinks

    /** Documents */
    override fun documents(): DocumentService = documents

    /** Dynamic emergency address operations */
    override fun dynamicEmergencyAddresses(): DynamicEmergencyAddressService =
        dynamicEmergencyAddresses

    /** Dynamic Emergency Endpoints */
    override fun dynamicEmergencyEndpoints(): DynamicEmergencyEndpointService =
        dynamicEmergencyEndpoints

    /** External Connections operations */
    override fun externalConnections(): ExternalConnectionService = externalConnections

    /** Fax Applications operations */
    override fun faxApplications(): FaxApplicationService = faxApplications

    /** Programmable fax command operations */
    override fun faxes(): FaxService = faxes

    /** FQDN connection operations */
    override fun fqdnConnections(): FqdnConnectionService = fqdnConnections

    /** FQDN operations */
    override fun fqdns(): FqdnService = fqdns

    /** Global IPs */
    override fun globalIpAllowedPorts(): GlobalIpAllowedPortService = globalIpAllowedPorts

    /** Global IPs */
    override fun globalIpAssignments(): GlobalIpAssignmentService = globalIpAssignments

    /** Global IPs */
    override fun globalIpAssignmentsUsage(): GlobalIpAssignmentsUsageService =
        globalIpAssignmentsUsage

    /** Global IPs */
    override fun globalIpHealthCheckTypes(): GlobalIpHealthCheckTypeService =
        globalIpHealthCheckTypes

    /** Global IPs */
    override fun globalIpHealthChecks(): GlobalIpHealthCheckService = globalIpHealthChecks

    /** Global IPs */
    override fun globalIpLatency(): GlobalIpLatencyService = globalIpLatency

    /** Global IPs */
    override fun globalIpProtocols(): GlobalIpProtocolService = globalIpProtocols

    /** Global IPs */
    override fun globalIps(): GlobalIpService = globalIps

    /** Voice Channels */
    override fun inboundChannels(): InboundChannelService = inboundChannels

    /** Store and retrieve integration secrets */
    override fun integrationSecrets(): IntegrationSecretService = integrationSecrets

    /** Inventory Level */
    override fun inventoryCoverage(): InventoryCoverageService = inventoryCoverage

    override fun invoices(): InvoiceService = invoices

    /** IP connection operations */
    override fun ipConnections(): IpConnectionService = ipConnections

    /** IP operations */
    override fun ips(): IpService = ips

    /** Ledger billing reports */
    override fun ledgerBillingGroupReports(): LedgerBillingGroupReportService =
        ledgerBillingGroupReports

    /** Voice Channels */
    override fun list(): ListService = list

    /** Managed Accounts operations */
    override fun managedAccounts(): ManagedAccountService = managedAccounts

    /** Media Storage operations */
    override fun media(): MediaService = media

    override fun messages(): MessageService = messages

    override fun messaging(): MessagingService = messaging

    /** Manage your messaging hosted numbers */
    override fun messagingHostedNumberOrders(): MessagingHostedNumberOrderService =
        messagingHostedNumberOrders

    override fun messagingHostedNumbers(): MessagingHostedNumberService = messagingHostedNumbers

    /** Configure your phone numbers */
    override fun messagingNumbersBulkUpdates(): MessagingNumbersBulkUpdateService =
        messagingNumbersBulkUpdates

    /** Opt-Out Management */
    override fun messagingOptouts(): MessagingOptoutService = messagingOptouts

    override fun messagingProfiles(): MessagingProfileService = messagingProfiles

    override fun messagingTollfree(): MessagingTollfreeService = messagingTollfree

    /** Messaging URL Domains */
    override fun messagingUrlDomains(): MessagingUrlDomainService = messagingUrlDomains

    /** Mobile network operators operations */
    override fun mobileNetworkOperators(): MobileNetworkOperatorService = mobileNetworkOperators

    /** Mobile push credential management */
    override fun mobilePushCredentials(): MobilePushCredentialService = mobilePushCredentials

    override fun networkCoverage(): NetworkCoverageService = networkCoverage

    /** Network operations */
    override fun networks(): NetworkService = networks

    /** Notification settings operations */
    override fun notificationChannels(): NotificationChannelService = notificationChannels

    /** Notification settings operations */
    override fun notificationEventConditions(): NotificationEventConditionService =
        notificationEventConditions

    /** Notification settings operations */
    override fun notificationEvents(): NotificationEventService = notificationEvents

    /** Notification settings operations */
    override fun notificationProfiles(): NotificationProfileService = notificationProfiles

    /** Notification settings operations */
    override fun notificationSettings(): NotificationSettingService = notificationSettings

    override fun numberBlockOrders(): NumberBlockOrderService = numberBlockOrders

    /** Look up phone number data */
    override fun numberLookup(): NumberLookupService = numberLookup

    override fun numberOrderPhoneNumbers(): NumberOrderPhoneNumberService = numberOrderPhoneNumbers

    /** Number orders */
    override fun numberOrders(): NumberOrderService = numberOrders

    /** Number reservations */
    override fun numberReservations(): NumberReservationService = numberReservations

    override fun numbersFeatures(): NumbersFeatureService = numbersFeatures

    override fun operatorConnect(): OperatorConnectService = operatorConnect

    /** OTA updates operations */
    override fun otaUpdates(): OtaUpdateService = otaUpdates

    /** Outbound voice profiles operations */
    override fun outboundVoiceProfiles(): OutboundVoiceProfileService = outboundVoiceProfiles

    /** Operations for managing stored payment transactions. */
    override fun payment(): PaymentService = payment

    override fun phoneNumberBlocks(): PhoneNumberBlockService = phoneNumberBlocks

    /** Configure your phone numbers */
    override fun phoneNumbers(): PhoneNumberService = phoneNumbers

    /** Regulatory Requirements */
    override fun phoneNumbersRegulatoryRequirements(): PhoneNumbersRegulatoryRequirementService =
        phoneNumbersRegulatoryRequirements

    /** Determining portability of phone numbers */
    override fun portabilityChecks(): PortabilityCheckService = portabilityChecks

    /** Endpoints related to porting orders management. */
    override fun porting(): PortingService = porting

    /** Endpoints related to porting orders management. */
    override fun portingOrders(): PortingOrderService = portingOrders

    /** Endpoints related to porting orders management. */
    override fun portingPhoneNumbers(): PortingPhoneNumberService = portingPhoneNumbers

    /** Number portout operations */
    override fun portouts(): PortoutService = portouts

    /** Private Wireless Gateways operations */
    override fun privateWirelessGateways(): PrivateWirelessGatewayService = privateWirelessGateways

    /** Public Internet Gateway operations */
    override fun publicInternetGateways(): PublicInternetGatewayService = publicInternetGateways

    /** Queue commands operations */
    override fun queues(): QueueService = queues

    override fun rcs(): RcService = rcs

    /** Call Recordings operations. */
    override fun recordingTranscriptions(): RecordingTranscriptionService = recordingTranscriptions

    /** Call Recordings operations. */
    override fun recordings(): RecordingService = recordings

    /** Regions */
    override fun regions(): RegionService = regions

    /** Regulatory Requirements */
    override fun regulatoryRequirements(): RegulatoryRequirementService = regulatoryRequirements

    override fun reports(): ReportService = reports

    override fun speechToText(): SpeechToTextService = speechToText

    /** Requirement Groups */
    override fun requirementGroups(): RequirementGroupService = requirementGroups

    /** Types of requirements for international numbers and porting orders */
    override fun requirementTypes(): RequirementTypeService = requirementTypes

    /** Requirements for international numbers and porting orders */
    override fun requirements(): RequirementService = requirements

    /** Rooms Compositions operations. */
    override fun roomCompositions(): RoomCompositionService = roomCompositions

    /** Rooms Participants operations. */
    override fun roomParticipants(): RoomParticipantService = roomParticipants

    /** Rooms Recordings operations. */
    override fun roomRecordings(): RoomRecordingService = roomRecordings

    /** Rooms operations. */
    override fun rooms(): RoomService = rooms

    /** Observability into Telnyx platform stability and performance. */
    override fun seti(): SetiService = seti

    /** Short codes */
    override fun shortCodes(): ShortCodeService = shortCodes

    /** SIM Cards operations */
    override fun simCardDataUsageNotifications(): SimCardDataUsageNotificationService =
        simCardDataUsageNotifications

    /** SIM Card Groups operations */
    override fun simCardGroups(): SimCardGroupService = simCardGroups

    /** SIM Card Orders operations */
    override fun simCardOrderPreview(): SimCardOrderPreviewService = simCardOrderPreview

    /** SIM Card Orders operations */
    override fun simCardOrders(): SimCardOrderService = simCardOrders

    /** SIM Cards operations */
    override fun simCards(): SimCardService = simCards

    /** SIPREC connectors configuration. */
    override fun siprecConnectors(): SiprecConnectorService = siprecConnectors

    /** Migrate data from an external provider into Telnyx Cloud Storage */
    override fun storage(): StorageService = storage

    override fun subNumberOrders(): SubNumberOrderService = subNumberOrders

    /** Number orders */
    override fun subNumberOrdersReport(): SubNumberOrdersReportService = subNumberOrdersReport

    override fun telephonyCredentials(): TelephonyCredentialService = telephonyCredentials

    /** TeXML REST Commands */
    override fun texml(): TexmlService = texml

    /** TeXML Applications operations */
    override fun texmlApplications(): TexmlApplicationService = texmlApplications

    /** Text to speech streaming command operations */
    override fun textToSpeech(): TextToSpeechService = textToSpeech

    /** Usage data reporting across Telnyx products */
    override fun usageReports(): UsageReportService = usageReports

    /**
     * Operations for working with UserAddress records. UserAddress records are stored addresses
     * that users can use for non-emergency-calling purposes, such as for shipping addresses for
     * orders of wireless SIMs (or other physical items). They cannot be used for emergency calling
     * and are distinct from Address records, which are used on phone numbers.
     */
    override fun userAddresses(): UserAddressService = userAddresses

    /** User-defined tags for Telnyx resources */
    override fun userTags(): UserTagService = userTags

    /** Two factor authentication API */
    override fun verifications(): VerificationService = verifications

    /** Verified Numbers operations */
    override fun verifiedNumbers(): VerifiedNumberService = verifiedNumbers

    /** Two factor authentication API */
    override fun verifyProfiles(): VerifyProfileService = verifyProfiles

    /** Virtual Cross Connect operations */
    override fun virtualCrossConnects(): VirtualCrossConnectService = virtualCrossConnects

    /** Virtual Cross Connect operations */
    override fun virtualCrossConnectsCoverage(): VirtualCrossConnectsCoverageService =
        virtualCrossConnectsCoverage

    /** Webhooks operations */
    override fun webhookDeliveries(): WebhookDeliveryService = webhookDeliveries

    /** WireGuard Interface operations */
    override fun wireguardInterfaces(): WireguardInterfaceService = wireguardInterfaces

    /** WireGuard Interface operations */
    override fun wireguardPeers(): WireguardPeerService = wireguardPeers

    /** Regions for wireless services */
    override fun wireless(): WirelessService = wireless

    /** Wireless Blocklists operations */
    override fun wirelessBlocklistValues(): WirelessBlocklistValueService = wirelessBlocklistValues

    /** Wireless Blocklists operations */
    override fun wirelessBlocklists(): WirelessBlocklistService = wirelessBlocklists

    override fun wellKnown(): WellKnownService = wellKnown

    /** Inexplicit number orders for bulk purchasing without specifying exact numbers */
    override fun inexplicitNumberOrders(): InexplicitNumberOrderService = inexplicitNumberOrders

    /** Mobile phone number operations */
    override fun mobilePhoneNumbers(): MobilePhoneNumberService = mobilePhoneNumbers

    /** Mobile voice connection operations */
    override fun mobileVoiceConnections(): MobileVoiceConnectionService = mobileVoiceConnections

    override fun messaging10dlc(): Messaging10dlcService = messaging10dlc

    override fun organizations(): OrganizationService = organizations

    override fun alphanumericSenderIds(): AlphanumericSenderIdService = alphanumericSenderIds

    override fun messagingProfileMetrics(): MessagingProfileMetricService = messagingProfileMetrics

    /** Analyze voice AI sessions, costs, and event hierarchies across Telnyx products. */
    override fun sessionAnalysis(): SessionAnalysisService = sessionAnalysis

    override fun whatsapp(): WhatsappService = whatsapp

    /** Manage Whatsapp message templates */
    override fun whatsappMessageTemplates(): WhatsappMessageTemplateService =
        whatsappMessageTemplates

    override fun x402(): X402Service = x402

    /** Capture and manage voice identities as clones for use in text-to-speech synthesis. */
    override fun voiceClones(): VoiceCloneService = voiceClones

    /** Create and manage AI-generated voice designs using natural language prompts. */
    override fun voiceDesigns(): VoiceDesignService = voiceDesigns

    /** Traffic Policy Profiles operations */
    override fun trafficPolicyProfiles(): TrafficPolicyProfileService = trafficPolicyProfiles

    /** Manage the legal-entity record that owns your DIRs and phone numbers. */
    override fun enterprises(): EnterpriseService = enterprises

    override fun reputation(): ReputationService = reputation

    /** Accept and review the Branded Calling and Phone Number Reputation terms of service. */
    override fun termsOfService(): TermsOfServiceService = termsOfService

    /**
     * Manage pronunciation dictionaries for text-to-speech synthesis. Dictionaries contain alias
     * items (text replacement) and phoneme items (IPA pronunciation notation) that control how
     * specific words are spoken.
     */
    override fun pronunciationDicts(): PronunciationDictService = pronunciationDicts

    /** UAC connection operations */
    override fun uacConnections(): UacConnectionService = uacConnections

    /** Retrieve raw Voice SDK call report stats payloads for WebRTC call troubleshooting. */
    override fun voiceSdkCallReports(): VoiceSdkCallReportService = voiceSdkCallReports

    /** Static reference values the API accepts: call reasons, document types, rejection types. */
    override fun callReasons(): CallReasonService = callReasons

    override fun dir(): DirService = dir

    /**
     * Trademark or impersonation claims filed against your DIR. Customers may contest a claim with
     * supporting evidence.
     */
    override fun infringementClaims(): InfringementClaimService = infringementClaims

    /** Recipient suppression records (`/v2/email_blocks`). */
    override fun emailBlocks(): EmailBlockService = emailBlocks

    override fun emailDomains(): EmailDomainService = emailDomains

    /** Retrieve account-level email events and event statistics. */
    override fun emailEvents(): EmailEventService = emailEvents

    /**
     * Create and manage agent inboxes, retrieve inbound messages and threads, and reply to or
     * forward messages.
     */
    override fun emailInboxes(): EmailInboxService = emailInboxes

    /**
     * Send and manage email messages. Legacy `/v2/emails` routes are aliases for these endpoints.
     */
    override fun emailMessages(): EmailMessageService = emailMessages

    /** Create, list, retrieve, update, delete, and render Liquid email templates. */
    override fun emailTemplates(): EmailTemplateService = emailTemplates

    /**
     * Account-wide conversation threads across every inbox, for agents operating many inboxes at
     * once.
     */
    override fun emailThreads(): EmailThreadService = emailThreads

    /** Named groups and group-scoped suppressions. */
    override fun emailUnsubscribeGroups(): EmailUnsubscribeGroupService = emailUnsubscribeGroups

    /** Validate email addresses synchronously or in asynchronous batches. */
    override fun emailValidations(): EmailValidationService = emailValidations

    override fun pricing(): PricingService = pricing

    override fun webSearch(): WebSearchService = webSearch

    override fun meetingSessions(): MeetingSessionService = meetingSessions

    override fun externalRequirements(): ExternalRequirementService = externalRequirements

    /** Inspect Stateful Actor types */
    override fun compute(): ComputeService = compute

    /**
     * Noise suppression engines that can be selected when configuring noise suppression on voice
     * connections.
     */
    override fun noiseSuppressionEngines(): NoiseSuppressionEngineService = noiseSuppressionEngines

    /**
     * Agentic (bot) signup for Telnyx accounts. An AI agent solves a reverse-CAPTCHA challenge
     * designed to be easy for LLMs and hard for humans, registers an account, and signs in by
     * consuming a magic link emailed to the account owner. All endpoints are public and
     * unauthenticated; signup endpoints are additionally gated by the freemium feature flags and
     * per-country availability.
     */
    override fun botChallenge(): BotChallengeService = botChallenge

    /**
     * Agentic (bot) signup for Telnyx accounts. An AI agent solves a reverse-CAPTCHA challenge
     * designed to be easy for LLMs and hard for humans, registers an account, and signs in by
     * consuming a magic link emailed to the account owner. All endpoints are public and
     * unauthenticated; signup endpoints are additionally gated by the freemium feature flags and
     * per-country availability.
     */
    override fun botSessions(): BotSessionService = botSessions

    /**
     * Agentic (bot) signup for Telnyx accounts. An AI agent solves a reverse-CAPTCHA challenge
     * designed to be easy for LLMs and hard for humans, registers an account, and signs in by
     * consuming a magic link emailed to the account owner. All endpoints are public and
     * unauthenticated; signup endpoints are additionally gated by the freemium feature flags and
     * per-country availability.
     */
    override fun botSignup(): BotSignupService = botSignup

    /**
     * Machine payment (MPP) account-credit operations. Fund your Telnyx account programmatically
     * from a machine or agent using the Machine Payment Protocol, an HTTP-402 flow settled via
     * Stripe or Tempo.
     */
    override fun machinePayments(): MachinePaymentService = machinePayments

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
    override fun spendLimits(): SpendLimitService = spendLimits

    override fun llmTokenGateway(): LlmTokenGatewayService = llmTokenGateway

    /** UAC connection operations */
    override fun sipRegistrationStatus(): SipRegistrationStatusService = sipRegistrationStatus

    /** Call information */
    override fun dialMetrics(): DialMetricService = dialMetrics

    /** Tailscale Subnet Router operations */
    override fun tailscaleSubnetRouters(): TailscaleSubnetRouterService = tailscaleSubnetRouters

    /** Download screenshots and other artifacts. */
    override fun artifactDownloads(): ArtifactDownloadService = artifactDownloads

    override fun email(): EmailService = email

    /** Routes on a Network that send a CIDR to a next hop, such as a tunnel. */
    override fun networkRoutes(): NetworkRouteService = networkRoutes

    /** Generic payment connector configuration. */
    override fun payConnectors(): PayConnectorService = payConnectors

    /** Tunnels connect a Network to hosts behind a tunnel process within the user's network. */
    override fun tunnels(): TunnelService = tunnels

    /** Read and update the authenticated user's profile and data locality. */
    override fun userProfile(): UserProfileService = userProfile

    override fun agentGateways(): AgentGatewayService = agentGateways

    /** Connect calendars and manage automatic meeting joins. */
    override fun calendarConnections(): CalendarConnectionService = calendarConnections

    override fun meetingBot(): MeetingBotService = meetingBot

    /** DNS servers resolve private names and forward queries through a Network. */
    override fun dnsServers(): DnsServerService = dnsServers

    override fun iam(): IamService = iam

    /**
     * Register and manage speech-to-text (STT) engines you publish, and find the public engines
     * other organizations published, so an AI Assistant, TeXML, Call Control or a WebSocket session
     * can transcribe with one, using your own key for it, instead of a Telnyx-integrated vendor.
     */
    override fun sttIntegrations(): SttIntegrationService = sttIntegrations

    /** Detect the Telnyx text-to-speech watermark in audio. */
    override fun audioWatermarkDetections(): AudioWatermarkDetectionService =
        audioWatermarkDetections

    /** Push and import events, and their signed webhook delivery. */
    override fun agentRepos(): AgentRepoService = agentRepos

    /** Manage the customer-owned Google Meet and Teams accounts that signed-in bots join as. */
    override fun meetingBotLoginGroups(): MeetingBotLoginGroupService = meetingBotLoginGroups

    /**
     * Store reusable reference recordings and clone them with any voice clone provider and model.
     */
    override fun voiceSamples(): VoiceSampleService = voiceSamples

    override fun close() = clientOptions.close()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        TelnyxClient.WithRawResponse {

        private val browserSessions: BrowserSessionService.WithRawResponse by lazy {
            BrowserSessionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val legacy: LegacyService.WithRawResponse by lazy {
            LegacyServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val oauth: OAuthService.WithRawResponse by lazy {
            OAuthServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val oauthClients: OAuthClientService.WithRawResponse by lazy {
            OAuthClientServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val oauthGrants: OAuthGrantService.WithRawResponse by lazy {
            OAuthGrantServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val webhooks: WebhookService.WithRawResponse by lazy {
            WebhookServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val accessIpAddress: AccessIpAddressService.WithRawResponse by lazy {
            AccessIpAddressServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val accessIpRanges: AccessIpRangeService.WithRawResponse by lazy {
            AccessIpRangeServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val actions: ActionService.WithRawResponse by lazy {
            ActionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val addresses: AddressService.WithRawResponse by lazy {
            AddressServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val advancedOrders: AdvancedOrderService.WithRawResponse by lazy {
            AdvancedOrderServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val ai: AiService.WithRawResponse by lazy {
            AiServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val auditEvents: AuditEventService.WithRawResponse by lazy {
            AuditEventServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val authenticationProviders: AuthenticationProviderService.WithRawResponse by lazy {
            AuthenticationProviderServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val availablePhoneNumberBlocks:
            AvailablePhoneNumberBlockService.WithRawResponse by lazy {
            AvailablePhoneNumberBlockServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val availablePhoneNumbers: AvailablePhoneNumberService.WithRawResponse by lazy {
            AvailablePhoneNumberServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val balance: BalanceService.WithRawResponse by lazy {
            BalanceServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val billingGroups: BillingGroupService.WithRawResponse by lazy {
            BillingGroupServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val bulkSimCardActions: BulkSimCardActionService.WithRawResponse by lazy {
            BulkSimCardActionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val bundlePricing: BundlePricingService.WithRawResponse by lazy {
            BundlePricingServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val callControlApplications: CallControlApplicationService.WithRawResponse by lazy {
            CallControlApplicationServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val callEvents: CallEventService.WithRawResponse by lazy {
            CallEventServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val calls: CallService.WithRawResponse by lazy {
            CallServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val channelZones: ChannelZoneService.WithRawResponse by lazy {
            ChannelZoneServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val chargesBreakdown: ChargesBreakdownService.WithRawResponse by lazy {
            ChargesBreakdownServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val chargesSummary: ChargesSummaryService.WithRawResponse by lazy {
            ChargesSummaryServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val comments: CommentService.WithRawResponse by lazy {
            CommentServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val conferences: ConferenceService.WithRawResponse by lazy {
            ConferenceServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val connections: ConnectionService.WithRawResponse by lazy {
            ConnectionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val countryCoverage: CountryCoverageService.WithRawResponse by lazy {
            CountryCoverageServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val credentialConnections: CredentialConnectionService.WithRawResponse by lazy {
            CredentialConnectionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val customStorageCredentials:
            CustomStorageCredentialService.WithRawResponse by lazy {
            CustomStorageCredentialServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val customerServiceRecords: CustomerServiceRecordService.WithRawResponse by lazy {
            CustomerServiceRecordServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val detailRecords: DetailRecordService.WithRawResponse by lazy {
            DetailRecordServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val dialogflowConnections: DialogflowConnectionService.WithRawResponse by lazy {
            DialogflowConnectionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val documentLinks: DocumentLinkService.WithRawResponse by lazy {
            DocumentLinkServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val documents: DocumentService.WithRawResponse by lazy {
            DocumentServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val dynamicEmergencyAddresses:
            DynamicEmergencyAddressService.WithRawResponse by lazy {
            DynamicEmergencyAddressServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val dynamicEmergencyEndpoints:
            DynamicEmergencyEndpointService.WithRawResponse by lazy {
            DynamicEmergencyEndpointServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val externalConnections: ExternalConnectionService.WithRawResponse by lazy {
            ExternalConnectionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val faxApplications: FaxApplicationService.WithRawResponse by lazy {
            FaxApplicationServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val faxes: FaxService.WithRawResponse by lazy {
            FaxServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val fqdnConnections: FqdnConnectionService.WithRawResponse by lazy {
            FqdnConnectionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val fqdns: FqdnService.WithRawResponse by lazy {
            FqdnServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val globalIpAllowedPorts: GlobalIpAllowedPortService.WithRawResponse by lazy {
            GlobalIpAllowedPortServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val globalIpAssignments: GlobalIpAssignmentService.WithRawResponse by lazy {
            GlobalIpAssignmentServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val globalIpAssignmentsUsage:
            GlobalIpAssignmentsUsageService.WithRawResponse by lazy {
            GlobalIpAssignmentsUsageServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val globalIpHealthCheckTypes:
            GlobalIpHealthCheckTypeService.WithRawResponse by lazy {
            GlobalIpHealthCheckTypeServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val globalIpHealthChecks: GlobalIpHealthCheckService.WithRawResponse by lazy {
            GlobalIpHealthCheckServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val globalIpLatency: GlobalIpLatencyService.WithRawResponse by lazy {
            GlobalIpLatencyServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val globalIpProtocols: GlobalIpProtocolService.WithRawResponse by lazy {
            GlobalIpProtocolServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val globalIps: GlobalIpService.WithRawResponse by lazy {
            GlobalIpServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val inboundChannels: InboundChannelService.WithRawResponse by lazy {
            InboundChannelServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val integrationSecrets: IntegrationSecretService.WithRawResponse by lazy {
            IntegrationSecretServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val inventoryCoverage: InventoryCoverageService.WithRawResponse by lazy {
            InventoryCoverageServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val invoices: InvoiceService.WithRawResponse by lazy {
            InvoiceServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val ipConnections: IpConnectionService.WithRawResponse by lazy {
            IpConnectionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val ips: IpService.WithRawResponse by lazy {
            IpServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val ledgerBillingGroupReports:
            LedgerBillingGroupReportService.WithRawResponse by lazy {
            LedgerBillingGroupReportServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val list: ListService.WithRawResponse by lazy {
            ListServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val managedAccounts: ManagedAccountService.WithRawResponse by lazy {
            ManagedAccountServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val media: MediaService.WithRawResponse by lazy {
            MediaServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val messages: MessageService.WithRawResponse by lazy {
            MessageServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val messaging: MessagingService.WithRawResponse by lazy {
            MessagingServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val messagingHostedNumberOrders:
            MessagingHostedNumberOrderService.WithRawResponse by lazy {
            MessagingHostedNumberOrderServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val messagingHostedNumbers: MessagingHostedNumberService.WithRawResponse by lazy {
            MessagingHostedNumberServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val messagingNumbersBulkUpdates:
            MessagingNumbersBulkUpdateService.WithRawResponse by lazy {
            MessagingNumbersBulkUpdateServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val messagingOptouts: MessagingOptoutService.WithRawResponse by lazy {
            MessagingOptoutServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val messagingProfiles: MessagingProfileService.WithRawResponse by lazy {
            MessagingProfileServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val messagingTollfree: MessagingTollfreeService.WithRawResponse by lazy {
            MessagingTollfreeServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val messagingUrlDomains: MessagingUrlDomainService.WithRawResponse by lazy {
            MessagingUrlDomainServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val mobileNetworkOperators: MobileNetworkOperatorService.WithRawResponse by lazy {
            MobileNetworkOperatorServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val mobilePushCredentials: MobilePushCredentialService.WithRawResponse by lazy {
            MobilePushCredentialServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val networkCoverage: NetworkCoverageService.WithRawResponse by lazy {
            NetworkCoverageServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val networks: NetworkService.WithRawResponse by lazy {
            NetworkServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val notificationChannels: NotificationChannelService.WithRawResponse by lazy {
            NotificationChannelServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val notificationEventConditions:
            NotificationEventConditionService.WithRawResponse by lazy {
            NotificationEventConditionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val notificationEvents: NotificationEventService.WithRawResponse by lazy {
            NotificationEventServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val notificationProfiles: NotificationProfileService.WithRawResponse by lazy {
            NotificationProfileServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val notificationSettings: NotificationSettingService.WithRawResponse by lazy {
            NotificationSettingServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val numberBlockOrders: NumberBlockOrderService.WithRawResponse by lazy {
            NumberBlockOrderServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val numberLookup: NumberLookupService.WithRawResponse by lazy {
            NumberLookupServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val numberOrderPhoneNumbers: NumberOrderPhoneNumberService.WithRawResponse by lazy {
            NumberOrderPhoneNumberServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val numberOrders: NumberOrderService.WithRawResponse by lazy {
            NumberOrderServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val numberReservations: NumberReservationService.WithRawResponse by lazy {
            NumberReservationServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val numbersFeatures: NumbersFeatureService.WithRawResponse by lazy {
            NumbersFeatureServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val operatorConnect: OperatorConnectService.WithRawResponse by lazy {
            OperatorConnectServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val otaUpdates: OtaUpdateService.WithRawResponse by lazy {
            OtaUpdateServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val outboundVoiceProfiles: OutboundVoiceProfileService.WithRawResponse by lazy {
            OutboundVoiceProfileServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val payment: PaymentService.WithRawResponse by lazy {
            PaymentServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val phoneNumberBlocks: PhoneNumberBlockService.WithRawResponse by lazy {
            PhoneNumberBlockServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val phoneNumbers: PhoneNumberService.WithRawResponse by lazy {
            PhoneNumberServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val phoneNumbersRegulatoryRequirements:
            PhoneNumbersRegulatoryRequirementService.WithRawResponse by lazy {
            PhoneNumbersRegulatoryRequirementServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val portabilityChecks: PortabilityCheckService.WithRawResponse by lazy {
            PortabilityCheckServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val porting: PortingService.WithRawResponse by lazy {
            PortingServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val portingOrders: PortingOrderService.WithRawResponse by lazy {
            PortingOrderServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val portingPhoneNumbers: PortingPhoneNumberService.WithRawResponse by lazy {
            PortingPhoneNumberServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val portouts: PortoutService.WithRawResponse by lazy {
            PortoutServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val privateWirelessGateways: PrivateWirelessGatewayService.WithRawResponse by lazy {
            PrivateWirelessGatewayServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val publicInternetGateways: PublicInternetGatewayService.WithRawResponse by lazy {
            PublicInternetGatewayServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val queues: QueueService.WithRawResponse by lazy {
            QueueServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val rcs: RcService.WithRawResponse by lazy {
            RcServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val recordingTranscriptions: RecordingTranscriptionService.WithRawResponse by lazy {
            RecordingTranscriptionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val recordings: RecordingService.WithRawResponse by lazy {
            RecordingServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val regions: RegionService.WithRawResponse by lazy {
            RegionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val regulatoryRequirements: RegulatoryRequirementService.WithRawResponse by lazy {
            RegulatoryRequirementServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val reports: ReportService.WithRawResponse by lazy {
            ReportServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val speechToText: SpeechToTextService.WithRawResponse by lazy {
            SpeechToTextServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val requirementGroups: RequirementGroupService.WithRawResponse by lazy {
            RequirementGroupServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val requirementTypes: RequirementTypeService.WithRawResponse by lazy {
            RequirementTypeServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val requirements: RequirementService.WithRawResponse by lazy {
            RequirementServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val roomCompositions: RoomCompositionService.WithRawResponse by lazy {
            RoomCompositionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val roomParticipants: RoomParticipantService.WithRawResponse by lazy {
            RoomParticipantServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val roomRecordings: RoomRecordingService.WithRawResponse by lazy {
            RoomRecordingServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val rooms: RoomService.WithRawResponse by lazy {
            RoomServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val seti: SetiService.WithRawResponse by lazy {
            SetiServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val shortCodes: ShortCodeService.WithRawResponse by lazy {
            ShortCodeServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val simCardDataUsageNotifications:
            SimCardDataUsageNotificationService.WithRawResponse by lazy {
            SimCardDataUsageNotificationServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val simCardGroups: SimCardGroupService.WithRawResponse by lazy {
            SimCardGroupServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val simCardOrderPreview: SimCardOrderPreviewService.WithRawResponse by lazy {
            SimCardOrderPreviewServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val simCardOrders: SimCardOrderService.WithRawResponse by lazy {
            SimCardOrderServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val simCards: SimCardService.WithRawResponse by lazy {
            SimCardServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val siprecConnectors: SiprecConnectorService.WithRawResponse by lazy {
            SiprecConnectorServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val storage: StorageService.WithRawResponse by lazy {
            StorageServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val subNumberOrders: SubNumberOrderService.WithRawResponse by lazy {
            SubNumberOrderServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val subNumberOrdersReport: SubNumberOrdersReportService.WithRawResponse by lazy {
            SubNumberOrdersReportServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val telephonyCredentials: TelephonyCredentialService.WithRawResponse by lazy {
            TelephonyCredentialServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val texml: TexmlService.WithRawResponse by lazy {
            TexmlServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val texmlApplications: TexmlApplicationService.WithRawResponse by lazy {
            TexmlApplicationServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val textToSpeech: TextToSpeechService.WithRawResponse by lazy {
            TextToSpeechServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val usageReports: UsageReportService.WithRawResponse by lazy {
            UsageReportServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val userAddresses: UserAddressService.WithRawResponse by lazy {
            UserAddressServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val userTags: UserTagService.WithRawResponse by lazy {
            UserTagServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val verifications: VerificationService.WithRawResponse by lazy {
            VerificationServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val verifiedNumbers: VerifiedNumberService.WithRawResponse by lazy {
            VerifiedNumberServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val verifyProfiles: VerifyProfileService.WithRawResponse by lazy {
            VerifyProfileServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val virtualCrossConnects: VirtualCrossConnectService.WithRawResponse by lazy {
            VirtualCrossConnectServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val virtualCrossConnectsCoverage:
            VirtualCrossConnectsCoverageService.WithRawResponse by lazy {
            VirtualCrossConnectsCoverageServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val webhookDeliveries: WebhookDeliveryService.WithRawResponse by lazy {
            WebhookDeliveryServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val wireguardInterfaces: WireguardInterfaceService.WithRawResponse by lazy {
            WireguardInterfaceServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val wireguardPeers: WireguardPeerService.WithRawResponse by lazy {
            WireguardPeerServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val wireless: WirelessService.WithRawResponse by lazy {
            WirelessServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val wirelessBlocklistValues: WirelessBlocklistValueService.WithRawResponse by lazy {
            WirelessBlocklistValueServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val wirelessBlocklists: WirelessBlocklistService.WithRawResponse by lazy {
            WirelessBlocklistServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val wellKnown: WellKnownService.WithRawResponse by lazy {
            WellKnownServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val inexplicitNumberOrders: InexplicitNumberOrderService.WithRawResponse by lazy {
            InexplicitNumberOrderServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val mobilePhoneNumbers: MobilePhoneNumberService.WithRawResponse by lazy {
            MobilePhoneNumberServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val mobileVoiceConnections: MobileVoiceConnectionService.WithRawResponse by lazy {
            MobileVoiceConnectionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val messaging10dlc: Messaging10dlcService.WithRawResponse by lazy {
            Messaging10dlcServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val organizations: OrganizationService.WithRawResponse by lazy {
            OrganizationServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val alphanumericSenderIds: AlphanumericSenderIdService.WithRawResponse by lazy {
            AlphanumericSenderIdServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val messagingProfileMetrics: MessagingProfileMetricService.WithRawResponse by lazy {
            MessagingProfileMetricServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val sessionAnalysis: SessionAnalysisService.WithRawResponse by lazy {
            SessionAnalysisServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val whatsapp: WhatsappService.WithRawResponse by lazy {
            WhatsappServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val whatsappMessageTemplates:
            WhatsappMessageTemplateService.WithRawResponse by lazy {
            WhatsappMessageTemplateServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val x402: X402Service.WithRawResponse by lazy {
            X402ServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val voiceClones: VoiceCloneService.WithRawResponse by lazy {
            VoiceCloneServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val voiceDesigns: VoiceDesignService.WithRawResponse by lazy {
            VoiceDesignServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val trafficPolicyProfiles: TrafficPolicyProfileService.WithRawResponse by lazy {
            TrafficPolicyProfileServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val enterprises: EnterpriseService.WithRawResponse by lazy {
            EnterpriseServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val reputation: ReputationService.WithRawResponse by lazy {
            ReputationServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val termsOfService: TermsOfServiceService.WithRawResponse by lazy {
            TermsOfServiceServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val pronunciationDicts: PronunciationDictService.WithRawResponse by lazy {
            PronunciationDictServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val uacConnections: UacConnectionService.WithRawResponse by lazy {
            UacConnectionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val voiceSdkCallReports: VoiceSdkCallReportService.WithRawResponse by lazy {
            VoiceSdkCallReportServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val callReasons: CallReasonService.WithRawResponse by lazy {
            CallReasonServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val dir: DirService.WithRawResponse by lazy {
            DirServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val infringementClaims: InfringementClaimService.WithRawResponse by lazy {
            InfringementClaimServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val emailBlocks: EmailBlockService.WithRawResponse by lazy {
            EmailBlockServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val emailDomains: EmailDomainService.WithRawResponse by lazy {
            EmailDomainServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val emailEvents: EmailEventService.WithRawResponse by lazy {
            EmailEventServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val emailInboxes: EmailInboxService.WithRawResponse by lazy {
            EmailInboxServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val emailMessages: EmailMessageService.WithRawResponse by lazy {
            EmailMessageServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val emailTemplates: EmailTemplateService.WithRawResponse by lazy {
            EmailTemplateServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val emailThreads: EmailThreadService.WithRawResponse by lazy {
            EmailThreadServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val emailUnsubscribeGroups: EmailUnsubscribeGroupService.WithRawResponse by lazy {
            EmailUnsubscribeGroupServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val emailValidations: EmailValidationService.WithRawResponse by lazy {
            EmailValidationServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val pricing: PricingService.WithRawResponse by lazy {
            PricingServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val webSearch: WebSearchService.WithRawResponse by lazy {
            WebSearchServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val meetingSessions: MeetingSessionService.WithRawResponse by lazy {
            MeetingSessionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val externalRequirements: ExternalRequirementService.WithRawResponse by lazy {
            ExternalRequirementServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val compute: ComputeService.WithRawResponse by lazy {
            ComputeServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val noiseSuppressionEngines: NoiseSuppressionEngineService.WithRawResponse by lazy {
            NoiseSuppressionEngineServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val botChallenge: BotChallengeService.WithRawResponse by lazy {
            BotChallengeServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val botSessions: BotSessionService.WithRawResponse by lazy {
            BotSessionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val botSignup: BotSignupService.WithRawResponse by lazy {
            BotSignupServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val machinePayments: MachinePaymentService.WithRawResponse by lazy {
            MachinePaymentServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val spendLimits: SpendLimitService.WithRawResponse by lazy {
            SpendLimitServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val llmTokenGateway: LlmTokenGatewayService.WithRawResponse by lazy {
            LlmTokenGatewayServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val sipRegistrationStatus: SipRegistrationStatusService.WithRawResponse by lazy {
            SipRegistrationStatusServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val dialMetrics: DialMetricService.WithRawResponse by lazy {
            DialMetricServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val tailscaleSubnetRouters: TailscaleSubnetRouterService.WithRawResponse by lazy {
            TailscaleSubnetRouterServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val artifactDownloads: ArtifactDownloadService.WithRawResponse by lazy {
            ArtifactDownloadServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val email: EmailService.WithRawResponse by lazy {
            EmailServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val networkRoutes: NetworkRouteService.WithRawResponse by lazy {
            NetworkRouteServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val payConnectors: PayConnectorService.WithRawResponse by lazy {
            PayConnectorServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val tunnels: TunnelService.WithRawResponse by lazy {
            TunnelServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val userProfile: UserProfileService.WithRawResponse by lazy {
            UserProfileServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val agentGateways: AgentGatewayService.WithRawResponse by lazy {
            AgentGatewayServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val calendarConnections: CalendarConnectionService.WithRawResponse by lazy {
            CalendarConnectionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val meetingBot: MeetingBotService.WithRawResponse by lazy {
            MeetingBotServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val dnsServers: DnsServerService.WithRawResponse by lazy {
            DnsServerServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val iam: IamService.WithRawResponse by lazy {
            IamServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val sttIntegrations: SttIntegrationService.WithRawResponse by lazy {
            SttIntegrationServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val audioWatermarkDetections:
            AudioWatermarkDetectionService.WithRawResponse by lazy {
            AudioWatermarkDetectionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val agentRepos: AgentRepoService.WithRawResponse by lazy {
            AgentRepoServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val meetingBotLoginGroups: MeetingBotLoginGroupService.WithRawResponse by lazy {
            MeetingBotLoginGroupServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val voiceSamples: VoiceSampleService.WithRawResponse by lazy {
            VoiceSampleServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): TelnyxClient.WithRawResponse =
            TelnyxClientImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun browserSessions(): BrowserSessionService.WithRawResponse = browserSessions

        override fun legacy(): LegacyService.WithRawResponse = legacy

        override fun oauth(): OAuthService.WithRawResponse = oauth

        override fun oauthClients(): OAuthClientService.WithRawResponse = oauthClients

        override fun oauthGrants(): OAuthGrantService.WithRawResponse = oauthGrants

        override fun webhooks(): WebhookService.WithRawResponse = webhooks

        /** IP Address Operations */
        override fun accessIpAddress(): AccessIpAddressService.WithRawResponse = accessIpAddress

        /** IP Range Operations */
        override fun accessIpRanges(): AccessIpRangeService.WithRawResponse = accessIpRanges

        override fun actions(): ActionService.WithRawResponse = actions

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
        override fun addresses(): AddressService.WithRawResponse = addresses

        override fun advancedOrders(): AdvancedOrderService.WithRawResponse = advancedOrders

        override fun ai(): AiService.WithRawResponse = ai

        /** Audit log operations. */
        override fun auditEvents(): AuditEventService.WithRawResponse = auditEvents

        override fun authenticationProviders(): AuthenticationProviderService.WithRawResponse =
            authenticationProviders

        /** Number search */
        override fun availablePhoneNumberBlocks():
            AvailablePhoneNumberBlockService.WithRawResponse = availablePhoneNumberBlocks

        /** Number search */
        override fun availablePhoneNumbers(): AvailablePhoneNumberService.WithRawResponse =
            availablePhoneNumbers

        /** Billing operations */
        override fun balance(): BalanceService.WithRawResponse = balance

        /** Billing groups operations */
        override fun billingGroups(): BillingGroupService.WithRawResponse = billingGroups

        /** View SIM card actions, their progress and timestamps using the SIM Card Actions API */
        override fun bulkSimCardActions(): BulkSimCardActionService.WithRawResponse =
            bulkSimCardActions

        override fun bundlePricing(): BundlePricingService.WithRawResponse = bundlePricing

        /** Call Control applications operations */
        override fun callControlApplications(): CallControlApplicationService.WithRawResponse =
            callControlApplications

        /** Call Control debugging */
        override fun callEvents(): CallEventService.WithRawResponse = callEvents

        override fun calls(): CallService.WithRawResponse = calls

        /** Voice Channels */
        override fun channelZones(): ChannelZoneService.WithRawResponse = channelZones

        override fun chargesBreakdown(): ChargesBreakdownService.WithRawResponse = chargesBreakdown

        override fun chargesSummary(): ChargesSummaryService.WithRawResponse = chargesSummary

        /** Number orders */
        override fun comments(): CommentService.WithRawResponse = comments

        /** Conference command operations */
        override fun conferences(): ConferenceService.WithRawResponse = conferences

        override fun connections(): ConnectionService.WithRawResponse = connections

        /** Country Coverage */
        override fun countryCoverage(): CountryCoverageService.WithRawResponse = countryCoverage

        /** Credential connection operations */
        override fun credentialConnections(): CredentialConnectionService.WithRawResponse =
            credentialConnections

        /** Call Recordings operations. */
        override fun customStorageCredentials(): CustomStorageCredentialService.WithRawResponse =
            customStorageCredentials

        /** Customer Service Record operations */
        override fun customerServiceRecords(): CustomerServiceRecordService.WithRawResponse =
            customerServiceRecords

        /** Detail Records operations */
        override fun detailRecords(): DetailRecordService.WithRawResponse = detailRecords

        /** Dialogflow Connection Operations. */
        override fun dialogflowConnections(): DialogflowConnectionService.WithRawResponse =
            dialogflowConnections

        /** Documents */
        override fun documentLinks(): DocumentLinkService.WithRawResponse = documentLinks

        /** Documents */
        override fun documents(): DocumentService.WithRawResponse = documents

        /** Dynamic emergency address operations */
        override fun dynamicEmergencyAddresses(): DynamicEmergencyAddressService.WithRawResponse =
            dynamicEmergencyAddresses

        /** Dynamic Emergency Endpoints */
        override fun dynamicEmergencyEndpoints(): DynamicEmergencyEndpointService.WithRawResponse =
            dynamicEmergencyEndpoints

        /** External Connections operations */
        override fun externalConnections(): ExternalConnectionService.WithRawResponse =
            externalConnections

        /** Fax Applications operations */
        override fun faxApplications(): FaxApplicationService.WithRawResponse = faxApplications

        /** Programmable fax command operations */
        override fun faxes(): FaxService.WithRawResponse = faxes

        /** FQDN connection operations */
        override fun fqdnConnections(): FqdnConnectionService.WithRawResponse = fqdnConnections

        /** FQDN operations */
        override fun fqdns(): FqdnService.WithRawResponse = fqdns

        /** Global IPs */
        override fun globalIpAllowedPorts(): GlobalIpAllowedPortService.WithRawResponse =
            globalIpAllowedPorts

        /** Global IPs */
        override fun globalIpAssignments(): GlobalIpAssignmentService.WithRawResponse =
            globalIpAssignments

        /** Global IPs */
        override fun globalIpAssignmentsUsage(): GlobalIpAssignmentsUsageService.WithRawResponse =
            globalIpAssignmentsUsage

        /** Global IPs */
        override fun globalIpHealthCheckTypes(): GlobalIpHealthCheckTypeService.WithRawResponse =
            globalIpHealthCheckTypes

        /** Global IPs */
        override fun globalIpHealthChecks(): GlobalIpHealthCheckService.WithRawResponse =
            globalIpHealthChecks

        /** Global IPs */
        override fun globalIpLatency(): GlobalIpLatencyService.WithRawResponse = globalIpLatency

        /** Global IPs */
        override fun globalIpProtocols(): GlobalIpProtocolService.WithRawResponse =
            globalIpProtocols

        /** Global IPs */
        override fun globalIps(): GlobalIpService.WithRawResponse = globalIps

        /** Voice Channels */
        override fun inboundChannels(): InboundChannelService.WithRawResponse = inboundChannels

        /** Store and retrieve integration secrets */
        override fun integrationSecrets(): IntegrationSecretService.WithRawResponse =
            integrationSecrets

        /** Inventory Level */
        override fun inventoryCoverage(): InventoryCoverageService.WithRawResponse =
            inventoryCoverage

        override fun invoices(): InvoiceService.WithRawResponse = invoices

        /** IP connection operations */
        override fun ipConnections(): IpConnectionService.WithRawResponse = ipConnections

        /** IP operations */
        override fun ips(): IpService.WithRawResponse = ips

        /** Ledger billing reports */
        override fun ledgerBillingGroupReports(): LedgerBillingGroupReportService.WithRawResponse =
            ledgerBillingGroupReports

        /** Voice Channels */
        override fun list(): ListService.WithRawResponse = list

        /** Managed Accounts operations */
        override fun managedAccounts(): ManagedAccountService.WithRawResponse = managedAccounts

        /** Media Storage operations */
        override fun media(): MediaService.WithRawResponse = media

        override fun messages(): MessageService.WithRawResponse = messages

        override fun messaging(): MessagingService.WithRawResponse = messaging

        /** Manage your messaging hosted numbers */
        override fun messagingHostedNumberOrders():
            MessagingHostedNumberOrderService.WithRawResponse = messagingHostedNumberOrders

        override fun messagingHostedNumbers(): MessagingHostedNumberService.WithRawResponse =
            messagingHostedNumbers

        /** Configure your phone numbers */
        override fun messagingNumbersBulkUpdates():
            MessagingNumbersBulkUpdateService.WithRawResponse = messagingNumbersBulkUpdates

        /** Opt-Out Management */
        override fun messagingOptouts(): MessagingOptoutService.WithRawResponse = messagingOptouts

        override fun messagingProfiles(): MessagingProfileService.WithRawResponse =
            messagingProfiles

        override fun messagingTollfree(): MessagingTollfreeService.WithRawResponse =
            messagingTollfree

        /** Messaging URL Domains */
        override fun messagingUrlDomains(): MessagingUrlDomainService.WithRawResponse =
            messagingUrlDomains

        /** Mobile network operators operations */
        override fun mobileNetworkOperators(): MobileNetworkOperatorService.WithRawResponse =
            mobileNetworkOperators

        /** Mobile push credential management */
        override fun mobilePushCredentials(): MobilePushCredentialService.WithRawResponse =
            mobilePushCredentials

        override fun networkCoverage(): NetworkCoverageService.WithRawResponse = networkCoverage

        /** Network operations */
        override fun networks(): NetworkService.WithRawResponse = networks

        /** Notification settings operations */
        override fun notificationChannels(): NotificationChannelService.WithRawResponse =
            notificationChannels

        /** Notification settings operations */
        override fun notificationEventConditions():
            NotificationEventConditionService.WithRawResponse = notificationEventConditions

        /** Notification settings operations */
        override fun notificationEvents(): NotificationEventService.WithRawResponse =
            notificationEvents

        /** Notification settings operations */
        override fun notificationProfiles(): NotificationProfileService.WithRawResponse =
            notificationProfiles

        /** Notification settings operations */
        override fun notificationSettings(): NotificationSettingService.WithRawResponse =
            notificationSettings

        override fun numberBlockOrders(): NumberBlockOrderService.WithRawResponse =
            numberBlockOrders

        /** Look up phone number data */
        override fun numberLookup(): NumberLookupService.WithRawResponse = numberLookup

        override fun numberOrderPhoneNumbers(): NumberOrderPhoneNumberService.WithRawResponse =
            numberOrderPhoneNumbers

        /** Number orders */
        override fun numberOrders(): NumberOrderService.WithRawResponse = numberOrders

        /** Number reservations */
        override fun numberReservations(): NumberReservationService.WithRawResponse =
            numberReservations

        override fun numbersFeatures(): NumbersFeatureService.WithRawResponse = numbersFeatures

        override fun operatorConnect(): OperatorConnectService.WithRawResponse = operatorConnect

        /** OTA updates operations */
        override fun otaUpdates(): OtaUpdateService.WithRawResponse = otaUpdates

        /** Outbound voice profiles operations */
        override fun outboundVoiceProfiles(): OutboundVoiceProfileService.WithRawResponse =
            outboundVoiceProfiles

        /** Operations for managing stored payment transactions. */
        override fun payment(): PaymentService.WithRawResponse = payment

        override fun phoneNumberBlocks(): PhoneNumberBlockService.WithRawResponse =
            phoneNumberBlocks

        /** Configure your phone numbers */
        override fun phoneNumbers(): PhoneNumberService.WithRawResponse = phoneNumbers

        /** Regulatory Requirements */
        override fun phoneNumbersRegulatoryRequirements():
            PhoneNumbersRegulatoryRequirementService.WithRawResponse =
            phoneNumbersRegulatoryRequirements

        /** Determining portability of phone numbers */
        override fun portabilityChecks(): PortabilityCheckService.WithRawResponse =
            portabilityChecks

        /** Endpoints related to porting orders management. */
        override fun porting(): PortingService.WithRawResponse = porting

        /** Endpoints related to porting orders management. */
        override fun portingOrders(): PortingOrderService.WithRawResponse = portingOrders

        /** Endpoints related to porting orders management. */
        override fun portingPhoneNumbers(): PortingPhoneNumberService.WithRawResponse =
            portingPhoneNumbers

        /** Number portout operations */
        override fun portouts(): PortoutService.WithRawResponse = portouts

        /** Private Wireless Gateways operations */
        override fun privateWirelessGateways(): PrivateWirelessGatewayService.WithRawResponse =
            privateWirelessGateways

        /** Public Internet Gateway operations */
        override fun publicInternetGateways(): PublicInternetGatewayService.WithRawResponse =
            publicInternetGateways

        /** Queue commands operations */
        override fun queues(): QueueService.WithRawResponse = queues

        override fun rcs(): RcService.WithRawResponse = rcs

        /** Call Recordings operations. */
        override fun recordingTranscriptions(): RecordingTranscriptionService.WithRawResponse =
            recordingTranscriptions

        /** Call Recordings operations. */
        override fun recordings(): RecordingService.WithRawResponse = recordings

        /** Regions */
        override fun regions(): RegionService.WithRawResponse = regions

        /** Regulatory Requirements */
        override fun regulatoryRequirements(): RegulatoryRequirementService.WithRawResponse =
            regulatoryRequirements

        override fun reports(): ReportService.WithRawResponse = reports

        override fun speechToText(): SpeechToTextService.WithRawResponse = speechToText

        /** Requirement Groups */
        override fun requirementGroups(): RequirementGroupService.WithRawResponse =
            requirementGroups

        /** Types of requirements for international numbers and porting orders */
        override fun requirementTypes(): RequirementTypeService.WithRawResponse = requirementTypes

        /** Requirements for international numbers and porting orders */
        override fun requirements(): RequirementService.WithRawResponse = requirements

        /** Rooms Compositions operations. */
        override fun roomCompositions(): RoomCompositionService.WithRawResponse = roomCompositions

        /** Rooms Participants operations. */
        override fun roomParticipants(): RoomParticipantService.WithRawResponse = roomParticipants

        /** Rooms Recordings operations. */
        override fun roomRecordings(): RoomRecordingService.WithRawResponse = roomRecordings

        /** Rooms operations. */
        override fun rooms(): RoomService.WithRawResponse = rooms

        /** Observability into Telnyx platform stability and performance. */
        override fun seti(): SetiService.WithRawResponse = seti

        /** Short codes */
        override fun shortCodes(): ShortCodeService.WithRawResponse = shortCodes

        /** SIM Cards operations */
        override fun simCardDataUsageNotifications():
            SimCardDataUsageNotificationService.WithRawResponse = simCardDataUsageNotifications

        /** SIM Card Groups operations */
        override fun simCardGroups(): SimCardGroupService.WithRawResponse = simCardGroups

        /** SIM Card Orders operations */
        override fun simCardOrderPreview(): SimCardOrderPreviewService.WithRawResponse =
            simCardOrderPreview

        /** SIM Card Orders operations */
        override fun simCardOrders(): SimCardOrderService.WithRawResponse = simCardOrders

        /** SIM Cards operations */
        override fun simCards(): SimCardService.WithRawResponse = simCards

        /** SIPREC connectors configuration. */
        override fun siprecConnectors(): SiprecConnectorService.WithRawResponse = siprecConnectors

        /** Migrate data from an external provider into Telnyx Cloud Storage */
        override fun storage(): StorageService.WithRawResponse = storage

        override fun subNumberOrders(): SubNumberOrderService.WithRawResponse = subNumberOrders

        /** Number orders */
        override fun subNumberOrdersReport(): SubNumberOrdersReportService.WithRawResponse =
            subNumberOrdersReport

        override fun telephonyCredentials(): TelephonyCredentialService.WithRawResponse =
            telephonyCredentials

        /** TeXML REST Commands */
        override fun texml(): TexmlService.WithRawResponse = texml

        /** TeXML Applications operations */
        override fun texmlApplications(): TexmlApplicationService.WithRawResponse =
            texmlApplications

        /** Text to speech streaming command operations */
        override fun textToSpeech(): TextToSpeechService.WithRawResponse = textToSpeech

        /** Usage data reporting across Telnyx products */
        override fun usageReports(): UsageReportService.WithRawResponse = usageReports

        /**
         * Operations for working with UserAddress records. UserAddress records are stored addresses
         * that users can use for non-emergency-calling purposes, such as for shipping addresses for
         * orders of wireless SIMs (or other physical items). They cannot be used for emergency
         * calling and are distinct from Address records, which are used on phone numbers.
         */
        override fun userAddresses(): UserAddressService.WithRawResponse = userAddresses

        /** User-defined tags for Telnyx resources */
        override fun userTags(): UserTagService.WithRawResponse = userTags

        /** Two factor authentication API */
        override fun verifications(): VerificationService.WithRawResponse = verifications

        /** Verified Numbers operations */
        override fun verifiedNumbers(): VerifiedNumberService.WithRawResponse = verifiedNumbers

        /** Two factor authentication API */
        override fun verifyProfiles(): VerifyProfileService.WithRawResponse = verifyProfiles

        /** Virtual Cross Connect operations */
        override fun virtualCrossConnects(): VirtualCrossConnectService.WithRawResponse =
            virtualCrossConnects

        /** Virtual Cross Connect operations */
        override fun virtualCrossConnectsCoverage():
            VirtualCrossConnectsCoverageService.WithRawResponse = virtualCrossConnectsCoverage

        /** Webhooks operations */
        override fun webhookDeliveries(): WebhookDeliveryService.WithRawResponse = webhookDeliveries

        /** WireGuard Interface operations */
        override fun wireguardInterfaces(): WireguardInterfaceService.WithRawResponse =
            wireguardInterfaces

        /** WireGuard Interface operations */
        override fun wireguardPeers(): WireguardPeerService.WithRawResponse = wireguardPeers

        /** Regions for wireless services */
        override fun wireless(): WirelessService.WithRawResponse = wireless

        /** Wireless Blocklists operations */
        override fun wirelessBlocklistValues(): WirelessBlocklistValueService.WithRawResponse =
            wirelessBlocklistValues

        /** Wireless Blocklists operations */
        override fun wirelessBlocklists(): WirelessBlocklistService.WithRawResponse =
            wirelessBlocklists

        override fun wellKnown(): WellKnownService.WithRawResponse = wellKnown

        /** Inexplicit number orders for bulk purchasing without specifying exact numbers */
        override fun inexplicitNumberOrders(): InexplicitNumberOrderService.WithRawResponse =
            inexplicitNumberOrders

        /** Mobile phone number operations */
        override fun mobilePhoneNumbers(): MobilePhoneNumberService.WithRawResponse =
            mobilePhoneNumbers

        /** Mobile voice connection operations */
        override fun mobileVoiceConnections(): MobileVoiceConnectionService.WithRawResponse =
            mobileVoiceConnections

        override fun messaging10dlc(): Messaging10dlcService.WithRawResponse = messaging10dlc

        override fun organizations(): OrganizationService.WithRawResponse = organizations

        override fun alphanumericSenderIds(): AlphanumericSenderIdService.WithRawResponse =
            alphanumericSenderIds

        override fun messagingProfileMetrics(): MessagingProfileMetricService.WithRawResponse =
            messagingProfileMetrics

        /** Analyze voice AI sessions, costs, and event hierarchies across Telnyx products. */
        override fun sessionAnalysis(): SessionAnalysisService.WithRawResponse = sessionAnalysis

        override fun whatsapp(): WhatsappService.WithRawResponse = whatsapp

        /** Manage Whatsapp message templates */
        override fun whatsappMessageTemplates(): WhatsappMessageTemplateService.WithRawResponse =
            whatsappMessageTemplates

        override fun x402(): X402Service.WithRawResponse = x402

        /** Capture and manage voice identities as clones for use in text-to-speech synthesis. */
        override fun voiceClones(): VoiceCloneService.WithRawResponse = voiceClones

        /** Create and manage AI-generated voice designs using natural language prompts. */
        override fun voiceDesigns(): VoiceDesignService.WithRawResponse = voiceDesigns

        /** Traffic Policy Profiles operations */
        override fun trafficPolicyProfiles(): TrafficPolicyProfileService.WithRawResponse =
            trafficPolicyProfiles

        /** Manage the legal-entity record that owns your DIRs and phone numbers. */
        override fun enterprises(): EnterpriseService.WithRawResponse = enterprises

        override fun reputation(): ReputationService.WithRawResponse = reputation

        /** Accept and review the Branded Calling and Phone Number Reputation terms of service. */
        override fun termsOfService(): TermsOfServiceService.WithRawResponse = termsOfService

        /**
         * Manage pronunciation dictionaries for text-to-speech synthesis. Dictionaries contain
         * alias items (text replacement) and phoneme items (IPA pronunciation notation) that
         * control how specific words are spoken.
         */
        override fun pronunciationDicts(): PronunciationDictService.WithRawResponse =
            pronunciationDicts

        /** UAC connection operations */
        override fun uacConnections(): UacConnectionService.WithRawResponse = uacConnections

        /** Retrieve raw Voice SDK call report stats payloads for WebRTC call troubleshooting. */
        override fun voiceSdkCallReports(): VoiceSdkCallReportService.WithRawResponse =
            voiceSdkCallReports

        /**
         * Static reference values the API accepts: call reasons, document types, rejection types.
         */
        override fun callReasons(): CallReasonService.WithRawResponse = callReasons

        override fun dir(): DirService.WithRawResponse = dir

        /**
         * Trademark or impersonation claims filed against your DIR. Customers may contest a claim
         * with supporting evidence.
         */
        override fun infringementClaims(): InfringementClaimService.WithRawResponse =
            infringementClaims

        /** Recipient suppression records (`/v2/email_blocks`). */
        override fun emailBlocks(): EmailBlockService.WithRawResponse = emailBlocks

        override fun emailDomains(): EmailDomainService.WithRawResponse = emailDomains

        /** Retrieve account-level email events and event statistics. */
        override fun emailEvents(): EmailEventService.WithRawResponse = emailEvents

        /**
         * Create and manage agent inboxes, retrieve inbound messages and threads, and reply to or
         * forward messages.
         */
        override fun emailInboxes(): EmailInboxService.WithRawResponse = emailInboxes

        /**
         * Send and manage email messages. Legacy `/v2/emails` routes are aliases for these
         * endpoints.
         */
        override fun emailMessages(): EmailMessageService.WithRawResponse = emailMessages

        /** Create, list, retrieve, update, delete, and render Liquid email templates. */
        override fun emailTemplates(): EmailTemplateService.WithRawResponse = emailTemplates

        /**
         * Account-wide conversation threads across every inbox, for agents operating many inboxes
         * at once.
         */
        override fun emailThreads(): EmailThreadService.WithRawResponse = emailThreads

        /** Named groups and group-scoped suppressions. */
        override fun emailUnsubscribeGroups(): EmailUnsubscribeGroupService.WithRawResponse =
            emailUnsubscribeGroups

        /** Validate email addresses synchronously or in asynchronous batches. */
        override fun emailValidations(): EmailValidationService.WithRawResponse = emailValidations

        override fun pricing(): PricingService.WithRawResponse = pricing

        override fun webSearch(): WebSearchService.WithRawResponse = webSearch

        override fun meetingSessions(): MeetingSessionService.WithRawResponse = meetingSessions

        override fun externalRequirements(): ExternalRequirementService.WithRawResponse =
            externalRequirements

        /** Inspect Stateful Actor types */
        override fun compute(): ComputeService.WithRawResponse = compute

        /**
         * Noise suppression engines that can be selected when configuring noise suppression on
         * voice connections.
         */
        override fun noiseSuppressionEngines(): NoiseSuppressionEngineService.WithRawResponse =
            noiseSuppressionEngines

        /**
         * Agentic (bot) signup for Telnyx accounts. An AI agent solves a reverse-CAPTCHA challenge
         * designed to be easy for LLMs and hard for humans, registers an account, and signs in by
         * consuming a magic link emailed to the account owner. All endpoints are public and
         * unauthenticated; signup endpoints are additionally gated by the freemium feature flags
         * and per-country availability.
         */
        override fun botChallenge(): BotChallengeService.WithRawResponse = botChallenge

        /**
         * Agentic (bot) signup for Telnyx accounts. An AI agent solves a reverse-CAPTCHA challenge
         * designed to be easy for LLMs and hard for humans, registers an account, and signs in by
         * consuming a magic link emailed to the account owner. All endpoints are public and
         * unauthenticated; signup endpoints are additionally gated by the freemium feature flags
         * and per-country availability.
         */
        override fun botSessions(): BotSessionService.WithRawResponse = botSessions

        /**
         * Agentic (bot) signup for Telnyx accounts. An AI agent solves a reverse-CAPTCHA challenge
         * designed to be easy for LLMs and hard for humans, registers an account, and signs in by
         * consuming a magic link emailed to the account owner. All endpoints are public and
         * unauthenticated; signup endpoints are additionally gated by the freemium feature flags
         * and per-country availability.
         */
        override fun botSignup(): BotSignupService.WithRawResponse = botSignup

        /**
         * Machine payment (MPP) account-credit operations. Fund your Telnyx account
         * programmatically from a machine or agent using the Machine Payment Protocol, an HTTP-402
         * flow settled via Stripe or Tempo.
         */
        override fun machinePayments(): MachinePaymentService.WithRawResponse = machinePayments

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
        override fun spendLimits(): SpendLimitService.WithRawResponse = spendLimits

        override fun llmTokenGateway(): LlmTokenGatewayService.WithRawResponse = llmTokenGateway

        /** UAC connection operations */
        override fun sipRegistrationStatus(): SipRegistrationStatusService.WithRawResponse =
            sipRegistrationStatus

        /** Call information */
        override fun dialMetrics(): DialMetricService.WithRawResponse = dialMetrics

        /** Tailscale Subnet Router operations */
        override fun tailscaleSubnetRouters(): TailscaleSubnetRouterService.WithRawResponse =
            tailscaleSubnetRouters

        /** Download screenshots and other artifacts. */
        override fun artifactDownloads(): ArtifactDownloadService.WithRawResponse =
            artifactDownloads

        override fun email(): EmailService.WithRawResponse = email

        /** Routes on a Network that send a CIDR to a next hop, such as a tunnel. */
        override fun networkRoutes(): NetworkRouteService.WithRawResponse = networkRoutes

        /** Generic payment connector configuration. */
        override fun payConnectors(): PayConnectorService.WithRawResponse = payConnectors

        /** Tunnels connect a Network to hosts behind a tunnel process within the user's network. */
        override fun tunnels(): TunnelService.WithRawResponse = tunnels

        /** Read and update the authenticated user's profile and data locality. */
        override fun userProfile(): UserProfileService.WithRawResponse = userProfile

        override fun agentGateways(): AgentGatewayService.WithRawResponse = agentGateways

        /** Connect calendars and manage automatic meeting joins. */
        override fun calendarConnections(): CalendarConnectionService.WithRawResponse =
            calendarConnections

        override fun meetingBot(): MeetingBotService.WithRawResponse = meetingBot

        /** DNS servers resolve private names and forward queries through a Network. */
        override fun dnsServers(): DnsServerService.WithRawResponse = dnsServers

        override fun iam(): IamService.WithRawResponse = iam

        /**
         * Register and manage speech-to-text (STT) engines you publish, and find the public engines
         * other organizations published, so an AI Assistant, TeXML, Call Control or a WebSocket
         * session can transcribe with one, using your own key for it, instead of a
         * Telnyx-integrated vendor.
         */
        override fun sttIntegrations(): SttIntegrationService.WithRawResponse = sttIntegrations

        /** Detect the Telnyx text-to-speech watermark in audio. */
        override fun audioWatermarkDetections(): AudioWatermarkDetectionService.WithRawResponse =
            audioWatermarkDetections

        /** Push and import events, and their signed webhook delivery. */
        override fun agentRepos(): AgentRepoService.WithRawResponse = agentRepos

        /** Manage the customer-owned Google Meet and Teams accounts that signed-in bots join as. */
        override fun meetingBotLoginGroups(): MeetingBotLoginGroupService.WithRawResponse =
            meetingBotLoginGroups

        /**
         * Store reusable reference recordings and clone them with any voice clone provider and
         * model.
         */
        override fun voiceSamples(): VoiceSampleService.WithRawResponse = voiceSamples
    }
}
