// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataworks_public20240518.models;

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
 * {@link CloneDataSourceRequest} extends {@link RequestModel}
 *
 * <p>CloneDataSourceRequest</p>
 */
public class CloneDataSourceRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CloneDataSourceName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String cloneDataSourceName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Id")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long id;

    private CloneDataSourceRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.cloneDataSourceName = builder.cloneDataSourceName;
        this.id = builder.id;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CloneDataSourceRequest create() {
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
     * @return cloneDataSourceName
     */
    public String getCloneDataSourceName() {
        return this.cloneDataSourceName;
    }

    /**
     * @return id
     */
    public Long getId() {
        return this.id;
    }

    public static final class Builder extends Request.Builder<CloneDataSourceRequest, Builder> {
        private String regionId; 
        private String cloneDataSourceName; 
        private Long id; 

        private Builder() {
            super();
        } 

        private Builder(CloneDataSourceRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.cloneDataSourceName = request.cloneDataSourceName;
            this.id = request.id;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The name of the new data source. The name can contain letters, digits, and underscores (_), must start with a letter, and can be up to 60 characters in length. The name must be unique within the workspace and environment of the source data source.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>demo_holo_datasource</p>
         */
        public Builder cloneDataSourceName(String cloneDataSourceName) {
            this.putQueryParameter("CloneDataSourceName", cloneDataSourceName);
            this.cloneDataSourceName = cloneDataSourceName;
            return this;
        }

        /**
         * <p>The ID of the data source to clone. Call the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListDataSources">ListDataSources</a> operation and select the data source ID for the corresponding environment from <code>PagingInfo.DataSources[].DataSource[].Id</code>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1603612</p>
         */
        public Builder id(Long id) {
            this.putQueryParameter("Id", id);
            this.id = id;
            return this;
        }

        @Override
        public CloneDataSourceRequest build() {
            return new CloneDataSourceRequest(this);
        } 

    } 

}
