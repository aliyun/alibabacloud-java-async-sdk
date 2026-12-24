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
 * {@link GetTelemetrySettingsResponseBody} extends {@link TeaModel}
 *
 * <p>GetTelemetrySettingsResponseBody</p>
 */
public class GetTelemetrySettingsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("errorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("success")
    private Boolean success;

    private GetTelemetrySettingsResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.errorMessage = builder.errorMessage;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetTelemetrySettingsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public java.util.List<Data> getData() {
        return this.data;
    }

    /**
     * @return errorMessage
     */
    public String getErrorMessage() {
        return this.errorMessage;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private java.util.List<Data> data; 
        private String errorMessage; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetTelemetrySettingsResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.errorMessage = model.errorMessage;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The business error code. This parameter is usually empty or not returned when the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>Telemetry.InvalidParams</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The array of observability configuration records that meet the conditions. An empty array is returned if no matching configuration is found. Records with a disabled status are not automatically appended.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The business error message. This parameter is usually empty or not returned when the request is successful. The language is determined by the locale parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>Invalid request parameters</p>
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /**
         * <p>The request ID, which is used to locate and troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>01A1F397-6D12-12CF-9575-FF4383C5EA11</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. Valid values:</p>
         * <ul>
         * <li><code>true</code>: The request is successful.</li>
         * <li><code>false</code>: The request fails.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetTelemetrySettingsResponseBody build() {
            return new GetTelemetrySettingsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetTelemetrySettingsResponseBody} extends {@link TeaModel}
     *
     * <p>GetTelemetrySettingsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("resourceId")
        private String resourceId;

        @com.aliyun.core.annotation.NameInMap("resourceType")
        private String resourceType;

        @com.aliyun.core.annotation.NameInMap("telemetryStatus")
        private String telemetryStatus;

        @com.aliyun.core.annotation.NameInMap("telemetryType")
        private String telemetryType;

        @com.aliyun.core.annotation.NameInMap("workspaceId")
        private String workspaceId;

        private Data(Builder builder) {
            this.resourceId = builder.resourceId;
            this.resourceType = builder.resourceType;
            this.telemetryStatus = builder.telemetryStatus;
            this.telemetryType = builder.telemetryType;
            this.workspaceId = builder.workspaceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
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
         * @return telemetryStatus
         */
        public String getTelemetryStatus() {
            return this.telemetryStatus;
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

        public static final class Builder {
            private String resourceId; 
            private String resourceType; 
            private String telemetryStatus; 
            private String telemetryType; 
            private String workspaceId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.resourceId = model.resourceId;
                this.resourceType = model.resourceType;
                this.telemetryStatus = model.telemetryStatus;
                this.telemetryType = model.telemetryType;
                this.workspaceId = model.workspaceId;
            } 

            /**
             * <p>The resource ID of the observability configuration. The current value is <code>all</code>, which indicates all models.</p>
             * 
             * <strong>example:</strong>
             * <p>all</p>
             */
            public Builder resourceId(String resourceId) {
                this.resourceId = resourceId;
                return this;
            }

            /**
             * <p>The resource type of the observability configuration. The value is <code>model</code> for model scenarios.</p>
             * 
             * <strong>example:</strong>
             * <p>model</p>
             */
            public Builder resourceType(String resourceType) {
                this.resourceType = resourceType;
                return this;
            }

            /**
             * <p>The status of the observability configuration. The value is in lowercase. Valid values:</p>
             * <ul>
             * <li><code>enable</code>: enabled.</li>
             * <li><code>disable</code>: disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>enable</p>
             */
            public Builder telemetryStatus(String telemetryStatus) {
                this.telemetryStatus = telemetryStatus;
                return this;
            }

            /**
             * <p>The type of the observability configuration. Valid values:</p>
             * <ul>
             * <li><code>AuditLog</code>: model audit logs.</li>
             * <li><code>InferenceLog</code>: model inference logs.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>AuditLog</p>
             */
            public Builder telemetryType(String telemetryType) {
                this.telemetryType = telemetryType;
                return this;
            }

            /**
             * <p>The ID of the workspace to which the observability configuration belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>ws-xxxxxxxxxxxxxxxx</p>
             */
            public Builder workspaceId(String workspaceId) {
                this.workspaceId = workspaceId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
