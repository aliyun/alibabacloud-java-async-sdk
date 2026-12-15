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
 * {@link DeleteSourceModelRequest} extends {@link RequestModel}
 *
 * <p>DeleteSourceModelRequest</p>
 */
public class DeleteSourceModelRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    private DeleteSourceModelRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteSourceModelRequest create() {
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

    public static final class Builder extends Request.Builder<DeleteSourceModelRequest, Builder> {
        private String project; 

        private Builder() {
            super();
        } 

        private Builder(DeleteSourceModelRequest request) {
            super(request);
            this.project = request.project;
        } 

        /**
         * <p>The name of the project. The model belongs to the project, and each project corresponds to one model.</p>
         * 
         * <strong>example:</strong>
         * <p>my-project</p>
         */
        public Builder project(String project) {
            this.putHostParameter("project", project);
            this.project = project;
            return this;
        }

        @Override
        public DeleteSourceModelRequest build() {
            return new DeleteSourceModelRequest(this);
        } 

    } 

}
