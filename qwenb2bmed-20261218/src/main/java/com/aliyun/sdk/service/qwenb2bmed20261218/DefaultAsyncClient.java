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
     * <h2>请求说明</h2>
     * <ul>
     * <li>本接口面向千问健康 Agent，支持医疗健康问答及体检报告解读，使用阿里云 OpenAPI 鉴权，请求与响应均采用 JSON 格式。</li>
     * <li>调用前需先通过 <code>QwenB2BMed / OpenService</code> 开通千问健康服务。</li>
     * </ul>
     * <h2>关键参数要点</h2>
     * <ul>
     * <li><strong>直达医疗 Agent</strong>：<code>params.directAgent</code> 必填，支持 <code>med_qa</code>（医疗问答）以及已授权账号下的 <code>medical_report</code>（体检报告解读，支持图片/PDF 输入）。</li>
     * <li><strong>流式与深度思考</strong>：<code>params.responseStreaming</code> 设为 <code>true</code> 可开启 SSE 流式返回（以 <code>complete</code> / <code>error</code> 事件结束）；<code>params.deepthink</code> 控制深度思考。</li>
     * <li><strong>会话与身份</strong>：<code>communication.appId</code> 请填写业务应用标识，<code>communication.historyOwner</code> 支持 <code>CLIENT</code> 或 <code>GATEWAY</code>（仅当设置为 <code>GATEWAY</code> 时，千问服务才会存储历史会话信息，否则不存储）；建议保证单次请求的 <code>communication.requestId</code> 唯一，便于排查。</li>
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
     * <h2>请求说明</h2>
     * <ul>
     * <li>本接口用于直接调用千问健康医疗大模型进行文本或图文推理，使用阿里云 OpenAPI 鉴权，请求与响应均采用 JSON 格式。</li>
     * <li>调用前需先通过 <code>QwenB2BMed / OpenService</code> 开通千问健康服务。</li>
     * </ul>
     * <h2>关键参数要点</h2>
     * <ul>
     * <li><strong>模型选择</strong>：<code>params.modelName</code> 必填，请传入已授权的精确模型名（例如 <code>med_qwen4-vl-125</code>、<code>qwen3-vl-32-fec7xzpvec</code>），字段需严格使用小驼峰命名。</li>
     * <li><strong>流式与多模态</strong>：<code>params.responseStreaming</code> 设为 <code>true</code> 可开启 SSE 流式返回（以 <code>complete</code> / <code>error</code> 事件结束）；<code>data.messages[].content</code> 支持纯文本或图文内容块（HTTPS URL / Base64 图片）。</li>
     * <li><strong>会话与身份</strong>：<code>communication.appId</code> 请填写业务应用标识，<code>communication.historyOwner</code> 支持 <code>CLIENT</code> 或 <code>GATEWAY</code>（仅当设置为 <code>GATEWAY</code> 时，千问服务才会存储历史会话信息，否则不存储）；建议保证单次请求的 <code>communication.requestId</code> 唯一，便于排查。</li>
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
     * <h2>使用说明</h2>
     * <ul>
     * <li>本接口用于为当前阿里云主账号申请开通千问健康服务。</li>
     * <li>仅需使用阿里云 OpenAPI 鉴权（<code>qwenb2bmed:OpenService</code>），支持阿里云主账号或 RAM 用户调用（<strong>不支持 STS 临时角色</strong>），无需额外业务凭据。</li>
     * <li>发送空正文的 HTTPS POST 请求（或仅传空 JSON 对象 <code>{}</code>），无需传入业务参数；<strong>调用即提交开通申请</strong>。</li>
     * <li>返回 <code>OPENING</code> 表示已受理，<code>ACTIVE</code> / <code>ALREADY_OPENED</code> 表示已开通。</li>
     * </ul>
     * <h2>常见业务错误</h2>
     * <ul>
     * <li><code>400 INVALID_REQUEST</code>：请保持请求正文留空或 <code>{}</code>，勿传多余字段。</li>
     * <li><code>403 NANTIANMEN_ACCOUNT_UNVERIFIED</code>：请使用主账号或获授权 RAM 用户，勿使用 STS 临时角色。</li>
     * <li><code>409 NANTIANMEN_ACCOUNT_ALREADY_BOUND</code> / <code>NANTIANMEN_ORDER_OWNERSHIP_CONFLICT</code>：当前账号或订单存在归属冲突，请提供请求号联系支持。</li>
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
