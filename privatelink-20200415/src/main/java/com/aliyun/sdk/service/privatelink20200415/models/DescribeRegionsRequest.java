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
 * {@link DescribeRegionsRequest} extends {@link RequestModel}
 *
 * <p>DescribeRegionsRequest</p>
 */
public class DescribeRegionsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServiceResourceType")
    private String serviceResourceType;

    private DescribeRegionsRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.serviceResourceType = builder.serviceResourceType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeRegionsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return serviceResourceType
     */
    public String getServiceResourceType() {
        return this.serviceResourceType;
    }

    public static final class Builder extends Request.Builder<DescribeRegionsRequest, Builder> {
        private String regionId; 
        private String serviceResourceType; 

        private Builder() {
            super();
        } 

        private Builder(DescribeRegionsRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.serviceResourceType = request.serviceResourceType;
        } 

        /**
         * <p>The region ID.</p>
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
         * <p>The EPS resource type. The regions supported by PrivateLink vary based on the EPS resource type. You can specify an EPS resource type when you query the regions supported by PrivateLink. Valid values:</p>
         * <ul>
         * <li><p><strong>slb</strong> (default): Classic Load Balancer (CLB) for load balancing.</p>
         * </li>
         * <li><p><strong>alb</strong>: Application Load Balancer (ALB) for load balancing.</p>
         * </li>
         * <li><p><strong>nlb</strong>: Network Load Balancer (NLB) for load balancing.</p>
         * </li>
         * <li><p><strong>gwlb</strong>: Gateway Load Balancer (GWLB) for load balancing.</p>
         * </li>
         * <li><p><strong>ALL</strong>: All the preceding EPS resource types.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>slb</p>
         */
        public Builder serviceResourceType(String serviceResourceType) {
            this.putQueryParameter("ServiceResourceType", serviceResourceType);
            this.serviceResourceType = serviceResourceType;
            return this;
        }

        @Override
        public DescribeRegionsRequest build() {
            return new DescribeRegionsRequest(this);
        } 

    } 

}
