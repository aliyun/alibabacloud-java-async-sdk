// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.esa20240910.models;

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
 * {@link ListVpcTunnelsResponseBody} extends {@link TeaModel}
 *
 * <p>ListVpcTunnelsResponseBody</p>
 */
public class ListVpcTunnelsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    @com.aliyun.core.annotation.NameInMap("TotalPage")
    private Integer totalPage;

    @com.aliyun.core.annotation.NameInMap("VpcTunnels")
    private java.util.List<VpcTunnels> vpcTunnels;

    private ListVpcTunnelsResponseBody(Builder builder) {
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
        this.totalPage = builder.totalPage;
        this.vpcTunnels = builder.vpcTunnels;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListVpcTunnelsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    /**
     * @return totalPage
     */
    public Integer getTotalPage() {
        return this.totalPage;
    }

    /**
     * @return vpcTunnels
     */
    public java.util.List<VpcTunnels> getVpcTunnels() {
        return this.vpcTunnels;
    }

    public static final class Builder {
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private Integer totalCount; 
        private Integer totalPage; 
        private java.util.List<VpcTunnels> vpcTunnels; 

        private Builder() {
        } 

        private Builder(ListVpcTunnelsResponseBody model) {
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
            this.totalPage = model.totalPage;
            this.vpcTunnels = model.vpcTunnels;
        } 

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>A1B2C3D4-1234-5678-9012-E1F2G3H4I5J6</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        /**
         * <p>The total number of pages.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalPage(Integer totalPage) {
            this.totalPage = totalPage;
            return this;
        }

        /**
         * <p>The VPC tunnel list.</p>
         */
        public Builder vpcTunnels(java.util.List<VpcTunnels> vpcTunnels) {
            this.vpcTunnels = vpcTunnels;
            return this;
        }

        public ListVpcTunnelsResponseBody build() {
            return new ListVpcTunnelsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListVpcTunnelsResponseBody} extends {@link TeaModel}
     *
     * <p>ListVpcTunnelsResponseBody</p>
     */
    public static class OriginPools extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("OriginPoolId")
        private Long originPoolId;

        @com.aliyun.core.annotation.NameInMap("OriginPoolName")
        private String originPoolName;

        private OriginPools(Builder builder) {
            this.originPoolId = builder.originPoolId;
            this.originPoolName = builder.originPoolName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OriginPools create() {
            return builder().build();
        }

        /**
         * @return originPoolId
         */
        public Long getOriginPoolId() {
            return this.originPoolId;
        }

        /**
         * @return originPoolName
         */
        public String getOriginPoolName() {
            return this.originPoolName;
        }

        public static final class Builder {
            private Long originPoolId; 
            private String originPoolName; 

            private Builder() {
            } 

            private Builder(OriginPools model) {
                this.originPoolId = model.originPoolId;
                this.originPoolName = model.originPoolName;
            } 

            /**
             * <p>The origin pool ID.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567893</p>
             */
            public Builder originPoolId(Long originPoolId) {
                this.originPoolId = originPoolId;
                return this;
            }

            /**
             * <p>The origin pool name.</p>
             * 
             * <strong>example:</strong>
             * <p>pool-1</p>
             */
            public Builder originPoolName(String originPoolName) {
                this.originPoolName = originPoolName;
                return this;
            }

            public OriginPools build() {
                return new OriginPools(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListVpcTunnelsResponseBody} extends {@link TeaModel}
     *
     * <p>ListVpcTunnelsResponseBody</p>
     */
    public static class Records extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("RecordId")
        private Long recordId;

        @com.aliyun.core.annotation.NameInMap("RecordName")
        private String recordName;

        private Records(Builder builder) {
            this.recordId = builder.recordId;
            this.recordName = builder.recordName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Records create() {
            return builder().build();
        }

        /**
         * @return recordId
         */
        public Long getRecordId() {
            return this.recordId;
        }

        /**
         * @return recordName
         */
        public String getRecordName() {
            return this.recordName;
        }

        public static final class Builder {
            private Long recordId; 
            private String recordName; 

            private Builder() {
            } 

            private Builder(Records model) {
                this.recordId = model.recordId;
                this.recordName = model.recordName;
            } 

            /**
             * <p>The record ID.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567892</p>
             */
            public Builder recordId(Long recordId) {
                this.recordId = recordId;
                return this;
            }

            /**
             * <p>The record name.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="http://www.example.com">www.example.com</a></p>
             */
            public Builder recordName(String recordName) {
                this.recordName = recordName;
                return this;
            }

            public Records build() {
                return new Records(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListVpcTunnelsResponseBody} extends {@link TeaModel}
     *
     * <p>ListVpcTunnelsResponseBody</p>
     */
    public static class References extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("OriginPools")
        private java.util.List<OriginPools> originPools;

        @com.aliyun.core.annotation.NameInMap("Records")
        private java.util.List<Records> records;

        @com.aliyun.core.annotation.NameInMap("SiteId")
        private Long siteId;

        @com.aliyun.core.annotation.NameInMap("SiteName")
        private String siteName;

        private References(Builder builder) {
            this.originPools = builder.originPools;
            this.records = builder.records;
            this.siteId = builder.siteId;
            this.siteName = builder.siteName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static References create() {
            return builder().build();
        }

        /**
         * @return originPools
         */
        public java.util.List<OriginPools> getOriginPools() {
            return this.originPools;
        }

        /**
         * @return records
         */
        public java.util.List<Records> getRecords() {
            return this.records;
        }

        /**
         * @return siteId
         */
        public Long getSiteId() {
            return this.siteId;
        }

        /**
         * @return siteName
         */
        public String getSiteName() {
            return this.siteName;
        }

        public static final class Builder {
            private java.util.List<OriginPools> originPools; 
            private java.util.List<Records> records; 
            private Long siteId; 
            private String siteName; 

            private Builder() {
            } 

            private Builder(References model) {
                this.originPools = model.originPools;
                this.records = model.records;
                this.siteId = model.siteId;
                this.siteName = model.siteName;
            } 

            /**
             * <p>The list of origin pools that reference the tunnel route.</p>
             */
            public Builder originPools(java.util.List<OriginPools> originPools) {
                this.originPools = originPools;
                return this;
            }

            /**
             * <p>The list of DNS records that reference the tunnel route.</p>
             */
            public Builder records(java.util.List<Records> records) {
                this.records = records;
                return this;
            }

            /**
             * <p>The site ID.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567894</p>
             */
            public Builder siteId(Long siteId) {
                this.siteId = siteId;
                return this;
            }

            /**
             * <p>The site name.</p>
             * 
             * <strong>example:</strong>
             * <p>example.com</p>
             */
            public Builder siteName(String siteName) {
                this.siteName = siteName;
                return this;
            }

            public References build() {
                return new References(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListVpcTunnelsResponseBody} extends {@link TeaModel}
     *
     * <p>ListVpcTunnelsResponseBody</p>
     */
    public static class Routes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Endpoint")
        private String endpoint;

        @com.aliyun.core.annotation.NameInMap("References")
        private java.util.List<References> references;

        @com.aliyun.core.annotation.NameInMap("Region")
        private String region;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("TunnelRouteId")
        private Long tunnelRouteId;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("UpdateTime")
        private String updateTime;

        @com.aliyun.core.annotation.NameInMap("VSwitchIds")
        private java.util.List<String> vSwitchIds;

        @com.aliyun.core.annotation.NameInMap("VpcId")
        private String vpcId;

        @com.aliyun.core.annotation.NameInMap("VpcTunnelId")
        private Long vpcTunnelId;

        private Routes(Builder builder) {
            this.createTime = builder.createTime;
            this.description = builder.description;
            this.endpoint = builder.endpoint;
            this.references = builder.references;
            this.region = builder.region;
            this.status = builder.status;
            this.tunnelRouteId = builder.tunnelRouteId;
            this.type = builder.type;
            this.updateTime = builder.updateTime;
            this.vSwitchIds = builder.vSwitchIds;
            this.vpcId = builder.vpcId;
            this.vpcTunnelId = builder.vpcTunnelId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Routes create() {
            return builder().build();
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return endpoint
         */
        public String getEndpoint() {
            return this.endpoint;
        }

        /**
         * @return references
         */
        public java.util.List<References> getReferences() {
            return this.references;
        }

        /**
         * @return region
         */
        public String getRegion() {
            return this.region;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return tunnelRouteId
         */
        public Long getTunnelRouteId() {
            return this.tunnelRouteId;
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
         * @return vSwitchIds
         */
        public java.util.List<String> getVSwitchIds() {
            return this.vSwitchIds;
        }

        /**
         * @return vpcId
         */
        public String getVpcId() {
            return this.vpcId;
        }

        /**
         * @return vpcTunnelId
         */
        public Long getVpcTunnelId() {
            return this.vpcTunnelId;
        }

        public static final class Builder {
            private String createTime; 
            private String description; 
            private String endpoint; 
            private java.util.List<References> references; 
            private String region; 
            private String status; 
            private Long tunnelRouteId; 
            private String type; 
            private String updateTime; 
            private java.util.List<String> vSwitchIds; 
            private String vpcId; 
            private Long vpcTunnelId; 

            private Builder() {
            } 

            private Builder(Routes model) {
                this.createTime = model.createTime;
                this.description = model.description;
                this.endpoint = model.endpoint;
                this.references = model.references;
                this.region = model.region;
                this.status = model.status;
                this.tunnelRouteId = model.tunnelRouteId;
                this.type = model.type;
                this.updateTime = model.updateTime;
                this.vSwitchIds = model.vSwitchIds;
                this.vpcId = model.vpcId;
                this.vpcTunnelId = model.vpcTunnelId;
            } 

            /**
             * <p>The creation time in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2025-01-01T00:00:00Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The description.</p>
             * 
             * <strong>example:</strong>
             * <p>Production cluster</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The cloud resource identity. For ECS, ALB, NLB, CLB, and ENI, the value is the instance ID. For OSS, the value is the bucket name. For IpTarget, the value is the destination IP address in the VPC. For VpcDomain, the value is the domain name that can be parsed in the VPC. For RDS, the value is the internal network connection domain name of the RDS instance.</p>
             * 
             * <strong>example:</strong>
             * <p>i-bp1xxxxxxxx</p>
             */
            public Builder endpoint(String endpoint) {
                this.endpoint = endpoint;
                return this;
            }

            /**
             * <p>The resources that reference the tunnel route, grouped by site. An empty array is returned if no resources reference the route.</p>
             */
            public Builder references(java.util.List<References> references) {
                this.references = references;
                return this;
            }

            /**
             * <p>The region where the cloud resource is located.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder region(String region) {
                this.region = region;
                return this;
            }

            /**
             * <p>The status of the tunnel route.</p>
             * 
             * <strong>example:</strong>
             * <p>active</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The tunnel route ID.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567891</p>
             */
            public Builder tunnelRouteId(Long tunnelRouteId) {
                this.tunnelRouteId = tunnelRouteId;
                return this;
            }

            /**
             * <p>The type of the cloud resource.</p>
             * 
             * <strong>example:</strong>
             * <p>ECS</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The update time in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2025-01-01T00:00:00Z</p>
             */
            public Builder updateTime(String updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            /**
             * <p>The list of vSwitch IDs.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;vsw-bp1xxxxxxxx&quot;]</p>
             */
            public Builder vSwitchIds(java.util.List<String> vSwitchIds) {
                this.vSwitchIds = vSwitchIds;
                return this;
            }

            /**
             * <p>The instance ID of the VPC where the cloud resource is located. This parameter is empty if not specified.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-bp1xxxxxxxx</p>
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
                return this;
            }

            /**
             * <p>The parent VPC tunnel ID.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567890</p>
             */
            public Builder vpcTunnelId(Long vpcTunnelId) {
                this.vpcTunnelId = vpcTunnelId;
                return this;
            }

            public Routes build() {
                return new Routes(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListVpcTunnelsResponseBody} extends {@link TeaModel}
     *
     * <p>ListVpcTunnelsResponseBody</p>
     */
    public static class VpcTunnels extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Routes")
        private java.util.List<Routes> routes;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("UpdateTime")
        private String updateTime;

        @com.aliyun.core.annotation.NameInMap("VpcTunnelId")
        private Long vpcTunnelId;

        private VpcTunnels(Builder builder) {
            this.createTime = builder.createTime;
            this.description = builder.description;
            this.name = builder.name;
            this.routes = builder.routes;
            this.status = builder.status;
            this.updateTime = builder.updateTime;
            this.vpcTunnelId = builder.vpcTunnelId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static VpcTunnels create() {
            return builder().build();
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return routes
         */
        public java.util.List<Routes> getRoutes() {
            return this.routes;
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
         * @return vpcTunnelId
         */
        public Long getVpcTunnelId() {
            return this.vpcTunnelId;
        }

        public static final class Builder {
            private String createTime; 
            private String description; 
            private String name; 
            private java.util.List<Routes> routes; 
            private String status; 
            private String updateTime; 
            private Long vpcTunnelId; 

            private Builder() {
            } 

            private Builder(VpcTunnels model) {
                this.createTime = model.createTime;
                this.description = model.description;
                this.name = model.name;
                this.routes = model.routes;
                this.status = model.status;
                this.updateTime = model.updateTime;
                this.vpcTunnelId = model.vpcTunnelId;
            } 

            /**
             * <p>The creation time in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2025-01-01T00:00:00Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The description.</p>
             * 
             * <strong>example:</strong>
             * <p>Office VPC back-to-origin tunnel</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The VPC tunnel name.</p>
             * 
             * <strong>example:</strong>
             * <p>my-vpc-tunnel</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The list of tunnel routes, where each route contains referenced resources.</p>
             */
            public Builder routes(java.util.List<Routes> routes) {
                this.routes = routes;
                return this;
            }

            /**
             * <p>The status of the VPC tunnel.</p>
             * 
             * <strong>example:</strong>
             * <p>active</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The update time in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2025-01-01T00:00:00Z</p>
             */
            public Builder updateTime(String updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            /**
             * <p>The VPC tunnel ID.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567890</p>
             */
            public Builder vpcTunnelId(Long vpcTunnelId) {
                this.vpcTunnelId = vpcTunnelId;
                return this;
            }

            public VpcTunnels build() {
                return new VpcTunnels(this);
            } 

        } 

    }
}
