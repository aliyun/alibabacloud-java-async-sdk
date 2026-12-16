// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.vpc20160428.models;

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
 * {@link RemoveCommonBandwidthPackageIpsRequest} extends {@link RequestModel}
 *
 * <p>RemoveCommonBandwidthPackageIpsRequest</p>
 */
public class RemoveCommonBandwidthPackageIpsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BandwidthPackageId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String bandwidthPackageId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IpInstanceIds")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> ipInstanceIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IpType")
    private String ipType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    private RemoveCommonBandwidthPackageIpsRequest(Builder builder) {
        super(builder);
        this.bandwidthPackageId = builder.bandwidthPackageId;
        this.clientToken = builder.clientToken;
        this.ipInstanceIds = builder.ipInstanceIds;
        this.ipType = builder.ipType;
        this.regionId = builder.regionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RemoveCommonBandwidthPackageIpsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return bandwidthPackageId
     */
    public String getBandwidthPackageId() {
        return this.bandwidthPackageId;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return ipInstanceIds
     */
    public java.util.List<String> getIpInstanceIds() {
        return this.ipInstanceIds;
    }

    /**
     * @return ipType
     */
    public String getIpType() {
        return this.ipType;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    public static final class Builder extends Request.Builder<RemoveCommonBandwidthPackageIpsRequest, Builder> {
        private String bandwidthPackageId; 
        private String clientToken; 
        private java.util.List<String> ipInstanceIds; 
        private String ipType; 
        private String regionId; 

        private Builder() {
            super();
        } 

        private Builder(RemoveCommonBandwidthPackageIpsRequest request) {
            super(request);
            this.bandwidthPackageId = request.bandwidthPackageId;
            this.clientToken = request.clientToken;
            this.ipInstanceIds = request.ipInstanceIds;
            this.ipType = request.ipType;
            this.regionId = request.regionId;
        } 

        /**
         * <p>The ID of the Internet Shared Bandwidth instance from which you want to remove public IP addresses.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cbwp-2ze2ic1xd2qeqk145****</p>
         */
        public Builder bandwidthPackageId(String bandwidthPackageId) {
            this.putQueryParameter("BandwidthPackageId", bandwidthPackageId);
            this.bandwidthPackageId = bandwidthPackageId;
            return this;
        }

        /**
         * <p>The client token that is used to ensure idempotence. To retry a request, use the same ClientToken. To send a different request, use a different ClientToken.</p>
         * 
         * <strong>example:</strong>
         * <p>123e4567-e89b-12d3-a456-426655440000</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The list of IDs of the public IP resource instances to be removed. You can specify up to 10 IDs in each request, and all IDs must correspond to the same resource type specified by IpType.</p>
         * <p>This parameter is required.</p>
         */
        public Builder ipInstanceIds(java.util.List<String> ipInstanceIds) {
            this.putQueryParameter("IpInstanceIds", ipInstanceIds);
            this.ipInstanceIds = ipInstanceIds;
            return this;
        }

        /**
         * <p>The type of the public IP resource to be removed. Valid values:</p>
         * <ul>
         * <li>EIP (default): elastic IP address.</li>
         * <li>VpcIpv6: VPC IPv6 address.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>EIP</p>
         */
        public Builder ipType(String ipType) {
            this.putQueryParameter("IpType", ipType);
            this.ipType = ipType;
            return this;
        }

        /**
         * <p>The region ID of the Internet Shared Bandwidth instance. You can call the DescribeRegions operation to query region IDs.</p>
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
        public RemoveCommonBandwidthPackageIpsRequest build() {
            return new RemoveCommonBandwidthPackageIpsRequest(this);
        } 

    } 

}
