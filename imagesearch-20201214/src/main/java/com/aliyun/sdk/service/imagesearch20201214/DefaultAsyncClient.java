// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.imagesearch20201214;

import com.aliyun.core.http.*;
import com.aliyun.sdk.service.imagesearch20201214.models.*;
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
        this.product = "ImageSearch";
        this.version = "2020-12-14";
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
     * <h2>Usage notes</h2>
     * <p>This operation queries image information in an Image Search instance based on an image.</p>
     * <h2>QPS limits</h2>
     * <p>You can view the default maximum queries per second (QPS) for query operations in the console. The QPS is based on your purchase and supports 1 QPS, 5 QPS, and 10 QPS.</p>
     * <h3>SDK version notes</h3>
     * <p>The Image Search SDK is upgraded to V3.1.1, which supports the multi-subject identification and similarity score features. For more information, see <a href="https://help.aliyun.com/document_detail/179188.html">Java SDK</a>.</p>
     * 
     * @param request the request parameters of CheckImageExists  CheckImageExistsRequest
     * @return CheckImageExistsResponse
     */
    @Override
    public CompletableFuture<CheckImageExistsResponse> checkImageExists(CheckImageExistsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("CheckImageExists").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(CheckImageExistsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<CheckImageExistsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Usage notes</h2>
     * <p>This operation deletes image information from an Image Search instance.</p>
     * <blockquote>
     * <ul>
     * <li>If the specified image does not exist in the Image Search instance, the operation still returns a success response. You cannot use the response to determine whether the image exists.</li>
     * </ul>
     * </blockquote>
     * <h2>QPS limits</h2>
     * <p>The default concurrency for delete operations is 20. This means that a maximum of 20 delete requests can be processed per second.</p>
     * 
     * @param request the request parameters of DeleteImage  DeleteImageRequest
     * @return DeleteImageResponse
     */
    @Override
    public CompletableFuture<DeleteImageResponse> deleteImage(DeleteImageRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DeleteImage").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DeleteImageResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DeleteImageResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Usage notes</h2>
     * <p>This operation queries the information about an Image Search instance.</p>
     * <blockquote>
     * <p>For more product details and technical support, click <a href="https://www.aliyun.com/core/online-consult?from=aZgW6LJHr2">Online Consultation</a> or contact us through the DingTalk group (35035130).</p>
     * </blockquote>
     * <h2>QPS limit</h2>
     * <p>The default concurrency for query operations is 1, which means a maximum of 1 request can be processed per second.</p>
     * 
     * @param request the request parameters of Detail  DetailRequest
     * @return DetailResponse
     */
    @Override
    public CompletableFuture<DetailResponse> detail(DetailRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("Detail").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DetailResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DetailResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Usage notes</h2>
     * <p>This operation submits a metadata export task to an Image Search instance.</p>
     * <blockquote>
     * <p>For more product details and technical support, click <a href="https://www.aliyun.com/core/online-consult?from=aZgW6LJHr2">Online Consultation</a> or contact us through the DingTalk group (35035130).</p>
     * </blockquote>
     * <h2>QPS limit</h2>
     * <p>The default concurrency for the submit operation is 1. A maximum of one request can be processed per second.</p>
     * <blockquote>
     * <p>You cannot submit a new metadata export task until the previous one is completed.</p>
     * </blockquote>
     * 
     * @param request the request parameters of DumpMeta  DumpMetaRequest
     * @return DumpMetaResponse
     */
    @Override
    public CompletableFuture<DumpMetaResponse> dumpMeta(DumpMetaRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DumpMeta").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DumpMetaResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DumpMetaResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Usage notes</h2>
     * <p>This operation queries metadata export tasks in an Image Search instance.</p>
     * <blockquote>
     * <p>For more product details and technical support, click <a href="https://www.aliyun.com/core/online-consult?from=aZgW6LJHr2">Online Consultation</a> or contact us through the DingTalk group (35035130).</p>
     * </blockquote>
     * <h2>QPS limits</h2>
     * <p>The default concurrency for query operations is 1. A maximum of one request can be processed per second.</p>
     * 
     * @param request the request parameters of DumpMetaList  DumpMetaListRequest
     * @return DumpMetaListResponse
     */
    @Override
    public CompletableFuture<DumpMetaListResponse> dumpMetaList(DumpMetaListRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DumpMetaList").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DumpMetaListResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DumpMetaListResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Usage notes</h2>
     * <p>This operation submits a batch task to an Image Search instance.</p>
     * <blockquote>
     * <p>&lt;props=&quot;china&quot;&gt;For more product details and technical support, click <a href="https://www.aliyun.com/core/online-consult?from=aZgW6LJHr2">Online Consultation</a> or contact us through the DingTalk group (35035130).</p>
     * </blockquote>
     * <h2>QPS limits</h2>
     * <p>Only one batch task can run at a time.</p>
     * <blockquote>
     * <p>You cannot submit a new batch task if the previous batch task is not completed.</p>
     * </blockquote>
     * 
     * @param request the request parameters of IncreaseInstance  IncreaseInstanceRequest
     * @return IncreaseInstanceResponse
     */
    @Override
    public CompletableFuture<IncreaseInstanceResponse> increaseInstance(IncreaseInstanceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("IncreaseInstance").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(IncreaseInstanceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<IncreaseInstanceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Usage notes</h2>
     * <p>This operation queries batch tasks in an Image Search instance.</p>
     * <blockquote>
     * <p>For more product details and technical support, click <a href="https://www.aliyun.com/core/online-consult?from=aZgW6LJHr2">Online Consultation</a> or contact us through the DingTalk group (35035130).</p>
     * </blockquote>
     * <h2>QPS limits</h2>
     * <p>The default concurrency for query operations is 1. A maximum of 1 request can be processed per second.</p>
     * 
     * @param request the request parameters of IncreaseList  IncreaseListRequest
     * @return IncreaseListResponse
     */
    @Override
    public CompletableFuture<IncreaseListResponse> increaseList(IncreaseListRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("IncreaseList").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(IncreaseListResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<IncreaseListResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of SearchImageByFilter  SearchImageByFilterRequest
     * @return SearchImageByFilterResponse
     */
    @Override
    public CompletableFuture<SearchImageByFilterResponse> searchImageByFilter(SearchImageByFilterRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SearchImageByFilter").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SearchImageByFilterResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SearchImageByFilterResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h3>Usage notes</h3>
     * <p>This operation queries image information in an Image Search instance by name (ProductId and PicName).</p>
     * <blockquote>
     * <p>For more product details and technical support, click <a href="https://www.aliyun.com/core/online-consult?from=aZgW6LJHr2">Online Consultation</a> or contact us through the DingTalk group (35035130).</p>
     * </blockquote>
     * <h3>QPS limits</h3>
     * <p>You can view the default maximum queries per second (QPS) for query operations in the console. The QPS is based on your purchase and supports 1 QPS, 5 QPS, and 10 QPS.</p>
     * 
     * @param request the request parameters of SearchImageByName  SearchImageByNameRequest
     * @return SearchImageByNameResponse
     */
    @Override
    public CompletableFuture<SearchImageByNameResponse> searchImageByName(SearchImageByNameRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SearchImageByName").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SearchImageByNameResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SearchImageByNameResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Usage notes</h2>
     * <p>This operation queries the image information in an Image Search instance based on text. This operation is available only for instances whose service type is multimodal product search.</p>
     * <blockquote>
     * <p>&lt;props=&quot;china&quot;&gt;For more product details and technical support, click <a href="https://www.aliyun.com/core/online-consult?from=aZgW6LJHr2">Online Consultation</a> or contact us through the DingTalk group (35035130).</p>
     * </blockquote>
     * <h2>QPS limits</h2>
     * <p>You can view the default maximum queries per second (QPS) for query operations in the console. The QPS is the value that you selected when you purchased the instance. Valid values: 1, 5, and 10.</p>
     * <h3>SDK version notes</h3>
     * <p>If you upgrade the Image Search SDK to V3.1.1, you can use the multi-subject identification and similarity score features. For more information, see <a href="https://help.aliyun.com/document_detail/179188.html">Java SDK</a>.</p>
     * 
     * @param request the request parameters of SearchImageByText  SearchImageByTextRequest
     * @return SearchImageByTextResponse
     */
    @Override
    public CompletableFuture<SearchImageByTextResponse> searchImageByText(SearchImageByTextRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("SearchImageByText").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(SearchImageByTextResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<SearchImageByTextResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <h2>Usage notes</h2>
     * <p>This operation modifies image information in an Image Search instance based on the product ID and image name.</p>
     * <blockquote>
     * <ul>
     * <li>The instance must meet specific creation time requirements.
     * &lt;props=&quot;china&quot;&gt;</li>
     * </ul>
     * </blockquote>
     * <ul>
     * <li>Instances created in the China (Shanghai) and China (Hangzhou) regions after June 2021 are supported. Instances in other regions are supported as usual.
     * &lt;props=&quot;intl&quot;&gt;</li>
     * <li>Instances created in the Singapore region after December 2021 are supported. Instances in other regions are not supported.</li>
     * <li>For more product details and technical support, click <a href="https://www.aliyun.com/core/online-consult?from=aZgW6LJHr2">Online Consultation</a> or contact us through the DingTalk group (35035130).</li>
     * </ul>
     * <h2>QPS limit</h2>
     * <p>The default concurrency for update operations is 20, which means a maximum of 20 requests can be processed per second.</p>
     * 
     * @param request the request parameters of UpdateImage  UpdateImageRequest
     * @return UpdateImageResponse
     */
    @Override
    public CompletableFuture<UpdateImageResponse> updateImage(UpdateImageRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("UpdateImage").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(UpdateImageResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<UpdateImageResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

}
