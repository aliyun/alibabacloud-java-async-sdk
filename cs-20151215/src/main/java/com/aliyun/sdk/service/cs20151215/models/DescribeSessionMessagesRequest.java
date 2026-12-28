// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cs20151215.models;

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
 * {@link DescribeSessionMessagesRequest} extends {@link RequestModel}
 *
 * <p>DescribeSessionMessagesRequest</p>
 */
public class DescribeSessionMessagesRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("SessionID")
    private String sessionID;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("max_results")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("next_token")
    private String nextToken;

    private DescribeSessionMessagesRequest(Builder builder) {
        super(builder);
        this.sessionID = builder.sessionID;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSessionMessagesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return sessionID
     */
    public String getSessionID() {
        return this.sessionID;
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

    public static final class Builder extends Request.Builder<DescribeSessionMessagesRequest, Builder> {
        private String sessionID; 
        private Integer maxResults; 
        private String nextToken; 

        private Builder() {
            super();
        } 

        private Builder(DescribeSessionMessagesRequest request) {
            super(request);
            this.sessionID = request.sessionID;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
        } 

        /**
         * <p>The session ID. Call ListSessions to obtain the session_id of the target session and pass it as the path parameter SessionID. Do not pass the runId used to identify a single run in InvokeAgent.</p>
         * 
         * <strong>example:</strong>
         * <p>3ab93bc4c0f842f18f12db2ea11cbfa7</p>
         */
        public Builder sessionID(String sessionID) {
            this.putPathParameter("SessionID", sessionID);
            this.sessionID = sessionID;
            return this;
        }

        /**
         * <p>The maximum number of messages to return per page. Valid values: 1 to 100. Specify this parameter for the first paging query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("max_results", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The next_token returned from the previous page. Omit this parameter for the first query. If only the token is provided without specifying max_results, a maximum of 100 messages are returned per page.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJpZCI6MTAwfQ==</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("next_token", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        @Override
        public DescribeSessionMessagesRequest build() {
            return new DescribeSessionMessagesRequest(this);
        } 

    } 

}
