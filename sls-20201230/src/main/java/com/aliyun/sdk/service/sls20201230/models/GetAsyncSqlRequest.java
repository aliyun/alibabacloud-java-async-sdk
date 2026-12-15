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
 * {@link GetAsyncSqlRequest} extends {@link RequestModel}
 *
 * <p>GetAsyncSqlRequest</p>
 */
public class GetAsyncSqlRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("queryId")
    private String queryId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("line")
    private Integer line;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("offset")
    private Integer offset;

    private GetAsyncSqlRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.queryId = builder.queryId;
        this.line = builder.line;
        this.offset = builder.offset;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAsyncSqlRequest create() {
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
     * @return queryId
     */
    public String getQueryId() {
        return this.queryId;
    }

    /**
     * @return line
     */
    public Integer getLine() {
        return this.line;
    }

    /**
     * @return offset
     */
    public Integer getOffset() {
        return this.offset;
    }

    public static final class Builder extends Request.Builder<GetAsyncSqlRequest, Builder> {
        private String project; 
        private String queryId; 
        private Integer line; 
        private Integer offset; 

        private Builder() {
            super();
        } 

        private Builder(GetAsyncSqlRequest request) {
            super(request);
            this.project = request.project;
            this.queryId = request.queryId;
            this.line = request.line;
            this.offset = request.offset;
        } 

        /**
         * <p>The name of the project.</p>
         * 
         * <strong>example:</strong>
         * <p>sls-demo-project</p>
         */
        public Builder project(String project) {
            this.putHostParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>The ID of the asynchronous SQL query. This ID is fixed throughout the SQL lifecycle.</p>
         * 
         * <strong>example:</strong>
         * <p>690C4F2A16FBD65C40000484_14</p>
         */
        public Builder queryId(String queryId) {
            this.putPathParameter("queryId", queryId);
            this.queryId = queryId;
            return this;
        }

        /**
         * <p>The number of results to return per page. The maximum value is 1000.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder line(Integer line) {
            this.putQueryParameter("line", line);
            this.line = line;
            return this;
        }

        /**
         * <p>The offset for paginated results.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder offset(Integer offset) {
            this.putQueryParameter("offset", offset);
            this.offset = offset;
            return this;
        }

        @Override
        public GetAsyncSqlRequest build() {
            return new GetAsyncSqlRequest(this);
        } 

    } 

}
