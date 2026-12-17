// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.websitebuild20250429.models;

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
 * {@link BatchUpdateAppDatabaseRecordsRequest} extends {@link RequestModel}
 *
 * <p>BatchUpdateAppDatabaseRecordsRequest</p>
 */
public class BatchUpdateAppDatabaseRecordsRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizId")
    private String bizId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ExpectedRevisions")
    private java.util.Map<String, Long> expectedRevisions;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Filters")
    private java.util.List<java.util.Map<String, ?>> filters;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Ids")
    private java.util.List<String> ids;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Limit")
    private Integer limit;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Patch")
    private java.util.Map<String, ?> patch;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Table")
    private String table;

    private BatchUpdateAppDatabaseRecordsRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.bizId = builder.bizId;
        this.expectedRevisions = builder.expectedRevisions;
        this.filters = builder.filters;
        this.ids = builder.ids;
        this.limit = builder.limit;
        this.patch = builder.patch;
        this.table = builder.table;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BatchUpdateAppDatabaseRecordsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return bizId
     */
    public String getBizId() {
        return this.bizId;
    }

    /**
     * @return expectedRevisions
     */
    public java.util.Map<String, Long> getExpectedRevisions() {
        return this.expectedRevisions;
    }

    /**
     * @return filters
     */
    public java.util.List<java.util.Map<String, ?>> getFilters() {
        return this.filters;
    }

    /**
     * @return ids
     */
    public java.util.List<String> getIds() {
        return this.ids;
    }

    /**
     * @return limit
     */
    public Integer getLimit() {
        return this.limit;
    }

    /**
     * @return patch
     */
    public java.util.Map<String, ?> getPatch() {
        return this.patch;
    }

    /**
     * @return table
     */
    public String getTable() {
        return this.table;
    }

    public static final class Builder extends Request.Builder<BatchUpdateAppDatabaseRecordsRequest, Builder> {
        private String regionId; 
        private String bizId; 
        private java.util.Map<String, Long> expectedRevisions; 
        private java.util.List<java.util.Map<String, ?>> filters; 
        private java.util.List<String> ids; 
        private Integer limit; 
        private java.util.Map<String, ?> patch; 
        private String table; 

        private Builder() {
            super();
        } 

        private Builder(BatchUpdateAppDatabaseRecordsRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.bizId = request.bizId;
            this.expectedRevisions = request.expectedRevisions;
            this.filters = request.filters;
            this.ids = request.ids;
            this.limit = request.limit;
            this.patch = request.patch;
            this.table = request.table;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The business ID of the target site. Specify a site that the current account has permissions to manage and that has standard CMS initialized.</p>
         * 
         * <strong>example:</strong>
         * <p>WS20261215090000000001</p>
         */
        public Builder bizId(String bizId) {
            this.putQueryParameter("BizId", bizId);
            this.bizId = bizId;
            return this;
        }

        /**
         * <p>The mapping from primary keys to expected versions.</p>
         */
        public Builder expectedRevisions(java.util.Map<String, Long> expectedRevisions) {
            String expectedRevisionsShrink = shrink(expectedRevisions, "ExpectedRevisions", "json");
            this.putBodyParameter("ExpectedRevisions", expectedRevisionsShrink);
            this.expectedRevisions = expectedRevisions;
            return this;
        }

        /**
         * <p>The filter conditions in JSON format. This parameter is mutually exclusive with ids. All matched records are updated.</p>
         */
        public Builder filters(java.util.List<java.util.Map<String, ?>> filters) {
            String filtersShrink = shrink(filters, "Filters", "json");
            this.putBodyParameter("Filters", filtersShrink);
            this.filters = filters;
            return this;
        }

        /**
         * <p>The primary keys of the records to update. This parameter is mutually exclusive with filters.</p>
         */
        public Builder ids(java.util.List<String> ids) {
            String idsShrink = shrink(ids, "Ids", "json");
            this.putBodyParameter("Ids", idsShrink);
            this.ids = ids;
            return this;
        }

        /**
         * <p>The maximum number of records to process in this request. Maximum value: 200.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        public Builder limit(Integer limit) {
            this.putQueryParameter("Limit", limit);
            this.limit = limit;
            return this;
        }

        /**
         * <p>The unified update payload in JSON format. The fields must be included in the write whitelist.</p>
         */
        public Builder patch(java.util.Map<String, ?> patch) {
            String patchShrink = shrink(patch, "Patch", "json");
            this.putBodyParameter("Patch", patchShrink);
            this.patch = patch;
            return this;
        }

        /**
         * <p>The name of the site content table. Use lowercase letters for the table name. The valid values depend on the operation. For example, products indicates commodities.</p>
         * 
         * <strong>example:</strong>
         * <p>products</p>
         */
        public Builder table(String table) {
            this.putQueryParameter("Table", table);
            this.table = table;
            return this;
        }

        @Override
        public BatchUpdateAppDatabaseRecordsRequest build() {
            return new BatchUpdateAppDatabaseRecordsRequest(this);
        } 

    } 

}
