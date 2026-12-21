// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.qwenb2bchat20261219.models;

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
        private String action; 
        private String edition; 
        private String operationId; 

        private Builder() {
            super();
        } 

        private Builder(ManageAgentEntitlementsRequest request) {
            super(request);
            this.action = request.action;
            this.edition = request.edition;
            this.operationId = request.operationId;
        } 

        /**
         * <p>The entitlement operation. Valid values: QUERY, UPGRADE, and DOWNGRADE.</p>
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
         * <p>The idempotency token. This parameter is required for upgrades and downgrades. Use the same value for retries of the same operation. The value must be 1 to 64 characters in length and can contain letters, digits, periods (.), underscores (_), and hyphens (-).</p>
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
