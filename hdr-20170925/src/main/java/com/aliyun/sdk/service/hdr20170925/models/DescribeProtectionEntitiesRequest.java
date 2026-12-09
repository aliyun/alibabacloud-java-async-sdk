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
 * {@link DescribeProtectionEntitiesRequest} extends {@link RequestModel}
 *
 * <p>DescribeProtectionEntitiesRequest</p>
 */
public class DescribeProtectionEntitiesRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("GroupId")
    private String groupId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    private String instanceId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("InstanceName")
    private String instanceName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ProtectionInstanceId")
    private String protectionInstanceId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Statuses")
    private String statuses;

    private DescribeProtectionEntitiesRequest(Builder builder) {
        super(builder);
        this.groupId = builder.groupId;
        this.instanceId = builder.instanceId;
        this.instanceName = builder.instanceName;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.protectionInstanceId = builder.protectionInstanceId;
        this.statuses = builder.statuses;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeProtectionEntitiesRequest create() {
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
     * @return instanceName
     */
    public String getInstanceName() {
        return this.instanceName;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return protectionInstanceId
     */
    public String getProtectionInstanceId() {
        return this.protectionInstanceId;
    }

    /**
     * @return statuses
     */
    public String getStatuses() {
        return this.statuses;
    }

    public static final class Builder extends Request.Builder<DescribeProtectionEntitiesRequest, Builder> {
        private String groupId; 
        private String instanceId; 
        private String instanceName; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String protectionInstanceId; 
        private String statuses; 

        private Builder() {
            super();
        } 

        private Builder(DescribeProtectionEntitiesRequest request) {
            super(request);
            this.groupId = request.groupId;
            this.instanceId = request.instanceId;
            this.instanceName = request.instanceName;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.protectionInstanceId = request.protectionInstanceId;
            this.statuses = request.statuses;
        } 

        /**
         * <p>The ID of the protection group.</p>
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
         * <p>The instance ID of the production instance.</p>
         * 
         * <strong>example:</strong>
         * <p>i-000000001</p>
         */
        public Builder instanceId(String instanceId) {
            this.putBodyParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The name of the production instance.</p>
         * 
         * <strong>example:</strong>
         * <p>iz001</p>
         */
        public Builder instanceName(String instanceName) {
            this.putBodyParameter("InstanceName", instanceName);
            this.instanceName = instanceName;
            return this;
        }

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putBodyParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putBodyParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The instance ID of the protected instance.</p>
         * 
         * <strong>example:</strong>
         * <p>pi-0000000000001</p>
         */
        public Builder protectionInstanceId(String protectionInstanceId) {
            this.putBodyParameter("ProtectionInstanceId", protectionInstanceId);
            this.protectionInstanceId = protectionInstanceId;
            return this;
        }

        /**
         * <p>The instance status of the protected instances. Refer to the output.</p>
         * 
         * <strong>example:</strong>
         * <p>replicating</p>
         */
        public Builder statuses(String statuses) {
            this.putBodyParameter("Statuses", statuses);
            this.statuses = statuses;
            return this;
        }

        @Override
        public DescribeProtectionEntitiesRequest build() {
            return new DescribeProtectionEntitiesRequest(this);
        } 

    } 

}
