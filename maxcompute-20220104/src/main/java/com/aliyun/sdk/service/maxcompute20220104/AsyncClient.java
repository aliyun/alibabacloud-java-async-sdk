// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.maxcompute20220104.models.*;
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
     * @param request the request parameters of AddImage  AddImageRequest
     * @return AddImageResponse
     */
    CompletableFuture<AddImageResponse> addImage(AddImageRequest request);

    /**
     * @param request the request parameters of AddMyFocusResource  AddMyFocusResourceRequest
     * @return AddMyFocusResourceResponse
     */
    CompletableFuture<AddMyFocusResourceResponse> addMyFocusResource(AddMyFocusResourceRequest request);

    /**
     * @param request the request parameters of AddTenantUsers  AddTenantUsersRequest
     * @return AddTenantUsersResponse
     */
    CompletableFuture<AddTenantUsersResponse> addTenantUsers(AddTenantUsersRequest request);

    /**
     * @param request the request parameters of ApplyAutoCluster  ApplyAutoClusterRequest
     * @return ApplyAutoClusterResponse
     */
    CompletableFuture<ApplyAutoClusterResponse> applyAutoCluster(ApplyAutoClusterRequest request);

    /**
     * <b>description</b> :
     * <p>Before calling this operation, ensure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a> of MaxCompute elastic reserved CUs.</p>
     * 
     * @param request the request parameters of ApplyComputeQuotaPlan  ApplyComputeQuotaPlanRequest
     * @return ApplyComputeQuotaPlanResponse
     */
    CompletableFuture<ApplyComputeQuotaPlanResponse> applyComputeQuotaPlan(ApplyComputeQuotaPlanRequest request);

    /**
     * @param request the request parameters of CancelAgentChat  CancelAgentChatRequest
     * @return CancelAgentChatResponse
     */
    CompletableFuture<CancelAgentChatResponse> cancelAgentChat(CancelAgentChatRequest request);

    /**
     * <b>description</b> :
     * <p>Invokes the MaxAgent intelligent service, which provides features such as product consultation, business data queries, and job diagnostics for MaxCompute. The API streams the infer procedure, reply messages, and artifact events of the agent by using Server-Sent Events (SSE). Multiple calls with the same chatId share the same conversation context. You can trigger Solutions workflows by using preset commands and commit structured confirmation information for trial runs or full execute by using workflowRequest.</p>
     * 
     * @param request the request parameters of ChatSse  ChatSseRequest
     * @return ChatSseResponse
     */
    CompletableFuture<ChatSseResponse> chatSse(ChatSseRequest request);

