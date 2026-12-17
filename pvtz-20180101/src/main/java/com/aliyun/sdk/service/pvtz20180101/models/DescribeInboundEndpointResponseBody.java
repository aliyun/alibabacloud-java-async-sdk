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
 * {@link DescribeInboundEndpointResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeInboundEndpointResponseBody</p>
 */
public class DescribeInboundEndpointResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CreateTime")
    private String createTime;

    @com.aliyun.core.annotation.NameInMap("CreateTimestamp")
    private Long createTimestamp;

    @com.aliyun.core.annotation.NameInMap("EndpointType")
    private String endpointType;

    @com.aliyun.core.annotation.NameInMap("Id")
    private String id;

    @com.aliyun.core.annotation.NameInMap("IpConfigs")
    private java.util.List<IpConfigs> ipConfigs;

    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SecurityGroupId")
    private String securityGroupId;

    @com.aliyun.core.annotation.NameInMap("SpecVersion")
    private String specVersion;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("UpdateTime")
    private String updateTime;

    @com.aliyun.core.annotation.NameInMap("UpdateTimestamp")
    private Long updateTimestamp;

    @com.aliyun.core.annotation.NameInMap("VpcId")
    private String vpcId;

    @com.aliyun.core.annotation.NameInMap("VpcName")
    private String vpcName;

    @com.aliyun.core.annotation.NameInMap("VpcRegionId")
    private String vpcRegionId;

    private DescribeInboundEndpointResponseBody(Builder builder) {
        this.createTime = builder.createTime;
        this.createTimestamp = builder.createTimestamp;
        this.endpointType = builder.endpointType;
        this.id = builder.id;
        this.ipConfigs = builder.ipConfigs;
        this.name = builder.name;
        this.requestId = builder.requestId;
        this.securityGroupId = builder.securityGroupId;
        this.specVersion = builder.specVersion;
        this.status = builder.status;
        this.updateTime = builder.updateTime;
        this.updateTimestamp = builder.updateTimestamp;
        this.vpcId = builder.vpcId;
        this.vpcName = builder.vpcName;
        this.vpcRegionId = builder.vpcRegionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeInboundEndpointResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
     * @return endpointType
     */
    public String getEndpointType() {
        return this.endpointType;
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return ipConfigs
     */
    public java.util.List<IpConfigs> getIpConfigs() {
        return this.ipConfigs;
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
     * @return securityGroupId
     */
    public String getSecurityGroupId() {
        return this.securityGroupId;
    }

    /**
     * @return specVersion
     */
    public String getSpecVersion() {
        return this.specVersion;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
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
     * @return vpcRegionId
     */
    public String getVpcRegionId() {
        return this.vpcRegionId;
    }

    public static final class Builder {
        private String createTime; 
        private Long createTimestamp; 
        private String endpointType; 
        private String id; 
        private java.util.List<IpConfigs> ipConfigs; 
        private String name; 
        private String requestId; 
        private String securityGroupId; 
        private String specVersion; 
        private String status; 
        private String updateTime; 
        private Long updateTimestamp; 
        private String vpcId; 
        private String vpcName; 
        private String vpcRegionId; 

        private Builder() {
        } 

        private Builder(DescribeInboundEndpointResponseBody model) {
            this.createTime = model.createTime;
            this.createTimestamp = model.createTimestamp;
            this.endpointType = model.endpointType;
            this.id = model.id;
            this.ipConfigs = model.ipConfigs;
            this.name = model.name;
            this.requestId = model.requestId;
            this.securityGroupId = model.securityGroupId;
            this.specVersion = model.specVersion;
            this.status = model.status;
            this.updateTime = model.updateTime;
            this.updateTimestamp = model.updateTimestamp;
            this.vpcId = model.vpcId;
            this.vpcName = model.vpcName;
            this.vpcRegionId = model.vpcRegionId;
        } 

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>2018-01-23T03:15Z</p>
         */
        public Builder createTime(String createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The creation timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1516775741000</p>
         */
        public Builder createTimestamp(Long createTimestamp) {
            this.createTimestamp = createTimestamp;
            return this;
        }

        /**
         * <p>The endpoint type. Valid values:</p>
         * <ul>
         * <li><strong>public</strong>: Internet-facing endpoint. Currently, only public endpoints are supported.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>src</p>
         */
        public Builder endpointType(String endpointType) {
            this.endpointType = endpointType;
            return this;
        }

        /**
         * <p>The endpoint ID, which uniquely identifies the endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>6726</p>
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * <p>The list of IP configurations.</p>
         */
        public Builder ipConfigs(java.util.List<IpConfigs> ipConfigs) {
            this.ipConfigs = ipConfigs;
            return this;
        }

        /**
         * <p>The endpoint name.</p>
         * 
         * <strong>example:</strong>
         * <p>endpoint-test-name</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>F0FCB52A-D512-41A0-8595-40234EDCFD8B</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The security group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-8vb3sigz86xc-group-test</p>
         */
        public Builder securityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }

        /**
         * <p>The specification version.</p>
         * <ul>
         * <li>standard: Standard Edition.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>standard</p>
         */
        public Builder specVersion(String specVersion) {
            this.specVersion = specVersion;
            return this;
        }

        /**
         * <p>The endpoint status. Valid values:</p>
         * <ul>
         * <li>SUCCESS: Normal.</li>
         * <li>INIT: Creating.</li>
         * <li>FAILED: Creation failed.</li>
         * <li>CHANGE_INIT: Modifying.</li>
         * <li>CHANGE_FAILED: Modification failed.</li>
         * <li>EXCEPTION: Abnormal.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The update time.</p>
         * 
         * <strong>example:</strong>
         * <p>2018-01-24T06:35Z</p>
         */
        public Builder updateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }

        /**
         * <p>The update timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1516775741000</p>
         */
        public Builder updateTimestamp(Long updateTimestamp) {
            this.updateTimestamp = updateTimestamp;
            return this;
        }

        /**
         * <p>The inbound VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-1111</p>
         */
        public Builder vpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }

        /**
         * <p>The inbound VPC name.</p>
         * 
         * <strong>example:</strong>
         * <p>daily-vpc-name</p>
         */
        public Builder vpcName(String vpcName) {
            this.vpcName = vpcName;
            return this;
        }

        /**
         * <p>The region ID of the inbound VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder vpcRegionId(String vpcRegionId) {
            this.vpcRegionId = vpcRegionId;
            return this;
        }

        public DescribeInboundEndpointResponseBody build() {
            return new DescribeInboundEndpointResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeInboundEndpointResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeInboundEndpointResponseBody</p>
     */
    public static class IpConfigs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AzId")
        private String azId;

        @com.aliyun.core.annotation.NameInMap("CidrBlock")
        private String cidrBlock;

        @com.aliyun.core.annotation.NameInMap("Ip")
        private String ip;

        @com.aliyun.core.annotation.NameInMap("VSwitchId")
        private String vSwitchId;

        private IpConfigs(Builder builder) {
            this.azId = builder.azId;
            this.cidrBlock = builder.cidrBlock;
            this.ip = builder.ip;
            this.vSwitchId = builder.vSwitchId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static IpConfigs create() {
            return builder().build();
        }

        /**
         * @return azId
         */
        public String getAzId() {
            return this.azId;
        }

        /**
         * @return cidrBlock
         */
        public String getCidrBlock() {
            return this.cidrBlock;
        }

        /**
         * @return ip
         */
        public String getIp() {
            return this.ip;
        }

        /**
         * @return vSwitchId
         */
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public static final class Builder {
            private String azId; 
            private String cidrBlock; 
            private String ip; 
            private String vSwitchId; 

            private Builder() {
            } 

            private Builder(IpConfigs model) {
                this.azId = model.azId;
                this.cidrBlock = model.cidrBlock;
                this.ip = model.ip;
                this.vSwitchId = model.vSwitchId;
            } 

            /**
             * <p>The zone ID of the vSwitch.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-a</p>
             */
            public Builder azId(String azId) {
                this.azId = azId;
                return this;
            }

            /**
             * <p>The IPv4 CIDR block of the vSwitch.</p>
             * 
             * <strong>example:</strong>
             * <p>172.16.0.0/24</p>
             */
            public Builder cidrBlock(String cidrBlock) {
                this.cidrBlock = cidrBlock;
                return this;
            }

            /**
             * <p>The IPv4 address.</p>
             * 
             * <strong>example:</strong>
             * <p>172.16.xx.xx</p>
             */
            public Builder ip(String ip) {
                this.ip = ip;
                return this;
            }

            /**
             * <p>The vSwitch ID.</p>
             * 
             * <strong>example:</strong>
             * <p>vsw-8vbmks7hzrmk-vswitch-id</p>
             */
            public Builder vSwitchId(String vSwitchId) {
                this.vSwitchId = vSwitchId;
                return this;
            }

            public IpConfigs build() {
                return new IpConfigs(this);
            } 

        } 

    }
}
