// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.emr20210320.models;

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
 * {@link ListOperationsRequest} extends {@link RequestModel}
 *
 * <p>ListOperationsRequest</p>
 */
public class ListOperationsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClusterId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String clusterId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTime")
    private Long endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OperateUserId")
    private String operateUserId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OperationIds")
    private java.util.List<String> operationIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OperationState")
    private String operationState;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OperationStates")
    private java.util.List<String> operationStates;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OperationType")
    private String operationType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ParentActivityId")
    private String parentActivityId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTime")
    private Long startTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StatusSummary")
    private String statusSummary;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Tags")
    private java.util.List<Tag> tags;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetResourceType")
    private String targetResourceType;

    private ListOperationsRequest(Builder builder) {
        super(builder);
        this.clusterId = builder.clusterId;
        this.endTime = builder.endTime;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.operateUserId = builder.operateUserId;
        this.operationIds = builder.operationIds;
        this.operationState = builder.operationState;
        this.operationStates = builder.operationStates;
        this.operationType = builder.operationType;
        this.parentActivityId = builder.parentActivityId;
        this.regionId = builder.regionId;
        this.startTime = builder.startTime;
        this.statusSummary = builder.statusSummary;
        this.tags = builder.tags;
        this.targetResourceType = builder.targetResourceType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListOperationsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clusterId
     */
    public String getClusterId() {
        return this.clusterId;
    }

    /**
     * @return endTime
     */
    public Long getEndTime() {
        return this.endTime;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return operateUserId
     */
    public String getOperateUserId() {
        return this.operateUserId;
    }

    /**
     * @return operationIds
     */
    public java.util.List<String> getOperationIds() {
        return this.operationIds;
    }

    /**
     * @return operationState
     */
    public String getOperationState() {
        return this.operationState;
    }

    /**
     * @return operationStates
     */
    public java.util.List<String> getOperationStates() {
        return this.operationStates;
    }

    /**
     * @return operationType
     */
    public String getOperationType() {
        return this.operationType;
    }

    /**
     * @return parentActivityId
     */
    public String getParentActivityId() {
        return this.parentActivityId;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return startTime
     */
    public Long getStartTime() {
        return this.startTime;
    }

    /**
     * @return statusSummary
     */
    public String getStatusSummary() {
        return this.statusSummary;
    }

    /**
     * @return tags
     */
    public java.util.List<Tag> getTags() {
        return this.tags;
    }

    /**
     * @return targetResourceType
     */
    public String getTargetResourceType() {
        return this.targetResourceType;
    }

    public static final class Builder extends Request.Builder<ListOperationsRequest, Builder> {
        private String clusterId; 
        private Long endTime; 
        private Integer maxResults; 
        private String nextToken; 
        private String operateUserId; 
        private java.util.List<String> operationIds; 
        private String operationState; 
        private java.util.List<String> operationStates; 
        private String operationType; 
        private String parentActivityId; 
        private String regionId; 
        private Long startTime; 
        private String statusSummary; 
        private java.util.List<Tag> tags; 
        private String targetResourceType; 

        private Builder() {
            super();
        } 

        private Builder(ListOperationsRequest request) {
            super(request);
            this.clusterId = request.clusterId;
            this.endTime = request.endTime;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.operateUserId = request.operateUserId;
            this.operationIds = request.operationIds;
            this.operationState = request.operationState;
            this.operationStates = request.operationStates;
            this.operationType = request.operationType;
            this.parentActivityId = request.parentActivityId;
            this.regionId = request.regionId;
            this.startTime = request.startTime;
            this.statusSummary = request.statusSummary;
            this.tags = request.tags;
            this.targetResourceType = request.targetResourceType;
        } 

        /**
         * <p>The cluster ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>C-C95F0A39D8FF****</p>
         */
        public Builder clusterId(String clusterId) {
            this.putQueryParameter("ClusterId", clusterId);
            this.clusterId = clusterId;
            return this;
        }

        /**
         * <p>The end time of the query. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1628589439114</p>
         */
        public Builder endTime(Long endTime) {
            this.putQueryParameter("EndTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The maximum number of records to return in a single call. Valid values: 1 to 100. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("MaxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The token that specifies the start position for the query. Leave this parameter empty to start from the beginning.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The ID of the operator.</p>
         * 
         * <strong>example:</strong>
         * <p>170906468757****</p>
         */
        public Builder operateUserId(String operateUserId) {
            this.putQueryParameter("OperateUserId", operateUserId);
            this.operateUserId = operateUserId;
            return this;
        }

        /**
         * <p>The list of operation IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;op-123231&quot;]</p>
         */
        public Builder operationIds(java.util.List<String> operationIds) {
            this.putQueryParameter("OperationIds", operationIds);
            this.operationIds = operationIds;
            return this;
        }

        /**
         * <p>The operation status. Valid values:</p>
         * <ul>
         * <li>HUMAN_PROCESSING: Pending manual processing.</li>
         * <li>COMPLETED: Completed.</li>
         * <li>FAILED: Failed.</li>
         * <li>IN_PROGRESS: In progress.</li>
         * <li>RUNNING: Running.</li>
         * <li>TERMINATED: Terminated.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>COMPLETED</p>
         */
        public Builder operationState(String operationState) {
            this.putQueryParameter("OperationState", operationState);
            this.operationState = operationState;
            return this;
        }

        /**
         * <p>The list of operation statuses.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;COMPLETED&quot;]</p>
         */
        public Builder operationStates(java.util.List<String> operationStates) {
            this.putQueryParameter("OperationStates", operationStates);
            this.operationStates = operationStates;
            return this;
        }

        /**
         * <p>The operation type. Valid values:</p>
         * <ul>
         * <li>RELEASE_CLUSTER</li>
         * <li>CREATE_CLUSTER</li>
         * <li>DEPLOY_SERVICE_FOR_CREATE_CLUSTER</li>
         * <li>RESIZE_CLUSTER</li>
         * <li>ELASTIC_RELEASE_CLUSTER_HOST_GROUP_GRACEFULLY</li>
         * <li>ELASTIC_RELEASE_CLUSTER_HOST_GROUP</li>
         * <li>REPLACE_DISK</li>
         * <li>MODIFY_CLUSTER_SERVICE_CONFIG</li>
         * <li>CLUSTER_SERVICE_ACTION</li>
         * <li>REPLACE_DISK_FOR_ADMIN</li>
         * <li>RESTART_CLUSTER_HOST_GROUP</li>
         * <li>RESTART_CLUSTER_HOST</li>
         * <li>RESIZE_CLUSTER_DISK</li>
         * <li>RESIZE_HOST_DISK</li>
         * <li>CREATE_ORDER</li>
         * <li>QUERY_PRICE</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CREATE_CLUSTER</p>
         */
        public Builder operationType(String operationType) {
            this.putQueryParameter("OperationType", operationType);
            this.operationType = operationType;
            return this;
        }

        /**
         * <p>The ID of the parent activity.</p>
         * 
         * <strong>example:</strong>
         * <p>9E3A7161-EB7B-172B-8D18-FFB06BA3****</p>
         */
        public Builder parentActivityId(String parentActivityId) {
            this.putQueryParameter("ParentActivityId", parentActivityId);
            this.parentActivityId = parentActivityId;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The start time of the query. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1628589439114</p>
         */
        public Builder startTime(Long startTime) {
            this.putQueryParameter("StartTime", startTime);
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The additional information about the activity status. For example, if a failed task exists, the value is EXIST_FAILED_TASK.</p>
         * 
         * <strong>example:</strong>
         * <p>EXIST_FAILED_TASK</p>
         */
        public Builder statusSummary(String statusSummary) {
            this.putQueryParameter("StatusSummary", statusSummary);
            this.statusSummary = statusSummary;
            return this;
        }

        /**
         * <p>The list of tags.</p>
         */
        public Builder tags(java.util.List<Tag> tags) {
            this.putQueryParameter("Tags", tags);
            this.tags = tags;
            return this;
        }

        /**
         * <p>The target resource type.</p>
         * 
         * <strong>example:</strong>
         * <p>cluster</p>
         */
        public Builder targetResourceType(String targetResourceType) {
            this.putQueryParameter("TargetResourceType", targetResourceType);
            this.targetResourceType = targetResourceType;
            return this;
        }

        @Override
        public ListOperationsRequest build() {
            return new ListOperationsRequest(this);
        } 

    } 

}
