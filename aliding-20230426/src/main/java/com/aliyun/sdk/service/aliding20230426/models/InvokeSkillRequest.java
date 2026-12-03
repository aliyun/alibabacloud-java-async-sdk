// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aliding20230426.models;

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
 * {@link InvokeSkillRequest} extends {@link RequestModel}
 *
 * <p>InvokeSkillRequest</p>
 */
public class InvokeSkillRequest extends Request {
    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("AccountContext")
    private AccountContext accountContext;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("Agent-Identity-Token")
    private String agentIdentityToken;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("Agent-Proof-Token")
    private String agentProofToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Params")
    private java.util.Map<String, ?> params;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SkillId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String skillId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Stream")
    private Boolean stream;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("sourceIdOfAssistantId")
    private String sourceIdOfAssistantId;

    private InvokeSkillRequest(Builder builder) {
        super(builder);
        this.accountContext = builder.accountContext;
        this.agentIdentityToken = builder.agentIdentityToken;
        this.agentProofToken = builder.agentProofToken;
        this.params = builder.params;
        this.skillId = builder.skillId;
        this.stream = builder.stream;
        this.sourceIdOfAssistantId = builder.sourceIdOfAssistantId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static InvokeSkillRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accountContext
     */
    public AccountContext getAccountContext() {
        return this.accountContext;
    }

    /**
     * @return agentIdentityToken
     */
    public String getAgentIdentityToken() {
        return this.agentIdentityToken;
    }

    /**
     * @return agentProofToken
     */
    public String getAgentProofToken() {
        return this.agentProofToken;
    }

    /**
     * @return params
     */
    public java.util.Map<String, ?> getParams() {
        return this.params;
    }

    /**
     * @return skillId
     */
    public String getSkillId() {
        return this.skillId;
    }

    /**
     * @return stream
     */
    public Boolean getStream() {
        return this.stream;
    }

    /**
     * @return sourceIdOfAssistantId
     */
    public String getSourceIdOfAssistantId() {
        return this.sourceIdOfAssistantId;
    }

    public static final class Builder extends Request.Builder<InvokeSkillRequest, Builder> {
        private AccountContext accountContext; 
        private String agentIdentityToken; 
        private String agentProofToken; 
        private java.util.Map<String, ?> params; 
        private String skillId; 
        private Boolean stream; 
        private String sourceIdOfAssistantId; 

        private Builder() {
            super();
        } 

        private Builder(InvokeSkillRequest request) {
            super(request);
            this.accountContext = request.accountContext;
            this.agentIdentityToken = request.agentIdentityToken;
            this.agentProofToken = request.agentProofToken;
            this.params = request.params;
            this.skillId = request.skillId;
            this.stream = request.stream;
            this.sourceIdOfAssistantId = request.sourceIdOfAssistantId;
        } 

        /**
         * AccountContext.
         */
        public Builder accountContext(AccountContext accountContext) {
            String accountContextShrink = shrink(accountContext, "AccountContext", "json");
            this.putHeaderParameter("AccountContext", accountContextShrink);
            this.accountContext = accountContext;
            return this;
        }

        /**
         * Agent-Identity-Token.
         */
        public Builder agentIdentityToken(String agentIdentityToken) {
            this.putHeaderParameter("Agent-Identity-Token", agentIdentityToken);
            this.agentIdentityToken = agentIdentityToken;
            return this;
        }

        /**
         * Agent-Proof-Token.
         */
        public Builder agentProofToken(String agentProofToken) {
            this.putHeaderParameter("Agent-Proof-Token", agentProofToken);
            this.agentProofToken = agentProofToken;
            return this;
        }

        /**
         * Params.
         */
        public Builder params(java.util.Map<String, ?> params) {
            String paramsShrink = shrink(params, "Params", "json");
            this.putBodyParameter("Params", paramsShrink);
            this.params = params;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder skillId(String skillId) {
            this.putBodyParameter("SkillId", skillId);
            this.skillId = skillId;
            return this;
        }

        /**
         * Stream.
         */
        public Builder stream(Boolean stream) {
            this.putBodyParameter("Stream", stream);
            this.stream = stream;
            return this;
        }

        /**
         * sourceIdOfAssistantId.
         */
        public Builder sourceIdOfAssistantId(String sourceIdOfAssistantId) {
            this.putBodyParameter("sourceIdOfAssistantId", sourceIdOfAssistantId);
            this.sourceIdOfAssistantId = sourceIdOfAssistantId;
            return this;
        }

        @Override
        public InvokeSkillRequest build() {
            return new InvokeSkillRequest(this);
        } 

    } 

    /**
     * 
     * {@link InvokeSkillRequest} extends {@link TeaModel}
     *
     * <p>InvokeSkillRequest</p>
     */
    public static class AccountContext extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("accountId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String accountId;

        @com.aliyun.core.annotation.NameInMap("alidingSsoTicket")
        private String alidingSsoTicket;

        @com.aliyun.core.annotation.NameInMap("ssoTicket")
        private String ssoTicket;

        private AccountContext(Builder builder) {
            this.accountId = builder.accountId;
            this.alidingSsoTicket = builder.alidingSsoTicket;
            this.ssoTicket = builder.ssoTicket;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AccountContext create() {
            return builder().build();
        }

        /**
         * @return accountId
         */
        public String getAccountId() {
            return this.accountId;
        }

        /**
         * @return alidingSsoTicket
         */
        public String getAlidingSsoTicket() {
            return this.alidingSsoTicket;
        }

        /**
         * @return ssoTicket
         */
        public String getSsoTicket() {
            return this.ssoTicket;
        }

        public static final class Builder {
            private String accountId; 
            private String alidingSsoTicket; 
            private String ssoTicket; 

            private Builder() {
            } 

            private Builder(AccountContext model) {
                this.accountId = model.accountId;
                this.alidingSsoTicket = model.alidingSsoTicket;
                this.ssoTicket = model.ssoTicket;
            } 

            /**
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>012345</p>
             */
            public Builder accountId(String accountId) {
                this.accountId = accountId;
                return this;
            }

            /**
             * alidingSsoTicket.
             */
            public Builder alidingSsoTicket(String alidingSsoTicket) {
                this.alidingSsoTicket = alidingSsoTicket;
                return this;
            }

            /**
             * ssoTicket.
             */
            public Builder ssoTicket(String ssoTicket) {
                this.ssoTicket = ssoTicket;
                return this;
            }

            public AccountContext build() {
                return new AccountContext(this);
            } 

        } 

    }
}
