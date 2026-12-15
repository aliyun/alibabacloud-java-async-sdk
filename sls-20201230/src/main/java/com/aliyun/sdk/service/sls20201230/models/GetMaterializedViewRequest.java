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
 * {@link GetMaterializedViewRequest} extends {@link RequestModel}
 *
 * <p>GetMaterializedViewRequest</p>
 */
public class GetMaterializedViewRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("Content-Type")
    private String contentType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("returnStatus")
    private Boolean returnStatus;

    private GetMaterializedViewRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.name = builder.name;
        this.contentType = builder.contentType;
        this.returnStatus = builder.returnStatus;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetMaterializedViewRequest create() {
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
     * @return contentType
     */
    public String getContentType() {
        return this.contentType;
    }

    /**
     * @return returnStatus
     */
    public Boolean getReturnStatus() {
        return this.returnStatus;
    }

    public static final class Builder extends Request.Builder<GetMaterializedViewRequest, Builder> {
        private String project; 
        private String name; 
        private String contentType; 
        private Boolean returnStatus; 

        private Builder() {
            super();
        } 

        private Builder(GetMaterializedViewRequest request) {
            super(request);
            this.project = request.project;
            this.name = request.name;
            this.contentType = request.contentType;
            this.returnStatus = request.returnStatus;
        } 

        /**
         * <p>The name of the project.</p>
         * 
         * <strong>example:</strong>
         * <p>ali-test-project</p>
         */
        public Builder project(String project) {
            this.putHostParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>The name of the data view.</p>
         * 
         * <strong>example:</strong>
         * <p>my_storeview</p>
         */
        public Builder name(String name) {
            this.putPathParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The response content type. Currently, the Simple Log Service server supports two response types: application/json and application/x-protobuf.</p>
         * 
         * <strong>example:</strong>
         * <p>application/json</p>
         */
        public Builder contentType(String contentType) {
            this.putHeaderParameter("Content-Type", contentType);
            this.contentType = contentType;
            return this;
        }

        /**
         * <p>Specifies whether to return the status information of the materialized view.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder returnStatus(Boolean returnStatus) {
            this.putQueryParameter("returnStatus", returnStatus);
            this.returnStatus = returnStatus;
            return this;
        }

        @Override
        public GetMaterializedViewRequest build() {
            return new GetMaterializedViewRequest(this);
        } 

    } 

}
