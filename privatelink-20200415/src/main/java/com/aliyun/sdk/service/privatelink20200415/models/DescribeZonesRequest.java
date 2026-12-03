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
 * {@link DescribeZonesRequest} extends {@link RequestModel}
 *
 * <p>DescribeZonesRequest</p>
 */
public class DescribeZonesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CrossRegion")
    private Boolean crossRegion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CrossRegionSide")
    private String crossRegionSide;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServiceResourceType")
    private String serviceResourceType;

    private DescribeZonesRequest(Builder builder) {
        super(builder);
        this.crossRegion = builder.crossRegion;
        this.crossRegionSide = builder.crossRegionSide;
        this.regionId = builder.regionId;
        this.serviceResourceType = builder.serviceResourceType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeZonesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return crossRegion
     */
    public Boolean getCrossRegion() {
        return this.crossRegion;
    }

    /**
     * @return crossRegionSide
     */
    public String getCrossRegionSide() {
        return this.crossRegionSide;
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

    public static final class Builder extends Request.Builder<DescribeZonesRequest, Builder> {
        private Boolean crossRegion; 
        private String crossRegionSide; 
        private String regionId; 
        private String serviceResourceType; 

        private Builder() {
            super();
        } 

        private Builder(DescribeZonesRequest request) {
            super(request);
            this.crossRegion = request.crossRegion;
            this.crossRegionSide = request.crossRegionSide;
            this.regionId = request.regionId;
            this.serviceResourceType = request.serviceResourceType;
        } 

        /**
         * <p>Specifies whether this is a cross-region scenario. Default value: false.</p>
         * <p>Set CrossRegion to true and use it together with CrossRegionSide in the following scenarios:</p>
         * <ul>
         * <li><p><strong>As a service consumer</strong>: You need to create a cross-region endpoint to connect to an endpoint service in another region. To query the zones in the current region that support cross-region endpoints, set CrossRegion to true and CrossRegionSide to Endpoint.</p>
         * </li>
         * <li><p><strong>As a service provider</strong>: You need to share an endpoint service across regions with service consumers in other regions. To query the zones in the current region that support cross-region sharing, set CrossRegion to true and CrossRegionSide to EndpointService.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder crossRegion(Boolean crossRegion) {
            this.putQueryParameter("CrossRegion", crossRegion);
            this.crossRegion = crossRegion;
            return this;
        }

        /**
         * <p>Specifies whether to query the zone active status for the initiator side or the service side in a cross-region connection. Valid values:</p>
         * <ul>
         * <li><strong>Endpoint</strong> (default): endpoint.</li>
         * <li><strong>EndpointService</strong>: endpoint service.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter takes effect only when CrossRegion is set to true.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>EndpointService</p>
         */
        public Builder crossRegionSide(String crossRegionSide) {
            this.putQueryParameter("CrossRegionSide", crossRegionSide);
            this.crossRegionSide = crossRegionSide;
            return this;
        }

        /**
         * <p>The region ID of the zones. You can call the <a href="https://help.aliyun.com/document_detail/120468.html">DescribeRegions</a> operation to query region IDs.</p>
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
         * <p>The zone active status of PrivateLink in a region depends on the EPS resource type. You can specify the EPS resource type when querying the list of zones supported by PrivateLink. Valid values:</p>
         * <ul>
         * <li><strong>slb</strong> (default): the EPS resource type is Classic Load Balancing (CLB).</li>
         * <li><strong>alb</strong>: the EPS resource type is Application Load Balancing (ALB).</li>
         * <li><strong>nlb</strong>: the EPS resource type is Network Load Balancing (NLB).</li>
         * <li><strong>gwlb</strong>: the EPS resource type is Gateway Load Balancer (GWLB).</li>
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
        public DescribeZonesRequest build() {
            return new DescribeZonesRequest(this);
        } 

    } 

}
