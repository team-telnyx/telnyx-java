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

    private val browserSessions: BrowserSessionServiceAsync by lazy {
        BrowserSessionServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val legacy: LegacyServiceAsync by lazy {
        LegacyServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val oauth: OAuthServiceAsync by lazy {
        OAuthServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val oauthClients: OAuthClientServiceAsync by lazy {
        OAuthClientServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val oauthGrants: OAuthGrantServiceAsync by lazy {
        OAuthGrantServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val webhooks: WebhookServiceAsync by lazy {
        WebhookServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val accessIpAddress: AccessIpAddressServiceAsync by lazy {
        AccessIpAddressServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val accessIpRanges: AccessIpRangeServiceAsync by lazy {
        AccessIpRangeServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val actions: ActionServiceAsync by lazy {
        ActionServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val addresses: AddressServiceAsync by lazy {
        AddressServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val advancedOrders: AdvancedOrderServiceAsync by lazy {
        AdvancedOrderServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val ai: AiServiceAsync by lazy { AiServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val auditEvents: AuditEventServiceAsync by lazy {
        AuditEventServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val authenticationProviders: AuthenticationProviderServiceAsync by lazy {
        AuthenticationProviderServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val availablePhoneNumberBlocks: AvailablePhoneNumberBlockServiceAsync by lazy {
        AvailablePhoneNumberBlockServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val availablePhoneNumbers: AvailablePhoneNumberServiceAsync by lazy {
        AvailablePhoneNumberServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val balance: BalanceServiceAsync by lazy {
        BalanceServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val billingGroups: BillingGroupServiceAsync by lazy {
        BillingGroupServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val bulkSimCardActions: BulkSimCardActionServiceAsync by lazy {
        BulkSimCardActionServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val bundlePricing: BundlePricingServiceAsync by lazy {
        BundlePricingServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val callControlApplications: CallControlApplicationServiceAsync by lazy {
        CallControlApplicationServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val callEvents: CallEventServiceAsync by lazy {
        CallEventServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val calls: CallServiceAsync by lazy { CallServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val channelZones: ChannelZoneServiceAsync by lazy {
        ChannelZoneServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val chargesBreakdown: ChargesBreakdownServiceAsync by lazy {
        ChargesBreakdownServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val chargesSummary: ChargesSummaryServiceAsync by lazy {
        ChargesSummaryServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val comments: CommentServiceAsync by lazy {
        CommentServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val conferences: ConferenceServiceAsync by lazy {
        ConferenceServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val connections: ConnectionServiceAsync by lazy {
        ConnectionServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val countryCoverage: CountryCoverageServiceAsync by lazy {
        CountryCoverageServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val credentialConnections: CredentialConnectionServiceAsync by lazy {
        CredentialConnectionServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val customStorageCredentials: CustomStorageCredentialServiceAsync by lazy {
        CustomStorageCredentialServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val customerServiceRecords: CustomerServiceRecordServiceAsync by lazy {
        CustomerServiceRecordServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val detailRecords: DetailRecordServiceAsync by lazy {
        DetailRecordServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val dialogflowConnections: DialogflowConnectionServiceAsync by lazy {
        DialogflowConnectionServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val documentLinks: DocumentLinkServiceAsync by lazy {
        DocumentLinkServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val documents: DocumentServiceAsync by lazy {
        DocumentServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val dynamicEmergencyAddresses: DynamicEmergencyAddressServiceAsync by lazy {
        DynamicEmergencyAddressServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val dynamicEmergencyEndpoints: DynamicEmergencyEndpointServiceAsync by lazy {
        DynamicEmergencyEndpointServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val externalConnections: ExternalConnectionServiceAsync by lazy {
        ExternalConnectionServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val faxApplications: FaxApplicationServiceAsync by lazy {
        FaxApplicationServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val faxes: FaxServiceAsync by lazy { FaxServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val fqdnConnections: FqdnConnectionServiceAsync by lazy {
        FqdnConnectionServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val fqdns: FqdnServiceAsync by lazy { FqdnServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val globalIpAllowedPorts: GlobalIpAllowedPortServiceAsync by lazy {
        GlobalIpAllowedPortServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val globalIpAssignments: GlobalIpAssignmentServiceAsync by lazy {
        GlobalIpAssignmentServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val globalIpAssignmentsUsage: GlobalIpAssignmentsUsageServiceAsync by lazy {
        GlobalIpAssignmentsUsageServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val globalIpHealthCheckTypes: GlobalIpHealthCheckTypeServiceAsync by lazy {
        GlobalIpHealthCheckTypeServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val globalIpHealthChecks: GlobalIpHealthCheckServiceAsync by lazy {
        GlobalIpHealthCheckServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val globalIpLatency: GlobalIpLatencyServiceAsync by lazy {
        GlobalIpLatencyServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val globalIpProtocols: GlobalIpProtocolServiceAsync by lazy {
        GlobalIpProtocolServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val globalIps: GlobalIpServiceAsync by lazy {
        GlobalIpServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val inboundChannels: InboundChannelServiceAsync by lazy {
        InboundChannelServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val integrationSecrets: IntegrationSecretServiceAsync by lazy {
        IntegrationSecretServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val inventoryCoverage: InventoryCoverageServiceAsync by lazy {
        InventoryCoverageServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val invoices: InvoiceServiceAsync by lazy {
        InvoiceServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val ipConnections: IpConnectionServiceAsync by lazy {
        IpConnectionServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val ips: IpServiceAsync by lazy { IpServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val ledgerBillingGroupReports: LedgerBillingGroupReportServiceAsync by lazy {
        LedgerBillingGroupReportServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val list: ListServiceAsync by lazy { ListServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val managedAccounts: ManagedAccountServiceAsync by lazy {
        ManagedAccountServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val media: MediaServiceAsync by lazy {
        MediaServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val messages: MessageServiceAsync by lazy {
        MessageServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val messaging: MessagingServiceAsync by lazy {
        MessagingServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val messagingHostedNumberOrders: MessagingHostedNumberOrderServiceAsync by lazy {
        MessagingHostedNumberOrderServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val messagingHostedNumbers: MessagingHostedNumberServiceAsync by lazy {
        MessagingHostedNumberServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val messagingNumbersBulkUpdates: MessagingNumbersBulkUpdateServiceAsync by lazy {
        MessagingNumbersBulkUpdateServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val messagingOptouts: MessagingOptoutServiceAsync by lazy {
        MessagingOptoutServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val messagingProfiles: MessagingProfileServiceAsync by lazy {
        MessagingProfileServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val messagingTollfree: MessagingTollfreeServiceAsync by lazy {
        MessagingTollfreeServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val messagingUrlDomains: MessagingUrlDomainServiceAsync by lazy {
        MessagingUrlDomainServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val mobileNetworkOperators: MobileNetworkOperatorServiceAsync by lazy {
        MobileNetworkOperatorServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val mobilePushCredentials: MobilePushCredentialServiceAsync by lazy {
        MobilePushCredentialServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val networkCoverage: NetworkCoverageServiceAsync by lazy {
        NetworkCoverageServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val networks: NetworkServiceAsync by lazy {
        NetworkServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val notificationChannels: NotificationChannelServiceAsync by lazy {
        NotificationChannelServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val notificationEventConditions: NotificationEventConditionServiceAsync by lazy {
        NotificationEventConditionServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val notificationEvents: NotificationEventServiceAsync by lazy {
        NotificationEventServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val notificationProfiles: NotificationProfileServiceAsync by lazy {
        NotificationProfileServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val notificationSettings: NotificationSettingServiceAsync by lazy {
        NotificationSettingServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val numberBlockOrders: NumberBlockOrderServiceAsync by lazy {
        NumberBlockOrderServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val numberLookup: NumberLookupServiceAsync by lazy {
        NumberLookupServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val numberOrderPhoneNumbers: NumberOrderPhoneNumberServiceAsync by lazy {
        NumberOrderPhoneNumberServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val numberOrders: NumberOrderServiceAsync by lazy {
        NumberOrderServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val numberReservations: NumberReservationServiceAsync by lazy {
        NumberReservationServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val numbersFeatures: NumbersFeatureServiceAsync by lazy {
        NumbersFeatureServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val operatorConnect: OperatorConnectServiceAsync by lazy {
        OperatorConnectServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val otaUpdates: OtaUpdateServiceAsync by lazy {
        OtaUpdateServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val outboundVoiceProfiles: OutboundVoiceProfileServiceAsync by lazy {
        OutboundVoiceProfileServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val payment: PaymentServiceAsync by lazy {
        PaymentServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val phoneNumberBlocks: PhoneNumberBlockServiceAsync by lazy {
        PhoneNumberBlockServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val phoneNumbers: PhoneNumberServiceAsync by lazy {
        PhoneNumberServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val phoneNumbersRegulatoryRequirements:
        PhoneNumbersRegulatoryRequirementServiceAsync by lazy {
        PhoneNumbersRegulatoryRequirementServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val portabilityChecks: PortabilityCheckServiceAsync by lazy {
        PortabilityCheckServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val porting: PortingServiceAsync by lazy {
        PortingServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val portingOrders: PortingOrderServiceAsync by lazy {
        PortingOrderServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val portingPhoneNumbers: PortingPhoneNumberServiceAsync by lazy {
        PortingPhoneNumberServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val portouts: PortoutServiceAsync by lazy {
        PortoutServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val privateWirelessGateways: PrivateWirelessGatewayServiceAsync by lazy {
        PrivateWirelessGatewayServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val publicInternetGateways: PublicInternetGatewayServiceAsync by lazy {
        PublicInternetGatewayServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val queues: QueueServiceAsync by lazy {
        QueueServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val rcs: RcServiceAsync by lazy { RcServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val recordingTranscriptions: RecordingTranscriptionServiceAsync by lazy {
        RecordingTranscriptionServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val recordings: RecordingServiceAsync by lazy {
        RecordingServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val regions: RegionServiceAsync by lazy {
        RegionServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val regulatoryRequirements: RegulatoryRequirementServiceAsync by lazy {
        RegulatoryRequirementServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val reports: ReportServiceAsync by lazy {
        ReportServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val speechToText: SpeechToTextServiceAsync by lazy {
        SpeechToTextServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val requirementGroups: RequirementGroupServiceAsync by lazy {
        RequirementGroupServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val requirementTypes: RequirementTypeServiceAsync by lazy {
        RequirementTypeServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val requirements: RequirementServiceAsync by lazy {
        RequirementServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val roomCompositions: RoomCompositionServiceAsync by lazy {
        RoomCompositionServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val roomParticipants: RoomParticipantServiceAsync by lazy {
        RoomParticipantServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val roomRecordings: RoomRecordingServiceAsync by lazy {
        RoomRecordingServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val rooms: RoomServiceAsync by lazy { RoomServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val seti: SetiServiceAsync by lazy { SetiServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val shortCodes: ShortCodeServiceAsync by lazy {
        ShortCodeServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val simCardDataUsageNotifications: SimCardDataUsageNotificationServiceAsync by lazy {
        SimCardDataUsageNotificationServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val simCardGroups: SimCardGroupServiceAsync by lazy {
        SimCardGroupServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val simCardOrderPreview: SimCardOrderPreviewServiceAsync by lazy {
        SimCardOrderPreviewServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val simCardOrders: SimCardOrderServiceAsync by lazy {
        SimCardOrderServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val simCards: SimCardServiceAsync by lazy {
        SimCardServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val siprecConnectors: SiprecConnectorServiceAsync by lazy {
        SiprecConnectorServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val storage: StorageServiceAsync by lazy {
        StorageServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val subNumberOrders: SubNumberOrderServiceAsync by lazy {
        SubNumberOrderServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val subNumberOrdersReport: SubNumberOrdersReportServiceAsync by lazy {
        SubNumberOrdersReportServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val telephonyCredentials: TelephonyCredentialServiceAsync by lazy {
        TelephonyCredentialServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val texml: TexmlServiceAsync by lazy {
        TexmlServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val texmlApplications: TexmlApplicationServiceAsync by lazy {
        TexmlApplicationServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val textToSpeech: TextToSpeechServiceAsync by lazy {
        TextToSpeechServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val usageReports: UsageReportServiceAsync by lazy {
        UsageReportServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val userAddresses: UserAddressServiceAsync by lazy {
        UserAddressServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val userTags: UserTagServiceAsync by lazy {
        UserTagServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val verifications: VerificationServiceAsync by lazy {
        VerificationServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val verifiedNumbers: VerifiedNumberServiceAsync by lazy {
        VerifiedNumberServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val verifyProfiles: VerifyProfileServiceAsync by lazy {
        VerifyProfileServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val virtualCrossConnects: VirtualCrossConnectServiceAsync by lazy {
        VirtualCrossConnectServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val virtualCrossConnectsCoverage: VirtualCrossConnectsCoverageServiceAsync by lazy {
        VirtualCrossConnectsCoverageServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val webhookDeliveries: WebhookDeliveryServiceAsync by lazy {
        WebhookDeliveryServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val wireguardInterfaces: WireguardInterfaceServiceAsync by lazy {
        WireguardInterfaceServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val wireguardPeers: WireguardPeerServiceAsync by lazy {
        WireguardPeerServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val wireless: WirelessServiceAsync by lazy {
        WirelessServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val wirelessBlocklistValues: WirelessBlocklistValueServiceAsync by lazy {
        WirelessBlocklistValueServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val wirelessBlocklists: WirelessBlocklistServiceAsync by lazy {
        WirelessBlocklistServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val wellKnown: WellKnownServiceAsync by lazy {
        WellKnownServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val inexplicitNumberOrders: InexplicitNumberOrderServiceAsync by lazy {
        InexplicitNumberOrderServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val mobilePhoneNumbers: MobilePhoneNumberServiceAsync by lazy {
        MobilePhoneNumberServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val mobileVoiceConnections: MobileVoiceConnectionServiceAsync by lazy {
        MobileVoiceConnectionServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val messaging10dlc: Messaging10dlcServiceAsync by lazy {
        Messaging10dlcServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val organizations: OrganizationServiceAsync by lazy {
        OrganizationServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val alphanumericSenderIds: AlphanumericSenderIdServiceAsync by lazy {
        AlphanumericSenderIdServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val messagingProfileMetrics: MessagingProfileMetricServiceAsync by lazy {
        MessagingProfileMetricServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val sessionAnalysis: SessionAnalysisServiceAsync by lazy {
        SessionAnalysisServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val whatsapp: WhatsappServiceAsync by lazy {
        WhatsappServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val whatsappMessageTemplates: WhatsappMessageTemplateServiceAsync by lazy {
        WhatsappMessageTemplateServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val x402: X402ServiceAsync by lazy { X402ServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val voiceClones: VoiceCloneServiceAsync by lazy {
        VoiceCloneServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val voiceDesigns: VoiceDesignServiceAsync by lazy {
        VoiceDesignServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val trafficPolicyProfiles: TrafficPolicyProfileServiceAsync by lazy {
        TrafficPolicyProfileServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val enterprises: EnterpriseServiceAsync by lazy {
        EnterpriseServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val reputation: ReputationServiceAsync by lazy {
        ReputationServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val termsOfService: TermsOfServiceServiceAsync by lazy {
        TermsOfServiceServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val pronunciationDicts: PronunciationDictServiceAsync by lazy {
        PronunciationDictServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val uacConnections: UacConnectionServiceAsync by lazy {
        UacConnectionServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val voiceSdkCallReports: VoiceSdkCallReportServiceAsync by lazy {
        VoiceSdkCallReportServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val callReasons: CallReasonServiceAsync by lazy {
        CallReasonServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val dir: DirServiceAsync by lazy { DirServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val infringementClaims: InfringementClaimServiceAsync by lazy {
        InfringementClaimServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val emailBlocks: EmailBlockServiceAsync by lazy {
        EmailBlockServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val emailDomains: EmailDomainServiceAsync by lazy {
        EmailDomainServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val emailEvents: EmailEventServiceAsync by lazy {
        EmailEventServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val emailInboxes: EmailInboxServiceAsync by lazy {
        EmailInboxServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val emailMessages: EmailMessageServiceAsync by lazy {
        EmailMessageServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val emailTemplates: EmailTemplateServiceAsync by lazy {
        EmailTemplateServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val emailThreads: EmailThreadServiceAsync by lazy {
        EmailThreadServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val emailUnsubscribeGroups: EmailUnsubscribeGroupServiceAsync by lazy {
        EmailUnsubscribeGroupServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val emailValidations: EmailValidationServiceAsync by lazy {
        EmailValidationServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val pricing: PricingServiceAsync by lazy {
        PricingServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val webSearch: WebSearchServiceAsync by lazy {
        WebSearchServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val meetingSessions: MeetingSessionServiceAsync by lazy {
        MeetingSessionServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val externalRequirements: ExternalRequirementServiceAsync by lazy {
        ExternalRequirementServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val compute: ComputeServiceAsync by lazy {
        ComputeServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val noiseSuppressionEngines: NoiseSuppressionEngineServiceAsync by lazy {
        NoiseSuppressionEngineServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val botChallenge: BotChallengeServiceAsync by lazy {
        BotChallengeServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val botSessions: BotSessionServiceAsync by lazy {
        BotSessionServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val botSignup: BotSignupServiceAsync by lazy {
        BotSignupServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val machinePayments: MachinePaymentServiceAsync by lazy {
        MachinePaymentServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val spendLimits: SpendLimitServiceAsync by lazy {
        SpendLimitServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val llmTokenGateway: LlmTokenGatewayServiceAsync by lazy {
        LlmTokenGatewayServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val sipRegistrationStatus: SipRegistrationStatusServiceAsync by lazy {
        SipRegistrationStatusServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val dialMetrics: DialMetricServiceAsync by lazy {
        DialMetricServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val tailscaleSubnetRouters: TailscaleSubnetRouterServiceAsync by lazy {
        TailscaleSubnetRouterServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val artifactDownloads: ArtifactDownloadServiceAsync by lazy {
        ArtifactDownloadServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val email: EmailServiceAsync by lazy {
        EmailServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val networkRoutes: NetworkRouteServiceAsync by lazy {
        NetworkRouteServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val payConnectors: PayConnectorServiceAsync by lazy {
        PayConnectorServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val tunnels: TunnelServiceAsync by lazy {
        TunnelServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val userProfile: UserProfileServiceAsync by lazy {
        UserProfileServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val agentGateways: AgentGatewayServiceAsync by lazy {
        AgentGatewayServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val calendarConnections: CalendarConnectionServiceAsync by lazy {
        CalendarConnectionServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val meetingBot: MeetingBotServiceAsync by lazy {
        MeetingBotServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val dnsServers: DnsServerServiceAsync by lazy {
        DnsServerServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val iam: IamServiceAsync by lazy { IamServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val sttIntegrations: SttIntegrationServiceAsync by lazy {
        SttIntegrationServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val audioWatermarkDetections: AudioWatermarkDetectionServiceAsync by lazy {
        AudioWatermarkDetectionServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val agentRepos: AgentRepoServiceAsync by lazy {
        AgentRepoServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val meetingBotLoginGroups: MeetingBotLoginGroupServiceAsync by lazy {
        MeetingBotLoginGroupServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val voiceSamples: VoiceSampleServiceAsync by lazy {
        VoiceSampleServiceAsyncImpl(clientOptionsWithUserAgent)
    }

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

        private val browserSessions: BrowserSessionServiceAsync.WithRawResponse by lazy {
            BrowserSessionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val legacy: LegacyServiceAsync.WithRawResponse by lazy {
            LegacyServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val oauth: OAuthServiceAsync.WithRawResponse by lazy {
            OAuthServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val oauthClients: OAuthClientServiceAsync.WithRawResponse by lazy {
            OAuthClientServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val oauthGrants: OAuthGrantServiceAsync.WithRawResponse by lazy {
            OAuthGrantServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val webhooks: WebhookServiceAsync.WithRawResponse by lazy {
            WebhookServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val accessIpAddress: AccessIpAddressServiceAsync.WithRawResponse by lazy {
            AccessIpAddressServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val accessIpRanges: AccessIpRangeServiceAsync.WithRawResponse by lazy {
            AccessIpRangeServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val actions: ActionServiceAsync.WithRawResponse by lazy {
            ActionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val addresses: AddressServiceAsync.WithRawResponse by lazy {
            AddressServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val advancedOrders: AdvancedOrderServiceAsync.WithRawResponse by lazy {
            AdvancedOrderServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val ai: AiServiceAsync.WithRawResponse by lazy {
            AiServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val auditEvents: AuditEventServiceAsync.WithRawResponse by lazy {
            AuditEventServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val authenticationProviders:
            AuthenticationProviderServiceAsync.WithRawResponse by lazy {
            AuthenticationProviderServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val availablePhoneNumberBlocks:
            AvailablePhoneNumberBlockServiceAsync.WithRawResponse by lazy {
            AvailablePhoneNumberBlockServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val availablePhoneNumbers:
            AvailablePhoneNumberServiceAsync.WithRawResponse by lazy {
            AvailablePhoneNumberServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val balance: BalanceServiceAsync.WithRawResponse by lazy {
            BalanceServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val billingGroups: BillingGroupServiceAsync.WithRawResponse by lazy {
            BillingGroupServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val bulkSimCardActions: BulkSimCardActionServiceAsync.WithRawResponse by lazy {
            BulkSimCardActionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val bundlePricing: BundlePricingServiceAsync.WithRawResponse by lazy {
            BundlePricingServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val callControlApplications:
            CallControlApplicationServiceAsync.WithRawResponse by lazy {
            CallControlApplicationServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val callEvents: CallEventServiceAsync.WithRawResponse by lazy {
            CallEventServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val calls: CallServiceAsync.WithRawResponse by lazy {
            CallServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val channelZones: ChannelZoneServiceAsync.WithRawResponse by lazy {
            ChannelZoneServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val chargesBreakdown: ChargesBreakdownServiceAsync.WithRawResponse by lazy {
            ChargesBreakdownServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val chargesSummary: ChargesSummaryServiceAsync.WithRawResponse by lazy {
            ChargesSummaryServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val comments: CommentServiceAsync.WithRawResponse by lazy {
            CommentServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val conferences: ConferenceServiceAsync.WithRawResponse by lazy {
            ConferenceServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val connections: ConnectionServiceAsync.WithRawResponse by lazy {
            ConnectionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val countryCoverage: CountryCoverageServiceAsync.WithRawResponse by lazy {
            CountryCoverageServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val credentialConnections:
            CredentialConnectionServiceAsync.WithRawResponse by lazy {
            CredentialConnectionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val customStorageCredentials:
            CustomStorageCredentialServiceAsync.WithRawResponse by lazy {
            CustomStorageCredentialServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val customerServiceRecords:
            CustomerServiceRecordServiceAsync.WithRawResponse by lazy {
            CustomerServiceRecordServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val detailRecords: DetailRecordServiceAsync.WithRawResponse by lazy {
            DetailRecordServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val dialogflowConnections:
            DialogflowConnectionServiceAsync.WithRawResponse by lazy {
            DialogflowConnectionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val documentLinks: DocumentLinkServiceAsync.WithRawResponse by lazy {
            DocumentLinkServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val documents: DocumentServiceAsync.WithRawResponse by lazy {
            DocumentServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val dynamicEmergencyAddresses:
            DynamicEmergencyAddressServiceAsync.WithRawResponse by lazy {
            DynamicEmergencyAddressServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val dynamicEmergencyEndpoints:
            DynamicEmergencyEndpointServiceAsync.WithRawResponse by lazy {
            DynamicEmergencyEndpointServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val externalConnections: ExternalConnectionServiceAsync.WithRawResponse by lazy {
            ExternalConnectionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val faxApplications: FaxApplicationServiceAsync.WithRawResponse by lazy {
            FaxApplicationServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val faxes: FaxServiceAsync.WithRawResponse by lazy {
            FaxServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val fqdnConnections: FqdnConnectionServiceAsync.WithRawResponse by lazy {
            FqdnConnectionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val fqdns: FqdnServiceAsync.WithRawResponse by lazy {
            FqdnServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val globalIpAllowedPorts: GlobalIpAllowedPortServiceAsync.WithRawResponse by lazy {
            GlobalIpAllowedPortServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val globalIpAssignments: GlobalIpAssignmentServiceAsync.WithRawResponse by lazy {
            GlobalIpAssignmentServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val globalIpAssignmentsUsage:
            GlobalIpAssignmentsUsageServiceAsync.WithRawResponse by lazy {
            GlobalIpAssignmentsUsageServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val globalIpHealthCheckTypes:
            GlobalIpHealthCheckTypeServiceAsync.WithRawResponse by lazy {
            GlobalIpHealthCheckTypeServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val globalIpHealthChecks: GlobalIpHealthCheckServiceAsync.WithRawResponse by lazy {
            GlobalIpHealthCheckServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val globalIpLatency: GlobalIpLatencyServiceAsync.WithRawResponse by lazy {
            GlobalIpLatencyServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val globalIpProtocols: GlobalIpProtocolServiceAsync.WithRawResponse by lazy {
            GlobalIpProtocolServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val globalIps: GlobalIpServiceAsync.WithRawResponse by lazy {
            GlobalIpServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val inboundChannels: InboundChannelServiceAsync.WithRawResponse by lazy {
            InboundChannelServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val integrationSecrets: IntegrationSecretServiceAsync.WithRawResponse by lazy {
            IntegrationSecretServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val inventoryCoverage: InventoryCoverageServiceAsync.WithRawResponse by lazy {
            InventoryCoverageServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val invoices: InvoiceServiceAsync.WithRawResponse by lazy {
            InvoiceServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val ipConnections: IpConnectionServiceAsync.WithRawResponse by lazy {
            IpConnectionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val ips: IpServiceAsync.WithRawResponse by lazy {
            IpServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val ledgerBillingGroupReports:
            LedgerBillingGroupReportServiceAsync.WithRawResponse by lazy {
            LedgerBillingGroupReportServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val list: ListServiceAsync.WithRawResponse by lazy {
            ListServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val managedAccounts: ManagedAccountServiceAsync.WithRawResponse by lazy {
            ManagedAccountServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val media: MediaServiceAsync.WithRawResponse by lazy {
            MediaServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val messages: MessageServiceAsync.WithRawResponse by lazy {
            MessageServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val messaging: MessagingServiceAsync.WithRawResponse by lazy {
            MessagingServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val messagingHostedNumberOrders:
            MessagingHostedNumberOrderServiceAsync.WithRawResponse by lazy {
            MessagingHostedNumberOrderServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val messagingHostedNumbers:
            MessagingHostedNumberServiceAsync.WithRawResponse by lazy {
            MessagingHostedNumberServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val messagingNumbersBulkUpdates:
            MessagingNumbersBulkUpdateServiceAsync.WithRawResponse by lazy {
            MessagingNumbersBulkUpdateServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val messagingOptouts: MessagingOptoutServiceAsync.WithRawResponse by lazy {
            MessagingOptoutServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val messagingProfiles: MessagingProfileServiceAsync.WithRawResponse by lazy {
            MessagingProfileServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val messagingTollfree: MessagingTollfreeServiceAsync.WithRawResponse by lazy {
            MessagingTollfreeServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val messagingUrlDomains: MessagingUrlDomainServiceAsync.WithRawResponse by lazy {
            MessagingUrlDomainServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val mobileNetworkOperators:
            MobileNetworkOperatorServiceAsync.WithRawResponse by lazy {
            MobileNetworkOperatorServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val mobilePushCredentials:
            MobilePushCredentialServiceAsync.WithRawResponse by lazy {
            MobilePushCredentialServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val networkCoverage: NetworkCoverageServiceAsync.WithRawResponse by lazy {
            NetworkCoverageServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val networks: NetworkServiceAsync.WithRawResponse by lazy {
            NetworkServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val notificationChannels: NotificationChannelServiceAsync.WithRawResponse by lazy {
            NotificationChannelServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val notificationEventConditions:
            NotificationEventConditionServiceAsync.WithRawResponse by lazy {
            NotificationEventConditionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val notificationEvents: NotificationEventServiceAsync.WithRawResponse by lazy {
            NotificationEventServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val notificationProfiles: NotificationProfileServiceAsync.WithRawResponse by lazy {
            NotificationProfileServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val notificationSettings: NotificationSettingServiceAsync.WithRawResponse by lazy {
            NotificationSettingServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val numberBlockOrders: NumberBlockOrderServiceAsync.WithRawResponse by lazy {
            NumberBlockOrderServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val numberLookup: NumberLookupServiceAsync.WithRawResponse by lazy {
            NumberLookupServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val numberOrderPhoneNumbers:
            NumberOrderPhoneNumberServiceAsync.WithRawResponse by lazy {
            NumberOrderPhoneNumberServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val numberOrders: NumberOrderServiceAsync.WithRawResponse by lazy {
            NumberOrderServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val numberReservations: NumberReservationServiceAsync.WithRawResponse by lazy {
            NumberReservationServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val numbersFeatures: NumbersFeatureServiceAsync.WithRawResponse by lazy {
            NumbersFeatureServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val operatorConnect: OperatorConnectServiceAsync.WithRawResponse by lazy {
            OperatorConnectServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val otaUpdates: OtaUpdateServiceAsync.WithRawResponse by lazy {
            OtaUpdateServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val outboundVoiceProfiles:
            OutboundVoiceProfileServiceAsync.WithRawResponse by lazy {
            OutboundVoiceProfileServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val payment: PaymentServiceAsync.WithRawResponse by lazy {
            PaymentServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val phoneNumberBlocks: PhoneNumberBlockServiceAsync.WithRawResponse by lazy {
            PhoneNumberBlockServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val phoneNumbers: PhoneNumberServiceAsync.WithRawResponse by lazy {
            PhoneNumberServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val phoneNumbersRegulatoryRequirements:
            PhoneNumbersRegulatoryRequirementServiceAsync.WithRawResponse by lazy {
            PhoneNumbersRegulatoryRequirementServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val portabilityChecks: PortabilityCheckServiceAsync.WithRawResponse by lazy {
            PortabilityCheckServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val porting: PortingServiceAsync.WithRawResponse by lazy {
            PortingServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val portingOrders: PortingOrderServiceAsync.WithRawResponse by lazy {
            PortingOrderServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val portingPhoneNumbers: PortingPhoneNumberServiceAsync.WithRawResponse by lazy {
            PortingPhoneNumberServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val portouts: PortoutServiceAsync.WithRawResponse by lazy {
            PortoutServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val privateWirelessGateways:
            PrivateWirelessGatewayServiceAsync.WithRawResponse by lazy {
            PrivateWirelessGatewayServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val publicInternetGateways:
            PublicInternetGatewayServiceAsync.WithRawResponse by lazy {
            PublicInternetGatewayServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val queues: QueueServiceAsync.WithRawResponse by lazy {
            QueueServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val rcs: RcServiceAsync.WithRawResponse by lazy {
            RcServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val recordingTranscriptions:
            RecordingTranscriptionServiceAsync.WithRawResponse by lazy {
            RecordingTranscriptionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val recordings: RecordingServiceAsync.WithRawResponse by lazy {
            RecordingServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val regions: RegionServiceAsync.WithRawResponse by lazy {
            RegionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val regulatoryRequirements:
            RegulatoryRequirementServiceAsync.WithRawResponse by lazy {
            RegulatoryRequirementServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val reports: ReportServiceAsync.WithRawResponse by lazy {
            ReportServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val speechToText: SpeechToTextServiceAsync.WithRawResponse by lazy {
            SpeechToTextServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val requirementGroups: RequirementGroupServiceAsync.WithRawResponse by lazy {
            RequirementGroupServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val requirementTypes: RequirementTypeServiceAsync.WithRawResponse by lazy {
            RequirementTypeServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val requirements: RequirementServiceAsync.WithRawResponse by lazy {
            RequirementServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val roomCompositions: RoomCompositionServiceAsync.WithRawResponse by lazy {
            RoomCompositionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val roomParticipants: RoomParticipantServiceAsync.WithRawResponse by lazy {
            RoomParticipantServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val roomRecordings: RoomRecordingServiceAsync.WithRawResponse by lazy {
            RoomRecordingServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val rooms: RoomServiceAsync.WithRawResponse by lazy {
            RoomServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val seti: SetiServiceAsync.WithRawResponse by lazy {
            SetiServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val shortCodes: ShortCodeServiceAsync.WithRawResponse by lazy {
            ShortCodeServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val simCardDataUsageNotifications:
            SimCardDataUsageNotificationServiceAsync.WithRawResponse by lazy {
            SimCardDataUsageNotificationServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val simCardGroups: SimCardGroupServiceAsync.WithRawResponse by lazy {
            SimCardGroupServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val simCardOrderPreview: SimCardOrderPreviewServiceAsync.WithRawResponse by lazy {
            SimCardOrderPreviewServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val simCardOrders: SimCardOrderServiceAsync.WithRawResponse by lazy {
            SimCardOrderServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val simCards: SimCardServiceAsync.WithRawResponse by lazy {
            SimCardServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val siprecConnectors: SiprecConnectorServiceAsync.WithRawResponse by lazy {
            SiprecConnectorServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val storage: StorageServiceAsync.WithRawResponse by lazy {
            StorageServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val subNumberOrders: SubNumberOrderServiceAsync.WithRawResponse by lazy {
            SubNumberOrderServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val subNumberOrdersReport:
            SubNumberOrdersReportServiceAsync.WithRawResponse by lazy {
            SubNumberOrdersReportServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val telephonyCredentials: TelephonyCredentialServiceAsync.WithRawResponse by lazy {
            TelephonyCredentialServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val texml: TexmlServiceAsync.WithRawResponse by lazy {
            TexmlServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val texmlApplications: TexmlApplicationServiceAsync.WithRawResponse by lazy {
            TexmlApplicationServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val textToSpeech: TextToSpeechServiceAsync.WithRawResponse by lazy {
            TextToSpeechServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val usageReports: UsageReportServiceAsync.WithRawResponse by lazy {
            UsageReportServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val userAddresses: UserAddressServiceAsync.WithRawResponse by lazy {
            UserAddressServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val userTags: UserTagServiceAsync.WithRawResponse by lazy {
            UserTagServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val verifications: VerificationServiceAsync.WithRawResponse by lazy {
            VerificationServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val verifiedNumbers: VerifiedNumberServiceAsync.WithRawResponse by lazy {
            VerifiedNumberServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val verifyProfiles: VerifyProfileServiceAsync.WithRawResponse by lazy {
            VerifyProfileServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val virtualCrossConnects: VirtualCrossConnectServiceAsync.WithRawResponse by lazy {
            VirtualCrossConnectServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val virtualCrossConnectsCoverage:
            VirtualCrossConnectsCoverageServiceAsync.WithRawResponse by lazy {
            VirtualCrossConnectsCoverageServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val webhookDeliveries: WebhookDeliveryServiceAsync.WithRawResponse by lazy {
            WebhookDeliveryServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val wireguardInterfaces: WireguardInterfaceServiceAsync.WithRawResponse by lazy {
            WireguardInterfaceServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val wireguardPeers: WireguardPeerServiceAsync.WithRawResponse by lazy {
            WireguardPeerServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val wireless: WirelessServiceAsync.WithRawResponse by lazy {
            WirelessServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val wirelessBlocklistValues:
            WirelessBlocklistValueServiceAsync.WithRawResponse by lazy {
            WirelessBlocklistValueServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val wirelessBlocklists: WirelessBlocklistServiceAsync.WithRawResponse by lazy {
            WirelessBlocklistServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val wellKnown: WellKnownServiceAsync.WithRawResponse by lazy {
            WellKnownServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val inexplicitNumberOrders:
            InexplicitNumberOrderServiceAsync.WithRawResponse by lazy {
            InexplicitNumberOrderServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val mobilePhoneNumbers: MobilePhoneNumberServiceAsync.WithRawResponse by lazy {
            MobilePhoneNumberServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val mobileVoiceConnections:
            MobileVoiceConnectionServiceAsync.WithRawResponse by lazy {
            MobileVoiceConnectionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val messaging10dlc: Messaging10dlcServiceAsync.WithRawResponse by lazy {
            Messaging10dlcServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val organizations: OrganizationServiceAsync.WithRawResponse by lazy {
            OrganizationServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val alphanumericSenderIds:
            AlphanumericSenderIdServiceAsync.WithRawResponse by lazy {
            AlphanumericSenderIdServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val messagingProfileMetrics:
            MessagingProfileMetricServiceAsync.WithRawResponse by lazy {
            MessagingProfileMetricServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val sessionAnalysis: SessionAnalysisServiceAsync.WithRawResponse by lazy {
            SessionAnalysisServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val whatsapp: WhatsappServiceAsync.WithRawResponse by lazy {
            WhatsappServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val whatsappMessageTemplates:
            WhatsappMessageTemplateServiceAsync.WithRawResponse by lazy {
            WhatsappMessageTemplateServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val x402: X402ServiceAsync.WithRawResponse by lazy {
            X402ServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val voiceClones: VoiceCloneServiceAsync.WithRawResponse by lazy {
            VoiceCloneServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val voiceDesigns: VoiceDesignServiceAsync.WithRawResponse by lazy {
            VoiceDesignServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val trafficPolicyProfiles:
            TrafficPolicyProfileServiceAsync.WithRawResponse by lazy {
            TrafficPolicyProfileServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val enterprises: EnterpriseServiceAsync.WithRawResponse by lazy {
            EnterpriseServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val reputation: ReputationServiceAsync.WithRawResponse by lazy {
            ReputationServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val termsOfService: TermsOfServiceServiceAsync.WithRawResponse by lazy {
            TermsOfServiceServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val pronunciationDicts: PronunciationDictServiceAsync.WithRawResponse by lazy {
            PronunciationDictServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val uacConnections: UacConnectionServiceAsync.WithRawResponse by lazy {
            UacConnectionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val voiceSdkCallReports: VoiceSdkCallReportServiceAsync.WithRawResponse by lazy {
            VoiceSdkCallReportServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val callReasons: CallReasonServiceAsync.WithRawResponse by lazy {
            CallReasonServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val dir: DirServiceAsync.WithRawResponse by lazy {
            DirServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val infringementClaims: InfringementClaimServiceAsync.WithRawResponse by lazy {
            InfringementClaimServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val emailBlocks: EmailBlockServiceAsync.WithRawResponse by lazy {
            EmailBlockServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val emailDomains: EmailDomainServiceAsync.WithRawResponse by lazy {
            EmailDomainServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val emailEvents: EmailEventServiceAsync.WithRawResponse by lazy {
            EmailEventServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val emailInboxes: EmailInboxServiceAsync.WithRawResponse by lazy {
            EmailInboxServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val emailMessages: EmailMessageServiceAsync.WithRawResponse by lazy {
            EmailMessageServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val emailTemplates: EmailTemplateServiceAsync.WithRawResponse by lazy {
            EmailTemplateServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val emailThreads: EmailThreadServiceAsync.WithRawResponse by lazy {
            EmailThreadServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val emailUnsubscribeGroups:
            EmailUnsubscribeGroupServiceAsync.WithRawResponse by lazy {
            EmailUnsubscribeGroupServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val emailValidations: EmailValidationServiceAsync.WithRawResponse by lazy {
            EmailValidationServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val pricing: PricingServiceAsync.WithRawResponse by lazy {
            PricingServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val webSearch: WebSearchServiceAsync.WithRawResponse by lazy {
            WebSearchServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val meetingSessions: MeetingSessionServiceAsync.WithRawResponse by lazy {
            MeetingSessionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val externalRequirements: ExternalRequirementServiceAsync.WithRawResponse by lazy {
            ExternalRequirementServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val compute: ComputeServiceAsync.WithRawResponse by lazy {
            ComputeServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val noiseSuppressionEngines:
            NoiseSuppressionEngineServiceAsync.WithRawResponse by lazy {
            NoiseSuppressionEngineServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val botChallenge: BotChallengeServiceAsync.WithRawResponse by lazy {
            BotChallengeServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val botSessions: BotSessionServiceAsync.WithRawResponse by lazy {
            BotSessionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val botSignup: BotSignupServiceAsync.WithRawResponse by lazy {
            BotSignupServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val machinePayments: MachinePaymentServiceAsync.WithRawResponse by lazy {
            MachinePaymentServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val spendLimits: SpendLimitServiceAsync.WithRawResponse by lazy {
            SpendLimitServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val llmTokenGateway: LlmTokenGatewayServiceAsync.WithRawResponse by lazy {
            LlmTokenGatewayServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val sipRegistrationStatus:
            SipRegistrationStatusServiceAsync.WithRawResponse by lazy {
            SipRegistrationStatusServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val dialMetrics: DialMetricServiceAsync.WithRawResponse by lazy {
            DialMetricServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val tailscaleSubnetRouters:
            TailscaleSubnetRouterServiceAsync.WithRawResponse by lazy {
            TailscaleSubnetRouterServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val artifactDownloads: ArtifactDownloadServiceAsync.WithRawResponse by lazy {
            ArtifactDownloadServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val email: EmailServiceAsync.WithRawResponse by lazy {
            EmailServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val networkRoutes: NetworkRouteServiceAsync.WithRawResponse by lazy {
            NetworkRouteServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val payConnectors: PayConnectorServiceAsync.WithRawResponse by lazy {
            PayConnectorServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val tunnels: TunnelServiceAsync.WithRawResponse by lazy {
            TunnelServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val userProfile: UserProfileServiceAsync.WithRawResponse by lazy {
            UserProfileServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val agentGateways: AgentGatewayServiceAsync.WithRawResponse by lazy {
            AgentGatewayServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val calendarConnections: CalendarConnectionServiceAsync.WithRawResponse by lazy {
            CalendarConnectionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val meetingBot: MeetingBotServiceAsync.WithRawResponse by lazy {
            MeetingBotServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val dnsServers: DnsServerServiceAsync.WithRawResponse by lazy {
            DnsServerServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val iam: IamServiceAsync.WithRawResponse by lazy {
            IamServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val sttIntegrations: SttIntegrationServiceAsync.WithRawResponse by lazy {
            SttIntegrationServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val audioWatermarkDetections:
            AudioWatermarkDetectionServiceAsync.WithRawResponse by lazy {
            AudioWatermarkDetectionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val agentRepos: AgentRepoServiceAsync.WithRawResponse by lazy {
            AgentRepoServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val meetingBotLoginGroups:
            MeetingBotLoginGroupServiceAsync.WithRawResponse by lazy {
            MeetingBotLoginGroupServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val voiceSamples: VoiceSampleServiceAsync.WithRawResponse by lazy {
            VoiceSampleServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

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
