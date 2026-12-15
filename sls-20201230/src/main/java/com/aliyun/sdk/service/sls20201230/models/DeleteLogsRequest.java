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
 * {@link DeleteLogsRequest} extends {@link RequestModel}
 *
 * <p>DeleteLogsRequest</p>
 */
public class DeleteLogsRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("logstore")
    private String logstore;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("from")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer from;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("query")
    private String query;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("rowId")
    private String rowId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("to")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer to;

    private DeleteLogsRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.logstore = builder.logstore;
        this.from = builder.from;
        this.query = builder.query;
        this.rowId = builder.rowId;
        this.to = builder.to;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteLogsRequest create() {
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
     * @return logstore
     */
    public String getLogstore() {
        return this.logstore;
    }

    /**
     * @return from
     */
    public Integer getFrom() {
        return this.from;
    }

    /**
     * @return query
     */
    public String getQuery() {
        return this.query;
    }

    /**
     * @return rowId
     */
    public String getRowId() {
        return this.rowId;
    }

    /**
     * @return to
     */
    public Integer getTo() {
        return this.to;
    }

    public static final class Builder extends Request.Builder<DeleteLogsRequest, Builder> {
        private String project; 
        private String logstore; 
        private Integer from; 
        private String query; 
        private String rowId; 
        private Integer to; 

        private Builder() {
            super();
        } 

        private Builder(DeleteLogsRequest request) {
            super(request);
            this.project = request.project;
            this.logstore = request.logstore;
            this.from = request.from;
            this.query = request.query;
            this.rowId = request.rowId;
            this.to = request.to;
        } 

        /**
         * <p>The name of the project.</p>
         * 
         * <strong>example:</strong>
         * <p>ali-project-test</p>
         */
        public Builder project(String project) {
            this.putHostParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>Queries data in the Logstore.</p>
         * 
         * <strong>example:</strong>
         * <p>ali-test-logstore</p>
         */
        public Builder logstore(String logstore) {
            this.putPathParameter("logstore", logstore);
            this.logstore = logstore;
            return this;
        }

        /**
         * <p>The start time of the query. This time refers to the log time specified when the log data was written.</p>
         * <p>The time interval defined by the request parameters from and to follows the left-closed, right-open principle. That is, the interval includes the start time but does not include the end time. If the values of from and to are the same, the interval is invalid, and the function returns an error directly.
         * Unix timestamp format, indicating the number of seconds elapsed since 1970-01-01 00:00:00 UTC.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1627268100</p>
         */
        public Builder from(Integer from) {
            this.putBodyParameter("from", from);
            this.from = from;
            return this;
        }

        /**
         * <p>Optional: The query statement used to filter the logs to be updated. For more information, see <a href="https://help.aliyun.com/document_detail/43772.html">Query overview</a>.</p>
         * <p>Note: This parameter supports only query statements. Analysis statements such as SPL and SQL are not supported.</p>
         * 
         * <strong>example:</strong>
         * <p>status:400</p>
         */
        public Builder query(String query) {
            this.putBodyParameter("query", query);
            this.query = query;
            return this;
        }

        /**
         * <p>Optional: The value of the built-in field <strong>rowid</strong> that is automatically returned in the query results.</p>
         * <p>One of rowId and query must be specified. If both are specified, rowId takes precedence.</p>
         * 
         * <strong>example:</strong>
         * <p>0|1000001|638732499</p>
         */
        public Builder rowId(String rowId) {
            this.putBodyParameter("rowId", rowId);
            this.rowId = rowId;
            return this;
        }

        /**
         * <p>The end time of the query. This time refers to the log time specified when the log data was written.</p>
         * <p>The time interval defined by the request parameters from and to follows the left-closed, right-open principle. That is, the interval includes the start time but does not include the end time. If the values of from and to are the same, the interval is invalid, and the function returns an error directly.
         * Unix timestamp format, indicating the number of seconds elapsed since 1970-01-01 00:00:00 UTC.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1627268200</p>
         */
        public Builder to(Integer to) {
            this.putBodyParameter("to", to);
            this.to = to;
            return this;
        }

        @Override
        public DeleteLogsRequest build() {
            return new DeleteLogsRequest(this);
        } 

    } 

}
