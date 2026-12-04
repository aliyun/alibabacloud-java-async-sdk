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
 * {@link ListCloudAssetSchemasRequest} extends {@link RequestModel}
 *
 * <p>ListCloudAssetSchemasRequest</p>
 */
public class ListCloudAssetSchemasRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AssociatedDataOnly")
    private Boolean associatedDataOnly;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CloudAssetTypes")
    private java.util.List<CloudAssetTypes> cloudAssetTypes;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    private Integer currentPage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DataNames")
    private java.util.List<String> dataNames;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(maximum = 100)
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    private ListCloudAssetSchemasRequest(Builder builder) {
        super(builder);
        this.associatedDataOnly = builder.associatedDataOnly;
        this.cloudAssetTypes = builder.cloudAssetTypes;
        this.currentPage = builder.currentPage;
        this.dataNames = builder.dataNames;
        this.lang = builder.lang;
        this.pageSize = builder.pageSize;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListCloudAssetSchemasRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return associatedDataOnly
     */
    public Boolean getAssociatedDataOnly() {
        return this.associatedDataOnly;
    }

    /**
     * @return cloudAssetTypes
     */
    public java.util.List<CloudAssetTypes> getCloudAssetTypes() {
        return this.cloudAssetTypes;
    }

    /**
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    /**
     * @return dataNames
     */
    public java.util.List<String> getDataNames() {
        return this.dataNames;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public static final class Builder extends Request.Builder<ListCloudAssetSchemasRequest, Builder> {
        private Boolean associatedDataOnly; 
        private java.util.List<CloudAssetTypes> cloudAssetTypes; 
        private Integer currentPage; 
        private java.util.List<String> dataNames; 
        private String lang; 
        private Integer pageSize; 
        private Long resourceDirectoryAccountId; 

        private Builder() {
            super();
        } 

        private Builder(ListCloudAssetSchemasRequest request) {
            super(request);
            this.associatedDataOnly = request.associatedDataOnly;
            this.cloudAssetTypes = request.cloudAssetTypes;
            this.currentPage = request.currentPage;
            this.dataNames = request.dataNames;
            this.lang = request.lang;
            this.pageSize = request.pageSize;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
        } 

        /**
         * <p>Specifies whether to filter out the properties that can be associated with other assets.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder associatedDataOnly(Boolean associatedDataOnly) {
            this.putQueryParameter("AssociatedDataOnly", associatedDataOnly);
            this.associatedDataOnly = associatedDataOnly;
            return this;
        }

        /**
         * <p>The list of asset type information for cloud assets.</p>
         */
        public Builder cloudAssetTypes(java.util.List<CloudAssetTypes> cloudAssetTypes) {
            this.putQueryParameter("CloudAssetTypes", cloudAssetTypes);
            this.cloudAssetTypes = cloudAssetTypes;
            return this;
        }

        /**
         * <p>The page number of the current page in a paging query. Default value: <strong>1</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder currentPage(Integer currentPage) {
            this.putQueryParameter("CurrentPage", currentPage);
            this.currentPage = currentPage;
            return this;
        }

        /**
         * <p>The list of asset data names.</p>
         */
        public Builder dataNames(java.util.List<String> dataNames) {
            this.putQueryParameter("DataNames", dataNames);
            this.dataNames = dataNames;
            return this;
        }

        /**
         * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese</li>
         * <li><strong>en</strong>: English</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The number of whitelist rules to return on each page in a paging query. Default value: <strong>10</strong>, which indicates that 10 whitelist rules are displayed on each page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        @Override
        public ListCloudAssetSchemasRequest build() {
            return new ListCloudAssetSchemasRequest(this);
        } 

    } 

    /**
     * 
     * {@link ListCloudAssetSchemasRequest} extends {@link TeaModel}
     *
     * <p>ListCloudAssetSchemasRequest</p>
     */
    public static class CloudAssetTypes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AssetSubType")
        private Integer assetSubType;

        @com.aliyun.core.annotation.NameInMap("AssetType")
        private Integer assetType;

        @com.aliyun.core.annotation.NameInMap("Vendor")
        private Integer vendor;

        private CloudAssetTypes(Builder builder) {
            this.assetSubType = builder.assetSubType;
            this.assetType = builder.assetType;
            this.vendor = builder.vendor;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CloudAssetTypes create() {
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
         * @return vendor
         */
        public Integer getVendor() {
            return this.vendor;
        }

        public static final class Builder {
            private Integer assetSubType; 
            private Integer assetType; 
            private Integer vendor; 

            private Builder() {
            } 

            private Builder(CloudAssetTypes model) {
                this.assetSubType = model.assetSubType;
                this.assetType = model.assetType;
                this.vendor = model.vendor;
            } 

            /**
             * <p>The child class of the cloud service. Asset type-child class. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: Elastic Compute Service (ECS) <ul>
             * <li><strong>1</strong>: Disk (storage)</li>
             * <li><strong>2</strong>: Security group</li>
             * <li><strong>100</strong>: Instance</li>
             * </ul>
             * </li>
             * <li><strong>1</strong>: load balancing<ul>
             * <li><strong>0</strong>: Server Load Balancer</li>
             * <li><strong>1</strong>: Application Load Balancer</li>
             * </ul>
             * </li>
             * <li><strong>3</strong>: ApsaraDB RDS database<ul>
             * <li><strong>0</strong>: Instance</li>
             * </ul>
             * </li>
             * <li><strong>4</strong>: ApsaraDB for MongoDB database<ul>
             * <li><strong>0</strong>: Instance</li>
             * </ul>
             * </li>
             * <li><strong>5</strong>: Tair (Redis® OSS-Compatible) database<ul>
             * <li><strong>0</strong>: Instance</li>
             * </ul>
             * </li>
             * <li><strong>6</strong>: Container Registry<ul>
             * <li><strong>1</strong>: Enterprise Edition</li>
             * <li><strong>2</strong>: Personal Edition</li>
             * </ul>
             * </li>
             * <li><strong>8</strong>: Container Service for Kubernetes<ul>
             * <li><strong>0</strong>: Cluster</li>
             * </ul>
             * </li>
             * <li><strong>9</strong>: Virtual Private Cloud (VPC)<ul>
             * <li><strong>0</strong>: NAT gateway</li>
             * <li><strong>1</strong>: EIP</li>
             * <li><strong>2</strong>: VPN</li>
             * <li><strong>3</strong>: Flow log</li>
             * </ul>
             * </li>
             * <li><strong>11</strong>: ActionTrail<ul>
             * <li><strong>0</strong>: Trail</li>
             * </ul>
             * </li>
             * <li><strong>12</strong>: Alibaba Cloud CDN<ul>
             * <li><strong>0</strong>: Instance</li>
             * </ul>
             * </li>
             * <li><strong>13</strong>: Certificate Management Service<ul>
             * <li><strong>0</strong>: Certificate</li>
             * </ul>
             * </li>
             * <li><strong>14</strong>: Yunxiao<ul>
             * <li><strong>0</strong>: Organization</li>
             * </ul>
             * </li>
             * <li><strong>16</strong>: Anti-DDoS<ul>
             * <li><strong>0</strong>: Instance</li>
             * </ul>
             * </li>
             * <li><strong>17</strong>: Web Application Firewall (WAF)<ul>
             * <li><strong>0</strong>: Domain name</li>
             * </ul>
             * </li>
             * <li><strong>18</strong>: Object Storage Service (OSS)<ul>
             * <li><strong>0</strong>: Bucket</li>
             * </ul>
             * </li>
             * <li><strong>19</strong>: PolarDB cloud-native relational database<ul>
             * <li><strong>0</strong>: Cluster</li>
             * </ul>
             * </li>
             * <li><strong>20</strong>: ApsaraDB RDS for PostgreSQL database<ul>
             * <li><strong>0</strong>: Instance</li>
             * </ul>
             * </li>
             * <li><strong>21</strong>: Microservices DPI engine<ul>
             * <li><strong>0</strong>: Cluster</li>
             * </ul>
             * </li>
             * <li><strong>22</strong>: File Storage NAS<ul>
             * <li><strong>0</strong>: File system</li>
             * </ul>
             * </li>
             * <li><strong>23</strong>: Data Security Center<ul>
             * <li><strong>0</strong>: Instance</li>
             * </ul>
             * </li>
             * <li><strong>24</strong>: Elastic IP Address<ul>
             * <li><strong>0</strong>: Anycast EIP</li>
             * </ul>
             * </li>
             * <li><strong>25</strong>: EIAM<ul>
             * <li><strong>0</strong>: Instance</li>
             * </ul>
             * </li>
             * <li><strong>26</strong>: PolarDB-X<ul>
             * <li><strong>0</strong>: Instance</li>
             * </ul>
             * </li>
             * <li><strong>27</strong>: Elasticsearch<ul>
             * <li><strong>0</strong>: Instance</li>
             * </ul>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder assetSubType(Integer assetSubType) {
                this.assetSubType = assetSubType;
                return this;
            }

            /**
             * <p>The type of the asset. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: Elastic Compute Service (ECS) server</li>
             * <li><strong>1</strong>: load balancing</li>
             * <li><strong>3</strong>: ApsaraDB RDS database</li>
             * <li><strong>4</strong>: ApsaraDB for MongoDB database</li>
             * <li><strong>5</strong>: Tair (Redis® OSS-Compatible) database</li>
             * <li><strong>6</strong>: Container Registry</li>
             * <li><strong>8</strong>: Container Service for Kubernetes</li>
             * <li><strong>9</strong>: Virtual Private Cloud (VPC)</li>
             * <li><strong>11</strong>: ActionTrail</li>
             * <li><strong>12</strong>: Alibaba Cloud CDN</li>
             * <li><strong>13</strong>: Certificate Management Service</li>
             * <li><strong>14</strong>: Yunxiao</li>
             * <li><strong>16</strong>: Anti-DDoS</li>
             * <li><strong>17</strong>: Web Application Firewall (WAF)</li>
             * <li><strong>18</strong>: Object Storage Service (OSS)</li>
             * <li><strong>19</strong>: PolarDB cloud-native relational database</li>
             * <li><strong>20</strong>: ApsaraDB RDS for PostgreSQL database</li>
             * <li><strong>21</strong>: Microservices DPI engine</li>
             * <li><strong>22</strong>: File Storage NAS</li>
             * <li><strong>23</strong>: Data Security Center</li>
             * <li><strong>24</strong>: Elastic IP Address</li>
             * <li><strong>25</strong>: EIAM</li>
             * <li><strong>26</strong>: PolarDB-X</li>
             * <li><strong>27</strong>: Elasticsearch</li>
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
             * <p>The server vendor. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: Alibaba Cloud asset</li>
             * <li><strong>1</strong>: Non-cloud asset</li>
             * <li><strong>2</strong>: IDC asset</li>
             * <li><strong>3</strong>, <strong>4</strong>, <strong>5</strong>, <strong>7</strong>: Other cloud assets</li>
             * <li><strong>8</strong>: Lightweight asset</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder vendor(Integer vendor) {
                this.vendor = vendor;
                return this;
            }

            public CloudAssetTypes build() {
                return new CloudAssetTypes(this);
            } 

        } 

    }
}
