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
 * {@link ListIncidentTimelinesResponseBody} extends {@link TeaModel}
 *
 * <p>ListIncidentTimelinesResponseBody</p>
 */
public class ListIncidentTimelinesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("timelineList")
    private java.util.List<IncidentTimelineForView> timelineList;

    @com.aliyun.core.annotation.NameInMap("total")
    private Long total;

    private ListIncidentTimelinesResponseBody(Builder builder) {
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.timelineList = builder.timelineList;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListIncidentTimelinesResponseBody create() {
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
     * @return timelineList
     */
    public java.util.List<IncidentTimelineForView> getTimelineList() {
        return this.timelineList;
    }

    /**
     * @return total
     */
    public Long getTotal() {
        return this.total;
    }

    public static final class Builder {
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private java.util.List<IncidentTimelineForView> timelineList; 
        private Long total; 

        private Builder() {
        } 

        private Builder(ListIncidentTimelinesResponseBody model) {
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.timelineList = model.timelineList;
            this.total = model.total;
        } 

        /**
         * <p>The maximum number of records returned for the current request.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token used to retrieve the next page of results. To query the next page, pass this value as the nextToken request parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>dGltZWxpbmUtcGFnZS1leGFtcGxl</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>A1234567-1234-1234-1234-123456789012</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of incident timeline events.</p>
         */
        public Builder timelineList(java.util.List<IncidentTimelineForView> timelineList) {
            this.timelineList = timelineList;
            return this;
        }

        /**
         * <p>The total number of records.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder total(Long total) {
            this.total = total;
            return this;
        }

        public ListIncidentTimelinesResponseBody build() {
            return new ListIncidentTimelinesResponseBody(this);
        } 

    } 

}
