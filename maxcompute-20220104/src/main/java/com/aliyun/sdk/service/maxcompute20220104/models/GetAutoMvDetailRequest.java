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
 * {@link GetAutoMvDetailRequest} extends {@link RequestModel}
 *
 * <p>GetAutoMvDetailRequest</p>
 */
public class GetAutoMvDetailRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("project")
    @com.aliyun.core.annotation.Validation(required = true)
    private String project;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("schema")
    private String schema;

    private GetAutoMvDetailRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.name = builder.name;
        this.schema = builder.schema;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAutoMvDetailRequest create() {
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
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return schema
     */
    public String getSchema() {
        return this.schema;
    }

    public static final class Builder extends Request.Builder<GetAutoMvDetailRequest, Builder> {
        private String project; 
        private String name; 
        private String schema; 

        private Builder() {
            super();
        } 

        private Builder(GetAutoMvDetailRequest request) {
            super(request);
            this.project = request.project;
            this.name = request.name;
            this.schema = request.schema;
        } 

        /**
         * <p>The name of the MaxCompute project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        public Builder project(String project) {
            this.putPathParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>The name of the automatic materialized view.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>mv_sales_daily</p>
         */
        public Builder name(String name) {
            this.putPathParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The schema to which the view belongs. Default value: default. This parameter is not used for filtering because the current detail query matches by project and name.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        public Builder schema(String schema) {
            this.putQueryParameter("schema", schema);
            this.schema = schema;
            return this;
        }

        @Override
        public GetAutoMvDetailRequest build() {
            return new GetAutoMvDetailRequest(this);
        } 

    } 

}
