// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentcore20260804;

import com.aliyun.core.http.*;
import com.aliyun.sdk.service.agentcore20260804.models.*;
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
        this.product = "AgentCore";
        this.version = "2026-08-04";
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
     * <p>Writes messages or text to a memory store to fetch long-term memory to retrieve and use later.</p>
     * <ul>
     * <li>If <code>sync</code> is omitted or set to <code>true</code>: waits for the extraction to complete and returns <code>memories</code>. Returns an empty array if no memories are extracted.</li>
     * <li>If <code>sync</code> is set to <code>false</code>: returns a <code>taskId</code>. You can use <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetMemoryTask">GetMemoryTask</a> to query the extraction progress and results.</li>
     * </ul>
     * 
     * @param request the request parameters of AddMemories  AddMemoriesRequest
     * @return AddMemoriesResponse
     */
    @Override
    public CompletableFuture<AddMemoriesResponse> addMemories(AddMemoriesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("AddMemories").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/memorystores/{memoryStoreName}/memories").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(AddMemoriesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<AddMemoriesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Synchronously returns item-by-item results for up to eight files. Returns a 202 status code and a task ID when directories or more than eight items are included. A directory includes all its descendants.</p>
     * 
     * @param request the request parameters of BatchDeleteAgentFiles  BatchDeleteAgentFilesRequest
     * @return BatchDeleteAgentFilesResponse
     */
    @Override
    public CompletableFuture<BatchDeleteAgentFilesResponse> batchDeleteAgentFiles(BatchDeleteAgentFilesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("BatchDeleteAgentFiles").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/agents/{agentId}/file-space/actions/batch-delete").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(BatchDeleteAgentFilesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<BatchDeleteAgentFilesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Deletes models from a specified workspace in batches. If any model is in use, the entire batch request fails.</p>
     * 
     * @param request the request parameters of BatchDeleteModels  BatchDeleteModelsRequest
     * @return BatchDeleteModelsResponse
     */
    @Override
    public CompletableFuture<BatchDeleteModelsResponse> batchDeleteModels(BatchDeleteModelsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("BatchDeleteModels").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/models/actions/batch-delete").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(BatchDeleteModelsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<BatchDeleteModelsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Imports multiple skill ZIP packages that have been uploaded to OSS into a workspace in batches, and returns the processing result for each skill.
     * OSS is used here to temporarily store the ZIP packages to be imported. First, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetSkillImportFileUrl">GetSkillImportFileUrl</a> to obtain the upload URL and upload the files, and then call this operation. To check the package content and name conflicts in advance, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/PrecheckSkillUploadViaOss">PrecheckSkillUploadViaOss</a>.</p>
     * 
     * @param request the request parameters of BatchUploadSkillsViaOss  BatchUploadSkillsViaOssRequest
     * @return BatchUploadSkillsViaOssResponse
     */
    @Override
    public CompletableFuture<BatchUploadSkillsViaOssResponse> batchUploadSkillsViaOss(BatchUploadSkillsViaOssRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("BatchUploadSkillsViaOss").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/skill-actions/batch-upload-via-oss").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(BatchUploadSkillsViaOssResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<BatchUploadSkillsViaOssResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Compares the saved tools with the current tools of the source MCPs in batches based on a list of MCP IDs. After submission, GetMcp returns the validation details of the current MCP, and ListMcps returns the validation status of each MCP. You can also use the validationId to query the complete batch report. If the previous task of any MCP in the batch is in the PENDING, RUNNING, or PAUSED state, the entire batch returns a 409 error. You can re-validate immediately after the previous task reaches a terminal state.</p>
     * 
     * @param request the request parameters of BatchValidateVirtualMcpTools  BatchValidateVirtualMcpToolsRequest
     * @return BatchValidateVirtualMcpToolsResponse
     */
    @Override
    public CompletableFuture<BatchValidateVirtualMcpToolsResponse> batchValidateVirtualMcpTools(BatchValidateVirtualMcpToolsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("BatchValidateVirtualMcpTools").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/mcp-servers/virtual-tools/validations").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(BatchValidateVirtualMcpToolsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<BatchValidateVirtualMcpToolsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>登记资产上传会话，返回 assetId、uploadId 和实际状态；仅有效的 UPLOADING 会话返回限定其 original 对象的限时 PUT 地址。使用 PUT 上传文件二进制，不使用 JSON 或 multipart 包装，本期文件大小为 1 字节至 50 MiB。clientToken 可选；提供时，省略 assetId 将依据租户、工作空间、知识库和 clientToken 稳定派生资产 ID，便于首次响应丢失后的定位。同时省略 assetId 和 clientToken 时，每次请求创建新资产。未提供 clientToken 时按新的上传意图处理，不保证跨请求重试幂等。覆盖已有资产必须设置 overwrite=true；该参数仅授权覆盖，不强制重新导入。提供 clientToken 时，仅对该资产最近一次 Begin 保存的 token 幂等；后续 Begin（包括省略 clientToken 的请求）会替换最近请求标识。命中且规范化请求相同则复用上传会话，参数不同返回 409，包括 sourceETag 不同；token 不命中则按新的上传意图校验和受理，即使该 token 曾用于更早的上传。来源版本去重独立于 clientToken：指定稳定 assetId、overwrite=true 且提供 sourceETag 时，若来源身份及版本、导入参数和有效处理配置均未变化，即使未提供 clientToken，也可复用当前 uploadId 和加工代次；显式提供且命中最近 token 时仍要求完整规范化请求相同。复用有效 UPLOADING 会话时刷新同一对象路径的签名；复用 PENDING、PROCESSING 或 COMPLETED 会话时返回实际状态且不返回上传地址，PENDING 按相同 taskKey 补交调度，来源版本相同不表示处理完成。客户端 token 幂等命中后的失败状态只返回当前状态；新的上传意图遇到 FAILED、上传意图过期或来源、导入参数、有效处理配置变化时创建新的 uploadId、内部对象路径及加工代次。未提供 sourceETag 时不启用来源版本去重，可使用不同 clientToken 或不提供 clientToken，按新的上传意图重新导入；覆盖已有资产仍须 overwrite=true。新结果发布前仍使用旧发布版本。每个会话的原件对象仍必须禁止覆盖，签名头通过 headers 返回。完成 PUT 上传后，使用返回的 assetId 和 uploadId 调用 CompleteAssetUpload。携带 sourceETag 的 Begin 命中当前上传目标时，PENDING 会按相同 taskKey 补交调度，返回 PENDING、PROCESSING 或 COMPLETED 后无需再次上传或确认；显式提供相同 clientToken 且未传 sourceETag 的 PENDING 重放仍须重试 CompleteAssetUpload，以恢复受理结果未知的调度。</p>
     * 
     * @param request the request parameters of BeginAssetUpload  BeginAssetUploadRequest
     * @return BeginAssetUploadResponse
     */
    @Override
    public CompletableFuture<BeginAssetUploadResponse> beginAssetUpload(BeginAssetUploadRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("BeginAssetUpload").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/knowledge-bases/{knowledgeBaseId}/assets/begin-upload").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(BeginAssetUploadResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<BeginAssetUploadResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Stops a specified upload session. Returns 200 if the session is stopped, 202 if the cancellation is in progress, and 409 if a final submission conflict occurs.</p>
     * 
     * @param request the request parameters of CancelAgentFileUpload  CancelAgentFileUploadRequest
     * @return CancelAgentFileUploadResponse
     */
    @Override
    public CompletableFuture<CancelAgentFileUploadResponse> cancelAgentFileUpload(CancelAgentFileUploadRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CancelAgentFileUpload").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/agents/{agentId}/file-space/uploads/{uploadId}/cancel").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CancelAgentFileUploadResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CancelAgentFileUploadResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Verifies the staged files in the current session and processes the publication, returning a 202 status code and the original task ID.</p>
     * 
     * @param request the request parameters of CommitAgentFileUpload  CommitAgentFileUploadRequest
     * @return CommitAgentFileUploadResponse
     */
    @Override
    public CompletableFuture<CommitAgentFileUploadResponse> commitAgentFileUpload(CommitAgentFileUploadRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CommitAgentFileUpload").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/agents/{agentId}/file-space/uploads/{uploadId}/commit").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CommitAgentFileUploadResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CommitAgentFileUploadResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Confirms a specified upload session by using the workspaceId, knowledgeBaseId, and assetId in the path and the uploadId in the request body. The server verifies tenant and resource ownership, requires the uploadId to match the current upload session and the upload_epoch to equal the current next_epoch, and then performs a HEAD operation on the bound original object to verify its existence, actual size of 1 byte to 50 MiB, and content type. Using the metadata and chunking configuration saved upon acceptance, it enters the pending state through a CAS operation that includes the upload identity, target generation, UPLOADING status, and deletion marker. Repeatedly confirming the same accepted upload that is still the current target returns the existing status without incrementing the generation or creating a new task. If the scheduling acceptance result is unknown, it resubmits using the same taskKey. When a subsequent overwrite upload, edit, or rebuild replaces the target, a late Complete request returns a status conflict and must not overwrite the new task or resurrect deleted assets. Non-retryable processing failures remain FAILED and are not requeued by Complete.</p>
     * 
     * @param request the request parameters of CompleteAssetUpload  CompleteAssetUploadRequest
     * @return CompleteAssetUploadResponse
     */
    @Override
    public CompletableFuture<CompleteAssetUploadResponse> completeAssetUpload(CompleteAssetUploadRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CompleteAssetUpload").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/knowledge-bases/{knowledgeBaseId}/assets/{assetId}/complete-upload").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CompleteAssetUploadResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CompleteAssetUploadResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Decrypts each chunk, verifies the original document size and SHA-256 hash, and registers the asset only after successful verification. You can retry with the same parameters. After a successful submission, initiate processing separately.</p>
     * 
     * @param request the request parameters of CompleteProtectedOriginalUpload  CompleteProtectedOriginalUploadRequest
     * @return CompleteProtectedOriginalUploadResponse
     */
    @Override
    public CompletableFuture<CompleteProtectedOriginalUploadResponse> completeProtectedOriginalUpload(CompleteProtectedOriginalUploadRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CompleteProtectedOriginalUpload").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/knowledge-bases/{knowledgeBaseId}/assets/{assetId}/original/complete").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CompleteProtectedOriginalUploadResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CompleteProtectedOriginalUploadResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Converts an MCP service installed from a marketplace template to free-edit mode so that you can directly modify the service configuration. After the conversion, the original source and tag information are retained, and the template editing restrictions are removed. The service no longer appears on the use case page associated with the template.</p>
     * 
     * @param request the request parameters of ConvertMcpToFreeEdit  ConvertMcpToFreeEditRequest
     * @return ConvertMcpToFreeEditResponse
     */
    @Override
    public CompletableFuture<ConvertMcpToFreeEditResponse> convertMcpToFreeEdit(ConvertMcpToFreeEditRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ConvertMcpToFreeEdit").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/mcp-servers/{mcpServerId}/convert-to-free-edit").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ConvertMcpToFreeEditResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ConvertMcpToFreeEditResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates a subdirectory in the selected parent directory.</p>
     * 
     * @param request the request parameters of CreateAgentDirectory  CreateAgentDirectoryRequest
     * @return CreateAgentDirectoryResponse
     */
    @Override
    public CompletableFuture<CreateAgentDirectoryResponse> createAgentDirectory(CreateAgentDirectoryRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateAgentDirectory").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/agents/{agentId}/file-space/directories").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateAgentDirectoryResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateAgentDirectoryResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Returns the download URL directly for a single file, or returns a 202 status code and an archive task ID for a directory or multiple selections.</p>
     * 
     * @param request the request parameters of CreateAgentFileDownload  CreateAgentFileDownloadRequest
     * @return CreateAgentFileDownloadResponse
     */
    @Override
    public CompletableFuture<CreateAgentFileDownloadResponse> createAgentFileDownload(CreateAgentFileDownloadRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateAgentFileDownload").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/agents/{agentId}/file-space/downloads").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateAgentFileDownloadResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateAgentFileDownloadResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Returns an independent upload session, task, and temporary upload credentials for each file after the entire batch is validated and pre-allocated.</p>
     * 
     * @param request the request parameters of CreateAgentFileUpload  CreateAgentFileUploadRequest
     * @return CreateAgentFileUploadResponse
     */
    @Override
    public CompletableFuture<CreateAgentFileUploadResponse> createAgentFileUpload(CreateAgentFileUploadRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateAgentFileUpload").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/agents/{agentId}/file-space/uploads").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateAgentFileUploadResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateAgentFileUploadResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates an IM channel for an agent to route messages from instant messaging platforms to the agent. During creation, a publicly accessible service endpoint (<code>ServiceEndpoint</code>) is bound. After the channel is created, you can query its configuration and status by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetAgentIMChannel">GetAgentIMChannel</a>.</p>
     * 
     * @param request the request parameters of CreateAgentIMChannel  CreateAgentIMChannelRequest
     * @return CreateAgentIMChannelResponse
     */
    @Override
    public CompletableFuture<CreateAgentIMChannelResponse> createAgentIMChannel(CreateAgentIMChannelRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateAgentIMChannel").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/agents/{agentId}/im-channels").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateAgentIMChannelResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateAgentIMChannelResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates an agent template (AgentSpec) and generates the first draft version for editing reusable agent configurations. The creation fails if a template with the same name already exists in the same workspace. After creation, you can query the template and version information by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetAgentSpec">GetAgentSpec</a>.</p>
     * 
     * @param request the request parameters of CreateAgentSpec  CreateAgentSpecRequest
     * @return CreateAgentSpecResponse
     */
    @Override
    public CompletableFuture<CreateAgentSpecResponse> createAgentSpec(CreateAgentSpecRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateAgentSpec").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/agent-specs").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateAgentSpecResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateAgentSpecResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates a new draft version for an existing agent template (AgentSpec) to modify and publish the next version of the configuration.
     * The template must already exist and cannot have a draft currently being edited.</p>
     * 
     * @param request the request parameters of CreateAgentSpecVersion  CreateAgentSpecVersionRequest
     * @return CreateAgentSpecVersionResponse
     */
    @Override
    public CompletableFuture<CreateAgentSpecVersionResponse> createAgentSpecVersion(CreateAgentSpecVersionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateAgentSpecVersion").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/agent-specs/{agentSpecName}/versions").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateAgentSpecVersionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateAgentSpecVersionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Saves the currently effective configuration of a specified managed or custom agent as an immutable fixed version, and archives the version template and artifacts. This operation only saves the version and does not deploy an instance. Other types of agents, such as external agents, do not support versions and return AgentVersionSubtypeUnsupported. The latest publication of the agent must be effective, meaning latestSpecVersion is equal to effectiveSpecVersion. The system generates an incrementing version number, agentVersion, such as v1 and v2, for each agent. The version number is unique within the agent, and the sequence numbers of deleted versions are not reused. This version number is used for querying and deleting versions, and for referencing versions in service endpoints. Each agent can retain up to 50 undeleted versions. If the limit is reached, AgentVersionQuotaExceeded is returned. You can continue to save versions after deleting unused ones. Duplicate submissions with the same versionName and publication sequence number return the existing version and are not subject to the limit. If the versionName is the same but the publication sequence number is different, AgentVersionAlreadyExists is returned.</p>
     * 
     * @param request the request parameters of CreateAgentVersion  CreateAgentVersionRequest
     * @return CreateAgentVersionResponse
     */
    @Override
    public CompletableFuture<CreateAgentVersionResponse> createAgentVersion(CreateAgentVersionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateAgentVersion").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/agents/{agentId}/versions").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateAgentVersionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateAgentVersionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates an apiKey or mcpHeader credential in a workspace for agents or MCP to access external services.</p>
     * <h3>Credential types</h3>
     * <ul>
     * <li><code>apiKey</code>: <code>credentialMetadata</code> is a JSON string that contains only a non-empty <code>apiKey</code>. Do not submit <code>resourceScope</code> and <code>resourceRefs</code>.</li>
     * <li><code>mcpHeader</code>: <code>credentialMetadata</code> is a JSON string that contains a non-empty <code>headers</code> array. Each item contains a non-empty <code>name</code> and <code>value</code>, which are used to configure MCP request headers.</li>
     * </ul>
     * <h3>MCP header scope</h3>
     * <p>You must specify <code>resourceScope</code> when creating an <code>mcpHeader</code> credential:</p>
     * <ul>
     * <li><code>ALL</code>: Applies to all MCP services. Omit <code>resourceRefs</code>.</li>
     * <li><code>SPECIFIED</code>: Applies to specified MCP services. <code>resourceRefs</code> must be a non-empty array. For each item, set <code>resourceType=mcpServer</code> and specify <code>resourceId</code>.</li>
     * </ul>
     * <h3>Subsequent queries</h3>
     * <p>Use <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetCredential">GetCredential</a> or <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/ListCredentials">ListCredentials</a> to query credentials. For <code>apiKey</code>, a masked value is returned. For <code>mcpHeader</code>, only the header names are returned, and the header values are not returned.</p>
     * 
     * @param request the request parameters of CreateCredential  CreateCredentialRequest
     * @return CreateCredentialResponse
     */
    @Override
    public CompletableFuture<CreateCredentialResponse> createCredential(CreateCredentialRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateCredential").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/credentials").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateCredentialResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateCredentialResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Deploys a user-provided code package or container image as an agent in a workspace. This corresponds to the &quot;Custom Code / Image&quot; creation method in the console.</p>
     * <h3>Before you begin</h3>
     * <p>Prepare a writable workspace and submit name, roleArn, artifact, and runtime. In runtime, specify both compute and sessionPolicy. roleArn is the RAM role used by the agent to access your cloud resources.</p>
     * <h3>Select a deployment method</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Deployment method</th>
     * <th>Required configuration</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>ACR image</td>
     * <td>artifact.port, and type=acr, instanceId, namespace, repo, and tag in artifact.container.</td>
     * </tr>
     * <tr>
     * <td>Custom image</td>
     * <td>artifact.port, artifact.container.type=custom, and a complete customImage. The clientToken query parameter is required.</td>
     * </tr>
     * <tr>
     * <td>Code package</td>
     * <td>artifact.port, and sourceUri, languageRuntime, and entrypoint in artifact.code.</td>
     * </tr>
     * <tr>
     * <td>artifact.code and artifact.container are mutually exclusive. The service listening port ranges from 1 to 65535. You can specify a startup command for a container image through artifact.container.entrypoint. If omitted, the default startup method of the image is used.</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Code package</h3>
     * <ul>
     * <li>ZIP and TAR.GZ formats are supported. The compressed package size ranges from 1 to 500,000,000 bytes. Dependencies must be included in the package. The platform does not install dependencies or perform online builds.</li>
     * <li>Invoke <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/ListAgentCodeRuntimes">ListAgentCodeRuntimes</a> to query the currently active <code>languageRuntime</code> values.</li>
     * <li>For local files, first invoke <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetAgentCodePackageUploadUrl">GetAgentCodePackageUploadUrl</a>. Upload the file directly by using the upload method, URL, and request headers returned in the response, and then commit <code>sourceUri</code>.</li>
     * <li><code>sourceUri</code> supports <code>oss://</code> or HTTPS object URLs with standard OSS public domain names, including signed URLs. For private OSS objects, the workspace role must have read permissions. You can first invoke <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetAgentCodePackageOssRamAuthorizeUrl">GetAgentCodePackageOssRamAuthorizeUrl</a> to complete the authorization.</li>
     * <li>Read permissions, object existence, and size are checked during commit, and a fixed copy is saved. If the transfer failed, the agent configuration is not created. Archive integrity and decompression are checked when the instance starts.</li>
     * <li><code>entrypoint</code> is the startup command executed in the <code>/code</code> folder, such as <code>python main.py</code>. The command does not automatically execute shell pipelines or expand environment variables. For complex startup logic, write the logic into a script within the package.
     * Sample request body for a code package (the runtime environment is subject to the query result):</li>
     * </ul>
     * <pre><code class="language-json">{
     *   &quot;name&quot;: &quot;code-agent&quot;,
     *   &quot;roleArn&quot;: &quot;acs:ram::1234567890123456:role/AgentRuntimeRole&quot;,
     *   &quot;artifact&quot;: {
     *     &quot;port&quot;: 8000,
     *     &quot;code&quot;: {
     *       &quot;sourceUri&quot;: &quot;oss://example-code-bucket/releases/agent.zip&quot;,
     *       &quot;languageRuntime&quot;: &quot;python3.12&quot;,
     *       &quot;entrypoint&quot;: &quot;python main.py&quot;
     *     }
     *   },
     *   &quot;runtime&quot;: {
     *     &quot;compute&quot;: {
     *       &quot;computeClass&quot;: &quot;STANDARD&quot;
     *     },
     *     &quot;sessionPolicy&quot;: {
     *       &quot;type&quot;: &quot;AFFINITY&quot;
     *     }
     *   }
     * }
     * </code></pre>
     * <h3>Custom image</h3>
     * <p>Specify the full image address in customImage.image. Tags or digests are supported. Do not include the protocol or user information. Configure the image pull network separately in customImage.pullNetwork:</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Pull method</th>
     * <th>Configuration</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Public network</td>
     * <td>type=public. Do not specify VPC fields.</td>
     * </tr>
     * <tr>
     * <td>VPC</td>
     * <td>type=vpc. Specify vpcId, vSwitchId, and securityGroupId.</td>
     * </tr>
     * <tr>
     * <td>If repository authentication is required, specify both customImage.username and customImage.password. For anonymous access, omit both. The password is not returned in the response. The image pull network and the agent runtime network are configured separately.</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>useImageCache=true applies only to ACR images. For custom images and code packages, set this field to false or omit it.</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Runtime configuration</h3>
     * <p>Omitted fields in runtime.hpa use the following default values:</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Default value</th>
     * <th>Valid values and description</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>enabled</td>
     * <td>false</td>
     * <td>Specifies whether to enable auto scaling.</td>
     * </tr>
     * <tr>
     * <td>minSandboxCount</td>
     * <td>1</td>
     * <td>The minimum number of instances. Valid values: 0 to 100.</td>
     * </tr>
     * <tr>
     * <td>maxSandboxCount</td>
     * <td>10</td>
     * <td>The maximum number of instances. Valid values: 0 to 100. This value cannot be less than the minimum value.</td>
     * </tr>
     * <tr>
     * <td>maxConcurrentSessionsPerSandbox</td>
     * <td>20</td>
     * <td>The maximum number of concurrent sessions per instance. Valid values: 1 to 20.</td>
     * </tr>
     * <tr>
     * <td>sessionTtlSeconds</td>
     * <td>600</td>
     * <td>The maximum idle time for a session, in seconds. Valid values: 60 to 86400.</td>
     * </tr>
     * <tr>
     * <td>When sessionPolicy.type=ISOLATED_HEADER_FIELD, you must provide a valid HTTP request header name in headerName. Do not specify this field for other policies.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>When network is omitted, the default access policy on the agent side is used. Actual access is still subject to the workspace network restrictions. When submitting access items, specify the corresponding enabled field.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>The total number of items in ossMounts and agenticFsMounts cannot exceed 10. The mount target mountPath uses an absolute path in the container, such as /data/train. It cannot conflict with platform-reserved directories, and cannot be duplicated or form parent-child directory overrides.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>File mounts allow the agent to access persistent data. When using AgenticFS, you can call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetWorkspaceAgenticFsMountRamAuthorizeUrl">GetWorkspaceAgenticFsMountRamAuthorizeUrl</a> to authorize the access point.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>The path for an OSS mount must be a non-empty directory prefix in the bucket. The server for an AgenticFS mount is the AccessPoint domain name, without a protocol, port, or path. The path is an existing non-empty relative directory in the AccessPoint. You cannot mount the root directory of the AccessPoint. If readOnly is omitted, it defaults to false.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Environment variable names must be non-empty and unique in the list. Values are strings, and empty strings are allowed. When configuring healthCheck, you must specify port. Omitting the health check means no health check is configured. When configuring logging.sls, specify both non-empty project and logstore.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Query results and retries</h3>
     * <p>A successful response indicates that the request has been accepted. Save the agentId and call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetCustomAgent">GetCustomAgent</a>. Check latestVersionStatus, latestExecutionError, status, and sandboxPhaseCounts to confirm the configuration processing and instance status.
     * You must provide the clientToken query parameter when submitting a custom image. It is optional for ACR image and code package submissions. The token length is 1 to 128 characters. Letters, digits, periods, underscores, colons, and hyphens are allowed. Reuse the original token for retries of the same submission. The same parameters return the existing accepted result. Use a new token for different submission content.</p>
     * 
     * @param request the request parameters of CreateCustomAgent  CreateCustomAgentRequest
     * @return CreateCustomAgentResponse
     */
    @Override
    public CompletableFuture<CreateCustomAgentResponse> createCustomAgent(CreateCustomAgentRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateCustomAgent").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/custom-agents").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateCustomAgentResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateCustomAgentResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of CreateCustomAgentDebugToken  CreateCustomAgentDebugTokenRequest
     * @return CreateCustomAgentDebugTokenResponse
     */
    @Override
    public CompletableFuture<CreateCustomAgentDebugTokenResponse> createCustomAgentDebugToken(CreateCustomAgentDebugTokenRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateCustomAgentDebugToken").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/custom-agents/{agentId}/debug/token").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateCustomAgentDebugTokenResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateCustomAgentDebugTokenResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Writes messages, summaries, or session fork events in batches. Each batch supports 1 to 100 events and returns the write result for each event in the same order as the request. A successful request does not indicate that every event is written successfully or that memory extraction is complete. The session title and metadata are set only when the session is created for the first time. Subsequent writes do not update existing session information.</p>
     * 
     * @param request the request parameters of CreateEvents  CreateEventsRequest
     * @return CreateEventsResponse
     */
    @Override
    public CompletableFuture<CreateEventsResponse> createEvents(CreateEventsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateEvents").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/memorystores/{memoryStoreName}/events").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateEventsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateEventsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Registers an agent hosted in the user\&quot;s runtime environment, which corresponds to the &quot;Managed Agent&quot; in the console. After registration, you can continue to obtain onboarding information and complete the connection.</p>
     * <h3>Configure a managed agent</h3>
     * <p>Provide <code>name</code>, and select the configuration based on the model source:</p>
     * <table>
     * <thead>
     * <tr>
     * <th><code>modelSource</code></th>
     * <th>Model configuration</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>PLATFORM</code></td>
     * <td>Uses a platform model. Provide <code>model.modelConnectionId</code> and <code>model.modelName</code>.</td>
     * </tr>
     * <tr>
     * <td><code>RUNTIME</code></td>
     * <td>The model is managed by the external runtime environment. Do not submit <code>model</code>.</td>
     * </tr>
     * <tr>
     * <td>If <code>modelSource</code> is omitted but <code>model</code> is provided, it is processed as <code>PLATFORM</code>. If both are omitted, the agent cannot be created.</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Configure instructions, MCP tools, and skills through <code>instruction</code>, <code>tools</code>, and <code>skills</code>. You can also reference an agent template through <code>template.aiRegistry</code>. The external process is deployed by the caller. This operation does not create a platform runtime instance.</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Onboarding sequence</h3>
     * <p><strong>Step 1:</strong> After creation, save the <code>agentId</code> and call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetExternalAgent">GetExternalAgent</a> to query the configuration processing result.
     * <strong>Step 2:</strong> After the latest configuration takes effect, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetExternalAgentBootstrapOptions">GetExternalAgentBootstrapOptions</a> to obtain the available onboarding networks.
     * <strong>Step 3:</strong> Select an available network and call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/CreateExternalAgentBootstrapToken">CreateExternalAgentBootstrapToken</a> to obtain the onboarding token and CMS configuration. The external process completes the onboarding.
     * <code>clientToken</code> is a reserved query parameter and currently does not provide idempotency guarantees.</p>
     * 
     * @param request the request parameters of CreateExternalAgent  CreateExternalAgentRequest
     * @return CreateExternalAgentResponse
     */
    @Override
    public CompletableFuture<CreateExternalAgentResponse> createExternalAgent(CreateExternalAgentRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateExternalAgent").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/external-agents").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateExternalAgentResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateExternalAgentResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Issues an access token and connection configurations for a registered and active managed agent to complete onboarding in the runtime environment where the agent resides.</p>
     * <h3>Prerequisites and parameters</h3>
     * <p>The managed agent must be in the running state, and the latest configuration must be in effect. First, query the available networks by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetExternalAgentBootstrapOptions">GetExternalAgentBootstrapOptions</a>.
     * Pass <code>networkType</code> as a query parameter. Valid values: <code>INTRANET</code> (internal network) and <code>INTERNET</code> (Internet). The selected endpoint must be available.</p>
     * <h3>Use the response</h3>
     * <p>Pass the <code>bootstrapToken</code> to the external runtime process to complete onboarding. The <code>tokenFingerprint</code> is used to identify the token and cannot be used as a substitute for the token. The <code>cms</code> field contains the observability reporting configuration for the corresponding network. Configure the endpoint, workspace, and license key as provided in the response.</p>
     * 
     * @param request the request parameters of CreateExternalAgentBootstrapToken  CreateExternalAgentBootstrapTokenRequest
     * @return CreateExternalAgentBootstrapTokenResponse
     */
    @Override
    public CompletableFuture<CreateExternalAgentBootstrapTokenResponse> createExternalAgentBootstrapToken(CreateExternalAgentBootstrapTokenRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateExternalAgentBootstrapToken").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/external-agents/{agentId}/bootstrap/create").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateExternalAgentBootstrapTokenResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateExternalAgentBootstrapTokenResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Integrates an enterprise identity source into a workspace to allow application users to log on with enterprise accounts or synchronize users from the enterprise address book to the workspace.
     * DingTalk, Lark, and custom identity sources (CustomSSO) are supported. A workspace can be bound to only one identity source. To change the integration method, you must unbind the current identity source first.</p>
     * <h3>Select an integration method</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Integration method</th>
     * <th>Scenario</th>
     * <th>Task completed by this operation</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>DingTalk or Lark</td>
     * <td>The enterprise already uses DingTalk or Lark and wants to integrate enterprise accounts and the address book.</td>
     * <td>Saves the enterprise application credentials and establishes a binding for subsequent logon and address book synchronization configuration.</td>
     * </tr>
     * <tr>
     * <td>Custom identity source (CustomSSO)</td>
     * <td>The enterprise wants to integrate its own identity authentication and user management system.</td>
     * <td>Creates a shared user pool to prepare for subsequent SAML single sign-on (SSO) and SCIM user synchronization configuration.</td>
     * </tr>
     * <tr>
     * <td>A user pool is used to store application users and identity integration configurations. SAML handles enterprise account logon. SCIM handles provisioning users from the enterprise identity system to the user pool. You can configure these two capabilities separately.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Bind DingTalk or Lark</h3>
     * <p>Enter the enterprise application credentials in metadata. DingTalk requires appKey, appSecret, and corpId. Lark requires appId and appSecret.
     * Logon is enabled by default. A user synchronization task is executed by default upon the first binding. If you want to select departments before synchronization, set syncOnBind to false.
     * Subsequent address book change synchronization is controlled by syncEnabled and is disabled by default. When enabled, you must also provide encryptKey and verificationToken.</p>
     * <h3>Bind a custom identity source</h3>
     * <p>When you create a CustomSSO binding, you only need to specify the identity source type:</p>
     * <pre><code class="language-http">POST /workspaces/{workspaceId}/identity-providers
     * {&quot;identityProviderType&quot;:&quot;CustomSSO&quot;}
     * </code></pre>
     * <p>This call only creates a user pool. Logon and user synchronization are disabled by default. Do not fill in metadata or enable loginEnabled and syncEnabled during creation.
     * After creation, query the progress by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetIdentityProvider">GetIdentityProvider</a>. A return value of WAITING_CONFIGURATION indicates that the user pool is created and you can proceed with the integration configuration:</p>
     * <ul>
     * <li><strong>Integrate enterprise account logon</strong>: Call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetIdentityProviderServiceProvider">GetIdentityProviderServiceProvider</a> to obtain the SAML integration information of AgentCore and configure it in the enterprise identity system. Then, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/UpdateIdentityProvider">UpdateIdentityProvider</a> to save the SAML configuration of the enterprise identity system and enable logon as needed.</li>
     * <li><strong>Integrate user synchronization</strong>: Call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/PrepareIdentityProviderSCIM">PrepareIdentityProviderSCIM</a> to obtain the SCIM receiving endpoint and credentials, and configure them in the enterprise identity system. After the external configuration is complete, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/UpdateIdentityProviderSCIM">UpdateIdentityProviderSCIM</a> to enable AgentCore user synchronization.
     * The two processes are independent of each other. You can select one or both based on your business requirements.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateIdentityProvider  CreateIdentityProviderRequest
     * @return CreateIdentityProviderResponse
     */
    @Override
    public CompletableFuture<CreateIdentityProviderResponse> createIdentityProvider(CreateIdentityProviderRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateIdentityProvider").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/identity-providers").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateIdentityProviderResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateIdentityProviderResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates a SCIM access token to authorize an enterprise identity system to send user provisioning requests to AgentCore. For example, if you plan to replace the token used by your enterprise identity system, you can create a new token first and revoke the old one after the switchover is complete.
     * SCIM is a user provisioning protocol. The enterprise identity system sends user information by using the receiving endpoint and the access token.</p>
     * <h3>Before you begin</h3>
     * <p>A <code>CustomSSO</code> binding is created, and the SCIM receiving endpoint is enabled by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/PrepareIdentityProviderSCIM">PrepareIdentityProviderSCIM</a>.
     * A maximum of two SCIM credentials can be retained in the same user pool. If the limit is reached, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/ListIdentityProviderSCIMCredentials">ListIdentityProviderSCIMCredentials</a> to view existing credentials and revoke the credentials that are no longer in use.</p>
     * <h3>What to do next</h3>
     * <p><strong>Step 1:</strong> Save the plaintext of the <code>token</code> in the response. The token is returned only when it is created. You can only query the credential summary later.
     * <strong>Step 2:</strong> Configure the receiving endpoint and the new token in the enterprise identity system.
     * <strong>Step 3:</strong> After you confirm that the enterprise identity system uses the new token, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/DeleteIdentityProviderSCIMCredential">DeleteIdentityProviderSCIMCredential</a> to revoke the old token as needed.
     * If the creation response is lost, query the credential list to verify the creation result. This prevents duplicate creations that consume the credential quota. The user synchronization switch is configured separately by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/UpdateIdentityProviderSCIM">UpdateIdentityProviderSCIM</a>.</p>
     * 
     * @param request the request parameters of CreateIdentityProviderSCIMCredential  CreateIdentityProviderSCIMCredentialRequest
     * @return CreateIdentityProviderSCIMCredentialResponse
     */
    @Override
    public CompletableFuture<CreateIdentityProviderSCIMCredentialResponse> createIdentityProviderSCIMCredential(CreateIdentityProviderSCIMCredentialRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateIdentityProviderSCIMCredential").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/scim-provisioning/credentials").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateIdentityProviderSCIMCredentialResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateIdentityProviderSCIMCredentialResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Synchronizes users from an enterprise identity provider to a workspace based on the saved department scope. This is applicable for importing users for the first time or manually updating workspace users after adjusting the synchronization scope.</p>
     * <h3>Prerequisites</h3>
     * <ul>
     * <li>The identity provider is configured and its status is <code>READY</code>. You can also re-initiate synchronization if the status is <code>SYNC_FAILED</code> after a previous synchronization failure.</li>
     * <li>The user pool is ready, and no identity provider operations are in progress.</li>
     * <li>Manual synchronization uses the saved <code>syncScope</code>. You do not need to enable <code>syncEnabled</code>, which is used for subsequent directory change synchronization.</li>
     * </ul>
     * <h3>Steps for synchronizing by department</h3>
     * <p><strong>Step 1:</strong> Query departments by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/ListIdentityProviderDepartments">ListIdentityProviderDepartments</a> and select the scope to synchronize.
     * <strong>Step 2:</strong> Save the <code>syncScope</code> by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/UpdateIdentityProvider">UpdateIdentityProvider</a>, and then call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetIdentityProvider">GetIdentityProvider</a> to wait for the configuration processing to complete.
     * <strong>Step 3:</strong> Call this operation to initiate synchronization and save the returned <code>taskId</code>.
     * <strong>Step 4:</strong> Query the progress by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetIdentityProviderSyncJob">GetIdentityProviderSyncJob</a>. After the synchronization is complete, view the workspace user list.
     * If you want to select departments before the initial synchronization, set <code>syncOnBind=false</code> when creating the identity provider, and then perform the preceding steps.</p>
     * <h3>Synchronization results and re-execution</h3>
     * <p>Synchronization is subject to the maximum number of users allowed in the workspace. Narrowing the synchronization scope does not automatically delete users that have already been synchronized.
     * Each successful initiation creates a new synchronization task. If a request times out or the response is lost, check the identity provider status by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetIdentityProvider">GetIdentityProvider</a> before deciding whether to resubmit the request.</p>
     * 
     * @param request the request parameters of CreateIdentityProviderSyncJob  CreateIdentityProviderSyncJobRequest
     * @return CreateIdentityProviderSyncJobResponse
     */
    @Override
    public CompletableFuture<CreateIdentityProviderSyncJobResponse> createIdentityProviderSyncJob(CreateIdentityProviderSyncJobRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateIdentityProviderSyncJob").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/identity-providers/{identityProviderType}/sync-jobs").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateIdentityProviderSyncJobResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateIdentityProviderSyncJobResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Pre-builds or reuses an ACR Enterprise Edition image cache for custom code or image agents for subsequent deployment and startup.</p>
     * <h3>Request parameters</h3>
     * <p>regionId, workspaceId, and clientToken are passed as query parameters. The region must match the entry endpoint and the workspace.
     * The JSON request body provides acrInstanceId, namespace, repository, and tag. For repository, specify only the repository name without repeating the namespace. The source repository must have pull authorization for the workspace resource role. You can obtain the authorization URL by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetWorkspaceAcrRamAuthorizeUrl">GetWorkspaceAcrRamAuthorizeUrl</a>.</p>
     * <h3>Transfer network</h3>
     * <p>Both accessInternet and accessVpc must be provided, and at least one must be set to true. The server validates this based on the workspace network conditions. These parameters control the source reading and transfer for the current operation and do not modify the runtime network of the agent.</p>
     * <h3>Acceptance and readiness</h3>
     * <p>A successful response returns the current cache snapshot. PENDING indicates that the cache is being prepared, READY indicates that the cache is ready, and FAILED indicates a failure. For failures, check the error field. Save the imageId and call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetImageCache">GetImageCache</a> to query subsequent results. The digest field may be empty if the image digest has not been parsed.
     * Currently, clientToken is only validated to ensure it is not empty. It does not guarantee deduplication or recovery of the original acceptance result based on this token. If the result is not confirmed, query the existing cache first.</p>
     * 
     * @param request the request parameters of CreateImageCache  CreateImageCacheRequest
     * @return CreateImageCacheResponse
     */
    @Override
    public CompletableFuture<CreateImageCacheResponse> createImageCache(CreateImageCacheRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateImageCache").setMethod(HttpMethod.POST).setPathRegex("/image-caches").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateImageCacheResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateImageCacheResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates a knowledge base in a specified workspace. Multimodal capabilities are enabled by default for standard platform libraries. The creation process is asynchronous. You can query the status and lastError by calling GetKnowledgeBase or ListKnowledgeBases.</p>
     * 
     * @param request the request parameters of CreateKnowledgeBase  CreateKnowledgeBaseRequest
     * @return CreateKnowledgeBaseResponse
     */
    @Override
    public CompletableFuture<CreateKnowledgeBaseResponse> createKnowledgeBase(CreateKnowledgeBaseRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateKnowledgeBase").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/knowledge-bases").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateKnowledgeBaseResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateKnowledgeBaseResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates an agent by using a platform-managed runtime framework. This corresponds to the Managed Harness creation method in the console, where you can configure models, instructions, and skills.</p>
     * <h3>Required configurations</h3>
     * <p>Submit <code>name</code>, <code>model</code>, and <code>runtime</code>. The <code>runtime</code> parameter must include both <code>compute</code> and <code>sessionPolicy</code>. The agent is deployed and run by the platform. You do not need to provide a code package or container image.</p>
     * <h3>Harness and models</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Harness</th>
     * <th>Model and connector configurations</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>qwenpaw</code></td>
     * <td>This type is used by default if <code>harness</code> is omitted during creation. Set <code>model.modelConnectionId</code> to the workspace model connection ID, and set <code>model.modelName</code> to the name of a model created under this connection.</td>
     * </tr>
     * <tr>
     * <td><code>qodercli</code></td>
     * <td>The qodercli connector must be enabled in the workspace. Set <code>model.modelConnectionId</code> to the model identifier returned by <code>ListConnectorModels</code>. <code>model.modelName</code> can be omitted.</td>
     * </tr>
     * <tr>
     * <td><code>harness</code> is an object, such as <code>{&quot;type&quot;:&quot;qwenpaw&quot;}</code>. For qodercli, set <code>harness.configuration.connectorServiceAccountKey</code> to the account key record ID returned by <code>ListConnectors</code>, not the original service account key. This field can be omitted if there is only one key record, but it must be specified if there are multiple records. <code>connectorServiceAccountName</code> is the account name. Do not specify these two binding fields for qwenpaw.</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>The harness type cannot be changed after creation.</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Instructions, templates, and skills</h3>
     * <p><code>skills</code> uses the skill names in the workspace AI Registry. If <code>sourceType=REFERENCE</code>, versions are referenced by <code>versionSelector</code>: use <code>LABEL</code> with a tag name, or <code>VERSION</code> with a specific version number. If the selector is omitted, <code>LABEL/latest</code> is used. If <code>sourceType=STATIC</code>, static files included in the package are used, and no version selector is provided.
     * For <code>template.aiRegistry</code>, specify the agent template name and an optional version. If the version is omitted during creation, the published version is resolved and fixed. When a template is used, <code>instruction</code>, <code>promptVariables</code>, and <code>subAgents</code> are derived from the template, and the corresponding fields in the current request do not take effect. Explicit skills and template skills are recorded separately. You can query the target and effective versions by using <code>configuredSkills</code> and <code>skills</code>.
     * If no template is used, you can set instructions by using <code>instruction</code>, declare variables by using <code>promptVariables</code>, and configure up to 20 sub-agents by using <code>subAgents</code>. The name and instruction of each sub-agent cannot be empty, and the name of each sub-agent must be unique. Tools currently use <code>tools[].type=MCP</code>.</p>
     * <h3>Runtime configurations and mounts</h3>
     * <p>Fields omitted in <code>runtime.hpa</code> use the following default values:</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Default value</th>
     * <th>Valid values and description</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>enabled</code></td>
     * <td><code>false</code></td>
     * <td>Specifies whether to enable elastic scaling.</td>
     * </tr>
     * <tr>
     * <td><code>minSandboxCount</code></td>
     * <td><code>1</code></td>
     * <td>The minimum number of instances. Valid values: 0 to 100.</td>
     * </tr>
     * <tr>
     * <td><code>maxSandboxCount</code></td>
     * <td><code>10</code></td>
     * <td>The maximum number of instances. Valid values: 0 to 100. The value cannot be less than the minimum number.</td>
     * </tr>
     * <tr>
     * <td><code>maxConcurrentSessionsPerSandbox</code></td>
     * <td><code>20</code></td>
     * <td>The maximum number of concurrent sessions per instance. Valid values: 1 to 100.</td>
     * </tr>
     * <tr>
     * <td><code>sessionTtlSeconds</code></td>
     * <td><code>600</code></td>
     * <td>The maximum idle time for a session, in seconds. Valid values: 20 to 86400.</td>
     * </tr>
     * <tr>
     * <td>If <code>sessionPolicy.type=ISOLATED_HEADER_FIELD</code>, you must provide <code>headerName</code>. Do not specify this field for other policies.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>If <code>network</code> is provided, you must specify both <code>accessInternet.enabled</code> and <code>accessVpc.enabled</code>. Actual access is restricted by the workspace network configurations.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>The total number of <code>ossMounts</code> and <code>agenticFsMounts</code> cannot exceed 10. The mount target <code>mountPath</code> uses an absolute path in the container, such as <code>/data/train</code>. It cannot conflict with platform-reserved directories, and it cannot be duplicated or form parent-child directory overwrites.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>File mounts are used to allow the agent to access persistent data. When you use AgenticFS, you can first complete access point authorization by using <code>GetWorkspaceAgenticFsMountRamAuthorizeUrl</code>.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>The <code>path</code> for an OSS mount must be a non-empty directory prefix in a bucket. The <code>server</code> for an AgenticFS mount is the access point domain name, without a protocol, port, or path. The <code>path</code> is an existing non-empty relative directory in the access point. You cannot mount the root directory of the access point. If <code>readOnly</code> is omitted, the default value is <code>false</code>.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td><code>environment.variables</code> configures environment variables, and <code>environment.credentialReferences</code> references workspace credentials. Environment variable names must be non-empty and unique, and values must be strings.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Query deployment results</h3>
     * <p>A successful response indicates that the request is accepted. Save the <code>agentId</code> and use <code>GetManagedAgent</code> to query <code>latestVersionStatus</code>, <code>status</code>, and <code>sandboxPhaseCounts</code> to confirm the configuration processing and instance status. <code>clientToken</code> is a reserved query parameter and currently does not provide idempotency guarantees.</p>
     * 
     * @param request the request parameters of CreateManagedAgent  CreateManagedAgentRequest
     * @return CreateManagedAgentResponse
     */
    @Override
    public CompletableFuture<CreateManagedAgentResponse> createManagedAgent(CreateManagedAgentRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateManagedAgent").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/managed-agents").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateManagedAgentResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateManagedAgentResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates an MCP service in a workspace for agents to use the tools provided by the service.
     * The creation process is executed asynchronously. After submission, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetMcp">GetMcp</a> to check whether the service is ready.
     * When deploying with a local code package, first call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetMcpCodePackageUploadUrl">GetMcpCodePackageUploadUrl</a> to obtain the URL and upload the file, and then fill the returned code package token into the deployment configuration.
     * The clientToken parameter does not provide idempotency guarantees. If the request result is not confirmed, query existing services before deciding whether to create a new one.</p>
     * 
     * @param request the request parameters of CreateMcp  CreateMcpRequest
     * @return CreateMcpResponse
     */
    @Override
    public CompletableFuture<CreateMcpResponse> createMcp(CreateMcpRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateMcp").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/mcp-servers").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateMcpResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateMcpResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates an extraction rule for a memory store, specifying the rule name, enabling status, and extraction strategy. After the rule is enabled, extraction is triggered when 8 pending extraction events accumulate in a session or when no new pending extraction events are added for 60 consecutive seconds.</p>
     * 
     * @param request the request parameters of CreateMemoryRule  CreateMemoryRuleRequest
     * @return CreateMemoryRuleResponse
     */
    @Override
    public CompletableFuture<CreateMemoryRuleResponse> createMemoryRule(CreateMemoryRuleRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateMemoryRule").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/memorystores/{memoryStoreName}/memory-rules").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateMemoryRuleResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateMemoryRuleResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates a long-term memory store (MemoryStore) in a workspace to organize the long-term memories and source sessions of an agent.
     * After creation, you can write messages or text by using <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/AddMemories">AddMemories</a> and retrieve memories by semantics by using <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/SearchMemories">SearchMemories</a>.</p>
     * 
     * @param request the request parameters of CreateMemoryStore  CreateMemoryStoreRequest
     * @return CreateMemoryStoreResponse
     */
    @Override
    public CompletableFuture<CreateMemoryStoreResponse> createMemoryStore(CreateMemoryStoreRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateMemoryStore").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/memorystores").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateMemoryStoreResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateMemoryStoreResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates a model configuration under a model connection in a workspace for model creation, allowing agents to select and invoke the model.</p>
     * 
     * @param request the request parameters of CreateModel  CreateModelRequest
     * @return CreateModelResponse
     */
    @Override
    public CompletableFuture<CreateModelResponse> createModel(CreateModelRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateModel").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/models").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateModelResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateModelResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates a model connection in a specified workspace and configures the upstream model service endpoint, invoke protocol, and access credentials for model creation.</p>
     * 
     * @param request the request parameters of CreateModelConnection  CreateModelConnectionRequest
     * @return CreateModelConnectionResponse
     */
    @Override
    public CompletableFuture<CreateModelConnectionResponse> createModelConnection(CreateModelConnectionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateModelConnection").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/model-connections").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateModelConnectionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateModelConnectionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates access rules in bulk for specified resources in a workspace to define which users or agents can or cannot access the resources.</p>
     * 
     * @param request the request parameters of CreatePermissionRules  CreatePermissionRulesRequest
     * @return CreatePermissionRulesResponse
     */
    @Override
    public CompletableFuture<CreatePermissionRulesResponse> createPermissionRules(CreatePermissionRulesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreatePermissionRules").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/permission-rules").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreatePermissionRulesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreatePermissionRulesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates a named service endpoint that routes to a specific agent version within a specified workspace. For the Router type that runs independently, specifying target.agentVersion registers the independent deployment of the service endpoint. A successful response does not indicate that the deployment is complete. You must check the status of the service endpoint to confirm the deployment status. Service endpoints for collaboration components are created internally by the platform.</p>
     * 
     * @param request the request parameters of CreateServiceEndpoint  CreateServiceEndpointRequest
     * @return CreateServiceEndpointResponse
     */
    @Override
    public CompletableFuture<CreateServiceEndpointResponse> createServiceEndpoint(CreateServiceEndpointRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateServiceEndpoint").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/service-endpoints").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateServiceEndpointResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateServiceEndpointResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates a skill and its draft in a workspace for editing skill instructions and related resources. You can derive the draft from an existing version, or specify a target version and a commit message.</p>
     * 
     * @param request the request parameters of CreateSkillDraft  CreateSkillDraftRequest
     * @return CreateSkillDraftResponse
     */
    @Override
    public CompletableFuture<CreateSkillDraftResponse> createSkillDraft(CreateSkillDraftRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateSkillDraft").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/skills").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateSkillDraftResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateSkillDraftResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates a team in a specified workspace and configures user members and agent members at the same time.</p>
     * 
     * @param request the request parameters of CreateTeam  CreateTeamRequest
     * @return CreateTeamResponse
     */
    @Override
    public CompletableFuture<CreateTeamResponse> createTeam(CreateTeamRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateTeam").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/teams").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateTeamResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateTeamResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates a user in a workspace for member collaboration and application access, which is used for configuring team members and user logons.</p>
     * 
     * @param request the request parameters of CreateUser  CreateUserRequest
     * @return CreateUserResponse
     */
    @Override
    public CompletableFuture<CreateUserResponse> createUser(CreateUserRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateUser").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/users").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateUserResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateUserResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates an AgentCore workspace as a resource scope for organizing agents, models, MCP services, and collaboration configurations.
     * After the workspace is created, you can use the returned workspace ID to call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetWorkspace">GetWorkspace</a> to query the details, and then manage agents and associated resources in the workspace. For network configuration fields and their dependencies, see the request parameters table.</p>
     * 
     * @param request the request parameters of CreateWorkspace  CreateWorkspaceRequest
     * @return CreateWorkspaceResponse
     */
    @Override
    public CompletableFuture<CreateWorkspaceResponse> createWorkspace(CreateWorkspaceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateWorkspace").setMethod(HttpMethod.POST).setPathRegex("/workspaces").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateWorkspaceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateWorkspaceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the instance name in the workspace region by using the specified role and then creates the configuration. Only one role is allowed for the same workspace and instance. Repeated creation returns a conflict.</p>
     * 
     * @param request the request parameters of CreateWorkspaceCrossAccountAcrConfig  CreateWorkspaceCrossAccountAcrConfigRequest
     * @return CreateWorkspaceCrossAccountAcrConfigResponse
     */
    @Override
    public CompletableFuture<CreateWorkspaceCrossAccountAcrConfigResponse> createWorkspaceCrossAccountAcrConfig(CreateWorkspaceCrossAccountAcrConfigRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateWorkspaceCrossAccountAcrConfig").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/cross-account-acr-configs").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateWorkspaceCrossAccountAcrConfigResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateWorkspaceCrossAccountAcrConfigResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Calls a specified model through a published model connection to verify whether the model invocation link is available.</p>
     * 
     * @param request the request parameters of DebugModel  DebugModelRequest
     * @return DebugModelResponse
     */
    @Override
    public CompletableFuture<DebugModelResponse> debugModel(DebugModelRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DebugModel").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/models/{modelId}/actions/debug").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DebugModelResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DebugModelResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Deletes a specified access application and removes the access configuration of the application from the workspace.</p>
     * 
     * @param request the request parameters of DeleteAccessApplication  DeleteAccessApplicationRequest
     * @return DeleteAccessApplicationResponse
     */
    @Override
    public CompletableFuture<DeleteAccessApplicationResponse> deleteAccessApplication(DeleteAccessApplicationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteAccessApplication").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}/access-applications/{applicationId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteAccessApplicationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteAccessApplicationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Directory deletion includes all descendants. Synchronous completion returns itemized results, while asynchronous processing returns a 202 status code and a task ID.</p>
     * 
     * @param request the request parameters of DeleteAgentFiles  DeleteAgentFilesRequest
     * @return DeleteAgentFilesResponse
     */
    @Override
    public CompletableFuture<DeleteAgentFilesResponse> deleteAgentFiles(DeleteAgentFilesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteAgentFiles").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}/agents/{agentId}/file-space/deletions").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteAgentFilesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteAgentFilesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Deletes the IM channel of a specified agent.</p>
     * 
     * @param request the request parameters of DeleteAgentIMChannel  DeleteAgentIMChannelRequest
     * @return DeleteAgentIMChannelResponse
     */
    @Override
    public CompletableFuture<DeleteAgentIMChannelResponse> deleteAgentIMChannel(DeleteAgentIMChannelRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteAgentIMChannel").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}/agents/{agentId}/im-channels/{imChannelId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteAgentIMChannelResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteAgentIMChannelResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Deletes the specified agent template and all its versions and metadata.
     * The deletion operation is irreversible.</p>
     * 
     * @param request the request parameters of DeleteAgentSpec  DeleteAgentSpecRequest
     * @return DeleteAgentSpecResponse
     */
    @Override
    public CompletableFuture<DeleteAgentSpecResponse> deleteAgentSpec(DeleteAgentSpecRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteAgentSpec").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}/agent-specs/{agentSpecName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteAgentSpecResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteAgentSpecResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Deletes the draft version of the agent template (AgentSpec) that is currently being edited.</p>
     * 
     * @param request the request parameters of DeleteAgentSpecVersion  DeleteAgentSpecVersionRequest
     * @return DeleteAgentSpecVersionResponse
     */
    @Override
    public CompletableFuture<DeleteAgentSpecVersionResponse> deleteAgentSpecVersion(DeleteAgentSpecVersionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteAgentSpecVersion").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}/agent-specs/{agentSpecName}/draft").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteAgentSpecVersionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteAgentSpecVersionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Deletes a saved fixed version of a specified managed or custom agent. You cannot delete versions that are still referenced by service endpoints or the system-maintained latest version.</p>
     * 
     * @param request the request parameters of DeleteAgentVersion  DeleteAgentVersionRequest
     * @return DeleteAgentVersionResponse
     */
    @Override
    public CompletableFuture<DeleteAgentVersionResponse> deleteAgentVersion(DeleteAgentVersionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteAgentVersion").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}/agents/{agentId}/versions/{agentVersion}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteAgentVersionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteAgentVersionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Writes a deletion tombstone for an asset and initiates asynchronous cleanup. The server authenticates the request, verifies tenant and resource ownership, and checks for existing DELETING or DELETED tombstones. Duplicate requests for assets already in the deletion process return the current status without retriggering the deletion. For assets that are not yet deleted and are eligible for deletion, the control plane conditionally writes a tombstone. The response returns the registered processing status, which does not indicate that the physical data cleanup is complete.</p>
     * 
     * @param request the request parameters of DeleteAsset  DeleteAssetRequest
     * @return DeleteAssetResponse
     */
    @Override
    public CompletableFuture<DeleteAssetResponse> deleteAsset(DeleteAssetRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteAsset").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}/knowledge-bases/{knowledgeBaseId}/assets/{assetId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteAssetResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteAssetResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Deletes an access credential that is no longer used in a workspace.
     * If the credential is still bound to an MCP service, dissociate it before deletion.</p>
     * 
     * @param request the request parameters of DeleteCredential  DeleteCredentialRequest
     * @return DeleteCredentialResponse
     */
    @Override
    public CompletableFuture<DeleteCredentialResponse> deleteCredential(DeleteCredentialRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteCredential").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}/credentials/{credentialId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteCredentialResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteCredentialResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Deletes a custom code or image agent in a specified workspace and asynchronously cleans up its associated platform resources.</p>
     * <h3>Prerequisites</h3>
     * <p>The workspace must be writable. If the agent is still associated with a team, dissociate it from the team first.</p>
     * <h3>Deletion results</h3>
     * <p>A successful response indicates that the deletion request has been accepted. The response summary is typically <code>status=Deleting</code>. If the agent is already being deleted, a subsequent request returns the current summary.
     * Call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetCustomAgent">GetCustomAgent</a> to query the deletion progress. After the deletion is complete, a details query returns a resource not found error. Runtime resources are cleaned up in the background.</p>
     * 
     * @param request the request parameters of DeleteCustomAgent  DeleteCustomAgentRequest
     * @return DeleteCustomAgentResponse
     */
    @Override
    public CompletableFuture<DeleteCustomAgentResponse> deleteCustomAgent(DeleteCustomAgentRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteCustomAgent").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}/custom-agents/{agentId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteCustomAgentResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteCustomAgentResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Deletes events written by a specified session in batches, supporting 1 to 100 event IDs per batch. Returns the deletion result for each event. Events inherited from a parent session cannot be deleted in a child session. Deleting events does not delete extracted memories.</p>
     * 
     * @param request the request parameters of DeleteEvents  DeleteEventsRequest
     * @return DeleteEventsResponse
     */
    @Override
    public CompletableFuture<DeleteEventsResponse> deleteEvents(DeleteEventsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteEvents").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}/memorystores/{memoryStoreName}/events").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteEventsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteEventsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Deletes a managed agent in a specified workspace and asynchronously cleans up its associated platform resources.</p>
     * <h3>Prerequisites</h3>
     * <p>The workspace must be writable. If the agent is still associated with a team, dissociate it from the team first.</p>
     * <h3>Deletion results</h3>
     * <p>A successful response indicates that the deletion request has been accepted, and the response summary is typically <code>status=Deleting</code>. If the agent is already being deleted, a subsequent request returns the current summary.
     * Call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetExternalAgent">GetExternalAgent</a> to query the deletion progress. After the deletion is complete, a details query returns a resource not found error. The processes and runtime environments of managed agents are managed by the caller.</p>
     * 
     * @param request the request parameters of DeleteExternalAgent  DeleteExternalAgentRequest
     * @return DeleteExternalAgentResponse
     */
    @Override
    public CompletableFuture<DeleteExternalAgentResponse> deleteExternalAgent(DeleteExternalAgentRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteExternalAgent").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}/external-agents/{agentId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteExternalAgentResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteExternalAgentResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Disconnects a workspace from an enterprise identity source. Use this operation to end identity federation or clear the current attachment before connecting to another identity source.
     * Disconnecting removes the AgentCore users and associated configurations imported from the identity source. For <code>CustomSSO</code>, this also clears the shared user pool and SAML and SCIM access resources. Applications created by users in the enterprise identity system must still be managed on the enterprise side.</p>
     * <h3>Preparations before disconnecting</h3>
     * <p>First, remove the reference relationships between the related users and collaboration teams. If any teams still reference these users, the operation rejects the disconnection request.
     * If you only want to temporarily disable a specific capability, you can retain the identity source binding. You can disable logon by using <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/UpdateIdentityProvider">UpdateIdentityProvider</a> or disable SCIM synchronization by using <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/UpdateIdentityProviderSCIM">UpdateIdentityProviderSCIM</a>.</p>
     * <h3>Verify the disconnection result</h3>
     * <p>The disconnection is executed in the background. After the request is accepted, the system returns <code>DISCONNECTING</code>. You can query the progress by using <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetIdentityProvider">GetIdentityProvider</a>:</p>
     * <ul>
     * <li>If the query returns <code>IdentityProviderNotFound</code>, the binding is removed and the disconnection is complete.</li>
     * <li>If the query returns <code>DISCONNECT_FAILED</code>, the cleanup failed. Some resources may have already been cleared. You can initiate the disconnection again.
     * You can bind a new identity source to the workspace only after the disconnection is complete.</li>
     * </ul>
     * 
     * @param request the request parameters of DeleteIdentityProvider  DeleteIdentityProviderRequest
     * @return DeleteIdentityProviderResponse
     */
    @Override
    public CompletableFuture<DeleteIdentityProviderResponse> deleteIdentityProvider(DeleteIdentityProviderRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteIdentityProvider").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}/identity-providers/{identityProviderType}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteIdentityProviderResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteIdentityProviderResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Revokes a SCIM access token to deactivate an old token or clean up unused or expired credentials.
     * A SCIM token is used to authorize an enterprise identity system to send user provisioning requests to a user pool. After revocation, the enterprise identity system can no longer use the token to access the SCIM endpoint.</p>
     * <h3>Usage</h3>
     * <p><strong>Step 1:</strong> Query the credential list by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/ListIdentityProviderSCIMCredentials">ListIdentityProviderSCIMCredentials</a> to obtain the target <code>credentialId</code>.
     * <strong>Step 2:</strong> If the enterprise identity system is still using the token, configure another valid token for it first.
     * <strong>Step 3:</strong> Call this operation to revoke the target credential, and then refresh the list to confirm the result.
     * This operation only revokes the specified token. Synchronized users, other tokens, logon configurations, and the user synchronization switch are retained. To disable user synchronization, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/UpdateIdentityProviderSCIM">UpdateIdentityProviderSCIM</a>.</p>
     * 
     * @param request the request parameters of DeleteIdentityProviderSCIMCredential  DeleteIdentityProviderSCIMCredentialRequest
     * @return DeleteIdentityProviderSCIMCredentialResponse
     */
    @Override
    public CompletableFuture<DeleteIdentityProviderSCIMCredentialResponse> deleteIdentityProviderSCIMCredential(DeleteIdentityProviderSCIMCredentialRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteIdentityProviderSCIMCredential").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}/scim-provisioning/credentials/{credentialId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteIdentityProviderSCIMCredentialResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteIdentityProviderSCIMCredentialResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Deletes the image cache association in a workspace and checks agent references and instance usage before submission.</p>
     * <h3>Deletion conditions</h3>
     * <p>The deletion request is rejected if the cache is still referenced by an agent with the cache switch enabled, or if the cache is still in use by instances or being released. You can first query agentCount, canDelete, and deleteBlockReason by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetImageCache">GetImageCache</a>.</p>
     * <h3>Query results</h3>
     * <p>The imageId in the response corresponds to this request. The current implementation of deletionPending returns false. To confirm whether the cache is still visible, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetImageCache">GetImageCache</a> or <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/ListImageCaches">ListImageCaches</a>.
     * This operation deletes the cache association in the specified workspace. It does not delete the source ACR repository or the source image.</p>
     * 
     * @param request the request parameters of DeleteImageCache  DeleteImageCacheRequest
     * @return DeleteImageCacheResponse
     */
    @Override
    public CompletableFuture<DeleteImageCacheResponse> deleteImageCache(DeleteImageCacheRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteImageCache").setMethod(HttpMethod.DELETE).setPathRegex("/image-caches/{imageId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteImageCacheResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteImageCacheResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Asynchronously deletes a knowledge base. It first verifies the trusted tenant identity, workspace ownership, and knowledge base access permissions. If the resource is already in the DELETING or DELETED state, a repeated deletion request returns the current state without initiating the cleanup process again. After the deletion is accepted, GetKnowledgeBase returns that the resource does not exist, and ListKnowledgeBases no longer displays the resource. The system continues to clean up physical data in the background.</p>
     * 
     * @param request the request parameters of DeleteKnowledgeBase  DeleteKnowledgeBaseRequest
     * @return DeleteKnowledgeBaseResponse
     */
    @Override
    public CompletableFuture<DeleteKnowledgeBaseResponse> deleteKnowledgeBase(DeleteKnowledgeBaseRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteKnowledgeBase").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}/knowledge-bases/{knowledgeBaseId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteKnowledgeBaseResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteKnowledgeBaseResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Deletes a managed Harness agent in a specified workspace and asynchronously cleans up its platform-associated resources.</p>
     * <h3>Prerequisites</h3>
     * <p>The workspace must be writable. If the agent is still associated with a team, dissociate it from the team first.</p>
     * <h3>Deletion results</h3>
     * <p>A successful response indicates that the deletion request has been accepted, and the response summary is typically <code>status=Deleting</code>. If the agent is already being deleted, a subsequent request returns the current summary.
     * Query the deletion progress by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetManagedAgent">GetManagedAgent</a>. After the deletion is complete, a details query returns a resource not found error. Runtime resources are cleaned up in the background.</p>
     * 
     * @param request the request parameters of DeleteManagedAgent  DeleteManagedAgentRequest
     * @return DeleteManagedAgentResponse
     */
    @Override
    public CompletableFuture<DeleteManagedAgentResponse> deleteManagedAgent(DeleteManagedAgentRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteManagedAgent").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}/managed-agents/{agentId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteManagedAgentResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteManagedAgentResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Deletes a specified MCP service.
     * The deletion is an asynchronous process. After the process is complete, the MCP service is no longer returned.</p>
     * 
     * @param request the request parameters of DeleteMcp  DeleteMcpRequest
     * @return DeleteMcpResponse
     */
    @Override
    public CompletableFuture<DeleteMcpResponse> deleteMcp(DeleteMcpRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteMcp").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}/mcp-servers/{mcpServerId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteMcpResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteMcpResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Deletes a long-term memory based on the memory ID.</p>
     * 
     * @param request the request parameters of DeleteMemory  DeleteMemoryRequest
     * @return DeleteMemoryResponse
     */
    @Override
    public CompletableFuture<DeleteMemoryResponse> deleteMemory(DeleteMemoryRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteMemory").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}/memorystores/{memoryStoreName}/memories/{memoryId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteMemoryResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteMemoryResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Deletes a specified memory rule. Subsequent new content is no longer extracted by using this rule. Existing memories are retained. Repeated deletion of the same rule returns a success response.</p>
     * 
     * @param request the request parameters of DeleteMemoryRule  DeleteMemoryRuleRequest
     * @return DeleteMemoryRuleResponse
     */
    @Override
    public CompletableFuture<DeleteMemoryRuleResponse> deleteMemoryRule(DeleteMemoryRuleRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteMemoryRule").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}/memorystores/{memoryStoreName}/memory-rules/{ruleId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteMemoryRuleResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteMemoryRuleResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Deletes a session and its queryable event history within a specified association scope. If you write to the same association scope and session ID again, a new session is created. You cannot query the historical content of the deleted session. Extracted memories are retained after the session is deleted.</p>
     * 
     * @param request the request parameters of DeleteMemorySession  DeleteMemorySessionRequest
     * @return DeleteMemorySessionResponse
     */
    @Override
    public CompletableFuture<DeleteMemorySessionResponse> deleteMemorySession(DeleteMemorySessionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteMemorySession").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}/memorystores/{memoryStoreName}/memory-sessions/{sessionId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteMemorySessionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteMemorySessionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Asynchronously deletes a specified long-term memory store (MemoryStore) and all long-term memories within it.</p>
     * 
     * @param request the request parameters of DeleteMemoryStore  DeleteMemoryStoreRequest
     * @return DeleteMemoryStoreResponse
     */
    @Override
    public CompletableFuture<DeleteMemoryStoreResponse> deleteMemoryStore(DeleteMemoryStoreRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteMemoryStore").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}/memorystores/{memoryStoreName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteMemoryStoreResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteMemoryStoreResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Deletes a model in a specified workspace. Models that are in use cannot be deleted.</p>
     * 
     * @param request the request parameters of DeleteModel  DeleteModelRequest
     * @return DeleteModelResponse
     */
    @Override
    public CompletableFuture<DeleteModelResponse> deleteModel(DeleteModelRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteModel").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}/models/{modelId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteModelResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteModelResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Submits an asynchronous deletion task for a specified model connection. The connection cannot be deleted if associated models or runtime references exist.</p>
     * 
     * @param request the request parameters of DeleteModelConnection  DeleteModelConnectionRequest
     * @return DeleteModelConnectionResponse
     */
    @Override
    public CompletableFuture<DeleteModelConnectionResponse> deleteModelConnection(DeleteModelConnectionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteModelConnection").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}/model-connections/{connectionId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteModelConnectionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteModelConnectionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Deletes an access rule in a workspace and revokes the configuration of the rule. Repeated deletions still return a success response.</p>
     * 
     * @param request the request parameters of DeletePermissionRule  DeletePermissionRuleRequest
     * @return DeletePermissionRuleResponse
     */
    @Override
    public CompletableFuture<DeletePermissionRuleResponse> deletePermissionRule(DeletePermissionRuleRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeletePermissionRule").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}/permission-rules/{permissionRuleId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeletePermissionRuleResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeletePermissionRuleResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Deletes a skill and its related version data from the specified workspace.
     * This operation is irreversible.</p>
     * 
     * @param request the request parameters of DeleteSkill  DeleteSkillRequest
     * @return DeleteSkillResponse
     */
    @Override
    public CompletableFuture<DeleteSkillResponse> deleteSkill(DeleteSkillRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteSkill").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}/skills/{skillName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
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
     * <p>Deletes the draft of a skill that is being edited in normal version mode.
     * In <code>HEAD</code> mode, a persistent draft is used, and draft deletion is not supported. To modify the content, continue editing the draft. To remove the entire skill, use <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/DeleteSkill">DeleteSkill</a>.</p>
     * 
     * @param request the request parameters of DeleteSkillDraft  DeleteSkillDraftRequest
     * @return DeleteSkillDraftResponse
     */
    @Override
    public CompletableFuture<DeleteSkillDraftResponse> deleteSkillDraft(DeleteSkillDraftRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteSkillDraft").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}/skills/{skillName}/draft").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteSkillDraftResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteSkillDraftResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Deletes a team in a specified workspace.</p>
     * 
     * @param request the request parameters of DeleteTeam  DeleteTeamRequest
     * @return DeleteTeamResponse
     */
    @Override
    public CompletableFuture<DeleteTeamResponse> deleteTeam(DeleteTeamRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteTeam").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}/teams/{teamId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteTeamResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteTeamResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Deletes a user from a specified workspace.</p>
     * 
     * @param request the request parameters of DeleteUser  DeleteUserRequest
     * @return DeleteUserResponse
     */
    @Override
    public CompletableFuture<DeleteUserResponse> deleteUser(DeleteUserRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteUser").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}/users/{agentCoreUserId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteUserResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteUserResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Deletes a workspace that is no longer in use and ends the management lifecycle of the workspace.
     * Repeated requests to delete the same workspace in the <code>Deleting</code> or <code>Deleted</code> state are processed idempotently.</p>
     * 
     * @param request the request parameters of DeleteWorkspace  DeleteWorkspaceRequest
     * @return DeleteWorkspaceResponse
     */
    @Override
    public CompletableFuture<DeleteWorkspaceResponse> deleteWorkspace(DeleteWorkspaceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteWorkspace").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteWorkspaceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteWorkspaceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Before deletion, the system rechecks running versions, submitted versions that still depend on the configuration, in-flight deployments, release operations, or cache replication tasks. If dependencies exist, corresponding conflicts are returned. Upon success, only the configuration of the current workspace is removed.</p>
     * 
     * @param request the request parameters of DeleteWorkspaceCrossAccountAcrConfig  DeleteWorkspaceCrossAccountAcrConfigRequest
     * @return DeleteWorkspaceCrossAccountAcrConfigResponse
     */
    @Override
    public CompletableFuture<DeleteWorkspaceCrossAccountAcrConfigResponse> deleteWorkspaceCrossAccountAcrConfig(DeleteWorkspaceCrossAccountAcrConfigRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteWorkspaceCrossAccountAcrConfig").setMethod(HttpMethod.DELETE).setPathRegex("/workspaces/{workspaceId}/cross-account-acr-configs/{instanceId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteWorkspaceCrossAccountAcrConfigResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteWorkspaceCrossAccountAcrConfigResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Disables the QoderCLI connector in a workspace.</p>
     * 
     * @param request the request parameters of DisableConnector  DisableConnectorRequest
     * @return DisableConnectorResponse
     */
    @Override
    public CompletableFuture<DisableConnectorResponse> disableConnector(DisableConnectorRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DisableConnector").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/connectors/{connectorName}/actions/disable").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DisableConnectorResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DisableConnectorResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the OSS presigned download URL for a specified agent template to download the agent template ZIP package.</p>
     * 
     * @param request the request parameters of DownloadAgentSpecViaOss  DownloadAgentSpecViaOssRequest
     * @return DownloadAgentSpecViaOssResponse
     */
    @Override
    public CompletableFuture<DownloadAgentSpecViaOssResponse> downloadAgentSpecViaOss(DownloadAgentSpecViaOssRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DownloadAgentSpecViaOss").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/agent-specs/{agentSpecName}/actions/download-via-oss").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DownloadAgentSpecViaOssResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DownloadAgentSpecViaOssResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Reads and unseals the original file by using the customer key bound to the knowledge base. Verifies the current authorization and original file version before returning the file.</p>
     * 
     * @param request the request parameters of DownloadProtectedOriginal  DownloadProtectedOriginalRequest
     * @return DownloadProtectedOriginalResponse
     */
    @Override
    public CompletableFuture<DownloadProtectedOriginalResponse> downloadProtectedOriginal(DownloadProtectedOriginalRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DownloadProtectedOriginal").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/knowledge-bases/{knowledgeBaseId}/assets/{assetId}/original/content").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DownloadProtectedOriginalResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DownloadProtectedOriginalResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Re-verifies the authorization of the original file on each read. After concatenating the parts in sequence, verifies the SHA-256 hash of the complete file.</p>
     * 
     * @param request the request parameters of DownloadProtectedOriginalPart  DownloadProtectedOriginalPartRequest
     * @return DownloadProtectedOriginalPartResponse
     */
    @Override
    public CompletableFuture<DownloadProtectedOriginalPartResponse> downloadProtectedOriginalPart(DownloadProtectedOriginalPartRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DownloadProtectedOriginalPart").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/knowledge-bases/{knowledgeBaseId}/assets/{assetId}/original/parts/{partNumber}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DownloadProtectedOriginalPartResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DownloadProtectedOriginalPartResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the OSS pre-signed download URL for a specified skill version to download the corresponding skill ZIP package.</p>
     * 
     * @param request the request parameters of DownloadSkillVersionViaOss  DownloadSkillVersionViaOssRequest
     * @return DownloadSkillVersionViaOssResponse
     */
    @Override
    public CompletableFuture<DownloadSkillVersionViaOssResponse> downloadSkillVersionViaOss(DownloadSkillVersionViaOssRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DownloadSkillVersionViaOss").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/skills/{skillName}/versions/{skillVersion}/actions/download-via-oss").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DownloadSkillVersionViaOssResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DownloadSkillVersionViaOssResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Enables the QoderCLI connector in a workspace. Before enabling the connector, verify the credentials by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/VerifyConnector">VerifyConnector</a>.</p>
     * 
     * @param request the request parameters of EnableConnector  EnableConnectorRequest
     * @return EnableConnectorResponse
     */
    @Override
    public CompletableFuture<EnableConnectorResponse> enableConnector(EnableConnectorRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("EnableConnector").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/connectors/{connectorName}/actions/enable").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(EnableConnectorResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<EnableConnectorResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Uses the <code>clientToken</code> from a create or update request to retrieve a custom image preparation task. This allows you to continue querying the processing progress if the request response is lost.</p>
     * <h3>Search scope</h3>
     * <p>Pass the <code>clientToken</code> used when submitting <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/CreateCustomAgent">CreateCustomAgent</a> or <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/UpdateCustomAgent">UpdateCustomAgent</a> as a query parameter, and use the original workspace.
     * The preparation task can be retrieved only if the submission result includes <code>imagePreparation</code>. If no corresponding preparation task exists, a resource not found error is returned.</p>
     * <h3>Query phases</h3>
     * <table>
     * <thead>
     * <tr>
     * <th><code>phase</code></th>
     * <th>Description</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>QUEUED</code>, <code>CHECKING</code></td>
     * <td>Queued or checking the source.</td>
     * </tr>
     * <tr>
     * <td><code>COPYING</code></td>
     * <td>Copying the image.</td>
     * </tr>
     * <tr>
     * <td><code>STARTING</code></td>
     * <td>Starting the target version.</td>
     * </tr>
     * <tr>
     * <td><code>HEALTH_CHECKING</code></td>
     * <td>Waiting for the target version instances to be ready.</td>
     * </tr>
     * <tr>
     * <td><code>SUCCEEDED</code></td>
     * <td>The target version deployment succeeded.</td>
     * </tr>
     * <tr>
     * <td><code>FAILED</code></td>
     * <td>The preparation or deployment failed. Check <code>failedPhase</code> and <code>error</code>.</td>
     * </tr>
     * <tr>
     * <td><code>CANCELLED</code></td>
     * <td>The target version was replaced by a subsequent configuration or canceled.</td>
     * </tr>
     * <tr>
     * <td>After you find the task, you can use preparationId to call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetCustomAgentImagePreparation">GetCustomAgentImagePreparation</a> to continuously query the task status.</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of FindCustomAgentImagePreparation  FindCustomAgentImagePreparationRequest
     * @return FindCustomAgentImagePreparationResponse
     */
    @Override
    public CompletableFuture<FindCustomAgentImagePreparationResponse> findCustomAgentImagePreparation(FindCustomAgentImagePreparationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("FindCustomAgentImagePreparation").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/custom-image-preparations").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(FindCustomAgentImagePreparationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<FindCustomAgentImagePreparationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Forcibly publishes the specified skill version by bypassing the standard review process.</p>
     * 
     * @param request the request parameters of ForcePublishSkillVersion  ForcePublishSkillVersionRequest
     * @return ForcePublishSkillVersionResponse
     */
    @Override
    public CompletableFuture<ForcePublishSkillVersionResponse> forcePublishSkillVersion(ForcePublishSkillVersionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ForcePublishSkillVersion").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/skills/{skillName}/versions/{skillVersion}/actions/force-publish").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ForcePublishSkillVersionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ForcePublishSkillVersionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the configuration of an access application in a workspace to view the application integration information and user source settings.
     * The query result does not include the plaintext of the application secret. The secret is returned only when the application is created.</p>
     * 
     * @param request the request parameters of GetAccessApplication  GetAccessApplicationRequest
     * @return GetAccessApplicationResponse
     */
    @Override
    public CompletableFuture<GetAccessApplicationResponse> getAccessApplication(GetAccessApplicationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAccessApplication").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/access-applications/{applicationId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAccessApplicationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAccessApplicationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the download URL of the currently saved code package for a custom code or image agent. You can use the URL to download, inspect, or reuse the fixed code package.</p>
     * <h3>Download scope</h3>
     * <p>Locates the fixed code package referenced by the currently saved configuration by using <code>workspaceId</code> and <code>agentId</code>. This applies to code packages uploaded from a local machine or imported from OSS. Arbitrary bucket names, object keys, or historical version parameters are not accepted.
     * The current configuration must be deployed as a code package and the fixed package must be available. You do not need to wait for the running instance to be ready. An error is returned if the object has been changed, is missing, or is unreadable.</p>
     * <h3>Use the response</h3>
     * <p>Use <code>downloadUrl</code> to download the file. The <code>fileName</code>, <code>fileSize</code>, <code>format</code>, <code>etag</code>, and <code>crc64</code> fields describe the corresponding fixed package. The <code>fileSize</code> is measured in bytes. The <code>resourceVersionId</code> identifies the saved configuration version that corresponds to this download.
     * The URL is valid for up to 10 minutes and does not exceed the validity period of the underlying credentials. The exact expiration time is specified by <code>expiresAt</code>. Retrieve a new URL after the current one expires.</p>
     * 
     * @param request the request parameters of GetAgentCodePackageDownloadUrl  GetAgentCodePackageDownloadUrlRequest
     * @return GetAgentCodePackageDownloadUrlResponse
     */
    @Override
    public CompletableFuture<GetAgentCodePackageDownloadUrlResponse> getAgentCodePackageDownloadUrl(GetAgentCodePackageDownloadUrlRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAgentCodePackageDownloadUrl").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/custom-agents/{agentId}/code-package/download-url").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAgentCodePackageDownloadUrlResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAgentCodePackageDownloadUrlResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Generates an authorization link for the workspace resource role to read the code package source bucket, which is used to complete authorization before deploying an existing OSS code package.</p>
     * <h3>Authorization steps</h3>
     * <p><strong>Step 1:</strong> Provide the <code>ossBucketName</code> to obtain the <code>authorizeUrl</code> for the current workspace resource role.
     * <strong>Step 2:</strong> Open the returned URL and confirm the authorization.
     * <strong>Step 3:</strong> Call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/VerifyAgentCodePackageOssRamAuthorization">VerifyAgentCodePackageOssRamAuthorization</a> to query the policy binding status. To verify a specific code package object, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/ValidateAgentCodePackageFromOss">ValidateAgentCodePackageFromOss</a>.</p>
     * <h3>Authorization scope</h3>
     * <p>The role is selected by the server and cannot be overridden by the caller. This authorization reuses the <code>OSSObjectRestoreCustom</code> template, which includes permissions such as reading, writing, and deleting objects, and is not a read-only authorization. Existing authorizations for the same role and bucket can be reused.
     * Obtaining the URL itself does not complete the authorization, transfer the code package, or modify the default OSS binding of the workspace.</p>
     * 
     * @param request the request parameters of GetAgentCodePackageOssRamAuthorizeUrl  GetAgentCodePackageOssRamAuthorizeUrlRequest
     * @return GetAgentCodePackageOssRamAuthorizeUrlResponse
     */
    @Override
    public CompletableFuture<GetAgentCodePackageOssRamAuthorizeUrlResponse> getAgentCodePackageOssRamAuthorizeUrl(GetAgentCodePackageOssRamAuthorizeUrlRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAgentCodePackageOssRamAuthorizeUrl").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/agent-code-packages/oss/authorize").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAgentCodePackageOssRamAuthorizeUrlResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAgentCodePackageOssRamAuthorizeUrlResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Obtains a time-limited direct upload URL and upload requirements for a local code package. After the upload is complete, use the returned sourceUri to submit the agent deployment.</p>
     * <h3>Request conditions</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Requirement</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>fileName</td>
     * <td>The name of the ZIP or TAR.GZ file without folders. Maximum length: 255 characters.</td>
     * </tr>
     * <tr>
     * <td>format</td>
     * <td>zip or tar.gz. Must match the file name extension.</td>
     * </tr>
     * <tr>
     * <td>fileSize</td>
     * <td>The size of the compressed package in bytes. Valid values: 1 to 500000000.</td>
     * </tr>
     * </tbody></table>
     * <h3>Upload and deployment</h3>
     * <p><strong>Step 1:</strong> Use the uploadMethod, uploadUrl, and headers from the response to upload the file directly. This operation only generates the URL and does not upload the file content.
     * <strong>Step 2:</strong> After the upload is complete, specify the sourceUri in the artifact.code.sourceUri parameter of <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/CreateCustomAgent">CreateCustomAgent</a> or <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/UpdateCustomAgent">UpdateCustomAgent</a>, and provide the languageRuntime, entrypoint, and service port.
     * <strong>Step 3:</strong> During creation or update, the actual object and its size are verified again. The configuration is saved after the object is transferred to a fixed replica.
     * The upload URL is valid for up to 10 minutes and does not exceed the expiration time of the underlying temporary credentials. The exact expiration time is subject to expiresAt. If the URL expires, obtain a new one and use the original link and request headers from the response.</p>
     * 
     * @param request the request parameters of GetAgentCodePackageUploadUrl  GetAgentCodePackageUploadUrlRequest
     * @return GetAgentCodePackageUploadUrlResponse
     */
    @Override
    public CompletableFuture<GetAgentCodePackageUploadUrlResponse> getAgentCodePackageUploadUrl(GetAgentCodePackageUploadUrlRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAgentCodePackageUploadUrl").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/agent-code-packages/upload-url").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAgentCodePackageUploadUrlResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAgentCodePackageUploadUrlResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Returns the text of the specified file and indicates whether the content is truncated.</p>
     * 
     * @param request the request parameters of GetAgentFilePreview  GetAgentFilePreviewRequest
     * @return GetAgentFilePreviewResponse
     */
    @Override
    public CompletableFuture<GetAgentFilePreviewResponse> getAgentFilePreview(GetAgentFilePreviewRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAgentFilePreview").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/agents/{agentId}/file-space/preview").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAgentFilePreviewResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAgentFilePreviewResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Returns the upload progress, archive download URL, or itemized deletion results based on the task type.</p>
     * 
     * @param request the request parameters of GetAgentFileTask  GetAgentFileTaskRequest
     * @return GetAgentFileTaskResponse
     */
    @Override
    public CompletableFuture<GetAgentFileTaskResponse> getAgentFileTask(GetAgentFileTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAgentFileTask").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/agents/{agentId}/file-space/tasks/{taskId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAgentFileTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAgentFileTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the latest capacity snapshot, reserved bytes, and currently allowed operations.</p>
     * 
     * @param request the request parameters of GetAgentFileUsage  GetAgentFileUsageRequest
     * @return GetAgentFileUsageResponse
     */
    @Override
    public CompletableFuture<GetAgentFileUsageResponse> getAgentFileUsage(GetAgentFileUsageRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAgentFileUsage").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/agents/{agentId}/file-space/usage").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAgentFileUsageResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAgentFileUsageResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the details of a specified agent IM channel.</p>
     * 
     * @param request the request parameters of GetAgentIMChannel  GetAgentIMChannelRequest
     * @return GetAgentIMChannelResponse
     */
    @Override
    public CompletableFuture<GetAgentIMChannelResponse> getAgentIMChannel(GetAgentIMChannelRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAgentIMChannel").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/agents/{agentId}/im-channels/{imChannelId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAgentIMChannelResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAgentIMChannelResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the basic information, version status, and summaries of all versions of an agent template (AgentSpec) for viewing the template and selecting a version.</p>
     * 
     * @param request the request parameters of GetAgentSpec  GetAgentSpecRequest
     * @return GetAgentSpecResponse
     */
    @Override
    public CompletableFuture<GetAgentSpecResponse> getAgentSpec(GetAgentSpecRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAgentSpec").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/agent-specs/{agentSpecName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAgentSpecResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAgentSpecResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the upload URL for an agent template (AgentSpec) ZIP package to import the template from a local file.
     * Files are transferred through Object Storage Service (OSS). First, upload the file by using the returned URL, and then call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/UploadAgentSpecViaOss">UploadAgentSpecViaOss</a> to complete the import.</p>
     * 
     * @param request the request parameters of GetAgentSpecImportFileUrl  GetAgentSpecImportFileUrlRequest
     * @return GetAgentSpecImportFileUrlResponse
     */
    @Override
    public CompletableFuture<GetAgentSpecImportFileUrlResponse> getAgentSpecImportFileUrl(GetAgentSpecImportFileUrlRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAgentSpecImportFileUrl").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/agent-spec-actions/get-import-file-url").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAgentSpecImportFileUrlResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAgentSpecImportFileUrlResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the full content of the latest version of an agent template (AgentSpec) for viewing or editing the latest version.</p>
     * 
     * @param request the request parameters of GetAgentSpecLatest  GetAgentSpecLatestRequest
     * @return GetAgentSpecLatestResponse
     */
    @Override
    public CompletableFuture<GetAgentSpecLatestResponse> getAgentSpecLatest(GetAgentSpecLatestRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAgentSpecLatest").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/agent-specs/{agentSpecName}/latest").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAgentSpecLatestResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAgentSpecLatestResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the complete content of a specified agent template version, including the manifest content, resource files, and metadata.</p>
     * 
     * @param request the request parameters of GetAgentSpecVersion  GetAgentSpecVersionRequest
     * @return GetAgentSpecVersionResponse
     */
    @Override
    public CompletableFuture<GetAgentSpecVersionResponse> getAgentSpecVersion(GetAgentSpecVersionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAgentSpecVersion").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/agent-specs/{agentSpecName}/versions/{agentSpecVersion}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAgentSpecVersionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAgentSpecVersionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the details of a saved fixed version for a specified managed or custom agent. The configuration field returns the agent configuration at the time the version was saved.</p>
     * 
     * @param request the request parameters of GetAgentVersion  GetAgentVersionRequest
     * @return GetAgentVersionResponse
     */
    @Override
    public CompletableFuture<GetAgentVersionResponse> getAgentVersion(GetAgentVersionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAgentVersion").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/agents/{agentId}/versions/{agentVersion}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAgentVersionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAgentVersionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the asset management properties and current processing status. Poll the status parameter of this operation until it returns COMPLETED or FAILED for upload, rebuild, and chunk content editing operations. Refer to lastError for failure causes. The publishedResultAvailable parameter indicates whether the published result is still available. This operation does not accept a clientToken and does not return receipts for chunk updates or historical modifications. A resource not found error is returned after a deletion request is accepted.</p>
     * 
     * @param request the request parameters of GetAsset  GetAssetRequest
     * @return GetAssetResponse
     */
    @Override
    public CompletableFuture<GetAssetResponse> getAsset(GetAssetRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAsset").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/knowledge-bases/{knowledgeBaseId}/assets/{assetId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAssetResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAssetResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the download URL for the original file of a published asset. The URL is valid for up to 15 minutes, and each download connection is limited to 1 MB/s. Returns a status conflict before the initial publication. The published original file remains downloadable during re-chunking or editing.</p>
     * 
     * @param request the request parameters of GetAssetDownloadUrl  GetAssetDownloadUrlRequest
     * @return GetAssetDownloadUrlResponse
     */
    @Override
    public CompletableFuture<GetAssetDownloadUrlResponse> getAssetDownloadUrl(GetAssetDownloadUrlRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetAssetDownloadUrl").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/knowledge-bases/{knowledgeBaseId}/assets/{assetId}/download-url").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAssetDownloadUrlResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAssetDownloadUrlResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries a published chunk by asset ID and 1-based chunk sequence number.</p>
     * 
     * @param request the request parameters of GetChunk  GetChunkRequest
     * @return GetChunkResponse
     */
    @Override
    public CompletableFuture<GetChunkResponse> getChunk(GetChunkRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetChunk").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/knowledge-bases/{knowledgeBaseId}/assets/{assetId}/chunks/{chunkSeq}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetChunkResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetChunkResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Procedure</h2>
     * <ol>
     * <li>Obtain the <code>mediaToken</code> of the target chunk from <code>data.chunks[]</code> in <code>SearchKnowledgeBase</code>, <code>data</code> in <code>GetChunk</code>, or <code>items[]</code> in <code>ListChunks</code>. This token is not returned for text chunks.</li>
     * <li>Call this operation in the original workspace and knowledge base, and pass <code>mediaToken</code> as a query parameter. If <code>mediaVariant</code> is omitted, image chunks return images, and audio and video chunks return their corresponding clips. To obtain a representative frame image of a video clip, set <code>mediaVariant</code> to <code>FRAME</code>.</li>
     * <li>Send an HTTPS GET request to <code>data.mediaUrl</code> to download the media before the time specified by <code>data.expiresAt</code>. To download the original asset, call <code>GetAssetDownloadUrl</code>.</li>
     * </ol>
     * <h2>Permissions and validity period</h2>
     * <ul>
     * <li>Both Alibaba Cloud accounts and RAM users can call this operation. RAM users must have the <code>agentcore:GetChunkMediaUrl</code> permission on the target knowledge base. If you only have search permissions, you can set <code>mediaReturnMode=URL</code> when calling <code>SearchKnowledgeBase</code> to directly obtain the download URLs of media in the search results.</li>
     * <li>A <code>mediaToken</code> is valid for 15 minutes from the time it is signed. The download URL has an independent timer starting from its generation and is valid for up to 15 minutes, subject to <code>data.expiresAt</code>.</li>
     * <li>After a new version is released, tokens of the old version become invalid. If an asset or chunk is disabled or deleted, you can no longer obtain its download URL, although previously issued URLs may remain available until they expire. Do not log tokens, full request URLs, or download URLs.</li>
     * </ul>
     * <h2>FAQ</h2>
     * <ul>
     * <li><code>400 InvalidParameter</code> indicates an invalid parameter. Check whether <code>mediaToken</code> is empty or exceeds 512 characters, whether query parameters are duplicated, and the value and case of <code>mediaVariant</code>.</li>
     * <li><code>403 Forbidden.AccessDenied</code> or <code>403 NoPermission</code> indicates that the system will deny access. Check whether the caller has the permission to invoke the <code>agentcore:GetChunkMediaUrl</code> operation on the target knowledge base.</li>
     * <li>If you receive <code>404 Resource.NotFound</code>, verify the workspace and knowledge base, re-query published and enabled chunks, and use a new token. If the request failed only when <code>FRAME</code> is requested, confirm that the video has a representative frame, or use <code>CLIP</code> to obtain the video clip.</li>
     * </ul>
     * 
     * @param request the request parameters of GetChunkMediaUrl  GetChunkMediaUrlRequest
     * @return GetChunkMediaUrlResponse
     */
    @Override
    public CompletableFuture<GetChunkMediaUrlResponse> getChunkMediaUrl(GetChunkMediaUrlRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetChunkMediaUrl").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/knowledge-bases/{knowledgeBaseId}/chunks/media-url").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetChunkMediaUrlResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetChunkMediaUrlResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the details of a specified credential and returns the list of agents bound to the credential.</p>
     * <h3>Response content</h3>
     * <p>Queries the credential type, description, scope of application, and binding information. The <code>apiKey</code> and <code>mcpHeader</code> types are supported.</p>
     * <ul>
     * <li><code>apiKey</code>: The key value is returned in a masked format.</li>
     * <li><code>mcpHeader</code>: The configured header name is returned, but the header value is not returned. The <code>resourceType</code> of the applicable resource is <code>mcpServer</code>.
     * To modify the configuration, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/UpdateCredential">UpdateCredential</a>.</li>
     * </ul>
     * 
     * @param request the request parameters of GetCredential  GetCredentialRequest
     * @return GetCredentialResponse
     */
    @Override
    public CompletableFuture<GetCredentialResponse> getCredential(GetCredentialRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetCredential").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/credentials/{credentialId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetCredentialResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetCredentialResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the configuration, artifacts, and running status of a custom code or image agent to confirm the processing and activation results of creation or update operations.</p>
     * <h3>Query configuration processing results</h3>
     * <p>After a creation or update, you can poll this operation. The returned configuration belongs to the latest submitted version and may not yet be in effect.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Description</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>latestSpecVersion</code></td>
     * <td>The latest expected configuration version.</td>
     * </tr>
     * <tr>
     * <td><code>effectiveSpecVersion</code></td>
     * <td>The currently effective configuration version.</td>
     * </tr>
     * <tr>
     * <td><code>latestVersionStatus</code></td>
     * <td>The processing status of the latest expected version.</td>
     * </tr>
     * <tr>
     * <td><code>latestExecutionError</code></td>
     * <td>The reason why the latest version is waiting for a retry or has failed, and whether it will be automatically retried.</td>
     * </tr>
     * <tr>
     * <td><code>status</code></td>
     * <td>The overall status of the agent.</td>
     * </tr>
     * <tr>
     * <td><code>sandboxPhaseCounts</code></td>
     * <td>The snapshot of the number of running instances in each phase.</td>
     * </tr>
     * <tr>
     * <td><code>pending</code>, <code>processing</code>, and <code>waiting_retry</code> indicate that processing is continuing. <code>succeeded</code> indicates that the configuration has been successfully processed. If the status is <code>failed</code>, troubleshoot the issue by referring to <code>latestExecutionError</code>. Instance status and configuration processing status are queried separately.</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Code packages and images</h3>
     * <p>In code package mode, <code>artifact.code.sourceUri</code> is the saved fixed package URL, and <code>codePackageInfo</code> provides the package information. To download the current fixed package, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetAgentCodePackageDownloadUrl">GetAgentCodePackageDownloadUrl</a>.
     * In image mode, <code>customImage</code> is the most recently saved custom source, and <code>currentImage</code> is the image source of the effective version. The two may differ. You can use <code>imagePreparation.preparationId</code> to call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetCustomAgentImagePreparation">GetCustomAgentImagePreparation</a> to query the preparation and deployment phases of the custom image. <code>imageCachePreparation.statusAtAcceptance</code> only indicates the cache status at the time of acceptance.
     * The response does not return the image repository password. When you query an agent that does not exist, has been deleted, or does not belong to the specified workspace, a resource not found error is returned.</p>
     * 
     * @param request the request parameters of GetCustomAgent  GetCustomAgentRequest
     * @return GetCustomAgentResponse
     */
    @Override
    public CompletableFuture<GetCustomAgentResponse> getCustomAgent(GetCustomAgentRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetCustomAgent").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/custom-agents/{agentId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetCustomAgentResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetCustomAgentResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the processing progress of image checking, copying, and starting by preparation task ID to track the results of the current custom image submission.</p>
     * <h3>Obtain the task identifier</h3>
     * <p>Pass the value of imagePreparation.preparationId from the response of creating or updating a custom code or image agent as is for preparationId. It identifies the task of the current submission, not the running instance ID.</p>
     * <h3>Determine completion</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>phase</th>
     * <th>Meaning</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>QUEUED, CHECKING</td>
     * <td>Queued or checking the source.</td>
     * </tr>
     * <tr>
     * <td>COPYING</td>
     * <td>Copying the image.</td>
     * </tr>
     * <tr>
     * <td>STARTING</td>
     * <td>Starting the target version.</td>
     * </tr>
     * <tr>
     * <td>HEALTH_CHECKING</td>
     * <td>Waiting for the target version instance to be ready.</td>
     * </tr>
     * <tr>
     * <td>SUCCEEDED</td>
     * <td>The target version is deployed successfully in this submission.</td>
     * </tr>
     * <tr>
     * <td>FAILED</td>
     * <td>The preparation or deployment failed in this submission. Check failedPhase and error.</td>
     * </tr>
     * <tr>
     * <td>CANCELLED</td>
     * <td>The target version in this submission has been replaced by a subsequent configuration or canceled.</td>
     * </tr>
     * <tr>
     * <td>The query only reads the status and does not recreate the copy task. SUCCEEDED applies to the target version in this submission. Seeing only old instances running does not indicate that the current submission is complete. If the configuration version is replaced by a subsequent submission, the current task may return CANCELLED.</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>If the create or update response is lost, you can call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/FindCustomAgentImagePreparation">FindCustomAgentImagePreparation</a> with the clientToken used at that time to retrieve the preparation task.</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of GetCustomAgentImagePreparation  GetCustomAgentImagePreparationRequest
     * @return GetCustomAgentImagePreparationResponse
     */
    @Override
    public CompletableFuture<GetCustomAgentImagePreparationResponse> getCustomAgentImagePreparation(GetCustomAgentImagePreparationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetCustomAgentImagePreparation").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/custom-image-preparations/{preparationId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetCustomAgentImagePreparationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetCustomAgentImagePreparationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the platform configuration, version processing status, and external runtime status of a managed agent to verify onboarding and configuration effectiveness.</p>
     * <h3>Configuration processing and runtime status</h3>
     * <p><code>latestSpecVersion</code> and <code>latestVersionStatus</code> indicate the latest submitted configuration and its processing status. <code>status</code> represents the platform resource status, and <code>externalAgentStatus</code> represents the external runtime status. A successfully accepted configuration does not indicate that the external process is connected.
     * <code>modelSource=PLATFORM</code> indicates that the returned model configuration is used. <code>RUNTIME</code> indicates that the model is managed by the external environment. <code>configuredSkills</code> indicates explicit skill configurations, and <code>skills</code> represents the aggregated skill information.</p>
     * <h3>External onboarding</h3>
     * <p>After the configuration takes effect, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetExternalAgentBootstrapOptions">GetExternalAgentBootstrapOptions</a> to query available networks, and then call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/CreateExternalAgentBootstrapToken">CreateExternalAgentBootstrapToken</a> to obtain onboarding information. If the agent does not exist, has been deleted, or does not belong to the workspace, a resource not found error is returned.</p>
     * 
     * @param request the request parameters of GetExternalAgent  GetExternalAgentRequest
     * @return GetExternalAgentResponse
     */
    @Override
    public CompletableFuture<GetExternalAgentResponse> getExternalAgent(GetExternalAgentRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetExternalAgent").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/external-agents/{agentId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetExternalAgentResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetExternalAgentResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the available public and internal network access methods for a managed agent to select the network for subsequent connections.</p>
     * <h3>Prerequisites</h3>
     * <p>The managed agent must be in the running state, and the latest desired configuration must have taken effect. If the configuration is still being created, updated, or has not fully taken effect, query the status first by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetExternalAgent">GetExternalAgent</a>.</p>
     * <h3>Select an access network</h3>
     * <p>In the response, the networkType in networkOptions is INTRANET or INTERNET, and available indicates whether the corresponding access endpoint is available. Select a network where available is true and call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/CreateExternalAgentBootstrapToken">CreateExternalAgentBootstrapToken</a> to obtain the corresponding access information.</p>
     * 
     * @param request the request parameters of GetExternalAgentBootstrapOptions  GetExternalAgentBootstrapOptionsRequest
     * @return GetExternalAgentBootstrapOptionsResponse
     */
    @Override
    public CompletableFuture<GetExternalAgentBootstrapOptionsResponse> getExternalAgentBootstrapOptions(GetExternalAgentBootstrapOptionsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetExternalAgentBootstrapOptions").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/external-agents/{agentId}/bootstrap/options").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetExternalAgentBootstrapOptionsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetExternalAgentBootstrapOptionsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the enterprise identity providers bound to a workspace. You can use this operation to view the access configuration, logon and user synchronization switches, and configuration processing progress.
     * For a custom identity provider (<code>CustomSSO</code>), this operation also retrieves the saved SAML logon configuration for viewing or modifying enterprise single sign-on (SSO) settings.</p>
     * <h3>Understand the query results</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Information</th>
     * <th>Purpose</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>identityProviderType</code></td>
     * <td>The currently connected identity provider: DingTalk, Lark, or a custom identity provider.</td>
     * </tr>
     * <tr>
     * <td><code>loginEnabled</code></td>
     * <td>Indicates whether enterprise account logon is enabled.</td>
     * </tr>
     * <tr>
     * <td><code>saml</code></td>
     * <td>The saved SAML configuration of the enterprise identity system, which is used to backfill when you edit the configuration.</td>
     * </tr>
     * <tr>
     * <td><code>configuration</code></td>
     * <td>The actual SAML configuration read from the identity service, which is used to verify whether the logon configuration has taken effect.</td>
     * </tr>
     * <tr>
     * <td><code>status</code></td>
     * <td>The processing progress of the identity provider attachment or logon configuration.</td>
     * </tr>
     * <tr>
     * <td>When <code>CustomSSO</code> returns <code>WAITING_CONFIGURATION</code>, the user pool is ready and the SAML logon configuration is pending. You can call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetIdentityProviderServiceProvider">GetIdentityProviderServiceProvider</a> to obtain the access information of AgentCore and continue configuring enterprise single sign-on.</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>After you save the logon configuration, you can query <code>status</code> to track the processing progress. <code>READY</code> indicates that the configuration is processed. To check whether logon is enabled, you must also verify <code>loginEnabled</code> and <code>configuration</code>.</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Query the user synchronization status</h3>
     * <p>SAML logon and SCIM user synchronization are configured separately. SCIM is used to provision users from the enterprise identity system to the user pool in advance. You can query the receiver configuration and synchronization task results by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetIdentityProviderSCIM">GetIdentityProviderSCIM</a>.</p>
     * 
     * @param request the request parameters of GetIdentityProvider  GetIdentityProviderRequest
     * @return GetIdentityProviderResponse
     */
    @Override
    public CompletableFuture<GetIdentityProviderResponse> getIdentityProvider(GetIdentityProviderRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetIdentityProvider").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/identity-providers/{identityProviderType}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetIdentityProviderResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetIdentityProviderResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the access configuration and processing progress of SCIM user synchronization to determine whether the receiving end is ready, whether AgentCore user synchronization is enabled, and whether the most recent synchronization operation is completed.
     * SCIM is a user provisioning protocol. The enterprise identity system sends user information to the user pool through the receiving URL and access token. After AgentCore user synchronization is enabled, users in the user pool are imported into the workspace.</p>
     * <h3>How to interpret query results</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Business meaning</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>configuration</code></td>
     * <td>The actual status and accept URL of the SCIM accept endpoint.</td>
     * </tr>
     * <tr>
     * <td><code>syncEnabled</code></td>
     * <td>The expected switch for AgentCore user synchronization.</td>
     * </tr>
     * <tr>
     * <td><code>operationStatus</code></td>
     * <td>The execution result of the most recent operation to enable or disable synchronization. An empty string &quot;&quot; is returned if no historical tasks exist.</td>
     * </tr>
     * <tr>
     * <td><code>status</code></td>
     * <td>The SCIM accessed state derived from the accept endpoint configuration, credentials, and operation results.</td>
     * </tr>
     * </tbody></table>
     * <h3>Proceed based on the status</h3>
     * <table>
     * <thead>
     * <tr>
     * <th><code>status</code></th>
     * <th>Current stage</th>
     * <th>Next step</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>UNCONFIGURED</code></td>
     * <td>The receiving end is not ready.</td>
     * <td>Call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/PrepareIdentityProviderSCIM">PrepareIdentityProviderSCIM</a> to prepare for access.</td>
     * </tr>
     * <tr>
     * <td><code>WAITING_CONFIGURATION</code></td>
     * <td>The URL and valid credentials are available. Waiting for the enterprise-side configuration to be completed and synchronization to be enabled.</td>
     * <td>Configure the URL and token in the enterprise identity system, and then call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/UpdateIdentityProviderSCIM">UpdateIdentityProviderSCIM</a>.</td>
     * </tr>
     * <tr>
     * <td><code>UPDATING</code></td>
     * <td>Synchronization is being enabled or disabled.</td>
     * <td>Continue to query this operation and wait for the operation to complete.</td>
     * </tr>
     * <tr>
     * <td><code>READY</code></td>
     * <td>Synchronization is enabled, the current enabling task is successful, and the receiving end and credentials are still available.</td>
     * <td>You can view the synchronized workspace users.</td>
     * </tr>
     * <tr>
     * <td><code>DISABLED</code></td>
     * <td>Synchronization is disabled. Existing configurations, credentials, and users are retained.</td>
     * <td>To reconnect, check and prepare the receiving end first, and then enable synchronization.</td>
     * </tr>
     * <tr>
     * <td><code>UPDATE_FAILED</code></td>
     * <td>The operation failed, or the enabled configuration and credentials are no longer available.</td>
     * <td>Check the operation result and access configuration in combination with <code>operationStatus</code>.</td>
     * </tr>
     * <tr>
     * <td>This operation queries the SCIM status. The SAML enterprise account logon configuration is queried through <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetIdentityProvider">GetIdentityProvider</a>. <code>READY</code> reflects the result of the current enabling operation. The user assignment and provisioning status in the enterprise identity system must still be verified on the enterprise side.</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of GetIdentityProviderSCIM  GetIdentityProviderSCIMRequest
     * @return GetIdentityProviderSCIMResponse
     */
    @Override
    public CompletableFuture<GetIdentityProviderSCIMResponse> getIdentityProviderSCIM(GetIdentityProviderSCIMRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetIdentityProviderSCIM").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/scim-provisioning").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetIdentityProviderSCIMResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetIdentityProviderSCIMResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the SAML service provider (SP) access information of AgentCore for configuring single sign-on (SSO) in an enterprise identity provider (IdP).
     * An SP is a service provider that receives logon assertions. An IdP is an enterprise identity provider that verifies user identities and issues logon assertions. This operation returns the SP information on the AgentCore side.</p>
     * <h3>Before you begin</h3>
     * <p>The workspace is bound to <code>CustomSSO</code>, and the shared user pool is initialized. The <code>protocol</code> parameter is required and must be set to <code>SAML</code>.
     * You can call the <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetIdentityProvider">GetIdentityProvider</a> operation to query the binding information. After the user pool becomes available, you can retrieve the SP information and then complete the SAML configuration.</p>
     * <h3>Request example</h3>
     * <pre><code class="language-http">GET /workspaces/{workspaceId}/identity-providers/CustomSSO/service-provider?protocol=SAML
     * </code></pre>
     * <h3>Response information</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Purpose</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>protocol</code></td>
     * <td>The access protocol. This operation returns <code>SAML</code>.</td>
     * </tr>
     * <tr>
     * <td><code>entityId</code></td>
     * <td>The SP identifier of AgentCore. Configure this value as the service provider Entity ID in the enterprise IdP.</td>
     * </tr>
     * <tr>
     * <td><code>acsUrl</code></td>
     * <td>The URL where AgentCore receives SAML logon assertions. Configure this value as the ACS URL in the enterprise IdP.</td>
     * </tr>
     * <tr>
     * <td><code>metadataXml</code></td>
     * <td>The SP metadata XML. Use this file to import the SP configuration in an enterprise IdP that supports metadata import.</td>
     * </tr>
     * </tbody></table>
     * <h3>Configuration procedure</h3>
     * <p><strong>Step 1:</strong> Call this operation to retrieve the SP information, and configure the SP identifier and assertion receiving URL of AgentCore in the enterprise IdP.
     * <strong>Step 2:</strong> Export the metadata XML from the enterprise IdP and save it to AgentCore by calling the <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/UpdateIdentityProvider">UpdateIdentityProvider</a> operation.
     * <strong>Step 3:</strong> After the configuration is complete, enable single sign-on by setting <code>loginEnabled</code> as needed.</p>
     * 
     * @param request the request parameters of GetIdentityProviderServiceProvider  GetIdentityProviderServiceProviderRequest
     * @return GetIdentityProviderServiceProviderResponse
     */
    @Override
    public CompletableFuture<GetIdentityProviderServiceProviderResponse> getIdentityProviderServiceProvider(GetIdentityProviderServiceProviderRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetIdentityProviderServiceProvider").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/identity-providers/{identityProviderType}/service-provider").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetIdentityProviderServiceProviderResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetIdentityProviderServiceProviderResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the progress, number of processed users, and failure reasons of a user synchronization task to track whether manual synchronization is complete.
     * Use the taskId returned by <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/CreateIdentityProviderSyncJob">CreateIdentityProviderSyncJob</a> and keep the same workspace and identity provider.</p>
     * <h3>Determine synchronization results</h3>
     * <table>
     * <thead>
     * <tr>
     * <th><code>status</code></th>
     * <th>Meaning and what to do next</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>PENDING</code>, <code>RUNNING</code></td>
     * <td>The node is not yet complete. You can continue to query it.</td>
     * </tr>
     * <tr>
     * <td><code>PAUSED</code></td>
     * <td>The node is paused and has not ended.</td>
     * </tr>
     * <tr>
     * <td><code>SUCCESS</code></td>
     * <td>The synchronization is complete. You can view the workspace users.</td>
     * </tr>
     * <tr>
     * <td><code>FAILED</code></td>
     * <td>The synchronization failed. Check <code>failureReason</code>.</td>
     * </tr>
     * <tr>
     * <td><code>CANCELED</code></td>
     * <td>The node is canceled.</td>
     * </tr>
     * <tr>
     * <td><code>syncedUserCount</code> is the number of processed users, including updated existing users. It is not the number of newly added users and cannot be directly used as a completion percentage. If the count is not yet available, <code>null</code> is returned.</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of GetIdentityProviderSyncJob  GetIdentityProviderSyncJobRequest
     * @return GetIdentityProviderSyncJobResponse
     */
    @Override
    public CompletableFuture<GetIdentityProviderSyncJobResponse> getIdentityProviderSyncJob(GetIdentityProviderSyncJobRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetIdentityProviderSyncJob").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/identity-providers/{identityProviderType}/sync-jobs/{taskId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetIdentityProviderSyncJobResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetIdentityProviderSyncJobResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the saved user synchronization scope, checks whether the selected departments are valid, and views the estimated number of departments and users involved. You can use this operation to verify the scope before initiating a manual synchronization.</p>
     * <h3>View the synchronization scope</h3>
     * <table>
     * <thead>
     * <tr>
     * <th><code>syncScope.mode</code></th>
     * <th>Synchronization scope</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>AllAuthorized</code></td>
     * <td>The address book scope authorized for the enterprise application. The specific scope is determined by the enterprise\&quot;s authorization.</td>
     * </tr>
     * <tr>
     * <td><code>SelectedDepartments</code></td>
     * <td>The saved scope of specified departments. Use <code>selectedDepartments</code> to view the selected departments and their validity.</td>
     * </tr>
     * <tr>
     * <td>This operation reads the saved configurations. After adjusting the department selection, save the changes by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/UpdateIdentityProvider">UpdateIdentityProvider</a> before querying the estimated results. To browse the complete department tree, use <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/ListIdentityProviderDepartments">ListIdentityProviderDepartments</a>.</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Use user count estimation</h3>
     * <p>You can use <code>expandedDepartmentCount</code> and <code>estimatedUserCount</code> only when <code>estimateStatus</code> is <code>Ready</code> and the counts are not <code>null</code>. Counts that have not been obtained return <code>null</code> and must not be treated as 0.
     * After confirming the scope, initiate the synchronization by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/CreateIdentityProviderSyncJob">CreateIdentityProviderSyncJob</a>.</p>
     * 
     * @param request the request parameters of GetIdentityProviderSyncScope  GetIdentityProviderSyncScopeRequest
     * @return GetIdentityProviderSyncScopeResponse
     */
    @Override
    public CompletableFuture<GetIdentityProviderSyncScopeResponse> getIdentityProviderSyncScope(GetIdentityProviderSyncScopeRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetIdentityProviderSyncScope").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/identity-providers/{identityProviderType}/sync-scope").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetIdentityProviderSyncScopeResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetIdentityProviderSyncScopeResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the creation status and usage of an image cache to determine whether the cache is available and meets the deletion conditions.</p>
     * <h3>Cache status</h3>
     * <table>
     * <thead>
     * <tr>
     * <th><code>status</code></th>
     * <th>Meaning</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>PENDING</code></td>
     * <td>Preparing. Continue to query.</td>
     * </tr>
     * <tr>
     * <td><code>READY</code></td>
     * <td>Ready.</td>
     * </tr>
     * <tr>
     * <td><code>FAILED</code></td>
     * <td>Preparation failed. Troubleshoot based on the <code>error</code> field.</td>
     * </tr>
     * <tr>
     * <td><code>DELETING</code></td>
     * <td>Deleting.</td>
     * </tr>
     * <tr>
     * <td><code>DISABLED</code></td>
     * <td>Disabled.</td>
     * </tr>
     * <tr>
     * <td>The <code>digest</code> is provided after the source resolution is completed. The unit of <code>cacheSizeBytes</code> is bytes, and it may be empty when the cache is not yet available.</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Usage and deletion</h3>
     * <p><code>agentCount</code> indicates the number of agents that have enabled the cache switch and reference this cache. <code>canDelete</code> and <code>deleteBlockReason</code> indicate whether the cache can be deleted and the reason for blocking deletion. Deletion requests will recheck the usage.
     * The query scope of this operation is determined by <code>regionId</code>, <code>workspaceId</code>, and <code>imageId</code>.</p>
     * 
     * @param request the request parameters of GetImageCache  GetImageCacheRequest
     * @return GetImageCacheResponse
     */
    @Override
    public CompletableFuture<GetImageCacheResponse> getImageCache(GetImageCacheRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetImageCache").setMethod(HttpMethod.GET).setPathRegex("/image-caches/{imageId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetImageCacheResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetImageCacheResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the configuration and status of a specified knowledge base. Use the status field to check the creation progress and refer to the lastError field for why it failed. The intelligent pattern does not return specific model, vector dimensions, and chunking configurations.</p>
     * 
     * @param request the request parameters of GetKnowledgeBase  GetKnowledgeBaseRequest
     * @return GetKnowledgeBaseResponse
     */
    @Override
    public CompletableFuture<GetKnowledgeBaseResponse> getKnowledgeBase(GetKnowledgeBaseRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetKnowledgeBase").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/knowledge-bases/{knowledgeBaseId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetKnowledgeBaseResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetKnowledgeBaseResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the configuration, skill versions, and running status of a managed Harness agent to view the current configuration and its processing results.</p>
     * <h3>Configuration and running status</h3>
     * <p>This operation returns the latest submitted configuration, which may still be processing. Use the following fields to determine the update progress and running status:</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Purpose</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>latestSpecVersion</code></td>
     * <td>The latest submitted expected configuration version.</td>
     * </tr>
     * <tr>
     * <td><code>latestVersionStatus</code></td>
     * <td>The processing status of the expected version.</td>
     * </tr>
     * <tr>
     * <td><code>status</code></td>
     * <td>The overall status of the agent.</td>
     * </tr>
     * <tr>
     * <td><code>sandboxPhaseCounts</code></td>
     * <td>The current snapshot of the number of instances in each phase.</td>
     * </tr>
     * <tr>
     * <td>Successful configuration processing does not mean that all old instances have been replaced. To view specific instances or active sessions, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/ListSandboxes">ListSandboxes</a> and <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/ListSandboxSessions">ListSandboxSessions</a>.</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Harness and skill versions</h3>
     * <p><code>harness.type</code> indicates the runtime framework determined at creation. The <code>connectorServiceAccountKey</code> of qodercli returns the ID of the bound account key record, not the original key.
     * <code>configuredSkills</code> are explicitly configured skills. <code>skills</code> contains the aggregated results of templates and explicit configurations. <code>resolvedVersion</code> is the current target version, and <code>appliedVersion</code> is the version that has taken effect at runtime. These two versions may differ during an update. <code>fromTemplate=true</code> indicates that the skill comes from a template.
     * If you query an agent that does not exist, has been deleted, or does not belong to the specified workspace, a resource not found error is returned.</p>
     * 
     * @param request the request parameters of GetManagedAgent  GetManagedAgentRequest
     * @return GetManagedAgentResponse
     */
    @Override
    public CompletableFuture<GetManagedAgentResponse> getManagedAgent(GetManagedAgentRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetManagedAgent").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/managed-agents/{agentId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetManagedAgentResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetManagedAgentResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the details of a specified MCP service, such as the address, type, status, authentication configuration, and protocol.</p>
     * 
     * @param request the request parameters of GetMcp  GetMcpRequest
     * @return GetMcpResponse
     */
    @Override
    public CompletableFuture<GetMcpResponse> getMcp(GetMcpRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetMcp").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/mcp-servers/{mcpServerId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMcpResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMcpResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a temporary upload URL for a local MCP code package to create or update an MCP service of the code deployment type.</p>
     * <h3>Upload and deployment steps</h3>
     * <p><strong>Step 1:</strong> Prepare a ZIP code package, specify the file name in <code>fileName</code>, and call this operation to obtain the upload information.
     * <strong>Step 2:</strong> Use the returned <code>uploadMethod</code>, <code>uploadUrl</code>, and <code>headers</code> to upload the file content. The package size cannot exceed <code>maxSize</code>. The current limit is 50 MiB (52,428,800 bytes).
     * <strong>Step 3:</strong> After the upload is complete, submit the <code>codePackageToken</code> to the code deployment configuration in <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/CreateMcp">CreateMcp</a> or <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/UpdateMcp">UpdateMcp</a>.
     * <strong>Step 4:</strong> After submitting the deployment, query the service status through <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetMcp">GetMcp</a>.</p>
     * <h3>Validity period</h3>
     * <p>For the expiration time of the upload URL, see <code>expiresAt</code>. For the expiration time of the temporary code package, see <code>artifactExpiresAt</code>. Complete the upload and deployment within the corresponding time limits. If the upload URL expires, obtain it again.</p>
     * 
     * @param request the request parameters of GetMcpCodePackageUploadUrl  GetMcpCodePackageUploadUrlRequest
     * @return GetMcpCodePackageUploadUrlResponse
     */
    @Override
    public CompletableFuture<GetMcpCodePackageUploadUrlResponse> getMcpCodePackageUploadUrl(GetMcpCodePackageUploadUrlRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetMcpCodePackageUploadUrl").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/mcp-server-actions/get-code-package-upload-url").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMcpCodePackageUploadUrlResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMcpCodePackageUploadUrlResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the capabilities, parameters, and version information of an MCP marketplace template to help you select a template and prepare for installation and configuration. Returns the current template version and the installation form schema.</p>
     * 
     * @param request the request parameters of GetMcpMarketItem  GetMcpMarketItemRequest
     * @return GetMcpMarketItemResponse
     */
    @Override
    public CompletableFuture<GetMcpMarketItemResponse> getMcpMarketItem(GetMcpMarketItemRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetMcpMarketItem").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/mcp-market/items/{marketItemId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMcpMarketItemResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMcpMarketItemResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries a long-term memory based on the memory ID.</p>
     * 
     * @param request the request parameters of GetMemory  GetMemoryRequest
     * @return GetMemoryResponse
     */
    @Override
    public CompletableFuture<GetMemoryResponse> getMemory(GetMemoryRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetMemory").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/memorystores/{memoryStoreName}/memories/{memoryId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMemoryResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMemoryResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the configuration and task statistics of a specified memory rule, including the number of tasks and the latest execution status.</p>
     * 
     * @param request the request parameters of GetMemoryRule  GetMemoryRuleRequest
     * @return GetMemoryRuleResponse
     */
    @Override
    public CompletableFuture<GetMemoryRuleResponse> getMemoryRule(GetMemoryRuleRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetMemoryRule").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/memorystores/{memoryStoreName}/memory-rules/{ruleId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMemoryRuleResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMemoryRuleResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the configuration and current status of a long-term memory store (MemoryStore) to view memory store information.</p>
     * 
     * @param request the request parameters of GetMemoryStore  GetMemoryStoreRequest
     * @return GetMemoryStoreResponse
     */
    @Override
    public CompletableFuture<GetMemoryStoreResponse> getMemoryStore(GetMemoryStoreRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetMemoryStore").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/memorystores/{memoryStoreName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMemoryStoreResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMemoryStoreResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the progress and results of a memory extraction task by using the <code>taskId</code> returned from the asynchronous write operation of <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/AddMemories">AddMemories</a>.</p>
     * 
     * @param request the request parameters of GetMemoryTask  GetMemoryTaskRequest
     * @return GetMemoryTaskResponse
     */
    @Override
    public CompletableFuture<GetMemoryTaskResponse> getMemoryTask(GetMemoryTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetMemoryTask").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/memorystores/{memoryStoreName}/memory-tasks/{taskId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMemoryTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMemoryTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the detailed configuration and region of a model in a specified workspace.</p>
     * 
     * @param request the request parameters of GetModel  GetModelRequest
     * @return GetModelResponse
     */
    @Override
    public CompletableFuture<GetModelResponse> getModel(GetModelRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetModel").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/models/{modelId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetModelResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetModelResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the detailed configuration, credential configuration status, publish status, and region of a specified model connection.</p>
     * 
     * @param request the request parameters of GetModelConnection  GetModelConnectionRequest
     * @return GetModelConnectionResponse
     */
    @Override
    public CompletableFuture<GetModelConnectionResponse> getModelConnection(GetModelConnectionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetModelConnection").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/model-connections/{connectionId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetModelConnectionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetModelConnectionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Always use the initial operationId returned by RebuildSandbox for the query. Magic aggregates and returns the rebuildOutcome result from Runtime Manager, so the frontend does not need to track Claim tasks. Only SUCCEEDED indicates overall completion. Do not treat UNKNOWN, missing fields, or query exceptions as success, and do not automatically resubmit the rebuild. You can specify the endpoint runtime version by using serviceEndpointId. If omitted, the default latest runtime identity is used.</p>
     * 
     * @param request the request parameters of GetSandboxRebuildOperation  GetSandboxRebuildOperationRequest
     * @return GetSandboxRebuildOperationResponse
     */
    @Override
    public CompletableFuture<GetSandboxRebuildOperationResponse> getSandboxRebuildOperation(GetSandboxRebuildOperationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetSandboxRebuildOperation").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/managed-agents/{agentId}/sandboxes/{sandboxId}/rebuild-operations/{operationId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetSandboxRebuildOperationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetSandboxRebuildOperationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the service endpoint of an agent or collaboration component to obtain a stable access address, authentication configuration, and current status.
     * A service endpoint associates an access address with a specified agent version or workspace collaboration component. You can use the target route and address list in the response to verify the access target.</p>
     * 
     * @param request the request parameters of GetServiceEndpoint  GetServiceEndpointRequest
     * @return GetServiceEndpointResponse
     */
    @Override
    public CompletableFuture<GetServiceEndpointResponse> getServiceEndpoint(GetServiceEndpointRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetServiceEndpoint").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/service-endpoints/{serviceEndpointId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetServiceEndpointResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetServiceEndpointResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the currently active API key and invocation method for a service endpoint to allow external applications to access the endpoint.
     * The endpoint must have API_KEY authentication enabled and access credentials ready. Keep the returned API key secure.</p>
     * 
     * @param request the request parameters of GetServiceEndpointApiKey  GetServiceEndpointApiKeyRequest
     * @return GetServiceEndpointApiKeyResponse
     */
    @Override
    public CompletableFuture<GetServiceEndpointApiKeyResponse> getServiceEndpointApiKey(GetServiceEndpointApiKeyRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetServiceEndpointApiKey").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/service-endpoints/{serviceEndpointId}/api-key/get").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetServiceEndpointApiKeyResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetServiceEndpointApiKeyResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the basic information, version status, tags, visibility scope, and version list of a specified skill.</p>
     * 
     * @param request the request parameters of GetSkillDetail  GetSkillDetailRequest
     * @return GetSkillDetailResponse
     */
    @Override
    public CompletableFuture<GetSkillDetailResponse> getSkillDetail(GetSkillDetailRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetSkillDetail").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/skills/{skillName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetSkillDetailResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetSkillDetailResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the upload URL for a skill ZIP package to import a skill from a local file.
     * Files are transferred through Object Storage Service (OSS): first upload the file using the returned URL, and then call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/UploadSkillViaOss">UploadSkillViaOss</a> to complete the import. To check the package content and conflicts, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/PrecheckSkillUploadViaOss">PrecheckSkillUploadViaOss</a> first.</p>
     * 
     * @param request the request parameters of GetSkillImportFileUrl  GetSkillImportFileUrlRequest
     * @return GetSkillImportFileUrlResponse
     */
    @Override
    public CompletableFuture<GetSkillImportFileUrlResponse> getSkillImportFileUrl(GetSkillImportFileUrlRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetSkillImportFileUrl").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/skill-actions/get-import-file-url").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetSkillImportFileUrlResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetSkillImportFileUrlResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the complete details of a specified skill version, including version metadata, skill content, and associated resources.</p>
     * 
     * @param request the request parameters of GetSkillVersionDetail  GetSkillVersionDetailRequest
     * @return GetSkillVersionDetailResponse
     */
    @Override
    public CompletableFuture<GetSkillVersionDetailResponse> getSkillVersionDetail(GetSkillVersionDetailRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetSkillVersionDetail").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/skills/{skillName}/versions/{skillVersion}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetSkillVersionDetailResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetSkillVersionDetailResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the details of a specified team. The response also returns the complete attributes and team roles of each user and agent member in the team.</p>
     * 
     * @param request the request parameters of GetTeam  GetTeamRequest
     * @return GetTeamResponse
     */
    @Override
    public CompletableFuture<GetTeamResponse> getTeam(GetTeamRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetTeam").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/teams/{teamId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetTeamResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetTeamResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the details of a specific user in a specified workspace.</p>
     * 
     * @param request the request parameters of GetUser  GetUserRequest
     * @return GetUserResponse
     */
    @Override
    public CompletableFuture<GetUserResponse> getUser(GetUserRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetUser").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/users/{agentCoreUserId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetUserResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetUserResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the status, report, and failure causes of an asynchronous validation task. You can continue to query the task before it finishes. PAUSED indicates that the task is paused. COMPLETED, PARTIAL_FAILED, FAILED, and CANCELED are terminal states. When querying a failed task, the API operation itself still succeeds. You can determine the task failure by checking data.status, failureCode, and failureMessage. The validation only returns a report and does not modify the gateway tool configurations.</p>
     * 
     * @param request the request parameters of GetVirtualMcpToolValidation  GetVirtualMcpToolValidationRequest
     * @return GetVirtualMcpToolValidationResponse
     */
    @Override
    public CompletableFuture<GetVirtualMcpToolValidationResponse> getVirtualMcpToolValidation(GetVirtualMcpToolValidationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetVirtualMcpToolValidation").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/mcp-servers/virtual-tools/validations/{validationId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetVirtualMcpToolValidationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetVirtualMcpToolValidationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the basic information, associated resources, and network configurations of a workspace to check the status or verify the configurations.
     * The returned information includes the lifecycle status, associated observability workspace, AI Registry namespace, and current network policies.</p>
     * 
     * @param request the request parameters of GetWorkspace  GetWorkspaceRequest
     * @return GetWorkspaceResponse
     */
    @Override
    public CompletableFuture<GetWorkspaceResponse> getWorkspace(GetWorkspaceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetWorkspace").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetWorkspaceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetWorkspaceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Generates an authorization link for the workspace resource role to pull images from a specified ACR Enterprise Edition repository, allowing you to complete access authorization before image deployment.</p>
     * <h3>Request parameters</h3>
     * <p><code>workspaceId</code> identifies the workspace. <code>acrInstanceId</code>, <code>namespace</code>, and <code>repository</code> are passed as query parameters. <code>repository</code> is the repository name without the namespace.</p>
     * <h3>Complete authorization</h3>
     * <p>Open the <code>authorizeUrl</code> in the response and confirm the authorization. Then, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/VerifyWorkspaceAcrRamAuthorization">VerifyWorkspaceAcrRamAuthorization</a> to check the binding status. The role is selected by the server. <code>roleName</code> and <code>roleSource</code> indicate the selected role and its source, but do not indicate that the authorization is complete.
     * This authorization is used for ACR image deployment of custom agents and reading image cache sources. Obtaining the link itself does not pull images or create caches.</p>
     * 
     * @param request the request parameters of GetWorkspaceAcrRamAuthorizeUrl  GetWorkspaceAcrRamAuthorizeUrlRequest
     * @return GetWorkspaceAcrRamAuthorizeUrlResponse
     */
    @Override
    public CompletableFuture<GetWorkspaceAcrRamAuthorizeUrlResponse> getWorkspaceAcrRamAuthorizeUrl(GetWorkspaceAcrRamAuthorizeUrlRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetWorkspaceAcrRamAuthorizeUrl").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/acr/authorize").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetWorkspaceAcrRamAuthorizeUrlResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetWorkspaceAcrRamAuthorizeUrlResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the AgenticFS mount authorization URL to enable agents in a workspace to access a specified file space.
     * <a href="https://www.alibabacloud.com/help/en/nas/product-overview/agenticfs-overview">AgenticFS</a> is a storage type of Apsara File Storage NAS designed for AI agents. It persistently stores files used by agents. AgenticSpace is the file space within AgenticFS, and an access point provides the mount entry.</p>
     * <h3>Authorization and mounting steps</h3>
     * <p><strong>Step 1:</strong> Prepare a file system, an AgenticSpace, and an access point in NAS, and obtain the file system ID, access point ID, and domain name.
     * <strong>Step 2:</strong> Submit <code>fileSystemId</code>, <code>accessPointId</code>, and <code>server</code> as query parameters. For <code>server</code>, enter the access point domain name returned by the NAS <code>ListAccessPoints</code> operation, excluding the protocol, port, or path.
     * <strong>Step 3:</strong> Open the returned <code>authorizeUrl</code> to complete the authorization for the workspace resource role.
     * <strong>Step 4:</strong> Check the authorization status by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/VerifyWorkspaceAgenticFsMountRamAuthorization">VerifyWorkspaceAgenticFsMountRamAuthorization</a>.
     * <strong>Step 5:</strong> When creating or updating a custom code or image agent, or a managed Harness agent, specify the access point domain name, the relative directory <code>path</code>, and the container mount path <code>mountPath</code> in <code>agenticFsMounts</code>.
     * The access point must reside in the VPC associated with the workspace, and VPC access must be enabled for the agent. The mount directory must already exist. Use a non-empty relative directory within the access point for <code>path</code>, and use an absolute path within the container for <code>mountPath</code>.</p>
     * 
     * @param request the request parameters of GetWorkspaceAgenticFsMountRamAuthorizeUrl  GetWorkspaceAgenticFsMountRamAuthorizeUrlRequest
     * @return GetWorkspaceAgenticFsMountRamAuthorizeUrlResponse
     */
    @Override
    public CompletableFuture<GetWorkspaceAgenticFsMountRamAuthorizeUrlResponse> getWorkspaceAgenticFsMountRamAuthorizeUrl(GetWorkspaceAgenticFsMountRamAuthorizeUrlRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetWorkspaceAgenticFsMountRamAuthorizeUrl").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/agentic-fs/authorize").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetWorkspaceAgenticFsMountRamAuthorizeUrlResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetWorkspaceAgenticFsMountRamAuthorizeUrlResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the status and configuration of the workspace collaboration component to check whether the component is activated and whether the configuration has taken effect.
     * Use <code>pluginName=collaboration</code> to specify the collaboration component. To activate the component, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/InstallWorkspacePlugin">InstallWorkspacePlugin</a>.</p>
     * 
     * @param request the request parameters of GetWorkspacePlugin  GetWorkspacePluginRequest
     * @return GetWorkspacePluginResponse
     */
    @Override
    public CompletableFuture<GetWorkspacePluginResponse> getWorkspacePlugin(GetWorkspacePluginRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetWorkspacePlugin").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/plugins/{pluginName}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetWorkspacePluginResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetWorkspacePluginResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates an MCP service by using a marketplace template to reuse the tool capabilities and configurations provided by the template.
     * First, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetMcpMarketItem">GetMcpMarketItem</a> to view the template versions and required parameters, and then submit the configuration based on the selected version. After the service is created, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetMcp">GetMcp</a> to query the service status.</p>
     * 
     * @param request the request parameters of InstallMcpMarketItem  InstallMcpMarketItemRequest
     * @return InstallMcpMarketItemResponse
     */
    @Override
    public CompletableFuture<InstallMcpMarketItemResponse> installMcpMarketItem(InstallMcpMarketItemRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("InstallMcpMarketItem").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/mcp-market/items/{marketItemId}/install").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(InstallMcpMarketItemResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<InstallMcpMarketItemResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Enables the collaboration component for a workspace and configures initial settings such as the network.
     * Set <code>pluginName</code> to <code>collaboration</code> to specify the collaboration component. The enabling process is executed asynchronously. After you submit the request, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetWorkspacePlugin">GetWorkspacePlugin</a> to check the component status and processing result.</p>
     * 
     * @param request the request parameters of InstallWorkspacePlugin  InstallWorkspacePluginRequest
     * @return InstallWorkspacePluginResponse
     */
    @Override
    public CompletableFuture<InstallWorkspacePluginResponse> installWorkspacePlugin(InstallWorkspacePluginRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("InstallWorkspacePlugin").setMethod(HttpMethod.PUT).setPathRegex("/workspaces/{workspaceId}/plugins/{pluginName}").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(InstallWorkspacePluginResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<InstallWorkspacePluginResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the available runtime environments for code package deployment of custom code or image agents, which are used to populate artifact.code.<code>languageRuntime</code>.</p>
     * <h3>Select a runtime environment</h3>
     * <p>Copy the <code>languageRuntime</code> from the response exactly as is into the <code>artifact.code.languageRuntime</code> parameter of <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/CreateCustomAgent">CreateCustomAgent</a> or <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/UpdateCustomAgent">UpdateCustomAgent</a>. The catalog is dynamically provided by the current platform version and does not return internal base image addresses.</p>
     * <h3>Pagination rules</h3>
     * <p>If <code>maxResults</code> is omitted or set to <code>0</code>, the default value is 10. If it is greater than 100, it is processed as 100. It cannot be a negative number. Omit <code>nextToken</code> for the first request. For subsequent requests, use the token returned in the previous response and keep the workspace unchanged. An empty token indicates that the query is complete. If the token becomes invalid due to changes in the runtime environment catalog, restart the query from the first page.
     * Regular updates, restarts, and scaling of existing agents continue to use their saved runtime images. When creating an agent or switching the language runtime environment, use the catalog currently returned by this operation.</p>
     * 
     * @param request the request parameters of ListAgentCodeRuntimes  ListAgentCodeRuntimesRequest
     * @return ListAgentCodeRuntimesResponse
     */
    @Override
    public CompletableFuture<ListAgentCodeRuntimesResponse> listAgentCodeRuntimes(ListAgentCodeRuntimesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAgentCodeRuntimes").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/agent-code-runtimes").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAgentCodeRuntimesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAgentCodeRuntimesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Lists only the direct children of the specified directory and returns the total number of filtered items.</p>
     * 
     * @param request the request parameters of ListAgentFileEntries  ListAgentFileEntriesRequest
     * @return ListAgentFileEntriesResponse
     */
    @Override
    public CompletableFuture<ListAgentFileEntriesResponse> listAgentFileEntries(ListAgentFileEntriesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAgentFileEntries").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/agents/{agentId}/file-space/entries").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAgentFileEntriesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAgentFileEntriesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the IM channels for a specified agent.</p>
     * 
     * @param request the request parameters of ListAgentIMChannels  ListAgentIMChannelsRequest
     * @return ListAgentIMChannelsResponse
     */
    @Override
    public CompletableFuture<ListAgentIMChannelsResponse> listAgentIMChannels(ListAgentIMChannelsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAgentIMChannels").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/agents/{agentId}/im-channels").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAgentIMChannelsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAgentIMChannelsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs a paging query for agent templates in a specified workspace, and supports name search, sorting, and filtering by owner, visibility scope, and business labels.</p>
     * 
     * @param request the request parameters of ListAgentSpecs  ListAgentSpecsRequest
     * @return ListAgentSpecsResponse
     */
    @Override
    public CompletableFuture<ListAgentSpecsResponse> listAgentSpecs(ListAgentSpecsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAgentSpecs").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/agent-specs").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAgentSpecsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAgentSpecsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the teams to which specified agents belong.</p>
     * 
     * @param request the request parameters of ListAgentTeams  ListAgentTeamsRequest
     * @return ListAgentTeamsResponse
     */
    @Override
    public CompletableFuture<ListAgentTeamsResponse> listAgentTeams(ListAgentTeamsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAgentTeams").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/agent-team-memberships").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAgentTeamsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAgentTeamsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs a paging query for saved fixed versions of a specified managed or custom agent. The results are returned in descending order of creation time and do not include the latest version for system maintenance. The list items do not return the configuration. To view the configuration, call GetAgentVersion.</p>
     * 
     * @param request the request parameters of ListAgentVersions  ListAgentVersionsRequest
     * @return ListAgentVersionsResponse
     */
    @Override
    public CompletableFuture<ListAgentVersionsResponse> listAgentVersions(ListAgentVersionsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAgentVersions").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/agents/{agentId}/versions").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAgentVersionsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAgentVersionsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query of undeleted assets based on the file name prefix and processing status. Results are sorted in descending order of the time when the most recent upload was initiated, and then in descending order of asset ID for assets with the same upload time. An overwrite upload updates the sorting order, but reusing a session does not. List updates may experience a brief delay. An empty nextToken indicates that paging has reached the last page.</p>
     * 
     * @param request the request parameters of ListAssets  ListAssetsRequest
     * @return ListAssetsResponse
     */
    @Override
    public CompletableFuture<ListAssetsResponse> listAssets(ListAssetsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAssets").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/knowledge-bases/{knowledgeBaseId}/assets").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAssetsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAssetsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs a paging query of published chunks in a knowledge base or a specified asset. It supports combined filtering by keyword, chunk type, and enabled status.</p>
     * 
     * @param request the request parameters of ListChunks  ListChunksRequest
     * @return ListChunksResponse
     */
    @Override
    public CompletableFuture<ListChunksResponse> listChunks(ListChunksRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListChunks").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/knowledge-bases/{knowledgeBaseId}/chunks").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListChunksResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListChunksResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the official and enterprise models available for the enabled QoderCLI connector.
     * Queries the list of models available for a specified connector. Pagination is supported.</p>
     * 
     * @param request the request parameters of ListConnectorModels  ListConnectorModelsRequest
     * @return ListConnectorModelsResponse
     */
    @Override
    public CompletableFuture<ListConnectorModelsResponse> listConnectorModels(ListConnectorModelsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListConnectorModels").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/connectors/{connectorName}/models").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListConnectorModelsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListConnectorModelsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the connectors supported by a workspace to view their activation status, configurations, and the number of bound agents.</p>
     * 
     * @param request the request parameters of ListConnectors  ListConnectorsRequest
     * @return ListConnectorsResponse
     */
    @Override
    public CompletableFuture<ListConnectorsResponse> listConnectors(ListConnectorsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListConnectors").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/connectors").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListConnectorsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListConnectorsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query for credentials in a specified workspace.</p>
     * <h3>Query and paging</h3>
     * <p>Filters by <code>apiKey</code> or <code>mcpHeader</code> type using <code>credentialType</code>, and performs fuzzy filtering by name using <code>nameLike</code>.
     * Uses <code>maxResults</code> to specify the number of records per page and uses <code>nextToken</code> in the response to retrieve the next page. The returned credential content is desensitized. To query the details of a single credential, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetCredential">GetCredential</a>.</p>
     * 
     * @param request the request parameters of ListCredentials  ListCredentialsRequest
     * @return ListCredentialsResponse
     */
    @Override
    public CompletableFuture<ListCredentialsResponse> listCredentials(ListCredentialsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListCredentials").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/credentials").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListCredentialsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListCredentialsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs a paging query to retrieve the identifiers, deployment methods, and status summaries of custom code or image agents in a workspace.</p>
     * <h3>Paging query</h3>
     * <p>When using paging, if <code>maxResults</code> is omitted or set to <code>0</code>, the default value is 20, and the maximum value is 100. Omit <code>nextToken</code> in the first request. For subsequent requests, pass the token from the previous response as is, and keep the same workspace and filter conditions. An empty token indicates that there are no more pages.</p>
     * <h3>Response content</h3>
     * <p>This operation returns the summary for the current page and does not return the complete deployment configurations or the errors that occur when you execute the latest configurations. Use <code>items[].agentId</code> to invoke <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetCustomAgent">GetCustomAgent</a> to query the code packages, image sources, version execution results, and the status of running instances.</p>
     * 
     * @param request the request parameters of ListCustomAgents  ListCustomAgentsRequest
     * @return ListCustomAgentsResponse
     */
    @Override
    public CompletableFuture<ListCustomAgentsResponse> listCustomAgents(ListCustomAgentsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListCustomAgents").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/custom-agents").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListCustomAgentsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListCustomAgentsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query on the events of a specified session in chronological order from oldest to newest, including the parent session history referenced when a session branch is created. The sessionId parameter is required, and other scope dimensions must match those used during write operations. Write or delete operations during paging may affect the results of subsequent pages.</p>
     * 
     * @param request the request parameters of ListEvents  ListEventsRequest
     * @return ListEventsResponse
     */
    @Override
    public CompletableFuture<ListEventsResponse> listEvents(ListEventsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListEvents").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/memorystores/{memoryStoreName}/events").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListEventsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListEventsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the identity, configuration versions, and status summary of managed agents in a workspace by using paging.</p>
     * <h3>Paging query</h3>
     * <p>If <code>maxResults</code> is omitted or set to <code>0</code>, the default value is 20, and the maximum value is 100. Omit <code>nextToken</code> in the first request. For subsequent requests, pass the token returned in the previous response as is, and keep the same workspace and filter conditions. An empty token indicates that there are no more pages.</p>
     * <h3>Response content</h3>
     * <p>This operation returns the summary of managed agents. To query the complete models, instructions, tools, skills, and accessed state, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetExternalAgent">GetExternalAgent</a>.</p>
     * 
     * @param request the request parameters of ListExternalAgents  ListExternalAgentsRequest
     * @return ListExternalAgentsResponse
     */
    @Override
    public CompletableFuture<ListExternalAgentsResponse> listExternalAgents(ListExternalAgentsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListExternalAgents").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/external-agents").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListExternalAgentsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListExternalAgentsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query for the list of DingTalk or Lark departments by parent department and paging. Use this operation when selecting or adjusting the user synchronization scope.</p>
     * <h3>Prerequisites</h3>
     * <p>The workspace is bound to a DingTalk or Lark identity provider. The user pool, application credentials, and address book read permissions are configured.</p>
     * <h3>Query methods</h3>
     * <ul>
     * <li>Omit parentDepartmentId to query the root level, or specify a department ID to query its direct child departments.</li>
     * <li>hasChildren indicates whether a department can be expanded. After expanding a department, use its ID to query the next level.</li>
     * <li>nextToken is used to retrieve the next page under the same parent department. An empty string indicates that no subsequent pages exist.</li>
     * </ul>
     * <h3>Total count and pagination</h3>
     * <p>This operation does not calculate the total number of departments. totalCount currently returns JSON null, which does not mean the department count is 0. Use nextToken to determine whether to continue pagination.</p>
     * <h3>Request example</h3>
     * <pre><code class="language-http">GET /workspaces/{workspaceId}/identity-providers/{identityProviderType}/departments?maxResults=50
     * </code></pre>
     * <h3>Response example</h3>
     * <p>The following example shows the response structure for an empty directory page. totalCount retains the null value actually returned by the operation.</p>
     * <pre><code class="language-json">{
     *   &quot;requestId&quot;: &quot;01234567-89AB-CDEF-0123-456789ABCDEF&quot;,
     *   &quot;message&quot;: &quot;success&quot;,
     *   &quot;httpStatusCode&quot;: 200,
     *   &quot;code&quot;: &quot;SUCCESS&quot;,
     *   &quot;success&quot;: true,
     *   &quot;maxResults&quot;: 50,
     *   &quot;nextToken&quot;: &quot;&quot;,
     *   &quot;totalCount&quot;: null,
     *   &quot;items&quot;: []
     * }
     * </code></pre>
     * <h3>What to do next</h3>
     * <p>After selecting the departments to synchronize, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/UpdateIdentityProvider">UpdateIdentityProvider</a> to save the synchronization scope, and then call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/CreateIdentityProviderSyncJob">CreateIdentityProviderSyncJob</a> to initiate the synchronization as needed.</p>
     * 
     * @param request the request parameters of ListIdentityProviderDepartments  ListIdentityProviderDepartmentsRequest
     * @return ListIdentityProviderDepartmentsResponse
     */
    @Override
    public CompletableFuture<ListIdentityProviderDepartmentsResponse> listIdentityProviderDepartments(ListIdentityProviderDepartmentsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListIdentityProviderDepartments").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/identity-providers/{identityProviderType}/departments").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListIdentityProviderDepartmentsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListIdentityProviderDepartmentsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the list of SCIM access credentials to check which tokens are still valid, when they expire, and to select credentials that need to be revoked.
     * SCIM tokens are used to authorize enterprise identity systems to send user provisioning requests to the user pool. This operation returns credential summaries, including the credential ID, status, creation time, and expiration time. The plaintext token is only returned upon creation.</p>
     * <h3>How to use the query results</h3>
     * <ul>
     * <li>Credentials with the Enabled status that have not expired can continue to be used.</li>
     * <li>To obtain a new token, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/CreateIdentityProviderSCIMCredential">CreateIdentityProviderSCIMCredential</a>.</li>
     * <li>To revoke a token, pass the target credentialId to <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/DeleteIdentityProviderSCIMCredential">DeleteIdentityProviderSCIMCredential</a>.
     * A single user pool can retain up to two SCIM credentials. The list may contain expired or disabled credentials. Clean up unused credentials before creating a new token.</li>
     * </ul>
     * <h3>Return method</h3>
     * <p>This operation returns the complete array of credentials at once without using pagination parameters. If no credentials exist, the following is returned:</p>
     * <pre><code class="language-json">{&quot;data&quot;:[]}
     * </code></pre>
     * 
     * @param request the request parameters of ListIdentityProviderSCIMCredentials  ListIdentityProviderSCIMCredentialsRequest
     * @return ListIdentityProviderSCIMCredentialsResponse
     */
    @Override
    public CompletableFuture<ListIdentityProviderSCIMCredentialsResponse> listIdentityProviderSCIMCredentials(ListIdentityProviderSCIMCredentialsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListIdentityProviderSCIMCredentials").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/scim-provisioning/credentials").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListIdentityProviderSCIMCredentialsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListIdentityProviderSCIMCredentialsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the enterprise identity providers currently connected to a workspace. You can use this operation to display the identity provider list or check whether a binding exists before configuring a connection.
     * A workspace can be bound to at most one external identity provider: DingTalk, Lark, or a custom identity provider (<code>CustomSSO</code>). If no identity provider is bound, the returned <code>items</code> is an empty array.</p>
     * <h3>What you can view in the list</h3>
     * <p>The list returns the identity provider type, binding status, and the switches for logon and user synchronization. If the status of <code>CustomSSO</code> is <code>WAITING_CONFIGURATION</code>, it indicates that the user pool is ready and you can proceed to fill in the connection configurations.
     * This operation returns a binding summary. To view specific connection configurations, use the corresponding operations:</p>
     * <ul>
     * <li><a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetIdentityProvider">GetIdentityProvider</a>: Views the identity provider details and SAML logon configurations.</li>
     * <li><a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetIdentityProviderServiceProvider">GetIdentityProviderServiceProvider</a>: Retrieves the SAML connection information required to configure AgentCore in the enterprise identity system.</li>
     * <li><a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetIdentityProviderSCIM">GetIdentityProviderSCIM</a>: Views the SCIM receiver configurations and user synchronization status.</li>
     * </ul>
     * <h3>Pagination</h3>
     * <p>Currently, at most one binding is returned. <code>nextToken</code> should be omitted or passed as an empty string. The default value of <code>maxResults</code> is 10, and valid values are 1 to 100.</p>
     * 
     * @param request the request parameters of ListIdentityProviders  ListIdentityProvidersRequest
     * @return ListIdentityProvidersResponse
     */
    @Override
    public CompletableFuture<ListIdentityProvidersResponse> listIdentityProviders(ListIdentityProvidersRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListIdentityProviders").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/identity-providers").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListIdentityProvidersResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListIdentityProvidersResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query on image caches in a workspace, and supports paging and filtering by image source and cache status.</p>
     * <h3>Filter conditions</h3>
     * <p>Provide regionId and workspaceId in the query parameters. You can filter by ACR instance, registry, namespace, repository, tag, digest, and status. Use imageRefContains to search for image address fragments.</p>
     * <h3>Pagination rules</h3>
     * <p>The default value of maxResults is 20. Valid values are 1 to 100. Omit nextToken for the first request. For subsequent requests, use the response token as is, and keep the workspace, region, page size, and all filter conditions unchanged. An empty token indicates that no more pages are available.</p>
     * <h3>Response content</h3>
     * <p>Each item includes the imageId, source, digest, status, size, reference count, and deletion conditions. PENDING only indicates that the cache is being prepared. For the cause of failure, see error. You can query a single cache by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetImageCache">GetImageCache</a>.</p>
     * 
     * @param request the request parameters of ListImageCaches  ListImageCachesRequest
     * @return ListImageCachesResponse
     */
    @Override
    public CompletableFuture<ListImageCachesResponse> listImageCaches(ListImageCachesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListImageCaches").setMethod(HttpMethod.GET).setPathRegex("/image-caches").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListImageCachesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListImageCachesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs a paging query of knowledge bases in a specified workspace. You can use the status field to check the creation progress and the lastError field to identify the cause of a failed operation. In intelligent mode, specific models, vector dimensions, and chunking configurations are not returned.</p>
     * 
     * @param request the request parameters of ListKnowledgeBases  ListKnowledgeBasesRequest
     * @return ListKnowledgeBasesResponse
     */
    @Override
    public CompletableFuture<ListKnowledgeBasesResponse> listKnowledgeBases(ListKnowledgeBasesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListKnowledgeBases").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/knowledge-bases").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListKnowledgeBasesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListKnowledgeBasesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the identity, Harness, configuration version, and status summary of managed Harness agents in a workspace by using paging.</p>
     * <h3>Paged query</h3>
     * <p>If <code>maxResults</code> is omitted or set to <code>0</code>, the default value is 20, and the maximum value is 100. Omit <code>nextToken</code> in the first request. For subsequent requests, pass the token returned in the previous response as is, and keep the same workspace and filter conditions. An empty token indicates that no more pages are available.</p>
     * <h3>Response content</h3>
     * <p>The list returns summary information, where <code>harness.type</code> indicates the runtime framework. To query the complete configuration, skill targets and effective versions, and instance status statistics, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetManagedAgent">GetManagedAgent</a>.</p>
     * 
     * @param request the request parameters of ListManagedAgents  ListManagedAgentsRequest
     * @return ListManagedAgentsResponse
     */
    @Override
    public CompletableFuture<ListManagedAgentsResponse> listManagedAgents(ListManagedAgentsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListManagedAgents").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/managed-agents").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListManagedAgentsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListManagedAgentsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries installable official MCP marketplace templates for selecting required tool services. Supports filtering by keyword, usage tag, and MCP type.</p>
     * 
     * @param request the request parameters of ListMcpMarketItems  ListMcpMarketItemsRequest
     * @return ListMcpMarketItemsResponse
     */
    @Override
    public CompletableFuture<ListMcpMarketItemsResponse> listMcpMarketItems(ListMcpMarketItemsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListMcpMarketItems").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/mcp-market/items").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListMcpMarketItemsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListMcpMarketItemsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries MCP references. Validation only returns a report and does not modify gateway tool configurations.</p>
     * 
     * @param request the request parameters of ListMcpReferences  ListMcpReferencesRequest
     * @return ListMcpReferencesResponse
     */
    @Override
    public CompletableFuture<ListMcpReferencesResponse> listMcpReferences(ListMcpReferencesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListMcpReferences").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/mcp-servers/{mcpServerId}/references").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListMcpReferencesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListMcpReferencesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the list of tools exposed by a specified MCP service and their input and output schemas.</p>
     * 
     * @param request the request parameters of ListMcpTools  ListMcpToolsRequest
     * @return ListMcpToolsResponse
     */
    @Override
    public CompletableFuture<ListMcpToolsResponse> listMcpTools(ListMcpToolsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListMcpTools").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/mcp-servers/{mcpServerId}/tools").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListMcpToolsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListMcpToolsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query to retrieve the MCP services and their configurations and status in a specified workspace with paging.</p>
     * 
     * @param request the request parameters of ListMcps  ListMcpsRequest
     * @return ListMcpsResponse
     */
    @Override
    public CompletableFuture<ListMcpsResponse> listMcps(ListMcpsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListMcps").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/mcp-servers").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListMcpsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListMcpsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs a paging query for memories in a memory store. You can filter memories by associate scope, content type, source, validity status, and update time. Unspecified scope dimensions are not used for filtering. If valid is omitted, only valid memories are returned. If valid is set to false, revoked memories are returned.</p>
     * 
     * @param request the request parameters of ListMemories  ListMemoriesRequest
     * @return ListMemoriesResponse
     */
    @Override
    public CompletableFuture<ListMemoriesResponse> listMemories(ListMemoriesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListMemories").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/memorystores/{memoryStoreName}/memories").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListMemoriesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListMemoriesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries extraction rules in a memory store by using paging. Supports filtering by name and enabled status, and returns rule configurations.</p>
     * 
     * @param request the request parameters of ListMemoryRules  ListMemoryRulesRequest
     * @return ListMemoryRulesResponse
     */
    @Override
    public CompletableFuture<ListMemoryRulesResponse> listMemoryRules(ListMemoryRulesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListMemoryRules").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/memorystores/{memoryStoreName}/memory-rules").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListMemoryRulesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListMemoryRulesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs a paging query for raw messages of a specific session in a memory store to view the session content used to generate long-term memory.
     * <code>SessionId</code> is required, and at least one of <code>UserId</code> or <code>AgentId</code> must be provided to identify the target session.</p>
     * 
     * @param request the request parameters of ListMemorySessionMessages  ListMemorySessionMessagesRequest
     * @return ListMemorySessionMessagesResponse
     */
    @Override
    public CompletableFuture<ListMemorySessionMessagesResponse> listMemorySessionMessages(ListMemorySessionMessagesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListMemorySessionMessages").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/memorystores/{memoryStoreName}/messages").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListMemorySessionMessagesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListMemorySessionMessagesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries sessions in a memory store by using paging. You can filter sessions by user, team, or agent. Unspecified dimensions are not used for filtering.</p>
     * 
     * @param request the request parameters of ListMemorySessions  ListMemorySessionsRequest
     * @return ListMemorySessionsResponse
     */
    @Override
    public CompletableFuture<ListMemorySessionsResponse> listMemorySessions(ListMemorySessionsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListMemorySessions").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/memorystores/{memoryStoreName}/sessions").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListMemorySessionsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListMemorySessionsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query of the long-term memory stores (MemoryStores) in a workspace for selection or management with paging support.</p>
     * 
     * @param request the request parameters of ListMemoryStores  ListMemoryStoresRequest
     * @return ListMemoryStoresResponse
     */
    @Override
    public CompletableFuture<ListMemoryStoresResponse> listMemoryStores(ListMemoryStoresRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListMemoryStores").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/memorystores").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListMemoryStoresResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListMemoryStoresResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs a paging query on memory extraction nodes for a specified rule. The ruleId parameter is required. You can further filter nodes by status. If the specified rule does not exist or is deleted, a success response with an empty list is returned.</p>
     * 
     * @param request the request parameters of ListMemoryTasks  ListMemoryTasksRequest
     * @return ListMemoryTasksResponse
     */
    @Override
    public CompletableFuture<ListMemoryTasksResponse> listMemoryTasks(ListMemoryTasksRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListMemoryTasks").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/memorystores/{memoryStoreName}/memory-tasks").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListMemoryTasksResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListMemoryTasksResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query for model connections in a workspace to view configured model services with paging support.</p>
     * <ul>
     * <li>Use <code>Name</code> to filter by name and <code>SearchType</code> to specify exact match or fuzzy match.</li>
     * <li>You can filter by model provider type and invoke protocol.</li>
     * </ul>
     * 
     * @param request the request parameters of ListModelConnections  ListModelConnectionsRequest
     * @return ListModelConnectionsResponse
     */
    @Override
    public CompletableFuture<ListModelConnectionsResponse> listModelConnections(ListModelConnectionsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListModelConnections").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/model-connections").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListModelConnectionsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListModelConnectionsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries models in a specified workspace by using paging and supports filtering by model connection and model name.</p>
     * 
     * @param request the request parameters of ListModels  ListModelsRequest
     * @return ListModelsResponse
     */
    @Override
    public CompletableFuture<ListModelsResponse> listModels(ListModelsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListModels").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/models").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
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
     * <p>Performs a paging query of access rules by resource to check existing rules and their sources.</p>
     * 
     * @param request the request parameters of ListPermissionRules  ListPermissionRulesRequest
     * @return ListPermissionRulesResponse
     */
    @Override
    public CompletableFuture<ListPermissionRulesResponse> listPermissionRules(ListPermissionRulesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListPermissionRules").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/permission-rules").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListPermissionRulesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListPermissionRulesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the providers supported by the AgentCore built-in model catalog and their default service configurations.</p>
     * 
     * @param request the request parameters of ListPredefinedModelProviders  ListPredefinedModelProvidersRequest
     * @return ListPredefinedModelProvidersResponse
     */
    @Override
    public CompletableFuture<ListPredefinedModelProvidersResponse> listPredefinedModelProviders(ListPredefinedModelProvidersRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListPredefinedModelProviders").setMethod(HttpMethod.GET).setPathRegex("/model-catalog/providers").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListPredefinedModelProvidersResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListPredefinedModelProvidersResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the models and their capability information in the AgentCore built-in model catalog for a specified provider.</p>
     * 
     * @param request the request parameters of ListPredefinedModels  ListPredefinedModelsRequest
     * @return ListPredefinedModelsResponse
     */
    @Override
    public CompletableFuture<ListPredefinedModelsResponse> listPredefinedModels(ListPredefinedModelsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListPredefinedModels").setMethod(HttpMethod.GET).setPathRegex("/model-catalog/providers/{providerType}/models").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListPredefinedModelsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListPredefinedModelsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Paginates results by original asset ID. Verifies the customer key and current authorization before returning the response. Returns the registration and processing status of the original assets, and indicates whether published results are currently available.</p>
     * 
     * @param request the request parameters of ListProtectedKnowledgeBaseAssets  ListProtectedKnowledgeBaseAssetsRequest
     * @return ListProtectedKnowledgeBaseAssetsResponse
     */
    @Override
    public CompletableFuture<ListProtectedKnowledgeBaseAssetsResponse> listProtectedKnowledgeBaseAssets(ListProtectedKnowledgeBaseAssetsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListProtectedKnowledgeBaseAssets").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/knowledge-bases/{knowledgeBaseId}/protected-assets").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListProtectedKnowledgeBaseAssetsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListProtectedKnowledgeBaseAssetsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the active sessions in a specified running instance to view the current mapping between sessions and instances.</p>
     * <h3>Query scope</h3>
     * <p>Locates the instance by using workspaceId, agentId, and sandboxId. You can obtain the sandboxId from <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/ListSandboxes">ListSandboxes</a>. This operation queries the current active sessions.</p>
     * <h3>Pagination</h3>
     * <p>The default value of maxResults is 20. Valid values: 1 to 100. Omit nextToken in the first request. For subsequent requests, use the returned token as is and keep the workspace, agent, instance, and page size unchanged. An empty token indicates that no more pages are available.</p>
     * <h3>Session sources</h3>
     * <p>The source can be API, CONSOLE_DEBUG, EXTERNAL_CHANNEL, or UNKNOWN. For external channels, the channel type is also returned. If no source information is provided, UNKNOWN is returned.</p>
     * 
     * @param request the request parameters of ListSandboxSessions  ListSandboxSessionsRequest
     * @return ListSandboxSessionsResponse
     */
    @Override
    public CompletableFuture<ListSandboxSessionsResponse> listSandboxSessions(ListSandboxSessionsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListSandboxSessions").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/managed-agents/{agentId}/sandboxes/{sandboxId}/sessions").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListSandboxSessionsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListSandboxSessionsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the running instances (sandboxes) of an agent to view the instance distribution and current running status.</p>
     * <h3>Filter instances</h3>
     * <p>searchText matches Sandbox ID fragments, and sessionId matches current valid session ID fragments. Both are case-insensitive. If both are submitted at the same time, they are combined for filtering.</p>
     * <h3>Pagination and status</h3>
     * <p>The default value of maxResults is 20, and the valid values are 1 to 100. Omit nextToken for the first request. For subsequent requests, use the response token as is, and keep workspaceId, agentId, filter conditions, and maxResults unchanged. An empty token indicates that the query is complete.
     * phase indicates the instance phase, activeSessionCount indicates the number of current active sessions, and maxConcurrentSessions indicates the configured concurrency limit for a single instance. You can query the active sessions of an instance by calling ListSandboxSessions.
     * <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/ListSandboxSessions">ListSandboxSessions</a></p>
     * 
     * @param request the request parameters of ListSandboxes  ListSandboxesRequest
     * @return ListSandboxesResponse
     */
    @Override
    public CompletableFuture<ListSandboxesResponse> listSandboxes(ListSandboxesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListSandboxes").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/managed-agents/{agentId}/sandboxes").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListSandboxesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListSandboxesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query of service endpoints in a workspace. The paging helps find the access entries for agents or collaboration components.</p>
     * <ul>
     * <li>Use targetType, agentId, agentVersion, resourceBindingId, collaborationComponent, and status to filter results.</li>
     * <li>Use maxResults to configure the Settings for the number of entries per page. If omitted, the default value is 20.</li>
     * <li>Use the returned nextToken to query the next page.</li>
     * </ul>
     * 
     * @param request the request parameters of ListServiceEndpoints  ListServiceEndpointsRequest
     * @return ListServiceEndpointsResponse
     */
    @Override
    public CompletableFuture<ListServiceEndpointsResponse> listServiceEndpoints(ListServiceEndpointsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListServiceEndpoints").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/service-endpoints").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListServiceEndpointsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListServiceEndpointsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the reference relationships of a specified skill to verify its usage before modifying or cleaning up skill assets.</p>
     * 
     * @param request the request parameters of ListSkillReferences  ListSkillReferencesRequest
     * @return ListSkillReferencesResponse
     */
    @Override
    public CompletableFuture<ListSkillReferencesResponse> listSkillReferences(ListSkillReferencesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListSkillReferences").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/skills/{skillName}/references").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListSkillReferencesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListSkillReferencesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query for skills in a specified workspace and returns the basic information, version statuses, and paging information of the skills.</p>
     * 
     * @param request the request parameters of ListSkills  ListSkillsRequest
     * @return ListSkillsResponse
     */
    @Override
    public CompletableFuture<ListSkillsResponse> listSkills(ListSkillsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListSkills").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/skills").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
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
     * <p>Performs a paging query for teams in a specified workspace.</p>
     * 
     * @param request the request parameters of ListTeams  ListTeamsRequest
     * @return ListTeamsResponse
     */
    @Override
    public CompletableFuture<ListTeamsResponse> listTeams(ListTeamsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListTeams").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/teams").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListTeamsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListTeamsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the application user directory in a workspace for viewing users and selecting team members.</p>
     * 
     * @param request the request parameters of ListUsers  ListUsersRequest
     * @return ListUsersResponse
     */
    @Override
    public CompletableFuture<ListUsersResponse> listUsers(ListUsersRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListUsers").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/users").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListUsersResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListUsersResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Collects statistics based on running versions, deduplicates by agentId, stably sorts, and then paginates the results. The current role, complete set, and pagination cursor correspond to the same snapshot.</p>
     * 
     * @param request the request parameters of ListWorkspaceCrossAccountAcrConfigAgents  ListWorkspaceCrossAccountAcrConfigAgentsRequest
     * @return ListWorkspaceCrossAccountAcrConfigAgentsResponse
     */
    @Override
    public CompletableFuture<ListWorkspaceCrossAccountAcrConfigAgentsResponse> listWorkspaceCrossAccountAcrConfigAgents(ListWorkspaceCrossAccountAcrConfigAgentsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListWorkspaceCrossAccountAcrConfigAgents").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/cross-account-acr-configs/{instanceId}/agents").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListWorkspaceCrossAccountAcrConfigAgentsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListWorkspaceCrossAccountAcrConfigAgentsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Searches the current workspace by instance name, ID, or role ARN, filters all matching items, and then paginates the results.</p>
     * 
     * @param request the request parameters of ListWorkspaceCrossAccountAcrConfigs  ListWorkspaceCrossAccountAcrConfigsRequest
     * @return ListWorkspaceCrossAccountAcrConfigsResponse
     */
    @Override
    public CompletableFuture<ListWorkspaceCrossAccountAcrConfigsResponse> listWorkspaceCrossAccountAcrConfigs(ListWorkspaceCrossAccountAcrConfigsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListWorkspaceCrossAccountAcrConfigs").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/cross-account-acr-configs").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListWorkspaceCrossAccountAcrConfigsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListWorkspaceCrossAccountAcrConfigsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query on workspaces accessible to the current account. This paging mechanism is used for selecting a workspace or viewing a workspace overview.</p>
     * <ul>
     * <li>Use <code>nameLike</code> to filter workspaces by name using fuzzy match.</li>
     * <li>Use the <code>maxResults</code> Settings to specify the number of entries per page. If this parameter is omitted or set to <code>0</code>, the default value is 20.</li>
     * <li>Use <code>nextToken</code> to query the next page, or use <code>skip</code> to skip a specified number of workspaces.
     * The list is sorted by creation order. By default, deleted (<code>Deleted</code>) workspaces are not returned.</li>
     * </ul>
     * 
     * @param request the request parameters of ListWorkspaces  ListWorkspacesRequest
     * @return ListWorkspacesResponse
     */
    @Override
    public CompletableFuture<ListWorkspacesResponse> listWorkspaces(ListWorkspacesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListWorkspaces").setMethod(HttpMethod.GET).setPathRegex("/workspaces").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListWorkspacesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListWorkspacesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Takes the online version of a specified skill offline so that it is no longer used as the online version.</p>
     * 
     * @param request the request parameters of OfflineSkill  OfflineSkillRequest
     * @return OfflineSkillResponse
     */
    @Override
    public CompletableFuture<OfflineSkillResponse> offlineSkill(OfflineSkillRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("OfflineSkill").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/skills/{skillName}/actions/offline").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OfflineSkillResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OfflineSkillResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Sets the specified skill version as the online version.</p>
     * 
     * @param request the request parameters of OnlineSkill  OnlineSkillRequest
     * @return OnlineSkillResponse
     */
    @Override
    public CompletableFuture<OnlineSkillResponse> onlineSkill(OnlineSkillRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("OnlineSkill").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/skills/{skillName}/actions/online").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OnlineSkillResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OnlineSkillResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Checks one or more skill ZIP packages uploaded to OSS for skill names, versions, and import conflicts.
     * After the check passes, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/UploadSkillViaOss">UploadSkillViaOss</a> or <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/BatchUploadSkillsViaOss">BatchUploadSkillsViaOss</a> to import the skills into the workspace.</p>
     * 
     * @param request the request parameters of PrecheckSkillUploadViaOss  PrecheckSkillUploadViaOssRequest
     * @return PrecheckSkillUploadViaOssResponse
     */
    @Override
    public CompletableFuture<PrecheckSkillUploadViaOssResponse> precheckSkillUploadViaOss(PrecheckSkillUploadViaOssRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("PrecheckSkillUploadViaOss").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/skill-actions/precheck-upload-via-oss").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(PrecheckSkillUploadViaOssResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<PrecheckSkillUploadViaOssResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Prepares the receiving endpoint and access token for integrating an enterprise identity system with SCIM user synchronization. The enterprise identity system uses this information to provision users to the shared user pool of AgentCore.
     * SCIM is a user provisioning protocol. The enterprise identity system sends users to the receiving endpoint first, and then AgentCore synchronizes the users from the user pool to the workspace.</p>
     * <h3>Before you begin</h3>
     * <p>A <code>CustomSSO</code> binding has been created by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/CreateIdentityProvider">CreateIdentityProvider</a>, and the shared user pool is ready. SCIM integration can be performed independently of the SAML logon configuration.</p>
     * <h3>What this operation prepares</h3>
     * <p>This operation enables the SCIM receiving endpoint and returns the receiving URL and credential summary:</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Current credential status</th>
     * <th>Return result</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Valid credentials that are not expired and have the status of <code>Enabled</code> exist</td>
     * <td>Reuses the existing credentials. The <code>token</code> field returns an empty string <code>&quot;&quot;</code>. Use the previously saved token.</td>
     * </tr>
     * <tr>
     * <td>No available credentials exist</td>
     * <td>Creates a new credential. The <code>token</code> field returns the plaintext of the new token, which is returned only in the current response.</td>
     * </tr>
     * <tr>
     * <td>The plaintext of an existing token cannot be queried again. If the token is lost, you can create a new token by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/CreateIdentityProviderSCIMCredential">CreateIdentityProviderSCIMCredential</a>. A single user pool can retain a maximum of two credentials. If the limit is reached, you must delete unused credentials first.</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>What to do next</h3>
     * <p><strong>Step 1:</strong> Configure the returned receiving URL and valid token in the SCIM user provisioning settings of the enterprise identity system.
     * <strong>Step 2:</strong> Complete the connection test and user assignment in the enterprise identity system.
     * <strong>Step 3:</strong> Enable AgentCore user synchronization by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/UpdateIdentityProviderSCIM">UpdateIdentityProviderSCIM</a>, and then query the synchronization results by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetIdentityProviderSCIM">GetIdentityProviderSCIM</a>.</p>
     * 
     * @param request the request parameters of PrepareIdentityProviderSCIM  PrepareIdentityProviderSCIMRequest
     * @return PrepareIdentityProviderSCIMResponse
     */
    @Override
    public CompletableFuture<PrepareIdentityProviderSCIMResponse> prepareIdentityProviderSCIM(PrepareIdentityProviderSCIMRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("PrepareIdentityProviderSCIM").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/scim-provisioning/prepare").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(PrepareIdentityProviderSCIMResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<PrepareIdentityProviderSCIMResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Validates a single direct-connect MCP or HTTP origin server before creating an MCP. This operation does not require an MCP resource ID, create resources, or persist probe results. For direct connections, the protocol, transport method, and version are not provided. The server discovers them automatically, prioritizing the modern protocol and falling back to the legacy protocol only if the modern one is unsupported. The returned backend protocol and transport method can be used for creation configurations and do not limit the protocol conversion compatibility of the gateway. If the direct connection protocol check passes but no capabilities are declared, the status is still SUCCESS. For HTTP, the operation validates the complete OpenAPI definition and origin server authentication configuration. It also sends a HEAD request without business parameters or origin server credentials to the configured address to check connectivity. It does not select or execute business APIs defined in the specification, nor does it verify whether the credentials are accepted by the origin server. It only accepts origin server configurations supported by the creation API, does not accept validation-specific headers, and does not execute tools/call. A success response from the API only indicates that the validation request has been processed. The actual origin server result is indicated by data.status.</p>
     * 
     * @param request the request parameters of ProbeMcpOrigin  ProbeMcpOriginRequest
     * @return ProbeMcpOriginResponse
     */
    @Override
    public CompletableFuture<ProbeMcpOriginResponse> probeMcpOrigin(ProbeMcpOriginRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ProbeMcpOrigin").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/mcp-origin-probes").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ProbeMcpOriginResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ProbeMcpOriginResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Dispatches protected processing based on saved original documents after key verification. The task runs asynchronously. Query the publishedResultAvailable field of the asset to confirm that the result is published.</p>
     * 
     * @param request the request parameters of ProcessProtectedOriginal  ProcessProtectedOriginalRequest
     * @return ProcessProtectedOriginalResponse
     */
    @Override
    public CompletableFuture<ProcessProtectedOriginalResponse> processProtectedOriginal(ProcessProtectedOriginalRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ProcessProtectedOriginal").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/knowledge-bases/{knowledgeBaseId}/assets/{assetId}/original/process").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ProcessProtectedOriginalResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ProcessProtectedOriginalResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Publishes a specified skill version and sets its status to published.</p>
     * 
     * @param request the request parameters of PublishSkillVersion  PublishSkillVersionRequest
     * @return PublishSkillVersionResponse
     */
    @Override
    public CompletableFuture<PublishSkillVersionResponse> publishSkillVersion(PublishSkillVersionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("PublishSkillVersion").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/skills/{skillName}/versions/{skillVersion}/actions/publish").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(PublishSkillVersionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<PublishSkillVersionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Submits a single sandbox image rebuild for a specified managed agent. Existing sessions may be interrupted. An HTTP 200 response only indicates that the request is accepted. You must use the returned operationId to call GetSandboxRebuildOperation. Only an overall SUCCEEDED status indicates completion. Do not automatically resubmit the request if the query times out, returns UNKNOWN, or the result is unclear. You can specify the endpoint runtime version by using serviceEndpointId. If this parameter is omitted, the default latest runtime identity is used.</p>
     * 
     * @param request the request parameters of RebuildSandbox  RebuildSandboxRequest
     * @return RebuildSandboxResponse
     */
    @Override
    public CompletableFuture<RebuildSandboxResponse> rebuildSandbox(RebuildSandboxRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RebuildSandbox").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/managed-agents/{agentId}/sandboxes/{sandboxId}/rebuild").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RebuildSandboxResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RebuildSandboxResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Reverts a specified skill version to an editable draft for further modification.</p>
     * 
     * @param request the request parameters of RedraftSkillVersion  RedraftSkillVersionRequest
     * @return RedraftSkillVersionResponse
     */
    @Override
    public CompletableFuture<RedraftSkillVersionResponse> redraftSkillVersion(RedraftSkillVersionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RedraftSkillVersion").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/skills/{skillName}/versions/{skillVersion}/actions/redraft").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RedraftSkillVersionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RedraftSkillVersionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Returns HTTP 202 and a refresh ID. Use the capacity query API to retrieve the refresh results.</p>
     * 
     * @param request the request parameters of RefreshAgentFileUsage  RefreshAgentFileUsageRequest
     * @return RefreshAgentFileUsageResponse
     */
    @Override
    public CompletableFuture<RefreshAgentFileUsageResponse> refreshAgentFileUsage(RefreshAgentFileUsageRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RefreshAgentFileUsage").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/agents/{agentId}/file-space/usage/refresh").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RefreshAgentFileUsageResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RefreshAgentFileUsageResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Resets the logon password of a specified user.</p>
     * 
     * @param request the request parameters of ResetUserPassword  ResetUserPasswordRequest
     * @return ResetUserPasswordResponse
     */
    @Override
    public CompletableFuture<ResetUserPasswordResponse> resetUserPassword(ResetUserPasswordRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ResetUserPassword").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/users/actions/reset-password").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ResetUserPasswordResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ResetUserPasswordResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Resubmits the creation request for an existing image cache to recreate caches that have not been successfully created.</p>
     * <h3>Scope</h3>
     * <p>Pass regionId, workspaceId, and clientToken as query parameters, and use imageId to locate the cache. This operation targets ACR-sourced caches and revalidates the source repository authorization before submission.</p>
     * <h3>Query retry results</h3>
     * <p>A successful response indicates that a retry acceptance snapshot is returned, which does not mean the creation is complete. Query through <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetImageCache">GetImageCache</a>. READY indicates that the cache is ready. If the status is FAILED, check error.
     * Currently, clientToken is only validated to ensure it is not empty. It does not provide deduplication based on this identifier or guarantee the restoration of the original acceptance result.</p>
     * 
     * @param request the request parameters of RetryImageCache  RetryImageCacheRequest
     * @return RetryImageCacheResponse
     */
    @Override
    public CompletableFuture<RetryImageCacheResponse> retryImageCache(RetryImageCacheRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RetryImageCache").setMethod(HttpMethod.POST).setPathRegex("/image-caches/{imageId}/retry").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RetryImageCacheResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RetryImageCacheResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Only tasks in the FAILED state can be retried. In most cases, the original task ID is reused. If the previous failure was caused by an unavailable customer key, retrying after restoring authorization retains the failure record and returns a new task ID. Use the returned taskId to call GetMemoryTask and query the progress.</p>
     * 
     * @param request the request parameters of RetryMemoryTask  RetryMemoryTaskRequest
     * @return RetryMemoryTaskResponse
     */
    @Override
    public CompletableFuture<RetryMemoryTaskResponse> retryMemoryTask(RetryMemoryTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RetryMemoryTask").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/memorystores/{memoryStoreName}/memory-tasks/{taskId}/actions/retry").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RetryMemoryTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RetryMemoryTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Invalidates the specified memory while retaining its content. After revocation, the memory no longer participates in retrieval as a valid memory. You can query it by setting valid=false in ListMemories. Repeated revocations return a success response.</p>
     * 
     * @param request the request parameters of RevokeMemory  RevokeMemoryRequest
     * @return RevokeMemoryResponse
     */
    @Override
    public CompletableFuture<RevokeMemoryResponse> revokeMemory(RevokeMemoryRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("RevokeMemory").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/memorystores/{memoryStoreName}/memories/{memoryId}/actions/revoke").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(RevokeMemoryResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<RevokeMemoryResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Executes keyword, vector, or hybrid search on published and authorized results in a specified knowledge base. Search parameters take effect in the following order: the current request, the knowledge base search configuration, and system default values. Metadata filtering uses a JSON expression tree and does not accept OTS DSL or tenant fields. The actual number of results may be less than the topK value after filtering and permission verification. Phase I search provides eventual consistency. Newly published results can be searched after index synchronization. Reading candidates still verifies the current publish pointer and permissions.</p>
     * 
     * @param request the request parameters of SearchKnowledgeBase  SearchKnowledgeBaseRequest
     * @return SearchKnowledgeBaseResponse
     */
    @Override
    public CompletableFuture<SearchKnowledgeBaseResponse> searchKnowledgeBase(SearchKnowledgeBaseRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SearchKnowledgeBase").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/knowledge-bases/{knowledgeBaseId}/search").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SearchKnowledgeBaseResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SearchKnowledgeBaseResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Retrieves relevant memories semantically from a long-term memory store (MemoryStore) for an agent to obtain information required for subsequent tasks.</p>
     * 
     * @param request the request parameters of SearchMemories  SearchMemoriesRequest
     * @return SearchMemoriesResponse
     */
    @Override
    public CompletableFuture<SearchMemoriesResponse> searchMemories(SearchMemoriesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SearchMemories").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/memorystores/{memoryStoreName}/memories/search").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SearchMemoriesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SearchMemoriesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Submits a specified draft version of an agent template for review.
     * If no release pipeline is configured, the version is directly published online.</p>
     * 
     * @param request the request parameters of SubmitAgentSpecVersion  SubmitAgentSpecVersionRequest
     * @return SubmitAgentSpecVersionResponse
     */
    @Override
    public CompletableFuture<SubmitAgentSpecVersionResponse> submitAgentSpecVersion(SubmitAgentSpecVersionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SubmitAgentSpecVersion").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/agent-specs/{agentSpecName}/versions/{agentSpecVersion}/actions/submit").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SubmitAgentSpecVersionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SubmitAgentSpecVersionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Submits a specified draft version of a skill for review.</p>
     * 
     * @param request the request parameters of SubmitSkillVersion  SubmitSkillVersionRequest
     * @return SubmitSkillVersionResponse
     */
    @Override
    public CompletableFuture<SubmitSkillVersionResponse> submitSkillVersion(SubmitSkillVersionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SubmitSkillVersion").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/skills/{skillName}/versions/{skillVersion}/actions/submit").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SubmitSkillVersionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SubmitSkillVersionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Modifies the configuration of an access application in a workspace to adjust application integration and identity source settings.</p>
     * 
     * @param request the request parameters of UpdateAccessApplication  UpdateAccessApplicationRequest
     * @return UpdateAccessApplicationResponse
     */
    @Override
    public CompletableFuture<UpdateAccessApplicationResponse> updateAccessApplication(UpdateAccessApplicationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateAccessApplication").setMethod(HttpMethod.PATCH).setPathRegex("/workspaces/{workspaceId}/access-applications/{applicationId}").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateAccessApplicationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateAccessApplicationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates the ServiceEndpoint, enablement status, or channel behavior configuration bound to an IM channel.
     * At least one updatable field must be provided.</p>
     * 
     * @param request the request parameters of UpdateAgentIMChannel  UpdateAgentIMChannelRequest
     * @return UpdateAgentIMChannelResponse
     */
    @Override
    public CompletableFuture<UpdateAgentIMChannelResponse> updateAgentIMChannel(UpdateAgentIMChannelRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateAgentIMChannel").setMethod(HttpMethod.PUT).setPathRegex("/workspaces/{workspaceId}/agents/{agentId}/im-channels/{imChannelId}").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateAgentIMChannelResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateAgentIMChannelResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Replaces all access credentials for an IM channel to rotate keys or correct authentication configurations.
     * Submit complete new credentials. The response does not return secrets in plaintext.</p>
     * 
     * @param request the request parameters of UpdateAgentIMChannelCredential  UpdateAgentIMChannelCredentialRequest
     * @return UpdateAgentIMChannelCredentialResponse
     */
    @Override
    public CompletableFuture<UpdateAgentIMChannelCredentialResponse> updateAgentIMChannelCredential(UpdateAgentIMChannelCredentialRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateAgentIMChannelCredential").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/agents/{agentId}/im-channels/{imChannelId}/actions/update-credential").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateAgentIMChannelCredentialResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateAgentIMChannelCredentialResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates the business tags, version tags, and visibility scope of a specified agent template. Fields not passed remain unchanged.</p>
     * 
     * @param request the request parameters of UpdateAgentSpec  UpdateAgentSpecRequest
     * @return UpdateAgentSpecResponse
     */
    @Override
    public CompletableFuture<UpdateAgentSpecResponse> updateAgentSpec(UpdateAgentSpecRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateAgentSpec").setMethod(HttpMethod.PUT).setPathRegex("/workspaces/{workspaceId}/agent-specs/{agentSpecName}").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateAgentSpecResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateAgentSpecResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates the name, enabled status, tags, metadata, or chunking configuration of an asset. Modifying the chunking configuration triggers asynchronous reprocessing of the asset. Before new results are published, the original results of enabled assets remain retrievable. For assets in the FAILED state, only the name or enabled field can be modified.</p>
     * 
     * @param request the request parameters of UpdateAsset  UpdateAssetRequest
     * @return UpdateAssetResponse
     */
    @Override
    public CompletableFuture<UpdateAssetResponse> updateAsset(UpdateAssetRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateAsset").setMethod(HttpMethod.PATCH).setPathRegex("/workspaces/{workspaceId}/knowledge-bases/{knowledgeBaseId}/assets/{assetId}").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateAssetResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateAssetResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates the content or enabled status of a chunk by its logical sequence number. The opaque chunkToken returned by the query must be passed back. When only the enabled status is modified, Magic synchronously writes to OTS after reading the current published result, verifying the token, and fixing the target at the beginning of the request. Enabling or disabling is allowed when a published result exists and is not deleted, including the PENDING, PROCESSING, and FAILED states, without waiting for FC. New results published during this period are not followed, rolled back, or appended to avoid version conflicts after writing. New results are not guaranteed to inherit concurrent enable or disable operations. Indexes are synchronized asynchronously, and retrieval may experience brief delays. Modifying the content is only allowed in the COMPLETED state. Target vectors are calculated asynchronously and the complete result is published. You can query the current status, lastError, and publishedResultAvailable of the document by calling GetAsset. Content editing with the same clientToken idempotently replays the original result. An expired token at the beginning of the request returns Chunk.VersionConflict. Execution generations are managed only on the backend.</p>
     * 
     * @param request the request parameters of UpdateChunk  UpdateChunkRequest
     * @return UpdateChunkResponse
     */
    @Override
    public CompletableFuture<UpdateChunkResponse> updateChunk(UpdateChunkRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateChunk").setMethod(HttpMethod.PATCH).setPathRegex("/workspaces/{workspaceId}/knowledge-bases/{knowledgeBaseId}/assets/{assetId}/chunks/{chunkSeq}").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateChunkResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateChunkResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Synchronously enables or disables 1 to 100 chunks within the same asset. Each item requires chunkSeq, chunkToken, and enabled. Sequence numbers must be unique, and the request body is not supported. The request reads the currently published results at the start, validates all tokens, and fixes the targets. If any token has expired, the entire request returns Chunk.VersionConflict. Chunks can be enabled or disabled if they have published results and are not deleted, including those in the PENDING, PROCESSING, or FAILED state, without waiting for function compute (FC). New results published during this process are not followed, rolled back, or appended with post-write version conflicts. New results are not guaranteed to inherit concurrent enablement or disablement. Partial success is allowed for writes. Check results and failedCount. Indexes are synchronized asynchronously, and retrieval may experience brief delays. FC is not called, and clientToken or polling is not required.</p>
     * 
     * @param request the request parameters of UpdateChunks  UpdateChunksRequest
     * @return UpdateChunksResponse
     */
    @Override
    public CompletableFuture<UpdateChunksResponse> updateChunks(UpdateChunksRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateChunks").setMethod(HttpMethod.PATCH).setPathRegex("/workspaces/{workspaceId}/knowledge-bases/{knowledgeBaseId}/assets/{assetId}/chunks").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateChunksResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateChunksResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates the API key or service account key collection for an enabled QoderCLI connector.
     * When updating service account keys, the service matches existing keys by their id.</p>
     * 
     * @param request the request parameters of UpdateConnector  UpdateConnectorRequest
     * @return UpdateConnectorResponse
     */
    @Override
    public CompletableFuture<UpdateConnectorResponse> updateConnector(UpdateConnectorRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateConnector").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/connectors/{connectorName}/actions/update").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateConnectorResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateConnectorResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates the content, description, or MCP header application scope of a specified credential.</p>
     * <h3>Update rules</h3>
     * <p>You must modify at least one of the following: credential content, description, or application scope. If you only modify the application scope, you do not need to submit <code>credentialMetadata</code> or <code>description</code>.</p>
     * <ul>
     * <li>Omit <code>credentialMetadata</code>: The original credential content is retained. If provided, submit a JSON string based on the original credential type.</li>
     * <li>Omit <code>description</code>: The original description is retained.</li>
     * <li>The credential name and <code>credentialType</code> cannot be modified.</li>
     * </ul>
     * <h3>MCP header application scope</h3>
     * <p>Only <code>mcpHeader</code> supports updating the application scope. Do not submit <code>resourceScope</code> or <code>resourceRefs</code> for <code>apiKey</code>.</p>
     * <ul>
     * <li>Omit both the scope and the resource list: The original configuration is retained.</li>
     * <li>Submit <code>resourceRefs</code>: You must also submit <code>resourceScope</code>.</li>
     * <li><code>resourceScope=ALL</code>: Omit <code>resourceRefs</code>.</li>
     * <li><code>resourceScope=SPECIFIED</code>: Submit <code>resourceRefs</code>. An empty array <code>[]</code> is allowed during updates. For each item, specify <code>resourceType=mcpServer</code> and <code>resourceId</code>.</li>
     * </ul>
     * <h3>Query results</h3>
     * <p>After the update, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetCredential">GetCredential</a> to query the current configuration and the masked credential content.</p>
     * 
     * @param request the request parameters of UpdateCredential  UpdateCredentialRequest
     * @return UpdateCredentialResponse
     */
    @Override
    public CompletableFuture<UpdateCredentialResponse> updateCredential(UpdateCredentialRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateCredential").setMethod(HttpMethod.PUT).setPathRegex("/workspaces/{workspaceId}/credentials/{credentialId}").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateCredentialResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateCredentialResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates the deployment artifact or runtime configuration of a custom code or image agent to release new code, images, or configurations.</p>
     * <h3>Update rules</h3>
     * <p>Updates a custom code or image agent in a specified workspace. You must provide at least one top-level field to update. Omitted top-level fields retain their original configurations.
     * The update rules for each configuration are as follows.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Configuration</th>
     * <th>Update method and precautions</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>name</code></td>
     * <td>Omitted to retain the original name. It cannot be <code>null</code> or a blank string.</td>
     * </tr>
     * <tr>
     * <td><code>description</code></td>
     * <td>Omitted to retain the original description. Pass <code>null</code> to clear the description.</td>
     * </tr>
     * <tr>
     * <td><code>artifact</code></td>
     * <td>When submitting, specify <code>port</code> and the required fields for the selected source. To retain a custom startup command, also specify <code>entrypoint</code>. <code>code</code> and <code>container</code> are mutually exclusive.</td>
     * </tr>
     * <tr>
     * <td><code>runtime</code></td>
     * <td>If a complete configuration already exists, submit only the fields to be modified. When setting for the first time or resetting after clearing, you must submit both <code>compute</code> and <code>sessionPolicy</code>.</td>
     * </tr>
     * <tr>
     * <td><code>environment</code></td>
     * <td>The environment variable list is replaced as a whole. It must include all variables to be retained.</td>
     * </tr>
     * <tr>
     * <td><code>network</code></td>
     * <td>When submitting, omitted access items are treated as allowed. To retain access restrictions, specify both <code>accessInternet</code> and <code>accessVpc</code>.</td>
     * </tr>
     * <tr>
     * <td><code>healthCheck</code></td>
     * <td>When submitting, <code>port</code> is required. Other unspecified configurations use default values. Pass <code>null</code> to remove the health check.</td>
     * </tr>
     * <tr>
     * <td><code>logging</code></td>
     * <td>When submitting <code>logging.sls</code>, specify non-empty <code>project</code> and <code>logstore</code> at the same time.</td>
     * </tr>
     * <tr>
     * <td><code>protocol</code>, <code>ossMounts</code>, <code>agenticFsMounts</code></td>
     * <td>When submitting, the corresponding list is replaced as a whole. Pass <code>[]</code> to clear the corresponding list. <code>agenticFsMounts</code> does not accept <code>null</code>.</td>
     * </tr>
     * </tbody></table>
     * <h3>Deployment artifacts</h3>
     * <p>Three deployment methods are supported: code package, ACR image, and custom image. When updating or switching the deployment method, provide the configuration according to the target method.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Deployment method</th>
     * <th>Configuration requirements</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>ACR image</td>
     * <td>When updating the image tag, provide <code>artifact.port</code>, as well as <code>type=acr</code>, <code>instanceId</code>, <code>namespace</code>, <code>repo</code>, and <code>tag</code> in <code>artifact.container</code>. To retain a custom startup command, also provide <code>entrypoint</code>.</td>
     * </tr>
     * <tr>
     * <td>Custom image</td>
     * <td>Set <code>artifact.container.type=custom</code>, provide the complete <code>customImage</code>, and provide <code>clientToken</code> in the query parameters. When switching to this method, also specify <code>artifact.port</code>. Do not include ACR instance, namespace, repository, and tag fields in <code>container</code>.</td>
     * </tr>
     * <tr>
     * <td>Code package</td>
     * <td>Provide <code>artifact.port</code>, as well as <code>sourceUri</code>, <code>languageRuntime</code>, and <code>entrypoint</code> in <code>artifact.code</code>. Do not submit <code>container</code> at the same time.</td>
     * </tr>
     * <tr>
     * <td><strong>Custom image</strong></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <ul>
     * <li><code>customImage</code> must include the complete image address <code>image</code> and the independent pull network <code>pullNetwork</code>. The image address does not include a protocol or user information, and supports addresses with tags or summary.</li>
     * <li>For public network pulling, specify <code>pullNetwork.type=public</code> and do not include VPC fields. For VPC pulling, specify <code>type=vpc</code> and provide <code>vpcId</code>, <code>vSwitchId</code>, and <code>securityGroupId</code> at the same time. The image pull network and the agent runtime network are configured separately.</li>
     * <li>When repository authentication is required, provide non-empty <code>username</code> and <code>password</code> at the same time. For anonymous access, omit both. The response does not return the password.</li>
     * <li>Omitting the entire <code>customImage</code> retains the saved image source. Submit the complete object when updating the custom image source. You do not need to resubmit this object when only adjusting the runtime configuration.</li>
     * <li>Custom images and code packages do not support enabling <code>useImageCache</code>. The value in the final configuration must be <code>false</code>. When omitted for a custom image, it is treated as <code>false</code>. When switching to a code package, if the original configuration is <code>true</code>, you must explicitly change it to <code>false</code>. When updating other sources, omitting this field retains the original value.
     * <strong>Code package</strong></li>
     * <li>Supports ZIP or TAR.GZ. The compressed package size cannot exceed <code>500000000</code> bytes. Dependencies are packaged by the caller. The platform does not execute online building or dependency installation.</li>
     * <li>Query available <code>languageRuntime</code> values through <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/ListAgentCodeRuntimes">ListAgentCodeRuntimes</a>.</li>
     * <li><code>sourceUri</code> supports <code>oss://</code> addresses or HTTPS object addresses of standard OSS public domain names, including signed URLs.</li>
     * <li>For local code packages, first call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetAgentCodePackageUploadUrl">GetAgentCodePackageUploadUrl</a>, upload the file according to the response information, and then submit the returned <code>sourceUri</code>.</li>
     * <li>The new source verifies read permissions, objects, and sizes before acceptance, and transfers them to a fixed platform copy. If the transfer fails, the current agent configuration is not saved. Normal updates can reuse the saved fixed code package address.</li>
     * </ul>
     * <h3>Runtime configuration and elasticity</h3>
     * <p>If a complete configuration already exists, you can update <code>compute</code>, <code>sessionPolicy</code>, or <code>hpa</code> individually. The server validates after merging. Unsubmitted fields retain their original values. Explicitly passing <code>runtime</code> as <code>null</code> purges the entire runtime configuration.
     * For Router and hybrid entry points, switch the elasticity switch of the default endpoint through <code>UpdateServiceEndpoint</code>. When you invoke this operation, omit <code>enabled</code> or keep the original value. Direct switching returns <code>InvalidParameter.Runtime.Hpa.Enabled</code>. Pure <code>GATEWAY_API</code> default entry points can be switched through this operation.
     * To be compatible with legacy forms, when the Router and hybrid entry points submit <code>runtime.compute.computeClass</code>, <code>hpa.enabled=true</code>, and the following four non-empty fields in the table at the same time, the server retains the original switch. If the original switch is turned off, it remains turned off after a successful update. If the default endpoint already has an independent elastic policy, the original upper and lower limits of the number of instances are also retained.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>hpa field</th>
     * <th>Update rule</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>minSandboxCount</code></td>
     * <td>The lower limit of the number of instances. Valid values: 0 to 100. It cannot exceed the upper limit.</td>
     * </tr>
     * <tr>
     * <td><code>maxSandboxCount</code></td>
     * <td>The upper limit of the number of instances. Valid values: 0 to 100. It cannot be less than the lower limit.</td>
     * </tr>
     * <tr>
     * <td><code>maxConcurrentSessionsPerSandbox</code></td>
     * <td>The upper limit of the number of concurrent sessions per instance. Valid values: 1 to 100. Explicitly passing <code>null</code> restores it to 20.</td>
     * </tr>
     * <tr>
     * <td><code>sessionTtlSeconds</code></td>
     * <td>The idle timeout of a session. Valid values: 20 to 86400 seconds. Explicitly passing <code>null</code> restores it to 600 seconds.</td>
     * </tr>
     * <tr>
     * <td>The upper and lower limits of the number of instances are configuration values. Query the current number of instances through <code>sandboxPhaseCounts</code>.</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>When <code>sessionPolicy.type=ISOLATED_HEADER_FIELD</code>, you must specify a valid HTTP request header name <code>headerName</code>. Do not specify <code>headerName</code> for other session policies.</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Network and mounts</h3>
     * <p>Omitting the entire <code>network</code> retains the original configuration. When submitting this object, omitted access items are treated as allowed on the agent side. Actual access is restricted by the workspace network configuration.
     * To retain the original restrictions, submit both <code>accessInternet.enabled</code> and <code>accessVpc.enabled</code> at the same time. Do not submit only one of them.
     * The total number of <code>ossMounts</code> and <code>agenticFsMounts</code> cannot exceed 10. When updating either list, you must include all mount items to be retained in that list. The two lists are updated separately. <code>agenticFsMounts=[]</code> can clear AgenticFS mounts. You cannot use <code>null</code> to clear them.
     * In this operation, ACR images, custom images, and code packages all use the same user mount target rules: <code>mountPath</code> is an absolute path in the container, such as <code>/data/train</code>. It must not conflict with platform reserved directories. Mount targets must not be duplicated or form parent-child directory overrides.</p>
     * <h3>Environment variables</h3>
     * <p>Omitting the entire <code>environment</code> retains the original configuration. When submitting <code>environment.variables</code>, the original list is replaced as a whole with the current list. It must include all variables to be retained.
     * The following methods all clear the environment variables configured by the user:</p>
     * <ul>
     * <li><code>environment.variables=[]</code>.</li>
     * <li><code>environment=null</code>.</li>
     * <li>Submitting <code>environment</code> but omitting <code>variables</code>, such as <code>environment={}</code>.
     * Variable names must be non-empty and unique in the list. Variable values must be strings. Empty strings are allowed.</li>
     * </ul>
     * <h3>Health check and logging</h3>
     * <p>Omitting the entire <code>healthCheck</code> retains the original configuration. Passing <code>null</code> removes the health check. When submitting this object, <code>port</code> is required. Other unspecified items use the following default values.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Default value</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>path</code></td>
     * <td><code>/healthz</code></td>
     * </tr>
     * <tr>
     * <td><code>intervalSeconds</code></td>
     * <td><code>10</code> seconds</td>
     * </tr>
     * <tr>
     * <td><code>timeoutSeconds</code></td>
     * <td><code>2</code> seconds</td>
     * </tr>
     * <tr>
     * <td><code>unhealthyThreshold</code></td>
     * <td><code>3</code> times</td>
     * </tr>
     * <tr>
     * <td>The health check port ranges from 1 to 65535. Health Check Interval, timeout period, and failure threshold must be positive integers, and the timeout period must be less than Health Check Interval. Do not submit <code>healthyThreshold</code>.</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>When configuring log delivery, <code>logging.sls.project</code> and <code>logging.sls.logstore</code> must be provided at the same time and cannot be empty.</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Asynchronous results and retries</h3>
     * <p><code>success=true</code> indicates that the update request has been accepted. Call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetCustomAgent">GetCustomAgent</a> to query the configuration processing result.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Purpose</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>latestSpecVersion</code></td>
     * <td>The latest expected configuration version.</td>
     * </tr>
     * <tr>
     * <td><code>effectiveSpecVersion</code></td>
     * <td>The configuration version that took effect most recently. It can be omitted or null before the first time it takes effect.</td>
     * </tr>
     * <tr>
     * <td><code>latestVersionStatus</code></td>
     * <td>The processing status of the latest expected configuration version.</td>
     * </tr>
     * <tr>
     * <td><code>latestExecutionError</code></td>
     * <td>The reason why the latest configuration is waiting for a retry or fails to execute, and whether it is automatically retried.</td>
     * </tr>
     * <tr>
     * <td><code>status</code></td>
     * <td>The overall status of the agent.</td>
     * </tr>
     * <tr>
     * <td><code>sandboxPhaseCounts</code></td>
     * <td>A snapshot of the number of instances counted by phase.</td>
     * </tr>
     * <tr>
     * <td>When <code>latestVersionStatus</code> is <code>pending</code>, <code>processing</code>, or <code>waiting_retry</code>, you can continue to query later. <code>succeeded</code> indicates that the configuration is processed successfully. When it is <code>failed</code>, troubleshoot the configuration based on <code>latestExecutionError</code>.</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>When explicitly submitting <code>customImage</code> or explicitly setting <code>artifact.container.type=custom</code>, you must provide <code>clientToken</code> in the query parameters. You can also optionally pass this parameter when updating ACR images or code packages to reuse the acceptance result of the same submission. The identifier is 1 to 128 characters in length and allows letters, digits, periods, underscores, colons, and hyphens.</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>When retrying the same submission, reuse the original <code>clientToken</code>. The server returns the existing acceptance result based on the tenant, workspace, and this identifier. Use a new identifier when modifying the submission content.</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of UpdateCustomAgent  UpdateCustomAgentRequest
     * @return UpdateCustomAgentResponse
     */
    @Override
    public CompletableFuture<UpdateCustomAgentResponse> updateCustomAgent(UpdateCustomAgentRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateCustomAgent").setMethod(HttpMethod.PUT).setPathRegex("/workspaces/{workspaceId}/custom-agents/{agentId}").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateCustomAgentResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateCustomAgentResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates the model, instruction, tool, or skill configurations saved on the platform for a managed agent to adjust its capability configurations after integration.</p>
     * <h3>Update rules</h3>
     * <p>Provide at least one updatable field. Omitted top-level fields retain their original configurations. You can set description to null to clear the description. The tools and skills fields are replaced in their entirety upon submission. You must include the items that you want to retain. Pass [] to clear the corresponding explicit lists.</p>
     * <h3>Switch model sources</h3>
     * <ul>
     * <li>To switch to PLATFORM, provide modelSource=PLATFORM and a valid model configuration, including the model connection ID and model name.</li>
     * <li>To switch to RUNTIME, change the Settings to modelSource=RUNTIME and do not commit the platform model. The original platform model configuration is removed when the source is switched.
     * When a template is used, configurations such as instructions that belong to the template are read from the template. A successful update indicates that the request is accepted. Invoke <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetExternalAgent">GetExternalAgent</a> to query the configuration version and external accessed state. The clientToken parameter does not provide idempotency guarantees at this time.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateExternalAgent  UpdateExternalAgentRequest
     * @return UpdateExternalAgentResponse
     */
    @Override
    public CompletableFuture<UpdateExternalAgentResponse> updateExternalAgent(UpdateExternalAgentRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateExternalAgent").setMethod(HttpMethod.PUT).setPathRegex("/workspaces/{workspaceId}/external-agents/{agentId}").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateExternalAgentResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateExternalAgentResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Modifies the logon or address book configurations of a bound enterprise identity provider to update enterprise application credentials, adjust synchronized departments, or configure custom single sign-on (SSO).</p>
     * <h3>Select the configurations to modify</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Identity provider</th>
     * <th>Updatable content</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>DingTalk (DingTalk), Lark (Feishu)</td>
     * <td>Enterprise application credentials metadata, logon switch loginEnabled, address book change synchronization switch syncEnabled, and synchronization scope syncScope. You must submit at least one item.</td>
     * </tr>
     * <tr>
     * <td>WeCom (WeCom)</td>
     * <td>Self-built application credentials, proxy server URL, QR code logon switch, address book synchronization switch, and incremental callback credentials.</td>
     * </tr>
     * <tr>
     * <td>Custom identity provider (CustomSSO)</td>
     * <td>Logon protocol protocol (SAML or OIDC), the corresponding saml or oidc configuration for the protocol, and logon switch loginEnabled. SAML and OIDC are mutually exclusive logon protocols. SCIM-based user synchronization is configured independently through <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/UpdateIdentityProviderSCIM">UpdateIdentityProviderSCIM</a>.</td>
     * </tr>
     * </tbody></table>
     * <h3>Update DingTalk or Lark</h3>
     * <p>metadata is updated by field: submit only the fields that need to be modified. Omitted fields and existing keys remain unchanged. The provided values must be non-empty strings. When you enable address book change synchronization, the configuration must include encryptKey and verificationToken.
     * To adjust synchronized departments:
     * <strong>Step 1:</strong> Query and select departments by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/ListIdentityProviderDepartments">ListIdentityProviderDepartments</a>.
     * <strong>Step 2:</strong> Save syncScope by calling this operation. If you omit this field or pass null, the current scope is retained.
     * <strong>Step 3:</strong> Wait for the configuration processing to complete by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetIdentityProvider">GetIdentityProvider</a>, and then call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/CreateIdentityProviderSyncJob">CreateIdentityProviderSyncJob</a> to synchronize users based on the new scope.
     * Saving the scope does not automatically trigger a full synchronization. syncEnabled controls subsequent address book change events. The initial synchronization and manual synchronization are executed separately.</p>
     * <h3>Update WeCom</h3>
     * <p>Set the path parameter identityProviderType to WeCom. Use loginEnabled to control WeCom QR code logon and syncEnabled to control address book synchronization. You can update the two switches separately. WeCom does not support specifying the synchronization scope by department. Omit syncScope.
     * When you update metadata, submit only the fields that need to be modified. Omitted fields retain the saved values. Do not pass null, empty strings, strings with only spaces, or the key masks displayed in the console. The response does not return the plaintext of keys.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>metadata field</th>
     * <th>Description</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>corpId</td>
     * <td>The enterprise ID in the &quot;My Enterprise&quot; section of the WeCom management console.</td>
     * </tr>
     * <tr>
     * <td>agentId</td>
     * <td>The AgentId on the details page of the WeCom self-built application. Pass it as a string.</td>
     * </tr>
     * <tr>
     * <td>appSecret</td>
     * <td>The secret of the self-built application, which is used for application authorization.</td>
     * </tr>
     * <tr>
     * <td>proxyUrl</td>
     * <td>The HTTP or HTTPS base URL used to proxy WeCom API requests. Use HTTPS, such as <a href="https://proxy.example.com">https://proxy.example.com</a>. Do not enter the address book callback path.</td>
     * </tr>
     * <tr>
     * <td>contactSyncSecret</td>
     * <td>The secret in &quot;Management Tools &gt; Address Book Synchronization&quot; of WeCom. Configure it separately from the secret of the self-built application.</td>
     * </tr>
     * <tr>
     * <td>callbackToken</td>
     * <td>When you configure incremental synchronization, enter the token of the WeCom address book event receiving server to verify the callback signature.</td>
     * </tr>
     * <tr>
     * <td>encodingAesKey</td>
     * <td>When you configure incremental synchronization, enter the 43-character EncodingAESKey in the same server configuration to decrypt callback messages.</td>
     * </tr>
     * <tr>
     * <td>The first five configurations must be retained after the update. When you receive incremental events, the two callback credentials must be consistent with those on the WeCom side. If existing credentials are not changed, you can omit them. When you configure callbacks for the first time, generate the two credentials on the WeCom side first, call this operation to save them, confirm the update success by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetIdentityProvider">GetIdentityProvider</a>, and then save the callback configuration on the WeCom side.</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Configure SAML single sign-on</h3>
     * <p>CustomSSO uses the SAML protocol to allow users to log on through the enterprise identity system. First, obtain the access information of AgentCore by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetIdentityProviderServiceProvider">GetIdentityProviderServiceProvider</a> and configure it in the enterprise identity system. Then, enter the enterprise-side information in saml.
     * Choose one of the following two methods:</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Method</th>
     * <th>Required configurations</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Import metadata</td>
     * <td>metadataXml: a single IdP metadata XML text exported from the enterprise identity provider. The maximum size is 1 MiB. Enter the XML content instead of the download URL or file path.</td>
     * </tr>
     * <tr>
     * <td>Manual entry</td>
     * <td>Provide entityId, loginUrl, bindingType, and x509Certificates at the same time. Use an HTTPS logon URL and a valid signing certificate. Set bindingType to HTTP-Redirect or HTTP-POST. You can provide up to two certificates.</td>
     * </tr>
     * <tr>
     * <td>The entityId cannot be changed after it is saved. If the XML contains both binding methods at the same time, HTTP-POST and its corresponding URL are used first.</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>After you save the configuration, set loginEnabled=true to enable logon. You can also enable it when you submit a valid SAML configuration. Setting it to false disables logon and retains the existing configuration.</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Configure OIDC single sign-on</h3>
     * <ol>
     * <li>First, obtain the Redirect URI by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetIdentityProviderServiceProvider">GetIdentityProviderServiceProvider</a> (protocol=OIDC) and configure it as the web callback URL of the enterprise IdP as is. Do not use loginCallbackUrl instead of the OIDC Redirect URI.</li>
     * <li>Submit protocol=OIDC and the oidc configuration, including the issuer issuer, client identifier clientId, client authentication method clientAuthMethod, and the Discovery URL or corresponding endpoints. When you use Discovery, you can omit the manual endpoints provided by Discovery. scopes must include openid.</li>
     * <li>When you use client secret authentication, submit clientSecret. The secret is used only as sensitive input and is not echoed in the response. When you use private key JWT, enter the corresponding client private key.</li>
     * <li>ssoMappingClaim is used to associate existing synchronized users. For example, when Microsoft Entra ID uses oid, the SCIM externalId should be mapped to the objectId of the user in the same tenant. SCIM requires actual user provisioning, and OIDC does not automatically import the address book.</li>
     * <li>After the configuration and user synchronization are ready, enable logon through loginEnabled. After the submission is accepted, continue to query the status by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetIdentityProvider">GetIdentityProvider</a>, and verify the actual logon and synchronization results separately.</li>
     * </ol>
     * <h3>Confirm that the configuration takes effect</h3>
     * <p>After the request is accepted, UPDATING is usually returned. Query the progress by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetIdentityProvider">GetIdentityProvider</a>. READY indicates that the configuration processing is complete. If it fails, check the returned status and configuration.
     * If the request times out, query the current configuration and processing status first, and then decide whether to retry. Query the SCIM processing result by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetIdentityProviderSCIM">GetIdentityProviderSCIM</a>.</p>
     * 
     * @param request the request parameters of UpdateIdentityProvider  UpdateIdentityProviderRequest
     * @return UpdateIdentityProviderResponse
     */
    @Override
    public CompletableFuture<UpdateIdentityProviderResponse> updateIdentityProvider(UpdateIdentityProviderRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateIdentityProvider").setMethod(HttpMethod.PUT).setPathRegex("/workspaces/{workspaceId}/identity-providers/{identityProviderType}").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateIdentityProviderResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateIdentityProviderResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Enables or disables SCIM user synchronization for AgentCore. When enabled, the system performs a full import of existing users from the shared user pool into the workspace. Users in the user pool are provisioned by the enterprise identity system through SCIM.</p>
     * <h3>Preparations</h3>
     * <p><strong>Step 1:</strong> Call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/PrepareIdentityProviderSCIM">PrepareIdentityProviderSCIM</a> to enable the receiving endpoint and obtain the receiving URL and a valid token.
     * <strong>Step 2:</strong> Complete the SCIM configuration, connection test, and user assignment in the enterprise identity system.
     * <strong>Step 3:</strong> Call this operation and set <code>syncEnabled</code> to <code>true</code>.</p>
     * <pre><code class="language-http">PUT /workspaces/{workspaceId}/scim-provisioning
     * {&quot;syncEnabled&quot;:true}
     * </code></pre>
     * <p>When the enablement task runs, the system checks whether the receiving endpoint is enabled and whether valid credentials exist. If the enterprise identity system has not provisioned any users, the initial import may succeed but contain no user records.</p>
     * <h3>Impact of disabling</h3>
     * <p>Setting <code>syncEnabled</code> to <code>false</code> disables user synchronization and the upstream SCIM receiving endpoint. Imported users, existing credentials, and the SAML logon configuration are retained.
     * To re-enable the feature later, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/PrepareIdentityProviderSCIM">PrepareIdentityProviderSCIM</a> to prepare the receiving endpoint before you enable synchronization.</p>
     * <h3>Verify operation results</h3>
     * <p>After this operation accepts the request, it runs the enablement or disablement task in the background. You can query the progress by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetIdentityProviderSCIM">GetIdentityProviderSCIM</a>:</p>
     * <ul>
     * <li><code>syncEnabled</code>: Indicates whether synchronization is expected to be enabled or disabled.</li>
     * <li><code>operationStatus</code>: Indicates the execution result of the most recent operation.</li>
     * <li>The <code>status</code> field in the query response comprehensively indicates the current stage of SCIM, such as pending configuration, processing, available, or disabled.
     * If the operation fails, the saved <code>syncEnabled</code> value is not automatically rolled back. Check the configuration based on the operation results before you decide on subsequent actions.</li>
     * </ul>
     * 
     * @param request the request parameters of UpdateIdentityProviderSCIM  UpdateIdentityProviderSCIMRequest
     * @return UpdateIdentityProviderSCIMResponse
     */
    @Override
    public CompletableFuture<UpdateIdentityProviderSCIMResponse> updateIdentityProviderSCIM(UpdateIdentityProviderSCIMRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateIdentityProviderSCIM").setMethod(HttpMethod.PUT).setPathRegex("/workspaces/{workspaceId}/scim-provisioning").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateIdentityProviderSCIMResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateIdentityProviderSCIMResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates the name, description, chunking configuration, or retrieval configuration of a knowledge base. The configuration mode (configurationMode), upload type, metadata definition, embedding model, and embedding dimensions cannot be modified after creation. Modifying the chunking configuration is not supported in intelligent mode. In custom mode, the new chunking configuration applies only to subsequently uploaded or reprocessed assets and does not automatically reprocess existing assets.</p>
     * 
     * @param request the request parameters of UpdateKnowledgeBase  UpdateKnowledgeBaseRequest
     * @return UpdateKnowledgeBaseResponse
     */
    @Override
    public CompletableFuture<UpdateKnowledgeBaseResponse> updateKnowledgeBase(UpdateKnowledgeBaseRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateKnowledgeBase").setMethod(HttpMethod.PATCH).setPathRegex("/workspaces/{workspaceId}/knowledge-bases/{knowledgeBaseId}").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateKnowledgeBaseResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateKnowledgeBaseResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates the model, instructions, skills, or runtime configuration of a managed Harness agent to adjust the capabilities and runtime behavior of an existing agent.</p>
     * <h3>Update rules</h3>
     * <p>At least one updatable field must be provided. Omitted top-level fields retain their original configuration. You can set <code>description=null</code> to clear the description.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Configuration</th>
     * <th>Update method</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>harness</code></td>
     * <td>The type cannot be changed. When updating the qodercli account binding, keep the original <code>type</code> and submit the corresponding <code>configuration</code>.</td>
     * </tr>
     * <tr>
     * <td><code>model</code></td>
     * <td>Provide a model configuration that matches the current Harness. For qwenpaw, specify the model connection ID and model name. For qodercli, use the available model identifier of the connector.</td>
     * </tr>
     * <tr>
     * <td><code>runtime</code></td>
     * <td>If a complete configuration already exists, submit only the fields to be modified. When setting for the first time or resetting after clearing, you must submit both <code>compute</code> and <code>sessionPolicy</code>.</td>
     * </tr>
     * <tr>
     * <td><code>tools</code>, <code>skills</code>, <code>promptVariables</code>, <code>subAgents</code></td>
     * <td>The corresponding list is entirely replaced upon submission and must include the items to be retained. Pass <code>[]</code> to clear the corresponding explicit list.</td>
     * </tr>
     * <tr>
     * <td><code>environment</code></td>
     * <td>The variable list and credential reference list are entirely replaced respectively. Submit the items to be retained together.</td>
     * </tr>
     * <tr>
     * <td><code>network</code></td>
     * <td>Specify both <code>accessInternet.enabled</code> and <code>accessVpc.enabled</code> upon submission.</td>
     * </tr>
     * <tr>
     * <td><code>ossMounts</code>, <code>agenticFsMounts</code></td>
     * <td>Entirely replaced respectively. Pass <code>[]</code> to clear the corresponding list. <code>agenticFsMounts</code> does not accept <code>null</code>.</td>
     * </tr>
     * </tbody></table>
     * <h3>Harness, templates, and skills</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Harness</th>
     * <th>Model and connector configuration</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>qwenpaw</code></td>
     * <td>This type is used by default if <code>harness</code> is omitted during creation. Set <code>model.modelConnectionId</code> to the workspace model connection ID, and <code>model.modelName</code> to the name of the model created under this connection.</td>
     * </tr>
     * <tr>
     * <td><code>qodercli</code></td>
     * <td>The qodercli Connector must be enabled in the workspace. Set <code>model.modelConnectionId</code> to the model identifier returned by <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/ListConnectorModels">ListConnectorModels</a>. <code>model.modelName</code> can be omitted.</td>
     * </tr>
     * <tr>
     * <td><code>harness</code> is an object, such as <code>{&quot;type&quot;:&quot;qwenpaw&quot;}</code>. For qodercli, set <code>harness.configuration.connectorServiceAccountKey</code> to the account key record ID returned by <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/ListConnectors">ListConnectors</a>, not the original Service Account Key. This field can be omitted if there is only one key record, but must be specified if there are multiple records. <code>connectorServiceAccountName</code> is the account name. Do not specify these two binding fields for qwenpaw.</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td><code>skills</code> uses the Skill names in the workspace AI Registry. If <code>sourceType=REFERENCE</code>, the version is referenced by <code>versionSelector</code>: use <code>LABEL</code> with a tag name, or <code>VERSION</code> with a specific version number. If the selector is omitted, <code>LABEL/latest</code> is used. If <code>sourceType=STATIC</code>, static files bundled with the package are used, and no version selector is provided.</td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>For <code>template.aiRegistry</code>, specify the agent template name and an optional version. If the version is omitted during creation, the published version is resolved and fixed. When a template is used, <code>instruction</code>, <code>promptVariables</code>, and <code>subAgents</code> are derived from the template, and the corresponding fields in the current request do not take effect. Explicit Skills and template Skills are recorded separately. You can query the target and effective versions through <code>configuredSkills</code> and <code>skills</code>.</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Elasticity and instances</h3>
     * <p>If a complete configuration already exists, you can update <code>compute</code>, <code>sessionPolicy</code>, or <code>hpa</code> individually. The server validates the merged configuration, and uncommitted fields retain their original values. Explicitly passing <code>runtime</code> as <code>null</code> purges the entire runtime configuration.
     * For Router and hybrid ingress, switch the elasticity toggle of the default endpoint through <code>UpdateServiceEndpoint</code>. Omit <code>enabled</code> or keep its original value when you invoke this operation. Directly switching it returns <code>InvalidParameter.Runtime.Hpa.Enabled</code>. The default ingress of pure <code>GATEWAY_API</code> can be switched through this operation.
     * To be compatible with legacy forms, when committing <code>runtime.compute.computeClass</code>, <code>hpa.enabled=true</code>, and the four non-empty fields in the following table simultaneously for the Router and hybrid ingress, the server retains the original toggle. If the original toggle is shutdown, it remains shutdown after a successful update. If the default endpoint already has an independent elastic policy, the original upper and lower limits of the instance count are also retained.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>hpa field</th>
     * <th>Update rule</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>minSandboxCount</code></td>
     * <td>The lower limit of the instance count. Valid values: 0 to 100. It cannot exceed the upper limit.</td>
     * </tr>
     * <tr>
     * <td><code>maxSandboxCount</code></td>
     * <td>The upper limit of the instance count. Valid values: 0 to 100. It cannot be less than the lower limit.</td>
     * </tr>
     * <tr>
     * <td><code>maxConcurrentSessionsPerSandbox</code></td>
     * <td>The upper limit of concurrent sessions per instance. Valid values: 1 to 100. Explicitly passing <code>null</code> recovers it to 20.</td>
     * </tr>
     * <tr>
     * <td><code>sessionTtlSeconds</code></td>
     * <td>The idle timeout of a session. Valid values: 20 to 86400 seconds. Explicitly passing <code>null</code> recovers it to 600 seconds.</td>
     * </tr>
     * <tr>
     * <td>When modifying only instructions, models, or skills, you can omit the entire <code>runtime</code>, and the original runtime configuration remains unchanged. The upper and lower limits of the instance count are configuration borders. Query the actual count through <code>sandboxPhaseCounts</code>.</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Environment and mounts</h3>
     * <p>Omitting the entire <code>environment</code> retains the original configuration. Submitting <code>environment={}</code> or <code>environment=null</code> clears the environment configuration. Environment variable values must be strings, and variable names must be non-empty and unique.
     * The total number of <code>ossMounts</code> and <code>agenticFsMounts</code> cannot exceed 10. The mount target <code>mountPath</code> uses an absolute path within the container, such as <code>/data/train</code>. It cannot conflict with platform-reserved directories, nor can it be duplicated or form parent-child directory overrides.
     * The <code>path</code> for OSS mounts must be a non-empty directory prefix within the bucket. For AgenticFS mounts, <code>server</code> is the AccessPoint domain name, without a protocol, port, or path. <code>path</code> is an existing non-empty relative directory within the AccessPoint, and the root directory of the AccessPoint cannot be mounted. <code>readOnly</code> defaults to <code>false</code> if omitted.</p>
     * <h3>Query update results</h3>
     * <p>A successful response indicates that the update request has been accepted. Call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetManagedAgent">GetManagedAgent</a> to query <code>latestSpecVersion</code>, <code>latestVersionStatus</code>, <code>status</code>, and <code>sandboxPhaseCounts</code> to confirm the configuration processing and instance status. <code>clientToken</code> currently does not provide idempotency guarantees.</p>
     * 
     * @param request the request parameters of UpdateManagedAgent  UpdateManagedAgentRequest
     * @return UpdateManagedAgentResponse
     */
    @Override
    public CompletableFuture<UpdateManagedAgentResponse> updateManagedAgent(UpdateManagedAgentRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateManagedAgent").setMethod(HttpMethod.PUT).setPathRegex("/workspaces/{workspaceId}/managed-agents/{agentId}").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateManagedAgentResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateManagedAgentResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates the address, description, authentication, or Swagger configuration of an MCP service. The service type and protocol cannot be modified after creation.
     * The update process is executed asynchronously. After submission, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetMcp">GetMcp</a> to query the processing result. The clientToken parameter does not currently provide idempotency guarantees. If the request result is not confirmed, query the current configuration and status first.</p>
     * 
     * @param request the request parameters of UpdateMcp  UpdateMcpRequest
     * @return UpdateMcpResponse
     */
    @Override
    public CompletableFuture<UpdateMcpResponse> updateMcp(UpdateMcpRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateMcp").setMethod(HttpMethod.PUT).setPathRegex("/workspaces/{workspaceId}/mcp-servers/{mcpServerId}").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateMcpResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateMcpResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates parameters based on the marketplace template bound to the MCP service to adjust the configuration of the templated service.
     * Updates the parameters exposed by the schema using the same template version bound during MCP creation, without upgrading the template version.</p>
     * 
     * @param request the request parameters of UpdateMcpTemplateConfig  UpdateMcpTemplateConfigRequest
     * @return UpdateMcpTemplateConfigResponse
     */
    @Override
    public CompletableFuture<UpdateMcpTemplateConfigResponse> updateMcpTemplateConfig(UpdateMcpTemplateConfigRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateMcpTemplateConfig").setMethod(HttpMethod.PUT).setPathRegex("/workspaces/{workspaceId}/mcp-servers/{mcpServerId}/template-config").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateMcpTemplateConfigResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateMcpTemplateConfigResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates the text or metadata of a long-term memory based on the memory ID.</p>
     * 
     * @param request the request parameters of UpdateMemory  UpdateMemoryRequest
     * @return UpdateMemoryResponse
     */
    @Override
    public CompletableFuture<UpdateMemoryResponse> updateMemory(UpdateMemoryRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateMemory").setMethod(HttpMethod.PUT).setPathRegex("/workspaces/{workspaceId}/memorystores/{memoryStoreName}/memories/{memoryId}").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateMemoryResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateMemoryResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates the name, description, enabled status, or extraction strategy of a memory rule. You must specify at least one field to update. Unspecified fields remain unchanged.</p>
     * 
     * @param request the request parameters of UpdateMemoryRule  UpdateMemoryRuleRequest
     * @return UpdateMemoryRuleResponse
     */
    @Override
    public CompletableFuture<UpdateMemoryRuleResponse> updateMemoryRule(UpdateMemoryRuleRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateMemoryRule").setMethod(HttpMethod.PUT).setPathRegex("/workspaces/{workspaceId}/memorystores/{memoryStoreName}/memory-rules/{ruleId}").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateMemoryRuleResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateMemoryRuleResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates the mutable configurations of a long-term memory store to adjust the settings of an existing memory store.</p>
     * 
     * @param request the request parameters of UpdateMemoryStore  UpdateMemoryStoreRequest
     * @return UpdateMemoryStoreResponse
     */
    @Override
    public CompletableFuture<UpdateMemoryStoreResponse> updateMemoryStore(UpdateMemoryStoreRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateMemoryStore").setMethod(HttpMethod.PUT).setPathRegex("/workspaces/{workspaceId}/memorystores/{memoryStoreName}").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateMemoryStoreResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateMemoryStoreResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates the description, context length, maximum output length, or capability configuration of a model.</p>
     * <h3>Update rules</h3>
     * <ul>
     * <li>Provide at least one non-<code>null</code> field among <code>description</code>, <code>contextSize</code>, <code>maxTokens</code>, and <code>capabilities</code>.</li>
     * <li>Omitted fields or fields passed as <code>null</code> retain their original values.</li>
     * <li>The <code>capabilities</code> object is replaced as a whole. Unsubmitted capabilities within the object are treated as <code>false</code>.</li>
     * </ul>
     * <h3>Impact on agents</h3>
     * <p>After <code>contextSize</code>, <code>maxTokens</code>, or <code>capabilities</code> actually change, the platform asynchronously refreshes the managed Harness agents that reference this model, as well as the managed agents that use platform models (<code>modelSource=PLATFORM</code>). Modifying only the description or repeatedly submitting the same configuration does not trigger a refresh.
     * A successful response indicates that the model configuration has been saved. Verify the configuration by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetModel">GetModel</a>, and then check whether the configuration takes effect by calling the corresponding agent details API operation.</p>
     * 
     * @param request the request parameters of UpdateModel  UpdateModelRequest
     * @return UpdateModelResponse
     */
    @Override
    public CompletableFuture<UpdateModelResponse> updateModel(UpdateModelRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateModel").setMethod(HttpMethod.PUT).setPathRegex("/workspaces/{workspaceId}/models/{modelId}").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateModelResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateModelResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates the mutable configurations of a specified model connection and resubmits the publishing task. The invocation protocol cannot be modified after creation.
     * The request body must contain at least one non-null update field. Omitted fields or fields set to null retain their original values. When apiKeys is submitted, the provided list completely replaces all existing keys.</p>
     * 
     * @param request the request parameters of UpdateModelConnection  UpdateModelConnectionRequest
     * @return UpdateModelConnectionResponse
     */
    @Override
    public CompletableFuture<UpdateModelConnectionResponse> updateModelConnection(UpdateModelConnectionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateModelConnection").setMethod(HttpMethod.PUT).setPathRegex("/workspaces/{workspaceId}/model-connections/{connectionId}").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateModelConnectionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateModelConnectionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates the name, bound version, authentication method, or elastic policy of a service endpoint. The top-level agentVersion is used to rebind the runtime source of the service endpoint. Router-type service endpoints and DEFAULT service endpoints of the GATEWAY_API_WITH_VPC_INGRESS or GATEWAY_API_WITH_PUBLIC_INGRESS type support independent operation. Rebinding or changing the elastic policy triggers an independent deployment of the service endpoint. DEFAULT service endpoints of the GATEWAY_API type support rebinding the agentVersion to switch to the target version within the namespace of the original gateway runtime instance. If the original gateway runtime instance is unavailable, ServiceEndpointTargetNotReady is returned. This type does not support elasticity updates. If updateElasticity is set to true, InvalidParameter is returned, and the elasticity configuration of the bound version is retained. When a DEFAULT service endpoint is rebound from latest to another version, if the same agent still has a service endpoint bound to latest that is not running independently, Operation.Conflict is returned. Runtimes with the same target and normalized configuration are not repeatedly published. An explicit submission can trigger initial initialization or a retry of a failed task. A successful response does not indicate that the deployment is complete. You must check the status of the service endpoint to confirm the deployment status.</p>
     * 
     * @param request the request parameters of UpdateServiceEndpoint  UpdateServiceEndpointRequest
     * @return UpdateServiceEndpointResponse
     */
    @Override
    public CompletableFuture<UpdateServiceEndpointResponse> updateServiceEndpoint(UpdateServiceEndpointRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateServiceEndpoint").setMethod(HttpMethod.PUT).setPathRegex("/workspaces/{workspaceId}/service-endpoints/{serviceEndpointId}").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateServiceEndpointResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateServiceEndpointResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates the business tags of a specified skill. Other attributes that are not specified remain unchanged.</p>
     * 
     * @param request the request parameters of UpdateSkillBizTags  UpdateSkillBizTagsRequest
     * @return UpdateSkillBizTagsResponse
     */
    @Override
    public CompletableFuture<UpdateSkillBizTagsResponse> updateSkillBizTags(UpdateSkillBizTagsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateSkillBizTags").setMethod(HttpMethod.PUT).setPathRegex("/workspaces/{workspaceId}/skills/{skillName}/biz-tags").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateSkillBizTagsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateSkillBizTagsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates the version labels and their mappings for a specified skill.</p>
     * 
     * @param request the request parameters of UpdateSkillLabels  UpdateSkillLabelsRequest
     * @return UpdateSkillLabelsResponse
     */
    @Override
    public CompletableFuture<UpdateSkillLabelsResponse> updateSkillLabels(UpdateSkillLabelsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateSkillLabels").setMethod(HttpMethod.PUT).setPathRegex("/workspaces/{workspaceId}/skills/{skillName}/labels").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateSkillLabelsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateSkillLabelsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of UpdateSkillMeta  UpdateSkillMetaRequest
     * @return UpdateSkillMetaResponse
     */
    @Override
    public CompletableFuture<UpdateSkillMetaResponse> updateSkillMeta(UpdateSkillMetaRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateSkillMeta").setMethod(HttpMethod.PUT).setPathRegex("/workspaces/{workspaceId}/skills/{skillName}/meta").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateSkillMetaResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateSkillMetaResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates the visibility scope of a specified skill.</p>
     * 
     * @param request the request parameters of UpdateSkillScope  UpdateSkillScopeRequest
     * @return UpdateSkillScopeResponse
     */
    @Override
    public CompletableFuture<UpdateSkillScopeResponse> updateSkillScope(UpdateSkillScopeRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateSkillScope").setMethod(HttpMethod.PUT).setPathRegex("/workspaces/{workspaceId}/skills/{skillName}/scope").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateSkillScopeResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateSkillScopeResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates the description and members of a specified team.</p>
     * 
     * @param request the request parameters of UpdateTeam  UpdateTeamRequest
     * @return UpdateTeamResponse
     */
    @Override
    public CompletableFuture<UpdateTeamResponse> updateTeam(UpdateTeamRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateTeam").setMethod(HttpMethod.PUT).setPathRegex("/workspaces/{workspaceId}/teams/{teamId}").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateTeamResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateTeamResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates the display name, email address, or note of a specified user.</p>
     * 
     * @param request the request parameters of UpdateUser  UpdateUserRequest
     * @return UpdateUserResponse
     */
    @Override
    public CompletableFuture<UpdateUserResponse> updateUser(UpdateUserRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateUser").setMethod(HttpMethod.PUT).setPathRegex("/workspaces/{workspaceId}/users/{agentCoreUserId}").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateUserResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateUserResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates the name or network configuration of a workspace to adjust workspace information and the private network access environment for agents.
     * The workspace must be in the <code>Initialized</code> state. To enable VPC networking, set <code>Enabled</code> in the network configuration to <code>true</code>, and provide both <code>VpcId</code> and at least one <code>VSwitchIds</code>.</p>
     * 
     * @param request the request parameters of UpdateWorkspace  UpdateWorkspaceRequest
     * @return UpdateWorkspaceResponse
     */
    @Override
    public CompletableFuture<UpdateWorkspaceResponse> updateWorkspace(UpdateWorkspaceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateWorkspace").setMethod(HttpMethod.PUT).setPathRegex("/workspaces/{workspaceId}").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateWorkspaceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateWorkspaceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Verifies that the target role can access the instance. During write operations, it atomically checks the role revision and the complete set of agent IDs corresponding to the impactToken. If either changes, a 409 error is returned and the effective role is retained. If both change, AcrConfigRoleChanged is returned with higher priority. After the role takes effect, subsequent pulls and newly created cache replication tasks use the new role. Existing replication tasks continue to use the role from their startup time, and the image digest of the agent version remains unchanged.</p>
     * 
     * @param request the request parameters of UpdateWorkspaceCrossAccountAcrConfig  UpdateWorkspaceCrossAccountAcrConfigRequest
     * @return UpdateWorkspaceCrossAccountAcrConfigResponse
     */
    @Override
    public CompletableFuture<UpdateWorkspaceCrossAccountAcrConfigResponse> updateWorkspaceCrossAccountAcrConfig(UpdateWorkspaceCrossAccountAcrConfigRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateWorkspaceCrossAccountAcrConfig").setMethod(HttpMethod.PATCH).setPathRegex("/workspaces/{workspaceId}/cross-account-acr-configs/{instanceId}").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateWorkspaceCrossAccountAcrConfigResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateWorkspaceCrossAccountAcrConfigResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Retrieves an uploaded agent template ZIP package from OSS, parses it, and imports the agent template into the current workspace.</p>
     * 
     * @param request the request parameters of UploadAgentSpecViaOss  UploadAgentSpecViaOssRequest
     * @return UploadAgentSpecViaOssResponse
     */
    @Override
    public CompletableFuture<UploadAgentSpecViaOssResponse> uploadAgentSpecViaOss(UploadAgentSpecViaOssRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UploadAgentSpecViaOss").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/agent-spec-actions/upload-via-oss").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UploadAgentSpecViaOssResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UploadAgentSpecViaOssResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Verifies the customer key and current authorization, and submits the original document after envelope encryption with the bound key. Only the same file can be replayed for the same asset ID. Accepted uploads are not automatically processed.</p>
     * 
     * @param request the request parameters of UploadProtectedOriginal  UploadProtectedOriginalRequest
     * @return UploadProtectedOriginalResponse
     */
    @Override
    public CompletableFuture<UploadProtectedOriginalResponse> uploadProtectedOriginal(UploadProtectedOriginalRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UploadProtectedOriginal").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/knowledge-bases/{knowledgeBaseId}/assets/{assetId}/original/content").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UploadProtectedOriginalResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UploadProtectedOriginalResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Each part is independently authenticated and encrypted for temporary storage. After all parts are uploaded, call CompleteProtectedOriginalUpload.</p>
     * 
     * @param request the request parameters of UploadProtectedOriginalPart  UploadProtectedOriginalPartRequest
     * @return UploadProtectedOriginalPartResponse
     */
    @Override
    public CompletableFuture<UploadProtectedOriginalPartResponse> uploadProtectedOriginalPart(UploadProtectedOriginalPartRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UploadProtectedOriginalPart").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/knowledge-bases/{knowledgeBaseId}/assets/{assetId}/original/parts").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UploadProtectedOriginalPartResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UploadProtectedOriginalPartResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Imports a skill into the current workspace by retrieving and parsing an uploaded skill ZIP package from OSS.</p>
     * 
     * @param request the request parameters of UploadSkillViaOss  UploadSkillViaOssRequest
     * @return UploadSkillViaOssResponse
     */
    @Override
    public CompletableFuture<UploadSkillViaOssResponse> uploadSkillViaOss(UploadSkillViaOssRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UploadSkillViaOss").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/skill-actions/upload-via-oss").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UploadSkillViaOssResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UploadSkillViaOssResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Checks the read conditions and package information of a specified OSS object before submitting the code package for deployment, and obtains the source URI for subsequent deployment.</p>
     * <h3>Request and validation scope</h3>
     * <p>In the JSON request body, specify <code>ossBucketName</code> and the complete <code>ossObjectName</code>. Do not specify the HTTPS download URL. The object extension must be ZIP or TAR.GZ, and the compressed size must be between 1 and 500,000,000 bytes.
     * This operation uses the workspace role to check the object metadata and read permissions, and returns the <code>sourceUri</code>, file name, size, and format.</p>
     * <h3>Subsequent deployment</h3>
     * <p>Passing the validation indicates that the object check is successful, but does not mean that the archive content is complete or ready to start. Submit the returned <code>sourceUri</code> to <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/CreateCustomAgent">CreateCustomAgent</a> or <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/UpdateCustomAgent">UpdateCustomAgent</a>. The system will recheck the object and save a fixed copy upon submission.
     * This operation is an optional precheck and is not a required step for creating or updating an agent.</p>
     * 
     * @param request the request parameters of ValidateAgentCodePackageFromOss  ValidateAgentCodePackageFromOssRequest
     * @return ValidateAgentCodePackageFromOssResponse
     */
    @Override
    public CompletableFuture<ValidateAgentCodePackageFromOssResponse> validateAgentCodePackageFromOss(ValidateAgentCodePackageFromOssRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ValidateAgentCodePackageFromOss").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/agent-code-packages/validate-from-oss").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ValidateAgentCodePackageFromOssResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ValidateAgentCodePackageFromOssResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries whether the read authorization for the code package source bucket is bound to the workspace resource role to determine whether supplementary authorization is required.</p>
     * <h3>Query results</h3>
     * <p><code>ossBucketName</code> is passed as a query parameter. <code>authorizationStatus=AUTHORIZED</code> indicates that the policy is bound, and <code>UNAUTHORIZED</code> indicates that it is not bound.
     * A bound policy does not mean that a specific code package object definitely exists or is readable. To check an object, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/ValidateAgentCodePackageFromOss">ValidateAgentCodePackageFromOss</a>. To obtain an authorization link, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetAgentCodePackageOssRamAuthorizeUrl">GetAgentCodePackageOssRamAuthorizeUrl</a>.</p>
     * 
     * @param request the request parameters of VerifyAgentCodePackageOssRamAuthorization  VerifyAgentCodePackageOssRamAuthorizationRequest
     * @return VerifyAgentCodePackageOssRamAuthorizationResponse
     */
    @Override
    public CompletableFuture<VerifyAgentCodePackageOssRamAuthorizationResponse> verifyAgentCodePackageOssRamAuthorization(VerifyAgentCodePackageOssRamAuthorizationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("VerifyAgentCodePackageOssRamAuthorization").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/agent-code-packages/oss/authorize/verify").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(VerifyAgentCodePackageOssRamAuthorizationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<VerifyAgentCodePackageOssRamAuthorizationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Validates Qoder service account keys at a specified site to check whether the credentials are available before you enable or update a connector. You can submit multiple keys at the same time. The response returns a list of invalid service account keys.</p>
     * 
     * @param request the request parameters of VerifyConnector  VerifyConnectorRequest
     * @return VerifyConnectorResponse
     */
    @Override
    public CompletableFuture<VerifyConnectorResponse> verifyConnector(VerifyConnectorRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("VerifyConnector").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/connectors/{connectorName}/actions/verify").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(VerifyConnectorResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<VerifyConnectorResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the authorization status of a workspace resource role for a specified Container Registry Enterprise Edition image repository to determine whether to proceed with image preparation or grant additional authorizations.</p>
     * <h3>Request parameters</h3>
     * <p>The <code>acrInstanceId</code>, <code>namespace</code>, and <code>repository</code> parameters use Query parameters and must be consistent with the target used when obtaining the authorization URL.</p>
     * <h3>Authorization and deployment</h3>
     * <p><code>authorizationStatus=AUTHORIZED</code> indicates that the target authorization for the selected role is satisfied, and <code>UNAUTHORIZED</code> indicates that it is not yet satisfied. If authorization is required, call <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetWorkspaceAcrRamAuthorizeUrl">GetWorkspaceAcrRamAuthorizeUrl</a> and confirm on the RAM page.
     * The authorization status is checked separately from whether the specific image tag exists and whether the pull network is reachable.</p>
     * 
     * @param request the request parameters of VerifyWorkspaceAcrRamAuthorization  VerifyWorkspaceAcrRamAuthorizationRequest
     * @return VerifyWorkspaceAcrRamAuthorizationResponse
     */
    @Override
    public CompletableFuture<VerifyWorkspaceAcrRamAuthorizationResponse> verifyWorkspaceAcrRamAuthorization(VerifyWorkspaceAcrRamAuthorizationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("VerifyWorkspaceAcrRamAuthorization").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/acr/authorize/verify").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(VerifyWorkspaceAcrRamAuthorizationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<VerifyWorkspaceAcrRamAuthorizationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Checks whether the workspace has been granted access to the specified AgenticFS access point for subsequent agent file mount configurations.
     * <a href="https://www.alibabacloud.com/help/en/nas/product-overview/agenticfs-overview">AgenticFS</a> is a storage type of File Storage NAS designed for AI agents. Access points provide mount entries for file spaces.</p>
     * <h3>Query and what to do next</h3>
     * <p>For the <code>server</code> query parameter, specify the access point domain name without the protocol, port, or path. Keep it consistent with the value used when obtaining the authorization link.</p>
     * <table>
     * <thead>
     * <tr>
     * <th><code>authorizationStatus</code></th>
     * <th>What to do next</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>AUTHORIZED</code></td>
     * <td>Authorization is complete. You can continue to configure <code>agenticFsMounts</code> for the agent.</td>
     * </tr>
     * <tr>
     * <td><code>UNAUTHORIZED</code></td>
     * <td>Obtain the link by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/GetWorkspaceAgenticFsMountRamAuthorizeUrl">GetWorkspaceAgenticFsMountRamAuthorizeUrl</a>, complete the authorization, and then query again.</td>
     * </tr>
     * <tr>
     * <td>After the authorization is complete, you must still commit the mount configuration in the agent and check the configuration processing result in the agent details. The mount folder must already exist, the access point must be in the VPC associated with the workspace, and VPC access must be enabled for the agent.</td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of VerifyWorkspaceAgenticFsMountRamAuthorization  VerifyWorkspaceAgenticFsMountRamAuthorizationRequest
     * @return VerifyWorkspaceAgenticFsMountRamAuthorizationResponse
     */
    @Override
    public CompletableFuture<VerifyWorkspaceAgenticFsMountRamAuthorizationResponse> verifyWorkspaceAgenticFsMountRamAuthorization(VerifyWorkspaceAgenticFsMountRamAuthorizationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("VerifyWorkspaceAgenticFsMountRamAuthorization").setMethod(HttpMethod.GET).setPathRegex("/workspaces/{workspaceId}/agentic-fs/authorize/verify").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(VerifyWorkspaceAgenticFsMountRamAuthorizationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<VerifyWorkspaceAgenticFsMountRamAuthorizationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Verifies the OSS mount authorization for a workspace, or checks and updates the authorization status of the default OSS storage for the workspace.</p>
     * <h3>Two query scopes</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Query parameter <code>bucketName</code></th>
     * <th>Behavior</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Bucket name provided</td>
     * <td>Checks the mount authorization of the bucket for the workspace resource role without modifying the default OSS binding.</td>
     * </tr>
     * <tr>
     * <td>Omitted</td>
     * <td>Checks the authorization of the default private OSS storage for the workspace and updates its authorization status.</td>
     * </tr>
     * </tbody></table>
     * <h3>Return status</h3>
     * <p><code>AUTHORIZED</code> indicates authorized, <code>UNAUTHORIZED</code> indicates unauthorized, and <code>NOT_REQUIRED</code> indicates no authorization required. The authorization status does not indicate whether the specific mount directory exists or the instance has completed the mount.
     * If the target is to read from a code package source, use <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/VerifyAgentCodePackageOssRamAuthorization">VerifyAgentCodePackageOssRamAuthorization</a>. Do not mix code package verification with runtime directory mounting.</p>
     * 
     * @param request the request parameters of VerifyWorkspaceOssMountRamAuthorization  VerifyWorkspaceOssMountRamAuthorizationRequest
     * @return VerifyWorkspaceOssMountRamAuthorizationResponse
     */
    @Override
    public CompletableFuture<VerifyWorkspaceOssMountRamAuthorizationResponse> verifyWorkspaceOssMountRamAuthorization(VerifyWorkspaceOssMountRamAuthorizationRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("VerifyWorkspaceOssMountRamAuthorization").setMethod(HttpMethod.POST).setPathRegex("/workspaces/{workspaceId}/oss-mount/authorize/verify").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(VerifyWorkspaceOssMountRamAuthorizationResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<VerifyWorkspaceOssMountRamAuthorizationResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

}
