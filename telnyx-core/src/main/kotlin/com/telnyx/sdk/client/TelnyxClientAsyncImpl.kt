// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.client

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.getPackageVersion
import com.telnyx.sdk.services.async.AccessIpAddressServiceAsync
import com.telnyx.sdk.services.async.AccessIpAddressServiceAsyncImpl
import com.telnyx.sdk.services.async.AccessIpRangeServiceAsync
import com.telnyx.sdk.services.async.AccessIpRangeServiceAsyncImpl
import com.telnyx.sdk.services.async.ActionServiceAsync
import com.telnyx.sdk.services.async.ActionServiceAsyncImpl
import com.telnyx.sdk.services.async.AddressServiceAsync
import com.telnyx.sdk.services.async.AddressServiceAsyncImpl
import com.telnyx.sdk.services.async.AdvancedOrderServiceAsync
import com.telnyx.sdk.services.async.AdvancedOrderServiceAsyncImpl
import com.telnyx.sdk.services.async.AgentGatewayServiceAsync
import com.telnyx.sdk.services.async.AgentGatewayServiceAsyncImpl
import com.telnyx.sdk.services.async.AgentRepoServiceAsync
import com.telnyx.sdk.services.async.AgentRepoServiceAsyncImpl
import com.telnyx.sdk.services.async.AiServiceAsync
import com.telnyx.sdk.services.async.AiServiceAsyncImpl
import com.telnyx.sdk.services.async.AlphanumericSenderIdServiceAsync
import com.telnyx.sdk.services.async.AlphanumericSenderIdServiceAsyncImpl
import com.telnyx.sdk.services.async.ArtifactDownloadServiceAsync
import com.telnyx.sdk.services.async.ArtifactDownloadServiceAsyncImpl
import com.telnyx.sdk.services.async.AudioWatermarkDetectionServiceAsync
import com.telnyx.sdk.services.async.AudioWatermarkDetectionServiceAsyncImpl
import com.telnyx.sdk.services.async.AuditEventServiceAsync
import com.telnyx.sdk.services.async.AuditEventServiceAsyncImpl
import com.telnyx.sdk.services.async.AuthenticationProviderServiceAsync
import com.telnyx.sdk.services.async.AuthenticationProviderServiceAsyncImpl
import com.telnyx.sdk.services.async.AvailablePhoneNumberBlockServiceAsync
import com.telnyx.sdk.services.async.AvailablePhoneNumberBlockServiceAsyncImpl
import com.telnyx.sdk.services.async.AvailablePhoneNumberServiceAsync
import com.telnyx.sdk.services.async.AvailablePhoneNumberServiceAsyncImpl
import com.telnyx.sdk.services.async.BalanceServiceAsync
import com.telnyx.sdk.services.async.BalanceServiceAsyncImpl
import com.telnyx.sdk.services.async.BillingGroupServiceAsync
import com.telnyx.sdk.services.async.BillingGroupServiceAsyncImpl
import com.telnyx.sdk.services.async.BotChallengeServiceAsync
import com.telnyx.sdk.services.async.BotChallengeServiceAsyncImpl
import com.telnyx.sdk.services.async.BotSessionServiceAsync
import com.telnyx.sdk.services.async.BotSessionServiceAsyncImpl
import com.telnyx.sdk.services.async.BotSignupServiceAsync
import com.telnyx.sdk.services.async.BotSignupServiceAsyncImpl
import com.telnyx.sdk.services.async.BrowserSessionServiceAsync
import com.telnyx.sdk.services.async.BrowserSessionServiceAsyncImpl
import com.telnyx.sdk.services.async.BulkSimCardActionServiceAsync
import com.telnyx.sdk.services.async.BulkSimCardActionServiceAsyncImpl
import com.telnyx.sdk.services.async.BundlePricingServiceAsync
import com.telnyx.sdk.services.async.BundlePricingServiceAsyncImpl
import com.telnyx.sdk.services.async.CalendarConnectionServiceAsync
import com.telnyx.sdk.services.async.CalendarConnectionServiceAsyncImpl
import com.telnyx.sdk.services.async.CallControlApplicationServiceAsync
import com.telnyx.sdk.services.async.CallControlApplicationServiceAsyncImpl
import com.telnyx.sdk.services.async.CallEventServiceAsync
import com.telnyx.sdk.services.async.CallEventServiceAsyncImpl
import com.telnyx.sdk.services.async.CallReasonServiceAsync
import com.telnyx.sdk.services.async.CallReasonServiceAsyncImpl
import com.telnyx.sdk.services.async.CallServiceAsync
import com.telnyx.sdk.services.async.CallServiceAsyncImpl
import com.telnyx.sdk.services.async.ChannelZoneServiceAsync
import com.telnyx.sdk.services.async.ChannelZoneServiceAsyncImpl
import com.telnyx.sdk.services.async.ChargesBreakdownServiceAsync
import com.telnyx.sdk.services.async.ChargesBreakdownServiceAsyncImpl
import com.telnyx.sdk.services.async.ChargesSummaryServiceAsync
import com.telnyx.sdk.services.async.ChargesSummaryServiceAsyncImpl
import com.telnyx.sdk.services.async.CommentServiceAsync
import com.telnyx.sdk.services.async.CommentServiceAsyncImpl
import com.telnyx.sdk.services.async.ComputeServiceAsync
import com.telnyx.sdk.services.async.ComputeServiceAsyncImpl
import com.telnyx.sdk.services.async.ConferenceServiceAsync
import com.telnyx.sdk.services.async.ConferenceServiceAsyncImpl
import com.telnyx.sdk.services.async.ConnectionServiceAsync
import com.telnyx.sdk.services.async.ConnectionServiceAsyncImpl
import com.telnyx.sdk.services.async.CountryCoverageServiceAsync
import com.telnyx.sdk.services.async.CountryCoverageServiceAsyncImpl
import com.telnyx.sdk.services.async.CredentialConnectionServiceAsync
import com.telnyx.sdk.services.async.CredentialConnectionServiceAsyncImpl
import com.telnyx.sdk.services.async.CustomStorageCredentialServiceAsync
import com.telnyx.sdk.services.async.CustomStorageCredentialServiceAsyncImpl
import com.telnyx.sdk.services.async.CustomerServiceRecordServiceAsync
import com.telnyx.sdk.services.async.CustomerServiceRecordServiceAsyncImpl
import com.telnyx.sdk.services.async.DetailRecordServiceAsync
import com.telnyx.sdk.services.async.DetailRecordServiceAsyncImpl
import com.telnyx.sdk.services.async.DialMetricServiceAsync
import com.telnyx.sdk.services.async.DialMetricServiceAsyncImpl
import com.telnyx.sdk.services.async.DialogflowConnectionServiceAsync
import com.telnyx.sdk.services.async.DialogflowConnectionServiceAsyncImpl
import com.telnyx.sdk.services.async.DirServiceAsync
import com.telnyx.sdk.services.async.DirServiceAsyncImpl
import com.telnyx.sdk.services.async.DnsServerServiceAsync
import com.telnyx.sdk.services.async.DnsServerServiceAsyncImpl
import com.telnyx.sdk.services.async.DocumentLinkServiceAsync
import com.telnyx.sdk.services.async.DocumentLinkServiceAsyncImpl
import com.telnyx.sdk.services.async.DocumentServiceAsync
import com.telnyx.sdk.services.async.DocumentServiceAsyncImpl
import com.telnyx.sdk.services.async.DynamicEmergencyAddressServiceAsync
import com.telnyx.sdk.services.async.DynamicEmergencyAddressServiceAsyncImpl
import com.telnyx.sdk.services.async.DynamicEmergencyEndpointServiceAsync
import com.telnyx.sdk.services.async.DynamicEmergencyEndpointServiceAsyncImpl
import com.telnyx.sdk.services.async.EmailBlockServiceAsync
import com.telnyx.sdk.services.async.EmailBlockServiceAsyncImpl
import com.telnyx.sdk.services.async.EmailDomainServiceAsync
import com.telnyx.sdk.services.async.EmailDomainServiceAsyncImpl
import com.telnyx.sdk.services.async.EmailEventServiceAsync
import com.telnyx.sdk.services.async.EmailEventServiceAsyncImpl
import com.telnyx.sdk.services.async.EmailInboxServiceAsync
import com.telnyx.sdk.services.async.EmailInboxServiceAsyncImpl
import com.telnyx.sdk.services.async.EmailMessageServiceAsync
import com.telnyx.sdk.services.async.EmailMessageServiceAsyncImpl
import com.telnyx.sdk.services.async.EmailServiceAsync
import com.telnyx.sdk.services.async.EmailServiceAsyncImpl
import com.telnyx.sdk.services.async.EmailTemplateServiceAsync
import com.telnyx.sdk.services.async.EmailTemplateServiceAsyncImpl
import com.telnyx.sdk.services.async.EmailThreadServiceAsync
import com.telnyx.sdk.services.async.EmailThreadServiceAsyncImpl
import com.telnyx.sdk.services.async.EmailUnsubscribeGroupServiceAsync
import com.telnyx.sdk.services.async.EmailUnsubscribeGroupServiceAsyncImpl
import com.telnyx.sdk.services.async.EmailValidationServiceAsync
import com.telnyx.sdk.services.async.EmailValidationServiceAsyncImpl
import com.telnyx.sdk.services.async.EnterpriseServiceAsync
import com.telnyx.sdk.services.async.EnterpriseServiceAsyncImpl
import com.telnyx.sdk.services.async.ExternalConnectionServiceAsync
import com.telnyx.sdk.services.async.ExternalConnectionServiceAsyncImpl
import com.telnyx.sdk.services.async.ExternalRequirementServiceAsync
import com.telnyx.sdk.services.async.ExternalRequirementServiceAsyncImpl
import com.telnyx.sdk.services.async.FaxApplicationServiceAsync
import com.telnyx.sdk.services.async.FaxApplicationServiceAsyncImpl
import com.telnyx.sdk.services.async.FaxServiceAsync
import com.telnyx.sdk.services.async.FaxServiceAsyncImpl
import com.telnyx.sdk.services.async.FqdnConnectionServiceAsync
import com.telnyx.sdk.services.async.FqdnConnectionServiceAsyncImpl
import com.telnyx.sdk.services.async.FqdnServiceAsync
import com.telnyx.sdk.services.async.FqdnServiceAsyncImpl
import com.telnyx.sdk.services.async.GlobalIpAllowedPortServiceAsync
import com.telnyx.sdk.services.async.GlobalIpAllowedPortServiceAsyncImpl
import com.telnyx.sdk.services.async.GlobalIpAssignmentServiceAsync
import com.telnyx.sdk.services.async.GlobalIpAssignmentServiceAsyncImpl
import com.telnyx.sdk.services.async.GlobalIpAssignmentsUsageServiceAsync
import com.telnyx.sdk.services.async.GlobalIpAssignmentsUsageServiceAsyncImpl
import com.telnyx.sdk.services.async.GlobalIpHealthCheckServiceAsync
import com.telnyx.sdk.services.async.GlobalIpHealthCheckServiceAsyncImpl
import com.telnyx.sdk.services.async.GlobalIpHealthCheckTypeServiceAsync
import com.telnyx.sdk.services.async.GlobalIpHealthCheckTypeServiceAsyncImpl
import com.telnyx.sdk.services.async.GlobalIpLatencyServiceAsync
import com.telnyx.sdk.services.async.GlobalIpLatencyServiceAsyncImpl
import com.telnyx.sdk.services.async.GlobalIpProtocolServiceAsync
import com.telnyx.sdk.services.async.GlobalIpProtocolServiceAsyncImpl
import com.telnyx.sdk.services.async.GlobalIpServiceAsync
import com.telnyx.sdk.services.async.GlobalIpServiceAsyncImpl
import com.telnyx.sdk.services.async.IamServiceAsync
import com.telnyx.sdk.services.async.IamServiceAsyncImpl
import com.telnyx.sdk.services.async.InboundChannelServiceAsync
import com.telnyx.sdk.services.async.InboundChannelServiceAsyncImpl
import com.telnyx.sdk.services.async.InexplicitNumberOrderServiceAsync
import com.telnyx.sdk.services.async.InexplicitNumberOrderServiceAsyncImpl
import com.telnyx.sdk.services.async.InfringementClaimServiceAsync
import com.telnyx.sdk.services.async.InfringementClaimServiceAsyncImpl
import com.telnyx.sdk.services.async.IntegrationSecretServiceAsync
import com.telnyx.sdk.services.async.IntegrationSecretServiceAsyncImpl
import com.telnyx.sdk.services.async.InventoryCoverageServiceAsync
import com.telnyx.sdk.services.async.InventoryCoverageServiceAsyncImpl
import com.telnyx.sdk.services.async.InvoiceServiceAsync
import com.telnyx.sdk.services.async.InvoiceServiceAsyncImpl
import com.telnyx.sdk.services.async.IpConnectionServiceAsync
import com.telnyx.sdk.services.async.IpConnectionServiceAsyncImpl
import com.telnyx.sdk.services.async.IpServiceAsync
import com.telnyx.sdk.services.async.IpServiceAsyncImpl
import com.telnyx.sdk.services.async.LedgerBillingGroupReportServiceAsync
import com.telnyx.sdk.services.async.LedgerBillingGroupReportServiceAsyncImpl
import com.telnyx.sdk.services.async.LegacyServiceAsync
import com.telnyx.sdk.services.async.LegacyServiceAsyncImpl
import com.telnyx.sdk.services.async.ListServiceAsync
import com.telnyx.sdk.services.async.ListServiceAsyncImpl
import com.telnyx.sdk.services.async.LlmTokenGatewayServiceAsync
import com.telnyx.sdk.services.async.LlmTokenGatewayServiceAsyncImpl
import com.telnyx.sdk.services.async.MachinePaymentServiceAsync
import com.telnyx.sdk.services.async.MachinePaymentServiceAsyncImpl
import com.telnyx.sdk.services.async.ManagedAccountServiceAsync
import com.telnyx.sdk.services.async.ManagedAccountServiceAsyncImpl
import com.telnyx.sdk.services.async.MediaServiceAsync
import com.telnyx.sdk.services.async.MediaServiceAsyncImpl
import com.telnyx.sdk.services.async.MeetingBotLoginGroupServiceAsync
import com.telnyx.sdk.services.async.MeetingBotLoginGroupServiceAsyncImpl
import com.telnyx.sdk.services.async.MeetingBotServiceAsync
import com.telnyx.sdk.services.async.MeetingBotServiceAsyncImpl
import com.telnyx.sdk.services.async.MeetingSessionServiceAsync
import com.telnyx.sdk.services.async.MeetingSessionServiceAsyncImpl
import com.telnyx.sdk.services.async.MessageServiceAsync
import com.telnyx.sdk.services.async.MessageServiceAsyncImpl
import com.telnyx.sdk.services.async.Messaging10dlcServiceAsync
import com.telnyx.sdk.services.async.Messaging10dlcServiceAsyncImpl
import com.telnyx.sdk.services.async.MessagingHostedNumberOrderServiceAsync
import com.telnyx.sdk.services.async.MessagingHostedNumberOrderServiceAsyncImpl
import com.telnyx.sdk.services.async.MessagingHostedNumberServiceAsync
import com.telnyx.sdk.services.async.MessagingHostedNumberServiceAsyncImpl
import com.telnyx.sdk.services.async.MessagingNumbersBulkUpdateServiceAsync
import com.telnyx.sdk.services.async.MessagingNumbersBulkUpdateServiceAsyncImpl
import com.telnyx.sdk.services.async.MessagingOptoutServiceAsync
import com.telnyx.sdk.services.async.MessagingOptoutServiceAsyncImpl
import com.telnyx.sdk.services.async.MessagingProfileMetricServiceAsync
import com.telnyx.sdk.services.async.MessagingProfileMetricServiceAsyncImpl
import com.telnyx.sdk.services.async.MessagingProfileServiceAsync
import com.telnyx.sdk.services.async.MessagingProfileServiceAsyncImpl
import com.telnyx.sdk.services.async.MessagingServiceAsync
import com.telnyx.sdk.services.async.MessagingServiceAsyncImpl
import com.telnyx.sdk.services.async.MessagingTollfreeServiceAsync
import com.telnyx.sdk.services.async.MessagingTollfreeServiceAsyncImpl
import com.telnyx.sdk.services.async.MessagingUrlDomainServiceAsync
import com.telnyx.sdk.services.async.MessagingUrlDomainServiceAsyncImpl
import com.telnyx.sdk.services.async.MobileNetworkOperatorServiceAsync
import com.telnyx.sdk.services.async.MobileNetworkOperatorServiceAsyncImpl
import com.telnyx.sdk.services.async.MobilePhoneNumberServiceAsync
import com.telnyx.sdk.services.async.MobilePhoneNumberServiceAsyncImpl
import com.telnyx.sdk.services.async.MobilePushCredentialServiceAsync
import com.telnyx.sdk.services.async.MobilePushCredentialServiceAsyncImpl
import com.telnyx.sdk.services.async.MobileVoiceConnectionServiceAsync
import com.telnyx.sdk.services.async.MobileVoiceConnectionServiceAsyncImpl
import com.telnyx.sdk.services.async.NetworkCoverageServiceAsync
import com.telnyx.sdk.services.async.NetworkCoverageServiceAsyncImpl
import com.telnyx.sdk.services.async.NetworkRouteServiceAsync
import com.telnyx.sdk.services.async.NetworkRouteServiceAsyncImpl
import com.telnyx.sdk.services.async.NetworkServiceAsync
import com.telnyx.sdk.services.async.NetworkServiceAsyncImpl
import com.telnyx.sdk.services.async.NoiseSuppressionEngineServiceAsync
import com.telnyx.sdk.services.async.NoiseSuppressionEngineServiceAsyncImpl
import com.telnyx.sdk.services.async.NotificationChannelServiceAsync
import com.telnyx.sdk.services.async.NotificationChannelServiceAsyncImpl
import com.telnyx.sdk.services.async.NotificationEventConditionServiceAsync
import com.telnyx.sdk.services.async.NotificationEventConditionServiceAsyncImpl
import com.telnyx.sdk.services.async.NotificationEventServiceAsync
import com.telnyx.sdk.services.async.NotificationEventServiceAsyncImpl
import com.telnyx.sdk.services.async.NotificationProfileServiceAsync
import com.telnyx.sdk.services.async.NotificationProfileServiceAsyncImpl
import com.telnyx.sdk.services.async.NotificationSettingServiceAsync
import com.telnyx.sdk.services.async.NotificationSettingServiceAsyncImpl
import com.telnyx.sdk.services.async.NumberBlockOrderServiceAsync
import com.telnyx.sdk.services.async.NumberBlockOrderServiceAsyncImpl
import com.telnyx.sdk.services.async.NumberLookupServiceAsync
import com.telnyx.sdk.services.async.NumberLookupServiceAsyncImpl
import com.telnyx.sdk.services.async.NumberOrderPhoneNumberServiceAsync
import com.telnyx.sdk.services.async.NumberOrderPhoneNumberServiceAsyncImpl
import com.telnyx.sdk.services.async.NumberOrderServiceAsync
import com.telnyx.sdk.services.async.NumberOrderServiceAsyncImpl
import com.telnyx.sdk.services.async.NumberReservationServiceAsync
import com.telnyx.sdk.services.async.NumberReservationServiceAsyncImpl
import com.telnyx.sdk.services.async.NumbersFeatureServiceAsync
import com.telnyx.sdk.services.async.NumbersFeatureServiceAsyncImpl
import com.telnyx.sdk.services.async.OAuthClientServiceAsync
import com.telnyx.sdk.services.async.OAuthClientServiceAsyncImpl
import com.telnyx.sdk.services.async.OAuthGrantServiceAsync
import com.telnyx.sdk.services.async.OAuthGrantServiceAsyncImpl
import com.telnyx.sdk.services.async.OAuthServiceAsync
import com.telnyx.sdk.services.async.OAuthServiceAsyncImpl
import com.telnyx.sdk.services.async.OperatorConnectServiceAsync
import com.telnyx.sdk.services.async.OperatorConnectServiceAsyncImpl
import com.telnyx.sdk.services.async.OrganizationServiceAsync
import com.telnyx.sdk.services.async.OrganizationServiceAsyncImpl
import com.telnyx.sdk.services.async.OtaUpdateServiceAsync
import com.telnyx.sdk.services.async.OtaUpdateServiceAsyncImpl
import com.telnyx.sdk.services.async.OutboundVoiceProfileServiceAsync
import com.telnyx.sdk.services.async.OutboundVoiceProfileServiceAsyncImpl
import com.telnyx.sdk.services.async.PayConnectorServiceAsync
import com.telnyx.sdk.services.async.PayConnectorServiceAsyncImpl
import com.telnyx.sdk.services.async.PaymentServiceAsync
import com.telnyx.sdk.services.async.PaymentServiceAsyncImpl
import com.telnyx.sdk.services.async.PhoneNumberBlockServiceAsync
import com.telnyx.sdk.services.async.PhoneNumberBlockServiceAsyncImpl
import com.telnyx.sdk.services.async.PhoneNumberServiceAsync
import com.telnyx.sdk.services.async.PhoneNumberServiceAsyncImpl
import com.telnyx.sdk.services.async.PhoneNumbersRegulatoryRequirementServiceAsync
import com.telnyx.sdk.services.async.PhoneNumbersRegulatoryRequirementServiceAsyncImpl
import com.telnyx.sdk.services.async.PortabilityCheckServiceAsync
import com.telnyx.sdk.services.async.PortabilityCheckServiceAsyncImpl
import com.telnyx.sdk.services.async.PortingOrderServiceAsync
import com.telnyx.sdk.services.async.PortingOrderServiceAsyncImpl
import com.telnyx.sdk.services.async.PortingPhoneNumberServiceAsync
import com.telnyx.sdk.services.async.PortingPhoneNumberServiceAsyncImpl
import com.telnyx.sdk.services.async.PortingServiceAsync
import com.telnyx.sdk.services.async.PortingServiceAsyncImpl
import com.telnyx.sdk.services.async.PortoutServiceAsync
import com.telnyx.sdk.services.async.PortoutServiceAsyncImpl
import com.telnyx.sdk.services.async.PricingServiceAsync
import com.telnyx.sdk.services.async.PricingServiceAsyncImpl
import com.telnyx.sdk.services.async.PrivateWirelessGatewayServiceAsync
import com.telnyx.sdk.services.async.PrivateWirelessGatewayServiceAsyncImpl
import com.telnyx.sdk.services.async.PronunciationDictServiceAsync
import com.telnyx.sdk.services.async.PronunciationDictServiceAsyncImpl
import com.telnyx.sdk.services.async.PublicInternetGatewayServiceAsync
import com.telnyx.sdk.services.async.PublicInternetGatewayServiceAsyncImpl
import com.telnyx.sdk.services.async.QueueServiceAsync
import com.telnyx.sdk.services.async.QueueServiceAsyncImpl
import com.telnyx.sdk.services.async.RcServiceAsync
import com.telnyx.sdk.services.async.RcServiceAsyncImpl
import com.telnyx.sdk.services.async.RecordingServiceAsync
import com.telnyx.sdk.services.async.RecordingServiceAsyncImpl
import com.telnyx.sdk.services.async.RecordingTranscriptionServiceAsync
import com.telnyx.sdk.services.async.RecordingTranscriptionServiceAsyncImpl
import com.telnyx.sdk.services.async.RegionServiceAsync
import com.telnyx.sdk.services.async.RegionServiceAsyncImpl
import com.telnyx.sdk.services.async.RegulatoryRequirementServiceAsync
import com.telnyx.sdk.services.async.RegulatoryRequirementServiceAsyncImpl
import com.telnyx.sdk.services.async.ReportServiceAsync
import com.telnyx.sdk.services.async.ReportServiceAsyncImpl
import com.telnyx.sdk.services.async.ReputationServiceAsync
import com.telnyx.sdk.services.async.ReputationServiceAsyncImpl
import com.telnyx.sdk.services.async.RequirementGroupServiceAsync
import com.telnyx.sdk.services.async.RequirementGroupServiceAsyncImpl
import com.telnyx.sdk.services.async.RequirementServiceAsync
import com.telnyx.sdk.services.async.RequirementServiceAsyncImpl
import com.telnyx.sdk.services.async.RequirementTypeServiceAsync
import com.telnyx.sdk.services.async.RequirementTypeServiceAsyncImpl
import com.telnyx.sdk.services.async.RoomCompositionServiceAsync
import com.telnyx.sdk.services.async.RoomCompositionServiceAsyncImpl
import com.telnyx.sdk.services.async.RoomParticipantServiceAsync
import com.telnyx.sdk.services.async.RoomParticipantServiceAsyncImpl
import com.telnyx.sdk.services.async.RoomRecordingServiceAsync
import com.telnyx.sdk.services.async.RoomRecordingServiceAsyncImpl
import com.telnyx.sdk.services.async.RoomServiceAsync
import com.telnyx.sdk.services.async.RoomServiceAsyncImpl
import com.telnyx.sdk.services.async.SessionAnalysisServiceAsync
import com.telnyx.sdk.services.async.SessionAnalysisServiceAsyncImpl
import com.telnyx.sdk.services.async.SetiServiceAsync
import com.telnyx.sdk.services.async.SetiServiceAsyncImpl
import com.telnyx.sdk.services.async.ShortCodeServiceAsync
import com.telnyx.sdk.services.async.ShortCodeServiceAsyncImpl
import com.telnyx.sdk.services.async.SimCardDataUsageNotificationServiceAsync
import com.telnyx.sdk.services.async.SimCardDataUsageNotificationServiceAsyncImpl
import com.telnyx.sdk.services.async.SimCardGroupServiceAsync
import com.telnyx.sdk.services.async.SimCardGroupServiceAsyncImpl
import com.telnyx.sdk.services.async.SimCardOrderPreviewServiceAsync
import com.telnyx.sdk.services.async.SimCardOrderPreviewServiceAsyncImpl
import com.telnyx.sdk.services.async.SimCardOrderServiceAsync
import com.telnyx.sdk.services.async.SimCardOrderServiceAsyncImpl
import com.telnyx.sdk.services.async.SimCardServiceAsync
import com.telnyx.sdk.services.async.SimCardServiceAsyncImpl
import com.telnyx.sdk.services.async.SipRegistrationStatusServiceAsync
import com.telnyx.sdk.services.async.SipRegistrationStatusServiceAsyncImpl
import com.telnyx.sdk.services.async.SiprecConnectorServiceAsync
import com.telnyx.sdk.services.async.SiprecConnectorServiceAsyncImpl
import com.telnyx.sdk.services.async.SpeechToTextServiceAsync
import com.telnyx.sdk.services.async.SpeechToTextServiceAsyncImpl
import com.telnyx.sdk.services.async.SpendLimitServiceAsync
import com.telnyx.sdk.services.async.SpendLimitServiceAsyncImpl
import com.telnyx.sdk.services.async.StorageServiceAsync
import com.telnyx.sdk.services.async.StorageServiceAsyncImpl
import com.telnyx.sdk.services.async.SttIntegrationServiceAsync
import com.telnyx.sdk.services.async.SttIntegrationServiceAsyncImpl
import com.telnyx.sdk.services.async.SubNumberOrderServiceAsync
import com.telnyx.sdk.services.async.SubNumberOrderServiceAsyncImpl
import com.telnyx.sdk.services.async.SubNumberOrdersReportServiceAsync
import com.telnyx.sdk.services.async.SubNumberOrdersReportServiceAsyncImpl
import com.telnyx.sdk.services.async.TailscaleSubnetRouterServiceAsync
import com.telnyx.sdk.services.async.TailscaleSubnetRouterServiceAsyncImpl
import com.telnyx.sdk.services.async.TelephonyCredentialServiceAsync
import com.telnyx.sdk.services.async.TelephonyCredentialServiceAsyncImpl
import com.telnyx.sdk.services.async.TermsOfServiceServiceAsync
import com.telnyx.sdk.services.async.TermsOfServiceServiceAsyncImpl
import com.telnyx.sdk.services.async.TexmlApplicationServiceAsync
import com.telnyx.sdk.services.async.TexmlApplicationServiceAsyncImpl
import com.telnyx.sdk.services.async.TexmlServiceAsync
import com.telnyx.sdk.services.async.TexmlServiceAsyncImpl
import com.telnyx.sdk.services.async.TextToSpeechServiceAsync
import com.telnyx.sdk.services.async.TextToSpeechServiceAsyncImpl
import com.telnyx.sdk.services.async.TrafficPolicyProfileServiceAsync
import com.telnyx.sdk.services.async.TrafficPolicyProfileServiceAsyncImpl
import com.telnyx.sdk.services.async.TunnelServiceAsync
import com.telnyx.sdk.services.async.TunnelServiceAsyncImpl
import com.telnyx.sdk.services.async.UacConnectionServiceAsync
import com.telnyx.sdk.services.async.UacConnectionServiceAsyncImpl
import com.telnyx.sdk.services.async.UsageReportServiceAsync
import com.telnyx.sdk.services.async.UsageReportServiceAsyncImpl
import com.telnyx.sdk.services.async.UserAddressServiceAsync
import com.telnyx.sdk.services.async.UserAddressServiceAsyncImpl
import com.telnyx.sdk.services.async.UserProfileServiceAsync
import com.telnyx.sdk.services.async.UserProfileServiceAsyncImpl
import com.telnyx.sdk.services.async.UserTagServiceAsync
import com.telnyx.sdk.services.async.UserTagServiceAsyncImpl
import com.telnyx.sdk.services.async.VerificationServiceAsync
import com.telnyx.sdk.services.async.VerificationServiceAsyncImpl
import com.telnyx.sdk.services.async.VerifiedNumberServiceAsync
import com.telnyx.sdk.services.async.VerifiedNumberServiceAsyncImpl
import com.telnyx.sdk.services.async.VerifyProfileServiceAsync
import com.telnyx.sdk.services.async.VerifyProfileServiceAsyncImpl
import com.telnyx.sdk.services.async.VirtualCrossConnectServiceAsync
import com.telnyx.sdk.services.async.VirtualCrossConnectServiceAsyncImpl
import com.telnyx.sdk.services.async.VirtualCrossConnectsCoverageServiceAsync
import com.telnyx.sdk.services.async.VirtualCrossConnectsCoverageServiceAsyncImpl
import com.telnyx.sdk.services.async.VoiceCloneServiceAsync
import com.telnyx.sdk.services.async.VoiceCloneServiceAsyncImpl
import com.telnyx.sdk.services.async.VoiceDesignServiceAsync
import com.telnyx.sdk.services.async.VoiceDesignServiceAsyncImpl
import com.telnyx.sdk.services.async.VoiceSampleServiceAsync
import com.telnyx.sdk.services.async.VoiceSampleServiceAsyncImpl
import com.telnyx.sdk.services.async.VoiceSdkCallReportServiceAsync
import com.telnyx.sdk.services.async.VoiceSdkCallReportServiceAsyncImpl
import com.telnyx.sdk.services.async.WebSearchServiceAsync
import com.telnyx.sdk.services.async.WebSearchServiceAsyncImpl
import com.telnyx.sdk.services.async.WebhookDeliveryServiceAsync
import com.telnyx.sdk.services.async.WebhookDeliveryServiceAsyncImpl
import com.telnyx.sdk.services.async.WebhookServiceAsync
import com.telnyx.sdk.services.async.WebhookServiceAsyncImpl
import com.telnyx.sdk.services.async.WellKnownServiceAsync
import com.telnyx.sdk.services.async.WellKnownServiceAsyncImpl
import com.telnyx.sdk.services.async.WhatsappMessageTemplateServiceAsync
import com.telnyx.sdk.services.async.WhatsappMessageTemplateServiceAsyncImpl
import com.telnyx.sdk.services.async.WhatsappServiceAsync
import com.telnyx.sdk.services.async.WhatsappServiceAsyncImpl
import com.telnyx.sdk.services.async.WireguardInterfaceServiceAsync
import com.telnyx.sdk.services.async.WireguardInterfaceServiceAsyncImpl
import com.telnyx.sdk.services.async.WireguardPeerServiceAsync
import com.telnyx.sdk.services.async.WireguardPeerServiceAsyncImpl
import com.telnyx.sdk.services.async.WirelessBlocklistServiceAsync
import com.telnyx.sdk.services.async.WirelessBlocklistServiceAsyncImpl
import com.telnyx.sdk.services.async.WirelessBlocklistValueServiceAsync
import com.telnyx.sdk.services.async.WirelessBlocklistValueServiceAsyncImpl
import com.telnyx.sdk.services.async.WirelessServiceAsync
import com.telnyx.sdk.services.async.WirelessServiceAsyncImpl
import com.telnyx.sdk.services.async.X402ServiceAsync
import com.telnyx.sdk.services.async.X402ServiceAsyncImpl
import java.util.function.Consumer

