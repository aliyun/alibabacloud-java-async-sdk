// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.qwenb2bchat20261218.models;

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
         * <p>权益操作。QUERY 查询，UPGRADE 升级，DOWNGRADE 降级。</p>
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
         * <p>目标版本。升级和降级时必填。</p>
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
         * <p>幂等标识。升降级时必填。同一操作重试沿用原值，格式为 1 至 64 位字母、数字或 ._-。</p>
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
