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
 * {@link CreateVpcEndpointRequest} extends {@link RequestModel}
 *
 * <p>CreateVpcEndpointRequest</p>
 */
public class CreateVpcEndpointRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AddressIpVersion")
    private String addressIpVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CrossRegionBandwidth")
    private Integer crossRegionBandwidth;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndpointDescription")
    private String endpointDescription;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndpointName")
    private String endpointName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndpointType")
    private String endpointType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LinkType")
    private String linkType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PolicyDocument")
    private String policyDocument;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProtectedEnabled")
    private Boolean protectedEnabled;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceConfigurationId")
    private String resourceConfigurationId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityGroupId")
    private java.util.List<String> securityGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServiceId")
    private String serviceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServiceName")
    private String serviceName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServiceRegionId")
    private String serviceRegionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Tag")
    private java.util.List<Tag> tag;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VpcId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String vpcId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Zone")
    private java.util.List<Zone> zone;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ZoneAffinityEnabled")
    private Boolean zoneAffinityEnabled;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ZonePrivateIpAddressCount")
    private Long zonePrivateIpAddressCount;

    private CreateVpcEndpointRequest(Builder builder) {
        super(builder);
        this.addressIpVersion = builder.addressIpVersion;
        this.clientToken = builder.clientToken;
        this.crossRegionBandwidth = builder.crossRegionBandwidth;
        this.dryRun = builder.dryRun;
        this.endpointDescription = builder.endpointDescription;
        this.endpointName = builder.endpointName;
        this.endpointType = builder.endpointType;
        this.linkType = builder.linkType;
        this.policyDocument = builder.policyDocument;
        this.protectedEnabled = builder.protectedEnabled;
        this.regionId = builder.regionId;
        this.resourceConfigurationId = builder.resourceConfigurationId;
        this.resourceGroupId = builder.resourceGroupId;
        this.securityGroupId = builder.securityGroupId;
        this.serviceId = builder.serviceId;
        this.serviceName = builder.serviceName;
        this.serviceRegionId = builder.serviceRegionId;
        this.tag = builder.tag;
        this.vpcId = builder.vpcId;
        this.zone = builder.zone;
        this.zoneAffinityEnabled = builder.zoneAffinityEnabled;
        this.zonePrivateIpAddressCount = builder.zonePrivateIpAddressCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateVpcEndpointRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return addressIpVersion
     */
    public String getAddressIpVersion() {
        return this.addressIpVersion;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return crossRegionBandwidth
     */
    public Integer getCrossRegionBandwidth() {
        return this.crossRegionBandwidth;
    }

    /**
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    /**
     * @return endpointDescription
     */
    public String getEndpointDescription() {
        return this.endpointDescription;
    }

    /**
     * @return endpointName
     */
    public String getEndpointName() {
        return this.endpointName;
    }

    /**
     * @return endpointType
     */
    public String getEndpointType() {
        return this.endpointType;
    }

    /**
     * @return linkType
     */
    public String getLinkType() {
        return this.linkType;
    }

    /**
     * @return policyDocument
     */
    public String getPolicyDocument() {
        return this.policyDocument;
    }

    /**
     * @return protectedEnabled
     */
    public Boolean getProtectedEnabled() {
        return this.protectedEnabled;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return resourceConfigurationId
     */
    public String getResourceConfigurationId() {
        return this.resourceConfigurationId;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return securityGroupId
     */
    public java.util.List<String> getSecurityGroupId() {
        return this.securityGroupId;
    }

    /**
     * @return serviceId
     */
    public String getServiceId() {
        return this.serviceId;
    }

    /**
     * @return serviceName
     */
    public String getServiceName() {
        return this.serviceName;
    }

    /**
     * @return serviceRegionId
     */
    public String getServiceRegionId() {
        return this.serviceRegionId;
    }

    /**
     * @return tag
     */
    public java.util.List<Tag> getTag() {
        return this.tag;
    }

    /**
     * @return vpcId
     */
    public String getVpcId() {
        return this.vpcId;
    }

    /**
     * @return zone
     */
    public java.util.List<Zone> getZone() {
        return this.zone;
    }

    /**
     * @return zoneAffinityEnabled
     */
    public Boolean getZoneAffinityEnabled() {
        return this.zoneAffinityEnabled;
    }

    /**
     * @return zonePrivateIpAddressCount
     */
    public Long getZonePrivateIpAddressCount() {
        return this.zonePrivateIpAddressCount;
    }

    public static final class Builder extends Request.Builder<CreateVpcEndpointRequest, Builder> {
        private String addressIpVersion; 
        private String clientToken; 
        private Integer crossRegionBandwidth; 
        private Boolean dryRun; 
        private String endpointDescription; 
        private String endpointName; 
        private String endpointType; 
        private String linkType; 
        private String policyDocument; 
        private Boolean protectedEnabled; 
        private String regionId; 
        private String resourceConfigurationId; 
        private String resourceGroupId; 
        private java.util.List<String> securityGroupId; 
        private String serviceId; 
        private String serviceName; 
        private String serviceRegionId; 
        private java.util.List<Tag> tag; 
        private String vpcId; 
        private java.util.List<Zone> zone; 
        private Boolean zoneAffinityEnabled; 
        private Long zonePrivateIpAddressCount; 

        private Builder() {
            super();
        } 

        private Builder(CreateVpcEndpointRequest request) {
            super(request);
            this.addressIpVersion = request.addressIpVersion;
            this.clientToken = request.clientToken;
            this.crossRegionBandwidth = request.crossRegionBandwidth;
            this.dryRun = request.dryRun;
            this.endpointDescription = request.endpointDescription;
            this.endpointName = request.endpointName;
            this.endpointType = request.endpointType;
            this.linkType = request.linkType;
            this.policyDocument = request.policyDocument;
            this.protectedEnabled = request.protectedEnabled;
            this.regionId = request.regionId;
            this.resourceConfigurationId = request.resourceConfigurationId;
            this.resourceGroupId = request.resourceGroupId;
            this.securityGroupId = request.securityGroupId;
            this.serviceId = request.serviceId;
            this.serviceName = request.serviceName;
            this.serviceRegionId = request.serviceRegionId;
            this.tag = request.tag;
            this.vpcId = request.vpcId;
            this.zone = request.zone;
            this.zoneAffinityEnabled = request.zoneAffinityEnabled;
            this.zonePrivateIpAddressCount = request.zonePrivateIpAddressCount;
        } 

        /**
         * <p>The IP version. Valid values:</p>
         * <ul>
         * <li><strong>IPv4</strong>: IPv4 (default).</li>
         * <li><strong>DualStack</strong>: dual-stack.<blockquote>
         * <p>To use a dual-stack endpoint, both the connected endpoint service and the VPC where the endpoint resides must support dual-stack.</p>
         * </blockquote>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>IPv4</p>
         */
        public Builder addressIpVersion(String addressIpVersion) {
            this.putQueryParameter("AddressIpVersion", addressIpVersion);
            this.addressIpVersion = addressIpVersion;
            return this;
        }

        /**
         * <p>The client token that is used to ensure the idempotence of the request.</p>
         * <p>You can generate the value from your client. Make sure that the value is unique across different requests. The <strong>ClientToken</strong> parameter supports only ASCII characters.</p>
         * 
         * <strong>example:</strong>
         * <p>0c593ea1-3bea-11e9-b96b-88e9fe637760</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The cross-region bandwidth. This parameter is required only when the endpoint and the endpoint service are in different regions. Unit: Mbit/s. Valid values:</p>
         * <ul>
         * <li><strong>Default value</strong>: 1000 for cross-region connections within the Chinese mainland, and 100 for other regions.</li>
         * <li><strong>Minimum value</strong>: 100.</li>
         * <li><strong>Maximum value</strong>: limited by the quota of the current account. For more information, see <a href="https://www.alibabacloud.com/help/en/privatelink/quotas-and-limits">Quotas and limits</a>.<blockquote>
         * <p>To specify this parameter, make sure that you are creating a cross-region endpoint.</p>
         * </blockquote>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        public Builder crossRegionBandwidth(Integer crossRegionBandwidth) {
            this.putQueryParameter("CrossRegionBandwidth", crossRegionBandwidth);
            this.crossRegionBandwidth = crossRegionBandwidth;
            return this;
        }

        /**
         * <p>Specifies whether to only perform a dry run for the request. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: performs a dry run for the request without creating the endpoint. The system checks whether required parameters are specified, the request format, and service limits. If the request fails the dry run, the corresponding error is returned. If the request passes the dry run, the <code>DryRunOperation</code> error code is returned.</li>
         * <li><strong>false</strong> (default): sends a normal request. If the request passes the dry run, an HTTP 2xx status code is returned and the operation is performed.</li>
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
         * <p>The description of the endpoint.</p>
         * <p>The description must be 2 to 256 characters in length and cannot start with <code>http://</code> or <code>https://</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>This is my Endpoint.</p>
         */
        public Builder endpointDescription(String endpointDescription) {
            this.putQueryParameter("EndpointDescription", endpointDescription);
            this.endpointDescription = endpointDescription;
            return this;
        }

        /**
         * <p>The name of the endpoint.</p>
         * <p>The name must be 2 to 128 characters in length and start with a letter or a Chinese character. It can contain digits, hyphens (-), and underscores (_).</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder endpointName(String endpointName) {
            this.putQueryParameter("EndpointName", endpointName);
            this.endpointName = endpointName;
            return this;
        }

        /**
         * <p>The endpoint type. Valid values:</p>
         * <ul>
         * <li><p><strong>Interface</strong>: interface endpoint. You can add service resources of the Application Load Balancer (ALB), Classic Load Balancer (CLB), and Network Load Balancer (NLB) types.</p>
         * </li>
         * <li><p><strong>Reverse</strong>: reverse endpoint. You can add a VPC NAT gateway as a service resource.</p>
         * </li>
         * <li><p><strong>GatewayLoadBalancer</strong>: Gateway Load Balancer endpoint (GWLBe). You can add a Gateway Load Balancer (GWLB) as a service resource.</p>
         * </li>
         * </ul>
         * <blockquote>
         * <p>Services that support reverse endpoints are provided only by Alibaba Cloud and ecosystem partners. By default, you cannot create them yourself. To create one, contact your account manager.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>Interface</p>
         */
        public Builder endpointType(String endpointType) {
            this.putQueryParameter("EndpointType", endpointType);
            this.endpointType = endpointType;
            return this;
        }

        /**
         * LinkType.
         */
        public Builder linkType(String linkType) {
            this.putQueryParameter("LinkType", linkType);
            this.linkType = linkType;
            return this;
        }

        /**
         * <p>The RAM access policy. For more information about policy definitions, see <a href="https://help.aliyun.com/document_detail/93738.html">Policy elements</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;Version&quot;: &quot;1&quot;,
         *   &quot;Statement&quot;: [
         *     {
         *       &quot;Effect&quot;: &quot;Allow&quot;,
         *       &quot;Action&quot;: [
         *         &quot;oss:List*&quot;,
         *         &quot;oss:PutObject&quot;,
         *         &quot;oss:GetObject&quot;
         *       ],
         *       &quot;Resource&quot;: [
         *         &quot;acs:oss:oss-<em>:</em>:pvl-policy-test/policy-test.txt&quot;
         *       ],
         *       &quot;Principal&quot;: {
         *         &quot;RAM&quot;: [
         *           &quot;acs:ram::14199xxxxxx:*&quot;
         *         ]
         *       }
         *     }
         *   ]
         * }</p>
         */
        public Builder policyDocument(String policyDocument) {
            this.putQueryParameter("PolicyDocument", policyDocument);
            this.policyDocument = policyDocument;
            return this;
        }

        /**
         * <p>Specifies whether to enable managed protection. This parameter takes effect only when you use STS to call the operation. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: enables managed protection. After managed protection is enabled, only the user who created the endpoint can modify or delete the endpoint by using STS.</li>
         * <li><strong>false</strong> (default): disables managed protection.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder protectedEnabled(Boolean protectedEnabled) {
            this.putQueryParameter("ProtectedEnabled", protectedEnabled);
            this.protectedEnabled = protectedEnabled;
            return this;
        }

        /**
         * <p>The region ID of the endpoint.</p>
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
         * ResourceConfigurationId.
         */
        public Builder resourceConfigurationId(String resourceConfigurationId) {
            this.putQueryParameter("ResourceConfigurationId", resourceConfigurationId);
            this.resourceConfigurationId = resourceConfigurationId;
            return this;
        }

        /**
         * <p>The resource group ID.</p>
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
         * <p>The list of security groups that are associated with the endpoint elastic network interface (ENI).</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;sg-bp1****o5nq&quot;]</p>
         */
        public Builder securityGroupId(java.util.List<String> securityGroupId) {
            this.putQueryParameter("SecurityGroupId", securityGroupId);
            this.securityGroupId = securityGroupId;
            return this;
        }

        /**
         * <p>The ID of the endpoint service that is associated with the endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>epsrv-hp3xdsq46ael67lo****</p>
         */
        public Builder serviceId(String serviceId) {
            this.putQueryParameter("ServiceId", serviceId);
            this.serviceId = serviceId;
            return this;
        }

        /**
         * <p>The name of the endpoint service that is associated with the endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>com.aliyuncs.privatelink.cn-huhehaote.epsrv-hp3vpx8yqxblby3i****</p>
         */
        public Builder serviceName(String serviceName) {
            this.putQueryParameter("ServiceName", serviceName);
            this.serviceName = serviceName;
            return this;
        }

        /**
         * <p>The region ID of the endpoint service. The default value is the current region, which is the region where you create the endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-huhehaote</p>
         */
        public Builder serviceRegionId(String serviceRegionId) {
            this.putQueryParameter("ServiceRegionId", serviceRegionId);
            this.serviceRegionId = serviceRegionId;
            return this;
        }

        /**
         * <p>The list of tags.</p>
         */
        public Builder tag(java.util.List<Tag> tag) {
            this.putQueryParameter("Tag", tag);
            this.tag = tag;
            return this;
        }

        /**
         * <p>The ID of the VPC to which the endpoint belongs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-hp356stwkxg3fn2xe****</p>
         */
        public Builder vpcId(String vpcId) {
            this.putQueryParameter("VpcId", vpcId);
            this.vpcId = vpcId;
            return this;
        }

        /**
         * <p>The list of endpoint zones. The specified zones must be supported by the endpoint service. Otherwise, the EndpointServiceNotSupportedZone error is returned.</p>
         */
        public Builder zone(java.util.List<Zone> zone) {
            this.putQueryParameter("Zone", zone);
            this.zone = zone;
            return this;
        }

        /**
         * <p>Specifies whether to support nearest access resolution for the endpoint domain name of the connected service. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: yes.</li>
         * <li><strong>false</strong> (default): no.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder zoneAffinityEnabled(Boolean zoneAffinityEnabled) {
            this.putQueryParameter("ZoneAffinityEnabled", zoneAffinityEnabled);
            this.zoneAffinityEnabled = zoneAffinityEnabled;
            return this;
        }

        /**
         * <p>The number of private IP addresses for the endpoint elastic network interface (ENI) in each zone. Valid value: <strong>1</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder zonePrivateIpAddressCount(Long zonePrivateIpAddressCount) {
            this.putQueryParameter("ZonePrivateIpAddressCount", zonePrivateIpAddressCount);
            this.zonePrivateIpAddressCount = zonePrivateIpAddressCount;
            return this;
        }

        @Override
        public CreateVpcEndpointRequest build() {
            return new CreateVpcEndpointRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateVpcEndpointRequest} extends {@link TeaModel}
     *
     * <p>CreateVpcEndpointRequest</p>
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
             * <p>The tag key.</p>
             * 
             * <strong>example:</strong>
             * <p>env</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The tag value.</p>
             * 
             * <strong>example:</strong>
             * <p>prod</p>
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
    /**
     * 
     * {@link CreateVpcEndpointRequest} extends {@link TeaModel}
     *
     * <p>CreateVpcEndpointRequest</p>
     */
    public static class Zone extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Ipv6Address")
        private String ipv6Address;

        @com.aliyun.core.annotation.NameInMap("VSwitchId")
        private String vSwitchId;

        @com.aliyun.core.annotation.NameInMap("ZoneId")
        private String zoneId;

        @com.aliyun.core.annotation.NameInMap("ip")
        private String ip;

        private Zone(Builder builder) {
            this.ipv6Address = builder.ipv6Address;
            this.vSwitchId = builder.vSwitchId;
            this.zoneId = builder.zoneId;
            this.ip = builder.ip;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Zone create() {
            return builder().build();
        }

        /**
         * @return ipv6Address
         */
        public String getIpv6Address() {
            return this.ipv6Address;
        }

        /**
         * @return vSwitchId
         */
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        /**
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        /**
         * @return ip
         */
        public String getIp() {
            return this.ip;
        }

        public static final class Builder {
            private String ipv6Address; 
            private String vSwitchId; 
            private String zoneId; 
            private String ip; 

            private Builder() {
            } 

            private Builder(Zone model) {
                this.ipv6Address = model.ipv6Address;
                this.vSwitchId = model.vSwitchId;
                this.zoneId = model.zoneId;
                this.ip = model.ip;
            } 

            /**
             * <p>The IPv6 address of the elastic network interface (ENI) in the specified endpoint zone.</p>
             * <blockquote>
             * <p>You can specify this parameter only when the AddressIpVersion property is set to DualStack.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>2408:4005:34d:<strong><strong>:a58b:62a3:6b55:</strong></strong></p>
             */
            public Builder ipv6Address(String ipv6Address) {
                this.ipv6Address = ipv6Address;
                return this;
            }

            /**
             * <p>The vSwitch in the zone where you want to create an endpoint elastic network interface (ENI). You can specify up to 10 vSwitches.</p>
             * 
             * <strong>example:</strong>
             * <p>vsw-hp3uf6045ljdhd5zr****</p>
             */
            public Builder vSwitchId(String vSwitchId) {
                this.vSwitchId = vSwitchId;
                return this;
            }

            /**
             * <p>The zone of the endpoint.</p>
             * <p>You can specify up to 10 zones.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-huhehaote-b</p>
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            /**
             * <p>The IPv4 address of the elastic network interface (ENI) in the specified endpoint zone.</p>
             * 
             * <strong>example:</strong>
             * <p>192.168.XX.XX</p>
             */
            public Builder ip(String ip) {
                this.ip = ip;
                return this;
            }

            public Zone build() {
                return new Zone(this);
            } 

        } 

    }
}
