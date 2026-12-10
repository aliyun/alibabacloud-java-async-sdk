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
 * {@link ListVpcEndpointsResponseBody} extends {@link TeaModel}
 *
 * <p>ListVpcEndpointsResponseBody</p>
 */
public class ListVpcEndpointsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Endpoints")
    private java.util.List<Endpoints> endpoints;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private ListVpcEndpointsResponseBody(Builder builder) {
        this.endpoints = builder.endpoints;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListVpcEndpointsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return endpoints
     */
    public java.util.List<Endpoints> getEndpoints() {
        return this.endpoints;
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
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<Endpoints> endpoints; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListVpcEndpointsResponseBody model) {
            this.endpoints = model.endpoints;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The endpoints.</p>
         */
        public Builder endpoints(java.util.List<Endpoints> endpoints) {
            this.endpoints = endpoints;
            return this;
        }

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token for the next query. Valid values:</p>
         * <ul>
         * <li>If <strong>NextToken</strong> is empty, no next query is required.</li>
         * <li>If <strong>NextToken</strong> is returned, the value indicates the token for the next query.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>caeba0bbb2be03f84eb48b699f0a****</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0ED8D006-F706-4D23-88ED-E11ED28DCAC0</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListVpcEndpointsResponseBody build() {
            return new ListVpcEndpointsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListVpcEndpointsResponseBody} extends {@link TeaModel}
     *
     * <p>ListVpcEndpointsResponseBody</p>
     */
    public static class Tags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Tags(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tags create() {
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

            private Builder(Tags model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The tag key of the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>FinanceDept</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The tag value of the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>FinanceJoshua</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Tags build() {
                return new Tags(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListVpcEndpointsResponseBody} extends {@link TeaModel}
     *
     * <p>ListVpcEndpointsResponseBody</p>
     */
    public static class Endpoints extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AddressIpVersion")
        private String addressIpVersion;

        @com.aliyun.core.annotation.NameInMap("Bandwidth")
        private Long bandwidth;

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

        @com.aliyun.core.annotation.NameInMap("PolicyDocument")
        private String policyDocument;

        @com.aliyun.core.annotation.NameInMap("ProtectedEnabled")
        private Boolean protectedEnabled;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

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

        @com.aliyun.core.annotation.NameInMap("Tags")
        private java.util.List<Tags> tags;

        @com.aliyun.core.annotation.NameInMap("VpcId")
        private String vpcId;

        @com.aliyun.core.annotation.NameInMap("ZoneAffinityEnabled")
        private Boolean zoneAffinityEnabled;

        private Endpoints(Builder builder) {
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
            this.policyDocument = builder.policyDocument;
            this.protectedEnabled = builder.protectedEnabled;
            this.regionId = builder.regionId;
            this.resourceConfigurationId = builder.resourceConfigurationId;
            this.resourceGroupId = builder.resourceGroupId;
            this.resourceOwner = builder.resourceOwner;
            this.serviceId = builder.serviceId;
            this.serviceName = builder.serviceName;
            this.serviceRegionId = builder.serviceRegionId;
            this.tags = builder.tags;
            this.vpcId = builder.vpcId;
            this.zoneAffinityEnabled = builder.zoneAffinityEnabled;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Endpoints create() {
            return builder().build();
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
        public Long getBandwidth() {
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
         * @return tags
         */
        public java.util.List<Tags> getTags() {
            return this.tags;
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

        public static final class Builder {
            private String addressIpVersion; 
            private Long bandwidth; 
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
            private String policyDocument; 
            private Boolean protectedEnabled; 
            private String regionId; 
            private String resourceConfigurationId; 
            private String resourceGroupId; 
            private Boolean resourceOwner; 
            private String serviceId; 
            private String serviceName; 
            private String serviceRegionId; 
            private java.util.List<Tags> tags; 
            private String vpcId; 
            private Boolean zoneAffinityEnabled; 

            private Builder() {
            } 

            private Builder(Endpoints model) {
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
                this.policyDocument = model.policyDocument;
                this.protectedEnabled = model.protectedEnabled;
                this.regionId = model.regionId;
                this.resourceConfigurationId = model.resourceConfigurationId;
                this.resourceGroupId = model.resourceGroupId;
                this.resourceOwner = model.resourceOwner;
                this.serviceId = model.serviceId;
                this.serviceName = model.serviceName;
                this.serviceRegionId = model.serviceRegionId;
                this.tags = model.tags;
                this.vpcId = model.vpcId;
                this.zoneAffinityEnabled = model.zoneAffinityEnabled;
            } 

            /**
             * <p>The IP version. Valid values:</p>
             * <ul>
             * <li><strong>IPv4</strong>: IPv4.</li>
             * <li><strong>DualStack</strong>: dual-stack.</li>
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
            public Builder bandwidth(Long bandwidth) {
                this.bandwidth = bandwidth;
                return this;
            }

            /**
             * <p>The endpoint connection status. Valid values:</p>
             * <ul>
             * <li><p><strong>Pending</strong>: The connection is being modified.</p>
             * </li>
             * <li><p><strong>Connecting</strong>: The endpoint is being connected.</p>
             * </li>
             * <li><p><strong>Connected</strong>: The endpoint is connected.</p>
             * </li>
             * <li><p><strong>Disconnecting</strong>: The endpoint is being disconnected.</p>
             * </li>
             * <li><p><strong>Disconnected</strong>: The endpoint is disconnected.</p>
             * </li>
             * <li><p><strong>Deleting</strong>: The connection is being deleted.</p>
             * </li>
             * <li><p><strong>ServiceDeleted</strong>: The endpoint service corresponding to the endpoint is deleted.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Disconnected</p>
             */
            public Builder connectionStatus(String connectionStatus) {
                this.connectionStatus = connectionStatus;
                return this;
            }

            /**
             * <p>The time when the endpoint was created. The time follows the ISO 8601 standard in the YYYY-MM-DDTHH:mm:ssZ format. The time is displayed in UTC.</p>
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
             * <li><p><strong>Normal</strong>: normal.</p>
             * </li>
             * <li><p><strong>FinancialLocked</strong>: financial lock.</p>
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
             * <p>The domain name of the endpoint.</p>
             * 
             * <strong>example:</strong>
             * <p>ep-hp33b2e43fays7s8****.epsrv-hp3xdsq46ael67lo****.cn-huhehaote.privatelink.aliyuncs.com</p>
             */
            public Builder endpointDomain(String endpointDomain) {
                this.endpointDomain = endpointDomain;
                return this;
            }

            /**
             * <p>The ID of the endpoint.</p>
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
             * <p>The endpoint status. Valid values:</p>
             * <ul>
             * <li><p><strong>Creating</strong>: The endpoint is being created.</p>
             * </li>
             * <li><p><strong>Active</strong>: The endpoint is available.</p>
             * </li>
             * <li><p><strong>Pending</strong>: The endpoint is being modified.</p>
             * </li>
             * <li><p><strong>Deleting</strong>: The endpoint is being deleted.</p>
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
             * <li><p><strong>Interface</strong>: interface endpoint.</p>
             * </li>
             * <li><p><strong>Reverse</strong>: reverse endpoint.</p>
             * </li>
             * <li><p><strong>GatewayLoadBalancer</strong>: Gateway Load Balancer (GWLB) endpoint.</p>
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
             * <p>The cross-region bandwidth link type of the endpoint. This parameter takes effect only for cross-region endpoints. Valid values:</p>
             * <ul>
             * <li>Platinum: Platinum.</li>
             * <li>Gold: Gold.</li>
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
             * <p>The RAM access policy. For more information about access policy definitions, see <a href="https://help.aliyun.com/document_detail/93738.html">Access policy elements</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>{\n  &quot;Version&quot;: &quot;1&quot;,\n  &quot;Statement&quot;: [\n    {\n      &quot;Effect&quot;: &quot;Allow&quot;,\n      &quot;Action&quot;: &quot;<em>&quot;,\n      &quot;Principal&quot;: &quot;</em>&quot;,\n      &quot;Resource&quot;: &quot;*&quot;\n    }\n  ]\n}</p>
             */
            public Builder policyDocument(String policyDocument) {
                this.policyDocument = policyDocument;
                return this;
            }

            /**
             * <p>Specifies whether to enable managed protection. This parameter takes effect only for Security Token Service (STS) calls. Valid values:</p>
             * <ul>
             * <li><p><strong>true</strong>: enabled. After managed protection is enabled, only the user who created the endpoint can modify or delete the endpoint by using STS.</p>
             * </li>
             * <li><p><strong>false</strong>: disabled.</p>
             * </li>
             * </ul>
             */
            public Builder protectedEnabled(Boolean protectedEnabled) {
                this.protectedEnabled = protectedEnabled;
                return this;
            }

            /**
             * <p>The region ID of the endpoint.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-huhehaote</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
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
             * <p>The resource instance ID.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder resourceGroupId(String resourceGroupId) {
                this.resourceGroupId = resourceGroupId;
                return this;
            }

            /**
             * <p>Specifies whether the endpoint and the endpoint service belong to the same account. Valid values:</p>
             * <ul>
             * <li><p><strong>true</strong>: yes.</p>
             * </li>
             * <li><p><strong>false</strong>: no.</p>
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
             * <p>The region ID of the endpoint service associated with the endpoint.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-huhehaote</p>
             */
            public Builder serviceRegionId(String serviceRegionId) {
                this.serviceRegionId = serviceRegionId;
                return this;
            }

            /**
             * <p>The list of tags.</p>
             */
            public Builder tags(java.util.List<Tags> tags) {
                this.tags = tags;
                return this;
            }

            /**
             * <p>The VPC to which the endpoint belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-hp356stwkxg3fn2xe****</p>
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
                return this;
            }

            /**
             * <p>Specifies whether to support nearest access resolution for the endpoint domain name of the connected service. Valid values:</p>
             * <ul>
             * <li><p><strong>true</strong>: yes.</p>
             * </li>
             * <li><p><strong>false</strong>: no.</p>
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

            public Endpoints build() {
                return new Endpoints(this);
            } 

        } 

    }
}
