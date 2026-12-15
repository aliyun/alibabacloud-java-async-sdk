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
 * {@link ListThreadsRequest} extends {@link RequestModel}
 *
 * <p>ListThreadsRequest</p>
 */
public class ListThreadsRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("filter")
    private java.util.List<Filter> filter;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("includeMission")
    private Boolean includeMission;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Long maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("threadId")
    private String threadId;

    private ListThreadsRequest(Builder builder) {
        super(builder);
        this.name = builder.name;
        this.filter = builder.filter;
        this.includeMission = builder.includeMission;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.status = builder.status;
        this.threadId = builder.threadId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListThreadsRequest create() {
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
     * @return filter
     */
    public java.util.List<Filter> getFilter() {
        return this.filter;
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

    public static final class Builder extends Request.Builder<ListThreadsRequest, Builder> {
        private String name; 
        private java.util.List<Filter> filter; 
        private Boolean includeMission; 
        private Long maxResults; 
        private String nextToken; 
        private String status; 
        private String threadId; 

        private Builder() {
            super();
        } 

        private Builder(ListThreadsRequest request) {
            super(request);
            this.name = request.name;
            this.filter = request.filter;
            this.includeMission = request.includeMission;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.status = request.status;
            this.threadId = request.threadId;
        } 

        /**
         * <p>The name of the DataAgent. This parameter is passed in the request path to specify the DataAgent whose threads you want to list.</p>
         * 
         * <strong>example:</strong>
         * <p>order-analysis-agent</p>
         */
        public Builder name(String name) {
            this.putPathParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The list of filter conditions. You can filter threads by key-value pairs in the thread <code>attributes</code>, or by <code>title</code>, <code>status</code>, <code>workspace</code>, or <code>project</code>. Multiple conditions are combined with the logical AND operator.</p>
         */
        public Builder filter(java.util.List<Filter> filter) {
            String filterShrink = shrink(filter, "filter", "json");
            this.putQueryParameter("filter", filterShrink);
            this.filter = filter;
            return this;
        }

        /**
         * <p>Specifies whether to include threads that are automatically created by missions.</p>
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
         * <p>The maximum number of threads to return per page. Maximum value: 200.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Long maxResults) {
            this.putQueryParameter("maxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination cursor. Pass the nextToken value returned in the previous response to retrieve the next page. You do not need to specify this parameter for the first query.</p>
         * 
         * <strong>example:</strong>
         * <p>e81493d42a7d212810e0ac****</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>Filters threads by status. The valid values are the same as the status values in the response, such as active.</p>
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
         * <p>Filters threads by thread ID. Use this parameter to query a specific thread.</p>
         * 
         * <strong>example:</strong>
         * <p>thread-tiirv9-irwdoal8t4rm</p>
         */
        public Builder threadId(String threadId) {
            this.putQueryParameter("threadId", threadId);
            this.threadId = threadId;
            return this;
        }

        @Override
        public ListThreadsRequest build() {
            return new ListThreadsRequest(this);
        } 

    } 

    /**
     * 
     * {@link ListThreadsRequest} extends {@link TeaModel}
     *
     * <p>ListThreadsRequest</p>
     */
    public static class Filter extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("value")
        private String value;

        private Filter(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Filter create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String value; 

            private Builder() {
            } 

            private Builder(Filter model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The name of the filter field or the property key in <code>attributes</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>contextModel</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The value to match for the filter.</p>
             * 
             * <strong>example:</strong>
             * <p>my-context-model</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Filter build() {
                return new Filter(this);
            } 

        } 

    }
}
