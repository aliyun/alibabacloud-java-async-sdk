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
 * {@link CreateSchemaRequest} extends {@link RequestModel}
 *
 * <p>CreateSchemaRequest</p>
 */
public class CreateSchemaRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("projectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String projectName;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("schemaName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String schemaName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("comment")
    private String comment;

    private CreateSchemaRequest(Builder builder) {
        super(builder);
        this.projectName = builder.projectName;
        this.schemaName = builder.schemaName;
        this.comment = builder.comment;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSchemaRequest create() {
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
     * @return schemaName
     */
    public String getSchemaName() {
        return this.schemaName;
    }

    /**
     * @return comment
     */
    public String getComment() {
        return this.comment;
    }

    public static final class Builder extends Request.Builder<CreateSchemaRequest, Builder> {
        private String projectName; 
        private String schemaName; 
        private String comment; 

        private Builder() {
            super();
        } 

        private Builder(CreateSchemaRequest request) {
            super(request);
            this.projectName = request.projectName;
            this.schemaName = request.schemaName;
            this.comment = request.comment;
        } 

        /**
         * <p>The name of the target MaxCompute project.</p>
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
         * <p>The name of the schema in the project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example_schema</p>
         */
        public Builder schemaName(String schemaName) {
            this.putPathParameter("schemaName", schemaName);
            this.schemaName = schemaName;
            return this;
        }

        /**
         * <p>The comment for the schema.</p>
         * 
         * <strong>example:</strong>
         * <p>Used to organize sample data</p>
         */
        public Builder comment(String comment) {
            this.putQueryParameter("comment", comment);
            this.comment = comment;
            return this;
        }

        @Override
        public CreateSchemaRequest build() {
            return new CreateSchemaRequest(this);
        } 

    } 

}
