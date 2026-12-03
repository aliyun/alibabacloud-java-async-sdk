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
 * {@link CreateVpcEndpointServiceResponseBody} extends {@link TeaModel}
 *
 * <p>CreateVpcEndpointServiceResponseBody</p>
 */
public class CreateVpcEndpointServiceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AddressIpVersion")
    private String addressIpVersion;

    @com.aliyun.core.annotation.NameInMap("AutoAcceptEnabled")
    private Boolean autoAcceptEnabled;

    @com.aliyun.core.annotation.NameInMap("CreateTime")
    private String createTime;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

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

    @com.aliyun.core.annotation.NameInMap("ServiceStatus")
    private String serviceStatus;

    @com.aliyun.core.annotation.NameInMap("ServiceSupportIPv6")
    @Deprecated
    private Boolean serviceSupportIPv6;

    @com.aliyun.core.annotation.NameInMap("SupportedRegionSet")
    private java.util.List<SupportedRegionSet> supportedRegionSet;

    @com.aliyun.core.annotation.NameInMap("ZoneAffinityEnabled")
    private Boolean zoneAffinityEnabled;

    private CreateVpcEndpointServiceResponseBody(Builder builder) {
        this.addressIpVersion = builder.addressIpVersion;
        this.autoAcceptEnabled = builder.autoAcceptEnabled;
        this.createTime = builder.createTime;
        this.requestId = builder.requestId;
        this.resourceGroupId = builder.resourceGroupId;
        this.serviceBusinessStatus = builder.serviceBusinessStatus;
        this.serviceDescription = builder.serviceDescription;
        this.serviceDomain = builder.serviceDomain;
        this.serviceId = builder.serviceId;
        this.serviceName = builder.serviceName;
        this.serviceStatus = builder.serviceStatus;
        this.serviceSupportIPv6 = builder.serviceSupportIPv6;
        this.supportedRegionSet = builder.supportedRegionSet;
        this.zoneAffinityEnabled = builder.zoneAffinityEnabled;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateVpcEndpointServiceResponseBody create() {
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
     * @return autoAcceptEnabled
     */
    public Boolean getAutoAcceptEnabled() {
        return this.autoAcceptEnabled;
    }

    /**
     * @return createTime
     */
    public String getCreateTime() {
        return this.createTime;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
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
     * @return supportedRegionSet
     */
    public java.util.List<SupportedRegionSet> getSupportedRegionSet() {
        return this.supportedRegionSet;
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
        private String createTime; 
        private String requestId; 
        private String resourceGroupId; 
        private String serviceBusinessStatus; 
        private String serviceDescription; 
        private String serviceDomain; 
        private String serviceId; 
        private String serviceName; 
        private String serviceStatus; 
        private Boolean serviceSupportIPv6; 
        private java.util.List<SupportedRegionSet> supportedRegionSet; 
        private Boolean zoneAffinityEnabled; 

        private Builder() {
        } 

        private Builder(CreateVpcEndpointServiceResponseBody model) {
            this.addressIpVersion = model.addressIpVersion;
            this.autoAcceptEnabled = model.autoAcceptEnabled;
            this.createTime = model.createTime;
            this.requestId = model.requestId;
            this.resourceGroupId = model.resourceGroupId;
            this.serviceBusinessStatus = model.serviceBusinessStatus;
            this.serviceDescription = model.serviceDescription;
            this.serviceDomain = model.serviceDomain;
            this.serviceId = model.serviceId;
            this.serviceName = model.serviceName;
            this.serviceStatus = model.serviceStatus;
            this.serviceSupportIPv6 = model.serviceSupportIPv6;
            this.supportedRegionSet = model.supportedRegionSet;
            this.zoneAffinityEnabled = model.zoneAffinityEnabled;
        } 

        /**
         * <p>The protocol version. Valid values:</p>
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
         * <p>Indicates whether the endpoint service is configured to automatically accept endpoint connections. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: The endpoint service automatically accepts endpoint connections.</li>
         * <li><strong>false</strong>: The endpoint service does not automatically accept endpoint connections.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder autoAcceptEnabled(Boolean autoAcceptEnabled) {
            this.autoAcceptEnabled = autoAcceptEnabled;
            return this;
        }

        /**
         * <p>The time when the endpoint service was created. The time is in the YYYY-MM-DDTHH:mm:ssZ format and displayed in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2022-01-02T19:11:12Z</p>
         */
        public Builder createTime(String createTime) {
            this.createTime = createTime;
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
         * <p>The resource group ID.</p>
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
         * <li><p><strong>FinancialLocked</strong>: financial lock.</p>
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
         * <p>The service name of the endpoint service.</p>
         * 
         * <strong>example:</strong>
         * <p>com.aliyuncs.privatelink.cn-huhehaote.epsrv-hp3vpx8yqxblby3i****</p>
         */
        public Builder serviceName(String serviceName) {
            this.serviceName = serviceName;
            return this;
        }

        /**
         * <p>The endpoint service status. Valid values:</p>
         * <ul>
         * <li><p><strong>Creating</strong>: being created.</p>
         * </li>
         * <li><p><strong>Pending</strong>: being modified.</p>
         * </li>
         * <li><p><strong>Active</strong>: available.</p>
         * </li>
         * <li><p><strong>Deleting</strong>: being deleted.</p>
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
         * <p>Indicates whether the endpoint service supports IPv6. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong>: supported.</p>
         * </li>
         * <li><p><strong>false</strong>: not supported.</p>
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
         * <p>The list of regions supported by the endpoint service. Service consumers can create endpoint connections from the regions in this list.</p>
         */
        public Builder supportedRegionSet(java.util.List<SupportedRegionSet> supportedRegionSet) {
            this.supportedRegionSet = supportedRegionSet;
            return this;
        }

        /**
         * <p>Indicates whether zone affinity is supported for the endpoint domain name of the endpoint service. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: supported.</li>
         * <li><strong>false</strong>: not supported.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder zoneAffinityEnabled(Boolean zoneAffinityEnabled) {
            this.zoneAffinityEnabled = zoneAffinityEnabled;
            return this;
        }

        public CreateVpcEndpointServiceResponseBody build() {
            return new CreateVpcEndpointServiceResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CreateVpcEndpointServiceResponseBody} extends {@link TeaModel}
     *
     * <p>CreateVpcEndpointServiceResponseBody</p>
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
             * <li><strong>FinancialLocked</strong>: financial lock.</li>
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
             * <li><strong>Pending</strong>: being modified.</li>
             * <li><strong>Available</strong>: available.</li>
             * <li><strong>Deleting</strong>: being deleted.</li>
             * <li><strong>Failed</strong>: failed.</li>
             * <li><strong>Closed</strong>: closed.</li>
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
             * <p><strong>[Deprecated]</strong> The region ID supported by the endpoint service. Use SupportedRegionId instead.</p>
             */
            public Builder serviceRegionId(String serviceRegionId) {
                this.serviceRegionId = serviceRegionId;
                return this;
            }

            /**
             * <p>The ID of a region supported by the endpoint service.</p>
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
}
