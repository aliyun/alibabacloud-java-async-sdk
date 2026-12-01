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
 * {@link ManageAgentEntitlementsRequest} extends {@link RequestModel}
 *
 * <p>ManageAgentEntitlementsRequest</p>
 */
public class ManageAgentEntitlementsRequest extends Request {
    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("X-GW-Access")
    @com.aliyun.core.annotation.Validation(required = true)
    private String xGWAccess;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("X-GW-Nonce")
    @com.aliyun.core.annotation.Validation(required = true)
    private String xGWNonce;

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
    private String xRequestId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("action")
    @com.aliyun.core.annotation.Validation(required = true)
    private String action;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("edition")
    private String edition;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("operationId")
    @com.aliyun.core.annotation.Validation(maxLength = 64, minLength = 1)
    private String operationId;

    private ManageAgentEntitlementsRequest(Builder builder) {
        super(builder);
        this.xGWAccess = builder.xGWAccess;
        this.xGWNonce = builder.xGWNonce;
        this.xGWSignature = builder.xGWSignature;
        this.xGWTimestamp = builder.xGWTimestamp;
        this.xRequestId = builder.xRequestId;
        this.action = builder.action;
        this.edition = builder.edition;
        this.operationId = builder.operationId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ManageAgentEntitlementsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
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
     * @return action
     */
    public String getAction() {
        return this.action;
    }

    /**
     * @return edition
     */
    public String getEdition() {
        return this.edition;
    }

    /**
     * @return operationId
     */
    public String getOperationId() {
        return this.operationId;
    }

    public static final class Builder extends Request.Builder<ManageAgentEntitlementsRequest, Builder> {
        private String xGWAccess; 
        private String xGWNonce; 
        private String xGWSignature; 
        private String xGWTimestamp; 
        private String xRequestId; 
        private String action; 
        private String edition; 
        private String operationId; 

        private Builder() {
            super();
        } 

        private Builder(ManageAgentEntitlementsRequest request) {
            super(request);
            this.xGWAccess = request.xGWAccess;
            this.xGWNonce = request.xGWNonce;
            this.xGWSignature = request.xGWSignature;
            this.xGWTimestamp = request.xGWTimestamp;
            this.xRequestId = request.xRequestId;
            this.action = request.action;
            this.edition = request.edition;
            this.operationId = request.operationId;
        } 

        /**
         * <p>The required tenant AccessKey ID returned upon initial activation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>your-gateway-access-key</p>
         */
        public Builder xGWAccess(String xGWAccess) {
            this.putHeaderParameter("X-GW-Access", xGWAccess);
            this.xGWAccess = xGWAccess;
            return this;
        }

        /**
         * <p>The required random string for the current request, which is used for tenant signature calculation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cbe5a839-2a4e-4992-a621-10f1ba894cd8</p>
         */
        public Builder xGWNonce(String xGWNonce) {
            this.putHeaderParameter("X-GW-Nonce", xGWNonce);
            this.xGWNonce = xGWNonce;
            return this;
        }

        /**
         * <p>The required HMAC-SHA256 signature in lowercase hexadecimal, calculated by using the tenant AccessKey secret.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>&lt;64-character lowercase hexadecimal signature&gt;</p>
         */
        public Builder xGWSignature(String xGWSignature) {
            this.putHeaderParameter("X-GW-Signature", xGWSignature);
            this.xGWSignature = xGWSignature;
            return this;
        }

        /**
         * <p>The required current UNIX timestamp in milliseconds, which is used for tenant signature calculation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1800000000000</p>
         */
        public Builder xGWTimestamp(String xGWTimestamp) {
            this.putHeaderParameter("X-GW-Timestamp", xGWTimestamp);
            this.xGWTimestamp = xGWTimestamp;
            return this;
        }

        /**
         * <p>The optional request correlation ID. If omitted, it is generated by the management console.</p>
         * 
         * <strong>example:</strong>
         * <p>open-service-001</p>
         */
        public Builder xRequestId(String xRequestId) {
            this.putHeaderParameter("X-Request-Id", xRequestId);
            this.xRequestId = xRequestId;
            return this;
        }

        /**
         * <p>The entitlement operation. Valid values: <code>QUERY</code> for querying, <code>UPGRADE</code> for upgrading, and <code>DOWNGRADE</code> for downgrading.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>QUERY</p>
         */
        public Builder action(String action) {
            this.putBodyParameter("action", action);
            this.action = action;
            return this;
        }

        /**
         * <p>The target edition. This parameter is required for upgrades and downgrades.</p>
         * 
         * <strong>example:</strong>
         * <p>PROFESSIONAL</p>
         */
        public Builder edition(String edition) {
            this.putBodyParameter("edition", edition);
            this.edition = edition;
            return this;
        }

        /**
         * <p>The idempotency token. This parameter is required for upgrades and downgrades. Use the same value for retries of the same operation. The value must be 1 to 64 characters in length and can contain letters, digits, and the following special characters: <code>.</code>, <code>_</code>, and <code>-</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>entitlement-change-001</p>
         */
        public Builder operationId(String operationId) {
            this.putBodyParameter("operationId", operationId);
            this.operationId = operationId;
            return this;
        }

        @Override
        public ManageAgentEntitlementsRequest build() {
            return new ManageAgentEntitlementsRequest(this);
        } 

    } 

}
