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
 * {@link CreateMaterializedViewRequest} extends {@link RequestModel}
 *
 * <p>CreateMaterializedViewRequest</p>
 */
public class CreateMaterializedViewRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("aggIntervalMins")
    private Integer aggIntervalMins;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("logstore")
    private String logstore;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("originalSql")
    private String originalSql;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("shardCount")
    private Integer shardCount;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("startTime")
    private Integer startTime;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ttl")
    private Integer ttl;

    private CreateMaterializedViewRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.aggIntervalMins = builder.aggIntervalMins;
        this.logstore = builder.logstore;
        this.name = builder.name;
        this.originalSql = builder.originalSql;
        this.shardCount = builder.shardCount;
        this.startTime = builder.startTime;
        this.ttl = builder.ttl;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateMaterializedViewRequest create() {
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
     * @return aggIntervalMins
     */
    public Integer getAggIntervalMins() {
        return this.aggIntervalMins;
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
     * @return ttl
     */
    public Integer getTtl() {
        return this.ttl;
    }

    public static final class Builder extends Request.Builder<CreateMaterializedViewRequest, Builder> {
        private String project; 
        private Integer aggIntervalMins; 
        private String logstore; 
        private String name; 
        private String originalSql; 
        private Integer shardCount; 
        private Integer startTime; 
        private Integer ttl; 

        private Builder() {
            super();
        } 

        private Builder(CreateMaterializedViewRequest request) {
            super(request);
            this.project = request.project;
            this.aggIntervalMins = request.aggIntervalMins;
            this.logstore = request.logstore;
            this.name = request.name;
            this.originalSql = request.originalSql;
            this.shardCount = request.shardCount;
            this.startTime = request.startTime;
            this.ttl = request.ttl;
        } 

        /**
         * <p>The name of the project.</p>
         * 
         * <strong>example:</strong>
         * <p>test-project</p>
         */
        public Builder project(String project) {
            this.putHostParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>The aggregation interval for the results of the materialized view.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder aggIntervalMins(Integer aggIntervalMins) {
            this.putBodyParameter("aggIntervalMins", aggIntervalMins);
            this.aggIntervalMins = aggIntervalMins;
            return this;
        }

        /**
         * <p>The name of the Logstore.</p>
         * 
         * <strong>example:</strong>
         * <p>test-logstore</p>
         */
        public Builder logstore(String logstore) {
            this.putBodyParameter("logstore", logstore);
            this.logstore = logstore;
            return this;
        }

        /**
         * <p>The name of the materialized view.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder name(String name) {
            this.putBodyParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The original SQL query statement executed by the materialized view.</p>
         * 
         * <strong>example:</strong>
         * <ul>
         * <li>| select count(*) from log</li>
         * </ul>
         */
        public Builder originalSql(String originalSql) {
            this.putBodyParameter("originalSql", originalSql);
            this.originalSql = originalSql;
            return this;
        }

        /**
         * <p>The number of shards.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        public Builder shardCount(Integer shardCount) {
            this.putBodyParameter("shardCount", shardCount);
            this.shardCount = shardCount;
            return this;
        }

        /**
         * <p>The start time.</p>
         * <p>The value is a UNIX timestamp in seconds, which represents the number of seconds that have elapsed since 00:00:00 UTC on January 1, 1970.</p>
         * 
         * <strong>example:</strong>
         * <p>1760530000</p>
         */
        public Builder startTime(Integer startTime) {
            this.putBodyParameter("startTime", startTime);
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The retention period, in days.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder ttl(Integer ttl) {
            this.putBodyParameter("ttl", ttl);
            this.ttl = ttl;
            return this;
        }

        @Override
        public CreateMaterializedViewRequest build() {
            return new CreateMaterializedViewRequest(this);
        } 

    } 

}
