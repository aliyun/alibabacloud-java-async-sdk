// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.alidns20150109;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.alidns20150109.models.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;

import java.util.concurrent.CompletableFuture;

public interface AsyncClient extends SdkAutoCloseable {

    static DefaultAsyncClientBuilder builder() {
        return new DefaultAsyncClientBuilder();
    }

    static AsyncClient create() {
        return builder().build();
    }

    /**
     * <b>description</b> :
     * <p>The IP addresses in each IP address segment must meet the following condition: EndIp &gt;= StartIp.
     * The IP address ranges of all IP address segments in all custom lines under a domain name must not overlap.</p>
     * 
     * @param request the request parameters of AddCustomLine  AddCustomLineRequest
     * @return AddCustomLineResponse
     */
    CompletableFuture<AddCustomLineResponse> addCustomLine(AddCustomLineRequest request);

    /**
     * @param request the request parameters of AddDnsCacheDomain  AddDnsCacheDomainRequest
     * @return AddDnsCacheDomainResponse
     */
    CompletableFuture<AddDnsCacheDomainResponse> addDnsCacheDomain(AddDnsCacheDomainRequest request);

    /**
     * @param request the request parameters of AddDnsGtmAccessStrategy  AddDnsGtmAccessStrategyRequest
     * @return AddDnsGtmAccessStrategyResponse
     */
    CompletableFuture<AddDnsGtmAccessStrategyResponse> addDnsGtmAccessStrategy(AddDnsGtmAccessStrategyRequest request);

    /**
     * @param request the request parameters of AddDnsGtmAddressPool  AddDnsGtmAddressPoolRequest
     * @return AddDnsGtmAddressPoolResponse
     */
    CompletableFuture<AddDnsGtmAddressPoolResponse> addDnsGtmAddressPool(AddDnsGtmAddressPoolRequest request);

    /**
     * <b>description</b> :
     * <hr>
     * 
     * @param request the request parameters of AddDnsGtmMonitor  AddDnsGtmMonitorRequest
     * @return AddDnsGtmMonitorResponse
     */
    CompletableFuture<AddDnsGtmMonitorResponse> addDnsGtmMonitor(AddDnsGtmMonitorRequest request);

    /**
     * <b>description</b> :
     * <p>For information about domain name validity, see:
     * &lt;props=&quot;china&quot;&gt;<a href="https://help.aliyun.com/document_detail/67788.html">Domain name validity</a>.
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/doc-detail/67788.htm">Domain name validity</a>.</p>
     * 
     * @param request the request parameters of AddDomain  AddDomainRequest
     * @return AddDomainResponse
     */
    CompletableFuture<AddDomainResponse> addDomain(AddDomainRequest request);

    /**
     * @param request the request parameters of AddDomainBackup  AddDomainBackupRequest
     * @return AddDomainBackupResponse
     */
    CompletableFuture<AddDomainBackupResponse> addDomainBackup(AddDomainBackupRequest request);

    /**
     * @param request the request parameters of AddDomainGroup  AddDomainGroupRequest
     * @return AddDomainGroupResponse
     */
    CompletableFuture<AddDomainGroupResponse> addDomainGroup(AddDomainGroupRequest request);

    /**
     * @param request the request parameters of AddDomainRecord  AddDomainRecordRequest
     * @return AddDomainRecordResponse
     */
    CompletableFuture<AddDomainRecordResponse> addDomainRecord(AddDomainRecordRequest request);

    /**
     * @param request the request parameters of AddGtmAccessStrategy  AddGtmAccessStrategyRequest
     * @return AddGtmAccessStrategyResponse
     */
    CompletableFuture<AddGtmAccessStrategyResponse> addGtmAccessStrategy(AddGtmAccessStrategyRequest request);

    /**
     * @param request the request parameters of AddGtmAddressPool  AddGtmAddressPoolRequest
     * @return AddGtmAddressPoolResponse
     */
    CompletableFuture<AddGtmAddressPoolResponse> addGtmAddressPool(AddGtmAddressPoolRequest request);

    /**
     * @param request the request parameters of AddGtmMonitor  AddGtmMonitorRequest
     * @return AddGtmMonitorResponse
     */
    CompletableFuture<AddGtmMonitorResponse> addGtmMonitor(AddGtmMonitorRequest request);

