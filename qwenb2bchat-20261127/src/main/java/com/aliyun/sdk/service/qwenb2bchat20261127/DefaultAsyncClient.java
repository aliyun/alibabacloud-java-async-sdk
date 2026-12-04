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
     * <h1>ManageAgentEntitlements Manage internet agent entitlements</h1>
     * <p>Queries the activation status and effective edition of the current internet agent service, or upgrades or downgrades the edition of an active service.
     * Before calling this operation, call <code>OpenService</code> to activate the service for the first time and obtain the tenant business credentials (<code>accessKey</code> and <code>secretKey</code>). This operation uses <strong>dual authentication</strong>: Alibaba Cloud OpenAPI (POP ACS3) authentication and business gateway tenant AK/SK (<code>X-GW-*</code>) signature. The server identifies the tenant based on <code>X-GW-Access</code>.</p>
     * <h2>1. Basic information</h2>
     * <table>
     * <thead>
     * <tr>
     * <th>Item</th>
     * <th>Content</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>Product / Action / Version</td>
     * <td><code>QwenB2BChat</code> / <code>ManageAgentEntitlements</code> / <code>2026-11-27</code></td>
     * </tr>
     * <tr>
     * <td>Method and path</td>
     * <td><code>POST /v1/api/agent/entitlements</code> (HTTPS, UTF-8 JSON body, no query parameters)</td>
     * </tr>
     * <tr>
     * <td>Service domain name</td>
     * <td>Use the public POP endpoint provided by the service, such as <code>https://qwenb2bchat.cn-zhangjiakou.aliyuncs.com</code></td>
     * </tr>
     * <tr>
     * <td>RAM Action</td>
     * <td><code>qwenb2bchat:ManageAgentEntitlements</code></td>
     * </tr>
     * </tbody></table>
     * <h3>Edition entitlements</h3>
     * <p>Editions are ranked from lowest to highest: <code>BASIC</code> (Basic Edition) -&gt; <code>FLAGSHIP</code> (Ultimate Edition) -&gt; <code>PROFESSIONAL</code> (Professional Edition). When upgrading or downgrading, you can directly specify any target edition that aligns with the direction (for example, upgrade directly from <code>BASIC</code> to <code>PROFESSIONAL</code>).</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Edition code</th>
     * <th>Name</th>
     * <th>Core capabilities</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>BASIC</code></td>
     * <td>Basic Edition</td>
     * <td>Single-turn web search Q&amp;A with plain text (supports Markdown lists and tables).</td>
     * </tr>
     * <tr>
     * <td><code>FLAGSHIP</code></td>
     * <td>Ultimate Edition</td>
     * <td>Capabilities of Basic Edition + multi-turn conversations, image input/output, deep thinking, and real-time interactive voice response (<code>StreamVoice</code>).</td>
     * </tr>
     * <tr>
     * <td><code>PROFESSIONAL</code></td>
     * <td>Professional Edition</td>
     * <td>Capabilities of Ultimate Edition + medical Q&amp;A (<code>med_qa</code>). Other dedicated direct-access scenarios (such as study Q&amp;A <code>study_qa</code>) require separate activation and authorization.</td>
     * </tr>
     * </tbody></table>
     * <h2>2. Request description</h2>
     * <h3>2.1 Request headers and business signature</h3>
     * <ul>
     * <li>Required request headers: <code>Content-Type: application/json</code>, and four business gateway signature headers: <code>X-GW-Access</code>, <code>X-GW-Timestamp</code>, <code>X-GW-Nonce</code>, and <code>X-GW-Signature</code>. When using HTTP/1.1, keep the header names in the exact case.</li>
     * <li>Optional request header: <code>X-Request-Id</code> (1 to 128 characters matching <code>[A-Za-z0-9._:-]</code>. If omitted, it is generated by the server).</li>
     * <li><strong>The <code>X-GW-Protocol</code> request header is strictly prohibited</strong>: Unlike <code>Chat</code> or <code>StreamVoice</code>, this operation does not support <code>X-GW-Protocol: aliyun-roa</code>. Including this header directly returns <code>400 INVALID_REQUEST</code>.
     * The business signature uses the tenant SK returned by <code>OpenService</code> to calculate HMAC-SHA256 on the following six UTF-8 canonical strings (joined by <code>\\n</code>, with no trailing newline, and the third string is an empty line). The output is a 64-character lowercase hexadecimal string, which is filled in <code>X-GW-Signature</code>:</li>
     * </ul>
     * <pre><code class="language-text">POST
     * /v1/api/agent/entitlements
     * &lt;SHA-256 lowercase hexadecimal digest of the original UTF-8 bytes of the request body&gt;
     * &lt;X-GW-Timestamp&gt;
     * &lt;X-GW-Nonce&gt;
     * </code></pre>
     * <h3>2.2 Request body</h3>
     * <blockquote>
     * <p><strong>Important validation rules</strong>: The server strictly validates the request body against the JSON field set. <strong>Do not pass extra fields or <code>null</code> placeholder fields</strong>:</p>
     * <ul>
     * <li>When <code>action: &quot;QUERY&quot;</code>, the request body <strong>must contain only the <code>action</code> field</strong> (that is, <code>{&quot;action&quot;:&quot;QUERY&quot;}</code>). You must <strong>omit</strong> <code>edition</code> and <code>operationId</code>. Do not pass <code>null</code> or empty strings. Otherwise, <code>400 INVALID_REQUEST</code> is returned.</li>
     * <li>When <code>action: &quot;UPGRADE&quot;</code> or <code>&quot;DOWNGRADE&quot;</code>, you must pass the <code>action</code>, <code>edition</code>, and <code>operationId</code> fields at the same time. Do not omit or add other fields.<table>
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
     * <td>The operation type: <code>QUERY</code> (query), <code>UPGRADE</code> (upgrade), or <code>DOWNGRADE</code> (downgrade).</td>
     * </tr>
     * <tr>
     * <td><code>edition</code></td>
     * <td>string</td>
     * <td>Required for upgrade or downgrade; must be omitted for <code>QUERY</code></td>
     * <td>None</td>
     * <td>The target edition: <code>BASIC</code>, <code>FLAGSHIP</code>, or <code>PROFESSIONAL</code>.</td>
     * </tr>
     * <tr>
     * <td><code>operationId</code></td>
     * <td>string</td>
     * <td>Required for upgrade or downgrade; must be omitted for <code>QUERY</code></td>
     * <td>None</td>
     * <td>The idempotent operation ID, matching <code>^[A-Za-z0-9._-]{1,64}$</code>. Retries for the same specification change must reuse the original value. Modifying target parameters with the same <code>operationId</code> returns <code>409 CONFLICT</code>.</td>
     * </tr>
     * </tbody></table>
     * </li>
     * </ul>
     * </blockquote>
     * <h2>3. Response description</h2>
     * <p>A successful response returns HTTP 200 and includes the <code>status</code>, <code>edition</code>, and <code>effective</code> fields (excluding <code>error</code>). A failed response returns a non-2xx HTTP status code and an <code>error</code> object.</p>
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
     * <td>The current entitlement status: <code>NOT_OPENED</code> (not activated), <code>OPENING</code> (activation in progress), <code>ORDER_UNKNOWN</code> (order created and pending confirmation), <code>REJECTED</code> (activation rejected), <code>ACTIVE</code> (active), <code>INACTIVE</code> (temporarily unavailable, such as suspended or not activated), or <code>CLOSED</code> (closed).</td>
     * </tr>
     * <tr>
     * <td><code>edition</code></td>
     * <td>string</td>
     * <td>The current entitlement edition: <code>BASIC</code>, <code>FLAGSHIP</code>, or <code>PROFESSIONAL</code>. If the edition is not active, pending fulfillment, or closed, the value is <code>NONE</code>.</td>
     * </tr>
     * <tr>
     * <td><code>effective</code></td>
     * <td>boolean</td>
     * <td>Indicates whether the current entitlement is available. The value is <code>true</code> only when <code>status == &quot;ACTIVE&quot;</code> and <code>edition != &quot;NONE&quot;</code>.</td>
     * </tr>
     * <tr>
     * <td><code>error</code></td>
     * <td>object</td>
     * <td>Returned only when the request fails. Includes <code>code</code>, <code>message</code>, and <code>requestId</code>.</td>
     * </tr>
     * </tbody></table>
     * <h2>4. Error codes</h2>
     * <table>
     * <thead>
     * <tr>
     * <th>HTTP status</th>
     * <th>Error code</th>
     * <th>Description and solution</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>400</td>
     * <td><code>INVALID_REQUEST</code></td>
     * <td>The JSON format is invalid, <code>edition</code> or <code>operationId</code> (including <code>null</code>) is mistakenly passed for <code>QUERY</code>, required fields are missing for upgrade or downgrade, the <code>X-GW-Protocol</code> header is mistakenly passed, or query parameters are included.</td>
     * </tr>
     * <tr>
     * <td>401</td>
     * <td><code>AUTH_INVALID_KEY</code> / <code>AUTH_INVALID_SIGNATURE</code> / <code>AUTH_TIMESTAMP_EXPIRED</code> / <code>AUTH_FAILED</code></td>
     * <td><code>X-GW-*</code> tenant authentication failed. Check the business AK/SK, the 6-segment signature string, and the clock skew (300 seconds by default).</td>
     * </tr>
     * <tr>
     * <td>403</td>
     * <td><code>AUTH_DISABLED</code> / <code>AUTH_URI_FORBIDDEN</code> / <code>TENANT_DISABLED</code></td>
     * <td>The credential or tenant is disabled, or the credential does not have permissions for <code>/v1/api/agent/entitlements</code>.</td>
     * </tr>
     * <tr>
     * <td>403</td>
     * <td><code>NANTIANMEN_ACCOUNT_UNVERIFIED</code></td>
     * <td>No valid activation binding record is found for the current tenant. Ensure that you have completed the activation by calling <code>OpenService</code>.</td>
     * </tr>
     * <tr>
     * <td>409</td>
     * <td><code>CONFLICT</code></td>
     * <td>The change direction conflicts with the current edition (for example, requesting <code>UPGRADE</code> when the current edition is already <code>PROFESSIONAL</code>), the parameters for the same <code>operationId</code> are inconsistent, or the current plan source does not support self-service specification changes.</td>
     * </tr>
     * <tr>
     * <td>409</td>
     * <td><code>NANTIANMEN_ACTIVE_INSTANCE_REQUIRED</code></td>
     * <td>Upgrading or downgrading requires the service to be in the <code>ACTIVE</code> state. Specification changes are not allowed when the service is pending fulfillment, suspended, or released.</td>
     * </tr>
     * <tr>
     * <td>409</td>
     * <td><code>NANTIANMEN_ORDER_OWNERSHIP_CONFLICT</code></td>
     * <td>The tenant has a multi-account binding conflict. Contact technical support.</td>
     * </tr>
     * <tr>
     * <td>415</td>
     * <td><code>UNSUPPORTED_MEDIA_TYPE</code></td>
     * <td><code>Content-Type</code> must be <code>application/json</code>.</td>
     * </tr>
     * <tr>
     * <td>503</td>
     * <td><code>NANTIANMEN_OPEN_UNAVAILABLE</code></td>
     * <td>The service is temporarily unavailable or busy with concurrent requests. Try again later.</td>
     * </tr>
     * </tbody></table>
     * <h2>5. Request and response examples</h2>
     * <h3>5.1 Query current entitlements</h3>
     * <p>Request body:</p>
     * <pre><code class="language-json">{&quot;action&quot;:&quot;QUERY&quot;}
     * </code></pre>
     * <p>Successful response (HTTP 200, Basic Edition is active):</p>
     * <pre><code class="language-json">{&quot;status&quot;:&quot;ACTIVE&quot;,&quot;edition&quot;:&quot;BASIC&quot;,&quot;effective&quot;:true}
     * </code></pre>
     * <h3>5.2 Upgrade to Professional Edition</h3>
     * <p>Request body:</p>
     * <pre><code class="language-json">{&quot;action&quot;:&quot;UPGRADE&quot;,&quot;edition&quot;:&quot;PROFESSIONAL&quot;,&quot;operationId&quot;:&quot;upgrade-20261201-001&quot;}
     * </code></pre>
     * <p>Successful response (HTTP 200):</p>
     * <pre><code class="language-json">{&quot;status&quot;:&quot;ACTIVE&quot;,&quot;edition&quot;:&quot;PROFESSIONAL&quot;,&quot;effective&quot;:true}
     * </code></pre>
     * <h3>5.3 Downgrade to Basic Edition</h3>
     * <p>Request body:</p>
     * <pre><code class="language-json">{&quot;action&quot;:&quot;DOWNGRADE&quot;,&quot;edition&quot;:&quot;BASIC&quot;,&quot;operationId&quot;:&quot;downgrade-20261201-001&quot;}
     * </code></pre>
     * <p>Successful response (HTTP 200):</p>
     * <pre><code class="language-json">{&quot;status&quot;:&quot;ACTIVE&quot;,&quot;edition&quot;:&quot;BASIC&quot;,&quot;effective&quot;:true}
     * </code></pre>
     * <h3>5.4 Complete Python 3 dual-signature call example</h3>
     * <p>Uses only Python 3 standard libraries. Executes <code>QUERY</code> by default. Set <code>ACTION=UPGRADE</code>, <code>EDITION=FLAGSHIP</code> (or <code>PROFESSIONAL</code>), and <code>OPERATION_ID=upgrade-001</code> to perform an upgrade or downgrade.</p>
     * <pre><code class="language-python">import datetime, hashlib, hmac, http.client, json, os, secrets, time
     * def sha(data: bytes) -&gt; str:
     *     return hashlib.sha256(data).hexdigest()
     * def mac(secret: str, value: str) -&gt; str:
     *     return hmac.new(secret.encode(&quot;utf-8&quot;), value.encode(&quot;utf-8&quot;), hashlib.sha256).hexdigest()
     * host = os.environ.get(&quot;POP_HOST&quot;, &quot;qwenb2bchat.cn-zhangjiakou.aliyuncs.com&quot;)
     * path = &quot;/v1/api/agent/entitlements&quot;
     * action = os.environ.get(&quot;ACTION&quot;, &quot;QUERY&quot;).upper()
     * body = {&quot;action&quot;: action}
     * if action in (&quot;UPGRADE&quot;, &quot;DOWNGRADE&quot;):
     *     body[&quot;edition&quot;] = os.environ[&quot;EDITION&quot;]
     *     body[&quot;operationId&quot;] = os.environ.get(&quot;OPERATION_ID&quot;, f&quot;{action.lower()}-{secrets.token_hex(6)}&quot;)
     * </code></pre>
     * <pre><code class="language-python"># Serialize once: The POP digest, business X-GW signature, and actual payload share the same UTF-8 bytes.
     * payload = json.dumps(body, ensure_ascii=False, separators=(&quot;,&quot;, &quot;:&quot;)).encode(&quot;utf-8&quot;)
     * payload_hash = sha(payload)
     * timestamp = str(time.time_ns() // 1_000_000)
     * gw_nonce = secrets.token_hex(16)
     * gw_canonical = &quot;\\n&quot;.join((&quot;POST&quot;, path, &quot;&quot;, payload_hash, timestamp, gw_nonce))
     * </code></pre>
     * <pre><code class="language-python"># Note: The X-GW-Protocol request header is strictly prohibited for this operation.
     * headers = {
     *     &quot;host&quot;: host,
     *     &quot;content-type&quot;: &quot;application/json&quot;,
     *     &quot;X-Request-Id&quot;: &quot;entitlement-&quot; + secrets.token_hex(8),
     *     &quot;X-GW-Access&quot;: os.environ[&quot;GW_ACCESS_KEY_ID&quot;],
     *     &quot;X-GW-Timestamp&quot;: timestamp,
     *     &quot;X-GW-Nonce&quot;: gw_nonce,
     *     &quot;X-GW-Signature&quot;: mac(os.environ[&quot;GW_ACCESS_KEY_SECRET&quot;], gw_canonical),
     *     &quot;x-acs-action&quot;: &quot;ManageAgentEntitlements&quot;,
     *     &quot;x-acs-version&quot;: &quot;2026-11-27&quot;,
     *     &quot;x-acs-date&quot;: datetime.datetime.now(datetime.timezone.utc).strftime(&quot;%Y-%m-%dT%H:%M:%SZ&quot;),
     *     &quot;x-acs-signature-nonce&quot;: secrets.token_hex(16),
     *     &quot;x-acs-content-sha256&quot;: payload_hash,
     * }
     * if os.environ.get(&quot;POP_SECURITY_TOKEN&quot;):
     *     headers[&quot;x-acs-security-token&quot;] = os.environ[&quot;POP_SECURITY_TOKEN&quot;]
     * signed_names = sorted(k for k in headers if k in (&quot;host&quot;, &quot;content-type&quot;) or k.startswith(&quot;x-acs-&quot;))
     * canonical_headers = &quot;&quot;.join(k + &quot;:&quot; + headers[k].strip() + &quot;\\n&quot; for k in signed_names)
     * signed_headers = &quot;;&quot;.join(signed_names)
     * canonical_request = &quot;\\n&quot;.join((&quot;POST&quot;, path, &quot;&quot;, canonical_headers, signed_headers, payload_hash))
     * pop_sig = mac(os.environ[&quot;POP_ACCESS_KEY_SECRET&quot;], &quot;ACS3-HMAC-SHA256\\n&quot; + sha(canonical_request.encode(&quot;utf-8&quot;)))
     * headers[&quot;Authorization&quot;] = (
     *     &quot;ACS3-HMAC-SHA256 Credential=&quot; + os.environ[&quot;POP_ACCESS_KEY_ID&quot;]
     *     + &quot;,SignedHeaders=&quot; + signed_headers + &quot;,Signature=&quot; + pop_sig
     * )
     * conn = http.client.HTTPSConnection(host, timeout=30)
     * try:
     *     conn.request(&quot;POST&quot;, path, body=payload, headers=headers)
     *     resp = conn.getresponse()
     *     print(&quot;HTTP&quot;, resp.status, &quot;POP RequestId:&quot;, resp.getheader(&quot;x-acs-request-id&quot;))
     *     print(resp.read().decode(&quot;utf-8&quot;))
     * finally:
     *     conn.close()
     * </code></pre>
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
