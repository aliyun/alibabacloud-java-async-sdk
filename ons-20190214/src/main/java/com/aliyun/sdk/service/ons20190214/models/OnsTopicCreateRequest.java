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
 * {@link OnsTopicCreateRequest} extends {@link RequestModel}
 *
 * <p>OnsTopicCreateRequest</p>
 */
public class OnsTopicCreateRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MessageType")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer messageType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Remark")
    private String remark;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Topic")
    @com.aliyun.core.annotation.Validation(required = true)
    private String topic;

    private OnsTopicCreateRequest(Builder builder) {
        super(builder);
        this.instanceId = builder.instanceId;
        this.messageType = builder.messageType;
        this.remark = builder.remark;
        this.topic = builder.topic;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static OnsTopicCreateRequest create() {
        return builder().build();
    }

@Override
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
     * @return messageType
     */
    public Integer getMessageType() {
        return this.messageType;
    }

    /**
     * @return remark
     */
    public String getRemark() {
        return this.remark;
    }

    /**
     * @return topic
     */
    public String getTopic() {
        return this.topic;
    }

    public static final class Builder extends Request.Builder<OnsTopicCreateRequest, Builder> {
        private String instanceId; 
        private Integer messageType; 
        private String remark; 
        private String topic; 

        private Builder() {
            super();
        } 

        private Builder(OnsTopicCreateRequest request) {
            super(request);
            this.instanceId = request.instanceId;
            this.messageType = request.messageType;
            this.remark = request.remark;
            this.topic = request.topic;
        } 

        /**
         * <p>The ID of the instance where the topic resides.</p>
         * 
         * <strong>example:</strong>
         * <p>MQ_INST_188077086902****_BXSuW61e</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The message type. Valid values:</p>
         * <ul>
         * <li><p><strong>0</strong>: Normal message</p>
         * </li>
         * <li><p><strong>1</strong>: Partitionally ordered message</p>
         * </li>
         * <li><p><strong>4</strong>: Transactional message</p>
         * </li>
         * <li><p><strong>5</strong>: Scheduled and delayed message</p>
         * </li>
         * </ul>
         * <p>For more information, see <a href="https://help.aliyun.com/document_detail/155952.html">Message types</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder messageType(Integer messageType) {
            this.putQueryParameter("MessageType", messageType);
            this.messageType = messageType;
            return this;
        }

        /**
         * <p>The description of the topic.</p>
         * 
         * <strong>example:</strong>
         * <p>测试</p>
         */
        public Builder remark(String remark) {
            this.putQueryParameter("Remark", remark);
            this.remark = remark;
            return this;
        }

        /**
         * <p>The name of the topic to create. The name must meet the following requirements:</p>
         * <ul>
         * <li><p>The name must be 3 to 64 characters long. It can contain only letters, digits, hyphens (-), and underscores (_).</p>
         * </li>
         * <li><p>The name cannot start with CID or GID. These prefixes are reserved for group IDs.</p>
         * </li>
         * <li><p>If the instance has a namespace, the topic name must be unique within the instance. The name cannot match an existing topic name or group ID in the same instance. However, topic names can be reused across different instances. For example, a topic in instance A can have the same name as a topic in instance B.</p>
         * </li>
         * <li><p>If the instance does not have a namespace, the topic name must be globally unique across all instances and regions. The name cannot match any existing topic name or group ID.</p>
         * </li>
         * </ul>
         * <blockquote>
         * <p>To check if an instance has a namespace, go to the <strong>Instance Details</strong> page in the ApsaraMQ for RocketMQ console. The information is in the <strong>Basic Information</strong> section.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder topic(String topic) {
            this.putQueryParameter("Topic", topic);
            this.topic = topic;
            return this;
        }

        @Override
        public OnsTopicCreateRequest build() {
            return new OnsTopicCreateRequest(this);
        } 

    } 

}
