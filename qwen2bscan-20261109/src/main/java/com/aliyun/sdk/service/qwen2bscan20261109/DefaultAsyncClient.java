// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.qwen2bscan20261109;

import com.aliyun.core.http.*;
import com.aliyun.sdk.service.qwen2bscan20261109.models.*;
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
        this.product = "Qwen2BScan";
        this.version = "2026-11-09";
        this.endpointRule = "";
        this.endpointMap = new java.util.HashMap<>();
        this.REQUEST = TeaRequest.create().setProduct(product).setEndpointRule(endpointRule).setEndpointMap(endpointMap).setVersion(version);
    }

    @Override
    public void close() {
        this.handler.close();
    }

    /**
     * @param request the request parameters of OpenQwenScanService  OpenQwenScanServiceRequest
     * @return OpenQwenScanServiceResponse
     */
    @Override
    public CompletableFuture<OpenQwenScanServiceResponse> openQwenScanService(OpenQwenScanServiceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("OpenQwenScanService").setMethod(HttpMethod.POST).setPathRegex("/qwenscan/open").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OpenQwenScanServiceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OpenQwenScanServiceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of QwenScanDoc  QwenScanDocRequest
     * @return QwenScanDocResponse
     */
    @Override
    public CompletableFuture<QwenScanDocResponse> qwenScanDoc(QwenScanDocRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("QwenScanDoc").setMethod(HttpMethod.POST).setPathRegex("/qwenscan/doc").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QwenScanDocResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QwenScanDocResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of QwenScanOcr  QwenScanOcrRequest
     * @return QwenScanOcrResponse
     */
    @Override
    public CompletableFuture<QwenScanOcrResponse> qwenScanOcr(QwenScanOcrRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("QwenScanOcr").setMethod(HttpMethod.POST).setPathRegex("/qwenscan/ocr").setBodyType(BodyType.JSON).setBodyIsForm(true).setReqBodyType(BodyType.FORM).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(QwenScanOcrResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<QwenScanOcrResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

}
