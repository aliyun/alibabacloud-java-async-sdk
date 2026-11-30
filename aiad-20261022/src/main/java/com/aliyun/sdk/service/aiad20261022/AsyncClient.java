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
     * <p>MediaIds 可为空列表；最多 100 个。不可见、无效或已删除的媒资进入 IgnoredList，不代表整次请求失败。 水印功能启用且有记录时，POP 保留原始媒资/原始 MediaId，并可能附加 Watermark 状态与可用水印信息；无记录或未启用时不出现 Watermark。GetCreativeJob 的 Watermark 仅含状态/媒资 ID/错误，不交付 URL。</p>
     * 
     * @param request the request parameters of BatchGetMediaInfos  BatchGetMediaInfosRequest
     * @return BatchGetMediaInfosResponse
     */
    CompletableFuture<BatchGetMediaInfosResponse> batchGetMediaInfos(BatchGetMediaInfosRequest request);

    /**
     * <b>description</b> :
     * <p>必须先完成实际 OSS 上传。服务端验证文件并登记媒资；成功返回不等于所有异步媒资处理已完成。</p>
     * 
     * @param request the request parameters of ConfirmUpload  ConfirmUploadRequest
     * @return ConfirmUploadResponse
     */
    CompletableFuture<ConfirmUploadResponse> confirmUpload(ConfirmUploadRequest request);

    /**
     * <b>description</b> :
     * <p>只返回临时上传凭证及 UploadRecordId，不代表文件已上传。前端/客户端直传完成后调用 ConfirmUpload。响应含临时 AK/SK/STS，沿用旧包 responseLog=false。</p>
     * 
     * @param request the request parameters of CreateOssUpload  CreateOssUploadRequest
     * @return CreateOssUploadResponse
     */
    CompletableFuture<CreateOssUploadResponse> createOssUpload(CreateOssUploadRequest request);

    /**
     * <b>description</b> :
     * <p>按 ID 查询详情；不存在或不可访问时 ResourceNotFound。与列表查询不同，不能以列表曾出现推断详情必然存在。 水印功能启用且有记录时，POP 保留原始媒资/原始 MediaId，并可能附加 Watermark 状态与可用水印信息；无记录或未启用时不出现 Watermark。GetCreativeJob 的 Watermark 仅含状态/媒资 ID/错误，不交付 URL。</p>
     * 
     * @param request the request parameters of GetMediaInfo  GetMediaInfoRequest
     * @return GetMediaInfoResponse
     */
    CompletableFuture<GetMediaInfoResponse> getMediaInfo(GetMediaInfoRequest request);

    /**
     * <b>description</b> :
     * <p>查询视频横竖屏转换任务。字段结构以本页契约为准；请求成功与异步业务成功需分别判断。</p>
     * 
     * @param request the request parameters of GetVideoAutoFlipJob  GetVideoAutoFlipJobRequest
     * @return GetVideoAutoFlipJobResponse
     */
    CompletableFuture<GetVideoAutoFlipJobResponse> getVideoAutoFlipJob(GetVideoAutoFlipJobRequest request);

    /**
     * <b>description</b> :
     * <p>分页查询视频横竖屏转换任务。字段结构以本页契约为准；请求成功与异步业务成功需分别判断。</p>
     * 
     * @param request the request parameters of ListVideoAutoFlipJob  ListVideoAutoFlipJobRequest
     * @return ListVideoAutoFlipJobResponse
     */
    CompletableFuture<ListVideoAutoFlipJobResponse> listVideoAutoFlipJob(ListVideoAutoFlipJobRequest request);

    /**
     * <b>description</b> :
     * <p>输入 MediaId，OutputWidth/OutputHeight 为必填正整数。UserData 不支持 NotifyAddress。任务完成后输出媒资仍应按媒资可用状态使用。</p>
     * 
     * @param request the request parameters of SubmitVideoAutoFlipJob  SubmitVideoAutoFlipJobRequest
     * @return SubmitVideoAutoFlipJobResponse
     */
    CompletableFuture<SubmitVideoAutoFlipJobResponse> submitVideoAutoFlipJob(SubmitVideoAutoFlipJobRequest request);

}
