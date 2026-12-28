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
 * {@link ListNotifyStrategiesResponseBody} extends {@link TeaModel}
 *
 * <p>ListNotifyStrategiesResponseBody</p>
 */
public class ListNotifyStrategiesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("notifyStrategyList")
    private java.util.List<NotifyStrategyForView> notifyStrategyList;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ListNotifyStrategiesResponseBody(Builder builder) {
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.notifyStrategyList = builder.notifyStrategyList;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListNotifyStrategiesResponseBody create() {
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
     * @return notifyStrategyList
     */
    public java.util.List<NotifyStrategyForView> getNotifyStrategyList() {
        return this.notifyStrategyList;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Integer maxResults; 
        private String nextToken; 
        private java.util.List<NotifyStrategyForView> notifyStrategyList; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListNotifyStrategiesResponseBody model) {
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.notifyStrategyList = model.notifyStrategyList;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The maximum number of records returned in this request.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The token for the next page. A value of null indicates that no more pages are available.</p>
         * 
         * <strong>example:</strong>
         * <p>VGhpcy1pcy1hLXNhbXBsZQ==</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The list of notification policies.</p>
         */
        public Builder notifyStrategyList(java.util.List<NotifyStrategyForView> notifyStrategyList) {
            this.notifyStrategyList = notifyStrategyList;
            return this;
        }

        /**
         * <p>The unique ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>264C3E89-XXXX-XXXX-XXXX-CE9C2196C7DC</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListNotifyStrategiesResponseBody build() {
            return new ListNotifyStrategiesResponseBody(this);
        } 

    } 

}
