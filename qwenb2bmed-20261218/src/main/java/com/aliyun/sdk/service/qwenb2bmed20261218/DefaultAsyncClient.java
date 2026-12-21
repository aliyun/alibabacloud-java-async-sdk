// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.qwenb2bmed20261218;

import com.aliyun.core.http.*;
import com.aliyun.sdk.service.qwenb2bmed20261218.models.*;
import darabonba.core.sse.SSEHttpResponseHandler;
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
        this.product = "QwenB2BMed";
        this.version = "2026-12-18";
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
     * <li>This operation is designed for the Qwen health agent and supports medical and health Q&amp;A and physical examination report interpretation. It uses Alibaba Cloud OpenAPI for authentication, and both requests and responses are in JSON format.</li>
     * <li>Before calling this operation, activate the Qwen health service through <code>QwenB2BMed / OpenService</code>.</li>
     * </ul>
     * <h2>Key parameter guidelines</h2>
     * <ul>
     * <li><strong>Direct access to the medical agent</strong>: <code>params.directAgent</code> is required. Valid values: <code>med_qa</code> for medical Q&amp;A, and <code>medical_report</code> for physical examination report interpretation (supports image and PDF input) for accounts with authorization.</li>
     * <li><strong>Streaming and deep thinking</strong>: Set <code>params.responseStreaming</code> to <code>true</code> to enable Server-Sent Events (SSE) streaming responses (which end with a <code>complete</code> or <code>error</code> event). Use <code>params.deepthink</code> to control deep thinking.</li>
     * <li><strong>Session and identity</strong>: Specify the business application ID in <code>communication.appId</code>. <code>communication.historyOwner</code> supports <code>CLIENT</code> or <code>GATEWAY</code>. The Qwen service stores historical session information only when it is set to <code>GATEWAY</code>. Ensure the <code>communication.requestId</code> is unique for each request to facilitate troubleshooting.</li>
     * </ul>
     * 
     * @param request the request parameters of MedicalAgentChat  MedicalAgentChatRequest
     * @return MedicalAgentChatResponse
     */
    @Override
    public CompletableFuture<MedicalAgentChatResponse> medicalAgentChat(MedicalAgentChatRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("MedicalAgentChat").setMethod(HttpMethod.POST).setPathRegex("/v1/api/medicalQa").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(MedicalAgentChatResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<MedicalAgentChatResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    @Override
    public ResponseIterable<MedicalAgentChatResponseBody> medicalAgentChatWithResponseIterable(MedicalAgentChatRequest request) {
        this.handler.validateRequestModel(request);
        TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.SSE).setAction("MedicalAgentChat").setMethod(HttpMethod.POST).setPathRegex("/v1/api/medicalQa").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
        MedicalAgentChatResponseBodyIterator iterator = MedicalAgentChatResponseBodyIterator.create();
        ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withHttpResponseHandler(new SSEHttpResponseHandler(iterator));
        this.handler.execute(params);
        return new ResponseIterable<>(iterator);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>This operation directly invokes the Qwen Health medical large language model for text or image-text inference. It uses Alibaba Cloud OpenAPI authentication. Both requests and responses use the JSON format.</li>
     * <li>Before you call this operation, you must activate the Qwen Health service by using <code>QwenB2BMed / OpenService</code>.</li>
     * </ul>
     * <h2>Key parameter guidelines</h2>
     * <ul>
     * <li><strong>Model selection</strong>: <code>params.modelName</code> is required. Specify an authorized exact model name, such as <code>med_qwen4-vl-125</code> or <code>qwen3-vl-32-fec7xzpvec</code>. The field must strictly use lower camel case.</li>
     * <li><strong>Streaming and multimodality</strong>: Set <code>params.responseStreaming</code> to <code>true</code> to enable Server-Sent Events (SSE) streaming responses, which end with a <code>complete</code> or <code>error</code> event. <code>data.messages[].content</code> supports plain text or image-text content blocks, such as HTTPS URLs or Base64-encoded images.</li>
     * <li><strong>Session and identity</strong>: Specify the business application ID in <code>communication.appId</code>. <code>communication.historyOwner</code> supports <code>CLIENT</code> or <code>GATEWAY</code>. The Qwen service stores historical session information only when this parameter is set to <code>GATEWAY</code>. We recommend that you ensure the <code>communication.requestId</code> of each request is unique to facilitate troubleshooting.</li>
     * </ul>
     * 
     * @param request the request parameters of MedicalModelInference  MedicalModelInferenceRequest
     * @return MedicalModelInferenceResponse
     */
    @Override
    public CompletableFuture<MedicalModelInferenceResponse> medicalModelInference(MedicalModelInferenceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("MedicalModelInference").setMethod(HttpMethod.POST).setPathRegex("/v1/api/directModel").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(MedicalModelInferenceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<MedicalModelInferenceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    @Override
    public ResponseIterable<MedicalModelInferenceResponseBody> medicalModelInferenceWithResponseIterable(MedicalModelInferenceRequest request) {
        this.handler.validateRequestModel(request);
        TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.SSE).setAction("MedicalModelInference").setMethod(HttpMethod.POST).setPathRegex("/v1/api/directModel").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
        MedicalModelInferenceResponseBodyIterator iterator = MedicalModelInferenceResponseBodyIterator.create();
        ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withHttpResponseHandler(new SSEHttpResponseHandler(iterator));
        this.handler.execute(params);
        return new ResponseIterable<>(iterator);
    }

    /**
     * <b>description</b> :
     * <h2>Usage notes</h2>
     * <ul>
     * <li>This operation submits an activation request for the Qwen Health service for the current Alibaba Cloud account.</li>
     * <li>Only Alibaba Cloud OpenAPI authentication (<code>qwenb2bmed:OpenService</code>) is required. This operation can be called by an Alibaba Cloud account or a RAM user (<strong>STS temporary roles are not supported</strong>). No additional business credentials are required.</li>
     * <li>Send an HTTPS POST request with an empty body (or only an empty JSON object <code>{}</code>). No business parameters are required. <strong>Calling this operation submits the activation request</strong>.</li>
     * <li>A return value of <code>OPENING</code> indicates that the request is accepted. <code>ACTIVE</code> or <code>ALREADY_OPENED</code> indicates that the service is activated.</li>
     * </ul>
     * <h2>Common business errors</h2>
     * <ul>
     * <li><code>400 INVALID_REQUEST</code>: Keep the request body empty or set it to <code>{}</code>. Do not pass extra fields.</li>
     * <li><code>403 NANTIANMEN_ACCOUNT_UNVERIFIED</code>: Use an Alibaba Cloud account or an authorized RAM user. Do not use an STS temporary role.</li>
     * <li><code>409 NANTIANMEN_ACCOUNT_ALREADY_BOUND</code> / <code>NANTIANMEN_ORDER_OWNERSHIP_CONFLICT</code>: An ownership conflict exists for the current account or order. Provide the request ID and contact support.</li>
     * </ul>
     * 
     * @param request the request parameters of OpenService  OpenServiceRequest
     * @return OpenServiceResponse
     */
    @Override
    public CompletableFuture<OpenServiceResponse> openService(OpenServiceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("OpenService").setMethod(HttpMethod.POST).setPathRegex("/v1/api/medical/openService").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OpenServiceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OpenServiceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

}
