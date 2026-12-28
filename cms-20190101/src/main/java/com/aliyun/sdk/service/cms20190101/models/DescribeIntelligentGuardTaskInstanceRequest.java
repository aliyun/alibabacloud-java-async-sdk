// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20190101.models;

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
 * {@link DescribeIntelligentGuardTaskInstanceRequest} extends {@link RequestModel}
 *
 * <p>DescribeIntelligentGuardTaskInstanceRequest</p>
 */
public class DescribeIntelligentGuardTaskInstanceRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GuardType")
    private String guardType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TaskId")
    private String taskId;

    private DescribeIntelligentGuardTaskInstanceRequest(Builder builder) {
        super(builder);
        this.guardType = builder.guardType;
        this.instanceId = builder.instanceId;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.taskId = builder.taskId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeIntelligentGuardTaskInstanceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return guardType
     */
    public String getGuardType() {
        return this.guardType;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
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
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
    }

    public static final class Builder extends Request.Builder<DescribeIntelligentGuardTaskInstanceRequest, Builder> {
        private String guardType; 
        private String instanceId; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String taskId; 

        private Builder() {
            super();
        } 

        private Builder(DescribeIntelligentGuardTaskInstanceRequest request) {
            super(request);
            this.guardType = request.guardType;
            this.instanceId = request.instanceId;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.taskId = request.taskId;
        } 

        /**
         * <p>The identifier of the protection type, which is used to filter instances that have protection records of this type. The returned list of protection statuses may still include other protection types for the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>NetOutRatePercentageRaise</p>
         */
        public Builder guardType(String guardType) {
            this.putQueryParameter("GuardType", guardType);
            this.guardType = guardType;
            return this;
        }

        /**
         * <p>The ID of the protected instance, which is used to filter the specific instance.</p>
         * 
         * <strong>example:</strong>
         * <p>eip-bp1example00000000000</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The page number to return. Pages start from 1. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putQueryParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The maximum number of instance IDs to return per page. The instance IDs are deduplicated before pagination. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The ID (UUID) of the intelligent protection task, which is used to filter the instances protected by the task.</p>
         * 
         * <strong>example:</strong>
         * <p>2fdcdb67-1d4c-4182-b5fe-0c13bb870ec4</p>
         */
        public Builder taskId(String taskId) {
            this.putQueryParameter("TaskId", taskId);
            this.taskId = taskId;
            return this;
        }

        @Override
        public DescribeIntelligentGuardTaskInstanceRequest build() {
            return new DescribeIntelligentGuardTaskInstanceRequest(this);
        } 

    } 

}
