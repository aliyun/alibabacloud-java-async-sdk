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
 * {@link GetLogsV2Request} extends {@link RequestModel}
 *
 * <p>GetLogsV2Request</p>
 */
public class GetLogsV2Request extends Request {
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

    private GetLogsV2Request(Builder builder) {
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

    public static GetLogsV2Request create() {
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

    public static final class Builder extends Request.Builder<GetLogsV2Request, Builder> {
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

        private Builder(GetLogsV2Request request) {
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
         * <p>test-logstore</p>
         */
        public Builder logstore(String logstore) {
            this.putPathParameter("logstore", logstore);
            this.logstore = logstore;
            return this;
        }

        /**
         * <p>The compression method for the response content. SDK users do not need to specify this parameter because the SDK automatically handles compression and decompression.</p>
         * <ul>
         * <li><p>Java, Python, and Go currently support LZ4 and GZIP decompression.</p>
         * </li>
         * <li><p>php, JavaScript, and C# currently support only GZIP decompression.</p>
         * </li>
         * </ul>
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
         * <p>The start time of the query. This time refers to the log time specified when log data is written.</p>
         * <p>The time range specified by the from and to request parameters follows the left-closed and right-open principle. This means the time range includes the start time but excludes the end time. If the values of from and to are the same, the time range is invalid and the function directly returns an error.
         * The time is a UNIX timestamp representing the number of seconds that have elapsed since 00:00:00 UTC on January 1, 1970.</p>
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
         * <p>The maximum number of logs to return. This parameter is valid only when the query parameter is set to a query statement rather than an analytic statement. Valid values: 0 to 100. Default value: 100.</p>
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
         * <p>The start line of the query. This parameter is valid only when the query parameter is set to a query statement rather than an analytic statement. The value starts from 0. Default value: 0.</p>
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
         * <p>Specifies whether to enable Dedicated SQL. By default, Dedicated SQL is disabled.</p>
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
         * <p>The query statement or analytic statement. For more information, see <a href="https://help.aliyun.com/document_detail/43772.html">Query overview</a> and <a href="https://help.aliyun.com/document_detail/53608.html">Analysis overview</a>.</p>
         * <p>To use Dedicated SQL, add set session parallel_sql=true; to the analytic statement in the query parameter. Example: * | set session parallel_sql=true; select count(*) as pv.</p>
         * <p>Note: If the query parameter contains an analytic statement (SQL statement), the line and offset parameters of this API operation are invalid. We recommend that you set them to 0 and use the LIMIT syntax in the SQL statement to paginate results. For more information, see Paginate query and analysis results.</p>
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
         * <p>Specifies whether to return logs in descending order of log timestamps, accurate to the minute. This parameter is valid only when the query parameter is set to a query statement rather than an analytic statement.</p>
         * <ul>
         * <li>true: Returns logs in descending order of log timestamps.</li>
         * <li>false: Returns logs in ascending order of log timestamps. This is the default value.</li>
         * </ul>
         * <p>To sort logs in an analytic statement, use the ORDER BY syntax. If ORDER BY is set to ASC, logs are sorted in ascending order. This is the default value. If ORDER BY is set to DESC, logs are sorted in descending order.</p>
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
         * <p>The end time of the query. This time refers to the log time specified when log data is written.</p>
         * <p>The time range specified by the from and to request parameters follows the left-closed and right-open principle. This means the time range includes the start time but excludes the end time. If the values of from and to are the same, the time range is invalid and the function directly returns an error.
         * The time is a UNIX timestamp representing the number of seconds that have elapsed since 00:00:00 UTC on January 1, 1970.</p>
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
         * <p>The log topic. Default value: empty.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;&quot;</p>
         */
        public Builder topic(String topic) {
            this.putBodyParameter("topic", topic);
            this.topic = topic;
            return this;
        }

        @Override
        public GetLogsV2Request build() {
            return new GetLogsV2Request(this);
        } 

    } 

}
