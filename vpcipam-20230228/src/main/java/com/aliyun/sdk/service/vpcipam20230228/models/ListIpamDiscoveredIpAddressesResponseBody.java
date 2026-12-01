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
 * {@link ListIpamDiscoveredIpAddressesResponseBody} extends {@link TeaModel}
 *
 * <p>ListIpamDiscoveredIpAddressesResponseBody</p>
 */
public class ListIpamDiscoveredIpAddressesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Count")
    private Integer count;

    @com.aliyun.core.annotation.NameInMap("IpamDiscoveredIpAddresses")
    private java.util.List<IpamDiscoveredIpAddresses> ipamDiscoveredIpAddresses;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private ListIpamDiscoveredIpAddressesResponseBody(Builder builder) {
        this.count = builder.count;
        this.ipamDiscoveredIpAddresses = builder.ipamDiscoveredIpAddresses;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListIpamDiscoveredIpAddressesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return count
     */
    public Integer getCount() {
        return this.count;
    }

    /**
     * @return ipamDiscoveredIpAddresses
     */
    public java.util.List<IpamDiscoveredIpAddresses> getIpamDiscoveredIpAddresses() {
        return this.ipamDiscoveredIpAddresses;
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
        private Integer count; 
        private java.util.List<IpamDiscoveredIpAddresses> ipamDiscoveredIpAddresses; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListIpamDiscoveredIpAddressesResponseBody model) {
            this.count = model.count;
            this.ipamDiscoveredIpAddresses = model.ipamDiscoveredIpAddresses;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The number of entries returned on the current page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder count(Integer count) {
            this.count = count;
            return this;
        }

        /**
         * <p>Details of the used IP addresses.</p>
         */
        public Builder ipamDiscoveredIpAddresses(java.util.List<IpamDiscoveredIpAddresses> ipamDiscoveredIpAddresses) {
            this.ipamDiscoveredIpAddresses = ipamDiscoveredIpAddresses;
            return this;
        }

        /**
         * <p>The maximum number of entries to return per page. Valid values: 1 to 200. Default value: 100.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token. Use this token in a subsequent request to retrieve the next page of results. Valid values:</p>
         * <ul>
         * <li><p>Empty: All results have been returned.</p>
         * </li>
         * <li><p>If <strong>NextToken</strong> has a value, it is the token for the next page of results.</p>
         * </li>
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
         * <p>9F8315CB-560E-5F1E-B069-6E44B440CAF8</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of entries that match the query.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListIpamDiscoveredIpAddressesResponseBody build() {
            return new ListIpamDiscoveredIpAddressesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListIpamDiscoveredIpAddressesResponseBody} extends {@link TeaModel}
     *
     * <p>ListIpamDiscoveredIpAddressesResponseBody</p>
     */
    public static class IpamDiscoveredIpAddresses extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("IpAddress")
        private String ipAddress;

        @com.aliyun.core.annotation.NameInMap("IpVersion")
        private String ipVersion;

        @com.aliyun.core.annotation.NameInMap("ResourceId")
        private String resourceId;

        @com.aliyun.core.annotation.NameInMap("ResourceRegionId")
        private String resourceRegionId;

        @com.aliyun.core.annotation.NameInMap("ResourceServiceType")
        private String resourceServiceType;

        @com.aliyun.core.annotation.NameInMap("VSwitchId")
        private String vSwitchId;

        @com.aliyun.core.annotation.NameInMap("VpcId")
        private String vpcId;

        private IpamDiscoveredIpAddresses(Builder builder) {
            this.ipAddress = builder.ipAddress;
            this.ipVersion = builder.ipVersion;
            this.resourceId = builder.resourceId;
            this.resourceRegionId = builder.resourceRegionId;
            this.resourceServiceType = builder.resourceServiceType;
            this.vSwitchId = builder.vSwitchId;
            this.vpcId = builder.vpcId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static IpamDiscoveredIpAddresses create() {
            return builder().build();
        }

        /**
         * @return ipAddress
         */
        public String getIpAddress() {
            return this.ipAddress;
        }

        /**
         * @return ipVersion
         */
        public String getIpVersion() {
            return this.ipVersion;
        }

        /**
         * @return resourceId
         */
        public String getResourceId() {
            return this.resourceId;
        }

        /**
         * @return resourceRegionId
         */
        public String getResourceRegionId() {
            return this.resourceRegionId;
        }

        /**
         * @return resourceServiceType
         */
        public String getResourceServiceType() {
            return this.resourceServiceType;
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

        public static final class Builder {
            private String ipAddress; 
            private String ipVersion; 
            private String resourceId; 
            private String resourceRegionId; 
            private String resourceServiceType; 
            private String vSwitchId; 
            private String vpcId; 

            private Builder() {
            } 

            private Builder(IpamDiscoveredIpAddresses model) {
                this.ipAddress = model.ipAddress;
                this.ipVersion = model.ipVersion;
                this.resourceId = model.resourceId;
                this.resourceRegionId = model.resourceRegionId;
                this.resourceServiceType = model.resourceServiceType;
                this.vSwitchId = model.vSwitchId;
                this.vpcId = model.vpcId;
            } 

            /**
             * <p>The IP address in use.</p>
             * 
             * <strong>example:</strong>
             * <p>192.168.10.40/32</p>
             */
            public Builder ipAddress(String ipAddress) {
                this.ipAddress = ipAddress;
                return this;
            }

            /**
             * <p>The IP version. Valid value:</p>
             * <ul>
             * <li><strong>IPv4</strong>: Indicates the IPv4 protocol.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>IPv4</p>
             */
            public Builder ipVersion(String ipVersion) {
                this.ipVersion = ipVersion;
                return this;
            }

            /**
             * <p>The resource ID.</p>
             * 
             * <strong>example:</strong>
             * <p>eni-bp1001jpjhzmgc5m****</p>
             */
            public Builder resourceId(String resourceId) {
                this.resourceId = resourceId;
                return this;
            }

            /**
             * <p>The ID of the region in which the resource resides.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-shenzhen</p>
             */
            public Builder resourceRegionId(String resourceRegionId) {
                this.resourceRegionId = resourceRegionId;
                return this;
            }

            /**
             * <p>The cloud service to which the resource belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>ENI</p>
             */
            public Builder resourceServiceType(String resourceServiceType) {
                this.resourceServiceType = resourceServiceType;
                return this;
            }

            /**
             * <p>The vSwitch ID.</p>
             * 
             * <strong>example:</strong>
             * <p>vsw-bp1bmwg5u07e1l3q0is4w</p>
             */
            public Builder vSwitchId(String vSwitchId) {
                this.vSwitchId = vSwitchId;
                return this;
            }

            /**
             * <p>The VPC ID.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-bp1fjfnrg3av6zb9e****</p>
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
                return this;
            }

            public IpamDiscoveredIpAddresses build() {
                return new IpamDiscoveredIpAddresses(this);
            } 

        } 

    }
}
