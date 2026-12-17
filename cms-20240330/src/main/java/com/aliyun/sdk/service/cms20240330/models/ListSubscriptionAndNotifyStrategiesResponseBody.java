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
 * {@link ListSubscriptionAndNotifyStrategiesResponseBody} extends {@link TeaModel}
 *
 * <p>ListSubscriptionAndNotifyStrategiesResponseBody</p>
 */
public class ListSubscriptionAndNotifyStrategiesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("subscriptionAndNotifyStrategyList")
    private java.util.List<SubscriptionAndNotifyStrategyForListView> subscriptionAndNotifyStrategyList;

    @com.aliyun.core.annotation.NameInMap("totalCount")
    private Long totalCount;

    private ListSubscriptionAndNotifyStrategiesResponseBody(Builder builder) {
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.subscriptionAndNotifyStrategyList = builder.subscriptionAndNotifyStrategyList;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListSubscriptionAndNotifyStrategiesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return subscriptionAndNotifyStrategyList
     */
    public java.util.List<SubscriptionAndNotifyStrategyForListView> getSubscriptionAndNotifyStrategyList() {
        return this.subscriptionAndNotifyStrategyList;
    }

    /**
     * @return totalCount
     */
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private java.util.List<SubscriptionAndNotifyStrategyForListView> subscriptionAndNotifyStrategyList; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(ListSubscriptionAndNotifyStrategiesResponseBody model) {
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.subscriptionAndNotifyStrategyList = model.subscriptionAndNotifyStrategyList;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The maximum number of entries returned in the current request.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token used to query the next page. To query the next page, pass this value as the <code>nextToken</code> parameter in the next request. If an empty string is returned, no more pages are available.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJwIjoyLCJzIjoyMH0</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>3e1b8cb2-32eb-4b56-99dd-36b891cf4ec4</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of subscription and notification policies returned on the current page.</p>
         */
        public Builder subscriptionAndNotifyStrategyList(java.util.List<SubscriptionAndNotifyStrategyForListView> subscriptionAndNotifyStrategyList) {
            this.subscriptionAndNotifyStrategyList = subscriptionAndNotifyStrategyList;
            return this;
        }

        /**
         * <p>The total number of entries. The actual total number is returned on the first page, and -1 is returned on subsequent pages.</p>
         * 
         * <strong>example:</strong>
         * <p>58</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListSubscriptionAndNotifyStrategiesResponseBody build() {
            return new ListSubscriptionAndNotifyStrategiesResponseBody(this);
        } 

    } 

}
