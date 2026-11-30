// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.qwenb2bchat20261127;

import com.aliyun.core.http.*;
import com.aliyun.sdk.service.qwenb2bchat20261127.models.*;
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
        this.product = "QwenB2BChat";
        this.version = "2026-11-27";
        this.endpointRule = "regional";
        this.endpointMap = new java.util.HashMap<>();
        this.REQUEST = TeaRequest.create().setProduct(product).setEndpointRule(endpointRule).setEndpointMap(endpointMap).setVersion(version);
    }

    @Override
    public void close() {
        this.handler.close();
    }

    /**
     * @param request the request parameters of Chat  ChatRequest
     * @return ChatResponse
     */
    @Override
    public CompletableFuture<ChatResponse> chat(ChatRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("Chat").setMethod(HttpMethod.POST).setPathRegex("/v1/api/chat").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ChatResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ChatResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    @Override
    public ResponseIterable<ChatResponseBody> chatWithResponseIterable(ChatRequest request) {
        this.handler.validateRequestModel(request);
        TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.SSE).setAction("Chat").setMethod(HttpMethod.POST).setPathRegex("/v1/api/chat").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
        ChatResponseBodyIterator iterator = ChatResponseBodyIterator.create();
        ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withHttpResponseHandler(new SSEHttpResponseHandler(iterator));
        this.handler.execute(params);
        return new ResponseIterable<>(iterator);
    }

    /**
     * <b>description</b> :
     * <h1>Query and manage Internet agent entitlements</h1>
     * <p>Customers who have activated the service can query their current entitlements or adjust the edition. Zhenyuan uses Alibaba Cloud OpenAPI for authentication. Customers also sign requests with the tenant AccessKey ID and AccessKey secret issued by OpenService. The management console identifies the tenant based on the tenant AccessKey ID.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Item</th>
     * <th>Details</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>API</td>
     * <td><code>QwenB2BChat.ManageAgentEntitlements</code></td>
     * </tr>
     * <tr>
     * <td>Request</td>
     * <td><code>POST /v1/api/agent/entitlements</code>, HTTPS, JSON body, no query parameters</td>
     * </tr>
     * <tr>
     * <td>Zhenyuan permission</td>
     * <td><code>qwenb2bchat:ManageAgentEntitlements</code></td>
     * </tr>
     * </tbody></table>
     * <h2>Request parameters</h2>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Default value</th>
     * <th>Description</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>action</code></td>
     * <td>string</td>
     * <td>Yes</td>
     * <td>None</td>
     * <td><code>QUERY</code> to query, <code>UPGRADE</code> to upgrade, or <code>DOWNGRADE</code> to downgrade.</td>
     * </tr>
     * <tr>
     * <td><code>edition</code></td>
     * <td>string</td>
     * <td>Required for upgrades and downgrades</td>
     * <td>None</td>
     * <td>The target edition. The order is <code>BASIC</code> for Basic Edition, <code>FLAGSHIP</code> for Ultimate Edition, and <code>PROFESSIONAL</code> for Professional Edition. You can specify any edition that aligns with the upgrade or downgrade direction.</td>
     * </tr>
     * <tr>
     * <td><code>operationId</code></td>
     * <td>string</td>
     * <td>Required for upgrades and downgrades</td>
     * <td>None</td>
     * <td>An idempotency key consisting of 1 to 64 letters, digits, or <code>._-</code>. Use the same value for retries of the same operation.</td>
     * </tr>
     * <tr>
     * <td>Set the request header <code>Content-Type: application/json</code>. Set <code>X-GW-Access</code> to the tenant AccessKey ID, <code>X-GW-Timestamp</code> to the current UNIX timestamp in milliseconds, <code>X-GW-Nonce</code> to a random string for the current request, and <code>X-GW-Signature</code> to the signature. Calculate the HMAC-SHA256 signature by using the tenant AccessKey secret on the UTF-8 bytes of the following content, and format the result in lowercase hexadecimal. Concatenate the segments with line breaks. Do not add a line break after the last segment.</td>
     * <td></td>
     * <td></td>
     * <td></td>
     * <td></td>
     * </tr>
     * </tbody></table>
     * <pre><code class="language-text">POST
     * /v1/api/agent/entitlements
     * &lt;SHA-256 lowercase hexadecimal digest of the raw bytes of the request body&gt;
     * &lt;X-GW-Timestamp&gt;
     * &lt;X-GW-Nonce&gt;
     * </code></pre>
     * <h2>Examples</h2>
     * <p>Query: <code>{&quot;action&quot;:&quot;QUERY&quot;}</code>. If the Basic Edition is active, the response is <code>{&quot;status&quot;:&quot;ACTIVE&quot;,&quot;edition&quot;:&quot;BASIC&quot;,&quot;effective&quot;:true}</code>.
     * Upgrade: <code>{&quot;action&quot;:&quot;UPGRADE&quot;,&quot;edition&quot;:&quot;PROFESSIONAL&quot;,&quot;operationId&quot;:&quot;upgrade-001&quot;}</code>. Downgrade: <code>{&quot;action&quot;:&quot;DOWNGRADE&quot;,&quot;edition&quot;:&quot;BASIC&quot;,&quot;operationId&quot;:&quot;downgrade-001&quot;}</code>. Upgrades and downgrades require an active SP instance. If the direction conflicts with the current edition, an HTTP 409 <code>CONFLICT</code> error is returned.</p>
     * <h2>Response fields</h2>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Type</th>
     * <th>Description</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>status</code></td>
     * <td>string</td>
     * <td>The current entitlement status, such as <code>OPENING</code>, <code>ACTIVE</code>, <code>INACTIVE</code>, or <code>CLOSED</code>.</td>
     * </tr>
     * <tr>
     * <td><code>edition</code></td>
     * <td>string</td>
     * <td>The current entitlement edition. The value is <code>NONE</code> if no edition is granted or the service is suspended.</td>
     * </tr>
     * <tr>
     * <td><code>effective</code></td>
     * <td>boolean</td>
     * <td>Indicates whether the current entitlement is available.</td>
     * </tr>
     * <tr>
     * <td><code>error</code></td>
     * <td>object</td>
     * <td>The error object returned when an error occurs, including <code>code</code>, <code>message</code>, and <code>requestId</code>.</td>
     * </tr>
     * </tbody></table>
     * 
     * @param request the request parameters of ManageAgentEntitlements  ManageAgentEntitlementsRequest
     * @return ManageAgentEntitlementsResponse
     */
    @Override
    public CompletableFuture<ManageAgentEntitlementsResponse> manageAgentEntitlements(ManageAgentEntitlementsRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("ManageAgentEntitlements").setMethod(HttpMethod.POST).setPathRegex("/v1/api/agent/entitlements").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(ManageAgentEntitlementsResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<ManageAgentEntitlementsResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of OpenService  OpenServiceRequest
     * @return OpenServiceResponse
     */
    @Override
    public CompletableFuture<OpenServiceResponse> openService(OpenServiceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("OpenService").setMethod(HttpMethod.POST).setPathRegex("/v1/api/openService").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(OpenServiceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<OpenServiceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

    /**
     * @param request the request parameters of StreamVoice  StreamVoiceRequest
     * @return StreamVoiceResponse
     */
    @Override
    public CompletableFuture<StreamVoiceResponse> streamVoice(StreamVoiceRequest request) {
        try {
            this.handler.validateRequestModel(request);
            TeaRequest teaRequest = REQUEST.copy().setStyle(RequestStyle.RESTFUL).setAction("StreamVoice").setMethod(HttpMethod.GET).setPathRegex("/v1/api/voice").setBodyType(BodyType.JSON).setBodyIsForm(false).setReqBodyType(BodyType.JSON).formModel(request);
            ClientExecutionParams params = new ClientExecutionParams().withInput(request).withRequest(teaRequest).withOutput(StreamVoiceResponse.create());
            return this.handler.execute(params);
        } catch (Exception e) {
            CompletableFuture<StreamVoiceResponse> future = new CompletableFuture<>();
            future.completeExceptionally(e);
            return future;
        }
    }

}
