// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.openagent20260801;

import com.aliyun.core.http.*;
import com.aliyun.sdk.service.openagent20260801.models.*;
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
        this.product = "OpenAgent";
        this.version = "2026-08-01";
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
     * <p>Cancels a specified run and returns the run status after the cancellation.</p>
     * 
     * @param request the request parameters of CancelRun  CancelRunRequest
     * @return CancelRunResponse
     */
    @Override
    public CompletableFuture<CancelRunResponse> cancelRun(CancelRunRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CancelRun").setMethod(HttpMethod.POST).setPathRegex("/openapi/v1/agent/sessions/{sessionId}/runs/{runId}/cancel").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CancelRunResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CancelRunResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates an upload task for a single attachment in a specified session and returns the OSS direct form-based upload URL and signature parameters. To send a file to a session in a single request, you must sequentially perform OSS direct form-based upload, call FinishAttachmentsUploadTask, and then call SendMessage.</p>
     * <h3>Attachment upload limits</h3>
     * <p>The default configurations for session attachment uploads are as follows (the actual limits enforced by the server prevail):</p>
     * <ul>
     * <li><strong>Supported image formats (lowercase file name extensions without a leading dot)</strong>: <code>jpg</code>, <code>jpeg</code>, <code>png</code>, <code>bmp</code>, and <code>webp</code>.</li>
     * <li><strong>Supported document and compressed archive formats (lowercase file name extensions without a leading dot)</strong>:<ul>
     * <li>Text documents: <code>md</code>, <code>markdown</code>, <code>pdf</code>, <code>doc</code>, <code>docx</code>, <code>dot</code>, <code>dotx</code>, <code>docm</code>, <code>dotm</code>, <code>rtf</code>, and <code>odt</code>.</li>
     * <li>Spreadsheets: <code>xls</code>, <code>xlsx</code>, <code>xlsm</code>, <code>csv</code>, and <code>tsv</code>.</li>
     * <li>Presentations: <code>ppt</code>, <code>pptx</code>, <code>potx</code>, <code>pptm</code>, <code>potm</code>, and <code>ppsm</code>.</li>
     * <li>Compressed archives: <code>zip</code>, <code>tar</code>, <code>gz</code>, <code>tgz</code>, <code>bz2</code>, and <code>xz</code>.</li>
     * </ul>
     * </li>
     * <li><strong>Maximum size of a single file</strong>: <code>100 MB</code> (<code>104,857,600</code> bytes).</li>
     * <li><strong>Maximum number of attachments per session message</strong>: A single message can contain up to <strong>5 images</strong> and <strong>3 documents or compressed archive files</strong>.</li>
     * </ul>
     * <h3>Orchestration flow for session file upload and sending</h3>
     * <p>To send a local file to a session and trigger processing, follow these four steps in order (perform Steps 1 to 3 for each file to be sent; if you want to send multiple files in a single message, you can include them all in the <code>attachments</code> array in Step 4 after all uploads are confirmed):</p>
     * <ol>
     * <li><strong>Create an upload task (<code>CreateAttachmentsUploadTask</code>)</strong>: Pass the <code>sessionId</code>, the original file name <code>sourceName</code>, and the lowercase file extension without a leading dot <code>fileExtension</code> to obtain the <code>fileId</code>, <code>workspacePath</code>, <code>uploadUrl</code>, <code>formFields</code>, and <code>expiresAt</code>. If the file extension is not allowed, the API directly returns HTTP <code>400</code> (<code>InvalidParameter.FileExtensionNotAllowed</code>).</li>
     * <li><strong>Upload the file directly to OSS (<code>HTTP POST uploadUrl</code>)</strong>: Before <code>expiresAt</code> expires, send a <code>multipart/form-data</code> form upload request to <code>uploadUrl</code>. You must submit all signature key-value pairs in <code>formFields</code> as form fields exactly as they are, and place them before the binary file field <code>file</code>. This request is sent directly to OSS and does not carry Alibaba Cloud OpenAPI signature headers. A successful upload returns HTTP <code>200</code> or <code>204</code>. If the maximum size of a single file is exceeded, OSS returns HTTP <code>400</code>.</li>
     * <li><strong>Confirm upload completion (<code>FinishAttachmentsUploadTask</code>)</strong>: Pass the <code>sessionId</code>, <code>fileId</code>, and the <code>sourceName</code>, <code>fileExtension</code>, and <code>workspacePath</code> that are consistent with those in Step 1 to confirm that the file has been written to the session workspace. You cannot reference the attachment in a message before completing this step.</li>
     * <li><strong>Send a message with attachments (<code>SendMessage</code>)</strong>: Pass the <code>fileId</code>, <code>sourceName</code>, <code>fileExtension</code>, <code>workspacePath</code>, and message text <code>content</code> in the <code>attachments</code> list, and consume the execution progress and results through the SSE event stream. If the number of attachments in a single message exceeds the limit, HTTP <code>429</code> <code>QuotaExceeded.AttachmentCount</code> is returned.</li>
     * </ol>
     * <pre><code class="language-python">from pathlib import Path
     * import requests
     * def send_file_to_session(openapi_client, session_id: str, local_file_path: str, prompt: str) -&gt; None:
     *     path = Path(local_file_path)
     *     source_name = path.name                        # Example: &quot;report.md&quot;
     *     file_ext = path.suffix.lstrip(&quot;.&quot;).lower()     # Example: &quot;md&quot; (lowercase, without a leading dot)
     *     # 1. Create a session attachment upload task (POST /openapi/v1/agent/sessions/{sessionId}/attachments/upload-tasks)
     *     create_resp = openapi_client.create_attachments_upload_task(
     *         session_id=session_id,
     *         body={
     *             &quot;sourceName&quot;: source_name,
     *             &quot;fileExtension&quot;: file_ext,
     *         },
     *     )
     *     upload_task = create_resp[&quot;data&quot;]
     *     file_id = upload_task[&quot;fileId&quot;]
     *     workspace_path = upload_task[&quot;workspacePath&quot;]
     *     # 2. Upload the file directly to OSS via multipart/form-data before expiresAt (no OpenAPI signature headers required)
     *     # Note: All fields in formFields must be submitted as-is and placed before the file field (the default data + files order in requests satisfies this)
     *     with path.open(&quot;rb&quot;) as file_obj:
     *         oss_resp = requests.post(
     *             upload_task[&quot;uploadUrl&quot;],
     *             data=upload_task[&quot;formFields&quot;],
     *             files={&quot;file&quot;: (source_name, file_obj, &quot;application/octet-stream&quot;)},
     *             timeout=60,
     *         )
     *     if oss_resp.status_code not in (200, 204):
     *         raise RuntimeError(f&quot;OSS form upload failed: HTTP {oss_resp.status_code}, {oss_resp.text}&quot;)
     *     # 3. Confirm attachment upload completion and write to the session workspace (PUT /openapi/v1/agent/sessions/{sessionId}/attachments/upload-tasks/{fileId}/finish)
     *     openapi_client.finish_attachments_upload_task(
     *         session_id=session_id,
     *         file_id=file_id,
     *         body={
     *             &quot;sourceName&quot;: source_name,
     *             &quot;fileExtension&quot;: file_ext,
     *             &quot;workspacePath&quot;: workspace_path,
     *         },
     *     )
     *     # 4. Send a message with attachments and consume the SSE event stream (POST /openapi/v1/agent/sessions/{sessionId}/messages)
     *     sse_events = openapi_client.send_message(
     *         session_id=session_id,
     *         body={
     *             &quot;type&quot;: &quot;MESSAGE&quot;,
     *             &quot;content&quot;: prompt,
     *             &quot;attachments&quot;: [
     *                 {
     *                     &quot;fileId&quot;: file_id,
     *                     &quot;sourceName&quot;: source_name,
     *                     &quot;fileExtension&quot;: file_ext,
     *                     &quot;workspacePath&quot;: workspace_path,
     *                 }
     *             ],
     *         },
     *     )
     *     for event in sse_events:
     *         if event[&quot;type&quot;] in (&quot;TEXT_MESSAGE_CONTENT&quot;, &quot;TEXT_MESSAGE_CHUNK&quot;):
     *             print(event.get(&quot;delta&quot;, &quot;&quot;), end=&quot;&quot;, flush=True)
     *         elif event[&quot;type&quot;] == &quot;RUN_ERROR&quot;:
     *             raise RuntimeError(f&quot;Run error: {event.get(\\&quot;code\\&quot;)} - {event.get(\\&quot;message\\&quot;)}&quot;)
     *         elif event[&quot;type&quot;] == &quot;RUN_FINISHED&quot;:
     *             # outcome.type being &quot;success&quot; indicates completion; if it is &quot;interrupt&quot;, continue replying according to the interrupt protocol
     *             break
     * </code></pre>
     * 
     * @param request the request parameters of CreateAttachmentsUploadTask  CreateAttachmentsUploadTaskRequest
     * @return CreateAttachmentsUploadTaskResponse
     */
    @Override
    public CompletableFuture<CreateAttachmentsUploadTaskResponse> createAttachmentsUploadTask(CreateAttachmentsUploadTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateAttachmentsUploadTask").setMethod(HttpMethod.POST).setPathRegex("/openapi/v1/agent/sessions/{sessionId}/attachments/upload-tasks").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateAttachmentsUploadTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateAttachmentsUploadTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates a session and returns the session information. Use the returned sessionId for subsequent operations such as sending messages, querying records, and updating the session.</p>
     * 
     * @param request the request parameters of CreateSession  CreateSessionRequest
     * @return CreateSessionResponse
     */
    @Override
    public CompletableFuture<CreateSessionResponse> createSession(CreateSessionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("CreateSession").setMethod(HttpMethod.POST).setPathRegex("/openapi/v1/agent/sessions").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateSessionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateSessionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Deletes a specified session. Returns a 404 Session.NotFound error if the session does not exist or has been deleted.</p>
     * 
     * @param request the request parameters of DeleteSession  DeleteSessionRequest
     * @return DeleteSessionResponse
     */
    @Override
    public CompletableFuture<DeleteSessionResponse> deleteSession(DeleteSessionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("DeleteSession").setMethod(HttpMethod.DELETE).setPathRegex("/openapi/v1/agent/sessions/{sessionId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteSessionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteSessionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Confirms that a single attachment for a specified session has been uploaded to Object Storage Service (OSS) and written to the session workspace. To send a file to a session, you must complete CreateAttachmentsUploadTask, OSS form-based direct upload, and SendMessage in sequence.</p>
     * <h3>Attachment upload limits</h3>
     * <p>The default configurations for session attachment uploads are as follows. The actual limits are subject to the effective server-side configuration.</p>
     * <ul>
     * <li><strong>Supported image formats (lowercase extensions without a leading dot)</strong>: <code>jpg</code>, <code>jpeg</code>, <code>png</code>, <code>bmp</code>, and <code>webp</code>.</li>
     * <li><strong>Supported document and compressed archive formats (lowercase extensions without a leading dot)</strong>:<ul>
     * <li>Text documents: <code>md</code>, <code>markdown</code>, <code>pdf</code>, <code>doc</code>, <code>docx</code>, <code>dot</code>, <code>dotx</code>, <code>docm</code>, <code>dotm</code>, <code>rtf</code>, and <code>odt</code>.</li>
     * <li>Spreadsheet data: <code>xls</code>, <code>xlsx</code>, <code>xlsm</code>, <code>csv</code>, and <code>tsv</code>.</li>
     * <li>Presentations: <code>ppt</code>, <code>pptx</code>, <code>potx</code>, <code>pptm</code>, <code>potm</code>, and <code>ppsm</code>.</li>
     * <li>Compressed archives: <code>zip</code>, <code>tar</code>, <code>gz</code>, <code>tgz</code>, <code>bz2</code>, and <code>xz</code>.</li>
     * </ul>
     * </li>
     * <li><strong>Maximum size of a single file</strong>: <code>100 MB</code> (<code>104,857,600</code> bytes).</li>
     * <li><strong>Maximum number of attachments per session message</strong>: A single message can contain up to <strong>5 images</strong> and <strong>3 documents or compressed archive files</strong>.</li>
     * </ul>
     * <h3>Orchestration flow for session file upload and sending</h3>
     * <p>To send a local file to a session and trigger processing, follow these four steps in order. Perform Steps 1 to 3 for each file to be sent. If you want to send multiple files in a single message, you can include all confirmed files in the <code>attachments</code> array in Step 4.</p>
     * <ol>
     * <li><strong>Create an upload task (<code>CreateAttachmentsUploadTask</code>)</strong>: Pass the <code>sessionId</code>, the original file name <code>sourceName</code>, and the lowercase file extension without a leading dot <code>fileExtension</code> to obtain the <code>fileId</code>, <code>workspacePath</code>, <code>uploadUrl</code>, <code>formFields</code>, and <code>expiresAt</code>. If the file extension is not allowed, the API operation directly returns HTTP <code>400</code> (<code>InvalidParameter.FileExtensionNotAllowed</code>).</li>
     * <li><strong>Upload the file directly to OSS (<code>HTTP POST uploadUrl</code>)</strong>: Before <code>expiresAt</code> expires, send a <code>multipart/form-data</code> form upload request to <code>uploadUrl</code>. You must submit all signature key-value pairs in <code>formFields</code> as form fields exactly as they are, and place them before the binary file field <code>file</code>. This request is sent directly to OSS and does not carry Alibaba Cloud OpenAPI signature headers. A successful upload returns HTTP <code>200</code> or <code>204</code>. If the maximum size of a single file is exceeded, OSS returns HTTP <code>400</code>.</li>
     * <li><strong>Confirm upload completion (<code>FinishAttachmentsUploadTask</code>)</strong>: Pass the <code>sessionId</code>, <code>fileId</code>, and the <code>sourceName</code>, <code>fileExtension</code>, and <code>workspacePath</code> that are consistent with those in Step 1 to confirm that the file has been written to the session workspace. You cannot reference the attachment in a message before completing this step.</li>
     * <li><strong>Send a message with attachments (<code>SendMessage</code>)</strong>: Pass the <code>fileId</code>, <code>sourceName</code>, <code>fileExtension</code>, <code>workspacePath</code>, and message text <code>content</code> in the <code>attachments</code> list, and consume the execution progress and results through the Server-Sent Events (SSE) event stream. If the number of attachments in a single message exceeds the limit, HTTP <code>429</code> <code>QuotaExceeded.AttachmentCount</code> is returned.</li>
     * </ol>
     * <pre><code class="language-python">from pathlib import Path
     * import requests
     * def send_file_to_session(openapi_client, session_id: str, local_file_path: str, prompt: str) -&gt; None:
     *     path = Path(local_file_path)
     *     source_name = path.name                        # Example: &quot;report.md&quot;
     *     file_ext = path.suffix.lstrip(&quot;.&quot;).lower()     # Example: &quot;md&quot; (lowercase, without a leading dot)
     *     # 1. Create a session attachment upload task (POST /openapi/v1/agent/sessions/{sessionId}/attachments/upload-tasks)
     *     create_resp = openapi_client.create_attachments_upload_task(
     *         session_id=session_id,
     *         body={
     *             &quot;sourceName&quot;: source_name,
     *             &quot;fileExtension&quot;: file_ext,
     *         },
     *     )
     *     upload_task = create_resp[&quot;data&quot;]
     *     file_id = upload_task[&quot;fileId&quot;]
     *     workspace_path = upload_task[&quot;workspacePath&quot;]
     *     # 2. Upload the file directly to OSS via multipart/form-data before expiresAt (no OpenAPI signature headers required)
     *     # Note: All fields in formFields must be submitted exactly as they are and placed before the file field (the default data + files order in requests meets this requirement)
     *     with path.open(&quot;rb&quot;) as file_obj:
     *         oss_resp = requests.post(
     *             upload_task[&quot;uploadUrl&quot;],
     *             data=upload_task[&quot;formFields&quot;],
     *             files={&quot;file&quot;: (source_name, file_obj, &quot;application/octet-stream&quot;)},
     *             timeout=60,
     *         )
     *     if oss_resp.status_code not in (200, 204):
     *         raise RuntimeError(f&quot;OSS form upload failed: HTTP {oss_resp.status_code}, {oss_resp.text}&quot;)
     *     # 3. Confirm that the attachment upload is complete and written to the session workspace (PUT /openapi/v1/agent/sessions/{sessionId}/attachments/upload-tasks/{fileId}/finish)
     *     openapi_client.finish_attachments_upload_task(
     *         session_id=session_id,
     *         file_id=file_id,
     *         body={
     *             &quot;sourceName&quot;: source_name,
     *             &quot;fileExtension&quot;: file_ext,
     *             &quot;workspacePath&quot;: workspace_path,
     *         },
     *     )
     *     # 4. Send a message with attachments and consume the SSE event stream (POST /openapi/v1/agent/sessions/{sessionId}/messages)
     *     sse_events = openapi_client.send_message(
     *         session_id=session_id,
     *         body={
     *             &quot;type&quot;: &quot;MESSAGE&quot;,
     *             &quot;content&quot;: prompt,
     *             &quot;attachments&quot;: [
     *                 {
     *                     &quot;fileId&quot;: file_id,
     *                     &quot;sourceName&quot;: source_name,
     *                     &quot;fileExtension&quot;: file_ext,
     *                     &quot;workspacePath&quot;: workspace_path,
     *                 }
     *             ],
     *         },
     *     )
     *     for event in sse_events:
     *         if event[&quot;type&quot;] in (&quot;TEXT_MESSAGE_CONTENT&quot;, &quot;TEXT_MESSAGE_CHUNK&quot;):
     *             print(event.get(&quot;delta&quot;, &quot;&quot;), end=&quot;&quot;, flush=True)
     *         elif event[&quot;type&quot;] == &quot;RUN_ERROR&quot;:
     *             raise RuntimeError(f&quot;Execution error: {event.get(\\&quot;code\\&quot;)} - {event.get(\\&quot;message\\&quot;)}&quot;)
     *         elif event[&quot;type&quot;] == &quot;RUN_FINISHED&quot;:
     *             # If outcome.type is &quot;success&quot;, the execution is complete. If it is &quot;interrupt&quot;, continue replying according to the interrupt protocol.
     *             break
     * </code></pre>
     * 
     * @param request the request parameters of FinishAttachmentsUploadTask  FinishAttachmentsUploadTaskRequest
     * @return FinishAttachmentsUploadTaskResponse
     */
    @Override
    public CompletableFuture<FinishAttachmentsUploadTaskResponse> finishAttachmentsUploadTask(FinishAttachmentsUploadTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("FinishAttachmentsUploadTask").setMethod(HttpMethod.PUT).setPathRegex("/openapi/v1/agent/sessions/{sessionId}/attachments/upload-tasks/{fileId}/finish").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(FinishAttachmentsUploadTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<FinishAttachmentsUploadTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a temporary HTTPS download link for a specified scheduled job artifact. You can first query scheduled jobs and their artifact information by calling ListAuthorizedJobSchedules and ListJobScheduleArtifacts, and then call this operation to obtain the temporary download link. The link is valid until the time specified by expiresAt.</p>
     * 
     * @param request the request parameters of GetJobWorkspaceFileUrl  GetJobWorkspaceFileUrlRequest
     * @return GetJobWorkspaceFileUrlResponse
     */
    @Override
    public CompletableFuture<GetJobWorkspaceFileUrlResponse> getJobWorkspaceFileUrl(GetJobWorkspaceFileUrlRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetJobWorkspaceFileUrl").setMethod(HttpMethod.GET).setPathRegex("/openapi/v1/job-schedules/{jobScheduleId}/executions/{jobExecutionId}/workspace/files/download-url").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetJobWorkspaceFileUrlResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetJobWorkspaceFileUrlResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the read-only mode switch for the current account. The switch is enabled by default if not configured.</p>
     * 
     * @param request the request parameters of GetReadonlyMode  GetReadonlyModeRequest
     * @return GetReadonlyModeResponse
     */
    @Override
    public CompletableFuture<GetReadonlyModeResponse> getReadonlyMode(GetReadonlyModeRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetReadonlyMode").setMethod(HttpMethod.GET).setPathRegex("/openapi/v1/user/configs/readonly").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetReadonlyModeResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetReadonlyModeResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the status and interrupt information of a specified run.</p>
     * 
     * @param request the request parameters of GetRun  GetRunRequest
     * @return GetRunResponse
     */
    @Override
    public CompletableFuture<GetRunResponse> getRun(GetRunRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetRun").setMethod(HttpMethod.GET).setPathRegex("/openapi/v1/agent/sessions/{sessionId}/runs/{runId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetRunResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetRunResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the title, status, pinning information, and the ID and status of the most recent run of a specified session.</p>
     * 
     * @param request the request parameters of GetSession  GetSessionRequest
     * @return GetSessionResponse
     */
    @Override
    public CompletableFuture<GetSessionResponse> getSession(GetSessionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetSession").setMethod(HttpMethod.GET).setPathRegex("/openapi/v1/agent/sessions/{sessionId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetSessionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetSessionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Retrieves a temporary HTTPS download link for a specified session workspace file. The path is obtained from the file paths returned by ListWorkspaceFiles, and the link is valid until the time specified by expiresAt.</p>
     * 
     * @param request the request parameters of GetWorkspaceFileUrl  GetWorkspaceFileUrlRequest
     * @return GetWorkspaceFileUrlResponse
     */
    @Override
    public CompletableFuture<GetWorkspaceFileUrlResponse> getWorkspaceFileUrl(GetWorkspaceFileUrlRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("GetWorkspaceFileUrl").setMethod(HttpMethod.GET).setPathRegex("/openapi/v1/agent/sessions/{sessionId}/workspace/files/download-url").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetWorkspaceFileUrlResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetWorkspaceFileUrlResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs a paging query on the list of artifact files generated in regular sessions associated with the current identity. Supports filtering by file type and file name substring. Results are sorted in descending order by file modification time. After obtaining the sessionId and path of a returned entry, you can call GetWorkspaceFileUrl to obtain a temporary download URL.</p>
     * 
     * @param request the request parameters of ListArtifacts  ListArtifactsRequest
     * @return ListArtifactsResponse
     */
    @Override
    public CompletableFuture<ListArtifactsResponse> listArtifacts(ListArtifactsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListArtifacts").setMethod(HttpMethod.GET).setPathRegex("/openapi/v1/artifacts").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListArtifactsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListArtifactsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs a paging query of the scheduled nodes for which the current identity has the artifact viewing permission (openagent:ListJobScheduleArtifacts) and that contain at least one valid artifact record. The list includes both enabled and disabled nodes. After you obtain the jobScheduleId, you can invoke ListJobScheduleArtifacts to query the artifact files of the scheduled node.</p>
     * 
     * @param request the request parameters of ListAuthorizedJobSchedules  ListAuthorizedJobSchedulesRequest
     * @return ListAuthorizedJobSchedulesResponse
     */
    @Override
    public CompletableFuture<ListAuthorizedJobSchedulesResponse> listAuthorizedJobSchedules(ListAuthorizedJobSchedulesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListAuthorizedJobSchedules").setMethod(HttpMethod.GET).setPathRegex("/openapi/v1/authorized-job-schedules").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAuthorizedJobSchedulesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAuthorizedJobSchedulesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs a paging query for the list of artifact files generated across all executions of the specified scheduled task. Supports filtering by file category and literal substring of the file name. The results are sorted in descending order by file modification time. You can call ListAuthorizedJobSchedules to obtain a jobScheduleId with artifact viewing permissions, and then pass it to this operation to query the artifact details under the task.</p>
     * 
     * @param request the request parameters of ListJobScheduleArtifacts  ListJobScheduleArtifactsRequest
     * @return ListJobScheduleArtifactsResponse
     */
    @Override
    public CompletableFuture<ListJobScheduleArtifactsResponse> listJobScheduleArtifacts(ListJobScheduleArtifactsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListJobScheduleArtifacts").setMethod(HttpMethod.GET).setPathRegex("/openapi/v1/job-schedules/{jobScheduleId}/artifacts").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListJobScheduleArtifactsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListJobScheduleArtifactsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query on the message timeline of a specified session. Use the returned nextToken for paging to retrieve the next page.</p>
     * 
     * @param request the request parameters of ListMessages  ListMessagesRequest
     * @return ListMessagesResponse
     */
    @Override
    public CompletableFuture<ListMessagesResponse> listMessages(ListMessagesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListMessages").setMethod(HttpMethod.GET).setPathRegex("/openapi/v1/agent/sessions/{sessionId}/messages").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListMessagesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListMessagesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Performs a paged query for the list of sessions accessible to the identity used to invoke the API. Use the returned nextToken to retrieve the next page.</p>
     * 
     * @param request the request parameters of ListSessions  ListSessionsRequest
     * @return ListSessionsResponse
     */
    @Override
    public CompletableFuture<ListSessionsResponse> listSessions(ListSessionsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListSessions").setMethod(HttpMethod.GET).setPathRegex("/openapi/v1/agent/sessions").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListSessionsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListSessionsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Lists files in a specified session workspace by using a paged query. Supports paging and filtering by path prefix or file type. After obtaining the file path, you can invoke GetWorkspaceFileUrl to obtain a temporary download URL.</p>
     * 
     * @param request the request parameters of ListWorkspaceFiles  ListWorkspaceFilesRequest
     * @return ListWorkspaceFilesResponse
     */
    @Override
    public CompletableFuture<ListWorkspaceFilesResponse> listWorkspaceFiles(ListWorkspaceFilesRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ListWorkspaceFiles").setMethod(HttpMethod.GET).setPathRegex("/openapi/v1/agent/sessions/{sessionId}/workspace/files").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListWorkspaceFilesResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListWorkspaceFilesResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Sends a message to a specified session, submits interrupt handling results, or reconnects to a specified run. Returns the run progress and results through a Server-Sent Events (SSE) stream.</p>
     * 
     * @param request the request parameters of SendMessage  SendMessageRequest
     * @return SendMessageResponse
     */
    @Override
    public CompletableFuture<SendMessageResponse> sendMessage(SendMessageRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("SendMessage").setMethod(HttpMethod.POST).setPathRegex("/openapi/v1/agent/sessions/{sessionId}/messages").setBodyType(BodyType.STRING).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SendMessageResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SendMessageResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    @Override
    public ResponseIterable<String> sendMessageWithResponseIterable(SendMessageRequest request) {
        this.handler.validateRequestModel(request);
        TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.SSE).setAction("SendMessage").setMethod(HttpMethod.POST).setPathRegex("/openapi/v1/agent/sessions/{sessionId}/messages").setBodyType(BodyType.STRING).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
        SendMessageResponseBodyIterator iterator = SendMessageResponseBodyIterator.create();
        ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withHttpResponseHandler(new SSEHttpResponseHandler(iterator));
        this.handler.execute(params);
        return new ResponseIterable<>(iterator);
    }

    /**
     * <b>description</b> :
     * <p>Enables or disables read-only mode for the current account.</p>
     * 
     * @param request the request parameters of UpdateReadonlyMode  UpdateReadonlyModeRequest
     * @return UpdateReadonlyModeResponse
     */
    @Override
    public CompletableFuture<UpdateReadonlyModeResponse> updateReadonlyMode(UpdateReadonlyModeRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateReadonlyMode").setMethod(HttpMethod.PUT).setPathRegex("/openapi/v1/user/configs/readonly").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateReadonlyModeResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateReadonlyModeResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Updates the title or pinned status of a specified session. Specify at least one of the title and pinned fields. Fields that are not passed remain unchanged.</p>
     * 
     * @param request the request parameters of UpdateSession  UpdateSessionRequest
     * @return UpdateSessionResponse
     */
    @Override
    public CompletableFuture<UpdateSessionResponse> updateSession(UpdateSessionRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("UpdateSession").setMethod(HttpMethod.PATCH).setPathRegex("/openapi/v1/agent/sessions/{sessionId}").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateSessionResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateSessionResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

}
