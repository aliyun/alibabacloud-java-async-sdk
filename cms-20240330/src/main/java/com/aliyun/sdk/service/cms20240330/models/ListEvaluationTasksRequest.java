// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link ListEvaluationTasksRequest} extends {@link RequestModel}
 *
 * <p>ListEvaluationTasksRequest</p>
 */
public class ListEvaluationTasksRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("channel")
    private String channel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("dataType")
    private String dataType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tags")
    private String tags;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("taskMode")
    private String taskMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("taskName")
    private String taskName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private ListEvaluationTasksRequest(Builder builder) {
        super(builder);
        this.channel = builder.channel;
        this.dataType = builder.dataType;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.status = builder.status;
        this.tags = builder.tags;
        this.taskMode = builder.taskMode;
        this.taskName = builder.taskName;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListEvaluationTasksRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return channel
     */
    public String getChannel() {
        return this.channel;
    }

    /**
     * @return dataType
     */
    public String getDataType() {
        return this.dataType;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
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
     * @return tags
     */
    public String getTags() {
        return this.tags;
    }

    /**
     * @return taskMode
     */
    public String getTaskMode() {
        return this.taskMode;
    }

    /**
     * @return taskName
     */
    public String getTaskName() {
        return this.taskName;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<ListEvaluationTasksRequest, Builder> {
        private String channel; 
        private String dataType; 
        private Integer maxResults; 
        private String nextToken; 
        private String status; 
        private String tags; 
        private String taskMode; 
        private String taskName; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(ListEvaluationTasksRequest request) {
            super(request);
            this.channel = request.channel;
            this.dataType = request.dataType;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.status = request.status;
            this.tags = request.tags;
            this.taskMode = request.taskMode;
            this.taskName = request.taskName;
            this.workspace = request.workspace;
        } 

        /**
         * <p>The channel parameter used when querying evaluation tasks, passed as a string.</p>
         * 
         * <strong>example:</strong>
         * <p>console</p>
         */
        public Builder channel(String channel) {
            this.putQueryParameter("channel", channel);
            this.channel = channel;
            return this;
        }

        /**
         * <p>The data source type used to filter evaluation tasks, such as application call traces.</p>
         * 
         * <strong>example:</strong>
         * <p>trace</p>
         */
        public Builder dataType(String dataType) {
            this.putQueryParameter("dataType", dataType);
            this.dataType = dataType;
            return this;
        }

        /**
         * <p>The maximum number of evaluation tasks to return per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("maxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token returned in the previous response to query the next page.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJsYXN0SWQiOjEwMCwib2Zmc2V0IjoxMH0=</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The current status used to filter evaluation tasks, such as running.</p>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        public Builder status(String status) {
            this.putQueryParameter("status", status);
            this.status = status;
            return this;
        }

        /**
         * <p>The tags used to filter evaluation tasks. Passed as a string, with the example using JSON object text. URL encoding is handled by the client when required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;env&quot;:&quot;test&quot;}</p>
         */
        public Builder tags(String tags) {
            this.putQueryParameter("tags", tags);
            this.tags = tags;
            return this;
        }

        /**
         * <p>The execution mode used to filter evaluation tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>batch</p>
         */
        public Builder taskMode(String taskMode) {
            this.putQueryParameter("taskMode", taskMode);
            this.taskMode = taskMode;
            return this;
        }

        /**
         * <p>The task name used to filter evaluation tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>trace_quality_eval</p>
         */
        public Builder taskName(String taskName) {
            this.putQueryParameter("taskName", taskName);
            this.taskName = taskName;
            return this;
        }

        /**
         * <p>The name of the workspace to which the evaluation tasks to be queried belong.</p>
         * 
         * <strong>example:</strong>
         * <p>eval-demo</p>
         */
        public Builder workspace(String workspace) {
            this.putQueryParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public ListEvaluationTasksRequest build() {
            return new ListEvaluationTasksRequest(this);
        } 

    } 

}
