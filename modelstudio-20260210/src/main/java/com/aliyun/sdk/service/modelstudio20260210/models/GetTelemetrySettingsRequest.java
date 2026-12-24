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
 * {@link GetTelemetrySettingsRequest} extends {@link RequestModel}
 *
 * <p>GetTelemetrySettingsRequest</p>
 */
public class GetTelemetrySettingsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("locale")
    private String locale;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("resourceIds")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> resourceIds;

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

    private GetTelemetrySettingsRequest(Builder builder) {
        super(builder);
        this.locale = builder.locale;
        this.resourceIds = builder.resourceIds;
        this.resourceType = builder.resourceType;
        this.telemetryType = builder.telemetryType;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetTelemetrySettingsRequest create() {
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
     * @return resourceIds
     */
    public java.util.List<String> getResourceIds() {
        return this.resourceIds;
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

    public static final class Builder extends Request.Builder<GetTelemetrySettingsRequest, Builder> {
        private String locale; 
        private java.util.List<String> resourceIds; 
        private String resourceType; 
        private String telemetryType; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(GetTelemetrySettingsRequest request) {
            super(request);
            this.locale = request.locale;
            this.resourceIds = request.resourceIds;
            this.resourceType = request.resourceType;
            this.telemetryType = request.telemetryType;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>The language used for returning business error messages. Valid values:</p>
         * <ul>
         * <li><code>zh-CN</code>: Chinese.</li>
         * <li><code>en-US</code>: English.
         * Default value: <code>en-US</code>.</li>
         * </ul>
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
         * <p>The array of resource IDs to query. Currently, only the JSON array <code>[&quot;all&quot;]</code> is supported. The array length is fixed to 1, which indicates all models. Pass the value as an array without wrapping it in extra JSON string quotes.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;all&quot;]</p>
         */
        public Builder resourceIds(java.util.List<String> resourceIds) {
            String resourceIdsShrink = shrink(resourceIds, "resourceIds", "json");
            this.putQueryParameter("resourceIds", resourceIdsShrink);
            this.resourceIds = resourceIds;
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
         * <p>The observability type to query. Valid values:</p>
         * <ul>
         * <li><code>AuditLog</code>: model audit logs.</li>
         * <li><code>InferenceLog</code>: model inference logs.</li>
         * </ul>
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
         * <p>The workspace ID used for authentication and determining the query scope. A sub-workspace queries only its own configurations. A main workspace may query configurations of multiple workspaces under the account. Refer to the workspaceId in the returned records.</p>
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
        public GetTelemetrySettingsRequest build() {
            return new GetTelemetrySettingsRequest(this);
        } 

    } 

}
