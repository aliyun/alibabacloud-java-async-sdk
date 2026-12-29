// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentloop20260520;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.agentloop20260520.models.*;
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
     * <h2>Request description</h2>
     * <ul>
     * <li>PUT /agentspace/{agentSpace}/audit/sources/{type}/{instanceID} contains only three required path parameters. It does not include a JSON request body or query parameters.</li>
     * <li>Isolation is based on the complete tenant key consisting of user_id, agent_space, and region_id. The agentSpace parameter is obtained from the path. The user ID and region are obtained from the trusted identity headers of the gateway. The region header is X-Acs-System-Region-Id and cannot be overridden by the request body or query parameters. The service verifies the access permissions and region matching for the AgentSpace.</li>
     * <li>If type is set to gateway, only configJson.audit_enabled_gateway_instances is modified. If type is set to trace, only configJson.audit_enabled_trace_apps is modified. Other fields in the configuration are retained.</li>
     * <li>Each list can contain up to 100 different objects. The total number of UTF-8 bytes for all IDs after normalization cannot exceed 8,192. If the list limit is exceeded after the addition, a 400 InvalidParameter.Config error is returned. These limits are verified by the backend.</li>
     * <li>An HTTP 204 response with no response body indicates that the member is already in the selected state. The configuration is written upon the first addition. Repeated additions also return 204 without duplicate writes.</li>
     * <li>The addition only modifies the list membership and does not indicate the synchronous start of a transformation task. The coordinator subsequently processes task changes asynchronously. A 204 response does not mean that the task has started or is running normally.</li>
     * <li>The error response is an ErrorResponse object containing requestId (the value of the request ID header, which may be an empty string if missing), code, and message. Error HTTP status codes and response bodies are passed through as-is from the backend.</li>
     * </ul>
     * 
     * @param request the request parameters of AddAuditConversionSource  AddAuditConversionSourceRequest
     * @return AddAuditConversionSourceResponse
     */
    CompletableFuture<AddAuditConversionSourceResponse> addAuditConversionSource(AddAuditConversionSourceRequest request);

    /**
     * @param request the request parameters of AddDatasetData  AddDatasetDataRequest
     * @return AddDatasetDataResponse
     */
    CompletableFuture<AddDatasetDataResponse> addDatasetData(AddDatasetDataRequest request);

    /**
     * @param request the request parameters of CancelPipelineRun  CancelPipelineRunRequest
     * @return CancelPipelineRunResponse
     */
    CompletableFuture<CancelPipelineRunResponse> cancelPipelineRun(CancelPipelineRunRequest request);

    /**
     * @param request the request parameters of CreateAgentSpace  CreateAgentSpaceRequest
     * @return CreateAgentSpaceResponse
     */
    CompletableFuture<CreateAgentSpaceResponse> createAgentSpace(CreateAgentSpaceRequest request);

    /**
     * <b>description</b> :
     * <p>Before calling this operation, initialize <code>agentloop_bot</code> by using <code>CreateLoopieAgent</code> and call <code>CreateLoopieThread</code> to obtain the <code>threadId</code>. Use <code>action=create</code> for both the first question and follow-up questions. Read SSE events one by one, parse the JSON in <code>data</code>, and concatenate the text fragments in <code>messages[].contents[]</code> in order. Failures before the stream starts are returned as HTTP error responses. After the stream starts, you must handle <code>error</code> events.
     * Sending concurrent <code>create</code> requests in the same session aborts the previous generation. Disconnecting does not actively stop the conversation. To reconnect, set the action to <code>reconnect</code>. To stop, set the action to <code>stop</code>.</p>
     * 
     * @param request the request parameters of CreateChat  CreateChatRequest
     * @return CreateChatResponse
     */
    CompletableFuture<CreateChatResponse> createChat(CreateChatRequest request);

    CompletableFuture<CreateChatResponse> createChatWithRequestBody(CreateChatRequest request, RequestBody requestBody);

