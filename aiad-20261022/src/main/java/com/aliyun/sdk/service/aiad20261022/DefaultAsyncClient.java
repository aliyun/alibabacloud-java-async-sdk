// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aiad20261022;

import com.aliyun.core.http.*;
import com.aliyun.sdk.service.aiad20261022.models.*;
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
        this.product = "Aiad";
        this.version = "2026-10-22";
        this.endpointRule = "regional";
        this.endpointMap = CommonUtil.buildMap(
            new TeaPair("cn-shanghai", "aiadinner-pre.cn-shanghai.aliyuncs.com")
        );
        this.REQUEST = TeaRequest.create().setProduct(product).setEndpointRule(endpointRule).setEndpointMap(endpointMap).setVersion(version);
    }

    @Override
    public void close() {
        this.handler.close();
    }

    /**
     * <b>description</b> :
     * <p>Queries up to 100 items at a time. If an empty array is passed, both MediaInfos and IgnoredList are empty. If some media assets are not found, deleted, inaccessible, or temporarily unavailable, their IDs may appear in IgnoredList, and the remaining visible results are returned as usual.
     * When the original asset is available and watermark processing information exists, the outer MediaId identifies the original asset, and Watermark.Status indicates whether the watermark is being processed, available, or failed. Read the file URL of the watermarked version only when the status is SUCCESS. File and cover URLs are temporary. Query them again after they expire.</p>
     * 
     * @param request the request parameters of BatchGetMediaInfos  BatchGetMediaInfosRequest
     * @return BatchGetMediaInfosResponse
     */
    @Override
    public CompletableFuture<BatchGetMediaInfosResponse> batchGetMediaInfos(BatchGetMediaInfosRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("BatchGetMediaInfos").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(BatchGetMediaInfosResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<BatchGetMediaInfosResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>After you upload a file to OSS, confirm the upload by using the <code>UploadRecordId</code>. The media asset is available for use once it is ready.</p>
     * 
     * @param request the request parameters of ConfirmUpload  ConfirmUploadRequest
     * @return ConfirmUploadResponse
     */
    @Override
    public CompletableFuture<ConfirmUploadResponse> confirmUpload(ConfirmUploadRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ConfirmUpload").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ConfirmUploadResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ConfirmUploadResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Use the temporary credentials provided by this operation to upload a file to OSS, and then call ConfirmUpload to confirm the upload.</p>
     * 
     * @param request the request parameters of CreateOssUpload  CreateOssUploadRequest
     * @return CreateOssUploadResponse
     */
    @Override
    public CompletableFuture<CreateOssUploadResponse> createOssUpload(CreateOssUploadRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateOssUpload").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateOssUploadResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateOssUploadResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries a task submitted by calling SubmitAiGenerationWithSuperResolutionJob.</p>
     * 
     * @param request the request parameters of GetAiGenerationWithSuperResolutionJob  GetAiGenerationWithSuperResolutionJobRequest
     * @return GetAiGenerationWithSuperResolutionJobResponse
     */
    @Override
    public CompletableFuture<GetAiGenerationWithSuperResolutionJobResponse> getAiGenerationWithSuperResolutionJob(GetAiGenerationWithSuperResolutionJobRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetAiGenerationWithSuperResolutionJob").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetAiGenerationWithSuperResolutionJobResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetAiGenerationWithSuperResolutionJobResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries a specified media asset. Returns <code>ResourceNotFound</code> if the media asset does not exist or you do not have permission to access it.</p>
     * 
     * @param request the request parameters of GetMediaInfo  GetMediaInfoRequest
     * @return GetMediaInfoResponse
     */
    @Override
    public CompletableFuture<GetMediaInfoResponse> getMediaInfo(GetMediaInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetMediaInfo").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetMediaInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetMediaInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the progress and output video of a video orientation conversion task by job ID.</p>
     * 
     * @param request the request parameters of GetVideoAutoFlipJob  GetVideoAutoFlipJobRequest
     * @return GetVideoAutoFlipJobResponse
     */
    @Override
    public CompletableFuture<GetVideoAutoFlipJobResponse> getVideoAutoFlipJob(GetVideoAutoFlipJobRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetVideoAutoFlipJob").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetVideoAutoFlipJobResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetVideoAutoFlipJobResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the video super-resolution processing progress and output video by job ID.</p>
     * 
     * @param request the request parameters of GetVideoSuperResolutionJob  GetVideoSuperResolutionJobRequest
     * @return GetVideoSuperResolutionJobResponse
     */
    @Override
    public CompletableFuture<GetVideoSuperResolutionJobResponse> getVideoSuperResolutionJob(GetVideoSuperResolutionJobRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetVideoSuperResolutionJob").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetVideoSuperResolutionJobResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetVideoSuperResolutionJobResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>You can filter tasks by multiple statuses simultaneously. To query only completed tasks, set Statuses to [&quot;Finished&quot;].</p>
     * 
     * @param request the request parameters of ListAiGenerationWithSuperResolutionJob  ListAiGenerationWithSuperResolutionJobRequest
     * @return ListAiGenerationWithSuperResolutionJobResponse
     */
    @Override
    public CompletableFuture<ListAiGenerationWithSuperResolutionJobResponse> listAiGenerationWithSuperResolutionJob(ListAiGenerationWithSuperResolutionJobRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ListAiGenerationWithSuperResolutionJob").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListAiGenerationWithSuperResolutionJobResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListAiGenerationWithSuperResolutionJobResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Filters video landscape-to-portrait conversion tasks by status and returns the results by page.</p>
     * 
     * @param request the request parameters of ListVideoAutoFlipJob  ListVideoAutoFlipJobRequest
     * @return ListVideoAutoFlipJobResponse
     */
    @Override
    public CompletableFuture<ListVideoAutoFlipJobResponse> listVideoAutoFlipJob(ListVideoAutoFlipJobRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ListVideoAutoFlipJob").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListVideoAutoFlipJobResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListVideoAutoFlipJobResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Filters video super resolution jobs by status and returns the results by paging.</p>
     * 
     * @param request the request parameters of ListVideoSuperResolutionJob  ListVideoSuperResolutionJobRequest
     * @return ListVideoSuperResolutionJobResponse
     */
    @Override
    public CompletableFuture<ListVideoSuperResolutionJobResponse> listVideoSuperResolutionJob(ListVideoSuperResolutionJobRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ListVideoSuperResolutionJob").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListVideoSuperResolutionJobResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListVideoSuperResolutionJobResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Select a HappyWan or Wan 3.0 series model to generate the original video. Use Resolution to specify the resolution of the original video, and use SuperResolution.TargetResolution to specify the number of pixels for the short side of the final video.</p>
     * 
     * @param request the request parameters of SubmitAiGenerationWithSuperResolutionJob  SubmitAiGenerationWithSuperResolutionJobRequest
     * @return SubmitAiGenerationWithSuperResolutionJobResponse
     */
    @Override
    public CompletableFuture<SubmitAiGenerationWithSuperResolutionJobResponse> submitAiGenerationWithSuperResolutionJob(SubmitAiGenerationWithSuperResolutionJobRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SubmitAiGenerationWithSuperResolutionJob").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SubmitAiGenerationWithSuperResolutionJobResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SubmitAiGenerationWithSuperResolutionJobResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Specifies the source video and output dimensions. After the job is completed, you can use the returned media asset ID to query the video.</p>
     * 
     * @param request the request parameters of SubmitVideoAutoFlipJob  SubmitVideoAutoFlipJobRequest
     * @return SubmitVideoAutoFlipJobResponse
     */
    @Override
    public CompletableFuture<SubmitVideoAutoFlipJobResponse> submitVideoAutoFlipJob(SubmitVideoAutoFlipJobRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SubmitVideoAutoFlipJob").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SubmitVideoAutoFlipJobResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SubmitVideoAutoFlipJobResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>By default, the short side of the output video is 1080 pixels and the algorithm is standard. If you select pro, you can specify the enhancement strength, which defaults to mid. If you select standard, omit Strength.</p>
     * 
     * @param request the request parameters of SubmitVideoSuperResolutionJob  SubmitVideoSuperResolutionJobRequest
     * @return SubmitVideoSuperResolutionJobResponse
     */
    @Override
    public CompletableFuture<SubmitVideoSuperResolutionJobResponse> submitVideoSuperResolutionJob(SubmitVideoSuperResolutionJobRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SubmitVideoSuperResolutionJob").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SubmitVideoSuperResolutionJobResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SubmitVideoSuperResolutionJobResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

}
