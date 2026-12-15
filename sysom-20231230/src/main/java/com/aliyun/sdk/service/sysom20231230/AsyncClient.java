// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sysom20231230;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.sysom20231230.models.*;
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
     * <blockquote>
     * <p>Notice: The diagnosis feature requires a service-linked role to be created for the Resource Access Management (RAM) user. When you call this operation, the system automatically checks whether the service-linked role is created. If the service-linked role does not exist, the system automatically creates it. This requires the RAM user that calls this operation to have the ram:CreateServiceLinkedRole permission.</notice>
     * Take note of the following items when you call this operation to authorize SysOM to diagnose ECS instances:</p>
     * </blockquote>
     * <ul>
     * <li>Each authorization is valid for 7 days. After 7 days, the authorization expires, and you must call this operation again to grant the authorization.</li>
     * <li>If the SysOM service-linked role (AliyunServiceRoleForSysom) does not exist when you call this operation to grant the authorization, the system automatically creates it. This requires the RAM user that calls this operation to have the <code>ram:CreateServiceLinkedRole</code> permission.</li>
     * <li>When you call this operation to authorize the diagnosis for a specific instance, the system automatically adds the <code>sysom:diagnosis</code> tag to the destination ECS instance. SysOM can diagnose only instances that have this tag.</li>
     * </ul>
     * 
     * @param request the request parameters of AuthDiagnosis  AuthDiagnosisRequest
     * @return AuthDiagnosisResponse
     */
    CompletableFuture<AuthDiagnosisResponse> authDiagnosis(AuthDiagnosisRequest request);

    /**
     * <b>description</b> :
     * <p>The instance list retrieved by this operation contains only machines managed by SysOM. If an ECS instance exists but is not managed by SysOM, it does not appear in the list.</p>
     * 
     * @param request the request parameters of CheckAgentConfigSupported  CheckAgentConfigSupportedRequest
     * @return CheckAgentConfigSupportedResponse
     */
    CompletableFuture<CheckAgentConfigSupportedResponse> checkAgentConfigSupported(CheckAgentConfigSupportedRequest request);

    /**
     * <b>description</b> :
     * <p>The instance list obtained by this operation contains only machines managed by SysOM. If an ECS instance exists but is not managed by SysOM, it does not appear in the list.</p>
     * 
     * @param request the request parameters of CheckInstanceSupport  CheckInstanceSupportRequest
     * @return CheckInstanceSupportResponse
     */
    CompletableFuture<CheckInstanceSupportResponse> checkInstanceSupport(CheckInstanceSupportRequest request);

    /**
     * @param request the request parameters of CpuHighAgentStreamResponse  CpuHighAgentStreamResponseRequest
     * @return CpuHighAgentStreamResponseResponse
     */
    CompletableFuture<CpuHighAgentStreamResponseResponse> cpuHighAgentStreamResponse(CpuHighAgentStreamResponseRequest request);

