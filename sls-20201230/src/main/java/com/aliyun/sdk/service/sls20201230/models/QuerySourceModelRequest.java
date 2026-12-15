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
 * {@link QuerySourceModelRequest} extends {@link RequestModel}
 *
 * <p>QuerySourceModelRequest</p>
 */
public class QuerySourceModelRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("query")
    @com.aliyun.core.annotation.Validation(required = true)
    private String query;

    private QuerySourceModelRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.query = builder.query;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QuerySourceModelRequest create() {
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
     * @return query
     */
    public String getQuery() {
        return this.query;
    }

    public static final class Builder extends Request.Builder<QuerySourceModelRequest, Builder> {
        private String project; 
        private String query; 

        private Builder() {
            super();
        } 

        private Builder(QuerySourceModelRequest request) {
            super(request);
            this.project = request.project;
            this.query = request.query;
        } 

        /**
         * <p>The name of the project. The model belongs to the project. One project corresponds to one model.</p>
         * 
         * <strong>example:</strong>
         * <p>my-project</p>
         */
        public Builder project(String project) {
            this.putHostParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>The SPL query statement. This parameter cannot be empty. The data source is fixed to .umodel, which represents all elements in the model of the current project. Use the pipe operator (|) to perform filtering, projection, and limiting. Example: .umodel | where kind = &quot;log_set&quot; | limit 50.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>.umodel | where kind = &quot;log_set&quot; | limit 50</p>
         */
        public Builder query(String query) {
            this.putBodyParameter("query", query);
            this.query = query;
            return this;
        }

        @Override
        public QuerySourceModelRequest build() {
            return new QuerySourceModelRequest(this);
        } 

    } 

}
