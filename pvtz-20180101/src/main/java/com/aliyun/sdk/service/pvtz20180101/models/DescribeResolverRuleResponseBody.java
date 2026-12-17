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
 * {@link DescribeResolverRuleResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeResolverRuleResponseBody</p>
 */
public class DescribeResolverRuleResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("BindEdgeDnsClusters")
    private java.util.List<BindEdgeDnsClusters> bindEdgeDnsClusters;

    @com.aliyun.core.annotation.NameInMap("BindVpcs")
    private java.util.List<BindVpcs> bindVpcs;

    @com.aliyun.core.annotation.NameInMap("CreateTime")
    private String createTime;

    @com.aliyun.core.annotation.NameInMap("CreateTimestamp")
    private Long createTimestamp;

    @com.aliyun.core.annotation.NameInMap("EndpointId")
    private String endpointId;

    @com.aliyun.core.annotation.NameInMap("EndpointName")
    private String endpointName;

    @com.aliyun.core.annotation.NameInMap("ForwardIps")
    private java.util.List<ForwardIps> forwardIps;

    @com.aliyun.core.annotation.NameInMap("Id")
    private String id;

    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Type")
    private String type;

    @com.aliyun.core.annotation.NameInMap("UpdateTime")
    private String updateTime;

    @com.aliyun.core.annotation.NameInMap("UpdateTimestamp")
    private Long updateTimestamp;

    @com.aliyun.core.annotation.NameInMap("ZoneName")
    private String zoneName;

    private DescribeResolverRuleResponseBody(Builder builder) {
        this.bindEdgeDnsClusters = builder.bindEdgeDnsClusters;
        this.bindVpcs = builder.bindVpcs;
        this.createTime = builder.createTime;
        this.createTimestamp = builder.createTimestamp;
        this.endpointId = builder.endpointId;
        this.endpointName = builder.endpointName;
        this.forwardIps = builder.forwardIps;
        this.id = builder.id;
        this.name = builder.name;
        this.requestId = builder.requestId;
        this.type = builder.type;
        this.updateTime = builder.updateTime;
        this.updateTimestamp = builder.updateTimestamp;
        this.zoneName = builder.zoneName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeResolverRuleResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return bindEdgeDnsClusters
     */
    public java.util.List<BindEdgeDnsClusters> getBindEdgeDnsClusters() {
        return this.bindEdgeDnsClusters;
    }

    /**
     * @return bindVpcs
     */
    public java.util.List<BindVpcs> getBindVpcs() {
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
     * @return forwardIps
     */
    public java.util.List<ForwardIps> getForwardIps() {
        return this.forwardIps;
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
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
     * @return zoneName
     */
    public String getZoneName() {
        return this.zoneName;
    }

    public static final class Builder {
        private java.util.List<BindEdgeDnsClusters> bindEdgeDnsClusters; 
        private java.util.List<BindVpcs> bindVpcs; 
        private String createTime; 
        private Long createTimestamp; 
        private String endpointId; 
        private String endpointName; 
        private java.util.List<ForwardIps> forwardIps; 
        private String id; 
        private String name; 
        private String requestId; 
        private String type; 
        private String updateTime; 
        private Long updateTimestamp; 
        private String zoneName; 

        private Builder() {
        } 

        private Builder(DescribeResolverRuleResponseBody model) {
            this.bindEdgeDnsClusters = model.bindEdgeDnsClusters;
            this.bindVpcs = model.bindVpcs;
            this.createTime = model.createTime;
            this.createTimestamp = model.createTimestamp;
            this.endpointId = model.endpointId;
            this.endpointName = model.endpointName;
            this.forwardIps = model.forwardIps;
            this.id = model.id;
            this.name = model.name;
            this.requestId = model.requestId;
            this.type = model.type;
            this.updateTime = model.updateTime;
            this.updateTimestamp = model.updateTimestamp;
            this.zoneName = model.zoneName;
        } 

        /**
         * <p>The list of associated self-managed DNS clusters.</p>
         */
        public Builder bindEdgeDnsClusters(java.util.List<BindEdgeDnsClusters> bindEdgeDnsClusters) {
            this.bindEdgeDnsClusters = bindEdgeDnsClusters;
            return this;
        }

        /**
         * <p>The list of VPCs associated with the forwarding rule.</p>
         */
        public Builder bindVpcs(java.util.List<BindVpcs> bindVpcs) {
            this.bindVpcs = bindVpcs;
            return this;
        }

        /**
         * <p>The creation time. The format is yyyy-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2020-07-13 10:51:44</p>
         */
        public Builder createTime(String createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The creation timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1594608704000</p>
         */
        public Builder createTimestamp(Long createTimestamp) {
            this.createTimestamp = createTimestamp;
            return this;
        }

        /**
         * <p>The ID of the endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>hr****</p>
         */
        public Builder endpointId(String endpointId) {
            this.endpointId = endpointId;
            return this;
        }

        /**
         * <p>The name of the endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>Endpoint-test</p>
         */
        public Builder endpointName(String endpointName) {
            this.endpointName = endpointName;
            return this;
        }

        /**
         * <p>The list of destination IP addresses.</p>
         */
        public Builder forwardIps(java.util.List<ForwardIps> forwardIps) {
            this.forwardIps = forwardIps;
            return this;
        }

        /**
         * <p>The ID of the forwarding rule.</p>
         * 
         * <strong>example:</strong>
         * <p>hr****</p>
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * <p>The name of the forwarding rule.</p>
         * 
         * <strong>example:</strong>
         * <p>Forwarding rule-test</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>13D5113B-7E34-407F-A9C1-D96CD2B04277</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The type of the forwarding rule. Only forwarding to external IP addresses is supported. Valid values:</p>
         * <p>OUTBOUND: forwards traffic to external IP addresses.</p>
         * 
         * <strong>example:</strong>
         * <p>OUTBOUND</p>
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * <p>The update time. The format is yyyy-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2020-07-13 10:51:44</p>
         */
        public Builder updateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }

        /**
         * <p>The update timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1594608704000</p>
         */
        public Builder updateTimestamp(Long updateTimestamp) {
            this.updateTimestamp = updateTimestamp;
            return this;
        }

        /**
         * <p>The name of the forwarding zone.</p>
         * 
         * <strong>example:</strong>
         * <p>example.com</p>
         */
        public Builder zoneName(String zoneName) {
            this.zoneName = zoneName;
            return this;
        }

        public DescribeResolverRuleResponseBody build() {
            return new DescribeResolverRuleResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeResolverRuleResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeResolverRuleResponseBody</p>
     */
    public static class BindEdgeDnsClusters extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ClusterId")
        private String clusterId;

        @com.aliyun.core.annotation.NameInMap("ClusterName")
        private String clusterName;

        @com.aliyun.core.annotation.NameInMap("ClusterUserId")
        private Long clusterUserId;

        private BindEdgeDnsClusters(Builder builder) {
            this.clusterId = builder.clusterId;
            this.clusterName = builder.clusterName;
            this.clusterUserId = builder.clusterUserId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BindEdgeDnsClusters create() {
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

            private Builder(BindEdgeDnsClusters model) {
                this.clusterId = model.clusterId;
                this.clusterName = model.clusterName;
                this.clusterUserId = model.clusterUserId;
            } 

            /**
             * <p>The ID of the self-managed DNS cluster.</p>
             * 
             * <strong>example:</strong>
             * <p>1344387</p>
             */
            public Builder clusterId(String clusterId) {
                this.clusterId = clusterId;
                return this;
            }

            /**
             * <p>The name of the self-managed DNS cluster.</p>
             * 
             * <strong>example:</strong>
             * <p>Test 1</p>
             */
            public Builder clusterName(String clusterName) {
                this.clusterName = clusterName;
                return this;
            }

            /**
             * <p>The ID of the owner of the self-managed DNS cluster.</p>
             * 
             * <strong>example:</strong>
             * <p>52352345</p>
             */
            public Builder clusterUserId(Long clusterUserId) {
                this.clusterUserId = clusterUserId;
                return this;
            }

            public BindEdgeDnsClusters build() {
                return new BindEdgeDnsClusters(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeResolverRuleResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeResolverRuleResponseBody</p>
     */
    public static class BindVpcs extends TeaModel {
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
        private String vpcUserId;

        private BindVpcs(Builder builder) {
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

        public static BindVpcs create() {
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
        public String getVpcUserId() {
            return this.vpcUserId;
        }

        public static final class Builder {
            private String regionId; 
            private String regionName; 
            private String vpcId; 
            private String vpcName; 
            private String vpcType; 
            private String vpcUserId; 

            private Builder() {
            } 

            private Builder(BindVpcs model) {
                this.regionId = model.regionId;
                this.regionName = model.regionName;
                this.vpcId = model.vpcId;
                this.vpcName = model.vpcName;
                this.vpcType = model.vpcType;
                this.vpcUserId = model.vpcUserId;
            } 

            /**
             * <p>The ID of the region.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The name of the region.</p>
             * 
             * <strong>example:</strong>
             * <p>Hangzhou test</p>
             */
            public Builder regionName(String regionName) {
                this.regionName = regionName;
                return this;
            }

            /**
             * <p>The VPC ID.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-f8zvrvr1payllgz38****</p>
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
                return this;
            }

            /**
             * <p>The name of the VPC.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-name-test</p>
             */
            public Builder vpcName(String vpcName) {
                this.vpcName = vpcName;
                return this;
            }

            /**
             * <p>The type of the VPC. Valid values:</p>
             * <ul>
             * <li><p>STANDARD: standard VPC.</p>
             * </li>
             * <li><p>EDS: Elastic Desktop Service (EDS) workspace VPC.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>STANDARD</p>
             */
            public Builder vpcType(String vpcType) {
                this.vpcType = vpcType;
                return this;
            }

            /**
             * <p>The ID of the VPC owner.</p>
             * 
             * <strong>example:</strong>
             * <p>32454****</p>
             */
            public Builder vpcUserId(String vpcUserId) {
                this.vpcUserId = vpcUserId;
                return this;
            }

            public BindVpcs build() {
                return new BindVpcs(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeResolverRuleResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeResolverRuleResponseBody</p>
     */
    public static class ForwardIps extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Ip")
        private String ip;

        @com.aliyun.core.annotation.NameInMap("Port")
        private Integer port;

        private ForwardIps(Builder builder) {
            this.ip = builder.ip;
            this.port = builder.port;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ForwardIps create() {
            return builder().build();
        }

        /**
         * @return ip
         */
        public String getIp() {
            return this.ip;
        }

        /**
         * @return port
         */
        public Integer getPort() {
            return this.port;
        }

        public static final class Builder {
            private String ip; 
            private Integer port; 

            private Builder() {
            } 

            private Builder(ForwardIps model) {
                this.ip = model.ip;
                this.port = model.port;
            } 

            /**
             * <p>The destination IP address.</p>
             * 
             * <strong>example:</strong>
             * <p>172.16.XX.XX</p>
             */
            public Builder ip(String ip) {
                this.ip = ip;
                return this;
            }

            /**
             * <p>The destination port number.</p>
             * 
             * <strong>example:</strong>
             * <p>80</p>
             */
            public Builder port(Integer port) {
                this.port = port;
                return this;
            }

            public ForwardIps build() {
                return new ForwardIps(this);
            } 

        } 

    }
}