    /**
     * @param request the request parameters of AddGtmRecoveryPlan  AddGtmRecoveryPlanRequest
     * @return AddGtmRecoveryPlanResponse
     */
    CompletableFuture<AddGtmRecoveryPlanResponse> addGtmRecoveryPlan(AddGtmRecoveryPlanRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can specify the domain name (DomainName), page number (PageNumber), and number of entries per page (PageSize) to query the DNS record list of a domain name.</li>
     * <li>You can specify the host record keyword (RRKeyWord), record type keyword (TypeKeyWord), or record value keyword (ValueKeyWord) to query DNS records that contain the specified keyword.</li>
     * <li>By default, the DNS record list is sorted in descending order of the time when the records were added.</li>
     * <li>You can specify the ID of a domain name group (GroupId). All domain names represent all domain names, and the default group represents domain names that are not assigned to any group.</li>
     * </ul>
     * 
     * @param request the request parameters of AddRecursionRecord  AddRecursionRecordRequest
     * @return AddRecursionRecordResponse
     */
    CompletableFuture<AddRecursionRecordResponse> addRecursionRecord(AddRecursionRecordRequest request);

    /**
     * <b>description</b> :
     * <p>The end IP address of each IP range must be greater than or equal to the start IP address.
     * The IP address ranges of all IP ranges in all custom lines for a domain name cannot overlap.</p>
     * 
     * @param request the request parameters of AddRecursionZone  AddRecursionZoneRequest
     * @return AddRecursionZoneResponse
     */
    CompletableFuture<AddRecursionZoneResponse> addRecursionZone(AddRecursionZoneRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation adds the serverHold attribute for a specified domain name.</li>
     * </ul>
     * 
     * @param request the request parameters of AddRspDomainServerHoldStatusForGateway  AddRspDomainServerHoldStatusForGatewayRequest
     * @return AddRspDomainServerHoldStatusForGatewayResponse
     */
    CompletableFuture<AddRspDomainServerHoldStatusForGatewayResponse> addRspDomainServerHoldStatusForGateway(AddRspDomainServerHoldStatusForGatewayRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <ul>
     * <li>This operation adds the serverHold status information for a specified domain name.</li>
     * </ul>
     * 
     * @param request the request parameters of AddRspDomainServerHoldStatusForGatewayOte  AddRspDomainServerHoldStatusForGatewayOteRequest
     * @return AddRspDomainServerHoldStatusForGatewayOteResponse
     */
    CompletableFuture<AddRspDomainServerHoldStatusForGatewayOteResponse> addRspDomainServerHoldStatusForGatewayOte(AddRspDomainServerHoldStatusForGatewayOteRequest request);

    /**
     * <b>description</b> :
     * <p>An instance is considered a new instance if its ID starts with \&quot;dns-\&quot;. New instances support multiple domain names. You can call this operation to bind domain names directly to the instance. An error occurs if the number of domain names exceeds the instance\&quot;s limit.
     * An instance is considered a legacy instance if its ID does not start with \&quot;dns-\&quot;. Legacy instances support only one domain name. If you call this operation on a legacy instance that already has a domain name, the existing domain name is replaced.</p>
     * 
     * @param request the request parameters of BindInstanceDomains  BindInstanceDomainsRequest
     * @return BindInstanceDomainsResponse
     */
    CompletableFuture<BindInstanceDomainsResponse> bindInstanceDomains(BindInstanceDomainsRequest request);

    /**
     * <b>description</b> :
     * <p>You can specify the ID of a domain name group (GroupId). The All Domains group contains all domain names, while the Default group contains domain names that are not assigned to any group.</p>
     * 
     * @param request the request parameters of ChangeDomainGroup  ChangeDomainGroupRequest
     * @return ChangeDomainGroupResponse
     */
    CompletableFuture<ChangeDomainGroupResponse> changeDomainGroup(ChangeDomainGroupRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li><strong>Call this operation regardless of whether the Alibaba Cloud DNS instance is currently bound to a domain name. To unbind a domain name from the instance, also call this operation and leave NewDomain empty.</strong></li>
     * <li><strong>This operation applies to legacy instances. For instances of new editions, such as Personal Edition, Enterprise Standard Edition, and Enterprise Ultimate Edition, call the BindInstanceDomains operation.</strong></li>
     * </ul>
     * 
     * @param request the request parameters of ChangeDomainOfDnsProduct  ChangeDomainOfDnsProductRequest
     * @return ChangeDomainOfDnsProductResponse
     */
    CompletableFuture<ChangeDomainOfDnsProductResponse> changeDomainOfDnsProduct(ChangeDomainOfDnsProductRequest request);

    /**
     * @param request the request parameters of CopyGtmConfig  CopyGtmConfigRequest
     * @return CopyGtmConfigResponse
     */
    CompletableFuture<CopyGtmConfigResponse> copyGtmConfig(CopyGtmConfigRequest request);

    /**
     * @param request the request parameters of CreateAtiAgentRegisterInfo  CreateAtiAgentRegisterInfoRequest
     * @return CreateAtiAgentRegisterInfoResponse
     */
    CompletableFuture<CreateAtiAgentRegisterInfoResponse> createAtiAgentRegisterInfo(CreateAtiAgentRegisterInfoRequest request);

    /**
     * @param request the request parameters of CreateAtiAgentRegisterInfoAcmeChallengeRecord  CreateAtiAgentRegisterInfoAcmeChallengeRecordRequest
     * @return CreateAtiAgentRegisterInfoAcmeChallengeRecordResponse
     */
    CompletableFuture<CreateAtiAgentRegisterInfoAcmeChallengeRecordResponse> createAtiAgentRegisterInfoAcmeChallengeRecord(CreateAtiAgentRegisterInfoAcmeChallengeRecordRequest request);

    /**
     * @param request the request parameters of CreateAtiRegistrant  CreateAtiRegistrantRequest
     * @return CreateAtiRegistrantResponse
     */
    CompletableFuture<CreateAtiRegistrantResponse> createAtiRegistrant(CreateAtiRegistrantRequest request);

    /**
     * @param request the request parameters of CreateCloudGtmAddress  CreateCloudGtmAddressRequest
     * @return CreateCloudGtmAddressResponse
     */
    CompletableFuture<CreateCloudGtmAddressResponse> createCloudGtmAddress(CreateCloudGtmAddressRequest request);

    /**
     * @param request the request parameters of CreateCloudGtmAddressPool  CreateCloudGtmAddressPoolRequest
     * @return CreateCloudGtmAddressPoolResponse
     */
    CompletableFuture<CreateCloudGtmAddressPoolResponse> createCloudGtmAddressPool(CreateCloudGtmAddressPoolRequest request);

    /**
     * @param request the request parameters of CreateCloudGtmInstanceConfig  CreateCloudGtmInstanceConfigRequest
     * @return CreateCloudGtmInstanceConfigResponse
     */
    CompletableFuture<CreateCloudGtmInstanceConfigResponse> createCloudGtmInstanceConfig(CreateCloudGtmInstanceConfigRequest request);

    /**
     * @param request the request parameters of CreateCloudGtmMonitorTemplate  CreateCloudGtmMonitorTemplateRequest
     * @return CreateCloudGtmMonitorTemplateResponse
     */
    CompletableFuture<CreateCloudGtmMonitorTemplateResponse> createCloudGtmMonitorTemplate(CreateCloudGtmMonitorTemplateRequest request);

    /**
     * @param request the request parameters of CreatePdnsAppKey  CreatePdnsAppKeyRequest
     * @return CreatePdnsAppKeyResponse
     */
    CompletableFuture<CreatePdnsAppKeyResponse> createPdnsAppKey(CreatePdnsAppKeyRequest request);

    /**
     * @param request the request parameters of CreatePdnsUdpIpSegment  CreatePdnsUdpIpSegmentRequest
     * @return CreatePdnsUdpIpSegmentResponse
     */
    CompletableFuture<CreatePdnsUdpIpSegmentResponse> createPdnsUdpIpSegment(CreatePdnsUdpIpSegmentRequest request);

    /**
     * @param request the request parameters of DeleteAtiAgentRegisterInfo  DeleteAtiAgentRegisterInfoRequest
     * @return DeleteAtiAgentRegisterInfoResponse
     */
    CompletableFuture<DeleteAtiAgentRegisterInfoResponse> deleteAtiAgentRegisterInfo(DeleteAtiAgentRegisterInfoRequest request);

    /**
     * @param request the request parameters of DeleteAtiRegistrant  DeleteAtiRegistrantRequest
     * @return DeleteAtiRegistrantResponse
     */
    CompletableFuture<DeleteAtiRegistrantResponse> deleteAtiRegistrant(DeleteAtiRegistrantRequest request);

    /**
     * @param request the request parameters of DeleteCloudGtmAddress  DeleteCloudGtmAddressRequest
     * @return DeleteCloudGtmAddressResponse
     */
    CompletableFuture<DeleteCloudGtmAddressResponse> deleteCloudGtmAddress(DeleteCloudGtmAddressRequest request);

    /**
     * @param request the request parameters of DeleteCloudGtmAddressPool  DeleteCloudGtmAddressPoolRequest
     * @return DeleteCloudGtmAddressPoolResponse
     */
    CompletableFuture<DeleteCloudGtmAddressPoolResponse> deleteCloudGtmAddressPool(DeleteCloudGtmAddressPoolRequest request);

    /**
     * @param request the request parameters of DeleteCloudGtmInstanceConfig  DeleteCloudGtmInstanceConfigRequest
     * @return DeleteCloudGtmInstanceConfigResponse
     */
    CompletableFuture<DeleteCloudGtmInstanceConfigResponse> deleteCloudGtmInstanceConfig(DeleteCloudGtmInstanceConfigRequest request);

    /**
     * @param request the request parameters of DeleteCloudGtmMonitorTemplate  DeleteCloudGtmMonitorTemplateRequest
     * @return DeleteCloudGtmMonitorTemplateResponse
     */
    CompletableFuture<DeleteCloudGtmMonitorTemplateResponse> deleteCloudGtmMonitorTemplate(DeleteCloudGtmMonitorTemplateRequest request);

    /**
     * @param request the request parameters of DeleteCustomLines  DeleteCustomLinesRequest
     * @return DeleteCustomLinesResponse
     */
    CompletableFuture<DeleteCustomLinesResponse> deleteCustomLines(DeleteCustomLinesRequest request);

    /**
     * @param request the request parameters of DeleteDnsCacheDomain  DeleteDnsCacheDomainRequest
     * @return DeleteDnsCacheDomainResponse
     */
    CompletableFuture<DeleteDnsCacheDomainResponse> deleteDnsCacheDomain(DeleteDnsCacheDomainRequest request);

    /**
     * @param request the request parameters of DeleteDnsGtmAccessStrategy  DeleteDnsGtmAccessStrategyRequest
     * @return DeleteDnsGtmAccessStrategyResponse
     */
    CompletableFuture<DeleteDnsGtmAccessStrategyResponse> deleteDnsGtmAccessStrategy(DeleteDnsGtmAccessStrategyRequest request);

    /**
     * @param request the request parameters of DeleteDnsGtmAddressPool  DeleteDnsGtmAddressPoolRequest
     * @return DeleteDnsGtmAddressPoolResponse
     */
    CompletableFuture<DeleteDnsGtmAddressPoolResponse> deleteDnsGtmAddressPool(DeleteDnsGtmAddressPoolRequest request);

    /**
     * @param request the request parameters of DeleteDomain  DeleteDomainRequest
     * @return DeleteDomainResponse
     */
    CompletableFuture<DeleteDomainResponse> deleteDomain(DeleteDomainRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>The default group cannot be deleted.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DeleteDomainGroup  DeleteDomainGroupRequest
     * @return DeleteDomainGroupResponse
     */
    CompletableFuture<DeleteDomainGroupResponse> deleteDomainGroup(DeleteDomainGroupRequest request);

    /**
     * @param request the request parameters of DeleteDomainRecord  DeleteDomainRecordRequest
     * @return DeleteDomainRecordResponse
     */
    CompletableFuture<DeleteDomainRecordResponse> deleteDomainRecord(DeleteDomainRecordRequest request);

    /**
     * @param request the request parameters of DeleteGtmAccessStrategy  DeleteGtmAccessStrategyRequest
     * @return DeleteGtmAccessStrategyResponse
     */
    CompletableFuture<DeleteGtmAccessStrategyResponse> deleteGtmAccessStrategy(DeleteGtmAccessStrategyRequest request);

    /**
     * @param request the request parameters of DeleteGtmAddressPool  DeleteGtmAddressPoolRequest
     * @return DeleteGtmAddressPoolResponse
     */
    CompletableFuture<DeleteGtmAddressPoolResponse> deleteGtmAddressPool(DeleteGtmAddressPoolRequest request);

    /**
     * @param request the request parameters of DeleteGtmRecoveryPlan  DeleteGtmRecoveryPlanRequest
     * @return DeleteGtmRecoveryPlanResponse
     */
    CompletableFuture<DeleteGtmRecoveryPlanResponse> deleteGtmRecoveryPlan(DeleteGtmRecoveryPlanRequest request);

    /**
     * @param request the request parameters of DeleteRecursionRecord  DeleteRecursionRecordRequest
     * @return DeleteRecursionRecordResponse
     */
    CompletableFuture<DeleteRecursionRecordResponse> deleteRecursionRecord(DeleteRecursionRecordRequest request);

    /**
     * <b>description</b> :
     * <p>If a zone contains locked DNS records, this operation does not delete them.</p>
     * 
     * @param request the request parameters of DeleteRecursionZone  DeleteRecursionZoneRequest
     * @return DeleteRecursionZoneResponse
     */
    CompletableFuture<DeleteRecursionZoneResponse> deleteRecursionZone(DeleteRecursionZoneRequest request);

    /**
     * <b>description</b> :
     * <p>Locked DNS records will not be deleted.</p>
     * 
     * @param request the request parameters of DeleteSubDomainRecords  DeleteSubDomainRecordsRequest
     * @return DeleteSubDomainRecordsResponse
     */
    CompletableFuture<DeleteSubDomainRecordsResponse> deleteSubDomainRecords(DeleteSubDomainRecordsRequest request);

    /**
     * @param request the request parameters of DescribeAtiAgentRegisterInfo  DescribeAtiAgentRegisterInfoRequest
     * @return DescribeAtiAgentRegisterInfoResponse
     */
    CompletableFuture<DescribeAtiAgentRegisterInfoResponse> describeAtiAgentRegisterInfo(DescribeAtiAgentRegisterInfoRequest request);

    /**
     * @param request the request parameters of DescribeAtiAgentRegisterInfoMarket  DescribeAtiAgentRegisterInfoMarketRequest
     * @return DescribeAtiAgentRegisterInfoMarketResponse
     */
    CompletableFuture<DescribeAtiAgentRegisterInfoMarketResponse> describeAtiAgentRegisterInfoMarket(DescribeAtiAgentRegisterInfoMarketRequest request);

    /**
     * @param request the request parameters of DescribeAtiAlertSettings  DescribeAtiAlertSettingsRequest
     * @return DescribeAtiAlertSettingsResponse
     */
    CompletableFuture<DescribeAtiAlertSettingsResponse> describeAtiAlertSettings(DescribeAtiAlertSettingsRequest request);

    /**
     * @param request the request parameters of DescribeAtiCertificate  DescribeAtiCertificateRequest
     * @return DescribeAtiCertificateResponse
     */
    CompletableFuture<DescribeAtiCertificateResponse> describeAtiCertificate(DescribeAtiCertificateRequest request);

    /**
     * @param request the request parameters of DescribeAtiRegistrant  DescribeAtiRegistrantRequest
     * @return DescribeAtiRegistrantResponse
     */
    CompletableFuture<DescribeAtiRegistrantResponse> describeAtiRegistrant(DescribeAtiRegistrantRequest request);

    /**
     * @param request the request parameters of DescribeBatchResultCount  DescribeBatchResultCountRequest
     * @return DescribeBatchResultCountResponse
     */
    CompletableFuture<DescribeBatchResultCountResponse> describeBatchResultCount(DescribeBatchResultCountRequest request);

    /**
     * <b>description</b> :
     * <p><em>Prerequisite: You can call this operation after the batch task is complete.</em>*</p>
     * 
     * @param request the request parameters of DescribeBatchResultDetail  DescribeBatchResultDetailRequest
     * @return DescribeBatchResultDetailResponse
     */
    CompletableFuture<DescribeBatchResultDetailResponse> describeBatchResultDetail(DescribeBatchResultDetailRequest request);

    /**
     * @param request the request parameters of DescribeCloudGtmAddress  DescribeCloudGtmAddressRequest
     * @return DescribeCloudGtmAddressResponse
     */
    CompletableFuture<DescribeCloudGtmAddressResponse> describeCloudGtmAddress(DescribeCloudGtmAddressRequest request);

    /**
     * @param request the request parameters of DescribeCloudGtmAddressPool  DescribeCloudGtmAddressPoolRequest
     * @return DescribeCloudGtmAddressPoolResponse
     */
    CompletableFuture<DescribeCloudGtmAddressPoolResponse> describeCloudGtmAddressPool(DescribeCloudGtmAddressPoolRequest request);

    /**
     * @param request the request parameters of DescribeCloudGtmAddressPoolReference  DescribeCloudGtmAddressPoolReferenceRequest
     * @return DescribeCloudGtmAddressPoolReferenceResponse
     */
    CompletableFuture<DescribeCloudGtmAddressPoolReferenceResponse> describeCloudGtmAddressPoolReference(DescribeCloudGtmAddressPoolReferenceRequest request);

    /**
     * @param request the request parameters of DescribeCloudGtmAddressReference  DescribeCloudGtmAddressReferenceRequest
     * @return DescribeCloudGtmAddressReferenceResponse
     */
    CompletableFuture<DescribeCloudGtmAddressReferenceResponse> describeCloudGtmAddressReference(DescribeCloudGtmAddressReferenceRequest request);

    /**
     * @param request the request parameters of DescribeCloudGtmGlobalAlert  DescribeCloudGtmGlobalAlertRequest
     * @return DescribeCloudGtmGlobalAlertResponse
     */
    CompletableFuture<DescribeCloudGtmGlobalAlertResponse> describeCloudGtmGlobalAlert(DescribeCloudGtmGlobalAlertRequest request);

    /**
     * @param request the request parameters of DescribeCloudGtmInstanceConfigAlert  DescribeCloudGtmInstanceConfigAlertRequest
     * @return DescribeCloudGtmInstanceConfigAlertResponse
     */
    CompletableFuture<DescribeCloudGtmInstanceConfigAlertResponse> describeCloudGtmInstanceConfigAlert(DescribeCloudGtmInstanceConfigAlertRequest request);

    /**
     * @param request the request parameters of DescribeCloudGtmInstanceConfigFullInfo  DescribeCloudGtmInstanceConfigFullInfoRequest
     * @return DescribeCloudGtmInstanceConfigFullInfoResponse
     */
    CompletableFuture<DescribeCloudGtmInstanceConfigFullInfoResponse> describeCloudGtmInstanceConfigFullInfo(DescribeCloudGtmInstanceConfigFullInfoRequest request);

    /**
     * @param request the request parameters of DescribeCloudGtmMonitorTemplate  DescribeCloudGtmMonitorTemplateRequest
     * @return DescribeCloudGtmMonitorTemplateResponse
     */
    CompletableFuture<DescribeCloudGtmMonitorTemplateResponse> describeCloudGtmMonitorTemplate(DescribeCloudGtmMonitorTemplateRequest request);

    /**
     * @param request the request parameters of DescribeCloudGtmSummary  DescribeCloudGtmSummaryRequest
     * @return DescribeCloudGtmSummaryResponse
     */
    CompletableFuture<DescribeCloudGtmSummaryResponse> describeCloudGtmSummary(DescribeCloudGtmSummaryRequest request);

    /**
     * @param request the request parameters of DescribeCloudGtmSystemLines  DescribeCloudGtmSystemLinesRequest
     * @return DescribeCloudGtmSystemLinesResponse
     */
    CompletableFuture<DescribeCloudGtmSystemLinesResponse> describeCloudGtmSystemLines(DescribeCloudGtmSystemLinesRequest request);

    /**
     * @param request the request parameters of DescribeCustomLine  DescribeCustomLineRequest
     * @return DescribeCustomLineResponse
     */
    CompletableFuture<DescribeCustomLineResponse> describeCustomLine(DescribeCustomLineRequest request);

    /**
     * @param request the request parameters of DescribeCustomLines  DescribeCustomLinesRequest
     * @return DescribeCustomLinesResponse
     */
    CompletableFuture<DescribeCustomLinesResponse> describeCustomLines(DescribeCustomLinesRequest request);

    /**
     * @param request the request parameters of DescribeDNSSLBSubDomains  DescribeDNSSLBSubDomainsRequest
     * @return DescribeDNSSLBSubDomainsResponse
     */
    CompletableFuture<DescribeDNSSLBSubDomainsResponse> describeDNSSLBSubDomains(DescribeDNSSLBSubDomainsRequest request);

    /**
     * @param request the request parameters of DescribeDnsCacheDomains  DescribeDnsCacheDomainsRequest
     * @return DescribeDnsCacheDomainsResponse
     */
    CompletableFuture<DescribeDnsCacheDomainsResponse> describeDnsCacheDomains(DescribeDnsCacheDomainsRequest request);

    /**
     * @param request the request parameters of DescribeDnsGtmAccessStrategies  DescribeDnsGtmAccessStrategiesRequest
     * @return DescribeDnsGtmAccessStrategiesResponse
     */
    CompletableFuture<DescribeDnsGtmAccessStrategiesResponse> describeDnsGtmAccessStrategies(DescribeDnsGtmAccessStrategiesRequest request);

    /**
     * @param request the request parameters of DescribeDnsGtmAccessStrategy  DescribeDnsGtmAccessStrategyRequest
     * @return DescribeDnsGtmAccessStrategyResponse
     */
    CompletableFuture<DescribeDnsGtmAccessStrategyResponse> describeDnsGtmAccessStrategy(DescribeDnsGtmAccessStrategyRequest request);

    /**
     * @param request the request parameters of DescribeDnsGtmAccessStrategyAvailableConfig  DescribeDnsGtmAccessStrategyAvailableConfigRequest
     * @return DescribeDnsGtmAccessStrategyAvailableConfigResponse
     */
    CompletableFuture<DescribeDnsGtmAccessStrategyAvailableConfigResponse> describeDnsGtmAccessStrategyAvailableConfig(DescribeDnsGtmAccessStrategyAvailableConfigRequest request);

    /**
     * @param request the request parameters of DescribeDnsGtmAddrAttributeInfo  DescribeDnsGtmAddrAttributeInfoRequest
     * @return DescribeDnsGtmAddrAttributeInfoResponse
     */
    CompletableFuture<DescribeDnsGtmAddrAttributeInfoResponse> describeDnsGtmAddrAttributeInfo(DescribeDnsGtmAddrAttributeInfoRequest request);

    /**
     * @param request the request parameters of DescribeDnsGtmAddressPoolAvailableConfig  DescribeDnsGtmAddressPoolAvailableConfigRequest
     * @return DescribeDnsGtmAddressPoolAvailableConfigResponse
     */
    CompletableFuture<DescribeDnsGtmAddressPoolAvailableConfigResponse> describeDnsGtmAddressPoolAvailableConfig(DescribeDnsGtmAddressPoolAvailableConfigRequest request);

    /**
     * @param request the request parameters of DescribeDnsGtmAvailableAlertGroup  DescribeDnsGtmAvailableAlertGroupRequest
     * @return DescribeDnsGtmAvailableAlertGroupResponse
     */
    CompletableFuture<DescribeDnsGtmAvailableAlertGroupResponse> describeDnsGtmAvailableAlertGroup(DescribeDnsGtmAvailableAlertGroupRequest request);

    /**
     * @param request the request parameters of DescribeDnsGtmInstance  DescribeDnsGtmInstanceRequest
     * @return DescribeDnsGtmInstanceResponse
     */
    CompletableFuture<DescribeDnsGtmInstanceResponse> describeDnsGtmInstance(DescribeDnsGtmInstanceRequest request);

    /**
     * @param request the request parameters of DescribeDnsGtmInstanceAddressPool  DescribeDnsGtmInstanceAddressPoolRequest
     * @return DescribeDnsGtmInstanceAddressPoolResponse
     */
    CompletableFuture<DescribeDnsGtmInstanceAddressPoolResponse> describeDnsGtmInstanceAddressPool(DescribeDnsGtmInstanceAddressPoolRequest request);

    /**
     * @param request the request parameters of DescribeDnsGtmInstanceAddressPools  DescribeDnsGtmInstanceAddressPoolsRequest
     * @return DescribeDnsGtmInstanceAddressPoolsResponse
     */
    CompletableFuture<DescribeDnsGtmInstanceAddressPoolsResponse> describeDnsGtmInstanceAddressPools(DescribeDnsGtmInstanceAddressPoolsRequest request);

    /**
     * @param request the request parameters of DescribeDnsGtmInstanceStatus  DescribeDnsGtmInstanceStatusRequest
     * @return DescribeDnsGtmInstanceStatusResponse
     */
    CompletableFuture<DescribeDnsGtmInstanceStatusResponse> describeDnsGtmInstanceStatus(DescribeDnsGtmInstanceStatusRequest request);

    /**
     * @param request the request parameters of DescribeDnsGtmInstanceSystemCname  DescribeDnsGtmInstanceSystemCnameRequest
     * @return DescribeDnsGtmInstanceSystemCnameResponse
     */
    CompletableFuture<DescribeDnsGtmInstanceSystemCnameResponse> describeDnsGtmInstanceSystemCname(DescribeDnsGtmInstanceSystemCnameRequest request);

    /**
     * @param request the request parameters of DescribeDnsGtmInstances  DescribeDnsGtmInstancesRequest
     * @return DescribeDnsGtmInstancesResponse
     */
    CompletableFuture<DescribeDnsGtmInstancesResponse> describeDnsGtmInstances(DescribeDnsGtmInstancesRequest request);

    /**
     * @param request the request parameters of DescribeDnsGtmLogs  DescribeDnsGtmLogsRequest
     * @return DescribeDnsGtmLogsResponse
     */
    CompletableFuture<DescribeDnsGtmLogsResponse> describeDnsGtmLogs(DescribeDnsGtmLogsRequest request);

    /**
     * @param request the request parameters of DescribeDnsGtmMonitorAvailableConfig  DescribeDnsGtmMonitorAvailableConfigRequest
     * @return DescribeDnsGtmMonitorAvailableConfigResponse
     */
    CompletableFuture<DescribeDnsGtmMonitorAvailableConfigResponse> describeDnsGtmMonitorAvailableConfig(DescribeDnsGtmMonitorAvailableConfigRequest request);

    /**
     * @param request the request parameters of DescribeDnsGtmMonitorConfig  DescribeDnsGtmMonitorConfigRequest
     * @return DescribeDnsGtmMonitorConfigResponse
     */
    CompletableFuture<DescribeDnsGtmMonitorConfigResponse> describeDnsGtmMonitorConfig(DescribeDnsGtmMonitorConfigRequest request);

    /**
     * @param request the request parameters of DescribeDnsProductInstance  DescribeDnsProductInstanceRequest
     * @return DescribeDnsProductInstanceResponse
     */
    CompletableFuture<DescribeDnsProductInstanceResponse> describeDnsProductInstance(DescribeDnsProductInstanceRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p><strong>If no domain name is included in the response parameters, it indicates that no domain name is bound to the Alibaba Cloud DNS product.</strong></p>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeDnsProductInstances  DescribeDnsProductInstancesRequest
     * @return DescribeDnsProductInstancesResponse
     */
    CompletableFuture<DescribeDnsProductInstancesResponse> describeDnsProductInstances(DescribeDnsProductInstancesRequest request);

    /**
     * @param request the request parameters of DescribeDohAccountStatistics  DescribeDohAccountStatisticsRequest
     * @return DescribeDohAccountStatisticsResponse
     */
    CompletableFuture<DescribeDohAccountStatisticsResponse> describeDohAccountStatistics(DescribeDohAccountStatisticsRequest request);

    /**
     * @param request the request parameters of DescribeDohDomainStatistics  DescribeDohDomainStatisticsRequest
     * @return DescribeDohDomainStatisticsResponse
     */
    CompletableFuture<DescribeDohDomainStatisticsResponse> describeDohDomainStatistics(DescribeDohDomainStatisticsRequest request);

    /**
     * @param request the request parameters of DescribeDohDomainStatisticsSummary  DescribeDohDomainStatisticsSummaryRequest
     * @return DescribeDohDomainStatisticsSummaryResponse
     */
    CompletableFuture<DescribeDohDomainStatisticsSummaryResponse> describeDohDomainStatisticsSummary(DescribeDohDomainStatisticsSummaryRequest request);

    /**
     * @param request the request parameters of DescribeDohSubDomainStatistics  DescribeDohSubDomainStatisticsRequest
     * @return DescribeDohSubDomainStatisticsResponse
     */
    CompletableFuture<DescribeDohSubDomainStatisticsResponse> describeDohSubDomainStatistics(DescribeDohSubDomainStatisticsRequest request);

    /**
     * @param request the request parameters of DescribeDohSubDomainStatisticsSummary  DescribeDohSubDomainStatisticsSummaryRequest
     * @return DescribeDohSubDomainStatisticsSummaryResponse
     */
    CompletableFuture<DescribeDohSubDomainStatisticsSummaryResponse> describeDohSubDomainStatisticsSummary(DescribeDohSubDomainStatisticsSummaryRequest request);

    /**
     * @param request the request parameters of DescribeDohUserInfo  DescribeDohUserInfoRequest
     * @return DescribeDohUserInfoResponse
     */
    CompletableFuture<DescribeDohUserInfoResponse> describeDohUserInfo(DescribeDohUserInfoRequest request);

    /**
     * @param request the request parameters of DescribeDomainDnssecInfo  DescribeDomainDnssecInfoRequest
     * @return DescribeDomainDnssecInfoResponse
     */
    CompletableFuture<DescribeDomainDnssecInfoResponse> describeDomainDnssecInfo(DescribeDomainDnssecInfoRequest request);

    /**
     * @param request the request parameters of DescribeDomainGroups  DescribeDomainGroupsRequest
     * @return DescribeDomainGroupsResponse
     */
    CompletableFuture<DescribeDomainGroupsResponse> describeDomainGroups(DescribeDomainGroupsRequest request);

    /**
     * <b>description</b> :
     * <p>In this example, the instance bound to the domain name is Enterprise Ultimate Edition. For line enumeration information, refer to the return value of RecordLines.</p>
     * 
     * @param request the request parameters of DescribeDomainInfo  DescribeDomainInfoRequest
     * @return DescribeDomainInfoResponse
     */
    CompletableFuture<DescribeDomainInfoResponse> describeDomainInfo(DescribeDomainInfoRequest request);

    /**
     * @param request the request parameters of DescribeDomainLogs  DescribeDomainLogsRequest
     * @return DescribeDomainLogsResponse
     */
    CompletableFuture<DescribeDomainLogsResponse> describeDomainLogs(DescribeDomainLogsRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>This operation directly queries the authoritative server of the domain name registry to retrieve the DNS server names for the domain name. An error may be returned if the domain name is inactive. For example, if the domain name has a serverHold or clientHold status, or has not passed identity verification.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DescribeDomainNs  DescribeDomainNsRequest
     * @return DescribeDomainNsResponse
     */
    CompletableFuture<DescribeDomainNsResponse> describeDomainNs(DescribeDomainNsRequest request);

    /**
     * @param request the request parameters of DescribeDomainRecordInfo  DescribeDomainRecordInfoRequest
     * @return DescribeDomainRecordInfoResponse
     */
    CompletableFuture<DescribeDomainRecordInfoResponse> describeDomainRecordInfo(DescribeDomainRecordInfoRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can specify the domain name (DomainName), page number (PageNumber), and page size (PageSize) to retrieve a list of DNS records.</li>
     * <li>You can specify a keyword for the host record (RRKeyWord), record type (TypeKeyWord), or record value (ValueKeyWord) to query DNS records that contain the keyword.</li>
     * <li>By default, DNS records are sorted in descending order by the time they were added.</li>
     * <li>You can specify a domain group ID (GroupId) to query the DNS records in a specific group.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDomainRecords  DescribeDomainRecordsRequest
     * @return DescribeDomainRecordsResponse
     */
    CompletableFuture<DescribeDomainRecordsResponse> describeDomainRecords(DescribeDomainRecordsRequest request);

    /**
     * @param request the request parameters of DescribeDomainResolveStatisticsSummary  DescribeDomainResolveStatisticsSummaryRequest
     * @return DescribeDomainResolveStatisticsSummaryResponse
     */
    CompletableFuture<DescribeDomainResolveStatisticsSummaryResponse> describeDomainResolveStatisticsSummary(DescribeDomainResolveStatisticsSummaryRequest request);

    /**
     * <b>description</b> :
     * <p>The statistical dimension for real-time data is hourly.</p>
     * 
     * @param request the request parameters of DescribeDomainStatistics  DescribeDomainStatisticsRequest
     * @return DescribeDomainStatisticsResponse
     */
    CompletableFuture<DescribeDomainStatisticsResponse> describeDomainStatistics(DescribeDomainStatisticsRequest request);

    /**
     * @param request the request parameters of DescribeDomainStatisticsSummary  DescribeDomainStatisticsSummaryRequest
     * @return DescribeDomainStatisticsSummaryResponse
     */
    CompletableFuture<DescribeDomainStatisticsSummaryResponse> describeDomainStatisticsSummary(DescribeDomainStatisticsSummaryRequest request);

    /**
     * <b>description</b> :
     * <ol>
     * <li>You can specify the page number (PageNumber) and the number of entries per page (PageSize) to retrieve the domain name list.</li>
     * <li>You can specify a keyword (KeyWord) to query domain names that contain the keyword.</li>
     * <li>By default, the domain name list is sorted in descending order of the time when the domain names were added.</li>
     * <li>You can specify a domain name group ID (GroupId). All domain names represent all domains, and the default group represents domain names that are not assigned to any group.</li>
     * </ol>
     * 
     * @param request the request parameters of DescribeDomains  DescribeDomainsRequest
     * @return DescribeDomainsResponse
     */
    CompletableFuture<DescribeDomainsResponse> describeDomains(DescribeDomainsRequest request);

    /**
     * @param request the request parameters of DescribeGtmAccessStrategies  DescribeGtmAccessStrategiesRequest
     * @return DescribeGtmAccessStrategiesResponse
     */
    CompletableFuture<DescribeGtmAccessStrategiesResponse> describeGtmAccessStrategies(DescribeGtmAccessStrategiesRequest request);

    /**
     * @param request the request parameters of DescribeGtmAccessStrategy  DescribeGtmAccessStrategyRequest
     * @return DescribeGtmAccessStrategyResponse
     */
    CompletableFuture<DescribeGtmAccessStrategyResponse> describeGtmAccessStrategy(DescribeGtmAccessStrategyRequest request);

    /**
     * @param request the request parameters of DescribeGtmAccessStrategyAvailableConfig  DescribeGtmAccessStrategyAvailableConfigRequest
     * @return DescribeGtmAccessStrategyAvailableConfigResponse
     */
    CompletableFuture<DescribeGtmAccessStrategyAvailableConfigResponse> describeGtmAccessStrategyAvailableConfig(DescribeGtmAccessStrategyAvailableConfigRequest request);

    /**
     * @param request the request parameters of DescribeGtmAvailableAlertGroup  DescribeGtmAvailableAlertGroupRequest
     * @return DescribeGtmAvailableAlertGroupResponse
     */
    CompletableFuture<DescribeGtmAvailableAlertGroupResponse> describeGtmAvailableAlertGroup(DescribeGtmAvailableAlertGroupRequest request);

    /**
     * @param request the request parameters of DescribeGtmInstance  DescribeGtmInstanceRequest
     * @return DescribeGtmInstanceResponse
     */
    CompletableFuture<DescribeGtmInstanceResponse> describeGtmInstance(DescribeGtmInstanceRequest request);

    /**
     * @param request the request parameters of DescribeGtmInstanceAddressPool  DescribeGtmInstanceAddressPoolRequest
     * @return DescribeGtmInstanceAddressPoolResponse
     */
    CompletableFuture<DescribeGtmInstanceAddressPoolResponse> describeGtmInstanceAddressPool(DescribeGtmInstanceAddressPoolRequest request);

    /**
     * @param request the request parameters of DescribeGtmInstanceAddressPools  DescribeGtmInstanceAddressPoolsRequest
     * @return DescribeGtmInstanceAddressPoolsResponse
     */
    CompletableFuture<DescribeGtmInstanceAddressPoolsResponse> describeGtmInstanceAddressPools(DescribeGtmInstanceAddressPoolsRequest request);

    /**
     * @param request the request parameters of DescribeGtmInstanceStatus  DescribeGtmInstanceStatusRequest
     * @return DescribeGtmInstanceStatusResponse
     */
    CompletableFuture<DescribeGtmInstanceStatusResponse> describeGtmInstanceStatus(DescribeGtmInstanceStatusRequest request);

    /**
     * @param request the request parameters of DescribeGtmInstanceSystemCname  DescribeGtmInstanceSystemCnameRequest
     * @return DescribeGtmInstanceSystemCnameResponse
     */
    CompletableFuture<DescribeGtmInstanceSystemCnameResponse> describeGtmInstanceSystemCname(DescribeGtmInstanceSystemCnameRequest request);

    /**
     * @param request the request parameters of DescribeGtmInstances  DescribeGtmInstancesRequest
     * @return DescribeGtmInstancesResponse
     */
    CompletableFuture<DescribeGtmInstancesResponse> describeGtmInstances(DescribeGtmInstancesRequest request);

    /**
     * @param request the request parameters of DescribeGtmLogs  DescribeGtmLogsRequest
     * @return DescribeGtmLogsResponse
     */
    CompletableFuture<DescribeGtmLogsResponse> describeGtmLogs(DescribeGtmLogsRequest request);

    /**
     * @param request the request parameters of DescribeGtmMonitorAvailableConfig  DescribeGtmMonitorAvailableConfigRequest
     * @return DescribeGtmMonitorAvailableConfigResponse
     */
    CompletableFuture<DescribeGtmMonitorAvailableConfigResponse> describeGtmMonitorAvailableConfig(DescribeGtmMonitorAvailableConfigRequest request);

    /**
     * @param request the request parameters of DescribeGtmMonitorConfig  DescribeGtmMonitorConfigRequest
     * @return DescribeGtmMonitorConfigResponse
     */
    CompletableFuture<DescribeGtmMonitorConfigResponse> describeGtmMonitorConfig(DescribeGtmMonitorConfigRequest request);

    /**
     * @param request the request parameters of DescribeGtmRecoveryPlan  DescribeGtmRecoveryPlanRequest
     * @return DescribeGtmRecoveryPlanResponse
     */
    CompletableFuture<DescribeGtmRecoveryPlanResponse> describeGtmRecoveryPlan(DescribeGtmRecoveryPlanRequest request);

    /**
     * @param request the request parameters of DescribeGtmRecoveryPlanAvailableConfig  DescribeGtmRecoveryPlanAvailableConfigRequest
     * @return DescribeGtmRecoveryPlanAvailableConfigResponse
     */
    CompletableFuture<DescribeGtmRecoveryPlanAvailableConfigResponse> describeGtmRecoveryPlanAvailableConfig(DescribeGtmRecoveryPlanAvailableConfigRequest request);

    /**
     * @param request the request parameters of DescribeGtmRecoveryPlans  DescribeGtmRecoveryPlansRequest
     * @return DescribeGtmRecoveryPlansResponse
     */
    CompletableFuture<DescribeGtmRecoveryPlansResponse> describeGtmRecoveryPlans(DescribeGtmRecoveryPlansRequest request);

    /**
     * @param request the request parameters of DescribeInstanceDomains  DescribeInstanceDomainsRequest
     * @return DescribeInstanceDomainsResponse
     */
    CompletableFuture<DescribeInstanceDomainsResponse> describeInstanceDomains(DescribeInstanceDomainsRequest request);

    /**
     * <b>description</b> :
     * <p>Only customers who are added to the whitelist can call this API operation. If you need to use this API operation, contact your Alibaba Cloud account manager or apply for whitelist access by submitting a ticket.</p>
     * 
     * @param request the request parameters of DescribeInterAuthStatisticsGlobalOverview  DescribeInterAuthStatisticsGlobalOverviewRequest
     * @return DescribeInterAuthStatisticsGlobalOverviewResponse
     */
    CompletableFuture<DescribeInterAuthStatisticsGlobalOverviewResponse> describeInterAuthStatisticsGlobalOverview(DescribeInterAuthStatisticsGlobalOverviewRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The statistical dimension for real-time data is hourly.</li>
     * <li>This API operation can only be invoked by customers added to the whitelist. To use this API operation, contact your Alibaba Cloud account manager or submit a ticket to apply for whitelist access permissions.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeInterAuthStatisticsHistory  DescribeInterAuthStatisticsHistoryRequest
     * @return DescribeInterAuthStatisticsHistoryResponse
     */
    CompletableFuture<DescribeInterAuthStatisticsHistoryResponse> describeInterAuthStatisticsHistory(DescribeInterAuthStatisticsHistoryRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The statistical dimension for real-time data is by hour.</li>
     * <li>This API operation can only be invoked by customers who have been added to the whitelist. If you need to use this API operation, contact your Alibaba Cloud account manager or submit a ticket to apply for whitelist access permissions.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeInterAuthStatisticsSummary  DescribeInterAuthStatisticsSummaryRequest
     * @return DescribeInterAuthStatisticsSummaryResponse
     */
    CompletableFuture<DescribeInterAuthStatisticsSummaryResponse> describeInterAuthStatisticsSummary(DescribeInterAuthStatisticsSummaryRequest request);

    /**
     * <b>description</b> :
     * <p>Only customers who have been added to the whitelist can invoke this API operation. To use this API operation, contact your Alibaba Cloud account manager or submit a ticket to apply for whitelist access permissions.</p>
     * 
     * @param request the request parameters of DescribeInterAuthStatisticsZoneOverview  DescribeInterAuthStatisticsZoneOverviewRequest
     * @return DescribeInterAuthStatisticsZoneOverviewResponse
     */
    CompletableFuture<DescribeInterAuthStatisticsZoneOverviewResponse> describeInterAuthStatisticsZoneOverview(DescribeInterAuthStatisticsZoneOverviewRequest request);

    /**
     * @param request the request parameters of DescribeInternetDnsLogs  DescribeInternetDnsLogsRequest
     * @return DescribeInternetDnsLogsResponse
     */
    CompletableFuture<DescribeInternetDnsLogsResponse> describeInternetDnsLogs(DescribeInternetDnsLogsRequest request);

    /**
     * @param request the request parameters of DescribeIspFlushCacheInstances  DescribeIspFlushCacheInstancesRequest
     * @return DescribeIspFlushCacheInstancesResponse
     */
    CompletableFuture<DescribeIspFlushCacheInstancesResponse> describeIspFlushCacheInstances(DescribeIspFlushCacheInstancesRequest request);

    /**
     * @param request the request parameters of DescribeIspFlushCacheRemainQuota  DescribeIspFlushCacheRemainQuotaRequest
     * @return DescribeIspFlushCacheRemainQuotaResponse
     */
    CompletableFuture<DescribeIspFlushCacheRemainQuotaResponse> describeIspFlushCacheRemainQuota(DescribeIspFlushCacheRemainQuotaRequest request);

    /**
     * @param request the request parameters of DescribeIspFlushCacheTask  DescribeIspFlushCacheTaskRequest
     * @return DescribeIspFlushCacheTaskResponse
     */
    CompletableFuture<DescribeIspFlushCacheTaskResponse> describeIspFlushCacheTask(DescribeIspFlushCacheTaskRequest request);

    /**
     * @param request the request parameters of DescribeIspFlushCacheTasks  DescribeIspFlushCacheTasksRequest
     * @return DescribeIspFlushCacheTasksResponse
     */
    CompletableFuture<DescribeIspFlushCacheTasksResponse> describeIspFlushCacheTasks(DescribeIspFlushCacheTasksRequest request);

    /**
     * @param request the request parameters of DescribePdnsAccountSummary  DescribePdnsAccountSummaryRequest
     * @return DescribePdnsAccountSummaryResponse
     */
    CompletableFuture<DescribePdnsAccountSummaryResponse> describePdnsAccountSummary(DescribePdnsAccountSummaryRequest request);

    /**
     * @param request the request parameters of DescribePdnsAppKey  DescribePdnsAppKeyRequest
     * @return DescribePdnsAppKeyResponse
     */
    CompletableFuture<DescribePdnsAppKeyResponse> describePdnsAppKey(DescribePdnsAppKeyRequest request);

    /**
     * @param request the request parameters of DescribePdnsAppKeys  DescribePdnsAppKeysRequest
     * @return DescribePdnsAppKeysResponse
     */
    CompletableFuture<DescribePdnsAppKeysResponse> describePdnsAppKeys(DescribePdnsAppKeysRequest request);

    /**
     * @param request the request parameters of DescribePdnsOperateLogs  DescribePdnsOperateLogsRequest
     * @return DescribePdnsOperateLogsResponse
     */
    CompletableFuture<DescribePdnsOperateLogsResponse> describePdnsOperateLogs(DescribePdnsOperateLogsRequest request);

    /**
     * @param request the request parameters of DescribePdnsRequestStatistic  DescribePdnsRequestStatisticRequest
     * @return DescribePdnsRequestStatisticResponse
     */
    CompletableFuture<DescribePdnsRequestStatisticResponse> describePdnsRequestStatistic(DescribePdnsRequestStatisticRequest request);

    /**
     * @param request the request parameters of DescribePdnsRequestStatistics  DescribePdnsRequestStatisticsRequest
     * @return DescribePdnsRequestStatisticsResponse
     */
    CompletableFuture<DescribePdnsRequestStatisticsResponse> describePdnsRequestStatistics(DescribePdnsRequestStatisticsRequest request);

    /**
     * @param request the request parameters of DescribePdnsThreatLogs  DescribePdnsThreatLogsRequest
     * @return DescribePdnsThreatLogsResponse
     */
    CompletableFuture<DescribePdnsThreatLogsResponse> describePdnsThreatLogs(DescribePdnsThreatLogsRequest request);

    /**
     * @param request the request parameters of DescribePdnsThreatStatistic  DescribePdnsThreatStatisticRequest
     * @return DescribePdnsThreatStatisticResponse
     */
    CompletableFuture<DescribePdnsThreatStatisticResponse> describePdnsThreatStatistic(DescribePdnsThreatStatisticRequest request);

    /**
     * @param request the request parameters of DescribePdnsThreatStatistics  DescribePdnsThreatStatisticsRequest
     * @return DescribePdnsThreatStatisticsResponse
     */
    CompletableFuture<DescribePdnsThreatStatisticsResponse> describePdnsThreatStatistics(DescribePdnsThreatStatisticsRequest request);

    /**
     * <b>description</b> :
     * <ol>
     * <li>You can specify the page number (PageNumber) and the number of entries per page (PageSize) to retrieve the domain name list.</li>
     * <li>You can specify a keyword (KeyWord) to query domain names that contain the keyword.</li>
     * <li>By default, the domain name list is sorted by the time when domain names were added, from the most recent to the earliest.</li>
     * <li>You can specify the ID of a domain name group (GroupId). All domain names represent all domain names, and the default group represents domain names that are not assigned to any group.</li>
     * </ol>
     * 
     * @param request the request parameters of DescribePdnsUdpIpSegments  DescribePdnsUdpIpSegmentsRequest
     * @return DescribePdnsUdpIpSegmentsResponse
     */
    CompletableFuture<DescribePdnsUdpIpSegmentsResponse> describePdnsUdpIpSegments(DescribePdnsUdpIpSegmentsRequest request);

    /**
     * @param request the request parameters of DescribePdnsUserInfo  DescribePdnsUserInfoRequest
     * @return DescribePdnsUserInfoResponse
     */
    CompletableFuture<DescribePdnsUserInfoResponse> describePdnsUserInfo(DescribePdnsUserInfoRequest request);

    /**
     * @param request the request parameters of DescribeRecordLogs  DescribeRecordLogsRequest
     * @return DescribeRecordLogsResponse
     */
    CompletableFuture<DescribeRecordLogsResponse> describeRecordLogs(DescribeRecordLogsRequest request);

    /**
     * @param request the request parameters of DescribeRecordResolveStatisticsSummary  DescribeRecordResolveStatisticsSummaryRequest
     * @return DescribeRecordResolveStatisticsSummaryResponse
     */
    CompletableFuture<DescribeRecordResolveStatisticsSummaryResponse> describeRecordResolveStatisticsSummary(DescribeRecordResolveStatisticsSummaryRequest request);

    /**
     * <b>description</b> :
     * <p>Real-time data is collected hourly.</p>
     * 
     * @param request the request parameters of DescribeRecordStatistics  DescribeRecordStatisticsRequest
     * @return DescribeRecordStatisticsResponse
     */
    CompletableFuture<DescribeRecordStatisticsResponse> describeRecordStatistics(DescribeRecordStatisticsRequest request);

    /**
     * @param request the request parameters of DescribeRecordStatisticsSummary  DescribeRecordStatisticsSummaryRequest
     * @return DescribeRecordStatisticsSummaryResponse
     */
    CompletableFuture<DescribeRecordStatisticsSummaryResponse> describeRecordStatisticsSummary(DescribeRecordStatisticsSummaryRequest request);

    /**
     * @param request the request parameters of DescribeRecursionRecord  DescribeRecursionRecordRequest
     * @return DescribeRecursionRecordResponse
     */
    CompletableFuture<DescribeRecursionRecordResponse> describeRecursionRecord(DescribeRecursionRecordRequest request);

    /**
     * <b>description</b> :
     * <p>Real-time data is aggregated on an hourly basis.</p>
     * 
     * @param request the request parameters of DescribeRecursionZone  DescribeRecursionZoneRequest
     * @return DescribeRecursionZoneResponse
     */
    CompletableFuture<DescribeRecursionZoneResponse> describeRecursionZone(DescribeRecursionZoneRequest request);

    /**
     * @param request the request parameters of DescribeSubDomainRecords  DescribeSubDomainRecordsRequest
     * @return DescribeSubDomainRecordsResponse
     */
    CompletableFuture<DescribeSubDomainRecordsResponse> describeSubDomainRecords(DescribeSubDomainRecordsRequest request);

    /**
     * @param request the request parameters of DescribeSupportLines  DescribeSupportLinesRequest
     * @return DescribeSupportLinesResponse
     */
    CompletableFuture<DescribeSupportLinesResponse> describeSupportLines(DescribeSupportLinesRequest request);

    /**
     * @param request the request parameters of DescribeTags  DescribeTagsRequest
     * @return DescribeTagsResponse
     */
    CompletableFuture<DescribeTagsResponse> describeTags(DescribeTagsRequest request);

    /**
     * @param request the request parameters of DescribeTransferDomains  DescribeTransferDomainsRequest
     * @return DescribeTransferDomainsResponse
     */
    CompletableFuture<DescribeTransferDomainsResponse> describeTransferDomains(DescribeTransferDomainsRequest request);

    /**
     * @param request the request parameters of ExecuteGtmRecoveryPlan  ExecuteGtmRecoveryPlanRequest
     * @return ExecuteGtmRecoveryPlanResponse
     */
    CompletableFuture<ExecuteGtmRecoveryPlanResponse> executeGtmRecoveryPlan(ExecuteGtmRecoveryPlanRequest request);

    /**
     * <b>description</b> :
     * <p>For more information about primary and subdomain name levels, see
     * &lt;props=&quot;china&quot;&gt;<a href="https://help.aliyun.com/document_detail/39803.html?spm=a2c4g.2357293.0.0.211f41ffUR1cPb">Domain name levels</a>. For example, if you enter <code>www.abc.com</code>, the output is abc.com.
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/faq-detail/39803.htm">Domain name levels</a>. For example, if you enter <code>www.abc.com</code>, the output is abc.com.</p>
     * 
     * @param request the request parameters of GetMainDomainName  GetMainDomainNameRequest
     * @return GetMainDomainNameResponse
     */
    CompletableFuture<GetMainDomainNameResponse> getMainDomainName(GetMainDomainNameRequest request);

    /**
     * @param request the request parameters of GetTxtRecordForVerify  GetTxtRecordForVerifyRequest
     * @return GetTxtRecordForVerifyResponse
     */
    CompletableFuture<GetTxtRecordForVerifyResponse> getTxtRecordForVerify(GetTxtRecordForVerifyRequest request);

    /**
     * @param request the request parameters of ListAtiAgentRegisterInfos  ListAtiAgentRegisterInfosRequest
     * @return ListAtiAgentRegisterInfosResponse
     */
    CompletableFuture<ListAtiAgentRegisterInfosResponse> listAtiAgentRegisterInfos(ListAtiAgentRegisterInfosRequest request);

    /**
     * @param request the request parameters of ListAtiChangeLogs  ListAtiChangeLogsRequest
     * @return ListAtiChangeLogsResponse
     */
    CompletableFuture<ListAtiChangeLogsResponse> listAtiChangeLogs(ListAtiChangeLogsRequest request);

    /**
     * @param request the request parameters of ListAtiRegistrants  ListAtiRegistrantsRequest
     * @return ListAtiRegistrantsResponse
     */
    CompletableFuture<ListAtiRegistrantsResponse> listAtiRegistrants(ListAtiRegistrantsRequest request);

    /**
     * @param request the request parameters of ListCloudGtmAddressPools  ListCloudGtmAddressPoolsRequest
     * @return ListCloudGtmAddressPoolsResponse
     */
    CompletableFuture<ListCloudGtmAddressPoolsResponse> listCloudGtmAddressPools(ListCloudGtmAddressPoolsRequest request);

    /**
     * @param request the request parameters of ListCloudGtmAddresses  ListCloudGtmAddressesRequest
     * @return ListCloudGtmAddressesResponse
     */
    CompletableFuture<ListCloudGtmAddressesResponse> listCloudGtmAddresses(ListCloudGtmAddressesRequest request);

    /**
     * @param request the request parameters of ListCloudGtmAlertLogs  ListCloudGtmAlertLogsRequest
     * @return ListCloudGtmAlertLogsResponse
     */
    CompletableFuture<ListCloudGtmAlertLogsResponse> listCloudGtmAlertLogs(ListCloudGtmAlertLogsRequest request);

    /**
     * @param request the request parameters of ListCloudGtmAvailableAlertGroups  ListCloudGtmAvailableAlertGroupsRequest
     * @return ListCloudGtmAvailableAlertGroupsResponse
     */
    CompletableFuture<ListCloudGtmAvailableAlertGroupsResponse> listCloudGtmAvailableAlertGroups(ListCloudGtmAvailableAlertGroupsRequest request);

    /**
     * @param request the request parameters of ListCloudGtmInstanceConfigs  ListCloudGtmInstanceConfigsRequest
     * @return ListCloudGtmInstanceConfigsResponse
     */
    CompletableFuture<ListCloudGtmInstanceConfigsResponse> listCloudGtmInstanceConfigs(ListCloudGtmInstanceConfigsRequest request);

    /**
     * @param request the request parameters of ListCloudGtmInstances  ListCloudGtmInstancesRequest
     * @return ListCloudGtmInstancesResponse
     */
    CompletableFuture<ListCloudGtmInstancesResponse> listCloudGtmInstances(ListCloudGtmInstancesRequest request);

    /**
     * @param request the request parameters of ListCloudGtmMonitorNodes  ListCloudGtmMonitorNodesRequest
     * @return ListCloudGtmMonitorNodesResponse
     */
    CompletableFuture<ListCloudGtmMonitorNodesResponse> listCloudGtmMonitorNodes(ListCloudGtmMonitorNodesRequest request);

    /**
     * @param request the request parameters of ListCloudGtmMonitorTemplates  ListCloudGtmMonitorTemplatesRequest
     * @return ListCloudGtmMonitorTemplatesResponse
     */
    CompletableFuture<ListCloudGtmMonitorTemplatesResponse> listCloudGtmMonitorTemplates(ListCloudGtmMonitorTemplatesRequest request);

    /**
     * @param request the request parameters of ListRecursionRecords  ListRecursionRecordsRequest
     * @return ListRecursionRecordsResponse
     */
    CompletableFuture<ListRecursionRecordsResponse> listRecursionRecords(ListRecursionRecordsRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Specify at least one of the ResourceId.N or Tag.N (Tag.N.Key and Tag.N.Value) parameters in the request to determine the objects to retrieve.</li>
     * <li>Tag.N is a tag of a resource and consists of a key-value pair. If you specify only Tag.N.Key, all tag values associated with the tag key are returned. If you specify only Tag.N.Value, an error is reported.</li>
     * <li>If you specify both Tag.N and ResourceId.N to filter tags, the ResourceId.N parameter must meet all the specified tag key-value pairs.</li>
     * <li>If you specify multiple tag key-value pairs, the returned resources contain all the specified key-value pairs.</li>
     * </ul>
     * 
     * @param request the request parameters of ListRecursionZones  ListRecursionZonesRequest
     * @return ListRecursionZonesResponse
     */
    CompletableFuture<ListRecursionZonesResponse> listRecursionZones(ListRecursionZonesRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>To specify the objects to retrieve, your request must contain at least one of the following parameters: <code>ResourceId.N</code> or <code>Tag.N</code> (which consists of Tag.N.Key and Tag.N.Value).</li>
     * <li>Tag.N is a resource tag that consists of a key-value pair. If you specify only Tag.N.Key, all tag values associated with that tag key are returned. An error occurs if you specify only Tag.N.Value.</li>
     * <li>If you specify both Tag.N and ResourceId.N to filter resources, only the resources that are specified by ResourceId.N and match all the specified tag key-value pairs are returned.</li>
     * <li>If you specify multiple tag key-value pairs, only the resources that have all the specified key-value pairs are returned.</li>
     * </ul>
     * 
     * @param request the request parameters of ListTagResources  ListTagResourcesRequest
     * @return ListTagResourcesResponse
     */
    CompletableFuture<ListTagResourcesResponse> listTagResources(ListTagResourcesRequest request);

    /**
     * <b>description</b> :
     * <p>After the operation is successful, the DNS servers are changed to Alibaba Cloud DNS servers. The names of these new servers end with hichina.com.</p>
     * <blockquote>
     * <p><strong>Prerequisite: This operation applies to domain names that are registered with Alibaba Cloud and currently use third-party DNS servers.</strong></p>
     * </blockquote>
     * 
     * @param request the request parameters of ModifyHichinaDomainDNS  ModifyHichinaDomainDNSRequest
     * @return ModifyHichinaDomainDNSResponse
     */
    CompletableFuture<ModifyHichinaDomainDNSResponse> modifyHichinaDomainDNS(ModifyHichinaDomainDNSRequest request);

    /**
     * @param request the request parameters of MoveDomainResourceGroup  MoveDomainResourceGroupRequest
     * @return MoveDomainResourceGroupResponse
     */
    CompletableFuture<MoveDomainResourceGroupResponse> moveDomainResourceGroup(MoveDomainResourceGroupRequest request);

    /**
     * @param request the request parameters of MoveGtmResourceGroup  MoveGtmResourceGroupRequest
     * @return MoveGtmResourceGroupResponse
     */
    CompletableFuture<MoveGtmResourceGroupResponse> moveGtmResourceGroup(MoveGtmResourceGroupRequest request);

    /**
     * <b>description</b> :
     * <p>Scenarios: You have a large number of parse operation nodes to execute, but do not require high efficiency for node execution.</p>
     * 
     * @param request the request parameters of OperateBatchDomain  OperateBatchDomainRequest
     * @return OperateBatchDomainResponse
     */
    CompletableFuture<OperateBatchDomainResponse> operateBatchDomain(OperateBatchDomainRequest request);

    /**
     * @param request the request parameters of PausePdnsService  PausePdnsServiceRequest
     * @return PausePdnsServiceResponse
     */
    CompletableFuture<PausePdnsServiceResponse> pausePdnsService(PausePdnsServiceRequest request);

    /**
     * @param request the request parameters of PreviewGtmRecoveryPlan  PreviewGtmRecoveryPlanRequest
     * @return PreviewGtmRecoveryPlanResponse
     */
    CompletableFuture<PreviewGtmRecoveryPlanResponse> previewGtmRecoveryPlan(PreviewGtmRecoveryPlanRequest request);

    /**
     * @param request the request parameters of RemovePdnsAppKey  RemovePdnsAppKeyRequest
     * @return RemovePdnsAppKeyResponse
     */
    CompletableFuture<RemovePdnsAppKeyResponse> removePdnsAppKey(RemovePdnsAppKeyRequest request);

    /**
     * @param request the request parameters of RemovePdnsUdpIpSegment  RemovePdnsUdpIpSegmentRequest
     * @return RemovePdnsUdpIpSegmentResponse
     */
    CompletableFuture<RemovePdnsUdpIpSegmentResponse> removePdnsUdpIpSegment(RemovePdnsUdpIpSegmentRequest request);

    /**
     * <b>description</b> :
     * <h2>Description</h2>
     * <ul>
     * <li>This operation removes the serverHold status of a specified domain name.</li>
     * </ul>
     * 
     * @param request the request parameters of RemoveRspDomainServerHoldStatusForGateway  RemoveRspDomainServerHoldStatusForGatewayRequest
     * @return RemoveRspDomainServerHoldStatusForGatewayResponse
     */
    CompletableFuture<RemoveRspDomainServerHoldStatusForGatewayResponse> removeRspDomainServerHoldStatusForGateway(RemoveRspDomainServerHoldStatusForGatewayRequest request);

    /**
     * <b>description</b> :
     * <h2>Description</h2>
     * <ul>
     * <li>This operation removes the serverHold status for a specified domain name.</li>
     * </ul>
     * 
     * @param request the request parameters of RemoveRspDomainServerHoldStatusForGatewayOte  RemoveRspDomainServerHoldStatusForGatewayOteRequest
     * @return RemoveRspDomainServerHoldStatusForGatewayOteResponse
     */
    CompletableFuture<RemoveRspDomainServerHoldStatusForGatewayOteResponse> removeRspDomainServerHoldStatusForGatewayOte(RemoveRspDomainServerHoldStatusForGatewayOteRequest request);

    /**
     * @param request the request parameters of ReplaceCloudGtmAddressPoolAddress  ReplaceCloudGtmAddressPoolAddressRequest
     * @return ReplaceCloudGtmAddressPoolAddressResponse
     */
    CompletableFuture<ReplaceCloudGtmAddressPoolAddressResponse> replaceCloudGtmAddressPoolAddress(ReplaceCloudGtmAddressPoolAddressRequest request);

    /**
     * @param request the request parameters of ReplaceCloudGtmInstanceConfigAddressPool  ReplaceCloudGtmInstanceConfigAddressPoolRequest
     * @return ReplaceCloudGtmInstanceConfigAddressPoolResponse
     */
    CompletableFuture<ReplaceCloudGtmInstanceConfigAddressPoolResponse> replaceCloudGtmInstanceConfigAddressPool(ReplaceCloudGtmInstanceConfigAddressPoolRequest request);

    /**
     * @param request the request parameters of ResumePdnsService  ResumePdnsServiceRequest
     * @return ResumePdnsServiceResponse
     */
    CompletableFuture<ResumePdnsServiceResponse> resumePdnsService(ResumePdnsServiceRequest request);

    /**
     * <b>description</b> :
     * <p>Before you can retrieve a domain name, you must verify it using a TXT record. Use this operation in conjunction with the &lt;props=&quot;china&quot;&gt;<a href="https://help.aliyun.com/document_detail/145533.html">Generate a TXT record</a> &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/alibaba-cloud-dns/latest/generating-a-txt-record">Generate a TXT record</a> operation.</p>
     * 
     * @param request the request parameters of RetrieveDomain  RetrieveDomainRequest
     * @return RetrieveDomainResponse
     */
    CompletableFuture<RetrieveDomainResponse> retrieveDomain(RetrieveDomainRequest request);

    /**
     * @param request the request parameters of RevokeAtiAgentRegisterInfo  RevokeAtiAgentRegisterInfoRequest
     * @return RevokeAtiAgentRegisterInfoResponse
     */
    CompletableFuture<RevokeAtiAgentRegisterInfoResponse> revokeAtiAgentRegisterInfo(RevokeAtiAgentRegisterInfoRequest request);

    /**
     * @param request the request parameters of RevokeAtiRegistrant  RevokeAtiRegistrantRequest
     * @return RevokeAtiRegistrantResponse
     */
    CompletableFuture<RevokeAtiRegistrantResponse> revokeAtiRegistrant(RevokeAtiRegistrantRequest request);

    /**
     * @param request the request parameters of RollbackGtmRecoveryPlan  RollbackGtmRecoveryPlanRequest
     * @return RollbackGtmRecoveryPlanResponse
     */
    CompletableFuture<RollbackGtmRecoveryPlanResponse> rollbackGtmRecoveryPlan(RollbackGtmRecoveryPlanRequest request);

    /**
     * @param request the request parameters of SearchAtiAgentRegisterInfoMarket  SearchAtiAgentRegisterInfoMarketRequest
     * @return SearchAtiAgentRegisterInfoMarketResponse
     */
    CompletableFuture<SearchAtiAgentRegisterInfoMarketResponse> searchAtiAgentRegisterInfoMarket(SearchAtiAgentRegisterInfoMarketRequest request);

    /**
     * @param request the request parameters of SearchCloudGtmAddressPools  SearchCloudGtmAddressPoolsRequest
     * @return SearchCloudGtmAddressPoolsResponse
     */
    CompletableFuture<SearchCloudGtmAddressPoolsResponse> searchCloudGtmAddressPools(SearchCloudGtmAddressPoolsRequest request);

    /**
     * @param request the request parameters of SearchCloudGtmAddresses  SearchCloudGtmAddressesRequest
     * @return SearchCloudGtmAddressesResponse
     */
    CompletableFuture<SearchCloudGtmAddressesResponse> searchCloudGtmAddresses(SearchCloudGtmAddressesRequest request);

    /**
     * @param request the request parameters of SearchCloudGtmInstanceConfigs  SearchCloudGtmInstanceConfigsRequest
     * @return SearchCloudGtmInstanceConfigsResponse
     */
    CompletableFuture<SearchCloudGtmInstanceConfigsResponse> searchCloudGtmInstanceConfigs(SearchCloudGtmInstanceConfigsRequest request);

    /**
     * @param request the request parameters of SearchCloudGtmInstances  SearchCloudGtmInstancesRequest
     * @return SearchCloudGtmInstancesResponse
     */
    CompletableFuture<SearchCloudGtmInstancesResponse> searchCloudGtmInstances(SearchCloudGtmInstancesRequest request);

    /**
     * @param request the request parameters of SearchCloudGtmMonitorTemplates  SearchCloudGtmMonitorTemplatesRequest
     * @return SearchCloudGtmMonitorTemplatesResponse
     */
    CompletableFuture<SearchCloudGtmMonitorTemplatesResponse> searchCloudGtmMonitorTemplates(SearchCloudGtmMonitorTemplatesRequest request);

    /**
     * @param request the request parameters of SearchRecursionRecords  SearchRecursionRecordsRequest
     * @return SearchRecursionRecordsResponse
     */
    CompletableFuture<SearchRecursionRecordsResponse> searchRecursionRecords(SearchRecursionRecordsRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Specify at least the ResourceId.N or Tag.N (Tag.N.Key and Tag.N.Value) parameter in the request to determine the objects to retrieve.</li>
     * <li>Tag.N is a resource tag and consists of a key-value pair. If you specify only Tag.N.Key, all tag values associated with the tag key are returned. If you specify only Tag.N.Value, an error is returned.</li>
     * <li>If you specify both Tag.N and ResourceId.N to filter tags, the ResourceId.N values must meet all the specified tag key-value pairs.</li>
     * <li>If you specify multiple tag key-value pairs, the returned resources contain all the specified key-value pairs.</li>
     * </ul>
     * 
     * @param request the request parameters of SearchRecursionZones  SearchRecursionZonesRequest
     * @return SearchRecursionZonesResponse
     */
    CompletableFuture<SearchRecursionZonesResponse> searchRecursionZones(SearchRecursionZonesRequest request);

    /**
     * @param request the request parameters of SetCloudGtmInstanceConfigLogSwitch  SetCloudGtmInstanceConfigLogSwitchRequest
     * @return SetCloudGtmInstanceConfigLogSwitchResponse
     */
    CompletableFuture<SetCloudGtmInstanceConfigLogSwitchResponse> setCloudGtmInstanceConfigLogSwitch(SetCloudGtmInstanceConfigLogSwitchRequest request);

    /**
     * @param request the request parameters of SetDNSSLBStatus  SetDNSSLBStatusRequest
     * @return SetDNSSLBStatusResponse
     */
    CompletableFuture<SetDNSSLBStatusResponse> setDNSSLBStatus(SetDNSSLBStatusRequest request);

    /**
     * <b>description</b> :
     * <p>**</p>
     * 
     * @param request the request parameters of SetDnsGtmAccessMode  SetDnsGtmAccessModeRequest
     * @return SetDnsGtmAccessModeResponse
     */
    CompletableFuture<SetDnsGtmAccessModeResponse> setDnsGtmAccessMode(SetDnsGtmAccessModeRequest request);

    /**
     * @param request the request parameters of SetDnsGtmMonitorStatus  SetDnsGtmMonitorStatusRequest
     * @return SetDnsGtmMonitorStatusResponse
     */
    CompletableFuture<SetDnsGtmMonitorStatusResponse> setDnsGtmMonitorStatus(SetDnsGtmMonitorStatusRequest request);

    /**
     * @param request the request parameters of SetDomainDnssecStatus  SetDomainDnssecStatusRequest
     * @return SetDomainDnssecStatusResponse
     */
    CompletableFuture<SetDomainDnssecStatusResponse> setDomainDnssecStatus(SetDomainDnssecStatusRequest request);

    /**
     * @param request the request parameters of SetDomainRecordStatus  SetDomainRecordStatusRequest
     * @return SetDomainRecordStatusResponse
     */
    CompletableFuture<SetDomainRecordStatusResponse> setDomainRecordStatus(SetDomainRecordStatusRequest request);

    /**
     * @param request the request parameters of SetGtmAccessMode  SetGtmAccessModeRequest
     * @return SetGtmAccessModeResponse
     */
    CompletableFuture<SetGtmAccessModeResponse> setGtmAccessMode(SetGtmAccessModeRequest request);

    /**
     * @param request the request parameters of SetGtmMonitorStatus  SetGtmMonitorStatusRequest
     * @return SetGtmMonitorStatusResponse
     */
    CompletableFuture<SetGtmMonitorStatusResponse> setGtmMonitorStatus(SetGtmMonitorStatusRequest request);

    /**
     * @param request the request parameters of SubmitAtiAgentRegisterInfo  SubmitAtiAgentRegisterInfoRequest
     * @return SubmitAtiAgentRegisterInfoResponse
     */
    CompletableFuture<SubmitAtiAgentRegisterInfoResponse> submitAtiAgentRegisterInfo(SubmitAtiAgentRegisterInfoRequest request);

    /**
     * @param request the request parameters of SubmitIspFlushCacheTask  SubmitIspFlushCacheTaskRequest
     * @return SubmitIspFlushCacheTaskResponse
     */
    CompletableFuture<SubmitIspFlushCacheTaskResponse> submitIspFlushCacheTask(SubmitIspFlushCacheTaskRequest request);

    /**
     * @param request the request parameters of SwitchDnsGtmInstanceStrategyMode  SwitchDnsGtmInstanceStrategyModeRequest
     * @return SwitchDnsGtmInstanceStrategyModeResponse
     */
    CompletableFuture<SwitchDnsGtmInstanceStrategyModeResponse> switchDnsGtmInstanceStrategyMode(SwitchDnsGtmInstanceStrategyModeRequest request);

    /**
     * @param request the request parameters of TagResources  TagResourcesRequest
     * @return TagResourcesResponse
     */
    CompletableFuture<TagResourcesResponse> tagResources(TagResourcesRequest request);

    /**
     * @param request the request parameters of TransferDomain  TransferDomainRequest
     * @return TransferDomainResponse
     */
    CompletableFuture<TransferDomainResponse> transferDomain(TransferDomainRequest request);

    /**
     * <b>description</b> :
     * <p>An instance with an ID that starts with \<code>dns-\\</code> is a new version instance. New version instances support attaching multiple domain names. You can call an API operation to attach domain names directly to an instance. An error is returned if the number of domain names exceeds the instance limit.
     * An instance with an ID that does not start with \<code>dns-\\</code> is a legacy instance. Legacy instances support only one domain name. Therefore, if you call this operation for an instance that already has a domain name attached, the domain name is replaced.</p>
     * 
     * @param request the request parameters of UnbindInstanceDomains  UnbindInstanceDomainsRequest
     * @return UnbindInstanceDomainsResponse
     */
    CompletableFuture<UnbindInstanceDomainsResponse> unbindInstanceDomains(UnbindInstanceDomainsRequest request);

    /**
     * @param request the request parameters of UntagResources  UntagResourcesRequest
     * @return UntagResourcesResponse
     */
    CompletableFuture<UntagResourcesResponse> untagResources(UntagResourcesRequest request);

    /**
     * @param request the request parameters of UpdateAppKeyState  UpdateAppKeyStateRequest
     * @return UpdateAppKeyStateResponse
     */
    CompletableFuture<UpdateAppKeyStateResponse> updateAppKeyState(UpdateAppKeyStateRequest request);

    /**
     * @param request the request parameters of UpdateAtiAgentRegisterInfo  UpdateAtiAgentRegisterInfoRequest
     * @return UpdateAtiAgentRegisterInfoResponse
     */
    CompletableFuture<UpdateAtiAgentRegisterInfoResponse> updateAtiAgentRegisterInfo(UpdateAtiAgentRegisterInfoRequest request);

    /**
     * @param request the request parameters of UpdateAtiAlertSettings  UpdateAtiAlertSettingsRequest
     * @return UpdateAtiAlertSettingsResponse
     */
    CompletableFuture<UpdateAtiAlertSettingsResponse> updateAtiAlertSettings(UpdateAtiAlertSettingsRequest request);

    /**
     * @param request the request parameters of UpdateAtiRegistrant  UpdateAtiRegistrantRequest
     * @return UpdateAtiRegistrantResponse
     */
    CompletableFuture<UpdateAtiRegistrantResponse> updateAtiRegistrant(UpdateAtiRegistrantRequest request);

    /**
     * @param request the request parameters of UpdateCloudGtmAddress  UpdateCloudGtmAddressRequest
     * @return UpdateCloudGtmAddressResponse
     */
    CompletableFuture<UpdateCloudGtmAddressResponse> updateCloudGtmAddress(UpdateCloudGtmAddressRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The service status of an address is <strong>active</strong> if the address is <strong>enabled</strong> and its health check status is <strong>Normal</strong>.</li>
     * <li>The service status of an address is <strong>unavailable</strong> if the address is <strong>disabled</strong> or its health check status is <strong>abnormal</strong>.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateCloudGtmAddressEnableStatus  UpdateCloudGtmAddressEnableStatusRequest
     * @return UpdateCloudGtmAddressEnableStatusResponse
     */
    CompletableFuture<UpdateCloudGtmAddressEnableStatusResponse> updateCloudGtmAddressEnableStatus(UpdateCloudGtmAddressEnableStatusRequest request);

    /**
     * @param request the request parameters of UpdateCloudGtmAddressManualAvailableStatus  UpdateCloudGtmAddressManualAvailableStatusRequest
     * @return UpdateCloudGtmAddressManualAvailableStatusResponse
     */
    CompletableFuture<UpdateCloudGtmAddressManualAvailableStatusResponse> updateCloudGtmAddressManualAvailableStatus(UpdateCloudGtmAddressManualAvailableStatusRequest request);

    /**
     * @param request the request parameters of UpdateCloudGtmAddressPoolBasicConfig  UpdateCloudGtmAddressPoolBasicConfigRequest
     * @return UpdateCloudGtmAddressPoolBasicConfigResponse
     */
    CompletableFuture<UpdateCloudGtmAddressPoolBasicConfigResponse> updateCloudGtmAddressPoolBasicConfig(UpdateCloudGtmAddressPoolBasicConfigRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>An address pool is considered <strong>active</strong> if it is <strong>enabled</strong> and its health check status is <strong>Normal</strong>.</li>
     * <li>An address pool is considered <strong>unavailable</strong> if it is <strong>disabled</strong> or its health check status is <strong>abnormal</strong>.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateCloudGtmAddressPoolEnableStatus  UpdateCloudGtmAddressPoolEnableStatusRequest
     * @return UpdateCloudGtmAddressPoolEnableStatusResponse
     */
    CompletableFuture<UpdateCloudGtmAddressPoolEnableStatusResponse> updateCloudGtmAddressPoolEnableStatus(UpdateCloudGtmAddressPoolEnableStatusRequest request);

    /**
     * @param request the request parameters of UpdateCloudGtmAddressPoolLbStrategy  UpdateCloudGtmAddressPoolLbStrategyRequest
     * @return UpdateCloudGtmAddressPoolLbStrategyResponse
     */
    CompletableFuture<UpdateCloudGtmAddressPoolLbStrategyResponse> updateCloudGtmAddressPoolLbStrategy(UpdateCloudGtmAddressPoolLbStrategyRequest request);

    /**
     * @param request the request parameters of UpdateCloudGtmAddressPoolRemark  UpdateCloudGtmAddressPoolRemarkRequest
     * @return UpdateCloudGtmAddressPoolRemarkResponse
     */
    CompletableFuture<UpdateCloudGtmAddressPoolRemarkResponse> updateCloudGtmAddressPoolRemark(UpdateCloudGtmAddressPoolRemarkRequest request);

    /**
     * @param request the request parameters of UpdateCloudGtmAddressRemark  UpdateCloudGtmAddressRemarkRequest
     * @return UpdateCloudGtmAddressRemarkResponse
     */
    CompletableFuture<UpdateCloudGtmAddressRemarkResponse> updateCloudGtmAddressRemark(UpdateCloudGtmAddressRemarkRequest request);

    /**
     * @param request the request parameters of UpdateCloudGtmGlobalAlert  UpdateCloudGtmGlobalAlertRequest
     * @return UpdateCloudGtmGlobalAlertResponse
     */
    CompletableFuture<UpdateCloudGtmGlobalAlertResponse> updateCloudGtmGlobalAlert(UpdateCloudGtmGlobalAlertRequest request);

    /**
     * @param request the request parameters of UpdateCloudGtmInstanceConfigAlert  UpdateCloudGtmInstanceConfigAlertRequest
     * @return UpdateCloudGtmInstanceConfigAlertResponse
     */
    CompletableFuture<UpdateCloudGtmInstanceConfigAlertResponse> updateCloudGtmInstanceConfigAlert(UpdateCloudGtmInstanceConfigAlertRequest request);

    /**
     * @param request the request parameters of UpdateCloudGtmInstanceConfigBasic  UpdateCloudGtmInstanceConfigBasicRequest
     * @return UpdateCloudGtmInstanceConfigBasicResponse
     */
    CompletableFuture<UpdateCloudGtmInstanceConfigBasicResponse> updateCloudGtmInstanceConfigBasic(UpdateCloudGtmInstanceConfigBasicRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>If the domain name is <strong>enabled</strong> and the health status is <strong>Normal</strong>, the service availability status of the accessed domain name is <strong>Available</strong>.</li>
     * <li>If the domain name is <strong>disabled</strong> or the health status is <strong>Abnormal</strong>, the service availability status of the accessed domain name is <strong>Unavailable</strong>.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateCloudGtmInstanceConfigEnableStatus  UpdateCloudGtmInstanceConfigEnableStatusRequest
     * @return UpdateCloudGtmInstanceConfigEnableStatusResponse
     */
    CompletableFuture<UpdateCloudGtmInstanceConfigEnableStatusResponse> updateCloudGtmInstanceConfigEnableStatus(UpdateCloudGtmInstanceConfigEnableStatusRequest request);

    /**
     * @param request the request parameters of UpdateCloudGtmInstanceConfigLbStrategy  UpdateCloudGtmInstanceConfigLbStrategyRequest
     * @return UpdateCloudGtmInstanceConfigLbStrategyResponse
     */
    CompletableFuture<UpdateCloudGtmInstanceConfigLbStrategyResponse> updateCloudGtmInstanceConfigLbStrategy(UpdateCloudGtmInstanceConfigLbStrategyRequest request);

    /**
     * @param request the request parameters of UpdateCloudGtmInstanceConfigRemark  UpdateCloudGtmInstanceConfigRemarkRequest
     * @return UpdateCloudGtmInstanceConfigRemarkResponse
     */
    CompletableFuture<UpdateCloudGtmInstanceConfigRemarkResponse> updateCloudGtmInstanceConfigRemark(UpdateCloudGtmInstanceConfigRemarkRequest request);

    /**
     * @param request the request parameters of UpdateCloudGtmInstanceName  UpdateCloudGtmInstanceNameRequest
     * @return UpdateCloudGtmInstanceNameResponse
     */
    CompletableFuture<UpdateCloudGtmInstanceNameResponse> updateCloudGtmInstanceName(UpdateCloudGtmInstanceNameRequest request);

    /**
     * @param request the request parameters of UpdateCloudGtmMonitorTemplate  UpdateCloudGtmMonitorTemplateRequest
     * @return UpdateCloudGtmMonitorTemplateResponse
     */
    CompletableFuture<UpdateCloudGtmMonitorTemplateResponse> updateCloudGtmMonitorTemplate(UpdateCloudGtmMonitorTemplateRequest request);

    /**
     * @param request the request parameters of UpdateCloudGtmMonitorTemplateRemark  UpdateCloudGtmMonitorTemplateRemarkRequest
     * @return UpdateCloudGtmMonitorTemplateRemarkResponse
     */
    CompletableFuture<UpdateCloudGtmMonitorTemplateRemarkResponse> updateCloudGtmMonitorTemplateRemark(UpdateCloudGtmMonitorTemplateRemarkRequest request);

    /**
     * <b>description</b> :
     * <p>For each IP range, the value of EndIp must be greater than or equal to the value of StartIp.
     * The IP ranges of IP ranges cannot overlap across all custom lines for a domain name.</p>
     * 
     * @param request the request parameters of UpdateCustomLine  UpdateCustomLineRequest
     * @return UpdateCustomLineResponse
     */
    CompletableFuture<UpdateCustomLineResponse> updateCustomLine(UpdateCustomLineRequest request);

    /**
     * @param request the request parameters of UpdateDNSSLBWeight  UpdateDNSSLBWeightRequest
     * @return UpdateDNSSLBWeightResponse
     */
    CompletableFuture<UpdateDNSSLBWeightResponse> updateDNSSLBWeight(UpdateDNSSLBWeightRequest request);

    /**
     * @param request the request parameters of UpdateDnsCacheDomain  UpdateDnsCacheDomainRequest
     * @return UpdateDnsCacheDomainResponse
     */
    CompletableFuture<UpdateDnsCacheDomainResponse> updateDnsCacheDomain(UpdateDnsCacheDomainRequest request);

    /**
     * @param request the request parameters of UpdateDnsCacheDomainRemark  UpdateDnsCacheDomainRemarkRequest
     * @return UpdateDnsCacheDomainRemarkResponse
     */
    CompletableFuture<UpdateDnsCacheDomainRemarkResponse> updateDnsCacheDomainRemark(UpdateDnsCacheDomainRemarkRequest request);

    /**
     * @param request the request parameters of UpdateDnsGtmAccessStrategy  UpdateDnsGtmAccessStrategyRequest
     * @return UpdateDnsGtmAccessStrategyResponse
     */
    CompletableFuture<UpdateDnsGtmAccessStrategyResponse> updateDnsGtmAccessStrategy(UpdateDnsGtmAccessStrategyRequest request);

    /**
     * @param request the request parameters of UpdateDnsGtmAddressPool  UpdateDnsGtmAddressPoolRequest
     * @return UpdateDnsGtmAddressPoolResponse
     */
    CompletableFuture<UpdateDnsGtmAddressPoolResponse> updateDnsGtmAddressPool(UpdateDnsGtmAddressPoolRequest request);

    /**
     * @param request the request parameters of UpdateDnsGtmInstanceGlobalConfig  UpdateDnsGtmInstanceGlobalConfigRequest
     * @return UpdateDnsGtmInstanceGlobalConfigResponse
     */
    CompletableFuture<UpdateDnsGtmInstanceGlobalConfigResponse> updateDnsGtmInstanceGlobalConfig(UpdateDnsGtmInstanceGlobalConfigRequest request);

    /**
     * @param request the request parameters of UpdateDnsGtmMonitor  UpdateDnsGtmMonitorRequest
     * @return UpdateDnsGtmMonitorResponse
     */
    CompletableFuture<UpdateDnsGtmMonitorResponse> updateDnsGtmMonitor(UpdateDnsGtmMonitorRequest request);

    /**
     * <b>description</b> :
     * <p>This operation modifies the name of an existing domain name group.</p>
     * 
     * @param request the request parameters of UpdateDomainGroup  UpdateDomainGroupRequest
     * @return UpdateDomainGroupResponse
     */
    CompletableFuture<UpdateDomainGroupResponse> updateDomainGroup(UpdateDomainGroupRequest request);

    /**
     * @param request the request parameters of UpdateDomainRecord  UpdateDomainRecordRequest
     * @return UpdateDomainRecordResponse
     */
    CompletableFuture<UpdateDomainRecordResponse> updateDomainRecord(UpdateDomainRecordRequest request);

    /**
     * @param request the request parameters of UpdateDomainRecordRemark  UpdateDomainRecordRemarkRequest
     * @return UpdateDomainRecordRemarkResponse
     */
    CompletableFuture<UpdateDomainRecordRemarkResponse> updateDomainRecordRemark(UpdateDomainRecordRemarkRequest request);

    /**
     * @param request the request parameters of UpdateDomainRemark  UpdateDomainRemarkRequest
     * @return UpdateDomainRemarkResponse
     */
    CompletableFuture<UpdateDomainRemarkResponse> updateDomainRemark(UpdateDomainRemarkRequest request);

    /**
     * @param request the request parameters of UpdateGtmAccessStrategy  UpdateGtmAccessStrategyRequest
     * @return UpdateGtmAccessStrategyResponse
     */
    CompletableFuture<UpdateGtmAccessStrategyResponse> updateGtmAccessStrategy(UpdateGtmAccessStrategyRequest request);

    /**
     * @param request the request parameters of UpdateGtmAddressPool  UpdateGtmAddressPoolRequest
     * @return UpdateGtmAddressPoolResponse
     */
    CompletableFuture<UpdateGtmAddressPoolResponse> updateGtmAddressPool(UpdateGtmAddressPoolRequest request);

    /**
     * @param request the request parameters of UpdateGtmInstanceGlobalConfig  UpdateGtmInstanceGlobalConfigRequest
     * @return UpdateGtmInstanceGlobalConfigResponse
     */
    CompletableFuture<UpdateGtmInstanceGlobalConfigResponse> updateGtmInstanceGlobalConfig(UpdateGtmInstanceGlobalConfigRequest request);

    /**
     * @param request the request parameters of UpdateGtmMonitor  UpdateGtmMonitorRequest
     * @return UpdateGtmMonitorResponse
     */
    CompletableFuture<UpdateGtmMonitorResponse> updateGtmMonitor(UpdateGtmMonitorRequest request);

    /**
     * @param request the request parameters of UpdateGtmRecoveryPlan  UpdateGtmRecoveryPlanRequest
     * @return UpdateGtmRecoveryPlanResponse
     */
    CompletableFuture<UpdateGtmRecoveryPlanResponse> updateGtmRecoveryPlan(UpdateGtmRecoveryPlanRequest request);

    /**
     * @param request the request parameters of UpdateIspFlushCacheInstanceConfig  UpdateIspFlushCacheInstanceConfigRequest
     * @return UpdateIspFlushCacheInstanceConfigResponse
     */
    CompletableFuture<UpdateIspFlushCacheInstanceConfigResponse> updateIspFlushCacheInstanceConfig(UpdateIspFlushCacheInstanceConfigRequest request);

    /**
     * <b>description</b> :
     * <p>If a DNS record is locked, it cannot be deleted.</p>
     * 
     * @param request the request parameters of UpdateRecursionRecord  UpdateRecursionRecordRequest
     * @return UpdateRecursionRecordResponse
     */
    CompletableFuture<UpdateRecursionRecordResponse> updateRecursionRecord(UpdateRecursionRecordRequest request);

    /**
     * @param request the request parameters of UpdateRecursionRecordEnableStatus  UpdateRecursionRecordEnableStatusRequest
     * @return UpdateRecursionRecordEnableStatusResponse
     */
    CompletableFuture<UpdateRecursionRecordEnableStatusResponse> updateRecursionRecordEnableStatus(UpdateRecursionRecordEnableStatusRequest request);

    /**
     * @param request the request parameters of UpdateRecursionRecordRemark  UpdateRecursionRecordRemarkRequest
     * @return UpdateRecursionRecordRemarkResponse
     */
    CompletableFuture<UpdateRecursionRecordRemarkResponse> updateRecursionRecordRemark(UpdateRecursionRecordRemarkRequest request);

    /**
     * @param request the request parameters of UpdateRecursionRecordWeight  UpdateRecursionRecordWeightRequest
     * @return UpdateRecursionRecordWeightResponse
     */
    CompletableFuture<UpdateRecursionRecordWeightResponse> updateRecursionRecordWeight(UpdateRecursionRecordWeightRequest request);

    /**
     * @param request the request parameters of UpdateRecursionRecordWeightEnableStatus  UpdateRecursionRecordWeightEnableStatusRequest
     * @return UpdateRecursionRecordWeightEnableStatusResponse
     */
    CompletableFuture<UpdateRecursionRecordWeightEnableStatusResponse> updateRecursionRecordWeightEnableStatus(UpdateRecursionRecordWeightEnableStatusRequest request);

    /**
     * @param request the request parameters of UpdateRecursionZoneEffectiveScope  UpdateRecursionZoneEffectiveScopeRequest
     * @return UpdateRecursionZoneEffectiveScopeResponse
     */
    CompletableFuture<UpdateRecursionZoneEffectiveScopeResponse> updateRecursionZoneEffectiveScope(UpdateRecursionZoneEffectiveScopeRequest request);

    /**
     * <b>description</b> :
     * <p>The IP addresses in each IP address range must meet the following requirement: EndIp &gt;= StartIp.
     * The IP address ranges in all custom lines under a domain name must not overlap.</p>
     * 
     * @param request the request parameters of UpdateRecursionZoneProxyPattern  UpdateRecursionZoneProxyPatternRequest
     * @return UpdateRecursionZoneProxyPatternResponse
     */
    CompletableFuture<UpdateRecursionZoneProxyPatternResponse> updateRecursionZoneProxyPattern(UpdateRecursionZoneProxyPatternRequest request);

    /**
     * <b>description</b> :
     * <p>The end IP address of each IP segment must be greater than or equal to the start IP address.
     * For a domain name, the IP address ranges of all IP segments in all custom lines cannot overlap.</p>
     * 
     * @param request the request parameters of UpdateRecursionZoneRemark  UpdateRecursionZoneRemarkRequest
     * @return UpdateRecursionZoneRemarkResponse
     */
    CompletableFuture<UpdateRecursionZoneRemarkResponse> updateRecursionZoneRemark(UpdateRecursionZoneRemarkRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation updates the server-side status of a domain name.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateRspDomainServerProhibitStatusForGateway  UpdateRspDomainServerProhibitStatusForGatewayRequest
     * @return UpdateRspDomainServerProhibitStatusForGatewayResponse
     */
    CompletableFuture<UpdateRspDomainServerProhibitStatusForGatewayResponse> updateRspDomainServerProhibitStatusForGateway(UpdateRspDomainServerProhibitStatusForGatewayRequest request);

    /**
     * <b>description</b> :
     * <p>This operation updates the server status of a domain name.</p>
     * 
     * @param request the request parameters of UpdateRspDomainServerProhibitStatusForGatewayOte  UpdateRspDomainServerProhibitStatusForGatewayOteRequest
     * @return UpdateRspDomainServerProhibitStatusForGatewayOteResponse
     */
    CompletableFuture<UpdateRspDomainServerProhibitStatusForGatewayOteResponse> updateRspDomainServerProhibitStatusForGatewayOte(UpdateRspDomainServerProhibitStatusForGatewayOteRequest request);

    /**
     * @param request the request parameters of ValidateDnsGtmCnameRrCanUse  ValidateDnsGtmCnameRrCanUseRequest
     * @return ValidateDnsGtmCnameRrCanUseResponse
     */
    CompletableFuture<ValidateDnsGtmCnameRrCanUseResponse> validateDnsGtmCnameRrCanUse(ValidateDnsGtmCnameRrCanUseRequest request);

    /**
     * @param request the request parameters of ValidatePdnsUdpIpSegment  ValidatePdnsUdpIpSegmentRequest
     * @return ValidatePdnsUdpIpSegmentResponse
     */
    CompletableFuture<ValidatePdnsUdpIpSegmentResponse> validatePdnsUdpIpSegment(ValidatePdnsUdpIpSegmentRequest request);

    /**
     * @param request the request parameters of VerifyAtiAgentDnsRecords  VerifyAtiAgentDnsRecordsRequest
     * @return VerifyAtiAgentDnsRecordsResponse
     */
    CompletableFuture<VerifyAtiAgentDnsRecordsResponse> verifyAtiAgentDnsRecords(VerifyAtiAgentDnsRecordsRequest request);

    /**
     * @param request the request parameters of VerifyAtiAgentRegisterInfoAcmeChallengeRecord  VerifyAtiAgentRegisterInfoAcmeChallengeRecordRequest
     * @return VerifyAtiAgentRegisterInfoAcmeChallengeRecordResponse
     */
    CompletableFuture<VerifyAtiAgentRegisterInfoAcmeChallengeRecordResponse> verifyAtiAgentRegisterInfoAcmeChallengeRecord(VerifyAtiAgentRegisterInfoAcmeChallengeRecordRequest request);

}
