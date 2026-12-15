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
 * {@link GetMaterializedViewResponseBody} extends {@link TeaModel}
 *
 * <p>GetMaterializedViewResponseBody</p>
 */
public class GetMaterializedViewResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("aggIntervalMins")
    private Integer aggIntervalMins;

    @com.aliyun.core.annotation.NameInMap("createTime")
    private Integer createTime;

    @com.aliyun.core.annotation.NameInMap("enabled")
    private Boolean enabled;

    @com.aliyun.core.annotation.NameInMap("logstore")
    private String logstore;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("originalSql")
    private String originalSql;

    @com.aliyun.core.annotation.NameInMap("shardCount")
    private Integer shardCount;

    @com.aliyun.core.annotation.NameInMap("startTime")
    private Integer startTime;

    @com.aliyun.core.annotation.NameInMap("status")
    private Status status;

    @com.aliyun.core.annotation.NameInMap("ttl")
    private Integer ttl;

    private GetMaterializedViewResponseBody(Builder builder) {
        this.aggIntervalMins = builder.aggIntervalMins;
        this.createTime = builder.createTime;
        this.enabled = builder.enabled;
        this.logstore = builder.logstore;
        this.name = builder.name;
        this.originalSql = builder.originalSql;
        this.shardCount = builder.shardCount;
        this.startTime = builder.startTime;
        this.status = builder.status;
        this.ttl = builder.ttl;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetMaterializedViewResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return aggIntervalMins
     */
    public Integer getAggIntervalMins() {
        return this.aggIntervalMins;
    }

    /**
     * @return createTime
     */
    public Integer getCreateTime() {
        return this.createTime;
    }

    /**
     * @return enabled
     */
    public Boolean getEnabled() {
        return this.enabled;
    }

    /**
     * @return logstore
     */
    public String getLogstore() {
        return this.logstore;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return originalSql
     */
    public String getOriginalSql() {
        return this.originalSql;
    }

    /**
     * @return shardCount
     */
    public Integer getShardCount() {
        return this.shardCount;
    }

    /**
     * @return startTime
     */
    public Integer getStartTime() {
        return this.startTime;
    }

    /**
     * @return status
     */
    public Status getStatus() {
        return this.status;
    }

    /**
     * @return ttl
     */
    public Integer getTtl() {
        return this.ttl;
    }

    public static final class Builder {
        private Integer aggIntervalMins; 
        private Integer createTime; 
        private Boolean enabled; 
        private String logstore; 
        private String name; 
        private String originalSql; 
        private Integer shardCount; 
        private Integer startTime; 
        private Status status; 
        private Integer ttl; 

        private Builder() {
        } 

        private Builder(GetMaterializedViewResponseBody model) {
            this.aggIntervalMins = model.aggIntervalMins;
            this.createTime = model.createTime;
            this.enabled = model.enabled;
            this.logstore = model.logstore;
            this.name = model.name;
            this.originalSql = model.originalSql;
            this.shardCount = model.shardCount;
            this.startTime = model.startTime;
            this.status = model.status;
            this.ttl = model.ttl;
        } 

        /**
         * <p>The result aggregation interval of the materialized view.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder aggIntervalMins(Integer aggIntervalMins) {
            this.aggIntervalMins = aggIntervalMins;
            return this;
        }

        /**
         * <p>The time when the materialized view was created.</p>
         * <p>The value is a UNIX timestamp in seconds, which indicates the number of seconds that have elapsed since 00:00:00 UTC on January 1, 1970.</p>
         * 
         * <strong>example:</strong>
         * <p>1722411060</p>
         */
        public Builder createTime(Integer createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>Indicates whether the materialized view is activated.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * <p>The Logstore that serves as the data source for the materialized view.</p>
         * 
         * <strong>example:</strong>
         * <p>ali-test-logstore</p>
         */
        public Builder logstore(String logstore) {
            this.logstore = logstore;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>alert-123456</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The original SQL statement executed by the materialized view.</p>
         * 
         * <strong>example:</strong>
         * <ul>
         * <li>| select count(*) from log</li>
         * </ul>
         */
        public Builder originalSql(String originalSql) {
            this.originalSql = originalSql;
            return this;
        }

        /**
         * <p>The number of shards used by the Logstore that stores the materialized view.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder shardCount(Integer shardCount) {
            this.shardCount = shardCount;
            return this;
        }

        /**
         * <p>The time point from which the materialized view starts processing data.</p>
         * <p>The value is a UNIX timestamp in seconds, which indicates the number of seconds that have elapsed since 00:00:00 UTC on January 1, 1970.</p>
         * 
         * <strong>example:</strong>
         * <p>1448748198</p>
         */
        public Builder startTime(Integer startTime) {
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The status information of the materialized view.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder status(Status status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The retention period of the materialized view results, in days.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder ttl(Integer ttl) {
            this.ttl = ttl;
            return this;
        }

        public GetMaterializedViewResponseBody build() {
            return new GetMaterializedViewResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetMaterializedViewResponseBody} extends {@link TeaModel}
     *
     * <p>GetMaterializedViewResponseBody</p>
     */
    public static class Stats extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("hits")
        private Long hits;

        @com.aliyun.core.annotation.NameInMap("queries")
        private java.util.List<String> queries;

        private Stats(Builder builder) {
            this.hits = builder.hits;
            this.queries = builder.queries;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Stats create() {
            return builder().build();
        }

        /**
         * @return hits
         */
        public Long getHits() {
            return this.hits;
        }

        /**
         * @return queries
         */
        public java.util.List<String> getQueries() {
            return this.queries;
        }

        public static final class Builder {
            private Long hits; 
            private java.util.List<String> queries; 

            private Builder() {
            } 

            private Builder(Stats model) {
                this.hits = model.hits;
                this.queries = model.queries;
            } 

            /**
             * <p>The number of times the materialized view was used in the last day.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder hits(Long hits) {
                this.hits = hits;
                return this;
            }

            /**
             * <p>The top three SQL statements that are most frequently accelerated by the materialized view.</p>
             * 
             * <strong>example:</strong>
             * <p>[]</p>
             */
            public Builder queries(java.util.List<String> queries) {
                this.queries = queries;
                return this;
            }

            public Stats build() {
                return new Stats(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetMaterializedViewResponseBody} extends {@link TeaModel}
     *
     * <p>GetMaterializedViewResponseBody</p>
     */
    public static class Status extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("lastRunError")
        private String lastRunError;

        @com.aliyun.core.annotation.NameInMap("lastRunTime")
        private Long lastRunTime;

        @com.aliyun.core.annotation.NameInMap("maxCursorTime")
        private Long maxCursorTime;

        @com.aliyun.core.annotation.NameInMap("stats")
        private Stats stats;

        private Status(Builder builder) {
            this.lastRunError = builder.lastRunError;
            this.lastRunTime = builder.lastRunTime;
            this.maxCursorTime = builder.maxCursorTime;
            this.stats = builder.stats;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Status create() {
            return builder().build();
        }

        /**
         * @return lastRunError
         */
        public String getLastRunError() {
            return this.lastRunError;
        }

        /**
         * @return lastRunTime
         */
        public Long getLastRunTime() {
            return this.lastRunTime;
        }

        /**
         * @return maxCursorTime
         */
        public Long getMaxCursorTime() {
            return this.maxCursorTime;
        }

        /**
         * @return stats
         */
        public Stats getStats() {
            return this.stats;
        }

        public static final class Builder {
            private String lastRunError; 
            private Long lastRunTime; 
            private Long maxCursorTime; 
            private Stats stats; 

            private Builder() {
            } 

            private Builder(Status model) {
                this.lastRunError = model.lastRunError;
                this.lastRunTime = model.lastRunTime;
                this.maxCursorTime = model.maxCursorTime;
                this.stats = model.stats;
            } 

            /**
             * <p>The last error that occurred during the execution of the materialized view.</p>
             * 
             * <strong>example:</strong>
             * <p>column &quot;value&quot; not defined</p>
             */
            public Builder lastRunError(String lastRunError) {
                this.lastRunError = lastRunError;
                return this;
            }

            /**
             * <p>The last time the materialized view was executed.</p>
             * <p>The value is a UNIX timestamp in seconds, which indicates the number of seconds that have elapsed since 00:00:00 UTC on January 1, 1970.</p>
             * 
             * <strong>example:</strong>
             * <p>1787647228</p>
             */
            public Builder lastRunTime(Long lastRunTime) {
                this.lastRunTime = lastRunTime;
                return this;
            }

            /**
             * <p>The latest position of the data processed by the materialized view.</p>
             * 
             * <strong>example:</strong>
             * <p>1787647228</p>
             */
            public Builder maxCursorTime(Long maxCursorTime) {
                this.maxCursorTime = maxCursorTime;
                return this;
            }

            /**
             * <p>The execute statistics information of the materialized view.</p>
             * 
             * <strong>example:</strong>
             * <p>{}</p>
             */
            public Builder stats(Stats stats) {
                this.stats = stats;
                return this;
            }

            public Status build() {
                return new Status(this);
            } 

        } 

    }
}
