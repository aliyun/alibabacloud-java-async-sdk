// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.quotas20200510.models;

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
 * {@link GetQuotaApplicationProgressInfoResponseBody} extends {@link TeaModel}
 *
 * <p>GetQuotaApplicationProgressInfoResponseBody</p>
 */
public class GetQuotaApplicationProgressInfoResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DynamicCode")
    private String dynamicCode;

    @com.aliyun.core.annotation.NameInMap("DynamicMessage")
    private String dynamicMessage;

    @com.aliyun.core.annotation.NameInMap("ErrorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("ErrorMsg")
    private String errorMsg;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("Module")
    private Module module;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private GetQuotaApplicationProgressInfoResponseBody(Builder builder) {
        this.dynamicCode = builder.dynamicCode;
        this.dynamicMessage = builder.dynamicMessage;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpStatusCode = builder.httpStatusCode;
        this.module = builder.module;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetQuotaApplicationProgressInfoResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dynamicCode
     */
    public String getDynamicCode() {
        return this.dynamicCode;
    }

    /**
     * @return dynamicMessage
     */
    public String getDynamicMessage() {
        return this.dynamicMessage;
    }

    /**
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMsg
     */
    public String getErrorMsg() {
        return this.errorMsg;
    }

    /**
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /**
     * @return module
     */
    public Module getModule() {
        return this.module;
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
        private String dynamicCode; 
        private String dynamicMessage; 
        private String errorCode; 
        private String errorMsg; 
        private Integer httpStatusCode; 
        private Module module; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetQuotaApplicationProgressInfoResponseBody model) {
            this.dynamicCode = model.dynamicCode;
            this.dynamicMessage = model.dynamicMessage;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpStatusCode = model.httpStatusCode;
            this.module = model.module;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * DynamicCode.
         */
        public Builder dynamicCode(String dynamicCode) {
            this.dynamicCode = dynamicCode;
            return this;
        }

        /**
         * DynamicMessage.
         */
        public Builder dynamicMessage(String dynamicMessage) {
            this.dynamicMessage = dynamicMessage;
            return this;
        }

        /**
         * ErrorCode.
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * ErrorMsg.
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * HttpStatusCode.
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * Module.
         */
        public Builder module(Module module) {
            this.module = module;
            return this;
        }

        /**
         * RequestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * Success.
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetQuotaApplicationProgressInfoResponseBody build() {
            return new GetQuotaApplicationProgressInfoResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetQuotaApplicationProgressInfoResponseBody} extends {@link TeaModel}
     *
     * <p>GetQuotaApplicationProgressInfoResponseBody</p>
     */
    public static class EstimatedApprovalDuration extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Duration")
        private Integer duration;

        @com.aliyun.core.annotation.NameInMap("Unit")
        private String unit;

        private EstimatedApprovalDuration(Builder builder) {
            this.duration = builder.duration;
            this.unit = builder.unit;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EstimatedApprovalDuration create() {
            return builder().build();
        }

        /**
         * @return duration
         */
        public Integer getDuration() {
            return this.duration;
        }

        /**
         * @return unit
         */
        public String getUnit() {
            return this.unit;
        }

        public static final class Builder {
            private Integer duration; 
            private String unit; 

            private Builder() {
            } 

            private Builder(EstimatedApprovalDuration model) {
                this.duration = model.duration;
                this.unit = model.unit;
            } 

            /**
             * Duration.
             */
            public Builder duration(Integer duration) {
                this.duration = duration;
                return this;
            }

            /**
             * Unit.
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            public EstimatedApprovalDuration build() {
                return new EstimatedApprovalDuration(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetQuotaApplicationProgressInfoResponseBody} extends {@link TeaModel}
     *
     * <p>GetQuotaApplicationProgressInfoResponseBody</p>
     */
    public static class ReminderInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CanRemind")
        private Boolean canRemind;

        @com.aliyun.core.annotation.NameInMap("NextRemindTime")
        private String nextRemindTime;

        @com.aliyun.core.annotation.NameInMap("Reason")
        private String reason;

        private ReminderInfo(Builder builder) {
            this.canRemind = builder.canRemind;
            this.nextRemindTime = builder.nextRemindTime;
            this.reason = builder.reason;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ReminderInfo create() {
            return builder().build();
        }

        /**
         * @return canRemind
         */
        public Boolean getCanRemind() {
            return this.canRemind;
        }

        /**
         * @return nextRemindTime
         */
        public String getNextRemindTime() {
            return this.nextRemindTime;
        }

        /**
         * @return reason
         */
        public String getReason() {
            return this.reason;
        }

        public static final class Builder {
            private Boolean canRemind; 
            private String nextRemindTime; 
            private String reason; 

            private Builder() {
            } 

            private Builder(ReminderInfo model) {
                this.canRemind = model.canRemind;
                this.nextRemindTime = model.nextRemindTime;
                this.reason = model.reason;
            } 

            /**
             * CanRemind.
             */
            public Builder canRemind(Boolean canRemind) {
                this.canRemind = canRemind;
                return this;
            }

            /**
             * NextRemindTime.
             */
            public Builder nextRemindTime(String nextRemindTime) {
                this.nextRemindTime = nextRemindTime;
                return this;
            }

            /**
             * Reason.
             */
            public Builder reason(String reason) {
                this.reason = reason;
                return this;
            }

            public ReminderInfo build() {
                return new ReminderInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetQuotaApplicationProgressInfoResponseBody} extends {@link TeaModel}
     *
     * <p>GetQuotaApplicationProgressInfoResponseBody</p>
     */
    public static class Module extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ApplicationId")
        private String applicationId;

        @com.aliyun.core.annotation.NameInMap("EstimatedApprovalDuration")
        private EstimatedApprovalDuration estimatedApprovalDuration;

        @com.aliyun.core.annotation.NameInMap("Percent")
        private Integer percent;

        @com.aliyun.core.annotation.NameInMap("ReminderInfo")
        private ReminderInfo reminderInfo;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private Module(Builder builder) {
            this.applicationId = builder.applicationId;
            this.estimatedApprovalDuration = builder.estimatedApprovalDuration;
            this.percent = builder.percent;
            this.reminderInfo = builder.reminderInfo;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Module create() {
            return builder().build();
        }

        /**
         * @return applicationId
         */
        public String getApplicationId() {
            return this.applicationId;
        }

        /**
         * @return estimatedApprovalDuration
         */
        public EstimatedApprovalDuration getEstimatedApprovalDuration() {
            return this.estimatedApprovalDuration;
        }

        /**
         * @return percent
         */
        public Integer getPercent() {
            return this.percent;
        }

        /**
         * @return reminderInfo
         */
        public ReminderInfo getReminderInfo() {
            return this.reminderInfo;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String applicationId; 
            private EstimatedApprovalDuration estimatedApprovalDuration; 
            private Integer percent; 
            private ReminderInfo reminderInfo; 
            private String status; 

            private Builder() {
            } 

            private Builder(Module model) {
                this.applicationId = model.applicationId;
                this.estimatedApprovalDuration = model.estimatedApprovalDuration;
                this.percent = model.percent;
                this.reminderInfo = model.reminderInfo;
                this.status = model.status;
            } 

            /**
             * ApplicationId.
             */
            public Builder applicationId(String applicationId) {
                this.applicationId = applicationId;
                return this;
            }

            /**
             * EstimatedApprovalDuration.
             */
            public Builder estimatedApprovalDuration(EstimatedApprovalDuration estimatedApprovalDuration) {
                this.estimatedApprovalDuration = estimatedApprovalDuration;
                return this;
            }

            /**
             * Percent.
             */
            public Builder percent(Integer percent) {
                this.percent = percent;
                return this;
            }

            /**
             * ReminderInfo.
             */
            public Builder reminderInfo(ReminderInfo reminderInfo) {
                this.reminderInfo = reminderInfo;
                return this;
            }

            /**
             * Status.
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public Module build() {
                return new Module(this);
            } 

        } 

    }
}
