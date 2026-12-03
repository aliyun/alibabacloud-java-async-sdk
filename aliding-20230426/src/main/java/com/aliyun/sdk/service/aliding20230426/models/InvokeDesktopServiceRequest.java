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
 * {@link InvokeDesktopServiceRequest} extends {@link RequestModel}
 *
 * <p>InvokeDesktopServiceRequest</p>
 */
public class InvokeDesktopServiceRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("serviceCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String serviceCode;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("Agent-Identity-Token")
    private String agentIdentityToken;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("Agent-Proof-Token")
    private String agentProofToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("accountId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String accountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("contentType")
    private String contentType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("headerJson")
    private String headerJson;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("host")
    private String host;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("method")
    private String method;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("paramJson")
    private String paramJson;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("path")
    private String path;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("sandboxId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sandboxId;

    private InvokeDesktopServiceRequest(Builder builder) {
        super(builder);
        this.serviceCode = builder.serviceCode;
        this.agentIdentityToken = builder.agentIdentityToken;
        this.agentProofToken = builder.agentProofToken;
        this.accountId = builder.accountId;
        this.contentType = builder.contentType;
        this.headerJson = builder.headerJson;
        this.host = builder.host;
        this.method = builder.method;
        this.paramJson = builder.paramJson;
        this.path = builder.path;
        this.sandboxId = builder.sandboxId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static InvokeDesktopServiceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return serviceCode
     */
    public String getServiceCode() {
        return this.serviceCode;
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
     * @return accountId
     */
    public String getAccountId() {
        return this.accountId;
    }

    /**
     * @return contentType
     */
    public String getContentType() {
        return this.contentType;
    }

    /**
     * @return headerJson
     */
    public String getHeaderJson() {
        return this.headerJson;
    }

    /**
     * @return host
     */
    public String getHost() {
        return this.host;
    }

    /**
     * @return method
     */
    public String getMethod() {
        return this.method;
    }

    /**
     * @return paramJson
     */
    public String getParamJson() {
        return this.paramJson;
    }

    /**
     * @return path
     */
    public String getPath() {
        return this.path;
    }

    /**
     * @return sandboxId
     */
    public String getSandboxId() {
        return this.sandboxId;
    }

    public static final class Builder extends Request.Builder<InvokeDesktopServiceRequest, Builder> {
        private String serviceCode; 
        private String agentIdentityToken; 
        private String agentProofToken; 
        private String accountId; 
        private String contentType; 
        private String headerJson; 
        private String host; 
        private String method; 
        private String paramJson; 
        private String path; 
        private String sandboxId; 

        private Builder() {
            super();
        } 

        private Builder(InvokeDesktopServiceRequest request) {
            super(request);
            this.serviceCode = request.serviceCode;
            this.agentIdentityToken = request.agentIdentityToken;
            this.agentProofToken = request.agentProofToken;
            this.accountId = request.accountId;
            this.contentType = request.contentType;
            this.headerJson = request.headerJson;
            this.host = request.host;
            this.method = request.method;
            this.paramJson = request.paramJson;
            this.path = request.path;
            this.sandboxId = request.sandboxId;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder serviceCode(String serviceCode) {
            this.putPathParameter("serviceCode", serviceCode);
            this.serviceCode = serviceCode;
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
         * <p>This parameter is required.</p>
         */
        public Builder accountId(String accountId) {
            this.putQueryParameter("accountId", accountId);
            this.accountId = accountId;
            return this;
        }

        /**
         * contentType.
         */
        public Builder contentType(String contentType) {
            this.putQueryParameter("contentType", contentType);
            this.contentType = contentType;
            return this;
        }

        /**
         * headerJson.
         */
        public Builder headerJson(String headerJson) {
            this.putQueryParameter("headerJson", headerJson);
            this.headerJson = headerJson;
            return this;
        }

        /**
         * host.
         */
        public Builder host(String host) {
            this.putQueryParameter("host", host);
            this.host = host;
            return this;
        }

        /**
         * method.
         */
        public Builder method(String method) {
            this.putQueryParameter("method", method);
            this.method = method;
            return this;
        }

        /**
         * paramJson.
         */
        public Builder paramJson(String paramJson) {
            this.putQueryParameter("paramJson", paramJson);
            this.paramJson = paramJson;
            return this;
        }

        /**
         * path.
         */
        public Builder path(String path) {
            this.putQueryParameter("path", path);
            this.path = path;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder sandboxId(String sandboxId) {
            this.putQueryParameter("sandboxId", sandboxId);
            this.sandboxId = sandboxId;
            return this;
        }

        @Override
        public InvokeDesktopServiceRequest build() {
            return new InvokeDesktopServiceRequest(this);
        } 

    } 

}
