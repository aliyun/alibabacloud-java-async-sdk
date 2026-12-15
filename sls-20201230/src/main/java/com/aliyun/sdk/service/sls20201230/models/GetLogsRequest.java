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
 * {@link GetLogsRequest} extends {@link RequestModel}
 *
 * <p>GetLogsRequest</p>
 */
public class GetLogsRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("logstore")
    @com.aliyun.core.annotation.Validation(required = true)
    private String logstore;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("Accept-Encoding")
    private String acceptEncoding;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("forward")
    private Boolean forward;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("from")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer from;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("highlight")
    private Boolean highlight;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("isAccurate")
    private Boolean isAccurate;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("line")
    @com.aliyun.core.annotation.Validation(maximum = 100)
    private Long line;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("offset")
    private Long offset;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("powerSql")
    private Boolean powerSql;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("query")
    private String query;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("reverse")
    private Boolean reverse;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("session")
    private String session;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("to")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer to;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("topic")
    private String topic;

    private GetLogsRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.logstore = builder.logstore;
        this.acceptEncoding = builder.acceptEncoding;
        this.forward = builder.forward;
        this.from = builder.from;
        this.highlight = builder.highlight;
        this.isAccurate = builder.isAccurate;
        this.line = builder.line;
        this.offset = builder.offset;
        this.powerSql = builder.powerSql;
        this.query = builder.query;
        this.reverse = builder.reverse;
        this.session = builder.session;
        this.to = builder.to;
        this.topic = builder.topic;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetLogsRequest create() {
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
     * @return acceptEncoding
     */
    public String getAcceptEncoding() {
        return this.acceptEncoding;
    }

    /**
     * @return forward
     */
    public Boolean getForward() {
        return this.forward;
    }

    /**
     * @return from
     */
    public Integer getFrom() {
        return this.from;
    }

    /**
     * @return highlight
     */
    public Boolean getHighlight() {
        return this.highlight;
    }

    /**
     * @return isAccurate
     */
    public Boolean getIsAccurate() {
        return this.isAccurate;
    }

    /**
     * @return line
     */
    public Long getLine() {
        return this.line;
    }

    /**
     * @return offset
     */
    public Long getOffset() {
        return this.offset;
    }

    /**
     * @return powerSql
     */
    public Boolean getPowerSql() {
        return this.powerSql;
    }

    /**
     * @return query
     */
    public String getQuery() {
        return this.query;
    }

    /**
     * @return reverse
     */
    public Boolean getReverse() {
        return this.reverse;
    }

    /**
     * @return session
     */
    public String getSession() {
        return this.session;
    }

    /**
     * @return to
     */
    public Integer getTo() {
        return this.to;
    }

    /**
     * @return topic
     */
    public String getTopic() {
        return this.topic;
    }

    public static final class Builder extends Request.Builder<GetLogsRequest, Builder> {
        private String project; 
        private String logstore; 
        private String acceptEncoding; 
        private Boolean forward; 
        private Integer from; 
        private Boolean highlight; 
        private Boolean isAccurate; 
        private Long line; 
        private Long offset; 
        private Boolean powerSql; 
        private String query; 
        private Boolean reverse; 
        private String session; 
        private Integer to; 
        private String topic; 

        private Builder() {
            super();
        } 

        private Builder(GetLogsRequest request) {
            super(request);
            this.project = request.project;
            this.logstore = request.logstore;
            this.acceptEncoding = request.acceptEncoding;
            this.forward = request.forward;
            this.from = request.from;
            this.highlight = request.highlight;
            this.isAccurate = request.isAccurate;
            this.line = request.line;
            this.offset = request.offset;
            this.powerSql = request.powerSql;
            this.query = request.query;
            this.reverse = request.reverse;
            this.session = request.session;
            this.to = request.to;
            this.topic = request.topic;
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
         * <p>example-logstore</p>
         */
        public Builder logstore(String logstore) {
            this.putPathParameter("logstore", logstore);
            this.logstore = logstore;
            return this;
        }

        /**
         * <p>The compression method.</p>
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
         * <p>Specifies whether to page forward or backward in a scan or phrase query.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder forward(Boolean forward) {
            this.putBodyParameter("forward", forward);
            this.forward = forward;
            return this;
        }

        /**
         * <p>The start time of the query. This time refers to the log time specified when the log data is written.</p>
         * <p>The time range defined by the from and to request parameters follows the left-closed and right-open principle, which means the time range includes the start time but excludes the end time. If the values of from and to are the same, the time range is invalid, and the function directly returns an error.
         * The time is in the UNIX timestamp format, which indicates the number of seconds that have elapsed since 00:00:00 UTC on January 1, 1970.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1627268185</p>
         */
        public Builder from(Integer from) {
            this.putBodyParameter("from", from);
            this.from = from;
            return this;
        }

        /**
         * <p>Specifies whether to enable highlighting.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder highlight(Boolean highlight) {
            this.putBodyParameter("highlight", highlight);
            this.highlight = highlight;
            return this;
        }

        /**
         * <p>Specifies whether to enable nanosecond-level ordering.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder isAccurate(Boolean isAccurate) {
            this.putBodyParameter("isAccurate", isAccurate);
            this.isAccurate = isAccurate;
            return this;
        }

        /**
         * <p>The maximum number of logs to return. This parameter is valid only when the query parameter is a query statement. Minimum value: 0. Maximum value: 100. Default value: 100.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder line(Long line) {
            this.putBodyParameter("line", line);
            this.line = line;
            return this;
        }

        /**
         * <p>The starting line of the query. This parameter is valid only when the query parameter is a query statement. Default value: 0.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder offset(Long offset) {
            this.putBodyParameter("offset", offset);
            this.offset = offset;
            return this;
        }

        /**
         * <p>Specifies whether to enable Dedicated SQL. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder powerSql(Boolean powerSql) {
            this.putBodyParameter("powerSql", powerSql);
            this.powerSql = powerSql;
            return this;
        }

        /**
         * <p>The query statement or analytic statement. For more information, see Query overview and Analysis overview.</p>
         * <p>Add <code>set session parallel_sql=true;</code> to the analytic statement in the query parameter to use Dedicated SQL. Example: <code>* | set session parallel_sql=true; select count(*) as pv</code>.</p>
         * <p>Note: When the query parameter contains an analytic statement (SQL statement), the line and offset parameters of this operation are invalid. Set them to 0 and use the LIMIT syntax in the SQL statement for pagination. For more information, see Pagination of query and analysis results.</p>
         * 
         * <strong>example:</strong>
         * <p>status: 401 | SELECT remote_addr,COUNT(*) as pv GROUP by remote_addr ORDER by pv desc limit 5</p>
         */
        public Builder query(String query) {
            this.putBodyParameter("query", query);
            this.query = query;
            return this;
        }

        /**
         * <p>Specifies whether to return logs in descending order of log UNIX timestamps. The precision is accurate to the minute.</p>
         * <p>true: Returns logs in descending order of log UNIX timestamps.
         * false (default): Returns logs in ascending order of log UNIX timestamps.
         * Note
         * When the query parameter is a query statement, the reverse parameter is valid and specifies the sorting of the returned logs.
         * When the query parameter is a query and analytic statement, the reverse parameter is invalid. The sorting is specified by the ORDER BY syntax in the SQL analytic statement. If ORDER BY is set to ASC (default), the sorting is ascending. If ORDER BY is set to DESC, the sorting is descending.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder reverse(Boolean reverse) {
            this.putBodyParameter("reverse", reverse);
            this.reverse = reverse;
            return this;
        }

        /**
         * <p>The query parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>mode=scan</p>
         */
        public Builder session(String session) {
            this.putBodyParameter("session", session);
            this.session = session;
            return this;
        }

        /**
         * <p>The end time of the query. This time refers to the log time specified when the log data is written.</p>
         * <p>The time range defined by the from and to request parameters follows the left-closed and right-open principle, which means the time range includes the start time but excludes the end time. If the values of from and to are the same, the time range is invalid, and the function directly returns an error.
         * The time is in the UNIX timestamp format, which indicates the number of seconds that have elapsed since 00:00:00 UTC on January 1, 1970.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1627268185</p>
         */
        public Builder to(Integer to) {
            this.putBodyParameter("to", to);
            this.to = to;
            return this;
        }

        /**
         * <p>The log topic.</p>
         * 
         * <strong>example:</strong>
         * <p>topic</p>
         */
        public Builder topic(String topic) {
            this.putBodyParameter("topic", topic);
            this.topic = topic;
            return this;
        }

        @Override
        public GetLogsRequest build() {
            return new GetLogsRequest(this);
        } 

    } 

}
