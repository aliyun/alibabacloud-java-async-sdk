// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.pvtz20180101;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.pvtz20180101.models.*;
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
     * @param request the request parameters of AddCustomLine  AddCustomLineRequest
     * @return AddCustomLineResponse
     */
    CompletableFuture<AddCustomLineResponse> addCustomLine(AddCustomLineRequest request);

    /**
     * <b>description</b> :
     * <p>Creates an inbound endpoint for PrivateZone.</p>
     * 
     * @param request the request parameters of AddInboundEndpoint  AddInboundEndpointRequest
     * @return AddInboundEndpointResponse
     */
    CompletableFuture<AddInboundEndpointResponse> addInboundEndpoint(AddInboundEndpointRequest request);

    /**
     * @param request the request parameters of AddResolverEndpoint  AddResolverEndpointRequest
     * @return AddResolverEndpointResponse
     */
    CompletableFuture<AddResolverEndpointResponse> addResolverEndpoint(AddResolverEndpointRequest request);

    /**
     * <b>description</b> :
     * <h4><strong>Precautions</strong></h4>
     * <p>If the outbound VPC and the inbound VPC are the same VPC, the IP address of the external DNS system in the forwarding rule associated with the outbound endpoint cannot be the same as the IP address of the inbound endpoint service. Otherwise, a request loop occurs and causes resolution failures.</p>
     * 
     * @param request the request parameters of AddResolverRule  AddResolverRuleRequest
     * @return AddResolverRuleResponse
     */
    CompletableFuture<AddResolverRuleResponse> addResolverRule(AddResolverRuleRequest request);

    /**
     * <b>description</b> :
     * <h4><strong>Limits</strong></h4>
     * <ul>
     * <li>Cross-account settings for the effective scope only support Alibaba Cloud accounts (primary accounts) and do not support RAM users. Only accounts within the same site can be associated, such as between Alibaba Cloud China Website (<a href="http://www.aliyun.com">www.aliyun.com</a>) accounts or between Alibaba Cloud International Website (<a href="http://www.alibabacloud.com">www.alibabacloud.com</a>) accounts. Cross-site association is not supported, such as between a China Website account and an International Website account.</li>
     * <li>For scenarios that use authentication code authorization, no API is currently available for sending authentication codes.</li>
     * </ul>
     * <h4><strong>Precautions</strong></h4>
     * <p>When you configure cross-account settings for the effective scope, billing is settled under the account that manages the built-in authoritative domain name.</p>
     * 
     * @param request the request parameters of AddUserVpcAuthorization  AddUserVpcAuthorizationRequest
     * @return AddUserVpcAuthorizationResponse
     */
    CompletableFuture<AddUserVpcAuthorizationResponse> addUserVpcAuthorization(AddUserVpcAuthorizationRequest request);

    /**
     * <b>description</b> :
     * <p>Starting April 30, 2025 (UTC+8), when users who newly activate Alibaba Cloud DNS PrivateZone add a zone, the zone Settings default to an accelerated zone. Starting &lt;props=&quot;china&quot;&gt;October 30, 2025 (UTC+8)&lt;props=&quot;intl&quot;&gt;April 30, 2026 (UTC+8), built-in authoritative zones in the normal zone for all users will undergo an automatic switchover to the accelerated zone. After the switchover, the number of parse requests may increase, resulting in higher costs. Enable <a href="https://help.aliyun.com/document_detail/2592999.html">NSCD for ECS</a> to reduce the increase in parse requests caused by the lack of local cache.</p>
     * 
     * @param request the request parameters of AddZone  AddZoneRequest
     * @return AddZoneResponse
     */
    CompletableFuture<AddZoneResponse> addZone(AddZoneRequest request);

    /**
     * @param request the request parameters of AddZoneRecord  AddZoneRecordRequest
     * @return AddZoneRecordResponse
     */
    CompletableFuture<AddZoneRecordResponse> addZoneRecord(AddZoneRecordRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice: This operation uses a full overwrite mechanism. When you call this operation, all existing VPC bindings that are not included in the current request are removed. To add a VPC, make sure to include all existing VPC IDs in the request.</p>
     * </blockquote>
     * 
     * @param request the request parameters of BindResolverRuleVpc  BindResolverRuleVpcRequest
     * @return BindResolverRuleVpcResponse
     */
    CompletableFuture<BindResolverRuleVpcResponse> bindResolverRuleVpc(BindResolverRuleVpcRequest request);

    /**
     * <b>description</b> :
     * <h5>Precautions:</h5>
     * <p>Set the effective scope of a zone after you configure all DNS records. If you set the effective scope when you create a zone, DNS resolution for the zone fails in the effective scope after the zone is created and before DNS records are added, unless the recursive resolution proxy for subdomains is enabled.</p>
     * <blockquote>
     * <p>Notice: This operation uses a full overwrite mechanism. When you call this operation, all existing VPC associations that are not included in the current request are removed. To add a VPC, make sure to include all existing VPC IDs in the request.</p>
     * </blockquote>
     * 
     * @param request the request parameters of BindZoneVpc  BindZoneVpcRequest
     * @return BindZoneVpcResponse
     */
    CompletableFuture<BindZoneVpcResponse> bindZoneVpc(BindZoneVpcRequest request);

    /**
     * <b>description</b> :
     * <p>Starting April 30, 2025 (UTC+8), when users who newly activate Alibaba Cloud DNS PrivateZone add a zone, the default Settings will be an accelerated zone. Starting &lt;props=&quot;china&quot;&gt;October 30, 2025 (UTC+8)&lt;props=&quot;intl&quot;&gt;April 30, 2026 (UTC+8), the built-in authoritative zones in the normal zone for all users will undergo an automatic switchover to accelerated zones. After the switchover, the number of parse requests may increase, resulting in higher costs. <a href="https://help.aliyun.com/document_detail/2592999.html">Enable NSCD for ECS</a> to reduce the increase in parse requests caused by the absence of a local cache.</p>
     * 
     * @param request the request parameters of ChangeZoneDnsGroup  ChangeZoneDnsGroupRequest
     * @return ChangeZoneDnsGroupResponse
     */
    CompletableFuture<ChangeZoneDnsGroupResponse> changeZoneDnsGroup(ChangeZoneDnsGroupRequest request);

    /**
     * @param request the request parameters of CheckZoneName  CheckZoneNameRequest
     * @return CheckZoneNameResponse
     */
    CompletableFuture<CheckZoneNameResponse> checkZoneName(CheckZoneNameRequest request);

    /**
     * @param request the request parameters of DeleteCustomLine  DeleteCustomLineRequest
     * @return DeleteCustomLineResponse
     */
    CompletableFuture<DeleteCustomLineResponse> deleteCustomLine(DeleteCustomLineRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes an inbound endpoint.</p>
     * 
     * @param request the request parameters of DeleteInboundEndpoint  DeleteInboundEndpointRequest
     * @return DeleteInboundEndpointResponse
     */
    CompletableFuture<DeleteInboundEndpointResponse> deleteInboundEndpoint(DeleteInboundEndpointRequest request);

    /**
     * @param request the request parameters of DeleteResolverEndpoint  DeleteResolverEndpointRequest
     * @return DeleteResolverEndpointResponse
     */
    CompletableFuture<DeleteResolverEndpointResponse> deleteResolverEndpoint(DeleteResolverEndpointRequest request);

    /**
     * @param request the request parameters of DeleteResolverRule  DeleteResolverRuleRequest
     * @return DeleteResolverRuleResponse
     */
    CompletableFuture<DeleteResolverRuleResponse> deleteResolverRule(DeleteResolverRuleRequest request);

    /**
     * @param request the request parameters of DeleteUserVpcAuthorization  DeleteUserVpcAuthorizationRequest
     * @return DeleteUserVpcAuthorizationResponse
     */
    CompletableFuture<DeleteUserVpcAuthorizationResponse> deleteUserVpcAuthorization(DeleteUserVpcAuthorizationRequest request);

    /**
     * <b>description</b> :
     * <h4>Precautions</h4>
     * <p>If a domain name effective scope is configured for a built-in authoritative zone, you must dissociate the zone from the domain name effective scope before deleting it.</p>
     * 
     * @param request the request parameters of DeleteZone  DeleteZoneRequest
     * @return DeleteZoneResponse
     */
    CompletableFuture<DeleteZoneResponse> deleteZone(DeleteZoneRequest request);

    /**
     * <b>description</b> :
     * <h4><strong>Precautions</strong></h4>
     * <p>Deleted records cannot be recovered. Proceed with caution.</p>
     * 
     * @param request the request parameters of DeleteZoneRecord  DeleteZoneRecordRequest
     * @return DeleteZoneRecordResponse
     */
    CompletableFuture<DeleteZoneRecordResponse> deleteZoneRecord(DeleteZoneRecordRequest request);

    /**
     * <b>description</b> :
     * <h4><strong>Limits</strong></h4>
     * <p>The time limit for querying internal DNS operation logs is 6 months.</p>
     * 
     * @param request the request parameters of DescribeChangeLogs  DescribeChangeLogsRequest
     * @return DescribeChangeLogsResponse
     */
    CompletableFuture<DescribeChangeLogsResponse> describeChangeLogs(DescribeChangeLogsRequest request);

    /**
     * @param request the request parameters of DescribeCustomLineInfo  DescribeCustomLineInfoRequest
     * @return DescribeCustomLineInfoResponse
     */
    CompletableFuture<DescribeCustomLineInfoResponse> describeCustomLineInfo(DescribeCustomLineInfoRequest request);

    /**
     * @param request the request parameters of DescribeCustomLines  DescribeCustomLinesRequest
     * @return DescribeCustomLinesResponse
     */
    CompletableFuture<DescribeCustomLinesResponse> describeCustomLines(DescribeCustomLinesRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the inbound endpoint.</p>
     * 
     * @param request the request parameters of DescribeInboundEndpoint  DescribeInboundEndpointRequest
     * @return DescribeInboundEndpointResponse
     */
    CompletableFuture<DescribeInboundEndpointResponse> describeInboundEndpoint(DescribeInboundEndpointRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the list of inbound endpoints.</p>
     * 
     * @param request the request parameters of DescribeInboundEndpoints  DescribeInboundEndpointsRequest
     * @return DescribeInboundEndpointsResponse
     */
    CompletableFuture<DescribeInboundEndpointsResponse> describeInboundEndpoints(DescribeInboundEndpointsRequest request);

    /**
     * <b>description</b> :
     * <p>This API operation has low performance and is not recommended. Use DescribeZones to retrieve the list of zones. To retrieve the details of associated VPCs, call DescribeZoneInfo based on the zone ID.</p>
     * 
     * @param request the request parameters of DescribeIntranetUserCanAnalysisVpcs  DescribeIntranetUserCanAnalysisVpcsRequest
     * @return DescribeIntranetUserCanAnalysisVpcsResponse
     */
    CompletableFuture<DescribeIntranetUserCanAnalysisVpcsResponse> describeIntranetUserCanAnalysisVpcs(DescribeIntranetUserCanAnalysisVpcsRequest request);

    /**
     * <b>description</b> :
     * <h4><strong>Limits</strong></h4>
     * <ul>
     * <li>Currently, only label information of zone resources can be queried.</li>
     * <li>This operation can be invoked only by customers who are added to a whitelist. To use this operation, contact your account manager or submit a ticket to request whitelist access permissions.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribePvtzStatisticsGlobalOverview  DescribePvtzStatisticsGlobalOverviewRequest
     * @return DescribePvtzStatisticsGlobalOverviewResponse
     */
    CompletableFuture<DescribePvtzStatisticsGlobalOverviewResponse> describePvtzStatisticsGlobalOverview(DescribePvtzStatisticsGlobalOverviewRequest request);

    /**
     * <b>description</b> :
     * <h4><strong>Limits</strong></h4>
     * <ul>
     * <li>Currently, only the tag information of zone resources can be queried.</li>
     * <li>This operation is available only to customers who have been added to the whitelist. To use this operation, contact your Alibaba Cloud account manager or submit a ticket to apply for whitelist access.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribePvtzStatisticsHistory  DescribePvtzStatisticsHistoryRequest
     * @return DescribePvtzStatisticsHistoryResponse
     */
    CompletableFuture<DescribePvtzStatisticsHistoryResponse> describePvtzStatisticsHistory(DescribePvtzStatisticsHistoryRequest request);

    /**
     * <b>description</b> :
     * <h4><strong>Limits</strong></h4>
     * <ul>
     * <li>Currently, only label information of Zone resources can be queried.</li>
     * <li>This operation can be invoked only by customers who have been added to the whitelist. To use this operation, contact your account manager or <a href="~~recent~~">submit a ticket</a> to request whitelist access permissions.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribePvtzStatisticsSummary  DescribePvtzStatisticsSummaryRequest
     * @return DescribePvtzStatisticsSummaryResponse
     */
    CompletableFuture<DescribePvtzStatisticsSummaryResponse> describePvtzStatisticsSummary(DescribePvtzStatisticsSummaryRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>This API operation has low performance. Use DescribeZones to obtain the zone list instead. To obtain the details of attached VPCs, invoke DescribeZoneInfo with the corresponding zoneId.</li>
     * <li>This API operation is available only to customers who have been added to the whitelist. To use this operation, contact your account manager or submit a ticket to request whitelist access permissions.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribePvtzStatisticsZoneOverview  DescribePvtzStatisticsZoneOverviewRequest
     * @return DescribePvtzStatisticsZoneOverviewResponse
     */
    CompletableFuture<DescribePvtzStatisticsZoneOverviewResponse> describePvtzStatisticsZoneOverview(DescribePvtzStatisticsZoneOverviewRequest request);

    /**
     * @param request the request parameters of DescribeRegions  DescribeRegionsRequest
     * @return DescribeRegionsResponse
     */
    CompletableFuture<DescribeRegionsResponse> describeRegions(DescribeRegionsRequest request);

    /**
     * @param request the request parameters of DescribeRequestGraph  DescribeRequestGraphRequest
     * @return DescribeRequestGraphResponse
     */
    CompletableFuture<DescribeRequestGraphResponse> describeRequestGraph(DescribeRequestGraphRequest request);

    /**
     * @param request the request parameters of DescribeResolverAvailableZones  DescribeResolverAvailableZonesRequest
     * @return DescribeResolverAvailableZonesResponse
     */
    CompletableFuture<DescribeResolverAvailableZonesResponse> describeResolverAvailableZones(DescribeResolverAvailableZonesRequest request);

    /**
     * @param request the request parameters of DescribeResolverEndpoint  DescribeResolverEndpointRequest
     * @return DescribeResolverEndpointResponse
     */
    CompletableFuture<DescribeResolverEndpointResponse> describeResolverEndpoint(DescribeResolverEndpointRequest request);

    /**
     * @param request the request parameters of DescribeResolverEndpoints  DescribeResolverEndpointsRequest
     * @return DescribeResolverEndpointsResponse
     */
    CompletableFuture<DescribeResolverEndpointsResponse> describeResolverEndpoints(DescribeResolverEndpointsRequest request);

    /**
     * @param request the request parameters of DescribeResolverRule  DescribeResolverRuleRequest
     * @return DescribeResolverRuleResponse
     */
    CompletableFuture<DescribeResolverRuleResponse> describeResolverRule(DescribeResolverRuleRequest request);

    /**
     * @param request the request parameters of DescribeResolverRules  DescribeResolverRulesRequest
     * @return DescribeResolverRulesResponse
     */
    CompletableFuture<DescribeResolverRulesResponse> describeResolverRules(DescribeResolverRulesRequest request);

    /**
     * @param request the request parameters of DescribeStatisticSummary  DescribeStatisticSummaryRequest
     * @return DescribeStatisticSummaryResponse
     */
    CompletableFuture<DescribeStatisticSummaryResponse> describeStatisticSummary(DescribeStatisticSummaryRequest request);

    /**
     * @param request the request parameters of DescribeSyncEcsHostTask  DescribeSyncEcsHostTaskRequest
     * @return DescribeSyncEcsHostTaskResponse
     */
    CompletableFuture<DescribeSyncEcsHostTaskResponse> describeSyncEcsHostTask(DescribeSyncEcsHostTaskRequest request);

    /**
     * <b>description</b> :
     * <h4><strong>Limits</strong></h4>
     * <p>You can query tags for zone resources only.</p>
     * 
     * @param request the request parameters of DescribeTags  DescribeTagsRequest
     * @return DescribeTagsResponse
     */
    CompletableFuture<DescribeTagsResponse> describeTags(DescribeTagsRequest request);

    /**
     * @param request the request parameters of DescribeUserServiceStatus  DescribeUserServiceStatusRequest
     * @return DescribeUserServiceStatusResponse
     */
    CompletableFuture<DescribeUserServiceStatusResponse> describeUserServiceStatus(DescribeUserServiceStatusRequest request);

    /**
     * @param request the request parameters of DescribeUserVpcAuthorizations  DescribeUserVpcAuthorizationsRequest
     * @return DescribeUserVpcAuthorizationsResponse
     */
    CompletableFuture<DescribeUserVpcAuthorizationsResponse> describeUserVpcAuthorizations(DescribeUserVpcAuthorizationsRequest request);

    /**
     * @param request the request parameters of DescribeZoneInfo  DescribeZoneInfoRequest
     * @return DescribeZoneInfoResponse
     */
    CompletableFuture<DescribeZoneInfoResponse> describeZoneInfo(DescribeZoneInfoRequest request);

    /**
     * @param request the request parameters of DescribeZoneRecord  DescribeZoneRecordRequest
     * @return DescribeZoneRecordResponse
     */
    CompletableFuture<DescribeZoneRecordResponse> describeZoneRecord(DescribeZoneRecordRequest request);

    /**
     * @param request the request parameters of DescribeZoneRecords  DescribeZoneRecordsRequest
     * @return DescribeZoneRecordsResponse
     */
    CompletableFuture<DescribeZoneRecordsResponse> describeZoneRecords(DescribeZoneRecordsRequest request);

    /**
     * <b>description</b> :
     * <p>This operation is not recommended due to low performance. To retrieve a list of zones, call DescribeZones. To retrieve the details of attached VPCs, call DescribeZoneInfo with the zone ID.</p>
     * 
     * @param request the request parameters of DescribeZoneVpcTree  DescribeZoneVpcTreeRequest
     * @return DescribeZoneVpcTreeResponse
     */
    CompletableFuture<DescribeZoneVpcTreeResponse> describeZoneVpcTree(DescribeZoneVpcTreeRequest request);

    /**
     * @param request the request parameters of DescribeZones  DescribeZonesRequest
     * @return DescribeZonesResponse
     */
    CompletableFuture<DescribeZonesResponse> describeZones(DescribeZonesRequest request);

    /**
     * <b>description</b> :
     * <h4><strong>Limits</strong></h4>
     * <p>This operation queries tags for zone resources only.</p>
     * 
     * @param request the request parameters of ListTagResources  ListTagResourcesRequest
     * @return ListTagResourcesResponse
     */
    CompletableFuture<ListTagResourcesResponse> listTagResources(ListTagResourcesRequest request);

    /**
     * <b>description</b> :
     * <h4>Conditions</h4>
     * <p>This operation can be used to change the resource group of only zone-specific resources.</p>
     * 
     * @param request the request parameters of MoveResourceGroup  MoveResourceGroupRequest
     * @return MoveResourceGroupResponse
     */
    CompletableFuture<MoveResourceGroupResponse> moveResourceGroup(MoveResourceGroupRequest request);

    /**
     * @param request the request parameters of SearchCustomLines  SearchCustomLinesRequest
     * @return SearchCustomLinesResponse
     */
    CompletableFuture<SearchCustomLinesResponse> searchCustomLines(SearchCustomLinesRequest request);

    /**
     * @param request the request parameters of SetProxyPattern  SetProxyPatternRequest
     * @return SetProxyPatternResponse
     */
    CompletableFuture<SetProxyPatternResponse> setProxyPattern(SetProxyPatternRequest request);

    /**
     * <b>description</b> :
     * <h4>Precautions</h4>
     * <p>You must dissociate a built-in authoritative domain name from its effective domain name scope before you can delete it.</p>
     * 
     * @param request the request parameters of SetZoneLbaStatus  SetZoneLbaStatusRequest
     * @return SetZoneLbaStatusResponse
     */
    CompletableFuture<SetZoneLbaStatusResponse> setZoneLbaStatus(SetZoneLbaStatusRequest request);

    /**
     * @param request the request parameters of SetZoneRecordStatus  SetZoneRecordStatusRequest
     * @return SetZoneRecordStatusResponse
     */
    CompletableFuture<SetZoneRecordStatusResponse> setZoneRecordStatus(SetZoneRecordStatusRequest request);

    /**
     * <b>description</b> :
     * <h5>Limits</h5>
     * <p>You can add tags only to zone resources.</p>
     * 
     * @param request the request parameters of TagResources  TagResourcesRequest
     * @return TagResourcesResponse
     */
    CompletableFuture<TagResourcesResponse> tagResources(TagResourcesRequest request);

    /**
     * <b>description</b> :
     * <h4><strong>Limits</strong></h4>
     * <p>You can remove tags only from zone resources.</p>
     * 
     * @param request the request parameters of UntagResources  UntagResourcesRequest
     * @return UntagResourcesResponse
     */
    CompletableFuture<UntagResourcesResponse> untagResources(UntagResourcesRequest request);

    /**
     * @param request the request parameters of UpdateCustomLine  UpdateCustomLineRequest
     * @return UpdateCustomLineResponse
     */
    CompletableFuture<UpdateCustomLineResponse> updateCustomLine(UpdateCustomLineRequest request);

    /**
     * <b>description</b> :
     * <h4><strong>Precautions</strong></h4>
     * <p>Modifying DNS records for regular zone domain names takes effect only after the TTL expires. Modifying DNS records for accelerated zone domain names takes effect immediately and is not affected by the TTL value.</p>
     * 
     * @param request the request parameters of UpdateInboundEndpoint  UpdateInboundEndpointRequest
     * @return UpdateInboundEndpointResponse
     */
    CompletableFuture<UpdateInboundEndpointResponse> updateInboundEndpoint(UpdateInboundEndpointRequest request);

    /**
     * @param request the request parameters of UpdatePvtzGlobalAlert  UpdatePvtzGlobalAlertRequest
     * @return UpdatePvtzGlobalAlertResponse
     */
    CompletableFuture<UpdatePvtzGlobalAlertResponse> updatePvtzGlobalAlert(UpdatePvtzGlobalAlertRequest request);

    /**
     * @param request the request parameters of UpdateRecordRemark  UpdateRecordRemarkRequest
     * @return UpdateRecordRemarkResponse
     */
    CompletableFuture<UpdateRecordRemarkResponse> updateRecordRemark(UpdateRecordRemarkRequest request);

    /**
     * @param request the request parameters of UpdateResolverEndpoint  UpdateResolverEndpointRequest
     * @return UpdateResolverEndpointResponse
     */
    CompletableFuture<UpdateResolverEndpointResponse> updateResolverEndpoint(UpdateResolverEndpointRequest request);

    /**
     * @param request the request parameters of UpdateResolverRule  UpdateResolverRuleRequest
     * @return UpdateResolverRuleResponse
     */
    CompletableFuture<UpdateResolverRuleResponse> updateResolverRule(UpdateResolverRuleRequest request);

    /**
     * @param request the request parameters of UpdateSyncEcsHostTask  UpdateSyncEcsHostTaskRequest
     * @return UpdateSyncEcsHostTaskResponse
     */
    CompletableFuture<UpdateSyncEcsHostTaskResponse> updateSyncEcsHostTask(UpdateSyncEcsHostTaskRequest request);

    /**
     * <b>description</b> :
     * <h4><strong>Notes</strong></h4>
     * <p>Modifications to DNS records in standard zones take effect after the Time to Live (TTL) expires. Modifications to DNS records in acceleration regions take effect immediately and are not affected by the TTL.</p>
     * 
     * @param request the request parameters of UpdateZoneRecord  UpdateZoneRecordRequest
     * @return UpdateZoneRecordResponse
     */
    CompletableFuture<UpdateZoneRecordResponse> updateZoneRecord(UpdateZoneRecordRequest request);

    /**
     * <b>description</b> :
     * <p>Updates the weight of an internal authoritative DNS record in Alibaba Cloud DNS PrivateZone.</p>
     * 
     * @param request the request parameters of UpdateZoneRecordWeight  UpdateZoneRecordWeightRequest
     * @return UpdateZoneRecordWeightResponse
     */
    CompletableFuture<UpdateZoneRecordWeightResponse> updateZoneRecordWeight(UpdateZoneRecordWeightRequest request);

    /**
     * @param request the request parameters of UpdateZoneRemark  UpdateZoneRemarkRequest
     * @return UpdateZoneRemarkResponse
     */
    CompletableFuture<UpdateZoneRemarkResponse> updateZoneRemark(UpdateZoneRemarkRequest request);

}
