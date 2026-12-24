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
 * {@link DisableTelemetryRequest} extends {@link RequestModel}
 *
 * <p>DisableTelemetryRequest</p>
 */
public class DisableTelemetryRequest extends Request {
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

    private DisableTelemetryRequest(Builder builder) {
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

    public static DisableTelemetryRequest create() {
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

    public static final class Builder extends Request.Builder<DisableTelemetryRequest, Builder> {
        private String locale; 
        private String resourceId; 
        private String resourceType; 
        private String telemetryType; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(DisableTelemetryRequest request) {
            super(request);
            this.locale = request.locale;
            this.resourceId = request.resourceId;
            this.resourceType = request.resourceType;
            this.telemetryType = request.telemetryType;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>The language used to return business error messages. <code>zh-CN</code>: Chinese. <code>en-US</code>: English. Default value: <code>en-US</code>.</p>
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
         * <p>The resource ID. Currently, only <code>all</code> is supported, which indicates all models in the target workspace.</p>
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
         * <p>The resource type. Currently, only <code>model</code> is supported, which indicates a model.</p>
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
         * <p>The telemetry type to disable. <code>AuditLog</code>: model audit logs. <code>InferenceLog</code>: model inference logs. You must disable inference logs before disabling audit logs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>InferenceLog</p>
         */
        public Builder telemetryType(String telemetryType) {
            this.putQueryParameter("telemetryType", telemetryType);
            this.telemetryType = telemetryType;
            return this;
        }

        /**
         * <p>The ID of the workspace for which to disable model log telemetry.</p>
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
        public DisableTelemetryRequest build() {
            return new DisableTelemetryRequest(this);
        } 

    } 

}
