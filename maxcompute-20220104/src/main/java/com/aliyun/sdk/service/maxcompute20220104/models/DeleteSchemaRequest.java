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
 * {@link DeleteSchemaRequest} extends {@link RequestModel}
 *
 * <p>DeleteSchemaRequest</p>
 */
public class DeleteSchemaRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("projectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String projectName;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("schemaName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String schemaName;

    private DeleteSchemaRequest(Builder builder) {
        super(builder);
        this.projectName = builder.projectName;
        this.schemaName = builder.schemaName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteSchemaRequest create() {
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

    public static final class Builder extends Request.Builder<DeleteSchemaRequest, Builder> {
        private String projectName; 
        private String schemaName; 

        private Builder() {
            super();
        } 

        private Builder(DeleteSchemaRequest request) {
            super(request);
            this.projectName = request.projectName;
            this.schemaName = request.schemaName;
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

        @Override
        public DeleteSchemaRequest build() {
            return new DeleteSchemaRequest(this);
        } 

    } 

}
