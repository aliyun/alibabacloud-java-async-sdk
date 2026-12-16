// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link ListRiskAttackSurfaceAssetsResponseBody} extends {@link TeaModel}
 *
 * <p>ListRiskAttackSurfaceAssetsResponseBody</p>
 */
public class ListRiskAttackSurfaceAssetsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("PageInfo")
    private PageInfo pageInfo;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("RiskAssets")
    private java.util.List<RiskAssets> riskAssets;

    private ListRiskAttackSurfaceAssetsResponseBody(Builder builder) {
        this.pageInfo = builder.pageInfo;
        this.requestId = builder.requestId;
        this.riskAssets = builder.riskAssets;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListRiskAttackSurfaceAssetsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return pageInfo
     */
    public PageInfo getPageInfo() {
        return this.pageInfo;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return riskAssets
     */
    public java.util.List<RiskAssets> getRiskAssets() {
        return this.riskAssets;
    }

    public static final class Builder {
        private PageInfo pageInfo; 
        private String requestId; 
        private java.util.List<RiskAssets> riskAssets; 

        private Builder() {
        } 

        private Builder(ListRiskAttackSurfaceAssetsResponseBody model) {
            this.pageInfo = model.pageInfo;
            this.requestId = model.requestId;
            this.riskAssets = model.riskAssets;
        } 

        /**
         * <p>The pagination information.</p>
         */
        public Builder pageInfo(PageInfo pageInfo) {
            this.pageInfo = pageInfo;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>3956048F-9D73-5EDB-834B-4827BB48****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of risky assets. Each item represents an attack surface risk record where the cloud asset serves as the endpoint.</p>
         */
        public Builder riskAssets(java.util.List<RiskAssets> riskAssets) {
            this.riskAssets = riskAssets;
            return this;
        }

        public ListRiskAttackSurfaceAssetsResponseBody build() {
            return new ListRiskAttackSurfaceAssetsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListRiskAttackSurfaceAssetsResponseBody} extends {@link TeaModel}
     *
     * <p>ListRiskAttackSurfaceAssetsResponseBody</p>
     */
    public static class PageInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Count")
        private Integer count;

        @com.aliyun.core.annotation.NameInMap("CurrentPage")
        private Integer currentPage;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Integer totalCount;

        private PageInfo(Builder builder) {
            this.count = builder.count;
            this.currentPage = builder.currentPage;
            this.pageSize = builder.pageSize;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PageInfo create() {
            return builder().build();
        }

        /**
         * @return count
         */
        public Integer getCount() {
            return this.count;
        }

        /**
         * @return currentPage
         */
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        /**
         * @return pageSize
         */
        public Integer getPageSize() {
            return this.pageSize;
        }

        /**
         * @return totalCount
         */
        public Integer getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private Integer count; 
            private Integer currentPage; 
            private Integer pageSize; 
            private Integer totalCount; 

            private Builder() {
            } 

            private Builder(PageInfo model) {
                this.count = model.count;
                this.currentPage = model.currentPage;
                this.pageSize = model.pageSize;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The number of entries returned on the current page in a paged query.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder count(Integer count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The current page number returned in a paged query.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder currentPage(Integer currentPage) {
                this.currentPage = currentPage;
                return this;
            }

            /**
             * <p>The number of entries returned per page. Default value: 10.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of risky assets that meet the filter conditions.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder totalCount(Integer totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public PageInfo build() {
                return new PageInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListRiskAttackSurfaceAssetsResponseBody} extends {@link TeaModel}
     *
     * <p>ListRiskAttackSurfaceAssetsResponseBody</p>
     */
    public static class PathStatistics extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("HighCnt")
        private Integer highCnt;

        @com.aliyun.core.annotation.NameInMap("LowCnt")
        private Integer lowCnt;

        @com.aliyun.core.annotation.NameInMap("MediumCnt")
        private Integer mediumCnt;

        private PathStatistics(Builder builder) {
            this.highCnt = builder.highCnt;
            this.lowCnt = builder.lowCnt;
            this.mediumCnt = builder.mediumCnt;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PathStatistics create() {
            return builder().build();
        }

        /**
         * @return highCnt
         */
        public Integer getHighCnt() {
            return this.highCnt;
        }

        /**
         * @return lowCnt
         */
        public Integer getLowCnt() {
            return this.lowCnt;
        }

        /**
         * @return mediumCnt
         */
        public Integer getMediumCnt() {
            return this.mediumCnt;
        }

        public static final class Builder {
            private Integer highCnt; 
            private Integer lowCnt; 
            private Integer mediumCnt; 

            private Builder() {
            } 

            private Builder(PathStatistics model) {
                this.highCnt = model.highCnt;
                this.lowCnt = model.lowCnt;
                this.mediumCnt = model.mediumCnt;
            } 

            /**
             * <p>The number of high-risk paths. A path is considered high-risk if its score is not lower than the high-risk threshold. The default threshold is 80 and can be configured on the server.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder highCnt(Integer highCnt) {
                this.highCnt = highCnt;
                return this;
            }

            /**
             * <p>The number of low-risk paths. A path is considered low-risk if its score is lower than the medium-risk threshold. The default threshold is 50 and can be configured on the server.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder lowCnt(Integer lowCnt) {
                this.lowCnt = lowCnt;
                return this;
            }

            /**
             * <p>The number of medium-risk paths. A path is considered medium-risk if its score is not lower than the medium-risk threshold (default: 50) and lower than the high-risk threshold (default: 80). The thresholds can be configured on the server.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder mediumCnt(Integer mediumCnt) {
                this.mediumCnt = mediumCnt;
                return this;
            }

            public PathStatistics build() {
                return new PathStatistics(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListRiskAttackSurfaceAssetsResponseBody} extends {@link TeaModel}
     *
     * <p>ListRiskAttackSurfaceAssetsResponseBody</p>
     */
    public static class RiskAssets extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AssetSubType")
        private Integer assetSubType;

        @com.aliyun.core.annotation.NameInMap("AssetType")
        private Integer assetType;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("InstanceName")
        private String instanceName;

        @com.aliyun.core.annotation.NameInMap("InternetIp")
        private String internetIp;

        @com.aliyun.core.annotation.NameInMap("IntranetIp")
        private String intranetIp;

        @com.aliyun.core.annotation.NameInMap("PathCnt")
        private Integer pathCnt;

        @com.aliyun.core.annotation.NameInMap("PathStatistics")
        private PathStatistics pathStatistics;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("Tags")
        private java.util.List<String> tags;

        @com.aliyun.core.annotation.NameInMap("Uuid")
        private String uuid;

        @com.aliyun.core.annotation.NameInMap("Vendor")
        private Integer vendor;

        private RiskAssets(Builder builder) {
            this.assetSubType = builder.assetSubType;
            this.assetType = builder.assetType;
            this.id = builder.id;
            this.instanceId = builder.instanceId;
            this.instanceName = builder.instanceName;
            this.internetIp = builder.internetIp;
            this.intranetIp = builder.intranetIp;
            this.pathCnt = builder.pathCnt;
            this.pathStatistics = builder.pathStatistics;
            this.regionId = builder.regionId;
            this.tags = builder.tags;
            this.uuid = builder.uuid;
            this.vendor = builder.vendor;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RiskAssets create() {
            return builder().build();
        }

        /**
         * @return assetSubType
         */
        public Integer getAssetSubType() {
            return this.assetSubType;
        }

        /**
         * @return assetType
         */
        public Integer getAssetType() {
            return this.assetType;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return instanceName
         */
        public String getInstanceName() {
            return this.instanceName;
        }

        /**
         * @return internetIp
         */
        public String getInternetIp() {
            return this.internetIp;
        }

        /**
         * @return intranetIp
         */
        public String getIntranetIp() {
            return this.intranetIp;
        }

        /**
         * @return pathCnt
         */
        public Integer getPathCnt() {
            return this.pathCnt;
        }

        /**
         * @return pathStatistics
         */
        public PathStatistics getPathStatistics() {
            return this.pathStatistics;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return tags
         */
        public java.util.List<String> getTags() {
            return this.tags;
        }

        /**
         * @return uuid
         */
        public String getUuid() {
            return this.uuid;
        }

        /**
         * @return vendor
         */
        public Integer getVendor() {
            return this.vendor;
        }

        public static final class Builder {
            private Integer assetSubType; 
            private Integer assetType; 
            private Long id; 
            private String instanceId; 
            private String instanceName; 
            private String internetIp; 
            private String intranetIp; 
            private Integer pathCnt; 
            private PathStatistics pathStatistics; 
            private String regionId; 
            private java.util.List<String> tags; 
            private String uuid; 
            private Integer vendor; 

            private Builder() {
            } 

            private Builder(RiskAssets model) {
                this.assetSubType = model.assetSubType;
                this.assetType = model.assetType;
                this.id = model.id;
                this.instanceId = model.instanceId;
                this.instanceName = model.instanceName;
                this.internetIp = model.internetIp;
                this.intranetIp = model.intranetIp;
                this.pathCnt = model.pathCnt;
                this.pathStatistics = model.pathStatistics;
                this.regionId = model.regionId;
                this.tags = model.tags;
                this.uuid = model.uuid;
                this.vendor = model.vendor;
            } 

            /**
             * <p>The asset subtype code of the cloud service asset. This parameter is interpreted together with AssetType. Known valid values:</p>
             * <ul>
             * <li>When AssetType is 0 (ECS): <strong>100</strong>.</li>
             * <li>When AssetType is 1 (Load balancing): <strong>0</strong> indicates CLB, <strong>1</strong> indicates ALB, and <strong>3</strong> indicates NLB.</li>
             * <li>When AssetType is 9 (VPC): <strong>0</strong> indicates NAT gateway, and <strong>1</strong> indicates EIP.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder assetSubType(Integer assetSubType) {
                this.assetSubType = assetSubType;
                return this;
            }

            /**
             * <p>The asset type code of the cloud service asset in the cloud asset platform coding system. This parameter, together with Vendor and AssetSubType, forms a triplet to locate the asset type. Known valid values:</p>
             * <ul>
             * <li><strong>0</strong>: ECS.</li>
             * <li><strong>1</strong>: Load balancing (CLB, ALB, or NLB).</li>
             * <li><strong>3</strong>: ApsaraDB RDS.</li>
             * <li><strong>4</strong>: ApsaraDB for MongoDB.</li>
             * <li><strong>5</strong>: ApsaraDB for Redis.</li>
             * <li><strong>9</strong>: VPC (NAT gateway or EIP).</li>
             * <li><strong>12</strong>: CDN.</li>
             * <li><strong>13</strong>: Certificate.</li>
             * <li><strong>17</strong>: WAF.</li>
             * <li><strong>18</strong>: OSS.</li>
             * <li><strong>30</strong>: API Gateway.</li>
             * <li><strong>38</strong>: ECI.</li>
             * <li><strong>40</strong>: Function Compute.</li>
             * <li><strong>50</strong>: Domain name.</li>
             * <li><strong>53</strong>: PAI.</li>
             * <li><strong>71</strong>: ApsaraDB for Memcache.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder assetType(Integer assetType) {
                this.assetType = assetType;
                return this;
            }

            /**
             * <p>The ID of the risky asset record. This ID can be used as the value for the id filter key in Criteria.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The instance ID of the cloud service asset.</p>
             * 
             * <strong>example:</strong>
             * <p>i-bp1g6wxdwps7s9dz****</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The instance name. For ECS assets, the value is the machine name from the basic asset information in Security Center. For non-ECS assets, the value is the instance name from the cloud asset details. If the instance name cannot be obtained, the instance ID is used.</p>
             * 
             * <strong>example:</strong>
             * <p>abc_centos7.2_005</p>
             */
            public Builder instanceName(String instanceName) {
                this.instanceName = instanceName;
                return this;
            }

            /**
             * <p>The public IP address of the server. This field is returned only for ECS assets. For non-ECS assets, this field is empty.</p>
             * 
             * <strong>example:</strong>
             * <p>116.12.XX.XX</p>
             */
            public Builder internetIp(String internetIp) {
                this.internetIp = internetIp;
                return this;
            }

            /**
             * <p>The private IP address of the server. This field is returned only for ECS assets. For non-ECS assets, this field is empty.</p>
             * 
             * <strong>example:</strong>
             * <p>192.168.XX.XX</p>
             */
            public Builder intranetIp(String intranetIp) {
                this.intranetIp = intranetIp;
                return this;
            }

            /**
             * <p>The number of reachable attack paths that end at this asset. If the value is empty, 0 is returned.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder pathCnt(Integer pathCnt) {
                this.pathCnt = pathCnt;
                return this;
            }

            /**
             * <p>The statistics of risk levels for attack paths that end at this asset. The paths are counted in tiers based on path scores and thresholds.</p>
             */
            public Builder pathStatistics(PathStatistics pathStatistics) {
                this.pathStatistics = pathStatistics;
                return this;
            }

            /**
             * <p>The region ID of the asset.</p>
             * <blockquote>
             * <p>For the mappings between region IDs and region names, see <a href="https://help.aliyun.com/document_detail/40654.html">Regions and zones</a>.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The list of asset risk tags.</p>
             */
            public Builder tags(java.util.List<String> tags) {
                this.tags = tags;
                return this;
            }

            /**
             * <p>The UUID of the asset. For ECS assets, the value is the UUID of the Security Center agent on the server. For non-ECS assets, the value is the cloud service instance ID.</p>
             * 
             * <strong>example:</strong>
             * <p>dd803d9e-a337-4add-9c5b-7d503e08****</p>
             */
            public Builder uuid(String uuid) {
                this.uuid = uuid;
                return this;
            }

            /**
             * <p>The vendor code of the cloud service asset. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: Alibaba Cloud.</li>
             * <li><strong>3</strong>: Tencent Cloud.</li>
             * <li><strong>4</strong>: Huawei Cloud.</li>
             * <li><strong>5</strong>: Azure.</li>
             * <li><strong>7</strong>: AWS.</li>
             * <li><strong>14</strong>: Volcengine.</li>
             * <li><strong>16</strong>: GCP.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder vendor(Integer vendor) {
                this.vendor = vendor;
                return this;
            }

            public RiskAssets build() {
                return new RiskAssets(this);
            } 

        } 

    }
}
