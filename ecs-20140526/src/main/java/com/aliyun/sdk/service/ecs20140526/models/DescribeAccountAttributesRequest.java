// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ecs20140526.models;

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
 * {@link DescribeAccountAttributesRequest} extends {@link RequestModel}
 *
 * <p>DescribeAccountAttributesRequest</p>
 */
public class DescribeAccountAttributesRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("SourceRegionId")
    private String sourceRegionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AttributeName")
    private java.util.List<String> attributeName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ZoneId")
    private String zoneId;

    private DescribeAccountAttributesRequest(Builder builder) {
        super(builder);
        this.sourceRegionId = builder.sourceRegionId;
        this.attributeName = builder.attributeName;
        this.ownerId = builder.ownerId;
        this.regionId = builder.regionId;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.zoneId = builder.zoneId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAccountAttributesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return sourceRegionId
     */
    public String getSourceRegionId() {
        return this.sourceRegionId;
    }

    /**
     * @return attributeName
     */
    public java.util.List<String> getAttributeName() {
        return this.attributeName;
    }

    /**
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return resourceOwnerAccount
     */
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    /**
     * @return resourceOwnerId
     */
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    /**
     * @return zoneId
     */
    public String getZoneId() {
        return this.zoneId;
    }

    public static final class Builder extends Request.Builder<DescribeAccountAttributesRequest, Builder> {
        private String sourceRegionId; 
        private java.util.List<String> attributeName; 
        private Long ownerId; 
        private String regionId; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private String zoneId; 

        private Builder() {
            super();
        } 

        private Builder(DescribeAccountAttributesRequest request) {
            super(request);
            this.sourceRegionId = request.sourceRegionId;
            this.attributeName = request.attributeName;
            this.ownerId = request.ownerId;
            this.regionId = request.regionId;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.zoneId = request.zoneId;
        } 

        /**
         * SourceRegionId.
         */
        public Builder sourceRegionId(String sourceRegionId) {
            this.putHostParameter("SourceRegionId", sourceRegionId);
            this.sourceRegionId = sourceRegionId;
            return this;
        }

        /**
         * <p>The attribute name of the resource quota to query in the specified region. Valid values of N: 1 to 8. Valid values:</p>
         * <ul>
         * <li><p>instance-network-type: the available network types.</p>
         * </li>
         * <li><p>max-security-groups: the maximum number of security groups.</p>
         * </li>
         * <li><p>max-elastic-network-interfaces: the maximum number of elastic network interface controllers (NICs).</p>
         * </li>
         * <li><p>max-postpaid-instance-vcpu-count: the maximum number of vCPUs for pay-as-you-go instances.</p>
         * </li>
         * <li><p>max-spot-instance-vcpu-count: the maximum number of vCPUs for spot instances.</p>
         * </li>
         * <li><p>used-postpaid-instance-vcpu-count: the number of vCPUs used by pay-as-you-go instances.</p>
         * </li>
         * <li><p>used-spot-instance-vcpu-count: the number of vCPUs used by spot instances.</p>
         * </li>
         * <li><p>max-postpaid-yundisk-capacity: the maximum total capacity of pay-as-you-go disks used as data disks. (This parameter is deprecated.)</p>
         * </li>
         * <li><p>used-postpaid-yundisk-capacity: the used capacity of pay-as-you-go disks used as data disks. (This parameter is deprecated.)</p>
         * </li>
         * <li><p>max-dedicated-hosts: the maximum number of dedicated hosts.</p>
         * </li>
         * <li><p>supported-postpaid-instance-types: the supported pay-as-you-go I/O optimization instance types.</p>
         * </li>
         * <li><p>max-axt-command-count: the maximum number of Cloud Assistant commands.</p>
         * </li>
         * <li><p>max-axt-invocation-daily: the maximum number of Cloud Assistant commands that you can execute per day.</p>
         * </li>
         * <li><p>real-name-authentication: whether the account has completed real-name registration.</p>
         * <blockquote>
         * <p>You can create ECS instances in regions in the Chinese mainland only after you complete real-name registration.</p>
         * </blockquote>
         * </li>
         * <li><p>max-cloud-assistant-activation-count: the maximum number of activation codes for Cloud Assistant managed instances.</p>
         * </li>
         * </ul>
         * <p>Default value: null.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;max-security-groups&quot;]</p>
         */
        public Builder attributeName(java.util.List<String> attributeName) {
            this.putQueryParameter("AttributeName", attributeName);
            this.attributeName = attributeName;
            return this;
        }

        /**
         * OwnerId.
         */
        public Builder ownerId(Long ownerId) {
            this.putQueryParameter("OwnerId", ownerId);
            this.ownerId = ownerId;
            return this;
        }

        /**
         * <p>The region ID. You can call the <a href="https://help.aliyun.com/document_detail/25609.html">DescribeRegions</a> operation to query the most recent region list.</p>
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
         * ResourceOwnerAccount.
         */
        public Builder resourceOwnerAccount(String resourceOwnerAccount) {
            this.putQueryParameter("ResourceOwnerAccount", resourceOwnerAccount);
            this.resourceOwnerAccount = resourceOwnerAccount;
            return this;
        }

        /**
         * ResourceOwnerId.
         */
        public Builder resourceOwnerId(Long resourceOwnerId) {
            this.putQueryParameter("ResourceOwnerId", resourceOwnerId);
            this.resourceOwnerId = resourceOwnerId;
            return this;
        }

        /**
         * <p>The zone ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-b</p>
         */
        public Builder zoneId(String zoneId) {
            this.putQueryParameter("ZoneId", zoneId);
            this.zoneId = zoneId;
            return this;
        }

        @Override
        public DescribeAccountAttributesRequest build() {
            return new DescribeAccountAttributesRequest(this);
        } 

    } 

}