<ReturnT> CompletableFuture<ReturnT> cpuHighAgentStreamResponseWithAsyncResponseHandler(CpuHighAgentStreamResponseRequest request, AsyncResponseHandler<CpuHighAgentStreamResponseResponse, ReturnT> responseHandler);

    ResponseIterable<CpuHighAgentStreamResponseResponseBody> cpuHighAgentStreamResponseWithResponseIterable(CpuHighAgentStreamResponseRequest request);

    /**
     * @param request the request parameters of CreateAgentConfig  CreateAgentConfigRequest
     * @return CreateAgentConfigResponse
     */
    CompletableFuture<CreateAgentConfigResponse> createAgentConfig(CreateAgentConfigRequest request);

    /**
     * @param request the request parameters of CreateAlertDestination  CreateAlertDestinationRequest
     * @return CreateAlertDestinationResponse
     */
    CompletableFuture<CreateAlertDestinationResponse> createAlertDestination(CreateAlertDestinationRequest request);

    /**
     * @param request the request parameters of CreateAlertStrategy  CreateAlertStrategyRequest
     * @return CreateAlertStrategyResponse
     */
    CompletableFuture<CreateAlertStrategyResponse> createAlertStrategy(CreateAlertStrategyRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Must be used with the call_sseapi operation in the aliyun-tea-openapi-inner package.</li>
     * <li>Populate the parameters according to the input parameters of the general LLM service, convert the parameters to a string, and assign the string to llmParamString.</li>
     * <li>Convert the returned string to a dictionary before use. Refer to the response format of the general LLM service.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateClusterVpcEndpointConnection  CreateClusterVpcEndpointConnectionRequest
     * @return CreateClusterVpcEndpointConnectionResponse
     */
    CompletableFuture<CreateClusterVpcEndpointConnectionResponse> createClusterVpcEndpointConnection(CreateClusterVpcEndpointConnectionRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>This operation only creates a session. It does not send messages or trigger agent execution.</li>
     * <li>After the session is created, use the returned sessionId to call GenerateCopilotStreamResponse to send messages.</li>
     * <li>The session ID is generated by the server and cannot be specified by the caller.</li>
     * <li>Each successful call creates an independent session. This operation does not provide client-side idempotency parameters. Repeated calls may create multiple sessions.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateCopilotSession  CreateCopilotSessionRequest
     * @return CreateCopilotSessionResponse
     */
    CompletableFuture<CreateCopilotSessionResponse> createCopilotSession(CreateCopilotSessionRequest request);

    /**
     * @param request the request parameters of CreateInstanceInspection  CreateInstanceInspectionRequest
     * @return CreateInstanceInspectionResponse
     */
    CompletableFuture<CreateInstanceInspectionResponse> createInstanceInspection(CreateInstanceInspectionRequest request);

    /**
     * @param request the request parameters of CreateVmcoreDiagnosisTask  CreateVmcoreDiagnosisTaskRequest
     * @return CreateVmcoreDiagnosisTaskResponse
     */
    CompletableFuture<CreateVmcoreDiagnosisTaskResponse> createVmcoreDiagnosisTask(CreateVmcoreDiagnosisTaskRequest request);

    /**
     * @param request the request parameters of DeleteAgentConfig  DeleteAgentConfigRequest
     * @return DeleteAgentConfigResponse
     */
    CompletableFuture<DeleteAgentConfigResponse> deleteAgentConfig(DeleteAgentConfigRequest request);

    /**
     * @param request the request parameters of DeleteAlertDestination  DeleteAlertDestinationRequest
     * @return DeleteAlertDestinationResponse
     */
    CompletableFuture<DeleteAlertDestinationResponse> deleteAlertDestination(DeleteAlertDestinationRequest request);

    /**
     * @param request the request parameters of DeleteAlertStrategy  DeleteAlertStrategyRequest
     * @return DeleteAlertStrategyResponse
     */
    CompletableFuture<DeleteAlertStrategyResponse> deleteAlertStrategy(DeleteAlertStrategyRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can only delete sessions that belong to the current user.</li>
     * <li>You cannot delete a session if it has an ongoing execution. Send <code>action=stop</code> by calling the GenerateCopilotStreamResponse operation first, and delete the session after you confirm that the execution has ended.</li>
     * <li>After a session is deleted, you can no longer retrieve the session or its history by calling session query operations.</li>
     * <li>An error is returned if the session does not exist or does not belong to the current user. Success is not guaranteed for repeated deletions of the same session.</li>
     * <li>Deleting a session does not revoke executed operations or delete the scheduled task that created the session.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteCopilotSession  DeleteCopilotSessionRequest
     * @return DeleteCopilotSessionResponse
     */
    CompletableFuture<DeleteCopilotSessionResponse> deleteCopilotSession(DeleteCopilotSessionRequest request);

    /**
     * <b>description</b> :
     * <p>The instance list obtained by this API operation contains only the machines managed by SysOM. If an ECS instance exists but is not managed by SysOM, it does not appear in the list.</p>
     * 
     * @param request the request parameters of DescribeMetricList  DescribeMetricListRequest
     * @return DescribeMetricListResponse
     */
    CompletableFuture<DescribeMetricListResponse> describeMetricList(DescribeMetricListRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Populate the parameters according to the standard LLM service input parameters, convert them to a string, and assign the string to llmParamString.</li>
     * <li>Convert the returned string data to a dictionary before use. Refer to the standard LLM service response format.</li>
     * </ul>
     * 
     * @param request the request parameters of GenerateCopilotResponse  GenerateCopilotResponseRequest
     * @return GenerateCopilotResponseResponse
     */
    CompletableFuture<GenerateCopilotResponseResponse> generateCopilotResponse(GenerateCopilotResponseRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Must be used in conjunction with the call_sseapi method of the aliyun-tea-openapi-inner package.</li>
     * <li>Populate the parameters based on the standard LLM service input parameters, convert them to a string, and assign the string to llmParamString.</li>
     * <li>Convert the returned string data to a dictionary before use. Refer to the standard LLM service response format.</li>
     * </ul>
     * 
     * @param request the request parameters of GenerateCopilotStreamResponse  GenerateCopilotStreamResponseRequest
     * @return GenerateCopilotStreamResponseResponse
     */
    CompletableFuture<GenerateCopilotStreamResponseResponse> generateCopilotStreamResponse(GenerateCopilotStreamResponseRequest request);

    ResponseIterable<GenerateCopilotStreamResponseResponseBody> generateCopilotStreamResponseWithResponseIterable(GenerateCopilotStreamResponseRequest request);

    /**
     * @param request the request parameters of GetAIQueryResult  GetAIQueryResultRequest
     * @return GetAIQueryResultResponse
     */
    CompletableFuture<GetAIQueryResultResponse> getAIQueryResult(GetAIQueryResultRequest request);

    /**
     * @param request the request parameters of GetAbnormalEventsCount  GetAbnormalEventsCountRequest
     * @return GetAbnormalEventsCountResponse
     */
    CompletableFuture<GetAbnormalEventsCountResponse> getAbnormalEventsCount(GetAbnormalEventsCountRequest request);

    /**
     * @param request the request parameters of GetAgent  GetAgentRequest
     * @return GetAgentResponse
     */
    CompletableFuture<GetAgentResponse> getAgent(GetAgentRequest request);

    /**
     * @param request the request parameters of GetAgentConfig  GetAgentConfigRequest
     * @return GetAgentConfigResponse
     */
    CompletableFuture<GetAgentConfigResponse> getAgentConfig(GetAgentConfigRequest request);

    /**
     * @param request the request parameters of GetAgentTask  GetAgentTaskRequest
     * @return GetAgentTaskResponse
     */
    CompletableFuture<GetAgentTaskResponse> getAgentTask(GetAgentTaskRequest request);

    /**
     * <b>description</b> :
     * <p>The diagnostic process is asynchronous. Therefore, when you call this operation, the diagnosis may still be in progress. You can check the <code>data.status</code> field in the response to determine the status. If <code>data.status</code> is <code>Success</code>, the diagnosis is successful, and you can read the diagnostic results from <code>data.result</code>.</p>
     * 
     * @param request the request parameters of GetAifgResult  GetAifgResultRequest
     * @return GetAifgResultResponse
     */
    CompletableFuture<GetAifgResultResponse> getAifgResult(GetAifgResultRequest request);

    /**
     * <b>description</b> :
     * <p>The diagnostic process is asynchronous. Therefore, when you call this operation, the diagnosis may still be in progress. You can check the <code>data.status</code> field in the response to determine the status. If <code>data.status == Success</code>, the diagnosis is successful, and you can read the diagnostic result from <code>data.result</code>.</p>
     * 
     * @param request the request parameters of GetAifgUrl  GetAifgUrlRequest
     * @return GetAifgUrlResponse
     */
    CompletableFuture<GetAifgUrlResponse> getAifgUrl(GetAifgUrlRequest request);

    /**
     * @param request the request parameters of GetAlertDestination  GetAlertDestinationRequest
     * @return GetAlertDestinationResponse
     */
    CompletableFuture<GetAlertDestinationResponse> getAlertDestination(GetAlertDestinationRequest request);

    /**
     * @param request the request parameters of GetAlertStrategy  GetAlertStrategyRequest
     * @return GetAlertStrategyResponse
     */
    CompletableFuture<GetAlertStrategyResponse> getAlertStrategy(GetAlertStrategyRequest request);

    /**
     * @param request the request parameters of GetConfigByName  GetConfigByNameRequest
     * @return GetConfigByNameResponse
     */
    CompletableFuture<GetConfigByNameResponse> getConfigByName(GetConfigByNameRequest request);

    /**
     * @param request the request parameters of GetCopilotHistory  GetCopilotHistoryRequest
     * @return GetCopilotHistoryResponse
     */
    CompletableFuture<GetCopilotHistoryResponse> getCopilotHistory(GetCopilotHistoryRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can only query sessions of the current user, one session at a time.</li>
     * <li>Returns session details and execution summaries, but does not return chat content. To query historical messages and events, call ListCopilotSessionMessages.</li>
     * <li>The status of the session indicates whether it is archived. To determine whether it is being executed, read activeTurn.</li>
     * <li>lastTurn indicates the most recent execution, which may not have finished. During execution, activeTurn and lastTurn can point to the same execution turn.</li>
     * <li>An error is returned if the session does not exist, has been deleted, or does not belong to the current user.</li>
     * </ul>
     * 
     * @param request the request parameters of GetCopilotSession  GetCopilotSessionRequest
     * @return GetCopilotSessionResponse
     */
    CompletableFuture<GetCopilotSessionResponse> getCopilotSession(GetCopilotSessionRequest request);

    /**
     * <b>description</b> :
     * <p>Queries published hotfixes in batches by CVE ID. You can filter the results by full kernel version.</p>
     * 
     * @param request the request parameters of GetCveHotfix  GetCveHotfixRequest
     * @return GetCveHotfixResponse
     */
    CompletableFuture<GetCveHotfixResponse> getCveHotfix(GetCveHotfixRequest request);

    /**
     * <b>description</b> :
     * <p>The diagnostic process is asynchronous. Therefore, when you call this operation, the diagnosis may still be running. You can check the data.status field in the response to determine the status. If data.status is Success, the diagnosis is successful, and you can read the diagnostic results from data.result.</p>
     * 
     * @param request the request parameters of GetDiagnosisResult  GetDiagnosisResultRequest
     * @return GetDiagnosisResultResponse
     */
    CompletableFuture<GetDiagnosisResultResponse> getDiagnosisResult(GetDiagnosisResultRequest request);

    /**
     * <b>description</b> :
     * <p>After the component is installed for the target ACK cluster:</p>
     * <ol>
     * <li>Upon initial management of the cluster, the component is installed on all ECS instances currently in the cluster. If the cluster contains more than 50 nodes, only 50 nodes are processed in the first batch.</li>
     * <li>The operating system console periodically checks the scaling status of the managed cluster. When a new ECS instance is added to the cluster, the console automatically installs the component on the instance without user intervention.</li>
     * </ol>
     * 
     * @param request the request parameters of GetGpuClusterArgsOptions  GetGpuClusterArgsOptionsRequest
     * @return GetGpuClusterArgsOptionsResponse
     */
    CompletableFuture<GetGpuClusterArgsOptionsResponse> getGpuClusterArgsOptions(GetGpuClusterArgsOptionsRequest request);

    /**
     * <b>description</b> :
     * <p>After the component is installed for the target ACK cluster:</p>
     * <ol>
     * <li>When the cluster is initially managed, the component is installed on all existing ECS instances in the cluster. If the cluster contains more than 50 nodes, the component is installed on only 50 nodes in the first batch.</li>
     * <li>The operating system console periodically checks the scaling status of the managed cluster. When new ECS instances are added to the cluster, the console automatically installs the component on them without user intervention.</li>
     * </ol>
     * 
     * @param request the request parameters of GetGpuClusterListAlarmRecord  GetGpuClusterListAlarmRecordRequest
     * @return GetGpuClusterListAlarmRecordResponse
     */
    CompletableFuture<GetGpuClusterListAlarmRecordResponse> getGpuClusterListAlarmRecord(GetGpuClusterListAlarmRecordRequest request);

    /**
     * <b>description</b> :
     * <p>After you install the component for the target ACK cluster:</p>
     * <ol>
     * <li>When the cluster is managed for the first time, the component is installed on all existing ECS instances in the cluster. If the cluster has more than 50 nodes, only 50 nodes are installed in the first batch.</li>
     * <li>The operating system console periodically checks the scaling status of the managed cluster. When a new ECS instance is added to the cluster, the operating system console automatically installs the component on the instance without user intervention.</li>
     * </ol>
     * 
     * @param request the request parameters of GetGpuClusterTopology  GetGpuClusterTopologyRequest
     * @return GetGpuClusterTopologyResponse
     */
    CompletableFuture<GetGpuClusterTopologyResponse> getGpuClusterTopology(GetGpuClusterTopologyRequest request);

    /**
     * @param request the request parameters of GetHealthPercentage  GetHealthPercentageRequest
     * @return GetHealthPercentageResponse
     */
    CompletableFuture<GetHealthPercentageResponse> getHealthPercentage(GetHealthPercentageRequest request);

    /**
     * @param request the request parameters of GetHostCount  GetHostCountRequest
     * @return GetHostCountResponse
     */
    CompletableFuture<GetHostCountResponse> getHostCount(GetHostCountRequest request);

    /**
     * @param request the request parameters of GetHotSpotUniqList  GetHotSpotUniqListRequest
     * @return GetHotSpotUniqListResponse
     */
    CompletableFuture<GetHotSpotUniqListResponse> getHotSpotUniqList(GetHotSpotUniqListRequest request);

    /**
     * <b>description</b> :
     * <p>The hotfix task process is asynchronous. When you call this operation, the task may still be running. You can check the <code>data.status</code> field in the response to determine the task status. If <code>data.status</code> is <code>Success</code>, the task succeeded, and you can obtain the task result from the <code>data.result</code> field.</p>
     * 
     * @param request the request parameters of GetHotfixTask  GetHotfixTaskRequest
     * @return GetHotfixTaskResponse
     */
    CompletableFuture<GetHotfixTaskResponse> getHotfixTask(GetHotfixTaskRequest request);

    /**
     * @param request the request parameters of GetHotspotAnalysis  GetHotspotAnalysisRequest
     * @return GetHotspotAnalysisResponse
     */
    CompletableFuture<GetHotspotAnalysisResponse> getHotspotAnalysis(GetHotspotAnalysisRequest request);

    /**
     * @param request the request parameters of GetHotspotCompare  GetHotspotCompareRequest
     * @return GetHotspotCompareResponse
     */
    CompletableFuture<GetHotspotCompareResponse> getHotspotCompare(GetHotspotCompareRequest request);

    /**
     * @param request the request parameters of GetHotspotInstanceList  GetHotspotInstanceListRequest
     * @return GetHotspotInstanceListResponse
     */
    CompletableFuture<GetHotspotInstanceListResponse> getHotspotInstanceList(GetHotspotInstanceListRequest request);

    /**
     * @param request the request parameters of GetHotspotPidList  GetHotspotPidListRequest
     * @return GetHotspotPidListResponse
     */
    CompletableFuture<GetHotspotPidListResponse> getHotspotPidList(GetHotspotPidListRequest request);

    /**
     * @param request the request parameters of GetHotspotTracking  GetHotspotTrackingRequest
     * @return GetHotspotTrackingResponse
     */
    CompletableFuture<GetHotspotTrackingResponse> getHotspotTracking(GetHotspotTrackingRequest request);

    /**
     * @param request the request parameters of GetInspectionReport  GetInspectionReportRequest
     * @return GetInspectionReportResponse
     */
    CompletableFuture<GetInspectionReportResponse> getInspectionReport(GetInspectionReportRequest request);

    /**
     * @param request the request parameters of GetInstantScore  GetInstantScoreRequest
     * @return GetInstantScoreResponse
     */
    CompletableFuture<GetInstantScoreResponse> getInstantScore(GetInstantScoreRequest request);

    /**
     * <b>description</b> :
     * <p>After you install the component for the target ACK cluster:</p>
     * <ol>
     * <li>When the cluster is managed for the first time, the component is installed on all existing ECS instances in the cluster. If the cluster has more than 50 nodes, the component is installed on only 50 nodes in the first batch.</li>
     * <li>The operating system console periodically checks the scaling status of the managed cluster. If a new ECS instance is added to the cluster, the operating system console automatically installs the component on the instance without user intervention.</li>
     * </ol>
     * 
     * @param request the request parameters of GetListGpuCluster  GetListGpuClusterRequest
     * @return GetListGpuClusterResponse
     */
    CompletableFuture<GetListGpuClusterResponse> getListGpuCluster(GetListGpuClusterRequest request);

    /**
     * <b>description</b> :
     * <p>After you install the component for the target ACK cluster:</p>
     * <ol>
     * <li>When the cluster is managed for the first time, the component is installed on all existing ECS instances in the cluster. If the cluster has more than 50 nodes, the component is installed on only 50 nodes in the first batch.</li>
     * <li>The operating system console periodically checks the scaling status of the managed cluster. If a new ECS instance is added to the cluster, the console automatically installs the component on the instance without user intervention.</li>
     * </ol>
     * 
     * @param request the request parameters of GetListRecord  GetListRecordRequest
     * @return GetListRecordResponse
     */
    CompletableFuture<GetListRecordResponse> getListRecord(GetListRecordRequest request);

    /**
     * @param request the request parameters of GetProblemPercentage  GetProblemPercentageRequest
     * @return GetProblemPercentageResponse
     */
    CompletableFuture<GetProblemPercentageResponse> getProblemPercentage(GetProblemPercentageRequest request);

    /**
     * @param request the request parameters of GetRangeScore  GetRangeScoreRequest
     * @return GetRangeScoreResponse
     */
    CompletableFuture<GetRangeScoreResponse> getRangeScore(GetRangeScoreRequest request);

    /**
     * @param request the request parameters of GetResources  GetResourcesRequest
     * @return GetResourcesResponse
     */
    CompletableFuture<GetResourcesResponse> getResources(GetResourcesRequest request);

    /**
     * <b>description</b> :
     * <p>This operation retrieves the service configuration status.</p>
     * 
     * @param request the request parameters of GetServiceFuncStatus  GetServiceFuncStatusRequest
     * @return GetServiceFuncStatusResponse
     */
    CompletableFuture<GetServiceFuncStatusResponse> getServiceFuncStatus(GetServiceFuncStatusRequest request);

    /**
     * @param request the request parameters of GetVmcoreDiagnosisTask  GetVmcoreDiagnosisTaskRequest
     * @return GetVmcoreDiagnosisTaskResponse
     */
    CompletableFuture<GetVmcoreDiagnosisTaskResponse> getVmcoreDiagnosisTask(GetVmcoreDiagnosisTaskRequest request);

    /**
     * <b>description</b> :
     * <p>Some SysOM API operations require role assumption based on the <code>AliyunServiceRoleForSysom</code> service-linked role. Therefore, you must call this operation to perform initialization and ensure that the service-linked role is created before you use SysOM features.</p>
     * <ul>
     * <li><code>check_only</code>: If this parameter is set to true, the operation only checks whether the service-linked role exists and does not create it. If this parameter is set to false or left empty, the operation performs automatic creation of the service-linked role if it does not exist.<blockquote>
     * <p>Note: When you initialize the role by calling the API operation, you are deemed to have agreed to the user agreement of the operating system console by default. For more information, refer to <a href="https://www.alibabacloud.com/help/en/alinux/product-overview/os-console-overview">Operating system console overview</a> and <a href="https://terms.aliyun.com/legal-agreement/terms/suit_bu1_ali_cloud/suit_bu1_ali_cloud202001091714_51956.html">Alibaba Cloud service trial terms</a>.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of InitialSysom  InitialSysomRequest
     * @return InitialSysomResponse
     */
    CompletableFuture<InitialSysomResponse> initialSysom(InitialSysomRequest request);

    /**
     * <b>description</b> :
     * <p>Calling this API operation to install an agent is asynchronous. After you call this operation, a task_id is returned. You can use this ID to call the GetAgentTask operation to query the execution status of the task.</p>
     * 
     * @param request the request parameters of InstallAgent  InstallAgentRequest
     * @return InstallAgentResponse
     */
    CompletableFuture<InstallAgentResponse> installAgent(InstallAgentRequest request);

    /**
     * <b>description</b> :
     * <p>After you install a component for a target ACK cluster:</p>
     * <ol>
     * <li>When the cluster is managed for the first time, the component is installed on all existing ECS instances in the cluster. If the cluster has more than 50 nodes, the component is installed on only 50 nodes in the first batch.</li>
     * <li>The operating system console periodically checks the scaling status of the managed cluster. When a new ECS instance is added to the cluster, the operating system console automatically installs the component on the instance without user intervention.</li>
     * </ol>
     * 
     * @param request the request parameters of InstallAgentForCluster  InstallAgentForClusterRequest
     * @return InstallAgentForClusterResponse
     */
    CompletableFuture<InstallAgentForClusterResponse> installAgentForCluster(InstallAgentForClusterRequest request);

    /**
     * <b>description</b> :
     * <p>Installs an agent asynchronously. After the operation is called, a task ID is returned. You can use this ID to call the GetAgentTask operation to query the execution status of the task.</p>
     * 
     * @param request the request parameters of InstallAgentWithType  InstallAgentWithTypeRequest
     * @return InstallAgentWithTypeResponse
     */
    CompletableFuture<InstallAgentWithTypeResponse> installAgentWithType(InstallAgentWithTypeRequest request);

    /**
     * <b>description</b> :
     * <p>The call to this API operation to install the agent is asynchronous. After the call, a task_id is returned. You can use this ID to call the GetHotfixTask operation to query the execution status of the task.</p>
     * 
     * @param request the request parameters of InstallHotfix  InstallHotfixRequest
     * @return InstallHotfixResponse
     */
    CompletableFuture<InstallHotfixResponse> installHotfix(InstallHotfixRequest request);

    /**
     * @param request the request parameters of InvokeAnomalyDiagnosis  InvokeAnomalyDiagnosisRequest
     * @return InvokeAnomalyDiagnosisResponse
     */
    CompletableFuture<InvokeAnomalyDiagnosisResponse> invokeAnomalyDiagnosis(InvokeAnomalyDiagnosisRequest request);

    /**
     * <b>description</b> :
     * <p>The following requirements apply to diagnosing a target ECS instance:</p>
     * <ul>
     * <li>The target ECS instance must be in the Running state.</li>
     * <li>Cloud Assistant must be installed on the target ECS instance. If it is not installed, refer to <a href="https://www.alibabacloud.com/help/en/ecs/user-guide/install-the-cloud-assistant-agent">Install the Cloud Assistant Agent</a> to install it.</li>
     * <li>You must call the AuthDiagnosis operation to authorize SysOM to diagnose the target ECS instance. If authorization is not granted, this operation directly fails.</li>
     * <li>This operation depends on the SysOM service-linked role (AliyunServiceRoleForSysom) being created. This operation does not automatically create the service-linked role. If the role does not exist, you must first call AuthDiagnosis to grant authorization, which creates the service-linked role.</li>
     * </ul>
     * 
     * @param request the request parameters of InvokeDiagnosis  InvokeDiagnosisRequest
     * @return InvokeDiagnosisResponse
     */
    CompletableFuture<InvokeDiagnosisResponse> invokeDiagnosis(InvokeDiagnosisRequest request);

    /**
     * @param request the request parameters of ListAbnormalyEvents  ListAbnormalyEventsRequest
     * @return ListAbnormalyEventsResponse
     */
    CompletableFuture<ListAbnormalyEventsResponse> listAbnormalyEvents(ListAbnormalyEventsRequest request);

    /**
     * @param request the request parameters of ListAgentInstallRecords  ListAgentInstallRecordsRequest
     * @return ListAgentInstallRecordsResponse
     */
    CompletableFuture<ListAgentInstallRecordsResponse> listAgentInstallRecords(ListAgentInstallRecordsRequest request);

    /**
     * @param request the request parameters of ListAgents  ListAgentsRequest
     * @return ListAgentsResponse
     */
    CompletableFuture<ListAgentsResponse> listAgents(ListAgentsRequest request);

    /**
     * <b>description</b> :
     * <p>This operation retrieves a list of regions where the current user has machines managed by SysOM. If a user has ECS instances in a region but they are not managed by SysOM, the region will not appear in the API response.</p>
     * 
     * @param request the request parameters of ListAifgJobs  ListAifgJobsRequest
     * @return ListAifgJobsResponse
     */
    CompletableFuture<ListAifgJobsResponse> listAifgJobs(ListAifgJobsRequest request);

    /**
     * @param request the request parameters of ListAlertDestinations  ListAlertDestinationsRequest
     * @return ListAlertDestinationsResponse
     */
    CompletableFuture<ListAlertDestinationsResponse> listAlertDestinations(ListAlertDestinationsRequest request);

    /**
     * @param request the request parameters of ListAlertItems  ListAlertItemsRequest
     * @return ListAlertItemsResponse
     */
    CompletableFuture<ListAlertItemsResponse> listAlertItems(ListAlertItemsRequest request);

    /**
     * @param request the request parameters of ListAlertStrategies  ListAlertStrategiesRequest
     * @return ListAlertStrategiesResponse
     */
    CompletableFuture<ListAlertStrategiesResponse> listAlertStrategies(ListAlertStrategiesRequest request);

    /**
     * @param request the request parameters of ListAllInstances  ListAllInstancesRequest
     * @return ListAllInstancesResponse
     */
    CompletableFuture<ListAllInstancesResponse> listAllInstances(ListAllInstancesRequest request);

    /**
     * @param request the request parameters of ListClusterAgentInstallRecords  ListClusterAgentInstallRecordsRequest
     * @return ListClusterAgentInstallRecordsResponse
     */
    CompletableFuture<ListClusterAgentInstallRecordsResponse> listClusterAgentInstallRecords(ListClusterAgentInstallRecordsRequest request);

    /**
     * @param request the request parameters of ListClusters  ListClustersRequest
     * @return ListClustersResponse
     */
    CompletableFuture<ListClustersResponse> listClusters(ListClustersRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Only sessions of the current user are supported.</li>
     * <li>The history is returned in chronological order of events. A record may be a user message, text chunk, thought, or an event to invoke a tool, and does not necessarily correspond to a complete chat message.</li>
     * </ul>
     * 
     * @param request the request parameters of ListCopilotSessionMessages  ListCopilotSessionMessagesRequest
     * @return ListCopilotSessionMessagesResponse
     */
    CompletableFuture<ListCopilotSessionMessagesResponse> listCopilotSessionMessages(ListCopilotSessionMessagesRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Sessions are returned in descending order of update time. If the update time is the same, sessions are returned in descending order of session ID.</li>
     * <li>If agentId is not specified, the system queries the aggregated sessions of the current user.</li>
     * <li>Filters are applied before pagination. When you change the filters, clear nextToken and query the first page again.</li>
     * <li>The status of a session indicates whether it is archived. To determine whether a session has an active execution, read activeTurn.</li>
     * <li>Each trigger of a scheduled task creates an independent session. You can use scheduledTask.taskId to associate the session with the task, and use scheduledTask.runId to distinguish each trigger.</li>
     * </ul>
     * 
     * @param request the request parameters of ListCopilotSessions  ListCopilotSessionsRequest
     * @return ListCopilotSessionsResponse
     */
    CompletableFuture<ListCopilotSessionsResponse> listCopilotSessions(ListCopilotSessionsRequest request);

    /**
     * @param request the request parameters of ListDiagnosis  ListDiagnosisRequest
     * @return ListDiagnosisResponse
     */
    CompletableFuture<ListDiagnosisResponse> listDiagnosis(ListDiagnosisRequest request);

    /**
     * @param request the request parameters of ListInstanceHealth  ListInstanceHealthRequest
     * @return ListInstanceHealthResponse
     */
    CompletableFuture<ListInstanceHealthResponse> listInstanceHealth(ListInstanceHealthRequest request);

    /**
     * @param request the request parameters of ListInstanceInfo  ListInstanceInfoRequest
     * @return ListInstanceInfoResponse
     */
    CompletableFuture<ListInstanceInfoResponse> listInstanceInfo(ListInstanceInfoRequest request);

    /**
     * <b>description</b> :
     * <p>This operation retrieves the list of machines managed by SysOM.</p>
     * 
     * @param request the request parameters of ListInstanceStatus  ListInstanceStatusRequest
     * @return ListInstanceStatusResponse
     */
    CompletableFuture<ListInstanceStatusResponse> listInstanceStatus(ListInstanceStatusRequest request);

    /**
     * <b>description</b> :
     * <p>The instance list retrieved by this operation contains only machines managed by SysOM. If an ECS instance exists but is not managed by SysOM, it does not appear in the list.</p>
     * 
     * @param request the request parameters of ListInstances  ListInstancesRequest
     * @return ListInstancesResponse
     */
    CompletableFuture<ListInstancesResponse> listInstances(ListInstancesRequest request);

    /**
     * <b>description</b> :
     * <p>The instance list retrieved by this API operation contains only machines managed by SysOM. If an ECS instance exists but is not managed by SysOM, it does not appear in the list.</p>
     * 
     * @param request the request parameters of ListInstancesEcsInfoList  ListInstancesEcsInfoListRequest
     * @return ListInstancesEcsInfoListResponse
     */
    CompletableFuture<ListInstancesEcsInfoListResponse> listInstancesEcsInfoList(ListInstancesEcsInfoListRequest request);

    /**
     * @deprecated OpenAPI ListInstancesWithEcsInfo is deprecated, please use SysOM::2023-12-30::ListAllInstances instead.  * @description The instance list retrieved by this API contains only machines managed by SysOM. If an ECS instance exists but is not managed by SysOM, it does not appear in the list.
     * 
     * @param request the request parameters of ListInstancesWithEcsInfo  ListInstancesWithEcsInfoRequest
     * @return ListInstancesWithEcsInfoResponse
     */
    @Deprecated
    CompletableFuture<ListInstancesWithEcsInfoResponse> listInstancesWithEcsInfo(ListInstancesWithEcsInfoRequest request);

    /**
     * <b>description</b> :
     * <p>The instance list retrieved by this operation contains only machines managed by SysOM. If an ECS instance exists but is not managed by SysOM, it does not appear in the list.</p>
     * 
     * @param request the request parameters of ListPluginsInstances  ListPluginsInstancesRequest
     * @return ListPluginsInstancesResponse
     */
    CompletableFuture<ListPluginsInstancesResponse> listPluginsInstances(ListPluginsInstancesRequest request);

    /**
     * @param request the request parameters of ListPodsOfInstance  ListPodsOfInstanceRequest
     * @return ListPodsOfInstanceResponse
     */
    CompletableFuture<ListPodsOfInstanceResponse> listPodsOfInstance(ListPodsOfInstanceRequest request);

    /**
     * <b>description</b> :
     * <p>This operation retrieves a list of regions where the current user has instances managed by SysOM. If the user has ECS instances in a region but they are not managed by SysOM, the region is not included in the response.</p>
     * 
     * @param request the request parameters of ListRegions  ListRegionsRequest
     * @return ListRegionsResponse
     */
    CompletableFuture<ListRegionsResponse> listRegions(ListRegionsRequest request);

    /**
     * @param request the request parameters of ListVmcoreDiagnosisTask  ListVmcoreDiagnosisTaskRequest
     * @return ListVmcoreDiagnosisTaskResponse
     */
    CompletableFuture<ListVmcoreDiagnosisTaskResponse> listVmcoreDiagnosisTask(ListVmcoreDiagnosisTaskRequest request);

    /**
     * <b>description</b> :
     * <p>Calling this API operation to install the agent is asynchronous. After the operation is called, a task_id is returned. You can use this ID to call the GetHotfixTask operation to query the execution status of the task.</p>
     * 
     * @param request the request parameters of QueryHotfixStatus  QueryHotfixStatusRequest
     * @return QueryHotfixStatusResponse
     */
    CompletableFuture<QueryHotfixStatusResponse> queryHotfixStatus(QueryHotfixStatusRequest request);

    /**
     * @param request the request parameters of StartAIAnalysis  StartAIAnalysisRequest
     * @return StartAIAnalysisResponse
     */
    CompletableFuture<StartAIAnalysisResponse> startAIAnalysis(StartAIAnalysisRequest request);

    /**
     * <b>description</b> :
     * <p>Currently supports comparative analysis of the same process ID across different steps within a single AI Infra analysis record.</p>
     * 
     * @param request the request parameters of StartAIDiffAnalysis  StartAIDiffAnalysisRequest
     * @return StartAIDiffAnalysisResponse
     */
    CompletableFuture<StartAIDiffAnalysisResponse> startAIDiffAnalysis(StartAIDiffAnalysisRequest request);

    /**
     * <b>description</b> :
     * <p>Currently, only comparative analysis of the same PID across different steps under the same AI Infra analysis record is supported.</p>
     * 
     * @param request the request parameters of StartAifgAnalysis  StartAifgAnalysisRequest
     * @return StartAifgAnalysisResponse
     */
    CompletableFuture<StartAifgAnalysisResponse> startAifgAnalysis(StartAifgAnalysisRequest request);

    /**
     * <b>description</b> :
     * <p>Calling this API operation to uninstall an agent is an asynchronous process. After the call, a task_id is returned. You can use this ID to call the GetAgentTask operation to query the execution status of the task.</p>
     * 
     * @param request the request parameters of UninstallAgent  UninstallAgentRequest
     * @return UninstallAgentResponse
     */
    CompletableFuture<UninstallAgentResponse> uninstallAgent(UninstallAgentRequest request);

    /**
     * @param request the request parameters of UninstallAgentForCluster  UninstallAgentForClusterRequest
     * @return UninstallAgentForClusterResponse
     */
    CompletableFuture<UninstallAgentForClusterResponse> uninstallAgentForCluster(UninstallAgentForClusterRequest request);

    /**
     * <b>description</b> :
     * <p>Uninstalling an agent by calling this operation is asynchronous. A task ID is returned after the call. You can use this ID to call the GetAgentTask operation to query the execution status of the task.</p>
     * 
     * @param request the request parameters of UninstallAgentWithType  UninstallAgentWithTypeRequest
     * @return UninstallAgentWithTypeResponse
     */
    CompletableFuture<UninstallAgentWithTypeResponse> uninstallAgentWithType(UninstallAgentWithTypeRequest request);

    /**
     * <b>description</b> :
     * <p>Calls to this API operation to install the agent are asynchronous. After you call this operation, a task_id is returned. You can use this ID to call the GetHotfixTask operation to query the task execution status.</p>
     * 
     * @param request the request parameters of UninstallHotfix  UninstallHotfixRequest
     * @return UninstallHotfixResponse
     */
    CompletableFuture<UninstallHotfixResponse> uninstallHotfix(UninstallHotfixRequest request);

    /**
     * <b>description</b> :
     * <p>After the configuration is updated, the new configuration is delivered to all resources that use this configuration.</p>
     * 
     * @param request the request parameters of UpdateAgentConfig  UpdateAgentConfigRequest
     * @return UpdateAgentConfigResponse
     */
    CompletableFuture<UpdateAgentConfigResponse> updateAgentConfig(UpdateAgentConfigRequest request);

    /**
     * <b>description</b> :
     * <p>、</p>
     * 
     * @param request the request parameters of UpdateAlertDestination  UpdateAlertDestinationRequest
     * @return UpdateAlertDestinationResponse
     */
    CompletableFuture<UpdateAlertDestinationResponse> updateAlertDestination(UpdateAlertDestinationRequest request);

    /**
     * @param request the request parameters of UpdateAlertEnabled  UpdateAlertEnabledRequest
     * @return UpdateAlertEnabledResponse
     */
    CompletableFuture<UpdateAlertEnabledResponse> updateAlertEnabled(UpdateAlertEnabledRequest request);

    /**
     * @param request the request parameters of UpdateAlertStrategy  UpdateAlertStrategyRequest
     * @return UpdateAlertStrategyResponse
     */
    CompletableFuture<UpdateAlertStrategyResponse> updateAlertStrategy(UpdateAlertStrategyRequest request);

    /**
     * @param request the request parameters of UpdateClusterAgentConfig  UpdateClusterAgentConfigRequest
     * @return UpdateClusterAgentConfigResponse
     */
    CompletableFuture<UpdateClusterAgentConfigResponse> updateClusterAgentConfig(UpdateClusterAgentConfigRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Only sessions of the current user can be modified.</li>
     * <li>You must provide a non-null value for at least one of the name and status parameters. Fields that are not provided remain unchanged.</li>
     * <li>You can modify the title when an active execution is in progress, but you cannot modify the session status.</li>
     * <li>Archiving retains the history. After a session is restored, you can continue to send messages.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateCopilotSession  UpdateCopilotSessionRequest
     * @return UpdateCopilotSessionResponse
     */
    CompletableFuture<UpdateCopilotSessionResponse> updateCopilotSession(UpdateCopilotSessionRequest request);

    /**
     * @param request the request parameters of UpdateEventsAttention  UpdateEventsAttentionRequest
     * @return UpdateEventsAttentionResponse
     */
    CompletableFuture<UpdateEventsAttentionResponse> updateEventsAttention(UpdateEventsAttentionRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Populate the parameters according to the input parameters of the general LLM service, convert them to a string, and assign the string to llmParamString.</li>
     * <li>Convert the returned string data to a dictionary before use. Refer to the return format of the general LLM service.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateFuncSwitchRecord  UpdateFuncSwitchRecordRequest
     * @return UpdateFuncSwitchRecordResponse
     */
    CompletableFuture<UpdateFuncSwitchRecordResponse> updateFuncSwitchRecord(UpdateFuncSwitchRecordRequest request);

    /**
     * @param request the request parameters of UpdateInstanceAgentConfig  UpdateInstanceAgentConfigRequest
     * @return UpdateInstanceAgentConfigResponse
     */
    CompletableFuture<UpdateInstanceAgentConfigResponse> updateInstanceAgentConfig(UpdateInstanceAgentConfigRequest request);

    /**
     * <b>description</b> :
     * <p>Calls to this API operation to update an agent are asynchronous. After you call this operation, a task_id is returned. You can use this ID to call the GetAgentTask operation to query the task execution status.</p>
     * 
     * @param request the request parameters of UpgradeAgent  UpgradeAgentRequest
     * @return UpgradeAgentResponse
     */
    CompletableFuture<UpgradeAgentResponse> upgradeAgent(UpgradeAgentRequest request);

    /**
     * @param request the request parameters of UpgradeAgentForCluster  UpgradeAgentForClusterRequest
     * @return UpgradeAgentForClusterResponse
     */
    CompletableFuture<UpgradeAgentForClusterResponse> upgradeAgentForCluster(UpgradeAgentForClusterRequest request);

    /**
     * <b>description</b> :
     * <p>This API operation updates an agent asynchronously. After you call this operation, a task_id is returned. You can use this ID to call the GetAgentTask operation to query the execution status of the task.</p>
     * 
     * @param request the request parameters of UpgradeAgentWithType  UpgradeAgentWithTypeRequest
     * @return UpgradeAgentWithTypeResponse
     */
    CompletableFuture<UpgradeAgentWithTypeResponse> upgradeAgentWithType(UpgradeAgentWithTypeRequest request);

}
