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
 * {@link ListVpcEndpointServicesResponseBody} extends {@link TeaModel}
 *
 * <p>ListVpcEndpointServicesResponseBody</p>
 */
public class ListVpcEndpointServicesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Services")
    private java.util.List<Services> services;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private ListVpcEndpointServicesResponseBody(Builder builder) {
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.services = builder.services;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListVpcEndpointServicesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
     * @return services
     */
    public java.util.List<Services> getServices() {
        return this.services;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private java.util.List<Services> services; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListVpcEndpointServicesResponseBody model) {
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.services = model.services;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The number of entries returned per page.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The token for the next query. Valid values:</p>
         * <ul>
         * <li>If <strong>NextToken</strong> is empty, no next query is to be sent.</li>
         * <li>If <strong>NextToken</strong> returns a value, the value indicates the token for the next query.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>FFmyTO70tTpLG6I3FmYAXGKPd****</p>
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
         * <p>The endpoint services.</p>
         */
        public Builder services(java.util.List<Services> services) {
            this.services = services;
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

        public ListVpcEndpointServicesResponseBody build() {
            return new ListVpcEndpointServicesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListVpcEndpointServicesResponseBody} extends {@link TeaModel}
     *
     * <p>ListVpcEndpointServicesResponseBody</p>
     */
    public static class SupportedRegionSet extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("RegionBusinessStatus")
        private String regionBusinessStatus;

        @com.aliyun.core.annotation.NameInMap("RegionServiceStatus")
        private String regionServiceStatus;

        @com.aliyun.core.annotation.NameInMap("ServiceRegionId")
        @Deprecated
        private String serviceRegionId;

        @com.aliyun.core.annotation.NameInMap("SupportedRegionId")
        private String supportedRegionId;

        private SupportedRegionSet(Builder builder) {
            this.regionBusinessStatus = builder.regionBusinessStatus;
            this.regionServiceStatus = builder.regionServiceStatus;
            this.serviceRegionId = builder.serviceRegionId;
            this.supportedRegionId = builder.supportedRegionId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SupportedRegionSet create() {
            return builder().build();
        }

        /**
         * @return regionBusinessStatus
         */
        public String getRegionBusinessStatus() {
            return this.regionBusinessStatus;
        }

        /**
         * @return regionServiceStatus
         */
        public String getRegionServiceStatus() {
            return this.regionServiceStatus;
        }

        /**
         * @return serviceRegionId
         */
        public String getServiceRegionId() {
            return this.serviceRegionId;
        }

        /**
         * @return supportedRegionId
         */
        public String getSupportedRegionId() {
            return this.supportedRegionId;
        }

        public static final class Builder {
            private String regionBusinessStatus; 
            private String regionServiceStatus; 
            private String serviceRegionId; 
            private String supportedRegionId; 

            private Builder() {
            } 

            private Builder(SupportedRegionSet model) {
                this.regionBusinessStatus = model.regionBusinessStatus;
                this.regionServiceStatus = model.regionServiceStatus;
                this.serviceRegionId = model.serviceRegionId;
                this.supportedRegionId = model.supportedRegionId;
            } 

            /**
             * <p>The business status of the region supported by the endpoint service. Valid values:</p>
             * <ul>
             * <li><strong>Normal</strong>: Normal.</li>
             * <li><strong>FinancialLocked</strong>: Locked due to overdue payment.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Normal</p>
             */
            public Builder regionBusinessStatus(String regionBusinessStatus) {
                this.regionBusinessStatus = regionBusinessStatus;
                return this;
            }

            /**
             * <p>The status of the region supported by the endpoint service. Valid values:</p>
             * <ul>
             * <li><strong>Pending</strong>: The region is being modified.</li>
             * <li><strong>Available</strong>: The region is available.</li>
             * <li><strong>Deleting</strong>: The region is being deleted.</li>
             * <li><strong>Failed</strong>: The operation failed.</li>
             * <li><strong>Closed</strong>: The region is closed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Available</p>
             */
            public Builder regionServiceStatus(String regionServiceStatus) {
                this.regionServiceStatus = regionServiceStatus;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> This field is deprecated. To obtain the ID of the region supported by the endpoint service, use SupportedRegionId.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-beijing</p>
             */
            public Builder serviceRegionId(String serviceRegionId) {
                this.serviceRegionId = serviceRegionId;
                return this;
            }

            /**
             * <p>The ID of the region supported by the endpoint service.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder supportedRegionId(String supportedRegionId) {
                this.supportedRegionId = supportedRegionId;
                return this;
            }

            public SupportedRegionSet build() {
                return new SupportedRegionSet(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListVpcEndpointServicesResponseBody} extends {@link TeaModel}
     *
     * <p>ListVpcEndpointServicesResponseBody</p>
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
     * {@link ListVpcEndpointServicesResponseBody} extends {@link TeaModel}
     *
     * <p>ListVpcEndpointServicesResponseBody</p>
     */
    public static class Services extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AddressIpVersion")
        private String addressIpVersion;

        @com.aliyun.core.annotation.NameInMap("AutoAcceptEnabled")
        private Boolean autoAcceptEnabled;

        @com.aliyun.core.annotation.NameInMap("ConnectBandwidth")
        private Integer connectBandwidth;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("MaxBandwidth")
        private Integer maxBandwidth;

        @com.aliyun.core.annotation.NameInMap("MinBandwidth")
        private Integer minBandwidth;

        @com.aliyun.core.annotation.NameInMap("Payer")
        private String payer;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
        private String resourceGroupId;

        @com.aliyun.core.annotation.NameInMap("ServiceBusinessStatus")
        private String serviceBusinessStatus;

        @com.aliyun.core.annotation.NameInMap("ServiceDescription")
        private String serviceDescription;

        @com.aliyun.core.annotation.NameInMap("ServiceDomain")
        private String serviceDomain;

        @com.aliyun.core.annotation.NameInMap("ServiceId")
        private String serviceId;

        @com.aliyun.core.annotation.NameInMap("ServiceName")
        private String serviceName;

        @com.aliyun.core.annotation.NameInMap("ServiceResourceType")
        private String serviceResourceType;

        @com.aliyun.core.annotation.NameInMap("ServiceStatus")
        private String serviceStatus;

        @com.aliyun.core.annotation.NameInMap("ServiceSupportIPv6")
        @Deprecated
        private Boolean serviceSupportIPv6;

        @com.aliyun.core.annotation.NameInMap("ServiceType")
        private String serviceType;

        @com.aliyun.core.annotation.NameInMap("SupportedRegionSet")
        private java.util.List<SupportedRegionSet> supportedRegionSet;

        @com.aliyun.core.annotation.NameInMap("Tags")
        private java.util.List<Tags> tags;

        @com.aliyun.core.annotation.NameInMap("ZoneAffinityEnabled")
        private Boolean zoneAffinityEnabled;

        private Services(Builder builder) {
            this.addressIpVersion = builder.addressIpVersion;
            this.autoAcceptEnabled = builder.autoAcceptEnabled;
            this.connectBandwidth = builder.connectBandwidth;
            this.createTime = builder.createTime;
            this.maxBandwidth = builder.maxBandwidth;
            this.minBandwidth = builder.minBandwidth;
            this.payer = builder.payer;
            this.regionId = builder.regionId;
            this.resourceGroupId = builder.resourceGroupId;
            this.serviceBusinessStatus = builder.serviceBusinessStatus;
            this.serviceDescription = builder.serviceDescription;
            this.serviceDomain = builder.serviceDomain;
            this.serviceId = builder.serviceId;
            this.serviceName = builder.serviceName;
            this.serviceResourceType = builder.serviceResourceType;
            this.serviceStatus = builder.serviceStatus;
            this.serviceSupportIPv6 = builder.serviceSupportIPv6;
            this.serviceType = builder.serviceType;
            this.supportedRegionSet = builder.supportedRegionSet;
            this.tags = builder.tags;
            this.zoneAffinityEnabled = builder.zoneAffinityEnabled;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Services create() {
            return builder().build();
        }

        /**
         * @return addressIpVersion
         */
        public String getAddressIpVersion() {
            return this.addressIpVersion;
        }

        /**
         * @return autoAcceptEnabled
         */
        public Boolean getAutoAcceptEnabled() {
            return this.autoAcceptEnabled;
        }

        /**
         * @return connectBandwidth
         */
        public Integer getConnectBandwidth() {
            return this.connectBandwidth;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return maxBandwidth
         */
        public Integer getMaxBandwidth() {
            return this.maxBandwidth;
        }

        /**
         * @return minBandwidth
         */
        public Integer getMinBandwidth() {
            return this.minBandwidth;
        }

        /**
         * @return payer
         */
        public String getPayer() {
            return this.payer;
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
         * @return serviceBusinessStatus
         */
        public String getServiceBusinessStatus() {
            return this.serviceBusinessStatus;
        }

        /**
         * @return serviceDescription
         */
        public String getServiceDescription() {
            return this.serviceDescription;
        }

        /**
         * @return serviceDomain
         */
        public String getServiceDomain() {
            return this.serviceDomain;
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
         * @return serviceResourceType
         */
        public String getServiceResourceType() {
            return this.serviceResourceType;
        }

        /**
         * @return serviceStatus
         */
        public String getServiceStatus() {
            return this.serviceStatus;
        }

        /**
         * @return serviceSupportIPv6
         */
        public Boolean getServiceSupportIPv6() {
            return this.serviceSupportIPv6;
        }

        /**
         * @return serviceType
         */
        public String getServiceType() {
            return this.serviceType;
        }

        /**
         * @return supportedRegionSet
         */
        public java.util.List<SupportedRegionSet> getSupportedRegionSet() {
            return this.supportedRegionSet;
        }

        /**
         * @return tags
         */
        public java.util.List<Tags> getTags() {
            return this.tags;
        }

        /**
         * @return zoneAffinityEnabled
         */
        public Boolean getZoneAffinityEnabled() {
            return this.zoneAffinityEnabled;
        }

        public static final class Builder {
            private String addressIpVersion; 
            private Boolean autoAcceptEnabled; 
            private Integer connectBandwidth; 
            private String createTime; 
            private Integer maxBandwidth; 
            private Integer minBandwidth; 
            private String payer; 
            private String regionId; 
            private String resourceGroupId; 
            private String serviceBusinessStatus; 
            private String serviceDescription; 
            private String serviceDomain; 
            private String serviceId; 
            private String serviceName; 
            private String serviceResourceType; 
            private String serviceStatus; 
            private Boolean serviceSupportIPv6; 
            private String serviceType; 
            private java.util.List<SupportedRegionSet> supportedRegionSet; 
            private java.util.List<Tags> tags; 
            private Boolean zoneAffinityEnabled; 

            private Builder() {
            } 

            private Builder(Services model) {
                this.addressIpVersion = model.addressIpVersion;
                this.autoAcceptEnabled = model.autoAcceptEnabled;
                this.connectBandwidth = model.connectBandwidth;
                this.createTime = model.createTime;
                this.maxBandwidth = model.maxBandwidth;
                this.minBandwidth = model.minBandwidth;
                this.payer = model.payer;
                this.regionId = model.regionId;
                this.resourceGroupId = model.resourceGroupId;
                this.serviceBusinessStatus = model.serviceBusinessStatus;
                this.serviceDescription = model.serviceDescription;
                this.serviceDomain = model.serviceDomain;
                this.serviceId = model.serviceId;
                this.serviceName = model.serviceName;
                this.serviceResourceType = model.serviceResourceType;
                this.serviceStatus = model.serviceStatus;
                this.serviceSupportIPv6 = model.serviceSupportIPv6;
                this.serviceType = model.serviceType;
                this.supportedRegionSet = model.supportedRegionSet;
                this.tags = model.tags;
                this.zoneAffinityEnabled = model.zoneAffinityEnabled;
            } 

            /**
             * <p>The IP version. Valid values:</p>
             * <ul>
             * <li><strong>IPv4</strong>: IPv4.</li>
             * <li><strong>DualStack</strong>: Dual-stack.</li>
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
             * <p>Specifies whether to automatically accept endpoint connections. Valid values:</p>
             * <ul>
             * <li><p><strong>true</strong>: Automatically accepts endpoint connections.</p>
             * </li>
             * <li><p><strong>false</strong>: Does not automatically accept endpoint connections.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder autoAcceptEnabled(Boolean autoAcceptEnabled) {
                this.autoAcceptEnabled = autoAcceptEnabled;
                return this;
            }

            /**
             * <p>The default peak bandwidth of the connection. Unit: Mbit/s.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder connectBandwidth(Integer connectBandwidth) {
                this.connectBandwidth = connectBandwidth;
                return this;
            }

            /**
             * <p>The time when the endpoint service was created. The time follows the ISO 8601 standard in the YYYY-MM-DDTHH:mm:ssZ format. The time is displayed in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2021-09-24T17:15:10Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The maximum bandwidth of the endpoint connection. Unit: Mbit/s.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder maxBandwidth(Integer maxBandwidth) {
                this.maxBandwidth = maxBandwidth;
                return this;
            }

            /**
             * <p>The minimum bandwidth of the endpoint connection. Unit: Mbit/s.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder minBandwidth(Integer minBandwidth) {
                this.minBandwidth = minBandwidth;
                return this;
            }

            /**
             * <p>The payer. Valid values:</p>
             * <ul>
             * <li><strong>Endpoint</strong>: The service consumer.</li>
             * <li><strong>EndpointService</strong>: The service provider.</li>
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
             * <p>The region to which the endpoint service belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-huhehaote</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The ID of the resource group.</p>
             * 
             * <strong>example:</strong>
             * <p>rg-acfmy*****</p>
             */
            public Builder resourceGroupId(String resourceGroupId) {
                this.resourceGroupId = resourceGroupId;
                return this;
            }

            /**
             * <p>The business status of the endpoint service. Valid values:</p>
             * <ul>
             * <li><p><strong>Normal</strong>: Normal.</p>
             * </li>
             * <li><p><strong>FinancialLocked</strong>: Locked due to overdue payment.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Normal</p>
             */
            public Builder serviceBusinessStatus(String serviceBusinessStatus) {
                this.serviceBusinessStatus = serviceBusinessStatus;
                return this;
            }

            /**
             * <p>The description of the endpoint service.</p>
             * 
             * <strong>example:</strong>
             * <p>This is my EndpointService.</p>
             */
            public Builder serviceDescription(String serviceDescription) {
                this.serviceDescription = serviceDescription;
                return this;
            }

            /**
             * <p>The service domain name of the endpoint service.</p>
             * 
             * <strong>example:</strong>
             * <p>epsrv-hp3vpx8yqxblby3i****.cn-huhehaote.privatelink.aliyuncs.com</p>
             */
            public Builder serviceDomain(String serviceDomain) {
                this.serviceDomain = serviceDomain;
                return this;
            }

            /**
             * <p>The ID of the endpoint service.</p>
             * 
             * <strong>example:</strong>
             * <p>epsrv-hp3vpx8yqxblby3i****</p>
             */
            public Builder serviceId(String serviceId) {
                this.serviceId = serviceId;
                return this;
            }

            /**
             * <p>The name of the endpoint service.</p>
             * 
             * <strong>example:</strong>
             * <p>com.aliyuncs.privatelink.cn-huhehaote.epsrv-hp3vpx8yqxblby3i****</p>
             */
            public Builder serviceName(String serviceName) {
                this.serviceName = serviceName;
                return this;
            }

            /**
             * <p>The service resource type. Valid values:</p>
             * <ul>
             * <li><p><strong>slb</strong>: Classic Load Balancer (CLB) for traditional load balancing.</p>
             * </li>
             * <li><p><strong>alb</strong>: Application Load Balancer (ALB) for application load balancing.</p>
             * </li>
             * <li><p><strong>nlb</strong>: Network Load Balancer (NLB) for network load balancing.</p>
             * </li>
             * <li><p><strong>gwlb</strong>: Gateway Load Balancer (GWLB) for gateway load balancing.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>slb</p>
             */
            public Builder serviceResourceType(String serviceResourceType) {
                this.serviceResourceType = serviceResourceType;
                return this;
            }

            /**
             * <p>The status of the endpoint service. Valid values:</p>
             * <ul>
             * <li><p><strong>Creating</strong>: The endpoint service is being created.</p>
             * </li>
             * <li><p><strong>Pending</strong>: The endpoint service is being modified.</p>
             * </li>
             * <li><p><strong>Active</strong>: The endpoint service is available.</p>
             * </li>
             * <li><p><strong>Deleting</strong>: The endpoint service is being deleted.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Active</p>
             */
            public Builder serviceStatus(String serviceStatus) {
                this.serviceStatus = serviceStatus;
                return this;
            }

            /**
             * <p>Specifies whether the endpoint service supports IPv6. Valid values:</p>
             * <ul>
             * <li><p><strong>true</strong>: Yes.</p>
             * </li>
             * <li><p><strong>false</strong>: No.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder serviceSupportIPv6(Boolean serviceSupportIPv6) {
                this.serviceSupportIPv6 = serviceSupportIPv6;
                return this;
            }

            /**
             * <p>The type of the endpoint service. Valid values:</p>
             * <ul>
             * <li><strong>Interface</strong>: The interface endpoint. You can add service resource types such as Classic Load Balancer (CLB) for traditional load balancing, Application Load Balancer (ALB) for application load balancing, and Network Load Balancer (NLB) for network load balancing.</li>
             * <li><strong>GatewayLoadBalancer</strong>: The Gateway Load Balancer endpoint (GWLBe). You can add Gateway Load Balancer (GWLB) for gateway load balancing as a service resource.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Interface</p>
             */
            public Builder serviceType(String serviceType) {
                this.serviceType = serviceType;
                return this;
            }

            /**
             * <p>The list of regions supported by the endpoint service. Service consumers can initiate endpoint connections from the regions in the list.</p>
             */
            public Builder supportedRegionSet(java.util.List<SupportedRegionSet> supportedRegionSet) {
                this.supportedRegionSet = supportedRegionSet;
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
             * <p>Specifies whether zone affinity is supported. Valid values:</p>
             * <ul>
             * <li><strong>true</strong>: Yes.</li>
             * <li><strong>false</strong>: No.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder zoneAffinityEnabled(Boolean zoneAffinityEnabled) {
                this.zoneAffinityEnabled = zoneAffinityEnabled;
                return this;
            }

            public Services build() {
                return new Services(this);
            } 

        } 

    }
}
