// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.cms20240330.models.*;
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
     * @param request the request parameters of ActiveContactChannel  ActiveContactChannelRequest
     * @return ActiveContactChannelResponse
     */
    CompletableFuture<ActiveContactChannelResponse> activeContactChannel(ActiveContactChannelRequest request);

    /**
     * @param request the request parameters of AddContexts  AddContextsRequest
     * @return AddContextsResponse
     */
    CompletableFuture<AddContextsResponse> addContexts(AddContextsRequest request);

    /**
     * @param request the request parameters of AddMemories  AddMemoriesRequest
     * @return AddMemoriesResponse
     */
    CompletableFuture<AddMemoriesResponse> addMemories(AddMemoriesRequest request);

    /**
     * @param request the request parameters of ApplyAlertRuleTemplate  ApplyAlertRuleTemplateRequest
     * @return ApplyAlertRuleTemplateResponse
     */
    CompletableFuture<ApplyAlertRuleTemplateResponse> applyAlertRuleTemplate(ApplyAlertRuleTemplateRequest request);

    /**
     * @param request the request parameters of ChangeResourceGroup  ChangeResourceGroupRequest
     * @return ChangeResourceGroupResponse
     */
    CompletableFuture<ChangeResourceGroupResponse> changeResourceGroup(ChangeResourceGroupRequest request);

    /**
     * @param request the request parameters of CountAlertHistoriesByFields  CountAlertHistoriesByFieldsRequest
     * @return CountAlertHistoriesByFieldsResponse
     */
    CompletableFuture<CountAlertHistoriesByFieldsResponse> countAlertHistoriesByFields(CountAlertHistoriesByFieldsRequest request);

    /**
     * @param request the request parameters of CountAlertHistoriesByTime  CountAlertHistoriesByTimeRequest
     * @return CountAlertHistoriesByTimeResponse
     */
    CompletableFuture<CountAlertHistoriesByTimeResponse> countAlertHistoriesByTime(CountAlertHistoriesByTimeRequest request);

    /**
     * @param request the request parameters of CountAlertRulesByFields  CountAlertRulesByFieldsRequest
     * @return CountAlertRulesByFieldsResponse
     */
    CompletableFuture<CountAlertRulesByFieldsResponse> countAlertRulesByFields(CountAlertRulesByFieldsRequest request);

    /**
     * @param request the request parameters of CountIntegrationEvent  CountIntegrationEventRequest
     * @return CountIntegrationEventResponse
     */
    CompletableFuture<CountIntegrationEventResponse> countIntegrationEvent(CountIntegrationEventRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a site monitoring task.</p>
     * 
     * @param request the request parameters of CreateAddonRelease  CreateAddonReleaseRequest
     * @return CreateAddonReleaseResponse
     */
    CompletableFuture<CreateAddonReleaseResponse> createAddonRelease(CreateAddonReleaseRequest request);

    /**
     * @param request the request parameters of CreateAggTaskGroup  CreateAggTaskGroupRequest
     * @return CreateAggTaskGroupResponse
     */
    CompletableFuture<CreateAggTaskGroupResponse> createAggTaskGroup(CreateAggTaskGroupRequest request);

    /**
     * @param request the request parameters of CreateAlertAction  CreateAlertActionRequest
     * @return CreateAlertActionResponse
     */
    CompletableFuture<CreateAlertActionResponse> createAlertAction(CreateAlertActionRequest request);

    /**
     * <b>description</b> :
     * <p>This operation creates an event integration.</p>
     * 
     * @param request the request parameters of CreateAlertEventIntegrationPolicy  CreateAlertEventIntegrationPolicyRequest
     * @return CreateAlertEventIntegrationPolicyResponse
     */
    CompletableFuture<CreateAlertEventIntegrationPolicyResponse> createAlertEventIntegrationPolicy(CreateAlertEventIntegrationPolicyRequest request);

    /**
     * @param request the request parameters of CreateAlertNotifyTemplate  CreateAlertNotifyTemplateRequest
     * @return CreateAlertNotifyTemplateResponse
     */
    CompletableFuture<CreateAlertNotifyTemplateResponse> createAlertNotifyTemplate(CreateAlertNotifyTemplateRequest request);

    /**
     * @param request the request parameters of CreateAlertRobot  CreateAlertRobotRequest
     * @return CreateAlertRobotResponse
     */
    CompletableFuture<CreateAlertRobotResponse> createAlertRobot(CreateAlertRobotRequest request);

    /**
     * @param request the request parameters of CreateAlertRule  CreateAlertRuleRequest
     * @return CreateAlertRuleResponse
     */
    CompletableFuture<CreateAlertRuleResponse> createAlertRule(CreateAlertRuleRequest request);

    /**
     * @param request the request parameters of CreateAlertRuleTemplate  CreateAlertRuleTemplateRequest
     * @return CreateAlertRuleTemplateResponse
     */
    CompletableFuture<CreateAlertRuleTemplateResponse> createAlertRuleTemplate(CreateAlertRuleTemplateRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a webhook notification recipient.</p>
     * 
     * @param request the request parameters of CreateAlertWebhook  CreateAlertWebhookRequest
     * @return CreateAlertWebhookResponse
     */
    CompletableFuture<CreateAlertWebhookResponse> createAlertWebhook(CreateAlertWebhookRequest request);

    /**
     * @param request the request parameters of CreateBizTrace  CreateBizTraceRequest
     * @return CreateBizTraceResponse
     */
    CompletableFuture<CreateBizTraceResponse> createBizTrace(CreateBizTraceRequest request);

    /**
     * <b>description</b> :
     * <p>Initiates a conversation.</p>
     * 
     * @param request the request parameters of CreateChat  CreateChatRequest
     * @return CreateChatResponse
     */
    CompletableFuture<CreateChatResponse> createChat(CreateChatRequest request);

    CompletableFuture<CreateChatResponse> createChatWithRequestBody(CreateChatRequest request, RequestBody requestBody);

<ReturnT> CompletableFuture<ReturnT> createChatWithAsyncResponseHandler(CreateChatRequest request, AsyncResponseHandler<CreateChatResponse, ReturnT> responseHandler);

    ResponseIterable<CreateChatResponseBody> createChatWithResponseIterable(CreateChatRequest request);

    /**
     * @param request the request parameters of CreateCloudResource  CreateCloudResourceRequest
     * @return CreateCloudResourceResponse
     */
    CompletableFuture<CreateCloudResourceResponse> createCloudResource(CreateCloudResourceRequest request);

    /**
     * @param request the request parameters of CreateContact  CreateContactRequest
     * @return CreateContactResponse
     */
    CompletableFuture<CreateContactResponse> createContact(CreateContactRequest request);

    /**
     * @param request the request parameters of CreateContactGroup  CreateContactGroupRequest
     * @return CreateContactGroupResponse
     */
    CompletableFuture<CreateContactGroupResponse> createContactGroup(CreateContactGroupRequest request);

    /**
     * @param request the request parameters of CreateContextStore  CreateContextStoreRequest
     * @return CreateContextStoreResponse
     */
    CompletableFuture<CreateContextStoreResponse> createContextStore(CreateContextStoreRequest request);

    /**
     * @param request the request parameters of CreateContextStoreAPIKey  CreateContextStoreAPIKeyRequest
     * @return CreateContextStoreAPIKeyResponse
     */
    CompletableFuture<CreateContextStoreAPIKeyResponse> createContextStoreAPIKey(CreateContextStoreAPIKeyRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a data pipeline in a specified workspace.</p>
     * 
     * @param request the request parameters of CreateDataPipeline  CreateDataPipelineRequest
     * @return CreateDataPipelineResponse
     */
    CompletableFuture<CreateDataPipelineResponse> createDataPipeline(CreateDataPipelineRequest request);

    /**
     * @param request the request parameters of CreateDataset  CreateDatasetRequest
     * @return CreateDatasetResponse
     */
    CompletableFuture<CreateDatasetResponse> createDataset(CreateDatasetRequest request);

    /**
     * <b>description</b> :
     * <p>请通过目标地域的服务访问端点或 SDK 地域配置指定请求地域。服务端从请求上下文读取地域，不通过本接口请求体中的 RegionId 指定。投递功能的地域支持范围由服务端地域配置控制。</p>
     * 
     * @param request the request parameters of CreateDeliveryTask  CreateDeliveryTaskRequest
     * @return CreateDeliveryTaskResponse
     */
    CompletableFuture<CreateDeliveryTaskResponse> createDeliveryTask(CreateDeliveryTaskRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a digital employee.</p>
     * 
     * @param request the request parameters of CreateDigitalEmployee  CreateDigitalEmployeeRequest
     * @return CreateDigitalEmployeeResponse
     */
    CompletableFuture<CreateDigitalEmployeeResponse> createDigitalEmployee(CreateDigitalEmployeeRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a skill.</p>
     * 
     * @param request the request parameters of CreateDigitalEmployeeSkill  CreateDigitalEmployeeSkillRequest
     * @return CreateDigitalEmployeeSkillResponse
     */
    CompletableFuture<CreateDigitalEmployeeSkillResponse> createDigitalEmployeeSkill(CreateDigitalEmployeeSkillRequest request);

    /**
     * @param request the request parameters of CreateEntityStore  CreateEntityStoreRequest
     * @return CreateEntityStoreResponse
     */
    CompletableFuture<CreateEntityStoreResponse> createEntityStore(CreateEntityStoreRequest request);

    /**
     * @param request the request parameters of CreateEscalationPolicy  CreateEscalationPolicyRequest
     * @return CreateEscalationPolicyResponse
     */
    CompletableFuture<CreateEscalationPolicyResponse> createEscalationPolicy(CreateEscalationPolicyRequest request);

    /**
     * @param request the request parameters of CreateEvaluationTask  CreateEvaluationTaskRequest
     * @return CreateEvaluationTaskResponse
     */
    CompletableFuture<CreateEvaluationTaskResponse> createEvaluationTask(CreateEvaluationTaskRequest request);

    /**
     * <b>description</b> :
     * <p>Creates an event integration.</p>
     * 
     * @param request the request parameters of CreateIntegrationPolicy  CreateIntegrationPolicyRequest
     * @return CreateIntegrationPolicyResponse
     */
    CompletableFuture<CreateIntegrationPolicyResponse> createIntegrationPolicy(CreateIntegrationPolicyRequest request);

    /**
     * <b>description</b> :
     * <p>A workspace can retain up to 10 valid collection credentials at the same time. When you use this feature for the first time, if no credentials have been registered in the workspace, create system_initial first. If the initial credential has been deleted, you can still create credentials with other names.
     * Only the request ID is returned after the credential is created. Call GetLicenseKey to obtain the credential value. If the request times out, call ListLicenseKeys to verify the creation result and avoid duplicate creation.</p>
     * 
     * @param request the request parameters of CreateLicenseKey  CreateLicenseKeyRequest
     * @return CreateLicenseKeyResponse
     */
    CompletableFuture<CreateLicenseKeyResponse> createLicenseKey(CreateLicenseKeyRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a silence policy in a specified workspace. A silence policy filters events by using filterSetting. When the policy is enabled and the current time hits the configured effective period rules, the hit events do not trigger subscribe notifications, direct notifications, or global subscribe notifications, but the events are still stored normally.
     * When you create a silence policy, maintainWindowName and filterSetting are required, and filterSetting must contain at least one condition. You can choose not to configure any effective period. In this case, the policy does not hit any events. If you configure effective, you must also configure at least one of startTime, endTime, or effectTimeRange. Otherwise, the validation failed. If the policy name already exists in the same workspace, InvalidParameterValue is returned. After the policy is created, the silence policy ID is returned.</p>
     * 
     * @param request the request parameters of CreateMaintainWindow  CreateMaintainWindowRequest
     * @return CreateMaintainWindowResponse
     */
    CompletableFuture<CreateMaintainWindowResponse> createMaintainWindow(CreateMaintainWindowRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a managed OpenTelemetry Collector in a specified workspace, and configures the runtime version, native YAML, customer VPC private endpoint, and optional self-monitoring delivery.</p>
     * 
     * @param request the request parameters of CreateManagedCollector  CreateManagedCollectorRequest
     * @return CreateManagedCollectorResponse
     */
    CompletableFuture<CreateManagedCollectorResponse> createManagedCollector(CreateManagedCollectorRequest request);

    /**
     * @param request the request parameters of CreateMemoryStore  CreateMemoryStoreRequest
     * @return CreateMemoryStoreResponse
     */
    CompletableFuture<CreateMemoryStoreResponse> createMemoryStore(CreateMemoryStoreRequest request);

    /**
     * @param request the request parameters of CreateMission  CreateMissionRequest
     * @return CreateMissionResponse
     */
    CompletableFuture<CreateMissionResponse> createMission(CreateMissionRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a notification policy in a specified workspace. In the NotifyPolicyConfig request body, notifyStrategy is required, while subscription and responsePlan are optional. Upon successful creation, the generated policy UUID and complete policy details are returned. If a duplicate Policy Name exists in the same workspace, ConflictName is returned.</p>
     * 
     * @param request the request parameters of CreateNotifyPolicy  CreateNotifyPolicyRequest
     * @return CreateNotifyPolicyResponse
     */
    CompletableFuture<CreateNotifyPolicyResponse> createNotifyPolicy(CreateNotifyPolicyRequest request);

    /**
     * @param request the request parameters of CreateNotifyStrategy  CreateNotifyStrategyRequest
     * @return CreateNotifyStrategyResponse
     */
    CompletableFuture<CreateNotifyStrategyResponse> createNotifyStrategy(CreateNotifyStrategyRequest request);

    /**
     * <b>description</b> :
     * <p>Creates an on-call schedule.</p>
     * 
     * @param request the request parameters of CreateOncallSchedule  CreateOncallScheduleRequest
     * @return CreateOncallScheduleResponse
     */
    CompletableFuture<CreateOncallScheduleResponse> createOncallSchedule(CreateOncallScheduleRequest request);

    /**
     * @param request the request parameters of CreatePipeline  CreatePipelineRequest
     * @return CreatePipelineResponse
     */
    CompletableFuture<CreatePipelineResponse> createPipeline(CreatePipelineRequest request);

    /**
     * @param request the request parameters of CreatePrometheusInstance  CreatePrometheusInstanceRequest
     * @return CreatePrometheusInstanceResponse
     */
    CompletableFuture<CreatePrometheusInstanceResponse> createPrometheusInstance(CreatePrometheusInstanceRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a site monitoring task.</p>
     * 
     * @param request the request parameters of CreatePrometheusView  CreatePrometheusViewRequest
     * @return CreatePrometheusViewResponse
     */
    CompletableFuture<CreatePrometheusViewResponse> createPrometheusView(CreatePrometheusViewRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a virtual instance for Prometheus monitoring.</p>
     * 
     * @param request the request parameters of CreatePrometheusVirtualInstance  CreatePrometheusVirtualInstanceRequest
     * @return CreatePrometheusVirtualInstanceResponse
     */
    CompletableFuture<CreatePrometheusVirtualInstanceResponse> createPrometheusVirtualInstance(CreatePrometheusVirtualInstanceRequest request);

    /**
     * @param request the request parameters of CreateRcaTask  CreateRcaTaskRequest
     * @return CreateRcaTaskResponse
     */
    CompletableFuture<CreateRcaTaskResponse> createRcaTask(CreateRcaTaskRequest request);

    /**
     * @param request the request parameters of CreateService  CreateServiceRequest
     * @return CreateServiceResponse
     */
    CompletableFuture<CreateServiceResponse> createService(CreateServiceRequest request);

    /**
     * @param request the request parameters of CreateServiceObservability  CreateServiceObservabilityRequest
     * @return CreateServiceObservabilityResponse
     */
    CompletableFuture<CreateServiceObservabilityResponse> createServiceObservability(CreateServiceObservabilityRequest request);

    /**
     * @param request the request parameters of CreateServiceRecord  CreateServiceRecordRequest
     * @return CreateServiceRecordResponse
     */
    CompletableFuture<CreateServiceRecordResponse> createServiceRecord(CreateServiceRecordRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a service task for an application in a specified workspace.
     * Common use cases:</p>
     * <ul>
     * <li>heapdump: Triggers a JVM heap dump.</li>
     * <li>LiveDebug Probe: Dynamically instruments target methods (logs, snapshots, metrics, spans, etc.).</li>
     * <li>LiveDebug Command: Performs one-time proactive inspections (OGNL, decompilation, thread/memory information, etc.).</li>
     * <li>LiveDebug Code Replace: Hot-swaps code.
     * After the task is created, a taskId is returned. You can use GetServiceTask, ListServiceTask, or DeleteServiceTask to manage the task. After a LiveDebug task is created, the configuration is synchronized to ConfigServer.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateServiceTask  CreateServiceTaskRequest
     * @return CreateServiceTaskResponse
     */
    CompletableFuture<CreateServiceTaskResponse> createServiceTask(CreateServiceTaskRequest request);

    /**
     * @param request the request parameters of CreateSiteMonitor  CreateSiteMonitorRequest
     * @return CreateSiteMonitorResponse
     */
    CompletableFuture<CreateSiteMonitorResponse> createSiteMonitor(CreateSiteMonitorRequest request);

    /**
     * @param request the request parameters of CreateSubscription  CreateSubscriptionRequest
     * @return CreateSubscriptionResponse
     */
    CompletableFuture<CreateSubscriptionResponse> createSubscription(CreateSubscriptionRequest request);

    /**
     * @param request the request parameters of CreateSubscriptionAndNotifyStrategy  CreateSubscriptionAndNotifyStrategyRequest
     * @return CreateSubscriptionAndNotifyStrategyResponse
     */
    CompletableFuture<CreateSubscriptionAndNotifyStrategyResponse> createSubscriptionAndNotifyStrategy(CreateSubscriptionAndNotifyStrategyRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a session.</p>
     * 
     * @param request the request parameters of CreateThread  CreateThreadRequest
     * @return CreateThreadResponse
     */
    CompletableFuture<CreateThreadResponse> createThread(CreateThreadRequest request);

    /**
     * @param request the request parameters of CreateTicket  CreateTicketRequest
     * @return CreateTicketResponse
     */
    CompletableFuture<CreateTicketResponse> createTicket(CreateTicketRequest request);

    /**
     * @param request the request parameters of CreateTransformer  CreateTransformerRequest
     * @return CreateTransformerResponse
     */
    CompletableFuture<CreateTransformerResponse> createTransformer(CreateTransformerRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a Umodel configuration in a specified workspace.</p>
     * 
     * @param request the request parameters of CreateUmodel  CreateUmodelRequest
     * @return CreateUmodelResponse
     */
    CompletableFuture<CreateUmodelResponse> createUmodel(CreateUmodelRequest request);

    /**
     * <b>description</b> :
     * <p>First, call ListIntegrationPolicies to query existing integration policies and obtain the <code>policyId</code>. Then, call ListAddonReleases to query the component integration records under the policy and obtain the <code>addonReleaseName</code>. Finally, call this operation to delete the corresponding record. If no integration policy exists, call CreateIntegrationPolicy to create one first.</p>
     * 
     * @param request the request parameters of DeleteAddonRelease  DeleteAddonReleaseRequest
     * @return DeleteAddonReleaseResponse
     */
    CompletableFuture<DeleteAddonReleaseResponse> deleteAddonRelease(DeleteAddonReleaseRequest request);

    /**
     * @param request the request parameters of DeleteAggTaskGroup  DeleteAggTaskGroupRequest
     * @return DeleteAggTaskGroupResponse
     */
    CompletableFuture<DeleteAggTaskGroupResponse> deleteAggTaskGroup(DeleteAggTaskGroupRequest request);

    /**
     * @param request the request parameters of DeleteAlertActions  DeleteAlertActionsRequest
     * @return DeleteAlertActionsResponse
     */
    CompletableFuture<DeleteAlertActionsResponse> deleteAlertActions(DeleteAlertActionsRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes an integration based on the specified integration ID.</p>
     * 
     * @param request the request parameters of DeleteAlertEventIntegrationPolicy  DeleteAlertEventIntegrationPolicyRequest
     * @return DeleteAlertEventIntegrationPolicyResponse
     */
    CompletableFuture<DeleteAlertEventIntegrationPolicyResponse> deleteAlertEventIntegrationPolicy(DeleteAlertEventIntegrationPolicyRequest request);

    /**
     * @param request the request parameters of DeleteAlertNotifyTemplates  DeleteAlertNotifyTemplatesRequest
     * @return DeleteAlertNotifyTemplatesResponse
     */
    CompletableFuture<DeleteAlertNotifyTemplatesResponse> deleteAlertNotifyTemplates(DeleteAlertNotifyTemplatesRequest request);

    /**
     * @param request the request parameters of DeleteAlertRobots  DeleteAlertRobotsRequest
     * @return DeleteAlertRobotsResponse
     */
    CompletableFuture<DeleteAlertRobotsResponse> deleteAlertRobots(DeleteAlertRobotsRequest request);

    /**
     * @param request the request parameters of DeleteAlertRuleTemplate  DeleteAlertRuleTemplateRequest
     * @return DeleteAlertRuleTemplateResponse
     */
    CompletableFuture<DeleteAlertRuleTemplateResponse> deleteAlertRuleTemplate(DeleteAlertRuleTemplateRequest request);

    /**
     * @param request the request parameters of DeleteAlertRules  DeleteAlertRulesRequest
     * @return DeleteAlertRulesResponse
     */
    CompletableFuture<DeleteAlertRulesResponse> deleteAlertRules(DeleteAlertRulesRequest request);

    /**
     * @param request the request parameters of DeleteAlertWebhooks  DeleteAlertWebhooksRequest
     * @return DeleteAlertWebhooksResponse
     */
    CompletableFuture<DeleteAlertWebhooksResponse> deleteAlertWebhooks(DeleteAlertWebhooksRequest request);

    /**
     * @param request the request parameters of DeleteBizTrace  DeleteBizTraceRequest
     * @return DeleteBizTraceResponse
     */
    CompletableFuture<DeleteBizTraceResponse> deleteBizTrace(DeleteBizTraceRequest request);

    /**
     * @param request the request parameters of DeleteCloudResource  DeleteCloudResourceRequest
     * @return DeleteCloudResourceResponse
     */
    CompletableFuture<DeleteCloudResourceResponse> deleteCloudResource(DeleteCloudResourceRequest request);

    /**
     * @param request the request parameters of DeleteContactGroups  DeleteContactGroupsRequest
     * @return DeleteContactGroupsResponse
     */
    CompletableFuture<DeleteContactGroupsResponse> deleteContactGroups(DeleteContactGroupsRequest request);

    /**
     * @param request the request parameters of DeleteContacts  DeleteContactsRequest
     * @return DeleteContactsResponse
     */
    CompletableFuture<DeleteContactsResponse> deleteContacts(DeleteContactsRequest request);

    /**
     * @param request the request parameters of DeleteContext  DeleteContextRequest
     * @return DeleteContextResponse
     */
    CompletableFuture<DeleteContextResponse> deleteContext(DeleteContextRequest request);

    /**
     * @param request the request parameters of DeleteContextStore  DeleteContextStoreRequest
     * @return DeleteContextStoreResponse
     */
    CompletableFuture<DeleteContextStoreResponse> deleteContextStore(DeleteContextStoreRequest request);

    /**
     * @param request the request parameters of DeleteContextStoreAPIKey  DeleteContextStoreAPIKeyRequest
     * @return DeleteContextStoreAPIKeyResponse
     */
    CompletableFuture<DeleteContextStoreAPIKeyResponse> deleteContextStoreAPIKey(DeleteContextStoreAPIKeyRequest request);

    /**
     * @param request the request parameters of DeleteContexts  DeleteContextsRequest
     * @return DeleteContextsResponse
     */
    CompletableFuture<DeleteContextsResponse> deleteContexts(DeleteContextsRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a data pipeline in a specified workspace.</p>
     * 
     * @param request the request parameters of DeleteDataPipeline  DeleteDataPipelineRequest
     * @return DeleteDataPipelineResponse
     */
    CompletableFuture<DeleteDataPipelineResponse> deleteDataPipeline(DeleteDataPipelineRequest request);

    /**
     * @param request the request parameters of DeleteDataset  DeleteDatasetRequest
     * @return DeleteDatasetResponse
     */
    CompletableFuture<DeleteDatasetResponse> deleteDataset(DeleteDatasetRequest request);

    /**
     * @param request the request parameters of DeleteDeliveryTask  DeleteDeliveryTaskRequest
     * @return DeleteDeliveryTaskResponse
     */
    CompletableFuture<DeleteDeliveryTaskResponse> deleteDeliveryTask(DeleteDeliveryTaskRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a digital employee.</p>
     * 
     * @param request the request parameters of DeleteDigitalEmployee  DeleteDigitalEmployeeRequest
     * @return DeleteDigitalEmployeeResponse
     */
    CompletableFuture<DeleteDigitalEmployeeResponse> deleteDigitalEmployee(DeleteDigitalEmployeeRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a skill.</p>
     * 
     * @param request the request parameters of DeleteDigitalEmployeeSkill  DeleteDigitalEmployeeSkillRequest
     * @return DeleteDigitalEmployeeSkillResponse
     */
    CompletableFuture<DeleteDigitalEmployeeSkillResponse> deleteDigitalEmployeeSkill(DeleteDigitalEmployeeSkillRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes an architecture document by cognitive dimension and document name, and refreshes the profile summary for the dimension.</p>
     * 
     * @param request the request parameters of DeleteEntityPortrait  DeleteEntityPortraitRequest
     * @return DeleteEntityPortraitResponse
     */
    CompletableFuture<DeleteEntityPortraitResponse> deleteEntityPortrait(DeleteEntityPortraitRequest request);

    /**
     * @param request the request parameters of DeleteEntityStore  DeleteEntityStoreRequest
     * @return DeleteEntityStoreResponse
     */
    CompletableFuture<DeleteEntityStoreResponse> deleteEntityStore(DeleteEntityStoreRequest request);

    /**
     * @param request the request parameters of DeleteEscalationPolicy  DeleteEscalationPolicyRequest
     * @return DeleteEscalationPolicyResponse
     */
    CompletableFuture<DeleteEscalationPolicyResponse> deleteEscalationPolicy(DeleteEscalationPolicyRequest request);

    /**
     * @param request the request parameters of DeleteEvaluationTask  DeleteEvaluationTaskRequest
     * @return DeleteEvaluationTaskResponse
     */
    CompletableFuture<DeleteEvaluationTaskResponse> deleteEvaluationTask(DeleteEvaluationTaskRequest request);

    /**
     * @param request the request parameters of DeleteIntegrationPolicy  DeleteIntegrationPolicyRequest
     * @return DeleteIntegrationPolicyResponse
     */
    CompletableFuture<DeleteIntegrationPolicyResponse> deleteIntegrationPolicy(DeleteIntegrationPolicyRequest request);

    /**
     * <b>description</b> :
     * <p><em>Before deleting the credential, switch all collection agents that use this credential to another valid credential and confirm that data reporting is normal.</em>* After the deletion takes effect, collection agents that use the original credential will fail authentication.
     * A workspace must retain at least one valid credential. If the default credential is deleted, the system sets the earliest created credential among the remaining valid credentials as the default credential. You can call <code>ListLicenseKeys</code> to check the <code>isDefault</code> field.</p>
     * 
     * @param request the request parameters of DeleteLicenseKey  DeleteLicenseKeyRequest
     * @return DeleteLicenseKeyResponse
     */
    CompletableFuture<DeleteLicenseKeyResponse> deleteLicenseKey(DeleteLicenseKeyRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a specified silence policy. After the deletion succeeds, the service refreshes the runtime cache through asynchronous messages. Therefore, events may still be processed according to the pre-deletion policy for a short period. If the specified silence policy does not exist, ResourceNotFound is returned.</p>
     * 
     * @param request the request parameters of DeleteMaintainWindow  DeleteMaintainWindowRequest
     * @return DeleteMaintainWindowResponse
     */
    CompletableFuture<DeleteMaintainWindowResponse> deleteMaintainWindow(DeleteMaintainWindowRequest request);

    /**
     * <b>description</b> :
     * <p>Accepts the deletion request for a specified managed Collector and asynchronously cleans up the workloads and private network ingress of the instance.</p>
     * 
     * @param request the request parameters of DeleteManagedCollector  DeleteManagedCollectorRequest
     * @return DeleteManagedCollectorResponse
     */
    CompletableFuture<DeleteManagedCollectorResponse> deleteManagedCollector(DeleteManagedCollectorRequest request);

    /**
     * @param request the request parameters of DeleteMemories  DeleteMemoriesRequest
     * @return DeleteMemoriesResponse
     */
    CompletableFuture<DeleteMemoriesResponse> deleteMemories(DeleteMemoriesRequest request);

    /**
     * @param request the request parameters of DeleteMemory  DeleteMemoryRequest
     * @return DeleteMemoryResponse
     */
    CompletableFuture<DeleteMemoryResponse> deleteMemory(DeleteMemoryRequest request);

    /**
     * @param request the request parameters of DeleteMemoryStore  DeleteMemoryStoreRequest
     * @return DeleteMemoryStoreResponse
     */
    CompletableFuture<DeleteMemoryStoreResponse> deleteMemoryStore(DeleteMemoryStoreRequest request);

    /**
     * @param request the request parameters of DeleteMission  DeleteMissionRequest
     * @return DeleteMissionResponse
     */
    CompletableFuture<DeleteMissionResponse> deleteMission(DeleteMissionRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a notification policy by specifying the workspace and UUID. Returns a success flag to indicate the deletion result and the UUID of the deleted policy.</p>
     * 
     * @param request the request parameters of DeleteNotifyPolicy  DeleteNotifyPolicyRequest
     * @return DeleteNotifyPolicyResponse
     */
    CompletableFuture<DeleteNotifyPolicyResponse> deleteNotifyPolicy(DeleteNotifyPolicyRequest request);

    /**
     * @param request the request parameters of DeleteNotifyStrategy  DeleteNotifyStrategyRequest
     * @return DeleteNotifyStrategyResponse
     */
    CompletableFuture<DeleteNotifyStrategyResponse> deleteNotifyStrategy(DeleteNotifyStrategyRequest request);

    /**
     * <b>description</b> :
     * <p>Creates an on-call schedule.</p>
     * 
     * @param request the request parameters of DeleteOncallSchedules  DeleteOncallSchedulesRequest
     * @return DeleteOncallSchedulesResponse
     */
    CompletableFuture<DeleteOncallSchedulesResponse> deleteOncallSchedules(DeleteOncallSchedulesRequest request);

    /**
     * @param request the request parameters of DeletePipeline  DeletePipelineRequest
     * @return DeletePipelineResponse
     */
    CompletableFuture<DeletePipelineResponse> deletePipeline(DeletePipelineRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a Prometheus instance.</p>
     * 
     * @param request the request parameters of DeletePrometheusInstance  DeletePrometheusInstanceRequest
     * @return DeletePrometheusInstanceResponse
     */
    CompletableFuture<DeletePrometheusInstanceResponse> deletePrometheusInstance(DeletePrometheusInstanceRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a Prometheus view instance.</p>
     * 
     * @param request the request parameters of DeletePrometheusView  DeletePrometheusViewRequest
     * @return DeletePrometheusViewResponse
     */
    CompletableFuture<DeletePrometheusViewResponse> deletePrometheusView(DeletePrometheusViewRequest request);

    /**
     * @param request the request parameters of DeletePrometheusVirtualInstance  DeletePrometheusVirtualInstanceRequest
     * @return DeletePrometheusVirtualInstanceResponse
     */
    CompletableFuture<DeletePrometheusVirtualInstanceResponse> deletePrometheusVirtualInstance(DeletePrometheusVirtualInstanceRequest request);

    /**
     * @param request the request parameters of DeleteRumSymbolFiles  DeleteRumSymbolFilesRequest
     * @return DeleteRumSymbolFilesResponse
     */
    CompletableFuture<DeleteRumSymbolFilesResponse> deleteRumSymbolFiles(DeleteRumSymbolFilesRequest request);

    /**
     * @param request the request parameters of DeleteService  DeleteServiceRequest
     * @return DeleteServiceResponse
     */
    CompletableFuture<DeleteServiceResponse> deleteService(DeleteServiceRequest request);

    /**
     * @param request the request parameters of DeleteServiceObservability  DeleteServiceObservabilityRequest
     * @return DeleteServiceObservabilityResponse
     */
    CompletableFuture<DeleteServiceObservabilityResponse> deleteServiceObservability(DeleteServiceObservabilityRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes an existing service association entry.</p>
     * 
     * @param request the request parameters of DeleteServiceRecord  DeleteServiceRecordRequest
     * @return DeleteServiceRecordResponse
     */
    CompletableFuture<DeleteServiceRecordResponse> deleteServiceRecord(DeleteServiceRecordRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a specified service task by task ID.
     * heapdump: also deletes the corresponding heap dump record.
     * LiveDebug: synchronously updates the live_debug aggregation configuration on ConfigServer after the task record is deleted.</p>
     * 
     * @param request the request parameters of DeleteServiceTask  DeleteServiceTaskRequest
     * @return DeleteServiceTaskResponse
     */
    CompletableFuture<DeleteServiceTaskResponse> deleteServiceTask(DeleteServiceTaskRequest request);

    /**
     * @param request the request parameters of DeleteSiteMonitor  DeleteSiteMonitorRequest
     * @return DeleteSiteMonitorResponse
     */
    CompletableFuture<DeleteSiteMonitorResponse> deleteSiteMonitor(DeleteSiteMonitorRequest request);

    /**
     * @param request the request parameters of DeleteSubscription  DeleteSubscriptionRequest
     * @return DeleteSubscriptionResponse
     */
    CompletableFuture<DeleteSubscriptionResponse> deleteSubscription(DeleteSubscriptionRequest request);

    /**
     * @param request the request parameters of DeleteSubscriptionAndNotifyStrategy  DeleteSubscriptionAndNotifyStrategyRequest
     * @return DeleteSubscriptionAndNotifyStrategyResponse
     */
    CompletableFuture<DeleteSubscriptionAndNotifyStrategyResponse> deleteSubscriptionAndNotifyStrategy(DeleteSubscriptionAndNotifyStrategyRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a session.</p>
     * 
     * @param request the request parameters of DeleteThread  DeleteThreadRequest
     * @return DeleteThreadResponse
     */
    CompletableFuture<DeleteThreadResponse> deleteThread(DeleteThreadRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes an event processing flow by ID.</p>
     * 
     * @param request the request parameters of DeleteTransformer  DeleteTransformerRequest
     * @return DeleteTransformerResponse
     */
    CompletableFuture<DeleteTransformerResponse> deleteTransformer(DeleteTransformerRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a Umodel from a specified workspace.</p>
     * 
     * @param request the request parameters of DeleteUmodel  DeleteUmodelRequest
     * @return DeleteUmodelResponse
     */
    CompletableFuture<DeleteUmodelResponse> deleteUmodel(DeleteUmodelRequest request);

    /**
     * @param request the request parameters of DeleteUmodelCommonSchemaRef  DeleteUmodelCommonSchemaRefRequest
     * @return DeleteUmodelCommonSchemaRefResponse
     */
    CompletableFuture<DeleteUmodelCommonSchemaRefResponse> deleteUmodelCommonSchemaRef(DeleteUmodelCommonSchemaRefRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes Umodel data in a specified workspace.</p>
     * 
     * @param request the request parameters of DeleteUmodelData  DeleteUmodelDataRequest
     * @return DeleteUmodelDataResponse
     */
    CompletableFuture<DeleteUmodelDataResponse> deleteUmodelData(DeleteUmodelDataRequest request);

    /**
     * @param request the request parameters of DeleteWorkspace  DeleteWorkspaceRequest
     * @return DeleteWorkspaceResponse
     */
    CompletableFuture<DeleteWorkspaceResponse> deleteWorkspace(DeleteWorkspaceRequest request);

    /**
     * @param request the request parameters of DescribeIntranetRegions  DescribeIntranetRegionsRequest
     * @return DescribeIntranetRegionsResponse
     */
    CompletableFuture<DescribeIntranetRegionsResponse> describeIntranetRegions(DescribeIntranetRegionsRequest request);

    /**
     * @param request the request parameters of DescribeMetricDataForAlertPreview  DescribeMetricDataForAlertPreviewRequest
     * @return DescribeMetricDataForAlertPreviewResponse
     */
    CompletableFuture<DescribeMetricDataForAlertPreviewResponse> describeMetricDataForAlertPreview(DescribeMetricDataForAlertPreviewRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the details of monitoring metrics metadata in CloudMonitor.</p>
     * 
     * @param request the request parameters of DescribeMetricMetaList  DescribeMetricMetaListRequest
     * @return DescribeMetricMetaListResponse
     */
    CompletableFuture<DescribeMetricMetaListResponse> describeMetricMetaList(DescribeMetricMetaListRequest request);

    /**
     * @param request the request parameters of DescribeNotificationTargets  DescribeNotificationTargetsRequest
     * @return DescribeNotificationTargetsResponse
     */
    CompletableFuture<DescribeNotificationTargetsResponse> describeNotificationTargets(DescribeNotificationTargetsRequest request);

    /**
     * @param request the request parameters of DescribeProductMeta  DescribeProductMetaRequest
     * @return DescribeProductMetaResponse
     */
    CompletableFuture<DescribeProductMetaResponse> describeProductMeta(DescribeProductMetaRequest request);

    /**
     * @param request the request parameters of DescribeRegions  DescribeRegionsRequest
     * @return DescribeRegionsResponse
     */
    CompletableFuture<DescribeRegionsResponse> describeRegions(DescribeRegionsRequest request);

    /**
     * @param request the request parameters of DescribeSecurityGroupForIntranetSynthetic  DescribeSecurityGroupForIntranetSyntheticRequest
     * @return DescribeSecurityGroupForIntranetSyntheticResponse
     */
    CompletableFuture<DescribeSecurityGroupForIntranetSyntheticResponse> describeSecurityGroupForIntranetSynthetic(DescribeSecurityGroupForIntranetSyntheticRequest request);

    /**
     * @param request the request parameters of DescribeVpcForIntranetSynthetic  DescribeVpcForIntranetSyntheticRequest
     * @return DescribeVpcForIntranetSyntheticResponse
     */
    CompletableFuture<DescribeVpcForIntranetSyntheticResponse> describeVpcForIntranetSynthetic(DescribeVpcForIntranetSyntheticRequest request);

    /**
     * @param request the request parameters of DescribeVswitchForIntranetSynthetic  DescribeVswitchForIntranetSyntheticRequest
     * @return DescribeVswitchForIntranetSyntheticResponse
     */
    CompletableFuture<DescribeVswitchForIntranetSyntheticResponse> describeVswitchForIntranetSynthetic(DescribeVswitchForIntranetSyntheticRequest request);

    /**
     * <b>description</b> :
     * <p>Pauses the integration feature based on the specified integration UUID.</p>
     * 
     * @param request the request parameters of DisableAlertEventIntegrationPolicy  DisableAlertEventIntegrationPolicyRequest
     * @return DisableAlertEventIntegrationPolicyResponse
     */
    CompletableFuture<DisableAlertEventIntegrationPolicyResponse> disableAlertEventIntegrationPolicy(DisableAlertEventIntegrationPolicyRequest request);

    /**
     * @param request the request parameters of DisableAlertRules  DisableAlertRulesRequest
     * @return DisableAlertRulesResponse
     */
    CompletableFuture<DisableAlertRulesResponse> disableAlertRules(DisableAlertRulesRequest request);

    /**
     * @param request the request parameters of DisableEscalationPolicy  DisableEscalationPolicyRequest
     * @return DisableEscalationPolicyResponse
     */
    CompletableFuture<DisableEscalationPolicyResponse> disableEscalationPolicy(DisableEscalationPolicyRequest request);

    /**
     * <b>description</b> :
     * <p>Pauses a specified silence policy. After the pause succeeds, the service refreshes the runtime cache through asynchronous messages. After the refresh is complete, the policy no longer participates in event silencing evaluation, but events may still be processed based on the pre-pause state for a short period. If the specified silence policy does not exist, ResourceNotFound is returned.</p>
     * 
     * @param request the request parameters of DisableMaintainWindow  DisableMaintainWindowRequest
     * @return DisableMaintainWindowResponse
     */
    CompletableFuture<DisableMaintainWindowResponse> disableMaintainWindow(DisableMaintainWindowRequest request);

    /**
     * <b>description</b> :
     * <p>Disables a notification policy by specifying the workspace and UUID path parameters. Returns the success status and the UUID of the policy.</p>
     * 
     * @param request the request parameters of DisableNotifyPolicy  DisableNotifyPolicyRequest
     * @return DisableNotifyPolicyResponse
     */
    CompletableFuture<DisableNotifyPolicyResponse> disableNotifyPolicy(DisableNotifyPolicyRequest request);

    /**
     * @param request the request parameters of DisableNotifyStrategy  DisableNotifyStrategyRequest
     * @return DisableNotifyStrategyResponse
     */
    CompletableFuture<DisableNotifyStrategyResponse> disableNotifyStrategy(DisableNotifyStrategyRequest request);

    /**
     * @param request the request parameters of DisableSiteMonitor  DisableSiteMonitorRequest
     * @return DisableSiteMonitorResponse
     */
    CompletableFuture<DisableSiteMonitorResponse> disableSiteMonitor(DisableSiteMonitorRequest request);

    /**
     * @param request the request parameters of DisableSubscription  DisableSubscriptionRequest
     * @return DisableSubscriptionResponse
     */
    CompletableFuture<DisableSubscriptionResponse> disableSubscription(DisableSubscriptionRequest request);

    /**
     * @param request the request parameters of DisableSubscriptionAndNotifyStrategy  DisableSubscriptionAndNotifyStrategyRequest
     * @return DisableSubscriptionAndNotifyStrategyResponse
     */
    CompletableFuture<DisableSubscriptionAndNotifyStrategyResponse> disableSubscriptionAndNotifyStrategy(DisableSubscriptionAndNotifyStrategyRequest request);

    /**
     * @param request the request parameters of DisableTransformer  DisableTransformerRequest
     * @return DisableTransformerResponse
     */
    CompletableFuture<DisableTransformerResponse> disableTransformer(DisableTransformerRequest request);

    /**
     * <b>description</b> :
     * <p>Starts an integration based on the specified ID.</p>
     * 
     * @param request the request parameters of EnableAlertEventIntegrationPolicy  EnableAlertEventIntegrationPolicyRequest
     * @return EnableAlertEventIntegrationPolicyResponse
     */
    CompletableFuture<EnableAlertEventIntegrationPolicyResponse> enableAlertEventIntegrationPolicy(EnableAlertEventIntegrationPolicyRequest request);

    /**
     * @param request the request parameters of EnableAlertRules  EnableAlertRulesRequest
     * @return EnableAlertRulesResponse
     */
    CompletableFuture<EnableAlertRulesResponse> enableAlertRules(EnableAlertRulesRequest request);

    /**
     * @param request the request parameters of EnableEscalationPolicy  EnableEscalationPolicyRequest
     * @return EnableEscalationPolicyResponse
     */
    CompletableFuture<EnableEscalationPolicyResponse> enableEscalationPolicy(EnableEscalationPolicyRequest request);

    /**
     * <b>description</b> :
     * <p>Enables a specified silence policy. After the policy is enabled, the service refreshes the runtime cache through asynchronous messages. After the refresh is complete, events that hit the filter conditions of the policy and fall within the effective period do not trigger notifications. However, events may still be processed based on the pre-enablement state for a short period. If the specified silence policy does not exist, ResourceNotFound is returned.</p>
     * 
     * @param request the request parameters of EnableMaintainWindow  EnableMaintainWindowRequest
     * @return EnableMaintainWindowResponse
     */
    CompletableFuture<EnableMaintainWindowResponse> enableMaintainWindow(EnableMaintainWindowRequest request);

    /**
     * <b>description</b> :
     * <p>Enables a notification policy by specifying the workspace and UUID as path parameters. Returns the success status and the UUID of the policy.</p>
     * 
     * @param request the request parameters of EnableNotifyPolicy  EnableNotifyPolicyRequest
     * @return EnableNotifyPolicyResponse
     */
    CompletableFuture<EnableNotifyPolicyResponse> enableNotifyPolicy(EnableNotifyPolicyRequest request);

    /**
     * @param request the request parameters of EnableNotifyStrategy  EnableNotifyStrategyRequest
     * @return EnableNotifyStrategyResponse
     */
    CompletableFuture<EnableNotifyStrategyResponse> enableNotifyStrategy(EnableNotifyStrategyRequest request);

    /**
     * @param request the request parameters of EnableSiteMonitor  EnableSiteMonitorRequest
     * @return EnableSiteMonitorResponse
     */
    CompletableFuture<EnableSiteMonitorResponse> enableSiteMonitor(EnableSiteMonitorRequest request);

    /**
     * @param request the request parameters of EnableSubscription  EnableSubscriptionRequest
     * @return EnableSubscriptionResponse
     */
    CompletableFuture<EnableSubscriptionResponse> enableSubscription(EnableSubscriptionRequest request);

    /**
     * @param request the request parameters of EnableSubscriptionAndNotifyStrategy  EnableSubscriptionAndNotifyStrategyRequest
     * @return EnableSubscriptionAndNotifyStrategyResponse
     */
    CompletableFuture<EnableSubscriptionAndNotifyStrategyResponse> enableSubscriptionAndNotifyStrategy(EnableSubscriptionAndNotifyStrategyRequest request);

    /**
     * @param request the request parameters of EnqueueCustomEvent  EnqueueCustomEventRequest
     * @return EnqueueCustomEventResponse
     */
    CompletableFuture<EnqueueCustomEventResponse> enqueueCustomEvent(EnqueueCustomEventRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves or creates a shared Prometheus instance for a workspace. If the instance does not exist, it is created. If it already exists, the existing instance is returned. Currently, only shareScope=Workspace is supported. A workspace corresponds to only one shared instance in the requested region, and the instance name is generated by the server. The caller identity is the user. If the workspace does not exist, a 404 error is returned.</p>
     * 
     * @param request the request parameters of EnsureSharedPrometheusInstance  EnsureSharedPrometheusInstanceRequest
     * @return EnsureSharedPrometheusInstanceResponse
     */
    CompletableFuture<EnsureSharedPrometheusInstanceResponse> ensureSharedPrometheusInstance(EnsureSharedPrometheusInstanceRequest request);

    /**
     * @param request the request parameters of ExecuteQuery  ExecuteQueryRequest
     * @return ExecuteQueryResponse
     */
    CompletableFuture<ExecuteQueryResponse> executeQuery(ExecuteQueryRequest request);

    /**
     * @param request the request parameters of ExportAlertRules  ExportAlertRulesRequest
     * @return ExportAlertRulesResponse
     */
    CompletableFuture<ExportAlertRulesResponse> exportAlertRules(ExportAlertRulesRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the details of an add-on.</p>
     * 
     * @param request the request parameters of GetAddon  GetAddonRequest
     * @return GetAddonResponse
     */
    CompletableFuture<GetAddonResponse> getAddon(GetAddonRequest request);

    /**
     * @param request the request parameters of GetAddonAlertTemplates  GetAddonAlertTemplatesRequest
     * @return GetAddonAlertTemplatesResponse
     */
    CompletableFuture<GetAddonAlertTemplatesResponse> getAddonAlertTemplates(GetAddonAlertTemplatesRequest request);

    /**
     * <b>description</b> :
     * <p>This topic provides an example of modifying the alert template <code>123456</code> of version <code>1</code>. The alert level is changed to <code>Critical</code>, the statistical method to <code>Average</code>, the threshold comparison operator to <code>GreaterThanOrEqualToThreshold</code>, the threshold to <code>90</code>, and the number of retries to <code>3</code>. The response indicates that the alert template was successfully modified.</p>
     * 
     * @param request the request parameters of GetAddonCodeTemplate  GetAddonCodeTemplateRequest
     * @return GetAddonCodeTemplateResponse
     */
    CompletableFuture<GetAddonCodeTemplateResponse> getAddonCodeTemplate(GetAddonCodeTemplateRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the metric information of an add-on.</p>
     * 
     * @param request the request parameters of GetAddonMetrics  GetAddonMetricsRequest
     * @return GetAddonMetricsResponse
     */
    CompletableFuture<GetAddonMetricsResponse> getAddonMetrics(GetAddonMetricsRequest request);

    /**
     * @param request the request parameters of GetAddonRelease  GetAddonReleaseRequest
     * @return GetAddonReleaseResponse
     */
    CompletableFuture<GetAddonReleaseResponse> getAddonRelease(GetAddonReleaseRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the schema information of an add-on.</p>
     * 
     * @param request the request parameters of GetAddonSchema  GetAddonSchemaRequest
     * @return GetAddonSchemaResponse
     */
    CompletableFuture<GetAddonSchemaResponse> getAddonSchema(GetAddonSchemaRequest request);

    /**
     * @param request the request parameters of GetAggTaskGroup  GetAggTaskGroupRequest
     * @return GetAggTaskGroupResponse
     */
    CompletableFuture<GetAggTaskGroupResponse> getAggTaskGroup(GetAggTaskGroupRequest request);

    /**
     * @param request the request parameters of GetAlertAction  GetAlertActionRequest
     * @return GetAlertActionResponse
     */
    CompletableFuture<GetAlertActionResponse> getAlertAction(GetAlertActionRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves an integration based on the specified ID.</p>
     * 
     * @param request the request parameters of GetAlertEventIntegrationPolicy  GetAlertEventIntegrationPolicyRequest
     * @return GetAlertEventIntegrationPolicyResponse
     */
    CompletableFuture<GetAlertEventIntegrationPolicyResponse> getAlertEventIntegrationPolicy(GetAlertEventIntegrationPolicyRequest request);

    /**
     * @param request the request parameters of GetAlertRuleTemplate  GetAlertRuleTemplateRequest
     * @return GetAlertRuleTemplateResponse
     */
    CompletableFuture<GetAlertRuleTemplateResponse> getAlertRuleTemplate(GetAlertRuleTemplateRequest request);

    /**
     * @param request the request parameters of GetAlertRuleTemplateArmsCount  GetAlertRuleTemplateArmsCountRequest
     * @return GetAlertRuleTemplateArmsCountResponse
     */
    CompletableFuture<GetAlertRuleTemplateArmsCountResponse> getAlertRuleTemplateArmsCount(GetAlertRuleTemplateArmsCountRequest request);

    /**
     * @param request the request parameters of GetArtifact  GetArtifactRequest
     * @return GetArtifactResponse
     */
    CompletableFuture<GetArtifactResponse> getArtifact(GetArtifactRequest request);

    /**
     * @param request the request parameters of GetBizTrace  GetBizTraceRequest
     * @return GetBizTraceResponse
     */
    CompletableFuture<GetBizTraceResponse> getBizTrace(GetBizTraceRequest request);

    /**
     * @param request the request parameters of GetCloudResource  GetCloudResourceRequest
     * @return GetCloudResourceResponse
     */
    CompletableFuture<GetCloudResourceResponse> getCloudResource(GetCloudResourceRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation queries all entities of a specific cloud service within a specified time range.</li>
     * <li>The from and to parameters specify the time range for the query, represented by timestamps in seconds.</li>
     * <li>The spl parameter supports filtering or selecting required entities and their properties by using entityStore query statements.</li>
     * <li>If you need only specific fields, you can use the project clause in spl to filter them.</li>
     * <li>The response contains the specific property values of each entity and the corresponding list of property names for easy parsing and processing.</li>
     * </ul>
     * 
     * @param request the request parameters of GetCloudResourceData  GetCloudResourceDataRequest
     * @return GetCloudResourceDataResponse
     */
    CompletableFuture<GetCloudResourceDataResponse> getCloudResourceData(GetCloudResourceDataRequest request);

    /**
     * <b>description</b> :
     * <p>You cannot specify both the product and service parameters at the same time.</p>
     * 
     * @param request the request parameters of GetCmsService  GetCmsServiceRequest
     * @return GetCmsServiceResponse
     */
    CompletableFuture<GetCmsServiceResponse> getCmsService(GetCmsServiceRequest request);

    /**
     * @param request the request parameters of GetContext  GetContextRequest
     * @return GetContextResponse
     */
    CompletableFuture<GetContextResponse> getContext(GetContextRequest request);

    /**
     * @param request the request parameters of GetContextStore  GetContextStoreRequest
     * @return GetContextStoreResponse
     */
    CompletableFuture<GetContextStoreResponse> getContextStore(GetContextStoreRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the configuration and running status of a data pipeline in a specified workspace.</p>
     * 
     * @param request the request parameters of GetDataPipeline  GetDataPipelineRequest
     * @return GetDataPipelineResponse
     */
    CompletableFuture<GetDataPipelineResponse> getDataPipeline(GetDataPipelineRequest request);

    /**
     * <b>description</b> :
     * <p>调用前请先通过 ListWorkspaces 查询已有工作空间，或通过 PutWorkspace 创建工作空间。 在该工作空间中通过 ListDatasets 查询数据集，或通过 CreateDataset 创建数据集后，使用实际的 workspace 和 datasetName 查询。
     * 调用前请先通过 ListWorkspaces 查询已有工作空间，或通过 PutWorkspace 创建工作空间。 在该工作空间中通过 ListDatasets 查询数据集，或通过 CreateDataset 创建数据集后，使用实际的 workspace 和 datasetName 查询。</p>
     * 
     * @param request the request parameters of GetDataset  GetDatasetRequest
     * @return GetDatasetResponse
     */
    CompletableFuture<GetDatasetResponse> getDataset(GetDatasetRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a specified site monitoring task.</p>
     * 
     * @param request the request parameters of GetDeliveryTask  GetDeliveryTaskRequest
     * @return GetDeliveryTaskResponse
     */
    CompletableFuture<GetDeliveryTaskResponse> getDeliveryTask(GetDeliveryTaskRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves a digital employee.</p>
     * 
     * @param request the request parameters of GetDigitalEmployee  GetDigitalEmployeeRequest
     * @return GetDigitalEmployeeResponse
     */
    CompletableFuture<GetDigitalEmployeeResponse> getDigitalEmployee(GetDigitalEmployeeRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves a skill.</p>
     * 
     * @param request the request parameters of GetDigitalEmployeeSkill  GetDigitalEmployeeSkillRequest
     * @return GetDigitalEmployeeSkillResponse
     */
    CompletableFuture<GetDigitalEmployeeSkillResponse> getDigitalEmployeeSkill(GetDigitalEmployeeSkillRequest request);

    /**
     * <b>description</b> :
     * <p>Reads the cognitive profile of an entity. The results provide the architecture source text, extraction progress, and summary by dimension. Inspection source text is not included in the profile sections.</p>
     * 
     * @param request the request parameters of GetEntityPortrait  GetEntityPortraitRequest
     * @return GetEntityPortraitResponse
     */
    CompletableFuture<GetEntityPortraitResponse> getEntityPortrait(GetEntityPortraitRequest request);

    /**
     * <b>description</b> :
     * <p>Returns the fact nodes in an entity portrait and the relationships between these nodes. You can filter the results by dimension, fact type, and text.</p>
     * 
     * @param request the request parameters of GetEntityPortraitGraph  GetEntityPortraitGraphRequest
     * @return GetEntityPortraitGraphResponse
     */
    CompletableFuture<GetEntityPortraitGraphResponse> getEntityPortraitGraph(GetEntityPortraitGraphRequest request);

    /**
     * <b>description</b> :
     * <p>Checks whether an entity portrait is initialized and tracks the refresh progress of facts, documents, and dimensions.</p>
     * 
     * @param request the request parameters of GetEntityPortraitStatus  GetEntityPortraitStatusRequest
     * @return GetEntityPortraitStatusResponse
     */
    CompletableFuture<GetEntityPortraitStatusResponse> getEntityPortraitStatus(GetEntityPortraitStatusRequest request);

    /**
     * @param request the request parameters of GetEntityStore  GetEntityStoreRequest
     * @return GetEntityStoreResponse
     */
    CompletableFuture<GetEntityStoreResponse> getEntityStore(GetEntityStoreRequest request);

    /**
     * @param request the request parameters of GetEntityStoreData  GetEntityStoreDataRequest
     * @return GetEntityStoreDataResponse
     */
    CompletableFuture<GetEntityStoreDataResponse> getEntityStoreData(GetEntityStoreDataRequest request);

    /**
     * @param request the request parameters of GetEscalationPolicy  GetEscalationPolicyRequest
     * @return GetEscalationPolicyResponse
     */
    CompletableFuture<GetEscalationPolicyResponse> getEscalationPolicy(GetEscalationPolicyRequest request);

    /**
     * @param request the request parameters of GetEvaluationTask  GetEvaluationTaskRequest
     * @return GetEvaluationTaskResponse
     */
    CompletableFuture<GetEvaluationTaskResponse> getEvaluationTask(GetEvaluationTaskRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a specified incident.</p>
     * 
     * @param request the request parameters of GetIncident  GetIncidentRequest
     * @return GetIncidentResponse
     */
    CompletableFuture<GetIncidentResponse> getIncident(GetIncidentRequest request);

    /**
     * @param request the request parameters of GetIntegrationPolicy  GetIntegrationPolicyRequest
     * @return GetIntegrationPolicyResponse
     */
    CompletableFuture<GetIntegrationPolicyResponse> getIntegrationPolicy(GetIntegrationPolicyRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the integration based on the specified ID.</p>
     * 
     * @param request the request parameters of GetIntegrationVersionForCS  GetIntegrationVersionForCSRequest
     * @return GetIntegrationVersionForCSResponse
     */
    CompletableFuture<GetIntegrationVersionForCSResponse> getIntegrationVersionForCS(GetIntegrationVersionForCSRequest request);

    /**
     * <b>description</b> :
     * <p>The credential name is case-sensitive. If the credential does not exist or has been deleted, the API returns <code>NotFound.LicenseKey</code>.
     * <strong>The <code>licenseKey</code> in the response is the plaintext credential.</strong> Keep it secure and avoid exposing it in logs, screenshots, and tickets. To view only the credential name and default status, call <code>ListLicenseKeys</code>.</p>
     * 
     * @param request the request parameters of GetLicenseKey  GetLicenseKeyRequest
     * @return GetLicenseKeyResponse
     */
    CompletableFuture<GetLicenseKeyResponse> getLicenseKey(GetLicenseKeyRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the detailed configuration of a specified silence policy, including the policy name, description, enabled status, filter conditions, effective period configuration, creation time, and update time. The current query result does not return workspaceFilterSetting. If the specified silence policy does not exist, ResourceNotFound is returned.</p>
     * 
     * @param request the request parameters of GetMaintainWindow  GetMaintainWindowRequest
     * @return GetMaintainWindowResponse
     */
    CompletableFuture<GetMaintainWindowResponse> getMaintainWindow(GetMaintainWindowRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the status, current revision, effective version, private endpoint, and self-monitoring delivery results of a specified managed Collector, and optionally retrieves the effective native YAML configuration.</p>
     * 
     * @param request the request parameters of GetManagedCollector  GetManagedCollectorRequest
     * @return GetManagedCollectorResponse
     */
    CompletableFuture<GetManagedCollectorResponse> getManagedCollector(GetManagedCollectorRequest request);

    /**
     * @param request the request parameters of GetMemories  GetMemoriesRequest
     * @return GetMemoriesResponse
     */
    CompletableFuture<GetMemoriesResponse> getMemories(GetMemoriesRequest request);

    /**
     * @param request the request parameters of GetMemory  GetMemoryRequest
     * @return GetMemoryResponse
     */
    CompletableFuture<GetMemoryResponse> getMemory(GetMemoryRequest request);

    /**
     * @param request the request parameters of GetMemoryHistory  GetMemoryHistoryRequest
     * @return GetMemoryHistoryResponse
     */
    CompletableFuture<GetMemoryHistoryResponse> getMemoryHistory(GetMemoryHistoryRequest request);

    /**
     * <b>description</b> :
     * <p>Typically used in conjunction with the QueryMetricMeta operation to query metrics and the QueryMetricList or QueryMetricLast operation to query monitoring data.</p>
     * <h2>Request type</h2>
     * <p>POST|GET</p>
     * 
     * @param request the request parameters of GetMemoryStore  GetMemoryStoreRequest
     * @return GetMemoryStoreResponse
     */
    CompletableFuture<GetMemoryStoreResponse> getMemoryStore(GetMemoryStoreRequest request);

    /**
     * @param request the request parameters of GetMission  GetMissionRequest
     * @return GetMissionResponse
     */
    CompletableFuture<GetMissionResponse> getMission(GetMissionRequest request);

    /**
     * <b>description</b> :
     * <p>Queries a specified notification policy by using the workspace ID and UUID. If the UUID does not exist, a ResourceNotFound error is returned.</p>
     * 
     * @param request the request parameters of GetNotifyPolicy  GetNotifyPolicyRequest
     * @return GetNotifyPolicyResponse
     */
    CompletableFuture<GetNotifyPolicyResponse> getNotifyPolicy(GetNotifyPolicyRequest request);

    /**
     * @param request the request parameters of GetNotifyStrategy  GetNotifyStrategyRequest
     * @return GetNotifyStrategyResponse
     */
    CompletableFuture<GetNotifyStrategyResponse> getNotifyStrategy(GetNotifyStrategyRequest request);

    /**
     * <b>description</b> :
     * <p>Creates an on-call schedule.</p>
     * 
     * @param request the request parameters of GetOncallSchedule  GetOncallScheduleRequest
     * @return GetOncallScheduleResponse
     */
    CompletableFuture<GetOncallScheduleResponse> getOncallSchedule(GetOncallScheduleRequest request);

    /**
     * @param request the request parameters of GetPipeline  GetPipelineRequest
     * @return GetPipelineResponse
     */
    CompletableFuture<GetPipelineResponse> getPipeline(GetPipelineRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the details of a Prometheus instance.</p>
     * 
     * @param request the request parameters of GetPrometheusInstance  GetPrometheusInstanceRequest
     * @return GetPrometheusInstanceResponse
     */
    CompletableFuture<GetPrometheusInstanceResponse> getPrometheusInstance(GetPrometheusInstanceRequest request);

    /**
     * @param request the request parameters of GetPrometheusUserSetting  GetPrometheusUserSettingRequest
     * @return GetPrometheusUserSettingResponse
     */
    CompletableFuture<GetPrometheusUserSettingResponse> getPrometheusUserSetting(GetPrometheusUserSettingRequest request);

    /**
     * <b>description</b> :
     * <p>Queries a specified Prometheus view instance.</p>
     * 
     * @param request the request parameters of GetPrometheusView  GetPrometheusViewRequest
     * @return GetPrometheusViewResponse
     */
    CompletableFuture<GetPrometheusViewResponse> getPrometheusView(GetPrometheusViewRequest request);

    /**
     * @param request the request parameters of GetRumSymbolFileParams  GetRumSymbolFileParamsRequest
     * @return GetRumSymbolFileParamsResponse
     */
    CompletableFuture<GetRumSymbolFileParamsResponse> getRumSymbolFileParams(GetRumSymbolFileParamsRequest request);

    /**
     * @param request the request parameters of GetRumSymbolFiles  GetRumSymbolFilesRequest
     * @return GetRumSymbolFilesResponse
     */
    CompletableFuture<GetRumSymbolFilesResponse> getRumSymbolFiles(GetRumSymbolFilesRequest request);

    /**
     * @param request the request parameters of GetRumSymbolicStack  GetRumSymbolicStackRequest
     * @return GetRumSymbolicStackResponse
     */
    CompletableFuture<GetRumSymbolicStackResponse> getRumSymbolicStack(GetRumSymbolicStackRequest request);

    /**
     * @param request the request parameters of GetService  GetServiceRequest
     * @return GetServiceResponse
     */
    CompletableFuture<GetServiceResponse> getService(GetServiceRequest request);

    /**
     * @param request the request parameters of GetServiceDictionary  GetServiceDictionaryRequest
     * @return GetServiceDictionaryResponse
     */
    CompletableFuture<GetServiceDictionaryResponse> getServiceDictionary(GetServiceDictionaryRequest request);

    /**
     * @param request the request parameters of GetServiceObservability  GetServiceObservabilityRequest
     * @return GetServiceObservabilityResponse
     */
    CompletableFuture<GetServiceObservabilityResponse> getServiceObservability(GetServiceObservabilityRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves service association entries.</p>
     * 
     * @param request the request parameters of GetServiceRecord  GetServiceRecordRequest
     * @return GetServiceRecordResponse
     */
    CompletableFuture<GetServiceRecordResponse> getServiceRecord(GetServiceRecordRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the details of a single service task based on the task ID. The response content varies depending on the task type. For heapdump, the response returns heap dump task information. For LiveDebug, the response returns task records and fields such as taskConfig (extraInfo).</p>
     * 
     * @param request the request parameters of GetServiceTask  GetServiceTaskRequest
     * @return GetServiceTaskResponse
     */
    CompletableFuture<GetServiceTaskResponse> getServiceTask(GetServiceTaskRequest request);

    /**
     * @param request the request parameters of GetSiteMonitor  GetSiteMonitorRequest
     * @return GetSiteMonitorResponse
     */
    CompletableFuture<GetSiteMonitorResponse> getSiteMonitor(GetSiteMonitorRequest request);

    /**
     * @param request the request parameters of GetSubscription  GetSubscriptionRequest
     * @return GetSubscriptionResponse
     */
    CompletableFuture<GetSubscriptionResponse> getSubscription(GetSubscriptionRequest request);

    /**
     * @param request the request parameters of GetSubscriptionAndNotifyStrategy  GetSubscriptionAndNotifyStrategyRequest
     * @return GetSubscriptionAndNotifyStrategyResponse
     */
    CompletableFuture<GetSubscriptionAndNotifyStrategyResponse> getSubscriptionAndNotifyStrategy(GetSubscriptionAndNotifyStrategyRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves a session.</p>
     * 
     * @param request the request parameters of GetThread  GetThreadRequest
     * @return GetThreadResponse
     */
    CompletableFuture<GetThreadResponse> getThread(GetThreadRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves session data.</p>
     * 
     * @param request the request parameters of GetThreadData  GetThreadDataRequest
     * @return GetThreadDataResponse
     */
    CompletableFuture<GetThreadDataResponse> getThreadData(GetThreadDataRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves Umodel configuration information.</p>
     * 
     * @param request the request parameters of GetUmodel  GetUmodelRequest
     * @return GetUmodelResponse
     */
    CompletableFuture<GetUmodelResponse> getUmodel(GetUmodelRequest request);

    /**
     * @param request the request parameters of GetUmodelCommonSchemaRef  GetUmodelCommonSchemaRefRequest
     * @return GetUmodelCommonSchemaRefResponse
     */
    CompletableFuture<GetUmodelCommonSchemaRefResponse> getUmodelCommonSchemaRef(GetUmodelCommonSchemaRefRequest request);

    /**
     * <b>description</b> :
     * <p>This operation retrieves the graph data associated with a Umodel.</p>
     * 
     * @param request the request parameters of GetUmodelData  GetUmodelDataRequest
     * @return GetUmodelDataResponse
     */
    CompletableFuture<GetUmodelDataResponse> getUmodelData(GetUmodelDataRequest request);

    /**
     * @param request the request parameters of GetWorkspace  GetWorkspaceRequest
     * @return GetWorkspaceResponse
     */
    CompletableFuture<GetWorkspaceResponse> getWorkspace(GetWorkspaceRequest request);

    /**
     * @param request the request parameters of ImportAlertRules  ImportAlertRulesRequest
     * @return ImportAlertRulesResponse
     */
    CompletableFuture<ImportAlertRulesResponse> importAlertRules(ImportAlertRulesRequest request);

    /**
     * @param request the request parameters of InitCmsAlertResources  InitCmsAlertResourcesRequest
     * @return InitCmsAlertResourcesResponse
     */
    CompletableFuture<InitCmsAlertResourcesResponse> initCmsAlertResources(InitCmsAlertResourcesRequest request);

    /**
     * @param request the request parameters of InitializeSyntheticsResources  InitializeSyntheticsResourcesRequest
     * @return InitializeSyntheticsResourcesResponse
     */
    CompletableFuture<InitializeSyntheticsResourcesResponse> initializeSyntheticsResources(InitializeSyntheticsResourcesRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the list of integration configurations.</p>
     * 
     * @param request the request parameters of ListAddonReleases  ListAddonReleasesRequest
     * @return ListAddonReleasesResponse
     */
    CompletableFuture<ListAddonReleasesResponse> listAddonReleases(ListAddonReleasesRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a site monitoring task.</p>
     * 
     * @param request the request parameters of ListAddons  ListAddonsRequest
     * @return ListAddonsResponse
     */
    CompletableFuture<ListAddonsResponse> listAddons(ListAddonsRequest request);

    /**
     * @param request the request parameters of ListAggTaskGroups  ListAggTaskGroupsRequest
     * @return ListAggTaskGroupsResponse
     */
    CompletableFuture<ListAggTaskGroupsResponse> listAggTaskGroups(ListAggTaskGroupsRequest request);

    /**
     * @param request the request parameters of ListAiAgentRegistrations  ListAiAgentRegistrationsRequest
     * @return ListAiAgentRegistrationsResponse
     */
    CompletableFuture<ListAiAgentRegistrationsResponse> listAiAgentRegistrations(ListAiAgentRegistrationsRequest request);

    /**
     * @param request the request parameters of ListAlertActions  ListAlertActionsRequest
     * @return ListAlertActionsResponse
     */
    CompletableFuture<ListAlertActionsResponse> listAlertActions(ListAlertActionsRequest request);

    /**
     * <b>description</b> :
     * <p>Queries a list of integrations.</p>
     * 
     * @param request the request parameters of ListAlertEventIntegrationPolicies  ListAlertEventIntegrationPoliciesRequest
     * @return ListAlertEventIntegrationPoliciesResponse
     */
    CompletableFuture<ListAlertEventIntegrationPoliciesResponse> listAlertEventIntegrationPolicies(ListAlertEventIntegrationPoliciesRequest request);

    /**
     * <b>description</b> :
     * <p>Performs a paged query by paging to retrieve the monitoring alert history records in CloudMonitor 2.0. You can filter the records by multiple dimensions such as alert rule, alert status, alert level, alert object, workspace, time range, label, notification recipient, observed object type, and data source type. You can also use the structured filter parameter to implement more flexible combined queries.</p>
     * 
     * @param request the request parameters of ListAlertHistories  ListAlertHistoriesRequest
     * @return ListAlertHistoriesResponse
     */
    CompletableFuture<ListAlertHistoriesResponse> listAlertHistories(ListAlertHistoriesRequest request);

    /**
     * @param request the request parameters of ListAlertMetricGroups  ListAlertMetricGroupsRequest
     * @return ListAlertMetricGroupsResponse
     */
    CompletableFuture<ListAlertMetricGroupsResponse> listAlertMetricGroups(ListAlertMetricGroupsRequest request);

    /**
     * @param request the request parameters of ListAlertMetrics  ListAlertMetricsRequest
     * @return ListAlertMetricsResponse
     */
    CompletableFuture<ListAlertMetricsResponse> listAlertMetrics(ListAlertMetricsRequest request);

    /**
     * @param request the request parameters of ListAlertNotifyTemplates  ListAlertNotifyTemplatesRequest
     * @return ListAlertNotifyTemplatesResponse
     */
    CompletableFuture<ListAlertNotifyTemplatesResponse> listAlertNotifyTemplates(ListAlertNotifyTemplatesRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries the list of alert robots under the current account. Alert robots act as webhook receivers for alert notifications and support types such as DingTalk, DingTalk Cool App, Lark, Slack, and WeChat. You can filter the results by robot ID, name, type, and workspace.</p>
     * 
     * @param request the request parameters of ListAlertRobots  ListAlertRobotsRequest
     * @return ListAlertRobotsResponse
     */
    CompletableFuture<ListAlertRobotsResponse> listAlertRobots(ListAlertRobotsRequest request);

    /**
     * @param request the request parameters of ListAlertRuleTemplate  ListAlertRuleTemplateRequest
     * @return ListAlertRuleTemplateResponse
     */
    CompletableFuture<ListAlertRuleTemplateResponse> listAlertRuleTemplate(ListAlertRuleTemplateRequest request);

    /**
     * @param request the request parameters of ListAlertRuleTemplates  ListAlertRuleTemplatesRequest
     * @return ListAlertRuleTemplatesResponse
     */
    CompletableFuture<ListAlertRuleTemplatesResponse> listAlertRuleTemplates(ListAlertRuleTemplatesRequest request);

    /**
     * @param request the request parameters of ListAlertRules  ListAlertRulesRequest
     * @return ListAlertRulesResponse
     */
    CompletableFuture<ListAlertRulesResponse> listAlertRules(ListAlertRulesRequest request);

    /**
     * @param request the request parameters of ListAlertWebhooks  ListAlertWebhooksRequest
     * @return ListAlertWebhooksResponse
     */
    CompletableFuture<ListAlertWebhooksResponse> listAlertWebhooks(ListAlertWebhooksRequest request);

    /**
     * @param request the request parameters of ListArtifacts  ListArtifactsRequest
     * @return ListArtifactsResponse
     */
    CompletableFuture<ListArtifactsResponse> listArtifacts(ListArtifactsRequest request);

    /**
     * @param request the request parameters of ListAvailableRegionsForSynthetics  ListAvailableRegionsForSyntheticsRequest
     * @return ListAvailableRegionsForSyntheticsResponse
     */
    CompletableFuture<ListAvailableRegionsForSyntheticsResponse> listAvailableRegionsForSynthetics(ListAvailableRegionsForSyntheticsRequest request);

    /**
     * @param request the request parameters of ListBizTraces  ListBizTracesRequest
     * @return ListBizTracesResponse
     */
    CompletableFuture<ListBizTracesResponse> listBizTraces(ListBizTracesRequest request);

    /**
     * <b>description</b> :
     * <p>This topic provides an example of creating an alert contact group named <code>ECS_Group</code>.</p>
     * 
     * @param request the request parameters of ListContactGroups  ListContactGroupsRequest
     * @return ListContactGroupsResponse
     */
    CompletableFuture<ListContactGroupsResponse> listContactGroups(ListContactGroupsRequest request);

    /**
     * <b>description</b> :
     * <p>This topic provides an example of creating the alert contact group <code>ECS_Group</code>.</p>
     * 
     * @param request the request parameters of ListContacts  ListContactsRequest
     * @return ListContactsResponse
     */
    CompletableFuture<ListContactsResponse> listContacts(ListContactsRequest request);

    /**
     * <b>description</b> :
     * <p>调用前请先通过 ListWorkspaces 查询已有工作空间，或通过 PutWorkspace 创建工作空间。 再通过 ListContextStores 查询上下文库，或通过 CreateContextStore 创建上下文库，使用实际的 workspace 和 contextStoreName 查询其 API Key。</p>
     * 
     * @param request the request parameters of ListContextStoreAPIKeys  ListContextStoreAPIKeysRequest
     * @return ListContextStoreAPIKeysResponse
     */
    CompletableFuture<ListContextStoreAPIKeysResponse> listContextStoreAPIKeys(ListContextStoreAPIKeysRequest request);

    /**
     * <b>description</b> :
     * <p>调用前请先通过 ListWorkspaces 查询已有工作空间，或通过 PutWorkspace 创建工作空间。</p>
     * 
     * @param request the request parameters of ListContextStores  ListContextStoresRequest
     * @return ListContextStoresResponse
     */
    CompletableFuture<ListContextStoresResponse> listContextStores(ListContextStoresRequest request);

    /**
     * @param request the request parameters of ListCustomRawEventTopN  ListCustomRawEventTopNRequest
     * @return ListCustomRawEventTopNResponse
     */
    CompletableFuture<ListCustomRawEventTopNResponse> listCustomRawEventTopN(ListCustomRawEventTopNRequest request);

    /**
     * <b>description</b> :
     * <p>Queries data pipelines in a specified workspace by using paging.</p>
     * 
     * @param request the request parameters of ListDataPipelines  ListDataPipelinesRequest
     * @return ListDataPipelinesResponse
     */
    CompletableFuture<ListDataPipelinesResponse> listDataPipelines(ListDataPipelinesRequest request);

    /**
     * @param request the request parameters of ListDatasets  ListDatasetsRequest
     * @return ListDatasetsResponse
     */
    CompletableFuture<ListDatasetsResponse> listDatasets(ListDatasetsRequest request);

    /**
     * @param request the request parameters of ListDeliveryTasks  ListDeliveryTasksRequest
     * @return ListDeliveryTasksResponse
     */
    CompletableFuture<ListDeliveryTasksResponse> listDeliveryTasks(ListDeliveryTasksRequest request);

    /**
     * <b>description</b> :
     * <p>Lists historical skill versions.</p>
     * 
     * @param request the request parameters of ListDigitalEmployeeSkillVersions  ListDigitalEmployeeSkillVersionsRequest
     * @return ListDigitalEmployeeSkillVersionsResponse
     */
    CompletableFuture<ListDigitalEmployeeSkillVersionsResponse> listDigitalEmployeeSkillVersions(ListDigitalEmployeeSkillVersionsRequest request);

    /**
     * <b>description</b> :
     * <p>Lists skills.</p>
     * 
     * @param request the request parameters of ListDigitalEmployeeSkills  ListDigitalEmployeeSkillsRequest
     * @return ListDigitalEmployeeSkillsResponse
     */
    CompletableFuture<ListDigitalEmployeeSkillsResponse> listDigitalEmployeeSkills(ListDigitalEmployeeSkillsRequest request);

    /**
     * <b>description</b> :
     * <p>Lists digital employees.</p>
     * 
     * @param request the request parameters of ListDigitalEmployees  ListDigitalEmployeesRequest
     * @return ListDigitalEmployeesResponse
     */
    CompletableFuture<ListDigitalEmployeesResponse> listDigitalEmployees(ListDigitalEmployeesRequest request);

    /**
     * @param request the request parameters of ListEndpointConnectors  ListEndpointConnectorsRequest
     * @return ListEndpointConnectorsResponse
     */
    CompletableFuture<ListEndpointConnectorsResponse> listEndpointConnectors(ListEndpointConnectorsRequest request);

    /**
     * @param request the request parameters of ListEscalationPolicies  ListEscalationPoliciesRequest
     * @return ListEscalationPoliciesResponse
     */
    CompletableFuture<ListEscalationPoliciesResponse> listEscalationPolicies(ListEscalationPoliciesRequest request);

    /**
     * @param request the request parameters of ListEvaluationTasks  ListEvaluationTasksRequest
     * @return ListEvaluationTasksResponse
     */
    CompletableFuture<ListEvaluationTasksResponse> listEvaluationTasks(ListEvaluationTasksRequest request);

    /**
     * @param request the request parameters of ListEventLabelCacheKeys  ListEventLabelCacheKeysRequest
     * @return ListEventLabelCacheKeysResponse
     */
    CompletableFuture<ListEventLabelCacheKeysResponse> listEventLabelCacheKeys(ListEventLabelCacheKeysRequest request);

    /**
     * @param request the request parameters of ListEventLabelCacheValues  ListEventLabelCacheValuesRequest
     * @return ListEventLabelCacheValuesResponse
     */
    CompletableFuture<ListEventLabelCacheValuesResponse> listEventLabelCacheValues(ListEventLabelCacheValuesRequest request);

    /**
     * <b>description</b> :
     * <p>Returns lists of keys for all field types (label, annotation, and resource.tag) at once, grouped by type. This operation is suitable for loading all autocomplete options on the frontend.</p>
     * 
     * @param request the request parameters of ListEventMetaCacheAllKeys  ListEventMetaCacheAllKeysRequest
     * @return ListEventMetaCacheAllKeysResponse
     */
    CompletableFuture<ListEventMetaCacheAllKeysResponse> listEventMetaCacheAllKeys(ListEventMetaCacheAllKeysRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the list of keys for user event metadata by field type (label, annotation, or resource.tag), with support for pagination and fuzzy search.</p>
     * 
     * @param request the request parameters of ListEventMetaCacheKeys  ListEventMetaCacheKeysRequest
     * @return ListEventMetaCacheKeysResponse
     */
    CompletableFuture<ListEventMetaCacheKeysResponse> listEventMetaCacheKeys(ListEventMetaCacheKeysRequest request);

    /**
     * <b>description</b> :
     * <p>Queries a list of values for a specified key in user event metadata by field type and key. Pagination and fuzzy search are supported.</p>
     * 
     * @param request the request parameters of ListEventMetaCacheValues  ListEventMetaCacheValuesRequest
     * @return ListEventMetaCacheValuesResponse
     */
    CompletableFuture<ListEventMetaCacheValuesResponse> listEventMetaCacheValues(ListEventMetaCacheValuesRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the list of events associated with a specified incident.</p>
     * 
     * @param request the request parameters of ListIncidentEvents  ListIncidentEventsRequest
     * @return ListIncidentEventsResponse
     */
    CompletableFuture<ListIncidentEventsResponse> listIncidentEvents(ListIncidentEventsRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the timeline of a specified incident. If no time range is specified, the last 30 days are queried by default.</p>
     * 
     * @param request the request parameters of ListIncidentTimelines  ListIncidentTimelinesRequest
     * @return ListIncidentTimelinesResponse
     */
    CompletableFuture<ListIncidentTimelinesResponse> listIncidentTimelines(ListIncidentTimelinesRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the list of incidents.</p>
     * 
     * @param request the request parameters of ListIncidents  ListIncidentsRequest
     * @return ListIncidentsResponse
     */
    CompletableFuture<ListIncidentsResponse> listIncidents(ListIncidentsRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the list of integrations.</p>
     * 
     * @param request the request parameters of ListIntegrationPolicies  ListIntegrationPoliciesRequest
     * @return ListIntegrationPoliciesResponse
     */
    CompletableFuture<ListIntegrationPoliciesResponse> listIntegrationPolicies(ListIntegrationPoliciesRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the list of add-ons installed for the current policy.</p>
     * 
     * @param request the request parameters of ListIntegrationPolicyAddons  ListIntegrationPolicyAddonsRequest
     * @return ListIntegrationPolicyAddonsResponse
     */
    CompletableFuture<ListIntegrationPolicyAddonsResponse> listIntegrationPolicyAddons(ListIntegrationPolicyAddonsRequest request);

    /**
     * @param request the request parameters of ListIntegrationPolicyCollectorJobTargets  ListIntegrationPolicyCollectorJobTargetsRequest
     * @return ListIntegrationPolicyCollectorJobTargetsResponse
     */
    CompletableFuture<ListIntegrationPolicyCollectorJobTargetsResponse> listIntegrationPolicyCollectorJobTargets(ListIntegrationPolicyCollectorJobTargetsRequest request);

    /**
     * @param request the request parameters of ListIntegrationPolicyCollectors  ListIntegrationPolicyCollectorsRequest
     * @return ListIntegrationPolicyCollectorsResponse
     */
    CompletableFuture<ListIntegrationPolicyCollectorsResponse> listIntegrationPolicyCollectors(ListIntegrationPolicyCollectorsRequest request);

    /**
     * @param request the request parameters of ListIntegrationPolicyCustomScrapeJobRules  ListIntegrationPolicyCustomScrapeJobRulesRequest
     * @return ListIntegrationPolicyCustomScrapeJobRulesResponse
     */
    CompletableFuture<ListIntegrationPolicyCustomScrapeJobRulesResponse> listIntegrationPolicyCustomScrapeJobRules(ListIntegrationPolicyCustomScrapeJobRulesRequest request);

    /**
     * <b>description</b> :
     * <p>This topic provides an example of querying the alert template list. The response shows that the list contains two alert templates: <code>ECS_Template1</code> and <code>ECS_Template2</code>.</p>
     * 
     * @param request the request parameters of ListIntegrationPolicyDashboards  ListIntegrationPolicyDashboardsRequest
     * @return ListIntegrationPolicyDashboardsResponse
     */
    CompletableFuture<ListIntegrationPolicyDashboardsResponse> listIntegrationPolicyDashboards(ListIntegrationPolicyDashboardsRequest request);

    /**
     * <b>description</b> :
     * <p>This topic provides an example of querying alert templates. The response indicates that the alert template list contains two alert templates: <code>ECS_Template1</code> and <code>ECS_Template2</code>.</p>
     * 
     * @param request the request parameters of ListIntegrationPolicyPodMonitors  ListIntegrationPolicyPodMonitorsRequest
     * @return ListIntegrationPolicyPodMonitorsResponse
     */
    CompletableFuture<ListIntegrationPolicyPodMonitorsResponse> listIntegrationPolicyPodMonitors(ListIntegrationPolicyPodMonitorsRequest request);

    /**
     * @param request the request parameters of ListIntegrationPolicyResources  ListIntegrationPolicyResourcesRequest
     * @return ListIntegrationPolicyResourcesResponse
     */
    CompletableFuture<ListIntegrationPolicyResourcesResponse> listIntegrationPolicyResources(ListIntegrationPolicyResourcesRequest request);

    /**
     * @param request the request parameters of ListIntegrationPolicyServiceMonitors  ListIntegrationPolicyServiceMonitorsRequest
     * @return ListIntegrationPolicyServiceMonitorsResponse
     */
    CompletableFuture<ListIntegrationPolicyServiceMonitorsResponse> listIntegrationPolicyServiceMonitors(ListIntegrationPolicyServiceMonitorsRequest request);

    /**
     * <b>description</b> :
     * <p>During the effective period of the policy, no notifications are sent for any alerts that occur in the application group. This topic provides an example of creating a pause alert notification policy named <code>PauseNotify</code> for the application group <code>7301****</code>. The application group will pause alerts from <code>1622949300000</code> to <code>1623208500000</code> (UTC+8 <code>2021-06-06 11:15:00</code> to <code>2021-06-09 11:15:00</code>).</p>
     * 
     * @param request the request parameters of ListIntegrationPolicyStorageRequirements  ListIntegrationPolicyStorageRequirementsRequest
     * @return ListIntegrationPolicyStorageRequirementsResponse
     */
    CompletableFuture<ListIntegrationPolicyStorageRequirementsResponse> listIntegrationPolicyStorageRequirements(ListIntegrationPolicyStorageRequirementsRequest request);

    /**
     * <b>description</b> :
     * <p>Returns valid credentials in ascending order of creation time. A credential with <code>isDefault</code> set to <code>true</code> is the current default credential. Omit <code>nextToken</code> for the first query. If the response contains a non-empty <code>nextToken</code>, pass the value as is in the next request, and keep the workspace and region unchanged. An empty <code>nextToken</code> indicates that the last page has been returned.</p>
     * 
     * @param request the request parameters of ListLicenseKeys  ListLicenseKeysRequest
     * @return ListLicenseKeysResponse
     */
    CompletableFuture<ListLicenseKeysResponse> listLicenseKeys(ListLicenseKeysRequest request);

    /**
     * <b>description</b> :
     * <p>Performs a paged query for the list of silence policies in a specified workspace. Supports fuzzy matching by policy name, exact matching by policy ID, and filtering by enabled status. Also supports sorting by creation time, update time, or enabled status. Returns an empty list normally if no matching item is found. List items do not include workspaceFilterSetting.
     * When the number of returned items reaches maxResults, the response may contain a non-empty nextToken. A non-empty nextToken only indicates that you can continue to query, but does not guarantee that the next page contains data. An empty nextToken indicates the end of paging.</p>
     * 
     * @param request the request parameters of ListMaintainWindows  ListMaintainWindowsRequest
     * @return ListMaintainWindowsResponse
     */
    CompletableFuture<ListMaintainWindowsResponse> listMaintainWindows(ListMaintainWindowsRequest request);

    /**
     * <b>description</b> :
     * <p>Performs a paged query to retrieve the available Collector versions, recommendation marks, initial YAML examples, and supported components in the current region. Paging is supported.</p>
     * 
     * @param request the request parameters of ListManagedCollectorRuntimeVersions  ListManagedCollectorRuntimeVersionsRequest
     * @return ListManagedCollectorRuntimeVersionsResponse
     */
    CompletableFuture<ListManagedCollectorRuntimeVersionsResponse> listManagedCollectorRuntimeVersions(ListManagedCollectorRuntimeVersionsRequest request);

    /**
     * <b>description</b> :
     * <p>Performs a paged query of managed Collector instances in a specified workspace. Supports paging and filtering by name, VPC, and status.</p>
     * 
     * @param request the request parameters of ListManagedCollectors  ListManagedCollectorsRequest
     * @return ListManagedCollectorsResponse
     */
    CompletableFuture<ListManagedCollectorsResponse> listManagedCollectors(ListManagedCollectorsRequest request);

    /**
     * @param request the request parameters of ListMemoryStores  ListMemoryStoresRequest
     * @return ListMemoryStoresResponse
     */
    CompletableFuture<ListMemoryStoresResponse> listMemoryStores(ListMemoryStoresRequest request);

    /**
     * @param request the request parameters of ListMissions  ListMissionsRequest
     * @return ListMissionsResponse
     */
    CompletableFuture<ListMissionsResponse> listMissions(ListMissionsRequest request);

    /**
     * <b>description</b> :
     * <p>Queries notification policies in a specified workspace with paging and supports fuzzy filtering by name. The response returns a list of NotifyPolicySummary lightweight views.</p>
     * 
     * @param request the request parameters of ListNotifyPolicies  ListNotifyPoliciesRequest
     * @return ListNotifyPoliciesResponse
     */
    CompletableFuture<ListNotifyPoliciesResponse> listNotifyPolicies(ListNotifyPoliciesRequest request);

    /**
     * @param request the request parameters of ListNotifyStrategies  ListNotifyStrategiesRequest
     * @return ListNotifyStrategiesResponse
     */
    CompletableFuture<ListNotifyStrategiesResponse> listNotifyStrategies(ListNotifyStrategiesRequest request);

    /**
     * <b>description</b> :
     * <p>This topic provides an example of creating an alert contact group named <code>ECS_Group</code>.</p>
     * 
     * @param request the request parameters of ListOncallContacts  ListOncallContactsRequest
     * @return ListOncallContactsResponse
     */
    CompletableFuture<ListOncallContactsResponse> listOncallContacts(ListOncallContactsRequest request);

    /**
     * @param request the request parameters of ListOncallSchedules  ListOncallSchedulesRequest
     * @return ListOncallSchedulesResponse
     */
    CompletableFuture<ListOncallSchedulesResponse> listOncallSchedules(ListOncallSchedulesRequest request);

    /**
     * @param request the request parameters of ListPipelines  ListPipelinesRequest
     * @return ListPipelinesResponse
     */
    CompletableFuture<ListPipelinesResponse> listPipelines(ListPipelinesRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves a list of Prometheus view instances.</p>
     * 
     * @param request the request parameters of ListPrometheusClusters  ListPrometheusClustersRequest
     * @return ListPrometheusClustersResponse
     */
    CompletableFuture<ListPrometheusClustersResponse> listPrometheusClusters(ListPrometheusClustersRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the list of dashboards for a Managed Service for Prometheus instance.</p>
     * 
     * @param request the request parameters of ListPrometheusDashboards  ListPrometheusDashboardsRequest
     * @return ListPrometheusDashboardsResponse
     */
    CompletableFuture<ListPrometheusDashboardsResponse> listPrometheusDashboards(ListPrometheusDashboardsRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves a list of Prometheus instances.</p>
     * 
     * @param request the request parameters of ListPrometheusInstances  ListPrometheusInstancesRequest
     * @return ListPrometheusInstancesResponse
     */
    CompletableFuture<ListPrometheusInstancesResponse> listPrometheusInstances(ListPrometheusInstancesRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a site monitoring task.</p>
     * 
     * @param request the request parameters of ListPrometheusMetrics  ListPrometheusMetricsRequest
     * @return ListPrometheusMetricsResponse
     */
    CompletableFuture<ListPrometheusMetricsResponse> listPrometheusMetrics(ListPrometheusMetricsRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves a list of Prometheus view instances.</p>
     * 
     * @param request the request parameters of ListPrometheusViews  ListPrometheusViewsRequest
     * @return ListPrometheusViewsResponse
     */
    CompletableFuture<ListPrometheusViewsResponse> listPrometheusViews(ListPrometheusViewsRequest request);

    /**
     * @param request the request parameters of ListPrometheusVirtualInstances  ListPrometheusVirtualInstancesRequest
     * @return ListPrometheusVirtualInstancesResponse
     */
    CompletableFuture<ListPrometheusVirtualInstancesResponse> listPrometheusVirtualInstances(ListPrometheusVirtualInstancesRequest request);

    /**
     * @param request the request parameters of ListRcaTasks  ListRcaTasksRequest
     * @return ListRcaTasksResponse
     */
    CompletableFuture<ListRcaTasksResponse> listRcaTasks(ListRcaTasksRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves a paginated list of service association entries.</p>
     * 
     * @param request the request parameters of ListServiceRecords  ListServiceRecordsRequest
     * @return ListServiceRecordsResponse
     */
    CompletableFuture<ListServiceRecordsResponse> listServiceRecords(ListServiceRecordsRequest request);

    /**
     * <b>description</b> :
     * <p>Lists service tasks under an application by task type.</p>
     * <ul>
     * <li>type=heapdump: returns a list of heap dump tasks.</li>
     * <li>type=pprof: returns a list of pprof dumps (requires searchCondition).</li>
     * <li>type=live_debug_*: returns a list of corresponding LiveDebug tasks.
     * Supports pagination with nextToken and maxResults, and filtering with searchCondition.</li>
     * </ul>
     * 
     * @param request the request parameters of ListServiceTask  ListServiceTaskRequest
     * @return ListServiceTaskResponse
     */
    CompletableFuture<ListServiceTaskResponse> listServiceTask(ListServiceTaskRequest request);

    /**
     * @param request the request parameters of ListServices  ListServicesRequest
     * @return ListServicesResponse
     */
    CompletableFuture<ListServicesResponse> listServices(ListServicesRequest request);

    /**
     * @param request the request parameters of ListSiteMonitors  ListSiteMonitorsRequest
     * @return ListSiteMonitorsResponse
     */
    CompletableFuture<ListSiteMonitorsResponse> listSiteMonitors(ListSiteMonitorsRequest request);

    /**
     * @param request the request parameters of ListSubscriptionAndNotifyStrategies  ListSubscriptionAndNotifyStrategiesRequest
     * @return ListSubscriptionAndNotifyStrategiesResponse
     */
    CompletableFuture<ListSubscriptionAndNotifyStrategiesResponse> listSubscriptionAndNotifyStrategies(ListSubscriptionAndNotifyStrategiesRequest request);

    /**
     * @param request the request parameters of ListSubscriptions  ListSubscriptionsRequest
     * @return ListSubscriptionsResponse
     */
    CompletableFuture<ListSubscriptionsResponse> listSubscriptions(ListSubscriptionsRequest request);

    /**
     * @param request the request parameters of ListTagKeys  ListTagKeysRequest
     * @return ListTagKeysResponse
     */
    CompletableFuture<ListTagKeysResponse> listTagKeys(ListTagKeysRequest request);

    /**
     * @param request the request parameters of ListTagResources  ListTagResourcesRequest
     * @return ListTagResourcesResponse
     */
    CompletableFuture<ListTagResourcesResponse> listTagResources(ListTagResourcesRequest request);

    /**
     * @param request the request parameters of ListTagValues  ListTagValuesRequest
     * @return ListTagValuesResponse
     */
    CompletableFuture<ListTagValuesResponse> listTagValues(ListTagValuesRequest request);

    /**
     * @param request the request parameters of ListTasks  ListTasksRequest
     * @return ListTasksResponse
     */
    CompletableFuture<ListTasksResponse> listTasks(ListTasksRequest request);

    /**
     * <b>description</b> :
     * <p>Lists sessions.</p>
     * 
     * @param request the request parameters of ListThreads  ListThreadsRequest
     * @return ListThreadsResponse
     */
    CompletableFuture<ListThreadsResponse> listThreads(ListThreadsRequest request);

    /**
     * @param request the request parameters of ListTransformers  ListTransformersRequest
     * @return ListTransformersResponse
     */
    CompletableFuture<ListTransformersResponse> listTransformers(ListTransformersRequest request);

    /**
     * @param request the request parameters of ListUserNotifyHistories  ListUserNotifyHistoriesRequest
     * @return ListUserNotifyHistoriesResponse
     */
    CompletableFuture<ListUserNotifyHistoriesResponse> listUserNotifyHistories(ListUserNotifyHistoriesRequest request);

    /**
     * <b>description</b> :
     * <p>Queries installed add-on releases in the current region by workspace, add-on name, and environment type. Returns the release status, associated storage, and the entity query statement after intersecting with the entity types bound to the add-on.</p>
     * 
     * @param request the request parameters of ListWorkspaceAddonReleases  ListWorkspaceAddonReleasesRequest
     * @return ListWorkspaceAddonReleasesResponse
     */
    CompletableFuture<ListWorkspaceAddonReleasesResponse> listWorkspaceAddonReleases(ListWorkspaceAddonReleasesRequest request);

    /**
     * @param request the request parameters of ListWorkspaces  ListWorkspacesRequest
     * @return ListWorkspacesResponse
     */
    CompletableFuture<ListWorkspacesResponse> listWorkspaces(ListWorkspacesRequest request);

    /**
     * @param request the request parameters of ManageAlertRules  ManageAlertRulesRequest
     * @return ManageAlertRulesResponse
     */
    CompletableFuture<ManageAlertRulesResponse> manageAlertRules(ManageAlertRulesRequest request);

    /**
     * @param request the request parameters of MockSystemEvent  MockSystemEventRequest
     * @return MockSystemEventResponse
     */
    CompletableFuture<MockSystemEventResponse> mockSystemEvent(MockSystemEventRequest request);

    /**
     * @param request the request parameters of OpenCmsService  OpenCmsServiceRequest
     * @return OpenCmsServiceResponse
     */
    CompletableFuture<OpenCmsServiceResponse> openCmsService(OpenCmsServiceRequest request);

    /**
     * @param request the request parameters of PatchAlertRule  PatchAlertRuleRequest
     * @return PatchAlertRuleResponse
     */
    CompletableFuture<PatchAlertRuleResponse> patchAlertRule(PatchAlertRuleRequest request);

    /**
     * <b>description</b> :
     * <p>Compiles the candidate configuration and queries read-only samples grouped by dataset within a specified time window.</p>
     * 
     * @param request the request parameters of PreviewDataPipeline  PreviewDataPipelineRequest
     * @return PreviewDataPipelineResponse
     */
    CompletableFuture<PreviewDataPipelineResponse> previewDataPipeline(PreviewDataPipelineRequest request);

    /**
     * <b>description</b> :
     * <p>Renders the provided Go template content with the specified context data and returns the rendering results for each template. Supports previewing multiple templates simultaneously, such as title and content, to enable real-time preview in frontend template editors.</p>
     * 
     * @param request the request parameters of PreviewNotifyTemplate  PreviewNotifyTemplateRequest
     * @return PreviewNotifyTemplateResponse
     */
    CompletableFuture<PreviewNotifyTemplateResponse> previewNotifyTemplate(PreviewNotifyTemplateRequest request);

    /**
     * @param request the request parameters of ProxyApiForMemberAccount  ProxyApiForMemberAccountRequest
     * @return ProxyApiForMemberAccountResponse
     */
    CompletableFuture<ProxyApiForMemberAccountResponse> proxyApiForMemberAccount(ProxyApiForMemberAccountRequest request);

    /**
     * @param request the request parameters of PutIncidentCommand  PutIncidentCommandRequest
     * @return PutIncidentCommandResponse
     */
    CompletableFuture<PutIncidentCommandResponse> putIncidentCommand(PutIncidentCommandRequest request);

    /**
     * @param request the request parameters of PutWorkspace  PutWorkspaceRequest
     * @return PutWorkspaceResponse
     */
    CompletableFuture<PutWorkspaceResponse> putWorkspace(PutWorkspaceRequest request);

    /**
     * <b>description</b> :
     * <p>This topic provides an example of querying the list of alert templates. The response shows that the list contains two alert templates: <code>ECS_Template1</code> and <code>ECS_Template2</code>.</p>
     * 
     * @param request the request parameters of QueryAlertRules  QueryAlertRulesRequest
     * @return QueryAlertRulesResponse
     */
    CompletableFuture<QueryAlertRulesResponse> queryAlertRules(QueryAlertRulesRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves factual evidence from an entity profile based on observed anomalies or issues. You can restrict the cognitive dimension and time range.</p>
     * 
     * @param request the request parameters of QueryEntityPortrait  QueryEntityPortraitRequest
     * @return QueryEntityPortraitResponse
     */
    CompletableFuture<QueryEntityPortraitResponse> queryEntityPortrait(QueryEntityPortraitRequest request);

    /**
     * <b>description</b> :
     * <p>Answers a question based on an entity portrait and returns the facts, portraits, and behavioral directives cited in the answer.</p>
     * 
     * @param request the request parameters of ReflectEntityPortrait  ReflectEntityPortraitRequest
     * @return ReflectEntityPortraitResponse
     */
    CompletableFuture<ReflectEntityPortraitResponse> reflectEntityPortrait(ReflectEntityPortraitRequest request);

    /**
     * @param request the request parameters of RenderAlertMetric  RenderAlertMetricRequest
     * @return RenderAlertMetricResponse
     */
    CompletableFuture<RenderAlertMetricResponse> renderAlertMetric(RenderAlertMetricRequest request);

    /**
     * @param request the request parameters of ResendVerifyActivate  ResendVerifyActivateRequest
     * @return ResendVerifyActivateResponse
     */
    CompletableFuture<ResendVerifyActivateResponse> resendVerifyActivate(ResendVerifyActivateRequest request);

    /**
     * <b>description</b> :
     * <p>Resolves a specified incident and marks it as resolved.</p>
     * 
     * @param request the request parameters of ResolveIncident  ResolveIncidentRequest
     * @return ResolveIncidentResponse
     */
    CompletableFuture<ResolveIncidentResponse> resolveIncident(ResolveIncidentRequest request);

    /**
     * @param request the request parameters of SearchContext  SearchContextRequest
     * @return SearchContextResponse
     */
    CompletableFuture<SearchContextResponse> searchContext(SearchContextRequest request);

    /**
     * <b>description</b> :
     * <p>This topic provides an example on how to configure the Settings for a threshold-based alert rule for the <code>cpu_total</code> metric of the <code>i-uf6j91r34rnwawoo****</code> instance in the <code>acs_ecs_dashboard</code> namespace of Elastic Computing Service (ECS) server. The alert contact group for the alert rule is <code>ECS_Group</code>, the alert rule name is <code>test123</code>, the alert rule ID is <code>a151cd6023eacee2f0978e03863cc1697c89508****</code>, the statistical method for the Critical level is <code>Average</code>, the comparison operator for the Critical level is <code>GreaterThanOrEqualToThreshold</code>, the threshold for the Critical level is <code>90</code>, and the number of alert retry attempts for the Critical level is <code>3</code>.</p>
     * <blockquote>
     * <p>On August 15, 2024, Statistics validation is increased. The statistical value can only be the Statistics corresponding to the metric. For more information about how to obtain the value of this parameter, see <a href="https://www.alibabacloud.com/help/en/cms/support/appendix-1-metrics">Alibaba Cloud service monitoring metrics</a>.</p>
     * </blockquote>
     * 
     * @param request the request parameters of SearchMemories  SearchMemoriesRequest
     * @return SearchMemoriesResponse
     */
    CompletableFuture<SearchMemoriesResponse> searchMemories(SearchMemoriesRequest request);

    /**
     * @param request the request parameters of SendItsmVerifyCode  SendItsmVerifyCodeRequest
     * @return SendItsmVerifyCodeResponse
     */
    CompletableFuture<SendItsmVerifyCodeResponse> sendItsmVerifyCode(SendItsmVerifyCodeRequest request);

    /**
     * @param request the request parameters of SyncAlertRulesByGroup  SyncAlertRulesByGroupRequest
     * @return SyncAlertRulesByGroupResponse
     */
    CompletableFuture<SyncAlertRulesByGroupResponse> syncAlertRulesByGroup(SyncAlertRulesByGroupRequest request);

    /**
     * @param request the request parameters of SyncNotifyTargetFromV1  SyncNotifyTargetFromV1Request
     * @return SyncNotifyTargetFromV1Response
     */
    CompletableFuture<SyncNotifyTargetFromV1Response> syncNotifyTargetFromV1(SyncNotifyTargetFromV1Request request);

    /**
     * @param request the request parameters of SyncNotifyTargetFromV1Manually  SyncNotifyTargetFromV1ManuallyRequest
     * @return SyncNotifyTargetFromV1ManuallyResponse
     */
    CompletableFuture<SyncNotifyTargetFromV1ManuallyResponse> syncNotifyTargetFromV1Manually(SyncNotifyTargetFromV1ManuallyRequest request);

    /**
     * @param request the request parameters of TagResources  TagResourcesRequest
     * @return TagResourcesResponse
     */
    CompletableFuture<TagResourcesResponse> tagResources(TagResourcesRequest request);

    /**
     * @param request the request parameters of UnapplyAlertRuleTemplate  UnapplyAlertRuleTemplateRequest
     * @return UnapplyAlertRuleTemplateResponse
     */
    CompletableFuture<UnapplyAlertRuleTemplateResponse> unapplyAlertRuleTemplate(UnapplyAlertRuleTemplateRequest request);

    /**
     * @param request the request parameters of UntagResources  UntagResourcesRequest
     * @return UntagResourcesResponse
     */
    CompletableFuture<UntagResourcesResponse> untagResources(UntagResourcesRequest request);

    /**
     * @param request the request parameters of UpdateAddonRelease  UpdateAddonReleaseRequest
     * @return UpdateAddonReleaseResponse
     */
    CompletableFuture<UpdateAddonReleaseResponse> updateAddonRelease(UpdateAddonReleaseRequest request);

    /**
     * @param request the request parameters of UpdateAggTaskGroup  UpdateAggTaskGroupRequest
     * @return UpdateAggTaskGroupResponse
     */
    CompletableFuture<UpdateAggTaskGroupResponse> updateAggTaskGroup(UpdateAggTaskGroupRequest request);

    /**
     * @param request the request parameters of UpdateAggTaskGroupStatus  UpdateAggTaskGroupStatusRequest
     * @return UpdateAggTaskGroupStatusResponse
     */
    CompletableFuture<UpdateAggTaskGroupStatusResponse> updateAggTaskGroupStatus(UpdateAggTaskGroupStatusRequest request);

    /**
     * @param request the request parameters of UpdateAlertAction  UpdateAlertActionRequest
     * @return UpdateAlertActionResponse
     */
    CompletableFuture<UpdateAlertActionResponse> updateAlertAction(UpdateAlertActionRequest request);

    /**
     * <b>description</b> :
     * <p>Updates the integration configuration.</p>
     * 
     * @param request the request parameters of UpdateAlertEventIntegrationPolicy  UpdateAlertEventIntegrationPolicyRequest
     * @return UpdateAlertEventIntegrationPolicyResponse
     */
    CompletableFuture<UpdateAlertEventIntegrationPolicyResponse> updateAlertEventIntegrationPolicy(UpdateAlertEventIntegrationPolicyRequest request);

    /**
     * <b>description</b> :
     * <p>Updates the integration key.</p>
     * 
     * @param request the request parameters of UpdateAlertEventIntegrationPolicyToken  UpdateAlertEventIntegrationPolicyTokenRequest
     * @return UpdateAlertEventIntegrationPolicyTokenResponse
     */
    CompletableFuture<UpdateAlertEventIntegrationPolicyTokenResponse> updateAlertEventIntegrationPolicyToken(UpdateAlertEventIntegrationPolicyTokenRequest request);

    /**
     * @param request the request parameters of UpdateAlertNotifyTemplate  UpdateAlertNotifyTemplateRequest
     * @return UpdateAlertNotifyTemplateResponse
     */
    CompletableFuture<UpdateAlertNotifyTemplateResponse> updateAlertNotifyTemplate(UpdateAlertNotifyTemplateRequest request);

    /**
     * @param request the request parameters of UpdateAlertRobot  UpdateAlertRobotRequest
     * @return UpdateAlertRobotResponse
     */
    CompletableFuture<UpdateAlertRobotResponse> updateAlertRobot(UpdateAlertRobotRequest request);

    /**
     * @param request the request parameters of UpdateAlertRule  UpdateAlertRuleRequest
     * @return UpdateAlertRuleResponse
     */
    CompletableFuture<UpdateAlertRuleResponse> updateAlertRule(UpdateAlertRuleRequest request);

    /**
     * @param request the request parameters of UpdateAlertRuleTemplate  UpdateAlertRuleTemplateRequest
     * @return UpdateAlertRuleTemplateResponse
     */
    CompletableFuture<UpdateAlertRuleTemplateResponse> updateAlertRuleTemplate(UpdateAlertRuleTemplateRequest request);

    /**
     * @param request the request parameters of UpdateAlertRuleTemplateArmsSync  UpdateAlertRuleTemplateArmsSyncRequest
     * @return UpdateAlertRuleTemplateArmsSyncResponse
     */
    CompletableFuture<UpdateAlertRuleTemplateArmsSyncResponse> updateAlertRuleTemplateArmsSync(UpdateAlertRuleTemplateArmsSyncRequest request);

    /**
     * @param request the request parameters of UpdateAlertWebhook  UpdateAlertWebhookRequest
     * @return UpdateAlertWebhookResponse
     */
    CompletableFuture<UpdateAlertWebhookResponse> updateAlertWebhook(UpdateAlertWebhookRequest request);

    /**
     * @param request the request parameters of UpdateBizTrace  UpdateBizTraceRequest
     * @return UpdateBizTraceResponse
     */
    CompletableFuture<UpdateBizTraceResponse> updateBizTrace(UpdateBizTraceRequest request);

    /**
     * @param request the request parameters of UpdateContact  UpdateContactRequest
     * @return UpdateContactResponse
     */
    CompletableFuture<UpdateContactResponse> updateContact(UpdateContactRequest request);

    /**
     * @param request the request parameters of UpdateContactGroup  UpdateContactGroupRequest
     * @return UpdateContactGroupResponse
     */
    CompletableFuture<UpdateContactGroupResponse> updateContactGroup(UpdateContactGroupRequest request);

    /**
     * @param request the request parameters of UpdateContext  UpdateContextRequest
     * @return UpdateContextResponse
     */
    CompletableFuture<UpdateContextResponse> updateContext(UpdateContextRequest request);

    /**
     * <b>description</b> :
     * <p>Only Alibaba Cloud accounts that have activated Network Analysis and Monitoring can create one-time detection tasks.
     * This topic provides an example on how to create a one-time detection task. The task is named <code>task1</code>, the detection address is <code>http://www.aliyun.com</code>, the detection type is <code>HTTP</code>, and the number of detection points is <code>1</code>.</p>
     * 
     * @param request the request parameters of UpdateContextStore  UpdateContextStoreRequest
     * @return UpdateContextStoreResponse
     */
    CompletableFuture<UpdateContextStoreResponse> updateContextStore(UpdateContextStoreRequest request);

    /**
     * <b>description</b> :
     * <p>Modifies the specified data pipeline by using a full candidate configuration.</p>
     * 
     * @param request the request parameters of UpdateDataPipeline  UpdateDataPipelineRequest
     * @return UpdateDataPipelineResponse
     */
    CompletableFuture<UpdateDataPipelineResponse> updateDataPipeline(UpdateDataPipelineRequest request);

    /**
     * @param request the request parameters of UpdateDataset  UpdateDatasetRequest
     * @return UpdateDatasetResponse
     */
    CompletableFuture<UpdateDatasetResponse> updateDataset(UpdateDatasetRequest request);

    /**
     * @param request the request parameters of UpdateDeliveryTask  UpdateDeliveryTaskRequest
     * @return UpdateDeliveryTaskResponse
     */
    CompletableFuture<UpdateDeliveryTaskResponse> updateDeliveryTask(UpdateDeliveryTaskRequest request);

    /**
     * <b>description</b> :
     * <p>Updates a digital employee.</p>
     * 
     * @param request the request parameters of UpdateDigitalEmployee  UpdateDigitalEmployeeRequest
     * @return UpdateDigitalEmployeeResponse
     */
    CompletableFuture<UpdateDigitalEmployeeResponse> updateDigitalEmployee(UpdateDigitalEmployeeRequest request);

    /**
     * <b>description</b> :
     * <p>Updates a skill.</p>
     * 
     * @param request the request parameters of UpdateDigitalEmployeeSkill  UpdateDigitalEmployeeSkillRequest
     * @return UpdateDigitalEmployeeSkillResponse
     */
    CompletableFuture<UpdateDigitalEmployeeSkillResponse> updateDigitalEmployeeSkill(UpdateDigitalEmployeeSkillRequest request);

    /**
     * @param request the request parameters of UpdateEscalationPolicy  UpdateEscalationPolicyRequest
     * @return UpdateEscalationPolicyResponse
     */
    CompletableFuture<UpdateEscalationPolicyResponse> updateEscalationPolicy(UpdateEscalationPolicyRequest request);

    /**
     * @param request the request parameters of UpdateEvaluationTask  UpdateEvaluationTaskRequest
     * @return UpdateEvaluationTaskResponse
     */
    CompletableFuture<UpdateEvaluationTaskResponse> updateEvaluationTask(UpdateEvaluationTaskRequest request);

    /**
     * @param request the request parameters of UpdateIntegrationPolicy  UpdateIntegrationPolicyRequest
     * @return UpdateIntegrationPolicyResponse
     */
    CompletableFuture<UpdateIntegrationPolicyResponse> updateIntegrationPolicy(UpdateIntegrationPolicyRequest request);

    /**
     * <b>description</b> :
     * <p>Updates the configuration of a specified silence policy. If maintainWindowName is empty, the original name is retained. The description, filterSetting, effective, effectTimeRange, startTime, and endTime fields are updated based on the values in the request body. If these fields are not provided, they are set to empty. Call GetMaintainWindow to obtain the current configuration before you submit modifications.
     * This operation does not modify the enabled status of the policy. To enable or pause the policy, call EnableMaintainWindow or DisableMaintainWindow. The time configuration validation is the same as that of CreateMaintainWindow. If the policy name is duplicated within the same workspace, InvalidParameterValue is returned. If the specified silence policy does not exist, ResourceNotFound is returned.</p>
     * 
     * @param request the request parameters of UpdateMaintainWindow  UpdateMaintainWindowRequest
     * @return UpdateMaintainWindowResponse
     */
    CompletableFuture<UpdateMaintainWindowResponse> updateMaintainWindow(UpdateMaintainWindowRequest request);

    /**
     * <b>description</b> :
     * <p>Modifies the native YAML, open-source version, OTLP receiving protocols, TLS credential references, or customer self-monitoring delivery configurations of a specified instance, or requests to restore the previous running configuration.</p>
     * 
     * @param request the request parameters of UpdateManagedCollector  UpdateManagedCollectorRequest
     * @return UpdateManagedCollectorResponse
     */
    CompletableFuture<UpdateManagedCollectorResponse> updateManagedCollector(UpdateManagedCollectorRequest request);

    /**
     * @param request the request parameters of UpdateMemory  UpdateMemoryRequest
     * @return UpdateMemoryResponse
     */
    CompletableFuture<UpdateMemoryResponse> updateMemory(UpdateMemoryRequest request);

    /**
     * @param request the request parameters of UpdateMemoryStore  UpdateMemoryStoreRequest
     * @return UpdateMemoryStoreResponse
     */
    CompletableFuture<UpdateMemoryStoreResponse> updateMemoryStore(UpdateMemoryStoreRequest request);

    /**
     * @param request the request parameters of UpdateMission  UpdateMissionRequest
     * @return UpdateMissionResponse
     */
    CompletableFuture<UpdateMissionResponse> updateMission(UpdateMissionRequest request);

    /**
     * <b>description</b> :
     * <p>Updates a notification policy by using the workspace and the request body that includes the UUID and version. The version is an optimistic lock version number and must match the current record in the backend. Otherwise, an OptimisticLockFailed error is returned. After the update succeeds, the latest policy details are returned.</p>
     * 
     * @param request the request parameters of UpdateNotifyPolicy  UpdateNotifyPolicyRequest
     * @return UpdateNotifyPolicyResponse
     */
    CompletableFuture<UpdateNotifyPolicyResponse> updateNotifyPolicy(UpdateNotifyPolicyRequest request);

    /**
     * @param request the request parameters of UpdateNotifyStrategy  UpdateNotifyStrategyRequest
     * @return UpdateNotifyStrategyResponse
     */
    CompletableFuture<UpdateNotifyStrategyResponse> updateNotifyStrategy(UpdateNotifyStrategyRequest request);

    /**
     * <b>description</b> :
     * <p>Creates an on-call schedule.</p>
     * 
     * @param request the request parameters of UpdateOncallSchedule  UpdateOncallScheduleRequest
     * @return UpdateOncallScheduleResponse
     */
    CompletableFuture<UpdateOncallScheduleResponse> updateOncallSchedule(UpdateOncallScheduleRequest request);

    /**
     * @param request the request parameters of UpdatePipeline  UpdatePipelineRequest
     * @return UpdatePipelineResponse
     */
    CompletableFuture<UpdatePipelineResponse> updatePipeline(UpdatePipelineRequest request);

    /**
     * <b>description</b> :
     * <p>Updates the information of a Prometheus instance.</p>
     * 
     * @param request the request parameters of UpdatePrometheusInstance  UpdatePrometheusInstanceRequest
     * @return UpdatePrometheusInstanceResponse
     */
    CompletableFuture<UpdatePrometheusInstanceResponse> updatePrometheusInstance(UpdatePrometheusInstanceRequest request);

    /**
     * @param request the request parameters of UpdatePrometheusUserSetting  UpdatePrometheusUserSettingRequest
     * @return UpdatePrometheusUserSettingResponse
     */
    CompletableFuture<UpdatePrometheusUserSettingResponse> updatePrometheusUserSetting(UpdatePrometheusUserSettingRequest request);

    /**
     * <b>description</b> :
     * <p>Updates the information of a Prometheus view instance.</p>
     * 
     * @param request the request parameters of UpdatePrometheusView  UpdatePrometheusViewRequest
     * @return UpdatePrometheusViewResponse
     */
    CompletableFuture<UpdatePrometheusViewResponse> updatePrometheusView(UpdatePrometheusViewRequest request);

    /**
     * @param request the request parameters of UpdateService  UpdateServiceRequest
     * @return UpdateServiceResponse
     */
    CompletableFuture<UpdateServiceResponse> updateService(UpdateServiceRequest request);

    /**
     * <b>description</b> :
     * <p>Updates an existing service association entry.</p>
     * 
     * @param request the request parameters of UpdateServiceRecord  UpdateServiceRecordRequest
     * @return UpdateServiceRecordResponse
     */
    CompletableFuture<UpdateServiceRecordResponse> updateServiceRecord(UpdateServiceRecordRequest request);

    /**
     * @param request the request parameters of UpdateSiteMonitor  UpdateSiteMonitorRequest
     * @return UpdateSiteMonitorResponse
     */
    CompletableFuture<UpdateSiteMonitorResponse> updateSiteMonitor(UpdateSiteMonitorRequest request);

    /**
     * @param request the request parameters of UpdateSubscription  UpdateSubscriptionRequest
     * @return UpdateSubscriptionResponse
     */
    CompletableFuture<UpdateSubscriptionResponse> updateSubscription(UpdateSubscriptionRequest request);

    /**
     * @param request the request parameters of UpdateSubscriptionAndNotifyStrategy  UpdateSubscriptionAndNotifyStrategyRequest
     * @return UpdateSubscriptionAndNotifyStrategyResponse
     */
    CompletableFuture<UpdateSubscriptionAndNotifyStrategyResponse> updateSubscriptionAndNotifyStrategy(UpdateSubscriptionAndNotifyStrategyRequest request);

    /**
     * <b>description</b> :
     * <p>Updates a session.</p>
     * 
     * @param request the request parameters of UpdateThread  UpdateThreadRequest
     * @return UpdateThreadResponse
     */
    CompletableFuture<UpdateThreadResponse> updateThread(UpdateThreadRequest request);

    /**
     * @param request the request parameters of UpdateTransformer  UpdateTransformerRequest
     * @return UpdateTransformerResponse
     */
    CompletableFuture<UpdateTransformerResponse> updateTransformer(UpdateTransformerRequest request);

    /**
     * @param request the request parameters of UpdateTransformerSortId  UpdateTransformerSortIdRequest
     * @return UpdateTransformerSortIdResponse
     */
    CompletableFuture<UpdateTransformerSortIdResponse> updateTransformerSortId(UpdateTransformerSortIdRequest request);

    /**
     * <b>description</b> :
     * <p>Updates the configuration of a Umodel.</p>
     * 
     * @param request the request parameters of UpdateUmodel  UpdateUmodelRequest
     * @return UpdateUmodelResponse
     */
    CompletableFuture<UpdateUmodelResponse> updateUmodel(UpdateUmodelRequest request);

    /**
     * @param request the request parameters of UpsertUmodelCommonSchemaRef  UpsertUmodelCommonSchemaRefRequest
     * @return UpsertUmodelCommonSchemaRefResponse
     */
    CompletableFuture<UpsertUmodelCommonSchemaRefResponse> upsertUmodelCommonSchemaRef(UpsertUmodelCommonSchemaRefRequest request);

    /**
     * @param request the request parameters of UpsertUmodelData  UpsertUmodelDataRequest
     * @return UpsertUmodelDataResponse
     */
    CompletableFuture<UpsertUmodelDataResponse> upsertUmodelData(UpsertUmodelDataRequest request);

    /**
     * @param request the request parameters of VerifyItsmOperator  VerifyItsmOperatorRequest
     * @return VerifyItsmOperatorResponse
     */
    CompletableFuture<VerifyItsmOperatorResponse> verifyItsmOperator(VerifyItsmOperatorRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the on-call calendar. Returns the on-call arrangements for a specified on-call schedule within the queried date range. The response is grouped by shift name, where each key is a shift name and the value is a list of on-call periods for that shift. Each period includes the on-call contact and the start and end times.</p>
     * 
     * @param request the request parameters of ViewOncallSchedule  ViewOncallScheduleRequest
     * @return ViewOncallScheduleResponse
     */
    CompletableFuture<ViewOncallScheduleResponse> viewOncallSchedule(ViewOncallScheduleRequest request);

    /**
     * <b>description</b> :
     * <p>Writes inspection raw text or architecture documents to an entity profile. For architecture documents, fact extraction is completed before this call returns, and summary refresh starts immediately.</p>
     * 
     * @param request the request parameters of WriteEntityPortrait  WriteEntityPortraitRequest
     * @return WriteEntityPortraitResponse
     */
    CompletableFuture<WriteEntityPortraitResponse> writeEntityPortrait(WriteEntityPortraitRequest request);

}
