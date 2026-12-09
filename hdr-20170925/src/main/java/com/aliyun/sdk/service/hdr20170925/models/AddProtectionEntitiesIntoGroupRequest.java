// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hdr20170925.models;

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
 * {@link AddProtectionEntitiesIntoGroupRequest} extends {@link RequestModel}
 *
 * <p>AddProtectionEntitiesIntoGroupRequest</p>
 */
public class AddProtectionEntitiesIntoGroupRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AgentPort")
    private Integer agentPort;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DeletionProtection")
    private Boolean deletionProtection;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("GroupId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String groupId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("InstanceIds")
    private String instanceIds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("StorageSetId")
    private String storageSetId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("StorageSetPartitionNumber")
    private Integer storageSetPartitionNumber;

    private AddProtectionEntitiesIntoGroupRequest(Builder builder) {
        super(builder);
        this.agentPort = builder.agentPort;
        this.deletionProtection = builder.deletionProtection;
        this.groupId = builder.groupId;
        this.instanceIds = builder.instanceIds;
        this.storageSetId = builder.storageSetId;
        this.storageSetPartitionNumber = builder.storageSetPartitionNumber;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddProtectionEntitiesIntoGroupRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentPort
     */
    public Integer getAgentPort() {
        return this.agentPort;
    }

    /**
     * @return deletionProtection
     */
    public Boolean getDeletionProtection() {
        return this.deletionProtection;
    }

    /**
     * @return groupId
     */
    public String getGroupId() {
        return this.groupId;
    }

    /**
     * @return instanceIds
     */
    public String getInstanceIds() {
        return this.instanceIds;
    }

    /**
     * @return storageSetId
     */
    public String getStorageSetId() {
        return this.storageSetId;
    }

    /**
     * @return storageSetPartitionNumber
     */
    public Integer getStorageSetPartitionNumber() {
        return this.storageSetPartitionNumber;
    }

    public static final class Builder extends Request.Builder<AddProtectionEntitiesIntoGroupRequest, Builder> {
        private Integer agentPort; 
        private Boolean deletionProtection; 
        private String groupId; 
        private String instanceIds; 
        private String storageSetId; 
        private Integer storageSetPartitionNumber; 

        private Builder() {
            super();
        } 

        private Builder(AddProtectionEntitiesIntoGroupRequest request) {
            super(request);
            this.agentPort = request.agentPort;
            this.deletionProtection = request.deletionProtection;
            this.groupId = request.groupId;
            this.instanceIds = request.instanceIds;
            this.storageSetId = request.storageSetId;
            this.storageSetPartitionNumber = request.storageSetPartitionNumber;
        } 

        /**
         * <p>The agent port.</p>
         * 
         * <strong>example:</strong>
         * <p>9080</p>
         */
        public Builder agentPort(Integer agentPort) {
            this.putBodyParameter("AgentPort", agentPort);
            this.agentPort = agentPort;
            return this;
        }

        /**
         * <p>Specifies whether to enable deletion protection. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.</li>
         * </ul>
         */
        public Builder deletionProtection(Boolean deletionProtection) {
            this.putBodyParameter("DeletionProtection", deletionProtection);
            this.deletionProtection = deletionProtection;
            return this;
        }

        /**
         * <p>The ID of the protection group.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>pg-0000000000001</p>
         */
        public Builder groupId(String groupId) {
            this.putBodyParameter("GroupId", groupId);
            this.groupId = groupId;
            return this;
        }

        /**
         * <p>The ECS instance IDs. Separate multiple IDs with commas. You can specify up to 10 IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>i-0000000000001</p>
         */
        public Builder instanceIds(String instanceIds) {
            this.putBodyParameter("InstanceIds", instanceIds);
            this.instanceIds = instanceIds;
            return this;
        }

        /**
         * <p>The ID of the storage set. Specify the storage set to be used by drill cloud disks.</p>
         * 
         * <strong>example:</strong>
         * <p>ss-0000000000001</p>
         */
        public Builder storageSetId(String storageSetId) {
            this.putBodyParameter("StorageSetId", storageSetId);
            this.storageSetId = storageSetId;
            return this;
        }

        /**
         * <p>The partition number of the storage set.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder storageSetPartitionNumber(Integer storageSetPartitionNumber) {
            this.putBodyParameter("StorageSetPartitionNumber", storageSetPartitionNumber);
            this.storageSetPartitionNumber = storageSetPartitionNumber;
            return this;
        }

        @Override
        public AddProtectionEntitiesIntoGroupRequest build() {
            return new AddProtectionEntitiesIntoGroupRequest(this);
        } 

    } 

}
