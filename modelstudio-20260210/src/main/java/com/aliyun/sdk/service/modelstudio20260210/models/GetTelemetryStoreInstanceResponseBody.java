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
 * {@link GetTelemetryStoreInstanceResponseBody} extends {@link TeaModel}
 *
 * <p>GetTelemetryStoreInstanceResponseBody</p>
 */
public class GetTelemetryStoreInstanceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("errorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("success")
    private Boolean success;

    private GetTelemetryStoreInstanceResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.errorMessage = builder.errorMessage;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetTelemetryStoreInstanceResponseBody create() {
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
    public Data getData() {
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
        private Data data; 
        private String errorMessage; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetTelemetryStoreInstanceResponseBody model) {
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
         * <p>The underlying Simple Log Service and observability storage instance status.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The business error message. This parameter is usually empty or not returned when the request is successful. The language of the message is determined by the <code>locale</code> parameter.</p>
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
         * <p>Indicates whether the request was processed successfully. Valid values: <code>true</code> for success and <code>false</code> for failure.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetTelemetryStoreInstanceResponseBody build() {
            return new GetTelemetryStoreInstanceResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetTelemetryStoreInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>GetTelemetryStoreInstanceResponseBody</p>
     */
    public static class InstanceInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("instanceId")
        private String instanceId;

        private InstanceInfo(Builder builder) {
            this.instanceId = builder.instanceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InstanceInfo create() {
            return builder().build();
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        public static final class Builder {
            private String instanceId; 

            private Builder() {
            } 

            private Builder(InstanceInfo model) {
                this.instanceId = model.instanceId;
            } 

            /**
             * <p>The storage instance ID. In Simple Log Service scenarios, the format is <code>project/logstore</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>example-project/bailian-model-audit-log</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            public InstanceInfo build() {
                return new InstanceInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetTelemetryStoreInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>GetTelemetryStoreInstanceResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("instanceInfo")
        private InstanceInfo instanceInfo;

        @com.aliyun.core.annotation.NameInMap("instanceStatus")
        private String instanceStatus;

        @com.aliyun.core.annotation.NameInMap("serviceOpenStatus")
        private Boolean serviceOpenStatus;

        private Data(Builder builder) {
            this.instanceInfo = builder.instanceInfo;
            this.instanceStatus = builder.instanceStatus;
            this.serviceOpenStatus = builder.serviceOpenStatus;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return instanceInfo
         */
        public InstanceInfo getInstanceInfo() {
            return this.instanceInfo;
        }

        /**
         * @return instanceStatus
         */
        public String getInstanceStatus() {
            return this.instanceStatus;
        }

        /**
         * @return serviceOpenStatus
         */
        public Boolean getServiceOpenStatus() {
            return this.serviceOpenStatus;
        }

        public static final class Builder {
            private InstanceInfo instanceInfo; 
            private String instanceStatus; 
            private Boolean serviceOpenStatus; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.instanceInfo = model.instanceInfo;
                this.instanceStatus = model.instanceStatus;
                this.serviceOpenStatus = model.serviceOpenStatus;
            } 

            /**
             * <p>The storage instance information. This parameter may be empty if the instance is not ready.</p>
             */
            public Builder instanceInfo(InstanceInfo instanceInfo) {
                this.instanceInfo = instanceInfo;
                return this;
            }

            /**
             * <p>The storage instance status. Valid values: <code>NotExist</code> (no instance found), <code>NotReady</code> (the instance is in initialization or is temporarily unavailable for queries), and <code>Ready</code> (the instance is ready). This parameter may be empty if the underlying service is not activated.</p>
             * 
             * <strong>example:</strong>
             * <p>Ready</p>
             */
            public Builder instanceStatus(String instanceStatus) {
                this.instanceStatus = instanceStatus;
                return this;
            }

            /**
             * <p>Indicates whether Simple Log Service is activated. If the value is <code>false</code>, activate Simple Log Service first. This status does not indicate whether the log delivery switch for the workspace is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder serviceOpenStatus(Boolean serviceOpenStatus) {
                this.serviceOpenStatus = serviceOpenStatus;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
