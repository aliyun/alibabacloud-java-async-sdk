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
 * {@link GetAutoClusterUtilityByProjectRequest} extends {@link RequestModel}
 *
 * <p>GetAutoClusterUtilityByProjectRequest</p>
 */
public class GetAutoClusterUtilityByProjectRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("project")
    @com.aliyun.core.annotation.Validation(required = true)
    private String project;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("schema")
    private String schema;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("sinceCreated")
    private Boolean sinceCreated;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("table")
    private String table;

    private GetAutoClusterUtilityByProjectRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.schema = builder.schema;
        this.sinceCreated = builder.sinceCreated;
        this.table = builder.table;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAutoClusterUtilityByProjectRequest create() {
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

    /**
     * @return table
     */
    public String getTable() {
        return this.table;
    }

    public static final class Builder extends Request.Builder<GetAutoClusterUtilityByProjectRequest, Builder> {
        private String project; 
        private String schema; 
        private Boolean sinceCreated; 
        private String table; 

        private Builder() {
            super();
        } 

        private Builder(GetAutoClusterUtilityByProjectRequest request) {
            super(request);
            this.project = request.project;
            this.schema = request.schema;
            this.sinceCreated = request.sinceCreated;
            this.table = request.table;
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
         * <p>Specifies the scope of benefit statistics. A value of false specifies that the daily benefits from the latest batch of data are retrieved. A value of true specifies that the cumulative benefits after auto-clustering is applied are calculated. Default value: false.</p>
         */
        public Builder sinceCreated(Boolean sinceCreated) {
            this.putQueryParameter("sinceCreated", sinceCreated);
            this.sinceCreated = sinceCreated;
            return this;
        }

        /**
         * <p>The name of the MaxCompute table.</p>
         * 
         * <strong>example:</strong>
         * <p>order_detail</p>
         */
        public Builder table(String table) {
            this.putQueryParameter("table", table);
            this.table = table;
            return this;
        }

        @Override
        public GetAutoClusterUtilityByProjectRequest build() {
            return new GetAutoClusterUtilityByProjectRequest(this);
        } 

    } 

}
