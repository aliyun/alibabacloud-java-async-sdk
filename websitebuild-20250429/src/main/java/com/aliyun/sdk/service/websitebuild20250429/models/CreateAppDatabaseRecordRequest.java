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
 * {@link CreateAppDatabaseRecordRequest} extends {@link RequestModel}
 *
 * <p>CreateAppDatabaseRecordRequest</p>
 */
public class CreateAppDatabaseRecordRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizId")
    private String bizId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Record")
    private java.util.Map<String, ?> record;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Table")
    private String table;

    private CreateAppDatabaseRecordRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.bizId = builder.bizId;
        this.clientToken = builder.clientToken;
        this.record = builder.record;
        this.table = builder.table;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateAppDatabaseRecordRequest create() {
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
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return record
     */
    public java.util.Map<String, ?> getRecord() {
        return this.record;
    }

    /**
     * @return table
     */
    public String getTable() {
        return this.table;
    }

    public static final class Builder extends Request.Builder<CreateAppDatabaseRecordRequest, Builder> {
        private String regionId; 
        private String bizId; 
        private String clientToken; 
        private java.util.Map<String, ?> record; 
        private String table; 

        private Builder() {
            super();
        } 

        private Builder(CreateAppDatabaseRecordRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.bizId = request.bizId;
            this.clientToken = request.clientToken;
            this.record = request.record;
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
         * <p>The business ID of the target site. Use a site that is managed by the current account and initialized with the standard CMS.</p>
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
         * <p>The idempotency token used to identify a specific creation request. Keep the token and request content unchanged when you retry the request.</p>
         * 
         * <strong>example:</strong>
         * <p>catalog-001-create-01</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The record to be created. The keys are writable column names, and the values must match the data types of the columns. To add a product, you must provide the title and slug.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;title&quot;:&quot;Recycled paper bag&quot;,&quot;slug&quot;:&quot;paper-bag&quot;,&quot;status&quot;:&quot;draft&quot;}</p>
         */
        public Builder record(java.util.Map<String, ?> record) {
            String recordShrink = shrink(record, "Record", "json");
            this.putQueryParameter("Record", recordShrink);
            this.record = record;
            return this;
        }

        /**
         * <p>The name of the site content table. Use lowercase table names. The valid values depend on the operation. For example, products represents product data.</p>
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
        public CreateAppDatabaseRecordRequest build() {
            return new CreateAppDatabaseRecordRequest(this);
        } 

    } 

}
