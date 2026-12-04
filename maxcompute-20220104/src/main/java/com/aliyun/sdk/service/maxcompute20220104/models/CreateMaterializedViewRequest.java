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
 * {@link CreateMaterializedViewRequest} extends {@link RequestModel}
 *
 * <p>CreateMaterializedViewRequest</p>
 */
public class CreateMaterializedViewRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("projectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String projectName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    private String body;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("schema")
    private String schema;

    private CreateMaterializedViewRequest(Builder builder) {
        super(builder);
        this.projectName = builder.projectName;
        this.body = builder.body;
        this.schema = builder.schema;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateMaterializedViewRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return projectName
     */
    public String getProjectName() {
        return this.projectName;
    }

    /**
     * @return body
     */
    public String getBody() {
        return this.body;
    }

    /**
     * @return schema
     */
    public String getSchema() {
        return this.schema;
    }

    public static final class Builder extends Request.Builder<CreateMaterializedViewRequest, Builder> {
        private String projectName; 
        private String body; 
        private String schema; 

        private Builder() {
            super();
        } 

        private Builder(CreateMaterializedViewRequest request) {
            super(request);
            this.projectName = request.projectName;
            this.body = request.body;
            this.schema = request.schema;
        } 

        /**
         * <p>The name of the MaxCompute project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        public Builder projectName(String projectName) {
            this.putPathParameter("projectName", projectName);
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>The JSON request body. name is the name of the new view, and id is the recommendation identifier. You can specify lifeCycle in days, refreshIntervalMin in minutes, or refreshCron as a cron expression.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;name&quot;:&quot;mv_sales_daily&quot;,&quot;id&quot;:&quot;a7b1d9e0f43c25a8&quot;,&quot;lifeCycle&quot;:&quot;30&quot;,&quot;refreshIntervalMin&quot;:&quot;60&quot;}</p>
         */
        public Builder body(String body) {
            this.putBodyParameter("body", body);
            this.body = body;
            return this;
        }

        /**
         * <p>The name of the schema to which the materialized view belongs.</p>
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
        public CreateMaterializedViewRequest build() {
            return new CreateMaterializedViewRequest(this);
        } 

    } 

}