<ReturnT> CompletableFuture<ReturnT> createChatWithAsyncResponseHandler(CreateChatRequest request, AsyncResponseHandler<CreateChatResponse, ReturnT> responseHandler);

    ResponseIterable<CreateChatResponseBody> createChatWithResponseIterable(CreateChatRequest request);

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
     * @param request the request parameters of CreateDataset  CreateDatasetRequest
     * @return CreateDatasetResponse
     */
    CompletableFuture<CreateDatasetResponse> createDataset(CreateDatasetRequest request);

    /**
     * @param request the request parameters of CreateDatasetVersion  CreateDatasetVersionRequest
     * @return CreateDatasetVersionResponse
     */
    CompletableFuture<CreateDatasetVersionResponse> createDatasetVersion(CreateDatasetVersionRequest request);

    /**
     * <b>description</b> :
     * <p>Calls CreateEvaluationTask to create an evaluation task in a specified AgentSpace. The server verifies AgentSpace permissions, initializes evaluation result storage, checks the uniqueness of the task name, and asynchronously creates and executes an EvaluationRun based on taskMode and runStrategies.
     * This operation is applicable for running built-in or custom evaluators on Trace, Dataset, or SLS Log data. It supports two execution strategies: historical backfill and continuous evaluation.</p>
     * 
     * @param request the request parameters of CreateEvaluationTask  CreateEvaluationTaskRequest
     * @return CreateEvaluationTaskResponse
     */
    CompletableFuture<CreateEvaluationTaskResponse> createEvaluationTask(CreateEvaluationTaskRequest request);

    /**
     * @param request the request parameters of CreateEvaluator  CreateEvaluatorRequest
     * @return CreateEvaluatorResponse
     */
    CompletableFuture<CreateEvaluatorResponse> createEvaluator(CreateEvaluatorRequest request);

    /**
     * @param request the request parameters of CreateEvaluatorSkill  CreateEvaluatorSkillRequest
     * @return CreateEvaluatorSkillResponse
     */
    CompletableFuture<CreateEvaluatorSkillResponse> createEvaluatorSkill(CreateEvaluatorSkillRequest request);

    /**
     * <b>description</b> :
     * <p>Calls CreateExperimentPlan to create an experiment plan in a specified AgentSpace. This operation is used to define the configuration for an offline or online experiment, including the data source, optional evaluators, and experiment groups required for online experiments. After the plan is created, call CreateExperimentRun to initiate the execution.</p>
     * 
     * @param request the request parameters of CreateExperimentPlan  CreateExperimentPlanRequest
     * @return CreateExperimentPlanResponse
     */
    CompletableFuture<CreateExperimentPlanResponse> createExperimentPlan(CreateExperimentPlanRequest request);

    /**
     * <b>description</b> :
     * <p>Calls CreateExperimentRun to initiate an experiment run based on an existing experiment plan. For online experiments, you typically only need to pass <code>experimentPlanId</code>. For offline experiments, you must pass <code>offlineExperiments</code> (1 to 5).</p>
     * 
     * @param request the request parameters of CreateExperimentRun  CreateExperimentRunRequest
     * @return CreateExperimentRunResponse
     */
    CompletableFuture<CreateExperimentRunResponse> createExperimentRun(CreateExperimentRunRequest request);

    /**
     * @param request the request parameters of CreateGym  CreateGymRequest
     * @return CreateGymResponse
     */
    CompletableFuture<CreateGymResponse> createGym(CreateGymRequest request);

    /**
     * <b>description</b> :
     * <p>Call this operation once before using the global assistant for the first time, and set name to agentloop_bot. Repeatedly creating an agent with the same name under the same Alibaba Cloud account returns a success response and retains the existing configurations. After creation, you can call GetLoopieAgent to query the agent or call CreateLoopieThread to create a session.</p>
     * 
     * @param request the request parameters of CreateLoopieAgent  CreateLoopieAgentRequest
     * @return CreateLoopieAgentResponse
     */
    CompletableFuture<CreateLoopieAgentResponse> createLoopieAgent(CreateLoopieAgentRequest request);

    /**
     * <b>description</b> :
     * <p>Before the expire time, submit a form to the host by using OSS PostObject in multipart/form-data format, and ensure that the file field is placed at the end. The form key is the dir concatenated with the file name. The artifact path used for subsequent queries and downloads is the artifactPath concatenated with the file name. The file size cannot exceed maxSize. Files with the same name in the same directory are overwritten. Use a unique subdirectory or file name, keep the upload credentials secure, and do not write them to logs.</p>
     * 
     * @param request the request parameters of CreateLoopieArtifactUploadToken  CreateLoopieArtifactUploadTokenRequest
     * @return CreateLoopieArtifactUploadTokenResponse
     */
    CompletableFuture<CreateLoopieArtifactUploadTokenResponse> createLoopieArtifactUploadToken(CreateLoopieArtifactUploadTokenRequest request);

    /**
     * <b>description</b> :
     * <p>Before using this operation for the first time, call <code>CreateLoopieAgent</code> to initialize <code>agentloop_bot</code>. In <code>attributes</code>, <code>agentspace</code>, <code>entry_type</code> (fixed to <code>global_assistant</code>), and <code>business_region</code> are required. Save the returned <code>threadId</code> and reuse it in subsequent conversations. Repeated calls create multiple sessions.</p>
     * 
     * @param request the request parameters of CreateLoopieThread  CreateLoopieThreadRequest
     * @return CreateLoopieThreadResponse
     */
    CompletableFuture<CreateLoopieThreadResponse> createLoopieThread(CreateLoopieThreadRequest request);

    /**
     * @param request the request parameters of CreateMultiModalTask  CreateMultiModalTaskRequest
     * @return CreateMultiModalTaskResponse
     */
    CompletableFuture<CreateMultiModalTaskResponse> createMultiModalTask(CreateMultiModalTaskRequest request);

    /**
     * <b>description</b> :
     * <p>Creates an optimization project and prepares associated resources. Returns 400 InvalidParameter if a parameter is invalid, 404 AgentSpaceNotExist if the space does not exist, and 409 OptimizationProjectAlreadyExist if the name or canonicalized dataset key is already in use. Returns 409 IdempotentParameterMismatch if the same token is used for different requests. Returns 409 OptimizationProjectConflict if a resource status conflict occurs, and 409 AgentSpaceOperationInProgress if the AgentSpace is processing other resource operations. The error response includes requestId, code, and message.</p>
     * 
     * @param request the request parameters of CreateOptimizationProject  CreateOptimizationProjectRequest
     * @return CreateOptimizationProjectResponse
     */
    CompletableFuture<CreateOptimizationProjectResponse> createOptimizationProject(CreateOptimizationProjectRequest request);

    /**
     * @param request the request parameters of CreateOptimizeRun  CreateOptimizeRunRequest
     * @return CreateOptimizeRunResponse
     */
    CompletableFuture<CreateOptimizeRunResponse> createOptimizeRun(CreateOptimizeRunRequest request);

    /**
     * @param request the request parameters of CreateOptimizeTask  CreateOptimizeTaskRequest
     * @return CreateOptimizeTaskResponse
     */
    CompletableFuture<CreateOptimizeTaskResponse> createOptimizeTask(CreateOptimizeTaskRequest request);

    /**
     * <b>description</b> :
     * <h2>OSS import</h2>
     * <ul>
     * <li>Set <code>source.type</code> to <code>oss</code>, and specify <code>format</code>, <code>region</code>, <code>roleArn</code>, and <code>uri</code> in <code>source.oss</code>. Omit <code>source.inputFields</code>. For <code>formatOptions</code>, you can only omit it or pass an empty object <code>{}</code>.</li>
     * <li>Valid values for <code>format</code>: <code>media</code> (audio and video), <code>mcap</code> (MCAP), and <code>lerobot</code> (LeRobot). To import data directly, set <code>pipeline.nodes</code> to <code>[]</code>. Audio and video (<code>media</code>) and MCAP (<code>mcap</code>) only support the <code>where</code>, <code>extend</code>, and <code>project</code> row-by-row processing nodes. The <code>id</code> of each node must be non-empty and unique within the same pipeline.</li>
     * <li>Set <code>sink.type</code> to <code>dataset</code>, and specify an existing dataset in the same agent space by using <code>sink.dataset</code>. The destination dataset must contain all output fields, and the field types must be compatible. You can call <code>PreviewPipeline</code> to view the output fields first.</li>
     * <li>Set <code>executePolicy.mode</code> to <code>RunOnce</code>. You can omit <code>runOnce</code>. OSS import ignores time windows. If a time field is passed, the value must be an integer.</li>
     * <li>The import scope is re-determined upon submission. During formal execution, the service first checks whether the audio, video, and MCAP files exist, are non-empty, and are readable, and then processes each record. A successful preview does not guarantee that the files can be imported.</li>
     * <li>A successful creation indicates that the asynchronous task has been accepted. Use the pipeline name to call <code>ListPipelineRuns</code> to query the import progress and results.</li>
     * </ul>
     * <h3>Sample OSS creation request</h3>
     * <pre><code class="language-json">{
     *   &quot;pipelineName&quot;: &quot;robot_import_example&quot;,
     *   &quot;pipeline&quot;: {&quot;nodes&quot;: []},
     *   &quot;source&quot;: {&quot;type&quot;: &quot;oss&quot;, &quot;oss&quot;: {&quot;format&quot;: &quot;lerobot&quot;, &quot;region&quot;: &quot;cn-beijing&quot;, &quot;roleArn&quot;: &quot;acs:ram::1234567890123456:role/oss-reader&quot;, &quot;uri&quot;: &quot;oss://example-bucket/robot-datasets/&quot;}},
     *   &quot;sink&quot;: {&quot;type&quot;: &quot;dataset&quot;, &quot;dataset&quot;: {&quot;agentSpace&quot;: &quot;my-agent-space&quot;, &quot;dataset&quot;: &quot;robot-import-target&quot;}},
     *   &quot;executePolicy&quot;: {&quot;mode&quot;: &quot;RunOnce&quot;}
     * }
     * </code></pre>
     * 
     * @param request the request parameters of CreatePipeline  CreatePipelineRequest
     * @return CreatePipelineResponse
     */
    CompletableFuture<CreatePipelineResponse> createPipeline(CreatePipelineRequest request);

    /**
     * @param request the request parameters of DeleteAgentSpace  DeleteAgentSpaceRequest
     * @return DeleteAgentSpaceResponse
     */
    CompletableFuture<DeleteAgentSpaceResponse> deleteAgentSpace(DeleteAgentSpaceRequest request);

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
     * @param request the request parameters of DeleteDataset  DeleteDatasetRequest
     * @return DeleteDatasetResponse
     */
    CompletableFuture<DeleteDatasetResponse> deleteDataset(DeleteDatasetRequest request);

    /**
     * @param request the request parameters of DeleteDatasetVersion  DeleteDatasetVersionRequest
     * @return DeleteDatasetVersionResponse
     */
    CompletableFuture<DeleteDatasetVersionResponse> deleteDatasetVersion(DeleteDatasetVersionRequest request);

    /**
     * @param request the request parameters of DeleteEvaluationRun  DeleteEvaluationRunRequest
     * @return DeleteEvaluationRunResponse
     */
    CompletableFuture<DeleteEvaluationRunResponse> deleteEvaluationRun(DeleteEvaluationRunRequest request);

    /**
     * @param request the request parameters of DeleteEvaluationTask  DeleteEvaluationTaskRequest
     * @return DeleteEvaluationTaskResponse
     */
    CompletableFuture<DeleteEvaluationTaskResponse> deleteEvaluationTask(DeleteEvaluationTaskRequest request);

    /**
     * @param request the request parameters of DeleteEvaluator  DeleteEvaluatorRequest
     * @return DeleteEvaluatorResponse
     */
    CompletableFuture<DeleteEvaluatorResponse> deleteEvaluator(DeleteEvaluatorRequest request);

    /**
     * @param request the request parameters of DeleteEvaluatorSkill  DeleteEvaluatorSkillRequest
     * @return DeleteEvaluatorSkillResponse
     */
    CompletableFuture<DeleteEvaluatorSkillResponse> deleteEvaluatorSkill(DeleteEvaluatorSkillRequest request);

    /**
     * <b>description</b> :
     * <p>Calls DeleteExperimentPlan to delete a specified experiment plan. After deletion, no new executions can be initiated based on this plan. Existing experiment records can still be queried.</p>
     * 
     * @param request the request parameters of DeleteExperimentPlan  DeleteExperimentPlanRequest
     * @return DeleteExperimentPlanResponse
     */
    CompletableFuture<DeleteExperimentPlanResponse> deleteExperimentPlan(DeleteExperimentPlanRequest request);

    /**
     * <b>description</b> :
     * <p>Calls DeleteExperimentRun to delete a specified experiment run record. Deleting a record does not delete the experiment plan to which it belongs.</p>
     * 
     * @param request the request parameters of DeleteExperimentRun  DeleteExperimentRunRequest
     * @return DeleteExperimentRunResponse
     */
    CompletableFuture<DeleteExperimentRunResponse> deleteExperimentRun(DeleteExperimentRunRequest request);

    /**
     * @param request the request parameters of DeleteGym  DeleteGymRequest
     * @return DeleteGymResponse
     */
    CompletableFuture<DeleteGymResponse> deleteGym(DeleteGymRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a project and its self-managed exclusive nodes by name. By default, self-managed exclusive datasets are also deleted. External or shared resources are retained. If a project with the same name is recreated, subsequent requests apply to the new project. Returns deleted=true even if the project is already deleted or does not exist. Returns 404 AgentSpaceNotExist if the AgentSpace does not exist. Returns 409 OptimizationProjectConflict if a resource status conflict occurs, or 409 AgentSpaceOperationInProgress if the AgentSpace is processing other resource operations. The error response includes requestId, code, and message.</p>
     * 
     * @param request the request parameters of DeleteOptimizationProject  DeleteOptimizationProjectRequest
     * @return DeleteOptimizationProjectResponse
     */
    CompletableFuture<DeleteOptimizationProjectResponse> deleteOptimizationProject(DeleteOptimizationProjectRequest request);

    /**
     * @param request the request parameters of DeleteOptimizeTask  DeleteOptimizeTaskRequest
     * @return DeleteOptimizeTaskResponse
     */
    CompletableFuture<DeleteOptimizeTaskResponse> deleteOptimizeTask(DeleteOptimizeTaskRequest request);

    /**
     * @param request the request parameters of DeletePipeline  DeletePipelineRequest
     * @return DeletePipelineResponse
     */
    CompletableFuture<DeletePipelineResponse> deletePipeline(DeletePipelineRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a single draft or published snapshot of a specified AgentSpace by draft ID. If the draft does not exist, the operation still returns a success response, and the deleted field indicates whether a record was actually deleted.</p>
     * 
     * @param request the request parameters of DeletePipelineDraft  DeletePipelineDraftRequest
     * @return DeletePipelineDraftResponse
     */
    CompletableFuture<DeletePipelineDraftResponse> deletePipelineDraft(DeletePipelineDraftRequest request);

    /**
     * @param request the request parameters of DescribeRegions  DescribeRegionsRequest
     * @return DescribeRegionsResponse
     */
    CompletableFuture<DescribeRegionsResponse> describeRegions(DescribeRegionsRequest request);

    /**
     * <b>description</b> :
     * <p>Calls CreateEvaluationTask to create an evaluation task in a specified AgentSpace. The server validates AgentSpace permissions, initializes evaluation result storage, checks task name uniqueness, and asynchronously creates and executes an EvaluationRun based on <code>taskMode</code> and <code>runStrategies</code>.
     * This operation is applicable to running built-in or custom evaluators on Trace, Dataset, or SLS Log data. It supports two execution strategies: historical backfill and continuous evaluation.</p>
     * 
     * @param request the request parameters of ExecuteQuery  ExecuteQueryRequest
     * @return ExecuteQueryResponse
     */
    CompletableFuture<ExecuteQueryResponse> executeQuery(ExecuteQueryRequest request);

    /**
     * @param request the request parameters of GetAgentSpace  GetAgentSpaceRequest
     * @return GetAgentSpaceResponse
     */
    CompletableFuture<GetAgentSpaceResponse> getAgentSpace(GetAgentSpaceRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>GET /agentspace/{agentSpace}/audit/sources/{type}/{instanceID} contains only three required path parameters. It does not include a JSON request body or query parameters.</li>
     * <li>Isolates data by the complete tenant key consisting of user_id, agent_space, and region_id. The agentSpace parameter is obtained from the path. The user ID and region are obtained from the trusted identity headers of the gateway. The region header is X-Acs-System-Region-Id and cannot be overridden by the request body or query parameters. The service verifies the access permissions and region matching for the AgentSpace.</li>
     * <li>Reads only the conversion list of the corresponding type. It does not create audit configurations or check whether the conversion object is online or the conversion task is healthy.</li>
     * <li>An HTTP 200 response returns the id and selected fields, excluding requestId. If the object is not selected or the current AgentSpace does not have an audit configuration, selected is set to false instead of returning a 404 error.</li>
     * <li>An error response is an ErrorResponse object that includes requestId (the value of the request ID header, which may be an empty string if missing), code, and message. Error HTTP status codes and response bodies are passed through as-is from the backend.</li>
     * </ul>
     * 
     * @param request the request parameters of GetAuditConversionSource  GetAuditConversionSourceRequest
     * @return GetAuditConversionSourceResponse
     */
    CompletableFuture<GetAuditConversionSourceResponse> getAuditConversionSource(GetAuditConversionSourceRequest request);

    /**
     * @param request the request parameters of GetContextStore  GetContextStoreRequest
     * @return GetContextStoreResponse
     */
    CompletableFuture<GetContextStoreResponse> getContextStore(GetContextStoreRequest request);

    /**
     * @param request the request parameters of GetContextStoreAPIKey  GetContextStoreAPIKeyRequest
     * @return GetContextStoreAPIKeyResponse
     */
    CompletableFuture<GetContextStoreAPIKeyResponse> getContextStoreAPIKey(GetContextStoreAPIKeyRequest request);

    /**
     * <b>description</b> :
     * <p>If no version is specified, this operation queries the current dataset. If a created version number is provided, it queries the corresponding historical version. You can obtain the version list by calling ListDatasetVersions. The returned schema describes the field structure of the dataset. To read the data content, call ExecuteQuery.</p>
     * 
     * @param request the request parameters of GetDataset  GetDatasetRequest
     * @return GetDatasetResponse
     */
    CompletableFuture<GetDatasetResponse> getDataset(GetDatasetRequest request);

    /**
     * @param request the request parameters of GetEvaluationRun  GetEvaluationRunRequest
     * @return GetEvaluationRunResponse
     */
    CompletableFuture<GetEvaluationRunResponse> getEvaluationRun(GetEvaluationRunRequest request);

    /**
     * @param request the request parameters of GetEvaluationTask  GetEvaluationTaskRequest
     * @return GetEvaluationTaskResponse
     */
    CompletableFuture<GetEvaluationTaskResponse> getEvaluationTask(GetEvaluationTaskRequest request);

    /**
     * @param request the request parameters of GetEvaluator  GetEvaluatorRequest
     * @return GetEvaluatorResponse
     */
    CompletableFuture<GetEvaluatorResponse> getEvaluator(GetEvaluatorRequest request);

    /**
     * @param request the request parameters of GetEvaluatorSkill  GetEvaluatorSkillRequest
     * @return GetEvaluatorSkillResponse
     */
    CompletableFuture<GetEvaluatorSkillResponse> getEvaluatorSkill(GetEvaluatorSkillRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves the complete configuration of a specified experiment plan, including experiment groups, data sources, evaluators, and timestamps.</p>
     * 
     * @param request the request parameters of GetExperimentPlan  GetExperimentPlanRequest
     * @return GetExperimentPlanResponse
     */
    CompletableFuture<GetExperimentPlanResponse> getExperimentPlan(GetExperimentPlanRequest request);

    /**
     * <b>description</b> :
     * <p>Calls GetExperimentRun to query the details of an experiment run, including the status, progress, configuration snapshot, and associated evaluation task ID.</p>
     * 
     * @param request the request parameters of GetExperimentRun  GetExperimentRunRequest
     * @return GetExperimentRunResponse
     */
    CompletableFuture<GetExperimentRunResponse> getExperimentRun(GetExperimentRunRequest request);

    /**
     * @param request the request parameters of GetGym  GetGymRequest
     * @return GetGymResponse
     */
    CompletableFuture<GetGymResponse> getGym(GetGymRequest request);

    /**
     * <b>description</b> :
     * <p>Currently, the <code>name</code> parameter is fixed to <code>agentloop_bot</code>. Call <code>CreateLoopieAgent</code> to initialize the agent before the first use.</p>
     * 
     * @param request the request parameters of GetLoopieAgent  GetLoopieAgentRequest
     * @return GetLoopieAgentResponse
     */
    CompletableFuture<GetLoopieAgentResponse> getLoopieAgent(GetLoopieAgentRequest request);

    /**
     * <b>description</b> :
     * <p>Use the download URL before the returned <code>expire</code> time. The <code>artifactPath</code> must point to a specific file and cannot end with a slash (<code>/</code>). The URL contains signature information. Do not write it to logs or forward it to unauthorized personnel. If the URL expires, you can request a new one.</p>
     * 
     * @param request the request parameters of GetLoopieArtifactDownloadUrl  GetLoopieArtifactDownloadUrlRequest
     * @return GetLoopieArtifactDownloadUrlResponse
     */
    CompletableFuture<GetLoopieArtifactDownloadUrlResponse> getLoopieArtifactDownloadUrl(GetLoopieArtifactDownloadUrlRequest request);

    /**
     * <b>description</b> :
     * <p>Obtain the threadId from CreateLoopieThread or ListLoopieThreads. To read historical messages, call GetLoopieThreadData.</p>
     * 
     * @param request the request parameters of GetLoopieThread  GetLoopieThreadRequest
     * @return GetLoopieThreadResponse
     */
    CompletableFuture<GetLoopieThreadResponse> getLoopieThread(GetLoopieThreadRequest request);

    /**
     * <b>description</b> :
     * <p>Use the <code>threadId</code> returned by <code>CreateLoopieThread</code> or <code>ListLoopieThreads</code>. Omit <code>nextToken</code> in the first request. If a non-empty <code>nextToken</code> is returned, use it to query the next page of the same session. The structure of a single message is consistent with the <code>CreateChat</code> response. The text of a user\&quot;s historical message may start with the <code>&lt;entry_context&gt;...&lt;/entry_context&gt;</code> system context tag, which can be stripped during display as needed.</p>
     * 
     * @param request the request parameters of GetLoopieThreadData  GetLoopieThreadDataRequest
     * @return GetLoopieThreadDataResponse
     */
    CompletableFuture<GetLoopieThreadDataResponse> getLoopieThreadData(GetLoopieThreadDataRequest request);

    /**
     * <b>description</b> :
     * <p>Queries a specified optimization project and its associated datasets, nodes, and evaluation configurations. If the workspace or project does not exist, the system returns a 404 AgentSpaceNotExist or 404 OptimizationProjectNotExist error, respectively. The error response includes the requestId, code, and message.</p>
     * 
     * @param request the request parameters of GetOptimizationProject  GetOptimizationProjectRequest
     * @return GetOptimizationProjectResponse
     */
    CompletableFuture<GetOptimizationProjectResponse> getOptimizationProject(GetOptimizationProjectRequest request);

    /**
     * @param request the request parameters of GetOptimizeRun  GetOptimizeRunRequest
     * @return GetOptimizeRunResponse
     */
    CompletableFuture<GetOptimizeRunResponse> getOptimizeRun(GetOptimizeRunRequest request);

    /**
     * @param request the request parameters of GetOptimizeTask  GetOptimizeTaskRequest
     * @return GetOptimizeTaskResponse
     */
    CompletableFuture<GetOptimizeTaskResponse> getOptimizeTask(GetOptimizeTaskRequest request);

    /**
     * @param request the request parameters of GetPipeline  GetPipelineRequest
     * @return GetPipelineResponse
     */
    CompletableFuture<GetPipelineResponse> getPipeline(GetPipelineRequest request);

    /**
     * <b>description</b> :
     * <p>Queries a single draft or published snapshot in a specified AgentSpace by draft ID, and returns the summary and full draft content. Returns a 404 error if the draft does not exist.</p>
     * 
     * @param request the request parameters of GetPipelineDraft  GetPipelineDraftRequest
     * @return GetPipelineDraftResponse
     */
    CompletableFuture<GetPipelineDraftResponse> getPipelineDraft(GetPipelineDraftRequest request);

    /**
     * <b>description</b> :
     * <p>Invoke GetPipelineRun to query the details of a single pipeline run, including the data window, execute status, retry information, run statistics, and error message of the fault.</p>
     * <ul>
     * <li>For OSS imports, use <code>status</code> to query the run status, and use <code>work_total</code>, <code>work_success</code>, <code>work_failed</code>, and <code>work_skipped</code> under <code>stats</code> to view the processed row counts and results.</li>
     * <li>When an import fails, check <code>errorCode</code> and <code>errorMessage</code>. The <code>errorMessage</code> can contain the package path or object path, the cause, and up to three failure examples. In the case of package-level failures only, <code>work_failed</code> can still be 0.</li>
     * </ul>
     * 
     * @param request the request parameters of GetPipelineRun  GetPipelineRunRequest
     * @return GetPipelineRunResponse
     */
    CompletableFuture<GetPipelineRunResponse> getPipelineRun(GetPipelineRunRequest request);

    /**
     * @param request the request parameters of GetPipelineStats  GetPipelineStatsRequest
     * @return GetPipelineStatsResponse
     */
    CompletableFuture<GetPipelineStatsResponse> getPipelineStats(GetPipelineStatsRequest request);

    /**
     * @param request the request parameters of InvokeGymAction  InvokeGymActionRequest
     * @return InvokeGymActionResponse
     */
    CompletableFuture<InvokeGymActionResponse> invokeGymAction(InvokeGymActionRequest request);

    /**
     * <b>description</b> :
     * <p>Supports filtering by region.</p>
     * 
     * @param request the request parameters of ListAgentSpaces  ListAgentSpacesRequest
     * @return ListAgentSpacesResponse
     */
    CompletableFuture<ListAgentSpacesResponse> listAgentSpaces(ListAgentSpacesRequest request);

    /**
     * @param request the request parameters of ListContextStoreAPIKeys  ListContextStoreAPIKeysRequest
     * @return ListContextStoreAPIKeysResponse
     */
    CompletableFuture<ListContextStoreAPIKeysResponse> listContextStoreAPIKeys(ListContextStoreAPIKeysRequest request);

    /**
     * @param request the request parameters of ListContextStores  ListContextStoresRequest
     * @return ListContextStoresResponse
     */
    CompletableFuture<ListContextStoresResponse> listContextStores(ListContextStoresRequest request);

    /**
     * @param request the request parameters of ListDatasetVersions  ListDatasetVersionsRequest
     * @return ListDatasetVersionsResponse
     */
    CompletableFuture<ListDatasetVersionsResponse> listDatasetVersions(ListDatasetVersionsRequest request);

    /**
     * <b>description</b> :
     * <p>You can filter datasets by a substring of the dataset name and by labels. The results prioritize favorited datasets and are sorted in descending order of creation time. Do not pass nextToken in the first request. For subsequent requests, use the nextToken returned in the response and keep the filter conditions and page size consistent. Pagination ends when an empty token is returned.</p>
     * 
     * @param request the request parameters of ListDatasets  ListDatasetsRequest
     * @return ListDatasetsResponse
     */
    CompletableFuture<ListDatasetsResponse> listDatasets(ListDatasetsRequest request);

    /**
     * @param request the request parameters of ListEvaluationRuns  ListEvaluationRunsRequest
     * @return ListEvaluationRunsResponse
     */
    CompletableFuture<ListEvaluationRunsResponse> listEvaluationRuns(ListEvaluationRunsRequest request);

    /**
     * @param request the request parameters of ListEvaluationTasks  ListEvaluationTasksRequest
     * @return ListEvaluationTasksResponse
     */
    CompletableFuture<ListEvaluationTasksResponse> listEvaluationTasks(ListEvaluationTasksRequest request);

    /**
     * @param request the request parameters of ListEvaluatorSkills  ListEvaluatorSkillsRequest
     * @return ListEvaluatorSkillsResponse
     */
    CompletableFuture<ListEvaluatorSkillsResponse> listEvaluatorSkills(ListEvaluatorSkillsRequest request);

    /**
     * @param request the request parameters of ListEvaluators  ListEvaluatorsRequest
     * @return ListEvaluatorsResponse
     */
    CompletableFuture<ListEvaluatorsResponse> listEvaluators(ListEvaluatorsRequest request);

    /**
     * <b>description</b> :
     * <p>Calls ListExperimentPlans to query the list of experiment plans under a specified AgentSpace for the current account. This operation supports fuzzy match by plan name, filtering by status, and pagination by using <code>offset</code> and <code>limit</code>.</p>
     * 
     * @param request the request parameters of ListExperimentPlans  ListExperimentPlansRequest
     * @return ListExperimentPlansResponse
     */
    CompletableFuture<ListExperimentPlansResponse> listExperimentPlans(ListExperimentPlansRequest request);

    /**
     * <b>description</b> :
     * <p>Calls ListExperimentRuns to query the experiment execution records of the current account in a specified AgentSpace. You can filter records by status, dataset, plan name, and experiment name, and use <code>page</code> and <code>pageSize</code> for pagination.</p>
     * 
     * @param request the request parameters of ListExperimentRuns  ListExperimentRunsRequest
     * @return ListExperimentRunsResponse
     */
    CompletableFuture<ListExperimentRunsResponse> listExperimentRuns(ListExperimentRunsRequest request);

    /**
     * @param request the request parameters of ListGyms  ListGymsRequest
     * @return ListGymsResponse
     */
    CompletableFuture<ListGymsResponse> listGyms(ListGymsRequest request);

    /**
     * <b>description</b> :
     * <p>The session artifact directory uses <code>threads/{threadId}/</code>, and the upload directory uses <code>upload/</code> (replace the placeholder with the actual session ID). The path must not contain <code>..</code>, backslashes, or control characters. When downloading a file, pass the returned file <code>path</code> to <code>GetLoopieArtifactDownloadUrl</code>.</p>
     * 
     * @param request the request parameters of ListLoopieArtifacts  ListLoopieArtifactsRequest
     * @return ListLoopieArtifactsResponse
     */
    CompletableFuture<ListLoopieArtifactsResponse> listLoopieArtifacts(ListLoopieArtifactsRequest request);

    /**
     * <b>description</b> :
     * <p>Omit nextToken in the first request. If a non-empty nextToken is returned, continue pagination with the same filter conditions, even if the threads array on the current page is empty. When filtering for global assistant sessions, filter by attributes.entry_type equal to global_assistant in the returned items.</p>
     * 
     * @param request the request parameters of ListLoopieThreads  ListLoopieThreadsRequest
     * @return ListLoopieThreadsResponse
     */
    CompletableFuture<ListLoopieThreadsResponse> listLoopieThreads(ListLoopieThreadsRequest request);

    /**
     * <b>description</b> :
     * <p>Performs a paged query of optimization projects in the Active state within an AgentSpace in ascending order by project name. Returns a 400 InvalidParameter fault if the paging parameters are invalid, and a 404 AgentSpaceNotExist fault if the space does not exist. The fault response includes the requestId, code, and message.</p>
     * 
     * @param request the request parameters of ListOptimizationProjects  ListOptimizationProjectsRequest
     * @return ListOptimizationProjectsResponse
     */
    CompletableFuture<ListOptimizationProjectsResponse> listOptimizationProjects(ListOptimizationProjectsRequest request);

    /**
     * @param request the request parameters of ListOptimizeRuns  ListOptimizeRunsRequest
     * @return ListOptimizeRunsResponse
     */
    CompletableFuture<ListOptimizeRunsResponse> listOptimizeRuns(ListOptimizeRunsRequest request);

    /**
     * @param request the request parameters of ListOptimizeTasks  ListOptimizeTasksRequest
     * @return ListOptimizeTasksResponse
     */
    CompletableFuture<ListOptimizeTasksResponse> listOptimizeTasks(ListOptimizeTasksRequest request);

    /**
     * <b>description</b> :
     * <p>Queries draft or published snapshot summaries for a specified AgentSpace by associated pipeline name and draft type. The list does not return the full draft content.</p>
     * 
     * @param request the request parameters of ListPipelineDrafts  ListPipelineDraftsRequest
     * @return ListPipelineDraftsResponse
     */
    CompletableFuture<ListPipelineDraftsResponse> listPipelineDrafts(ListPipelineDraftsRequest request);

    /**
     * <b>description</b> :
     * <p>Calls the ListPipelineRuns operation to query the pipeline run history. You can filter the results by status, trigger type, and time range, and use cursor-based pagination.</p>
     * 
     * @param request the request parameters of ListPipelineRuns  ListPipelineRunsRequest
     * @return ListPipelineRunsResponse
     */
    CompletableFuture<ListPipelineRunsResponse> listPipelineRuns(ListPipelineRunsRequest request);

    /**
     * <b>description</b> :
     * <p>Calls ListPipelines to query a list of pipelines. Supports filtering by name, schedule type, and schedule status, and uses cursor-based pagination.</p>
     * 
     * @param request the request parameters of ListPipelines  ListPipelinesRequest
     * @return ListPipelinesResponse
     */
    CompletableFuture<ListPipelinesResponse> listPipelines(ListPipelinesRequest request);

    /**
     * @param request the request parameters of ListTagResources  ListTagResourcesRequest
     * @return ListTagResourcesResponse
     */
    CompletableFuture<ListTagResourcesResponse> listTagResources(ListTagResourcesRequest request);

    /**
     * @param request the request parameters of PausePipeline  PausePipelineRequest
     * @return PausePipelineResponse
     */
    CompletableFuture<PausePipelineResponse> pausePipeline(PausePipelineRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>agentSpace must be an AgentSpace created under the current account.</li>
     * <li>source.type supports <code>logstore</code>, <code>dataset</code>, <code>trace</code>, and <code>oss</code>. If you select <code>logstore</code>, the project and Logstore used must be authorized in the AgentSpace and reside in the same region.</li>
     * <li>If you select <code>oss</code>, specify source.oss and omit source.inputFields. The server infers the input fields and ignores fromTime and toTime. To preview directly, set pipeline.nodes to <code>[]</code>. Audio, video (<code>media</code>), and MCAP (<code>mcap</code>) support only the <code>where</code>, <code>extend</code>, and <code>project</code> row-by-row processing nodes. The id of each node must be non-empty and unique within the same pipeline.</li>
     * <li>When previewing audio, video, and MCAP, the directory still lists objects, but no HEAD requests are sent to candidate files. A successful preview does not guarantee that the files can be imported. During formal execution, the service checks whether the files exist, are non-empty, and are readable before processing records.</li>
     * <li>For other sources, you must pass a non-empty pipeline.nodes array and provide fromTime and toTime in Unix seconds. fromTime must be less than toTime.</li>
     * <li>The preview returns up to 5 samples and filters out internal fields of the data source. OSS tries up to 5 candidate records per batch. Records that fail to be processed or are filtered out also count towards the limit, and no additional samples are provided. If the sample is empty but the schema can be inferred, meta.schema is still returned.</li>
     * </ul>
     * 
     * @param request the request parameters of PreviewPipeline  PreviewPipelineRequest
     * @return PreviewPipelineResponse
     */
    CompletableFuture<PreviewPipelineResponse> previewPipeline(PreviewPipelineRequest request);

    /**
     * <b>description</b> :
     * <p>Creates or updates a draft by draft ID in the specified AgentSpace. To save a published snapshot, provide the pipeline name and use published:<pipelineName> as the draft ID.</p>
     * 
     * @param request the request parameters of PutPipelineDraft  PutPipelineDraftRequest
     * @return PutPipelineDraftResponse
     */
    CompletableFuture<PutPipelineDraftResponse> putPipelineDraft(PutPipelineDraftRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>DELETE /agentspace/{agentSpace}/audit/sources/{type}/{instanceID} includes only three required path parameters and does not include a JSON request body or query parameters.</li>
     * <li>Data is isolated by the complete tenant key consisting of user_id, agent_space, and region_id. The agentSpace parameter is obtained from the path. The user ID and region are obtained from the trusted identity headers of the gateway. The region header is X-Acs-System-Region-Id and cannot be overridden by the request body or query parameters. The service verifies the access permissions and region matching for the AgentSpace.</li>
     * <li>If type is set to gateway, only the ID in configJson.audit_enabled_gateway_instances is removed. If type is set to trace, only the ID in configJson.audit_enabled_trace_apps is removed. Other configuration fields are retained.</li>
     * <li>An HTTP 204 response with no response body indicates that the member is already in the unselected state. Repeated calls when the member is unselected also return 204 instead of 404. If the current AgentSpace does not have an audit configuration, a new configuration is not created for the delete operation.</li>
     * <li>The removal operation only modifies the list membership and does not synchronously stop the transformation task. After the change takes effect, the coordinator asynchronously processes the task changes.</li>
     * <li>The error response is an ErrorResponse object that includes requestId (the value of the request ID header, which may be an empty string if missing), code, and message. Error HTTP status codes and response bodies are passed through from the backend as-is.</li>
     * </ul>
     * 
     * @param request the request parameters of RemoveAuditConversionSource  RemoveAuditConversionSourceRequest
     * @return RemoveAuditConversionSourceResponse
     */
    CompletableFuture<RemoveAuditConversionSourceResponse> removeAuditConversionSource(RemoveAuditConversionSourceRequest request);

    /**
     * @param request the request parameters of ResumePipeline  ResumePipelineRequest
     * @return ResumePipelineResponse
     */
    CompletableFuture<ResumePipelineResponse> resumePipeline(ResumePipelineRequest request);

    /**
     * @param request the request parameters of RunPipeline  RunPipelineRequest
     * @return RunPipelineResponse
     */
    CompletableFuture<RunPipelineResponse> runPipeline(RunPipelineRequest request);

    /**
     * @param request the request parameters of SearchContext  SearchContextRequest
     * @return SearchContextResponse
     */
    CompletableFuture<SearchContextResponse> searchContext(SearchContextRequest request);

    /**
     * @param request the request parameters of TagResources  TagResourcesRequest
     * @return TagResourcesResponse
     */
    CompletableFuture<TagResourcesResponse> tagResources(TagResourcesRequest request);

    /**
     * @param request the request parameters of TerminatePipeline  TerminatePipelineRequest
     * @return TerminatePipelineResponse
     */
    CompletableFuture<TerminatePipelineResponse> terminatePipeline(TerminatePipelineRequest request);

    /**
     * @param request the request parameters of UntagResources  UntagResourcesRequest
     * @return UntagResourcesResponse
     */
    CompletableFuture<UntagResourcesResponse> untagResources(UntagResourcesRequest request);

    /**
     * @param request the request parameters of UpdateAgentSpace  UpdateAgentSpaceRequest
     * @return UpdateAgentSpaceResponse
     */
    CompletableFuture<UpdateAgentSpaceResponse> updateAgentSpace(UpdateAgentSpaceRequest request);

    /**
     * @param request the request parameters of UpdateContextStore  UpdateContextStoreRequest
     * @return UpdateContextStoreResponse
     */
    CompletableFuture<UpdateContextStoreResponse> updateContextStore(UpdateContextStoreRequest request);

    /**
     * @param request the request parameters of UpdateDataset  UpdateDatasetRequest
     * @return UpdateDatasetResponse
     */
    CompletableFuture<UpdateDatasetResponse> updateDataset(UpdateDatasetRequest request);

    /**
     * @param request the request parameters of UpdateEvaluationRun  UpdateEvaluationRunRequest
     * @return UpdateEvaluationRunResponse
     */
    CompletableFuture<UpdateEvaluationRunResponse> updateEvaluationRun(UpdateEvaluationRunRequest request);

    /**
     * @param request the request parameters of UpdateEvaluationTask  UpdateEvaluationTaskRequest
     * @return UpdateEvaluationTaskResponse
     */
    CompletableFuture<UpdateEvaluationTaskResponse> updateEvaluationTask(UpdateEvaluationTaskRequest request);

    /**
     * @param request the request parameters of UpdateEvaluator  UpdateEvaluatorRequest
     * @return UpdateEvaluatorResponse
     */
    CompletableFuture<UpdateEvaluatorResponse> updateEvaluator(UpdateEvaluatorRequest request);

    /**
     * @param request the request parameters of UpdateEvaluatorSkill  UpdateEvaluatorSkillRequest
     * @return UpdateEvaluatorSkillResponse
     */
    CompletableFuture<UpdateEvaluatorSkillResponse> updateEvaluatorSkill(UpdateEvaluatorSkillRequest request);

    /**
     * <b>description</b> :
     * <p>Publishes a saved evaluator draft, takes a published version offline, or brings an offline version back online.</p>
     * 
     * @param request the request parameters of UpdateEvaluatorVersionStatus  UpdateEvaluatorVersionStatusRequest
     * @return UpdateEvaluatorVersionStatusResponse
     */
    CompletableFuture<UpdateEvaluatorVersionStatusResponse> updateEvaluatorVersionStatus(UpdateEvaluatorVersionStatusRequest request);

    /**
     * <b>description</b> :
     * <p>Updates a specified experiment plan by calling UpdateExperimentPlan. Unpassed fields remain unchanged. Only plans created by the current account can be updated.</p>
     * 
     * @param request the request parameters of UpdateExperimentPlan  UpdateExperimentPlanRequest
     * @return UpdateExperimentPlanResponse
     */
    CompletableFuture<UpdateExperimentPlanResponse> updateExperimentPlan(UpdateExperimentPlanRequest request);

    /**
     * <b>description</b> :
     * <p>Calls UpdateExperimentRun to update the name, status, and task counts of an experiment record. Fields that are not specified remain unchanged. Typical sequence for an offline experiment: running → progress writeback → completed.</p>
     * 
     * @param request the request parameters of UpdateExperimentRun  UpdateExperimentRunRequest
     * @return UpdateExperimentRunResponse
     */
    CompletableFuture<UpdateExperimentRunResponse> updateExperimentRun(UpdateExperimentRunRequest request);

    /**
     * @param request the request parameters of UpdateGym  UpdateGymRequest
     * @return UpdateGymResponse
     */
    CompletableFuture<UpdateGymResponse> updateGym(UpdateGymRequest request);

    /**
     * <b>description</b> :
     * <p>Updates the configurations explicitly passed in the request body and synchronizes only the task policies affected by the changes. Returns 400 InvalidParameter if a parameter is invalid. Returns 404 AgentSpaceNotExist or 404 OptimizationProjectNotExist if the space or project does not exist. Returns 409 IdempotentParameterMismatch if the same token is used for different requests. Returns 409 OptimizationProjectConflict if a resource status conflict occurs. Returns 409 AgentSpaceOperationInProgress if the AgentSpace is processing other resource operations. The error response includes requestId, code, and message.</p>
     * 
     * @param request the request parameters of UpdateOptimizationProject  UpdateOptimizationProjectRequest
     * @return UpdateOptimizationProjectResponse
     */
    CompletableFuture<UpdateOptimizationProjectResponse> updateOptimizationProject(UpdateOptimizationProjectRequest request);

    /**
     * @param request the request parameters of UpdateOptimizeRun  UpdateOptimizeRunRequest
     * @return UpdateOptimizeRunResponse
     */
    CompletableFuture<UpdateOptimizeRunResponse> updateOptimizeRun(UpdateOptimizeRunRequest request);

    /**
     * @param request the request parameters of UpdateOptimizeTask  UpdateOptimizeTaskRequest
     * @return UpdateOptimizeTaskResponse
     */
    CompletableFuture<UpdateOptimizeTaskResponse> updateOptimizeTask(UpdateOptimizeTaskRequest request);

    /**
     * @param request the request parameters of UpdatePipeline  UpdatePipelineRequest
     * @return UpdatePipelineResponse
     */
    CompletableFuture<UpdatePipelineResponse> updatePipeline(UpdatePipelineRequest request);

}
