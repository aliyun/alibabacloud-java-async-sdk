// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.foasconsole20211028.models;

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
 * {@link GetFlinkAiServiceResponseBody} extends {@link TeaModel}
 *
 * <p>GetFlinkAiServiceResponseBody</p>
 */
public class GetFlinkAiServiceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("FlinkAiServiceDTO")
    private FlinkAiServiceDTO flinkAiServiceDTO;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private GetFlinkAiServiceResponseBody(Builder builder) {
        this.flinkAiServiceDTO = builder.flinkAiServiceDTO;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetFlinkAiServiceResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return flinkAiServiceDTO
     */
    public FlinkAiServiceDTO getFlinkAiServiceDTO() {
        return this.flinkAiServiceDTO;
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
        private FlinkAiServiceDTO flinkAiServiceDTO; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetFlinkAiServiceResponseBody model) {
            this.flinkAiServiceDTO = model.flinkAiServiceDTO;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The data transfer object for the Flink AI service.</p>
         */
        public Builder flinkAiServiceDTO(FlinkAiServiceDTO flinkAiServiceDTO) {
            this.flinkAiServiceDTO = flinkAiServiceDTO;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>B21DC47E-8928-199A-9F32-36D45E4693B4</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetFlinkAiServiceResponseBody build() {
            return new GetFlinkAiServiceResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetFlinkAiServiceResponseBody} extends {@link TeaModel}
     *
     * <p>GetFlinkAiServiceResponseBody</p>
     */
    public static class FlinkAiServiceDTO extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BillingMode")
        private String billingMode;

        @com.aliyun.core.annotation.NameInMap("DeletionProtection")
        private Boolean deletionProtection;

        @com.aliyun.core.annotation.NameInMap("FlinkAiInstanceStatus")
        private String flinkAiInstanceStatus;

        @com.aliyun.core.annotation.NameInMap("MainInstanceId")
        private String mainInstanceId;

        @com.aliyun.core.annotation.NameInMap("Region")
        private String region;

        @com.aliyun.core.annotation.NameInMap("ResourceCreateTime")
        private Long resourceCreateTime;

        private FlinkAiServiceDTO(Builder builder) {
            this.billingMode = builder.billingMode;
            this.deletionProtection = builder.deletionProtection;
            this.flinkAiInstanceStatus = builder.flinkAiInstanceStatus;
            this.mainInstanceId = builder.mainInstanceId;
            this.region = builder.region;
            this.resourceCreateTime = builder.resourceCreateTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FlinkAiServiceDTO create() {
            return builder().build();
        }

        /**
         * @return billingMode
         */
        public String getBillingMode() {
            return this.billingMode;
        }

        /**
         * @return deletionProtection
         */
        public Boolean getDeletionProtection() {
            return this.deletionProtection;
        }

        /**
         * @return flinkAiInstanceStatus
         */
        public String getFlinkAiInstanceStatus() {
            return this.flinkAiInstanceStatus;
        }

        /**
         * @return mainInstanceId
         */
        public String getMainInstanceId() {
            return this.mainInstanceId;
        }

        /**
         * @return region
         */
        public String getRegion() {
            return this.region;
        }

        /**
         * @return resourceCreateTime
         */
        public Long getResourceCreateTime() {
            return this.resourceCreateTime;
        }

        public static final class Builder {
            private String billingMode; 
            private Boolean deletionProtection; 
            private String flinkAiInstanceStatus; 
            private String mainInstanceId; 
            private String region; 
            private Long resourceCreateTime; 

            private Builder() {
            } 

            private Builder(FlinkAiServiceDTO model) {
                this.billingMode = model.billingMode;
                this.deletionProtection = model.deletionProtection;
                this.flinkAiInstanceStatus = model.flinkAiInstanceStatus;
                this.mainInstanceId = model.mainInstanceId;
                this.region = model.region;
                this.resourceCreateTime = model.resourceCreateTime;
            } 

            /**
             * <p>The billing method. Valid values:</p>
             * <ul>
             * <li><p>POSTPAID: Pay-as-you-go by token.</p>
             * </li>
             * <li><p>POSTPAID_CREDIT: Pay-as-you-go by credit.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>POSTPAID_CREDIT</p>
             */
            public Builder billingMode(String billingMode) {
                this.billingMode = billingMode;
                return this;
            }

            /**
             * <p>Indicates whether release protection is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder deletionProtection(Boolean deletionProtection) {
                this.deletionProtection = deletionProtection;
                return this;
            }

            /**
             * <p>The status of the Flink AI instance. Valid values:</p>
             * <ul>
             * <li>CLOSED: Closed or not activated.</li>
             * <li>WAITING: Waiting (waiting for activation after successful payment).</li>
             * <li>OPENING: Activating.</li>
             * <li>RUNNING: Activated.</li>
             * <li>CLOSING: Closing.</li>
             * <li>DISABLE: Overdue payment.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>CLOSED</p>
             */
            public Builder flinkAiInstanceStatus(String flinkAiInstanceStatus) {
                this.flinkAiInstanceStatus = flinkAiInstanceStatus;
                return this;
            }

            /**
             * <p>The instance ID of the AI service order.</p>
             * 
             * <strong>example:</strong>
             * <p>sc_flinkaifuncpost_public_cn-o3s4xabcdef</p>
             */
            public Builder mainInstanceId(String mainInstanceId) {
                this.mainInstanceId = mainInstanceId;
                return this;
            }

            /**
             * <p>The region ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder region(String region) {
                this.region = region;
                return this;
            }

            /**
             * <p>The activation time of the AI service, in timestamp format (milliseconds).</p>
             * 
             * <strong>example:</strong>
             * <p>1786934292</p>
             */
            public Builder resourceCreateTime(Long resourceCreateTime) {
                this.resourceCreateTime = resourceCreateTime;
                return this;
            }

            public FlinkAiServiceDTO build() {
                return new FlinkAiServiceDTO(this);
            } 

        } 

    }
}
