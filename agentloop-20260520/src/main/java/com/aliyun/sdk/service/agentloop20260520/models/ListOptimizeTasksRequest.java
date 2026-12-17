// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentloop20260520.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link ListOptimizeTasksRequest} extends {@link RequestModel}
 *
 * <p>ListOptimizeTasksRequest</p>
 */
public class ListOptimizeTasksRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("agentSpace")
    private String agentSpace;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("hasActiveRun")
    private Boolean hasActiveRun;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("namePrefix")
    private String namePrefix;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("type")
    private String type;

    private ListOptimizeTasksRequest(Builder builder) {
        super(builder);
        this.agentSpace = builder.agentSpace;
        this.hasActiveRun = builder.hasActiveRun;
        this.maxResults = builder.maxResults;
        this.namePrefix = builder.namePrefix;
        this.nextToken = builder.nextToken;
        this.status = builder.status;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListOptimizeTasksRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentSpace
     */
    public String getAgentSpace() {
        return this.agentSpace;
    }

    /**
     * @return hasActiveRun
     */
    public Boolean getHasActiveRun() {
        return this.hasActiveRun;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return namePrefix
     */
    public String getNamePrefix() {
        return this.namePrefix;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder extends Request.Builder<ListOptimizeTasksRequest, Builder> {
        private String agentSpace; 
        private Boolean hasActiveRun; 
        private Integer maxResults; 
        private String namePrefix; 
        private String nextToken; 
        private String status; 
        private String type; 

        private Builder() {
            super();
        } 

        private Builder(ListOptimizeTasksRequest request) {
            super(request);
            this.agentSpace = request.agentSpace;
            this.hasActiveRun = request.hasActiveRun;
            this.maxResults = request.maxResults;
            this.namePrefix = request.namePrefix;
            this.nextToken = request.nextToken;
            this.status = request.status;
            this.type = request.type;
        } 

        /**
         * <p>The name of the AgentSpace.</p>
         * 
         * <strong>example:</strong>
         * <p>my-agent-space</p>
         */
        public Builder agentSpace(String agentSpace) {
            this.putPathParameter("agentSpace", agentSpace);
            this.agentSpace = agentSpace;
            return this;
        }

        /**
         * <p>Specifies whether to query only tasks with active runs. If you set this parameter to true, only optimization tasks with queued or running instances are returned, including instances that are being published or automatically applied. If this parameter is omitted, tasks are not filtered by run status. The value false is not supported.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder hasActiveRun(Boolean hasActiveRun) {
            this.putQueryParameter("hasActiveRun", hasActiveRun);
            this.hasActiveRun = hasActiveRun;
            return this;
        }

        /**
         * <p>The maximum number of entries to return. Default value: 20. Maximum value: 100.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("maxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The prefix of the task name used for exact match. The match is case-sensitive and supports up to 128 characters. Underscores and percent signs are matched as literal characters. If this parameter is omitted, no filtering is applied.</p>
         * 
         * <strong>example:</strong>
         * <p>opt_my_project_</p>
         */
        public Builder namePrefix(String namePrefix) {
            this.putQueryParameter("namePrefix", namePrefix);
            this.namePrefix = namePrefix;
            return this;
        }

        /**
         * <p>The pagination token.</p>
         * 
         * <strong>example:</strong>
         * <p>MTIzNDU2Nzg5MA==</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The task status used to filter results.</p>
         * 
         * <strong>example:</strong>
         * <p>Enabled</p>
         */
        public Builder status(String status) {
            this.putQueryParameter("status", status);
            this.status = status;
            return this;
        }

        /**
         * <p>The task type used to filter results.</p>
         * 
         * <strong>example:</strong>
         * <p>EfficiencyAnalysis</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("type", type);
            this.type = type;
            return this;
        }

        @Override
        public ListOptimizeTasksRequest build() {
            return new ListOptimizeTasksRequest(this);
        } 

    } 

}
