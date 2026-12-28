// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rocketmq20220801.models;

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
 * {@link GetConsumerGroupResponseBody} extends {@link TeaModel}
 *
 * <p>GetConsumerGroupResponseBody</p>
 */
public class GetConsumerGroupResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("dynamicCode")
    private String dynamicCode;

    @com.aliyun.core.annotation.NameInMap("dynamicMessage")
    private String dynamicMessage;

    @com.aliyun.core.annotation.NameInMap("httpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("success")
    private Boolean success;

    private GetConsumerGroupResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.dynamicCode = builder.dynamicCode;
        this.dynamicMessage = builder.dynamicMessage;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetConsumerGroupResponseBody create() {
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
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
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
        private String dynamicCode; 
        private String dynamicMessage; 
        private Integer httpStatusCode; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetConsumerGroupResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.dynamicCode = model.dynamicCode;
            this.dynamicMessage = model.dynamicMessage;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>InvalidConsumerGroupId</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The response data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The dynamic error code.</p>
         * 
         * <strong>example:</strong>
         * <p>ConsumerGroupId</p>
         */
        public Builder dynamicCode(String dynamicCode) {
            this.dynamicCode = dynamicCode;
            return this;
        }

        /**
         * <p>The dynamic error message.</p>
         * 
         * <strong>example:</strong>
         * <p>consumerGroupId</p>
         */
        public Builder dynamicMessage(String dynamicMessage) {
            this.dynamicMessage = dynamicMessage;
            return this;
        }

        /**
         * <p>The HTTP status code.</p>
         * 
         * <strong>example:</strong>
         * <p>400</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>Parameter consumerGroupId is invalid.</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The ID of the request. Each request ID is unique and can be used for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>C7F94090-3358-506A-97DC-34BC803C****</p>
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

        public GetConsumerGroupResponseBody build() {
            return new GetConsumerGroupResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetConsumerGroupResponseBody} extends {@link TeaModel}
     *
     * <p>GetConsumerGroupResponseBody</p>
     */
    public static class ConsumeRetryPolicy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("deadLetterTargetTopic")
        private String deadLetterTargetTopic;

        @com.aliyun.core.annotation.NameInMap("fixedIntervalRetryTime")
        private Integer fixedIntervalRetryTime;

        @com.aliyun.core.annotation.NameInMap("maxRetryTimes")
        private Integer maxRetryTimes;

        @com.aliyun.core.annotation.NameInMap("retryPolicy")
        private String retryPolicy;

        private ConsumeRetryPolicy(Builder builder) {
            this.deadLetterTargetTopic = builder.deadLetterTargetTopic;
            this.fixedIntervalRetryTime = builder.fixedIntervalRetryTime;
            this.maxRetryTimes = builder.maxRetryTimes;
            this.retryPolicy = builder.retryPolicy;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ConsumeRetryPolicy create() {
            return builder().build();
        }

        /**
         * @return deadLetterTargetTopic
         */
        public String getDeadLetterTargetTopic() {
            return this.deadLetterTargetTopic;
        }

        /**
         * @return fixedIntervalRetryTime
         */
        public Integer getFixedIntervalRetryTime() {
            return this.fixedIntervalRetryTime;
        }

        /**
         * @return maxRetryTimes
         */
        public Integer getMaxRetryTimes() {
            return this.maxRetryTimes;
        }

        /**
         * @return retryPolicy
         */
        public String getRetryPolicy() {
            return this.retryPolicy;
        }

        public static final class Builder {
            private String deadLetterTargetTopic; 
            private Integer fixedIntervalRetryTime; 
            private Integer maxRetryTimes; 
            private String retryPolicy; 

            private Builder() {
            } 

            private Builder(ConsumeRetryPolicy model) {
                this.deadLetterTargetTopic = model.deadLetterTargetTopic;
                this.fixedIntervalRetryTime = model.fixedIntervalRetryTime;
                this.maxRetryTimes = model.maxRetryTimes;
                this.retryPolicy = model.retryPolicy;
            } 

            /**
             * <p>The dead-letter topic.</p>
             * <p>If a consumer fails to consume a message due to an exception and the message still fails after retries, the message is delivered to the dead-letter topic for subsequent business recovery or tracing. For more information, see <a href="https://help.aliyun.com/document_detail/440356.html">Consumption retries and dead-letter messages</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>DLQ_mqtest</p>
             */
            public Builder deadLetterTargetTopic(String deadLetterTargetTopic) {
                this.deadLetterTargetTopic = deadLetterTargetTopic;
                return this;
            }

            /**
             * <p>The fixed retry interval. Unit: seconds. Valid values:</p>
             * <ul>
             * <li>Concurrently (concurrent delivery): 10 to 1800.</li>
             * <li>Orderly (ordered delivery): 1 to 600.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder fixedIntervalRetryTime(Integer fixedIntervalRetryTime) {
                this.fixedIntervalRetryTime = fixedIntervalRetryTime;
                return this;
            }

            /**
             * <p>The maximum number of retries.</p>
             * 
             * <strong>example:</strong>
             * <p>16</p>
             */
            public Builder maxRetryTimes(Integer maxRetryTimes) {
                this.maxRetryTimes = maxRetryTimes;
                return this;
            }

            /**
             * <p>The type of the retry policy.</p>
             * 
             * <strong>example:</strong>
             * <p>DefaultRetryPolicy</p>
             */
            public Builder retryPolicy(String retryPolicy) {
                this.retryPolicy = retryPolicy;
                return this;
            }

            public ConsumeRetryPolicy build() {
                return new ConsumeRetryPolicy(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetConsumerGroupResponseBody} extends {@link TeaModel}
     *
     * <p>GetConsumerGroupResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("consumeRetryPolicy")
        private ConsumeRetryPolicy consumeRetryPolicy;

        @com.aliyun.core.annotation.NameInMap("consumerGroupId")
        private String consumerGroupId;

        @com.aliyun.core.annotation.NameInMap("createTime")
        @Deprecated
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("createTimestamp")
        private Long createTimestamp;

        @com.aliyun.core.annotation.NameInMap("deliveryOrderType")
        private String deliveryOrderType;

        @com.aliyun.core.annotation.NameInMap("exclusive")
        private Boolean exclusive;

        @com.aliyun.core.annotation.NameInMap("instanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("maxReceiveTps")
        private Long maxReceiveTps;

        @com.aliyun.core.annotation.NameInMap("messageModel")
        private String messageModel;

        @com.aliyun.core.annotation.NameInMap("regionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("remark")
        private String remark;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("topicName")
        private String topicName;

        @com.aliyun.core.annotation.NameInMap("updateTime")
        @Deprecated
        private String updateTime;

        @com.aliyun.core.annotation.NameInMap("updateTimestamp")
        private Long updateTimestamp;

        private Data(Builder builder) {
            this.consumeRetryPolicy = builder.consumeRetryPolicy;
            this.consumerGroupId = builder.consumerGroupId;
            this.createTime = builder.createTime;
            this.createTimestamp = builder.createTimestamp;
            this.deliveryOrderType = builder.deliveryOrderType;
            this.exclusive = builder.exclusive;
            this.instanceId = builder.instanceId;
            this.maxReceiveTps = builder.maxReceiveTps;
            this.messageModel = builder.messageModel;
            this.regionId = builder.regionId;
            this.remark = builder.remark;
            this.status = builder.status;
            this.topicName = builder.topicName;
            this.updateTime = builder.updateTime;
            this.updateTimestamp = builder.updateTimestamp;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return consumeRetryPolicy
         */
        public ConsumeRetryPolicy getConsumeRetryPolicy() {
            return this.consumeRetryPolicy;
        }

        /**
         * @return consumerGroupId
         */
        public String getConsumerGroupId() {
            return this.consumerGroupId;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return createTimestamp
         */
        public Long getCreateTimestamp() {
            return this.createTimestamp;
        }

        /**
         * @return deliveryOrderType
         */
        public String getDeliveryOrderType() {
            return this.deliveryOrderType;
        }

        /**
         * @return exclusive
         */
        public Boolean getExclusive() {
            return this.exclusive;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return maxReceiveTps
         */
        public Long getMaxReceiveTps() {
            return this.maxReceiveTps;
        }

        /**
         * @return messageModel
         */
        public String getMessageModel() {
            return this.messageModel;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return remark
         */
        public String getRemark() {
            return this.remark;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return topicName
         */
        public String getTopicName() {
            return this.topicName;
        }

        /**
         * @return updateTime
         */
        public String getUpdateTime() {
            return this.updateTime;
        }

        /**
         * @return updateTimestamp
         */
        public Long getUpdateTimestamp() {
            return this.updateTimestamp;
        }

        public static final class Builder {
            private ConsumeRetryPolicy consumeRetryPolicy; 
            private String consumerGroupId; 
            private String createTime; 
            private Long createTimestamp; 
            private String deliveryOrderType; 
            private Boolean exclusive; 
            private String instanceId; 
            private Long maxReceiveTps; 
            private String messageModel; 
            private String regionId; 
            private String remark; 
            private String status; 
            private String topicName; 
            private String updateTime; 
            private Long updateTimestamp; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.consumeRetryPolicy = model.consumeRetryPolicy;
                this.consumerGroupId = model.consumerGroupId;
                this.createTime = model.createTime;
                this.createTimestamp = model.createTimestamp;
                this.deliveryOrderType = model.deliveryOrderType;
                this.exclusive = model.exclusive;
                this.instanceId = model.instanceId;
                this.maxReceiveTps = model.maxReceiveTps;
                this.messageModel = model.messageModel;
                this.regionId = model.regionId;
                this.remark = model.remark;
                this.status = model.status;
                this.topicName = model.topicName;
                this.updateTime = model.updateTime;
                this.updateTimestamp = model.updateTimestamp;
            } 

            /**
             * <p>The consumption retry policy of the consumer group. For more information, see
             * <a href="https://help.aliyun.com/document_detail/440356.html">Consumption retries</a>.</p>
             */
            public Builder consumeRetryPolicy(ConsumeRetryPolicy consumeRetryPolicy) {
                this.consumeRetryPolicy = consumeRetryPolicy;
                return this;
            }

            /**
             * <p>The ID of the consumer group.</p>
             * 
             * <strong>example:</strong>
             * <p>CID-TEST</p>
             */
            public Builder consumerGroupId(String consumerGroupId) {
                this.consumerGroupId = consumerGroupId;
                return this;
            }

            /**
             * <p>The time when the consumer group was created. The time is in the YYYY-MM-DD HH:mm:ss format.</p>
             * 
             * <strong>example:</strong>
             * <p>2022-08-01 20:05:50</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The creation time.</p>
             * 
             * <strong>example:</strong>
             * <p>1794463760005</p>
             */
            public Builder createTimestamp(Long createTimestamp) {
                this.createTimestamp = createTimestamp;
                return this;
            }

            /**
             * <p>The message delivery order of the consumer group.</p>
             * 
             * <strong>example:</strong>
             * <p>Concurrently</p>
             */
            public Builder deliveryOrderType(String deliveryOrderType) {
                this.deliveryOrderType = deliveryOrderType;
                return this;
            }

            /**
             * <p>Specifies whether exclusive consumption is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder exclusive(Boolean exclusive) {
                this.exclusive = exclusive;
                return this;
            }

            /**
             * <p>The ID of the instance to which the consumer group belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>rmq-cn-7e22ody****</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The maximum transactions per second (TPS) for message consumption.</p>
             * 
             * <strong>example:</strong>
             * <p>2000</p>
             */
            public Builder maxReceiveTps(Long maxReceiveTps) {
                this.maxReceiveTps = maxReceiveTps;
                return this;
            }

            /**
             * <p>The consumption mode. Valid values:</p>
             * <ul>
             * <li>CLUSTERING: Clustering consumption. </li>
             * <li>LITE_SELECTIVE: LITE_SELECTIVE.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>LITE_SELECTIVE</p>
             */
            public Builder messageModel(String messageModel) {
                this.messageModel = messageModel;
                return this;
            }

            /**
             * <p>The ID of the region to which the instance belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The remark of the consumer group.</p>
             * 
             * <strong>example:</strong>
             * <p>This is the remark for test.</p>
             */
            public Builder remark(String remark) {
                this.remark = remark;
                return this;
            }

            /**
             * <p>The status of the consumer group.</p>
             * 
             * <strong>example:</strong>
             * <p>RUNNING</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The topic name of the LITE type.</p>
             * 
             * <strong>example:</strong>
             * <p>test1</p>
             */
            public Builder topicName(String topicName) {
                this.topicName = topicName;
                return this;
            }

            /**
             * <p>The time when the consumer group was last updated. The time is in the YYYY-MM-DD HH:mm:ss format.</p>
             * 
             * <strong>example:</strong>
             * <p>2022-08-01 20:05:50</p>
             */
            public Builder updateTime(String updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            /**
             * <p>The update time.</p>
             * 
             * <strong>example:</strong>
             * <p>1794463760005</p>
             */
            public Builder updateTimestamp(Long updateTimestamp) {
                this.updateTimestamp = updateTimestamp;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
