// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.pvtz20180101.models;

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
 * {@link DescribeZoneInfoResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeZoneInfoResponseBody</p>
 */
public class DescribeZoneInfoResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("BindEdgeDnsClusters")
    private BindEdgeDnsClusters bindEdgeDnsClusters;

    @com.aliyun.core.annotation.NameInMap("BindVpcs")
    private BindVpcs bindVpcs;

    @com.aliyun.core.annotation.NameInMap("CreateTime")
    private String createTime;

    @com.aliyun.core.annotation.NameInMap("CreateTimestamp")
    private Long createTimestamp;

    @com.aliyun.core.annotation.NameInMap("Creator")
    private String creator;

    @com.aliyun.core.annotation.NameInMap("CreatorType")
    private String creatorType;

    @com.aliyun.core.annotation.NameInMap("DnsGroup")
    private String dnsGroup;

    @com.aliyun.core.annotation.NameInMap("DnsGroupChanging")
    private Boolean dnsGroupChanging;

    @com.aliyun.core.annotation.NameInMap("IsPtr")
    private Boolean isPtr;

    @com.aliyun.core.annotation.NameInMap("ProxyPattern")
    private String proxyPattern;

    @com.aliyun.core.annotation.NameInMap("RecordCount")
    private Integer recordCount;

    @com.aliyun.core.annotation.NameInMap("Remark")
    private String remark;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.NameInMap("SlaveDns")
    private Boolean slaveDns;

    @com.aliyun.core.annotation.NameInMap("UpdateTime")
    private String updateTime;

    @com.aliyun.core.annotation.NameInMap("UpdateTimestamp")
    private Long updateTimestamp;

    @com.aliyun.core.annotation.NameInMap("ZoneId")
    private String zoneId;

    @com.aliyun.core.annotation.NameInMap("ZoneName")
    private String zoneName;

    @com.aliyun.core.annotation.NameInMap("ZoneTag")
    private String zoneTag;

    @com.aliyun.core.annotation.NameInMap("ZoneType")
    private String zoneType;

    private DescribeZoneInfoResponseBody(Builder builder) {
        this.bindEdgeDnsClusters = builder.bindEdgeDnsClusters;
        this.bindVpcs = builder.bindVpcs;
        this.createTime = builder.createTime;
        this.createTimestamp = builder.createTimestamp;
        this.creator = builder.creator;
        this.creatorType = builder.creatorType;
        this.dnsGroup = builder.dnsGroup;
        this.dnsGroupChanging = builder.dnsGroupChanging;
        this.isPtr = builder.isPtr;
        this.proxyPattern = builder.proxyPattern;
        this.recordCount = builder.recordCount;
        this.remark = builder.remark;
        this.requestId = builder.requestId;
        this.resourceGroupId = builder.resourceGroupId;
        this.slaveDns = builder.slaveDns;
        this.updateTime = builder.updateTime;
        this.updateTimestamp = builder.updateTimestamp;
        this.zoneId = builder.zoneId;
        this.zoneName = builder.zoneName;
        this.zoneTag = builder.zoneTag;
        this.zoneType = builder.zoneType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeZoneInfoResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return bindEdgeDnsClusters
     */
    public BindEdgeDnsClusters getBindEdgeDnsClusters() {
        return this.bindEdgeDnsClusters;
    }

    /**
     * @return bindVpcs
     */
    public BindVpcs getBindVpcs() {
        return this.bindVpcs;
    }

    /**
     * @return createTime
     */
    public String getCreateTime() {
        return this.createTime;
    }

    /**
     * @return createTimestamp
     */
    public Long getCreateTimestamp() {
        return this.createTimestamp;
    }

    /**
     * @return creator
     */
    public String getCreator() {
        return this.creator;
    }

    /**
     * @return creatorType
     */
    public String getCreatorType() {
        return this.creatorType;
    }

    /**
     * @return dnsGroup
     */
    public String getDnsGroup() {
        return this.dnsGroup;
    }

    /**
     * @return dnsGroupChanging
     */
    public Boolean getDnsGroupChanging() {
        return this.dnsGroupChanging;
    }

    /**
     * @return isPtr
     */
    public Boolean getIsPtr() {
        return this.isPtr;
    }

    /**
     * @return proxyPattern
     */
    public String getProxyPattern() {
        return this.proxyPattern;
    }

    /**
     * @return recordCount
     */
    public Integer getRecordCount() {
        return this.recordCount;
    }

    /**
     * @return remark
     */
    public String getRemark() {
        return this.remark;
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
     * @return slaveDns
     */
    public Boolean getSlaveDns() {
        return this.slaveDns;
    }

    /**
     * @return updateTime
     */
    public String getUpdateTime() {
        return this.updateTime;
    }

    /**
     * @return updateTimestamp
     */
    public Long getUpdateTimestamp() {
        return this.updateTimestamp;
    }

    /**
     * @return zoneId
     */
    public String getZoneId() {
        return this.zoneId;
    }

    /**
     * @return zoneName
     */
    public String getZoneName() {
        return this.zoneName;
    }

    /**
     * @return zoneTag
     */
    public String getZoneTag() {
        return this.zoneTag;
    }

    /**
     * @return zoneType
     */
    public String getZoneType() {
        return this.zoneType;
    }

    public static final class Builder {
        private BindEdgeDnsClusters bindEdgeDnsClusters; 
        private BindVpcs bindVpcs; 
        private String createTime; 
        private Long createTimestamp; 
        private String creator; 
        private String creatorType; 
        private String dnsGroup; 
        private Boolean dnsGroupChanging; 
        private Boolean isPtr; 
        private String proxyPattern; 
        private Integer recordCount; 
        private String remark; 
        private String requestId; 
        private String resourceGroupId; 
        private Boolean slaveDns; 
        private String updateTime; 
        private Long updateTimestamp; 
        private String zoneId; 
        private String zoneName; 
        private String zoneTag; 
        private String zoneType; 

        private Builder() {
        } 

        private Builder(DescribeZoneInfoResponseBody model) {
            this.bindEdgeDnsClusters = model.bindEdgeDnsClusters;
            this.bindVpcs = model.bindVpcs;
            this.createTime = model.createTime;
            this.createTimestamp = model.createTimestamp;
            this.creator = model.creator;
            this.creatorType = model.creatorType;
            this.dnsGroup = model.dnsGroup;
            this.dnsGroupChanging = model.dnsGroupChanging;
            this.isPtr = model.isPtr;
            this.proxyPattern = model.proxyPattern;
            this.recordCount = model.recordCount;
            this.remark = model.remark;
            this.requestId = model.requestId;
            this.resourceGroupId = model.resourceGroupId;
            this.slaveDns = model.slaveDns;
            this.updateTime = model.updateTime;
            this.updateTimestamp = model.updateTimestamp;
            this.zoneId = model.zoneId;
            this.zoneName = model.zoneName;
            this.zoneTag = model.zoneTag;
            this.zoneType = model.zoneType;
        } 

        /**
         * BindEdgeDnsClusters.
         */
        public Builder bindEdgeDnsClusters(BindEdgeDnsClusters bindEdgeDnsClusters) {
            this.bindEdgeDnsClusters = bindEdgeDnsClusters;
            return this;
        }

        /**
         * BindVpcs.
         */
        public Builder bindVpcs(BindVpcs bindVpcs) {
            this.bindVpcs = bindVpcs;
            return this;
        }

        /**
         * <p>The creation time. The time is displayed in UTC in the yyyy-MM-ddTHH:mmZ format.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-07-15T09:40Z</p>
         */
        public Builder createTime(String createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The creation timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1721036404000</p>
         */
        public Builder createTimestamp(Long createTimestamp) {
            this.createTimestamp = createTimestamp;
            return this;
        }

        /**
         * <p>The creator of the zone.</p>
         * 
         * <strong>example:</strong>
         * <p>141339776561****</p>
         */
        public Builder creator(String creator) {
            this.creator = creator;
            return this;
        }

        /**
         * <p>The type of the creator.</p>
         * 
         * <strong>example:</strong>
         * <p>USER</p>
         */
        public Builder creatorType(String creatorType) {
            this.creatorType = creatorType;
            return this;
        }

        /**
         * <p>The built-in authoritative zone group. Valid values:</p>
         * <ul>
         * <li><strong>NORMAL_ZONE</strong>: Standard zone group.</li>
         * <li><strong>FAST_ZONE</strong>: Fast zone group.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>FAST_ZONE</p>
         */
        public Builder dnsGroup(String dnsGroup) {
            this.dnsGroup = dnsGroup;
            return this;
        }

        /**
         * <p>Indicates whether the zone is switching zone groups (between the standard zone group and the fast zone group). Valid values:</p>
         * <ul>
         * <li>true: Switching.</li>
         * <li>false: Not switching.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder dnsGroupChanging(Boolean dnsGroupChanging) {
            this.dnsGroupChanging = dnsGroupChanging;
            return this;
        }

        /**
         * <p>Indicates whether the zone is a reverse lookup zone. Valid values:</p>
         * <ul>
         * <li>true: Yes.</li>
         * <li>false: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder isPtr(Boolean isPtr) {
            this.isPtr = isPtr;
            return this;
        }

        /**
         * <p>Indicates whether recursive proxying for subdomains is enabled. Description:</p>
         * <ul>
         * <li><p>ZONE: Disabled. If a query is made for a non-existent subdomain under the domain name, NXDOMAIN is returned to indicate that the subdomain does not exist.</p>
         * </li>
         * <li><p>RECORD: Enabled. If a query is made for a non-existent subdomain under the domain name, the system queries the forwarding and recursive modules in sequence and responds with the final resolution result.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ZONE</p>
         */
        public Builder proxyPattern(String proxyPattern) {
            this.proxyPattern = proxyPattern;
            return this;
        }

        /**
         * <p>The total number of DNS records configured for the zone.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder recordCount(Integer recordCount) {
            this.recordCount = recordCount;
            return this;
        }

        /**
         * <p>The remark.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder remark(String remark) {
            this.remark = remark;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>F73F41A3-B6DD-42CA-A793-FFF93277835D</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The ID of the resource group to which the zone belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfmykd63gt****</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>Indicates whether Secondary DNS is enabled. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Enabled.</li>
         * <li><strong>false</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder slaveDns(Boolean slaveDns) {
            this.slaveDns = slaveDns;
            return this;
        }

        /**
         * <p>The update time. The time is displayed in UTC in the yyyy-MM-ddTHH:mmZ format.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-07-22T09:39Z</p>
         */
        public Builder updateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }

        /**
         * <p>The update timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1721641148000</p>
         */
        public Builder updateTimestamp(Long updateTimestamp) {
            this.updateTimestamp = updateTimestamp;
            return this;
        }

        /**
         * <p>The ID of the zone.</p>
         * 
         * <strong>example:</strong>
         * <p>df2d03865266bd9842306db586d3****</p>
         */
        public Builder zoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }

        /**
         * <p>The name of the zone.</p>
         * 
         * <strong>example:</strong>
         * <p>zone-test.cn</p>
         */
        public Builder zoneName(String zoneName) {
            this.zoneName = zoneName;
            return this;
        }

        /**
         * <p>The tag of the zone.</p>
         * 
         * <strong>example:</strong>
         * <p>pvtz</p>
         */
        public Builder zoneTag(String zoneTag) {
            this.zoneTag = zoneTag;
            return this;
        }

        /**
         * <p>The zone type. Valid values:</p>
         * <ul>
         * <li><strong>AUTH_ZONE</strong>: Authoritative zone.</li>
         * <li><strong>CLOUD_PRODUCT_ZONE</strong>: Cloud product authoritative zone.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>AUTH_ZONE</p>
         */
        public Builder zoneType(String zoneType) {
            this.zoneType = zoneType;
            return this;
        }

        public DescribeZoneInfoResponseBody build() {
            return new DescribeZoneInfoResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeZoneInfoResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeZoneInfoResponseBody</p>
     */
    public static class EdgeDnsCluster extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ClusterId")
        private String clusterId;

        @com.aliyun.core.annotation.NameInMap("ClusterName")
        private String clusterName;

        @com.aliyun.core.annotation.NameInMap("ClusterUserId")
        private Long clusterUserId;

        private EdgeDnsCluster(Builder builder) {
            this.clusterId = builder.clusterId;
            this.clusterName = builder.clusterName;
            this.clusterUserId = builder.clusterUserId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EdgeDnsCluster create() {
            return builder().build();
        }

        /**
         * @return clusterId
         */
        public String getClusterId() {
            return this.clusterId;
        }

        /**
         * @return clusterName
         */
        public String getClusterName() {
            return this.clusterName;
        }

        /**
         * @return clusterUserId
         */
        public Long getClusterUserId() {
            return this.clusterUserId;
        }

        public static final class Builder {
            private String clusterId; 
            private String clusterName; 
            private Long clusterUserId; 

            private Builder() {
            } 

            private Builder(EdgeDnsCluster model) {
                this.clusterId = model.clusterId;
                this.clusterName = model.clusterName;
                this.clusterUserId = model.clusterUserId;
            } 

            /**
             * ClusterId.
             */
            public Builder clusterId(String clusterId) {
                this.clusterId = clusterId;
                return this;
            }

            /**
             * ClusterName.
             */
            public Builder clusterName(String clusterName) {
                this.clusterName = clusterName;
                return this;
            }

            /**
             * ClusterUserId.
             */
            public Builder clusterUserId(Long clusterUserId) {
                this.clusterUserId = clusterUserId;
                return this;
            }

            public EdgeDnsCluster build() {
                return new EdgeDnsCluster(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeZoneInfoResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeZoneInfoResponseBody</p>
     */
    public static class BindEdgeDnsClusters extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EdgeDnsCluster")
        private java.util.List<EdgeDnsCluster> edgeDnsCluster;

        private BindEdgeDnsClusters(Builder builder) {
            this.edgeDnsCluster = builder.edgeDnsCluster;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BindEdgeDnsClusters create() {
            return builder().build();
        }

        /**
         * @return edgeDnsCluster
         */
        public java.util.List<EdgeDnsCluster> getEdgeDnsCluster() {
            return this.edgeDnsCluster;
        }

        public static final class Builder {
            private java.util.List<EdgeDnsCluster> edgeDnsCluster; 

            private Builder() {
            } 

            private Builder(BindEdgeDnsClusters model) {
                this.edgeDnsCluster = model.edgeDnsCluster;
            } 

            /**
             * EdgeDnsCluster.
             */
            public Builder edgeDnsCluster(java.util.List<EdgeDnsCluster> edgeDnsCluster) {
                this.edgeDnsCluster = edgeDnsCluster;
                return this;
            }

            public BindEdgeDnsClusters build() {
                return new BindEdgeDnsClusters(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeZoneInfoResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeZoneInfoResponseBody</p>
     */
    public static class Vpc extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("RegionName")
        private String regionName;

        @com.aliyun.core.annotation.NameInMap("VpcId")
        private String vpcId;

        @com.aliyun.core.annotation.NameInMap("VpcName")
        private String vpcName;

        @com.aliyun.core.annotation.NameInMap("VpcType")
        private String vpcType;

        @com.aliyun.core.annotation.NameInMap("VpcUserId")
        private Long vpcUserId;

        private Vpc(Builder builder) {
            this.regionId = builder.regionId;
            this.regionName = builder.regionName;
            this.vpcId = builder.vpcId;
            this.vpcName = builder.vpcName;
            this.vpcType = builder.vpcType;
            this.vpcUserId = builder.vpcUserId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Vpc create() {
            return builder().build();
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return regionName
         */
        public String getRegionName() {
            return this.regionName;
        }

        /**
         * @return vpcId
         */
        public String getVpcId() {
            return this.vpcId;
        }

        /**
         * @return vpcName
         */
        public String getVpcName() {
            return this.vpcName;
        }

        /**
         * @return vpcType
         */
        public String getVpcType() {
            return this.vpcType;
        }

        /**
         * @return vpcUserId
         */
        public Long getVpcUserId() {
            return this.vpcUserId;
        }

        public static final class Builder {
            private String regionId; 
            private String regionName; 
            private String vpcId; 
            private String vpcName; 
            private String vpcType; 
            private Long vpcUserId; 

            private Builder() {
            } 

            private Builder(Vpc model) {
                this.regionId = model.regionId;
                this.regionName = model.regionName;
                this.vpcId = model.vpcId;
                this.vpcName = model.vpcName;
                this.vpcType = model.vpcType;
                this.vpcUserId = model.vpcUserId;
            } 

            /**
             * RegionId.
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * RegionName.
             */
            public Builder regionName(String regionName) {
                this.regionName = regionName;
                return this;
            }

            /**
             * VpcId.
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
                return this;
            }

            /**
             * VpcName.
             */
            public Builder vpcName(String vpcName) {
                this.vpcName = vpcName;
                return this;
            }

            /**
             * VpcType.
             */
            public Builder vpcType(String vpcType) {
                this.vpcType = vpcType;
                return this;
            }

            /**
             * VpcUserId.
             */
            public Builder vpcUserId(Long vpcUserId) {
                this.vpcUserId = vpcUserId;
                return this;
            }

            public Vpc build() {
                return new Vpc(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeZoneInfoResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeZoneInfoResponseBody</p>
     */
    public static class BindVpcs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Vpc")
        private java.util.List<Vpc> vpc;

        private BindVpcs(Builder builder) {
            this.vpc = builder.vpc;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BindVpcs create() {
            return builder().build();
        }

        /**
         * @return vpc
         */
        public java.util.List<Vpc> getVpc() {
            return this.vpc;
        }

        public static final class Builder {
            private java.util.List<Vpc> vpc; 

            private Builder() {
            } 

            private Builder(BindVpcs model) {
                this.vpc = model.vpc;
            } 

            /**
             * Vpc.
             */
            public Builder vpc(java.util.List<Vpc> vpc) {
                this.vpc = vpc;
                return this;
            }

            public BindVpcs build() {
                return new BindVpcs(this);
            } 

        } 

    }
}
