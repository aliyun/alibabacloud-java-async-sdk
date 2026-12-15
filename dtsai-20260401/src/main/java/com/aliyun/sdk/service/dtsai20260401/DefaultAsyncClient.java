// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dtsai20260401;

import com.aliyun.core.http.*;
import com.aliyun.sdk.service.dtsai20260401.models.*;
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
        this.product = "DtsAI";
        this.version = "2026-04-01";
        this.endpointRule = "regional";
        this.endpointMap = new java.util.HashMap<>();
        this.REQUEST = TeaRequest.create().setProduct(product).setEndpointRule(endpointRule).setEndpointMap(endpointMap).setVersion(version);
    }

    @Override
    public void close() {
        this.handler.close();
    }

    /**
     * @param request the request parameters of AuthorizeFileUpload  AuthorizeFileUploadRequest
     * @return AuthorizeFileUploadResponse
     */
    @Override
    public CompletableFuture<AuthorizeFileUploadResponse> authorizeFileUpload(AuthorizeFileUploadRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("AuthorizeFileUpload").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(AuthorizeFileUploadResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<AuthorizeFileUploadResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Region: Only the China (Beijing) region is supported.</li>
     * <li>Billing: Free to use during the public preview. No fees are charged.</li>
     * <li>Call the DescribeDocParserJobResult operation to retrieve the parsing result of a document parsing task. Call this operation only after the DescribeDocParserJobStatus operation returns success for the Status parameter. The task result is retained for 72 hours and cannot be retrieved after it expires.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDocParserJobResult  DescribeDocParserJobResultRequest
     * @return DescribeDocParserJobResultResponse
     */
    @Override
    public CompletableFuture<DescribeDocParserJobResultResponse> describeDocParserJobResult(DescribeDocParserJobResultRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeDocParserJobResult").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeDocParserJobResultResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeDocParserJobResultResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Region: Only China (Beijing) is supported.</li>
     * <li>Billing: Free of charge during the public preview.</li>
     * </ul>
     * 
     * @param request the request parameters of DescribeDocParserJobStatus  DescribeDocParserJobStatusRequest
     * @return DescribeDocParserJobStatusResponse
     */
    @Override
    public CompletableFuture<DescribeDocParserJobStatusResponse> describeDocParserJobStatus(DescribeDocParserJobStatusRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("DescribeDocParserJobStatus").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(DescribeDocParserJobStatusResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<DescribeDocParserJobStatusResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Region: Supported regions are China (Beijing) (<code>cn-beijing</code>) and Hong Kong (China) (<code>cn-hongkong</code>).</li>
     * <li>Billing: This feature is free of charge during the public preview.
     * General notes:</li>
     * <li>WebFetch and WebSearch are AI-based automated information retrieval tools. Search keywords, target web pages, and content extraction results are automatically generated and processed by DTS based on your instructions. There may be misinterpretations, omissions, or errors. </li>
     * <li>The information returned by these two features is sourced from third-party public networks. DTS does not verify, review, or endorse this information. The content does not represent the views or positions of DTS. The original sources are responsible for its authenticity, accuracy, completeness, timeliness, and legality. </li>
     * <li>DTS makes no express or implied warranties regarding the accuracy, completeness, timeliness, legality, security, or fitness for a particular purpose of the search and collection results. DTS also does not guarantee that the service will always be available, uninterrupted, or error-free. </li>
     * <li>You must independently assess and assume the risks of using the results. Before using the results for decision-making, citation, external publication, commercial use, or other scenarios, verify the content and comply with relevant laws, regulations, and the terms and intellectual property requirements of third-party websites. You are solely responsible for any losses or disputes arising from the use of the results.</li>
     * <li>The results do not constitute professional advice or recommendations in legal, medical, financial, investment, or other professional fields. For important matters, consult qualified professionals.</li>
     * </ul>
     * 
     * @param request the request parameters of WebFetch  WebFetchRequest
     * @return WebFetchResponse
     */
    @Override
    public CompletableFuture<WebFetchResponse> webFetch(WebFetchRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("WebFetch").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(WebFetchResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<WebFetchResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * <b>description</b> :
     * <ul>
     * <li>Region: Supports China North 2 (Beijing, <code>cn-beijing</code>) and Hong Kong (China) (<code>cn-hongkong</code>).</li>
     * <li>Billing: Free during the public preview. No fees are charged.</li>
     * <li>SLA: This feature is not covered by the DTS Service-Level Agreement (SLA).
     * General notes:</li>
     * <li>WebFetch and WebSearch are AI-based automated information retrieval tools. Search keywords, target web pages, and content extraction results are automatically generated and processed by DTS based on your instructions. Misunderstandings, omissions, or errors may occur. </li>
     * <li>The information returned by both features originates from third-party public networks. DTS does not verify, review, or endorse this information. The content does not represent the views or positions of DTS. The original sources are responsible for its authenticity, accuracy, completeness, timeliness, and legality. </li>
     * <li>DTS makes no express or implied warranties regarding the accuracy, completeness, timeliness, legality, security, or fitness for a particular purpose of the search and collection results. DTS also does not guarantee that the service will always be available, uninterrupted, or error-free. </li>
     * <li>You must evaluate and bear the risks of using the results. Before using the results for decision-making, citation, public release, commercial use, or other scenarios, verify the content and comply with relevant laws, regulations, and the terms and intellectual property requirements of third-party websites. You are solely responsible for any losses or disputes arising from the use of the results.</li>
     * <li>The results do not constitute professional advice in legal, medical, financial, investment, or other fields. For important matters, consult qualified professionals.</li>
     * </ul>
     * 
     * @param request the request parameters of WebSearch  WebSearchRequest
     * @return WebSearchResponse
     */
    @Override
    public CompletableFuture<WebSearchResponse> webSearch(WebSearchRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RPC).setAction("WebSearch").setMethod(HttpMethod.POST).setPathRegex("/").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(WebSearchResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<WebSearchResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

}
