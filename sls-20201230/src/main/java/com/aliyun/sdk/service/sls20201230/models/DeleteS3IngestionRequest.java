// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link DeleteS3IngestionRequest} extends {@link RequestModel}
 *
 * <p>DeleteS3IngestionRequest</p>
 */
public class DeleteS3IngestionRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("s3IngestionName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String s3IngestionName;

    private DeleteS3IngestionRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.s3IngestionName = builder.s3IngestionName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteS3IngestionRequest create() {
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
     * @return s3IngestionName
     */
    public String getS3IngestionName() {
        return this.s3IngestionName;
    }

    public static final class Builder extends Request.Builder<DeleteS3IngestionRequest, Builder> {
        private String project; 
        private String s3IngestionName; 

        private Builder() {
            super();
        } 

        private Builder(DeleteS3IngestionRequest request) {
            super(request);
            this.project = request.project;
            this.s3IngestionName = request.s3IngestionName;
        } 

        /**
         * <p>The name of the project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test-project</p>
         */
        public Builder project(String project) {
            this.putHostParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>The name of the S3 import task.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ingest-s3-1234567789</p>
         */
        public Builder s3IngestionName(String s3IngestionName) {
            this.putPathParameter("s3IngestionName", s3IngestionName);
            this.s3IngestionName = s3IngestionName;
            return this;
        }

        @Override
        public DeleteS3IngestionRequest build() {
            return new DeleteS3IngestionRequest(this);
        } 

    } 

}
