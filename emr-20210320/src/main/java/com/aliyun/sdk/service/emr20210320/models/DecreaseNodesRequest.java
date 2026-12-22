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
 * {@link DecreaseNodesRequest} extends {@link RequestModel}
 *
 * <p>DecreaseNodesRequest</p>
 */
public class DecreaseNodesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BatchInterval")
    private Integer batchInterval;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BatchSize")
    private Integer batchSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClusterId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String clusterId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DecreaseNodeCount")
    private Integer decreaseNodeCount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NodeGroupId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String nodeGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NodeIds")
    private java.util.List<String> nodeIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    private DecreaseNodesRequest(Builder builder) {
        super(builder);
        this.batchInterval = builder.batchInterval;
        this.batchSize = builder.batchSize;
        this.clusterId = builder.clusterId;
        this.decreaseNodeCount = builder.decreaseNodeCount;
        this.nodeGroupId = builder.nodeGroupId;
        this.nodeIds = builder.nodeIds;
        this.regionId = builder.regionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DecreaseNodesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return batchInterval
     */
    public Integer getBatchInterval() {
        return this.batchInterval;
    }

    /**
     * @return batchSize
     */
    public Integer getBatchSize() {
        return this.batchSize;
    }

    /**
     * @return clusterId
     */
    public String getClusterId() {
        return this.clusterId;
    }

    /**
     * @return decreaseNodeCount
     */
    public Integer getDecreaseNodeCount() {
        return this.decreaseNodeCount;
    }

    /**
     * @return nodeGroupId
     */
    public String getNodeGroupId() {
        return this.nodeGroupId;
    }

    /**
     * @return nodeIds
     */
    public java.util.List<String> getNodeIds() {
        return this.nodeIds;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    public static final class Builder extends Request.Builder<DecreaseNodesRequest, Builder> {
        private Integer batchInterval; 
        private Integer batchSize; 
        private String clusterId; 
        private Integer decreaseNodeCount; 
        private String nodeGroupId; 
        private java.util.List<String> nodeIds; 
        private String regionId; 

        private Builder() {
            super();
        } 

        private Builder(DecreaseNodesRequest request) {
            super(request);
            this.batchInterval = request.batchInterval;
            this.batchSize = request.batchSize;
            this.clusterId = request.clusterId;
            this.decreaseNodeCount = request.decreaseNodeCount;
            this.nodeGroupId = request.nodeGroupId;
            this.nodeIds = request.nodeIds;
            this.regionId = request.regionId;
        } 

        /**
         * <p>The cooldown time between batches.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder batchInterval(Integer batchInterval) {
            this.putQueryParameter("BatchInterval", batchInterval);
            this.batchInterval = batchInterval;
            return this;
        }

        /**
         * <p>The number of nodes to take offline concurrently per batch.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder batchSize(Integer batchSize) {
            this.putQueryParameter("BatchSize", batchSize);
            this.batchSize = batchSize;
            return this;
        }

        /**
         * <p>The cluster ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>c-b933c5aac8fe****</p>
         */
        public Builder clusterId(String clusterId) {
            this.putQueryParameter("ClusterId", clusterId);
            this.clusterId = clusterId;
            return this;
        }

        /**
         * <p>The number of nodes to scale in. The value must be less than the number of active nodes in the current node group.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder decreaseNodeCount(Integer decreaseNodeCount) {
            this.putQueryParameter("DecreaseNodeCount", decreaseNodeCount);
            this.decreaseNodeCount = decreaseNodeCount;
            return this;
        }

        /**
         * <p>The node group ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ng-869471354ecd****</p>
         */
        public Builder nodeGroupId(String nodeGroupId) {
            this.putQueryParameter("NodeGroupId", nodeGroupId);
            this.nodeGroupId = nodeGroupId;
            return this;
        }

        /**
         * <p>The array of node IDs. Valid values for N: 1 to 500.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;i-bp1cudc25w2bfwl5****&quot;]</p>
         */
        public Builder nodeIds(java.util.List<String> nodeIds) {
            this.putQueryParameter("NodeIds", nodeIds);
            this.nodeIds = nodeIds;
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

        @Override
        public DecreaseNodesRequest build() {
            return new DecreaseNodesRequest(this);
        } 

    } 

}
