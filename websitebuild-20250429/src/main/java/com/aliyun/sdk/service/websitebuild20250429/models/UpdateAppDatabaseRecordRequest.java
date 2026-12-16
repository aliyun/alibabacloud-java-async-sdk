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
 * {@link UpdateAppDatabaseRecordRequest} extends {@link RequestModel}
 *
 * <p>UpdateAppDatabaseRecordRequest</p>
 */
public class UpdateAppDatabaseRecordRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizId")
    private String bizId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExpectedRevision")
    private Long expectedRevision;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Id")
    private String id;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Patch")
    private java.util.Map<String, ?> patch;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Table")
    private String table;

    private UpdateAppDatabaseRecordRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.bizId = builder.bizId;
        this.expectedRevision = builder.expectedRevision;
        this.id = builder.id;
        this.patch = builder.patch;
        this.table = builder.table;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateAppDatabaseRecordRequest create() {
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
     * @return expectedRevision
     */
    public Long getExpectedRevision() {
        return this.expectedRevision;
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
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

    public static final class Builder extends Request.Builder<UpdateAppDatabaseRecordRequest, Builder> {
        private String regionId; 
        private String bizId; 
        private Long expectedRevision; 
        private String id; 
        private java.util.Map<String, ?> patch; 
        private String table; 

        private Builder() {
            super();
        } 

        private Builder(UpdateAppDatabaseRecordRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.bizId = request.bizId;
            this.expectedRevision = request.expectedRevision;
            this.id = request.id;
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
         * <p>The business ID of the target site. Specify a site that the current account has permissions to manage and that is initialized with standard CMS.</p>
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
         * <p>Required when modifying a record with a revision number. Use the revision returned when you read the record. If a version conflict occurs, re-read the record first.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder expectedRevision(Long expectedRevision) {
            this.putQueryParameter("ExpectedRevision", expectedRevision);
            this.expectedRevision = expectedRevision;
            return this;
        }

        /**
         * <p>The UUID of the target record.</p>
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
         * <p>Contains only the writable columns that need to be modified. Fields that are not specified retain their original values.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;title&quot;:&quot;Thickened recycled paper bag&quot;}</p>
         */
        public Builder patch(java.util.Map<String, ?> patch) {
            String patchShrink = shrink(patch, "Patch", "json");
            this.putQueryParameter("Patch", patchShrink);
            this.patch = patch;
            return this;
        }

        /**
         * <p>The name of the site content table. Use a lowercase table name. The available options depend on the operation. For example, products represents products.</p>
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
        public UpdateAppDatabaseRecordRequest build() {
            return new UpdateAppDatabaseRecordRequest(this);
        } 

    } 

}