<ReturnT> CompletableFuture<ReturnT> chatSseWithAsyncResponseHandler(ChatSseRequest request, AsyncResponseHandler<ChatSseResponse, ReturnT> responseHandler);

    ResponseIterable<String> chatSseWithResponseIterable(ChatSseRequest request);

    /**
     * @param request the request parameters of CheckRamRole  CheckRamRoleRequest
     * @return CheckRamRoleResponse
     */
    CompletableFuture<CheckRamRoleResponse> checkRamRole(CheckRamRoleRequest request);

    /**
     * @param request the request parameters of CheckTunnelAdditional  CheckTunnelAdditionalRequest
     * @return CheckTunnelAdditionalResponse
     */
    CompletableFuture<CheckTunnelAdditionalResponse> checkTunnelAdditional(CheckTunnelAdditionalRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a> of elastic reserved CUs in MaxCompute.</p>
     * <h2>Error codes and troubleshooting.</h2>
     * <h3><code>ILLEGAL_ARGUMENT</code> (HTTP 400)</h3>
     * <p><strong>Cause</strong> The level-2 quota CU configuration in the request failed validation.
     * <strong>Solution</strong> The sum of <code>minCU</code> for all level-2 quotas must equal the <code>minCU</code> of the level-1 quota, and the <code>maxCU</code> of each level-2 quota must be greater than or equal to its <code>minCU</code>. Modify the request based on the specific values in the <code>Message</code> and try again.</p>
     * <h3><code>QUOTA_PLAN_DUPLICATE</code> (HTTP 400)</h3>
     * <p><strong>Cause</strong> The sub-quota configuration of the plan to be created duplicates an existing plan.
     * <strong>Solution</strong> The <code>Message</code> provides the names of the existing plan and the plan to be created. Call <code>ListComputeQuotaPlan</code> to query the plans under the same quota and compare the corresponding sub-quota configurations. If an existing plan meets your requirements, you can reuse it. Changing only the plan name does not resolve the configuration duplication. After using <code>UpdateComputeSubQuota</code>, re-query the Default plan and compare again.</p>
     * 
     * @param request the request parameters of CreateComputeQuotaPlan  CreateComputeQuotaPlanRequest
     * @return CreateComputeQuotaPlanResponse
     */
    CompletableFuture<CreateComputeQuotaPlanResponse> createComputeQuotaPlan(CreateComputeQuotaPlanRequest request);

    /**
     * @param request the request parameters of CreateCrossRegionReplication  CreateCrossRegionReplicationRequest
     * @return CreateCrossRegionReplicationResponse
     */
    CompletableFuture<CreateCrossRegionReplicationResponse> createCrossRegionReplication(CreateCrossRegionReplicationRequest request);

    /**
     * @param request the request parameters of CreateDisasterRecovery  CreateDisasterRecoveryRequest
     * @return CreateDisasterRecoveryResponse
     */
    CompletableFuture<CreateDisasterRecoveryResponse> createDisasterRecovery(CreateDisasterRecoveryRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for Data Transmission Service.</p>
     * 
     * @param request the request parameters of CreateLivyServer  CreateLivyServerRequest
     * @return CreateLivyServerResponse
     */
    CompletableFuture<CreateLivyServerResponse> createLivyServer(CreateLivyServerRequest request);

    /**
     * @param request the request parameters of CreateMaterializedView  CreateMaterializedViewRequest
     * @return CreateMaterializedViewResponse
     */
    CompletableFuture<CreateMaterializedViewResponse> createMaterializedView(CreateMaterializedViewRequest request);

    /**
     * @param request the request parameters of CreateMmsDataSource  CreateMmsDataSourceRequest
     * @return CreateMmsDataSourceResponse
     */
    CompletableFuture<CreateMmsDataSourceResponse> createMmsDataSource(CreateMmsDataSourceRequest request);

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>ILLEGAL_ARGUMENT</code> (HTTP 400)</h3>
     * <p><strong>Cause</strong> The JSON request body is missing or fails validation.
     * <strong>Solution</strong> Send a JSON object. If you do not need to limit the scan scope, use an empty object <code>{}</code>. If you specify <code>dbName</code> or <code>tableNames</code>, make sure that the former is a string and the latter is an array of strings.</p>
     * 
     * @param request the request parameters of CreateMmsFetchMetadataJob  CreateMmsFetchMetadataJobRequest
     * @return CreateMmsFetchMetadataJobResponse
     */
    CompletableFuture<CreateMmsFetchMetadataJobResponse> createMmsFetchMetadataJob(CreateMmsFetchMetadataJobRequest request);

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>ILLEGAL_ARGUMENT</code> (HTTP 400)</h3>
     * <p><strong>Cause</strong> The migration job parameters failed validation. For example, the source objects referenced in <code>srcDbName</code> or <code>tables</code> are not within the visible scope of the current data source.
     * <strong>Solution</strong> If <code>Message</code> is a JSON string, parse the <code>errors</code> field to view the specific fields and causes. Verify the databases and tables based on <code>sourceId</code>. If necessary, use <code>ListMmsDbs</code> and <code>ListMmsTables</code> to query the currently visible objects, correct the parameters, and retry.</p>
     * 
     * @param request the request parameters of CreateMmsJob  CreateMmsJobRequest
     * @return CreateMmsJobResponse
     */
    CompletableFuture<CreateMmsJobResponse> createMmsJob(CreateMmsJobRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for Data Transmission Service.</p>
     * <h2>Prerequisites</h2>
     * <p><code>srcDbName</code> must be the name of a database that has been imported under the data source <code>sourceId</code>. First, call UpdateMmsDataSource (<code>action=START</code>) to start the data source. Then, call CreateMmsFetchMetadataJob to trigger a metadata scan, and use GetMmsFetchMetadataJob to confirm that the scan is complete. After the scan results are imported, call ListMmsDbs to obtain the available <code>srcDbName</code>.</p>
     * <h2>Error codes and troubleshooting.</h2>
     * <h3><code>ILLEGAL_ARGUMENT</code> (HTTP 400)</h3>
     * <p><strong>Cause</strong> The parameters of the scheduled migration task failed validation. For example, <code>srcDbName</code> is missing, or the referenced database or table cannot be found in the specified data source.
     * <strong>Solution</strong> If <code>Message</code> is a JSON string, parse the <code>errors</code> field to locate the specific field. Check whether the database and table referenced by <code>srcDbName</code> have completed metadata import based on the preceding prerequisites, and then retry.</p>
     * 
     * @param request the request parameters of CreateMmsTimer  CreateMmsTimerRequest
     * @return CreateMmsTimerResponse
     */
    CompletableFuture<CreateMmsTimerResponse> createMmsTimer(CreateMmsTimerRequest request);

    /**
     * @param request the request parameters of CreateNetworkLink  CreateNetworkLinkRequest
     * @return CreateNetworkLinkResponse
     */
    CompletableFuture<CreateNetworkLinkResponse> createNetworkLink(CreateNetworkLinkRequest request);

    /**
     * @param request the request parameters of CreatePackage  CreatePackageRequest
     * @return CreatePackageResponse
     */
    CompletableFuture<CreatePackageResponse> createPackage(CreatePackageRequest request);

    /**
     * @param request the request parameters of CreateProject  CreateProjectRequest
     * @return CreateProjectResponse
     */
    CompletableFuture<CreateProjectResponse> createProject(CreateProjectRequest request);

    /**
     * <b>description</b> :
     * <p><em>Before you call this operation, make sure that you fully understand the billing methods and <a href="https://www.aliyun.com/product/maxcompute/pricing?spm=5176.30275541.J_ZGek9Blx07Hclc3Ddt9dg.2.19502f3dPPfezu&scm=20140722.S_card@@%E4%BA%A7%E5%93%81@@143540.S_new~UND~card.ID_card@@%E4%BA%A7%E5%93%81@@143540-RL_MaxCompute-LOC_2024SPSearchCard-OR_ser-PAR1_213c994b17738148516424527d0d07-V_4-RE_new9-P0_0-P1_0">pricing</a> of MaxCompute.</em>*</p>
     * 
     * @param request the request parameters of CreateQuota  CreateQuotaRequest
     * @return CreateQuotaResponse
     */
    CompletableFuture<CreateQuotaResponse> createQuota(CreateQuotaRequest request);

    /**
     * @param request the request parameters of CreateQuotaPlan  CreateQuotaPlanRequest
     * @return CreateQuotaPlanResponse
     */
    CompletableFuture<CreateQuotaPlanResponse> createQuotaPlan(CreateQuotaPlanRequest request);

    /**
     * @param request the request parameters of CreateQuotaRoutingRule  CreateQuotaRoutingRuleRequest
     * @return CreateQuotaRoutingRuleResponse
     */
    CompletableFuture<CreateQuotaRoutingRuleResponse> createQuotaRoutingRule(CreateQuotaRoutingRuleRequest request);

    /**
     * @param request the request parameters of CreateRole  CreateRoleRequest
     * @return CreateRoleResponse
     */
    CompletableFuture<CreateRoleResponse> createRole(CreateRoleRequest request);

    /**
     * @param request the request parameters of CreateSchema  CreateSchemaRequest
     * @return CreateSchemaResponse
     */
    CompletableFuture<CreateSchemaResponse> createSchema(CreateSchemaRequest request);

    /**
     * <b>description</b> :
     * <p><em>Make sure that you fully understand the billing methods and <a href="https://www.aliyun.com/product/maxcompute/pricing?spm=5176.30275541.J_ZGek9Blx07Hclc3Ddt9dg.2.19502f3dPPfezu&scm=20140722.S_card@@%E4%BA%A7%E5%93%81@@143540.S_new~UND~card.ID_card@@%E4%BA%A7%E5%93%81@@143540-RL_MaxCompute-LOC_2024SPSearchCard-OR_ser-PAR1_213c994b17738148516424527d0d07-V_4-RE_new9-P0_0-P1_0">pricing</a> of MaxCompute before you use this operation.</em>*</p>
     * 
     * @param request the request parameters of CreateSparkSession  CreateSparkSessionRequest
     * @return CreateSparkSessionResponse
     */
    CompletableFuture<CreateSparkSessionResponse> createSparkSession(CreateSparkSessionRequest request);

    /**
     * @param request the request parameters of CreateTenantRole  CreateTenantRoleRequest
     * @return CreateTenantRoleResponse
     */
    CompletableFuture<CreateTenantRoleResponse> createTenantRole(CreateTenantRoleRequest request);

    /**
     * @param request the request parameters of DeleteComputeQuotaPlan  DeleteComputeQuotaPlanRequest
     * @return DeleteComputeQuotaPlanResponse
     */
    CompletableFuture<DeleteComputeQuotaPlanResponse> deleteComputeQuotaPlan(DeleteComputeQuotaPlanRequest request);

    /**
     * @param request the request parameters of DeleteCrossRegionReplication  DeleteCrossRegionReplicationRequest
     * @return DeleteCrossRegionReplicationResponse
     */
    CompletableFuture<DeleteCrossRegionReplicationResponse> deleteCrossRegionReplication(DeleteCrossRegionReplicationRequest request);

    /**
     * @param request the request parameters of DeleteDisasterRecovery  DeleteDisasterRecoveryRequest
     * @return DeleteDisasterRecoveryResponse
     */
    CompletableFuture<DeleteDisasterRecoveryResponse> deleteDisasterRecovery(DeleteDisasterRecoveryRequest request);

    /**
     * <b>description</b> :
     * <p>Before calling this operation, ensure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups for Data Transmission Service and elastic reserved compute resources.</p>
     * 
     * @param request the request parameters of DeleteLivyServer  DeleteLivyServerRequest
     * @return DeleteLivyServerResponse
     */
    CompletableFuture<DeleteLivyServerResponse> deleteLivyServer(DeleteLivyServerRequest request);

    /**
     * @param request the request parameters of DeleteMaterializedView  DeleteMaterializedViewRequest
     * @return DeleteMaterializedViewResponse
     */
    CompletableFuture<DeleteMaterializedViewResponse> deleteMaterializedView(DeleteMaterializedViewRequest request);

    /**
     * @param request the request parameters of DeleteMmsDataSource  DeleteMmsDataSourceRequest
     * @return DeleteMmsDataSourceResponse
     */
    CompletableFuture<DeleteMmsDataSourceResponse> deleteMmsDataSource(DeleteMmsDataSourceRequest request);

    /**
     * @param request the request parameters of DeleteMmsJob  DeleteMmsJobRequest
     * @return DeleteMmsJobResponse
     */
    CompletableFuture<DeleteMmsJobResponse> deleteMmsJob(DeleteMmsJobRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for Data Transmission.</p>
     * 
     * @param request the request parameters of DeleteMmsTimer  DeleteMmsTimerRequest
     * @return DeleteMmsTimerResponse
     */
    CompletableFuture<DeleteMmsTimerResponse> deleteMmsTimer(DeleteMmsTimerRequest request);

    /**
     * @param request the request parameters of DeleteProject  DeleteProjectRequest
     * @return DeleteProjectResponse
     */
    CompletableFuture<DeleteProjectResponse> deleteProject(DeleteProjectRequest request);

    /**
     * @param request the request parameters of DeleteQuotaPlan  DeleteQuotaPlanRequest
     * @return DeleteQuotaPlanResponse
     */
    CompletableFuture<DeleteQuotaPlanResponse> deleteQuotaPlan(DeleteQuotaPlanRequest request);

    /**
     * @param request the request parameters of DeleteRole  DeleteRoleRequest
     * @return DeleteRoleResponse
     */
    CompletableFuture<DeleteRoleResponse> deleteRole(DeleteRoleRequest request);

    /**
     * @param request the request parameters of DeleteSchema  DeleteSchemaRequest
     * @return DeleteSchemaResponse
     */
    CompletableFuture<DeleteSchemaResponse> deleteSchema(DeleteSchemaRequest request);

    /**
     * @param request the request parameters of DescribeRegions  DescribeRegionsRequest
     * @return DescribeRegionsResponse
     */
    CompletableFuture<DescribeRegionsResponse> describeRegions(DescribeRegionsRequest request);

    /**
     * @param request the request parameters of ExistLxResources  ExistLxResourcesRequest
     * @return ExistLxResourcesResponse
     */
    CompletableFuture<ExistLxResourcesResponse> existLxResources(ExistLxResourcesRequest request);

    /**
     * @param request the request parameters of GetAclAuthInfo  GetAclAuthInfoRequest
     * @return GetAclAuthInfoResponse
     */
    CompletableFuture<GetAclAuthInfoResponse> getAclAuthInfo(GetAclAuthInfoRequest request);

    /**
     * @param request the request parameters of GetAutoClusterEstimatedUtility  GetAutoClusterEstimatedUtilityRequest
     * @return GetAutoClusterEstimatedUtilityResponse
     */
    CompletableFuture<GetAutoClusterEstimatedUtilityResponse> getAutoClusterEstimatedUtility(GetAutoClusterEstimatedUtilityRequest request);

    /**
     * @param request the request parameters of GetAutoClusterEstimatedUtilityByProject  GetAutoClusterEstimatedUtilityByProjectRequest
     * @return GetAutoClusterEstimatedUtilityByProjectResponse
     */
    CompletableFuture<GetAutoClusterEstimatedUtilityByProjectResponse> getAutoClusterEstimatedUtilityByProject(GetAutoClusterEstimatedUtilityByProjectRequest request);

    /**
     * @param request the request parameters of GetAutoClusterInfo  GetAutoClusterInfoRequest
     * @return GetAutoClusterInfoResponse
     */
    CompletableFuture<GetAutoClusterInfoResponse> getAutoClusterInfo(GetAutoClusterInfoRequest request);

    /**
     * @param request the request parameters of GetAutoClusterSuggestion  GetAutoClusterSuggestionRequest
     * @return GetAutoClusterSuggestionResponse
     */
    CompletableFuture<GetAutoClusterSuggestionResponse> getAutoClusterSuggestion(GetAutoClusterSuggestionRequest request);

    /**
     * @param request the request parameters of GetAutoClusterUtility  GetAutoClusterUtilityRequest
     * @return GetAutoClusterUtilityResponse
     */
    CompletableFuture<GetAutoClusterUtilityResponse> getAutoClusterUtility(GetAutoClusterUtilityRequest request);

    /**
     * @param request the request parameters of GetAutoClusterUtilityByProject  GetAutoClusterUtilityByProjectRequest
     * @return GetAutoClusterUtilityByProjectResponse
     */
    CompletableFuture<GetAutoClusterUtilityByProjectResponse> getAutoClusterUtilityByProject(GetAutoClusterUtilityByProjectRequest request);

    /**
     * @param request the request parameters of GetAutoMvDetail  GetAutoMvDetailRequest
     * @return GetAutoMvDetailResponse
     */
    CompletableFuture<GetAutoMvDetailResponse> getAutoMvDetail(GetAutoMvDetailRequest request);

    /**
     * @param request the request parameters of GetAutoMvUtility  GetAutoMvUtilityRequest
     * @return GetAutoMvUtilityResponse
     */
    CompletableFuture<GetAutoMvUtilityResponse> getAutoMvUtility(GetAutoMvUtilityRequest request);

    /**
     * @param request the request parameters of GetAutoMvUtilityByProject  GetAutoMvUtilityByProjectRequest
     * @return GetAutoMvUtilityByProjectResponse
     */
    CompletableFuture<GetAutoMvUtilityByProjectResponse> getAutoMvUtilityByProject(GetAutoMvUtilityByProjectRequest request);

    /**
     * @param request the request parameters of GetAutoMvUtilityTrend  GetAutoMvUtilityTrendRequest
     * @return GetAutoMvUtilityTrendResponse
     */
    CompletableFuture<GetAutoMvUtilityTrendResponse> getAutoMvUtilityTrend(GetAutoMvUtilityTrendRequest request);

    /**
     * @param request the request parameters of GetAutoMvUtilityTrendByProject  GetAutoMvUtilityTrendByProjectRequest
     * @return GetAutoMvUtilityTrendByProjectResponse
     */
    CompletableFuture<GetAutoMvUtilityTrendByProjectResponse> getAutoMvUtilityTrendByProject(GetAutoMvUtilityTrendByProjectRequest request);

    /**
     * @param request the request parameters of GetComputeEffectivePlan  GetComputeEffectivePlanRequest
     * @return GetComputeEffectivePlanResponse
     */
    CompletableFuture<GetComputeEffectivePlanResponse> getComputeEffectivePlan(GetComputeEffectivePlanRequest request);

    /**
     * @param request the request parameters of GetComputeQuotaPlan  GetComputeQuotaPlanRequest
     * @return GetComputeQuotaPlanResponse
     */
    CompletableFuture<GetComputeQuotaPlanResponse> getComputeQuotaPlan(GetComputeQuotaPlanRequest request);

    /**
     * @param request the request parameters of GetComputeQuotaSchedule  GetComputeQuotaScheduleRequest
     * @return GetComputeQuotaScheduleResponse
     */
    CompletableFuture<GetComputeQuotaScheduleResponse> getComputeQuotaSchedule(GetComputeQuotaScheduleRequest request);

    /**
     * @param request the request parameters of GetConversationMessages  GetConversationMessagesRequest
     * @return GetConversationMessagesResponse
     */
    CompletableFuture<GetConversationMessagesResponse> getConversationMessages(GetConversationMessagesRequest request);

    /**
     * @param request the request parameters of GetCrossRegionReplicationTrends  GetCrossRegionReplicationTrendsRequest
     * @return GetCrossRegionReplicationTrendsResponse
     */
    CompletableFuture<GetCrossRegionReplicationTrendsResponse> getCrossRegionReplicationTrends(GetCrossRegionReplicationTrendsRequest request);

    /**
     * @param request the request parameters of GetDiagnosisCount  GetDiagnosisCountRequest
     * @return GetDiagnosisCountResponse
     */
    CompletableFuture<GetDiagnosisCountResponse> getDiagnosisCount(GetDiagnosisCountRequest request);

    /**
     * @param request the request parameters of GetDisasterRecovery  GetDisasterRecoveryRequest
     * @return GetDisasterRecoveryResponse
     */
    CompletableFuture<GetDisasterRecoveryResponse> getDisasterRecovery(GetDisasterRecoveryRequest request);

    /**
     * @param request the request parameters of GetEcsQuotaUsage  GetEcsQuotaUsageRequest
     * @return GetEcsQuotaUsageResponse
     */
    CompletableFuture<GetEcsQuotaUsageResponse> getEcsQuotaUsage(GetEcsQuotaUsageRequest request);

    /**
     * @param request the request parameters of GetEffectivePlan  GetEffectivePlanRequest
     * @return GetEffectivePlanResponse
     */
    CompletableFuture<GetEffectivePlanResponse> getEffectivePlan(GetEffectivePlanRequest request);

    /**
     * @param request the request parameters of GetErrorMsg  GetErrorMsgRequest
     * @return GetErrorMsgResponse
     */
    CompletableFuture<GetErrorMsgResponse> getErrorMsg(GetErrorMsgRequest request);

    /**
     * @param request the request parameters of GetExistUserResourceRegion  GetExistUserResourceRegionRequest
     * @return GetExistUserResourceRegionResponse
     */
    CompletableFuture<GetExistUserResourceRegionResponse> getExistUserResourceRegion(GetExistUserResourceRegionRequest request);

    /**
     * @param request the request parameters of GetFunctionInfo  GetFunctionInfoRequest
     * @return GetFunctionInfoResponse
     */
    CompletableFuture<GetFunctionInfoResponse> getFunctionInfo(GetFunctionInfoRequest request);

    /**
     * @param request the request parameters of GetFuxiSensor  GetFuxiSensorRequest
     * @return GetFuxiSensorResponse
     */
    CompletableFuture<GetFuxiSensorResponse> getFuxiSensor(GetFuxiSensorRequest request);

    /**
     * @param request the request parameters of GetIfSupportMultiAz  GetIfSupportMultiAzRequest
     * @return GetIfSupportMultiAzResponse
     */
    CompletableFuture<GetIfSupportMultiAzResponse> getIfSupportMultiAz(GetIfSupportMultiAzRequest request);

    /**
     * @param request the request parameters of GetImage  GetImageRequest
     * @return GetImageResponse
     */
    CompletableFuture<GetImageResponse> getImage(GetImageRequest request);

    /**
     * @param request the request parameters of GetJobAnalyzeQuotaDistribution  GetJobAnalyzeQuotaDistributionRequest
     * @return GetJobAnalyzeQuotaDistributionResponse
     */
    CompletableFuture<GetJobAnalyzeQuotaDistributionResponse> getJobAnalyzeQuotaDistribution(GetJobAnalyzeQuotaDistributionRequest request);

    /**
     * @param request the request parameters of GetJobAnalyzeQuotaUsage  GetJobAnalyzeQuotaUsageRequest
     * @return GetJobAnalyzeQuotaUsageResponse
     */
    CompletableFuture<GetJobAnalyzeQuotaUsageResponse> getJobAnalyzeQuotaUsage(GetJobAnalyzeQuotaUsageRequest request);

    /**
     * @param request the request parameters of GetJobCount  GetJobCountRequest
     * @return GetJobCountResponse
     */
    CompletableFuture<GetJobCountResponse> getJobCount(GetJobCountRequest request);

    /**
     * @param request the request parameters of GetJobInfo  GetJobInfoRequest
     * @return GetJobInfoResponse
     */
    CompletableFuture<GetJobInfoResponse> getJobInfo(GetJobInfoRequest request);

    /**
     * @param request the request parameters of GetJobLogView  GetJobLogViewRequest
     * @return GetJobLogViewResponse
     */
    CompletableFuture<GetJobLogViewResponse> getJobLogView(GetJobLogViewRequest request);

    /**
     * @param request the request parameters of GetJobResourceUsage  GetJobResourceUsageRequest
     * @return GetJobResourceUsageResponse
     */
    CompletableFuture<GetJobResourceUsageResponse> getJobResourceUsage(GetJobResourceUsageRequest request);

    /**
     * @param request the request parameters of GetJobSummaryByPreCompute  GetJobSummaryByPreComputeRequest
     * @return GetJobSummaryByPreComputeResponse
     */
    CompletableFuture<GetJobSummaryByPreComputeResponse> getJobSummaryByPreCompute(GetJobSummaryByPreComputeRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the billing methods and pricing of exclusive resource groups and elastic reserved compute resources for data transfer &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>.</p>
     * 
     * @param request the request parameters of GetLivyServer  GetLivyServerRequest
     * @return GetLivyServerResponse
     */
    CompletableFuture<GetLivyServerResponse> getLivyServer(GetLivyServerRequest request);

    /**
     * <b>description</b> :
     * <p>Generates an offline Logview file for a specified MaxCompute instance and returns a presigned Object Storage Service (OSS) download URL.</p>
     * <h2>Procedure</h2>
     * <ol>
     * <li>Specify the project name by using the project path parameter, and specify the instance ID in the project by using the instance parameter.</li>
     * <li>Set useVpcEndpoint based on the download environment. If this parameter is not specified or is set to false, the default OSS endpoint is used. If it is set to true, the OSS VPC endpoint configured on the server is used. The download client must have network access to the selected endpoint.</li>
     * <li>Obtain the URL from the data field in the success response, and download the file within the validity period of the URL. The URL expires 10 minutes after it is generated. If the URL expires, call this operation again to obtain a new URL.</li>
     * </ol>
     * <h2>File and usage instructions</h2>
     * <ul>
     * <li>The downloaded file is named logview_detail_{project}_{instance}.txt, and the file content is offline Logview data in UTF-8 encoded JSON format. The specific data varies based on the instance task type and available information, and is not guaranteed to include execution results.</li>
     * <li>Each call rebuilds and uploads the offline Logview data. The same file object path is used for the same project and instance, and a subsequent upload overwrites the previous content.</li>
     * <li>This operation returns a download URL upon success and does not directly return a file stream. A success response identifies the request by using requestId and returns the download URL in data. httpCode, errorCode, and errorMsg are common response fields. These fields are not assigned values when this operation is successfully processed, but they are not guaranteed to be omitted from the response.</li>
     * <li>If useVpcEndpoint is set to true and the server does not have an OSS VPC endpoint configured, URL generation fails and does not automatically fall back to the default endpoint.</li>
     * <li>The sample URL in data is masked and is used only to illustrate the format. It cannot be used for actual downloads.</li>
     * </ul>
     * 
     * @param request the request parameters of GetLogviewDownloadUrl  GetLogviewDownloadUrlRequest
     * @return GetLogviewDownloadUrlResponse
     */
    CompletableFuture<GetLogviewDownloadUrlResponse> getLogviewDownloadUrl(GetLogviewDownloadUrlRequest request);

    /**
     * @param request the request parameters of GetLogviewTableDownloadUrl  GetLogviewTableDownloadUrlRequest
     * @return GetLogviewTableDownloadUrlResponse
     */
    CompletableFuture<GetLogviewTableDownloadUrlResponse> getLogviewTableDownloadUrl(GetLogviewTableDownloadUrlRequest request);

    /**
     * @param request the request parameters of GetMaterializedView  GetMaterializedViewRequest
     * @return GetMaterializedViewResponse
     */
    CompletableFuture<GetMaterializedViewResponse> getMaterializedView(GetMaterializedViewRequest request);

    /**
     * @param request the request parameters of GetMaterializedViewsUtility  GetMaterializedViewsUtilityRequest
     * @return GetMaterializedViewsUtilityResponse
     */
    CompletableFuture<GetMaterializedViewsUtilityResponse> getMaterializedViewsUtility(GetMaterializedViewsUtilityRequest request);

    /**
     * @param request the request parameters of GetMaterializedViewsUtilityByProject  GetMaterializedViewsUtilityByProjectRequest
     * @return GetMaterializedViewsUtilityByProjectResponse
     */
    CompletableFuture<GetMaterializedViewsUtilityByProjectResponse> getMaterializedViewsUtilityByProject(GetMaterializedViewsUtilityByProjectRequest request);

    /**
     * @param request the request parameters of GetMatrixByParserTypeAndId  GetMatrixByParserTypeAndIdRequest
     * @return GetMatrixByParserTypeAndIdResponse
     */
    CompletableFuture<GetMatrixByParserTypeAndIdResponse> getMatrixByParserTypeAndId(GetMatrixByParserTypeAndIdRequest request);

    /**
     * @param request the request parameters of GetMetric  GetMetricRequest
     * @return GetMetricResponse
     */
    CompletableFuture<GetMetricResponse> getMetric(GetMetricRequest request);

    /**
     * @param request the request parameters of GetMmsAsyncTask  GetMmsAsyncTaskRequest
     * @return GetMmsAsyncTaskResponse
     */
    CompletableFuture<GetMmsAsyncTaskResponse> getMmsAsyncTask(GetMmsAsyncTaskRequest request);

    /**
     * @param request the request parameters of GetMmsDataSource  GetMmsDataSourceRequest
     * @return GetMmsDataSourceResponse
     */
    CompletableFuture<GetMmsDataSourceResponse> getMmsDataSource(GetMmsDataSourceRequest request);

    /**
     * @param request the request parameters of GetMmsDb  GetMmsDbRequest
     * @return GetMmsDbResponse
     */
    CompletableFuture<GetMmsDbResponse> getMmsDb(GetMmsDbRequest request);

    /**
     * @param request the request parameters of GetMmsFetchMetadataJob  GetMmsFetchMetadataJobRequest
     * @return GetMmsFetchMetadataJobResponse
     */
    CompletableFuture<GetMmsFetchMetadataJobResponse> getMmsFetchMetadataJob(GetMmsFetchMetadataJobRequest request);

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The requested migration job is not found under the specified data source, or the job is not visible to the current caller.
     * <strong>Solution</strong> Verify the sourceId, and then call ListMmsJobs to query the visible jobs under the data source. Correct the jobId based on the job ID in the Message and retry.</p>
     * 
     * @param request the request parameters of GetMmsJob  GetMmsJobRequest
     * @return GetMmsJobResponse
     */
    CompletableFuture<GetMmsJobResponse> getMmsJob(GetMmsJobRequest request);

    /**
     * @param request the request parameters of GetMmsNetworkBandwidth  GetMmsNetworkBandwidthRequest
     * @return GetMmsNetworkBandwidthResponse
     */
    CompletableFuture<GetMmsNetworkBandwidthResponse> getMmsNetworkBandwidth(GetMmsNetworkBandwidthRequest request);

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The requested partition is not found under the specified data source, or the partition is invisible to the current caller.
     * <strong>Solution</strong> Verify the <code>sourceId</code> and <code>partitionId</code> values. Call <code>ListMmsPartitions</code> under the corresponding table to query visible partitions, and confirm the partition ID before querying.</p>
     * 
     * @param request the request parameters of GetMmsPartition  GetMmsPartitionRequest
     * @return GetMmsPartitionResponse
     */
    CompletableFuture<GetMmsPartitionResponse> getMmsPartition(GetMmsPartitionRequest request);

    /**
     * @param request the request parameters of GetMmsTable  GetMmsTableRequest
     * @return GetMmsTableResponse
     */
    CompletableFuture<GetMmsTableResponse> getMmsTable(GetMmsTableRequest request);

    /**
     * @param request the request parameters of GetMmsTask  GetMmsTaskRequest
     * @return GetMmsTaskResponse
     */
    CompletableFuture<GetMmsTaskResponse> getMmsTask(GetMmsTaskRequest request);

    /**
     * <b>description</b> :
     * <p>Before calling this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for Data Transmission Service.</p>
     * <h2>Error codes and troubleshooting.</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The specified data source or scheduled task cannot be found in the current call scope.
     * <strong>Solution</strong> First, check Message to determine whether the missing item is a data source or a scheduled task. Use ListMmsDataSources to verify sourceId, and then use ListMmsTimers to verify timerId under the data source.</p>
     * 
     * @param request the request parameters of GetMmsTimer  GetMmsTimerRequest
     * @return GetMmsTimerResponse
     */
    CompletableFuture<GetMmsTimerResponse> getMmsTimer(GetMmsTimerRequest request);

    /**
     * @param request the request parameters of GetMvRecommendation  GetMvRecommendationRequest
     * @return GetMvRecommendationResponse
     */
    CompletableFuture<GetMvRecommendationResponse> getMvRecommendation(GetMvRecommendationRequest request);

    /**
     * @param request the request parameters of GetMvRecommendationsUtility  GetMvRecommendationsUtilityRequest
     * @return GetMvRecommendationsUtilityResponse
     */
    CompletableFuture<GetMvRecommendationsUtilityResponse> getMvRecommendationsUtility(GetMvRecommendationsUtilityRequest request);

    /**
     * @param request the request parameters of GetMvRecommendationsUtilityByProject  GetMvRecommendationsUtilityByProjectRequest
     * @return GetMvRecommendationsUtilityByProjectResponse
     */
    CompletableFuture<GetMvRecommendationsUtilityByProjectResponse> getMvRecommendationsUtilityByProject(GetMvRecommendationsUtilityByProjectRequest request);

    /**
     * @param request the request parameters of GetNetworkLink  GetNetworkLinkRequest
     * @return GetNetworkLinkResponse
     */
    CompletableFuture<GetNetworkLinkResponse> getNetworkLink(GetNetworkLinkRequest request);

    /**
     * @param request the request parameters of GetOperationHistory  GetOperationHistoryRequest
     * @return GetOperationHistoryResponse
     */
    CompletableFuture<GetOperationHistoryResponse> getOperationHistory(GetOperationHistoryRequest request);

    /**
     * @param request the request parameters of GetPackage  GetPackageRequest
     * @return GetPackageResponse
     */
    CompletableFuture<GetPackageResponse> getPackage(GetPackageRequest request);

    /**
     * @param request the request parameters of GetPeriodicTask  GetPeriodicTaskRequest
     * @return GetPeriodicTaskResponse
     */
    CompletableFuture<GetPeriodicTaskResponse> getPeriodicTask(GetPeriodicTaskRequest request);

    /**
     * @param request the request parameters of GetProgress  GetProgressRequest
     * @return GetProgressResponse
     */
    CompletableFuture<GetProgressResponse> getProgress(GetProgressRequest request);

    /**
     * @param request the request parameters of GetProject  GetProjectRequest
     * @return GetProjectResponse
     */
    CompletableFuture<GetProjectResponse> getProject(GetProjectRequest request);

    /**
     * @param request the request parameters of GetQuota  GetQuotaRequest
     * @return GetQuotaResponse
     */
    CompletableFuture<GetQuotaResponse> getQuota(GetQuotaRequest request);

    /**
     * @param request the request parameters of GetQuotaPlan  GetQuotaPlanRequest
     * @return GetQuotaPlanResponse
     */
    CompletableFuture<GetQuotaPlanResponse> getQuotaPlan(GetQuotaPlanRequest request);

    /**
     * @param request the request parameters of GetQuotaRoutingRule  GetQuotaRoutingRuleRequest
     * @return GetQuotaRoutingRuleResponse
     */
    CompletableFuture<GetQuotaRoutingRuleResponse> getQuotaRoutingRule(GetQuotaRoutingRuleRequest request);

    /**
     * @param request the request parameters of GetQuotaSchedule  GetQuotaScheduleRequest
     * @return GetQuotaScheduleResponse
     */
    CompletableFuture<GetQuotaScheduleResponse> getQuotaSchedule(GetQuotaScheduleRequest request);

    /**
     * @param request the request parameters of GetQuotaUsage  GetQuotaUsageRequest
     * @return GetQuotaUsageResponse
     */
    CompletableFuture<GetQuotaUsageResponse> getQuotaUsage(GetQuotaUsageRequest request);

    /**
     * @param request the request parameters of GetResourceInfo  GetResourceInfoRequest
     * @return GetResourceInfoResponse
     */
    CompletableFuture<GetResourceInfoResponse> getResourceInfo(GetResourceInfoRequest request);

    /**
     * @param request the request parameters of GetRoleAcl  GetRoleAclRequest
     * @return GetRoleAclResponse
     */
    CompletableFuture<GetRoleAclResponse> getRoleAcl(GetRoleAclRequest request);

    /**
     * @param request the request parameters of GetRoleAclOnObject  GetRoleAclOnObjectRequest
     * @return GetRoleAclOnObjectResponse
     */
    CompletableFuture<GetRoleAclOnObjectResponse> getRoleAclOnObject(GetRoleAclOnObjectRequest request);

    /**
     * @param request the request parameters of GetRolePolicy  GetRolePolicyRequest
     * @return GetRolePolicyResponse
     */
    CompletableFuture<GetRolePolicyResponse> getRolePolicy(GetRolePolicyRequest request);

    /**
     * @param request the request parameters of GetRunningJobs  GetRunningJobsRequest
     * @return GetRunningJobsResponse
     */
    CompletableFuture<GetRunningJobsResponse> getRunningJobs(GetRunningJobsRequest request);

    /**
     * @param request the request parameters of GetSQLJobDiagnosis  GetSQLJobDiagnosisRequest
     * @return GetSQLJobDiagnosisResponse
     */
    CompletableFuture<GetSQLJobDiagnosisResponse> getSQLJobDiagnosis(GetSQLJobDiagnosisRequest request);

    /**
     * <b>description</b> :
     * <p>Make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for Data Transmission Service before you call this API operation.</p>
     * 
     * @param request the request parameters of GetSparkSession  GetSparkSessionRequest
     * @return GetSparkSessionResponse
     */
    CompletableFuture<GetSparkSessionResponse> getSparkSession(GetSparkSessionRequest request);

    /**
     * @param request the request parameters of GetSpeed  GetSpeedRequest
     * @return GetSpeedResponse
     */
    CompletableFuture<GetSpeedResponse> getSpeed(GetSpeedRequest request);

    /**
     * @param request the request parameters of GetStorageAmountSummary  GetStorageAmountSummaryRequest
     * @return GetStorageAmountSummaryResponse
     */
    CompletableFuture<GetStorageAmountSummaryResponse> getStorageAmountSummary(GetStorageAmountSummaryRequest request);

    /**
     * @param request the request parameters of GetStorageSizeSummary  GetStorageSizeSummaryRequest
     * @return GetStorageSizeSummaryResponse
     */
    CompletableFuture<GetStorageSizeSummaryResponse> getStorageSizeSummary(GetStorageSizeSummaryRequest request);

    /**
     * @param request the request parameters of GetStorageSuggestion  GetStorageSuggestionRequest
     * @return GetStorageSuggestionResponse
     */
    CompletableFuture<GetStorageSuggestionResponse> getStorageSuggestion(GetStorageSuggestionRequest request);

    /**
     * @param request the request parameters of GetStorageSuggestionByProject  GetStorageSuggestionByProjectRequest
     * @return GetStorageSuggestionByProjectResponse
     */
    CompletableFuture<GetStorageSuggestionByProjectResponse> getStorageSuggestionByProject(GetStorageSuggestionByProjectRequest request);

    /**
     * @param request the request parameters of GetStorageSuggestionDownloadUrl  GetStorageSuggestionDownloadUrlRequest
     * @return GetStorageSuggestionDownloadUrlResponse
     */
    CompletableFuture<GetStorageSuggestionDownloadUrlResponse> getStorageSuggestionDownloadUrl(GetStorageSuggestionDownloadUrlRequest request);

    /**
     * @param request the request parameters of GetStorageSuggestionEstimateInfo  GetStorageSuggestionEstimateInfoRequest
     * @return GetStorageSuggestionEstimateInfoResponse
     */
    CompletableFuture<GetStorageSuggestionEstimateInfoResponse> getStorageSuggestionEstimateInfo(GetStorageSuggestionEstimateInfoRequest request);

    /**
     * @param request the request parameters of GetStorageSuggestionEstimateSummary  GetStorageSuggestionEstimateSummaryRequest
     * @return GetStorageSuggestionEstimateSummaryResponse
     */
    CompletableFuture<GetStorageSuggestionEstimateSummaryResponse> getStorageSuggestionEstimateSummary(GetStorageSuggestionEstimateSummaryRequest request);

    /**
     * @param request the request parameters of GetStorageSuggestionSummary  GetStorageSuggestionSummaryRequest
     * @return GetStorageSuggestionSummaryResponse
     */
    CompletableFuture<GetStorageSuggestionSummaryResponse> getStorageSuggestionSummary(GetStorageSuggestionSummaryRequest request);

    /**
     * @param request the request parameters of GetStorageSuggestionSummaryByProject  GetStorageSuggestionSummaryByProjectRequest
     * @return GetStorageSuggestionSummaryByProjectResponse
     */
    CompletableFuture<GetStorageSuggestionSummaryByProjectResponse> getStorageSuggestionSummaryByProject(GetStorageSuggestionSummaryByProjectRequest request);

    /**
     * @param request the request parameters of GetStorageSummaryCompared  GetStorageSummaryComparedRequest
     * @return GetStorageSummaryComparedResponse
     */
    CompletableFuture<GetStorageSummaryComparedResponse> getStorageSummaryCompared(GetStorageSummaryComparedRequest request);

    /**
     * @param request the request parameters of GetSubStatusHistory  GetSubStatusHistoryRequest
     * @return GetSubStatusHistoryResponse
     */
    CompletableFuture<GetSubStatusHistoryResponse> getSubStatusHistory(GetSubStatusHistoryRequest request);

    /**
     * @param request the request parameters of GetTableInfo  GetTableInfoRequest
     * @return GetTableInfoResponse
     */
    CompletableFuture<GetTableInfoResponse> getTableInfo(GetTableInfoRequest request);

    /**
     * @param request the request parameters of GetTaskType  GetTaskTypeRequest
     * @return GetTaskTypeResponse
     */
    CompletableFuture<GetTaskTypeResponse> getTaskType(GetTaskTypeRequest request);

    /**
     * @param request the request parameters of GetTenant  GetTenantRequest
     * @return GetTenantResponse
     */
    CompletableFuture<GetTenantResponse> getTenant(GetTenantRequest request);

    /**
     * @param request the request parameters of GetTenantRolePolicy  GetTenantRolePolicyRequest
     * @return GetTenantRolePolicyResponse
     */
    CompletableFuture<GetTenantRolePolicyResponse> getTenantRolePolicy(GetTenantRolePolicyRequest request);

    /**
     * @param request the request parameters of GetTenantSetting  GetTenantSettingRequest
     * @return GetTenantSettingResponse
     */
    CompletableFuture<GetTenantSettingResponse> getTenantSetting(GetTenantSettingRequest request);

    /**
     * @param request the request parameters of GetTenantUser  GetTenantUserRequest
     * @return GetTenantUserResponse
     */
    CompletableFuture<GetTenantUserResponse> getTenantUser(GetTenantUserRequest request);

    /**
     * @param request the request parameters of GetTrustedProjects  GetTrustedProjectsRequest
     * @return GetTrustedProjectsResponse
     */
    CompletableFuture<GetTrustedProjectsResponse> getTrustedProjects(GetTrustedProjectsRequest request);

    /**
     * @param request the request parameters of GetUserInfoByProject  GetUserInfoByProjectRequest
     * @return GetUserInfoByProjectResponse
     */
    CompletableFuture<GetUserInfoByProjectResponse> getUserInfoByProject(GetUserInfoByProjectRequest request);

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>ILLEGAL_ARGUMENT</code> (HTTP 400)</h3>
     * <p><strong>Cause</strong>: The <code>instanceId</code> in the request did not pass the MaxQA job validation.
     * <strong>Solution</strong>: If you receive <code>invalid MaxQA job</code>, use <code>ListJobInfos</code> to verify the <code>instanceId</code> and job status. Confirm that the job to be stopped is the target job and is still running before you retry.</p>
     * 
     * @param request the request parameters of KillJobs  KillJobsRequest
     * @return KillJobsResponse
     */
    CompletableFuture<KillJobsResponse> killJobs(KillJobsRequest request);

    /**
     * @param request the request parameters of ListAllTenantRoles  ListAllTenantRolesRequest
     * @return ListAllTenantRolesResponse
     */
    CompletableFuture<ListAllTenantRolesResponse> listAllTenantRoles(ListAllTenantRolesRequest request);

    /**
     * @param request the request parameters of ListArtifacts  ListArtifactsRequest
     * @return ListArtifactsResponse
     */
    CompletableFuture<ListArtifactsResponse> listArtifacts(ListArtifactsRequest request);

    /**
     * @param request the request parameters of ListAutoClusterInfo  ListAutoClusterInfoRequest
     * @return ListAutoClusterInfoResponse
     */
    CompletableFuture<ListAutoClusterInfoResponse> listAutoClusterInfo(ListAutoClusterInfoRequest request);

    /**
     * @param request the request parameters of ListAutoClusterInfoByProject  ListAutoClusterInfoByProjectRequest
     * @return ListAutoClusterInfoByProjectResponse
     */
    CompletableFuture<ListAutoClusterInfoByProjectResponse> listAutoClusterInfoByProject(ListAutoClusterInfoByProjectRequest request);

    /**
     * @param request the request parameters of ListAutoClusterJobInfo  ListAutoClusterJobInfoRequest
     * @return ListAutoClusterJobInfoResponse
     */
    CompletableFuture<ListAutoClusterJobInfoResponse> listAutoClusterJobInfo(ListAutoClusterJobInfoRequest request);

    /**
     * @param request the request parameters of ListAutoClusterSuggestion  ListAutoClusterSuggestionRequest
     * @return ListAutoClusterSuggestionResponse
     */
    CompletableFuture<ListAutoClusterSuggestionResponse> listAutoClusterSuggestion(ListAutoClusterSuggestionRequest request);

    /**
     * @param request the request parameters of ListAutoClusterSuggestionByProject  ListAutoClusterSuggestionByProjectRequest
     * @return ListAutoClusterSuggestionByProjectResponse
     */
    CompletableFuture<ListAutoClusterSuggestionByProjectResponse> listAutoClusterSuggestionByProject(ListAutoClusterSuggestionByProjectRequest request);

    /**
     * @param request the request parameters of ListAutoClusterSuggestionJobInfo  ListAutoClusterSuggestionJobInfoRequest
     * @return ListAutoClusterSuggestionJobInfoResponse
     */
    CompletableFuture<ListAutoClusterSuggestionJobInfoResponse> listAutoClusterSuggestionJobInfo(ListAutoClusterSuggestionJobInfoRequest request);

    /**
     * @param request the request parameters of ListAutoMv  ListAutoMvRequest
     * @return ListAutoMvResponse
     */
    CompletableFuture<ListAutoMvResponse> listAutoMv(ListAutoMvRequest request);

    /**
     * @param request the request parameters of ListAutoMvByProject  ListAutoMvByProjectRequest
     * @return ListAutoMvByProjectResponse
     */
    CompletableFuture<ListAutoMvByProjectResponse> listAutoMvByProject(ListAutoMvByProjectRequest request);

    /**
     * @param request the request parameters of ListAutoMvProjects  ListAutoMvProjectsRequest
     * @return ListAutoMvProjectsResponse
     */
    CompletableFuture<ListAutoMvProjectsResponse> listAutoMvProjects(ListAutoMvProjectsRequest request);

    /**
     * @param request the request parameters of ListAvailableReplicationRegions  ListAvailableReplicationRegionsRequest
     * @return ListAvailableReplicationRegionsResponse
     */
    CompletableFuture<ListAvailableReplicationRegionsResponse> listAvailableReplicationRegions(ListAvailableReplicationRegionsRequest request);

    /**
     * @param request the request parameters of ListComputeMetricsByInstance  ListComputeMetricsByInstanceRequest
     * @return ListComputeMetricsByInstanceResponse
     */
    CompletableFuture<ListComputeMetricsByInstanceResponse> listComputeMetricsByInstance(ListComputeMetricsByInstanceRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the details of jobs by signature.</p>
     * 
     * @param request the request parameters of ListComputeMetricsBySignature  ListComputeMetricsBySignatureRequest
     * @return ListComputeMetricsBySignatureResponse
     */
    CompletableFuture<ListComputeMetricsBySignatureResponse> listComputeMetricsBySignature(ListComputeMetricsBySignatureRequest request);

    /**
     * @param request the request parameters of ListComputeQuotaPlan  ListComputeQuotaPlanRequest
     * @return ListComputeQuotaPlanResponse
     */
    CompletableFuture<ListComputeQuotaPlanResponse> listComputeQuotaPlan(ListComputeQuotaPlanRequest request);

    /**
     * @param request the request parameters of ListConversations  ListConversationsRequest
     * @return ListConversationsResponse
     */
    CompletableFuture<ListConversationsResponse> listConversations(ListConversationsRequest request);

    /**
     * @param request the request parameters of ListCrossRegionRepTables  ListCrossRegionRepTablesRequest
     * @return ListCrossRegionRepTablesResponse
     */
    CompletableFuture<ListCrossRegionRepTablesResponse> listCrossRegionRepTables(ListCrossRegionRepTablesRequest request);

    /**
     * @param request the request parameters of ListCrossRegionReplications  ListCrossRegionReplicationsRequest
     * @return ListCrossRegionReplicationsResponse
     */
    CompletableFuture<ListCrossRegionReplicationsResponse> listCrossRegionReplications(ListCrossRegionReplicationsRequest request);

    /**
     * @param request the request parameters of ListDisasterRecoveries  ListDisasterRecoveriesRequest
     * @return ListDisasterRecoveriesResponse
     */
    CompletableFuture<ListDisasterRecoveriesResponse> listDisasterRecoveries(ListDisasterRecoveriesRequest request);

    /**
     * @param request the request parameters of ListDisasterRecoveryAz  ListDisasterRecoveryAzRequest
     * @return ListDisasterRecoveryAzResponse
     */
    CompletableFuture<ListDisasterRecoveryAzResponse> listDisasterRecoveryAz(ListDisasterRecoveryAzRequest request);

    /**
     * @param request the request parameters of ListDisasterRecoveryPartitions  ListDisasterRecoveryPartitionsRequest
     * @return ListDisasterRecoveryPartitionsResponse
     */
    CompletableFuture<ListDisasterRecoveryPartitionsResponse> listDisasterRecoveryPartitions(ListDisasterRecoveryPartitionsRequest request);

    /**
     * @param request the request parameters of ListDisasterRecoveryTables  ListDisasterRecoveryTablesRequest
     * @return ListDisasterRecoveryTablesResponse
     */
    CompletableFuture<ListDisasterRecoveryTablesResponse> listDisasterRecoveryTables(ListDisasterRecoveryTablesRequest request);

    /**
     * @param request the request parameters of ListEndpointByRegion  ListEndpointByRegionRequest
     * @return ListEndpointByRegionResponse
     */
    CompletableFuture<ListEndpointByRegionResponse> listEndpointByRegion(ListEndpointByRegionRequest request);

    /**
     * @param request the request parameters of ListFunctions  ListFunctionsRequest
     * @return ListFunctionsResponse
     */
    CompletableFuture<ListFunctionsResponse> listFunctions(ListFunctionsRequest request);

    /**
     * @param request the request parameters of ListImages  ListImagesRequest
     * @return ListImagesResponse
     */
    CompletableFuture<ListImagesResponse> listImages(ListImagesRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the projects that require cost analysis.</p>
     * 
     * @param request the request parameters of ListInstances  ListInstancesRequest
     * @return ListInstancesResponse
     */
    CompletableFuture<ListInstancesResponse> listInstances(ListInstancesRequest request);

    /**
     * @param request the request parameters of ListJobInfos  ListJobInfosRequest
     * @return ListJobInfosResponse
     */
    CompletableFuture<ListJobInfosResponse> listJobInfos(ListJobInfosRequest request);

    /**
     * @param request the request parameters of ListJobMetric  ListJobMetricRequest
     * @return ListJobMetricResponse
     */
    CompletableFuture<ListJobMetricResponse> listJobMetric(ListJobMetricRequest request);

    /**
     * @param request the request parameters of ListJobSnapshotInfos  ListJobSnapshotInfosRequest
     * @return ListJobSnapshotInfosResponse
     */
    CompletableFuture<ListJobSnapshotInfosResponse> listJobSnapshotInfos(ListJobSnapshotInfosRequest request);

    /**
     * @param request the request parameters of ListLivyServer  ListLivyServerRequest
     * @return ListLivyServerResponse
     */
    CompletableFuture<ListLivyServerResponse> listLivyServer(ListLivyServerRequest request);

    /**
     * @param request the request parameters of ListMaterializedViewJobInfo  ListMaterializedViewJobInfoRequest
     * @return ListMaterializedViewJobInfoResponse
     */
    CompletableFuture<ListMaterializedViewJobInfoResponse> listMaterializedViewJobInfo(ListMaterializedViewJobInfoRequest request);

    /**
     * @param request the request parameters of ListMaterializedViews  ListMaterializedViewsRequest
     * @return ListMaterializedViewsResponse
     */
    CompletableFuture<ListMaterializedViewsResponse> listMaterializedViews(ListMaterializedViewsRequest request);

    /**
     * <b>description</b> :
     * <p>Before calling this API operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a> of MaxCompute elastic reserved CUs.</p>
     * 
     * @param request the request parameters of ListMmsDataSourceConfigItems  ListMmsDataSourceConfigItemsRequest
     * @return ListMmsDataSourceConfigItemsResponse
     */
    CompletableFuture<ListMmsDataSourceConfigItemsResponse> listMmsDataSourceConfigItems(ListMmsDataSourceConfigItemsRequest request);

    /**
     * @param request the request parameters of ListMmsDataSources  ListMmsDataSourcesRequest
     * @return ListMmsDataSourcesResponse
     */
    CompletableFuture<ListMmsDataSourcesResponse> listMmsDataSources(ListMmsDataSourcesRequest request);

    /**
     * @param request the request parameters of ListMmsDbs  ListMmsDbsRequest
     * @return ListMmsDbsResponse
     */
    CompletableFuture<ListMmsDbsResponse> listMmsDbs(ListMmsDbsRequest request);

    /**
     * @param request the request parameters of ListMmsJobs  ListMmsJobsRequest
     * @return ListMmsJobsResponse
     */
    CompletableFuture<ListMmsJobsResponse> listMmsJobs(ListMmsJobsRequest request);

    /**
     * @param request the request parameters of ListMmsPartitions  ListMmsPartitionsRequest
     * @return ListMmsPartitionsResponse
     */
    CompletableFuture<ListMmsPartitionsResponse> listMmsPartitions(ListMmsPartitionsRequest request);

    /**
     * @param request the request parameters of ListMmsTables  ListMmsTablesRequest
     * @return ListMmsTablesResponse
     */
    CompletableFuture<ListMmsTablesResponse> listMmsTables(ListMmsTablesRequest request);

    /**
     * @param request the request parameters of ListMmsTaskLogs  ListMmsTaskLogsRequest
     * @return ListMmsTaskLogsResponse
     */
    CompletableFuture<ListMmsTaskLogsResponse> listMmsTaskLogs(ListMmsTaskLogsRequest request);

    /**
     * @param request the request parameters of ListMmsTasks  ListMmsTasksRequest
     * @return ListMmsTasksResponse
     */
    CompletableFuture<ListMmsTasksResponse> listMmsTasks(ListMmsTasksRequest request);

    /**
     * <b>description</b> :
     * <p>Before calling this operation, ensure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for data transfer.</p>
     * 
     * @param request the request parameters of ListMmsTimerLogs  ListMmsTimerLogsRequest
     * @return ListMmsTimerLogsResponse
     */
    CompletableFuture<ListMmsTimerLogsResponse> listMmsTimerLogs(ListMmsTimerLogsRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for the data transmission service.</p>
     * 
     * @param request the request parameters of ListMmsTimers  ListMmsTimersRequest
     * @return ListMmsTimersResponse
     */
    CompletableFuture<ListMmsTimersResponse> listMmsTimers(ListMmsTimersRequest request);

    /**
     * @param request the request parameters of ListMvRecommendationJobInfo  ListMvRecommendationJobInfoRequest
     * @return ListMvRecommendationJobInfoResponse
     */
    CompletableFuture<ListMvRecommendationJobInfoResponse> listMvRecommendationJobInfo(ListMvRecommendationJobInfoRequest request);

    /**
     * @param request the request parameters of ListMvRecommendations  ListMvRecommendationsRequest
     * @return ListMvRecommendationsResponse
     */
    CompletableFuture<ListMvRecommendationsResponse> listMvRecommendations(ListMvRecommendationsRequest request);

    /**
     * @param request the request parameters of ListMvRecommendationsByProject  ListMvRecommendationsByProjectRequest
     * @return ListMvRecommendationsByProjectResponse
     */
    CompletableFuture<ListMvRecommendationsByProjectResponse> listMvRecommendationsByProject(ListMvRecommendationsByProjectRequest request);

    /**
     * @param request the request parameters of ListMyFocusResource  ListMyFocusResourceRequest
     * @return ListMyFocusResourceResponse
     */
    CompletableFuture<ListMyFocusResourceResponse> listMyFocusResource(ListMyFocusResourceRequest request);

    /**
     * @param request the request parameters of ListNetworkLinks  ListNetworkLinksRequest
     * @return ListNetworkLinksResponse
     */
    CompletableFuture<ListNetworkLinksResponse> listNetworkLinks(ListNetworkLinksRequest request);

    /**
     * @param request the request parameters of ListOutboundInternetAddress  ListOutboundInternetAddressRequest
     * @return ListOutboundInternetAddressResponse
     */
    CompletableFuture<ListOutboundInternetAddressResponse> listOutboundInternetAddress(ListOutboundInternetAddressRequest request);

    /**
     * @param request the request parameters of ListPackages  ListPackagesRequest
     * @return ListPackagesResponse
     */
    CompletableFuture<ListPackagesResponse> listPackages(ListPackagesRequest request);

    /**
     * @param request the request parameters of ListPeriodicTaskJobs  ListPeriodicTaskJobsRequest
     * @return ListPeriodicTaskJobsResponse
     */
    CompletableFuture<ListPeriodicTaskJobsResponse> listPeriodicTaskJobs(ListPeriodicTaskJobsRequest request);

    /**
     * @param request the request parameters of ListPeriodicTasks  ListPeriodicTasksRequest
     * @return ListPeriodicTasksResponse
     */
    CompletableFuture<ListPeriodicTasksResponse> listPeriodicTasks(ListPeriodicTasksRequest request);

    /**
     * @param request the request parameters of ListProjectDrProgress  ListProjectDrProgressRequest
     * @return ListProjectDrProgressResponse
     */
    CompletableFuture<ListProjectDrProgressResponse> listProjectDrProgress(ListProjectDrProgressRequest request);

    /**
     * @param request the request parameters of ListProjectMvRecommendations  ListProjectMvRecommendationsRequest
     * @return ListProjectMvRecommendationsResponse
     */
    CompletableFuture<ListProjectMvRecommendationsResponse> listProjectMvRecommendations(ListProjectMvRecommendationsRequest request);

    /**
     * @param request the request parameters of ListProjectUsers  ListProjectUsersRequest
     * @return ListProjectUsersResponse
     */
    CompletableFuture<ListProjectUsersResponse> listProjectUsers(ListProjectUsersRequest request);

    /**
     * @param request the request parameters of ListProjects  ListProjectsRequest
     * @return ListProjectsResponse
     */
    CompletableFuture<ListProjectsResponse> listProjects(ListProjectsRequest request);

    /**
     * @param request the request parameters of ListQuotaRoutingRules  ListQuotaRoutingRulesRequest
     * @return ListQuotaRoutingRulesResponse
     */
    CompletableFuture<ListQuotaRoutingRulesResponse> listQuotaRoutingRules(ListQuotaRoutingRulesRequest request);

    /**
     * @param request the request parameters of ListQuotas  ListQuotasRequest
     * @return ListQuotasResponse
     */
    CompletableFuture<ListQuotasResponse> listQuotas(ListQuotasRequest request);

    /**
     * @param request the request parameters of ListQuotasPlans  ListQuotasPlansRequest
     * @return ListQuotasPlansResponse
     */
    CompletableFuture<ListQuotasPlansResponse> listQuotasPlans(ListQuotasPlansRequest request);

    /**
     * @param request the request parameters of ListResourcePackage  ListResourcePackageRequest
     * @return ListResourcePackageResponse
     */
    CompletableFuture<ListResourcePackageResponse> listResourcePackage(ListResourcePackageRequest request);

    /**
     * @param request the request parameters of ListResources  ListResourcesRequest
     * @return ListResourcesResponse
     */
    CompletableFuture<ListResourcesResponse> listResources(ListResourcesRequest request);

    /**
     * @param request the request parameters of ListRoles  ListRolesRequest
     * @return ListRolesResponse
     */
    CompletableFuture<ListRolesResponse> listRoles(ListRolesRequest request);

    /**
     * @param request the request parameters of ListSchemas  ListSchemasRequest
     * @return ListSchemasResponse
     */
    CompletableFuture<ListSchemasResponse> listSchemas(ListSchemasRequest request);

    /**
     * @param request the request parameters of ListSimilarJobInfos  ListSimilarJobInfosRequest
     * @return ListSimilarJobInfosResponse
     */
    CompletableFuture<ListSimilarJobInfosResponse> listSimilarJobInfos(ListSimilarJobInfosRequest request);

    /**
     * @param request the request parameters of ListStoragePartitionsInfo  ListStoragePartitionsInfoRequest
     * @return ListStoragePartitionsInfoResponse
     */
    CompletableFuture<ListStoragePartitionsInfoResponse> listStoragePartitionsInfo(ListStoragePartitionsInfoRequest request);

    /**
     * @param request the request parameters of ListStorageProjectsInfo  ListStorageProjectsInfoRequest
     * @return ListStorageProjectsInfoResponse
     */
    CompletableFuture<ListStorageProjectsInfoResponse> listStorageProjectsInfo(ListStorageProjectsInfoRequest request);

    /**
     * @param request the request parameters of ListStorageTablesInfo  ListStorageTablesInfoRequest
     * @return ListStorageTablesInfoResponse
     */
    CompletableFuture<ListStorageTablesInfoResponse> listStorageTablesInfo(ListStorageTablesInfoRequest request);

    /**
     * @param request the request parameters of ListTablePartitions  ListTablePartitionsRequest
     * @return ListTablePartitionsResponse
     */
    CompletableFuture<ListTablePartitionsResponse> listTablePartitions(ListTablePartitionsRequest request);

    /**
     * @param request the request parameters of ListTables  ListTablesRequest
     * @return ListTablesResponse
     */
    CompletableFuture<ListTablesResponse> listTables(ListTablesRequest request);

    /**
     * @param request the request parameters of ListTagResources  ListTagResourcesRequest
     * @return ListTagResourcesResponse
     */
    CompletableFuture<ListTagResourcesResponse> listTagResources(ListTagResourcesRequest request);

    /**
     * @param request the request parameters of ListTenantObjectBindingsByAsync  ListTenantObjectBindingsByAsyncRequest
     * @return ListTenantObjectBindingsByAsyncResponse
     */
    CompletableFuture<ListTenantObjectBindingsByAsyncResponse> listTenantObjectBindingsByAsync(ListTenantObjectBindingsByAsyncRequest request);

    /**
     * @param request the request parameters of ListTenantUsers  ListTenantUsersRequest
     * @return ListTenantUsersResponse
     */
    CompletableFuture<ListTenantUsersResponse> listTenantUsers(ListTenantUsersRequest request);

    /**
     * @param request the request parameters of ListTopJobInfo  ListTopJobInfoRequest
     * @return ListTopJobInfoResponse
     */
    CompletableFuture<ListTopJobInfoResponse> listTopJobInfo(ListTopJobInfoRequest request);

    /**
     * @param request the request parameters of ListUserResource  ListUserResourceRequest
     * @return ListUserResourceResponse
     */
    CompletableFuture<ListUserResourceResponse> listUserResource(ListUserResourceRequest request);

    /**
     * @param request the request parameters of ListUsers  ListUsersRequest
     * @return ListUsersResponse
     */
    CompletableFuture<ListUsersResponse> listUsers(ListUsersRequest request);

    /**
     * @param request the request parameters of ListUsersByRole  ListUsersByRoleRequest
     * @return ListUsersByRoleResponse
     */
    CompletableFuture<ListUsersByRoleResponse> listUsersByRole(ListUsersByRoleRequest request);

    /**
     * @param request the request parameters of ListUsersInfoByProject  ListUsersInfoByProjectRequest
     * @return ListUsersInfoByProjectResponse
     */
    CompletableFuture<ListUsersInfoByProjectResponse> listUsersInfoByProject(ListUsersInfoByProjectRequest request);

    /**
     * @param request the request parameters of ListVswZonesByRegion  ListVswZonesByRegionRequest
     * @return ListVswZonesByRegionResponse
     */
    CompletableFuture<ListVswZonesByRegionResponse> listVswZonesByRegion(ListVswZonesByRegionRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves instances that require cost analysis.</p>
     * 
     * @param request the request parameters of LivyProxy  LivyProxyRequest
     * @return LivyProxyResponse
     */
    CompletableFuture<LivyProxyResponse> livyProxy(LivyProxyRequest request);

    /**
     * @param request the request parameters of MessageInfo  MessageInfoRequest
     * @return MessageInfoResponse
     */
    CompletableFuture<MessageInfoResponse> messageInfo(MessageInfoRequest request);

    /**
     * @param request the request parameters of OperateOdpsCatalog  OperateOdpsCatalogRequest
     * @return OperateOdpsCatalogResponse
     */
    CompletableFuture<OperateOdpsCatalogResponse> operateOdpsCatalog(OperateOdpsCatalogRequest request);

    /**
     * @param request the request parameters of PageQueryProjectUserInfo  PageQueryProjectUserInfoRequest
     * @return PageQueryProjectUserInfoResponse
     */
    CompletableFuture<PageQueryProjectUserInfoResponse> pageQueryProjectUserInfo(PageQueryProjectUserInfoRequest request);

    /**
     * @param request the request parameters of PreviewTable  PreviewTableRequest
     * @return PreviewTableResponse
     */
    CompletableFuture<PreviewTableResponse> previewTable(PreviewTableRequest request);

    /**
     * @param request the request parameters of QueryDataAnalysisGraph  QueryDataAnalysisGraphRequest
     * @return QueryDataAnalysisGraphResponse
     */
    CompletableFuture<QueryDataAnalysisGraphResponse> queryDataAnalysisGraph(QueryDataAnalysisGraphRequest request);

    /**
     * @param request the request parameters of QueryParentTunnelMetric  QueryParentTunnelMetricRequest
     * @return QueryParentTunnelMetricResponse
     */
    CompletableFuture<QueryParentTunnelMetricResponse> queryParentTunnelMetric(QueryParentTunnelMetricRequest request);

    /**
     * @param request the request parameters of QueryQuota  QueryQuotaRequest
     * @return QueryQuotaResponse
     */
    CompletableFuture<QueryQuotaResponse> queryQuota(QueryQuotaRequest request);

    /**
     * @param request the request parameters of QueryQuotaMetric  QueryQuotaMetricRequest
     * @return QueryQuotaMetricResponse
     */
    CompletableFuture<QueryQuotaMetricResponse> queryQuotaMetric(QueryQuotaMetricRequest request);

    /**
     * @param request the request parameters of QueryStorageMetric  QueryStorageMetricRequest
     * @return QueryStorageMetricResponse
     */
    CompletableFuture<QueryStorageMetricResponse> queryStorageMetric(QueryStorageMetricRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API supports querying various Tunnel metrics, including slot usage (slot_usage), maximum slot limit (slot_max), throughput (throughput), throughput speed (throughput_speed), and request count (request).</li>
     * <li>startTime and endTime are required parameters, representing the start and end timestamps (in seconds) of the query time range, respectively.</li>
     * <li>The metric parameter is also required and is used to specify the exact metric type to query.</li>
     * <li>Depending on the metric value, additional filter parameters such as quotaNickname, project, tableList, operationList, codeList, groupList, and topN may be required to further refine the query conditions.</li>
     * <li>Note that for certain specific metric values (for example, when groupList includes table or ip), you must specify the related project (project) and other required parameters, and the system will forcibly return the Top N results.</li>
     * <li>The strategy parameter defines the data aggregation logic when the adaptive step size exceeds 60 seconds over a long time range. The default value is max.</li>
     * <li>Make sure all provided parameters meet the requirements listed in the documentation to avoid request failures.</li>
     * </ul>
     * 
     * @param request the request parameters of QueryTunnelMetric  QueryTunnelMetricRequest
     * @return QueryTunnelMetricResponse
     */
    CompletableFuture<QueryTunnelMetricResponse> queryTunnelMetric(QueryTunnelMetricRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API supports querying various Tunnel metrics, including slot usage details (<code>slot_usage_detail</code>), throughput details (<code>throughput_detail</code>), and throughput summary (<code>throughput_summary</code>).</li>
     * <li>The <code>quotaNickname</code> and <code>project</code> parameters cannot be empty at the same time.</li>
     * <li>When <code>groupList</code> contains <code>table</code> or <code>ip</code>, the <code>project</code> parameter must be specified. If it contains <code>ip</code>, the <code>tableList</code> parameter must also be specified.</li>
     * <li><code>orderColumn</code> supports <code>maxValue</code>, <code>minValue</code>, <code>avgValue</code>, and <code>sumValue</code> (only applicable to <code>throughput_summary</code>). The default value is empty, which means no sorting is applied.</li>
     * <li>The default value of <code>ascOrder</code> is <code>false</code>, which indicates descending order.</li>
     * <li>The <code>limit</code> parameter defines the maximum number of returned results. The default value is 10, and the maximum value is 100.</li>
     * </ul>
     * 
     * @param request the request parameters of QueryTunnelMetricDetail  QueryTunnelMetricDetailRequest
     * @return QueryTunnelMetricDetailResponse
     */
    CompletableFuture<QueryTunnelMetricDetailResponse> queryTunnelMetricDetail(QueryTunnelMetricDetailRequest request);

    /**
     * @param request the request parameters of RefreshSubUsers  RefreshSubUsersRequest
     * @return RefreshSubUsersResponse
     */
    CompletableFuture<RefreshSubUsersResponse> refreshSubUsers(RefreshSubUsersRequest request);

    /**
     * @param request the request parameters of RemoveImage  RemoveImageRequest
     * @return RemoveImageResponse
     */
    CompletableFuture<RemoveImageResponse> removeImage(RemoveImageRequest request);

    /**
     * @param request the request parameters of RemoveMyFocusResource  RemoveMyFocusResourceRequest
     * @return RemoveMyFocusResourceResponse
     */
    CompletableFuture<RemoveMyFocusResourceResponse> removeMyFocusResource(RemoveMyFocusResourceRequest request);

    /**
     * @param request the request parameters of RemoveNetworkLink  RemoveNetworkLinkRequest
     * @return RemoveNetworkLinkResponse
     */
    CompletableFuture<RemoveNetworkLinkResponse> removeNetworkLink(RemoveNetworkLinkRequest request);

    /**
     * @param request the request parameters of RemoveQuotaRoutingRule  RemoveQuotaRoutingRuleRequest
     * @return RemoveQuotaRoutingRuleResponse
     */
    CompletableFuture<RemoveQuotaRoutingRuleResponse> removeQuotaRoutingRule(RemoveQuotaRoutingRuleRequest request);

    /**
     * @param request the request parameters of RemoveTenantRole  RemoveTenantRoleRequest
     * @return RemoveTenantRoleResponse
     */
    CompletableFuture<RemoveTenantRoleResponse> removeTenantRole(RemoveTenantRoleRequest request);

    /**
     * @param request the request parameters of RemoveTenantUsers  RemoveTenantUsersRequest
     * @return RemoveTenantUsersResponse
     */
    CompletableFuture<RemoveTenantUsersResponse> removeTenantUsers(RemoveTenantUsersRequest request);

    /**
     * @param request the request parameters of RespondAgentAction  RespondAgentActionRequest
     * @return RespondAgentActionResponse
     */
    CompletableFuture<RespondAgentActionResponse> respondAgentAction(RespondAgentActionRequest request);

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The migration job to be retried is not found under the specified data source, or the job is not visible to the current caller.
     * <strong>Solution</strong> Use <code>ListMmsJobs</code> to verify that the <code>jobId</code> belongs to the current <code>sourceId</code>. Check the job status and destination before calling the retry operation.</p>
     * 
     * @param request the request parameters of RetryMmsJob  RetryMmsJobRequest
     * @return RetryMmsJobResponse
     */
    CompletableFuture<RetryMmsJobResponse> retryMmsJob(RetryMmsJobRequest request);

    /**
     * <b>description</b> :
     * <p>Before calling this operation, ensure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for the data transmission service.</p>
     * 
     * @param request the request parameters of RetryMmsTask  RetryMmsTaskRequest
     * @return RetryMmsTaskResponse
     */
    CompletableFuture<RetryMmsTaskResponse> retryMmsTask(RetryMmsTaskRequest request);

    /**
     * @param request the request parameters of SaveLogview  SaveLogviewRequest
     * @return SaveLogviewResponse
     */
    CompletableFuture<SaveLogviewResponse> saveLogview(SaveLogviewRequest request);

<ReturnT> CompletableFuture<ReturnT> saveLogviewWithAsyncResponseHandler(SaveLogviewRequest request, AsyncResponseHandler<SaveLogviewResponse, ReturnT> responseHandler);

    /**
     * @param request the request parameters of SetTableStorageTier  SetTableStorageTierRequest
     * @return SetTableStorageTierResponse
     */
    CompletableFuture<SetTableStorageTierResponse> setTableStorageTier(SetTableStorageTierRequest request);

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The specified data source or the migration job to be started cannot be found in the current call scope.
     * <strong>Solution</strong> Identify the object to check based on the <code>Message</code>. First, verify the <code>sourceId</code>, and then use <code>ListMmsJobs</code> to confirm that the <code>jobId</code> belongs to the data source.</p>
     * 
     * @param request the request parameters of StartMmsJob  StartMmsJobRequest
     * @return StartMmsJobResponse
     */
    CompletableFuture<StartMmsJobResponse> startMmsJob(StartMmsJobRequest request);

    /**
     * @param request the request parameters of StopMmsJob  StopMmsJobRequest
     * @return StopMmsJobResponse
     */
    CompletableFuture<StopMmsJobResponse> stopMmsJob(StopMmsJobRequest request);

    /**
     * <b>description</b> :
     * <p>Queries cost information by instance or billable item.</p>
     * 
     * @param request the request parameters of SumBills  SumBillsRequest
     * @return SumBillsResponse
     */
    CompletableFuture<SumBillsResponse> sumBills(SumBillsRequest request);

    /**
     * <b>description</b> :
     * <p>Aggregates daily costs by instance or billing item.</p>
     * 
     * @param request the request parameters of SumBillsByDate  SumBillsByDateRequest
     * @return SumBillsByDateResponse
     */
    CompletableFuture<SumBillsByDateResponse> sumBillsByDate(SumBillsByDateRequest request);

    /**
     * <b>description</b> :
     * <p>Counts the number of usage records.</p>
     * 
     * @param request the request parameters of SumComputeMetricsByRecord  SumComputeMetricsByRecordRequest
     * @return SumComputeMetricsByRecordResponse
     */
    CompletableFuture<SumComputeMetricsByRecordResponse> sumComputeMetricsByRecord(SumComputeMetricsByRecordRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the usage statistics of scan-based computing or CU-hour computing.</p>
     * 
     * @param request the request parameters of SumComputeMetricsByUsage  SumComputeMetricsByUsageRequest
     * @return SumComputeMetricsByUsageResponse
     */
    CompletableFuture<SumComputeMetricsByUsageResponse> sumComputeMetricsByUsage(SumComputeMetricsByUsageRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the daily billing details by instance or billable item.</p>
     * 
     * @param request the request parameters of SumDailyBillsByItem  SumDailyBillsByItemRequest
     * @return SumDailyBillsByItemResponse
     */
    CompletableFuture<SumDailyBillsByItemResponse> sumDailyBillsByItem(SumDailyBillsByItemRequest request);

    /**
     * @param request the request parameters of SumStorageMetricsByDate  SumStorageMetricsByDateRequest
     * @return SumStorageMetricsByDateResponse
     */
    CompletableFuture<SumStorageMetricsByDateResponse> sumStorageMetricsByDate(SumStorageMetricsByDateRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the storage usage by storage type.</p>
     * 
     * @param request the request parameters of SumStorageMetricsByType  SumStorageMetricsByTypeRequest
     * @return SumStorageMetricsByTypeResponse
     */
    CompletableFuture<SumStorageMetricsByTypeResponse> sumStorageMetricsByType(SumStorageMetricsByTypeRequest request);

    /**
     * @param request the request parameters of SwitchCrossRegionReplication  SwitchCrossRegionReplicationRequest
     * @return SwitchCrossRegionReplicationResponse
     */
    CompletableFuture<SwitchCrossRegionReplicationResponse> switchCrossRegionReplication(SwitchCrossRegionReplicationRequest request);

    /**
     * @param request the request parameters of TagResources  TagResourcesRequest
     * @return TagResourcesResponse
     */
    CompletableFuture<TagResourcesResponse> tagResources(TagResourcesRequest request);

    /**
     * <b>description</b> :
     * <h2>Error codes and troubleshooting</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The specified data source or the scheduled task to be triggered cannot be found in the current call scope.
     * <strong>Solution</strong> Verify the <code>sourceId</code> based on the <code>Message</code>, and then call <code>ListMmsTimers</code> to query the visible <code>timerId</code> under the data source. Confirm the target task before triggering it.</p>
     * 
     * @param request the request parameters of TriggerMmsTimer  TriggerMmsTimerRequest
     * @return TriggerMmsTimerResponse
     */
    CompletableFuture<TriggerMmsTimerResponse> triggerMmsTimer(TriggerMmsTimerRequest request);

    /**
     * @param request the request parameters of TriggerSQLJobDiagnosis  TriggerSQLJobDiagnosisRequest
     * @return TriggerSQLJobDiagnosisResponse
     */
    CompletableFuture<TriggerSQLJobDiagnosisResponse> triggerSQLJobDiagnosis(TriggerSQLJobDiagnosisRequest request);

    /**
     * @param request the request parameters of UntagResources  UntagResourcesRequest
     * @return UntagResourcesResponse
     */
    CompletableFuture<UntagResourcesResponse> untagResources(UntagResourcesRequest request);

    /**
     * @param request the request parameters of UpdateAutoMvProject  UpdateAutoMvProjectRequest
     * @return UpdateAutoMvProjectResponse
     */
    CompletableFuture<UpdateAutoMvProjectResponse> updateAutoMvProject(UpdateAutoMvProjectRequest request);

    /**
     * @param request the request parameters of UpdateComputePayAsYouGoQuota  UpdateComputePayAsYouGoQuotaRequest
     * @return UpdateComputePayAsYouGoQuotaResponse
     */
    CompletableFuture<UpdateComputePayAsYouGoQuotaResponse> updateComputePayAsYouGoQuota(UpdateComputePayAsYouGoQuotaRequest request);

    /**
     * <b>description</b> :
     * <p>Make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a> of MaxCompute elastic reserved CUs before you call this operation.</p>
     * 
     * @param request the request parameters of UpdateComputeQuotaPlan  UpdateComputeQuotaPlanRequest
     * @return UpdateComputeQuotaPlanResponse
     */
    CompletableFuture<UpdateComputeQuotaPlanResponse> updateComputeQuotaPlan(UpdateComputeQuotaPlanRequest request);

    /**
     * <b>description</b> :
     * <p>Make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a> of MaxCompute elastic reserved CUs before you call this operation.</p>
     * 
     * @param request the request parameters of UpdateComputeQuotaSchedule  UpdateComputeQuotaScheduleRequest
     * @return UpdateComputeQuotaScheduleResponse
     */
    CompletableFuture<UpdateComputeQuotaScheduleResponse> updateComputeQuotaSchedule(UpdateComputeQuotaScheduleRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/computing-pricing-1">billing methods and pricing</a> of MaxCompute elastic reserved CUs.</p>
     * 
     * @param request the request parameters of UpdateComputeSubQuota  UpdateComputeSubQuotaRequest
     * @return UpdateComputeSubQuotaResponse
     */
    CompletableFuture<UpdateComputeSubQuotaResponse> updateComputeSubQuota(UpdateComputeSubQuotaRequest request);

    /**
     * <b>description</b> :
     * <p><em>Before calling this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/billing-1">pay-as-you-go billing method and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/product-overview/computing-pricing-pay-as-you-go">pay-as-you-go billing method and pricing</a> for Spark jobs.</em>*
     * If you set status to Terminated, this operation stops the Livy server. If you call this operation when the Livy server is in the Running state, the state is updated to Terminating and the system attempts to stop the Livy server asynchronously. If the Livy server is in the Failed, Terminating, or Terminated state, the stop request is ignored. If the Livy server is in any other state, a 400 Bad Request exception is thrown.
     * If you set status to Restarting, this operation restarts the Livy server. If you call this operation when the Livy server is in the Failed or Terminated state, the Livy server is restarted. If the Livy server is in any other state, a 400 Bad Request exception is thrown.</p>
     * 
     * @param request the request parameters of UpdateLivyServer  UpdateLivyServerRequest
     * @return UpdateLivyServerResponse
     */
    CompletableFuture<UpdateLivyServerResponse> updateLivyServer(UpdateLivyServerRequest request);

    /**
     * @param request the request parameters of UpdateMmsDataSource  UpdateMmsDataSourceRequest
     * @return UpdateMmsDataSourceResponse
     */
    CompletableFuture<UpdateMmsDataSourceResponse> updateMmsDataSource(UpdateMmsDataSourceRequest request);

    /**
     * <b>description</b> :
     * <p>Before calling this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for Data Transfer.</p>
     * <h2>Before you begin</h2>
     * <ol>
     * <li>Call CreateMmsDataSource to create a data source and obtain the <code>sourceId</code>.</li>
     * <li>Make sure that the data source is in the <code>STARTED</code> state. You can call UpdateMmsDataSource and set <code>action=START</code> to start the data source. CreateMmsFetchMetadataJob also automatically starts data sources that are not running when automatic start and stop is enabled.</li>
     * <li>Call CreateMmsFetchMetadataJob to initiate a metadata scan, and wait for the scan to complete by calling GetMmsFetchMetadataJob.</li>
     * <li>Call ListMmsDbs to query the database records generated by the scan and obtain the <code>dbId</code>, and then call this operation.
     * MMS does not provide the CreateMmsDb operation. Database records are automatically generated by metadata scans based on the databases in the actual data source.</li>
     * </ol>
     * <h2>Error codes and troubleshooting.</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The database to be updated cannot be found under the specified data source, or the database is not visible to the current caller.
     * <strong>Solution</strong> Verify the <code>sourceId</code>. Use <code>ListMmsDbs</code> to obtain the IDs of databases visible under this data source, and confirm the <code>dbId</code> before updating.</p>
     * 
     * @param request the request parameters of UpdateMmsDb  UpdateMmsDbRequest
     * @return UpdateMmsDbResponse
     */
    CompletableFuture<UpdateMmsDbResponse> updateMmsDb(UpdateMmsDbRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>
     * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups for data transmission and elastic reserved compute resources.</p>
     * <h2>Error codes and troubleshooting.</h2>
     * <h3><code>OBJECT_NOT_EXIST</code> (HTTP 404)</h3>
     * <p><strong>Cause</strong> The table to be updated is not found in the specified data source, or the table is invisible to the current caller.
     * <strong>Solution</strong> Check the <code>sourceId</code> and use <code>ListMmsTables</code> to obtain the visible <code>tableId</code>. If the table does not appear in the result, check whether the metadata scan of the corresponding database is complete, and then refresh the list.</p>
     * 
     * @param request the request parameters of UpdateMmsTable  UpdateMmsTableRequest
     * @return UpdateMmsTableResponse
     */
    CompletableFuture<UpdateMmsTableResponse> updateMmsTable(UpdateMmsTableRequest request);

    /**
     * <b>description</b> :
     * <p>Make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of exclusive resource groups and elastic reserved compute resources for Data Transmission Service before you call this operation.</p>
     * <h2>Error codes and troubleshooting.</h2>
     * <h3><code>ILLEGAL_ARGUMENT</code> (HTTP 400)</h3>
     * <p><strong>Cause</strong> The structure or fields in the request body for updating tables failed validation.
     * <strong>Solution</strong> Include <code>dbName</code>, <code>tableNames</code>, and the <code>status</code> to be updated in the JSON request body. Check whether <code>dbName</code> and <code>tableNames</code> are complete, correct the request, and try again.</p>
     * 
     * @param request the request parameters of UpdateMmsTables  UpdateMmsTablesRequest
     * @return UpdateMmsTablesResponse
     */
    CompletableFuture<UpdateMmsTablesResponse> updateMmsTables(UpdateMmsTablesRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you fully understand the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/product-overview/data-transfer-fees-hourly-billing">billing methods and pricing</a> of dedicated resource groups and elastic reserved compute resources for Data Transmission Service.</p>
     * 
     * @param request the request parameters of UpdateMmsTimer  UpdateMmsTimerRequest
     * @return UpdateMmsTimerResponse
     */
    CompletableFuture<UpdateMmsTimerResponse> updateMmsTimer(UpdateMmsTimerRequest request);

    /**
     * @param request the request parameters of UpdateOutboundInternetAddress  UpdateOutboundInternetAddressRequest
     * @return UpdateOutboundInternetAddressResponse
     */
    CompletableFuture<UpdateOutboundInternetAddressResponse> updateOutboundInternetAddress(UpdateOutboundInternetAddressRequest request);

    /**
     * @param request the request parameters of UpdatePackage  UpdatePackageRequest
     * @return UpdatePackageResponse
     */
    CompletableFuture<UpdatePackageResponse> updatePackage(UpdatePackageRequest request);

    /**
     * @param request the request parameters of UpdateProjectBasicMeta  UpdateProjectBasicMetaRequest
     * @return UpdateProjectBasicMetaResponse
     */
    CompletableFuture<UpdateProjectBasicMetaResponse> updateProjectBasicMeta(UpdateProjectBasicMetaRequest request);

    /**
     * @param request the request parameters of UpdateProjectDefaultQuota  UpdateProjectDefaultQuotaRequest
     * @return UpdateProjectDefaultQuotaResponse
     */
    CompletableFuture<UpdateProjectDefaultQuotaResponse> updateProjectDefaultQuota(UpdateProjectDefaultQuotaRequest request);

    /**
     * @param request the request parameters of UpdateProjectIpWhiteList  UpdateProjectIpWhiteListRequest
     * @return UpdateProjectIpWhiteListResponse
     */
    CompletableFuture<UpdateProjectIpWhiteListResponse> updateProjectIpWhiteList(UpdateProjectIpWhiteListRequest request);

    /**
     * @param request the request parameters of UpdateProjectModelTier  UpdateProjectModelTierRequest
     * @return UpdateProjectModelTierResponse
     */
    CompletableFuture<UpdateProjectModelTierResponse> updateProjectModelTier(UpdateProjectModelTierRequest request);

    /**
     * @param request the request parameters of UpdateProjectSecurity  UpdateProjectSecurityRequest
     * @return UpdateProjectSecurityResponse
     */
    CompletableFuture<UpdateProjectSecurityResponse> updateProjectSecurity(UpdateProjectSecurityRequest request);

    /**
     * @param request the request parameters of UpdateProjectStatus  UpdateProjectStatusRequest
     * @return UpdateProjectStatusResponse
     */
    CompletableFuture<UpdateProjectStatusResponse> updateProjectStatus(UpdateProjectStatusRequest request);

    /**
     * @param request the request parameters of UpdateProjectTrustedProjects  UpdateProjectTrustedProjectsRequest
     * @return UpdateProjectTrustedProjectsResponse
     */
    CompletableFuture<UpdateProjectTrustedProjectsResponse> updateProjectTrustedProjects(UpdateProjectTrustedProjectsRequest request);

    /**
     * @param request the request parameters of UpdateQuotaPlan  UpdateQuotaPlanRequest
     * @return UpdateQuotaPlanResponse
     */
    CompletableFuture<UpdateQuotaPlanResponse> updateQuotaPlan(UpdateQuotaPlanRequest request);

    /**
     * @param request the request parameters of UpdateQuotaRoutingRule  UpdateQuotaRoutingRuleRequest
     * @return UpdateQuotaRoutingRuleResponse
     */
    CompletableFuture<UpdateQuotaRoutingRuleResponse> updateQuotaRoutingRule(UpdateQuotaRoutingRuleRequest request);

    /**
     * @param request the request parameters of UpdateQuotaSchedule  UpdateQuotaScheduleRequest
     * @return UpdateQuotaScheduleResponse
     */
    CompletableFuture<UpdateQuotaScheduleResponse> updateQuotaSchedule(UpdateQuotaScheduleRequest request);

    /**
     * @param request the request parameters of UpdateTenantRolePolicy  UpdateTenantRolePolicyRequest
     * @return UpdateTenantRolePolicyResponse
     */
    CompletableFuture<UpdateTenantRolePolicyResponse> updateTenantRolePolicy(UpdateTenantRolePolicyRequest request);

    /**
     * @param request the request parameters of UpdateTenantRolesToUser  UpdateTenantRolesToUserRequest
     * @return UpdateTenantRolesToUserResponse
     */
    CompletableFuture<UpdateTenantRolesToUserResponse> updateTenantRolesToUser(UpdateTenantRolesToUserRequest request);

    /**
     * @param request the request parameters of UpdateTenantSetting  UpdateTenantSettingRequest
     * @return UpdateTenantSettingResponse
     */
    CompletableFuture<UpdateTenantSettingResponse> updateTenantSetting(UpdateTenantSettingRequest request);

    /**
     * @param request the request parameters of UpdateTenantUserRoles  UpdateTenantUserRolesRequest
     * @return UpdateTenantUserRolesResponse
     */
    CompletableFuture<UpdateTenantUserRolesResponse> updateTenantUserRoles(UpdateTenantUserRolesRequest request);

    /**
     * @param request the request parameters of UpdateUsersToRole  UpdateUsersToRoleRequest
     * @return UpdateUsersToRoleResponse
     */
    CompletableFuture<UpdateUsersToRoleResponse> updateUsersToRole(UpdateUsersToRoleRequest request);

}
