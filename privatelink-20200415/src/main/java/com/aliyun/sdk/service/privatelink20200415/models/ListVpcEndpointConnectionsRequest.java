// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.privatelink20200415.models;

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
 * {@link ListVpcEndpointConnectionsRequest} extends {@link RequestModel}
 *
 * <p>ListVpcEndpointConnectionsRequest</p>
 */
public class ListVpcEndpointConnectionsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ConnectionStatus")
    private String connectionStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndpointId")
    private String endpointId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndpointOwnerId")
    @com.aliyun.core.annotation.Validation()
    private Long endpointOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EniId")
    private String eniId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    @com.aliyun.core.annotation.Validation(maximum = 1000, minimum = 1)
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReplacedResourceId")
    private String replacedResourceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceId")
    private String resourceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServiceId")
    private String serviceId;

    private ListVpcEndpointConnectionsRequest(Builder builder) {
        super(builder);
        this.connectionStatus = builder.connectionStatus;
        this.endpointId = builder.endpointId;
        this.endpointOwnerId = builder.endpointOwnerId;
        this.eniId = builder.eniId;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.regionId = builder.regionId;
        this.replacedResourceId = builder.replacedResourceId;
        this.resourceGroupId = builder.resourceGroupId;
        this.resourceId = builder.resourceId;
        this.serviceId = builder.serviceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListVpcEndpointConnectionsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return connectionStatus
     */
    public String getConnectionStatus() {
        return this.connectionStatus;
    }

    /**
     * @return endpointId
     */
    public String getEndpointId() {
        return this.endpointId;
    }

    /**
     * @return endpointOwnerId
     */
    public Long getEndpointOwnerId() {
        return this.endpointOwnerId;
    }

    /**
     * @return eniId
     */
    public String getEniId() {
        return this.eniId;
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
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return replacedResourceId
     */
    public String getReplacedResourceId() {
        return this.replacedResourceId;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return resourceId
     */
    public String getResourceId() {
        return this.resourceId;
    }

    /**
     * @return serviceId
     */
    public String getServiceId() {
        return this.serviceId;
    }

    public static final class Builder extends Request.Builder<ListVpcEndpointConnectionsRequest, Builder> {
        private String connectionStatus; 
        private String endpointId; 
        private Long endpointOwnerId; 
        private String eniId; 
        private Integer maxResults; 
        private String nextToken; 
        private String regionId; 
        private String replacedResourceId; 
        private String resourceGroupId; 
        private String resourceId; 
        private String serviceId; 

        private Builder() {
            super();
        } 

        private Builder(ListVpcEndpointConnectionsRequest request) {
            super(request);
            this.connectionStatus = request.connectionStatus;
            this.endpointId = request.endpointId;
            this.endpointOwnerId = request.endpointOwnerId;
            this.eniId = request.eniId;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.regionId = request.regionId;
            this.replacedResourceId = request.replacedResourceId;
            this.resourceGroupId = request.resourceGroupId;
            this.resourceId = request.resourceId;
            this.serviceId = request.serviceId;
        } 

        /**
         * <p>The endpoint connection status. Valid values:</p>
         * <ul>
         * <li><p><strong>Pending</strong>: Being modified.</p>
         * </li>
         * <li><p><strong>Connecting</strong>: Connecting.</p>
         * </li>
         * <li><p><strong>Connected</strong>: Connected.</p>
         * </li>
         * <li><p><strong>Disconnecting</strong>: Disconnecting.</p>
         * </li>
         * <li><p><strong>Disconnected</strong>: Disconnected.</p>
         * </li>
         * <li><p><strong>Deleting</strong>: Being deleted.</p>
         * </li>
         * <li><p><strong>ServiceDeleted</strong>: The corresponding endpoint service has been deleted.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Disconnected</p>
         */
        public Builder connectionStatus(String connectionStatus) {
            this.putQueryParameter("ConnectionStatus", connectionStatus);
            this.connectionStatus = connectionStatus;
            return this;
        }

        /**
         * <p>The endpoint ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ep-hp33b2e43fays7s8****</p>
         */
        public Builder endpointId(String endpointId) {
            this.putQueryParameter("EndpointId", endpointId);
            this.endpointId = endpointId;
            return this;
        }

        /**
         * <p>The ID of the account to which the endpoint belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>25346073170691****</p>
         */
        public Builder endpointOwnerId(Long endpointOwnerId) {
            this.putQueryParameter("EndpointOwnerId", endpointOwnerId);
            this.endpointOwnerId = endpointOwnerId;
            return this;
        }

        /**
         * <p>The endpoint elastic network interface (ENI) ID.</p>
         * 
         * <strong>example:</strong>
         * <p>eni-hp32lk0pyv6o94hs****</p>
         */
        public Builder eniId(String eniId) {
            this.putQueryParameter("EniId", eniId);
            this.eniId = eniId;
            return this;
        }

        /**
         * <p>The number of entries per page. Valid values: <strong>1</strong> to <strong>1000</strong>. Default value: <strong>50</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("MaxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>Specifies whether to include a token for the next query. Valid values:</p>
         * <ul>
         * <li>Leave this parameter empty for the first query or if no next query exists.</li>
         * <li>If a next query exists, set this parameter to the NextToken value returned by the previous API call.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>caeba0bbb2be03f84eb48b699f0a4883</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The region ID of the endpoint connections to query.</p>
         * <p>You can call the <a href="https://help.aliyun.com/document_detail/120468.html">DescribeRegions</a> operation to obtain the region ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-huhehaote</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The ID of the service resource that is replaced in a smooth migration of EPS resource scenario.</p>
         * 
         * <strong>example:</strong>
         * <p>lb-hp32z1wp5peaoox2q****</p>
         */
        public Builder replacedResourceId(String replacedResourceId) {
            this.putQueryParameter("ReplacedResourceId", replacedResourceId);
            this.replacedResourceId = replacedResourceId;
            return this;
        }

        /**
         * <p>The resource group ID of the endpoint to query.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfmy*****</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.putQueryParameter("ResourceGroupId", resourceGroupId);
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The service resource ID.</p>
         * 
         * <strong>example:</strong>
         * <p>lb-hp32z1wp5peaoox2q****</p>
         */
        public Builder resourceId(String resourceId) {
            this.putQueryParameter("ResourceId", resourceId);
            this.resourceId = resourceId;
            return this;
        }

        /**
         * <p>The endpoint service ID.</p>
         * 
         * <strong>example:</strong>
         * <p>epsrv-hp3vpx8yqxblby3i****</p>
         */
        public Builder serviceId(String serviceId) {
            this.putQueryParameter("ServiceId", serviceId);
            this.serviceId = serviceId;
            return this;
        }

        @Override
        public ListVpcEndpointConnectionsRequest build() {
            return new ListVpcEndpointConnectionsRequest(this);
        } 

    } 

}
