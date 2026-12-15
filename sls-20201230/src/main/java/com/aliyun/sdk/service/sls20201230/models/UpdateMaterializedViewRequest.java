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
 * {@link UpdateMaterializedViewRequest} extends {@link RequestModel}
 *
 * <p>UpdateMaterializedViewRequest</p>
 */
public class UpdateMaterializedViewRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("aggIntervalMins")
    private Integer aggIntervalMins;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("enable")
    private Boolean enable;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("originalSql")
    private String originalSql;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ttl")
    private Integer ttl;

    private UpdateMaterializedViewRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.name = builder.name;
        this.aggIntervalMins = builder.aggIntervalMins;
        this.enable = builder.enable;
        this.originalSql = builder.originalSql;
        this.ttl = builder.ttl;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateMaterializedViewRequest create() {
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
     * @return aggIntervalMins
     */
    public Integer getAggIntervalMins() {
        return this.aggIntervalMins;
    }

    /**
     * @return enable
     */
    public Boolean getEnable() {
        return this.enable;
    }

    /**
     * @return originalSql
     */
    public String getOriginalSql() {
        return this.originalSql;
    }

    /**
     * @return ttl
     */
    public Integer getTtl() {
        return this.ttl;
    }

    public static final class Builder extends Request.Builder<UpdateMaterializedViewRequest, Builder> {
        private String project; 
        private String name; 
        private Integer aggIntervalMins; 
        private Boolean enable; 
        private String originalSql; 
        private Integer ttl; 

        private Builder() {
            super();
        } 

        private Builder(UpdateMaterializedViewRequest request) {
            super(request);
            this.project = request.project;
            this.name = request.name;
            this.aggIntervalMins = request.aggIntervalMins;
            this.enable = request.enable;
            this.originalSql = request.originalSql;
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
         * <p>The name of the materialized view.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder name(String name) {
            this.putPathParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The aggregation interval for the results of the materialized view, in minutes.</p>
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
         * <p>Specifies whether to enable the materialized view.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enable(Boolean enable) {
            this.putBodyParameter("enable", enable);
            this.enable = enable;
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
        public UpdateMaterializedViewRequest build() {
            return new UpdateMaterializedViewRequest(this);
        } 

    } 

}
