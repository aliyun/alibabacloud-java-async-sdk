// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hdr20170925;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.hdr20170925.models.*;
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
     * @param request the request parameters of ChangeRecoveryPoint  ChangeRecoveryPointRequest
     * @return ChangeRecoveryPointResponse
     */
    CompletableFuture<ChangeRecoveryPointResponse> changeRecoveryPoint(ChangeRecoveryPointRequest request);

    /**
     * @param request the request parameters of CommitFailover  CommitFailoverRequest
     * @return CommitFailoverResponse
     */
    CompletableFuture<CommitFailoverResponse> commitFailover(CommitFailoverRequest request);

    /**
     * <b>description</b> :
     * <p>The disaster recovery site type.</p>
     * 
     * @param request the request parameters of CreateDrSitePair  CreateDrSitePairRequest
     * @return CreateDrSitePairResponse
     */
    CompletableFuture<CreateDrSitePairResponse> createDrSitePair(CreateDrSitePairRequest request);

    /**
     * <b>description</b> :
     * <p>The resource mapping type. Valid values: DR: production to disaster recovery, DRILL: production to drill, and PRODUCT: non-cloud to Alibaba Cloud. Default value: DR.</p>
     * 
     * @param request the request parameters of CreateNetworkMapping  CreateNetworkMappingRequest
     * @return CreateNetworkMappingResponse
     */
    CompletableFuture<CreateNetworkMappingResponse> createNetworkMapping(CreateNetworkMappingRequest request);

    /**
     * @param request the request parameters of CreateProtectionGroup  CreateProtectionGroupRequest
     * @return CreateProtectionGroupResponse
     */
    CompletableFuture<CreateProtectionGroupResponse> createProtectionGroup(CreateProtectionGroupRequest request);

    /**
     * @param request the request parameters of CreateRecoveryPlan  CreateRecoveryPlanRequest
     * @return CreateRecoveryPlanResponse
     */
    CompletableFuture<CreateRecoveryPlanResponse> createRecoveryPlan(CreateRecoveryPlanRequest request);

    /**
     * <b>description</b> :
     * <p>The resource mapping type. Valid values:</p>
     * <ul>
     * <li>DR: production to disaster recovery</li>
     * <li>DRILL: production to drill</li>
     * <li>PRODUCT: non-cloud to Alibaba Cloud
     * Default value: DR.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateSecurityGroupMapping  CreateSecurityGroupMappingRequest
     * @return CreateSecurityGroupMappingResponse
     */
    CompletableFuture<CreateSecurityGroupMappingResponse> createSecurityGroupMapping(CreateSecurityGroupMappingRequest request);

    /**
     * @param request the request parameters of CreateSitePair  CreateSitePairRequest
     * @return CreateSitePairResponse
     */
    CompletableFuture<CreateSitePairResponse> createSitePair(CreateSitePairRequest request);

    /**
     * <b>description</b> :
     * <p>The zone ID of the production site.</p>
     * 
     * @param request the request parameters of CreateZoneMapping  CreateZoneMappingRequest
     * @return CreateZoneMappingResponse
     */
    CompletableFuture<CreateZoneMappingResponse> createZoneMapping(CreateZoneMappingRequest request);

    /**
     * @param request the request parameters of DeleteDrSitePair  DeleteDrSitePairRequest
     * @return DeleteDrSitePairResponse
     */
    CompletableFuture<DeleteDrSitePairResponse> deleteDrSitePair(DeleteDrSitePairRequest request);

    /**
     * <b>description</b> :
     * <p>The resource mapping type. Valid values: DR: production to disaster recovery, DRILL: production to drill, and PRODUCT: non-cloud to Alibaba Cloud. Default value: DR.</p>
     * 
     * @param request the request parameters of DeleteNetworkMapping  DeleteNetworkMappingRequest
     * @return DeleteNetworkMappingResponse
     */
    CompletableFuture<DeleteNetworkMappingResponse> deleteNetworkMapping(DeleteNetworkMappingRequest request);

    /**
     * @param request the request parameters of DeleteProtectionGroup  DeleteProtectionGroupRequest
     * @return DeleteProtectionGroupResponse
     */
    CompletableFuture<DeleteProtectionGroupResponse> deleteProtectionGroup(DeleteProtectionGroupRequest request);

    /**
     * @param request the request parameters of DeleteRecoveryPlan  DeleteRecoveryPlanRequest
     * @return DeleteRecoveryPlanResponse
     */
    CompletableFuture<DeleteRecoveryPlanResponse> deleteRecoveryPlan(DeleteRecoveryPlanRequest request);

    /**
     * <b>description</b> :
     * <p>The resource mapping type. Valid values: DR: production to disaster recovery. DRILL: production to drill. PRODUCT: non-cloud to Alibaba Cloud. Default value: DR.</p>
     * 
     * @param request the request parameters of DeleteSecurityGroupMapping  DeleteSecurityGroupMappingRequest
     * @return DeleteSecurityGroupMappingResponse
     */
    CompletableFuture<DeleteSecurityGroupMappingResponse> deleteSecurityGroupMapping(DeleteSecurityGroupMappingRequest request);

    /**
     * @param request the request parameters of DeleteSitePair  DeleteSitePairRequest
     * @return DeleteSitePairResponse
     */
    CompletableFuture<DeleteSitePairResponse> deleteSitePair(DeleteSitePairRequest request);

    /**
     * @param request the request parameters of DeleteZoneMapping  DeleteZoneMappingRequest
     * @return DeleteZoneMappingResponse
     */
    CompletableFuture<DeleteZoneMappingResponse> deleteZoneMapping(DeleteZoneMappingRequest request);

    /**
     * @param request the request parameters of DescribeAvailableInstanceTypes  DescribeAvailableInstanceTypesRequest
     * @return DescribeAvailableInstanceTypesResponse
     */
    CompletableFuture<DescribeAvailableInstanceTypesResponse> describeAvailableInstanceTypes(DescribeAvailableInstanceTypesRequest request);

    /**
     * <b>description</b> :
     * <p>The replication technology type. hdr_ebs: cloud disk asynchronous replication-based disaster recovery. hdr_cdp: continuous replication-based disaster recovery.</p>
     * 
     * @param request the request parameters of DescribeDrSitePairs  DescribeDrSitePairsRequest
     * @return DescribeDrSitePairsResponse
     */
    CompletableFuture<DescribeDrSitePairsResponse> describeDrSitePairs(DescribeDrSitePairsRequest request);

    /**
     * @param request the request parameters of DescribeInfrastructures  DescribeInfrastructuresRequest
     * @return DescribeInfrastructuresResponse
     */
    CompletableFuture<DescribeInfrastructuresResponse> describeInfrastructures(DescribeInfrastructuresRequest request);

    /**
     * <b>description</b> :
     * <p>The mapping consistency status. Valid values: compliant: Consistent. notcompliant: Inconsistent. creating: Creating.</p>
     * 
     * @param request the request parameters of DescribeNetworkMappings  DescribeNetworkMappingsRequest
     * @return DescribeNetworkMappingsResponse
     */
    CompletableFuture<DescribeNetworkMappingsResponse> describeNetworkMappings(DescribeNetworkMappingsRequest request);

    /**
     * <b>description</b> :
     * <p>The event level. Valid values: CRITICAL: critical; WARNING: warning; INFO: information.</p>
     * 
     * @param request the request parameters of DescribeProtectionGroups  DescribeProtectionGroupsRequest
     * @return DescribeProtectionGroupsResponse
     */
    CompletableFuture<DescribeProtectionGroupsResponse> describeProtectionGroups(DescribeProtectionGroupsRequest request);

    /**
     * @param request the request parameters of DescribeRecoveryPlan  DescribeRecoveryPlanRequest
     * @return DescribeRecoveryPlanResponse
     */
    CompletableFuture<DescribeRecoveryPlanResponse> describeRecoveryPlan(DescribeRecoveryPlanRequest request);

    /**
     * @param request the request parameters of DescribeRecoveryPlans  DescribeRecoveryPlansRequest
     * @return DescribeRecoveryPlansResponse
     */
    CompletableFuture<DescribeRecoveryPlansResponse> describeRecoveryPlans(DescribeRecoveryPlansRequest request);

    /**
     * @param request the request parameters of DescribeRecoveryPoints  DescribeRecoveryPointsRequest
     * @return DescribeRecoveryPointsResponse
     */
    CompletableFuture<DescribeRecoveryPointsResponse> describeRecoveryPoints(DescribeRecoveryPointsRequest request);

    /**
     * @param request the request parameters of DescribeServer  DescribeServerRequest
     * @return DescribeServerResponse
     */
    CompletableFuture<DescribeServerResponse> describeServer(DescribeServerRequest request);

    /**
     * @param request the request parameters of DescribeServers  DescribeServersRequest
     * @return DescribeServersResponse
     */
    CompletableFuture<DescribeServersResponse> describeServers(DescribeServersRequest request);

    /**
     * @param request the request parameters of DescribeSite  DescribeSiteRequest
     * @return DescribeSiteResponse
     */
    CompletableFuture<DescribeSiteResponse> describeSite(DescribeSiteRequest request);

    /**
     * @param request the request parameters of DescribeSitePair  DescribeSitePairRequest
     * @return DescribeSitePairResponse
     */
    CompletableFuture<DescribeSitePairResponse> describeSitePair(DescribeSitePairRequest request);

    /**
     * <b>description</b> :
     * <p>The resource mapping type. Valid values:</p>
     * <ul>
     * <li>DR: Production to disaster recovery.</li>
     * <li>DRILL: Production to drill.</li>
     * <li>PRODUCT: Non-cloud to Alibaba Cloud.
     * Default value: DR.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeSitePairSecurityGroupMappings  DescribeSitePairSecurityGroupMappingsRequest
     * @return DescribeSitePairSecurityGroupMappingsResponse
     */
    CompletableFuture<DescribeSitePairSecurityGroupMappingsResponse> describeSitePairSecurityGroupMappings(DescribeSitePairSecurityGroupMappingsRequest request);

    /**
     * @param request the request parameters of DescribeSitePairStatistics  DescribeSitePairStatisticsRequest
     * @return DescribeSitePairStatisticsResponse
     */
    CompletableFuture<DescribeSitePairStatisticsResponse> describeSitePairStatistics(DescribeSitePairStatisticsRequest request);

    /**
     * @param request the request parameters of DescribeSitePairs  DescribeSitePairsRequest
     * @return DescribeSitePairsResponse
     */
    CompletableFuture<DescribeSitePairsResponse> describeSitePairs(DescribeSitePairsRequest request);

    /**
     * @param request the request parameters of DescribeSummary  DescribeSummaryRequest
     * @return DescribeSummaryResponse
     */
    CompletableFuture<DescribeSummaryResponse> describeSummary(DescribeSummaryRequest request);

    /**
     * @param request the request parameters of DescribeTask  DescribeTaskRequest
     * @return DescribeTaskResponse
     */
    CompletableFuture<DescribeTaskResponse> describeTask(DescribeTaskRequest request);

    /**
     * @param request the request parameters of DescribeTasks  DescribeTasksRequest
     * @return DescribeTasksResponse
     */
    CompletableFuture<DescribeTasksResponse> describeTasks(DescribeTasksRequest request);

    /**
     * @param request the request parameters of DescribeZoneMappings  DescribeZoneMappingsRequest
     * @return DescribeZoneMappingsResponse
     */
    CompletableFuture<DescribeZoneMappingsResponse> describeZoneMappings(DescribeZoneMappingsRequest request);

    /**
     * @param request the request parameters of DisableReplication  DisableReplicationRequest
     * @return DisableReplicationResponse
     */
    CompletableFuture<DisableReplicationResponse> disableReplication(DisableReplicationRequest request);

    /**
     * @param request the request parameters of EnableReplication  EnableReplicationRequest
     * @return EnableReplicationResponse
     */
    CompletableFuture<EnableReplicationResponse> enableReplication(EnableReplicationRequest request);

    /**
     * @param request the request parameters of Failback  FailbackRequest
     * @return FailbackResponse
     */
    CompletableFuture<FailbackResponse> failback(FailbackRequest request);

    /**
     * @param request the request parameters of ForcedFailover  ForcedFailoverRequest
     * @return ForcedFailoverResponse
     */
    CompletableFuture<ForcedFailoverResponse> forcedFailover(ForcedFailoverRequest request);

    /**
     * @param request the request parameters of RegisterServers  RegisterServersRequest
     * @return RegisterServersResponse
     */
    CompletableFuture<RegisterServersResponse> registerServers(RegisterServersRequest request);

    /**
     * @param request the request parameters of ReversedDisableReplication  ReversedDisableReplicationRequest
     * @return ReversedDisableReplicationResponse
     */
    CompletableFuture<ReversedDisableReplicationResponse> reversedDisableReplication(ReversedDisableReplicationRequest request);

    /**
     * @param request the request parameters of ReversedEnableReplication  ReversedEnableReplicationRequest
     * @return ReversedEnableReplicationResponse
     */
    CompletableFuture<ReversedEnableReplicationResponse> reversedEnableReplication(ReversedEnableReplicationRequest request);

    /**
     * @param request the request parameters of ReversedRegisterServer  ReversedRegisterServerRequest
     * @return ReversedRegisterServerResponse
     */
    CompletableFuture<ReversedRegisterServerResponse> reversedRegisterServer(ReversedRegisterServerRequest request);

    /**
     * @param request the request parameters of TestCleanup  TestCleanupRequest
     * @return TestCleanupResponse
     */
    CompletableFuture<TestCleanupResponse> testCleanup(TestCleanupRequest request);

    /**
     * @param request the request parameters of TestFailover  TestFailoverRequest
     * @return TestFailoverResponse
     */
    CompletableFuture<TestFailoverResponse> testFailover(TestFailoverRequest request);

    /**
     * @param request the request parameters of TriggerReversedRegister  TriggerReversedRegisterRequest
     * @return TriggerReversedRegisterResponse
     */
    CompletableFuture<TriggerReversedRegisterResponse> triggerReversedRegister(TriggerReversedRegisterRequest request);

    /**
     * @param request the request parameters of UnregisterServer  UnregisterServerRequest
     * @return UnregisterServerResponse
     */
    CompletableFuture<UnregisterServerResponse> unregisterServer(UnregisterServerRequest request);

    /**
     * @param request the request parameters of UpdateDrSitePair  UpdateDrSitePairRequest
     * @return UpdateDrSitePairResponse
     */
    CompletableFuture<UpdateDrSitePairResponse> updateDrSitePair(UpdateDrSitePairRequest request);

    /**
     * <b>description</b> :
     * <p>The resource mapping type. Valid values:</p>
     * <ul>
     * <li>DR: production to disaster recovery</li>
     * <li>DRILL: production to drill</li>
     * <li>PRODUCT: non-cloud to Alibaba Cloud
     * Default value: DR.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateNetworkMapping  UpdateNetworkMappingRequest
     * @return UpdateNetworkMappingResponse
     */
    CompletableFuture<UpdateNetworkMappingResponse> updateNetworkMapping(UpdateNetworkMappingRequest request);

    /**
     * @param request the request parameters of UpdateProtectionGroup  UpdateProtectionGroupRequest
     * @return UpdateProtectionGroupResponse
     */
    CompletableFuture<UpdateProtectionGroupResponse> updateProtectionGroup(UpdateProtectionGroupRequest request);

    /**
     * @param request the request parameters of UpdateRecoveryPlan  UpdateRecoveryPlanRequest
     * @return UpdateRecoveryPlanResponse
     */
    CompletableFuture<UpdateRecoveryPlanResponse> updateRecoveryPlan(UpdateRecoveryPlanRequest request);

    /**
     * <b>description</b> :
     * <p>The resource mapping type. DR: production to disaster recovery. DRILL: production to drill. PRODUCT: non-cloud to Alibaba Cloud. Default value: DR.</p>
     * 
     * @param request the request parameters of UpdateSecurityGroupMapping  UpdateSecurityGroupMappingRequest
     * @return UpdateSecurityGroupMappingResponse
     */
    CompletableFuture<UpdateSecurityGroupMappingResponse> updateSecurityGroupMapping(UpdateSecurityGroupMappingRequest request);

}
