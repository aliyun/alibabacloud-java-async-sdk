// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ada20260701;

import com.aliyun.core.http.*;
import com.aliyun.sdk.service.ada20260701.models.*;
import darabonba.core.sse.SSEHttpResponseHandler;
import darabonba.core.utils.*;
import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;

import java.util.concurrent.CompletableFuture;


/**
 * <p>Main client.</p>
 */
public final class DefaultAsyncClient implements AsyncClient {

    protected final String product;
    protected final String version;
    protected final String endpointRule;
    protected final java.util.Map<String, String> endpointMap;
    protected final TeaRequest REQUEST;
    protected final TeaAsyncHandler handler;

    protected DefaultAsyncClient(ClientConfiguration configuration) {
        this.handler = new TeaAsyncHandler(configuration);
        this.product = "Ada";
        this.version = "2026-07-01";
        this.endpointRule = "regional";
        this.endpointMap = new java.util.HashMap<>();
        this.REQUEST = TeaRequest.create().setProduct(product).setEndpointRule(endpointRule).setEndpointMap(endpointMap).setVersion(version);
    }

    @Override
    public void close() {
        this.handler.close();
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Saves or clears the business system user ID mappings for members under a specified data source permission integration in batches (used to bind execution RAM roles in MaxCompute or DLF scenarios), and automatically synchronizes the mappings incrementally to the managed identity mapping table of the target database.</li>
     * <li>The request must provide either <code>IntegrationId</code> or <code>ConnectorId</code>. If <code>UserSourceId</code> is omitted, the mappings are written to the default business identity system of the current database by default.</li>
     * <li><code>Bindings</code> supports 1 to 500 records per request. Each record must provide exactly one of <code>EmployeeId</code>, <code>Email</code>, or <code>PrincipalId</code> (none or multiple are not allowed). Different entries in the same batch can use different identification methods.</li>
     * <li>When using <code>EmployeeId</code> or <code>Email</code> for identification, <code>PrincipalType</code> can be omitted (defaults to <code>User</code>). When using <code>RamRole</code>, it can only be used with <code>PrincipalId</code> for identification.</li>
     * <li>The server performs identification and uniqueness checks on the entire batch of records before writing. If any entry fails identification or is ambiguous, the entire batch is rejected, and no partial writes occur.</li>
     * <li>Omitting <code>CustomerUserId</code> or passing an empty string for a record clears the binding relationship of the member in the target business identity system.</li>
     * </ul>
     * <h2>Request example</h2>
     * <pre><code class="language-json">{
     *   &quot;IntegrationId&quot;: &quot;dpint_01j8example001&quot;,
     *   &quot;UserSourceId&quot;: &quot;dpus_01j8example001&quot;,
     *   &quot;Bindings&quot;: [
     *     {
     *       &quot;EmployeeId&quot;: &quot;084102&quot;,
     *       &quot;CustomerUserId&quot;: &quot;emp_001&quot;
     *     },
     *     {
     *       &quot;Email&quot;: &quot;lisi@example.com&quot;,
     *       &quot;CustomerUserId&quot;: &quot;emp_002&quot;
     *     },
     *     {
     *       &quot;PrincipalType&quot;: &quot;User&quot;,
     *       &quot;PrincipalId&quot;: &quot;ada-1000000000000003&quot;,
     *       &quot;CustomerUserId&quot;: &quot;&quot;
     *     }
     *   ]
     * }
     * </code></pre>
     * <h2>Normal response example</h2>
     * <pre><code class="language-json">{
     *   &quot;Success&quot;: true,
     *   &quot;UpdatedCount&quot;: 2,
     *   &quot;ClearedCount&quot;: 1,
     *   &quot;UnchangedCount&quot;: 0,
     *   &quot;SyncResult&quot;: {
     *     &quot;Synced&quot;: true,
     *     &quot;EngineUser&quot;: &quot;&quot;,
     *     &quot;Error&quot;: &quot;&quot;
     *   },
     *   &quot;RequestId&quot;: &quot;0A1B2C3D-4E5F-6789-ABCD-EF0123456789&quot;
     * }
     * </code></pre>
     * 
     * @param request the request parameters of BatchSaveDataPermissionCustomerIdentities  BatchSaveDataPermissionCustomerIdentitiesRequest
     * @return BatchSaveDataPermissionCustomerIdentitiesResponse
     */
    @Override
    public CompletableFuture<BatchSaveDataPermissionCustomerIdentitiesResponse> batchSaveDataPermissionCustomerIdentities(BatchSaveDataPermissionCustomerIdentitiesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("BatchSaveDataPermissionCustomerIdentities").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(BatchSaveDataPermissionCustomerIdentitiesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<BatchSaveDataPermissionCustomerIdentitiesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>If <code>Params._meta.promptId</code> is provided, only that turn is canceled. If omitted, the current execution of the session is canceled. To avoid affecting other turns, use the actual <code>promptId</code> obtained from the response stream instead of the request <code>Id</code>. A cancellation receipt does not mean the turn has ended, nor does it revoke external operations that have already occurred. After calling this operation, continue reading the original response stream or resume reading through <code>LoadAgentSession</code> to confirm the desired state of the target turn. Disconnecting the stream connection cannot replace a cancellation request.</p>
     * 
     * @param request the request parameters of CancelAgentSession  CancelAgentSessionRequest
     * @return CancelAgentSessionResponse
     */
    @Override
    public CompletableFuture<CancelAgentSessionResponse> cancelAgentSession(CancelAgentSessionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CancelAgentSession").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CancelAgentSessionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CancelAgentSessionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Permission rules:<ul>
     * <li>Users who invoke this operation with <code>OWNER</code> or <code>EDIT</code> permissions can cancel the query execute for this dashboard.</li>
     * <li>Users who invoke this operation with only <code>READ</code> permissions can only cancel the query execute that they initiated in the current published version (<code>PublishedVersion</code>). Querying or canceling the execute records of other users or non-published versions returns <code>404 Execution.NotFound</code>.</li>
     * <li>Returns <code>403 Forbidden.Dashboard</code> if the user has no access permissions to the dashboard.</li>
     * </ul>
     * </li>
     * <li>Cancellation results:<ul>
     * <li>Returns <code>Status: &quot;CANCELLED&quot;</code> if the job is still in the queue and has been directly marked as canceled locally.</li>
     * <li>Returns <code>Status: &quot;CANCELLING&quot;</code> if the cancellation request is accepted but the stop is not yet confirmed. This includes cases where a cancellation instruction has been sent to the upstream data source, the job has entered the result writing phase, or the queue status is undergoing concurrent transitions. You can use <code>GetDashboardExecution</code> to check the final status.</li>
     * <li>Returns <code>Status: &quot;ALREADY_FINISHED&quot;</code> if the job reached a desired state (succeeded or failed) before cancellation.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of CancelDashboardExecution  CancelDashboardExecutionRequest
     * @return CancelDashboardExecutionResponse
     */
    @Override
    public CompletableFuture<CancelDashboardExecutionResponse> cancelDashboardExecution(CancelDashboardExecutionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CancelDashboardExecution").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CancelDashboardExecutionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CancelDashboardExecutionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Cancels fully managed embodied operator tasks that have not reached the desired state for the current tenant.</li>
     * <li>Strictly enforces tenant isolation. Returns <code>404 ResourceNotFound</code> if the task does not exist or does not belong to the current Alibaba Cloud account.</li>
     * <li>Tasks in the desired state (<code>succeeded</code>, <code>failed</code>, or <code>cancelled</code>) cannot be canceled. The API returns <code>409 EmbodiedOperator.OperationConflict</code>.</li>
     * <li>When a cancellation is initiated for an active task, the API returns <code>CancelRequested: true</code>. The <code>State</code> typically changes to <code>cancelling</code>, which only indicates that the cancellation request is accepted and does not mean that the remote execution has stopped immediately. Poll <code>GetEmbodiedOperatorTask</code> to confirm the desired state.</li>
     * <li>Repeated cancellation calls for a task already in the <code>cancelling</code> state are idempotent and return the current state.</li>
     * </ul>
     * 
     * @param request the request parameters of CancelEmbodiedOperatorTask  CancelEmbodiedOperatorTaskRequest
     * @return CancelEmbodiedOperatorTaskResponse
     */
    @Override
    public CompletableFuture<CancelEmbodiedOperatorTaskResponse> cancelEmbodiedOperatorTask(CancelEmbodiedOperatorTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CancelEmbodiedOperatorTask").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CancelEmbodiedOperatorTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CancelEmbodiedOperatorTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><code>Name</code> is the unique identifier of the agent within the current tenant. It can only contain English letters, digits, underscores, and hyphens, and must be 1 to 128 characters in length. It cannot be modified after creation.</li>
     * <li>Each agent can be bound to only one knowledge base.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateAgent  CreateAgentRequest
     * @return CreateAgentResponse
     */
    @Override
    public CompletableFuture<CreateAgentResponse> createAgent(CreateAgentRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateAgent").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateAgentResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateAgentResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Before calling this operation, obtain the name of an agent accessible to the current identity. After the session is created, save <code>JsonRpcResponse.result.sessionId</code> and use it as <code>Params.sessionId</code> for subsequent operations such as <code>PromptAgentSession</code> and <code>LoadAgentSession</code>.
     * You can set the approval mode during creation. If omitted, the mode defaults to <code>default</code>. The availability of <code>yolo</code> depends on the target agent. An error is returned if it is not supported. This mode does not change the caller\&quot;s permissions or replace business Q&amp;A. To retry the same creation request, reuse the same <code>clientToken</code> and the same business parameters.</p>
     * 
     * @param request the request parameters of CreateAgentSession  CreateAgentSessionRequest
     * @return CreateAgentSessionResponse
     */
    @Override
    public CompletableFuture<CreateAgentSessionResponse> createAgentSession(CreateAgentSessionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateAgentSession").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateAgentSessionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateAgentSessionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>You must specify either <code>Source</code> or <code>SourceUploadId</code>, but not both. To use the upload method, first call <code>CreateDashboardSourceUpload</code> to obtain a ticket and upload the envelope JSON (<code>{&quot;source&quot;: {...}, &quot;filterValues&quot;?: {...}}</code>), and then pass the <code>SourceUploadId</code>.</li>
     * <li>If the uploaded envelope already contains <code>filterValues</code>, do not pass <code>FilterValues</code> again in the request. If <code>FilterValues</code> is omitted, the server automatically populates it with the default filter values from the descriptor.</li>
     * <li><code>Title</code> and <code>Description</code> are persisted in the dashboard body and override the fields with the same names in <code>Source.descriptor.metadata</code>. <code>CommitMessage</code> similarly overrides <code>descriptor.commitMessage</code>. To modify metadata later, call <code>UpdateDashboard</code>.</li>
     * <li><code>Name</code> must be unique within the current tenant. If <code>Name</code> is not provided, the server defaults to the generated <code>DashboardId</code>.</li>
     * <li>Repeated calls using the same <code>SourceUploadId</code> are idempotent and return the same dashboard and initial version.</li>
     * <li>Creation does not automatically publish or execute queries. To publish externally, first execute and auto-pin the required query results (<code>ExecuteDashboardQueries(AutoPin=true)</code> → poll <code>GetDashboardExecution</code> until <code>Status=SUCCEEDED</code> and <code>AutoPinStatus=PINNED</code>), and then call <code>PublishDashboardVersion</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateDashboard  CreateDashboardRequest
     * @return CreateDashboardResponse
     */
    @Override
    public CompletableFuture<CreateDashboardResponse> createDashboard(CreateDashboardRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateDashboard").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateDashboardResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateDashboardResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>If the dashboard author source is large or requires relay upload through Object Storage Service (OSS), call this operation first to obtain an upload ticket (valid for 15 minutes). Then, use an HTTP <code>POST</code> request with <code>multipart/form-data</code> to upload the envelope JSON file according to the returned <code>FormFields</code> and <code>UploadUrl</code>. Finally, pass the <code>UploadId</code> to the <code>SourceUploadId</code> parameter of <code>CreateDashboard</code> or <code>UpdateDashboard</code>.</li>
     * <li>The uploaded file content must be a UTF-8 encoded JSON object envelope: <code>{&quot;source&quot;: {...}, &quot;filterValues&quot;?: {...}}</code>. The actual byte length must strictly match the <code>SizeBytes</code> value passed in the request (1 byte to 2 MiB).</li>
     * <li><code>UploadUrl</code>, <code>FormFields</code>, and <code>UploadId</code> contain temporary authorization credentials and can only be used by the current caller within the validity period. Keep them secure, do not log them, and do not disclose them to third parties.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateDashboardSourceUpload  CreateDashboardSourceUploadRequest
     * @return CreateDashboardSourceUploadResponse
     */
    @Override
    public CompletableFuture<CreateDashboardSourceUploadResponse> createDashboardSourceUpload(CreateDashboardSourceUploadRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateDashboardSourceUpload").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateDashboardSourceUploadResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateDashboardSourceUploadResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Creation rules:<ul>
     * <li><code>Name</code> must be unique within the current tenant and cannot be the same as an official skill.</li>
     * <li><code>Description</code> and <code>Metadata</code> are required. <code>Metadata</code> must contain one and only one valid content source. Different sources cannot be mixed.</li>
     * <li>After the skill is created, you can modify it by calling <code>UpdateSkill</code>.</li>
     * </ul>
     * </li>
     * <li>Content sources:<ul>
     * <li><code>skillMd</code>: Directly enter the Markdown body. No YAML front matter is required. Use <code>Name</code> and <code>Description</code> for the name and description respectively.</li>
     * <li><code>transitId</code>: Upload and confirm a ZIP file through Transit. The call sequence is as follows:<ol>
     * <li>Call <code>CreateTransitUploadPolicy</code> and pass in <code>FileShowName</code> to obtain <code>TransitId</code>, <code>FilePath</code>, and <code>PolicyInfo</code>.</li>
     * <li>Use <code>PolicyInfo</code> and <code>FilePath</code> to upload the ZIP file to Object Storage Service (OSS).</li>
     * <li>Call <code>ConfirmTransitUpload</code> and pass in <code>TransitId</code>. Proceed with creation only if <code>Confirmed=true</code> is returned.</li>
     * <li>Call <code>CreateSkill</code> and pass the confirmed <code>TransitId</code> in <code>Metadata.transitId</code>.</li>
     * </ol>
     * </li>
     * <li><code>bundleUrl</code>: Pass in a public HTTPS ZIP direct link. The platform downloads and saves it as an artifact. The original URL is not saved or echoed.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of CreateSkill  CreateSkillRequest
     * @return CreateSkillResponse
     */
    @Override
    public CompletableFuture<CreateSkillResponse> createSkill(CreateSkillRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateSkill").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateSkillResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateSkillResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>The Network parameter can be set to public or internal to generate a public network or same-region internal network upload address, respectively. The default value is public.</li>
     * <li>The maximum size of a single file is 50 MiB.</li>
     * <li>PolicyInfo contains short-term upload authorization information and is only used for the current file upload. Do not log, permanently store, or forward it to other users.</li>
     * <li>ExpireMs specifies the validity period of the upload policy and the transit record in milliseconds, not an absolute timestamp. The default and maximum values are both 604800000 (7 days), and the minimum value is 1000 (1 second). The validity period is rounded down to the nearest whole second. For example, 1500 milliseconds takes effect as 1 second.</li>
     * <li>You can call GetTransitMeta to read ExpireAt and obtain the expiration time of the transit record. Confirming the upload and querying the record do not extend its validity period.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateTransitUploadPolicy  CreateTransitUploadPolicyRequest
     * @return CreateTransitUploadPolicyResponse
     */
    @Override
    public CompletableFuture<CreateTransitUploadPolicyResponse> createTransitUploadPolicy(CreateTransitUploadPolicyRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateTransitUploadPolicy").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateTransitUploadPolicyResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateTransitUploadPolicyResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Creators can delete the agents they created.</li>
     * <li>After deletion, the agent can no longer be queried, updated, or run.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteAgent  DeleteAgentRequest
     * @return DeleteAgentResponse
     */
    @Override
    public CompletableFuture<DeleteAgentResponse> deleteAgent(DeleteAgentRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DeleteAgent").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteAgentResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteAgentResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>A session cannot be directly deleted while it is being executed or waiting for interaction. You must first call <code>CancelAgentSession</code> and continue reading the original response stream, or resume reading through <code>LoadAgentSession</code>. Delete the session only after confirming that the target turn has ended.
     * A successful deletion indicates that the session deletion operation is complete, but it does not mean that external operations that have already occurred are rolled back. Deleting a session does not delete the associated agent or assistant.</p>
     * 
     * @param request the request parameters of DeleteAgentSession  DeleteAgentSessionRequest
     * @return DeleteAgentSessionResponse
     */
    @Override
    public CompletableFuture<DeleteAgentSessionResponse> deleteAgentSession(DeleteAgentSessionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DeleteAgentSession").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteAgentSessionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteAgentSessionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Only the dashboard owner (<code>OWNER</code>) can delete the dashboard. Callers with <code>EDIT</code> or <code>READ</code> permissions, or those without permissions, receive a <code>403 Forbidden.Dashboard</code> error.</li>
     * <li>After deletion, the dashboard and its versions can no longer be accessed or recovered through the API. The original URL name can be reused for new dashboards.</li>
     * <li>Uses <code>ExpectedRevision</code> for optimistic concurrency control. If the dashboard has been modified by another request, a <code>409 Conflict.ResourceVersion</code> error is returned.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteDashboard  DeleteDashboardRequest
     * @return DeleteDashboardResponse
     */
    @Override
    public CompletableFuture<DeleteDashboardResponse> deleteDashboard(DeleteDashboardRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DeleteDashboard").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteDashboardResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteDashboardResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Deletes authorization data from the managed authorization table of a specified permission granularity. You can clear all authorization rows for specific users by specifying CustomerUserIds, or delete rows individually by specifying the exact composite key (CustomerUserId, Dimensions) in Rows.</li>
     * <li>You must provide at least one of CustomerUserIds and Rows, and you can provide both. A single request supports up to 1,000 user IDs and 1,000 exact deletion rows.</li>
     * <li>The delete operation is idempotent. If the records to be deleted do not exist, the operation returns a success response and the records are not counted in DeletedCount.</li>
     * <li>If the optional parameter IntegrationId is provided, the server additionally verifies the ownership relationship between GranularityId and the permission integration.</li>
     * </ul>
     * <h2>Additional request parameter descriptions.</h2>
     * <h3>Rows[].Dimensions</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>&lt;Dimension code&gt;</code></td>
     * <td>any</td>
     * <td>Required. The key must correspond one-to-one with Slots[].Key in the permission granularity definition, and the value must match the target authorization row.</td>
     * <td><code>&quot;East China&quot;</code></td>
     * </tr>
     * </tbody></table>
     * <h2>Sample request</h2>
     * <pre><code class="language-json">{
     *   &quot;IntegrationId&quot;: &quot;dpint_01j8example001&quot;,
     *   &quot;GranularityId&quot;: &quot;dpgran_01j8example001&quot;,
     *   &quot;CustomerUserIds&quot;: [
     *     &quot;emp_002&quot;
     *   ],
     *   &quot;Rows&quot;: [
     *     {
     *       &quot;CustomerUserId&quot;: &quot;emp_001&quot;,
     *       &quot;Dimensions&quot;: {
     *         &quot;region_code&quot;: &quot;East China&quot;,
     *         &quot;brand_id&quot;: 1001
     *       }
     *     }
     *   ]
     * }
     * </code></pre>
     * <h2>Sample success response</h2>
     * <pre><code class="language-json">{
     *   &quot;Success&quot;: true,
     *   &quot;GranularityId&quot;: &quot;dpgran_01j8example001&quot;,
     *   &quot;DeletedCount&quot;: 2,
     *   &quot;TotalCount&quot;: 23,
     *   &quot;RequestId&quot;: &quot;0A1B2C3D-4E5F-6789-ABCD-EF0123456789&quot;
     * }
     * </code></pre>
     * 
     * @param request the request parameters of DeleteDataPermissionGranularityRows  DeleteDataPermissionGranularityRowsRequest
     * @return DeleteDataPermissionGranularityRowsResponse
     */
    @Override
    public CompletableFuture<DeleteDataPermissionGranularityRowsResponse> deleteDataPermissionGranularityRows(DeleteDataPermissionGranularityRowsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DeleteDataPermissionGranularityRows").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteDataPermissionGranularityRowsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteDataPermissionGranularityRowsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Deletion permissions:<ul>
     * <li>You can delete only custom skills that you have permission to modify.</li>
     * <li>You must be the creator of the skill or the root account of the tenant that has permission to manage the tenant-level skill. Official skills cannot be deleted.</li>
     * </ul>
     * </li>
     * <li>Deletion results:<ul>
     * <li>This operation performs a soft delete. After the skill is deleted, the <code>GetSkill</code> and <code>ListSkills</code> operations no longer return the skill, and you can create a new skill with the same name.</li>
     * <li>Recovery is not supported. You cannot delete a skill multiple times or delete a non-existent skill.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of DeleteSkill  DeleteSkillRequest
     * @return DeleteSkillResponse
     */
    @Override
    public CompletableFuture<DeleteSkillResponse> deleteSkill(DeleteSkillRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DeleteSkill").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteSkillResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteSkillResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Permissions:<ul>
     * <li>Users with the OWNER or EDIT role can execute queries on any saved version and set AutoPin=true.</li>
     * <li>Users with the READ role can only trigger query execution on the PublishedVersion for real-time queries or filter switching. They are strictly prohibited from setting AutoPin=true and cannot reuse author results. This role is subject to per-user concurrency and per-minute rate limits. Exceeding these limits returns a 429 Throttling.Dashboard error.</li>
     * </ul>
     * </li>
     * <li>Write operations and AutoPin semantics (RAM authorization is required for write operations):<ul>
     * <li>AutoPin=true indicates that after all queries in the current batch succeed, the results are automatically and atomically pinned to the target version without incrementing the Revision. It also confirms the current FilterValues as the default filter values for the version. If the target version is published, the data visible to readers is updated immediately. AutoPin=true is only allowed for the current latest version or the published version. Calls to other historical versions return a 409 Conflict.VersionNotPinnable error.</li>
     * <li>If AutoPin=true and FilterValues change, QueryIds must cover all queries affected by the changed filters. Otherwise, a 400 InvalidParameter error is returned during the submission phase.</li>
     * <li>ReuseSucceededResults=true only reuses valid, pinned results from the current version with identical inputs. It does not reuse unpinned executions. If a previous AutoPin=true operation failed to complete pinning due to a lost background callback, resubmission may re-execute the queries.</li>
     * <li>When AutoPin=true and all queries in the batch hit REUSED, the server synchronously completes pinning with a new batch and returns the original ExecutionId. Because the original execution belongs to the old batch, subsequent polling of GetDashboardExecution may show AutoPinStatus: &quot;SUPERSEDED&quot;. In this case, call GetDashboard with IncludeContent=true to verify the version binding results.</li>
     * </ul>
     * </li>
     * <li>If QueryIds is omitted, all queries declared in the target version are executed. If QueryIds is provided, only the specified queries are executed. You can specify 1 to 50 unique query IDs.</li>
     * <li>This operation asynchronously returns an execution receipt containing the ExecutionId. Poll GetDashboardExecution, which is strictly read-only and includes AutoPinStatus, until the status changes to SUCCEEDED. Then, call GetDashboardExecutionResult to read the data.</li>
     * </ul>
     * 
     * @param request the request parameters of ExecuteDashboardQueries  ExecuteDashboardQueriesRequest
     * @return ExecuteDashboardQueriesResponse
     */
    @Override
    public CompletableFuture<ExecuteDashboardQueriesResponse> executeDashboardQueries(ExecuteDashboardQueriesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ExecuteDashboardQueries").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ExecuteDashboardQueriesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ExecuteDashboardQueriesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>You can retrieve agents created by yourself, agents visible within the current tenant, and official agents provided by the platform.</li>
     * </ul>
     * 
     * @param request the request parameters of GetAgent  GetAgentRequest
     * @return GetAgentResponse
     */
    @Override
    public CompletableFuture<GetAgentResponse> getAgent(GetAgentRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetAgent").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAgentResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAgentResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>For <code>Params.sessionId</code>, use the session ID returned by <code>CreateAgentSession</code> or <code>ListAgentSessions</code>. The business result is located in <code>JsonRpcResponse.result</code>, which is of type <code>any</code>. The fields within the object retain their actual casing.
     * This operation provides a session summary and does not return the complete message history, pending interactions, or the final state of real-time turns. For history and disconnection recovery, use <code>LoadAgentSession</code>. For approvals and Q&amp;A, read from the streaming notifications of <code>PromptAgentSession</code> or <code>LoadAgentSession</code>.</p>
     * 
     * @param request the request parameters of GetAgentSession  GetAgentSessionRequest
     * @return GetAgentSessionResponse
     */
    @Override
    public CompletableFuture<GetAgentSessionResponse> getAgentSession(GetAgentSessionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetAgentSession").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAgentSessionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAgentSessionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Use the <code>sessionId</code> returned by CreateAgentSession to query the configurations. This operation does not send messages or replay session history.</li>
     * <li>Read the current model from <code>JsonRpcResponse.result.modelId</code>. To modify it, call SetAgentSessionModel.</li>
     * <li>The thinking level is an optional advanced configuration. The supported levels and current values are subject to the actual response of this operation, which may vary across different agents, models, and sessions.</li>
     * </ul>
     * 
     * @param request the request parameters of GetAgentSessionModel  GetAgentSessionModelRequest
     * @return GetAgentSessionModelResponse
     */
    @Override
    public CompletableFuture<GetAgentSessionModelResponse> getAgentSessionModel(GetAgentSessionModelRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetAgentSessionModel").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAgentSessionModelResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAgentSessionModelResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Supports querying by <code>DashboardId</code> or <code>Name</code>. Specify only one of these parameters. If <code>IncludeContent</code> is not specified or is set to <code>false</code>, only the lightweight metadata <code>Dashboard</code> is returned.</li>
     * <li>When <code>IncludeContent</code> is set to <code>true</code>, the response parameters are filtered based on the permissions of the caller:<ul>
     * <li>All authorized roles (<code>READ</code>, <code>EDIT</code>, and <code>OWNER</code>) return the server-compiled secure runtime content <code>Content</code>, dashboard configurations (<code>ViewMode</code>, <code>RefreshPolicy</code>, <code>RefreshIntervalSeconds</code>, <code>TimeZone</code>, <code>Filters</code>, <code>InsightSlots</code>, <code>HasUnpublishedChanges</code>, <code>PublishedVersion</code>, and <code>DataUpdateTime</code>), and the binding and pinned result references for each query.</li>
     * <li>Only the <code>EDIT</code> and <code>OWNER</code> roles return edit-mode fields (<code>Source</code>, <code>FilterValues</code>, <code>CommitMessage</code>, <code>ChangeOrigin</code>, <code>RestoredFromVersion</code>, <code>GmtCreate</code>, and <code>ConnectorId</code>, <code>Sql</code>, <code>Dialect</code>, and <code>ExecutionConfig</code> for each query). These fields are excluded for the <code>READ</code> role, and <code>HasUnpublishedChanges</code> is always <code>false</code>.</li>
     * </ul>
     * </li>
     * <li>Callers with only <code>READ</code> permissions can only read <code>PublishedVersion</code>. A <code>403 Forbidden.Dashboard</code> error is returned for unpublished versions, unauthorized access, non-existent <code>Name</code> values, or when an unpublished <code>DashboardVersion</code> is specified.</li>
     * <li>Data retrieval workflow: When <code>ViewMode</code> is <code>SNAPSHOT</code>, the system preferentially calls <code>GetDashboardExecutionResult</code> by <code>Queries[].PinnedExecutionId</code> to read pinned data in pages. When <code>ViewMode</code> is <code>LIVE</code>, the reader switches filters, or the pinned results have expired, the system calls <code>ExecuteDashboardQueries</code> for asynchronous execution, polls <code>GetDashboardExecution</code> until the status is <code>SUCCEEDED</code>, and then calls <code>GetDashboardExecutionResult</code> to read the data.</li>
     * </ul>
     * 
     * @param request the request parameters of GetDashboard  GetDashboardRequest
     * @return GetDashboardResponse
     */
    @Override
    public CompletableFuture<GetDashboardResponse> getDashboard(GetDashboardRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetDashboard").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetDashboardResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetDashboardResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>This is a strictly read-only API operation and does not trigger any write or retroactive pinning operations.</li>
     * <li>Users with the <code>OWNER</code> or <code>EDIT</code> role can query the execution records of queries in the dashboard. Users with the <code>READ</code> role can only query the execution records that they initiated in the current <code>PublishedVersion</code>.</li>
     * <li><code>Status</code> state machine description:<ul>
     * <li>Non-terminal states: <code>QUEUED</code> (queued) and <code>RUNNING</code> (executing or writing results). The caller can continue to poll.</li>
     * <li>Terminal states: <code>SUCCEEDED</code> (execution succeeded, and you can call <code>GetDashboardExecutionResult</code> to read the results), <code>FAILED</code> (execution failed, see <code>Error</code> for details), <code>CANCELLED</code> (canceled), and <code>EXPIRED</code> (the execution deadline <code>DeadlineAt</code> is exceeded, and you must call <code>ExecuteDashboardQueries</code> again).</li>
     * </ul>
     * </li>
     * <li>If the execution is initiated by <code>ExecuteDashboardQueries(AutoPin=true)</code>, the <code>AutoPinStatus</code> parameter is additionally returned. Valid values: <code>PENDING</code> (waiting for the entire batch to complete pinning), <code>PINNED</code> (the current batch is pinned), <code>SUPERSEDED</code> (overwritten by a newer batch), and <code>FAILED</code> (a failure or timeout occurred in the batch, or the pinning validation failed).</li>
     * <li>The <code>Error</code> object is returned only when the execution reaches a non-success terminal state or fails. You can use <code>Error.Retryable</code> to determine whether a retry is recommended.</li>
     * </ul>
     * 
     * @param request the request parameters of GetDashboardExecution  GetDashboardExecutionRequest
     * @return GetDashboardExecutionResponse
     */
    @Override
    public CompletableFuture<GetDashboardExecutionResponse> getDashboardExecution(GetDashboardExecutionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetDashboardExecution").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetDashboardExecutionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetDashboardExecutionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Permission rules:<ul>
     * <li>Callers with only <code>READ</code> permissions can read the execution results pinned to the current published version (<code>PinnedExecutionId</code>), as well as the real-time or filter-switching query results they initiated in the current published version. Querying other execution IDs returns <code>404 Execution.NotFound</code>.</li>
     * <li>Callers with <code>OWNER</code> or <code>EDIT</code> permissions can read published results and successful trial run results that are not yet pinned.</li>
     * </ul>
     * </li>
     * <li>Only execution results with the <code>SUCCEEDED</code> status are readable. If the execution is not finished, <code>409 Execution.NotFinished</code> is returned. If the result has expired, <code>409 Execution.ResultExpired</code> is returned.</li>
     * <li><code>Rows</code> is a JSON string of a two-dimensional array. The elements in each row correspond one-to-one with the column order in <code>Columns</code>. Cell types can be string, number, Boolean, or <code>null</code>. <code>DECIMAL</code> values are uniformly output as strings, and <code>DATETIME</code> values are uniformly output in ISO 8601 UTC format.</li>
     * <li>Use <code>NextToken</code> (an opaque pagination token returned by the server) and <code>MaxResults</code> (1 to 500 rows per page, default 100) for pagination. Do not pass <code>NextToken</code> when querying the first page. <code>NextToken</code> is empty or not returned when there are no more rows.</li>
     * </ul>
     * 
     * @param request the request parameters of GetDashboardExecutionResult  GetDashboardExecutionResultRequest
     * @return GetDashboardExecutionResultResponse
     */
    @Override
    public CompletableFuture<GetDashboardExecutionResultResponse> getDashboardExecutionResult(GetDashboardExecutionResultRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetDashboardExecutionResult").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetDashboardExecutionResultResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetDashboardExecutionResultResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Queries the details of a fully managed embodied operator node under the current tenant by TaskId, including the execute status, normalized freeze input, effective business parameters, progress counts, error message, and the customer-accessible result folder.</li>
     * <li>Enforces strict tenant isolation: returns 404 ResourceNotFound if the node does not exist or does not belong to the current primary account.</li>
     * <li>When OutputUri is explicitly specified for a single-video quality inspection node, the report is written to this folder with the file name <TaskId>.json. When querying node details, OutputUri returns the folder where the report is located. If no folder is specified or batch input is used, refer to the actual result folder returned. This field is not returned for nodes that use platform-managed storage.</li>
     * <li>Signed query parameters and platform-managed paths in Input are desensitized or omitted. If VersionId is omitted when committing in DATASET_VERSION pattern, the actual freeze version identity during the acceptance phase is echoed here.</li>
     * <li>Progress is returned only for embodied_precheck_mc after the logical detailed list is freeze and verified. It is omitted for other operators or when the checklist is not ready.</li>
     * <li>ResultStatus and ResultErrorCode independently reflect the artifact archiving status and do not override the node execute status State and the node failed code ErrorCode. If Name is not specified during creation, TaskId is returned.</li>
     * </ul>
     * 
     * @param request the request parameters of GetEmbodiedOperatorTask  GetEmbodiedOperatorTaskRequest
     * @return GetEmbodiedOperatorTaskResponse
     */
    @Override
    public CompletableFuture<GetEmbodiedOperatorTaskResponse> getEmbodiedOperatorTask(GetEmbodiedOperatorTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetEmbodiedOperatorTask").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetEmbodiedOperatorTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetEmbodiedOperatorTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Query target:<ul>
     * <li>Queries by <code>Name</code>. Querying by <code>SkillId</code> is not supported.</li>
     * <li>Preferentially returns the skill with the same name that is visible to the caller in the current tenant. If no visible record is found, queries the official skill with the same name.</li>
     * <li>Returns the current skill if <code>SkillVersion</code> is omitted. This parameter is omitted by default.</li>
     * </ul>
     * </li>
     * <li>Download URL:<ul>
     * <li><code>Network</code> supports <code>public</code> and <code>internal</code>. If omitted, no download URL is generated.</li>
     * <li>If the skill has an accessible artifact, returns a temporary <code>DownloadUrl</code> and the corresponding <code>DownloadUrlNetwork</code>.</li>
     * <li>If the artifact does not exist, is inaccessible, or the URL generation fails, the skill query can still succeed, but the download URL-related fields may not be returned.</li>
     * <li>The original <code>bundleUrl</code> used during creation is not saved and is not returned by this operation.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of GetSkill  GetSkillRequest
     * @return GetSkillResponse
     */
    @Override
    public CompletableFuture<GetSkillResponse> getSkill(GetSkillRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetSkill").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetSkillResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetSkillResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Specify at least one of TransitId and FilePath. If both are provided, TransitId takes precedence.</li>
     * <li>Use the TransitId returned by CreateTransitUploadPolicy. TransitId is a temporary capability identifier in the file upload process. Do not forward it to unrelated users.</li>
     * <li>FilePath is the opaque object path returned by CreateTransitUploadPolicy. Callers must use it as is. Do not parse, modify, or concatenate it.</li>
     * <li>When you query by FilePath, an error is returned if the record does not exist or is inaccessible to the current caller.</li>
     * <li>ExpireMs specifies the validity period of the download URL in milliseconds. The default value is 900000, which indicates 15 minutes. The validity period is rounded down to the nearest second. For example, 1500 milliseconds takes effect as 1 second.</li>
     * <li>ExpireAt is the expiration time of the transit record, not the expiration time of the download URL. Querying, generating a download URL, and confirming the upload do not extend the validity period of the record.</li>
     * </ul>
     * 
     * @param request the request parameters of GetTransitMeta  GetTransitMetaRequest
     * @return GetTransitMetaResponse
     */
    @Override
    public CompletableFuture<GetTransitMetaResponse> getTransitMeta(GetTransitMetaRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetTransitMeta").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetTransitMetaResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetTransitMetaResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the global workflow configuration for a tenant and region. The content is sensitive information. In addition to the permissions required for this operation, the ada:DownloadFile permission is also required.</p>
     * 
     * @param request the request parameters of GetWorkflowGlobalEnv  GetWorkflowGlobalEnvRequest
     * @return GetWorkflowGlobalEnvResponse
     */
    @Override
    public CompletableFuture<GetWorkflowGlobalEnvResponse> getWorkflowGlobalEnv(GetWorkflowGlobalEnvRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetWorkflowGlobalEnv").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetWorkflowGlobalEnvResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetWorkflowGlobalEnvResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>You can filter sessions by agent name. Omit <code>Params.NextToken</code> for the first page. To continue querying, keep the filter conditions and page size unchanged, and pass the <code>JsonRpcResponse.Result.NextToken</code> returned from the previous page as is to <code>Params.NextToken</code>. Pagination ends when it is not returned or is empty.
     * The list returns session summaries such as session ID, title, and time, but does not provide the final state of turn execution. After selecting a session, you can use <code>GetAgentSession</code> to query details or <code>LoadAgentSession</code> to load history.
     * <code>Params</code> in the request, and <code>JsonRpcResponse</code> and <code>Result</code> in the response are explicit objects. The pagination field <code>MaxResults</code> is of the <code>integer&lt;int32&gt;</code> type, and <code>NextToken</code> is of the <code>string</code> type. <code>SessionList</code> retains the <code>any</code> type. For session summary fields, see the supplementary description.</p>
     * 
     * @param request the request parameters of ListAgentSessions  ListAgentSessionsRequest
     * @return ListAgentSessionsResponse
     */
    @Override
    public CompletableFuture<ListAgentSessionsResponse> listAgentSessions(ListAgentSessionsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ListAgentSessions").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAgentSessionsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAgentSessionsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>By default, returns official agents provided by the platform and tenant agents visible to the current identity.</li>
     * <li>If <code>Scope=SYSTEM</code>, only official agents are queried. If <code>Scope=CUSTOM</code>, only custom agents are queried.</li>
     * <li>Supports both cursor-based pagination and page number-based pagination. When using cursor-based pagination, pass the <code>NextToken</code> value exactly as returned in the next request, and keep the calling identity, filter conditions, and <code>MaxResults</code> unchanged.</li>
     * </ul>
     * 
     * @param request the request parameters of ListAgents  ListAgentsRequest
     * @return ListAgentsResponse
     */
    @Override
    public CompletableFuture<ListAgentsResponse> listAgents(ListAgentsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ListAgents").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAgentsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAgentsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Only callers with <code>OWNER</code> or <code>EDIT</code> permissions can query the version history. Callers with <code>READ</code> or no permissions will receive a <code>403 Forbidden.Dashboard</code> error.</li>
     * <li>Versions are returned in descending order of version number, with the latest version first.</li>
     * <li>Cursor-based pagination is used. If the response returns a non-empty <code>NextToken</code>, use it as the <code>NextToken</code> for the next request to retrieve more results. If no more results are available, <code>NextToken</code> is empty or not returned.</li>
     * </ul>
     * 
     * @param request the request parameters of ListDashboardVersions  ListDashboardVersionsRequest
     * @return ListDashboardVersionsResponse
     */
    @Override
    public CompletableFuture<ListDashboardVersionsResponse> listDashboardVersions(ListDashboardVersionsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ListDashboardVersions").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListDashboardVersionsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListDashboardVersionsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Returns only dashboards that the current caller has permission to access. Dashboards with OWNER or EDIT permissions are visible. Dashboards with only READ permission are visible only if at least one version has been published.</li>
     * <li>Supports exact match by Name, substring match by Keyword on the display title (or URL name if no title is set), and sorting by update time or creation time.</li>
     * <li>Uses cursor-based pagination. If the response returns a non-empty NextToken, use it as the NextToken in the next request to retrieve more data. If no more results are available, NextToken is empty or not returned.</li>
     * </ul>
     * 
     * @param request the request parameters of ListDashboards  ListDashboardsRequest
     * @return ListDashboardsResponse
     */
    @Override
    public CompletableFuture<ListDashboardsResponse> listDashboards(ListDashboardsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ListDashboards").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListDashboardsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListDashboardsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Performs a paged query to retrieve the mapping records and statistical summary of members (including platform users and RAM roles) and business system user IDs under a specified data source permission integration.</li>
     * <li>You must specify either IntegrationId or ConnectorId in the request. If UserSourceId is omitted, the default business identity system of the current database is queried.</li>
     * <li>Supports combined filtering by organization group (GroupId), attach status (MappingStatus), and keyword (Keyword). The results also expose the associated employee ID (EmployeeId) and corporate mailbox (Email) of the members through synchronization to facilitate automated reconciliation.</li>
     * <li>When paging, pass the NextToken returned from the previous page and keep the other filter conditions unchanged. An empty character string for the returned NextToken indicates the last page.</li>
     * </ul>
     * <h2>Request example</h2>
     * <pre><code class="language-json">{
     *   &quot;IntegrationId&quot;: &quot;dpint_01j8example001&quot;,
     *   &quot;UserSourceId&quot;: &quot;dpus_01j8example001&quot;,
     *   &quot;MappingStatus&quot;: &quot;mapped&quot;,
     *   &quot;MaxResults&quot;: 20
     * }
     * </code></pre>
     * <h2>Successful response example</h2>
     * <pre><code class="language-json">{
     *   &quot;Items&quot;: [
     *     {
     *       &quot;PrincipalType&quot;: &quot;User&quot;,
     *       &quot;PrincipalId&quot;: &quot;ada-1000000000000001&quot;,
     *       &quot;DisplayName&quot;: &quot;Zhang San&quot;,
     *       &quot;EmployeeId&quot;: &quot;084102&quot;,
     *       &quot;Email&quot;: &quot;zhangsan@example.com&quot;,
     *       &quot;DepartmentNames&quot;: [
     *         &quot;East China Sales Department&quot;,
     *         &quot;Retail Operations Group&quot;
     *       ],
     *       &quot;EngineUser&quot;: &quot;ada_u_01j8example001&quot;,
     *       &quot;UserSourceId&quot;: &quot;dpus_01j8example001&quot;,
     *       &quot;CustomerUserId&quot;: &quot;emp_001&quot;,
     *       &quot;UserSourceBindings&quot;: [
     *         {
     *           &quot;UserSourceId&quot;: &quot;dpus_01j8example001&quot;,
     *           &quot;UserSourceName&quot;: &quot;Retail ERP Account System&quot;,
     *           &quot;CustomerUserId&quot;: &quot;emp_001&quot;,
     *           &quot;Revision&quot;: 3
     *         }
     *       ],
     *       &quot;AuthorizedTableCount&quot;: 5,
     *       &quot;Revision&quot;: 3
     *     }
     *   ],
     *   &quot;Summary&quot;: {
     *     &quot;TotalCount&quot;: 120,
     *     &quot;MappedCount&quot;: 98,
     *     &quot;UnmappedCount&quot;: 22
     *   },
     *   &quot;MaxResults&quot;: 20,
     *   &quot;NextToken&quot;: &quot;&quot;,
     *   &quot;RequestId&quot;: &quot;0A1B2C3D-4E5F-6789-ABCD-EF0123456789&quot;
     * }
     * </code></pre>
     * 
     * @param request the request parameters of ListDataPermissionCustomerIdentities  ListDataPermissionCustomerIdentitiesRequest
     * @return ListDataPermissionCustomerIdentitiesResponse
     */
    @Override
    public CompletableFuture<ListDataPermissionCustomerIdentitiesResponse> listDataPermissionCustomerIdentities(ListDataPermissionCustomerIdentitiesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ListDataPermissionCustomerIdentities").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListDataPermissionCustomerIdentitiesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListDataPermissionCustomerIdentitiesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Performs a paged query to retrieve the authorization data details for a specified permission granularity in the managed authorization table of the destination database, and returns the permission dimension definitions (<code>Slots</code>), managed table name (<code>ManagedTableName</code>), and total row count (<code>TotalCount</code>) for the granularity.</li>
     * <li>Supports exact filtering by <code>CustomerUserId</code> or fuzzy search by <code>Keyword</code> across business system user IDs, dimension values, and remarks.</li>
     * <li>When paginating, pass the <code>NextToken</code> returned from the previous page and keep the filter conditions unchanged. An empty string for <code>NextToken</code> indicates that the last page is reached.</li>
     * </ul>
     * <h2>Additional response parameter descriptions</h2>
     * <h3><code>Rows[].Dimensions</code></h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>&lt;Dimension code&gt;</code></td>
     * <td>any</td>
     * <td>The key corresponds one-to-one with <code>Slots[].Key</code> of the current granularity. The value is text (<code>DataType=text</code>, which can be <code>*</code> when <code>AllowWildcard=true</code> is enabled) or a 64-bit integer (<code>DataType=bigint</code>).</td>
     * <td><code>&quot;East China&quot;</code></td>
     * </tr>
     * </tbody></table>
     * <h2>Request example</h2>
     * <pre><code class="language-json">{
     *   &quot;GranularityId&quot;: &quot;dpgran_01j8example001&quot;,
     *   &quot;CustomerUserId&quot;: &quot;emp_001&quot;,
     *   &quot;MaxResults&quot;: 20
     * }
     * </code></pre>
     * <h2>Sample success response</h2>
     * <pre><code class="language-json">{
     *   &quot;GranularityId&quot;: &quot;dpgran_01j8example001&quot;,
     *   &quot;ManagedTableName&quot;: &quot;ada_security.perm_dpgran_01j8example001&quot;,
     *   &quot;Slots&quot;: [
     *     {
     *       &quot;Key&quot;: &quot;region_code&quot;,
     *       &quot;Label&quot;: &quot;Sales region&quot;,
     *       &quot;DataType&quot;: &quot;text&quot;,
     *       &quot;AllowWildcard&quot;: true
     *     },
     *     {
     *       &quot;Key&quot;: &quot;brand_id&quot;,
     *       &quot;Label&quot;: &quot;Brand ID&quot;,
     *       &quot;DataType&quot;: &quot;bigint&quot;,
     *       &quot;AllowWildcard&quot;: false
     *     }
     *   ],
     *   &quot;Rows&quot;: [
     *     {
     *       &quot;CustomerUserId&quot;: &quot;emp_001&quot;,
     *       &quot;MatchedPrincipals&quot;: [
     *         {
     *           &quot;PrincipalType&quot;: &quot;User&quot;,
     *           &quot;PrincipalId&quot;: &quot;ada-1000000000000001&quot;,
     *           &quot;DisplayName&quot;: &quot;Zhang San&quot;
     *         }
     *       ],
     *       &quot;Dimensions&quot;: {
     *         &quot;region_code&quot;: &quot;East China&quot;,
     *         &quot;brand_id&quot;: 1001
     *       },
     *       &quot;Remark&quot;: &quot;Store authorization for the East China region&quot;,
     *       &quot;LastRequestId&quot;: &quot;0A1B2C3D-4E5F-6789-ABCD-EF0123456789&quot;,
     *       &quot;UpdatedAtMs&quot;: 1788332400000
     *     }
     *   ],
     *   &quot;TotalCount&quot;: 1,
     *   &quot;MaxResults&quot;: 20,
     *   &quot;NextToken&quot;: &quot;&quot;,
     *   &quot;RequestId&quot;: &quot;0A1B2C3D-4E5F-6789-ABCD-EF0123456789&quot;
     * }
     * </code></pre>
     * 
     * @param request the request parameters of ListDataPermissionGranularityRows  ListDataPermissionGranularityRowsRequest
     * @return ListDataPermissionGranularityRowsResponse
     */
    @Override
    public CompletableFuture<ListDataPermissionGranularityRowsResponse> listDataPermissionGranularityRows(ListDataPermissionGranularityRowsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ListDataPermissionGranularityRows").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListDataPermissionGranularityRowsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListDataPermissionGranularityRowsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Performs a paged query for the summary of embodied operator nodes under the current tenant. The results are sorted in descending order by acceptance time.</li>
     * <li>Supports combined filtering by <code>OperatorId</code>, <code>Keyword</code>, and <code>Statuses</code>. All filters are applied before paging. Omit the corresponding parameters if filtering is not required.</li>
     * <li>The <code>NextToken</code> is attached to the current invoke operation and the set of filter conditions. You can adjust <code>MaxResults</code> when fetching the next page, but changing any filter condition invalidates the original token and returns a <code>400 InvalidNextToken</code> error.</li>
     * <li>The default value of <code>MaxResults</code> is <code>20</code>. If you pass <code>0</code>, the default value is used. If you pass a value greater than <code>100</code>, it is processed as <code>100</code>.</li>
     * <li>If undeclared or duplicate query parameters are passed, a <code>400 InvalidParameter</code> error is returned.</li>
     * </ul>
     * 
     * @param request the request parameters of ListEmbodiedOperatorTasks  ListEmbodiedOperatorTasksRequest
     * @return ListEmbodiedOperatorTasksResponse
     */
    @Override
    public CompletableFuture<ListEmbodiedOperatorTasksResponse> listEmbodiedOperatorTasks(ListEmbodiedOperatorTasksRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ListEmbodiedOperatorTasks").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListEmbodiedOperatorTasksResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListEmbodiedOperatorTasksResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>For text sessions, pass <code>ModelType=text</code> and use <code>MaxResults</code> and <code>NextToken</code> for paging. Obtain the model identifier from <code>Models[].Id</code> and pass it as <code>Params.modelId</code> to SetAgentSessionModel.</li>
     * <li>Visibility in the model catalog does not mean the target session supports the model. After setting the model, refer to the return value of SetAgentSessionModel or the query result of GetAgentSessionModel.</li>
     * <li><code>ThinkingLevels</code> and <code>ThinkingLevel</code> are used for optional thinking level configurations and do not affect the integration flow for selecting a model only.</li>
     * </ul>
     * 
     * @param request the request parameters of ListModels  ListModelsRequest
     * @return ListModelsResponse
     */
    @Override
    public CompletableFuture<ListModelsResponse> listModels(ListModelsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ListModels").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListModelsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListModelsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Query and filter: <ul>
     * <li><code>Scope=SYSTEM</code> queries only official skills, and <code>Scope=CUSTOM</code> queries only custom skills. If omitted, both are queried.</li>
     * <li>Custom skills with <code>user</code> visibility are visible only to the creator, while skills with <code>tenant</code> visibility are visible to the current tenant.</li>
     * <li>Supports filtering by <code>CreatorId</code>, <code>Q</code>, and <code>Visibility</code>. <code>Q</code> performs a fuzzy match on the skill name or description.</li>
     * <li>Results are sorted by update time in descending order by default.</li>
     * </ul>
     * </li>
     * <li>Pagination: <ul>
     * <li>Cursor-based pagination uses <code>MaxResults</code> and <code>NextToken</code>. Do not pass <code>NextToken</code> for the first query. For subsequent pages, use the token from the previous response. When using <code>NextToken</code> for subsequent pages, <code>CreatorId</code>, <code>Q</code>, <code>Visibility</code>, <code>Scope</code>, and <code>MaxResults</code> must remain the same as the previous page. If you modify the query conditions, you must restart the query from the first page.</li>
     * <li>Page number-based pagination uses <code>PageNumber</code> and <code>PageSize</code>. If <code>MaxResults</code> is explicitly passed, cursor-based pagination takes precedence. If <code>NextToken</code> is passed, <code>PageNumber</code> is ignored.</li>
     * </ul>
     * </li>
     * <li>Returned content: <ul>
     * <li>This operation returns only skill summaries and does not generate bundle download URLs. To obtain a download URL, call <code>GetSkill</code> and specify <code>Network</code>.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of ListSkills  ListSkillsRequest
     * @return ListSkillsResponse
     */
    @Override
    public CompletableFuture<ListSkillsResponse> listSkills(ListSkillsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ListSkills").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListSkillsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListSkillsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>A standard load requires only the session ID. It returns the configuration, history, and output to be continuously received. The response is SSE, not a standard JSON message list.</li>
     * <li>When resuming from a disconnection, pass back the actually received cursor, event epoch, and turn ID. History and increments may be returned simultaneously. Existing pages should be rebuilt or deduplicated based on the confirmed cursor. Do not directly append all returned data.</li>
     * <li>During the load process, you may receive pending approvals or questions again. Use the interaction notification that is still valid for this session to call ReplyAgentSession.</li>
     * <li>For an idle session, <code>stopReason=end_turn</code> may only indicate the end of the current load. It cannot be used to determine the success of a previously interrupted turn. You must associate it with the actual desired state of the target turn. If it cannot be determined, keep the result for verification.</li>
     * </ul>
     * 
     * @param request the request parameters of LoadAgentSession  LoadAgentSessionRequest
     * @return LoadAgentSessionResponse
     */
    @Override
    public CompletableFuture<LoadAgentSessionResponse> loadAgentSession(LoadAgentSessionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("LoadAgentSession").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(LoadAgentSessionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<LoadAgentSessionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    @Override
    public ResponseIterable<LoadAgentSessionResponseBody> loadAgentSessionWithResponseIterable(LoadAgentSessionRequest request) {
        this.handler.validateRequestModel(request);
        TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.SSE).setAction("LoadAgentSession").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
        LoadAgentSessionResponseBodyIterator iterator = LoadAgentSessionResponseBodyIterator.create();
        ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withHttpResponseHandler(new SSEHttpResponseHandler(iterator));
        this.handler.execute(params);
        return new ResponseIterable<>(iterator);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Pass the session ID returned by CreateAgentSession to Params.sessionId and place the user text in Params.prompt.</li>
     * <li>If an execution or pending interaction is already in progress, the default call path rejects new prompts. After receiving an approval or Q&amp;A notification, submit the selection or answer through ReplyAgentSession before you continue reading the original stream.</li>
     * <li>A connection interruption does not cancel the execution. If the result is unknown, call LoadAgentSession to resume reading. Submitting a prompt repeatedly may generate new messages. Duplicate Id values are not deduplicated.</li>
     * </ul>
     * 
     * @param request the request parameters of PromptAgentSession  PromptAgentSessionRequest
     * @return PromptAgentSessionResponse
     */
    @Override
    public CompletableFuture<PromptAgentSessionResponse> promptAgentSession(PromptAgentSessionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("PromptAgentSession").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(PromptAgentSessionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<PromptAgentSessionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    @Override
    public ResponseIterable<PromptAgentSessionResponseBody> promptAgentSessionWithResponseIterable(PromptAgentSessionRequest request) {
        this.handler.validateRequestModel(request);
        TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.SSE).setAction("PromptAgentSession").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
        PromptAgentSessionResponseBodyIterator iterator = PromptAgentSessionResponseBodyIterator.create();
        ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withHttpResponseHandler(new SSEHttpResponseHandler(iterator));
        this.handler.execute(params);
        return new ResponseIterable<>(iterator);
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Requires OWNER or EDIT permissions. Returns 403 Forbidden.Dashboard if you lack the required permissions.</li>
     * <li>When the target version is in snapshot pattern (viewMode: &quot;snapshot&quot;), all queries in the version must have been executed by using ExecuteDashboardQueries (Settings: AutoPin=true) and their valid results must be automatically pinned. The results must also meet the output contract and budget limits. Returns 409 Dashboard.ResultsNotPinned if any query lacks pinned valid results, and returns 400 InvalidParameter if the pinned results do not meet the output contract or budget limits. In real-time mode (viewMode: &quot;live&quot;), query results do not need to be pinned in advance.</li>
     * <li>Blank HTML dashboards (with no valid display content and no query definitions) cannot be published. The invoke returns 409 Conflict.</li>
     * <li>Uses ExpectedRevision for optimistic concurrent control. Returns 409 Conflict.ResourceVersion if the dashboard has been modified by another request.</li>
     * <li>After a successful publish, invokers with only READ permissions can read the published version and its compiled runtime content by using GetDashboard (Settings: IncludeContent=true).</li>
     * </ul>
     * 
     * @param request the request parameters of PublishDashboardVersion  PublishDashboardVersionRequest
     * @return PublishDashboardVersionResponse
     */
    @Override
    public CompletableFuture<PublishDashboardVersionResponse> publishDashboardVersion(PublishDashboardVersionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("PublishDashboardVersion").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(PublishDashboardVersionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<PublishDashboardVersionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Overwrites all authorization data for a specified business system user ID (<code>CustomerUserId</code>) at the permission granularity with the target full set. This is applicable to scenarios such as employee transfers, permission changes, or permission revocation upon resignation.</li>
     * <li><code>Rows</code> supports 0 to 2,000 rows per request. Passing an empty array <code>[]</code> clears all authorization data for the user at this permission granularity.</li>
     * <li>The <code>Dimensions</code> of each row must contain all dimension codes defined for the permission granularity, and the value types and wildcard configurations must meet the granularity definition. If any row fails validation, the entire overwrite operation is rejected, and the original authorization data remains unchanged.</li>
     * <li>If the optional parameter <code>IntegrationId</code> is provided, the server additionally verifies the ownership relationship between <code>GranularityId</code> and the permission integration.</li>
     * </ul>
     * <h2>Additional request parameter descriptions.</h2>
     * <h3><code>Rows[].Dimensions</code></h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>&lt;Dimension code&gt;</code></td>
     * <td>any</td>
     * <td>Required. The key must correspond one-to-one with <code>Slots[].Key</code> in the permission granularity definition. For <code>text</code> dimensions, pass a non-empty string (pass <code>*</code> when wildcards are enabled). For <code>bigint</code> dimensions, pass a 64-bit integer.</td>
     * <td><code>&quot;East China&quot;</code></td>
     * </tr>
     * </tbody></table>
     * <h2>Sample request</h2>
     * <pre><code class="language-json">{
     *   &quot;IntegrationId&quot;: &quot;dpint_01j8example001&quot;,
     *   &quot;GranularityId&quot;: &quot;dpgran_01j8example001&quot;,
     *   &quot;CustomerUserId&quot;: &quot;emp_001&quot;,
     *   &quot;Rows&quot;: [
     *     {
     *       &quot;Dimensions&quot;: {
     *         &quot;region_code&quot;: &quot;East China&quot;,
     *         &quot;brand_id&quot;: 1001
     *       },
     *       &quot;Remark&quot;: &quot;All brands in East China region&quot;
     *     },
     *     {
     *       &quot;Dimensions&quot;: {
     *         &quot;region_code&quot;: &quot;South China&quot;,
     *         &quot;brand_id&quot;: 1002
     *       },
     *       &quot;Remark&quot;: &quot;South China region collaboration&quot;
     *     }
     *   ]
     * }
     * </code></pre>
     * <h2>Sample success response</h2>
     * <pre><code class="language-json">{
     *   &quot;Success&quot;: true,
     *   &quot;GranularityId&quot;: &quot;dpgran_01j8example001&quot;,
     *   &quot;CustomerUserId&quot;: &quot;emp_001&quot;,
     *   &quot;PreviousRowCount&quot;: 1,
     *   &quot;CurrentRowCount&quot;: 2,
     *   &quot;AddedCount&quot;: 1,
     *   &quot;RemovedCount&quot;: 0,
     *   &quot;RequestId&quot;: &quot;0A1B2C3D-4E5F-6789-ABCD-EF0123456789&quot;
     * }
     * </code></pre>
     * 
     * @param request the request parameters of ReplaceDataPermissionUserGranularityRows  ReplaceDataPermissionUserGranularityRowsRequest
     * @return ReplaceDataPermissionUserGranularityRowsResponse
     */
    @Override
    public CompletableFuture<ReplaceDataPermissionUserGranularityRowsResponse> replaceDataPermissionUserGranularityRows(ReplaceDataPermissionUserGranularityRowsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ReplaceDataPermissionUserGranularityRows").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ReplaceDataPermissionUserGranularityRowsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ReplaceDataPermissionUserGranularityRowsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Read <code>data.sessionId</code>, <code>data.requestId</code>, and <code>data.options</code> from the <code>permission_request</code> notification of PromptAgentSession or LoadAgentSession. This operation uses the interaction ID, not the tool invocation ID or the server-side RequestId.</li>
     * <li>When selecting an action, use the <code>optionId</code> actually provided in the notification. For Q&amp;A scenarios, you must also write the question key and answer text into <code>answers</code>. Do not pass this field for regular tool approvals.</li>
     * <li><code>accepted=true</code> only indicates that the reply has been accepted. Subsequent output is still read through Prompt/Load. <code>false</code> indicates that the reply is not adopted this time. You should reload the current interaction and not automatically change to approve other requests.</li>
     * </ul>
     * 
     * @param request the request parameters of ReplyAgentSession  ReplyAgentSessionRequest
     * @return ReplyAgentSessionResponse
     */
    @Override
    public CompletableFuture<ReplyAgentSessionResponse> replyAgentSession(ReplyAgentSessionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ReplyAgentSession").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ReplyAgentSessionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ReplyAgentSessionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>The restoration does not overwrite or delete historical versions. Instead, it creates a new incremented version based on the author source, filter values, and valid query bindings of the target historical version. The <code>ChangeOrigin</code> of the new version is recorded as <code>MANUAL</code>, and the <code>RestoredFromVersion</code> is recorded as the source version number.</li>
     * <li>You must have <code>OWNER</code> or <code>EDIT</code> permissions. If you do not have the required permissions, a <code>403 Forbidden.Dashboard</code> error is returned.</li>
     * <li>Optimistic concurrency control is implemented by using <code>ExpectedRevision</code>. If the dashboard has been modified by another request, a <code>409 Conflict.ResourceVersion</code> error is returned.</li>
     * <li>The new version generated by the restoration is not automatically published. To make it take effect, call <code>PublishDashboardVersion</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of RestoreDashboardVersion  RestoreDashboardVersionRequest
     * @return RestoreDashboardVersionResponse
     */
    @Override
    public CompletableFuture<RestoreDashboardVersionResponse> restoreDashboardVersion(RestoreDashboardVersionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("RestoreDashboardVersion").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RestoreDashboardVersionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RestoreDashboardVersionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Saves or queries the global workflow configuration by tenant and region. The content is sensitive information.</p>
     * 
     * @param request the request parameters of SaveWorkflowGlobalEnv  SaveWorkflowGlobalEnvRequest
     * @return SaveWorkflowGlobalEnvResponse
     */
    @Override
    public CompletableFuture<SaveWorkflowGlobalEnvResponse> saveWorkflowGlobalEnv(SaveWorkflowGlobalEnvRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SaveWorkflowGlobalEnv").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SaveWorkflowGlobalEnvResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SaveWorkflowGlobalEnvResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Pass the <code>sessionId</code> returned by CreateAgentSession and the <code>Models[].Id</code> returned by ListModels as <code>Params.sessionId</code> and <code>Params.modelId</code>, respectively. The visibility of a model in the model catalog does not mean that the target session supports the model. The final validation is performed by the target session.</li>
     * <li><code>modelId</code> is required. When you only modify the model, you can omit <code>thinkingLevel</code>. For more information about how to configure the thinking level, see the supplementary description of request parameters.</li>
     * <li>This operation only modifies the target session and does not modify the global default model of the agent or account. The session may deny configuration modifications during execution, and switching during runtime is not guaranteed to be supported.</li>
     * <li>The model and thinking level settings are applied step by step. If the call fails, the model may have already been changed, and an overall rollback is not guaranteed. You should call GetAgentSessionModel to query the current configuration before deciding on subsequent operations. After a successful call, you can read the actual effective values from the returned result.</li>
     * </ul>
     * 
     * @param request the request parameters of SetAgentSessionModel  SetAgentSessionModelRequest
     * @return SetAgentSessionModelResponse
     */
    @Override
    public CompletableFuture<SetAgentSessionModelResponse> setAgentSessionModel(SetAgentSessionModelRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SetAgentSessionModel").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SetAgentSessionModelResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SetAgentSessionModelResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Submits a fully managed embodied operator task. Currently, <code>embodied_precheck_mc</code> (post-collection video quality check, default version <code>v1.0.0</code>) is publicly available.</li>
     * <li>A successful acceptance only indicates that the task has been created and a <code>TaskId</code> and an initial <code>State</code> (typically <code>accepted</code>) are returned. It does not mean that the remote execution is complete. Use <code>GetEmbodiedOperatorTask</code> to query the execution status, progress, and actual result directory.</li>
     * <li><code>ClientToken</code> provides idempotency protection at the main account and caller dimension. Replaying a request with the same business parameters returns the original task. Reusing the same token with different business parameters returns <code>409 EmbodiedOperator.IdempotencyConflict</code>.</li>
     * <li>The task creation operation verifies the operator access permissions for the main account. If the account is not in the whitelist, <code>403 EmbodiedOperator.AccessDenied</code> is returned. The system also verifies the commercial activation and readiness status of the MaxCompute operator in the current region. If the operator is not activated, suspended, or not ready, <code>409 McOperatorProductNotOpened</code>, <code>McOperatorProductInactive</code>, or <code>EmbodiedOperator.McProductNotReady</code> is returned, respectively.</li>
     * <li><code>TargetSourceId</code> is only allowed for native OSS HTTPS signed videos (<code>OSS_VIDEO</code> without <code>SourceId</code>) or read-only public datasets (<code>DATASET_VERSION</code>) of <code>embodied_precheck_mc</code>. It is used to write outputs to a writable OSS data source owned by the customer. Passing this parameter for other input patterns returns <code>400 InvalidParameter</code>. For the preceding two input types, if only the customer <code>OutputUri</code> is specified without <code>TargetSourceId</code>, <code>403 Forbidden</code> is returned. After <code>TargetSourceId</code> is specified, the platform also stages the input video to the target customer OSS. Evaluate the storage usage and write permissions accordingly.</li>
     * <li>For a single-video quality check task (<code>OSS_VIDEO</code>), if <code>OutputUri</code> is explicitly specified, the report is written to this directory with the file name <code>&lt;TaskId&gt;.json</code>. If no directory is specified or batch input (<code>OSS_PATH</code> or <code>DATASET_VERSION</code>) is used, refer to the actual result directory returned by <code>GetEmbodiedOperatorTask</code>. <code>OutputUri</code> must be within the scope of an authorized writable data source and must not overlap with the input path or a registered dataset directory.</li>
     * <li>In <code>DATASET_VERSION</code> mode, if <code>VersionId</code> is omitted or an empty string is passed, the system automatically parses and freezes the latest published version during the acceptance phase. Subsequent retries with the same <code>ClientToken</code> will not drift due to the release of a new version.</li>
     * </ul>
     * 
     * @param request the request parameters of SubmitEmbodiedOperatorTask  SubmitEmbodiedOperatorTaskRequest
     * @return SubmitEmbodiedOperatorTaskResponse
     */
    @Override
    public CompletableFuture<SubmitEmbodiedOperatorTaskResponse> submitEmbodiedOperatorTask(SubmitEmbodiedOperatorTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SubmitEmbodiedOperatorTask").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SubmitEmbodiedOperatorTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SubmitEmbodiedOperatorTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li><code>Name</code> is used only to locate the agent and cannot be modified after creation.</li>
     * <li>Each agent can be bound to only one knowledge base.</li>
     * <li><code>Tools</code> is updated according to the rules below. If <code>Skills</code> or <code>KnowledgeBases</code> is not passed, the original value is retained. If a non-empty array is passed, it replaces the original value entirely. If an empty array is passed, the corresponding binding is removed. Other optional fields retain their original values if not passed.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateAgent  UpdateAgentRequest
     * @return UpdateAgentResponse
     */
    @Override
    public CompletableFuture<UpdateAgentResponse> updateAgent(UpdateAgentRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("UpdateAgent").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateAgentResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateAgentResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Supports two types of updates (both protected by the <code>ExpectedRevision</code> optimistic concurrency lock):<ul>
     * <li><strong>Metadata-only update</strong>: Pass only <code>Name</code>, <code>Title</code>, or <code>Description</code> (at least one is required). This does not create a new version or change the currently published version number. <code>FilterValues</code> or <code>CommitMessage</code> cannot be passed alone.</li>
     * <li><strong>Content version update</strong>: Pass <code>Source</code>, <code>SourceUploadId</code>, or <code>Patch</code> (choose one; can be passed along with <code>Name</code>, <code>Title</code>, <code>Description</code>, <code>FilterValues</code>, or <code>CommitMessage</code>). After static compilation and security validation on the server side, a new version is created and the <code>Version</code> and latest <code>Revision</code> are returned. <code>Patch</code> is limited to 64 KiB and only allows partial merging of <code>meta</code>, <code>filters</code>, and <code>queries</code> (direct modification of HTML is not supported).</li>
     * </ul>
     * </li>
     * <li>Requires <code>OWNER</code> or <code>EDIT</code> permissions for the dashboard. If you do not have permissions, a <code>403 Forbidden.Dashboard</code> error is returned.</li>
     * <li>An optimistic concurrency conflict returns <code>409 Conflict.ResourceVersion</code>. The caller should call <code>GetDashboard</code> again to obtain the latest <code>Revision</code> and then retry.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateDashboard  UpdateDashboardRequest
     * @return UpdateDashboardResponse
     */
    @Override
    public CompletableFuture<UpdateDashboardResponse> updateDashboard(UpdateDashboardRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("UpdateDashboard").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateDashboardResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateDashboardResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Update rules:<ul>
     * <li><code>Name</code> is used only to locate the skill and cannot be modified.</li>
     * <li>The caller must be the creator of the skill or the root account of the tenant that has permissions to manage the tenant-level skill.</li>
     * </ul>
     * </li>
     * <li>Replacement rules:<ul>
     * <li>If <code>Description</code> and <code>Visibility</code> are omitted, their original values are retained. Passing <code>null</code> is treated as omission and cannot be used to clear the original values.</li>
     * <li><code>Metadata</code> is replaced as a whole, not merged incrementally. If <code>Metadata</code> is omitted, the original content is retained. If it is passed, old fields not included in the new object are deleted.</li>
     * <li>When modifying only <code>Description</code> or <code>Visibility</code>, do not pass <code>Metadata</code> or an empty object <code>{}</code>. An empty object replaces the original metadata with an empty object.</li>
     * </ul>
     * </li>
     * <li>Content sources:<ul>
     * <li>When replacing the body or bundle, you must choose exactly one of <code>skillMd</code>, <code>transitId</code>, or <code>bundleUrl</code>.</li>
     * <li>For the field formats of the three sources, the Transit upload confirmation process, and the <code>bundleUrl</code> restrictions, refer to CreateSkill. Pass the selected source in <code>UpdateSkill.Metadata</code>.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of UpdateSkill  UpdateSkillRequest
     * @return UpdateSkillResponse
     */
    @Override
    public CompletableFuture<UpdateSkillResponse> updateSkill(UpdateSkillRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("UpdateSkill").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateSkillResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateSkillResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Incrementally inserts or updates authorization data rows in the managed authorization table for a specified permission granularity. The write operation is idempotent based on the composite key of <code>CustomerUserId</code> and all permission dimension values.</li>
     * <li>The <code>Rows</code> parameter supports 1 to 1,000 rows per request. The <code>Dimensions</code> field in each row must contain all dimension codes defined for the permission granularity, and the value types must match the dimension definitions. Pass a string for <code>text</code> dimensions and a 64-bit integer for <code>bigint</code> dimensions. You can pass <code>*</code> only for <code>text</code> dimensions where <code>AllowWildcard</code> is set to <code>true</code>.</li>
     * <li>If the optional <code>IntegrationId</code> parameter is provided, the server additionally verifies the ownership relationship between the <code>GranularityId</code> and the permission integration.</li>
     * <li>If any row has a missing dimension, a type mismatch, or a <code>*</code> value for a dimension where wildcards are not enabled, the entire batch request returns a parameter error and no data is written to the database.</li>
     * </ul>
     * <h2>Additional request parameter descriptions.</h2>
     * <h3><code>Rows[].Dimensions</code></h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Name</th>
     * <th>Type</th>
     * <th>Description</th>
     * <th>Example</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>&lt;Dimension code&gt;</code></td>
     * <td>any</td>
     * <td>Required. The key must correspond one-to-one with <code>Slots[].Key</code> in the permission granularity definition. Pass a non-empty string for <code>text</code> dimensions (you can pass <code>*</code> if wildcards are enabled) and a 64-bit integer for <code>bigint</code> dimensions.</td>
     * <td><code>&quot;East China&quot;</code></td>
     * </tr>
     * </tbody></table>
     * <h2>Request example</h2>
     * <pre><code class="language-json">{
     *   &quot;IntegrationId&quot;: &quot;dpint_01j8example001&quot;,
     *   &quot;GranularityId&quot;: &quot;dpgran_01j8example001&quot;,
     *   &quot;Rows&quot;: [
     *     {
     *       &quot;CustomerUserId&quot;: &quot;emp_001&quot;,
     *       &quot;Dimensions&quot;: {
     *         &quot;region_code&quot;: &quot;East China&quot;,
     *         &quot;brand_id&quot;: 1001
     *       },
     *       &quot;Remark&quot;: &quot;Store authorization for the East China region&quot;
     *     },
     *     {
     *       &quot;CustomerUserId&quot;: &quot;emp_002&quot;,
     *       &quot;Dimensions&quot;: {
     *         &quot;region_code&quot;: &quot;*&quot;,
     *         &quot;brand_id&quot;: 1002
     *       },
     *       &quot;Remark&quot;: &quot;Brand manager for all regions&quot;
     *     }
     *   ]
     * }
     * </code></pre>
     * <h2>Success response example</h2>
     * <pre><code class="language-json">{
     *   &quot;Success&quot;: true,
     *   &quot;GranularityId&quot;: &quot;dpgran_01j8example001&quot;,
     *   &quot;UpsertedCount&quot;: 2,
     *   &quot;TotalCount&quot;: 25,
     *   &quot;RequestId&quot;: &quot;0A1B2C3D-4E5F-6789-ABCD-EF0123456789&quot;
     * }
     * </code></pre>
     * 
     * @param request the request parameters of UpsertDataPermissionGranularityRows  UpsertDataPermissionGranularityRowsRequest
     * @return UpsertDataPermissionGranularityRowsResponse
     */
    @Override
    public CompletableFuture<UpsertDataPermissionGranularityRowsResponse> upsertDataPermissionGranularityRows(UpsertDataPermissionGranularityRowsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("UpsertDataPermissionGranularityRows").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpsertDataPermissionGranularityRowsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpsertDataPermissionGranularityRowsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

}
