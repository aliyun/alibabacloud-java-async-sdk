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
 * {@link ListVpcEndpointConnectionsResponseBody} extends {@link TeaModel}
 *
 * <p>ListVpcEndpointConnectionsResponseBody</p>
 */
public class ListVpcEndpointConnectionsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Connections")
    private java.util.List<Connections> connections;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private String totalCount;

    private ListVpcEndpointConnectionsResponseBody(Builder builder) {
        this.connections = builder.connections;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListVpcEndpointConnectionsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return connections
     */
    public java.util.List<Connections> getConnections() {
        return this.connections;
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
    public String getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<Connections> connections; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private String totalCount; 

        private Builder() {
        } 

        private Builder(ListVpcEndpointConnectionsResponseBody model) {
            this.connections = model.connections;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The endpoint connection information.</p>
         */
        public Builder connections(java.util.List<Connections> connections) {
            this.connections = connections;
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
         * <p>Indicates whether a token exists for the next query. Valid values:</p>
         * <ul>
         * <li>If NextToken is empty, no next query exists.</li>
         * <li>If NextToken is returned, the value indicates the token for the next query.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>caeba0bbb2be03f84eb48b699f0a4883</p>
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
         * <p>The total number of entries in the endpoint connection list.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalCount(String totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListVpcEndpointConnectionsResponseBody build() {
            return new ListVpcEndpointConnectionsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListVpcEndpointConnectionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListVpcEndpointConnectionsResponseBody</p>
     */
    public static class Zones extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EniId")
        private String eniId;

        @com.aliyun.core.annotation.NameInMap("ReplacedEniId")
        private String replacedEniId;

        @com.aliyun.core.annotation.NameInMap("ReplacedResourceId")
        private String replacedResourceId;

        @com.aliyun.core.annotation.NameInMap("ResourceId")
        private String resourceId;

        @com.aliyun.core.annotation.NameInMap("VSwitchId")
        private String vSwitchId;

        @com.aliyun.core.annotation.NameInMap("ZoneDomain")
        private String zoneDomain;

        @com.aliyun.core.annotation.NameInMap("ZoneId")
        private String zoneId;

        @com.aliyun.core.annotation.NameInMap("ZoneStatus")
        private String zoneStatus;

        private Zones(Builder builder) {
            this.eniId = builder.eniId;
            this.replacedEniId = builder.replacedEniId;
            this.replacedResourceId = builder.replacedResourceId;
            this.resourceId = builder.resourceId;
            this.vSwitchId = builder.vSwitchId;
            this.zoneDomain = builder.zoneDomain;
            this.zoneId = builder.zoneId;
            this.zoneStatus = builder.zoneStatus;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Zones create() {
            return builder().build();
        }

        /**
         * @return eniId
         */
        public String getEniId() {
            return this.eniId;
        }

        /**
         * @return replacedEniId
         */
        public String getReplacedEniId() {
            return this.replacedEniId;
        }

        /**
         * @return replacedResourceId
         */
        public String getReplacedResourceId() {
            return this.replacedResourceId;
        }

        /**
         * @return resourceId
         */
        public String getResourceId() {
            return this.resourceId;
        }

        /**
         * @return vSwitchId
         */
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        /**
         * @return zoneDomain
         */
        public String getZoneDomain() {
            return this.zoneDomain;
        }

        /**
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        /**
         * @return zoneStatus
         */
        public String getZoneStatus() {
            return this.zoneStatus;
        }

        public static final class Builder {
            private String eniId; 
            private String replacedEniId; 
            private String replacedResourceId; 
            private String resourceId; 
            private String vSwitchId; 
            private String zoneDomain; 
            private String zoneId; 
            private String zoneStatus; 

            private Builder() {
            } 

            private Builder(Zones model) {
                this.eniId = model.eniId;
                this.replacedEniId = model.replacedEniId;
                this.replacedResourceId = model.replacedResourceId;
                this.resourceId = model.resourceId;
                this.vSwitchId = model.vSwitchId;
                this.zoneDomain = model.zoneDomain;
                this.zoneId = model.zoneId;
                this.zoneStatus = model.zoneStatus;
            } 

            /**
             * <p>The endpoint elastic network interface (ENI) ID.</p>
             * 
             * <strong>example:</strong>
             * <p>eni-hp32lk0pyv6o94hs****</p>
             */
            public Builder eniId(String eniId) {
                this.eniId = eniId;
                return this;
            }

            /**
             * <p>The ID of the endpoint network interface controller (NIC) that is replaced in a smooth migration of EPS resource scenario.</p>
             * 
             * <strong>example:</strong>
             * <p>eni-hp32lk0pyv6o94hs****</p>
             */
            public Builder replacedEniId(String replacedEniId) {
                this.replacedEniId = replacedEniId;
                return this;
            }

            /**
             * <p>The ID of the service resource that is replaced in a smooth migration of EPS resource scenario.</p>
             * 
             * <strong>example:</strong>
             * <p>lb-hp32z1wp5peaoox2q****</p>
             */
            public Builder replacedResourceId(String replacedResourceId) {
                this.replacedResourceId = replacedResourceId;
                return this;
            }

            /**
             * <p>The service resource ID.</p>
             * 
             * <strong>example:</strong>
             * <p>lb-hp32z1wp5peaoox2q****</p>
             */
            public Builder resourceId(String resourceId) {
                this.resourceId = resourceId;
                return this;
            }

            /**
             * <p>The vSwitch to which the endpoint belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>vsw-hp3uf6045ljdhd5zr****</p>
             */
            public Builder vSwitchId(String vSwitchId) {
                this.vSwitchId = vSwitchId;
                return this;
            }

            /**
             * <p>The zone domain name.</p>
             * 
             * <strong>example:</strong>
             * <p>ep-hp34jaz8ykl0exwt****-cn-huhehaote.epsrv-hp3vpx8yqxblby3i****.cn-huhehaote-b.privatelink.aliyuncs.com</p>
             */
            public Builder zoneDomain(String zoneDomain) {
                this.zoneDomain = zoneDomain;
                return this;
            }

            /**
             * <p>The zone ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-huhehaote-b</p>
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            /**
             * <p>The status of the zone. Valid values:</p>
             * <ul>
             * <li><strong>Creating</strong>: Being created.</li>
             * <li><strong>Wait</strong>: Waiting for connection.</li>
             * <li><strong>Connected</strong>: Connected.</li>
             * <li><strong>Deleting</strong>: Being deleted.</li>
             * <li><strong>Disconnecting</strong>: Disconnecting.</li>
             * <li><strong>Disconnected</strong>: Disconnected.</li>
             * <li><strong>Connecting</strong>: Connecting.</li>
             * <li><strong>Migrating</strong>: Being migrated.</li>
             * <li><strong>Migrated</strong>: Migrated.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Connected</p>
             */
            public Builder zoneStatus(String zoneStatus) {
                this.zoneStatus = zoneStatus;
                return this;
            }

            public Zones build() {
                return new Zones(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListVpcEndpointConnectionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListVpcEndpointConnectionsResponseBody</p>
     */
    public static class Connections extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Bandwidth")
        private Integer bandwidth;

        @com.aliyun.core.annotation.NameInMap("ConnectionStatus")
        private String connectionStatus;

        @com.aliyun.core.annotation.NameInMap("EndpointId")
        private String endpointId;

        @com.aliyun.core.annotation.NameInMap("EndpointOwnerId")
        private Long endpointOwnerId;

        @com.aliyun.core.annotation.NameInMap("EndpointRegionId")
        private String endpointRegionId;

        @com.aliyun.core.annotation.NameInMap("EndpointVpcId")
        private String endpointVpcId;

        @com.aliyun.core.annotation.NameInMap("ModifiedTime")
        private String modifiedTime;

        @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
        private String resourceGroupId;

        @com.aliyun.core.annotation.NameInMap("ResourceOwner")
        private Boolean resourceOwner;

        @com.aliyun.core.annotation.NameInMap("ServiceId")
        private String serviceId;

        @com.aliyun.core.annotation.NameInMap("ServiceRegionId")
        private String serviceRegionId;

        @com.aliyun.core.annotation.NameInMap("TrafficControlMode")
        private String trafficControlMode;

        @com.aliyun.core.annotation.NameInMap("Zones")
        private java.util.List<Zones> zones;

        private Connections(Builder builder) {
            this.bandwidth = builder.bandwidth;
            this.connectionStatus = builder.connectionStatus;
            this.endpointId = builder.endpointId;
            this.endpointOwnerId = builder.endpointOwnerId;
            this.endpointRegionId = builder.endpointRegionId;
            this.endpointVpcId = builder.endpointVpcId;
            this.modifiedTime = builder.modifiedTime;
            this.resourceGroupId = builder.resourceGroupId;
            this.resourceOwner = builder.resourceOwner;
            this.serviceId = builder.serviceId;
            this.serviceRegionId = builder.serviceRegionId;
            this.trafficControlMode = builder.trafficControlMode;
            this.zones = builder.zones;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Connections create() {
            return builder().build();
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
         * @return endpointId
         */
        public String getEndpointId() {
            return this.endpointId;
        }

        /**
         * @return endpointOwnerId
         */
        public Long getEndpointOwnerId() {
            return this.endpointOwnerId;
        }

        /**
         * @return endpointRegionId
         */
        public String getEndpointRegionId() {
            return this.endpointRegionId;
        }

        /**
         * @return endpointVpcId
         */
        public String getEndpointVpcId() {
            return this.endpointVpcId;
        }

        /**
         * @return modifiedTime
         */
        public String getModifiedTime() {
            return this.modifiedTime;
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
         * @return serviceRegionId
         */
        public String getServiceRegionId() {
            return this.serviceRegionId;
        }

        /**
         * @return trafficControlMode
         */
        public String getTrafficControlMode() {
            return this.trafficControlMode;
        }

        /**
         * @return zones
         */
        public java.util.List<Zones> getZones() {
            return this.zones;
        }

        public static final class Builder {
            private Integer bandwidth; 
            private String connectionStatus; 
            private String endpointId; 
            private Long endpointOwnerId; 
            private String endpointRegionId; 
            private String endpointVpcId; 
            private String modifiedTime; 
            private String resourceGroupId; 
            private Boolean resourceOwner; 
            private String serviceId; 
            private String serviceRegionId; 
            private String trafficControlMode; 
            private java.util.List<Zones> zones; 

            private Builder() {
            } 

            private Builder(Connections model) {
                this.bandwidth = model.bandwidth;
                this.connectionStatus = model.connectionStatus;
                this.endpointId = model.endpointId;
                this.endpointOwnerId = model.endpointOwnerId;
                this.endpointRegionId = model.endpointRegionId;
                this.endpointVpcId = model.endpointVpcId;
                this.modifiedTime = model.modifiedTime;
                this.resourceGroupId = model.resourceGroupId;
                this.resourceOwner = model.resourceOwner;
                this.serviceId = model.serviceId;
                this.serviceRegionId = model.serviceRegionId;
                this.trafficControlMode = model.trafficControlMode;
                this.zones = model.zones;
            } 

            /**
             * <p>The bandwidth of the endpoint connection. Unit: Mbit/s.</p>
             * 
             * <strong>example:</strong>
             * <p>3072</p>
             */
            public Builder bandwidth(Integer bandwidth) {
                this.bandwidth = bandwidth;
                return this;
            }

            /**
             * <p>The endpoint connection status. Valid values:</p>
             * <ul>
             * <li><p><strong>Pending</strong>: Being modified.</p>
             * </li>
             * <li><p><strong>Connecting</strong>: Connecting.</p>
             * </li>
             * <li><p><strong>Connected</strong>: Connected.</p>
             * </li>
             * <li><p><strong>Disconnecting</strong>: Disconnecting.</p>
             * </li>
             * <li><p><strong>Disconnected</strong>: Disconnected.</p>
             * </li>
             * <li><p><strong>Deleting</strong>: Being deleted.</p>
             * </li>
             * <li><p><strong>ServiceDeleted</strong>: The corresponding endpoint service has been deleted.</p>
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
             * <p>The ID of the account to which the endpoint belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>25346073170691****</p>
             */
            public Builder endpointOwnerId(Long endpointOwnerId) {
                this.endpointOwnerId = endpointOwnerId;
                return this;
            }

            /**
             * <p>The region ID of the endpoint.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder endpointRegionId(String endpointRegionId) {
                this.endpointRegionId = endpointRegionId;
                return this;
            }

            /**
             * <p>The VPC to which the endpoint belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-hp356stwkxg3fn2xe****</p>
             */
            public Builder endpointVpcId(String endpointVpcId) {
                this.endpointVpcId = endpointVpcId;
                return this;
            }

            /**
             * <p>The time when the connection was modified. The time is in the YYYY-MM-DDTHH:mm:ssZ format and displayed in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2021-09-28T10:34:46Z</p>
             */
            public Builder modifiedTime(String modifiedTime) {
                this.modifiedTime = modifiedTime;
                return this;
            }

            /**
             * <p>The resource group ID of the endpoint.</p>
             * 
             * <strong>example:</strong>
             * <p>rg-acfmw353z35v***</p>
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
             * <p>The endpoint service ID.</p>
             * 
             * <strong>example:</strong>
             * <p>epsrv-hp3vpx8yqxblby3i****</p>
             */
            public Builder serviceId(String serviceId) {
                this.serviceId = serviceId;
                return this;
            }

            /**
             * <p>The region ID of the endpoint service.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-huhehaote</p>
             */
            public Builder serviceRegionId(String serviceRegionId) {
                this.serviceRegionId = serviceRegionId;
                return this;
            }

            /**
             * <ul>
             * <li><p>Scalability: automatic elastic scaling. In this mode, the connection bandwidth configured for the endpoint connection does not take effect.</p>
             * </li>
             * <li><p>BandwidthLimit: the bandwidth limit of the endpoint connection. The bandwidth limit is the Bandwidth value.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>BandwidthLimit</p>
             */
            public Builder trafficControlMode(String trafficControlMode) {
                this.trafficControlMode = trafficControlMode;
                return this;
            }

            /**
             * <p>The zone information.</p>
             */
            public Builder zones(java.util.List<Zones> zones) {
                this.zones = zones;
                return this;
            }

            public Connections build() {
                return new Connections(this);
            } 

        } 

    }
}
