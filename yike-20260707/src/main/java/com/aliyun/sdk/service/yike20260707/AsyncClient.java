// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.yike20260707;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.yike20260707.models.*;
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
     * <p>Adds users under the same Alibaba Cloud account to a specified project in the default workspace of the Alibaba Cloud account, and grants the Edit permission by default. ProjectId specifies the project ID. YikeUserIds specifies a comma-separated list of Yike user IDs, which are not Alibaba Cloud UIDs. Currently, only the default workspace of the Alibaba Cloud account is supported, and projects in newly created workspaces are not supported. This operation follows the behavior of the original member API operation: adding an existing member resets the project permissions. Regular members are assigned the Edit permission, and SuperAdmins of the default workspace retain the Manage permission. Only Alibaba Cloud accounts that have activated ProductionOpenAPI are supported. Default Alibaba Cloud account projects (pd_Alibaba Cloud account ID) are not supported.</p>
     * 
     * @param request the request parameters of AddProjectMembers  AddProjectMembersRequest
     * @return AddProjectMembersResponse
     */
    CompletableFuture<AddProjectMembersResponse> addProjectMembers(AddProjectMembersRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API operation queries media asset content understanding jobs.</p>
     * 
     * @param request the request parameters of BatchGetMedias  BatchGetMediasRequest
     * @return BatchGetMediasResponse
     */
    CompletableFuture<BatchGetMediasResponse> batchGetMedias(BatchGetMediasRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the status and results of multiple video character replacement jobs. JobIds is a comma-separated string of job IDs. The response includes a JobList. The input parameters for each job are located in the AppInputConfig field. For the single query operation GetVideoCharacterReplaceJob, the corresponding field is AppParams. When the Status is Finished, you can retrieve the output media assets from the Result field.</p>
     * 
     * @param request the request parameters of BatchGetVideoCharacterReplaceJobs  BatchGetVideoCharacterReplaceJobsRequest
     * @return BatchGetVideoCharacterReplaceJobsResponse
     */
    CompletableFuture<BatchGetVideoCharacterReplaceJobsResponse> batchGetVideoCharacterReplaceJobs(BatchGetVideoCharacterReplaceJobsRequest request);

    /**
     * @param request the request parameters of CancelGenerationJob  CancelGenerationJobRequest
     * @return CancelGenerationJobResponse
     */
    CompletableFuture<CancelGenerationJobResponse> cancelGenerationJob(CancelGenerationJobRequest request);

    /**
     * <b>description</b> :
     * <p>Categories support up to three levels of hierarchy, and each level supports up to 100 subcategories.</p>
     * 
     * @param request the request parameters of CreateAssetCategory  CreateAssetCategoryRequest
     * @return CreateAssetCategoryResponse
     */
    CompletableFuture<CreateAssetCategoryResponse> createAssetCategory(CreateAssetCategoryRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API queries media asset content understanding jobs.</p>
     * 
     * @param request the request parameters of CreateInfiniteCanvas  CreateInfiniteCanvasRequest
     * @return CreateInfiniteCanvasResponse
     */
    CompletableFuture<CreateInfiniteCanvasResponse> createInfiniteCanvas(CreateInfiniteCanvasRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation generates temporary OSS upload credentials to allow clients to upload files directly to a specified OSS bucket.</li>
     * <li>The FileExt parameter is required. It specifies the extension of the file to upload, such as mp4 or wav. Do not include a period.</li>
     * <li>The FileType parameter is optional. The default value is Media. It affects the path segment in the returned ObjectKey.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateOssUpload  CreateOssUploadRequest
     * @return CreateOssUploadResponse
     */
    CompletableFuture<CreateOssUploadResponse> createOssUpload(CreateOssUploadRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a project in a specified workspace and returns the project ID. If WorkspaceId is not specified, the default workspace of the current account is used. After the project is created, you can call GetProject to query the details or call ListProjects to list projects.</p>
     * 
     * @param request the request parameters of CreateProject  CreateProjectRequest
     * @return CreateProjectResponse
     */
    CompletableFuture<CreateProjectResponse> createProject(CreateProjectRequest request);

    /**
     * @param request the request parameters of CreateStoryboard  CreateStoryboardRequest
     * @return CreateStoryboardResponse
     */
    CompletableFuture<CreateStoryboardResponse> createStoryboard(CreateStoryboardRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation supports two modes: creating a new media asset and overwriting an existing one.</li>
     * <li>When creating a new media asset, the FileInfo and MediaMetaData parameters are required.</li>
     * <li>When overwriting an existing media asset, set Overwrite to true and provide MediaId.</li>
     * <li>You can specify the credential type by using CredentialType. The default value is STS_TOKEN.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateUploadMedia  CreateUploadMediaRequest
     * @return CreateUploadMediaResponse
     */
    CompletableFuture<CreateUploadMediaResponse> createUploadMedia(CreateUploadMediaRequest request);

    /**
     * <b>description</b> :
     * <p>Creates a studio and triggers the automatic creation of a default project for the studio. Returns the WorkspaceId and the ProjectId of the default project. You can use the ProjectId directly without creating the default project again.</p>
     * 
     * @param request the request parameters of CreateWorkspace  CreateWorkspaceRequest
     * @return CreateWorkspaceResponse
     */
    CompletableFuture<CreateWorkspaceResponse> createWorkspace(CreateWorkspaceRequest request);

    /**
     * <b>description</b> :
     * <p>This operation also deletes its subcategories, including level-2 and level-3 subcategories. Proceed with caution.</p>
     * 
     * @param request the request parameters of DeleteAssetCategory  DeleteAssetCategoryRequest
     * @return DeleteAssetCategoryResponse
     */
    CompletableFuture<DeleteAssetCategoryResponse> deleteAssetCategory(DeleteAssetCategoryRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API operation queries media asset content understanding jobs.</p>
     * 
     * @param request the request parameters of DeleteInfiniteCanvas  DeleteInfiniteCanvasRequest
     * @return DeleteInfiniteCanvasResponse
     */
    CompletableFuture<DeleteInfiniteCanvasResponse> deleteInfiniteCanvas(DeleteInfiniteCanvasRequest request);

    /**
     * @param request the request parameters of DeleteMedias  DeleteMediasRequest
     * @return DeleteMediasResponse
     */
    CompletableFuture<DeleteMediasResponse> deleteMedias(DeleteMediasRequest request);

    /**
     * <b>description</b> :
     * <p>Deletes a project by ProjectId. The caller must have project management permissions.
     * Default projects cannot be deleted. If you attempt to delete a default project, DefaultProductionNotSupported is returned. This operation marks the project as deleted and does not physically delete all assets in the project.</p>
     * 
     * @param request the request parameters of DeleteProject  DeleteProjectRequest
     * @return DeleteProjectResponse
     */
    CompletableFuture<DeleteProjectResponse> deleteProject(DeleteProjectRequest request);

    /**
     * <b>description</b> :
     * <blockquote>
     * <p>Notice:  The AI generation-related API operations in the current 2026-03-19 API version will be retired soon. Upgrade to the 2026-07-07 API version.</p>
     * </blockquote>
     * 
     * @param request the request parameters of GenerateYikeLoginToken  GenerateYikeLoginTokenRequest
     * @return GenerateYikeLoginTokenResponse
     */
    CompletableFuture<GenerateYikeLoginTokenResponse> generateYikeLoginToken(GenerateYikeLoginTokenRequest request);

    /**
     * @param request the request parameters of GetAIAppJob  GetAIAppJobRequest
     * @return GetAIAppJobResponse
     */
    CompletableFuture<GetAIAppJobResponse> getAIAppJob(GetAIAppJobRequest request);

    /**
     * @param request the request parameters of GetAgentJob  GetAgentJobRequest
     * @return GetAgentJobResponse
     */
    CompletableFuture<GetAgentJobResponse> getAgentJob(GetAgentJobRequest request);

    /**
     * @param request the request parameters of GetAssetCategory  GetAssetCategoryRequest
     * @return GetAssetCategoryResponse
     */
    CompletableFuture<GetAssetCategoryResponse> getAssetCategory(GetAssetCategoryRequest request);

    /**
     * @param request the request parameters of GetImageGenerationJob  GetImageGenerationJobRequest
     * @return GetImageGenerationJobResponse
     */
    CompletableFuture<GetImageGenerationJobResponse> getImageGenerationJob(GetImageGenerationJobRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API queries media asset content understanding jobs.</p>
     * 
     * @param request the request parameters of GetInfiniteCanvas  GetInfiniteCanvasRequest
     * @return GetInfiniteCanvasResponse
     */
    CompletableFuture<GetInfiniteCanvasResponse> getInfiniteCanvas(GetInfiniteCanvasRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API operation queries media asset content understanding jobs.</p>
     * 
     * @param request the request parameters of GetMedia  GetMediaRequest
     * @return GetMediaResponse
     */
    CompletableFuture<GetMediaResponse> getMedia(GetMediaRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This operation queries media content comprehension jobs.</p>
     * 
     * @param request the request parameters of GetMediaComprehensionJob  GetMediaComprehensionJobRequest
     * @return GetMediaComprehensionJobResponse
     */
    CompletableFuture<GetMediaComprehensionJobResponse> getMediaComprehensionJob(GetMediaComprehensionJobRequest request);

    /**
     * <b>description</b> :
     * <p>The IDs in the examples are masked. When querying, use the complete JobId returned when the task is submitted. Do not pass example values that contain <code>****</code>. Pass the JobId returned by SubmitMontageJob to query the task progress and delivery results. Query the task every 5 to 10 seconds until the task succeeds or fails.</p>
     * <h3>Determine task status</h3>
     * <ul>
     * <li>When MontageJob.Status is Queued or Running, the task is queued or running. You can check the current stage through MontageJob.Stage. ShotsScript indicates generating the shot script, MaterialSupplement indicates supplementing materials, EditAssemble indicates assembling the timeline and rendering based on the configuration, and Completed indicates completion.</li>
     * <li>When Status is Succeeded, you can obtain the results. When Status is Failed, stop polling. When troubleshooting a failed task, keep the JobId, RequestId, and Stage.</li>
     * </ul>
     * <h3>Obtain results</h3>
     * <p>The following fields show examples of two delivery modes. The actual return depends on the configuration during submission.</p>
     * <ul>
     * <li>By default, a final video is generated. Parse MontageJob.ResultUrls from a JSON string into an array, and read the Url of each item to obtain the final video. MediaId indicates the media asset ID of the final video, and Duration indicates the duration of the final video in seconds.</li>
     * <li>If you set Config.Assemble.RenderEnabled to false during submission, only the timeline is output. Parse MontageJob.Timelines from a JSON string into an array, and read TimelineId and DownloadURL.
     * If the download URL expires, you can use the same JobId to query again.</li>
     * </ul>
     * 
     * @param request the request parameters of GetMontageJob  GetMontageJobRequest
     * @return GetMontageJobResponse
     */
    CompletableFuture<GetMontageJobResponse> getMontageJob(GetMontageJobRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the basic information of a project and the permissions of the current caller on the project based on the ProjectId. The project information is contained in the Project object of the response and does not include the list of project assets.</p>
     * 
     * @param request the request parameters of GetProject  GetProjectRequest
     * @return GetProjectResponse
     */
    CompletableFuture<GetProjectResponse> getProject(GetProjectRequest request);

    /**
     * @param request the request parameters of GetStoryboard  GetStoryboardRequest
     * @return GetStoryboardResponse
     */
    CompletableFuture<GetStoryboardResponse> getStoryboard(GetStoryboardRequest request);

    /**
     * @param request the request parameters of GetStoryboardTaskStatus  GetStoryboardTaskStatusRequest
     * @return GetStoryboardTaskStatusResponse
     */
    CompletableFuture<GetStoryboardTaskStatusResponse> getStoryboardTaskStatus(GetStoryboardTaskStatusRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the status and result of a single task by using the JobId returned by the submit operation. When the Status is Finished, you can read the output media assets in Result. Executing indicates that the task is still running.
     * This operation uses AppParams to return the task input parameters. The corresponding field name in the batch query operation is AppInputConfig. The output results are categorized into ImageResult, VideoResult, and AudioResult. Each category contains MediaId and OutputUrl.</p>
     * 
     * @param request the request parameters of GetVideoCharacterReplaceJob  GetVideoCharacterReplaceJobRequest
     * @return GetVideoCharacterReplaceJobResponse
     */
    CompletableFuture<GetVideoCharacterReplaceJobResponse> getVideoCharacterReplaceJob(GetVideoCharacterReplaceJobRequest request);

    /**
     * @param request the request parameters of GetVideoCreativeGenerationJob  GetVideoCreativeGenerationJobRequest
     * @return GetVideoCreativeGenerationJobResponse
     */
    CompletableFuture<GetVideoCreativeGenerationJobResponse> getVideoCreativeGenerationJob(GetVideoCreativeGenerationJobRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the status, input, parameters, and final results of a video text removal job based on the <code>JobId</code>.</p>
     * 
     * @param request the request parameters of GetVideoDetextJob  GetVideoDetextJobRequest
     * @return GetVideoDetextJobResponse
     */
    CompletableFuture<GetVideoDetextJobResponse> getVideoDetextJob(GetVideoDetextJobRequest request);

    /**
     * @param request the request parameters of GetVideoEnhanceJob  GetVideoEnhanceJobRequest
     * @return GetVideoEnhanceJobResponse
     */
    CompletableFuture<GetVideoEnhanceJobResponse> getVideoEnhanceJob(GetVideoEnhanceJobRequest request);

    /**
     * @param request the request parameters of GetVideoGenerationJob  GetVideoGenerationJobRequest
     * @return GetVideoGenerationJobResponse
     */
    CompletableFuture<GetVideoGenerationJobResponse> getVideoGenerationJob(GetVideoGenerationJobRequest request);

    /**
     * <b>description</b> :
     * <p>Queries a viral video remake job by using the job ID returned by SubmitVideoRemakeRenderJob, and returns the job status, current stage, content comprehension result, creative script, and rendered video.</p>
     * 
     * @param request the request parameters of GetVideoRemakeRenderJob  GetVideoRemakeRenderJobRequest
     * @return GetVideoRemakeRenderJobResponse
     */
    CompletableFuture<GetVideoRemakeRenderJobResponse> getVideoRemakeRenderJob(GetVideoRemakeRenderJobRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the status, input, parameters, and final results of a video translation job based on JobId.</p>
     * 
     * @param request the request parameters of GetVideoTranslationJob  GetVideoTranslationJobRequest
     * @return GetVideoTranslationJobResponse
     */
    CompletableFuture<GetVideoTranslationJobResponse> getVideoTranslationJob(GetVideoTranslationJobRequest request);

    /**
     * @param request the request parameters of GetYikeAccountCredit  GetYikeAccountCreditRequest
     * @return GetYikeAccountCreditResponse
     */
    CompletableFuture<GetYikeAccountCreditResponse> getYikeAccountCredit(GetYikeAccountCreditRequest request);

    /**
     * @param request the request parameters of GetYikeJobCredit  GetYikeJobCreditRequest
     * @return GetYikeJobCreditResponse
     */
    CompletableFuture<GetYikeJobCreditResponse> getYikeJobCredit(GetYikeJobCreditRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This operation queries media content understanding jobs.</p>
     * 
     * @param request the request parameters of ImportMedia  ImportMediaRequest
     * @return ImportMediaResponse
     */
    CompletableFuture<ImportMediaResponse> importMedia(ImportMediaRequest request);

    /**
     * @param request the request parameters of ListAssetCategories  ListAssetCategoriesRequest
     * @return ListAssetCategoriesResponse
     */
    CompletableFuture<ListAssetCategoriesResponse> listAssetCategories(ListAssetCategoriesRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This operation queries media asset content understanding jobs.</p>
     * 
     * @param request the request parameters of ListInfiniteCanvases  ListInfiniteCanvasesRequest
     * @return ListInfiniteCanvasesResponse
     */
    CompletableFuture<ListInfiniteCanvasesResponse> listInfiniteCanvases(ListInfiniteCanvasesRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation retrieves all media folders in a specified project (<code>ProductionId</code>). Pagination is supported by using the <code>PageNo</code> and <code>PageSize</code> parameters.</li>
     * <li>If <code>ProductionId</code> is not provided, the default project of the current account is used.</li>
     * </ul>
     * 
     * @param request the request parameters of ListMediaFolders  ListMediaFoldersRequest
     * @return ListMediaFoldersResponse
     */
    CompletableFuture<ListMediaFoldersResponse> listMediaFolders(ListMediaFoldersRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the list of projects accessible to the current caller. You can use WorkspaceId to filter projects by workspace. For pagination, specify both PageNo and PageSize as positive integers starting from 1. If valid values are not provided for both parameters, the query defaults to page 1 with 10 entries per page. The response includes ProjectList but does not include TotalCount. MaxResults and NextToken are retained for backward compatibility and are not used for pagination.</p>
     * 
     * @param request the request parameters of ListProjects  ListProjectsRequest
     * @return ListProjectsResponse
     */
    CompletableFuture<ListProjectsResponse> listProjects(ListProjectsRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the list of workspaces accessible to the current caller. You can use PageNo and PageSize to paginate the results. The default page number is 1, and the default page size is 10. The response includes WorkspaceList and TotalCount. The ID of the default project for a workspace is returned in the DefaultProjectId field.</p>
     * 
     * @param request the request parameters of ListWorkspaces  ListWorkspacesRequest
     * @return ListWorkspacesResponse
     */
    CompletableFuture<ListWorkspacesResponse> listWorkspaces(ListWorkspacesRequest request);

    /**
     * <b>description</b> :
     * <p>Before submitting a task, validates the input materials for a specified application. AppParams is a JSON-serialized string. The field names must match the input definition of the application corresponding to the AppId. Image, audio, and video materials must match the input types and be accessible.
     * If Status is Success, the validation passes and Result is an empty array. If Status is Failed, Result returns the failed parameter keys and error codes for each item. This operation does not create a task. After the validation passes, call SubmitVideoCharacterReplaceJob to submit the task.</p>
     * 
     * @param request the request parameters of PrecheckVideoCharacterReplaceJob  PrecheckVideoCharacterReplaceJobRequest
     * @return PrecheckVideoCharacterReplaceJobResponse
     */
    CompletableFuture<PrecheckVideoCharacterReplaceJobResponse> precheckVideoCharacterReplaceJob(PrecheckVideoCharacterReplaceJobRequest request);

    /**
     * @param request the request parameters of SearchMedia  SearchMediaRequest
     * @return SearchMediaResponse
     */
    CompletableFuture<SearchMediaResponse> searchMedia(SearchMediaRequest request);

    /**
     * @param request the request parameters of SubmitAIAppJob  SubmitAIAppJobRequest
     * @return SubmitAIAppJobResponse
     */
    CompletableFuture<SubmitAIAppJobResponse> submitAIAppJob(SubmitAIAppJobRequest request);

    /**
     * @param request the request parameters of SubmitAgentJob  SubmitAgentJobRequest
     * @return SubmitAgentJobResponse
     */
    CompletableFuture<SubmitAgentJobResponse> submitAgentJob(SubmitAgentJobRequest request);

    /**
     * @param request the request parameters of SubmitImageGenerationJob  SubmitImageGenerationJobRequest
     * @return SubmitImageGenerationJobResponse
     */
    CompletableFuture<SubmitImageGenerationJobResponse> submitImageGenerationJob(SubmitImageGenerationJobRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API operation performs content understanding based on provided media files, such as video URLs. Additionally, you can pass custom parameters through the <code>UserData</code> field, which are returned as-is in the callback.</p>
     * 
     * @param request the request parameters of SubmitMediaComprehensionJob  SubmitMediaComprehensionJobRequest
     * @return SubmitMediaComprehensionJobResponse
     */
    CompletableFuture<SubmitMediaComprehensionJobResponse> submitMediaComprehensionJob(SubmitMediaComprehensionJobRequest request);

    /**
     * <b>description</b> :
     * <p>Submit a single request to generate storyboards, supplement media, and complete editing. The job runs asynchronously and generates a vertical video with voiceover and no automatic subtitles by default.
     * <strong>The IDs in the examples are masked.</strong> When making a call, replace values containing **** with actual IDs that you have permission to use. When using the default voice, omit VoiceId.
     * <strong>Quick configuration guide</strong></p>
     * <ul>
     * <li>To provide only media and requirements, fill in Input.Media and Input.Prompt, and set Config to {}.</li>
     * <li>To fix the voiceover script and duration, fill in Input.CreativeScript and Config.DurationTarget. For deduplication across multiple plans, refer to Config.Shots.</li>
     * <li>To select a voice or adjust the synthesis speed, refer to Config.Voiceover and Config.Supplement.Voiceover respectively.</li>
     * <li>To retrieve only the timeline, adjust the pacing, or add background music, refer to Config.Assemble. To borrow the style of a reference video, refer to the reference editing section at the end.</li>
     * </ul>
     * <h3>First invocation</h3>
     * <ol>
     * <li>Prepare 1 to 50 videos or images that you have permission to use. Replace the media IDs and URLs in the examples with your own values.</li>
     * <li>Paste the corresponding JSON into the <strong>Input</strong> and <strong>Config</strong> input boxes in the OpenAPI Explorer. You can leave ProjectId empty for the first creation. When using an SDK, convert each object into a sequence once and pass them to the string parameters with the same names.</li>
     * <li>After a successful commit, save the returned JobId and ProjectId. Use the JobId to invoke <a href="https://api.aliyun.com/api/Yike/2026-07-07/GetMontageJob">GetMontageJob</a>. Query the status every 5 to 10 seconds. Queued and Running indicate that the job is still being processed. When the status is Succeeded, parse the JSON array string in MontageJob.ResultUrls to obtain the final video. When the status is Failed, stop polling. For troubleshooting, keep the RequestId, JobId, and MontageJob.Stage.
     * <strong>Simplest request</strong>
     * Fill in the media and editing requirements in Input.</li>
     * </ol>
     * <pre><code class="language-json">{
     *   &quot;Media&quot;: [
     *     {
     *       &quot;MediaId&quot;: &quot;4a5f****e297&quot;
     *     }
     *   ],
     *   &quot;Prompt&quot;: &quot;Edit a hoodie showcase video, highlight fabric details, and add a Chinese voiceover.&quot;
     * }
     * </code></pre>
     * <p>Config is required. To use the default configurations, set it to {}.</p>
     * <h3>Example 1: Generate a 10-second vertical video with voiceover based on the original script</h3>
     * <p><strong>Input</strong>: The following example uses a mix of media IDs and video URLs. Place the original voiceover script in CreativeScript and the shot requirements in Prompt.</p>
     * <pre><code class="language-json">{
     *   &quot;Media&quot;: [
     *     {
     *       &quot;MediaId&quot;: &quot;4a5f****e297&quot;,
     *       &quot;Type&quot;: &quot;video&quot;,
     *       &quot;Description&quot;: &quot;Full-body shot of the hoodie&quot;
     *     },
     *     {
     *       &quot;MediaUrl&quot;: &quot;https://example-bucket.oss-cn-shanghai.aliyuncs.com/sleeve.mp4&quot;,
     *       &quot;Type&quot;: &quot;video&quot;,
     *       &quot;Description&quot;: &quot;Close-up of cuffs and fabric&quot;
     *     }
     *   ],
     *   &quot;Prompt&quot;: &quot;Edit according to the original voiceover script. First show the full-body effect, then cut to close-ups of the fabric and cuffs. Use only the provided footage.&quot;,
     *   &quot;CreativeScript&quot;: &quot;This hoodie has a loose fit, allowing you to raise your arms freely. The fabric is soft and skin-friendly, and the cuffs are gently gathered, making it simple and comfortable for daily wear.&quot;
     * }
     * </code></pre>
     * <p><strong>Config</strong>: Outputs a 1080 × 1920 video at 30 frames per second. Disabling automatic subtitles preserves the existing text in the original media.</p>
     * <pre><code class="language-json">{
     *   &quot;DurationTarget&quot;: 10,
     *   &quot;AspectRatio&quot;: &quot;9:16&quot;,
     *   &quot;Voiceover&quot;: {
     *     &quot;VoiceId&quot;: &quot;long****yue&quot;
     *   },
     *   &quot;SubtitleEnabled&quot;: false,
     *   &quot;OutputMediaConfig&quot;: {
     *     &quot;Width&quot;: 1080,
     *     &quot;Height&quot;: 1920,
     *     &quot;Fps&quot;: 30
     *   }
     * }
     * </code></pre>
     * <h3>Example 2: Preserve the original audio and retrieve only the editing timeline</h3>
     * <p>Provide videos with audio in Input.Media, set Input.Prompt to &quot;Preserve the original on-site audio and edit the complete operation process&quot;, and omit CreativeScript. Fill the following object into Config. After the job succeeds, parse MontageJob.Timelines. You do not need to wait for the final video URL.</p>
     * <pre><code class="language-json">{
     *   &quot;Voiceover&quot;: {
     *     &quot;Enabled&quot;: false
     *   },
     *   &quot;PreserveOriginalAudio&quot;: true,
     *   &quot;Assemble&quot;: {
     *     &quot;RenderEnabled&quot;: false
     *   }
     * }
     * </code></pre>
     * <h3>Request parameter quick reference</h3>
     * <p>The following tables list subfields by object. A dot indicates a nested level. For example, Voiceover.Enabled is written as {&quot;Voiceover&quot;:{&quot;Enabled&quot;:false}}. Field names and enum values are case-sensitive. Omit optional fields that are not used, and do not pass null. Write Boolean values as true or false, and do not enclose numbers in quotes.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and method</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Input</td>
     * <td>String</td>
     * <td>Yes</td>
     * <td>The JSON string for media and creation requirements. It must include Media and Prompt.</td>
     * </tr>
     * <tr>
     * <td>Config</td>
     * <td>String</td>
     * <td>Yes</td>
     * <td>The JSON string for editing configuration. Set it to {} for the default configurations. Do not leave it empty.</td>
     * </tr>
     * <tr>
     * <td>ProjectId</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The ID of an existing editing project. It must be 1 to 64 characters in length. If omitted, automatic creation is performed. Use JobId to query the node.</td>
     * </tr>
     * </tbody></table>
     * <h3>Input: Media and creation requirements</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Media</td>
     * <td>Object[]</td>
     * <td>Yes</td>
     * <td>1 to 50 videos or images. You can use a mix of both. Do not pass the same media repeatedly.</td>
     * </tr>
     * <tr>
     * <td>Media[].MediaId</td>
     * <td>String</td>
     * <td>Mutually exclusive with MediaUrl</td>
     * <td>The registered media ID that you have permission to use. It must be 1 to 128 characters in length.</td>
     * </tr>
     * <tr>
     * <td>Media[].MediaUrl</td>
     * <td>String</td>
     * <td>Mutually exclusive with MediaId</td>
     * <td>A readable HTTP or HTTPS direct link to the media. It can be up to 4,096 characters in length. MediaURL is also supported, but the two spellings cannot be used at the same time. HTTPS is recommended. The service imports the media before editing.</td>
     * </tr>
     * <tr>
     * <td>Media[].Type</td>
     * <td>String</td>
     * <td>Required when MediaUrl is passed</td>
     * <td>Set to video for videos and image for images. It can be omitted when MediaId is used.</td>
     * </tr>
     * <tr>
     * <td>Media[].Description</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Describes the footage. It can be up to 2,000 characters in length. For example, &quot;Model raises arm, close-up of cuffs&quot;.</td>
     * </tr>
     * <tr>
     * <td>Prompt</td>
     * <td>String</td>
     * <td>Yes</td>
     * <td>1 to 20,000 characters. Specifies the purpose, shot sequence, and pacing. The storyboard, media supplementation, and editing stages all receive this requirement.</td>
     * </tr>
     * <tr>
     * <td>CreativeScript</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Specifies the original voiceover script. It must be 1 to 20,000 characters in length. If omitted, the voiceover can be planned based on the Prompt. When a script is provided, Prompt is still required, and ScriptCount can only be 1.</td>
     * </tr>
     * <tr>
     * <td>StructureDescription</td>
     * <td>String</td>
     * <td>No</td>
     * <td>1 to 20,000 characters. For example, &quot;First demonstrate the pain point, then show the operation, and finally summarize the effect&quot;.</td>
     * </tr>
     * <tr>
     * <td>Products</td>
     * <td>Object[]</td>
     * <td>No</td>
     * <td>Product information. Up to 1 item. For example, [{&quot;Title&quot;:&quot;Hooded sweatshirt&quot;,&quot;SellingPoints&quot;:[&quot;Soft&quot;,&quot;Loose fit&quot;]}].</td>
     * </tr>
     * <tr>
     * <td>Products[].Title</td>
     * <td>String</td>
     * <td>Required when product is provided</td>
     * <td>The product name. It must be 1 to 100 characters in length.</td>
     * </tr>
     * <tr>
     * <td>Products[].SellingPoints</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>A list of selling points. Up to 20 items, each 1 to 200 characters in length.</td>
     * </tr>
     * <tr>
     * <td>ReferenceMedia</td>
     * <td>Object</td>
     * <td>No</td>
     * <td>The reference video and sampling range. For details, see the &quot;Reference editing&quot; section below.</td>
     * </tr>
     * <tr>
     * <td><strong>When using media URLs</strong>, make sure that the URL import capability is enabled in the current region. Use direct links that include the domain name and file path, without ports, fragment identifiers, or encoded path separators. Private media must have read permissions, and temporary URLs must remain valid during the import period. Use registered MediaIds whenever possible.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Config: Duration, audio, and output specifications</h3>
     * <p>Default values are used when the fields in the following table are not specified. Advanced configurations for storyboards, media supplementation, and editing are placed in the Shots, Supplement, and Assemble objects respectively.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>DurationTarget</td>
     * <td>Number</td>
     * <td>No</td>
     * <td>The target duration in seconds. Valid values: 1.5 to 600. Decimals are supported. When set, the system plans for a fixed duration by default. If omitted, the duration is planned based on the Prompt and media.</td>
     * </tr>
     * <tr>
     * <td>AspectRatio</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The aspect ratio of the final video. Valid values: 9:16 for vertical (default), 16:9 for horizontal, and 1:1 for square.</td>
     * </tr>
     * <tr>
     * <td>Voiceover.Enabled</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to arrange a voiceover. Default value: true. Set to false if no voiceover is needed, and omit VoiceId at the same time.</td>
     * </tr>
     * <tr>
     * <td>Voiceover.VoiceId</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The ID of an available voice. It must be 1 to 160 characters in length. During automatic voiceover, if no voice, model, or intelligent voice selection is specified, the system uses the default voice.</td>
     * </tr>
     * <tr>
     * <td>SubtitleEnabled</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to add voiceover subtitles. Default value: false. Set to true if subtitles are needed.</td>
     * </tr>
     * <tr>
     * <td>PreserveOriginalAudio</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to preserve the original audio of the media. Default value: false. When using only the original audio, disable Voiceover.Enabled at the same time.</td>
     * </tr>
     * <tr>
     * <td>OutputMediaConfig.Width</td>
     * <td>Integer</td>
     * <td>Required when Height is specified</td>
     * <td>The output width in pixels. It must be an even number from 2 to 4,096.</td>
     * </tr>
     * <tr>
     * <td>OutputMediaConfig.Height</td>
     * <td>Integer</td>
     * <td>Required when Width is specified</td>
     * <td>The output height in pixels. It must be an even number from 2 to 4,096. The aspect ratio must match AspectRatio.</td>
     * </tr>
     * <tr>
     * <td>OutputMediaConfig.Fps</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The frames per second. Valid values: 1 to 60. Default value: 30.</td>
     * </tr>
     * <tr>
     * <td>When width and height are not specified, the resolution is 720 × 1280 for vertical, 1280 × 720 for horizontal, and 720 × 720 for square.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Config.AutoRepair: Automatic repair</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Enabled</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to attempt to repair recoverable issues. Default value: true.</td>
     * </tr>
     * <tr>
     * <td>MaxRounds</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The maximum number of repair rounds. Valid values: 0 to 5. Default value: 2.</td>
     * </tr>
     * <tr>
     * <td>AllowReplaceVisual</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to allow reselecting footage. Default value: true.</td>
     * </tr>
     * <tr>
     * <td>AllowRewriteNarration</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to allow rewriting the voiceover. Default value: false. Keep it disabled when the original script must be preserved.</td>
     * </tr>
     * <tr>
     * <td>AllowRegenerateVoiceover</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to allow regenerating the voiceover. Default value: false. When explicitly specifying a synthesis model and enabling regeneration, you must specify a matching VoiceId.</td>
     * </tr>
     * <tr>
     * <td><strong>When specifying both duration and original script</strong>, keep the default repair strategy and provide more available shots than the target duration requires. The job may still fail if the voiceover is too long, the footage is insufficient, or the speed adjustment exceeds the allowed range.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h3>Config.Shots: Storyboard planning</h3>
     * <p>You can omit the entire Shots object when you only need to specify the duration, aspect ratio, and voice. The availability of the following advanced configurations depends on the current region and enabled capabilities.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>ScriptCount</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The number of storyboard plans to generate. Valid values: 1 to 10. Default value: 1. It can only be 1 when CreativeScript is provided.</td>
     * </tr>
     * <tr>
     * <td>OutputLanguage</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The output language. Valid values: zh for Chinese (default) and en for English.</td>
     * </tr>
     * <tr>
     * <td>Industry</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The industry name. Default value: &quot;General&quot;. For example, &quot;Apparel&quot;.</td>
     * </tr>
     * <tr>
     * <td>CustomPrompt</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Supplementary requirements used only for the storyboard. It must be 1 to 20,000 characters in length. Place full-process requirements in Input.Prompt.</td>
     * </tr>
     * <tr>
     * <td>Structure</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>Lists content segments in order. At least 1 item is required, and no duplicates are allowed. For example, [&quot;Show finished product&quot;,&quot;Operation process&quot;,&quot;Effect comparison&quot;].</td>
     * </tr>
     * <tr>
     * <td>DurationPolicy.Mode</td>
     * <td>String</td>
     * <td>No</td>
     * <td>fixed sets a fixed target. Do not fill in Min or Max. flexible allows adjustment within a range. Fill in DurationTarget at the same time.</td>
     * </tr>
     * <tr>
     * <td>DurationPolicy.Min</td>
     * <td>Number</td>
     * <td>Required when flexible is used</td>
     * <td>The minimum duration in seconds. When setting a range, ensure 1.5 ≤ Min ≤ DurationTarget ≤ Max ≤ 600.</td>
     * </tr>
     * <tr>
     * <td>DurationPolicy.Max</td>
     * <td>Number</td>
     * <td>Required when flexible is used</td>
     * <td>The maximum duration in seconds. For example, if the target is 30 seconds, allow 28 to 32 seconds.</td>
     * </tr>
     * <tr>
     * <td>Voiceover.Speed</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The estimated voiceover speed for the storyboard. Valid values: Slow, Normal (default), and Fast.</td>
     * </tr>
     * <tr>
     * <td>Voiceover.SpeechRate</td>
     * <td>Number</td>
     * <td>No</td>
     * <td>The estimated speech rate multiplier. Valid values: 0.5 to 2. It takes precedence over Speed. To adjust the actual synthesis speed, use Supplement.Voiceover.Speed.</td>
     * </tr>
     * <tr>
     * <td>PlanningStrategy</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Valid values: auto (default), material_first, creative_first, and hybrid.</td>
     * </tr>
     * <tr>
     * <td>CreativeFreedom</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The degree of creative freedom. Valid values: conservative, balanced (default), and exploratory.</td>
     * </tr>
     * <tr>
     * <td>MaterialPolicy.AllowSupplement</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to allow the storyboard to request additional footage. Default value: false. Voiceovers can still be generated when this is disabled.</td>
     * </tr>
     * <tr>
     * <td>MaterialPolicy.AllowedSources</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>Must include provided for your own media. You can add search for retrieval and generate for generation. By default, only your own media is used. When supplementation is enabled, retrieval is allowed by default. You must also configure the corresponding Supplement strategy.</td>
     * </tr>
     * <tr>
     * <td>Background.MediaId</td>
     * <td>String</td>
     * <td>Required when Background is set</td>
     * <td>The media ID of the full-video background image. It cannot be used together with Assemble.BackgroundTemplate.</td>
     * </tr>
     * <tr>
     * <td>Background.Scope</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The scope of the background application. Only FullTimeline is supported.</td>
     * </tr>
     * <tr>
     * <td>Background.FitMode</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Valid values: Contain to display fully (default) and Cover to fill and crop.</td>
     * </tr>
     * <tr>
     * <td>EditorialPreset</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Set to Promo to use the promotional preset. If omitted, no preset is specified. EditorialPreset is set separately for each stage.</td>
     * </tr>
     * <tr>
     * <td><strong>Deduplication rules for batch generation</strong> are placed in Config.Shots.DiversityPolicy. It measures the overlap within the same job based on the time intervals of the source media.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Field</td>
     * <td>Type</td>
     * <td>Required</td>
     * <td>Purpose and usage</td>
     * </tr>
     * <tr>
     * <td>---</td>
     * <td>---</td>
     * <td>---</td>
     * <td>---</td>
     * </tr>
     * <tr>
     * <td>Enabled</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to enable deduplication. Default value: false.</td>
     * </tr>
     * <tr>
     * <td>Scope</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The effective scope. Only job is supported.</td>
     * </tr>
     * <tr>
     * <td>MaxPairwiseOverlapRatio</td>
     * <td>Number</td>
     * <td>No</td>
     * <td>The maximum allowed overlap ratio between any two plans. Valid values: 0 to 1. Default value: 0.2.</td>
     * </tr>
     * <tr>
     * <td>MaxSourceIntervalUses</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The maximum number of times the same source interval can be used. Valid values: 1 to 10. Default value: 2.</td>
     * </tr>
     * <tr>
     * <td>ExemptRequiredSegments</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to exempt required segments. Default value: true.</td>
     * </tr>
     * <tr>
     * <td>OnInsufficient</td>
     * <td>String</td>
     * <td>No</td>
     * <td>When media is insufficient, partial_failure allows some plans to fail (default), and best_effort tries to minimize overlap.</td>
     * </tr>
     * <tr>
     * <td><strong>Candidate shot evaluation</strong> is placed in Config.Shots.EditorialPolicy. All quantities and durations are integers.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Field</td>
     * <td>Type</td>
     * <td>Required</td>
     * <td>Purpose and usage</td>
     * </tr>
     * <tr>
     * <td>---</td>
     * <td>---</td>
     * <td>---</td>
     * <td>---</td>
     * </tr>
     * <tr>
     * <td>Enabled</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to evaluate the editing suitability of candidate clips. Default value: true.</td>
     * </tr>
     * <tr>
     * <td>MaxCandidates</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The maximum number of candidates to evaluate. Valid values: 1 to 32. Default value: 12.</td>
     * </tr>
     * <tr>
     * <td>InitialCandidates</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The number of candidates to evaluate in the first round. Valid values: 1 to 16. Default value: 6. It cannot exceed MaxCandidates.</td>
     * </tr>
     * <tr>
     * <td>MaxReviewSeconds</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The maximum total duration of media to evaluate. Valid values: 1 to 600 seconds. Default value: 180.</td>
     * </tr>
     * <tr>
     * <td>MaxClipSeconds</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The maximum evaluation duration for a single candidate. Valid values: 1 to 60 seconds. Default value: 30.</td>
     * </tr>
     * <tr>
     * <td>SamplingFps</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The number of frames extracted per second during evaluation. Valid values: 2 to 10. Default value: 4.</td>
     * </tr>
     * </tbody></table>
     * <h3>Config.Supplement: Media supplementation and synthesized voiceover</h3>
     * <p>By default, the system retrieves footage from the input media, reuses existing image overlays and music, and does not automatically generate new videos or images. To use a specified voice for the voiceover, simply fill in Config.Voiceover.VoiceId.</p>
     * <h4>Voiceover: Actual voiceover</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Mode</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Auto synthesizes on demand (default). ReuseOnly only reuses existing voiceovers. When reusing, pass only Mode and omit Config.Voiceover.VoiceId. You can omit the entire Supplement.Voiceover when voiceover is disabled.</td>
     * </tr>
     * <tr>
     * <td>Preset</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Adaptive automatically selects a voiceover scheme. It is only used for Auto. You cannot specify VoiceId, Model, Speed, Volume, or SampleRate at the same time.</td>
     * </tr>
     * <tr>
     * <td>Model</td>
     * <td>String</td>
     * <td>Required when manually adjusting synthesis parameters</td>
     * <td>Select Wonder-TTS-2.0 or Wonder-TTS-3.0. It is only used for Auto. If a voice is specified, it must match the model.</td>
     * </tr>
     * <tr>
     * <td>Speed</td>
     * <td>Number</td>
     * <td>No</td>
     * <td>The synthesis speed multiplier. Valid values: 0.5 to 2. Default value: 1 when a model is specified. A value greater than 1 speeds up the voiceover.</td>
     * </tr>
     * <tr>
     * <td>Volume</td>
     * <td>Number</td>
     * <td>No</td>
     * <td>The synthesis volume multiplier. Valid values: 0.5 to 2. Default value: 1 when a model is specified.</td>
     * </tr>
     * <tr>
     * <td>SampleRate</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The sampling rate in Hz. Valid values: 8000, 16000, 22050, 24000, 32000, 44100, or 48000. Default value: 24000 when a model is specified.</td>
     * </tr>
     * <tr>
     * <td>For example, the following Config estimates the voiceover duration at a 1.1× speech rate and synthesizes the voiceover. The first parameter is used for shot selection, and the second parameter affects the synthesized audio. The final video will also be adapted to the duration according to DurationFit.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <pre><code class="language-json">{
     *   &quot;Shots&quot;: {
     *     &quot;Voiceover&quot;: {
     *       &quot;SpeechRate&quot;: 1.1
     *     }
     *   },
     *   &quot;Supplement&quot;: {
     *     &quot;Voiceover&quot;: {
     *       &quot;Mode&quot;: &quot;Auto&quot;,
     *       &quot;Model&quot;: &quot;Wonder-TTS-3.0&quot;,
     *       &quot;Speed&quot;: 1.1
     *     }
     *   }
     * }
     * </code></pre>
     * <h4>Visual, ImageOverlay, and Music: Media supplementation strategies</h4>
     * <p>Visual controls the main footage. The default is SearchOnly, with 3 candidates. ImageOverlay controls image overlays, and Music controls the background music in the storyboard. The default for both is ReuseOnly, with 1 candidate. The fields in the following table are written into the corresponding objects, such as Config.Supplement.Visual.Strategy.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Strategy</td>
     * <td>String</td>
     * <td>No</td>
     * <td>ReuseOnly reuses only, SearchOnly searches only, SearchThenGenerate searches first and then generates, and GenerateOnly generates only. Music only supports the first two.</td>
     * </tr>
     * <tr>
     * <td>CandidateCount</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The number of candidates. Valid values: 1 to 10.</td>
     * </tr>
     * <tr>
     * <td>Search.Sources</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>Can be filled for search-only strategies. InputMedia uses input media (default), and SearchLibrary uses the media library. Both can be specified at the same time, but no duplicates are allowed.</td>
     * </tr>
     * <tr>
     * <td>Search.SearchLibraryIds</td>
     * <td>String[]</td>
     * <td>Required when SearchLibrary is selected</td>
     * <td>1 to 20 media library IDs that you have permission to search. No duplicates are allowed. Omit if no media library is selected.</td>
     * </tr>
     * <tr>
     * <td>Generation.AllowedMediaTypes</td>
     * <td>String[]</td>
     * <td>Required for generation strategies</td>
     * <td>Specifies the types that can be generated. For Visual, you can fill in [&quot;video&quot;,&quot;image&quot;] or one of them. For ImageOverlay, you can only fill in [&quot;image&quot;].</td>
     * </tr>
     * <tr>
     * <td>Generation.ReferenceMediaIds</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>Can be filled for generation-only strategies. Up to 20 unique generation reference media IDs. Do not use the IDs from Input.ReferenceMedia.</td>
     * </tr>
     * </tbody></table>
     * <h4>GenerationBudget: Generation quota</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>MaxVideoSeconds</td>
     * <td>Number</td>
     * <td>No</td>
     * <td>The total number of seconds of video that can be generated. Must be non-negative. Default value: 0.</td>
     * </tr>
     * <tr>
     * <td>MaxImages</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The total number of images that can be generated. Must be non-negative. Default value: 0.</td>
     * </tr>
     * <tr>
     * <td>MaxAttemptsPerSlot</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The maximum number of attempts per media slot. Valid values: 1 to 3. Default value: 2.</td>
     * </tr>
     * <tr>
     * <td>When using a generation strategy, set a positive quota for at least one allowed media type. When no generation strategy is used, the video and image quotas must be 0 or omitted. Generation quotas do not apply to repair rounds.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>For example, the following Config allows searching the input media when your own media is insufficient, and generates up to two images if footage is still lacking. If only original footage is allowed, omit this configuration.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <pre><code class="language-json">{
     *   &quot;Shots&quot;: {
     *     &quot;MaterialPolicy&quot;: {
     *       &quot;AllowSupplement&quot;: true,
     *       &quot;AllowedSources&quot;: [
     *         &quot;provided&quot;,
     *         &quot;search&quot;,
     *         &quot;generate&quot;
     *       ]
     *     }
     *   },
     *   &quot;Supplement&quot;: {
     *     &quot;Visual&quot;: {
     *       &quot;Strategy&quot;: &quot;SearchThenGenerate&quot;,
     *       &quot;Search&quot;: {
     *         &quot;Sources&quot;: [
     *           &quot;InputMedia&quot;
     *         ]
     *       },
     *       &quot;Generation&quot;: {
     *         &quot;AllowedMediaTypes&quot;: [
     *           &quot;image&quot;
     *         ]
     *       }
     *     },
     *     &quot;GenerationBudget&quot;: {
     *       &quot;MaxImages&quot;: 2
     *     }
     *   }
     * }
     * </code></pre>
     * <h3>Config.Assemble: Editing and output</h3>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>SelectionMode</td>
     * <td>String</td>
     * <td>No</td>
     * <td>QualityFirst prioritizes candidates with better quality (default). PreferDiversity prioritizes diversity.</td>
     * </tr>
     * <tr>
     * <td>DurationFit</td>
     * <td>String</td>
     * <td>No</td>
     * <td>GlobalSpeed assembles first and then adjusts the overall time (default). Speed allows clip speed changes to fit the duration. Constraints edits according to existing duration constraints. When using a fixed duration and preserving the original script, use the default value first.</td>
     * </tr>
     * <tr>
     * <td>RenderEnabled</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Default value: true, which renders the final video. Set to false to generate only the timeline. This field is placed in Assemble, while the subtitle switch is placed under Config.</td>
     * </tr>
     * <tr>
     * <td>QualityFailurePolicy</td>
     * <td>String</td>
     * <td>No</td>
     * <td>When quality does not meet the standards, DeliverPreview returns a preview if deliverable (default), and Fail marks the job as failed. Errors such as the inability to assemble a timeline may still cause failure.</td>
     * </tr>
     * <tr>
     * <td>PacingPolicy.Style</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The editing pacing. Natural (default) or Fast, which allows denser shot transitions.</td>
     * </tr>
     * <tr>
     * <td>KenBurnsEnabled</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to apply slow zoom or pan effects to static images.</td>
     * </tr>
     * <tr>
     * <td>BackgroundTemplate</td>
     * <td>String</td>
     * <td>No</td>
     * <td>wanjingyike-v1 is a built-in background. It only supports horizontal and vertical formats. It cannot be used together with the full-video background in the storyboard.</td>
     * </tr>
     * <tr>
     * <td>SourceFraming</td>
     * <td>Object[]</td>
     * <td>No</td>
     * <td>Specifies the framing range for original video intervals. Up to 100 items. Each item must fill in all fields listed below.</td>
     * </tr>
     * <tr>
     * <td>CreativeEditing</td>
     * <td>Object</td>
     * <td>No</td>
     * <td>Configures visual packaging such as titles and transitions, as well as sound effects.</td>
     * </tr>
     * <tr>
     * <td>BackgroundMusic</td>
     * <td>Object</td>
     * <td>No</td>
     * <td>Specifies or generates background music for the entire video. Do not set this repeatedly if the storyboard has already arranged background music.</td>
     * </tr>
     * <tr>
     * <td>SoundEffects</td>
     * <td>Object</td>
     * <td>No</td>
     * <td>Generates foley sounds for on-screen actions.</td>
     * </tr>
     * <tr>
     * <td>EditingKnowledge</td>
     * <td>Object</td>
     * <td>No</td>
     * <td>Retrieves editing methods based on specified conditions.</td>
     * </tr>
     * <tr>
     * <td><strong>Framing example</strong>: In SourceFraming, each item uses MediaId to specify the original video. Start and End are the start and end seconds of the source video, satisfying 0 ≤ Start &lt; End. Intervals for the same media cannot overlap. X and Y are the coordinates of the upper-left corner, ranging from 0 to 1. Width and Height are the width and height ratios, ranging from 0.01 to 1. The rectangle must not exceed the frame. The following object crops the middle 80% width from the 2nd to the 6th second.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <pre><code class="language-json">{&quot;MediaId&quot;:&quot;4a5f****e297&quot;,&quot;Start&quot;:2,&quot;End&quot;:6,&quot;X&quot;:0.1,&quot;Y&quot;:0,&quot;Width&quot;:0.8,&quot;Height&quot;:1}
     * </code></pre>
     * <h4>CreativeEditing: Creative packaging</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Enabled</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Set to true to enable autonomous packaging. If this object is passed but Enabled is omitted in non-reference editing, the default is false. Reference editing enables this by default.</td>
     * </tr>
     * <tr>
     * <td>Brief</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Packaging requirements. Up to 2,000 characters. For example, &quot;Display a concise title only at the beginning&quot;.</td>
     * </tr>
     * <tr>
     * <td>AllowedEffects</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>Allowed effect categories. No duplicates. Select from the list below when only some effects are needed.</td>
     * </tr>
     * <tr>
     * <td>RequiredEffects</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>Required categories. Default is empty. Packaging must be enabled, and the selected items must be within the allowed range.</td>
     * </tr>
     * <tr>
     * <td>AllowVisualTransitions</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to allow visual transitions. Default is false for normal packaging. It must be enabled when Transition or GraphicTransition is required.</td>
     * </tr>
     * <tr>
     * <td>RequireApplied</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to require the actual application of effects. Default value: false. When enabled, packaging must be enabled and at least one category of effects must be allowed.</td>
     * </tr>
     * <tr>
     * <td>PreferredEffectIds</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>Preferred effect IDs. Up to 20 unique valid catalog IDs.</td>
     * </tr>
     * <tr>
     * <td>Supported effect categories include Title, Motion, Music, SoundEffect, Transition, Sticker, TextMotion, Inset, GraphicTransition, Accent, Layout, LayerComposition, VFX, Filter, and Bubble.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h4>BackgroundMusic and SoundEffects: Background music and foley</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Mode</td>
     * <td>String</td>
     * <td>Required when this object is specified</td>
     * <td>Background music supports Reuse or Generate. Foley only supports Generate.</td>
     * </tr>
     * <tr>
     * <td>MediaId</td>
     * <td>String</td>
     * <td>Required when reusing music</td>
     * <td>The media ID of the music you have permission to use. When reusing, omit Model, Brief, and MaxGenerationJobs.</td>
     * </tr>
     * <tr>
     * <td>Model</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Used only for generation. Supports Wonder-Audio-1.5. If omitted, this model is used.</td>
     * </tr>
     * <tr>
     * <td>MaxGenerationJobs</td>
     * <td>Integer</td>
     * <td>Required for generation</td>
     * <td>The maximum number of jobs for each audio type. The minimum is Shots.ScriptCount, and the maximum is 10. RenderEnabled must be enabled during generation, and MediaId cannot be passed.</td>
     * </tr>
     * <tr>
     * <td>Required</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether this type of audio must be delivered. Default value: true for background music and false for foley.</td>
     * </tr>
     * <tr>
     * <td>Brief</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Can be filled only when generating background music. Up to 1,000 characters. Describes the style of the background music.</td>
     * </tr>
     * <tr>
     * <td>AllowLoop</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Can be filled only for background music. Specifies whether to allow looping. Default value: false.</td>
     * </tr>
     * <tr>
     * <td>DuckUnderSpeech</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Can be filled only for background music. Specifies whether to automatically lower the music volume during voiceovers. Default value: true.</td>
     * </tr>
     * <tr>
     * <td>When autonomous packaging is enabled at the same time, the allowed effects must include the corresponding Music or SoundEffect. Use Required to control whether it is mandatory, and do not repeat the requirement in RequiredEffects.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <h4>EditingKnowledge: Editing method retrieval</h4>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Enabled</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Specifies whether to enable this feature. Default value: false.</td>
     * </tr>
     * <tr>
     * <td>Query</td>
     * <td>String</td>
     * <td>No</td>
     * <td>The search query. Up to 2,000 characters.</td>
     * </tr>
     * <tr>
     * <td>MethodIds</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>Limits the editing methods. Up to 20 unique method IDs.</td>
     * </tr>
     * <tr>
     * <td>Limit</td>
     * <td>Integer</td>
     * <td>No</td>
     * <td>The number of returned items. Valid values: 1 to 10. Default value: 5.</td>
     * </tr>
     * </tbody></table>
     * <h3>Shared options for media supplementation and editing</h3>
     * <p>The following fields are filled into Config.Supplement or Config.Assemble respectively, and only take effect in the respective stage.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>ValidationMode</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Deferred defers some checks (default). Strict performs strict validation.</td>
     * </tr>
     * <tr>
     * <td>ReviewMode</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Draft performs draft-level evaluation (default). Full performs full evaluation. It does not exempt media authorization and necessary format validation.</td>
     * </tr>
     * <tr>
     * <td>EditorialPreset</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Promo for the promotional preset. The storyboard also supports specifying it separately under Config.Shots.</td>
     * </tr>
     * </tbody></table>
     * <h3>Reference editing</h3>
     * <p>When you need to borrow the style of another video, specify the reference video in Input.ReferenceMedia. Do not use the reference video as production media, background, background music, or generation reference image. Keep creative packaging enabled, and do not enable AllowRewriteNarration.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Purpose and usage</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>ReferenceMedia.MediaId</td>
     * <td>String</td>
     * <td>Required when a reference video is provided</td>
     * <td>The ID of an independent reference video. It must be 1 to 128 characters in length and contain only letters, numbers, underscores, or hyphens. URLs are not supported.</td>
     * </tr>
     * <tr>
     * <td>ReferenceMedia.StartTime</td>
     * <td>Number</td>
     * <td>No</td>
     * <td>The sampling start time in seconds. Must be non-negative. Default value: 0.</td>
     * </tr>
     * <tr>
     * <td>ReferenceMedia.EndTime</td>
     * <td>Number</td>
     * <td>No</td>
     * <td>The sampling end time in seconds. Must be greater than StartTime.</td>
     * </tr>
     * <tr>
     * <td>ReferenceMedia.Crop</td>
     * <td>Number[]</td>
     * <td>No</td>
     * <td>Fill in the relative frame ratios as [x,y,width,height]. Each value ranges from 0 to 1. Width and height must be greater than 0, and the area must not exceed the boundaries.</td>
     * </tr>
     * <tr>
     * <td>Config.ReferenceEditing is only available when a reference video is provided. When this object is omitted, the system adaptively references all dimensions.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>Field</td>
     * <td>Type</td>
     * <td>Required</td>
     * <td>Purpose and usage</td>
     * </tr>
     * <tr>
     * <td>---</td>
     * <td>---</td>
     * <td>---</td>
     * <td>---</td>
     * </tr>
     * <tr>
     * <td>Mode</td>
     * <td>String</td>
     * <td>No</td>
     * <td>Only Adaptive is supported for adaptive referencing.</td>
     * </tr>
     * <tr>
     * <td>PreserveNarration</td>
     * <td>Boolean</td>
     * <td>No</td>
     * <td>Preserves the original voiceover script. Only true is supported.</td>
     * </tr>
     * <tr>
     * <td>Dimensions</td>
     * <td>Object</td>
     * <td>No</td>
     * <td>Controls each dimension with a Boolean value. When the entire object is omitted, all dimensions are enabled. After filling it in, only dimensions explicitly set to true are enabled. At least 1 item must be selected.</td>
     * </tr>
     * <tr>
     * <td>Priority</td>
     * <td>String[]</td>
     * <td>No</td>
     * <td>The dimensions to prioritize. You can only fill in enabled names, and no duplicates are allowed.</td>
     * </tr>
     * <tr>
     * <td>Optional dimensions include Typography, VisualEffects, Transitions, Layout, ColorStyle, ShotRhythm, and CameraMotion.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * <tr>
     * <td>For example, to borrow only the pacing and transitions, add {&quot;ReferenceMedia&quot;:{&quot;MediaId&quot;:&quot;reference_video_ID&quot;}} to Input, and add the following fields to Config.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <pre><code class="language-json">{
     *   &quot;ReferenceEditing&quot;: {
     *     &quot;Dimensions&quot;: {
     *       &quot;ShotRhythm&quot;: true,
     *       &quot;Transitions&quot;: true
     *     },
     *     &quot;Priority&quot;: [
     *       &quot;ShotRhythm&quot;
     *     ]
     *   }
     * }
     * </code></pre>
     * 
     * @param request the request parameters of SubmitMontageJob  SubmitMontageJobRequest
     * @return SubmitMontageJobResponse
     */
    CompletableFuture<SubmitMontageJobResponse> submitMontageJob(SubmitMontageJobRequest request);

    /**
     * @param request the request parameters of SubmitStoryboardCompose  SubmitStoryboardComposeRequest
     * @return SubmitStoryboardComposeResponse
     */
    CompletableFuture<SubmitStoryboardComposeResponse> submitStoryboardCompose(SubmitStoryboardComposeRequest request);

    /**
     * @param request the request parameters of SubmitStoryboardMaterialGenerate  SubmitStoryboardMaterialGenerateRequest
     * @return SubmitStoryboardMaterialGenerateResponse
     */
    CompletableFuture<SubmitStoryboardMaterialGenerateResponse> submitStoryboardMaterialGenerate(SubmitStoryboardMaterialGenerateRequest request);

    /**
     * @param request the request parameters of SubmitStoryboardScriptGenerate  SubmitStoryboardScriptGenerateRequest
     * @return SubmitStoryboardScriptGenerateResponse
     */
    CompletableFuture<SubmitStoryboardScriptGenerateResponse> submitStoryboardScriptGenerate(SubmitStoryboardScriptGenerateRequest request);

    /**
     * @param request the request parameters of SubmitStoryboardShotGenerate  SubmitStoryboardShotGenerateRequest
     * @return SubmitStoryboardShotGenerateResponse
     */
    CompletableFuture<SubmitStoryboardShotGenerateResponse> submitStoryboardShotGenerate(SubmitStoryboardShotGenerateRequest request);

    /**
     * <b>description</b> :
     * <p>Performs an asynchronous commit for a video character replacement node. First, call PrecheckVideoCharacterReplaceJob with the same AppId and AppParams to check the input materials.
     * A returned JobId only indicates that the node has been submitted, not that it has been completed. Use GetVideoCharacterReplaceJob or BatchGetVideoCharacterReplaceJobs to query the status and output results. ProjectId is used to specify a project, and FolderId is used to specify a file folder.</p>
     * 
     * @param request the request parameters of SubmitVideoCharacterReplaceJob  SubmitVideoCharacterReplaceJobRequest
     * @return SubmitVideoCharacterReplaceJobResponse
     */
    CompletableFuture<SubmitVideoCharacterReplaceJobResponse> submitVideoCharacterReplaceJob(SubmitVideoCharacterReplaceJobRequest request);

    /**
     * @param request the request parameters of SubmitVideoCreativeGenerationJob  SubmitVideoCreativeGenerationJobRequest
     * @return SubmitVideoCreativeGenerationJobResponse
     */
    CompletableFuture<SubmitVideoCreativeGenerationJobResponse> submitVideoCreativeGenerationJob(SubmitVideoCreativeGenerationJobRequest request);

    /**
     * <b>description</b> :
     * <p>Submits an asynchronous video text erasure task. The input can be an accessible video URL or a Yike video media asset ID. You can configure the erasure time range and text region.</p>
     * 
     * @param request the request parameters of SubmitVideoDetextJob  SubmitVideoDetextJobRequest
     * @return SubmitVideoDetextJobResponse
     */
    CompletableFuture<SubmitVideoDetextJobResponse> submitVideoDetextJob(SubmitVideoDetextJobRequest request);

    /**
     * @param request the request parameters of SubmitVideoEnhanceJob  SubmitVideoEnhanceJobRequest
     * @return SubmitVideoEnhanceJobResponse
     */
    CompletableFuture<SubmitVideoEnhanceJobResponse> submitVideoEnhanceJob(SubmitVideoEnhanceJobRequest request);

    /**
     * @param request the request parameters of SubmitVideoGenerationJob  SubmitVideoGenerationJobRequest
     * @return SubmitVideoGenerationJobResponse
     */
    CompletableFuture<SubmitVideoGenerationJobResponse> submitVideoGenerationJob(SubmitVideoGenerationJobRequest request);

    /**
     * <b>description</b> :
     * <p>Submits the original video, product information, optional avatar materials, and rendering parameters in a single request to asynchronously perform content understanding, creative script generation, and video rendering, and uses the returned JobId to call GetVideoRemakeRenderJob to query the progress and the final video.</p>
     * 
     * @param request the request parameters of SubmitVideoRemakeRenderJob  SubmitVideoRemakeRenderJobRequest
     * @return SubmitVideoRemakeRenderJobResponse
     */
    CompletableFuture<SubmitVideoRemakeRenderJobResponse> submitVideoRemakeRenderJob(SubmitVideoRemakeRenderJobRequest request);

    /**
     * <b>description</b> :
     * <p>Submits an asynchronous video translation task. The input supports a media URL or a Yike media asset ID. The task parameters are used to select the source language, target language, and the translation capabilities to enable.</p>
     * 
     * @param request the request parameters of SubmitVideoTranslationJob  SubmitVideoTranslationJobRequest
     * @return SubmitVideoTranslationJobResponse
     */
    CompletableFuture<SubmitVideoTranslationJobResponse> submitVideoTranslationJob(SubmitVideoTranslationJobRequest request);

    /**
     * <b>description</b> :
     * <p>After you create a media asset category, you can call this operation to update the name of the category by specifying its ID.</p>
     * 
     * @param request the request parameters of UpdateAssetCategory  UpdateAssetCategoryRequest
     * @return UpdateAssetCategoryResponse
     */
    CompletableFuture<UpdateAssetCategoryResponse> updateAssetCategory(UpdateAssetCategoryRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API queries media asset content understanding jobs.</p>
     * 
     * @param request the request parameters of UpdateInfiniteCanvas  UpdateInfiniteCanvasRequest
     * @return UpdateInfiniteCanvasResponse
     */
    CompletableFuture<UpdateInfiniteCanvasResponse> updateInfiniteCanvas(UpdateInfiniteCanvasRequest request);

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This API queries media asset content understanding jobs.</p>
     * 
     * @param request the request parameters of UpdateMedia  UpdateMediaRequest
     * @return UpdateMediaResponse
     */
    CompletableFuture<UpdateMediaResponse> updateMedia(UpdateMediaRequest request);

    /**
     * <b>description</b> :
     * <p>Updates the name of a project based on the ProjectId and uses Title to specify the new name. This operation only supports modifying the name and does not support modifying the description or cover image. The caller must have edit permissions for the project.</p>
     * 
     * @param request the request parameters of UpdateProject  UpdateProjectRequest
     * @return UpdateProjectResponse
     */
    CompletableFuture<UpdateProjectResponse> updateProject(UpdateProjectRequest request);

    /**
     * @param request the request parameters of UpdateStoryboardMaterial  UpdateStoryboardMaterialRequest
     * @return UpdateStoryboardMaterialResponse
     */
    CompletableFuture<UpdateStoryboardMaterialResponse> updateStoryboardMaterial(UpdateStoryboardMaterialRequest request);

    /**
     * @param request the request parameters of UpdateStoryboardShot  UpdateStoryboardShotRequest
     * @return UpdateStoryboardShotResponse
     */
    CompletableFuture<UpdateStoryboardShotResponse> updateStoryboardShot(UpdateStoryboardShotRequest request);

}
