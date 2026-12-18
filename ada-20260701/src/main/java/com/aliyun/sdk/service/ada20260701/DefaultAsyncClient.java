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
     * <li>Callers with <code>OWNER</code> or <code>EDIT</code> permissions can cancel queries that execute under this dashboard.</li>
     * <li>Callers with only <code>READ</code> permissions can only cancel queries that they initiated to execute in the current published version (<code>PublishedVersion</code>). Querying or canceling execution records of other users or non-published versions returns <code>404 Execution.NotFound</code>.</li>
     * <li>If the caller does not have access permissions for the dashboard, <code>403 Forbidden.Dashboard</code> is returned.</li>
     * </ul>
     * </li>
     * <li>Cancellation results:<ul>
     * <li>A returned <code>Status: &quot;CANCELLED&quot;</code> indicates that the job is still in the queue and has been directly marked as canceled locally.</li>
     * <li>A returned <code>Status: &quot;CANCELLING&quot;</code> indicates that the cancellation request has been accepted but the stop is not yet confirmed. This includes cases where the cancellation instruction has been sent to the upstream data source, the job has entered the result writing phase, or the queue status is undergoing concurrent transitions. You can invoke <code>GetDashboardExecution</code> to check the final status.</li>
     * <li>A returned <code>Status: &quot;ALREADY_FINISHED&quot;</code> indicates that the job reached a desired state (succeeded or failed) before the cancellation.</li>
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
     * <li>If the uploaded envelope already contains <code>filterValues</code>, do not pass <code>FilterValues</code> again in the request. If <code>FilterValues</code> is omitted, the server automatically populates it with the default filter values from the descriptor object.</li>
     * <li><code>Title</code> and <code>Description</code> are persisted in the dashboard body and overwrite the fields with the same names in <code>Source.descriptor.metadata</code>. <code>CommitMessage</code> similarly overwrites <code>descriptor.commitMessage</code>. To modify metadata later, call <code>UpdateDashboard</code>.</li>
     * <li><code>Name</code> must be unique within the current tenant. If <code>Name</code> is not provided, the server uses the generated <code>DashboardId</code> by default.</li>
     * <li>Repeated calls using the same <code>SourceUploadId</code> are idempotent and return the same dashboard and initial version.</li>
     * <li>Creation does not automatically publish the dashboard or execute queries. To publish the dashboard, first execute and automatically pin the required query results by calling <code>ExecuteDashboardQueries(AutoPin=true)</code> and polling <code>GetDashboardExecution</code> until <code>Status=SUCCEEDED</code> and <code>AutoPinStatus=PINNED</code>, and then call <code>PublishDashboardVersion</code>.</li>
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
     * <li>When the dashboard authoring source is large or needs to be uploaded through Object Storage Service (OSS) as an intermediary, call this operation first to obtain an upload ticket (valid for 15 minutes). Then, use an HTTP <code>POST</code> request with <code>multipart/form-data</code> to upload the envelope JSON file according to the returned FormFields and UploadUrl. Finally, pass the UploadId to the SourceUploadId parameter of CreateDashboard or UpdateDashboard.</li>
     * <li>The uploaded file content must be a UTF-8 encoded JSON object envelope: <code>{&quot;source&quot;: {...}, &quot;filterValues&quot;?: {...}}</code>. The actual byte length must strictly match the SizeBytes value passed in the request (1 byte to 2 MiB).</li>
     * <li>UploadUrl, FormFields, and UploadId contain temporary authorization credentials and can only be used by the current caller within the validity period. Keep them secure, do not log them, and do not disclose them to third parties.</li>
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
     * <li>Only the dashboard owner (<code>OWNER</code>) can delete the dashboard. Callers with <code>EDIT</code> or <code>READ</code> permissions, or without permissions, receive a <code>403 Forbidden.Dashboard</code> error.</li>
     * <li>After deletion, the dashboard and its versions can no longer be accessed or recovered through the API. The original URL name can be reused by subsequently created dashboards.</li>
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
     * <li><code>OWNER</code> or <code>EDIT</code> can execute queries on any saved version and can set <code>AutoPin=true</code>.</li>
     * <li><code>READ</code> can only trigger query execution on the <code>PublishedVersion</code> (for real-time queries or filter switching by readers). Setting <code>AutoPin=true</code> and not reusing author results is strictly prohibited. This role is subject to single-user concurrency and per-minute rate limits. Exceeding the limit returns <code>429 Throttling.Dashboard</code>.</li>
     * </ul>
     * </li>
     * <li>Write operations and <code>AutoPin</code> semantics (RAM authorization is required for write operations):<ul>
     * <li><code>AutoPin=true</code> indicates that after all queries in the current batch succeed, the results are automatically and atomically pinned to the target version without incrementing the <code>Revision</code>, and the current <code>FilterValues</code> are confirmed as the default filter values for this version. If the target version is a published version, the data visible to readers is updated immediately. <code>AutoPin=true</code> is only allowed for the current latest version or a published version. Calls to other historical versions return <code>409 Conflict.VersionNotPinnable</code>.</li>
     * <li>If <code>AutoPin=true</code> and <code>FilterValues</code> change, <code>QueryIds</code> must cover all queries affected by the changed filters. Otherwise, the submission phase returns <code>400 InvalidParameter</code>.</li>
     * <li><code>ReuseSucceededResults=true</code> only reuses valid results that have been pinned in the current version and have identical inputs. It does not reuse executions that have not yet been pinned. If the previous <code>AutoPin=true</code> failed to complete pinning due to a lost background callback, resubmission may re-execute the queries.</li>
     * <li>When <code>AutoPin=true</code> and all queries in the batch hit <code>REUSED</code>, the server synchronously completes pinning with a new batch and returns the original <code>ExecutionId</code>. Because the original execution belongs to the old batch, subsequent polling of <code>GetDashboardExecution</code> may observe <code>AutoPinStatus: &quot;SUPERSEDED&quot;</code>. In this case, call <code>GetDashboard</code> with <code>IncludeContent=true</code> to verify the version binding results.</li>
     * </ul>
     * </li>
     * <li>If <code>QueryIds</code> is omitted, all queries declared in the target version are executed. If <code>QueryIds</code> is provided, only the specified queries (1 to 50, no duplicates) are executed.</li>
     * <li>This operation asynchronously returns an execution receipt (<code>ExecutionId</code>). Poll <code>GetDashboardExecution</code> (strictly read-only, including <code>AutoPinStatus</code>) until the status changes to <code>SUCCEEDED</code>, and then call <code>GetDashboardExecutionResult</code> to read the data.</li>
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
     * <li>You can query by <code>DashboardId</code> or <code>Name</code>. Specify only one of these parameters. If <code>IncludeContent</code> is not specified or is set to <code>false</code>, only the lightweight <code>Dashboard</code> metadata is returned.</li>
     * <li>When <code>IncludeContent</code> is set to <code>true</code>, the response parameters are filtered based on the caller\&quot;s permissions:<ul>
     * <li>All authorized roles (<code>READ</code>, <code>EDIT</code>, and <code>OWNER</code>) return the server-compiled secure runtime <code>Content</code>, host configurations (<code>ViewMode</code>, <code>RefreshPolicy</code>, <code>RefreshIntervalSeconds</code>, <code>TimeZone</code>, <code>Filters</code>, <code>InsightSlots</code>, <code>HasUnpublishedChanges</code>, <code>PublishedVersion</code>, and <code>DataUpdateTime</code>), and the binding and pinned result references for each query.</li>
     * <li>Only the <code>EDIT</code> and <code>OWNER</code> roles return edit-mode fields (<code>Source</code>, <code>FilterValues</code>, <code>CommitMessage</code>, <code>ChangeOrigin</code>, <code>RestoredFromVersion</code>, and <code>GmtCreate</code>, as well as <code>ConnectorId</code>, <code>Sql</code>, <code>Dialect</code>, and <code>ExecutionConfig</code> for each query). These fields are strictly excluded for the <code>READ</code> role, and <code>HasUnpublishedChanges</code> is always <code>false</code>.</li>
     * </ul>
     * </li>
     * <li>Callers with only <code>READ</code> permissions can only read the <code>PublishedVersion</code>. A <code>403 Forbidden.Dashboard</code> error is uniformly returned for unpublished versions, unauthorized access, non-existent <code>Name</code> values, or when a non-published <code>DashboardVersion</code> is specified.</li>
     * <li>Data reading loop: When <code>ViewMode</code> is <code>SNAPSHOT</code>, the system preferentially calls <code>GetDashboardExecutionResult</code> by <code>Queries[].PinnedExecutionId</code> to read pinned data in pages. When <code>ViewMode</code> is <code>LIVE</code>, the reader switches filters, or the pinned results have expired, the system calls <code>ExecuteDashboardQueries</code> for asynchronous execution, polls <code>GetDashboardExecution</code> until the status is <code>SUCCEEDED</code>, and then calls <code>GetDashboardExecutionResult</code> to read the data.</li>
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
     * <li>This is a strictly read-only API operation that does not trigger any write or retroactive pinning operations.</li>
     * <li>Users with <code>OWNER</code> or <code>EDIT</code> permissions can query the query executions under the dashboard. Users with <code>READ</code> permissions can only query the execution records initiated by themselves in the current <code>PublishedVersion</code>.</li>
     * <li><code>Status</code> state machine:<ul>
     * <li>Non-terminal states: <code>QUEUED</code> (queued) and <code>RUNNING</code> (executing or writing results). The caller can continue polling.</li>
     * <li>Terminal states: <code>SUCCEEDED</code> (execution succeeded, and you can call <code>GetDashboardExecutionResult</code> to read the results), <code>FAILED</code> (execution failed, see <code>Error</code> for details), <code>CANCELLED</code> (cancelled), and <code>EXPIRED</code> (the execution deadline <code>DeadlineAt</code> is exceeded, and you must call <code>ExecuteDashboardQueries</code> again).</li>
     * </ul>
     * </li>
     * <li>When the execution is initiated by <code>ExecuteDashboardQueries(AutoPin=true)</code>, <code>AutoPinStatus</code> is additionally returned: <code>PENDING</code> (waiting for the entire batch to complete pinning), <code>PINNED</code> (the current batch is pinned), <code>SUPERSEDED</code> (overwritten by a newer batch), and <code>FAILED</code> (failures or timeouts exist in the batch, or pinning validation fails).</li>
     * <li>The <code>Error</code> object is returned only in non-success terminal states or when a failure occurs. You can use <code>Error.Retryable</code> to determine whether a retry is recommended.</li>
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
     * <li>Only execution results with a status of <code>SUCCEEDED</code> are readable. If the execution is not finished, <code>409 Execution.NotFinished</code> is returned. If the result has expired, <code>409 Execution.ResultExpired</code> is returned.</li>
     * <li><code>Rows</code> is a JSON string representing a two-dimensional array. The elements in each row correspond one-to-one with the column order in <code>Columns</code>. Cell types can be string, number, boolean, or <code>null</code>. <code>DECIMAL</code> values are uniformly output as strings, and <code>DATETIME</code> values are uniformly output in ISO 8601 UTC format.</li>
     * <li>Use <code>NextToken</code> (an opaque pagination token returned by the server) and <code>MaxResults</code> (1 to 500 rows per page, default 100) for pagination. Do not pass <code>NextToken</code> for the first page query. When there are no more rows, <code>NextToken</code> is empty or not returned.</li>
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
     * <p>You can filter sessions by agent name. Omit Params.NextToken on the first page. When querying subsequent pages, keep the filter conditions and page size unchanged, and pass the JsonRpcResponse.Result.NextToken returned from the previous page as is to Params.NextToken. Pagination ends when the token is not returned or is empty.
     * The list returns session summaries such as session ID, title, and time, but does not provide the final state of turn execution. After selecting a session, you can use GetAgentSession to query details or LoadAgentSession to load history.
     * Params in the request, and JsonRpcResponse and Result in the response are explicit objects. The pagination field MaxResults is of type integer<int32>, and NextToken is of type string. SessionList retains the any type. For session summary fields, see the supplementary description.</p>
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
     * <li>By default, the API returns the official agents provided by the platform and the tenant agents visible to the current identity.</li>
     * <li>If Scope is set to SYSTEM, only official agents are queried. If Scope is set to CUSTOM, only custom agents are queried.</li>
     * <li>Supports both cursor-based pagination and page number-based pagination. When using cursor-based pagination, pass the NextToken value exactly as returned in the next request, and keep the calling identity, filter conditions, and MaxResults unchanged.</li>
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
     * <li>Cursor-based pagination is used. If the response returns a non-empty <code>NextToken</code>, use it as the <code>NextToken</code> in the next request to retrieve more results. If no more results are available, <code>NextToken</code> is empty or not returned.</li>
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
     * <li>Returns only the dashboards that the caller has permission to access. Dashboards with OWNER or EDIT permissions are visible. Dashboards with only READ permission are visible only if at least one version has been published.</li>
     * <li>Supports exact match by name, substring match by keyword on the display title (or the URL name if no title is set), and sorting by update time or creation time.</li>
     * <li>Uses cursor-based pagination. If the response returns a non-empty NextToken, pass it as the NextToken in the next request to retrieve the next page. If no more results are available, NextToken is empty or not returned.</li>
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
     * <li>When resuming from a stream interruption, pass back the actually received cursor, event epoch, and turn ID. History and incremental data may be returned simultaneously. Existing pages should be rebuilt or deduplicated based on the confirmed cursor. Do not directly append all returned data.</li>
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
     * <li>When an execution or pending interaction is already in progress, the default call path rejects new prompts. After receiving an approval or Q&amp;A notification, submit your choice or answer through ReplyAgentSession before continuing to read the original stream.</li>
     * <li>A connection interruption does not cancel the execution. If the result is unknown, call LoadAgentSession to resume reading. Submitting duplicate prompts may generate new messages, and duplicate Id values are not deduplicated.</li>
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
     * <li>Requires <code>OWNER</code> or <code>EDIT</code> permissions. Returns <code>403 Forbidden.Dashboard</code> if you lack the required permissions.</li>
     * <li>When the target version is in snapshot pattern (<code>viewMode: &quot;snapshot&quot;</code>), all queries in the version must have been executed by using <code>ExecuteDashboardQueries</code> (Settings <code>AutoPin=true</code>) to automatically pin valid results. The results must meet the output contract and budget limits. Returns <code>409 Dashboard.ResultsNotPinned</code> if any query lacks pinned valid results. Returns <code>400 InvalidParameter</code> if the pinned results do not meet the output contract or budget limits. The real-time mode (<code>viewMode: &quot;live&quot;</code>) does not require pre-pinned query results.</li>
     * <li>Blank HTML dashboards that contain no valid display content and no query definitions cannot be published externally. The invoke returns <code>409 Conflict</code>.</li>
     * <li>Uses <code>ExpectedRevision</code> for optimistic concurrent control. Returns <code>409 Conflict.ResourceVersion</code> if the dashboard has been modified by another request.</li>
     * <li>After the version is published, callers with only <code>READ</code> permissions can retrieve the published version and its compiled runtime content by calling <code>GetDashboard</code> (Settings <code>IncludeContent=true</code>).</li>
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
     * <li>The restoration does not overwrite or delete historical versions. Instead, it creates a new incremented version based on the author source, filter values, and valid query bindings of the target historical version, and records the <code>ChangeOrigin</code> of the new version as <code>MANUAL</code> and the <code>RestoredFromVersion</code> as the source version number.</li>
     * <li>You must have <code>OWNER</code> or <code>EDIT</code> permissions. If you lack the required permissions, a <code>403 Forbidden.Dashboard</code> error is returned.</li>
     * <li>Uses <code>ExpectedRevision</code> for optimistic concurrency control. If the dashboard has been modified by another request, a <code>409 Conflict.ResourceVersion</code> error is returned.</li>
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
     * <li>Supports two types of updates. Both types are protected by the <code>ExpectedRevision</code> optimistic concurrency lock:<ul>
     * <li><strong>Metadata-only update</strong>: Pass only <code>Name</code>, <code>Title</code>, or <code>Description</code>. At least one parameter is required. This update does not create a new version or change the currently published version number. You cannot pass <code>FilterValues</code> or <code>CommitMessage</code> alone.</li>
     * <li><strong>Content version update</strong>: Pass <code>Source</code>, <code>SourceUploadId</code>, or <code>Patch</code>. Choose one of these parameters. You can also pass it with <code>Name</code>, <code>Title</code>, <code>Description</code>, <code>FilterValues</code>, or <code>CommitMessage</code>. After the server performs static compilation and security validation, a new version is created. The <code>Version</code> and the latest <code>Revision</code> are returned. The <code>Patch</code> parameter is limited to 64 KiB and only allows partial merging of <code>meta</code>, <code>filters</code>, and <code>queries</code>. Direct modification of HTML is not supported.</li>
     * </ul>
     * </li>
     * <li>Requires <code>OWNER</code> or <code>EDIT</code> permissions for the dashboard. If you do not have the required permissions, a <code>403 Forbidden.Dashboard</code> error is returned.</li>
     * <li>An optimistic concurrency conflict returns a <code>409 Conflict.ResourceVersion</code> error. Call <code>GetDashboard</code> again to obtain the latest <code>Revision</code> and then retry.</li>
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

}
