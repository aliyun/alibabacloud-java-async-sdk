// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.winnexo20260512.models;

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
 * {@link RunSessionScanTaskRequest} extends {@link RequestModel}
 *
 * <p>RunSessionScanTaskRequest</p>
 */
public class RunSessionScanTaskRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("appToken")
    private String appToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("confirmScopeChange")
    private Boolean confirmScopeChange;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("definitionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String definitionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("opsUserCode")
    private String opsUserCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("opsUserId")
    private String opsUserId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("requestKey")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tenantId")
    private String tenantId;

    private RunSessionScanTaskRequest(Builder builder) {
        super(builder);
        this.appToken = builder.appToken;
        this.confirmScopeChange = builder.confirmScopeChange;
        this.definitionId = builder.definitionId;
        this.opsUserCode = builder.opsUserCode;
        this.opsUserId = builder.opsUserId;
        this.requestKey = builder.requestKey;
        this.tenantId = builder.tenantId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RunSessionScanTaskRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appToken
     */
    public String getAppToken() {
        return this.appToken;
    }

    /**
     * @return confirmScopeChange
     */
    public Boolean getConfirmScopeChange() {
        return this.confirmScopeChange;
    }

    /**
     * @return definitionId
     */
    public String getDefinitionId() {
        return this.definitionId;
    }

    /**
     * @return opsUserCode
     */
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    /**
     * @return opsUserId
     */
    public String getOpsUserId() {
        return this.opsUserId;
    }

    /**
     * @return requestKey
     */
    public String getRequestKey() {
        return this.requestKey;
    }

    /**
     * @return tenantId
     */
    public String getTenantId() {
        return this.tenantId;
    }

    public static final class Builder extends Request.Builder<RunSessionScanTaskRequest, Builder> {
        private String appToken; 
        private Boolean confirmScopeChange; 
        private String definitionId; 
        private String opsUserCode; 
        private String opsUserId; 
        private String requestKey; 
        private String tenantId; 

        private Builder() {
            super();
        } 

        private Builder(RunSessionScanTaskRequest request) {
            super(request);
            this.appToken = request.appToken;
            this.confirmScopeChange = request.confirmScopeChange;
            this.definitionId = request.definitionId;
            this.opsUserCode = request.opsUserCode;
            this.opsUserId = request.opsUserId;
            this.requestKey = request.requestKey;
            this.tenantId = request.tenantId;
        } 

        /**
         * <p>The platform application token issued by the console. If specified, the scan is executed as the user specified by opsUserId or opsUserCode.</p>
         * 
         * <strong>example:</strong>
         * <p>wn_app_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
         */
        public Builder appToken(String appToken) {
            this.putQueryParameter("appToken", appToken);
            this.appToken = appToken;
            return this;
        }

        /**
         * <p>Specifies whether to confirm the upgrade of the data extraction scope for historical scans. Default value: false. The upgrade takes effect only after confirmation.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder confirmScopeChange(Boolean confirmScopeChange) {
            this.putBodyParameter("confirmScopeChange", confirmScopeChange);
            this.confirmScopeChange = confirmScopeChange;
            return this;
        }

        /**
         * <p>The task definition ID, which is returned by the create or list task operation. The value must be a positive integer in string format.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        public Builder definitionId(String definitionId) {
            this.putBodyParameter("definitionId", definitionId);
            this.definitionId = definitionId;
            return this;
        }

        /**
         * <p>The proxy user identifier value, which corresponds to the identifier configured in the application credential, such as winnexo_uid, source_uid, or user attribute code. You must specify either this parameter or opsUserId. If both are specified, opsUserId takes precedence.</p>
         * 
         * <strong>example:</strong>
         * <p>alice</p>
         */
        public Builder opsUserCode(String opsUserCode) {
            this.putQueryParameter("opsUserCode", opsUserCode);
            this.opsUserCode = opsUserCode;
            return this;
        }

        /**
         * <p>The proxy user identifier value, which corresponds to the identifier configured in the application credential, such as winnexo_uid, source_uid, or user attribute code. You must specify either this parameter or opsUserCode. If both are specified, opsUserId takes precedence.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        public Builder opsUserId(String opsUserId) {
            this.putQueryParameter("opsUserId", opsUserId);
            this.opsUserId = opsUserId;
            return this;
        }

        /**
         * <p>The idempotency key for the submission. The value must be 1 to 128 characters in length. Use the original value for retries and a new value for new operations.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>b67af4b4-23e9-4384-8bb1-1199fd2b67c4</p>
         */
        public Builder requestKey(String requestKey) {
            this.putBodyParameter("requestKey", requestKey);
            this.requestKey = requestKey;
            return this;
        }

        /**
         * <p>The tenant ID. This is a common parameter. If not specified, the default tenant of the caller is used.</p>
         * 
         * <strong>example:</strong>
         * <p>10000</p>
         */
        public Builder tenantId(String tenantId) {
            this.putQueryParameter("tenantId", tenantId);
            this.tenantId = tenantId;
            return this;
        }

        @Override
        public RunSessionScanTaskRequest build() {
            return new RunSessionScanTaskRequest(this);
        } 

    } 

}
