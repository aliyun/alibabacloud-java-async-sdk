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
 * {@link CreateNatGatewayRequest} extends {@link RequestModel}
 *
 * <p>CreateNatGatewayRequest</p>
 */
public class CreateNatGatewayRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AccessMode")
    private AccessMode accessMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AutoPay")
    private Boolean autoPay;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AvailabilityMode")
    private String availabilityMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Duration")
    private String duration;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EipBindMode")
    private String eipBindMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IcmpReplyEnabled")
    private Boolean icmpReplyEnabled;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceChargeType")
    private String instanceChargeType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InternetChargeType")
    private String internetChargeType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Ipv4Prefix")
    private String ipv4Prefix;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Ipv6Config")
    private Ipv6Config ipv6Config;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NatIp")
    private String natIp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NatType")
    private String natType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NetworkType")
    private String networkType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerAccount")
    private String ownerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PricingCycle")
    private String pricingCycle;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PrivateLinkEnabled")
    private Boolean privateLinkEnabled;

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
    @com.aliyun.core.annotation.NameInMap("SecurityProtectionEnabled")
    @Deprecated
    private Boolean securityProtectionEnabled;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Spec")
    private String spec;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Tag")
    private java.util.List<Tag> tag;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VSwitchId")
    private String vSwitchId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VpcId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String vpcId;

    private CreateNatGatewayRequest(Builder builder) {
        super(builder);
        this.accessMode = builder.accessMode;
        this.autoPay = builder.autoPay;
        this.availabilityMode = builder.availabilityMode;
        this.clientToken = builder.clientToken;
        this.description = builder.description;
        this.duration = builder.duration;
        this.eipBindMode = builder.eipBindMode;
        this.icmpReplyEnabled = builder.icmpReplyEnabled;
        this.instanceChargeType = builder.instanceChargeType;
        this.internetChargeType = builder.internetChargeType;
        this.ipv4Prefix = builder.ipv4Prefix;
        this.ipv6Config = builder.ipv6Config;
        this.name = builder.name;
        this.natIp = builder.natIp;
        this.natType = builder.natType;
        this.networkType = builder.networkType;
        this.ownerAccount = builder.ownerAccount;
        this.ownerId = builder.ownerId;
        this.pricingCycle = builder.pricingCycle;
        this.privateLinkEnabled = builder.privateLinkEnabled;
        this.regionId = builder.regionId;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.securityProtectionEnabled = builder.securityProtectionEnabled;
        this.spec = builder.spec;
        this.tag = builder.tag;
        this.vSwitchId = builder.vSwitchId;
        this.vpcId = builder.vpcId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateNatGatewayRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessMode
     */
    public AccessMode getAccessMode() {
        return this.accessMode;
    }

    /**
     * @return autoPay
     */
    public Boolean getAutoPay() {
        return this.autoPay;
    }

    /**
     * @return availabilityMode
     */
    public String getAvailabilityMode() {
        return this.availabilityMode;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return duration
     */
    public String getDuration() {
        return this.duration;
    }

    /**
     * @return eipBindMode
     */
    public String getEipBindMode() {
        return this.eipBindMode;
    }

    /**
     * @return icmpReplyEnabled
     */
    public Boolean getIcmpReplyEnabled() {
        return this.icmpReplyEnabled;
    }

    /**
     * @return instanceChargeType
     */
    public String getInstanceChargeType() {
        return this.instanceChargeType;
    }

    /**
     * @return internetChargeType
     */
    public String getInternetChargeType() {
        return this.internetChargeType;
    }

    /**
     * @return ipv4Prefix
     */
    public String getIpv4Prefix() {
        return this.ipv4Prefix;
    }

    /**
     * @return ipv6Config
     */
    public Ipv6Config getIpv6Config() {
        return this.ipv6Config;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return natIp
     */
    public String getNatIp() {
        return this.natIp;
    }

    /**
     * @return natType
     */
    public String getNatType() {
        return this.natType;
    }

    /**
     * @return networkType
     */
    public String getNetworkType() {
        return this.networkType;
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
     * @return pricingCycle
     */
    public String getPricingCycle() {
        return this.pricingCycle;
    }

    /**
     * @return privateLinkEnabled
     */
    public Boolean getPrivateLinkEnabled() {
        return this.privateLinkEnabled;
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
     * @return securityProtectionEnabled
     */
    public Boolean getSecurityProtectionEnabled() {
        return this.securityProtectionEnabled;
    }

    /**
     * @return spec
     */
    public String getSpec() {
        return this.spec;
    }

    /**
     * @return tag
     */
    public java.util.List<Tag> getTag() {
        return this.tag;
    }

    /**
     * @return vSwitchId
     */
    public String getVSwitchId() {
        return this.vSwitchId;
    }

    /**
     * @return vpcId
     */
    public String getVpcId() {
        return this.vpcId;
    }

    public static final class Builder extends Request.Builder<CreateNatGatewayRequest, Builder> {
        private AccessMode accessMode; 
        private Boolean autoPay; 
        private String availabilityMode; 
        private String clientToken; 
        private String description; 
        private String duration; 
        private String eipBindMode; 
        private Boolean icmpReplyEnabled; 
        private String instanceChargeType; 
        private String internetChargeType; 
        private String ipv4Prefix; 
        private Ipv6Config ipv6Config; 
        private String name; 
        private String natIp; 
        private String natType; 
        private String networkType; 
        private String ownerAccount; 
        private Long ownerId; 
        private String pricingCycle; 
        private Boolean privateLinkEnabled; 
        private String regionId; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private Boolean securityProtectionEnabled; 
        private String spec; 
        private java.util.List<Tag> tag; 
        private String vSwitchId; 
        private String vpcId; 

        private Builder() {
            super();
        } 

        private Builder(CreateNatGatewayRequest request) {
            super(request);
            this.accessMode = request.accessMode;
            this.autoPay = request.autoPay;
            this.availabilityMode = request.availabilityMode;
            this.clientToken = request.clientToken;
            this.description = request.description;
            this.duration = request.duration;
            this.eipBindMode = request.eipBindMode;
            this.icmpReplyEnabled = request.icmpReplyEnabled;
            this.instanceChargeType = request.instanceChargeType;
            this.internetChargeType = request.internetChargeType;
            this.ipv4Prefix = request.ipv4Prefix;
            this.ipv6Config = request.ipv6Config;
            this.name = request.name;
            this.natIp = request.natIp;
            this.natType = request.natType;
            this.networkType = request.networkType;
            this.ownerAccount = request.ownerAccount;
            this.ownerId = request.ownerId;
            this.pricingCycle = request.pricingCycle;
            this.privateLinkEnabled = request.privateLinkEnabled;
            this.regionId = request.regionId;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.securityProtectionEnabled = request.securityProtectionEnabled;
            this.spec = request.spec;
            this.tag = request.tag;
            this.vSwitchId = request.vSwitchId;
            this.vpcId = request.vpcId;
        } 

        /**
         * <p>The access mode for reverse access to the VPC NAT gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>MULTI_BINDED</p>
         */
        public Builder accessMode(AccessMode accessMode) {
            String accessModeShrink = shrink(accessMode, "AccessMode", "json");
            this.putQueryParameter("AccessMode", accessModeShrink);
            this.accessMode = accessMode;
            return this;
        }

        /**
         * <p>Subscription Internet NAT gateways are no longer available for purchase. This parameter is no longer used.</p>
         * <blockquote>
         * <p>Notice:  This parameter is deprecated.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder autoPay(Boolean autoPay) {
            this.putQueryParameter("AutoPay", autoPay);
            this.autoPay = autoPay;
            return this;
        }

        /**
         * <p>The disaster recovery type of the NAT gateway. Valid values:</p>
         * <ul>
         * <li><strong>CrossAZ</strong>: cross-zone disaster recovery.</li>
         * <li><strong>SingleAZ</strong>: single-zone disaster recovery.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CrossAZ</p>
         */
        public Builder availabilityMode(String availabilityMode) {
            this.putQueryParameter("AvailabilityMode", availabilityMode);
            this.availabilityMode = availabilityMode;
            return this;
        }

        /**
         * <p>The client token that is used to ensure the idempotence of the request.</p>
         * <p>You can use the client to generate the value, and you must ensure that the value is unique among different requests.</p>
         * <blockquote>
         * <p>If you do not specify this parameter, the system automatically uses the <strong>RequestId</strong> of the API request as the <strong>ClientToken</strong>. The <strong>RequestId</strong> of each API request may be different.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>5A2CFF0E-5718-45B5-9D4D-70B3FF3898</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The description of the NAT gateway.</p>
         * <p>The description can be left empty or be 2 to 256 characters in length. It cannot start with <code>http://</code> or <code>https://</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>testnat</p>
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>Subscription Internet NAT gateways are no longer available for purchase. This parameter is no longer used.</p>
         * 
         * <strong>example:</strong>
         * <p>Invalid parameter</p>
         */
        public Builder duration(String duration) {
            this.putQueryParameter("Duration", duration);
            this.duration = duration;
            return this;
        }

        /**
         * <p>The EIP attach pattern of the NAT gateway. Valid values:</p>
         * <ul>
         * <li><strong>MULTI_BINDED</strong> (default): multi-EIP to network interface controller (NIC) pattern.</li>
         * <li><strong>NAT</strong>: standard EIP pattern, which is compatible with IPv4 gateways.<blockquote>
         * <p>When the EIP attach pattern of the NAT gateway is set to the standard EIP pattern, the EIP occupies a private IP address of the vSwitch to which the NAT gateway belongs. Make sure that the vSwitch has sufficient private IP addresses. If the vSwitch does not have available idle private IP addresses, you cannot attach new EIPs. When the EIP attach pattern of the NAT gateway is set to the standard EIP pattern, the NAT gateway supports a maximum of 50 EIPs to be attached.</p>
         * </blockquote>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>MULTI_BINDED</p>
         */
        public Builder eipBindMode(String eipBindMode) {
            this.putQueryParameter("EipBindMode", eipBindMode);
            this.eipBindMode = eipBindMode;
            return this;
        }

        /**
         * <p>Specifies whether to enable ICMP echo reply. Valid values:</p>
         * <ul>
         * <li><strong>true</strong> (default): enables ICMP echo reply.</li>
         * <li><strong>false</strong>: disables ICMP echo reply.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder icmpReplyEnabled(Boolean icmpReplyEnabled) {
            this.putQueryParameter("IcmpReplyEnabled", icmpReplyEnabled);
            this.icmpReplyEnabled = icmpReplyEnabled;
            return this;
        }

        /**
         * <p>The billing method of the NAT gateway. Valid values:</p>
         * <p><strong>PostPaid</strong> (default): pay-as-you-go.</p>
         * <p>For more information, see <a href="https://help.aliyun.com/document_detail/48126.html">Billing of Internet NAT gateways</a> and <a href="https://help.aliyun.com/document_detail/270913.html">Billing of VPC NAT gateways</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>PostPaid</p>
         */
        public Builder instanceChargeType(String instanceChargeType) {
            this.putQueryParameter("InstanceChargeType", instanceChargeType);
            this.instanceChargeType = instanceChargeType;
            return this;
        }

        /**
         * <p>The metering method of the NAT gateway. Valid values: <strong>PayByLcu</strong>: pay-by-LCU.</p>
         * 
         * <strong>example:</strong>
         * <p>PayByLcu</p>
         */
        public Builder internetChargeType(String internetChargeType) {
            this.putQueryParameter("InternetChargeType", internetChargeType);
            this.internetChargeType = internetChargeType;
            return this;
        }

        /**
         * <p>The IP prefix CIDR block that is used to create NAT IP addresses in batches. Use an unassigned reserved CIDR block in the vSwitch to which the NAT gateway belongs.</p>
         * <blockquote>
         * <p>This parameter takes effect only for VPC NAT gateways.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>192.168.0.0/28</p>
         */
        public Builder ipv4Prefix(String ipv4Prefix) {
            this.putQueryParameter("Ipv4Prefix", ipv4Prefix);
            this.ipv4Prefix = ipv4Prefix;
            return this;
        }

        /**
         * <p>The IPv6 configuration information.</p>
         */
        public Builder ipv6Config(Ipv6Config ipv6Config) {
            String ipv6ConfigShrink = shrink(ipv6Config, "Ipv6Config", "json");
            this.putQueryParameter("Ipv6Config", ipv6ConfigShrink);
            this.ipv6Config = ipv6Config;
            return this;
        }

        /**
         * <p>The name of the NAT gateway.</p>
         * <p>The name must be 2 to 128 characters in length, and must start with a letter or Chinese character. It can contain digits, underscores (_), and hyphens (-).</p>
         * <p>If you do not specify this parameter, the system creates a default name for the NAT gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>fortest</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The private IP address that is allocated to the NAT gateway. Use an unallocated IP address in the vSwitch CIDR block to which the NAT gateway belongs. If this parameter is left empty, an IP address is randomly allocated.</p>
         * <blockquote>
         * <p>This parameter takes effect only for VPC NAT gateways.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>192.168.0.2</p>
         */
        public Builder natIp(String natIp) {
            this.putQueryParameter("NatIp", natIp);
            this.natIp = natIp;
            return this;
        }

        /**
         * <p>The type of the NAT gateway. Valid values: <strong>Enhanced</strong>: enhanced NAT gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>Enhanced</p>
         */
        public Builder natType(String natType) {
            this.putQueryParameter("NatType", natType);
            this.natType = natType;
            return this;
        }

        /**
         * <p>The type of the NAT gateway that you want to create. Valid values:</p>
         * <ul>
         * <li><p><strong>internet</strong>: Internet NAT gateway.</p>
         * </li>
         * <li><p><strong>intranet</strong>: VPC NAT gateway.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>internet</p>
         */
        public Builder networkType(String networkType) {
            this.putQueryParameter("NetworkType", networkType);
            this.networkType = networkType;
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
         * <p>Subscription Internet NAT gateways are no longer available for purchase. This parameter is no longer used.</p>
         * 
         * <strong>example:</strong>
         * <p>Invalid parameter</p>
         */
        public Builder pricingCycle(String pricingCycle) {
            this.putQueryParameter("PricingCycle", pricingCycle);
            this.pricingCycle = pricingCycle;
            return this;
        }

        /**
         * <p>Specifies whether to enable PrivateLink. Valid values:</p>
         * <ul>
         * <li><p>true: enables PrivateLink.</p>
         * </li>
         * <li><p>false (default): disables PrivateLink.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder privateLinkEnabled(Boolean privateLinkEnabled) {
            this.putQueryParameter("PrivateLinkEnabled", privateLinkEnabled);
            this.privateLinkEnabled = privateLinkEnabled;
            return this;
        }

        /**
         * <p>The region ID of the NAT gateway.</p>
         * <p>You can call the <a href="https://help.aliyun.com/document_detail/36063.html">DescribeRegions</a> operation to query the region ID.</p>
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
         * <p>Specifies whether to enable the firewall feature. Valid values:</p>
         * <ul>
         * <li><strong>false</strong> (default): disables the firewall feature.<blockquote>
         * <p>Notice:  This parameter is deprecated.</p>
         * </blockquote>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder securityProtectionEnabled(Boolean securityProtectionEnabled) {
            this.putQueryParameter("SecurityProtectionEnabled", securityProtectionEnabled);
            this.securityProtectionEnabled = securityProtectionEnabled;
            return this;
        }

        /**
         * <p>Subscription Internet NAT gateways are no longer available for purchase. This parameter is no longer used.</p>
         * 
         * <strong>example:</strong>
         * <p>Invalid parameter</p>
         */
        public Builder spec(String spec) {
            this.putQueryParameter("Spec", spec);
            this.spec = spec;
            return this;
        }

        /**
         * <p>The list of tags.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;Key&quot;:&quot;test-demo&quot;,&quot;Value&quot;:&quot;test-demo-5fe0f0de68&quot;}]</p>
         */
        public Builder tag(java.util.List<Tag> tag) {
            this.putQueryParameter("Tag", tag);
            this.tag = tag;
            return this;
        }

        /**
         * <p>The ID of the vSwitch to which the NAT gateway belongs.</p>
         * <p>When you create a NAT gateway, you must specify the vSwitch to which the NAT gateway belongs. The system allocates an idle private IP address from the vSwitch to the NAT gateway.</p>
         * <ul>
         * <li><p>If you want to create a NAT gateway in an existing vSwitch, make sure that the zone to which the vSwitch belongs supports NAT gateways and the vSwitch has available IP addresses.</p>
         * </li>
         * <li><p>If you have not created a vSwitch, create a vSwitch in a zone that supports NAT gateways, and then specify the vSwitch to which the NAT gateway belongs.</p>
         * </li>
         * </ul>
         * <blockquote>
         * <p>You can call the <a href="https://api.aliyun.com/document/Vpc/2016-04-28/ListEnhanhcedNatGatewayAvailableZones">ListEnhanhcedNatGatewayAvailableZones</a> operation to query the zones that support NAT gateways, and call the <a href="https://help.aliyun.com/document_detail/35748.html">DescribeVSwitches</a> operation to query the available IP address count in a vSwitch.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1e3se98n9fq8hle****</p>
         */
        public Builder vSwitchId(String vSwitchId) {
            this.putQueryParameter("VSwitchId", vSwitchId);
            this.vSwitchId = vSwitchId;
            return this;
        }

        /**
         * <p>The ID of the VPC where you want to create the NAT gateway.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-bp1di7uewzmtvfuq8****</p>
         */
        public Builder vpcId(String vpcId) {
            this.putQueryParameter("VpcId", vpcId);
            this.vpcId = vpcId;
            return this;
        }

        @Override
        public CreateNatGatewayRequest build() {
            return new CreateNatGatewayRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateNatGatewayRequest} extends {@link TeaModel}
     *
     * <p>CreateNatGatewayRequest</p>
     */
    public static class AccessMode extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ModeValue")
        private String modeValue;

        @com.aliyun.core.annotation.NameInMap("TunnelType")
        private String tunnelType;

        private AccessMode(Builder builder) {
            this.modeValue = builder.modeValue;
            this.tunnelType = builder.tunnelType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AccessMode create() {
            return builder().build();
        }

        /**
         * @return modeValue
         */
        public String getModeValue() {
            return this.modeValue;
        }

        /**
         * @return tunnelType
         */
        public String getTunnelType() {
            return this.tunnelType;
        }

        public static final class Builder {
            private String modeValue; 
            private String tunnelType; 

            private Builder() {
            } 

            private Builder(AccessMode model) {
                this.modeValue = model.modeValue;
                this.tunnelType = model.tunnelType;
            } 

            /**
             * <p>The access mode. Valid values:</p>
             * <ul>
             * <li><p><strong>route</strong>: route mode.</p>
             * </li>
             * <li><p><strong>tunnel</strong>: tunnel mode.</p>
             * </li>
             * </ul>
             * <blockquote>
             * <p>When this field is specified, the <strong>PrivateLinkEnabled</strong> field must be set to <strong>true</strong>.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>route</p>
             */
            public Builder modeValue(String modeValue) {
                this.modeValue = modeValue;
                return this;
            }

            /**
             * <p>The tunnel mode type. Valid values:</p>
             * <ul>
             * <li><strong>geneve</strong>: Geneve.</li>
             * </ul>
             * <blockquote>
             * <p>This value is valid only when the access mode is set to tunnel mode.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>geneve</p>
             */
            public Builder tunnelType(String tunnelType) {
                this.tunnelType = tunnelType;
                return this;
            }

            public AccessMode build() {
                return new AccessMode(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateNatGatewayRequest} extends {@link TeaModel}
     *
     * <p>CreateNatGatewayRequest</p>
     */
    public static class Ipv6Config extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Ipv6Enabled")
        private Boolean ipv6Enabled;

        private Ipv6Config(Builder builder) {
            this.ipv6Enabled = builder.ipv6Enabled;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Ipv6Config create() {
            return builder().build();
        }

        /**
         * @return ipv6Enabled
         */
        public Boolean getIpv6Enabled() {
            return this.ipv6Enabled;
        }

        public static final class Builder {
            private Boolean ipv6Enabled; 

            private Builder() {
            } 

            private Builder(Ipv6Config model) {
                this.ipv6Enabled = model.ipv6Enabled;
            } 

            /**
             * <p>Specifies whether to enable IPv6. Valid values:</p>
             * <ul>
             * <li><p><strong>true</strong>: enables IPv6.</p>
             * </li>
             * <li><p><strong>false</strong> (default): disables IPv6.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder ipv6Enabled(Boolean ipv6Enabled) {
                this.ipv6Enabled = ipv6Enabled;
                return this;
            }

            public Ipv6Config build() {
                return new Ipv6Config(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateNatGatewayRequest} extends {@link TeaModel}
     *
     * <p>CreateNatGatewayRequest</p>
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
             * <p>The tag key. When you call the API operation, use the Tag.N.Key format. Valid values of N: 1 to 20. The tag key cannot be an empty string. The tag key can be up to 128 characters in length, and cannot start with aliyun or acs:. It cannot contain http:// or https://.</p>
             * 
             * <strong>example:</strong>
             * <p>TestKey</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The tag value. When you call the API operation, use the Tag.N.Value format. Valid values of N: 1 to 20. The tag value cannot be an empty string. The tag value can be up to 128 characters in length, and cannot start with aliyun or acs:. It cannot contain http:// or https://.</p>
             * 
             * <strong>example:</strong>
             * <p>TestValue</p>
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
