// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.openagent20260801;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.openagent20260801.models.*;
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
     * <p>Cancels a specified run and returns the run status after the cancellation.</p>
     * 
     * @param request the request parameters of CancelRun  CancelRunRequest
     * @return CancelRunResponse
     */
    CompletableFuture<CancelRunResponse> cancelRun(CancelRunRequest request);

    /**
     * <b>description</b> :
     * <p>Creates an upload task for a single attachment in a specified session and returns the Object Storage Service (OSS) form-based direct upload URL and signature parameters. To send a file to a session, you must sequentially perform OSS form-based direct upload, call FinishAttachmentsUploadTask, and then call SendMessage.</p>
     * <h3>Attachment upload limits</h3>
     * <p>The default configurations for session attachment upload limits are as follows. The actual limits are subject to the server-side configuration.</p>
     * <ul>
     * <li><strong>Supported image formats (lowercase extensions without a leading dot)</strong>: <code>jpg</code>, <code>jpeg</code>, <code>png</code>, <code>bmp</code>, and <code>webp</code>.</li>
     * <li><strong>Supported document and compressed archive formats (lowercase extensions without a leading dot)</strong>:<ul>
     * <li>Text documents (this topic): <code>md</code>, <code>markdown</code>, <code>pdf</code>, <code>doc</code>, <code>docx</code>, <code>dot</code>, <code>dotx</code>, <code>docm</code>, <code>dotm</code>, <code>rtf</code>, and <code>odt</code>.</li>
     * <li>Spreadsheet data: <code>xls</code>, <code>xlsx</code>, <code>xlsm</code>, <code>csv</code>, and <code>tsv</code>.</li>
     * <li>Demo presentations: <code>ppt</code>, <code>pptx</code>, <code>potx</code>, <code>pptm</code>, <code>potm</code>, and <code>ppsm</code>.</li>
     * <li>Compressed archives: <code>zip</code>, <code>tar</code>, <code>gz</code>, <code>tgz</code>, <code>bz2</code>, and <code>xz</code>.</li>
     * </ul>
     * </li>
     * <li><strong>Maximum size of a single file</strong>: <code>100 MB</code> (<code>104,857,600</code> bytes).</li>
     * <li><strong>Maximum number of attachments per session message</strong>: A single message can contain up to <strong>5 images</strong> and <strong>3 documents or compressed archive files</strong>.</li>
     * </ul>
     * <h3>Orchestration process for session file upload and sending</h3>
     * <p>To send a local file to a session and trigger processing, follow these four steps in order. Perform Steps 1 to 3 for each file to be sent. If you want to send multiple files in a single message, you can include all of them in the attachments array in Step 4 after all files are confirmed.</p>
     * <ol>
     * <li><strong>Create an upload task (CreateAttachmentsUploadTask)</strong>: Pass the sessionId, the original file name sourceName, and the lowercase file extension without a leading dot fileExtension to obtain the fileId, workspacePath, uploadUrl, formFields, and expiresAt. If the file extension is not allowed, the API directly returns HTTP 400 (InvalidParameter.FileExtensionNotAllowed).</li>
     * <li><strong>Upload the file directly to OSS (HTTP POST uploadUrl)</strong>: Before expiresAt expires, send a multipart/form-data form upload request to uploadUrl. You must submit all signature key-value pairs in formFields as form fields exactly as they are, and place them before the binary file field file. This request is sent directly to OSS and does not carry Alibaba Cloud OpenAPI signature headers. A successful upload returns HTTP 200 or 204. If the file size exceeds the limit, OSS returns HTTP 400.</li>
     * <li><strong>Confirm upload completion (FinishAttachmentsUploadTask)</strong>: Pass the sessionId, fileId, and the sourceName, fileExtension, and workspacePath that are consistent with Step 1 to confirm that the file has been written to the session workspace. You cannot reference the attachment in a message before this step is completed.</li>
     * <li><strong>Send a message with attachments (SendMessage)</strong>: Pass the fileId, sourceName, fileExtension, workspacePath, and message text content in the attachments list, and consume the execution progress and results through the Server-Sent Events (SSE) event stream. If the number of attachments in a single message exceeds the limit, HTTP 429 QuotaExceeded.AttachmentCount is returned.</li>
     * </ol>
     * <pre><code class="language-python">from pathlib import Path
     * import requests
     * def send_file_to_session(openapi_client, session_id: str, local_file_path: str, prompt: str) -&gt; None:
     *     path = Path(local_file_path)
     *     source_name = path.name                        # For example, &quot;report.md&quot;
     *     file_ext = path.suffix.lstrip(&quot;.&quot;).lower()     # For example, &quot;md&quot; (lowercase, without a leading dot)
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
     *             raise RuntimeError(f&quot;Execution error: {event.get(\\&quot;code\\&quot;)} - {event.get(\\&quot;message\\&quot;)}&quot;)
     *         elif event[&quot;type&quot;] == &quot;RUN_FINISHED&quot;:
     *             # If outcome.type is &quot;success&quot;, it indicates completion. If it is &quot;interrupt&quot;, continue replying according to the interrupt protocol.
     *             break
     * </code></pre>
     * 
     * @param request the request parameters of CreateAttachmentsUploadTask  CreateAttachmentsUploadTaskRequest
     * @return CreateAttachmentsUploadTaskResponse
     */
    CompletableFuture<CreateAttachmentsUploadTaskResponse> createAttachmentsUploadTask(CreateAttachmentsUploadTaskRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a session and returns the session information. Use the returned sessionId when sending messages, querying records, and updating the session.</p>
     * 
     * @param request the request parameters of CreateSession  CreateSessionRequest
     * @return CreateSessionResponse
     */
    CompletableFuture<CreateSessionResponse> createSession(CreateSessionRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a specified session. Returns a 404 Session.NotFound error if the session does not exist or has already been deleted.</p>
     * 
     * @param request the request parameters of DeleteSession  DeleteSessionRequest
     * @return DeleteSessionResponse
     */
    CompletableFuture<DeleteSessionResponse> deleteSession(DeleteSessionRequest request);

    /**
     * <b>description</b> :
     * <p>Confirms that a single attachment for a specified session has been uploaded to Object Storage Service (OSS) and written to the session workspace. To send a file to a session, sequentially call CreateAttachmentsUploadTask, perform a direct form upload to OSS, and call SendMessage.</p>
     * <h3>Attachment upload limits</h3>
     * <p>The default configurations and limits for session attachment uploads are as follows (actual limits are subject to the effective server-side configuration):</p>
     * <ul>
     * <li><strong>Supported image formats (lowercase extensions without a leading dot)</strong>: <code>jpg</code>, <code>jpeg</code>, <code>png</code>, <code>bmp</code>, and <code>webp</code>.</li>
     * <li><strong>Supported document and compressed archive formats (lowercase extensions without a leading dot)</strong>:<ul>
     * <li>Text documents: <code>md</code>, <code>markdown</code>, <code>pdf</code>, <code>doc</code>, <code>docx</code>, <code>dot</code>, <code>dotx</code>, <code>docm</code>, <code>dotm</code>, <code>rtf</code>, and <code>odt</code>.</li>
     * <li>Spreadsheet data: <code>xls</code>, <code>xlsx</code>, <code>xlsm</code>, <code>csv</code>, and <code>tsv</code>.</li>
     * <li>Presentations: <code>ppt</code>, <code>pptx</code>, <code>potx</code>, <code>pptm</code>, <code>potm</code>, and <code>ppsm</code>.</li>
     * <li>Compressed archives: <code>zip</code>, <code>tar</code>, <code>gz</code>, <code>tgz</code>, <code>bz2</code>, and <code>xz</code>.</li>
     * </ul>
     * </li>
     * <li><strong>Maximum size of a single file</strong>: 100 MB (104,857,600 bytes).</li>
     * <li><strong>Maximum number of attachments per session message</strong>: A single message can contain up to <strong>5 images</strong> and <strong>3 documents or compressed archive files</strong>.</li>
     * </ul>
     * <h3>Orchestration flow for session file upload and sending</h3>
     * <p>To send a local file to a session and trigger processing, follow these four steps in strict order. Execute steps 1 to 3 for each file to be sent. To send multiple files in a single message, include them all in the attachments array in step 4 after all confirmations are complete.</p>
     * <ol>
     * <li><strong>Create an upload task (CreateAttachmentsUploadTask)</strong>: Pass the sessionId, the original file name sourceName, and the lowercase file extension without a leading dot fileExtension to obtain the fileId, workspacePath, uploadUrl, formFields, and expiresAt. If the file extension is not allowed, the API returns HTTP 400 (InvalidParameter.FileExtensionNotAllowed).</li>
     * <li><strong>Upload the file directly to OSS (HTTP POST uploadUrl)</strong>: Before expiresAt expires, send a multipart/form-data form upload request to uploadUrl. Submit all signed key-value pairs in formFields as form fields exactly as they are, and place them before the binary file field file. This request is sent directly to OSS and does not carry Alibaba Cloud OpenAPI signature headers. A successful upload returns HTTP 200 or 204. If the single file size limit is exceeded, OSS returns HTTP 400.</li>
     * <li><strong>Confirm upload completion (FinishAttachmentsUploadTask)</strong>: Pass the sessionId, fileId, and the same sourceName, fileExtension, and workspacePath as in step 1 to confirm that the file has been written to the session workspace. You cannot reference the attachment in a message before completing this step.</li>
     * <li><strong>Send a message with attachments (SendMessage)</strong>: Pass the fileId, sourceName, fileExtension, workspacePath, and message text content in the attachments list, and consume the execution progress and results through the Server-Sent Events (SSE) event stream. If the number of attachments in a single message exceeds the limit, HTTP 429 QuotaExceeded.AttachmentCount is returned.</li>
     * </ol>
     * <pre><code class="language-python">from pathlib import Path
     * import requests
     * def send_file_to_session(openapi_client, session_id: str, local_file_path: str, prompt: str) -&gt; None:
     *     path = Path(local_file_path)
     *     source_name = path.name                        # For example, &quot;report.md&quot;
     *     file_ext = path.suffix.lstrip(&quot;.&quot;).lower()     # For example, &quot;md&quot; (lowercase, without a leading dot)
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
     *     # Note: All fields in formFields must be submitted exactly as they are and placed before the file field (the default data + files order in requests satisfies this)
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
     *             raise RuntimeError(f&quot;Run error: {event.get(\\&quot;code\\&quot;)} - {event.get(\\&quot;message\\&quot;)}&quot;)
     *         elif event[&quot;type&quot;] == &quot;RUN_FINISHED&quot;:
     *             # If outcome.type is &quot;success&quot;, it indicates completion. If it is &quot;interrupt&quot;, continue replying according to the interrupt protocol.
     *             break
     * </code></pre>
     * 
     * @param request the request parameters of FinishAttachmentsUploadTask  FinishAttachmentsUploadTaskRequest
     * @return FinishAttachmentsUploadTaskResponse
     */
    CompletableFuture<FinishAttachmentsUploadTaskResponse> finishAttachmentsUploadTask(FinishAttachmentsUploadTaskRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the read-only mode switch for the current account. The read-only mode is enabled by default if not configured.</p>
     * 
     * @param request the request parameters of GetReadonlyMode  GetReadonlyModeRequest
     * @return GetReadonlyModeResponse
     */
    CompletableFuture<GetReadonlyModeResponse> getReadonlyMode(GetReadonlyModeRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the status and interrupt information of a specified run.</p>
     * 
     * @param request the request parameters of GetRun  GetRunRequest
     * @return GetRunResponse
     */
    CompletableFuture<GetRunResponse> getRun(GetRunRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the title, status, pinning information, and the ID and status of the most recent run of a specified session.</p>
     * 
     * @param request the request parameters of GetSession  GetSessionRequest
     * @return GetSessionResponse
     */
    CompletableFuture<GetSessionResponse> getSession(GetSessionRequest request);

    /**
     * <b>description</b> :
     * <p>Retrieves a temporary HTTPS download link for a specified file in a session workspace. The path is obtained from the file paths returned by ListWorkspaceFiles, and the link is valid until the time specified by expiresAt.</p>
     * 
     * @param request the request parameters of GetWorkspaceFileUrl  GetWorkspaceFileUrlRequest
     * @return GetWorkspaceFileUrlResponse
     */
    CompletableFuture<GetWorkspaceFileUrlResponse> getWorkspaceFileUrl(GetWorkspaceFileUrlRequest request);

    /**
     * <b>description</b> :
     * <p>Performs a paging query for the list of artifact files generated in regular sessions associated with the current identity. Supports filtering by file type and file name substring. Results are sorted in descending order by file modification time. After obtaining the sessionId and path of the returned entries, you can call GetWorkspaceFileUrl to obtain a temporary download URL.</p>
     * 
     * @param request the request parameters of ListArtifacts  ListArtifactsRequest
     * @return ListArtifactsResponse
     */
    CompletableFuture<ListArtifactsResponse> listArtifacts(ListArtifactsRequest request);

    /**
     * <b>description</b> :
     * <p>Performs a paging query for the list of scheduled tasks for which the current identity has artifact viewing permissions (openagent:ListJobScheduleArtifacts) and that have at least one valid artifact record. The list includes both enabled and disabled tasks. After obtaining the jobScheduleId, you can call ListJobScheduleArtifacts to query the list of artifact files under the scheduled task.</p>
     * 
     * @param request the request parameters of ListAuthorizedJobSchedules  ListAuthorizedJobSchedulesRequest
     * @return ListAuthorizedJobSchedulesResponse
     */
    CompletableFuture<ListAuthorizedJobSchedulesResponse> listAuthorizedJobSchedules(ListAuthorizedJobSchedulesRequest request);

    /**
     * <b>description</b> :
     * <p>Performs a paged query to retrieve the paging list of artifact files generated across all executes of a specified scheduled node. You can filter the results by file type and file name substring. The results are sorted in descending order by file modification time. You can first invoke ListAuthorizedJobSchedules to obtain a jobScheduleId for which you have artifact viewing permissions, and then pass the ID to this operation to query the artifact details of the node.</p>
     * 
     * @param request the request parameters of ListJobScheduleArtifacts  ListJobScheduleArtifactsRequest
     * @return ListJobScheduleArtifactsResponse
     */
    CompletableFuture<ListJobScheduleArtifactsResponse> listJobScheduleArtifacts(ListJobScheduleArtifactsRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the message timeline of a specified session in pages. Use the returned nextToken to obtain the next page.</p>
     * 
     * @param request the request parameters of ListMessages  ListMessagesRequest
     * @return ListMessagesResponse
     */
    CompletableFuture<ListMessagesResponse> listMessages(ListMessagesRequest request);

    /**
     * <b>description</b> :
     * <p>Performs a paged query for the list of sessions accessible to the identity used to invoke the API. Use the returned nextToken to retrieve the next page.</p>
     * 
     * @param request the request parameters of ListSessions  ListSessionsRequest
     * @return ListSessionsResponse
     */
    CompletableFuture<ListSessionsResponse> listSessions(ListSessionsRequest request);

    /**
     * <b>description</b> :
     * <p>Performs a paging query to retrieve the list of files in a specified session workspace. You can filter files by path prefix or file type. After you obtain the file path, you can call GetWorkspaceFileUrl to obtain a temporary download URL.</p>
     * 
     * @param request the request parameters of ListWorkspaceFiles  ListWorkspaceFilesRequest
     * @return ListWorkspaceFilesResponse
     */
    CompletableFuture<ListWorkspaceFilesResponse> listWorkspaceFiles(ListWorkspaceFilesRequest request);

    /**
     * <b>description</b> :
     * <p>Sends a message to a specified session, submits interrupt handling results, or reconnects to a specified run. Returns the run progress and results through a Server-Sent Events (SSE) stream.</p>
     * 
     * @param request the request parameters of SendMessage  SendMessageRequest
     * @return SendMessageResponse
     */
    CompletableFuture<SendMessageResponse> sendMessage(SendMessageRequest request);

    ResponseIterable<String> sendMessageWithResponseIterable(SendMessageRequest request);

    /**
     * <b>description</b> :
     * <p>Enables or disables the read-only mode for the current account.</p>
     * 
     * @param request the request parameters of UpdateReadonlyMode  UpdateReadonlyModeRequest
     * @return UpdateReadonlyModeResponse
     */
    CompletableFuture<UpdateReadonlyModeResponse> updateReadonlyMode(UpdateReadonlyModeRequest request);

    /**
     * <b>description</b> :
     * <p>Updates the title or pinned status of a specified session. Specify at least one of the title and pinned fields. Fields that are not specified remain unchanged.</p>
     * 
     * @param request the request parameters of UpdateSession  UpdateSessionRequest
     * @return UpdateSessionResponse
     */
    CompletableFuture<UpdateSessionResponse> updateSession(UpdateSessionRequest request);

}
