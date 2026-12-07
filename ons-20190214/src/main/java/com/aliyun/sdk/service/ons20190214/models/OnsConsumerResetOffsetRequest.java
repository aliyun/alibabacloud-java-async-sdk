// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ons20190214.models;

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
 * {@link OnsConsumerResetOffsetRequest} extends {@link RequestModel}
 *
 * <p>OnsConsumerResetOffsetRequest</p>
 */
public class OnsConsumerResetOffsetRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GroupId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String groupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResetTimestamp")
    private Long resetTimestamp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Topic")
    @com.aliyun.core.annotation.Validation(required = true)
    private String topic;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Type")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer type;

    private OnsConsumerResetOffsetRequest(Builder builder) {
        super(builder);
        this.groupId = builder.groupId;
        this.instanceId = builder.instanceId;
        this.resetTimestamp = builder.resetTimestamp;
        this.topic = builder.topic;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static OnsConsumerResetOffsetRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return groupId
     */
    public String getGroupId() {
        return this.groupId;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return resetTimestamp
     */
    public Long getResetTimestamp() {
        return this.resetTimestamp;
    }

    /**
     * @return topic
     */
    public String getTopic() {
        return this.topic;
    }

    /**
     * @return type
     */
    public Integer getType() {
        return this.type;
    }

    public static final class Builder extends Request.Builder<OnsConsumerResetOffsetRequest, Builder> {
        private String groupId; 
        private String instanceId; 
        private Long resetTimestamp; 
        private String topic; 
        private Integer type; 

        private Builder() {
            super();
        } 

        private Builder(OnsConsumerResetOffsetRequest request) {
            super(request);
            this.groupId = request.groupId;
            this.instanceId = request.instanceId;
            this.resetTimestamp = request.resetTimestamp;
            this.topic = request.topic;
            this.type = request.type;
        } 

        /**
         * <p>The ID of the consumer group.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>GID_test_consumer_id</p>
         */
        public Builder groupId(String groupId) {
            this.putQueryParameter("GroupId", groupId);
            this.groupId = groupId;
            return this;
        }

        /**
         * <p>The ID of the instance to which the group ID to be queried belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>MQ_INST_111111111111_DOxxxxxx</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The timestamp to which the consumption offset is reset. This parameter takes effect only when <strong>Type</strong> is set to <strong>1</strong>. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1591153871000</p>
         */
        public Builder resetTimestamp(Long resetTimestamp) {
            this.putQueryParameter("ResetTimestamp", resetTimestamp);
            this.resetTimestamp = resetTimestamp;
            return this;
        }

        /**
         * <p>The topic for which the consumption offset is reset.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test-mq-topic</p>
         */
        public Builder topic(String topic) {
            this.putQueryParameter("Topic", topic);
            this.topic = topic;
            return this;
        }

        /**
         * <p>The message clearing type. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: clears all messages. When the consumer group consumes messages under this topic, it skips all currently accumulated (unconsumed) messages and starts consuming from the latest message sent after this point.</li>
         * </ul>
         * <p> This clearing method is invalid for messages for which the program returns &quot;reconsumeLater&quot;, that is, messages that go through the retry process.</p>
         * <ul>
         * <li><strong>1</strong>: clears messages to a specified time. Specify a point in time. Only messages sent after this point in time are consumed.</li>
         * </ul>
         * <p> The start and end times in the optional time range are respectively the production time of the earliest and latest messages stored in the topic. You cannot select a point in time beyond the optional time range.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder type(Integer type) {
            this.putQueryParameter("Type", type);
            this.type = type;
            return this;
        }

        @Override
        public OnsConsumerResetOffsetRequest build() {
            return new OnsConsumerResetOffsetRequest(this);
        } 

    } 

}
