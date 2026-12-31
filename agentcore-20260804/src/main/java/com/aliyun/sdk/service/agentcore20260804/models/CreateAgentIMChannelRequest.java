// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentcore20260804.models;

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
 * {@link CreateAgentIMChannelRequest} extends {@link RequestModel}
 *
 * <p>CreateAgentIMChannelRequest</p>
 */
public class CreateAgentIMChannelRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("agentId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String agentId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    private CreateAgentIMChannelRequestBody body;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("clientToken")
    private String clientToken;

    private CreateAgentIMChannelRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
        this.agentId = builder.agentId;
        this.body = builder.body;
        this.clientToken = builder.clientToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateAgentIMChannelRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    /**
     * @return agentId
     */
    public String getAgentId() {
        return this.agentId;
    }

    /**
     * @return body
     */
    public CreateAgentIMChannelRequestBody getBody() {
        return this.body;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    public static final class Builder extends Request.Builder<CreateAgentIMChannelRequest, Builder> {
        private String workspaceId; 
        private String agentId; 
        private CreateAgentIMChannelRequestBody body; 
        private String clientToken; 

        private Builder() {
            super();
        } 

        private Builder(CreateAgentIMChannelRequest request) {
            super(request);
            this.workspaceId = request.workspaceId;
            this.agentId = request.agentId;
            this.body = request.body;
            this.clientToken = request.clientToken;
        } 

        /**
         * <p>The workspace ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-1</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putPathParameter("workspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        /**
         * <p>The agent ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>agent-1</p>
         */
        public Builder agentId(String agentId) {
            this.putPathParameter("agentId", agentId);
            this.agentId = agentId;
            return this;
        }

        /**
         * <p>The request body.</p>
         */
        public Builder body(CreateAgentIMChannelRequestBody body) {
            String bodyShrink = shrink(body, "body", "json");
            this.putBodyParameter("body", bodyShrink);
            this.body = body;
            return this;
        }

        /**
         * <p>The reserved idempotency token. The backend does not provide persistent idempotency guarantees in the current phase.</p>
         * 
         * <strong>example:</strong>
         * <p>client-token-1</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("clientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        @Override
        public CreateAgentIMChannelRequest build() {
            return new CreateAgentIMChannelRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateAgentIMChannelRequest} extends {@link TeaModel}
     *
     * <p>CreateAgentIMChannelRequest</p>
     */
    public static class ChannelConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("groupSession")
        private Boolean groupSession;

        @com.aliyun.core.annotation.NameInMap("showThinking")
        private Boolean showThinking;

        @com.aliyun.core.annotation.NameInMap("showToolCalls")
        private Boolean showToolCalls;

        private ChannelConfig(Builder builder) {
            this.groupSession = builder.groupSession;
            this.showThinking = builder.showThinking;
            this.showToolCalls = builder.showToolCalls;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ChannelConfig create() {
            return builder().build();
        }

        /**
         * @return groupSession
         */
        public Boolean getGroupSession() {
            return this.groupSession;
        }

        /**
         * @return showThinking
         */
        public Boolean getShowThinking() {
            return this.showThinking;
        }

        /**
         * @return showToolCalls
         */
        public Boolean getShowToolCalls() {
            return this.showToolCalls;
        }

        public static final class Builder {
            private Boolean groupSession; 
            private Boolean showThinking; 
            private Boolean showToolCalls; 

            private Builder() {
            } 

            private Builder(ChannelConfig model) {
                this.groupSession = model.groupSession;
                this.showThinking = model.showThinking;
                this.showToolCalls = model.showToolCalls;
            } 

            /**
             * <p>Specifies whether members in the same group chat share the session context. This feature is disabled by default.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder groupSession(Boolean groupSession) {
                this.groupSession = groupSession;
                return this;
            }

            /**
             * <p>Specifies whether to display the thinking process in IM messages. Default value: false.</p>
             */
            public Builder showThinking(Boolean showThinking) {
                this.showThinking = showThinking;
                return this;
            }

            /**
             * <p>Specifies whether to display the tool calling process in IM messages. Default value: false.</p>
             */
            public Builder showToolCalls(Boolean showToolCalls) {
                this.showToolCalls = showToolCalls;
                return this;
            }

            public ChannelConfig build() {
                return new ChannelConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateAgentIMChannelRequest} extends {@link TeaModel}
     *
     * <p>CreateAgentIMChannelRequest</p>
     */
    public static class CreateAgentIMChannelRequestBody extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("channelConfig")
        private ChannelConfig channelConfig;

        @com.aliyun.core.annotation.NameInMap("channelType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String channelType;

        @com.aliyun.core.annotation.NameInMap("credential")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.Map<String, String> credential;

        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("protocolType")
        private String protocolType;

        @com.aliyun.core.annotation.NameInMap("serviceEndpointId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String serviceEndpointId;

        private CreateAgentIMChannelRequestBody(Builder builder) {
            this.channelConfig = builder.channelConfig;
            this.channelType = builder.channelType;
            this.credential = builder.credential;
            this.enabled = builder.enabled;
            this.protocolType = builder.protocolType;
            this.serviceEndpointId = builder.serviceEndpointId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CreateAgentIMChannelRequestBody create() {
            return builder().build();
        }

        /**
         * @return channelConfig
         */
        public ChannelConfig getChannelConfig() {
            return this.channelConfig;
        }

        /**
         * @return channelType
         */
        public String getChannelType() {
            return this.channelType;
        }

        /**
         * @return credential
         */
        public java.util.Map<String, String> getCredential() {
            return this.credential;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return protocolType
         */
        public String getProtocolType() {
            return this.protocolType;
        }

        /**
         * @return serviceEndpointId
         */
        public String getServiceEndpointId() {
            return this.serviceEndpointId;
        }

        public static final class Builder {
            private ChannelConfig channelConfig; 
            private String channelType; 
            private java.util.Map<String, String> credential; 
            private Boolean enabled; 
            private String protocolType; 
            private String serviceEndpointId; 

            private Builder() {
            } 

            private Builder(CreateAgentIMChannelRequestBody model) {
                this.channelConfig = model.channelConfig;
                this.channelType = model.channelType;
                this.credential = model.credential;
                this.enabled = model.enabled;
                this.protocolType = model.protocolType;
                this.serviceEndpointId = model.serviceEndpointId;
            } 

            /**
             * <p>The channel behavior configuration.</p>
             */
            public Builder channelConfig(ChannelConfig channelConfig) {
                this.channelConfig = channelConfig;
                return this;
            }

            /**
             * <p>The IM channel type. Valid values: DINGTALK (DingTalk), FEISHU (Lark), and WECOM (WeCom).</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>DINGTALK</p>
             */
            public Builder channelType(String channelType) {
                this.channelType = channelType;
                return this;
            }

            /**
             * <p>The channel credentials. You must specify all required fields and ensure that the field values are non-empty strings. For DingTalk, use clientID and clientSecret. For Lark, use appId and appSecret. For WeCom, use botId and secret.</p>
             * <p>This parameter is required.</p>
             */
            public Builder credential(java.util.Map<String, String> credential) {
                this.credential = credential;
                return this;
            }

            /**
             * <p>Specifies whether to enable the IM channel. Default value: true.</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>Optional. For high-code agents, you can specify the protocol supported by the selected service endpoint. If you do not specify this parameter, the system automatically selects a protocol. If both protocols are supported, AG-UI is preferred.</p>
             * 
             * <strong>example:</strong>
             * <p>OPENAI_CHAT_COMPLETIONS</p>
             */
            public Builder protocolType(String protocolType) {
                this.protocolType = protocolType;
                return this;
            }

            /**
             * <p>The ID of the bound service endpoint. The endpoint must belong to the specified agent and its current version, be in the ready state, and have a public address.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>se-1</p>
             */
            public Builder serviceEndpointId(String serviceEndpointId) {
                this.serviceEndpointId = serviceEndpointId;
                return this;
            }

            public CreateAgentIMChannelRequestBody build() {
                return new CreateAgentIMChannelRequestBody(this);
            } 

        } 

    }
}
