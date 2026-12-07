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
 * {@link OnsGroupCreateRequest} extends {@link RequestModel}
 *
 * <p>OnsGroupCreateRequest</p>
 */
public class OnsGroupCreateRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GroupId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String groupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GroupType")
    private String groupType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Remark")
    private String remark;

    private OnsGroupCreateRequest(Builder builder) {
        super(builder);
        this.groupId = builder.groupId;
        this.groupType = builder.groupType;
        this.instanceId = builder.instanceId;
        this.remark = builder.remark;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static OnsGroupCreateRequest create() {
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
     * @return groupType
     */
    public String getGroupType() {
        return this.groupType;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return remark
     */
    public String getRemark() {
        return this.remark;
    }

    public static final class Builder extends Request.Builder<OnsGroupCreateRequest, Builder> {
        private String groupId; 
        private String groupType; 
        private String instanceId; 
        private String remark; 

        private Builder() {
            super();
        } 

        private Builder(OnsGroupCreateRequest request) {
            super(request);
            this.groupId = request.groupId;
            this.groupType = request.groupType;
            this.instanceId = request.instanceId;
            this.remark = request.remark;
        } 

        /**
         * <p>The ID of the consumer group that you want to create. The value must meet the following requirements:</p>
         * <ul>
         * <li><p>The value must be 2 to 64 characters in length and can contain only letters, digits, hyphens (-), and underscores (_).</p>
         * </li>
         * <li><p>If the instance for which you want to create the group has a namespace, the group ID must be unique within the instance. It cannot be the same as an existing group ID or topic name in the instance. Group IDs can be the same across different instances. For example, a group ID in Instance A can be the same as a group ID or a topic name in Instance B.</p>
         * </li>
         * <li><p>If the instance for which you want to create the group does not have a namespace, the group ID must be globally unique across all instances and regions. It cannot be the same as any existing group ID or topic name.</p>
         * </li>
         * </ul>
         * <blockquote>
         * <ul>
         * <li>The group ID cannot be changed after the group is created.</li>
         * </ul>
         * </blockquote>
         * <ul>
         * <li>To check whether an instance has a namespace, go to the <strong>Basic Information</strong> section on the <strong>Instance Details</strong> page in the ApsaraMQ for RocketMQ console.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>GID_test_groupId</p>
         */
        public Builder groupId(String groupId) {
            this.putQueryParameter("GroupId", groupId);
            this.groupId = groupId;
            return this;
        }

        /**
         * <p>The protocol to which the group ID applies. Group IDs for the TCP and HTTP protocols cannot be used interchangeably. Create a separate group ID for each protocol. Valid values:</p>
         * <ul>
         * <li><p><strong>tcp</strong>: This is the default value. The created group ID applies only to message sending and receiving over the TCP protocol.</p>
         * </li>
         * <li><p><strong>http</strong>: The created group ID applies only to message sending and receiving over the HTTP protocol.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>tcp</p>
         */
        public Builder groupType(String groupType) {
            this.putQueryParameter("GroupType", groupType);
            this.groupType = groupType;
            return this;
        }

        /**
         * <p>The ID of the instance to which the group belongs.</p>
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
         * <p>The remarks on the group.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder remark(String remark) {
            this.putQueryParameter("Remark", remark);
            this.remark = remark;
            return this;
        }

        @Override
        public OnsGroupCreateRequest build() {
            return new OnsGroupCreateRequest(this);
        } 

    } 

}
