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
 * {@link DescribeInboundEndpointsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeInboundEndpointsResponseBody</p>
 */
public class DescribeInboundEndpointsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("InboundEndpoints")
    private InboundEndpoints inboundEndpoints;

    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalItems")
    private Integer totalItems;

    @com.aliyun.core.annotation.NameInMap("TotalPages")
    private Integer totalPages;

    private DescribeInboundEndpointsResponseBody(Builder builder) {
        this.inboundEndpoints = builder.inboundEndpoints;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.totalItems = builder.totalItems;
        this.totalPages = builder.totalPages;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeInboundEndpointsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return inboundEndpoints
     */
    public InboundEndpoints getInboundEndpoints() {
        return this.inboundEndpoints;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalItems
     */
    public Integer getTotalItems() {
        return this.totalItems;
    }

    /**
     * @return totalPages
     */
    public Integer getTotalPages() {
        return this.totalPages;
    }

    public static final class Builder {
        private InboundEndpoints inboundEndpoints; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private Integer totalItems; 
        private Integer totalPages; 

        private Builder() {
        } 

        private Builder(DescribeInboundEndpointsResponseBody model) {
            this.inboundEndpoints = model.inboundEndpoints;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.totalItems = model.totalItems;
            this.totalPages = model.totalPages;
        } 

        /**
         * InboundEndpoints.
         */
        public Builder inboundEndpoints(InboundEndpoints inboundEndpoints) {
            this.inboundEndpoints = inboundEndpoints;
            return this;
        }

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The page size.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>39CB16E5-4180-49F2-A060-23C0ECEB80D9</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of items.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder totalItems(Integer totalItems) {
            this.totalItems = totalItems;
            return this;
        }

        /**
         * <p>The total number of pages.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalPages(Integer totalPages) {
            this.totalPages = totalPages;
            return this;
        }

        public DescribeInboundEndpointsResponseBody build() {
            return new DescribeInboundEndpointsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeInboundEndpointsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeInboundEndpointsResponseBody</p>
     */
    public static class IpConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AzId")
        private String azId;

        @com.aliyun.core.annotation.NameInMap("CidrBlock")
        private String cidrBlock;

        @com.aliyun.core.annotation.NameInMap("Ip")
        private String ip;

        @com.aliyun.core.annotation.NameInMap("VSwitchId")
        private String vSwitchId;

        private IpConfig(Builder builder) {
            this.azId = builder.azId;
            this.cidrBlock = builder.cidrBlock;
            this.ip = builder.ip;
            this.vSwitchId = builder.vSwitchId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static IpConfig create() {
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

            private Builder(IpConfig model) {
                this.azId = model.azId;
                this.cidrBlock = model.cidrBlock;
                this.ip = model.ip;
                this.vSwitchId = model.vSwitchId;
            } 

            /**
             * AzId.
             */
            public Builder azId(String azId) {
                this.azId = azId;
                return this;
            }

            /**
             * CidrBlock.
             */
            public Builder cidrBlock(String cidrBlock) {
                this.cidrBlock = cidrBlock;
                return this;
            }

            /**
             * Ip.
             */
            public Builder ip(String ip) {
                this.ip = ip;
                return this;
            }

            /**
             * VSwitchId.
             */
            public Builder vSwitchId(String vSwitchId) {
                this.vSwitchId = vSwitchId;
                return this;
            }

            public IpConfig build() {
                return new IpConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeInboundEndpointsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeInboundEndpointsResponseBody</p>
     */
    public static class IpConfigs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("IpConfig")
        private java.util.List<IpConfig> ipConfig;

        private IpConfigs(Builder builder) {
            this.ipConfig = builder.ipConfig;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static IpConfigs create() {
            return builder().build();
        }

        /**
         * @return ipConfig
         */
        public java.util.List<IpConfig> getIpConfig() {
            return this.ipConfig;
        }

        public static final class Builder {
            private java.util.List<IpConfig> ipConfig; 

            private Builder() {
            } 

            private Builder(IpConfigs model) {
                this.ipConfig = model.ipConfig;
            } 

            /**
             * IpConfig.
             */
            public Builder ipConfig(java.util.List<IpConfig> ipConfig) {
                this.ipConfig = ipConfig;
                return this;
            }

            public IpConfigs build() {
                return new IpConfigs(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeInboundEndpointsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeInboundEndpointsResponseBody</p>
     */
    public static class InboundEndpoint extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("CreateTimestamp")
        private Long createTimestamp;

        @com.aliyun.core.annotation.NameInMap("EndpointType")
        private String endpointType;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("IpConfigs")
        private IpConfigs ipConfigs;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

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

        private InboundEndpoint(Builder builder) {
            this.createTime = builder.createTime;
            this.createTimestamp = builder.createTimestamp;
            this.endpointType = builder.endpointType;
            this.id = builder.id;
            this.ipConfigs = builder.ipConfigs;
            this.name = builder.name;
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

        public static InboundEndpoint create() {
            return builder().build();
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
        public IpConfigs getIpConfigs() {
            return this.ipConfigs;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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
            private IpConfigs ipConfigs; 
            private String name; 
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

            private Builder(InboundEndpoint model) {
                this.createTime = model.createTime;
                this.createTimestamp = model.createTimestamp;
                this.endpointType = model.endpointType;
                this.id = model.id;
                this.ipConfigs = model.ipConfigs;
                this.name = model.name;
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
             * CreateTime.
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * CreateTimestamp.
             */
            public Builder createTimestamp(Long createTimestamp) {
                this.createTimestamp = createTimestamp;
                return this;
            }

            /**
             * EndpointType.
             */
            public Builder endpointType(String endpointType) {
                this.endpointType = endpointType;
                return this;
            }

            /**
             * Id.
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * IpConfigs.
             */
            public Builder ipConfigs(IpConfigs ipConfigs) {
                this.ipConfigs = ipConfigs;
                return this;
            }

            /**
             * Name.
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * SecurityGroupId.
             */
            public Builder securityGroupId(String securityGroupId) {
                this.securityGroupId = securityGroupId;
                return this;
            }

            /**
             * SpecVersion.
             */
            public Builder specVersion(String specVersion) {
                this.specVersion = specVersion;
                return this;
            }

            /**
             * Status.
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * UpdateTime.
             */
            public Builder updateTime(String updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            /**
             * UpdateTimestamp.
             */
            public Builder updateTimestamp(Long updateTimestamp) {
                this.updateTimestamp = updateTimestamp;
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
             * VpcRegionId.
             */
            public Builder vpcRegionId(String vpcRegionId) {
                this.vpcRegionId = vpcRegionId;
                return this;
            }

            public InboundEndpoint build() {
                return new InboundEndpoint(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeInboundEndpointsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeInboundEndpointsResponseBody</p>
     */
    public static class InboundEndpoints extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("InboundEndpoint")
        private java.util.List<InboundEndpoint> inboundEndpoint;

        private InboundEndpoints(Builder builder) {
            this.inboundEndpoint = builder.inboundEndpoint;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InboundEndpoints create() {
            return builder().build();
        }

        /**
         * @return inboundEndpoint
         */
        public java.util.List<InboundEndpoint> getInboundEndpoint() {
            return this.inboundEndpoint;
        }

        public static final class Builder {
            private java.util.List<InboundEndpoint> inboundEndpoint; 

            private Builder() {
            } 

            private Builder(InboundEndpoints model) {
                this.inboundEndpoint = model.inboundEndpoint;
            } 

            /**
             * InboundEndpoint.
             */
            public Builder inboundEndpoint(java.util.List<InboundEndpoint> inboundEndpoint) {
                this.inboundEndpoint = inboundEndpoint;
                return this;
            }

            public InboundEndpoints build() {
                return new InboundEndpoints(this);
            } 

        } 

    }
}
