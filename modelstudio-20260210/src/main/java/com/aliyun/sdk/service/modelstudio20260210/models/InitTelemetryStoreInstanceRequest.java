// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.modelstudio20260210.models;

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
 * {@link InitTelemetryStoreInstanceRequest} extends {@link RequestModel}
 *
 * <p>InitTelemetryStoreInstanceRequest</p>
 */
public class InitTelemetryStoreInstanceRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("locale")
    private String locale;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("serviceType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String serviceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    private InitTelemetryStoreInstanceRequest(Builder builder) {
        super(builder);
        this.locale = builder.locale;
        this.serviceType = builder.serviceType;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static InitTelemetryStoreInstanceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return locale
     */
    public String getLocale() {
        return this.locale;
    }

    /**
     * @return serviceType
     */
    public String getServiceType() {
        return this.serviceType;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder extends Request.Builder<InitTelemetryStoreInstanceRequest, Builder> {
        private String locale; 
        private String serviceType; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(InitTelemetryStoreInstanceRequest request) {
            super(request);
            this.locale = request.locale;
            this.serviceType = request.serviceType;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>The language used to return business error messages. Valid values: <code>zh-CN</code> for Chinese, and <code>en-US</code> for English. Default value: <code>en-US</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>zh-CN</p>
         */
        public Builder locale(String locale) {
            this.putQueryParameter("locale", locale);
            this.locale = locale;
            return this;
        }

        /**
         * <p>The log storage type to query or initialize. <code>ModelAuditLog</code> indicates model audit logs. <code>ModelInferenceLog</code> indicates model inference logs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ModelAuditLog</p>
         */
        public Builder serviceType(String serviceType) {
            this.putQueryParameter("serviceType", serviceType);
            this.serviceType = serviceType;
            return this;
        }

        /**
         * <p>The workspace ID, which is used for workspace authentication and call context. Model log storage instances are shared by the current account, service region, and log type, and are not independently created for each workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-xxxxxxxxxxxxxxxx</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putQueryParameter("workspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        @Override
        public InitTelemetryStoreInstanceRequest build() {
            return new InitTelemetryStoreInstanceRequest(this);
        } 

    } 

}
