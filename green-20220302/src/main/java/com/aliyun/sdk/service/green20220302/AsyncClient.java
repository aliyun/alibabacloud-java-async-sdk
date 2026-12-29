// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.green20220302;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.green20220302.models.*;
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
     * @param request the request parameters of DescribeFileModerationResult  DescribeFileModerationResultRequest
     * @return DescribeFileModerationResultResponse
     */
    CompletableFuture<DescribeFileModerationResultResponse> describeFileModerationResult(DescribeFileModerationResultRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Billing information: This API operation is free of charge.</li>
     * <li>QPS limit: The QPS limit for a single user is 100 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Call this operation at a reasonable frequency.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeImageModerationResult  DescribeImageModerationResultRequest
     * @return DescribeImageModerationResultResponse
     */
    CompletableFuture<DescribeImageModerationResultResponse> describeImageModerationResult(DescribeImageModerationResultRequest request);

    /**
     * <b>description</b> :
     * <p>This API operation must be used with the enhanced image moderation API. After you call the enhanced image moderation API operation, you can call this API operation to obtain additional detection information. This API operation is free of charge.</p>
     * 
     * @param request the request parameters of DescribeImageResultExt  DescribeImageResultExtRequest
     * @return DescribeImageResultExtResponse
     */
    CompletableFuture<DescribeImageResultExtResponse> describeImageResultExt(DescribeImageResultExtRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Billing information: This API operation is free of charge.</li>
     * <li>Query timeout: Set the query interval to 30 seconds (that is, query the results 30 seconds after you submit the asynchronous moderation task). The maximum interval is 24 hours. Otherwise, the results are automatically deleted.</li>
     * <li>The queries per second (QPS) limit per user is 10. If you exceed the limit, API calls are throttled, which may affect your services. Make API calls at a reasonable frequency.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeMultimodalModerationResult  DescribeMultimodalModerationResultRequest
     * @return DescribeMultimodalModerationResultResponse
     */
    CompletableFuture<DescribeMultimodalModerationResultResponse> describeMultimodalModerationResult(DescribeMultimodalModerationResultRequest request);

    /**
     * @param request the request parameters of DescribeUploadToken  DescribeUploadTokenRequest
     * @return DescribeUploadTokenResponse
     */
    CompletableFuture<DescribeUploadTokenResponse> describeUploadToken(DescribeUploadTokenRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>Billing information: This operation is free of charge.</li>
     * <li>Query timeout: We recommend that you set the query interval to 480 seconds (query the results 480 seconds after you submit the asynchronous moderation task). The maximum timeout period is 3 days. After this period, the results are automatically deleted.</li>
     * <li>The QPS limit for this operation is 100 queries per second (QPS) per user. If the limit is exceeded, your API calls will be throttled, which may affect your business. Make sure you call the operation at a reasonable rate.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeUrlModerationResult  DescribeUrlModerationResultRequest
     * @return DescribeUrlModerationResultResponse
     */
    CompletableFuture<DescribeUrlModerationResultResponse> describeUrlModerationResult(DescribeUrlModerationResultRequest request);

    /**
     * @param request the request parameters of FileModeration  FileModerationRequest
     * @return FileModerationResponse
     */
    CompletableFuture<FileModerationResponse> fileModeration(FileModerationRequest request);

    /**
     * <b>description</b> :
     * <ul>
     * <li>The supported image formats are PNG, JPG, JPEG, BMP, WEBP, TIFF, ICO, HEIC, and SVG.</li>
     * <li>The image size is limited to 10 MB. The recommended image resolution is greater than 200 × 200 pixels. A low resolution may affect the performance of the content moderation algorithm.</li>
     * <li>The image download time is limited to 3 seconds. If the download time exceeds 3 seconds, a download timeout error is returned.</li>
     * </ul>
     * 
     * @param request the request parameters of ImageAsyncModeration  ImageAsyncModerationRequest
     * @return ImageAsyncModerationResponse
     */
    CompletableFuture<ImageAsyncModerationResponse> imageAsyncModeration(ImageAsyncModerationRequest request);

    /**
     * @param request the request parameters of ImageBatchModeration  ImageBatchModerationRequest
     * @return ImageBatchModerationResponse
     */
    CompletableFuture<ImageBatchModerationResponse> imageBatchModeration(ImageBatchModerationRequest request);

    /**
     * <b>description</b> :
     * <p>Before calling this API operation, make sure that the following requirements are met:</p>
     * <ol>
     * <li>You have activated <a href="https://common-buy.aliyun.com/?commodityCode=lvwang_cip_public_cn">Content Moderation Enhanced Edition</a>.</li>
     * <li>You fully understand the <a href="https://help.aliyun.com/document_detail/467826.html?#section-h06-qz6-1pt">billing methods and pricing</a> of Image Moderation Enhanced Edition.</li>
     * <li>For more information about how to use the API operation and its parameters, refer to the <a href="https://help.aliyun.com/document_detail/467829.html">API operation reference</a>.</li>
     * </ol>
     * 
     * @param request the request parameters of ImageModeration  ImageModerationRequest
     * @return ImageModerationResponse
     */
    CompletableFuture<ImageModerationResponse> imageModeration(ImageModerationRequest request);

    /**
     * @param request the request parameters of ImageQueueModeration  ImageQueueModerationRequest
     * @return ImageQueueModerationResponse
     */
    CompletableFuture<ImageQueueModerationResponse> imageQueueModeration(ImageQueueModerationRequest request);

    /**
     * @param request the request parameters of ManualCallback  ManualCallbackRequest
     * @return ManualCallbackResponse
     */
    CompletableFuture<ManualCallbackResponse> manualCallback(ManualCallbackRequest request);

    /**
     * @param request the request parameters of ManualModeration  ManualModerationRequest
     * @return ManualModerationResponse
     */
    CompletableFuture<ManualModerationResponse> manualModeration(ManualModerationRequest request);

    /**
     * @param request the request parameters of ManualModerationResult  ManualModerationResultRequest
     * @return ManualModerationResultResponse
     */
    CompletableFuture<ManualModerationResultResponse> manualModerationResult(ManualModerationResultRequest request);

    /**
     * <b>description</b> :
     * <p>The content moderation agent.</p>
     * 
     * @param request the request parameters of MultiModalAgent  MultiModalAgentRequest
     * @return MultiModalAgentResponse
     */
    CompletableFuture<MultiModalAgentResponse> multiModalAgent(MultiModalAgentRequest request);

    /**
     * <b>description</b> :
     * <p>The content security moderation agent.</p>
     * 
     * @param request the request parameters of MultiModalAgentSSE  MultiModalAgentSSERequest
     * @return MultiModalAgentSSEResponse
     */
    CompletableFuture<MultiModalAgentSSEResponse> multiModalAgentSSE(MultiModalAgentSSERequest request);

    ResponseIterable<MultiModalAgentSSEResponseBody> multiModalAgentSSEWithResponseIterable(MultiModalAgentSSERequest request);

    /**
     * @param request the request parameters of MultiModalAsyncCancel  MultiModalAsyncCancelRequest
     * @return MultiModalAsyncCancelResponse
     */
    CompletableFuture<MultiModalAsyncCancelResponse> multiModalAsyncCancel(MultiModalAsyncCancelRequest request);

    /**
     * @param request the request parameters of MultiModalGuard  MultiModalGuardRequest
     * @return MultiModalGuardResponse
     */
    CompletableFuture<MultiModalGuardResponse> multiModalGuard(MultiModalGuardRequest request);

    /**
     * <b>description</b> :
     * <p>If the API operation involves fees, add the bold text &quot;<strong>Make sure that you fully understand the billing methods and <a href="https://www.aliyun.com/price/product#/ecs/detail">pricing</a> of the XXX product before you call this operation.</strong>&quot; as the first sentence.</p>
     * 
     * @param request the request parameters of MultiModalGuardAsync  MultiModalGuardAsyncRequest
     * @return MultiModalGuardAsyncResponse
     */
    CompletableFuture<MultiModalGuardAsyncResponse> multiModalGuardAsync(MultiModalGuardAsyncRequest request);

    /**
     * <b>description</b> :
     * <p>If the API involves charges, add the bold text &quot;<strong>Make sure that you fully understand the billing methods and pricing of the XXX service before you call this API.</strong>&quot; as the first sentence, where &quot;pricing&quot; is a hyperlink to <a href="https://www.aliyun.com/price/product#/ecs/detail">https://www.aliyun.com/price/product#/ecs/detail</a>.</p>
     * 
     * @param request the request parameters of MultiModalGuardAsyncResult  MultiModalGuardAsyncResultRequest
     * @return MultiModalGuardAsyncResultResponse
     */
    CompletableFuture<MultiModalGuardAsyncResultResponse> multiModalGuardAsyncResult(MultiModalGuardAsyncResultRequest request);

    /**
     * @param request the request parameters of MultiModalGuardForBase64  MultiModalGuardForBase64Request
     * @return MultiModalGuardForBase64Response
     */
    CompletableFuture<MultiModalGuardForBase64Response> multiModalGuardForBase64(MultiModalGuardForBase64Request request);

    /**
     * @param request the request parameters of MultiModalGuardWs  MultiModalGuardWsRequest
     * @return MultiModalGuardWsResponse
     */
    CompletableFuture<MultiModalGuardWsResponse> multiModalGuardWs(MultiModalGuardWsRequest request);

    /**
     * <b>description</b> :
     * <p>The asynchronous URL detection service supports two billing methods: pay-as-you-go and resource plans.</p>
     * <ul>
     * <li>After you activate the enhanced text moderation service, the default billing method is pay-as-you-go. You are billed daily based on actual usage. You are not charged if you do not call the service.</li>
     * <li>If you have a large moderation volume or relatively fixed moderation requirements, purchase resource plans in advance. Larger resource plan specifications provide greater discounts. You can purchase and use multiple resource plans.</li>
     * </ul>
     * 
     * @param request the request parameters of MultimodalAsyncModeration  MultimodalAsyncModerationRequest
     * @return MultimodalAsyncModerationResponse
     */
    CompletableFuture<MultimodalAsyncModerationResponse> multimodalAsyncModeration(MultimodalAsyncModerationRequest request);

    /**
     * <b>description</b> :
     * <p>This API operation is offline. Do not use it. For text moderation, use the TextModerationPlus API operation. Before using this API operation, make sure that you fully understand the <a href="https://help.aliyun.com/document_detail/464388.html?#section-itm-m2s-ugq">billing methods and pricing</a> of the enhanced text moderation service.</p>
     * 
     * @param request the request parameters of TextModeration  TextModerationRequest
     * @return TextModerationResponse
     */
    CompletableFuture<TextModerationResponse> textModeration(TextModerationRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you have <a href="https://common-buy.aliyun.com/?commodityCode=lvwang_cip_public_cn">activated Content Moderation Enhanced</a> and fully understand the <a href="https://help.aliyun.com/document_detail/2671445.html?#section-6od-32j-99n">billing methods and pricing</a> of Text Moderation Plus.</p>
     * 
     * @param request the request parameters of TextModerationPlus  TextModerationPlusRequest
     * @return TextModerationPlusResponse
     */
    CompletableFuture<TextModerationPlusResponse> textModerationPlus(TextModerationPlusRequest request);

    /**
     * <b>description</b> :
     * <p>The URL asynchronous moderation service supports the pay-as-you-go and resource plan billing methods.</p>
     * <ul>
     * <li>After you activate the enhanced edition of Text Moderation, the default billing method is pay-as-you-go. You are charged CNY 30 per 10,000 calls based on your daily usage. No fees are incurred if you do not call the service.</li>
     * <li>If you have many moderation requests or relatively fixed moderation requirements, we recommend that you purchase resource plans in advance. The larger the resource plan you purchase, the greater the discount you receive. You can purchase and use multiple resource plans.</li>
     * </ul>
     * 
     * @param request the request parameters of UrlAsyncModeration  UrlAsyncModerationRequest
     * @return UrlAsyncModerationResponse
     */
    CompletableFuture<UrlAsyncModerationResponse> urlAsyncModeration(UrlAsyncModerationRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation, make sure that you have activated the <a href="https://common-buy.aliyun.com/?commodityCode=lvwang_cip_public_cn">enhanced Content Moderation</a> service and understand the <a href="https://help.aliyun.com/document_detail/2505807.html">billing methods</a> and <a href="https://www.aliyun.com/price/product?#/lvwang/detail/cdibag">pricing</a> of the enhanced video moderation feature.</p>
     * 
     * @param request the request parameters of VideoModeration  VideoModerationRequest
     * @return VideoModerationResponse
     */
    CompletableFuture<VideoModerationResponse> videoModeration(VideoModerationRequest request);

    /**
     * <b>description</b> :
     * <p>Before calling this operation, you must activate Content Moderation Enhanced Edition. Activation link: <a href="https://common-buy.aliyun.com/?spm=a2c4g.11186623.0.0.14652963KTpjic&commodityCode=lvwang_cip_public_cn">https://common-buy.aliyun.com/?spm=a2c4g.11186623.0.0.14652963KTpjic&amp;commodityCode=lvwang_cip_public_cn</a>. You must grant the required RAM access policy (such as AliyunYundunGreenWebFullAccess) and use the correct endpoint (green-cip.{region}.aliyuncs.com).</p>
     * 
     * @param request the request parameters of VideoModerationCancel  VideoModerationCancelRequest
     * @return VideoModerationCancelResponse
     */
    CompletableFuture<VideoModerationCancelResponse> videoModerationCancel(VideoModerationCancelRequest request);

    /**
     * <b>description</b> :
     * <p>This operation is free of charge. Set the query interval to 30 seconds (query the results 30 seconds after submitting the asynchronous moderation task). The maximum interval must not exceed 24 hours. Otherwise, the results are automatically deleted.</p>
     * 
     * @param request the request parameters of VideoModerationResult  VideoModerationResultRequest
     * @return VideoModerationResultResponse
     */
    CompletableFuture<VideoModerationResultResponse> videoModerationResult(VideoModerationResultRequest request);

    /**
     * @param request the request parameters of VoiceModeration  VoiceModerationRequest
     * @return VoiceModerationResponse
     */
    CompletableFuture<VoiceModerationResponse> voiceModeration(VoiceModerationRequest request);

    /**
     * @param request the request parameters of VoiceModerationCancel  VoiceModerationCancelRequest
     * @return VoiceModerationCancelResponse
     */
    CompletableFuture<VoiceModerationCancelResponse> voiceModerationCancel(VoiceModerationCancelRequest request);

    /**
     * @param request the request parameters of VoiceModerationResult  VoiceModerationResultRequest
     * @return VoiceModerationResultResponse
     */
    CompletableFuture<VoiceModerationResultResponse> voiceModerationResult(VoiceModerationResultRequest request);

}
