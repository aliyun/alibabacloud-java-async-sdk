// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.qwenb2bchat20261127.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link ChatRequest} extends {@link RequestModel}
 *
 * <p>ChatRequest</p>
 */
public class ChatRequest extends Request {
    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("Accept")
    private String accept;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("X-DashScope-SSE")
    private String xDashScopeSSE;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("X-GW-Access")
    @com.aliyun.core.annotation.Validation(required = true)
    private String xGWAccess;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("X-GW-Nonce")
    @com.aliyun.core.annotation.Validation(required = true)
    private String xGWNonce;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("X-GW-Protocol")
    private String xGWProtocol;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("X-GW-Signature")
    @com.aliyun.core.annotation.Validation(required = true)
    private String xGWSignature;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("X-GW-Timestamp")
    @com.aliyun.core.annotation.Validation(required = true)
    private String xGWTimestamp;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("X-Request-Id")
    @com.aliyun.core.annotation.Validation(required = true)
    private String xRequestId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("communication")
    @com.aliyun.core.annotation.Validation(required = true)
    private Communication communication;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("data")
    @com.aliyun.core.annotation.Validation(required = true)
    private Data data;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("params")
    private Params params;

    private ChatRequest(Builder builder) {
        super(builder);
        this.accept = builder.accept;
        this.xDashScopeSSE = builder.xDashScopeSSE;
        this.xGWAccess = builder.xGWAccess;
        this.xGWNonce = builder.xGWNonce;
        this.xGWProtocol = builder.xGWProtocol;
        this.xGWSignature = builder.xGWSignature;
        this.xGWTimestamp = builder.xGWTimestamp;
        this.xRequestId = builder.xRequestId;
        this.communication = builder.communication;
        this.data = builder.data;
        this.params = builder.params;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ChatRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accept
     */
    public String getAccept() {
        return this.accept;
    }

    /**
     * @return xDashScopeSSE
     */
    public String getXDashScopeSSE() {
        return this.xDashScopeSSE;
    }

    /**
     * @return xGWAccess
     */
    public String getXGWAccess() {
        return this.xGWAccess;
    }

    /**
     * @return xGWNonce
     */
    public String getXGWNonce() {
        return this.xGWNonce;
    }

    /**
     * @return xGWProtocol
     */
    public String getXGWProtocol() {
        return this.xGWProtocol;
    }

    /**
     * @return xGWSignature
     */
    public String getXGWSignature() {
        return this.xGWSignature;
    }

    /**
     * @return xGWTimestamp
     */
    public String getXGWTimestamp() {
        return this.xGWTimestamp;
    }

    /**
     * @return xRequestId
     */
    public String getXRequestId() {
        return this.xRequestId;
    }

    /**
     * @return communication
     */
    public Communication getCommunication() {
        return this.communication;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return params
     */
    public Params getParams() {
        return this.params;
    }

    public static final class Builder extends Request.Builder<ChatRequest, Builder> {
        private String accept; 
        private String xDashScopeSSE; 
        private String xGWAccess; 
        private String xGWNonce; 
        private String xGWProtocol; 
        private String xGWSignature; 
        private String xGWTimestamp; 
        private String xRequestId; 
        private Communication communication; 
        private Data data; 
        private Params params; 

        private Builder() {
            super();
        } 

        private Builder(ChatRequest request) {
            super(request);
            this.accept = request.accept;
            this.xDashScopeSSE = request.xDashScopeSSE;
            this.xGWAccess = request.xGWAccess;
            this.xGWNonce = request.xGWNonce;
            this.xGWProtocol = request.xGWProtocol;
            this.xGWSignature = request.xGWSignature;
            this.xGWTimestamp = request.xGWTimestamp;
            this.xRequestId = request.xRequestId;
            this.communication = request.communication;
            this.data = request.data;
            this.params = request.params;
        } 

        /**
         * <p>Optional. Pass application/json for complete JSON, or text/event-stream for SSE. The client must specify the response format using the boolean parameter params.responseStreaming in the body.</p>
         * 
         * <strong>example:</strong>
         * <p>application/json</p>
         */
        public Builder accept(String accept) {
            this.putHeaderParameter("Accept", accept);
            this.accept = accept;
            return this;
        }

        /**
         * <p>Optional. A value of enable indicates SSE. For each request, you must explicitly fill in the boolean parameter params.responseStreaming in the body. This header does not replace X-GW-Protocol or X-GW signatures.</p>
         * 
         * <strong>example:</strong>
         * <p>enable</p>
         */
        public Builder xDashScopeSSE(String xDashScopeSSE) {
            this.putHeaderParameter("X-DashScope-SSE", xDashScopeSSE);
            this.xDashScopeSSE = xDashScopeSSE;
            return this;
        }

        /**
         * <p>Required. The business gateway AK issued by the service provider, used to identify the tenant and business credentials. It is not the Alibaba Cloud AK used for POP authentication. Pass only one non-empty value at a time. The business SK is used only on the client side to calculate the signature and is not sent with the request.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example-gateway-access</p>
         */
        public Builder xGWAccess(String xGWAccess) {
            this.putHeaderParameter("X-GW-Access", xGWAccess);
            this.xGWAccess = xGWAccess;
            return this;
        }

        /**
         * <p>Required. A unique and non-empty random string for each attempt, such as a UUID. Old signatures cannot be replayed. Regenerate the nonce, timestamp, and signature for retries.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>c093adf9-287a-4684-982a-1aea5a248c2e</p>
         */
        public Builder xGWNonce(String xGWNonce) {
            this.putHeaderParameter("X-GW-Nonce", xGWNonce);
            this.xGWNonce = xGWNonce;
            return this;
        }

        /**
         * <p>For lower camel case requests and responses in this document, you must explicitly pass aliyun-roa, and pass it only once. If omitted, the legacy protocol is selected, and you cannot directly copy the lower camel case body. This header does not participate in business HMAC and does not replace POP authentication or X-GW-* business signatures.</p>
         * 
         * <strong>example:</strong>
         * <p>aliyun-roa</p>
         */
        public Builder xGWProtocol(String xGWProtocol) {
            this.putHeaderParameter("X-GW-Protocol", xGWProtocol);
            this.xGWProtocol = xGWProtocol;
            return this;
        }

        /**
         * <p>Required. A 64-character lowercase hexadecimal HMAC-SHA256 signature calculated using the business gateway SK. The six segments are concatenated with LF without a trailing newline: METHOD, PATH, CANONICAL_QUERY, BODY_SHA256_HEX, TIMESTAMP, and NONCE. The original query is split by &amp;, empty items are removed, and items are sorted in lexicographical order without decoding or re-encoding. The body is digested based on the actual UTF-8 bytes sent. For specific dual-signature examples, see the API operation description.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0000000000000000000000000000000000000000000000000000000000000000</p>
         */
        public Builder xGWSignature(String xGWSignature) {
            this.putHeaderParameter("X-GW-Signature", xGWSignature);
            this.xGWSignature = xGWSignature;
            return this;
        }

        /**
         * <p>Required. A numeric string of the current Unix millisecond timestamp. The valid time window depends on the credential configuration. The signature canonical string uses the exact same string as this header. Regenerate the timestamp, nonce, and signature for each retry.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1794787200000</p>
         */
        public Builder xGWTimestamp(String xGWTimestamp) {
            this.putHeaderParameter("X-GW-Timestamp", xGWTimestamp);
            this.xGWTimestamp = xGWTimestamp;
            return this;
        }

        /**
         * <p>Required. Exactly one value, which must be exactly the same as communication.requestId. The format is [A-Za-z0-9._:-]{1,128}. The reserved prefix gw-ingress- is not allowed. Example: chat-20261118-001. This is a business correlation ID and does not guarantee exactly-once execution for repeated requests.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>req-example-001</p>
         */
        public Builder xRequestId(String xRequestId) {
            this.putHeaderParameter("X-Request-Id", xRequestId);
            this.xRequestId = xRequestId;
            return this;
        }

        /**
         * <p>Required object. Carries the business request ID, customer session, and history ownership. The business application or user identity is provided according to credential binding or delegation rules. It is not a container for POP system UIDs.</p>
         * <p>This parameter is required.</p>
         */
        public Builder communication(Communication communication) {
            this.putBodyParameter("communication", communication);
            this.communication = communication;
            return this;
        }

        /**
         * <p>Required object. Only messages is accepted. No default value.</p>
         * <p>This parameter is required.</p>
         */
        public Builder data(Data data) {
            this.putBodyParameter("data", data);
            this.data = data;
            return this;
        }

        /**
         * <p>Optional business parameter object, cannot be null. responseStreaming selects the response format, and historyOwner is filled in communication. Agent extensions forward JSON values and are used only after explicit agreement with the selected agent. Extension types, allowed values, default values, and combination constraints are subject to the integration conventions of the selected agent.</p>
         */
        public Builder params(Params params) {
            this.putBodyParameter("params", params);
            this.params = params;
            return this;
        }

        @Override
        public ChatRequest build() {
            return new ChatRequest(this);
        } 

    } 

    /**
     * 
     * {@link ChatRequest} extends {@link TeaModel}
     *
     * <p>ChatRequest</p>
     */
    public static class UserInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("deviceId")
        @com.aliyun.core.annotation.Validation(maxLength = 256)
        private String deviceId;

        @com.aliyun.core.annotation.NameInMap("userId")
        private String userId;

        @com.aliyun.core.annotation.NameInMap("userIp")
        private String userIp;

        @com.aliyun.core.annotation.NameInMap("userName")
        private String userName;

        private UserInfo(Builder builder) {
            this.deviceId = builder.deviceId;
            this.userId = builder.userId;
            this.userIp = builder.userIp;
            this.userName = builder.userName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UserInfo create() {
            return builder().build();
        }

        /**
         * @return deviceId
         */
        public String getDeviceId() {
            return this.deviceId;
        }

        /**
         * @return userId
         */
        public String getUserId() {
            return this.userId;
        }

        /**
         * @return userIp
         */
        public String getUserIp() {
            return this.userIp;
        }

        /**
         * @return userName
         */
        public String getUserName() {
            return this.userName;
        }

        public static final class Builder {
            private String deviceId; 
            private String userId; 
            private String userIp; 
            private String userName; 

            private Builder() {
            } 

            private Builder(UserInfo model) {
                this.deviceId = model.deviceId;
                this.userId = model.userId;
                this.userIp = model.userIp;
                this.userName = model.userName;
            } 

            /**
             * <p>Optional string, up to 256 UTF-16 code units. null is not accepted. Passing an empty string for plain text requests can pass gateway validation. If the current turn or history messages contain media, it must be a non-whitespace string without control characters when provided. Omit if not used. Example: device-001.</p>
             * 
             * <strong>example:</strong>
             * <p>device-001</p>
             */
            public Builder deviceId(String deviceId) {
                this.deviceId = deviceId;
                return this;
            }

            /**
             * <p>Can always be omitted. If omitted, the user remains anonymous and user memory is not enabled. It does not automatically become required because user mapping is configured. If explicitly provided, it is validated against the user binding/delegation rules of the business credentials. Not an Alibaba Cloud UID. Must be non-empty, up to 256 characters, and contain no leading or trailing whitespace or control characters. Example: user-001.</p>
             * 
             * <strong>example:</strong>
             * <p>user-001</p>
             */
            public Builder userId(String userId) {
                this.userId = userId;
                return this;
            }

            /**
             * <p>Optional string. If omitted, no value is added. The business user IP declared by the customer, not used to replace the trusted source IP identified by the gateway. Empty strings are allowed, but null is not accepted. Example: 192.0.2.10.</p>
             * 
             * <strong>example:</strong>
             * <p>192.0.2.10</p>
             */
            public Builder userIp(String userIp) {
                this.userIp = userIp;
                return this;
            }

            /**
             * <p>Optional string. If omitted, no value is added. Empty strings are allowed, but null is not accepted. Example: Sample User.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample User</p>
             */
            public Builder userName(String userName) {
                this.userName = userName;
                return this;
            }

            public UserInfo build() {
                return new UserInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link ChatRequest} extends {@link TeaModel}
     *
     * <p>ChatRequest</p>
     */
    public static class Communication extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("appId")
        private String appId;

        @com.aliyun.core.annotation.NameInMap("appScene")
        private String appScene;

        @com.aliyun.core.annotation.NameInMap("historyOwner")
        @com.aliyun.core.annotation.Validation(required = true)
        private String historyOwner;

        @com.aliyun.core.annotation.NameInMap("requestId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String requestId;

        @com.aliyun.core.annotation.NameInMap("sessionId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String sessionId;

        @com.aliyun.core.annotation.NameInMap("userInfo")
        private UserInfo userInfo;

        private Communication(Builder builder) {
            this.appId = builder.appId;
            this.appScene = builder.appScene;
            this.historyOwner = builder.historyOwner;
            this.requestId = builder.requestId;
            this.sessionId = builder.sessionId;
            this.userInfo = builder.userInfo;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Communication create() {
            return builder().build();
        }

        /**
         * @return appId
         */
        public String getAppId() {
            return this.appId;
        }

        /**
         * @return appScene
         */
        public String getAppScene() {
            return this.appScene;
        }

        /**
         * @return historyOwner
         */
        public String getHistoryOwner() {
            return this.historyOwner;
        }

        /**
         * @return requestId
         */
        public String getRequestId() {
            return this.requestId;
        }

        /**
         * @return sessionId
         */
        public String getSessionId() {
            return this.sessionId;
        }

        /**
         * @return userInfo
         */
        public UserInfo getUserInfo() {
            return this.userInfo;
        }

        public static final class Builder {
            private String appId; 
            private String appScene; 
            private String historyOwner; 
            private String requestId; 
            private String sessionId; 
            private UserInfo userInfo; 

            private Builder() {
            } 

            private Builder(Communication model) {
                this.appId = model.appId;
                this.appScene = model.appScene;
                this.historyOwner = model.historyOwner;
                this.requestId = model.requestId;
                this.sessionId = model.sessionId;
                this.userInfo = model.userInfo;
            } 

            /**
             * <p>Conditionally required, depending on the application authorization of the business credentials. Can be omitted for fixed applications. If provided, it must match the bound value. Provided according to authorization in delegation scenarios. The identity value must be non-empty, up to 256 characters, and contain no leading or trailing whitespace or control characters. Example: example-app.</p>
             * 
             * <strong>example:</strong>
             * <p>example-app</p>
             */
            public Builder appId(String appId) {
                this.appId = appId;
                return this;
            }

            /**
             * <p>Optional string. If omitted, no value is added and it is passed as is. Empty strings are allowed, but null or non-strings are not accepted. Example: customer-service. Not used as a trusted authentication identity.</p>
             * 
             * <strong>example:</strong>
             * <p>customer-service</p>
             */
            public Builder appScene(String appScene) {
                this.appScene = appScene;
                return this;
            }

            /**
             * <p>Required for each turn. GATEWAY or CLIENT, case-sensitive, no default. For GATEWAY, pass only the user message for the current turn. For CLIENT, pass paired user/assistant history and the user message for the current turn. Cannot be switched after the initial determination, otherwise a 409 error is returned. Must be placed in communication.historyOwner, not at the top level or in params.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>GATEWAY</p>
             */
            public Builder historyOwner(String historyOwner) {
                this.historyOwner = historyOwner;
                return this;
            }

            /**
             * <p>Required. Must be exactly the same as X-Request-Id. The format is [A-Za-z0-9._:-]{1,128}. The gw-ingress- prefix is not allowed. Example: chat-20261118-001. Used for correlation, not as an execution deduplication token.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>chat-20261118-001</p>
             */
            public Builder requestId(String requestId) {
                this.requestId = requestId;
                return this;
            }

            /**
             * <p>Required. The session ID created by the customer, matching [A-Za-z0-9._:-]{1,512}, such as conversation-001. Reused when continuing the conversation in the same session, keeping the same identity and historyOwner. No default value. It is different from the business user identifier, order number, or service instance ID.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>conversation-001</p>
             */
            public Builder sessionId(String sessionId) {
                this.sessionId = sessionId;
                return this;
            }

            /**
             * <p>Optional object. If omitted, the user identity remains anonymous. It does not become required simply because user mapping is configured. Explicit user values are validated against credential binding/delegation rules. Other fields are optional context.</p>
             */
            public Builder userInfo(UserInfo userInfo) {
                this.userInfo = userInfo;
                return this;
            }

            public Communication build() {
                return new Communication(this);
            } 

        } 

    }
    /**
     * 
     * {@link ChatRequest} extends {@link TeaModel}
     *
     * <p>ChatRequest</p>
     */
    public static class Messages extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("content")
        @com.aliyun.core.annotation.Validation(required = true)
        private Object content;

        @com.aliyun.core.annotation.NameInMap("role")
        @com.aliyun.core.annotation.Validation(required = true)
        private String role;

        private Messages(Builder builder) {
            this.content = builder.content;
            this.role = builder.role;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Messages create() {
            return builder().build();
        }

        /**
         * @return content
         */
        public Object getContent() {
            return this.content;
        }

        /**
         * @return role
         */
        public String getRole() {
            return this.role;
        }

        public static final class Builder {
            private Object content; 
            private String role; 

            private Builder() {
            } 

            private Builder(Messages model) {
                this.content = model.content;
                this.role = model.role;
            } 

            /**
             * <p>Required. For text, you can directly pass a string, or use a content block with type=text and fill in text. When image input is enabled, use a content block with type=image_url and fill in imageUrl. Image references can be non-empty strings or objects containing only url, with the value being an HTTPS image URL accessible by the service or a complete Base64 Data URL. Compatible with type=image and the identically named image field. For each block, fill in only the type and the corresponding content field. assistant history only accepts text. If you have confirmed that the agent in use has file input enabled, provide the file URL according to the integration conventions of that agent. For image examples, see Appendix A.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>Hello, please introduce today&quot;s tech news</p>
             */
            public Builder content(Object content) {
                this.content = content;
                return this;
            }

            /**
             * <p>Required. Only user or assistant, case-sensitive. Both hosting modes end with the user message for the current turn. system, tool, unknown roles, or two consecutive user messages are not accepted. assistant can only be text history.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>user</p>
             */
            public Builder role(String role) {
                this.role = role;
                return this;
            }

            public Messages build() {
                return new Messages(this);
            } 

        } 

    }
    /**
     * 
     * {@link ChatRequest} extends {@link TeaModel}
     *
     * <p>ChatRequest</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("messages")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<Messages> messages;

        private Data(Builder builder) {
            this.messages = builder.messages;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return messages
         */
        public java.util.List<Messages> getMessages() {
            return this.messages;
        }

        public static final class Builder {
            private java.util.List<Messages> messages; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.messages = model.messages;
            } 

            /**
             * <p>Required non-empty array. For GATEWAY, exactly one user message for the current turn per round. For CLIENT, zero to multiple complete pairs of user/assistant history, followed by the user message for the current turn. The number of history messages is limited by the tenant policy. Each message can only have role and content.</p>
             * <p>This parameter is required.</p>
             */
            public Builder messages(java.util.List<Messages> messages) {
                this.messages = messages;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
    /**
     * 
     * {@link ChatRequest} extends {@link TeaModel}
     *
     * <p>ChatRequest</p>
     */
    public static class Params extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("debug")
        private Object debug;

        @com.aliyun.core.annotation.NameInMap("deepthink")
        private String deepthink;

        @com.aliyun.core.annotation.NameInMap("directAgent")
        private String directAgent;

        @com.aliyun.core.annotation.NameInMap("enableTextImageMixed")
        private Boolean enableTextImageMixed;

        @com.aliyun.core.annotation.NameInMap("maxTokens")
        private Integer maxTokens;

        @com.aliyun.core.annotation.NameInMap("outputAudio")
        private Boolean outputAudio;

        @com.aliyun.core.annotation.NameInMap("responseStreaming")
        private Boolean responseStreaming;

        @com.aliyun.core.annotation.NameInMap("temperature")
        private Float temperature;

        @com.aliyun.core.annotation.NameInMap("topP")
        private Float topP;

        private Params(Builder builder) {
            this.debug = builder.debug;
            this.deepthink = builder.deepthink;
            this.directAgent = builder.directAgent;
            this.enableTextImageMixed = builder.enableTextImageMixed;
            this.maxTokens = builder.maxTokens;
            this.outputAudio = builder.outputAudio;
            this.responseStreaming = builder.responseStreaming;
            this.temperature = builder.temperature;
            this.topP = builder.topP;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Params create() {
            return builder().build();
        }

        /**
         * @return debug
         */
        public Object getDebug() {
            return this.debug;
        }

        /**
         * @return deepthink
         */
        public String getDeepthink() {
            return this.deepthink;
        }

        /**
         * @return directAgent
         */
        public String getDirectAgent() {
            return this.directAgent;
        }

        /**
         * @return enableTextImageMixed
         */
        public Boolean getEnableTextImageMixed() {
            return this.enableTextImageMixed;
        }

        /**
         * @return maxTokens
         */
        public Integer getMaxTokens() {
            return this.maxTokens;
        }

        /**
         * @return outputAudio
         */
        public Boolean getOutputAudio() {
            return this.outputAudio;
        }

        /**
         * @return responseStreaming
         */
        public Boolean getResponseStreaming() {
            return this.responseStreaming;
        }

        /**
         * @return temperature
         */
        public Float getTemperature() {
            return this.temperature;
        }

        /**
         * @return topP
         */
        public Float getTopP() {
            return this.topP;
        }

        public static final class Builder {
            private Object debug; 
            private String deepthink; 
            private String directAgent; 
            private Boolean enableTextImageMixed; 
            private Integer maxTokens; 
            private Boolean outputAudio; 
            private Boolean responseStreaming; 
            private Float temperature; 
            private Float topP; 

            private Builder() {
            } 

            private Builder(Params model) {
                this.debug = model.debug;
                this.deepthink = model.deepthink;
                this.directAgent = model.directAgent;
                this.enableTextImageMixed = model.enableTextImageMixed;
                this.maxTokens = model.maxTokens;
                this.outputAudio = model.outputAudio;
                this.responseStreaming = model.responseStreaming;
                this.temperature = model.temperature;
                this.topP = model.topP;
            } 

            /**
             * <p>Optional. Use the exact string debug_level=DEBUG1 to request joint debugging and diagnostics. When public diagnostic results are generated, they can be read in data.debug. Fields are allowed to be missing.</p>
             * 
             * <strong>example:</strong>
             * <p>debug_level=DEBUG1</p>
             */
            public Builder debug(Object debug) {
                this.debug = debug;
                return this;
            }

            /**
             * <p>Optional string. The exact string true requests deep thinking, while the string false or omission uses normal routing. The JSON boolean value true does not enable deep thinking in the hub. Deep thinking also requires the corresponding capability to be enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder deepthink(String deepthink) {
                this.deepthink = deepthink;
                return this;
            }

            /**
             * <p>Optional string. Selects the agent to use for the current turn, which must be an exact match for the authorization scope. Cannot be null, empty, or contain leading or trailing whitespace characters. Returns 403 DIRECT_AGENT_FORBIDDEN if lacking authorization. Medical Q&amp;A with authorization uses med_qa, and learning Q&amp;A uses study_qa. If omitted, the service default processing method is used.</p>
             * 
             * <strong>example:</strong>
             * <p>med_qa</p>
             */
            public Builder directAgent(String directAgent) {
                this.directAgent = directAgent;
                return this;
            }

            /**
             * <p>Optional boolean value. Controls text-image mixed layout output when enabled by the selected agent. The gateway retains and passes it down. Default behavior and supported card types are subject to the agent contract, and no unified default is assumed. Public messages and cards are still parsed according to mimeType/metaData.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enableTextImageMixed(Boolean enableTextImageMixed) {
                this.enableTextImageMixed = enableTextImageMixed;
                return this;
            }

            /**
             * <p>Optional. Support, range, default, and combination constraints are determined by the selected agent. The gateway does not fabricate a unified default.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder maxTokens(Integer maxTokens) {
                this.maxTokens = maxTokens;
                return this;
            }

            /**
             * <p>Optional JSON boolean value. true requests the gateway to read the business response aloud, requiring HTTP audio resources to be enabled and the response to contain readable text. false or omission does not request additional speech. JSON responses may contain audioFrames, and SSE may have separate audio events.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder outputAudio(Boolean outputAudio) {
                this.outputAudio = outputAudio;
                return this;
            }

            /**
             * <p>Optional JSON boolean value. false returns a single complete JSON, and true returns SSE. If omitted, SSE is used if the actual back-to-origin Accept contains text/event-stream or X-DashScope-SSE is enable; otherwise, JSON is used. Strings, numbers, and null are all invalid. It is recommended to pass the value explicitly.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder responseStreaming(Boolean responseStreaming) {
                this.responseStreaming = responseStreaming;
                return this;
            }

            /**
             * <p>Optional. Support, range, default, and combination constraints are determined by the selected agent. The gateway does not fabricate a unified default.</p>
             * 
             * <strong>example:</strong>
             * <p>0.7</p>
             */
            public Builder temperature(Float temperature) {
                this.temperature = temperature;
                return this;
            }

            /**
             * <p>Optional. Support, range, default, and combination constraints are determined by the selected agent. The gateway does not fabricate a unified default.</p>
             * 
             * <strong>example:</strong>
             * <p>0.8</p>
             */
            public Builder topP(Float topP) {
                this.topP = topP;
                return this;
            }

            public Params build() {
                return new Params(this);
            } 

        } 

    }
}
