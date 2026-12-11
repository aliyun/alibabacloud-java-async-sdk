// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.paistudio20220112;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.paistudio20220112.models.*;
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
     * @param request the request parameters of CheckInstanceWebTerminal  CheckInstanceWebTerminalRequest
     * @return CheckInstanceWebTerminalResponse
     */
    CompletableFuture<CheckInstanceWebTerminalResponse> checkInstanceWebTerminal(CheckInstanceWebTerminalRequest request);

    /**
     * @param request the request parameters of CreateAlgorithm  CreateAlgorithmRequest
     * @return CreateAlgorithmResponse
     */
    CompletableFuture<CreateAlgorithmResponse> createAlgorithm(CreateAlgorithmRequest request);

    /**
     * @param request the request parameters of CreateAlgorithmVersion  CreateAlgorithmVersionRequest
     * @return CreateAlgorithmVersionResponse
     */
    CompletableFuture<CreateAlgorithmVersionResponse> createAlgorithmVersion(CreateAlgorithmVersionRequest request);

    /**
     * @param request the request parameters of CreateInstanceWebTerminal  CreateInstanceWebTerminalRequest
     * @return CreateInstanceWebTerminalResponse
     */
    CompletableFuture<CreateInstanceWebTerminalResponse> createInstanceWebTerminal(CreateInstanceWebTerminalRequest request);

    /**
     * @param request the request parameters of CreateQuota  CreateQuotaRequest
     * @return CreateQuotaResponse
     */
    CompletableFuture<CreateQuotaResponse> createQuota(CreateQuotaRequest request);

    /**
     * @param request the request parameters of CreateResourceGroup  CreateResourceGroupRequest
     * @return CreateResourceGroupResponse
     */
    CompletableFuture<CreateResourceGroupResponse> createResourceGroup(CreateResourceGroupRequest request);

    /**
     * @param request the request parameters of CreateTrainingJob  CreateTrainingJobRequest
     * @return CreateTrainingJobResponse
     */
    CompletableFuture<CreateTrainingJobResponse> createTrainingJob(CreateTrainingJobRequest request);

    /**
     * @param request the request parameters of DeleteAlgorithm  DeleteAlgorithmRequest
     * @return DeleteAlgorithmResponse
     */
    CompletableFuture<DeleteAlgorithmResponse> deleteAlgorithm(DeleteAlgorithmRequest request);

    /**
     * @param request the request parameters of DeleteAlgorithmVersion  DeleteAlgorithmVersionRequest
     * @return DeleteAlgorithmVersionResponse
     */
    CompletableFuture<DeleteAlgorithmVersionResponse> deleteAlgorithmVersion(DeleteAlgorithmVersionRequest request);

    /**
     * @deprecated OpenAPI DeleteMachineGroup is deprecated, please use PaiStudio::2022-01-12::DeleteMachineGroup instead.  * @param request  the request parameters of DeleteMachineGroup  DeleteMachineGroupRequest
     * @return DeleteMachineGroupResponse
     */
    @Deprecated
    CompletableFuture<DeleteMachineGroupResponse> deleteMachineGroup(DeleteMachineGroupRequest request);

    /**
     * @param request the request parameters of DeleteQuota  DeleteQuotaRequest
     * @return DeleteQuotaResponse
     */
    CompletableFuture<DeleteQuotaResponse> deleteQuota(DeleteQuotaRequest request);

    /**
     * @param request the request parameters of DeleteResourceGroup  DeleteResourceGroupRequest
     * @return DeleteResourceGroupResponse
     */
    CompletableFuture<DeleteResourceGroupResponse> deleteResourceGroup(DeleteResourceGroupRequest request);

    /**
     * @deprecated OpenAPI DeleteResourceGroupMachineGroup is deprecated, please use PaiStudio::2022-01-12::DeleteResourceGroupMachineGroup instead.  * @param request  the request parameters of DeleteResourceGroupMachineGroup  DeleteResourceGroupMachineGroupRequest
     * @return DeleteResourceGroupMachineGroupResponse
     */
    @Deprecated
    CompletableFuture<DeleteResourceGroupMachineGroupResponse> deleteResourceGroupMachineGroup(DeleteResourceGroupMachineGroupRequest request);

    /**
     * @param request the request parameters of DeleteTrainingJob  DeleteTrainingJobRequest
     * @return DeleteTrainingJobResponse
     */
    CompletableFuture<DeleteTrainingJobResponse> deleteTrainingJob(DeleteTrainingJobRequest request);

    /**
     * @param request the request parameters of DeleteTrainingJobLabels  DeleteTrainingJobLabelsRequest
     * @return DeleteTrainingJobLabelsResponse
     */
    CompletableFuture<DeleteTrainingJobLabelsResponse> deleteTrainingJobLabels(DeleteTrainingJobLabelsRequest request);

    /**
     * @param request the request parameters of GetAlgorithm  GetAlgorithmRequest
     * @return GetAlgorithmResponse
     */
    CompletableFuture<GetAlgorithmResponse> getAlgorithm(GetAlgorithmRequest request);

    /**
     * @param request the request parameters of GetAlgorithmVersion  GetAlgorithmVersionRequest
     * @return GetAlgorithmVersionResponse
     */
    CompletableFuture<GetAlgorithmVersionResponse> getAlgorithmVersion(GetAlgorithmVersionRequest request);

    /**
     * @deprecated OpenAPI GetMachineGroup is deprecated, please use PaiStudio::2022-01-12::GetMachineGroup instead.  * @param request  the request parameters of GetMachineGroup  GetMachineGroupRequest
     * @return GetMachineGroupResponse
     */
    @Deprecated
    CompletableFuture<GetMachineGroupResponse> getMachineGroup(GetMachineGroupRequest request);

    /**
     * @deprecated OpenAPI GetNodeMetrics is deprecated, please use Cms::2019-01-01::DescribeMetricList instead.  * @param request  the request parameters of GetNodeMetrics  GetNodeMetricsRequest
     * @return GetNodeMetricsResponse
     */
    @Deprecated
    CompletableFuture<GetNodeMetricsResponse> getNodeMetrics(GetNodeMetricsRequest request);

    /**
     * @param request the request parameters of GetQuota  GetQuotaRequest
     * @return GetQuotaResponse
     */
    CompletableFuture<GetQuotaResponse> getQuota(GetQuotaRequest request);

    /**
     * @param request the request parameters of GetQuotaWorkloadDiagnosis  GetQuotaWorkloadDiagnosisRequest
     * @return GetQuotaWorkloadDiagnosisResponse
     */
    CompletableFuture<GetQuotaWorkloadDiagnosisResponse> getQuotaWorkloadDiagnosis(GetQuotaWorkloadDiagnosisRequest request);

    /**
     * @param request the request parameters of GetResourceGroup  GetResourceGroupRequest
     * @return GetResourceGroupResponse
     */
    CompletableFuture<GetResourceGroupResponse> getResourceGroup(GetResourceGroupRequest request);

    /**
     * @param request the request parameters of GetResourceGroupMachineGroup  GetResourceGroupMachineGroupRequest
     * @return GetResourceGroupMachineGroupResponse
     */
    CompletableFuture<GetResourceGroupMachineGroupResponse> getResourceGroupMachineGroup(GetResourceGroupMachineGroupRequest request);

    /**
     * @deprecated OpenAPI GetResourceGroupRequest is deprecated  * @param request  the request parameters of GetResourceGroupRequest  GetResourceGroupRequestRequest
     * @return GetResourceGroupRequestResponse
     */
    @Deprecated
    CompletableFuture<GetResourceGroupRequestResponse> getResourceGroupRequest(GetResourceGroupRequestRequest request);

    /**
     * @param request the request parameters of GetResourceGroupTotal  GetResourceGroupTotalRequest
     * @return GetResourceGroupTotalResponse
     */
    CompletableFuture<GetResourceGroupTotalResponse> getResourceGroupTotal(GetResourceGroupTotalRequest request);

    /**
     * @param request the request parameters of GetSpotPriceHistory  GetSpotPriceHistoryRequest
     * @return GetSpotPriceHistoryResponse
     */
    CompletableFuture<GetSpotPriceHistoryResponse> getSpotPriceHistory(GetSpotPriceHistoryRequest request);

    /**
     * @param request the request parameters of GetToken  GetTokenRequest
     * @return GetTokenResponse
     */
    CompletableFuture<GetTokenResponse> getToken(GetTokenRequest request);

    /**
     * @param request the request parameters of GetTrainingJob  GetTrainingJobRequest
     * @return GetTrainingJobResponse
     */
    CompletableFuture<GetTrainingJobResponse> getTrainingJob(GetTrainingJobRequest request);

    /**
     * @param request the request parameters of GetTrainingJobErrorInfo  GetTrainingJobErrorInfoRequest
     * @return GetTrainingJobErrorInfoResponse
     */
    CompletableFuture<GetTrainingJobErrorInfoResponse> getTrainingJobErrorInfo(GetTrainingJobErrorInfoRequest request);

    /**
     * @param request the request parameters of GetTrainingJobLatestMetrics  GetTrainingJobLatestMetricsRequest
     * @return GetTrainingJobLatestMetricsResponse
     */
    CompletableFuture<GetTrainingJobLatestMetricsResponse> getTrainingJobLatestMetrics(GetTrainingJobLatestMetricsRequest request);

    /**
     * @deprecated OpenAPI GetUserViewMetrics is deprecated, please use PaiStudio::2022-01-12::GetQuotaUserViewMetrics instead.  * @param request  the request parameters of GetUserViewMetrics  GetUserViewMetricsRequest
     * @return GetUserViewMetricsResponse
     */
    @Deprecated
    CompletableFuture<GetUserViewMetricsResponse> getUserViewMetrics(GetUserViewMetricsRequest request);

    /**
     * @param request the request parameters of ListAlgorithmVersions  ListAlgorithmVersionsRequest
     * @return ListAlgorithmVersionsResponse
     */
    CompletableFuture<ListAlgorithmVersionsResponse> listAlgorithmVersions(ListAlgorithmVersionsRequest request);

    /**
     * @param request the request parameters of ListAlgorithms  ListAlgorithmsRequest
     * @return ListAlgorithmsResponse
     */
    CompletableFuture<ListAlgorithmsResponse> listAlgorithms(ListAlgorithmsRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This feature is currently available only on the Lingjun platform and is open to customers through a whitelist.</li>
     * <li><code>NodeName</code> and <code>ResourceGroupId</code> are required parameters, which specify the node name and the ID of the resource group to which the node belongs, respectively.</li>
     * <li>Optional parameters include <code>OversoldTypes</code> and <code>GPUIndexes</code>, which are used to further filter or specify conditions.</li>
     * </ul>
     * 
     * @param request the request parameters of ListNodePods  ListNodePodsRequest
     * @return ListNodePodsResponse
     */
    CompletableFuture<ListNodePodsResponse> listNodePods(ListNodePodsRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This API retrieves a list of resource node specifications that meet specific conditional filters.</li>
     * <li>You must specify either the <code>ResourceGroupIds</code> or <code>QuotaId</code> parameter. Make sure that the passed resource group ID or quota ID matches the requesting user.</li>
     * <li>You can filter the results by using various parameters, such as the accelerator type and GPU type, to meet the requirements of different scenarios.</li>
     * <li>The response includes the details and statistics information of resource node specifications to help you better understand the currently active resources.</li>
     * </ul>
     * 
     * @param request the request parameters of ListNodeTypes  ListNodeTypesRequest
     * @return ListNodeTypesResponse
     */
    CompletableFuture<ListNodeTypesResponse> listNodeTypes(ListNodeTypesRequest request);

    /**
     * <b>description</b> :
     * <p>You can call ListNodes to retrieve resource nodes that meet specified filter conditions.</p>
     * 
     * @param request the request parameters of ListNodes  ListNodesRequest
     * @return ListNodesResponse
     */
    CompletableFuture<ListNodesResponse> listNodes(ListNodesRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the resource usage of users for a specified quota ID.</p>
     * 
     * @param request the request parameters of ListQuotaActiveUserUsages  ListQuotaActiveUserUsagesRequest
     * @return ListQuotaActiveUserUsagesResponse
     */
    CompletableFuture<ListQuotaActiveUserUsagesResponse> listQuotaActiveUserUsages(ListQuotaActiveUserUsagesRequest request);

    /**
     * @param request the request parameters of ListQuotaWorkloads  ListQuotaWorkloadsRequest
     * @return ListQuotaWorkloadsResponse
     */
    CompletableFuture<ListQuotaWorkloadsResponse> listQuotaWorkloads(ListQuotaWorkloadsRequest request);

    /**
     * @param request the request parameters of ListQuotas  ListQuotasRequest
     * @return ListQuotasResponse
     */
    CompletableFuture<ListQuotasResponse> listQuotas(ListQuotasRequest request);

    /**
     * @param request the request parameters of ListResourceGroupMachineGroups  ListResourceGroupMachineGroupsRequest
     * @return ListResourceGroupMachineGroupsResponse
     */
    CompletableFuture<ListResourceGroupMachineGroupsResponse> listResourceGroupMachineGroups(ListResourceGroupMachineGroupsRequest request);

    /**
     * <b>description</b> :
     * <p>Currently, AI compute resource groups, including general compute resources and Lingjun AI compute resources, are available only in specific regions. For the list of supported regions, see <a href="https://help.aliyun.com/document_detail/143986.html">AI compute resource management</a>.</p>
     * 
     * @param request the request parameters of ListResourceGroups  ListResourceGroupsRequest
     * @return ListResourceGroupsResponse
     */
    CompletableFuture<ListResourceGroupsResponse> listResourceGroups(ListResourceGroupsRequest request);

    /**
     * <b>description</b> :
     * <p>This operation is used only in scenarios involving the selection of storage access points through Resource Access Management (RAM) PassRole permission management in Platform for AI (PAI).
     * The caller must have the pai:ListStorageAccessPoints API call permission and the ram:PassRole permission for the RoleArn in the request. The RoleArn must belong to the current authenticated account, and the role must trust PAI. The PassRole permission of the current caller is also checked when an access point cache hit occurs.
     * The required parameters are FileSystemId and RoleArn. The optional AccessPointName parameter performs a case-insensitive literal substring match against the access point name (Description) and AccessPointId. A match in either field returns the access point.
     * The default value of PageNumber is 1. The default value of PageSize is 100, and the valid values range from 1 to 100. The response returns RequestId, TotalCount, PageNumber, PageSize, and AccessPoints. Each access point includes the corresponding NAS details, the ARN alias, and CanWrite, which indicates whether the role has the nas:ClientWrite permission.
     * The results are used for page display and may come from a short-term cache. They do not replace permission verification during actual mounting or writing.</p>
     * 
     * @param request the request parameters of ListStorageAccessPoints  ListStorageAccessPointsRequest
     * @return ListStorageAccessPointsResponse
     */
    CompletableFuture<ListStorageAccessPointsResponse> listStorageAccessPoints(ListStorageAccessPointsRequest request);

    /**
     * <b>description</b> :
     * <p>Specify at least one of the following parameters to query for resources.</p>
     * <ul>
     * <li>ResourceId.N</li>
     * <li>Tag.N (Tag.N.Key and Tag.N.Value)
     * If you specify both parameters, the operation returns only resources that match both criteria.</li>
     * <li>Tag.N and ResourceId.N</li>
     * </ul>
     * 
     * @param request the request parameters of ListTagResources  ListTagResourcesRequest
     * @return ListTagResourcesResponse
     */
    CompletableFuture<ListTagResourcesResponse> listTagResources(ListTagResourcesRequest request);

    /**
     * @param request the request parameters of ListTrainingJobEvents  ListTrainingJobEventsRequest
     * @return ListTrainingJobEventsResponse
     */
    CompletableFuture<ListTrainingJobEventsResponse> listTrainingJobEvents(ListTrainingJobEventsRequest request);

    /**
     * @param request the request parameters of ListTrainingJobInstanceEvents  ListTrainingJobInstanceEventsRequest
     * @return ListTrainingJobInstanceEventsResponse
     */
    CompletableFuture<ListTrainingJobInstanceEventsResponse> listTrainingJobInstanceEvents(ListTrainingJobInstanceEventsRequest request);

    /**
     * @param request the request parameters of ListTrainingJobInstanceMetrics  ListTrainingJobInstanceMetricsRequest
     * @return ListTrainingJobInstanceMetricsResponse
     */
    CompletableFuture<ListTrainingJobInstanceMetricsResponse> listTrainingJobInstanceMetrics(ListTrainingJobInstanceMetricsRequest request);

    /**
     * @param request the request parameters of ListTrainingJobLogs  ListTrainingJobLogsRequest
     * @return ListTrainingJobLogsResponse
     */
    CompletableFuture<ListTrainingJobLogsResponse> listTrainingJobLogs(ListTrainingJobLogsRequest request);

    /**
     * @param request the request parameters of ListTrainingJobMetrics  ListTrainingJobMetricsRequest
     * @return ListTrainingJobMetricsResponse
     */
    CompletableFuture<ListTrainingJobMetricsResponse> listTrainingJobMetrics(ListTrainingJobMetricsRequest request);

    /**
     * @param request the request parameters of ListTrainingJobOutputModels  ListTrainingJobOutputModelsRequest
     * @return ListTrainingJobOutputModelsResponse
     */
    CompletableFuture<ListTrainingJobOutputModelsResponse> listTrainingJobOutputModels(ListTrainingJobOutputModelsRequest request);

    /**
     * @param request the request parameters of ListTrainingJobs  ListTrainingJobsRequest
     * @return ListTrainingJobsResponse
     */
    CompletableFuture<ListTrainingJobsResponse> listTrainingJobs(ListTrainingJobsRequest request);

    /**
     * <b>description</b> :
     * <p>Uses OperateNode to perform operations on a specified resource node, including disabling scheduling, enabling scheduling, and other operations.</p>
     * 
     * @param request the request parameters of OperateNode  OperateNodeRequest
     * @return OperateNodeResponse
     */
    CompletableFuture<OperateNodeResponse> operateNode(OperateNodeRequest request);

    /**
     * @param request the request parameters of ScaleQuota  ScaleQuotaRequest
     * @return ScaleQuotaResponse
     */
    CompletableFuture<ScaleQuotaResponse> scaleQuota(ScaleQuotaRequest request);

    /**
     * @param request the request parameters of StopTrainingJob  StopTrainingJobRequest
     * @return StopTrainingJobResponse
     */
    CompletableFuture<StopTrainingJobResponse> stopTrainingJob(StopTrainingJobRequest request);

    /**
     * <b>description</b> :
     * <p>Alibaba Cloud checks the number of existing tags on the resource before attaching a new tag. If the limit is exceeded, an error message is returned.</p>
     * 
     * @param request the request parameters of TagResources  TagResourcesRequest
     * @return TagResourcesResponse
     */
    CompletableFuture<TagResourcesResponse> tagResources(TagResourcesRequest request);

    /**
     * @param request the request parameters of UntagResources  UntagResourcesRequest
     * @return UntagResourcesResponse
     */
    CompletableFuture<UntagResourcesResponse> untagResources(UntagResourcesRequest request);

    /**
     * @param request the request parameters of UpdateAlgorithm  UpdateAlgorithmRequest
     * @return UpdateAlgorithmResponse
     */
    CompletableFuture<UpdateAlgorithmResponse> updateAlgorithm(UpdateAlgorithmRequest request);

    /**
     * @param request the request parameters of UpdateAlgorithmVersion  UpdateAlgorithmVersionRequest
     * @return UpdateAlgorithmVersionResponse
     */
    CompletableFuture<UpdateAlgorithmVersionResponse> updateAlgorithmVersion(UpdateAlgorithmVersionRequest request);

    /**
     * @param request the request parameters of UpdateQuota  UpdateQuotaRequest
     * @return UpdateQuotaResponse
     */
    CompletableFuture<UpdateQuotaResponse> updateQuota(UpdateQuotaRequest request);

    /**
     * @param request the request parameters of UpdateResourceGroup  UpdateResourceGroupRequest
     * @return UpdateResourceGroupResponse
     */
    CompletableFuture<UpdateResourceGroupResponse> updateResourceGroup(UpdateResourceGroupRequest request);

    /**
     * @param request the request parameters of UpdateTrainingJobLabels  UpdateTrainingJobLabelsRequest
     * @return UpdateTrainingJobLabelsResponse
     */
    CompletableFuture<UpdateTrainingJobLabelsResponse> updateTrainingJobLabels(UpdateTrainingJobLabelsRequest request);

}
