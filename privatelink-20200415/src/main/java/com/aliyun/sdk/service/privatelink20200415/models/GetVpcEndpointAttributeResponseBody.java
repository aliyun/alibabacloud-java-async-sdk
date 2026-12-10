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
 * {@link GetVpcEndpointAttributeResponseBody} extends {@link TeaModel}
 *
 * <p>GetVpcEndpointAttributeResponseBody</p>
 */
public class GetVpcEndpointAttributeResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AddressIpVersion")
    private String addressIpVersion;

    @com.aliyun.core.annotation.NameInMap("Bandwidth")
    private Integer bandwidth;

    @com.aliyun.core.annotation.NameInMap("ConnectionStatus")
    private String connectionStatus;

    @com.aliyun.core.annotation.NameInMap("CreateTime")
    private String createTime;

    @com.aliyun.core.annotation.NameInMap("CrossRegionBandwidth")
    private Integer crossRegionBandwidth;

    @com.aliyun.core.annotation.NameInMap("EndpointBusinessStatus")
    private String endpointBusinessStatus;

    @com.aliyun.core.annotation.NameInMap("EndpointDescription")
    private String endpointDescription;

    @com.aliyun.core.annotation.NameInMap("EndpointDomain")
    private String endpointDomain;

    @com.aliyun.core.annotation.NameInMap("EndpointId")
    private String endpointId;

    @com.aliyun.core.annotation.NameInMap("EndpointName")
    private String endpointName;

    @com.aliyun.core.annotation.NameInMap("EndpointStatus")
    private String endpointStatus;

    @com.aliyun.core.annotation.NameInMap("EndpointType")
    private String endpointType;

    @com.aliyun.core.annotation.NameInMap("LinkType")
    private String linkType;

    @com.aliyun.core.annotation.NameInMap("Payer")
    private String payer;

    @com.aliyun.core.annotation.NameInMap("PolicyDocument")
    private String policyDocument;

    @com.aliyun.core.annotation.NameInMap("ProtectedEnabled")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean protectedEnabled;

    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("ResourceConfigurationId")
    private String resourceConfigurationId;

    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.NameInMap("ResourceOwner")
    private Boolean resourceOwner;

    @com.aliyun.core.annotation.NameInMap("ServiceId")
    private String serviceId;

    @com.aliyun.core.annotation.NameInMap("ServiceName")
    private String serviceName;

    @com.aliyun.core.annotation.NameInMap("ServiceRegionId")
    private String serviceRegionId;

    @com.aliyun.core.annotation.NameInMap("VpcId")
    private String vpcId;

    @com.aliyun.core.annotation.NameInMap("ZoneAffinityEnabled")
    private Boolean zoneAffinityEnabled;

    @com.aliyun.core.annotation.NameInMap("ZonePrivateIpAddressCount")
    private Long zonePrivateIpAddressCount;

    private GetVpcEndpointAttributeResponseBody(Builder builder) {
        this.addressIpVersion = builder.addressIpVersion;
        this.bandwidth = builder.bandwidth;
        this.connectionStatus = builder.connectionStatus;
        this.createTime = builder.createTime;
        this.crossRegionBandwidth = builder.crossRegionBandwidth;
        this.endpointBusinessStatus = builder.endpointBusinessStatus;
        this.endpointDescription = builder.endpointDescription;
        this.endpointDomain = builder.endpointDomain;
        this.endpointId = builder.endpointId;
        this.endpointName = builder.endpointName;
        this.endpointStatus = builder.endpointStatus;
        this.endpointType = builder.endpointType;
        this.linkType = builder.linkType;
        this.payer = builder.payer;
        this.policyDocument = builder.policyDocument;
        this.protectedEnabled = builder.protectedEnabled;
        this.regionId = builder.regionId;
        this.requestId = builder.requestId;
        this.resourceConfigurationId = builder.resourceConfigurationId;
        this.resourceGroupId = builder.resourceGroupId;
        this.resourceOwner = builder.resourceOwner;
        this.serviceId = builder.serviceId;
        this.serviceName = builder.serviceName;
        this.serviceRegionId = builder.serviceRegionId;
        this.vpcId = builder.vpcId;
        this.zoneAffinityEnabled = builder.zoneAffinityEnabled;
        this.zonePrivateIpAddressCount = builder.zonePrivateIpAddressCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetVpcEndpointAttributeResponseBody create() {
        return builder().build();
    }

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
     * @return bandwidth
     */
    public Integer getBandwidth() {
        return this.bandwidth;
    }

    /**
     * @return connectionStatus
     */
    public String getConnectionStatus() {
        return this.connectionStatus;
    }

    /**
     * @return createTime
     */
    public String getCreateTime() {
        return this.createTime;
    }

    /**
     * @return crossRegionBandwidth
     */
    public Integer getCrossRegionBandwidth() {
        return this.crossRegionBandwidth;
    }

    /**
     * @return endpointBusinessStatus
     */
    public String getEndpointBusinessStatus() {
        return this.endpointBusinessStatus;
    }

    /**
     * @return endpointDescription
     */
    public String getEndpointDescription() {
        return this.endpointDescription;
    }

    /**
     * @return endpointDomain
     */
    public String getEndpointDomain() {
        return this.endpointDomain;
    }

    /**
     * @return endpointId
     */
    public String getEndpointId() {
        return this.endpointId;
    }

    /**
     * @return endpointName
     */
    public String getEndpointName() {
        return this.endpointName;
    }

    /**
     * @return endpointStatus
     */
    public String getEndpointStatus() {
        return this.endpointStatus;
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
     * @return payer
     */
    public String getPayer() {
        return this.payer;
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
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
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
     * @return resourceOwner
     */
    public Boolean getResourceOwner() {
        return this.resourceOwner;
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
     * @return vpcId
     */
    public String getVpcId() {
        return this.vpcId;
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

    public static final class Builder {
        private String addressIpVersion; 
        private Integer bandwidth; 
        private String connectionStatus; 
        private String createTime; 
        private Integer crossRegionBandwidth; 
        private String endpointBusinessStatus; 
        private String endpointDescription; 
        private String endpointDomain; 
        private String endpointId; 
        private String endpointName; 
        private String endpointStatus; 
        private String endpointType; 
        private String linkType; 
        private String payer; 
        private String policyDocument; 
        private Boolean protectedEnabled; 
        private String regionId; 
        private String requestId; 
        private String resourceConfigurationId; 
        private String resourceGroupId; 
        private Boolean resourceOwner; 
        private String serviceId; 
        private String serviceName; 
        private String serviceRegionId; 
        private String vpcId; 
        private Boolean zoneAffinityEnabled; 
        private Long zonePrivateIpAddressCount; 

        private Builder() {
        } 

        private Builder(GetVpcEndpointAttributeResponseBody model) {
            this.addressIpVersion = model.addressIpVersion;
            this.bandwidth = model.bandwidth;
            this.connectionStatus = model.connectionStatus;
            this.createTime = model.createTime;
            this.crossRegionBandwidth = model.crossRegionBandwidth;
            this.endpointBusinessStatus = model.endpointBusinessStatus;
            this.endpointDescription = model.endpointDescription;
            this.endpointDomain = model.endpointDomain;
            this.endpointId = model.endpointId;
            this.endpointName = model.endpointName;
            this.endpointStatus = model.endpointStatus;
            this.endpointType = model.endpointType;
            this.linkType = model.linkType;
            this.payer = model.payer;
            this.policyDocument = model.policyDocument;
            this.protectedEnabled = model.protectedEnabled;
            this.regionId = model.regionId;
            this.requestId = model.requestId;
            this.resourceConfigurationId = model.resourceConfigurationId;
            this.resourceGroupId = model.resourceGroupId;
            this.resourceOwner = model.resourceOwner;
            this.serviceId = model.serviceId;
            this.serviceName = model.serviceName;
            this.serviceRegionId = model.serviceRegionId;
            this.vpcId = model.vpcId;
            this.zoneAffinityEnabled = model.zoneAffinityEnabled;
            this.zonePrivateIpAddressCount = model.zonePrivateIpAddressCount;
        } 

        /**
         * <p>The IP version. Valid values:</p>
         * <ul>
         * <li><p><strong>IPv4</strong>: IPv4.</p>
         * </li>
         * <li><p><strong>DualStack</strong>: Dual-stack.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>IPv4</p>
         */
        public Builder addressIpVersion(String addressIpVersion) {
            this.addressIpVersion = addressIpVersion;
            return this;
        }

        /**
         * <p>The connection bandwidth of the endpoint. Unit: Mbit/s.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        public Builder bandwidth(Integer bandwidth) {
            this.bandwidth = bandwidth;
            return this;
        }

        /**
         * <p>The endpoint connection status. Valid values:</p>
         * <ul>
         * <li><p><strong>Pending</strong>: Updating.</p>
         * </li>
         * <li><p><strong>Connecting</strong>: Connecting.</p>
         * </li>
         * <li><p><strong>Connected</strong>: Connected.</p>
         * </li>
         * <li><p><strong>Disconnecting</strong>: Disconnecting.</p>
         * </li>
         * <li><p><strong>Disconnected</strong>: Disconnected.</p>
         * </li>
         * <li><p><strong>Deleting</strong>: Deleting.</p>
         * </li>
         * <li><p><strong>ServiceDeleted</strong>: The associated endpoint service is deleted.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Connected</p>
         */
        public Builder connectionStatus(String connectionStatus) {
            this.connectionStatus = connectionStatus;
            return this;
        }

        /**
         * <p>The time when the endpoint was created. The time is displayed in UTC and follows the ISO 8601 standard in the YYYY-MM-DDTHH:mm:ssZ format.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-09-24T18:00:07Z</p>
         */
        public Builder createTime(String createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The cross-region bandwidth of the endpoint. Unit: Mbit/s.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        public Builder crossRegionBandwidth(Integer crossRegionBandwidth) {
            this.crossRegionBandwidth = crossRegionBandwidth;
            return this;
        }

        /**
         * <p>The business status of the endpoint. Valid values:</p>
         * <ul>
         * <li><p><strong>Normal</strong>: Normal.</p>
         * </li>
         * <li><p><strong>FinancialLocked</strong>: Locked due to an overdue payment.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Normal</p>
         */
        public Builder endpointBusinessStatus(String endpointBusinessStatus) {
            this.endpointBusinessStatus = endpointBusinessStatus;
            return this;
        }

        /**
         * <p>The description of the endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>This is my Endpoint.</p>
         */
        public Builder endpointDescription(String endpointDescription) {
            this.endpointDescription = endpointDescription;
            return this;
        }

        /**
         * <p>The endpoint domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>ep-hp33b2e43fays7s8****.epsrv-hp3xdsq46ael67lo****.cn-huhehaote.privatelink.aliyuncs.com</p>
         */
        public Builder endpointDomain(String endpointDomain) {
            this.endpointDomain = endpointDomain;
            return this;
        }

        /**
         * <p>The endpoint ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ep-hp33b2e43fays7s8****</p>
         */
        public Builder endpointId(String endpointId) {
            this.endpointId = endpointId;
            return this;
        }

        /**
         * <p>The name of the endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder endpointName(String endpointName) {
            this.endpointName = endpointName;
            return this;
        }

        /**
         * <p>The status of the endpoint. Valid values:</p>
         * <ul>
         * <li><p><strong>Creating</strong>: Creating.</p>
         * </li>
         * <li><p><strong>Active</strong>: Active.</p>
         * </li>
         * <li><p><strong>Pending</strong>: Updating.</p>
         * </li>
         * <li><p><strong>Deleting</strong>: Deleting.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Active</p>
         */
        public Builder endpointStatus(String endpointStatus) {
            this.endpointStatus = endpointStatus;
            return this;
        }

        /**
         * <p>The endpoint type. Valid values:</p>
         * <ul>
         * <li><p><strong>Interface</strong>: Interface endpoint.</p>
         * </li>
         * <li><p><strong>Reverse</strong>: Reverse endpoint.</p>
         * </li>
         * <li><p><strong>GatewayLoadBalancer</strong>: Gateway Load Balancer endpoint.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Interface</p>
         */
        public Builder endpointType(String endpointType) {
            this.endpointType = endpointType;
            return this;
        }

        /**
         * <p>The link type of the cross-region bandwidth for the endpoint. This parameter takes effect only for cross-region endpoints. Valid values:</p>
         * <ul>
         * <li><p><strong>Platinum</strong>: Platinum.</p>
         * </li>
         * <li><p><strong>Gold</strong>: Gold.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Gold</p>
         */
        public Builder linkType(String linkType) {
            this.linkType = linkType;
            return this;
        }

        /**
         * <p>The payer. Valid values:</p>
         * <ul>
         * <li><p><strong>Endpoint</strong>: The service consumer.</p>
         * </li>
         * <li><p><strong>EndpointService</strong>: The service provider.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Endpoint</p>
         */
        public Builder payer(String payer) {
            this.payer = payer;
            return this;
        }

        /**
         * <p>The Resource Access Management (RAM) access policy. For more information about access policy definitions, see <a href="https://help.aliyun.com/document_detail/93738.html">Access policy elements</a>.</p>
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
            this.policyDocument = policyDocument;
            return this;
        }

        /**
         * <p>Indicates whether managed protection is enabled. This takes effect only for Security Token Service (STS) calls. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong>: Enabled. After managed protection is enabled, only the user who created the endpoint can modify or delete the endpoint by using STS.</p>
         * </li>
         * <li><p><strong>false</strong>: Disabled.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         */
        public Builder protectedEnabled(Boolean protectedEnabled) {
            this.protectedEnabled = protectedEnabled;
            return this;
        }

        /**
         * <p>The ID of the region to which the endpoint belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-huhehaote</p>
         */
        public Builder regionId(String regionId) {
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>8D8992C1-6712-423C-BAC5-E5E817484C6B</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The ID of the resource configuration associated with the endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>rcfg-ec1gw8vn30u2kkpr6i3r****</p>
         */
        public Builder resourceConfigurationId(String resourceConfigurationId) {
            this.resourceConfigurationId = resourceConfigurationId;
            return this;
        }

        /**
         * <p>The resource group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfmz7nocpei***</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>Indicates whether the endpoint and the endpoint service belong to the same account. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong>: Yes.</p>
         * </li>
         * <li><p><strong>false</strong>: No.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder resourceOwner(Boolean resourceOwner) {
            this.resourceOwner = resourceOwner;
            return this;
        }

        /**
         * <p>The ID of the endpoint service associated with the endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>epsrv-hp3vpx8yqxblby3i****</p>
         */
        public Builder serviceId(String serviceId) {
            this.serviceId = serviceId;
            return this;
        }

        /**
         * <p>The name of the endpoint service associated with the endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>com.aliyuncs.privatelink.cn-huhehaote.epsrv-hp3xdsq46ael67lo****</p>
         */
        public Builder serviceName(String serviceName) {
            this.serviceName = serviceName;
            return this;
        }

        /**
         * <p>The ID of the region to which the endpoint service associated with the endpoint belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder serviceRegionId(String serviceRegionId) {
            this.serviceRegionId = serviceRegionId;
            return this;
        }

        /**
         * <p>The ID of the virtual private cloud (VPC) to which the endpoint belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-fdfhkjafhjvcvdjf****</p>
         */
        public Builder vpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }

        /**
         * <p>Indicates whether nearest resolution is supported for the endpoint domain name. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong>: Yes.</p>
         * </li>
         * <li><p><strong>false</strong>: No.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder zoneAffinityEnabled(Boolean zoneAffinityEnabled) {
            this.zoneAffinityEnabled = zoneAffinityEnabled;
            return this;
        }

        /**
         * <p>The number of private IP addresses for the elastic network interface (ENI) in each zone. Valid value: <strong>1</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder zonePrivateIpAddressCount(Long zonePrivateIpAddressCount) {
            this.zonePrivateIpAddressCount = zonePrivateIpAddressCount;
            return this;
        }

        public GetVpcEndpointAttributeResponseBody build() {
            return new GetVpcEndpointAttributeResponseBody(this);
        } 

    } 

}
