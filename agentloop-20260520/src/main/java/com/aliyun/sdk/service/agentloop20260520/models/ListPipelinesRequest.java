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
 * {@link ListPipelinesRequest} extends {@link RequestModel}
 *
 * <p>ListPipelinesRequest</p>
 */
public class ListPipelinesRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("agentSpace")
    private String agentSpace;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("pipelineKind")
    private String pipelineKind;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("pipelineName")
    private String pipelineName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("scheduleStatus")
    private String scheduleStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("scheduleType")
    private String scheduleType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("sinkName")
    private String sinkName;

    private ListPipelinesRequest(Builder builder) {
        super(builder);
        this.agentSpace = builder.agentSpace;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.pipelineKind = builder.pipelineKind;
        this.pipelineName = builder.pipelineName;
        this.scheduleStatus = builder.scheduleStatus;
        this.scheduleType = builder.scheduleType;
        this.sinkName = builder.sinkName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListPipelinesRequest create() {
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
     * @return pipelineKind
     */
    public String getPipelineKind() {
        return this.pipelineKind;
    }

    /**
     * @return pipelineName
     */
    public String getPipelineName() {
        return this.pipelineName;
    }

    /**
     * @return scheduleStatus
     */
    public String getScheduleStatus() {
        return this.scheduleStatus;
    }

    /**
     * @return scheduleType
     */
    public String getScheduleType() {
        return this.scheduleType;
    }

    /**
     * @return sinkName
     */
    public String getSinkName() {
        return this.sinkName;
    }

    public static final class Builder extends Request.Builder<ListPipelinesRequest, Builder> {
        private String agentSpace; 
        private Integer maxResults; 
        private String nextToken; 
        private String pipelineKind; 
        private String pipelineName; 
        private String scheduleStatus; 
        private String scheduleType; 
        private String sinkName; 

        private Builder() {
            super();
        } 

        private Builder(ListPipelinesRequest request) {
            super(request);
            this.agentSpace = request.agentSpace;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.pipelineKind = request.pipelineKind;
            this.pipelineName = request.pipelineName;
            this.scheduleStatus = request.scheduleStatus;
            this.scheduleType = request.scheduleType;
            this.sinkName = request.sinkName;
        } 

        /**
         * <p>The name of the AgentSpace. Specifies the AgentSpace whose pipelines you want to list.</p>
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
         * <p>The maximum number of pipelines to return in the current request. Default value: 20. Maximum value: 100.</p>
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
         * <p>The pagination token. Pass the nextToken value from the previous response to retrieve the next page. Do not specify this parameter for the first request.</p>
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
         * <p>The pipeline type used for filtering. Valid values: PROCESSING (data processing) and ORCHESTRATION (orchestration task). Default value: PROCESSING.</p>
         * 
         * <strong>example:</strong>
         * <p>ORCHESTRATION</p>
         */
        public Builder pipelineKind(String pipelineKind) {
            this.putQueryParameter("pipelineKind", pipelineKind);
            this.pipelineKind = pipelineKind;
            return this;
        }

        /**
         * <p>The pipeline name used for filtering. Exact match is supported. If you do not specify this parameter, pipelines are not filtered by name.</p>
         * 
         * <strong>example:</strong>
         * <p>my-pipeline</p>
         */
        public Builder pipelineName(String pipelineName) {
            this.putQueryParameter("pipelineName", pipelineName);
            this.pipelineName = pipelineName;
            return this;
        }

        /**
         * <p>The schedule status used for filtering. Valid values: None (no schedule), Active, Paused, and Terminated. If you do not specify this parameter, pipelines are not filtered by schedule status.</p>
         * 
         * <strong>example:</strong>
         * <p>Active</p>
         */
        public Builder scheduleStatus(String scheduleStatus) {
            this.putQueryParameter("scheduleStatus", scheduleStatus);
            this.scheduleStatus = scheduleStatus;
            return this;
        }

        /**
         * <p>The schedule type used for filtering. Valid values: RunOnce (single execution) and Scheduled (periodic scheduling). If you do not specify this parameter, pipelines are not filtered by schedule type.</p>
         * 
         * <strong>example:</strong>
         * <p>RunOnce</p>
         */
        public Builder scheduleType(String scheduleType) {
            this.putQueryParameter("scheduleType", scheduleType);
            this.scheduleType = scheduleType;
            return this;
        }

        /**
         * <p>The name of the output dataset used for exact match filtering. This parameter matches regular sinks, conditional branch sinks, and default sinks. If you do not specify this parameter, pipelines are not filtered by sink name.</p>
         * 
         * <strong>example:</strong>
         * <p>my-dataset</p>
         */
        public Builder sinkName(String sinkName) {
            this.putQueryParameter("sinkName", sinkName);
            this.sinkName = sinkName;
            return this;
        }

        @Override
        public ListPipelinesRequest build() {
            return new ListPipelinesRequest(this);
        } 

    } 

}
