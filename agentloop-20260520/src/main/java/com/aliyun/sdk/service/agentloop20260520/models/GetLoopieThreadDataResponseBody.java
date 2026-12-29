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
 * {@link GetLoopieThreadDataResponseBody} extends {@link TeaModel}
 *
 * <p>GetLoopieThreadDataResponseBody</p>
 */
public class GetLoopieThreadDataResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private java.util.List<java.util.Map<String, ?>> data;

    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Long maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("threadId")
    private String threadId;

    private GetLoopieThreadDataResponseBody(Builder builder) {
        this.data = builder.data;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.threadId = builder.threadId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetLoopieThreadDataResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public java.util.List<java.util.Map<String, ?>> getData() {
        return this.data;
    }

    /**
     * @return maxResults
     */
    public Long getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return threadId
     */
    public String getThreadId() {
        return this.threadId;
    }

    public static final class Builder {
        private java.util.List<java.util.Map<String, ?>> data; 
        private Long maxResults; 
        private String nextToken; 
        private String requestId; 
        private String threadId; 

        private Builder() {
        } 

        private Builder(GetLoopieThreadDataResponseBody model) {
            this.data = model.data;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.threadId = model.threadId;
        } 

        /**
         * <p>The session history records on the current page. Each record can contain a group of messages.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;messages&quot;:[{&quot;role&quot;:&quot;user&quot;,&quot;contents&quot;:[{&quot;type&quot;:&quot;text&quot;,&quot;value&quot;:&quot;List the datasets in the current workspace&quot;}]}]}]</p>
         */
        public Builder data(java.util.List<java.util.Map<String, ?>> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The maximum number of records to return per page.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Long maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token for the next page. If this value is not empty, use it as the nextToken parameter in the next request. If this value is not returned or is empty, stop pagination.</p>
         * 
         * <strong>example:</strong>
         * <p>token-example-002</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which is used for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>7B6B5D4C-3F28-4AE2-9BCF-98B4A7A3C211</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The session ID.</p>
         * 
         * <strong>example:</strong>
         * <p>thread-abc123</p>
         */
        public Builder threadId(String threadId) {
            this.threadId = threadId;
            return this;
        }

        public GetLoopieThreadDataResponseBody build() {
            return new GetLoopieThreadDataResponseBody(this);
        } 

    } 

}
