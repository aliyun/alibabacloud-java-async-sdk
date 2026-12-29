// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.osssddp20240222.models;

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
 * {@link SddpListDashboardBucketsRequest} extends {@link RequestModel}
 *
 * <p>SddpListDashboardBucketsRequest</p>
 */
public class SddpListDashboardBucketsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AsyncQuery")
    private Boolean asyncQuery;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BucketName")
    private String bucketName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BucketRegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String bucketRegionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    private Integer currentPage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OrderBy")
    private String orderBy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RiskLevels")
    private String riskLevels;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SearchKey")
    private String searchKey;

    private SddpListDashboardBucketsRequest(Builder builder) {
        super(builder);
        this.asyncQuery = builder.asyncQuery;
        this.bucketName = builder.bucketName;
        this.bucketRegionId = builder.bucketRegionId;
        this.currentPage = builder.currentPage;
        this.lang = builder.lang;
        this.orderBy = builder.orderBy;
        this.pageSize = builder.pageSize;
        this.riskLevels = builder.riskLevels;
        this.searchKey = builder.searchKey;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SddpListDashboardBucketsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return asyncQuery
     */
    public Boolean getAsyncQuery() {
        return this.asyncQuery;
    }

    /**
     * @return bucketName
     */
    public String getBucketName() {
        return this.bucketName;
    }

    /**
     * @return bucketRegionId
     */
    public String getBucketRegionId() {
        return this.bucketRegionId;
    }

    /**
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return orderBy
     */
    public String getOrderBy() {
        return this.orderBy;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return riskLevels
     */
    public String getRiskLevels() {
        return this.riskLevels;
    }

    /**
     * @return searchKey
     */
    public String getSearchKey() {
        return this.searchKey;
    }

    public static final class Builder extends Request.Builder<SddpListDashboardBucketsRequest, Builder> {
        private Boolean asyncQuery; 
        private String bucketName; 
        private String bucketRegionId; 
        private Integer currentPage; 
        private String lang; 
        private String orderBy; 
        private Integer pageSize; 
        private String riskLevels; 
        private String searchKey; 

        private Builder() {
            super();
        } 

        private Builder(SddpListDashboardBucketsRequest request) {
            super(request);
            this.asyncQuery = request.asyncQuery;
            this.bucketName = request.bucketName;
            this.bucketRegionId = request.bucketRegionId;
            this.currentPage = request.currentPage;
            this.lang = request.lang;
            this.orderBy = request.orderBy;
            this.pageSize = request.pageSize;
            this.riskLevels = request.riskLevels;
            this.searchKey = request.searchKey;
        } 

        /**
         * <p>Specifies whether to perform an asynchronous query. By default, the query is synchronous. If you set this parameter to true and the SyncStatus is Processing, poll the API with the same parameters.</p>
         */
        public Builder asyncQuery(Boolean asyncQuery) {
            this.putQueryParameter("AsyncQuery", asyncQuery);
            this.asyncQuery = asyncQuery;
            return this;
        }

        /**
         * <p>Limits the scope of recognition results by the exact bucket name. If omitted, all eligible buckets in the region are queried.</p>
         * 
         * <strong>example:</strong>
         * <p>example-archive</p>
         */
        public Builder bucketName(String bucketName) {
            this.putQueryParameter("BucketName", bucketName);
            this.bucketName = bucketName;
            return this;
        }

        /**
         * <p>The ID of the OSS region to which the bucket belongs. Select this region when you call the operation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder bucketRegionId(String bucketRegionId) {
            this.putQueryParameter("BucketRegionId", bucketRegionId);
            this.bucketRegionId = bucketRegionId;
            return this;
        }

        /**
         * <p>The page number. Pages start from 1. Default value: 1.</p>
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
         * <p>The language of the localizable text in the response. Common values are zh_cn for Simplified Chinese and en_us for English.</p>
         * 
         * <strong>example:</strong>
         * <p>zh_cn</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The sorting format, which consists of a field name, a space, and a direction. Use asc for ascending order and desc for descending order. Sort by RiskLevelId to prioritize high-risk buckets, by SensitiveCount to locate buckets with more sensitive objects, or by LastFinishTime to view recently scanned buckets. If omitted, the results are sorted by SensitiveCount in descending order, and then by name in ascending order for identical values.</p>
         * 
         * <strong>example:</strong>
         * <p>SensitiveCount desc</p>
         */
        public Builder orderBy(String orderBy) {
            this.putQueryParameter("OrderBy", orderBy);
            this.orderBy = orderBy;
            return this;
        }

        /**
         * <p>The maximum number of records to return per page. Valid values: 1 to 100. Default value: 10.</p>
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
         * <p>Filters by the highest risk level ID of the bucket. ID 1 corresponds to S0, and IDs 2 to 11 correspond to S1 to S10 in sequence. Separate multiple IDs with commas (,). For example, 3,4 queries S2 or S3. If omitted, no risk level is specified.</p>
         * 
         * <strong>example:</strong>
         * <p>2,3</p>
         */
        public Builder riskLevels(String riskLevels) {
            this.putQueryParameter("RiskLevels", riskLevels);
            this.riskLevels = riskLevels;
            return this;
        }

        /**
         * <p>Matches by the inclusion of the keyword in the bucket name. Maximum length: 4,096 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        public Builder searchKey(String searchKey) {
            this.putQueryParameter("SearchKey", searchKey);
            this.searchKey = searchKey;
            return this;
        }

        @Override
        public SddpListDashboardBucketsRequest build() {
            return new SddpListDashboardBucketsRequest(this);
        } 

    } 

}
