// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.vpcipam20230228.models;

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
 * {@link CreateIpamPoolRequest} extends {@link RequestModel}
 *
 * <p>CreateIpamPoolRequest</p>
 */
public class CreateIpamPoolRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AllocationDefaultCidrMask")
    private Integer allocationDefaultCidrMask;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AllocationMaxCidrMask")
    private Integer allocationMaxCidrMask;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AllocationMinCidrMask")
    private Integer allocationMinCidrMask;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AutoImport")
    private Boolean autoImport;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IpVersion")
    private String ipVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IpamPoolDescription")
    private String ipamPoolDescription;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IpamPoolName")
    private String ipamPoolName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IpamScopeId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String ipamScopeId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Ipv6Isp")
    private String ipv6Isp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Ipv6NetworkBorderGroup")
    private String ipv6NetworkBorderGroup;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerAccount")
    private String ownerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PoolRegionId")
    private String poolRegionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceIpamPoolId")
    private String sourceIpamPoolId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Tag")
    private java.util.List<Tag> tag;

    private CreateIpamPoolRequest(Builder builder) {
        super(builder);
        this.allocationDefaultCidrMask = builder.allocationDefaultCidrMask;
        this.allocationMaxCidrMask = builder.allocationMaxCidrMask;
        this.allocationMinCidrMask = builder.allocationMinCidrMask;
        this.autoImport = builder.autoImport;
        this.clientToken = builder.clientToken;
        this.dryRun = builder.dryRun;
        this.ipVersion = builder.ipVersion;
        this.ipamPoolDescription = builder.ipamPoolDescription;
        this.ipamPoolName = builder.ipamPoolName;
        this.ipamScopeId = builder.ipamScopeId;
        this.ipv6Isp = builder.ipv6Isp;
        this.ipv6NetworkBorderGroup = builder.ipv6NetworkBorderGroup;
        this.ownerAccount = builder.ownerAccount;
        this.ownerId = builder.ownerId;
        this.poolRegionId = builder.poolRegionId;
        this.regionId = builder.regionId;
        this.resourceGroupId = builder.resourceGroupId;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.sourceIpamPoolId = builder.sourceIpamPoolId;
        this.tag = builder.tag;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateIpamPoolRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return allocationDefaultCidrMask
     */
    public Integer getAllocationDefaultCidrMask() {
        return this.allocationDefaultCidrMask;
    }

    /**
     * @return allocationMaxCidrMask
     */
    public Integer getAllocationMaxCidrMask() {
        return this.allocationMaxCidrMask;
    }

    /**
     * @return allocationMinCidrMask
     */
    public Integer getAllocationMinCidrMask() {
        return this.allocationMinCidrMask;
    }

    /**
     * @return autoImport
     */
    public Boolean getAutoImport() {
        return this.autoImport;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    /**
     * @return ipVersion
     */
    public String getIpVersion() {
        return this.ipVersion;
    }

    /**
     * @return ipamPoolDescription
     */
    public String getIpamPoolDescription() {
        return this.ipamPoolDescription;
    }

    /**
     * @return ipamPoolName
     */
    public String getIpamPoolName() {
        return this.ipamPoolName;
    }

    /**
     * @return ipamScopeId
     */
    public String getIpamScopeId() {
        return this.ipamScopeId;
    }

    /**
     * @return ipv6Isp
     */
    public String getIpv6Isp() {
        return this.ipv6Isp;
    }

    /**
     * @return ipv6NetworkBorderGroup
     */
    public String getIpv6NetworkBorderGroup() {
        return this.ipv6NetworkBorderGroup;
    }

    /**
     * @return ownerAccount
     */
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    /**
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
    }

    /**
     * @return poolRegionId
     */
    public String getPoolRegionId() {
        return this.poolRegionId;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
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
     * @return sourceIpamPoolId
     */
    public String getSourceIpamPoolId() {
        return this.sourceIpamPoolId;
    }

    /**
     * @return tag
     */
    public java.util.List<Tag> getTag() {
        return this.tag;
    }

    public static final class Builder extends Request.Builder<CreateIpamPoolRequest, Builder> {
        private Integer allocationDefaultCidrMask; 
        private Integer allocationMaxCidrMask; 
        private Integer allocationMinCidrMask; 
        private Boolean autoImport; 
        private String clientToken; 
        private Boolean dryRun; 
        private String ipVersion; 
        private String ipamPoolDescription; 
        private String ipamPoolName; 
        private String ipamScopeId; 
        private String ipv6Isp; 
        private String ipv6NetworkBorderGroup; 
        private String ownerAccount; 
        private Long ownerId; 
        private String poolRegionId; 
        private String regionId; 
        private String resourceGroupId; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private String sourceIpamPoolId; 
        private java.util.List<Tag> tag; 

        private Builder() {
            super();
        } 

        private Builder(CreateIpamPoolRequest request) {
            super(request);
            this.allocationDefaultCidrMask = request.allocationDefaultCidrMask;
            this.allocationMaxCidrMask = request.allocationMaxCidrMask;
            this.allocationMinCidrMask = request.allocationMinCidrMask;
            this.autoImport = request.autoImport;
            this.clientToken = request.clientToken;
            this.dryRun = request.dryRun;
            this.ipVersion = request.ipVersion;
            this.ipamPoolDescription = request.ipamPoolDescription;
            this.ipamPoolName = request.ipamPoolName;
            this.ipamScopeId = request.ipamScopeId;
            this.ipv6Isp = request.ipv6Isp;
            this.ipv6NetworkBorderGroup = request.ipv6NetworkBorderGroup;
            this.ownerAccount = request.ownerAccount;
            this.ownerId = request.ownerId;
            this.poolRegionId = request.poolRegionId;
            this.regionId = request.regionId;
            this.resourceGroupId = request.resourceGroupId;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.sourceIpamPoolId = request.sourceIpamPoolId;
            this.tag = request.tag;
        } 

        /**
         * <p>The default network mask for allocations from the IPAM pool.</p>
         * <blockquote>
         * <p>Valid values for an IPv4 network mask: <strong>0</strong> to <strong>32</strong>. Valid values for an IPv6 network mask: <strong>0</strong> to <strong>128</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>28</p>
         */
        public Builder allocationDefaultCidrMask(Integer allocationDefaultCidrMask) {
            this.putQueryParameter("AllocationDefaultCidrMask", allocationDefaultCidrMask);
            this.allocationDefaultCidrMask = allocationDefaultCidrMask;
            return this;
        }

        /**
         * <p>The maximum network mask for allocations from the IPAM pool.</p>
         * <blockquote>
         * <p>Valid values for an IPv4 network mask: <strong>0</strong> to <strong>32</strong>. Valid values for an IPv6 network mask: <strong>0</strong> to <strong>128</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>32</p>
         */
        public Builder allocationMaxCidrMask(Integer allocationMaxCidrMask) {
            this.putQueryParameter("AllocationMaxCidrMask", allocationMaxCidrMask);
            this.allocationMaxCidrMask = allocationMaxCidrMask;
            return this;
        }

        /**
         * <p>The minimum network mask for allocations from the IPAM pool.</p>
         * <blockquote>
         * <p>Valid values for an IPv4 network mask: <strong>0</strong> to <strong>32</strong>. Valid values for an IPv6 network mask: <strong>0</strong> to <strong>128</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        public Builder allocationMinCidrMask(Integer allocationMinCidrMask) {
            this.putQueryParameter("AllocationMinCidrMask", allocationMinCidrMask);
            this.allocationMinCidrMask = allocationMinCidrMask;
            return this;
        }

        /**
         * <p>Specifies whether to enable the automatic import feature for the pool.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder autoImport(Boolean autoImport) {
            this.putQueryParameter("AutoImport", autoImport);
            this.autoImport = autoImport;
            return this;
        }

        /**
         * <p>The client token that is used to ensure the idempotence of the request. You can use the client to generate the value, but you must make sure that the value is unique among different requests. The client token can contain only ASCII characters.</p>
         * <blockquote>
         * <p>If you do not specify this parameter, the system automatically uses the RequestId of the API request as the client token. The RequestId of each API request is different.</p>
         * </blockquote>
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
         * <p>Specifies whether to only precheck the request. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: The system prechecks the request without creating the IPAM pool. The system checks whether required parameters are specified, the request format, and the instance status. If the request fails the precheck, the corresponding error is returned. If the request passes the precheck, the DryRunOperation error code is returned.</li>
         * <li><strong>false</strong> (default): The system sends a normal request. If the request passes the precheck, the system returns an HTTP 2xx status code and performs the operation.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder dryRun(Boolean dryRun) {
            this.putQueryParameter("DryRun", dryRun);
            this.dryRun = dryRun;
            return this;
        }

        /**
         * <p>The IP version. Valid values:</p>
         * <ul>
         * <li><p><strong>IPv4</strong>: IPv4.</p>
         * </li>
         * <li><p><strong>IPv6</strong>: IPv6.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>IPv4</p>
         */
        public Builder ipVersion(String ipVersion) {
            this.putQueryParameter("IpVersion", ipVersion);
            this.ipVersion = ipVersion;
            return this;
        }

        /**
         * <p>The description of the IPAM pool.</p>
         * <p>The description must be 1 to 256 characters in length, and must start with a letter or a Chinese character. It cannot start with <code>http://</code> or <code>https://</code>. If you do not specify this parameter, the description is empty.</p>
         * 
         * <strong>example:</strong>
         * <p>test description</p>
         */
        public Builder ipamPoolDescription(String ipamPoolDescription) {
            this.putQueryParameter("IpamPoolDescription", ipamPoolDescription);
            this.ipamPoolDescription = ipamPoolDescription;
            return this;
        }

        /**
         * <p>The name of the IPAM pool.</p>
         * <p>The name must be 1 to 128 characters in length and cannot start with <code>http://</code> or <code>https://</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>abc</p>
         */
        public Builder ipamPoolName(String ipamPoolName) {
            this.putQueryParameter("IpamPoolName", ipamPoolName);
            this.ipamPoolName = ipamPoolName;
            return this;
        }

        /**
         * <p>The instance ID of the IPAM scope.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ipam-scope-glfmcyldpm8lsy****</p>
         */
        public Builder ipamScopeId(String ipamScopeId) {
            this.putQueryParameter("IpamScopeId", ipamScopeId);
            this.ipamScopeId = ipamScopeId;
            return this;
        }

        /**
         * <p>The ISP type of the IPv6 CIDR block. This parameter takes effect only for public IPv6 pools. Valid values:</p>
         * <ul>
         * <li><strong>BGP</strong> (default): Alibaba Cloud BGP IPv6.</li>
         * <li><strong>ChinaMobile</strong>: China Mobile (single line).</li>
         * <li><strong>ChinaUnicom</strong>: China Unicom (single line).</li>
         * <li><strong>ChinaTelecom</strong>: China Telecom (single line).</li>
         * </ul>
         * <blockquote>
         * <p>If you are granted permissions to use single-line bandwidth, you can set this parameter to <strong>ChinaTelecom</strong>, <strong>ChinaUnicom</strong>, or <strong>ChinaMobile</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>BGP</p>
         */
        public Builder ipv6Isp(String ipv6Isp) {
            this.putQueryParameter("Ipv6Isp", ipv6Isp);
            this.ipv6Isp = ipv6Isp;
            return this;
        }

        /**
         * <p>The network border group of the IPv6 CIDR block. This parameter takes effect only for public IPv6 pools.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder ipv6NetworkBorderGroup(String ipv6NetworkBorderGroup) {
            this.putQueryParameter("Ipv6NetworkBorderGroup", ipv6NetworkBorderGroup);
            this.ipv6NetworkBorderGroup = ipv6NetworkBorderGroup;
            return this;
        }

        /**
         * OwnerAccount.
         */
        public Builder ownerAccount(String ownerAccount) {
            this.putQueryParameter("OwnerAccount", ownerAccount);
            this.ownerAccount = ownerAccount;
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
         * <p>The region where the IPAM pool takes effect.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder poolRegionId(String poolRegionId) {
            this.putQueryParameter("PoolRegionId", poolRegionId);
            this.poolRegionId = poolRegionId;
            return this;
        }

        /**
         * <p>The ID of the hosted region for IPAM. You can call the <a href="https://help.aliyun.com/document_detail/36063.html">DescribeRegions</a> operation to query region IDs.</p>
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
         * <p>The ID of the resource group to which the IPAM pool belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfmxazb4ph6aiy****</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.putQueryParameter("ResourceGroupId", resourceGroupId);
            this.resourceGroupId = resourceGroupId;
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
         * <p>The instance ID of the source IPAM pool.</p>
         * <blockquote>
         * <p>If you do not specify this parameter, the pool to be created is a parent pool.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>ipam-pool-6rcq3tobayc20t****</p>
         */
        public Builder sourceIpamPoolId(String sourceIpamPoolId) {
            this.putQueryParameter("SourceIpamPoolId", sourceIpamPoolId);
            this.sourceIpamPoolId = sourceIpamPoolId;
            return this;
        }

        /**
         * <p>The tags.</p>
         */
        public Builder tag(java.util.List<Tag> tag) {
            this.putQueryParameter("Tag", tag);
            this.tag = tag;
            return this;
        }

        @Override
        public CreateIpamPoolRequest build() {
            return new CreateIpamPoolRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateIpamPoolRequest} extends {@link TeaModel}
     *
     * <p>CreateIpamPoolRequest</p>
     */
    public static class Tag extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Tag(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tag create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String value; 

            private Builder() {
            } 

            private Builder(Tag model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The tag key of the resource. You can specify up to 20 tag keys. The tag key cannot be an empty string.</p>
             * <p>The tag key can be up to 64 characters in length, and must start with a letter or a Chinese character. It can contain digits, periods (.), underscores (_), and hyphens (-). It cannot start with <code>aliyun</code> or <code>acs:</code>, and cannot contain <code>http://</code> or <code>https://</code>.</p>
             * <blockquote>
             * <p>You must specify at least one of the <strong>ResourceId.N</strong> and <strong>Tag.N</strong> (<strong>Tag.N.Key</strong> and <strong>Tag.N.Value</strong>) parameters.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>FinanceDept</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The tag value of the resource. You can specify up to 20 tag values. The tag value can be an empty string.</p>
             * <p>The tag value can be up to 128 characters in length and cannot contain <code>http://</code> or <code>https://</code>.</p>
             * <blockquote>
             * <p>You must specify at least one of the <strong>ResourceId.N</strong> and <strong>Tag.N</strong> (<strong>Tag.N.Key</strong> and <strong>Tag.N.Value</strong>) parameters.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>FinanceJoshua</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Tag build() {
                return new Tag(this);
            } 

        } 

    }
}
