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
 * {@link PullLogsRequest} extends {@link RequestModel}
 *
 * <p>PullLogsRequest</p>
 */
public class PullLogsRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("logStore")
    @com.aliyun.core.annotation.Validation(required = true)
    private String logStore;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("shardId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer shardId;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("Accept-Encoding")
    private String acceptEncoding;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("count")
    @com.aliyun.core.annotation.Validation(required = true, maximum = 1000, minimum = 1)
    private Integer count;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("cursor")
    @com.aliyun.core.annotation.Validation(required = true)
    private String cursor;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("end_cursor")
    private String endCursor;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("query")
    private String query;

    private PullLogsRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.logStore = builder.logStore;
        this.shardId = builder.shardId;
        this.acceptEncoding = builder.acceptEncoding;
        this.count = builder.count;
        this.cursor = builder.cursor;
        this.endCursor = builder.endCursor;
        this.query = builder.query;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static PullLogsRequest create() {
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
     * @return logStore
     */
    public String getLogStore() {
        return this.logStore;
    }

    /**
     * @return shardId
     */
    public Integer getShardId() {
        return this.shardId;
    }

    /**
     * @return acceptEncoding
     */
    public String getAcceptEncoding() {
        return this.acceptEncoding;
    }

    /**
     * @return count
     */
    public Integer getCount() {
        return this.count;
    }

    /**
     * @return cursor
     */
    public String getCursor() {
        return this.cursor;
    }

    /**
     * @return endCursor
     */
    public String getEndCursor() {
        return this.endCursor;
    }

    /**
     * @return query
     */
    public String getQuery() {
        return this.query;
    }

    public static final class Builder extends Request.Builder<PullLogsRequest, Builder> {
        private String project; 
        private String logStore; 
        private Integer shardId; 
        private String acceptEncoding; 
        private Integer count; 
        private String cursor; 
        private String endCursor; 
        private String query; 

        private Builder() {
            super();
        } 

        private Builder(PullLogsRequest request) {
            super(request);
            this.project = request.project;
            this.logStore = request.logStore;
            this.shardId = request.shardId;
            this.acceptEncoding = request.acceptEncoding;
            this.count = request.count;
            this.cursor = request.cursor;
            this.endCursor = request.endCursor;
            this.query = request.query;
        } 

        /**
         * <p>The name of the project.</p>
         * <p>This parameter is required.</p>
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
         * <p>The name of the Logstore.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ali-test-logstore</p>
         */
        public Builder logStore(String logStore) {
            this.putPathParameter("logStore", logStore);
            this.logStore = logStore;
            return this;
        }

        /**
         * <p>The ID of the shard in the Logstore.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder shardId(Integer shardId) {
            this.putPathParameter("shardId", shardId);
            this.shardId = shardId;
            return this;
        }

        /**
         * <p>The expected compression format of the data returned by the server. The value lz4 is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>lz4</p>
         */
        public Builder acceptEncoding(String acceptEncoding) {
            this.putHeaderParameter("Accept-Encoding", acceptEncoding);
            this.acceptEncoding = acceptEncoding;
            return this;
        }

        /**
         * <p>The maximum number of log groups to return. Minimum value: 1. Maximum value: 1000.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        public Builder count(Integer count) {
            this.putQueryParameter("count", count);
            this.count = count;
            return this;
        }

        /**
         * <p>The cursor that indicates the start position from which to read data.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>MTQ0NzMyOTQwMTEwMjEzMDkwNA</p>
         */
        public Builder cursor(String cursor) {
            this.putQueryParameter("cursor", cursor);
            this.cursor = cursor;
            return this;
        }

        /**
         * <p>The end cursor that indicates the position at which to stop reading data. The data at this position is not included.</p>
         * 
         * <strong>example:</strong>
         * <p>MTU1NzA1NzQwMTEwMjEzMDkwCg</p>
         */
        public Builder endCursor(String endCursor) {
            this.putQueryParameter("end_cursor", endCursor);
            this.endCursor = endCursor;
            return this;
        }

        /**
         * <p>The filter statement in SPL syntax. For more information, see <a href="https://help.aliyun.com/document_detail/2536530.html">SPL instructions</a>.</p>
         * 
         * <strong>example:</strong>
         * <ul>
         * <li>| where userId=&quot;123&quot;</li>
         * </ul>
         */
        public Builder query(String query) {
            this.putQueryParameter("query", query);
            this.query = query;
            return this;
        }

        @Override
        public PullLogsRequest build() {
            return new PullLogsRequest(this);
        } 

    } 

}
