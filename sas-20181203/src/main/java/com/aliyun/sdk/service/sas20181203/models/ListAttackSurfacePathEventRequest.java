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
 * {@link ListAttackSurfacePathEventRequest} extends {@link RequestModel}
 *
 * <p>ListAttackSurfacePathEventRequest</p>
 */
public class ListAttackSurfacePathEventRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AssetRegionId")
    private String assetRegionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AssetSubType")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer assetSubType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AssetType")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer assetType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Criteria")
    private String criteria;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    private Integer currentPage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(maximum = 200)
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Vendor")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer vendor;

    private ListAttackSurfacePathEventRequest(Builder builder) {
        super(builder);
        this.assetRegionId = builder.assetRegionId;
        this.assetSubType = builder.assetSubType;
        this.assetType = builder.assetType;
        this.criteria = builder.criteria;
        this.currentPage = builder.currentPage;
        this.instanceId = builder.instanceId;
        this.lang = builder.lang;
        this.pageSize = builder.pageSize;
        this.vendor = builder.vendor;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAttackSurfacePathEventRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return assetRegionId
     */
    public String getAssetRegionId() {
        return this.assetRegionId;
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
     * @return criteria
     */
    public String getCriteria() {
        return this.criteria;
    }

    /**
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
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
     * @return vendor
     */
    public Integer getVendor() {
        return this.vendor;
    }

    public static final class Builder extends Request.Builder<ListAttackSurfacePathEventRequest, Builder> {
        private String assetRegionId; 
        private Integer assetSubType; 
        private Integer assetType; 
        private String criteria; 
        private Integer currentPage; 
        private String instanceId; 
        private String lang; 
        private Integer pageSize; 
        private Integer vendor; 

        private Builder() {
            super();
        } 

        private Builder(ListAttackSurfacePathEventRequest request) {
            super(request);
            this.assetRegionId = request.assetRegionId;
            this.assetSubType = request.assetSubType;
            this.assetType = request.assetType;
            this.criteria = request.criteria;
            this.currentPage = request.currentPage;
            this.instanceId = request.instanceId;
            this.lang = request.lang;
            this.pageSize = request.pageSize;
            this.vendor = request.vendor;
        } 

        /**
         * <p>The region ID of the asset. This parameter is actually required. If it is left empty, an invalid parameter error is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder assetRegionId(String assetRegionId) {
            this.putQueryParameter("AssetRegionId", assetRegionId);
            this.assetRegionId = assetRegionId;
            return this;
        }

        /**
         * <p>The subtype encoding of the cloud service asset, which is interpreted together with AssetType. Valid values:</p>
         * <ul>
         * <li>When AssetType is <strong>0</strong> (ECS): <strong>100</strong>.</li>
         * <li>When AssetType is <strong>1</strong> (load balancing): <strong>0</strong> for CLB, <strong>1</strong> for ALB, and <strong>3</strong> for NLB.</li>
         * <li>When AssetType is <strong>9</strong> (VPC): <strong>0</strong> for NAT and <strong>1</strong> for EIP.
         * This parameter is required.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder assetSubType(Integer assetSubType) {
            this.putQueryParameter("AssetSubType", assetSubType);
            this.assetSubType = assetSubType;
            return this;
        }

        /**
         * <p>The asset type encoding of the cloud service asset in the cloud asset platform encoding system. This parameter forms a triplet with Vendor and AssetSubType to locate the asset type. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: ECS.</li>
         * <li><strong>1</strong>: load balancing (CLB/ALB/NLB).</li>
         * <li><strong>3</strong>: ApsaraDB RDS.</li>
         * <li><strong>4</strong>: ApsaraDB for MongoDB.</li>
         * <li><strong>5</strong>: ApsaraDB for Redis.</li>
         * <li><strong>9</strong>: VPC (NAT/EIP).</li>
         * <li><strong>12</strong>: Alibaba Cloud CDN.</li>
         * <li><strong>13</strong>: Certificate.</li>
         * <li><strong>17</strong>: WAF.</li>
         * <li><strong>18</strong>: OSS.</li>
         * <li><strong>30</strong>: API Gateway.</li>
         * <li><strong>38</strong>: ECI.</li>
         * <li><strong>40</strong>: Function Compute.</li>
         * <li><strong>50</strong>: Domain name.</li>
         * <li><strong>53</strong>: PAI.</li>
         * <li><strong>71</strong>: ApsaraDB for Memcache.
         * This parameter is required and used together with Vendor, AssetSubType, region, and instance ID to locate the destination asset.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder assetType(Integer assetType) {
            this.putQueryParameter("AssetType", assetType);
            this.assetType = assetType;
            return this;
        }

        /**
         * <p>The advanced filter conditions in JSON string format. The structure is {&quot;combinator&quot;:&quot;AND or OR&quot;,&quot;rules&quot;:[{&quot;name&quot;:&quot;filter key&quot;,&quot;operator&quot;:&quot;operator&quot;,&quot;value&quot;:&quot;filter value&quot;}]}. The rules can be nested. Supported filter keys:</p>
         * <ul>
         * <li><strong>pathName</strong>: Fuzzy match by path name description.</li>
         * <li><strong>pathVerifyStatus</strong>: The path verification status. If the operator is <strong>NE</strong>, it means not equal to; otherwise, it means equal to. Valid values: <strong>NOT_TRIGGERED</strong> (verification not triggered), <strong>PROCESSING</strong> (verifying), <strong>COMPLETED</strong> (completed), <strong>FAILED</strong> (failed), and <strong>TIMEOUT</strong> (timed out).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;combinator&quot;:&quot;AND&quot;,&quot;rules&quot;:[{&quot;name&quot;:&quot;pathVerifyStatus&quot;,&quot;operator&quot;:&quot;NE&quot;,&quot;value&quot;:&quot;NOT_TRIGGERED&quot;}]}</p>
         */
        public Builder criteria(String criteria) {
            this.putQueryParameter("Criteria", criteria);
            this.criteria = criteria;
            return this;
        }

        /**
         * <p>The page number of the returned page. Default value: 1.</p>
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
         * <p>The instance ID of the destination asset. This parameter is actually required. If it is left empty, an invalid parameter error is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>i-bp1g6wxdwps7s9dz****</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The rendering language for the path name and path type descriptions. Default value: <strong>zh</strong>. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese.</li>
         * <li><strong>en</strong>: English.</li>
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
         * <p>The maximum number of entries to return on each page during paging in a paged query. Default value: <strong>10</strong>. Maximum value: 200.</p>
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
         * <p>The vendor code of the cloud service asset. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Alibaba Cloud.</li>
         * <li><strong>3</strong>: Tencent Cloud.</li>
         * <li><strong>4</strong>: Huawei Cloud.</li>
         * <li><strong>5</strong>: Azure.</li>
         * <li><strong>7</strong>: AWS.</li>
         * <li><strong>14</strong>: Volcengine.</li>
         * <li><strong>16</strong>: GCP.
         * This parameter is required and used to locate the destination asset of the path.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder vendor(Integer vendor) {
            this.putQueryParameter("Vendor", vendor);
            this.vendor = vendor;
            return this;
        }

        @Override
        public ListAttackSurfacePathEventRequest build() {
            return new ListAttackSurfacePathEventRequest(this);
        } 

    } 

}
