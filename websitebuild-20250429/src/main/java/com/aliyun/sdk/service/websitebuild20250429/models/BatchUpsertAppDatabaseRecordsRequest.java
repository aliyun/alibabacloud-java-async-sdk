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
 * {@link BatchUpsertAppDatabaseRecordsRequest} extends {@link RequestModel}
 *
 * <p>BatchUpsertAppDatabaseRecordsRequest</p>
 */
public class BatchUpsertAppDatabaseRecordsRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizId")
    private String bizId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ConflictKey")
    private String conflictKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Limit")
    private Integer limit;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OnExisting")
    private String onExisting;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Records")
    private java.util.List<java.util.Map<String, ?>> records;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Table")
    private String table;

    private BatchUpsertAppDatabaseRecordsRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.bizId = builder.bizId;
        this.conflictKey = builder.conflictKey;
        this.limit = builder.limit;
        this.onExisting = builder.onExisting;
        this.records = builder.records;
        this.table = builder.table;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BatchUpsertAppDatabaseRecordsRequest create() {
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
     * @return conflictKey
     */
    public String getConflictKey() {
        return this.conflictKey;
    }

    /**
     * @return limit
     */
    public Integer getLimit() {
        return this.limit;
    }

    /**
     * @return onExisting
     */
    public String getOnExisting() {
        return this.onExisting;
    }

    /**
     * @return records
     */
    public java.util.List<java.util.Map<String, ?>> getRecords() {
        return this.records;
    }

    /**
     * @return table
     */
    public String getTable() {
        return this.table;
    }

    public static final class Builder extends Request.Builder<BatchUpsertAppDatabaseRecordsRequest, Builder> {
        private String regionId; 
        private String bizId; 
        private String conflictKey; 
        private Integer limit; 
        private String onExisting; 
        private java.util.List<java.util.Map<String, ?>> records; 
        private String table; 

        private Builder() {
            super();
        } 

        private Builder(BatchUpsertAppDatabaseRecordsRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.bizId = request.bizId;
            this.conflictKey = request.conflictKey;
            this.limit = request.limit;
            this.onExisting = request.onExisting;
            this.records = request.records;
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
         * <p>The business ID of the target site. Specify a site that the current account has permissions to manage and for which the standard CMS is initialized.</p>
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
         * <p>The key used to determine whether a record already exists. Use external_sync_key for products, articles, cases, blogs, and media, type_slug for categories, and relation_edge for content associations.</p>
         * 
         * <strong>example:</strong>
         * <p>external_sync_key</p>
         */
        public Builder conflictKey(String conflictKey) {
            this.putQueryParameter("ConflictKey", conflictKey);
            this.conflictKey = conflictKey;
            return this;
        }

        /**
         * <p>The maximum number of records to process in this request. The maximum value is 200.</p>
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
         * <p>The action to take when an active record is matched. require_revision updates the record based on the version, and skip skips existing versioned records.</p>
         * 
         * <strong>example:</strong>
         * <p>require_revision</p>
         */
        public Builder onExisting(String onExisting) {
            this.putQueryParameter("OnExisting", onExisting);
            this.onExisting = onExisting;
            return this;
        }

        /**
         * <p>Each element represents a record and contains the fields that correspond to the conflict key. To update an existing versioned record that matches the conflict key, specify ExpectedRevision in the element.</p>
         */
        public Builder records(java.util.List<java.util.Map<String, ?>> records) {
            String recordsShrink = shrink(records, "Records", "json");
            this.putQueryParameter("Records", recordsShrink);
            this.records = records;
            return this;
        }

        /**
         * <p>The name of the site content table. Use lowercase letters for the table name. The valid values depend on the operation. For example, products refers to products.</p>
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
        public BatchUpsertAppDatabaseRecordsRequest build() {
            return new BatchUpsertAppDatabaseRecordsRequest(this);
        } 

    } 

}
