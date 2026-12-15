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
 * {@link SubmitAsyncSqlParams} extends {@link TeaModel}
 *
 * <p>SubmitAsyncSqlParams</p>
 */
public class SubmitAsyncSqlParams extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("extensions")
    private Extensions extensions;

    @com.aliyun.core.annotation.NameInMap("from")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer from;

    @com.aliyun.core.annotation.NameInMap("logstore")
    @com.aliyun.core.annotation.Validation(required = true)
    private String logstore;

    @com.aliyun.core.annotation.NameInMap("query")
    @com.aliyun.core.annotation.Validation(required = true)
    private String query;

    @com.aliyun.core.annotation.NameInMap("to")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer to;

    private SubmitAsyncSqlParams(Builder builder) {
        this.extensions = builder.extensions;
        this.from = builder.from;
        this.logstore = builder.logstore;
        this.query = builder.query;
        this.to = builder.to;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitAsyncSqlParams create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return extensions
     */
    public Extensions getExtensions() {
        return this.extensions;
    }

    /**
     * @return from
     */
    public Integer getFrom() {
        return this.from;
    }

    /**
     * @return logstore
     */
    public String getLogstore() {
        return this.logstore;
    }

    /**
     * @return query
     */
    public String getQuery() {
        return this.query;
    }

    /**
     * @return to
     */
    public Integer getTo() {
        return this.to;
    }

    public static final class Builder {
        private Extensions extensions; 
        private Integer from; 
        private String logstore; 
        private String query; 
        private Integer to; 

        private Builder() {
        } 

        private Builder(SubmitAsyncSqlParams model) {
            this.extensions = model.extensions;
            this.from = model.from;
            this.logstore = model.logstore;
            this.query = model.query;
            this.to = model.to;
        } 

        /**
         * <p>Extensions.</p>
         */
        public Builder extensions(Extensions extensions) {
            this.extensions = extensions;
            return this;
        }

        /**
         * <p>The start of the query time range. This time is the log time specified when the log was written. The time range defined by the from and to parameters is left-inclusive and right-exclusive. This means the time range includes the start time but excludes the end time. If the from and to values are the same, the time range is invalid and the function returns an error. The value is a UNIX timestamp in seconds since 00:00:00 UTC on January 1, 1970.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1627268100</p>
         */
        public Builder from(Integer from) {
            this.from = from;
            return this;
        }

        /**
         * <p>The name of the logstore.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test-logstore</p>
         */
        public Builder logstore(String logstore) {
            this.logstore = logstore;
            return this;
        }

        /**
         * <p>The SQL statement to execute.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>job: IT | select name, age, gender from log</p>
         */
        public Builder query(String query) {
            this.query = query;
            return this;
        }

        /**
         * <p>The end of the query time range. This time is the log time specified when the log was written. The time range defined by the from and to parameters is left-inclusive and right-exclusive. This means the time range includes the start time but excludes the end time. If the from and to values are the same, the time range is invalid and the function returns an error. The value is a UNIX timestamp in seconds since 00:00:00 UTC on January 1, 1970.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1627268200</p>
         */
        public Builder to(Integer to) {
            this.to = to;
            return this;
        }

        public SubmitAsyncSqlParams build() {
            return new SubmitAsyncSqlParams(this);
        } 

    } 

    /**
     * 
     * {@link SubmitAsyncSqlParams} extends {@link TeaModel}
     *
     * <p>SubmitAsyncSqlParams</p>
     */
    public static class Extensions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("maxRunTime")
        private Long maxRunTime;

        @com.aliyun.core.annotation.NameInMap("powerSql")
        private Boolean powerSql;

        private Extensions(Builder builder) {
            this.maxRunTime = builder.maxRunTime;
            this.powerSql = builder.powerSql;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Extensions create() {
            return builder().build();
        }

        /**
         * @return maxRunTime
         */
        public Long getMaxRunTime() {
            return this.maxRunTime;
        }

        /**
         * @return powerSql
         */
        public Boolean getPowerSql() {
            return this.powerSql;
        }

        public static final class Builder {
            private Long maxRunTime; 
            private Boolean powerSql; 

            private Builder() {
            } 

            private Builder(Extensions model) {
                this.maxRunTime = model.maxRunTime;
                this.powerSql = model.powerSql;
            } 

            /**
             * <p>The maximum running time for the request in milliseconds. Maximum value: 600,000 (10 minutes). Default value: 600,000.</p>
             * 
             * <strong>example:</strong>
             * <p>30000</p>
             */
            public Builder maxRunTime(Long maxRunTime) {
                this.maxRunTime = maxRunTime;
                return this;
            }

            /**
             * <p>Specifies whether to enable enhanced SQL. The default value is false.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder powerSql(Boolean powerSql) {
                this.powerSql = powerSql;
                return this;
            }

            public Extensions build() {
                return new Extensions(this);
            } 

        } 

    }
}
