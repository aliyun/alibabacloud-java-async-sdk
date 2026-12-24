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
 * {@link EnableTelemetryRequest} extends {@link RequestModel}
 *
 * <p>EnableTelemetryRequest</p>
 */
public class EnableTelemetryRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("locale")
    private String locale;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("resourceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String resourceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("resourceType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String resourceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("telemetryType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String telemetryType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    private EnableTelemetryRequest(Builder builder) {
        super(builder);
        this.locale = builder.locale;
        this.resourceId = builder.resourceId;
        this.resourceType = builder.resourceType;
        this.telemetryType = builder.telemetryType;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static EnableTelemetryRequest create() {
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
     * @return resourceId
     */
    public String getResourceId() {
        return this.resourceId;
    }

    /**
     * @return resourceType
     */
    public String getResourceType() {
        return this.resourceType;
    }

    /**
     * @return telemetryType
     */
    public String getTelemetryType() {
        return this.telemetryType;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder extends Request.Builder<EnableTelemetryRequest, Builder> {
        private String locale; 
        private String resourceId; 
        private String resourceType; 
        private String telemetryType; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(EnableTelemetryRequest request) {
            super(request);
            this.locale = request.locale;
            this.resourceId = request.resourceId;
            this.resourceType = request.resourceType;
            this.telemetryType = request.telemetryType;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>The language of the returned business error messages. Valid values: <code>zh-CN</code> (Chinese) and <code>en-US</code> (English). Default value: <code>en-US</code>.</p>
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
         * <p>The resource ID. Only <code>all</code> is supported, which indicates all models in the target workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>all</p>
         */
        public Builder resourceId(String resourceId) {
            this.putQueryParameter("resourceId", resourceId);
            this.resourceId = resourceId;
            return this;
        }

        /**
         * <p>The resource type. Only <code>model</code> is supported, which indicates a model.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>model</p>
         */
        public Builder resourceType(String resourceType) {
            this.putQueryParameter("resourceType", resourceType);
            this.resourceType = resourceType;
            return this;
        }

        /**
         * <p>The telemetry type. Valid values: <code>AuditLog</code> for model audit logs, and <code>InferenceLog</code> for model inference logs. You must enable audit logs before enabling inference logs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>AuditLog</p>
         */
        public Builder telemetryType(String telemetryType) {
            this.putQueryParameter("telemetryType", telemetryType);
            this.telemetryType = telemetryType;
            return this;
        }

        /**
         * <p>The ID of the workspace for which you want to enable model log telemetry.</p>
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
        public EnableTelemetryRequest build() {
            return new EnableTelemetryRequest(this);
        } 

    } 

}
