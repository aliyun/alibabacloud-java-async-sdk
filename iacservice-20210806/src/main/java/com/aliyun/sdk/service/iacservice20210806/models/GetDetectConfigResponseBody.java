// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.iacservice20210806.models;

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
 * {@link GetDetectConfigResponseBody} extends {@link TeaModel}
 *
 * <p>GetDetectConfigResponseBody</p>
 */
public class GetDetectConfigResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("detectConfig")
    private DetectConfig detectConfig;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetDetectConfigResponseBody(Builder builder) {
        this.detectConfig = builder.detectConfig;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetDetectConfigResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return detectConfig
     */
    public DetectConfig getDetectConfig() {
        return this.detectConfig;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private DetectConfig detectConfig; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetDetectConfigResponseBody model) {
            this.detectConfig = model.detectConfig;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The drift detection configuration information.</p>
         */
        public Builder detectConfig(DetectConfig detectConfig) {
            this.detectConfig = detectConfig;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>BF72A6FB-B071-5F2E-A036-9D62545B962C</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetDetectConfigResponseBody build() {
            return new GetDetectConfigResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetDetectConfigResponseBody} extends {@link TeaModel}
     *
     * <p>GetDetectConfigResponseBody</p>
     */
    public static class AlarmConfigs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("address")
        private String address;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private AlarmConfigs(Builder builder) {
            this.address = builder.address;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AlarmConfigs create() {
            return builder().build();
        }

        /**
         * @return address
         */
        public String getAddress() {
            return this.address;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String address; 
            private String type; 

            private Builder() {
            } 

            private Builder(AlarmConfigs model) {
                this.address = model.address;
                this.type = model.type;
            } 

            /**
             * <p>The alert address.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://metrichub-cms-cn-hangzhou.aliyuncs.com/event/notify?xxxxx">https://metrichub-cms-cn-hangzhou.aliyuncs.com/event/notify?xxxxx</a></p>
             */
            public Builder address(String address) {
                this.address = address;
                return this;
            }

            /**
             * <p>The alert channel. Only <code>cms</code> is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>cms</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public AlarmConfigs build() {
                return new AlarmConfigs(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetDetectConfigResponseBody} extends {@link TeaModel}
     *
     * <p>GetDetectConfigResponseBody</p>
     */
    public static class DetectConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("alarmConfigs")
        private java.util.List<AlarmConfigs> alarmConfigs;

        @com.aliyun.core.annotation.NameInMap("createTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("cronExpression")
        private String cronExpression;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("detectConfigId")
        private String detectConfigId;

        @com.aliyun.core.annotation.NameInMap("detectConfigName")
        private String detectConfigName;

        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("triggerType")
        private String triggerType;

        private DetectConfig(Builder builder) {
            this.alarmConfigs = builder.alarmConfigs;
            this.createTime = builder.createTime;
            this.cronExpression = builder.cronExpression;
            this.description = builder.description;
            this.detectConfigId = builder.detectConfigId;
            this.detectConfigName = builder.detectConfigName;
            this.enabled = builder.enabled;
            this.triggerType = builder.triggerType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DetectConfig create() {
            return builder().build();
        }

        /**
         * @return alarmConfigs
         */
        public java.util.List<AlarmConfigs> getAlarmConfigs() {
            return this.alarmConfigs;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return cronExpression
         */
        public String getCronExpression() {
            return this.cronExpression;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return detectConfigId
         */
        public String getDetectConfigId() {
            return this.detectConfigId;
        }

        /**
         * @return detectConfigName
         */
        public String getDetectConfigName() {
            return this.detectConfigName;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return triggerType
         */
        public String getTriggerType() {
            return this.triggerType;
        }

        public static final class Builder {
            private java.util.List<AlarmConfigs> alarmConfigs; 
            private String createTime; 
            private String cronExpression; 
            private String description; 
            private String detectConfigId; 
            private String detectConfigName; 
            private Boolean enabled; 
            private String triggerType; 

            private Builder() {
            } 

            private Builder(DetectConfig model) {
                this.alarmConfigs = model.alarmConfigs;
                this.createTime = model.createTime;
                this.cronExpression = model.cronExpression;
                this.description = model.description;
                this.detectConfigId = model.detectConfigId;
                this.detectConfigName = model.detectConfigName;
                this.enabled = model.enabled;
                this.triggerType = model.triggerType;
            } 

            /**
             * <p>The list of alert addresses.</p>
             */
            public Builder alarmConfigs(java.util.List<AlarmConfigs> alarmConfigs) {
                this.alarmConfigs = alarmConfigs;
                return this;
            }

            /**
             * <p>The creation time in UTC. The time follows the ISO 8601 standard in the YYYY-MM-DDTHH:mm:ssZ format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-04-10T02:30:04Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The cron expression in UTC+8. This parameter is required when the trigger type is set to Cron.</p>
             * 
             * <strong>example:</strong>
             * <p>0 0 0 ? * 1</p>
             */
            public Builder cronExpression(String cronExpression) {
                this.cronExpression = cronExpression;
                return this;
            }

            /**
             * <p>The description.</p>
             * 
             * <strong>example:</strong>
             * <p>this is a description</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The ID of the drift detection configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>dc-xxxx</p>
             */
            public Builder detectConfigId(String detectConfigId) {
                this.detectConfigId = detectConfigId;
                return this;
            }

            /**
             * <p>The name of the drift detection configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder detectConfigName(String detectConfigName) {
                this.detectConfigName = detectConfigName;
                return this;
            }

            /**
             * <p>Indicates whether scheduled detection is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The trigger type. Valid values:</p>
             * <ul>
             * <li>Manual: manual execution.</li>
             * <li>Cron: scheduled execution.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Cron</p>
             */
            public Builder triggerType(String triggerType) {
                this.triggerType = triggerType;
                return this;
            }

            public DetectConfig build() {
                return new DetectConfig(this);
            } 

        } 

    }
}
