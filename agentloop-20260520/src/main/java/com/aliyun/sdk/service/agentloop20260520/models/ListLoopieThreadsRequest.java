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
 * {@link ListLoopieThreadsRequest} extends {@link RequestModel}
 *
 * <p>ListLoopieThreadsRequest</p>
 */
public class ListLoopieThreadsRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("agentspace")
    private String agentspace;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("includeMission")
    private Boolean includeMission;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("objectId")
    private String objectId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("objectType")
    private String objectType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("threadId")
    private String threadId;

    private ListLoopieThreadsRequest(Builder builder) {
        super(builder);
        this.name = builder.name;
        this.agentspace = builder.agentspace;
        this.includeMission = builder.includeMission;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.objectId = builder.objectId;
        this.objectType = builder.objectType;
        this.status = builder.status;
        this.threadId = builder.threadId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListLoopieThreadsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return agentspace
     */
    public String getAgentspace() {
        return this.agentspace;
    }

    /**
     * @return includeMission
     */
    public Boolean getIncludeMission() {
        return this.includeMission;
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
     * @return objectId
     */
    public String getObjectId() {
        return this.objectId;
    }

    /**
     * @return objectType
     */
    public String getObjectType() {
        return this.objectType;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return threadId
     */
    public String getThreadId() {
        return this.threadId;
    }

    public static final class Builder extends Request.Builder<ListLoopieThreadsRequest, Builder> {
        private String name; 
        private String agentspace; 
        private Boolean includeMission; 
        private Integer maxResults; 
        private String nextToken; 
        private String objectId; 
        private String objectType; 
        private String status; 
        private String threadId; 

        private Builder() {
            super();
        } 

        private Builder(ListLoopieThreadsRequest request) {
            super(request);
            this.name = request.name;
            this.agentspace = request.agentspace;
            this.includeMission = request.includeMission;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.objectId = request.objectId;
            this.objectType = request.objectType;
            this.status = request.status;
            this.threadId = request.threadId;
        } 

        /**
         * <p>The business name of the Loopie assistant. Currently, set this parameter to agentloop_bot.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>agentloop_bot</p>
         */
        public Builder name(String name) {
            this.putPathParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>Filters sessions by the name of the AgentSpace to which the sessions belong.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-space</p>
         */
        public Builder agentspace(String agentspace) {
            this.putQueryParameter("agentspace", agentspace);
            this.agentspace = agentspace;
            return this;
        }

        /**
         * <p>A reserved parameter. Omit this parameter when querying global assistant sessions.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder includeMission(Boolean includeMission) {
            this.putQueryParameter("includeMission", includeMission);
            this.includeMission = includeMission;
            return this;
        }

        /**
         * <p>The maximum number of records to return per page.</p>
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
         * <p>The pagination token. Omit this parameter in the first query. For subsequent queries, pass the nextToken value from the previous response and keep the filter conditions unchanged.</p>
         * 
         * <strong>example:</strong>
         * <p>token-example-001</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>A reserved parameter. Omit this parameter when querying global assistant sessions.</p>
         * 
         * <strong>example:</strong>
         * <p>obj-abc123</p>
         */
        public Builder objectId(String objectId) {
            this.putQueryParameter("objectId", objectId);
            this.objectId = objectId;
            return this;
        }

        /**
         * <p>A reserved parameter. Omit this parameter when querying global assistant sessions.</p>
         * 
         * <strong>example:</strong>
         * <p>resource</p>
         */
        public Builder objectType(String objectType) {
            this.putQueryParameter("objectType", objectType);
            this.objectType = objectType;
            return this;
        }

        /**
         * <p>Filters sessions by status, such as active or archived. Sessions with completed conversations may have the archived status. Omit this parameter to query all historical sessions.</p>
         * 
         * <strong>example:</strong>
         * <p>active</p>
         */
        public Builder status(String status) {
            this.putQueryParameter("status", status);
            this.status = status;
            return this;
        }

        /**
         * <p>Filters sessions by session ID.</p>
         * 
         * <strong>example:</strong>
         * <p>thread-abc123</p>
         */
        public Builder threadId(String threadId) {
            this.putQueryParameter("threadId", threadId);
            this.threadId = threadId;
            return this;
        }

        @Override
        public ListLoopieThreadsRequest build() {
            return new ListLoopieThreadsRequest(this);
        } 

    } 

}
