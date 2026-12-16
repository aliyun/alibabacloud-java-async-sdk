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
 * {@link DeleteAppDatabaseRecordRequest} extends {@link RequestModel}
 *
 * <p>DeleteAppDatabaseRecordRequest</p>
 */
public class DeleteAppDatabaseRecordRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizId")
    private String bizId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CheckReferences")
    private Boolean checkReferences;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExpectedRevision")
    private Long expectedRevision;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Id")
    private String id;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Table")
    private String table;

    private DeleteAppDatabaseRecordRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.bizId = builder.bizId;
        this.checkReferences = builder.checkReferences;
        this.expectedRevision = builder.expectedRevision;
        this.id = builder.id;
        this.table = builder.table;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteAppDatabaseRecordRequest create() {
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
     * @return checkReferences
     */
    public Boolean getCheckReferences() {
        return this.checkReferences;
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
     * @return table
     */
    public String getTable() {
        return this.table;
    }

    public static final class Builder extends Request.Builder<DeleteAppDatabaseRecordRequest, Builder> {
        private String regionId; 
        private String bizId; 
        private Boolean checkReferences; 
        private Long expectedRevision; 
        private String id; 
        private String table; 

        private Builder() {
            super();
        } 

        private Builder(DeleteAppDatabaseRecordRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.bizId = request.bizId;
            this.checkReferences = request.checkReferences;
            this.expectedRevision = request.expectedRevision;
            this.id = request.id;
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
         * BizId.
         */
        public Builder bizId(String bizId) {
            this.putQueryParameter("BizId", bizId);
            this.bizId = bizId;
            return this;
        }

        /**
         * CheckReferences.
         */
        public Builder checkReferences(Boolean checkReferences) {
            this.putQueryParameter("CheckReferences", checkReferences);
            this.checkReferences = checkReferences;
            return this;
        }

        /**
         * ExpectedRevision.
         */
        public Builder expectedRevision(Long expectedRevision) {
            this.putQueryParameter("ExpectedRevision", expectedRevision);
            this.expectedRevision = expectedRevision;
            return this;
        }

        /**
         * Id.
         */
        public Builder id(String id) {
            this.putQueryParameter("Id", id);
            this.id = id;
            return this;
        }

        /**
         * Table.
         */
        public Builder table(String table) {
            this.putQueryParameter("Table", table);
            this.table = table;
            return this;
        }

        @Override
        public DeleteAppDatabaseRecordRequest build() {
            return new DeleteAppDatabaseRecordRequest(this);
        } 

    } 

}
