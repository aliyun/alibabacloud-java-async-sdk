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
 * {@link GetCloudAssetCriteriaRequest} extends {@link RequestModel}
 *
 * <p>GetCloudAssetCriteriaRequest</p>
 */
public class GetCloudAssetCriteriaRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CloudAssetTypes")
    private java.util.List<CloudAssetTypes> cloudAssetTypes;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Value")
    private String value;

    private GetCloudAssetCriteriaRequest(Builder builder) {
        super(builder);
        this.cloudAssetTypes = builder.cloudAssetTypes;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.value = builder.value;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetCloudAssetCriteriaRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return cloudAssetTypes
     */
    public java.util.List<CloudAssetTypes> getCloudAssetTypes() {
        return this.cloudAssetTypes;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return value
     */
    public String getValue() {
        return this.value;
    }

    public static final class Builder extends Request.Builder<GetCloudAssetCriteriaRequest, Builder> {
        private java.util.List<CloudAssetTypes> cloudAssetTypes; 
        private Long resourceDirectoryAccountId; 
        private String value; 

        private Builder() {
            super();
        } 

        private Builder(GetCloudAssetCriteriaRequest request) {
            super(request);
            this.cloudAssetTypes = request.cloudAssetTypes;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.value = request.value;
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
         * <p>The ID of the member account in the resource directory (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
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

        /**
         * <p>The fuzzy match value entered when querying cloud assets.</p>
         * 
         * <strong>example:</strong>
         * <p>testwww</p>
         */
        public Builder value(String value) {
            this.putQueryParameter("Value", value);
            this.value = value;
            return this;
        }

        @Override
        public GetCloudAssetCriteriaRequest build() {
            return new GetCloudAssetCriteriaRequest(this);
        } 

    } 

    /**
     * 
     * {@link GetCloudAssetCriteriaRequest} extends {@link TeaModel}
     *
     * <p>GetCloudAssetCriteriaRequest</p>
     */
    public static class CloudAssetTypes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AssetSubType")
        private Integer assetSubType;

        @com.aliyun.core.annotation.NameInMap("AssetType")
        private Integer assetType;

        private CloudAssetTypes(Builder builder) {
            this.assetSubType = builder.assetSubType;
            this.assetType = builder.assetType;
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

        public static final class Builder {
            private Integer assetSubType; 
            private Integer assetType; 

            private Builder() {
            } 

            private Builder(CloudAssetTypes model) {
                this.assetSubType = model.assetSubType;
                this.assetType = model.assetType;
            } 

            /**
             * <p>The subtype of the cloud service. The asset type and subtype. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: cloud server ECS <ul>
             * <li><strong>1</strong>: Disk (storage)</li>
             * <li><strong>2</strong>: Security group</li>
             * <li><strong>100</strong>: Instance</li>
             * </ul>
             * </li>
             * <li><strong>1</strong>: Server Load Balancer<ul>
             * <li><strong>0</strong>: Server Load Balancer</li>
             * <li><strong>1</strong>: Application Load Balancer</li>
             * </ul>
             * </li>
             * <li><strong>3</strong>: ApsaraDB RDS<ul>
             * <li><strong>0</strong>: Instance</li>
             * </ul>
             * </li>
             * <li><strong>4</strong>: ApsaraDB for MongoDB<ul>
             * <li><strong>0</strong>: Instance</li>
             * </ul>
             * </li>
             * <li><strong>5</strong>: Tair (Redis® OSS-Compatible)<ul>
             * <li><strong>0</strong>: Instance</li>
             * </ul>
             * </li>
             * <li><strong>6</strong>: Container Registry<ul>
             * <li><strong>1</strong>: Enterprise Edition</li>
             * <li><strong>2</strong>: Personal Edition</li>
             * </ul>
             * </li>
             * <li><strong>8</strong>: Container Service for Kubernetes (ACK)<ul>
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
             * <li><strong>14</strong>: Apsara DevOps<ul>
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
             * <li><strong>19</strong>: PolarDB<ul>
             * <li><strong>0</strong>: Cluster</li>
             * </ul>
             * </li>
             * <li><strong>20</strong>: ApsaraDB for PostgreSQL<ul>
             * <li><strong>0</strong>: Instance</li>
             * </ul>
             * </li>
             * <li><strong>21</strong>: Microservices Engine<ul>
             * <li><strong>0</strong>: Cluster</li>
             * </ul>
             * </li>
             * <li><strong>22</strong>: File Storage NAS<ul>
             * <li><strong>0</strong>: File system</li>
             * </ul>
             * </li>
             * <li><strong>23</strong>: Data Security Center (DSC)<ul>
             * <li><strong>0</strong>: Instance</li>
             * </ul>
             * </li>
             * <li><strong>24</strong>: Elastic IP Address (EIP)<ul>
             * <li><strong>0</strong>: Anycast EIP</li>
             * </ul>
             * </li>
             * <li><strong>25</strong>: Identity as a Service (IDaaS) EIAM<ul>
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
             * <p>2</p>
             */
            public Builder assetSubType(Integer assetSubType) {
                this.assetSubType = assetSubType;
                return this;
            }

            /**
             * <p>The type of the asset. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: cloud server ECS</li>
             * <li><strong>1</strong>: Server Load Balancer</li>
             * <li><strong>3</strong>: ApsaraDB RDS</li>
             * <li><strong>4</strong>: ApsaraDB for MongoDB</li>
             * <li><strong>5</strong>: Tair (Redis® OSS-Compatible)</li>
             * <li><strong>6</strong>: Container Registry</li>
             * <li><strong>8</strong>: Container Service for Kubernetes (ACK)</li>
             * <li><strong>9</strong>: Virtual Private Cloud (VPC)</li>
             * <li><strong>11</strong>: ActionTrail</li>
             * <li><strong>12</strong>: Alibaba Cloud CDN</li>
             * <li><strong>13</strong>: Certificate Management Service</li>
             * <li><strong>14</strong>: Apsara DevOps</li>
             * <li><strong>16</strong>: Anti-DDoS</li>
             * <li><strong>17</strong>: Web Application Firewall (WAF)</li>
             * <li><strong>18</strong>: Object Storage Service (OSS)</li>
             * <li><strong>19</strong>: PolarDB</li>
             * <li><strong>20</strong>: ApsaraDB for PostgreSQL</li>
             * <li><strong>21</strong>: Microservices Engine</li>
             * <li><strong>22</strong>: File Storage NAS</li>
             * <li><strong>23</strong>: Data Security Center (DSC)</li>
             * <li><strong>24</strong>: Elastic IP Address (EIP)</li>
             * <li><strong>25</strong>: Identity as a Service (IDaaS) EIAM</li>
             * <li><strong>26</strong>: PolarDB-X</li>
             * <li><strong>27</strong>: Elasticsearch</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>9</p>
             */
            public Builder assetType(Integer assetType) {
                this.assetType = assetType;
                return this;
            }

            public CloudAssetTypes build() {
                return new CloudAssetTypes(this);
            } 

        } 

    }
}
