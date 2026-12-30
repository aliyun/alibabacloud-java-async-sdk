// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.imm20200930.models;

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
 * {@link RocketMQ} extends {@link TeaModel}
 *
 * <p>RocketMQ</p>
 */
public class RocketMQ extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    private String instanceId;

    @com.aliyun.core.annotation.NameInMap("TopicName")
    private String topicName;

    private RocketMQ(Builder builder) {
        this.instanceId = builder.instanceId;
        this.topicName = builder.topicName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RocketMQ create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return topicName
     */
    public String getTopicName() {
        return this.topicName;
    }

    public static final class Builder {
        private String instanceId; 
        private String topicName; 

        private Builder() {
        } 

        private Builder(RocketMQ model) {
            this.instanceId = model.instanceId;
            this.topicName = model.topicName;
        } 

        /**
         * <p>The ID of the RocketMQ instance. This parameter is required if you use RocketMQ for message notifications.</p>
         * 
         * <strong>example:</strong>
         * <p>MQ_INST_11111111111_BYcNy2Nc</p>
         */
        public Builder instanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The name of the RocketMQ topic. This parameter is required if you use RocketMQ for message notifications.</p>
         * 
         * <strong>example:</strong>
         * <p>topic1</p>
         */
        public Builder topicName(String topicName) {
            this.topicName = topicName;
            return this;
        }

        public RocketMQ build() {
            return new RocketMQ(this);
        } 

    } 

}
