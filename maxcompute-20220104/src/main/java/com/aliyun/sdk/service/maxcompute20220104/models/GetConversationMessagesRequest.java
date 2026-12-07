// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link GetConversationMessagesRequest} extends {@link RequestModel}
 *
 * <p>GetConversationMessagesRequest</p>
 */
public class GetConversationMessagesRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("conversationId")
    private String conversationId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("refreshRuns")
    private Boolean refreshRuns;

    private GetConversationMessagesRequest(Builder builder) {
        super(builder);
        this.conversationId = builder.conversationId;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.refreshRuns = builder.refreshRuns;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetConversationMessagesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return conversationId
     */
    public String getConversationId() {
        return this.conversationId;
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
     * @return refreshRuns
     */
    public Boolean getRefreshRuns() {
        return this.refreshRuns;
    }

    public static final class Builder extends Request.Builder<GetConversationMessagesRequest, Builder> {
        private String conversationId; 
        private Integer maxResults; 
        private String nextToken; 
        private Boolean refreshRuns; 

        private Builder() {
            super();
        } 

        private Builder(GetConversationMessagesRequest request) {
            super(request);
            this.conversationId = request.conversationId;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.refreshRuns = request.refreshRuns;
        } 

        /**
         * <p>The conversation ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123456789012****#cn-shanghai#1ee04bea-0488-46b6-b85b-827e3cd37e55</p>
         */
        public Builder conversationId(String conversationId) {
            this.putPathParameter("conversationId", conversationId);
            this.conversationId = conversationId;
            return this;
        }

        /**
         * <p>The maximum number of messages to return in this request. Valid values: 1 to 200. Default value: 50.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("maxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token. Leave this parameter empty for the first query. For subsequent queries, pass the nextToken value returned in the previous response. An empty nextToken value in the response indicates that no more data is available.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJvZmZzZXQiOjUwfQ==</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>Specifies whether to refresh the latest status of analysis runs in the conversation before reading the history. Valid values:</p>
         * <ul>
         * <li>true: Refreshes the status.</li>
         * <li>false: Does not refresh the status.
         * Default value: false. The refresh results are returned in the runRefresh field.</li>
         * </ul>
         */
        public Builder refreshRuns(Boolean refreshRuns) {
            this.putQueryParameter("refreshRuns", refreshRuns);
            this.refreshRuns = refreshRuns;
            return this;
        }

        @Override
        public GetConversationMessagesRequest build() {
            return new GetConversationMessagesRequest(this);
        } 

    } 

}
