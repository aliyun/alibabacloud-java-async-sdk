// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aideepsign20260511;

import com.aliyun.core.http.*;
import com.aliyun.sdk.service.aideepsign20260511.models.*;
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
        this.product = "AIDeepSign";
        this.version = "2026-05-11";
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
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation stops the batch trusted signing task for a bucket owned by the current authenticated account. TaskId is the parent bucket task ID returned by CreateC2paBucketSignTask.</li>
     * <li>If the returned Status is CANCELING, the task is being canceled. Repeated requests may return the completed CANCELED status.</li>
     * <li>You can call GetC2paSignResult to query the task status and final result.</li>
     * </ul>
     * 
     * @param request the request parameters of CancelC2paBucketSignTask  CancelC2paBucketSignTaskRequest
     * @return CancelC2paBucketSignTaskResponse
     */
    @Override
    public CompletableFuture<CancelC2paBucketSignTaskResponse> cancelC2paBucketSignTask(CancelC2paBucketSignTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CancelC2paBucketSignTask").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CancelC2paBucketSignTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CancelC2paBucketSignTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Creates a batch standard C2PA content credential signing task for an OSS bucket. The service recursively scans non-directory objects under SourcePrefix and supports JPEG/JPG, PNG, MP4, as well as FLAC, M4A, MP3, and WAV audio formats. A single task includes up to 20,000 non-directory objects by default, and the size of a single file cannot exceed 800 MiB.
     * Before you call this operation, make sure that AliyunServiceRoleForAIDeepSign has been granted the OSS List and Get permissions on the source prefix, and the Get and Put permissions on the output prefix. SourceType, SoftwareAgent, and CustomAssertions are optional parameters. The values specified during creation are applied to each file in the batch.
     * A successful creation only indicates that the task has been accepted. Save the returned TaskId to query the status and statistics by using GetC2paSignResult. You can use PauseC2paBucketSignTask, ResumeC2paBucketSignTask, and CancelC2paBucketSignTask to control the task.
     * The signature files are written to ai-deepsign-signed/<TaskId>/<folder of the object relative to SourcePrefix>/<original file name>_signed.<extension> in the same bucket, preserving the relative subdirectory and source file extensions. The final JSON report is saved as ai-deepsign-signed/<TaskId>/c2pa_report.json.
     * This operation is metered based on the number of successfully signed files. The same account can create multiple tasks for the same bucket and prefix, and each task uses an independent output directory. Duplicate creations may result in duplicate signing and metering.</p>
     * 
     * @param request the request parameters of CreateC2paBucketSignTask  CreateC2paBucketSignTaskRequest
     * @return CreateC2paBucketSignTaskResponse
     */
    @Override
    public CompletableFuture<CreateC2paBucketSignTaskResponse> createC2paBucketSignTask(CreateC2paBucketSignTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateC2paBucketSignTask").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateC2paBucketSignTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateC2paBucketSignTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Adds standard C2PA content credentials to a single JPEG/JPG, PNG, MP4, FLAC, M4A, MP3, or WAV file. The operation receives an accessible absolute HTTP or HTTPS file URL, asynchronously retrieves and signs the file, and returns a TaskId for querying the result. The size of a single file cannot exceed 800 MiB.
     * Supports declaring the content source, software name, and custom business data through the optional SourceType, SoftwareAgent, and CustomAssertions parameters. This information is written into the content credentials of the signature file.
     * A successful creation only indicates that the request has been accepted. Save the returned TaskId and call GetC2paSignResult to query the final status and signing result.
     * This operation is independent of the synchronous SignUserImage operation. It only supports creating tasks through file URLs and does not accept file content, buckets, object keys, caller-specified TaskIds, or idempotency keys. This operation is metered based on the number of successfully signed files. Repeated calls create different tasks. Do not create tasks repeatedly before confirming the task result to avoid duplicate signing and metering.</p>
     * 
     * @param request the request parameters of CreateC2paSignTask  CreateC2paSignTaskRequest
     * @return CreateC2paSignTaskResponse
     */
    @Override
    public CompletableFuture<CreateC2paSignTaskResponse> createC2paSignTask(CreateC2paSignTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateC2paSignTask").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateC2paSignTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateC2paSignTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation submits an image to the server for defect detection, including but not limited to abnormal issues such as a blurred main subject, distortion, and reflection.</li>
     * <li><strong>ImageUrl is required</strong> and must be a publicly accessible HTTP or HTTPS URL. Currently, images from outside the Chinese mainland are not supported. Only image URLs accessible over the public network in the Chinese mainland are supported. Upload the image to an Alibaba Cloud OSS bucket in a region in the Chinese mainland, and then use the pre-signed URL of the image as the input parameter for this operation. References: <a href="https://www.alibabacloud.com/help/en/oss/user-guide/how-to-obtain-the-url-of-a-single-object-or-the-urls-of-multiple-objects">How to obtain the URL of a single file or the URLs of multiple files</a></li>
     * <li>A task ID is returned immediately after a successful submission. Regardless of whether the task is completed instantly or is still being processed, you must call the GetImageDefectDetectionTaskResult operation to poll for the final detection result.</li>
     * <li>If a parameter error or other issue occurs during the submission process, the corresponding error message is returned directly without creating a task record.</li>
     * <li>The image size cannot exceed 10 MB. Detection fails for images that exceed this limit.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateImageDefectDetectionTask  CreateImageDefectDetectionTaskRequest
     * @return CreateImageDefectDetectionTaskResponse
     */
    @Override
    public CompletableFuture<CreateImageDefectDetectionTaskResponse> createImageDefectDetectionTask(CreateImageDefectDetectionTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateImageDefectDetectionTask").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateImageDefectDetectionTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateImageDefectDetectionTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li><strong>ImageUrl</strong> is required and must be a publicly accessible HTTP or HTTPS URL.</li>
     * <li>Images from outside the Chinese mainland are not supported. Only image URLs accessible over the public network in the Chinese mainland are supported. Upload the image to an Alibaba Cloud OSS bucket in a region in the Chinese mainland and use the pre-signed URL of the image as the input parameter for this operation. References: <a href="https://www.alibabacloud.com/help/en/oss/user-guide/how-to-obtain-the-url-of-a-single-object-or-the-urls-of-multiple-objects">How to obtain the URL of a single file or the URLs of multiple files</a></li>
     * <li>The <strong>DetectType</strong> parameter is deprecated. This parameter is still accepted (<code>tamper</code> or <code>aigc</code>) but does not affect the actual detection pattern. Tampering detection is executed regardless of the value, and <code>DetectMode=tamper</code> is returned. New invokers should not pass this parameter.</li>
     * <li>The <strong>UseTamperSmallModel</strong> parameter specifies whether to use a small model. If Settings is <code>true</code>, the small model is used and no large model report is generated. If Settings is <code>false</code> or left empty, the large model is used by default, and a comprehensive analysis report from the large model is returned.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateImageDetectionTask  CreateImageDetectionTaskRequest
     * @return CreateImageDetectionTaskResponse
     */
    @Override
    public CompletableFuture<CreateImageDetectionTaskResponse> createImageDetectionTask(CreateImageDetectionTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateImageDetectionTask").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateImageDetectionTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateImageDetectionTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request instructions</h2>
     * <ul>
     * <li><strong>ImageUrl</strong> is required and must be a publicly accessible HTTP or HTTPS URL. The server must be able to download the image from this URL.</li>
     * <li>Currently, images from outside the Chinese mainland are not supported. Only images accessible from the public network within the Chinese mainland are supported. We recommend that you first upload the image to an Alibaba Cloud OSS bucket in a region within the Chinese mainland, and then use the pre-signed URL of the image as the input parameter for this operation. References: <a href="https://www.alibabacloud.com/help/en/oss/user-guide/how-to-obtain-the-url-of-a-single-object-or-the-urls-of-multiple-objects">How to obtain the URL of a single file or the URLs of multiple files</a></li>
     * <li>The image size cannot exceed 10 MB. Detection will be failed for images that exceed this limit.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateImageIncomeTaxDetectionTask  CreateImageIncomeTaxDetectionTaskRequest
     * @return CreateImageIncomeTaxDetectionTaskResponse
     */
    @Override
    public CompletableFuture<CreateImageIncomeTaxDetectionTaskResponse> createImageIncomeTaxDetectionTask(CreateImageIncomeTaxDetectionTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateImageIncomeTaxDetectionTask").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateImageIncomeTaxDetectionTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateImageIncomeTaxDetectionTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation creates an AI image generation task. The system generates the corresponding image based on the positive prompt provided by the user.</li>
     * <li>You can configure parameters such as the negative prompt, model, and image size to optimize the generation results.</li>
     * <li>By default, the generated image is automatically embedded with a C2PA digital signature. You can choose whether to add a watermark in the lower-right corner.</li>
     * <li>You can set the <code>ClientToken</code> parameter to ensure the idempotence of the request and guarantee uniqueness across different requests.</li>
     * <li>After the task is created, use the <code>TaskId</code> to call the <code>GetImageTaskResult</code> operation to query the generation result.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateImageTask  CreateImageTaskRequest
     * @return CreateImageTaskResponse
     */
    @Override
    public CompletableFuture<CreateImageTaskResponse> createImageTask(CreateImageTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateImageTask").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateImageTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateImageTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <ul>
     * <li><strong>ImageUrl</strong> is required and must be a publicly accessible HTTP/HTTPS URL.</li>
     * <li>External images are not supported. Only image URLs accessible from the Chinese mainland public network are supported. Upload images to an Alibaba Cloud OSS bucket in a Chinese mainland region first, and then use the pre-signed URL of the image as the input parameter of this operation. References: <a href="https://www.alibabacloud.com/help/en/oss/user-guide/how-to-obtain-the-url-of-a-single-object-or-the-urls-of-multiple-objects">How to obtain the URL of a single file or the URLs of multiple files</a>.</li>
     * <li>The size of the image uploaded by using ImageUrl cannot exceed 10 MB.</li>
     * <li>The optional parameter <strong>ClientToken</strong> ensures the idempotence of the request. The client generates this parameter value, which must be unique across different requests. ClientToken supports only ASCII characters and cannot exceed 64 characters.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateSensitiveScanTask  CreateSensitiveScanTaskRequest
     * @return CreateSensitiveScanTaskResponse
     */
    @Override
    public CompletableFuture<CreateSensitiveScanTaskResponse> createSensitiveScanTask(CreateSensitiveScanTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateSensitiveScanTask").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateSensitiveScanTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateSensitiveScanTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation creates an AI video generation task. The system generates a video based on the positive prompt provided by the user.</li>
     * <li>By default, the generated video is automatically embedded with a C2PA digital signature.</li>
     * <li>After the task is created, call the <code>GetVideoTaskResult</code> operation with the <code>TaskId</code> to query the generation result.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateVideoTask  CreateVideoTaskRequest
     * @return CreateVideoTaskResponse
     */
    @Override
    public CompletableFuture<CreateVideoTaskResponse> createVideoTask(CreateVideoTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateVideoTask").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateVideoTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateVideoTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li><strong>Site and file accessibility</strong>: This service has two sites: Hangzhou and Singapore (ap-southeast-1). Files are downloaded by the node of the site that receives the request. Both sites can access public URLs (including cross-border retrieval of files from the other site\&quot;s region). However, cross-border link latency and source bucket ACLs are not guaranteed by this service. <strong>Upload files to an Alibaba Cloud OSS bucket in the same region as the called site (Hangzhou site -&gt; regions in the Chinese mainland, Singapore site -&gt; ap-southeast-1) and then use the presigned URL of the file as the input parameter for this operation.</strong> References: <a href="https://www.alibabacloud.com/help/en/oss/user-guide/how-to-obtain-the-url-of-a-single-object-or-the-urls-of-multiple-objects">How to obtain the URL of a single object or the URLs of multiple objects</a></li>
     * <li><strong>FileType</strong> must match the actual file type, and the file type specified for extraction must match the one specified for embedding.</li>
     * <li>The maximum supported file size is <strong>150 MB</strong>.</li>
     * <li>Image resolution limits: the short side must be ≥ 128 px and the long side must be ≤ 10,000 px.</li>
     * <li>Video duration limit: ≤ 600 seconds.</li>
     * <li>The task completion time is approximately equal to the file duration. For example, embedding a 10-second video takes about 10 seconds.</li>
     * <li>If the submission fails, no task record is created, and a synchronous error is returned directly.
     * Supported file formats (input/output)<table>
     * <thead>
     * <tr>
     * <th>Category</th>
     * <th>Input</th>
     * <th>Output</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>image</td>
     * <td>JPEG/JPG, PNG, BMP, WEBP</td>
     * <td>Retains the original input format</td>
     * </tr>
     * <tr>
     * <td>video</td>
     * <td>MP4, MOV, MKV, AVI, TS</td>
     * <td>Unified MP4 container (H.264, yuv420p) with the same resolution and frame rate as the input</td>
     * </tr>
     * <tr>
     * <td>audio</td>
     * <td>WAV, MP3, M4A, AAC, FLAC, OGG, WMA, OPUS, AMR</td>
     * <td>Always WAV (PCM 16-bit) with the same sample rate and number of channels as the input</td>
     * </tr>
     * </tbody></table>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of CreateWatermarkEmbedTask  CreateWatermarkEmbedTaskRequest
     * @return CreateWatermarkEmbedTaskResponse
     */
    @Override
    public CompletableFuture<CreateWatermarkEmbedTaskResponse> createWatermarkEmbedTask(CreateWatermarkEmbedTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateWatermarkEmbedTask").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateWatermarkEmbedTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateWatermarkEmbedTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li><strong>Site and file accessibility</strong>: This service has two sites: Hangzhou and Singapore (ap-southeast-1). Files are downloaded by the node of the site that receives the request. Both sites can access public URLs (including cross-border retrieval of files from the other site\&quot;s region), but cross-border link latency and source bucket ACLs are not guaranteed by this service. <strong>First upload the file to an Alibaba Cloud OSS bucket in the same region as the called site (Hangzhou site -&gt; regions in the Chinese mainland, Singapore site -&gt; ap-southeast-1), and then use the presigned URL of the file as the input parameter for this operation.</strong> References: <a href="https://www.alibabacloud.com/help/en/oss/user-guide/how-to-obtain-the-url-of-a-single-object-or-the-urls-of-multiple-objects">How to obtain the URL of a single object or the URLs of multiple objects</a></li>
     * <li><strong>FileType must be consistent with the embedding time</strong>: Ensure that the file type (image, video, or audio) for extraction is the same as the file type used when the watermark was embedded.</li>
     * <li><strong>Region isolation</strong>: Artifacts embedded in a specific region can only be extracted in the same region. Cross-region extraction results in GetWatermarkExtractTaskResult returning <code>Detected=false</code> (with a prompt in <code>Message</code>), and no irrelevant content from the local region is returned.</li>
     * <li><strong>File size limit</strong>: The maximum file size is <strong>150 MB</strong>.</li>
     * <li><strong>Processing time</strong>: Approximately equal to the actual playback time of the file. For example, a 10-second video is expected to take about 10 seconds to complete the watermark extraction process.
     * Supported file formats (input)<table>
     * <thead>
     * <tr>
     * <th>Tier</th>
     * <th>Input</th>
     * <th>Output</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>image</td>
     * <td>JPEG/JPG, PNG, BMP, WEBP (same tier as the embedding side)</td>
     * <td>No media artifacts. Returns Detected and the watermark content.</td>
     * </tr>
     * <tr>
     * <td>video</td>
     * <td>FFmpeg-decodable containers such as MP4, MOV, MKV, AVI, and TS</td>
     * <td>Same as above</td>
     * </tr>
     * <tr>
     * <td>audio</td>
     * <td>wav, mp3, m4a, aac, flac, ogg, wma, opus, and amr, identified by content</td>
     * <td>Same as above</td>
     * </tr>
     * </tbody></table>
     * </li>
     * </ul>
     * 
     * @param request the request parameters of CreateWatermarkExtractTask  CreateWatermarkExtractTaskRequest
     * @return CreateWatermarkExtractTaskResponse
     */
    @Override
    public CompletableFuture<CreateWatermarkExtractTaskResponse> createWatermarkExtractTask(CreateWatermarkExtractTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateWatermarkExtractTask").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateWatermarkExtractTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateWatermarkExtractTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Completes invisible watermark embedding and official C2PA signing in a single call. The service first embeds an invisible watermark into an image, video, or audio file, and then applies a DigiCert official C2PA signature to the result. You only need to upload and download the file once.</p>
     * 
     * @param request the request parameters of CreateWatermarkSignTask  CreateWatermarkSignTaskRequest
     * @return CreateWatermarkSignTaskResponse
     */
    @Override
    public CompletableFuture<CreateWatermarkSignTaskResponse> createWatermarkSignTask(CreateWatermarkSignTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CreateWatermarkSignTask").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CreateWatermarkSignTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CreateWatermarkSignTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @deprecated OpenAPI DetectAigcImage is deprecated, please use AIDeepSign::2026-05-11::CreateImageDetectionTask instead.  * @description ## Request description
     * - This operation detects whether a specified image is AI-generated content (AIGC). You can specify the image to be detected by using an image URL or an OSS ObjectKey.
     * - You must specify at least one of ImageUrl and ObjectKey. If both are specified, ObjectKey takes precedence.
     * - When ObjectKey is used, the system verifies whether the ObjectKey belongs to the current caller. Cross-tenant access is not allowed.
     * - This operation is synchronous and suitable for real-time detection of a single image. If you need asynchronous detection or simultaneous credential detection, use the CreateImageDetectionTask operation.
     * 
     * @param request the request parameters of DetectAigcImage  DetectAigcImageRequest
     * @return DetectAigcImageResponse
     */
    @Deprecated
    @Override
    public CompletableFuture<DetectAigcImageResponse> detectAigcImage(DetectAigcImageRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DetectAigcImage").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DetectAigcImageResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DetectAigcImageResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Description</h2>
     * <ul>
     * <li>This operation detects and returns basic information about an image, including but not limited to the file name, image format (such as JPEG/PNG), file size, and resolution.</li>
     * <li><code>ImageUrl</code> is required and must be a publicly accessible HTTP/HTTPS URL. Currently, only image URLs accessible from the Chinese mainland public network are supported. Upload the image to an Alibaba Cloud OSS bucket in a Chinese mainland region first, and then use the presigned URL of the image as the input parameter for this operation. References: <a href="https://www.alibabacloud.com/help/en/oss/user-guide/how-to-obtain-the-url-of-a-single-object-or-the-urls-of-multiple-objects">How do I obtain the URL of one or more objects?</a></li>
     * </ul>
     * 
     * @param request the request parameters of DetectImageBasicInfo  DetectImageBasicInfoRequest
     * @return DetectImageBasicInfoResponse
     */
    @Override
    public CompletableFuture<DetectImageBasicInfoResponse> detectImageBasicInfo(DetectImageBasicInfoRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DetectImageBasicInfo").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DetectImageBasicInfoResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DetectImageBasicInfoResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation supports submitting three different channels (content, prompt, and reasoning) at once, and embeds invisible watermarks into the content and reasoning channels. <strong>The prompt channel is not processed and serves only as auxiliary context.</strong> Each channel must be Base64-encoded UTF-8 text.</li>
     * <li>At least one non-empty text channel must be provided, and the total decoded bytes across all channels must not exceed 64 KiB.</li>
     * <li>If the decoded length of a single channel is less than 256 bytes, it may be returned as-is due to insufficient embedding positions, and marked with <code>Watermarked=false</code>. This does not indicate a request failure.</li>
     * <li>Supported languages are Chinese and English. Other languages will result in a <code>TextWatermarkUnsupportedLanguage</code> error.</li>
     * <li>The Prompt channel only participates in the embedding process and is not echoed in the response.
     * This API belongs to the same algorithm family as the <code>EmbedStreamingTextWatermark</code> and <code>EmbedTextWatermark</code> operations. Watermark products from all three can be uniformly extracted by ExtractTextWatermark. The only difference lies in the submission format:<table>
     * <thead>
     * <tr>
     * <th>Scenario</th>
     * <th>Operation</th>
     * <th>Key features</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Text is fully generated, single content channel</td>
     * <td>EmbedTextWatermark</td>
     * <td>Returns the full watermarked text in a single request. Decoded size ≤ 64 KiB.</td>
     * </tr>
     * <tr>
     * <td>Text is fully generated, content and reasoning need separate embedding, prompt serves as auxiliary context</td>
     * <td>EmbedMultiChannelTextWatermark</td>
     * <td>Embeds only the content and reasoning channels. The prompt channel is not embedded and has no output parameter. The total decoded size of the three channels ≤ 64 KiB.</td>
     * </tr>
     * <tr>
     * <td>Text is being generated in a streaming manner, requiring watermark embedding during generation</td>
     * <td>EmbedStreamingTextWatermark</td>
     * <td>Submits cumulative original text frame by frame. The server is stateless. History and cursors are managed by the caller. Cumulative decoded size ≤ 256 KiB.</td>
     * </tr>
     * <tr>
     * <td>Selection guidelines:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * </li>
     * </ul>
     * <ol>
     * <li>If you can wait for the full text to be generated before publishing, prioritize the synchronous operations (the first two) for the shortest call chain.</li>
     * <li>The streaming operation is suitable for scenarios sensitive to per-frame latency where text must be published as it is generated. The trade-off is that the caller must manage inter-frame history and cursors.</li>
     * <li>The embedding result for the same content is consistent across the single-channel and multi-channel operations. The choice depends solely on whether per-channel outputs are required.</li>
     * </ol>
     * <ul>
     * <li>For longer texts (≤ 256 KiB), use the <code>EmbedStreamingTextWatermark</code> operation.</li>
     * <li>The watermark content is fixed and generated by the server. Users cannot customize it.</li>
     * <li>All inputs and outputs must be passed in Base64 encoding, and the server validates the UTF-8 validity after decoding.</li>
     * </ul>
     * 
     * @param request the request parameters of EmbedMultiChannelTextWatermark  EmbedMultiChannelTextWatermarkRequest
     * @return EmbedMultiChannelTextWatermarkResponse
     */
    @Override
    public CompletableFuture<EmbedMultiChannelTextWatermarkResponse> embedMultiChannelTextWatermark(EmbedMultiChannelTextWatermarkRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("EmbedMultiChannelTextWatermark").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(EmbedMultiChannelTextWatermarkResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<EmbedMultiChannelTextWatermarkResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation embeds invisible watermarks frame by frame into the text of streaming output, ensuring that the reading experience and semantics remain unchanged.</li>
     * <li>The server is stateless: there is no task_id. The client that invokes the operation must store and pass back the historical output and cursors required for frame connection in each frame. Any request can be routed to any instance.</li>
     * <li>Each frame returns the cumulative watermarked full text up to the current point via synchronization.</li>
     * <li>Supported languages are Chinese and English. Other languages are not currently supported.</li>
     * <li>All text input parameters must be UTF-8 text with Base64 encoding. The server explicitly validates UTF-8 validity after decoding.</li>
     * <li>Output parameters are text with Base64 encoding and must be decoded before publishing.</li>
     * <li>The Content field in the response is the cumulative watermarked full text. Replace the published text entirely with this value. Do not append it, because appending causes exponential expansion.</li>
     * <li>The watermark payload is a fixed tracing identity on the server. Custom watermark content is not accepted.</li>
     * <li>Fetch: After streaming output ends, pass the final cumulative watermarked output entirely to ExtractTextWatermark (up to 260 KiB, linked to the streaming output limit). Streaming fetch is not required.</li>
     * </ul>
     * 
     * @param request the request parameters of EmbedStreamingTextWatermark  EmbedStreamingTextWatermarkRequest
     * @return EmbedStreamingTextWatermarkResponse
     */
    @Override
    public CompletableFuture<EmbedStreamingTextWatermarkResponse> embedStreamingTextWatermark(EmbedStreamingTextWatermarkRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("EmbedStreamingTextWatermark").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(EmbedStreamingTextWatermarkResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<EmbedStreamingTextWatermarkResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation synchronously embeds an invisible watermark into a piece of Chinese or English text, ensuring that the reading experience and the semantics of the original content remain unchanged.</li>
     * <li>The text must be passed in Base64 encoding. The maximum size of the decoded UTF-8 bytes is 64 KiB.</li>
     * <li>If the text length is less than 256 bytes, it may be returned as-is due to insufficient embedding positions. In this case, Watermarked is set to false.</li>
     * <li>Custom watermark content is not accepted. The watermark payload is a fixed tracing identifier on the server side.</li>
     * <li>Only Chinese and English are supported. Other languages will result in a TextWatermarkUnsupportedLanguage error.</li>
     * <li>All inputs and outputs are Base64-encoded UTF-8 text, and the server validates the UTF-8 validity.
     * The EmbedTextWatermark, EmbedMultiChannelTextWatermark, and EmbedStreamingTextWatermark operations belong to the same algorithm family. Watermarked outputs from all three can be uniformly extracted by using ExtractTextWatermark. The only difference lies in the submission format:<table>
     * <thead>
     * <tr>
     * <th>Scenario</th>
     * <th>Operation</th>
     * <th>Key features</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>The text is fully generated with a single content channel.</td>
     * <td>EmbedTextWatermark</td>
     * <td>Returns the full watermarked text in a single request. The decoded size is up to 64 KiB.</td>
     * </tr>
     * <tr>
     * <td>The text is fully generated. The content and reasoning need to be embedded separately, and the prompt serves as auxiliary context.</td>
     * <td>EmbedMultiChannelTextWatermark</td>
     * <td>Embeds only the content and reasoning channels. The prompt is not embedded and has no output parameters. The total decoded size of the three channels is up to 64 KiB.</td>
     * </tr>
     * <tr>
     * <td>The text is generated in a streaming manner and needs to be published with watermarks as it is generated.</td>
     * <td>EmbedStreamingTextWatermark</td>
     * <td>Submits the accumulated original text frame by frame. The server is stateless. The caller manages the history and cursor. The total decoded size is up to 256 KiB.</td>
     * </tr>
     * <tr>
     * <td>Selection guidelines:</td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * </li>
     * </ul>
     * <ol>
     * <li>If you can wait until the full text is generated before publishing, prioritize the synchronous operations (the first two) for the shortest call chain.</li>
     * <li>The streaming operation is suitable for scenarios that are sensitive to frame-by-frame latency and require publishing while generating. The trade-off is that the caller must manage the inter-frame history and cursor.</li>
     * <li>The embedding result for the same content is identical across the single-channel and multi-channel operations. The choice depends only on whether channel-specific outputs are required.</li>
     * </ol>
     * 
     * @param request the request parameters of EmbedTextWatermark  EmbedTextWatermarkRequest
     * @return EmbedTextWatermarkResponse
     */
    @Override
    public CompletableFuture<EmbedTextWatermarkResponse> embedTextWatermark(EmbedTextWatermarkRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("EmbedTextWatermark").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(EmbedTextWatermarkResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<EmbedTextWatermarkResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation synchronously detects whether a piece of text contains a blind text watermark embedded by this service and provides detailed hierarchical hit information.</li>
     * <li>Supported languages are Chinese and English. Other languages return a <code>TextWatermarkUnsupportedLanguage</code> error.</li>
     * <li>All text input parameters must be submitted in Base64-encoded UTF-8 format. The decoded raw byte size must not exceed 260 KiB.</li>
     * <li>Watermark content is generated by the server and cannot be customized.</li>
     * <li>The extraction process may take a long time, especially for large text close to the size limit. Set a reasonable timeout on the client.</li>
     * <li>When <code>Detected=false</code> and the request succeeds, it indicates that no watermark was detected. This is different from a failure caused by a service exception.</li>
     * <li>The optional <code>FromStart</code> parameter specifies whether to start scanning from the beginning of the text. Default value: <code>false</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of ExtractTextWatermark  ExtractTextWatermarkRequest
     * @return ExtractTextWatermarkResponse
     */
    @Override
    public CompletableFuture<ExtractTextWatermarkResponse> extractTextWatermark(ExtractTextWatermarkRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ExtractTextWatermark").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ExtractTextWatermarkResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ExtractTextWatermarkResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation queries the status and final results of a node created by calling <code>CreateC2paSignTask</code> or <code>CreateC2paBucketSignTask</code>.</li>
     * <li>It supports querying signing nodes for images, videos, and multiple audio formats such as FLAC, M4A, MP3, and WAV.</li>
     * <li>For <code>BUCKET</code> nodes, intermediate statistics information is not provided when the node is in the <code>PROCESSING</code>, <code>PAUSING</code>, <code>PAUSED</code>, or <code>CANCELING</code> state. Complete statistics information and the report location are returned only after the node enters the <code>SUCCEEDED</code> or <code>CANCELED</code> state.</li>
     * <li>A valid <code>TaskId</code> must be provided for the query. This ID must be the value returned when the node was created. Standard UUID formats and node IDs compatible with legacy decimal formats are supported.</li>
     * </ul>
     * 
     * @param request the request parameters of GetC2paSignResult  GetC2paSignResultRequest
     * @return GetC2paSignResultResponse
     */
    @Override
    public CompletableFuture<GetC2paSignResultResponse> getC2paSignResult(GetC2paSignResultRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetC2paSignResult").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetC2paSignResultResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetC2paSignResultResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>This operation queries the execution status and results of an image defect detection task created by calling CreateImageDefectDetectionTask. Follow these polling conventions:</p>
     * <ul>
     * <li><strong>Set the polling interval to at least 5 seconds</strong>: When the task is in the running state, each call to this operation triggers an actual downstream query. Polling too frequently only increases the system load and does not speed up the result delivery.</li>
     * <li><strong>Set the total timeout to 30 minutes</strong>: If no result is received within 30 minutes after the task is created, the server marks the task as failed and attaches the message poll timeout: no result within 30m0s. After that, the task no longer initiates new query requests to the downstream service.</li>
     * <li>After the task reaches the succeeded or failed desired state, subsequent calls to this operation directly return the stored results without triggering additional downstream processing.
     * Note that the content in the Result field may be HTML-escaped JSON data. Unescape the data before parsing.</li>
     * </ul>
     * 
     * @param request the request parameters of GetImageDefectDetectionTaskResult  GetImageDefectDetectionTaskResultRequest
     * @return GetImageDefectDetectionTaskResultResponse
     */
    @Override
    public CompletableFuture<GetImageDefectDetectionTaskResultResponse> getImageDefectDetectionTaskResult(GetImageDefectDetectionTaskResultRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetImageDefectDetectionTaskResult").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetImageDefectDetectionTaskResultResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetImageDefectDetectionTaskResultResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <p>Call this operation to query the execution status and results of a specified image detection task, including AIGC detection labels and tampering detection results. Poll the task at an interval of 2 to 5 seconds until the task status changes to succeeded or failed.</p>
     * <h2>Precautions</h2>
     * <ul>
     * <li>Make sure to use a valid TaskId for the query.</li>
     * <li>If the task is not completed, increase the polling interval to avoid frequent requests that cause resource waste.</li>
     * </ul>
     * 
     * @param request the request parameters of GetImageDetectionTaskResult  GetImageDetectionTaskResultRequest
     * @return GetImageDetectionTaskResultResponse
     */
    @Override
    public CompletableFuture<GetImageDetectionTaskResultResponse> getImageDetectionTaskResult(GetImageDetectionTaskResultRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetImageDetectionTaskResult").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetImageDetectionTaskResultResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetImageDetectionTaskResultResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <ul>
     * <li><strong>Polling recommendation</strong>: Set the polling interval to at least 5 seconds. Polling more frequently while the task is in <code>running</code> status does not return results faster.</li>
     * <li><strong>Total timeout</strong>: If no result is obtained within 30 minutes after the task is created, the task is marked as <code>failed</code> with the Message <code>poll timeout: no result within 30m0s</code>.</li>
     * <li><strong>Desired state handling</strong>: <code>succeeded</code> and <code>failed</code> are the final states of the task. The result does not change after the task reaches either state.</li>
     * <li><strong>Items is an empty array</strong>: This indicates that no abnormal items are detected. It is not an error.</li>
     * <li><strong>Coordinates may be an empty array</strong>: Some abnormalities are image-wide in nature (for example, quality issues affecting the entire image) and cannot be located within a specific bounding box. In this case, <code>Coordinates</code> is an empty array, but the abnormal item itself is still valid and should still be presented to the user.</li>
     * <li><strong>Stage is an open value set</strong>: Future versions may introduce new <code>Stage</code> values. Display unknown values as-is. Do not perform whitelist validation on <code>Stage</code> or filter abnormal items based on it.</li>
     * <li><strong>quality stage</strong>: A <code>Stage</code> value of <code>quality</code> indicates that the image quality is too low and the detection result has low confidence. Prompt the user to resubmit a clear original screenshot and run the detection again.</li>
     * </ul>
     * 
     * @param request the request parameters of GetImageIncomeTaxDetectionTaskResult  GetImageIncomeTaxDetectionTaskResultRequest
     * @return GetImageIncomeTaxDetectionTaskResultResponse
     */
    @Override
    public CompletableFuture<GetImageIncomeTaxDetectionTaskResultResponse> getImageIncomeTaxDetectionTaskResult(GetImageIncomeTaxDetectionTaskResultRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetImageIncomeTaxDetectionTaskResult").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetImageIncomeTaxDetectionTaskResultResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetImageIncomeTaxDetectionTaskResultResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <ul>
     * <li>Call this operation to query the execution status and result of an asynchronous image generation task created by <code>CreateImageTask</code>.</li>
     * <li>Poll at intervals of 2 to 5 seconds until the task status changes to <code>succeeded</code> or <code>failed</code>.</li>
     * <li>The image download URL (Url) returned after the task succeeds is a pre-signed URL that is valid for 1 hour.</li>
     * <li>To ensure idempotence of the request, set the <code>ClientToken</code> parameter.</li>
     * </ul>
     * 
     * @param request the request parameters of GetImageTaskResult  GetImageTaskResultRequest
     * @return GetImageTaskResultResponse
     */
    @Override
    public CompletableFuture<GetImageTaskResultResponse> getImageTaskResult(GetImageTaskResultRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetImageTaskResult").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetImageTaskResultResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetImageTaskResultResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>Call this operation to query the execution status and results of a sensitive information scan task created by calling <code>CreateSensitiveScanTask</code>.</li>
     * <li>Poll the task at an interval of 3 to 5 seconds until the task status changes to <code>completed</code> or <code>terminated</code>.</li>
     * <li>The <code>ClientToken</code> parameter is used to ensure the idempotence of the request. It is generated by the client and must be unique across different requests. It supports ASCII characters and can be up to 64 characters in length.</li>
     * </ul>
     * 
     * @param request the request parameters of GetSensitiveScanResult  GetSensitiveScanResultRequest
     * @return GetSensitiveScanResultResponse
     */
    @Override
    public CompletableFuture<GetSensitiveScanResultResponse> getSensitiveScanResult(GetSensitiveScanResultRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetSensitiveScanResult").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetSensitiveScanResultResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetSensitiveScanResultResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>You can call this operation to query the execution status and result of an asynchronous video generation task created by calling <code>CreateVideoTask</code>.</li>
     * <li>Poll the task status at an interval of 2 to 5 seconds until the task status changes to <code>succeeded</code> or <code>failed</code>.</li>
     * </ul>
     * 
     * @param request the request parameters of GetVideoTaskResult  GetVideoTaskResultRequest
     * @return GetVideoTaskResultResponse
     */
    @Override
    public CompletableFuture<GetVideoTaskResultResponse> getVideoTaskResult(GetVideoTaskResultRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetVideoTaskResult").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetVideoTaskResultResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetVideoTaskResultResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation queries the execution status and results of an invisible watermark embedding task created by calling CreateWatermarkEmbedTask.</li>
     * <li>Tasks are processed asynchronously by the server. You can call this operation to obtain the latest status in real time.</li>
     * <li><strong>Polling recommendation</strong>: Make sure that the polling interval is not less than 5 seconds. For video tasks, the expected completion time is approximately the duration of the video (about 1x speed). For image tasks, the expected completion time is within 5 minutes.</li>
     * <li><strong>Timeout mechanism</strong>: The total timeout window is 10 minutes for video tasks and 5 minutes for image tasks. Tasks that are not completed within the timeout window are marked as failed, and corresponding error messages are returned.</li>
     * <li>When the task status is succeeded or failed, the task reaches the desired state, and the result does not change afterwards.</li>
     * </ul>
     * 
     * @param request the request parameters of GetWatermarkEmbedTaskResult  GetWatermarkEmbedTaskResultRequest
     * @return GetWatermarkEmbedTaskResultResponse
     */
    @Override
    public CompletableFuture<GetWatermarkEmbedTaskResultResponse> getWatermarkEmbedTaskResult(GetWatermarkEmbedTaskResultRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetWatermarkEmbedTaskResult").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetWatermarkEmbedTaskResultResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetWatermarkEmbedTaskResultResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li><strong>Polling recommendation</strong>: Set the polling interval to no less than 5 seconds. The task completion time is approximately equal to the duration of the media file (about 1x speed).</li>
     * <li><strong>Timeout handling</strong>: The total timeout window is 10 minutes for video tasks and 5 minutes for image tasks. If a task is not completed within this period, the task status changes to failed.</li>
     * <li><strong>Final state confirmation</strong>: succeeded and failed are final states. The result does not change after a task reaches a final state.</li>
     * </ul>
     * 
     * @param request the request parameters of GetWatermarkExtractTaskResult  GetWatermarkExtractTaskResultRequest
     * @return GetWatermarkExtractTaskResultResponse
     */
    @Override
    public CompletableFuture<GetWatermarkExtractTaskResultResponse> getWatermarkExtractTaskResult(GetWatermarkExtractTaskResultRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetWatermarkExtractTaskResult").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetWatermarkExtractTaskResultResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetWatermarkExtractTaskResultResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Queries the status and results of the combined task submitted by calling the CreateWatermarkSignTask operation, and returns the current processing stage (invisible watermark embedding or C2PA signing) and the URL of the final artifact.</p>
     * 
     * @param request the request parameters of GetWatermarkSignTaskResult  GetWatermarkSignTaskResultRequest
     * @return GetWatermarkSignTaskResultResponse
     */
    @Override
    public CompletableFuture<GetWatermarkSignTaskResultResponse> getWatermarkSignTaskResult(GetWatermarkSignTaskResultRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("GetWatermarkSignTaskResult").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(GetWatermarkSignTaskResultResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<GetWatermarkSignTaskResultResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <p>Recursively counts the files in the caller\&quot;s OSS input directory, using the same quantity limit as C2PA batch signing tasks. Every regular file is counted, including zero-byte files and files with unsupported extensions for signing, excluding directory placeholder objects.</p>
     * 
     * @param request the request parameters of ListOssObject  ListOssObjectRequest
     * @return ListOssObjectResponse
     */
    @Override
    public CompletableFuture<ListOssObjectResponse> listOssObject(ListOssObjectRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ListOssObject").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ListOssObjectResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ListOssObjectResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation pauses the parent batch trusted signing task for a bucket that is owned and controlled by the current authenticated account.</li>
     * <li>The paused state is persisted to the database and remains valid after a service restart.</li>
     * <li>If no files have been submitted to the trusted signing service, the task directly enters the <code>PAUSED</code> state. If files have been submitted, the task first enters the <code>PAUSING</code> state, stops scanning and submitting new files, and continues to query the actual results of these files. After all queries converge, the task enters the <code>PAUSED</code> state.</li>
     * <li>Pausing the task does not interrupt ongoing individual OSS or trusted signing service invocations, nor does it revoke completed signatures or metering.</li>
     * <li>If you invoke this operation repeatedly for a task that is already in the <code>PAUSING</code> or <code>PAUSED</code> state, the operation is idempotent and succeeds.</li>
     * <li>Tasks in the <code>SUCCEEDED</code>, <code>FAILED</code>, <code>CANCELING</code>, or <code>CANCELED</code> state cannot be paused.</li>
     * </ul>
     * 
     * @param request the request parameters of PauseC2paBucketSignTask  PauseC2paBucketSignTaskRequest
     * @return PauseC2paBucketSignTaskResponse
     */
    @Override
    public CompletableFuture<PauseC2paBucketSignTaskResponse> pauseC2paBucketSignTask(PauseC2paBucketSignTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("PauseC2paBucketSignTask").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(PauseC2paBucketSignTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<PauseC2paBucketSignTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation resumes a batch trusted signing parent task for a bucket owned by the current authenticated account.</li>
     * <li>After resumption, the task continues from the saved scan cursor and file-by-file stage. It does not rebuild the object inventory or resubmit persisted trusted signing service tasks.</li>
     * <li>This operation supports resumption from the <code>PAUSED</code> or <code>PAUSING</code> state. Repeated calls for tasks already in the <code>PROCESSING</code> state are idempotent and succeed.</li>
     * <li>If the task was previously auto-paused due to shared dependency failures such as user OSS, internal OSS, or the trusted signing service, the pause errors recorded on the parent task are cleared upon resumption. If the dependencies remain unresolved, the task may re-enter the <code>PAUSING</code> or <code>PAUSED</code> state and record a new cause.</li>
     * <li>Before resuming a task paused due to permission issues, restore the OSS permissions of <code>AliyunServiceRoleForAIDeepSign</code> for the source and output prefixes. Otherwise, the task will be auto-paused again.</li>
     * <li>Tasks in the <code>SUCCEEDED</code>, <code>FAILED</code>, <code>CANCELING</code>, or <code>CANCELED</code> state cannot be resumed.</li>
     * </ul>
     * 
     * @param request the request parameters of ResumeC2paBucketSignTask  ResumeC2paBucketSignTaskRequest
     * @return ResumeC2paBucketSignTaskResponse
     */
    @Override
    public CompletableFuture<ResumeC2paBucketSignTaskResponse> resumeC2paBucketSignTask(ResumeC2paBucketSignTaskRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("ResumeC2paBucketSignTask").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ResumeC2paBucketSignTaskResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ResumeC2paBucketSignTaskResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Signature types</h2>
     * <ul>
     * <li><strong>Basic signature</strong>: Signs with a platform-owned certificate and supports content integrity verification.</li>
     * <li><strong>Trusted signature</strong>: In addition to integrity verification, the signing certificate chain can be verified through the C2PA official trust list.
     * This operation provides basic signing. For trusted signing, call <code>CreateC2paSignTask</code> to create a task and call <code>GetC2paSignResult</code> to query the result.</li>
     * </ul>
     * <h2>Request description</h2>
     * <ul>
     * <li><code>ImageUrl</code> is required and must be a publicly accessible HTTP/HTTPS URL.</li>
     * <li>External image URLs are not currently supported. Only image URLs that are publicly accessible within the Chinese mainland are supported. Upload the image to an Alibaba Cloud OSS bucket in a region within the Chinese mainland first, and then use the pre-signed URL of the image as the input parameter of this operation. References: <a href="https://www.alibabacloud.com/help/en/oss/user-guide/how-to-obtain-the-url-of-a-single-object-or-the-urls-of-multiple-objects">How to obtain the URL of a single file or the URLs of multiple files</a>.</li>
     * <li>Supported image formats: JPEG and PNG. Unsupported formats return the C2PA_FORMAT_UNSUPPORTED fault.</li>
     * </ul>
     * 
     * @param request the request parameters of SignUserImage  SignUserImageRequest
     * @return SignUserImageResponse
     */
    @Override
    public CompletableFuture<SignUserImageResponse> signUserImage(SignUserImageRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SignUserImage").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SignUserImageResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SignUserImageResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Signature types</h2>
     * <ul>
     * <li><strong>Basic signature</strong>: Uses the platform\&quot;s own certificate for signing. Supports content integrity verification.</li>
     * <li><strong>Trusted signature</strong>: In addition to integrity verification, the signing certificate chain can be verified through the C2PA official trust list.</li>
     * </ul>
     * <h2>Verification result description</h2>
     * <ul>
     * <li>Content integrity verification checks whether the image and its signature-protected provenance information remain consistent with the state at the time of signing. It does not indicate that the visual content itself is authentic.</li>
     * <li><code>VerificationState=Valid</code> indicates that the signature and data hash are valid and content integrity verification has passed. This alone cannot be used to determine that the signature is a trusted signature.</li>
     * <li><code>VerificationState=Trusted</code> and <code>IssuerTrusted</code> present the certificate trust verification results. Whether a signature qualifies as a trusted signature as defined in this topic depends on whether the signing certificate chain can be verified through the C2PA official trust list, not solely on the certificate issuer name.</li>
     * </ul>
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation verifies the C2PA (Coalition for Content Provenance and Authenticity) digital signature embedded in a specified image.</li>
     * <li><code>ImageUrl</code> <strong>does not currently support images from external networks. Only image URLs accessible over the China public network are supported. Upload the image to an Alibaba Cloud OSS bucket in a China region first, and then use the presigned URL of the image as the input parameter for this operation.</strong> References: <a href="https://www.alibabacloud.com/help/en/oss/user-guide/how-to-obtain-the-url-of-a-single-object-or-the-urls-of-multiple-objects">How do I obtain the URL of one or more objects?</a></li>
     * </ul>
     * 
     * @param request the request parameters of VerifyImageSignature  VerifyImageSignatureRequest
     * @return VerifyImageSignatureResponse
     */
    @Override
    public CompletableFuture<VerifyImageSignatureResponse> verifyImageSignature(VerifyImageSignatureRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("VerifyImageSignature").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(VerifyImageSignatureResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<VerifyImageSignatureResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

}
