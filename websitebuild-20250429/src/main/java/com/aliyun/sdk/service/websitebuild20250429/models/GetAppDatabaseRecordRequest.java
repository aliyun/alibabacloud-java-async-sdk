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
 * {@link GetAppDatabaseRecordRequest} extends {@link RequestModel}
 *
 * <p>GetAppDatabaseRecordRequest</p>
 */
public class GetAppDatabaseRecordRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizId")
    private String bizId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Id")
    private String id;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Include")
    private java.util.List<String> include;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IncludeDeleted")
    private Boolean includeDeleted;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IncludeDeletedChildren")
    private Boolean includeDeletedChildren;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LookupKey")
    private java.util.Map<String, ?> lookupKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Table")
    private String table;

    private GetAppDatabaseRecordRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.bizId = builder.bizId;
        this.id = builder.id;
        this.include = builder.include;
        this.includeDeleted = builder.includeDeleted;
        this.includeDeletedChildren = builder.includeDeletedChildren;
        this.lookupKey = builder.lookupKey;
        this.table = builder.table;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAppDatabaseRecordRequest create() {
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
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return include
     */
    public java.util.List<String> getInclude() {
        return this.include;
    }

    /**
     * @return includeDeleted
     */
    public Boolean getIncludeDeleted() {
        return this.includeDeleted;
    }

    /**
     * @return includeDeletedChildren
     */
    public Boolean getIncludeDeletedChildren() {
        return this.includeDeletedChildren;
    }

    /**
     * @return lookupKey
     */
    public java.util.Map<String, ?> getLookupKey() {
        return this.lookupKey;
    }

    /**
     * @return table
     */
    public String getTable() {
        return this.table;
    }

    public static final class Builder extends Request.Builder<GetAppDatabaseRecordRequest, Builder> {
        private String regionId; 
        private String bizId; 
        private String id; 
        private java.util.List<String> include; 
        private Boolean includeDeleted; 
        private Boolean includeDeletedChildren; 
        private java.util.Map<String, ?> lookupKey; 
        private String table; 

        private Builder() {
            super();
        } 

        private Builder(GetAppDatabaseRecordRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.bizId = request.bizId;
            this.id = request.id;
            this.include = request.include;
            this.includeDeleted = request.includeDeleted;
            this.includeDeletedChildren = request.includeDeletedChildren;
            this.lookupKey = request.lookupKey;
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
         * <p>The business ID of the target site. Use a site that the current account has permissions to manage and that has been initialized with the standard CMS.</p>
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
         * <p>The UUID of the record. If you specify Id, you cannot specify LookupKey at the same time.</p>
         * 
         * <strong>example:</strong>
         * <p>c45ac3e8-e885-4b8f-91c9-b5b9a3103c21</p>
         */
        public Builder id(String id) {
            this.putQueryParameter("Id", id);
            this.id = id;
            return this;
        }

        /**
         * <p>The associated data to return at the same time. For products, you can expand product_skus and product_category_links.</p>
         */
        public Builder include(java.util.List<String> include) {
            String includeShrink = shrink(include, "Include", "json");
            this.putQueryParameter("Include", includeShrink);
            this.include = include;
            return this;
        }

        /**
         * <p>Specifies whether to include soft-deleted primary records. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder includeDeleted(Boolean includeDeleted) {
            this.putQueryParameter("IncludeDeleted", includeDeleted);
            this.includeDeleted = includeDeleted;
            return this;
        }

        /**
         * <p>Specifies whether to include soft-deleted child records when expanding associated data. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder includeDeletedChildren(Boolean includeDeletedChildren) {
            this.putQueryParameter("IncludeDeletedChildren", includeDeletedChildren);
            this.includeDeletedChildren = includeDeletedChildren;
            return this;
        }

        /**
         * <p>Looks up a record by business key. You can query products by Slug or ExternalSyncKey. For categories, you must specify both CategoryType and Slug. You cannot specify this parameter and Id at the same time.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Slug&quot;:&quot;paper-bag&quot;}</p>
         */
        public Builder lookupKey(java.util.Map<String, ?> lookupKey) {
            String lookupKeyShrink = shrink(lookupKey, "LookupKey", "json");
            this.putQueryParameter("LookupKey", lookupKeyShrink);
            this.lookupKey = lookupKey;
            return this;
        }

        /**
         * <p>The name of the site content table. Use lowercase table names. The valid values depend on the operation. For example, products represents products.</p>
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
        public GetAppDatabaseRecordRequest build() {
            return new GetAppDatabaseRecordRequest(this);
        } 

    } 

}
