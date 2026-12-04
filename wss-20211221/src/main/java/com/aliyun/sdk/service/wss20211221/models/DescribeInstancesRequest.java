// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.wss20211221.models;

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
 * {@link DescribeInstancesRequest} extends {@link RequestModel}
 *
 * <p>DescribeInstancesRequest</p>
 */
public class DescribeInstancesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceIds")
    private java.util.List<String> instanceIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NoResourceId")
    private Boolean noResourceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PropertyKeyList")
    private java.util.List<String> propertyKeyList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceIds")
    private java.util.List<String> resourceIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String resourceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StateList")
    private java.util.List<String> stateList;

    private DescribeInstancesRequest(Builder builder) {
        super(builder);
        this.instanceIds = builder.instanceIds;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.noResourceId = builder.noResourceId;
        this.propertyKeyList = builder.propertyKeyList;
        this.resourceIds = builder.resourceIds;
        this.resourceType = builder.resourceType;
        this.stateList = builder.stateList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeInstancesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return instanceIds
     */
    public java.util.List<String> getInstanceIds() {
        return this.instanceIds;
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
     * @return noResourceId
     */
    public Boolean getNoResourceId() {
        return this.noResourceId;
    }

    /**
     * @return propertyKeyList
     */
    public java.util.List<String> getPropertyKeyList() {
        return this.propertyKeyList;
    }

    /**
     * @return resourceIds
     */
    public java.util.List<String> getResourceIds() {
        return this.resourceIds;
    }

    /**
     * @return resourceType
     */
    public String getResourceType() {
        return this.resourceType;
    }

    /**
     * @return stateList
     */
    public java.util.List<String> getStateList() {
        return this.stateList;
    }

    public static final class Builder extends Request.Builder<DescribeInstancesRequest, Builder> {
        private java.util.List<String> instanceIds; 
        private Integer maxResults; 
        private String nextToken; 
        private Boolean noResourceId; 
        private java.util.List<String> propertyKeyList; 
        private java.util.List<String> resourceIds; 
        private String resourceType; 
        private java.util.List<String> stateList; 

        private Builder() {
            super();
        } 

        private Builder(DescribeInstancesRequest request) {
            super(request);
            this.instanceIds = request.instanceIds;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.noResourceId = request.noResourceId;
            this.propertyKeyList = request.propertyKeyList;
            this.resourceIds = request.resourceIds;
            this.resourceType = request.resourceType;
            this.stateList = request.stateList;
        } 

        /**
         * <p>The list of sold instance IDs. This parameter is used to specify the instances for the current operation.</p>
         */
        public Builder instanceIds(java.util.List<String> instanceIds) {
            this.putQueryParameter("InstanceIds", instanceIds);
            this.instanceIds = instanceIds;
            return this;
        }

        /**
         * <p>The maximum number of entries to return per query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("MaxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token for the paged query. Leave this parameter empty for the first query. For subsequent queries, pass the NextToken value returned in the previous response as is. Do not construct or decode the value.</p>
         * 
         * <strong>example:</strong>
         * <p>AAAAAV3MpHK1AP0pfERHZN5pu6k=</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>Specifies whether to query only instances that are not associated with a business resource ID. Valid values:</p>
         * <ul>
         * <li>true: Queries only unassociated instances.</li>
         * <li>false or not specified: Does not filter by this condition.</li>
         * </ul>
         */
        public Builder noResourceId(Boolean noResourceId) {
            this.putQueryParameter("NoResourceId", noResourceId);
            this.noResourceId = noResourceId;
            return this;
        }

        /**
         * <p>The list of instance property names for filtering.</p>
         */
        public Builder propertyKeyList(java.util.List<String> propertyKeyList) {
            this.putQueryParameter("PropertyKeyList", propertyKeyList);
            this.propertyKeyList = propertyKeyList;
            return this;
        }

        /**
         * <p>The list of associated business resource IDs.</p>
         */
        public Builder resourceIds(java.util.List<String> resourceIds) {
            this.putQueryParameter("ResourceIds", resourceIds);
            this.resourceIds = resourceIds;
            return this;
        }

        /**
         * <p>The resource type. For example, CorePackage indicates a core-hour package. The value must be the same as the resource type of the target instance.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CreditPackage</p>
         */
        public Builder resourceType(String resourceType) {
            this.putQueryParameter("ResourceType", resourceType);
            this.resourceType = resourceType;
            return this;
        }

        /**
         * <p>The list of instance statuses for filtering. Valid values: NORMAL, DELETED, PENDING, EXPIRED, and ARCHIVED. ARCHIVED indicates the historical archived status.</p>
         */
        public Builder stateList(java.util.List<String> stateList) {
            this.putQueryParameter("StateList", stateList);
            this.stateList = stateList;
            return this;
        }

        @Override
        public DescribeInstancesRequest build() {
            return new DescribeInstancesRequest(this);
        } 

    } 

}
