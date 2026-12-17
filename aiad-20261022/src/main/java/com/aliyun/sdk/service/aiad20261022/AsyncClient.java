// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aiad20261022;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.aiad20261022.models.*;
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
     * <p>Queries up to 100 items at a time. If an empty array is passed, both MediaInfos and IgnoredList are empty. If some media assets are not found, deleted, inaccessible, or temporarily unavailable, their IDs may appear in IgnoredList, and the remaining visible results are returned as usual.
     * When the original asset is available and watermark processing information exists, the outer MediaId identifies the original asset, and Watermark.Status indicates whether the watermark is being processed, available, or failed. Read the file URL of the watermarked version only when the status is SUCCESS. File and cover URLs are temporary. Query them again after they expire.</p>
     * 
     * @param request the request parameters of BatchGetMediaInfos  BatchGetMediaInfosRequest
     * @return BatchGetMediaInfosResponse
     */
    CompletableFuture<BatchGetMediaInfosResponse> batchGetMediaInfos(BatchGetMediaInfosRequest request);

    /**
     * <b>description</b> :
     * <p>After you upload a file to OSS, confirm the upload by using the <code>UploadRecordId</code>. The media asset is available for use once it is ready.</p>
     * 
     * @param request the request parameters of ConfirmUpload  ConfirmUploadRequest
     * @return ConfirmUploadResponse
     */
    CompletableFuture<ConfirmUploadResponse> confirmUpload(ConfirmUploadRequest request);

    /**
     * <b>description</b> :
     * <p>Use the temporary credentials provided by this operation to upload a file to OSS, and then call ConfirmUpload to confirm the upload.</p>
     * 
     * @param request the request parameters of CreateOssUpload  CreateOssUploadRequest
     * @return CreateOssUploadResponse
     */
    CompletableFuture<CreateOssUploadResponse> createOssUpload(CreateOssUploadRequest request);

    /**
     * <b>description</b> :
     * <p>Queries a task submitted by calling SubmitAiGenerationWithSuperResolutionJob.</p>
     * 
     * @param request the request parameters of GetAiGenerationWithSuperResolutionJob  GetAiGenerationWithSuperResolutionJobRequest
     * @return GetAiGenerationWithSuperResolutionJobResponse
     */
    CompletableFuture<GetAiGenerationWithSuperResolutionJobResponse> getAiGenerationWithSuperResolutionJob(GetAiGenerationWithSuperResolutionJobRequest request);

    /**
     * <b>description</b> :
     * <p>Queries a specified media asset. Returns <code>ResourceNotFound</code> if the media asset does not exist or you do not have permission to access it.</p>
     * 
     * @param request the request parameters of GetMediaInfo  GetMediaInfoRequest
     * @return GetMediaInfoResponse
     */
    CompletableFuture<GetMediaInfoResponse> getMediaInfo(GetMediaInfoRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the progress and output video of a video orientation conversion task by job ID.</p>
     * 
     * @param request the request parameters of GetVideoAutoFlipJob  GetVideoAutoFlipJobRequest
     * @return GetVideoAutoFlipJobResponse
     */
    CompletableFuture<GetVideoAutoFlipJobResponse> getVideoAutoFlipJob(GetVideoAutoFlipJobRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the video super-resolution processing progress and output video by job ID.</p>
     * 
     * @param request the request parameters of GetVideoSuperResolutionJob  GetVideoSuperResolutionJobRequest
     * @return GetVideoSuperResolutionJobResponse
     */
    CompletableFuture<GetVideoSuperResolutionJobResponse> getVideoSuperResolutionJob(GetVideoSuperResolutionJobRequest request);

    /**
     * <b>description</b> :
     * <p>You can filter tasks by multiple statuses simultaneously. To query only completed tasks, set Statuses to [&quot;Finished&quot;].</p>
     * 
     * @param request the request parameters of ListAiGenerationWithSuperResolutionJob  ListAiGenerationWithSuperResolutionJobRequest
     * @return ListAiGenerationWithSuperResolutionJobResponse
     */
    CompletableFuture<ListAiGenerationWithSuperResolutionJobResponse> listAiGenerationWithSuperResolutionJob(ListAiGenerationWithSuperResolutionJobRequest request);

    /**
     * <b>description</b> :
     * <p>Filters video landscape-to-portrait conversion tasks by status and returns the results by page.</p>
     * 
     * @param request the request parameters of ListVideoAutoFlipJob  ListVideoAutoFlipJobRequest
     * @return ListVideoAutoFlipJobResponse
     */
    CompletableFuture<ListVideoAutoFlipJobResponse> listVideoAutoFlipJob(ListVideoAutoFlipJobRequest request);

    /**
     * <b>description</b> :
     * <p>Filters video super resolution jobs by status and returns the results by paging.</p>
     * 
     * @param request the request parameters of ListVideoSuperResolutionJob  ListVideoSuperResolutionJobRequest
     * @return ListVideoSuperResolutionJobResponse
     */
    CompletableFuture<ListVideoSuperResolutionJobResponse> listVideoSuperResolutionJob(ListVideoSuperResolutionJobRequest request);

    /**
     * <b>description</b> :
     * <p>Select a HappyWan or Wan 3.0 series model to generate the original video. Use Resolution to specify the resolution of the original video, and use SuperResolution.TargetResolution to specify the number of pixels for the short side of the final video.</p>
     * 
     * @param request the request parameters of SubmitAiGenerationWithSuperResolutionJob  SubmitAiGenerationWithSuperResolutionJobRequest
     * @return SubmitAiGenerationWithSuperResolutionJobResponse
     */
    CompletableFuture<SubmitAiGenerationWithSuperResolutionJobResponse> submitAiGenerationWithSuperResolutionJob(SubmitAiGenerationWithSuperResolutionJobRequest request);

    /**
     * <b>description</b> :
     * <p>Specifies the source video and output dimensions. After the job is completed, you can use the returned media asset ID to query the video.</p>
     * 
     * @param request the request parameters of SubmitVideoAutoFlipJob  SubmitVideoAutoFlipJobRequest
     * @return SubmitVideoAutoFlipJobResponse
     */
    CompletableFuture<SubmitVideoAutoFlipJobResponse> submitVideoAutoFlipJob(SubmitVideoAutoFlipJobRequest request);

    /**
     * <b>description</b> :
     * <p>By default, the short side of the output video is 1080 pixels and the algorithm is standard. If you select pro, you can specify the enhancement strength, which defaults to mid. If you select standard, omit Strength.</p>
     * 
     * @param request the request parameters of SubmitVideoSuperResolutionJob  SubmitVideoSuperResolutionJobRequest
     * @return SubmitVideoSuperResolutionJobResponse
     */
    CompletableFuture<SubmitVideoSuperResolutionJobResponse> submitVideoSuperResolutionJob(SubmitVideoSuperResolutionJobRequest request);

}