class TelnyxClientAsyncImpl(private val clientOptions: ClientOptions) : TelnyxClientAsync {

    private val clientOptionsWithUserAgent =
        if (clientOptions.headers.names().contains("User-Agent")) clientOptions
        else
            clientOptions
                .toBuilder()
                .putHeader("User-Agent", "${javaClass.simpleName}/Java ${getPackageVersion()}")
                .build()

    // Pass the original clientOptions so that this client sets its own User-Agent.
    private val sync: TelnyxClient by lazy { TelnyxClientImpl(clientOptions) }

    private val withRawResponse: TelnyxClientAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val services = java.util.concurrent.ConcurrentHashMap<Class<*>, Any>()

    private inline fun <reified T : Any> service(create: () -> T): T {
        val key = T::class.java
        services[key]?.let {
            return key.cast(it)
        }
        synchronized(services) {
            val value = services[key] ?: create().also { services[key] = it }
            return key.cast(value)
        }
    }

    private val browserSessions: BrowserSessionServiceAsync
        get() = service { BrowserSessionServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val legacy: LegacyServiceAsync
        get() = service { LegacyServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val oauth: OAuthServiceAsync
        get() = service { OAuthServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val oauthClients: OAuthClientServiceAsync
        get() = service { OAuthClientServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val oauthGrants: OAuthGrantServiceAsync
        get() = service { OAuthGrantServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val webhooks: WebhookServiceAsync
        get() = service { WebhookServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val accessIpAddress: AccessIpAddressServiceAsync
        get() = service { AccessIpAddressServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val accessIpRanges: AccessIpRangeServiceAsync
        get() = service { AccessIpRangeServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val actions: ActionServiceAsync
        get() = service { ActionServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val addresses: AddressServiceAsync
        get() = service { AddressServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val advancedOrders: AdvancedOrderServiceAsync
        get() = service { AdvancedOrderServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val ai: AiServiceAsync
        get() = service { AiServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val auditEvents: AuditEventServiceAsync
        get() = service { AuditEventServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val authenticationProviders: AuthenticationProviderServiceAsync
        get() = service { AuthenticationProviderServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val availablePhoneNumberBlocks: AvailablePhoneNumberBlockServiceAsync
        get() = service { AvailablePhoneNumberBlockServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val availablePhoneNumbers: AvailablePhoneNumberServiceAsync
        get() = service { AvailablePhoneNumberServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val balance: BalanceServiceAsync
        get() = service { BalanceServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val billingGroups: BillingGroupServiceAsync
        get() = service { BillingGroupServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val bulkSimCardActions: BulkSimCardActionServiceAsync
        get() = service { BulkSimCardActionServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val bundlePricing: BundlePricingServiceAsync
        get() = service { BundlePricingServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val callControlApplications: CallControlApplicationServiceAsync
        get() = service { CallControlApplicationServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val callEvents: CallEventServiceAsync
        get() = service { CallEventServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val calls: CallServiceAsync
        get() = service { CallServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val channelZones: ChannelZoneServiceAsync
        get() = service { ChannelZoneServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val chargesBreakdown: ChargesBreakdownServiceAsync
        get() = service { ChargesBreakdownServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val chargesSummary: ChargesSummaryServiceAsync
        get() = service { ChargesSummaryServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val comments: CommentServiceAsync
        get() = service { CommentServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val conferences: ConferenceServiceAsync
        get() = service { ConferenceServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val connections: ConnectionServiceAsync
        get() = service { ConnectionServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val countryCoverage: CountryCoverageServiceAsync
        get() = service { CountryCoverageServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val credentialConnections: CredentialConnectionServiceAsync
        get() = service { CredentialConnectionServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val customStorageCredentials: CustomStorageCredentialServiceAsync
        get() = service { CustomStorageCredentialServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val customerServiceRecords: CustomerServiceRecordServiceAsync
        get() = service { CustomerServiceRecordServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val detailRecords: DetailRecordServiceAsync
        get() = service { DetailRecordServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val dialogflowConnections: DialogflowConnectionServiceAsync
        get() = service { DialogflowConnectionServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val documentLinks: DocumentLinkServiceAsync
        get() = service { DocumentLinkServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val documents: DocumentServiceAsync
        get() = service { DocumentServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val dynamicEmergencyAddresses: DynamicEmergencyAddressServiceAsync
        get() = service { DynamicEmergencyAddressServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val dynamicEmergencyEndpoints: DynamicEmergencyEndpointServiceAsync
        get() = service { DynamicEmergencyEndpointServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val externalConnections: ExternalConnectionServiceAsync
        get() = service { ExternalConnectionServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val faxApplications: FaxApplicationServiceAsync
        get() = service { FaxApplicationServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val faxes: FaxServiceAsync
        get() = service { FaxServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val fqdnConnections: FqdnConnectionServiceAsync
        get() = service { FqdnConnectionServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val fqdns: FqdnServiceAsync
        get() = service { FqdnServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val globalIpAllowedPorts: GlobalIpAllowedPortServiceAsync
        get() = service { GlobalIpAllowedPortServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val globalIpAssignments: GlobalIpAssignmentServiceAsync
        get() = service { GlobalIpAssignmentServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val globalIpAssignmentsUsage: GlobalIpAssignmentsUsageServiceAsync
        get() = service { GlobalIpAssignmentsUsageServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val globalIpHealthCheckTypes: GlobalIpHealthCheckTypeServiceAsync
        get() = service { GlobalIpHealthCheckTypeServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val globalIpHealthChecks: GlobalIpHealthCheckServiceAsync
        get() = service { GlobalIpHealthCheckServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val globalIpLatency: GlobalIpLatencyServiceAsync
        get() = service { GlobalIpLatencyServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val globalIpProtocols: GlobalIpProtocolServiceAsync
        get() = service { GlobalIpProtocolServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val globalIps: GlobalIpServiceAsync
        get() = service { GlobalIpServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val inboundChannels: InboundChannelServiceAsync
        get() = service { InboundChannelServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val integrationSecrets: IntegrationSecretServiceAsync
        get() = service { IntegrationSecretServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val inventoryCoverage: InventoryCoverageServiceAsync
        get() = service { InventoryCoverageServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val invoices: InvoiceServiceAsync
        get() = service { InvoiceServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val ipConnections: IpConnectionServiceAsync
        get() = service { IpConnectionServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val ips: IpServiceAsync
        get() = service { IpServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val ledgerBillingGroupReports: LedgerBillingGroupReportServiceAsync
        get() = service { LedgerBillingGroupReportServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val list: ListServiceAsync
        get() = service { ListServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val managedAccounts: ManagedAccountServiceAsync
        get() = service { ManagedAccountServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val media: MediaServiceAsync
        get() = service { MediaServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val messages: MessageServiceAsync
        get() = service { MessageServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val messaging: MessagingServiceAsync
        get() = service { MessagingServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val messagingHostedNumberOrders: MessagingHostedNumberOrderServiceAsync
        get() = service { MessagingHostedNumberOrderServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val messagingHostedNumbers: MessagingHostedNumberServiceAsync
        get() = service { MessagingHostedNumberServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val messagingNumbersBulkUpdates: MessagingNumbersBulkUpdateServiceAsync
        get() = service { MessagingNumbersBulkUpdateServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val messagingOptouts: MessagingOptoutServiceAsync
        get() = service { MessagingOptoutServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val messagingProfiles: MessagingProfileServiceAsync
        get() = service { MessagingProfileServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val messagingTollfree: MessagingTollfreeServiceAsync
        get() = service { MessagingTollfreeServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val messagingUrlDomains: MessagingUrlDomainServiceAsync
        get() = service { MessagingUrlDomainServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val mobileNetworkOperators: MobileNetworkOperatorServiceAsync
        get() = service { MobileNetworkOperatorServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val mobilePushCredentials: MobilePushCredentialServiceAsync
        get() = service { MobilePushCredentialServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val networkCoverage: NetworkCoverageServiceAsync
        get() = service { NetworkCoverageServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val networks: NetworkServiceAsync
        get() = service { NetworkServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val notificationChannels: NotificationChannelServiceAsync
        get() = service { NotificationChannelServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val notificationEventConditions: NotificationEventConditionServiceAsync
        get() = service { NotificationEventConditionServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val notificationEvents: NotificationEventServiceAsync
        get() = service { NotificationEventServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val notificationProfiles: NotificationProfileServiceAsync
        get() = service { NotificationProfileServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val notificationSettings: NotificationSettingServiceAsync
        get() = service { NotificationSettingServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val numberBlockOrders: NumberBlockOrderServiceAsync
        get() = service { NumberBlockOrderServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val numberLookup: NumberLookupServiceAsync
        get() = service { NumberLookupServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val numberOrderPhoneNumbers: NumberOrderPhoneNumberServiceAsync
        get() = service { NumberOrderPhoneNumberServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val numberOrders: NumberOrderServiceAsync
        get() = service { NumberOrderServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val numberReservations: NumberReservationServiceAsync
        get() = service { NumberReservationServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val numbersFeatures: NumbersFeatureServiceAsync
        get() = service { NumbersFeatureServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val operatorConnect: OperatorConnectServiceAsync
        get() = service { OperatorConnectServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val otaUpdates: OtaUpdateServiceAsync
        get() = service { OtaUpdateServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val outboundVoiceProfiles: OutboundVoiceProfileServiceAsync
        get() = service { OutboundVoiceProfileServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val payment: PaymentServiceAsync
        get() = service { PaymentServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val phoneNumberBlocks: PhoneNumberBlockServiceAsync
        get() = service { PhoneNumberBlockServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val phoneNumbers: PhoneNumberServiceAsync
        get() = service { PhoneNumberServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val phoneNumbersRegulatoryRequirements: PhoneNumbersRegulatoryRequirementServiceAsync
        get() = service {
            PhoneNumbersRegulatoryRequirementServiceAsyncImpl(clientOptionsWithUserAgent)
        }

    private val portabilityChecks: PortabilityCheckServiceAsync
        get() = service { PortabilityCheckServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val porting: PortingServiceAsync
        get() = service { PortingServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val portingOrders: PortingOrderServiceAsync
        get() = service { PortingOrderServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val portingPhoneNumbers: PortingPhoneNumberServiceAsync
        get() = service { PortingPhoneNumberServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val portouts: PortoutServiceAsync
        get() = service { PortoutServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val privateWirelessGateways: PrivateWirelessGatewayServiceAsync
        get() = service { PrivateWirelessGatewayServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val publicInternetGateways: PublicInternetGatewayServiceAsync
        get() = service { PublicInternetGatewayServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val queues: QueueServiceAsync
        get() = service { QueueServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val rcs: RcServiceAsync
        get() = service { RcServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val recordingTranscriptions: RecordingTranscriptionServiceAsync
        get() = service { RecordingTranscriptionServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val recordings: RecordingServiceAsync
        get() = service { RecordingServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val regions: RegionServiceAsync
        get() = service { RegionServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val regulatoryRequirements: RegulatoryRequirementServiceAsync
        get() = service { RegulatoryRequirementServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val reports: ReportServiceAsync
        get() = service { ReportServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val speechToText: SpeechToTextServiceAsync
        get() = service { SpeechToTextServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val requirementGroups: RequirementGroupServiceAsync
        get() = service { RequirementGroupServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val requirementTypes: RequirementTypeServiceAsync
        get() = service { RequirementTypeServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val requirements: RequirementServiceAsync
        get() = service { RequirementServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val roomCompositions: RoomCompositionServiceAsync
        get() = service { RoomCompositionServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val roomParticipants: RoomParticipantServiceAsync
        get() = service { RoomParticipantServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val roomRecordings: RoomRecordingServiceAsync
        get() = service { RoomRecordingServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val rooms: RoomServiceAsync
        get() = service { RoomServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val seti: SetiServiceAsync
        get() = service { SetiServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val shortCodes: ShortCodeServiceAsync
        get() = service { ShortCodeServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val simCardDataUsageNotifications: SimCardDataUsageNotificationServiceAsync
        get() = service { SimCardDataUsageNotificationServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val simCardGroups: SimCardGroupServiceAsync
        get() = service { SimCardGroupServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val simCardOrderPreview: SimCardOrderPreviewServiceAsync
        get() = service { SimCardOrderPreviewServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val simCardOrders: SimCardOrderServiceAsync
        get() = service { SimCardOrderServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val simCards: SimCardServiceAsync
        get() = service { SimCardServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val siprecConnectors: SiprecConnectorServiceAsync
        get() = service { SiprecConnectorServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val storage: StorageServiceAsync
        get() = service { StorageServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val subNumberOrders: SubNumberOrderServiceAsync
        get() = service { SubNumberOrderServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val subNumberOrdersReport: SubNumberOrdersReportServiceAsync
        get() = service { SubNumberOrdersReportServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val telephonyCredentials: TelephonyCredentialServiceAsync
        get() = service { TelephonyCredentialServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val texml: TexmlServiceAsync
        get() = service { TexmlServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val texmlApplications: TexmlApplicationServiceAsync
        get() = service { TexmlApplicationServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val textToSpeech: TextToSpeechServiceAsync
        get() = service { TextToSpeechServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val usageReports: UsageReportServiceAsync
        get() = service { UsageReportServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val userAddresses: UserAddressServiceAsync
        get() = service { UserAddressServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val userTags: UserTagServiceAsync
        get() = service { UserTagServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val verifications: VerificationServiceAsync
        get() = service { VerificationServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val verifiedNumbers: VerifiedNumberServiceAsync
        get() = service { VerifiedNumberServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val verifyProfiles: VerifyProfileServiceAsync
        get() = service { VerifyProfileServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val virtualCrossConnects: VirtualCrossConnectServiceAsync
        get() = service { VirtualCrossConnectServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val virtualCrossConnectsCoverage: VirtualCrossConnectsCoverageServiceAsync
        get() = service { VirtualCrossConnectsCoverageServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val webhookDeliveries: WebhookDeliveryServiceAsync
        get() = service { WebhookDeliveryServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val wireguardInterfaces: WireguardInterfaceServiceAsync
        get() = service { WireguardInterfaceServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val wireguardPeers: WireguardPeerServiceAsync
        get() = service { WireguardPeerServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val wireless: WirelessServiceAsync
        get() = service { WirelessServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val wirelessBlocklistValues: WirelessBlocklistValueServiceAsync
        get() = service { WirelessBlocklistValueServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val wirelessBlocklists: WirelessBlocklistServiceAsync
        get() = service { WirelessBlocklistServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val wellKnown: WellKnownServiceAsync
        get() = service { WellKnownServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val inexplicitNumberOrders: InexplicitNumberOrderServiceAsync
        get() = service { InexplicitNumberOrderServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val mobilePhoneNumbers: MobilePhoneNumberServiceAsync
        get() = service { MobilePhoneNumberServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val mobileVoiceConnections: MobileVoiceConnectionServiceAsync
        get() = service { MobileVoiceConnectionServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val messaging10dlc: Messaging10dlcServiceAsync
        get() = service { Messaging10dlcServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val organizations: OrganizationServiceAsync
        get() = service { OrganizationServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val alphanumericSenderIds: AlphanumericSenderIdServiceAsync
        get() = service { AlphanumericSenderIdServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val messagingProfileMetrics: MessagingProfileMetricServiceAsync
        get() = service { MessagingProfileMetricServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val sessionAnalysis: SessionAnalysisServiceAsync
        get() = service { SessionAnalysisServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val whatsapp: WhatsappServiceAsync
        get() = service { WhatsappServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val whatsappMessageTemplates: WhatsappMessageTemplateServiceAsync
        get() = service { WhatsappMessageTemplateServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val x402: X402ServiceAsync
        get() = service { X402ServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val voiceClones: VoiceCloneServiceAsync
        get() = service { VoiceCloneServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val voiceDesigns: VoiceDesignServiceAsync
        get() = service { VoiceDesignServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val trafficPolicyProfiles: TrafficPolicyProfileServiceAsync
        get() = service { TrafficPolicyProfileServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val enterprises: EnterpriseServiceAsync
        get() = service { EnterpriseServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val reputation: ReputationServiceAsync
        get() = service { ReputationServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val termsOfService: TermsOfServiceServiceAsync
        get() = service { TermsOfServiceServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val pronunciationDicts: PronunciationDictServiceAsync
        get() = service { PronunciationDictServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val uacConnections: UacConnectionServiceAsync
        get() = service { UacConnectionServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val voiceSdkCallReports: VoiceSdkCallReportServiceAsync
        get() = service { VoiceSdkCallReportServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val callReasons: CallReasonServiceAsync
        get() = service { CallReasonServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val dir: DirServiceAsync
        get() = service { DirServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val infringementClaims: InfringementClaimServiceAsync
        get() = service { InfringementClaimServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val emailBlocks: EmailBlockServiceAsync
        get() = service { EmailBlockServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val emailDomains: EmailDomainServiceAsync
        get() = service { EmailDomainServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val emailEvents: EmailEventServiceAsync
        get() = service { EmailEventServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val emailInboxes: EmailInboxServiceAsync
        get() = service { EmailInboxServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val emailMessages: EmailMessageServiceAsync
        get() = service { EmailMessageServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val emailTemplates: EmailTemplateServiceAsync
        get() = service { EmailTemplateServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val emailThreads: EmailThreadServiceAsync
        get() = service { EmailThreadServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val emailUnsubscribeGroups: EmailUnsubscribeGroupServiceAsync
        get() = service { EmailUnsubscribeGroupServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val emailValidations: EmailValidationServiceAsync
        get() = service { EmailValidationServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val pricing: PricingServiceAsync
        get() = service { PricingServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val webSearch: WebSearchServiceAsync
        get() = service { WebSearchServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val meetingSessions: MeetingSessionServiceAsync
        get() = service { MeetingSessionServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val externalRequirements: ExternalRequirementServiceAsync
        get() = service { ExternalRequirementServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val compute: ComputeServiceAsync
        get() = service { ComputeServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val noiseSuppressionEngines: NoiseSuppressionEngineServiceAsync
        get() = service { NoiseSuppressionEngineServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val botChallenge: BotChallengeServiceAsync
        get() = service { BotChallengeServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val botSessions: BotSessionServiceAsync
        get() = service { BotSessionServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val botSignup: BotSignupServiceAsync
        get() = service { BotSignupServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val machinePayments: MachinePaymentServiceAsync
        get() = service { MachinePaymentServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val spendLimits: SpendLimitServiceAsync
        get() = service { SpendLimitServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val llmTokenGateway: LlmTokenGatewayServiceAsync
        get() = service { LlmTokenGatewayServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val sipRegistrationStatus: SipRegistrationStatusServiceAsync
        get() = service { SipRegistrationStatusServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val dialMetrics: DialMetricServiceAsync
        get() = service { DialMetricServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val tailscaleSubnetRouters: TailscaleSubnetRouterServiceAsync
        get() = service { TailscaleSubnetRouterServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val artifactDownloads: ArtifactDownloadServiceAsync
        get() = service { ArtifactDownloadServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val email: EmailServiceAsync
        get() = service { EmailServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val networkRoutes: NetworkRouteServiceAsync
        get() = service { NetworkRouteServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val payConnectors: PayConnectorServiceAsync
        get() = service { PayConnectorServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val tunnels: TunnelServiceAsync
        get() = service { TunnelServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val userProfile: UserProfileServiceAsync
        get() = service { UserProfileServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val agentGateways: AgentGatewayServiceAsync
        get() = service { AgentGatewayServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val calendarConnections: CalendarConnectionServiceAsync
        get() = service { CalendarConnectionServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val meetingBot: MeetingBotServiceAsync
        get() = service { MeetingBotServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val dnsServers: DnsServerServiceAsync
        get() = service { DnsServerServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val iam: IamServiceAsync
        get() = service { IamServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val sttIntegrations: SttIntegrationServiceAsync
        get() = service { SttIntegrationServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val audioWatermarkDetections: AudioWatermarkDetectionServiceAsync
        get() = service { AudioWatermarkDetectionServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val agentRepos: AgentRepoServiceAsync
        get() = service { AgentRepoServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val meetingBotLoginGroups: MeetingBotLoginGroupServiceAsync
        get() = service { MeetingBotLoginGroupServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val voiceSamples: VoiceSampleServiceAsync
        get() = service { VoiceSampleServiceAsyncImpl(clientOptionsWithUserAgent) }

    override fun sync(): TelnyxClient = sync

    override fun withRawResponse(): TelnyxClientAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): TelnyxClientAsync =
        TelnyxClientAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun browserSessions(): BrowserSessionServiceAsync = browserSessions

    override fun legacy(): LegacyServiceAsync = legacy

    override fun oauth(): OAuthServiceAsync = oauth

    override fun oauthClients(): OAuthClientServiceAsync = oauthClients

    override fun oauthGrants(): OAuthGrantServiceAsync = oauthGrants

    override fun webhooks(): WebhookServiceAsync = webhooks

    /** IP Address Operations */
    override fun accessIpAddress(): AccessIpAddressServiceAsync = accessIpAddress

    /** IP Range Operations */
    override fun accessIpRanges(): AccessIpRangeServiceAsync = accessIpRanges

    override fun actions(): ActionServiceAsync = actions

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
    override fun addresses(): AddressServiceAsync = addresses

    override fun advancedOrders(): AdvancedOrderServiceAsync = advancedOrders

    override fun ai(): AiServiceAsync = ai

    /** Audit log operations. */
    override fun auditEvents(): AuditEventServiceAsync = auditEvents

    override fun authenticationProviders(): AuthenticationProviderServiceAsync =
        authenticationProviders

    /** Number search */
    override fun availablePhoneNumberBlocks(): AvailablePhoneNumberBlockServiceAsync =
        availablePhoneNumberBlocks

    /** Number search */
    override fun availablePhoneNumbers(): AvailablePhoneNumberServiceAsync = availablePhoneNumbers

    /** Billing operations */
    override fun balance(): BalanceServiceAsync = balance

    /** Billing groups operations */
    override fun billingGroups(): BillingGroupServiceAsync = billingGroups

    /** View SIM card actions, their progress and timestamps using the SIM Card Actions API */
    override fun bulkSimCardActions(): BulkSimCardActionServiceAsync = bulkSimCardActions

    override fun bundlePricing(): BundlePricingServiceAsync = bundlePricing

    /** Call Control applications operations */
    override fun callControlApplications(): CallControlApplicationServiceAsync =
        callControlApplications

    /** Call Control debugging */
    override fun callEvents(): CallEventServiceAsync = callEvents

    override fun calls(): CallServiceAsync = calls

    /** Voice Channels */
    override fun channelZones(): ChannelZoneServiceAsync = channelZones

    override fun chargesBreakdown(): ChargesBreakdownServiceAsync = chargesBreakdown

    override fun chargesSummary(): ChargesSummaryServiceAsync = chargesSummary

    /** Number orders */
    override fun comments(): CommentServiceAsync = comments

    /** Conference command operations */
    override fun conferences(): ConferenceServiceAsync = conferences

    override fun connections(): ConnectionServiceAsync = connections

    /** Country Coverage */
    override fun countryCoverage(): CountryCoverageServiceAsync = countryCoverage

    /** Credential connection operations */
    override fun credentialConnections(): CredentialConnectionServiceAsync = credentialConnections

    /** Call Recordings operations. */
    override fun customStorageCredentials(): CustomStorageCredentialServiceAsync =
        customStorageCredentials

    /** Customer Service Record operations */
    override fun customerServiceRecords(): CustomerServiceRecordServiceAsync =
        customerServiceRecords

    /** Detail Records operations */
    override fun detailRecords(): DetailRecordServiceAsync = detailRecords

    /** Dialogflow Connection Operations. */
    override fun dialogflowConnections(): DialogflowConnectionServiceAsync = dialogflowConnections

    /** Documents */
    override fun documentLinks(): DocumentLinkServiceAsync = documentLinks

    /** Documents */
    override fun documents(): DocumentServiceAsync = documents

    /** Dynamic emergency address operations */
    override fun dynamicEmergencyAddresses(): DynamicEmergencyAddressServiceAsync =
        dynamicEmergencyAddresses

    /** Dynamic Emergency Endpoints */
    override fun dynamicEmergencyEndpoints(): DynamicEmergencyEndpointServiceAsync =
        dynamicEmergencyEndpoints

    /** External Connections operations */
    override fun externalConnections(): ExternalConnectionServiceAsync = externalConnections

    /** Fax Applications operations */
    override fun faxApplications(): FaxApplicationServiceAsync = faxApplications

    /** Programmable fax command operations */
    override fun faxes(): FaxServiceAsync = faxes

    /** FQDN connection operations */
    override fun fqdnConnections(): FqdnConnectionServiceAsync = fqdnConnections

    /** FQDN operations */
    override fun fqdns(): FqdnServiceAsync = fqdns

    /** Global IPs */
    override fun globalIpAllowedPorts(): GlobalIpAllowedPortServiceAsync = globalIpAllowedPorts

    /** Global IPs */
    override fun globalIpAssignments(): GlobalIpAssignmentServiceAsync = globalIpAssignments

    /** Global IPs */
    override fun globalIpAssignmentsUsage(): GlobalIpAssignmentsUsageServiceAsync =
        globalIpAssignmentsUsage

    /** Global IPs */
    override fun globalIpHealthCheckTypes(): GlobalIpHealthCheckTypeServiceAsync =
        globalIpHealthCheckTypes

    /** Global IPs */
    override fun globalIpHealthChecks(): GlobalIpHealthCheckServiceAsync = globalIpHealthChecks

    /** Global IPs */
    override fun globalIpLatency(): GlobalIpLatencyServiceAsync = globalIpLatency

    /** Global IPs */
    override fun globalIpProtocols(): GlobalIpProtocolServiceAsync = globalIpProtocols

    /** Global IPs */
    override fun globalIps(): GlobalIpServiceAsync = globalIps

    /** Voice Channels */
    override fun inboundChannels(): InboundChannelServiceAsync = inboundChannels

    /** Store and retrieve integration secrets */
    override fun integrationSecrets(): IntegrationSecretServiceAsync = integrationSecrets

    /** Inventory Level */
    override fun inventoryCoverage(): InventoryCoverageServiceAsync = inventoryCoverage

    override fun invoices(): InvoiceServiceAsync = invoices

    /** IP connection operations */
    override fun ipConnections(): IpConnectionServiceAsync = ipConnections

    /** IP operations */
    override fun ips(): IpServiceAsync = ips

    /** Ledger billing reports */
    override fun ledgerBillingGroupReports(): LedgerBillingGroupReportServiceAsync =
        ledgerBillingGroupReports

    /** Voice Channels */
    override fun list(): ListServiceAsync = list

    /** Managed Accounts operations */
    override fun managedAccounts(): ManagedAccountServiceAsync = managedAccounts

    /** Media Storage operations */
    override fun media(): MediaServiceAsync = media

    override fun messages(): MessageServiceAsync = messages

    override fun messaging(): MessagingServiceAsync = messaging

    /** Manage your messaging hosted numbers */
    override fun messagingHostedNumberOrders(): MessagingHostedNumberOrderServiceAsync =
        messagingHostedNumberOrders

    override fun messagingHostedNumbers(): MessagingHostedNumberServiceAsync =
        messagingHostedNumbers

    /** Configure your phone numbers */
    override fun messagingNumbersBulkUpdates(): MessagingNumbersBulkUpdateServiceAsync =
        messagingNumbersBulkUpdates

    /** Opt-Out Management */
    override fun messagingOptouts(): MessagingOptoutServiceAsync = messagingOptouts

    override fun messagingProfiles(): MessagingProfileServiceAsync = messagingProfiles

    override fun messagingTollfree(): MessagingTollfreeServiceAsync = messagingTollfree

    /** Messaging URL Domains */
    override fun messagingUrlDomains(): MessagingUrlDomainServiceAsync = messagingUrlDomains

    /** Mobile network operators operations */
    override fun mobileNetworkOperators(): MobileNetworkOperatorServiceAsync =
        mobileNetworkOperators

    /** Mobile push credential management */
    override fun mobilePushCredentials(): MobilePushCredentialServiceAsync = mobilePushCredentials

    override fun networkCoverage(): NetworkCoverageServiceAsync = networkCoverage

    /** Network operations */
    override fun networks(): NetworkServiceAsync = networks

    /** Notification settings operations */
    override fun notificationChannels(): NotificationChannelServiceAsync = notificationChannels

    /** Notification settings operations */
    override fun notificationEventConditions(): NotificationEventConditionServiceAsync =
        notificationEventConditions

    /** Notification settings operations */
    override fun notificationEvents(): NotificationEventServiceAsync = notificationEvents

    /** Notification settings operations */
    override fun notificationProfiles(): NotificationProfileServiceAsync = notificationProfiles

    /** Notification settings operations */
    override fun notificationSettings(): NotificationSettingServiceAsync = notificationSettings

    override fun numberBlockOrders(): NumberBlockOrderServiceAsync = numberBlockOrders

    /** Look up phone number data */
    override fun numberLookup(): NumberLookupServiceAsync = numberLookup

    override fun numberOrderPhoneNumbers(): NumberOrderPhoneNumberServiceAsync =
        numberOrderPhoneNumbers

    /** Number orders */
    override fun numberOrders(): NumberOrderServiceAsync = numberOrders

    /** Number reservations */
    override fun numberReservations(): NumberReservationServiceAsync = numberReservations

    override fun numbersFeatures(): NumbersFeatureServiceAsync = numbersFeatures

    override fun operatorConnect(): OperatorConnectServiceAsync = operatorConnect

    /** OTA updates operations */
    override fun otaUpdates(): OtaUpdateServiceAsync = otaUpdates

    /** Outbound voice profiles operations */
    override fun outboundVoiceProfiles(): OutboundVoiceProfileServiceAsync = outboundVoiceProfiles

    /** Operations for managing stored payment transactions. */
    override fun payment(): PaymentServiceAsync = payment

    override fun phoneNumberBlocks(): PhoneNumberBlockServiceAsync = phoneNumberBlocks

    /** Configure your phone numbers */
    override fun phoneNumbers(): PhoneNumberServiceAsync = phoneNumbers

    /** Regulatory Requirements */
    override fun phoneNumbersRegulatoryRequirements():
        PhoneNumbersRegulatoryRequirementServiceAsync = phoneNumbersRegulatoryRequirements

    /** Determining portability of phone numbers */
    override fun portabilityChecks(): PortabilityCheckServiceAsync = portabilityChecks

    /** Endpoints related to porting orders management. */
    override fun porting(): PortingServiceAsync = porting

    /** Endpoints related to porting orders management. */
    override fun portingOrders(): PortingOrderServiceAsync = portingOrders

    /** Endpoints related to porting orders management. */
    override fun portingPhoneNumbers(): PortingPhoneNumberServiceAsync = portingPhoneNumbers

    /** Number portout operations */
    override fun portouts(): PortoutServiceAsync = portouts

    /** Private Wireless Gateways operations */
    override fun privateWirelessGateways(): PrivateWirelessGatewayServiceAsync =
        privateWirelessGateways

    /** Public Internet Gateway operations */
    override fun publicInternetGateways(): PublicInternetGatewayServiceAsync =
        publicInternetGateways

    /** Queue commands operations */
    override fun queues(): QueueServiceAsync = queues

    override fun rcs(): RcServiceAsync = rcs

    /** Call Recordings operations. */
    override fun recordingTranscriptions(): RecordingTranscriptionServiceAsync =
        recordingTranscriptions

    /** Call Recordings operations. */
    override fun recordings(): RecordingServiceAsync = recordings

    /** Regions */
    override fun regions(): RegionServiceAsync = regions

    /** Regulatory Requirements */
    override fun regulatoryRequirements(): RegulatoryRequirementServiceAsync =
        regulatoryRequirements

    override fun reports(): ReportServiceAsync = reports

    override fun speechToText(): SpeechToTextServiceAsync = speechToText

    /** Requirement Groups */
    override fun requirementGroups(): RequirementGroupServiceAsync = requirementGroups

    /** Types of requirements for international numbers and porting orders */
    override fun requirementTypes(): RequirementTypeServiceAsync = requirementTypes

    /** Requirements for international numbers and porting orders */
    override fun requirements(): RequirementServiceAsync = requirements

    /** Rooms Compositions operations. */
    override fun roomCompositions(): RoomCompositionServiceAsync = roomCompositions

    /** Rooms Participants operations. */
    override fun roomParticipants(): RoomParticipantServiceAsync = roomParticipants

    /** Rooms Recordings operations. */
    override fun roomRecordings(): RoomRecordingServiceAsync = roomRecordings

    /** Rooms operations. */
    override fun rooms(): RoomServiceAsync = rooms

    /** Observability into Telnyx platform stability and performance. */
    override fun seti(): SetiServiceAsync = seti

    /** Short codes */
    override fun shortCodes(): ShortCodeServiceAsync = shortCodes

    /** SIM Cards operations */
    override fun simCardDataUsageNotifications(): SimCardDataUsageNotificationServiceAsync =
        simCardDataUsageNotifications

    /** SIM Card Groups operations */
    override fun simCardGroups(): SimCardGroupServiceAsync = simCardGroups

    /** SIM Card Orders operations */
    override fun simCardOrderPreview(): SimCardOrderPreviewServiceAsync = simCardOrderPreview

    /** SIM Card Orders operations */
    override fun simCardOrders(): SimCardOrderServiceAsync = simCardOrders

    /** SIM Cards operations */
    override fun simCards(): SimCardServiceAsync = simCards

    /** SIPREC connectors configuration. */
    override fun siprecConnectors(): SiprecConnectorServiceAsync = siprecConnectors

    /** Migrate data from an external provider into Telnyx Cloud Storage */
    override fun storage(): StorageServiceAsync = storage

    override fun subNumberOrders(): SubNumberOrderServiceAsync = subNumberOrders

    /** Number orders */
    override fun subNumberOrdersReport(): SubNumberOrdersReportServiceAsync = subNumberOrdersReport

    override fun telephonyCredentials(): TelephonyCredentialServiceAsync = telephonyCredentials

    /** TeXML REST Commands */
    override fun texml(): TexmlServiceAsync = texml

    /** TeXML Applications operations */
    override fun texmlApplications(): TexmlApplicationServiceAsync = texmlApplications

    /** Text to speech streaming command operations */
    override fun textToSpeech(): TextToSpeechServiceAsync = textToSpeech

    /** Usage data reporting across Telnyx products */
    override fun usageReports(): UsageReportServiceAsync = usageReports

    /**
     * Operations for working with UserAddress records. UserAddress records are stored addresses
     * that users can use for non-emergency-calling purposes, such as for shipping addresses for
     * orders of wireless SIMs (or other physical items). They cannot be used for emergency calling
     * and are distinct from Address records, which are used on phone numbers.
     */
    override fun userAddresses(): UserAddressServiceAsync = userAddresses

    /** User-defined tags for Telnyx resources */
    override fun userTags(): UserTagServiceAsync = userTags

    /** Two factor authentication API */
    override fun verifications(): VerificationServiceAsync = verifications

    /** Verified Numbers operations */
    override fun verifiedNumbers(): VerifiedNumberServiceAsync = verifiedNumbers

    /** Two factor authentication API */
    override fun verifyProfiles(): VerifyProfileServiceAsync = verifyProfiles

    /** Virtual Cross Connect operations */
    override fun virtualCrossConnects(): VirtualCrossConnectServiceAsync = virtualCrossConnects

    /** Virtual Cross Connect operations */
    override fun virtualCrossConnectsCoverage(): VirtualCrossConnectsCoverageServiceAsync =
        virtualCrossConnectsCoverage

    /** Webhooks operations */
    override fun webhookDeliveries(): WebhookDeliveryServiceAsync = webhookDeliveries

    /** WireGuard Interface operations */
    override fun wireguardInterfaces(): WireguardInterfaceServiceAsync = wireguardInterfaces

    /** WireGuard Interface operations */
    override fun wireguardPeers(): WireguardPeerServiceAsync = wireguardPeers

    /** Regions for wireless services */
    override fun wireless(): WirelessServiceAsync = wireless

    /** Wireless Blocklists operations */
    override fun wirelessBlocklistValues(): WirelessBlocklistValueServiceAsync =
        wirelessBlocklistValues

    /** Wireless Blocklists operations */
    override fun wirelessBlocklists(): WirelessBlocklistServiceAsync = wirelessBlocklists

    override fun wellKnown(): WellKnownServiceAsync = wellKnown

    /** Inexplicit number orders for bulk purchasing without specifying exact numbers */
    override fun inexplicitNumberOrders(): InexplicitNumberOrderServiceAsync =
        inexplicitNumberOrders

    /** Mobile phone number operations */
    override fun mobilePhoneNumbers(): MobilePhoneNumberServiceAsync = mobilePhoneNumbers

    /** Mobile voice connection operations */
    override fun mobileVoiceConnections(): MobileVoiceConnectionServiceAsync =
        mobileVoiceConnections

    override fun messaging10dlc(): Messaging10dlcServiceAsync = messaging10dlc

    override fun organizations(): OrganizationServiceAsync = organizations

    override fun alphanumericSenderIds(): AlphanumericSenderIdServiceAsync = alphanumericSenderIds

    override fun messagingProfileMetrics(): MessagingProfileMetricServiceAsync =
        messagingProfileMetrics

    /** Analyze voice AI sessions, costs, and event hierarchies across Telnyx products. */
    override fun sessionAnalysis(): SessionAnalysisServiceAsync = sessionAnalysis

    override fun whatsapp(): WhatsappServiceAsync = whatsapp

    /** Manage Whatsapp message templates */
    override fun whatsappMessageTemplates(): WhatsappMessageTemplateServiceAsync =
        whatsappMessageTemplates

    override fun x402(): X402ServiceAsync = x402

    /** Capture and manage voice identities as clones for use in text-to-speech synthesis. */
    override fun voiceClones(): VoiceCloneServiceAsync = voiceClones

    /** Create and manage AI-generated voice designs using natural language prompts. */
    override fun voiceDesigns(): VoiceDesignServiceAsync = voiceDesigns

    /** Traffic Policy Profiles operations */
    override fun trafficPolicyProfiles(): TrafficPolicyProfileServiceAsync = trafficPolicyProfiles

    /** Manage the legal-entity record that owns your DIRs and phone numbers. */
    override fun enterprises(): EnterpriseServiceAsync = enterprises

    override fun reputation(): ReputationServiceAsync = reputation

    /** Accept and review the Branded Calling and Phone Number Reputation terms of service. */
    override fun termsOfService(): TermsOfServiceServiceAsync = termsOfService

    /**
     * Manage pronunciation dictionaries for text-to-speech synthesis. Dictionaries contain alias
     * items (text replacement) and phoneme items (IPA pronunciation notation) that control how
     * specific words are spoken.
     */
    override fun pronunciationDicts(): PronunciationDictServiceAsync = pronunciationDicts

    /** UAC connection operations */
    override fun uacConnections(): UacConnectionServiceAsync = uacConnections

    /** Retrieve raw Voice SDK call report stats payloads for WebRTC call troubleshooting. */
    override fun voiceSdkCallReports(): VoiceSdkCallReportServiceAsync = voiceSdkCallReports

    /** Static reference values the API accepts: call reasons, document types, rejection types. */
    override fun callReasons(): CallReasonServiceAsync = callReasons

    override fun dir(): DirServiceAsync = dir

    /**
     * Trademark or impersonation claims filed against your DIR. Customers may contest a claim with
     * supporting evidence.
     */
    override fun infringementClaims(): InfringementClaimServiceAsync = infringementClaims

    /** Recipient suppression records (`/v2/email_blocks`). */
    override fun emailBlocks(): EmailBlockServiceAsync = emailBlocks

    override fun emailDomains(): EmailDomainServiceAsync = emailDomains

    /** Retrieve account-level email events and event statistics. */
    override fun emailEvents(): EmailEventServiceAsync = emailEvents

    /**
     * Create and manage agent inboxes, retrieve inbound messages and threads, and reply to or
     * forward messages.
     */
    override fun emailInboxes(): EmailInboxServiceAsync = emailInboxes

    /**
     * Send and manage email messages. Legacy `/v2/emails` routes are aliases for these endpoints.
     */
    override fun emailMessages(): EmailMessageServiceAsync = emailMessages

    /** Create, list, retrieve, update, delete, and render Liquid email templates. */
    override fun emailTemplates(): EmailTemplateServiceAsync = emailTemplates

    /**
     * Account-wide conversation threads across every inbox, for agents operating many inboxes at
     * once.
     */
    override fun emailThreads(): EmailThreadServiceAsync = emailThreads

    /** Named groups and group-scoped suppressions. */
    override fun emailUnsubscribeGroups(): EmailUnsubscribeGroupServiceAsync =
        emailUnsubscribeGroups

    /** Validate email addresses synchronously or in asynchronous batches. */
    override fun emailValidations(): EmailValidationServiceAsync = emailValidations

    override fun pricing(): PricingServiceAsync = pricing

    override fun webSearch(): WebSearchServiceAsync = webSearch

    override fun meetingSessions(): MeetingSessionServiceAsync = meetingSessions

    override fun externalRequirements(): ExternalRequirementServiceAsync = externalRequirements

    /** Inspect Stateful Actor types */
    override fun compute(): ComputeServiceAsync = compute

    /**
     * Noise suppression engines that can be selected when configuring noise suppression on voice
     * connections.
     */
    override fun noiseSuppressionEngines(): NoiseSuppressionEngineServiceAsync =
        noiseSuppressionEngines

    /**
     * Agentic (bot) signup for Telnyx accounts. An AI agent solves a reverse-CAPTCHA challenge
     * designed to be easy for LLMs and hard for humans, registers an account, and signs in by
     * consuming a magic link emailed to the account owner. All endpoints are public and
     * unauthenticated; signup endpoints are additionally gated by the freemium feature flags and
     * per-country availability.
     */
    override fun botChallenge(): BotChallengeServiceAsync = botChallenge

    /**
     * Agentic (bot) signup for Telnyx accounts. An AI agent solves a reverse-CAPTCHA challenge
     * designed to be easy for LLMs and hard for humans, registers an account, and signs in by
     * consuming a magic link emailed to the account owner. All endpoints are public and
     * unauthenticated; signup endpoints are additionally gated by the freemium feature flags and
     * per-country availability.
     */
    override fun botSessions(): BotSessionServiceAsync = botSessions

    /**
     * Agentic (bot) signup for Telnyx accounts. An AI agent solves a reverse-CAPTCHA challenge
     * designed to be easy for LLMs and hard for humans, registers an account, and signs in by
     * consuming a magic link emailed to the account owner. All endpoints are public and
     * unauthenticated; signup endpoints are additionally gated by the freemium feature flags and
     * per-country availability.
     */
    override fun botSignup(): BotSignupServiceAsync = botSignup

    /**
     * Machine payment (MPP) account-credit operations. Fund your Telnyx account programmatically
     * from a machine or agent using the Machine Payment Protocol, an HTTP-402 flow settled via
     * Stripe or Tempo.
     */
    override fun machinePayments(): MachinePaymentServiceAsync = machinePayments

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
    override fun spendLimits(): SpendLimitServiceAsync = spendLimits

    override fun llmTokenGateway(): LlmTokenGatewayServiceAsync = llmTokenGateway

    /** UAC connection operations */
    override fun sipRegistrationStatus(): SipRegistrationStatusServiceAsync = sipRegistrationStatus

    /** Call information */
    override fun dialMetrics(): DialMetricServiceAsync = dialMetrics

    /** Tailscale Subnet Router operations */
    override fun tailscaleSubnetRouters(): TailscaleSubnetRouterServiceAsync =
        tailscaleSubnetRouters

    /** Download screenshots and other artifacts. */
    override fun artifactDownloads(): ArtifactDownloadServiceAsync = artifactDownloads

    override fun email(): EmailServiceAsync = email

    /** Routes on a Network that send a CIDR to a next hop, such as a tunnel. */
    override fun networkRoutes(): NetworkRouteServiceAsync = networkRoutes

    /** Generic payment connector configuration. */
    override fun payConnectors(): PayConnectorServiceAsync = payConnectors

    /** Tunnels connect a Network to hosts behind a tunnel process within the user's network. */
    override fun tunnels(): TunnelServiceAsync = tunnels

    /** Read and update the authenticated user's profile and data locality. */
    override fun userProfile(): UserProfileServiceAsync = userProfile

    override fun agentGateways(): AgentGatewayServiceAsync = agentGateways

    /** Connect calendars and manage automatic meeting joins. */
    override fun calendarConnections(): CalendarConnectionServiceAsync = calendarConnections

    override fun meetingBot(): MeetingBotServiceAsync = meetingBot

    /** DNS servers resolve private names and forward queries through a Network. */
    override fun dnsServers(): DnsServerServiceAsync = dnsServers

    override fun iam(): IamServiceAsync = iam

    /**
     * Register and manage speech-to-text (STT) engines you publish, and find the public engines
     * other organizations published, so an AI Assistant, TeXML, Call Control or a WebSocket session
     * can transcribe with one, using your own key for it, instead of a Telnyx-integrated vendor.
     */
    override fun sttIntegrations(): SttIntegrationServiceAsync = sttIntegrations

    /** Detect the Telnyx text-to-speech watermark in audio. */
    override fun audioWatermarkDetections(): AudioWatermarkDetectionServiceAsync =
        audioWatermarkDetections

    /** Push and import events, and their signed webhook delivery. */
    override fun agentRepos(): AgentRepoServiceAsync = agentRepos

    /** Manage the customer-owned Google Meet and Teams accounts that signed-in bots join as. */
    override fun meetingBotLoginGroups(): MeetingBotLoginGroupServiceAsync = meetingBotLoginGroups

    /**
     * Store reusable reference recordings and clone them with any voice clone provider and model.
     */
    override fun voiceSamples(): VoiceSampleServiceAsync = voiceSamples

    override fun close() = clientOptions.close()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        TelnyxClientAsync.WithRawResponse {

        private val services = java.util.concurrent.ConcurrentHashMap<Class<*>, Any>()

        private inline fun <reified T : Any> service(create: () -> T): T {
            val key = T::class.java
            services[key]?.let {
                return key.cast(it)
            }
            synchronized(services) {
                val value = services[key] ?: create().also { services[key] = it }
                return key.cast(value)
            }
        }

        private val browserSessions: BrowserSessionServiceAsync.WithRawResponse
            get() = service { BrowserSessionServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val legacy: LegacyServiceAsync.WithRawResponse
            get() = service { LegacyServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val oauth: OAuthServiceAsync.WithRawResponse
            get() = service { OAuthServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val oauthClients: OAuthClientServiceAsync.WithRawResponse
            get() = service { OAuthClientServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val oauthGrants: OAuthGrantServiceAsync.WithRawResponse
            get() = service { OAuthGrantServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val webhooks: WebhookServiceAsync.WithRawResponse
            get() = service { WebhookServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val accessIpAddress: AccessIpAddressServiceAsync.WithRawResponse
            get() = service { AccessIpAddressServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val accessIpRanges: AccessIpRangeServiceAsync.WithRawResponse
            get() = service { AccessIpRangeServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val actions: ActionServiceAsync.WithRawResponse
            get() = service { ActionServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val addresses: AddressServiceAsync.WithRawResponse
            get() = service { AddressServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val advancedOrders: AdvancedOrderServiceAsync.WithRawResponse
            get() = service { AdvancedOrderServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val ai: AiServiceAsync.WithRawResponse
            get() = service { AiServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val auditEvents: AuditEventServiceAsync.WithRawResponse
            get() = service { AuditEventServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val authenticationProviders: AuthenticationProviderServiceAsync.WithRawResponse
            get() = service {
                AuthenticationProviderServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val availablePhoneNumberBlocks:
            AvailablePhoneNumberBlockServiceAsync.WithRawResponse
            get() = service {
                AvailablePhoneNumberBlockServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val availablePhoneNumbers: AvailablePhoneNumberServiceAsync.WithRawResponse
            get() = service {
                AvailablePhoneNumberServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val balance: BalanceServiceAsync.WithRawResponse
            get() = service { BalanceServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val billingGroups: BillingGroupServiceAsync.WithRawResponse
            get() = service { BillingGroupServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val bulkSimCardActions: BulkSimCardActionServiceAsync.WithRawResponse
            get() = service { BulkSimCardActionServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val bundlePricing: BundlePricingServiceAsync.WithRawResponse
            get() = service { BundlePricingServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val callControlApplications: CallControlApplicationServiceAsync.WithRawResponse
            get() = service {
                CallControlApplicationServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val callEvents: CallEventServiceAsync.WithRawResponse
            get() = service { CallEventServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val calls: CallServiceAsync.WithRawResponse
            get() = service { CallServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val channelZones: ChannelZoneServiceAsync.WithRawResponse
            get() = service { ChannelZoneServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val chargesBreakdown: ChargesBreakdownServiceAsync.WithRawResponse
            get() = service { ChargesBreakdownServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val chargesSummary: ChargesSummaryServiceAsync.WithRawResponse
            get() = service { ChargesSummaryServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val comments: CommentServiceAsync.WithRawResponse
            get() = service { CommentServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val conferences: ConferenceServiceAsync.WithRawResponse
            get() = service { ConferenceServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val connections: ConnectionServiceAsync.WithRawResponse
            get() = service { ConnectionServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val countryCoverage: CountryCoverageServiceAsync.WithRawResponse
            get() = service { CountryCoverageServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val credentialConnections: CredentialConnectionServiceAsync.WithRawResponse
            get() = service {
                CredentialConnectionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val customStorageCredentials: CustomStorageCredentialServiceAsync.WithRawResponse
            get() = service {
                CustomStorageCredentialServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val customerServiceRecords: CustomerServiceRecordServiceAsync.WithRawResponse
            get() = service {
                CustomerServiceRecordServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val detailRecords: DetailRecordServiceAsync.WithRawResponse
            get() = service { DetailRecordServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val dialogflowConnections: DialogflowConnectionServiceAsync.WithRawResponse
            get() = service {
                DialogflowConnectionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val documentLinks: DocumentLinkServiceAsync.WithRawResponse
            get() = service { DocumentLinkServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val documents: DocumentServiceAsync.WithRawResponse
            get() = service { DocumentServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val dynamicEmergencyAddresses: DynamicEmergencyAddressServiceAsync.WithRawResponse
            get() = service {
                DynamicEmergencyAddressServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val dynamicEmergencyEndpoints: DynamicEmergencyEndpointServiceAsync.WithRawResponse
            get() = service {
                DynamicEmergencyEndpointServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val externalConnections: ExternalConnectionServiceAsync.WithRawResponse
            get() = service {
                ExternalConnectionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val faxApplications: FaxApplicationServiceAsync.WithRawResponse
            get() = service { FaxApplicationServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val faxes: FaxServiceAsync.WithRawResponse
            get() = service { FaxServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val fqdnConnections: FqdnConnectionServiceAsync.WithRawResponse
            get() = service { FqdnConnectionServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val fqdns: FqdnServiceAsync.WithRawResponse
            get() = service { FqdnServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val globalIpAllowedPorts: GlobalIpAllowedPortServiceAsync.WithRawResponse
            get() = service {
                GlobalIpAllowedPortServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val globalIpAssignments: GlobalIpAssignmentServiceAsync.WithRawResponse
            get() = service {
                GlobalIpAssignmentServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val globalIpAssignmentsUsage: GlobalIpAssignmentsUsageServiceAsync.WithRawResponse
            get() = service {
                GlobalIpAssignmentsUsageServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val globalIpHealthCheckTypes: GlobalIpHealthCheckTypeServiceAsync.WithRawResponse
            get() = service {
                GlobalIpHealthCheckTypeServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val globalIpHealthChecks: GlobalIpHealthCheckServiceAsync.WithRawResponse
            get() = service {
                GlobalIpHealthCheckServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val globalIpLatency: GlobalIpLatencyServiceAsync.WithRawResponse
            get() = service { GlobalIpLatencyServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val globalIpProtocols: GlobalIpProtocolServiceAsync.WithRawResponse
            get() = service { GlobalIpProtocolServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val globalIps: GlobalIpServiceAsync.WithRawResponse
            get() = service { GlobalIpServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val inboundChannels: InboundChannelServiceAsync.WithRawResponse
            get() = service { InboundChannelServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val integrationSecrets: IntegrationSecretServiceAsync.WithRawResponse
            get() = service { IntegrationSecretServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val inventoryCoverage: InventoryCoverageServiceAsync.WithRawResponse
            get() = service { InventoryCoverageServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val invoices: InvoiceServiceAsync.WithRawResponse
            get() = service { InvoiceServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val ipConnections: IpConnectionServiceAsync.WithRawResponse
            get() = service { IpConnectionServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val ips: IpServiceAsync.WithRawResponse
            get() = service { IpServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val ledgerBillingGroupReports: LedgerBillingGroupReportServiceAsync.WithRawResponse
            get() = service {
                LedgerBillingGroupReportServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val list: ListServiceAsync.WithRawResponse
            get() = service { ListServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val managedAccounts: ManagedAccountServiceAsync.WithRawResponse
            get() = service { ManagedAccountServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val media: MediaServiceAsync.WithRawResponse
            get() = service { MediaServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val messages: MessageServiceAsync.WithRawResponse
            get() = service { MessageServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val messaging: MessagingServiceAsync.WithRawResponse
            get() = service { MessagingServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val messagingHostedNumberOrders:
            MessagingHostedNumberOrderServiceAsync.WithRawResponse
            get() = service {
                MessagingHostedNumberOrderServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val messagingHostedNumbers: MessagingHostedNumberServiceAsync.WithRawResponse
            get() = service {
                MessagingHostedNumberServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val messagingNumbersBulkUpdates:
            MessagingNumbersBulkUpdateServiceAsync.WithRawResponse
            get() = service {
                MessagingNumbersBulkUpdateServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val messagingOptouts: MessagingOptoutServiceAsync.WithRawResponse
            get() = service { MessagingOptoutServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val messagingProfiles: MessagingProfileServiceAsync.WithRawResponse
            get() = service { MessagingProfileServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val messagingTollfree: MessagingTollfreeServiceAsync.WithRawResponse
            get() = service { MessagingTollfreeServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val messagingUrlDomains: MessagingUrlDomainServiceAsync.WithRawResponse
            get() = service {
                MessagingUrlDomainServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val mobileNetworkOperators: MobileNetworkOperatorServiceAsync.WithRawResponse
            get() = service {
                MobileNetworkOperatorServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val mobilePushCredentials: MobilePushCredentialServiceAsync.WithRawResponse
            get() = service {
                MobilePushCredentialServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val networkCoverage: NetworkCoverageServiceAsync.WithRawResponse
            get() = service { NetworkCoverageServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val networks: NetworkServiceAsync.WithRawResponse
            get() = service { NetworkServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val notificationChannels: NotificationChannelServiceAsync.WithRawResponse
            get() = service {
                NotificationChannelServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val notificationEventConditions:
            NotificationEventConditionServiceAsync.WithRawResponse
            get() = service {
                NotificationEventConditionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val notificationEvents: NotificationEventServiceAsync.WithRawResponse
            get() = service { NotificationEventServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val notificationProfiles: NotificationProfileServiceAsync.WithRawResponse
            get() = service {
                NotificationProfileServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val notificationSettings: NotificationSettingServiceAsync.WithRawResponse
            get() = service {
                NotificationSettingServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val numberBlockOrders: NumberBlockOrderServiceAsync.WithRawResponse
            get() = service { NumberBlockOrderServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val numberLookup: NumberLookupServiceAsync.WithRawResponse
            get() = service { NumberLookupServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val numberOrderPhoneNumbers: NumberOrderPhoneNumberServiceAsync.WithRawResponse
            get() = service {
                NumberOrderPhoneNumberServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val numberOrders: NumberOrderServiceAsync.WithRawResponse
            get() = service { NumberOrderServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val numberReservations: NumberReservationServiceAsync.WithRawResponse
            get() = service { NumberReservationServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val numbersFeatures: NumbersFeatureServiceAsync.WithRawResponse
            get() = service { NumbersFeatureServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val operatorConnect: OperatorConnectServiceAsync.WithRawResponse
            get() = service { OperatorConnectServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val otaUpdates: OtaUpdateServiceAsync.WithRawResponse
            get() = service { OtaUpdateServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val outboundVoiceProfiles: OutboundVoiceProfileServiceAsync.WithRawResponse
            get() = service {
                OutboundVoiceProfileServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val payment: PaymentServiceAsync.WithRawResponse
            get() = service { PaymentServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val phoneNumberBlocks: PhoneNumberBlockServiceAsync.WithRawResponse
            get() = service { PhoneNumberBlockServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val phoneNumbers: PhoneNumberServiceAsync.WithRawResponse
            get() = service { PhoneNumberServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val phoneNumbersRegulatoryRequirements:
            PhoneNumbersRegulatoryRequirementServiceAsync.WithRawResponse
            get() = service {
                PhoneNumbersRegulatoryRequirementServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val portabilityChecks: PortabilityCheckServiceAsync.WithRawResponse
            get() = service { PortabilityCheckServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val porting: PortingServiceAsync.WithRawResponse
            get() = service { PortingServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val portingOrders: PortingOrderServiceAsync.WithRawResponse
            get() = service { PortingOrderServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val portingPhoneNumbers: PortingPhoneNumberServiceAsync.WithRawResponse
            get() = service {
                PortingPhoneNumberServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val portouts: PortoutServiceAsync.WithRawResponse
            get() = service { PortoutServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val privateWirelessGateways: PrivateWirelessGatewayServiceAsync.WithRawResponse
            get() = service {
                PrivateWirelessGatewayServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val publicInternetGateways: PublicInternetGatewayServiceAsync.WithRawResponse
            get() = service {
                PublicInternetGatewayServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val queues: QueueServiceAsync.WithRawResponse
            get() = service { QueueServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val rcs: RcServiceAsync.WithRawResponse
            get() = service { RcServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val recordingTranscriptions: RecordingTranscriptionServiceAsync.WithRawResponse
            get() = service {
                RecordingTranscriptionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val recordings: RecordingServiceAsync.WithRawResponse
            get() = service { RecordingServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val regions: RegionServiceAsync.WithRawResponse
            get() = service { RegionServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val regulatoryRequirements: RegulatoryRequirementServiceAsync.WithRawResponse
            get() = service {
                RegulatoryRequirementServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val reports: ReportServiceAsync.WithRawResponse
            get() = service { ReportServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val speechToText: SpeechToTextServiceAsync.WithRawResponse
            get() = service { SpeechToTextServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val requirementGroups: RequirementGroupServiceAsync.WithRawResponse
            get() = service { RequirementGroupServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val requirementTypes: RequirementTypeServiceAsync.WithRawResponse
            get() = service { RequirementTypeServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val requirements: RequirementServiceAsync.WithRawResponse
            get() = service { RequirementServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val roomCompositions: RoomCompositionServiceAsync.WithRawResponse
            get() = service { RoomCompositionServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val roomParticipants: RoomParticipantServiceAsync.WithRawResponse
            get() = service { RoomParticipantServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val roomRecordings: RoomRecordingServiceAsync.WithRawResponse
            get() = service { RoomRecordingServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val rooms: RoomServiceAsync.WithRawResponse
            get() = service { RoomServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val seti: SetiServiceAsync.WithRawResponse
            get() = service { SetiServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val shortCodes: ShortCodeServiceAsync.WithRawResponse
            get() = service { ShortCodeServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val simCardDataUsageNotifications:
            SimCardDataUsageNotificationServiceAsync.WithRawResponse
            get() = service {
                SimCardDataUsageNotificationServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val simCardGroups: SimCardGroupServiceAsync.WithRawResponse
            get() = service { SimCardGroupServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val simCardOrderPreview: SimCardOrderPreviewServiceAsync.WithRawResponse
            get() = service {
                SimCardOrderPreviewServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val simCardOrders: SimCardOrderServiceAsync.WithRawResponse
            get() = service { SimCardOrderServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val simCards: SimCardServiceAsync.WithRawResponse
            get() = service { SimCardServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val siprecConnectors: SiprecConnectorServiceAsync.WithRawResponse
            get() = service { SiprecConnectorServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val storage: StorageServiceAsync.WithRawResponse
            get() = service { StorageServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val subNumberOrders: SubNumberOrderServiceAsync.WithRawResponse
            get() = service { SubNumberOrderServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val subNumberOrdersReport: SubNumberOrdersReportServiceAsync.WithRawResponse
            get() = service {
                SubNumberOrdersReportServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val telephonyCredentials: TelephonyCredentialServiceAsync.WithRawResponse
            get() = service {
                TelephonyCredentialServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val texml: TexmlServiceAsync.WithRawResponse
            get() = service { TexmlServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val texmlApplications: TexmlApplicationServiceAsync.WithRawResponse
            get() = service { TexmlApplicationServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val textToSpeech: TextToSpeechServiceAsync.WithRawResponse
            get() = service { TextToSpeechServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val usageReports: UsageReportServiceAsync.WithRawResponse
            get() = service { UsageReportServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val userAddresses: UserAddressServiceAsync.WithRawResponse
            get() = service { UserAddressServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val userTags: UserTagServiceAsync.WithRawResponse
            get() = service { UserTagServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val verifications: VerificationServiceAsync.WithRawResponse
            get() = service { VerificationServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val verifiedNumbers: VerifiedNumberServiceAsync.WithRawResponse
            get() = service { VerifiedNumberServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val verifyProfiles: VerifyProfileServiceAsync.WithRawResponse
            get() = service { VerifyProfileServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val virtualCrossConnects: VirtualCrossConnectServiceAsync.WithRawResponse
            get() = service {
                VirtualCrossConnectServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val virtualCrossConnectsCoverage:
            VirtualCrossConnectsCoverageServiceAsync.WithRawResponse
            get() = service {
                VirtualCrossConnectsCoverageServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val webhookDeliveries: WebhookDeliveryServiceAsync.WithRawResponse
            get() = service { WebhookDeliveryServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val wireguardInterfaces: WireguardInterfaceServiceAsync.WithRawResponse
            get() = service {
                WireguardInterfaceServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val wireguardPeers: WireguardPeerServiceAsync.WithRawResponse
            get() = service { WireguardPeerServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val wireless: WirelessServiceAsync.WithRawResponse
            get() = service { WirelessServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val wirelessBlocklistValues: WirelessBlocklistValueServiceAsync.WithRawResponse
            get() = service {
                WirelessBlocklistValueServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val wirelessBlocklists: WirelessBlocklistServiceAsync.WithRawResponse
            get() = service { WirelessBlocklistServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val wellKnown: WellKnownServiceAsync.WithRawResponse
            get() = service { WellKnownServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val inexplicitNumberOrders: InexplicitNumberOrderServiceAsync.WithRawResponse
            get() = service {
                InexplicitNumberOrderServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val mobilePhoneNumbers: MobilePhoneNumberServiceAsync.WithRawResponse
            get() = service { MobilePhoneNumberServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val mobileVoiceConnections: MobileVoiceConnectionServiceAsync.WithRawResponse
            get() = service {
                MobileVoiceConnectionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val messaging10dlc: Messaging10dlcServiceAsync.WithRawResponse
            get() = service { Messaging10dlcServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val organizations: OrganizationServiceAsync.WithRawResponse
            get() = service { OrganizationServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val alphanumericSenderIds: AlphanumericSenderIdServiceAsync.WithRawResponse
            get() = service {
                AlphanumericSenderIdServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val messagingProfileMetrics: MessagingProfileMetricServiceAsync.WithRawResponse
            get() = service {
                MessagingProfileMetricServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val sessionAnalysis: SessionAnalysisServiceAsync.WithRawResponse
            get() = service { SessionAnalysisServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val whatsapp: WhatsappServiceAsync.WithRawResponse
            get() = service { WhatsappServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val whatsappMessageTemplates: WhatsappMessageTemplateServiceAsync.WithRawResponse
            get() = service {
                WhatsappMessageTemplateServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val x402: X402ServiceAsync.WithRawResponse
            get() = service { X402ServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val voiceClones: VoiceCloneServiceAsync.WithRawResponse
            get() = service { VoiceCloneServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val voiceDesigns: VoiceDesignServiceAsync.WithRawResponse
            get() = service { VoiceDesignServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val trafficPolicyProfiles: TrafficPolicyProfileServiceAsync.WithRawResponse
            get() = service {
                TrafficPolicyProfileServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val enterprises: EnterpriseServiceAsync.WithRawResponse
            get() = service { EnterpriseServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val reputation: ReputationServiceAsync.WithRawResponse
            get() = service { ReputationServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val termsOfService: TermsOfServiceServiceAsync.WithRawResponse
            get() = service { TermsOfServiceServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val pronunciationDicts: PronunciationDictServiceAsync.WithRawResponse
            get() = service { PronunciationDictServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val uacConnections: UacConnectionServiceAsync.WithRawResponse
            get() = service { UacConnectionServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val voiceSdkCallReports: VoiceSdkCallReportServiceAsync.WithRawResponse
            get() = service {
                VoiceSdkCallReportServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val callReasons: CallReasonServiceAsync.WithRawResponse
            get() = service { CallReasonServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val dir: DirServiceAsync.WithRawResponse
            get() = service { DirServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val infringementClaims: InfringementClaimServiceAsync.WithRawResponse
            get() = service { InfringementClaimServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val emailBlocks: EmailBlockServiceAsync.WithRawResponse
            get() = service { EmailBlockServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val emailDomains: EmailDomainServiceAsync.WithRawResponse
            get() = service { EmailDomainServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val emailEvents: EmailEventServiceAsync.WithRawResponse
            get() = service { EmailEventServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val emailInboxes: EmailInboxServiceAsync.WithRawResponse
            get() = service { EmailInboxServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val emailMessages: EmailMessageServiceAsync.WithRawResponse
            get() = service { EmailMessageServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val emailTemplates: EmailTemplateServiceAsync.WithRawResponse
            get() = service { EmailTemplateServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val emailThreads: EmailThreadServiceAsync.WithRawResponse
            get() = service { EmailThreadServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val emailUnsubscribeGroups: EmailUnsubscribeGroupServiceAsync.WithRawResponse
            get() = service {
                EmailUnsubscribeGroupServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val emailValidations: EmailValidationServiceAsync.WithRawResponse
            get() = service { EmailValidationServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val pricing: PricingServiceAsync.WithRawResponse
            get() = service { PricingServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val webSearch: WebSearchServiceAsync.WithRawResponse
            get() = service { WebSearchServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val meetingSessions: MeetingSessionServiceAsync.WithRawResponse
            get() = service { MeetingSessionServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val externalRequirements: ExternalRequirementServiceAsync.WithRawResponse
            get() = service {
                ExternalRequirementServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val compute: ComputeServiceAsync.WithRawResponse
            get() = service { ComputeServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val noiseSuppressionEngines: NoiseSuppressionEngineServiceAsync.WithRawResponse
            get() = service {
                NoiseSuppressionEngineServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val botChallenge: BotChallengeServiceAsync.WithRawResponse
            get() = service { BotChallengeServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val botSessions: BotSessionServiceAsync.WithRawResponse
            get() = service { BotSessionServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val botSignup: BotSignupServiceAsync.WithRawResponse
            get() = service { BotSignupServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val machinePayments: MachinePaymentServiceAsync.WithRawResponse
            get() = service { MachinePaymentServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val spendLimits: SpendLimitServiceAsync.WithRawResponse
            get() = service { SpendLimitServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val llmTokenGateway: LlmTokenGatewayServiceAsync.WithRawResponse
            get() = service { LlmTokenGatewayServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val sipRegistrationStatus: SipRegistrationStatusServiceAsync.WithRawResponse
            get() = service {
                SipRegistrationStatusServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val dialMetrics: DialMetricServiceAsync.WithRawResponse
            get() = service { DialMetricServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val tailscaleSubnetRouters: TailscaleSubnetRouterServiceAsync.WithRawResponse
            get() = service {
                TailscaleSubnetRouterServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val artifactDownloads: ArtifactDownloadServiceAsync.WithRawResponse
            get() = service { ArtifactDownloadServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val email: EmailServiceAsync.WithRawResponse
            get() = service { EmailServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val networkRoutes: NetworkRouteServiceAsync.WithRawResponse
            get() = service { NetworkRouteServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val payConnectors: PayConnectorServiceAsync.WithRawResponse
            get() = service { PayConnectorServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val tunnels: TunnelServiceAsync.WithRawResponse
            get() = service { TunnelServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val userProfile: UserProfileServiceAsync.WithRawResponse
            get() = service { UserProfileServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val agentGateways: AgentGatewayServiceAsync.WithRawResponse
            get() = service { AgentGatewayServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val calendarConnections: CalendarConnectionServiceAsync.WithRawResponse
            get() = service {
                CalendarConnectionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val meetingBot: MeetingBotServiceAsync.WithRawResponse
            get() = service { MeetingBotServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val dnsServers: DnsServerServiceAsync.WithRawResponse
            get() = service { DnsServerServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val iam: IamServiceAsync.WithRawResponse
            get() = service { IamServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val sttIntegrations: SttIntegrationServiceAsync.WithRawResponse
            get() = service { SttIntegrationServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val audioWatermarkDetections: AudioWatermarkDetectionServiceAsync.WithRawResponse
            get() = service {
                AudioWatermarkDetectionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val agentRepos: AgentRepoServiceAsync.WithRawResponse
            get() = service { AgentRepoServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        private val meetingBotLoginGroups: MeetingBotLoginGroupServiceAsync.WithRawResponse
            get() = service {
                MeetingBotLoginGroupServiceAsyncImpl.WithRawResponseImpl(clientOptions)
            }

        private val voiceSamples: VoiceSampleServiceAsync.WithRawResponse
            get() = service { VoiceSampleServiceAsyncImpl.WithRawResponseImpl(clientOptions) }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): TelnyxClientAsync.WithRawResponse =
            TelnyxClientAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun browserSessions(): BrowserSessionServiceAsync.WithRawResponse = browserSessions

        override fun legacy(): LegacyServiceAsync.WithRawResponse = legacy

        override fun oauth(): OAuthServiceAsync.WithRawResponse = oauth

        override fun oauthClients(): OAuthClientServiceAsync.WithRawResponse = oauthClients

        override fun oauthGrants(): OAuthGrantServiceAsync.WithRawResponse = oauthGrants

        override fun webhooks(): WebhookServiceAsync.WithRawResponse = webhooks

        /** IP Address Operations */
        override fun accessIpAddress(): AccessIpAddressServiceAsync.WithRawResponse =
            accessIpAddress

        /** IP Range Operations */
        override fun accessIpRanges(): AccessIpRangeServiceAsync.WithRawResponse = accessIpRanges

        override fun actions(): ActionServiceAsync.WithRawResponse = actions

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
        override fun addresses(): AddressServiceAsync.WithRawResponse = addresses

        override fun advancedOrders(): AdvancedOrderServiceAsync.WithRawResponse = advancedOrders

        override fun ai(): AiServiceAsync.WithRawResponse = ai

        /** Audit log operations. */
        override fun auditEvents(): AuditEventServiceAsync.WithRawResponse = auditEvents

        override fun authenticationProviders(): AuthenticationProviderServiceAsync.WithRawResponse =
            authenticationProviders

        /** Number search */
        override fun availablePhoneNumberBlocks():
            AvailablePhoneNumberBlockServiceAsync.WithRawResponse = availablePhoneNumberBlocks

        /** Number search */
        override fun availablePhoneNumbers(): AvailablePhoneNumberServiceAsync.WithRawResponse =
            availablePhoneNumbers

        /** Billing operations */
        override fun balance(): BalanceServiceAsync.WithRawResponse = balance

        /** Billing groups operations */
        override fun billingGroups(): BillingGroupServiceAsync.WithRawResponse = billingGroups

        /** View SIM card actions, their progress and timestamps using the SIM Card Actions API */
        override fun bulkSimCardActions(): BulkSimCardActionServiceAsync.WithRawResponse =
            bulkSimCardActions

        override fun bundlePricing(): BundlePricingServiceAsync.WithRawResponse = bundlePricing

        /** Call Control applications operations */
        override fun callControlApplications(): CallControlApplicationServiceAsync.WithRawResponse =
            callControlApplications

        /** Call Control debugging */
        override fun callEvents(): CallEventServiceAsync.WithRawResponse = callEvents

        override fun calls(): CallServiceAsync.WithRawResponse = calls

        /** Voice Channels */
        override fun channelZones(): ChannelZoneServiceAsync.WithRawResponse = channelZones

        override fun chargesBreakdown(): ChargesBreakdownServiceAsync.WithRawResponse =
            chargesBreakdown

        override fun chargesSummary(): ChargesSummaryServiceAsync.WithRawResponse = chargesSummary

        /** Number orders */
        override fun comments(): CommentServiceAsync.WithRawResponse = comments

        /** Conference command operations */
        override fun conferences(): ConferenceServiceAsync.WithRawResponse = conferences

        override fun connections(): ConnectionServiceAsync.WithRawResponse = connections

        /** Country Coverage */
        override fun countryCoverage(): CountryCoverageServiceAsync.WithRawResponse =
            countryCoverage

        /** Credential connection operations */
        override fun credentialConnections(): CredentialConnectionServiceAsync.WithRawResponse =
            credentialConnections

        /** Call Recordings operations. */
        override fun customStorageCredentials():
            CustomStorageCredentialServiceAsync.WithRawResponse = customStorageCredentials

        /** Customer Service Record operations */
        override fun customerServiceRecords(): CustomerServiceRecordServiceAsync.WithRawResponse =
            customerServiceRecords

        /** Detail Records operations */
        override fun detailRecords(): DetailRecordServiceAsync.WithRawResponse = detailRecords

        /** Dialogflow Connection Operations. */
        override fun dialogflowConnections(): DialogflowConnectionServiceAsync.WithRawResponse =
            dialogflowConnections

        /** Documents */
        override fun documentLinks(): DocumentLinkServiceAsync.WithRawResponse = documentLinks

        /** Documents */
        override fun documents(): DocumentServiceAsync.WithRawResponse = documents

        /** Dynamic emergency address operations */
        override fun dynamicEmergencyAddresses():
            DynamicEmergencyAddressServiceAsync.WithRawResponse = dynamicEmergencyAddresses

        /** Dynamic Emergency Endpoints */
        override fun dynamicEmergencyEndpoints():
            DynamicEmergencyEndpointServiceAsync.WithRawResponse = dynamicEmergencyEndpoints

        /** External Connections operations */
        override fun externalConnections(): ExternalConnectionServiceAsync.WithRawResponse =
            externalConnections

        /** Fax Applications operations */
        override fun faxApplications(): FaxApplicationServiceAsync.WithRawResponse = faxApplications

        /** Programmable fax command operations */
        override fun faxes(): FaxServiceAsync.WithRawResponse = faxes

        /** FQDN connection operations */
        override fun fqdnConnections(): FqdnConnectionServiceAsync.WithRawResponse = fqdnConnections

        /** FQDN operations */
        override fun fqdns(): FqdnServiceAsync.WithRawResponse = fqdns

        /** Global IPs */
        override fun globalIpAllowedPorts(): GlobalIpAllowedPortServiceAsync.WithRawResponse =
            globalIpAllowedPorts

        /** Global IPs */
        override fun globalIpAssignments(): GlobalIpAssignmentServiceAsync.WithRawResponse =
            globalIpAssignments

        /** Global IPs */
        override fun globalIpAssignmentsUsage():
            GlobalIpAssignmentsUsageServiceAsync.WithRawResponse = globalIpAssignmentsUsage

        /** Global IPs */
        override fun globalIpHealthCheckTypes():
            GlobalIpHealthCheckTypeServiceAsync.WithRawResponse = globalIpHealthCheckTypes

        /** Global IPs */
        override fun globalIpHealthChecks(): GlobalIpHealthCheckServiceAsync.WithRawResponse =
            globalIpHealthChecks

        /** Global IPs */
        override fun globalIpLatency(): GlobalIpLatencyServiceAsync.WithRawResponse =
            globalIpLatency

        /** Global IPs */
        override fun globalIpProtocols(): GlobalIpProtocolServiceAsync.WithRawResponse =
            globalIpProtocols

        /** Global IPs */
        override fun globalIps(): GlobalIpServiceAsync.WithRawResponse = globalIps

        /** Voice Channels */
        override fun inboundChannels(): InboundChannelServiceAsync.WithRawResponse = inboundChannels

        /** Store and retrieve integration secrets */
        override fun integrationSecrets(): IntegrationSecretServiceAsync.WithRawResponse =
            integrationSecrets

        /** Inventory Level */
        override fun inventoryCoverage(): InventoryCoverageServiceAsync.WithRawResponse =
            inventoryCoverage

        override fun invoices(): InvoiceServiceAsync.WithRawResponse = invoices

        /** IP connection operations */
        override fun ipConnections(): IpConnectionServiceAsync.WithRawResponse = ipConnections

        /** IP operations */
        override fun ips(): IpServiceAsync.WithRawResponse = ips

        /** Ledger billing reports */
        override fun ledgerBillingGroupReports():
            LedgerBillingGroupReportServiceAsync.WithRawResponse = ledgerBillingGroupReports

        /** Voice Channels */
        override fun list(): ListServiceAsync.WithRawResponse = list

        /** Managed Accounts operations */
        override fun managedAccounts(): ManagedAccountServiceAsync.WithRawResponse = managedAccounts

        /** Media Storage operations */
        override fun media(): MediaServiceAsync.WithRawResponse = media

        override fun messages(): MessageServiceAsync.WithRawResponse = messages

        override fun messaging(): MessagingServiceAsync.WithRawResponse = messaging

        /** Manage your messaging hosted numbers */
        override fun messagingHostedNumberOrders():
            MessagingHostedNumberOrderServiceAsync.WithRawResponse = messagingHostedNumberOrders

        override fun messagingHostedNumbers(): MessagingHostedNumberServiceAsync.WithRawResponse =
            messagingHostedNumbers

        /** Configure your phone numbers */
        override fun messagingNumbersBulkUpdates():
            MessagingNumbersBulkUpdateServiceAsync.WithRawResponse = messagingNumbersBulkUpdates

        /** Opt-Out Management */
        override fun messagingOptouts(): MessagingOptoutServiceAsync.WithRawResponse =
            messagingOptouts

        override fun messagingProfiles(): MessagingProfileServiceAsync.WithRawResponse =
            messagingProfiles

        override fun messagingTollfree(): MessagingTollfreeServiceAsync.WithRawResponse =
            messagingTollfree

        /** Messaging URL Domains */
        override fun messagingUrlDomains(): MessagingUrlDomainServiceAsync.WithRawResponse =
            messagingUrlDomains

        /** Mobile network operators operations */
        override fun mobileNetworkOperators(): MobileNetworkOperatorServiceAsync.WithRawResponse =
            mobileNetworkOperators

        /** Mobile push credential management */
        override fun mobilePushCredentials(): MobilePushCredentialServiceAsync.WithRawResponse =
            mobilePushCredentials

        override fun networkCoverage(): NetworkCoverageServiceAsync.WithRawResponse =
            networkCoverage

        /** Network operations */
        override fun networks(): NetworkServiceAsync.WithRawResponse = networks

        /** Notification settings operations */
        override fun notificationChannels(): NotificationChannelServiceAsync.WithRawResponse =
            notificationChannels

        /** Notification settings operations */
        override fun notificationEventConditions():
            NotificationEventConditionServiceAsync.WithRawResponse = notificationEventConditions

        /** Notification settings operations */
        override fun notificationEvents(): NotificationEventServiceAsync.WithRawResponse =
            notificationEvents

        /** Notification settings operations */
        override fun notificationProfiles(): NotificationProfileServiceAsync.WithRawResponse =
            notificationProfiles

        /** Notification settings operations */
        override fun notificationSettings(): NotificationSettingServiceAsync.WithRawResponse =
            notificationSettings

        override fun numberBlockOrders(): NumberBlockOrderServiceAsync.WithRawResponse =
            numberBlockOrders

        /** Look up phone number data */
        override fun numberLookup(): NumberLookupServiceAsync.WithRawResponse = numberLookup

        override fun numberOrderPhoneNumbers(): NumberOrderPhoneNumberServiceAsync.WithRawResponse =
            numberOrderPhoneNumbers

        /** Number orders */
        override fun numberOrders(): NumberOrderServiceAsync.WithRawResponse = numberOrders

        /** Number reservations */
        override fun numberReservations(): NumberReservationServiceAsync.WithRawResponse =
            numberReservations

        override fun numbersFeatures(): NumbersFeatureServiceAsync.WithRawResponse = numbersFeatures

        override fun operatorConnect(): OperatorConnectServiceAsync.WithRawResponse =
            operatorConnect

        /** OTA updates operations */
        override fun otaUpdates(): OtaUpdateServiceAsync.WithRawResponse = otaUpdates

        /** Outbound voice profiles operations */
        override fun outboundVoiceProfiles(): OutboundVoiceProfileServiceAsync.WithRawResponse =
            outboundVoiceProfiles

        /** Operations for managing stored payment transactions. */
        override fun payment(): PaymentServiceAsync.WithRawResponse = payment

        override fun phoneNumberBlocks(): PhoneNumberBlockServiceAsync.WithRawResponse =
            phoneNumberBlocks

        /** Configure your phone numbers */
        override fun phoneNumbers(): PhoneNumberServiceAsync.WithRawResponse = phoneNumbers

        /** Regulatory Requirements */
        override fun phoneNumbersRegulatoryRequirements():
            PhoneNumbersRegulatoryRequirementServiceAsync.WithRawResponse =
            phoneNumbersRegulatoryRequirements

        /** Determining portability of phone numbers */
        override fun portabilityChecks(): PortabilityCheckServiceAsync.WithRawResponse =
            portabilityChecks

        /** Endpoints related to porting orders management. */
        override fun porting(): PortingServiceAsync.WithRawResponse = porting

        /** Endpoints related to porting orders management. */
        override fun portingOrders(): PortingOrderServiceAsync.WithRawResponse = portingOrders

        /** Endpoints related to porting orders management. */
        override fun portingPhoneNumbers(): PortingPhoneNumberServiceAsync.WithRawResponse =
            portingPhoneNumbers

        /** Number portout operations */
        override fun portouts(): PortoutServiceAsync.WithRawResponse = portouts

        /** Private Wireless Gateways operations */
        override fun privateWirelessGateways(): PrivateWirelessGatewayServiceAsync.WithRawResponse =
            privateWirelessGateways

        /** Public Internet Gateway operations */
        override fun publicInternetGateways(): PublicInternetGatewayServiceAsync.WithRawResponse =
            publicInternetGateways

        /** Queue commands operations */
        override fun queues(): QueueServiceAsync.WithRawResponse = queues

        override fun rcs(): RcServiceAsync.WithRawResponse = rcs

        /** Call Recordings operations. */
        override fun recordingTranscriptions(): RecordingTranscriptionServiceAsync.WithRawResponse =
            recordingTranscriptions

        /** Call Recordings operations. */
        override fun recordings(): RecordingServiceAsync.WithRawResponse = recordings

        /** Regions */
        override fun regions(): RegionServiceAsync.WithRawResponse = regions

        /** Regulatory Requirements */
        override fun regulatoryRequirements(): RegulatoryRequirementServiceAsync.WithRawResponse =
            regulatoryRequirements

        override fun reports(): ReportServiceAsync.WithRawResponse = reports

        override fun speechToText(): SpeechToTextServiceAsync.WithRawResponse = speechToText

        /** Requirement Groups */
        override fun requirementGroups(): RequirementGroupServiceAsync.WithRawResponse =
            requirementGroups

        /** Types of requirements for international numbers and porting orders */
        override fun requirementTypes(): RequirementTypeServiceAsync.WithRawResponse =
            requirementTypes

        /** Requirements for international numbers and porting orders */
        override fun requirements(): RequirementServiceAsync.WithRawResponse = requirements

        /** Rooms Compositions operations. */
        override fun roomCompositions(): RoomCompositionServiceAsync.WithRawResponse =
            roomCompositions

        /** Rooms Participants operations. */
        override fun roomParticipants(): RoomParticipantServiceAsync.WithRawResponse =
            roomParticipants

        /** Rooms Recordings operations. */
        override fun roomRecordings(): RoomRecordingServiceAsync.WithRawResponse = roomRecordings

        /** Rooms operations. */
        override fun rooms(): RoomServiceAsync.WithRawResponse = rooms

        /** Observability into Telnyx platform stability and performance. */
        override fun seti(): SetiServiceAsync.WithRawResponse = seti

        /** Short codes */
        override fun shortCodes(): ShortCodeServiceAsync.WithRawResponse = shortCodes

        /** SIM Cards operations */
        override fun simCardDataUsageNotifications():
            SimCardDataUsageNotificationServiceAsync.WithRawResponse = simCardDataUsageNotifications

        /** SIM Card Groups operations */
        override fun simCardGroups(): SimCardGroupServiceAsync.WithRawResponse = simCardGroups

        /** SIM Card Orders operations */
        override fun simCardOrderPreview(): SimCardOrderPreviewServiceAsync.WithRawResponse =
            simCardOrderPreview

        /** SIM Card Orders operations */
        override fun simCardOrders(): SimCardOrderServiceAsync.WithRawResponse = simCardOrders

        /** SIM Cards operations */
        override fun simCards(): SimCardServiceAsync.WithRawResponse = simCards

        /** SIPREC connectors configuration. */
        override fun siprecConnectors(): SiprecConnectorServiceAsync.WithRawResponse =
            siprecConnectors

        /** Migrate data from an external provider into Telnyx Cloud Storage */
        override fun storage(): StorageServiceAsync.WithRawResponse = storage

        override fun subNumberOrders(): SubNumberOrderServiceAsync.WithRawResponse = subNumberOrders

        /** Number orders */
        override fun subNumberOrdersReport(): SubNumberOrdersReportServiceAsync.WithRawResponse =
            subNumberOrdersReport

        override fun telephonyCredentials(): TelephonyCredentialServiceAsync.WithRawResponse =
            telephonyCredentials

        /** TeXML REST Commands */
        override fun texml(): TexmlServiceAsync.WithRawResponse = texml

        /** TeXML Applications operations */
        override fun texmlApplications(): TexmlApplicationServiceAsync.WithRawResponse =
            texmlApplications

        /** Text to speech streaming command operations */
        override fun textToSpeech(): TextToSpeechServiceAsync.WithRawResponse = textToSpeech

        /** Usage data reporting across Telnyx products */
        override fun usageReports(): UsageReportServiceAsync.WithRawResponse = usageReports

        /**
         * Operations for working with UserAddress records. UserAddress records are stored addresses
         * that users can use for non-emergency-calling purposes, such as for shipping addresses for
         * orders of wireless SIMs (or other physical items). They cannot be used for emergency
         * calling and are distinct from Address records, which are used on phone numbers.
         */
        override fun userAddresses(): UserAddressServiceAsync.WithRawResponse = userAddresses

        /** User-defined tags for Telnyx resources */
        override fun userTags(): UserTagServiceAsync.WithRawResponse = userTags

        /** Two factor authentication API */
        override fun verifications(): VerificationServiceAsync.WithRawResponse = verifications

        /** Verified Numbers operations */
        override fun verifiedNumbers(): VerifiedNumberServiceAsync.WithRawResponse = verifiedNumbers

        /** Two factor authentication API */
        override fun verifyProfiles(): VerifyProfileServiceAsync.WithRawResponse = verifyProfiles

        /** Virtual Cross Connect operations */
        override fun virtualCrossConnects(): VirtualCrossConnectServiceAsync.WithRawResponse =
            virtualCrossConnects

        /** Virtual Cross Connect operations */
        override fun virtualCrossConnectsCoverage():
            VirtualCrossConnectsCoverageServiceAsync.WithRawResponse = virtualCrossConnectsCoverage

        /** Webhooks operations */
        override fun webhookDeliveries(): WebhookDeliveryServiceAsync.WithRawResponse =
            webhookDeliveries

        /** WireGuard Interface operations */
        override fun wireguardInterfaces(): WireguardInterfaceServiceAsync.WithRawResponse =
            wireguardInterfaces

        /** WireGuard Interface operations */
        override fun wireguardPeers(): WireguardPeerServiceAsync.WithRawResponse = wireguardPeers

        /** Regions for wireless services */
        override fun wireless(): WirelessServiceAsync.WithRawResponse = wireless

        /** Wireless Blocklists operations */
        override fun wirelessBlocklistValues(): WirelessBlocklistValueServiceAsync.WithRawResponse =
            wirelessBlocklistValues

        /** Wireless Blocklists operations */
        override fun wirelessBlocklists(): WirelessBlocklistServiceAsync.WithRawResponse =
            wirelessBlocklists

        override fun wellKnown(): WellKnownServiceAsync.WithRawResponse = wellKnown

        /** Inexplicit number orders for bulk purchasing without specifying exact numbers */
        override fun inexplicitNumberOrders(): InexplicitNumberOrderServiceAsync.WithRawResponse =
            inexplicitNumberOrders

        /** Mobile phone number operations */
        override fun mobilePhoneNumbers(): MobilePhoneNumberServiceAsync.WithRawResponse =
            mobilePhoneNumbers

        /** Mobile voice connection operations */
        override fun mobileVoiceConnections(): MobileVoiceConnectionServiceAsync.WithRawResponse =
            mobileVoiceConnections

        override fun messaging10dlc(): Messaging10dlcServiceAsync.WithRawResponse = messaging10dlc

        override fun organizations(): OrganizationServiceAsync.WithRawResponse = organizations

        override fun alphanumericSenderIds(): AlphanumericSenderIdServiceAsync.WithRawResponse =
            alphanumericSenderIds

        override fun messagingProfileMetrics(): MessagingProfileMetricServiceAsync.WithRawResponse =
            messagingProfileMetrics

        /** Analyze voice AI sessions, costs, and event hierarchies across Telnyx products. */
        override fun sessionAnalysis(): SessionAnalysisServiceAsync.WithRawResponse =
            sessionAnalysis

        override fun whatsapp(): WhatsappServiceAsync.WithRawResponse = whatsapp

        /** Manage Whatsapp message templates */
        override fun whatsappMessageTemplates():
            WhatsappMessageTemplateServiceAsync.WithRawResponse = whatsappMessageTemplates

        override fun x402(): X402ServiceAsync.WithRawResponse = x402

        /** Capture and manage voice identities as clones for use in text-to-speech synthesis. */
        override fun voiceClones(): VoiceCloneServiceAsync.WithRawResponse = voiceClones

        /** Create and manage AI-generated voice designs using natural language prompts. */
        override fun voiceDesigns(): VoiceDesignServiceAsync.WithRawResponse = voiceDesigns

        /** Traffic Policy Profiles operations */
        override fun trafficPolicyProfiles(): TrafficPolicyProfileServiceAsync.WithRawResponse =
            trafficPolicyProfiles

        /** Manage the legal-entity record that owns your DIRs and phone numbers. */
        override fun enterprises(): EnterpriseServiceAsync.WithRawResponse = enterprises

        override fun reputation(): ReputationServiceAsync.WithRawResponse = reputation

        /** Accept and review the Branded Calling and Phone Number Reputation terms of service. */
        override fun termsOfService(): TermsOfServiceServiceAsync.WithRawResponse = termsOfService

        /**
         * Manage pronunciation dictionaries for text-to-speech synthesis. Dictionaries contain
         * alias items (text replacement) and phoneme items (IPA pronunciation notation) that
         * control how specific words are spoken.
         */
        override fun pronunciationDicts(): PronunciationDictServiceAsync.WithRawResponse =
            pronunciationDicts

        /** UAC connection operations */
        override fun uacConnections(): UacConnectionServiceAsync.WithRawResponse = uacConnections

        /** Retrieve raw Voice SDK call report stats payloads for WebRTC call troubleshooting. */
        override fun voiceSdkCallReports(): VoiceSdkCallReportServiceAsync.WithRawResponse =
            voiceSdkCallReports

        /**
         * Static reference values the API accepts: call reasons, document types, rejection types.
         */
        override fun callReasons(): CallReasonServiceAsync.WithRawResponse = callReasons

        override fun dir(): DirServiceAsync.WithRawResponse = dir

        /**
         * Trademark or impersonation claims filed against your DIR. Customers may contest a claim
         * with supporting evidence.
         */
        override fun infringementClaims(): InfringementClaimServiceAsync.WithRawResponse =
            infringementClaims

        /** Recipient suppression records (`/v2/email_blocks`). */
        override fun emailBlocks(): EmailBlockServiceAsync.WithRawResponse = emailBlocks

        override fun emailDomains(): EmailDomainServiceAsync.WithRawResponse = emailDomains

        /** Retrieve account-level email events and event statistics. */
        override fun emailEvents(): EmailEventServiceAsync.WithRawResponse = emailEvents

        /**
         * Create and manage agent inboxes, retrieve inbound messages and threads, and reply to or
         * forward messages.
         */
        override fun emailInboxes(): EmailInboxServiceAsync.WithRawResponse = emailInboxes

        /**
         * Send and manage email messages. Legacy `/v2/emails` routes are aliases for these
         * endpoints.
         */
        override fun emailMessages(): EmailMessageServiceAsync.WithRawResponse = emailMessages

        /** Create, list, retrieve, update, delete, and render Liquid email templates. */
        override fun emailTemplates(): EmailTemplateServiceAsync.WithRawResponse = emailTemplates

        /**
         * Account-wide conversation threads across every inbox, for agents operating many inboxes
         * at once.
         */
        override fun emailThreads(): EmailThreadServiceAsync.WithRawResponse = emailThreads

        /** Named groups and group-scoped suppressions. */
        override fun emailUnsubscribeGroups(): EmailUnsubscribeGroupServiceAsync.WithRawResponse =
            emailUnsubscribeGroups

        /** Validate email addresses synchronously or in asynchronous batches. */
        override fun emailValidations(): EmailValidationServiceAsync.WithRawResponse =
            emailValidations

        override fun pricing(): PricingServiceAsync.WithRawResponse = pricing

        override fun webSearch(): WebSearchServiceAsync.WithRawResponse = webSearch

        override fun meetingSessions(): MeetingSessionServiceAsync.WithRawResponse = meetingSessions

        override fun externalRequirements(): ExternalRequirementServiceAsync.WithRawResponse =
            externalRequirements

        /** Inspect Stateful Actor types */
        override fun compute(): ComputeServiceAsync.WithRawResponse = compute

        /**
         * Noise suppression engines that can be selected when configuring noise suppression on
         * voice connections.
         */
        override fun noiseSuppressionEngines(): NoiseSuppressionEngineServiceAsync.WithRawResponse =
            noiseSuppressionEngines

        /**
         * Agentic (bot) signup for Telnyx accounts. An AI agent solves a reverse-CAPTCHA challenge
         * designed to be easy for LLMs and hard for humans, registers an account, and signs in by
         * consuming a magic link emailed to the account owner. All endpoints are public and
         * unauthenticated; signup endpoints are additionally gated by the freemium feature flags
         * and per-country availability.
         */
        override fun botChallenge(): BotChallengeServiceAsync.WithRawResponse = botChallenge

        /**
         * Agentic (bot) signup for Telnyx accounts. An AI agent solves a reverse-CAPTCHA challenge
         * designed to be easy for LLMs and hard for humans, registers an account, and signs in by
         * consuming a magic link emailed to the account owner. All endpoints are public and
         * unauthenticated; signup endpoints are additionally gated by the freemium feature flags
         * and per-country availability.
         */
        override fun botSessions(): BotSessionServiceAsync.WithRawResponse = botSessions

        /**
         * Agentic (bot) signup for Telnyx accounts. An AI agent solves a reverse-CAPTCHA challenge
         * designed to be easy for LLMs and hard for humans, registers an account, and signs in by
         * consuming a magic link emailed to the account owner. All endpoints are public and
         * unauthenticated; signup endpoints are additionally gated by the freemium feature flags
         * and per-country availability.
         */
        override fun botSignup(): BotSignupServiceAsync.WithRawResponse = botSignup

        /**
         * Machine payment (MPP) account-credit operations. Fund your Telnyx account
         * programmatically from a machine or agent using the Machine Payment Protocol, an HTTP-402
         * flow settled via Stripe or Tempo.
         */
        override fun machinePayments(): MachinePaymentServiceAsync.WithRawResponse = machinePayments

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
        override fun spendLimits(): SpendLimitServiceAsync.WithRawResponse = spendLimits

        override fun llmTokenGateway(): LlmTokenGatewayServiceAsync.WithRawResponse =
            llmTokenGateway

        /** UAC connection operations */
        override fun sipRegistrationStatus(): SipRegistrationStatusServiceAsync.WithRawResponse =
            sipRegistrationStatus

        /** Call information */
        override fun dialMetrics(): DialMetricServiceAsync.WithRawResponse = dialMetrics

        /** Tailscale Subnet Router operations */
        override fun tailscaleSubnetRouters(): TailscaleSubnetRouterServiceAsync.WithRawResponse =
            tailscaleSubnetRouters

        /** Download screenshots and other artifacts. */
        override fun artifactDownloads(): ArtifactDownloadServiceAsync.WithRawResponse =
            artifactDownloads

        override fun email(): EmailServiceAsync.WithRawResponse = email

        /** Routes on a Network that send a CIDR to a next hop, such as a tunnel. */
        override fun networkRoutes(): NetworkRouteServiceAsync.WithRawResponse = networkRoutes

        /** Generic payment connector configuration. */
        override fun payConnectors(): PayConnectorServiceAsync.WithRawResponse = payConnectors

        /** Tunnels connect a Network to hosts behind a tunnel process within the user's network. */
        override fun tunnels(): TunnelServiceAsync.WithRawResponse = tunnels

        /** Read and update the authenticated user's profile and data locality. */
        override fun userProfile(): UserProfileServiceAsync.WithRawResponse = userProfile

        override fun agentGateways(): AgentGatewayServiceAsync.WithRawResponse = agentGateways

        /** Connect calendars and manage automatic meeting joins. */
        override fun calendarConnections(): CalendarConnectionServiceAsync.WithRawResponse =
            calendarConnections

        override fun meetingBot(): MeetingBotServiceAsync.WithRawResponse = meetingBot

        /** DNS servers resolve private names and forward queries through a Network. */
        override fun dnsServers(): DnsServerServiceAsync.WithRawResponse = dnsServers

        override fun iam(): IamServiceAsync.WithRawResponse = iam

        /**
         * Register and manage speech-to-text (STT) engines you publish, and find the public engines
         * other organizations published, so an AI Assistant, TeXML, Call Control or a WebSocket
         * session can transcribe with one, using your own key for it, instead of a
         * Telnyx-integrated vendor.
         */
        override fun sttIntegrations(): SttIntegrationServiceAsync.WithRawResponse = sttIntegrations

        /** Detect the Telnyx text-to-speech watermark in audio. */
        override fun audioWatermarkDetections():
            AudioWatermarkDetectionServiceAsync.WithRawResponse = audioWatermarkDetections

        /** Push and import events, and their signed webhook delivery. */
        override fun agentRepos(): AgentRepoServiceAsync.WithRawResponse = agentRepos

        /** Manage the customer-owned Google Meet and Teams accounts that signed-in bots join as. */
        override fun meetingBotLoginGroups(): MeetingBotLoginGroupServiceAsync.WithRawResponse =
            meetingBotLoginGroups

        /**
         * Store reusable reference recordings and clone them with any voice clone provider and
         * model.
         */
        override fun voiceSamples(): VoiceSampleServiceAsync.WithRawResponse = voiceSamples
    }
}
