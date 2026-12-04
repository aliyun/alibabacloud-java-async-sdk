// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link GetAutoClusterInfoRequest} extends {@link RequestModel}
 *
 * <p>GetAutoClusterInfoRequest</p>
 */
public class GetAutoClusterInfoRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("project")
    @com.aliyun.core.annotation.Validation(required = true)
    private String project;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("table")
    @com.aliyun.core.annotation.Validation(required = true)
    private String table;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("schema")
    private String schema;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("sinceCreated")
    private Boolean sinceCreated;

    private GetAutoClusterInfoRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.table = builder.table;
        this.schema = builder.schema;
        this.sinceCreated = builder.sinceCreated;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAutoClusterInfoRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return project
     */
    public String getProject() {
        return this.project;
    }

    /**
     * @return table
     */
    public String getTable() {
        return this.table;
    }

    /**
     * @return schema
     */
    public String getSchema() {
        return this.schema;
    }

    /**
     * @return sinceCreated
     */
    public Boolean getSinceCreated() {
        return this.sinceCreated;
    }

    public static final class Builder extends Request.Builder<GetAutoClusterInfoRequest, Builder> {
        private String project; 
        private String table; 
        private String schema; 
        private Boolean sinceCreated; 

        private Builder() {
            super();
        } 

        private Builder(GetAutoClusterInfoRequest request) {
            super(request);
            this.project = request.project;
            this.table = request.table;
            this.schema = request.schema;
            this.sinceCreated = request.sinceCreated;
        } 

        /**
         * <p>The name of the MaxCompute project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>analytics_prod</p>
         */
        public Builder project(String project) {
            this.putPathParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>The name of the MaxCompute table.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>order_detail</p>
         */
        public Builder table(String table) {
            this.putPathParameter("table", table);
            this.table = table;
            return this;
        }

        /**
         * <p>The name of the schema to which the table belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>sales</p>
         */
        public Builder schema(String schema) {
            this.putQueryParameter("schema", schema);
            this.schema = schema;
            return this;
        }

        /**
         * <p>The scope of benefit statistics. A value of false indicates that the daily benefits from the latest batch of data are retrieved. A value of true indicates that the cumulative benefits after clustering is applied are calculated. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder sinceCreated(Boolean sinceCreated) {
            this.putQueryParameter("sinceCreated", sinceCreated);
            this.sinceCreated = sinceCreated;
            return this;
        }

        @Override
        public GetAutoClusterInfoRequest build() {
            return new GetAutoClusterInfoRequest(this);
        } 

    } 

}
