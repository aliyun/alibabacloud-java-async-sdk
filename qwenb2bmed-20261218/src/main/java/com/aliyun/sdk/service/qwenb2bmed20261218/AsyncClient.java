// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.qwenb2bmed20261218;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.qwenb2bmed20261218.models.*;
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
    CompletableFuture<MedicalAgentChatResponse> medicalAgentChat(MedicalAgentChatRequest request);

    ResponseIterable<MedicalAgentChatResponseBody> medicalAgentChatWithResponseIterable(MedicalAgentChatRequest request);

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
    CompletableFuture<MedicalModelInferenceResponse> medicalModelInference(MedicalModelInferenceRequest request);

    ResponseIterable<MedicalModelInferenceResponseBody> medicalModelInferenceWithResponseIterable(MedicalModelInferenceRequest request);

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
    CompletableFuture<OpenServiceResponse> openService(OpenServiceRequest request);

}
