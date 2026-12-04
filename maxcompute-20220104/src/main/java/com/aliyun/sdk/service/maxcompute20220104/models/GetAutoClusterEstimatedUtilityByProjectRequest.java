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
 * {@link GetAutoClusterEstimatedUtilityByProjectRequest} extends {@link RequestModel}
 *
 * <p>GetAutoClusterEstimatedUtilityByProjectRequest</p>
 */
public class GetAutoClusterEstimatedUtilityByProjectRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("project")
    @com.aliyun.core.annotation.Validation(required = true)
    private String project;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("date")
    private String date;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("schema")
    private String schema;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("table")
    private String table;

    private GetAutoClusterEstimatedUtilityByProjectRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.date = builder.date;
        this.schema = builder.schema;
        this.table = builder.table;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAutoClusterEstimatedUtilityByProjectRequest create() {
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
     * @return date
     */
    public String getDate() {
        return this.date;
    }

    /**
     * @return schema
     */
    public String getSchema() {
        return this.schema;
    }

    /**
     * @return table
     */
    public String getTable() {
        return this.table;
    }

    public static final class Builder extends Request.Builder<GetAutoClusterEstimatedUtilityByProjectRequest, Builder> {
        private String project; 
        private String date; 
        private String schema; 
        private String table; 

        private Builder() {
            super();
        } 

        private Builder(GetAutoClusterEstimatedUtilityByProjectRequest request) {
            super(request);
            this.project = request.project;
            this.date = request.date;
            this.schema = request.schema;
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
         * <p>The date of the analysis batch, in the yyyyMMdd format. If this parameter is not specified, the latest batch of the corresponding dataset is used.</p>
         * 
         * <strong>example:</strong>
         * <p>20251123</p>
         */
        public Builder date(String date) {
            this.putQueryParameter("date", date);
            this.date = date;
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
        public GetAutoClusterEstimatedUtilityByProjectRequest build() {
            return new GetAutoClusterEstimatedUtilityByProjectRequest(this);
        } 

    } 

}
