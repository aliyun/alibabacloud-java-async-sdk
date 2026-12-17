// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link ListFeedbackResponseBody} extends {@link TeaModel}
 *
 * <p>ListFeedbackResponseBody</p>
 */
public class ListFeedbackResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Feedbacks")
    private java.util.List<Feedbacks> feedbacks;

    @com.aliyun.core.annotation.NameInMap("PageInfo")
    private PageInfo pageInfo;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListFeedbackResponseBody(Builder builder) {
        this.feedbacks = builder.feedbacks;
        this.pageInfo = builder.pageInfo;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListFeedbackResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return feedbacks
     */
    public java.util.List<Feedbacks> getFeedbacks() {
        return this.feedbacks;
    }

    /**
     * @return pageInfo
     */
    public PageInfo getPageInfo() {
        return this.pageInfo;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<Feedbacks> feedbacks; 
        private PageInfo pageInfo; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListFeedbackResponseBody model) {
            this.feedbacks = model.feedbacks;
            this.pageInfo = model.pageInfo;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of feedback tickets.</p>
         */
        public Builder feedbacks(java.util.List<Feedbacks> feedbacks) {
            this.feedbacks = feedbacks;
            return this;
        }

        /**
         * <p>The pagination information of the query results.</p>
         */
        public Builder pageInfo(PageInfo pageInfo) {
            this.pageInfo = pageInfo;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>A0A81C3B-96DB-51D3-A8EE-31AF3209DD58</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListFeedbackResponseBody build() {
            return new ListFeedbackResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListFeedbackResponseBody} extends {@link TeaModel}
     *
     * <p>ListFeedbackResponseBody</p>
     */
    public static class Feedbacks extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private Long createTime;

        @com.aliyun.core.annotation.NameInMap("FeedbackId")
        private String feedbackId;

        @com.aliyun.core.annotation.NameInMap("ReadStatus")
        private Integer readStatus;

        @com.aliyun.core.annotation.NameInMap("ResultUserMessage")
        private String resultUserMessage;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        @com.aliyun.core.annotation.NameInMap("UserContent")
        private String userContent;

        private Feedbacks(Builder builder) {
            this.createTime = builder.createTime;
            this.feedbackId = builder.feedbackId;
            this.readStatus = builder.readStatus;
            this.resultUserMessage = builder.resultUserMessage;
            this.status = builder.status;
            this.userContent = builder.userContent;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Feedbacks create() {
            return builder().build();
        }

        /**
         * @return createTime
         */
        public Long getCreateTime() {
            return this.createTime;
        }

        /**
         * @return feedbackId
         */
        public String getFeedbackId() {
            return this.feedbackId;
        }

        /**
         * @return readStatus
         */
        public Integer getReadStatus() {
            return this.readStatus;
        }

        /**
         * @return resultUserMessage
         */
        public String getResultUserMessage() {
            return this.resultUserMessage;
        }

        /**
         * @return status
         */
        public Integer getStatus() {
            return this.status;
        }

        /**
         * @return userContent
         */
        public String getUserContent() {
            return this.userContent;
        }

        public static final class Builder {
            private Long createTime; 
            private String feedbackId; 
            private Integer readStatus; 
            private String resultUserMessage; 
            private Integer status; 
            private String userContent; 

            private Builder() {
            } 

            private Builder(Feedbacks model) {
                this.createTime = model.createTime;
                this.feedbackId = model.feedbackId;
                this.readStatus = model.readStatus;
                this.resultUserMessage = model.resultUserMessage;
                this.status = model.status;
                this.userContent = model.userContent;
            } 

            /**
             * <p>The time when the feedback ticket was created. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1773215949000</p>
             */
            public Builder createTime(Long createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The ID of the feedback ticket.</p>
             * 
             * <strong>example:</strong>
             * <p>818a1fa5-42d8-48d8-8a24-8d67ed9e****</p>
             */
            public Builder feedbackId(String feedbackId) {
                this.feedbackId = feedbackId;
                return this;
            }

            /**
             * <p>Specifies whether the ticket is read. Valid values:</p>
             * <ul>
             * <li><strong>1</strong>: Unread.</li>
             * <li><strong>2</strong>: Read.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder readStatus(Integer readStatus) {
                this.readStatus = readStatus;
                return this;
            }

            /**
             * <p>The reply message for the feedback ticket.</p>
             * 
             * <strong>example:</strong>
             * <p>Thank you for your suggestion! The requested field has been published.</p>
             */
            public Builder resultUserMessage(String resultUserMessage) {
                this.resultUserMessage = resultUserMessage;
                return this;
            }

            /**
             * <p>The status of the feedback ticket. Valid values:</p>
             * <ul>
             * <li><strong>1</strong>: Processing.</li>
             * <li><strong>2</strong>: Accepted.</li>
             * <li><strong>3</strong>: Rejected.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The feedback content.</p>
             * 
             * <strong>example:</strong>
             * <p>The &quot;field&quot; field needs to be made accessible.</p>
             */
            public Builder userContent(String userContent) {
                this.userContent = userContent;
                return this;
            }

            public Feedbacks build() {
                return new Feedbacks(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListFeedbackResponseBody} extends {@link TeaModel}
     *
     * <p>ListFeedbackResponseBody</p>
     */
    public static class PageInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Count")
        private Integer count;

        @com.aliyun.core.annotation.NameInMap("CurrentPage")
        private Integer currentPage;

        @com.aliyun.core.annotation.NameInMap("MaxResults")
        private Integer maxResults;

        @com.aliyun.core.annotation.NameInMap("NextToken")
        private String nextToken;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Integer totalCount;

        private PageInfo(Builder builder) {
            this.count = builder.count;
            this.currentPage = builder.currentPage;
            this.maxResults = builder.maxResults;
            this.nextToken = builder.nextToken;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PageInfo create() {
            return builder().build();
        }

        /**
         * @return count
         */
        public Integer getCount() {
            return this.count;
        }

        /**
         * @return currentPage
         */
        public Integer getCurrentPage() {
            return this.currentPage;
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
         * @return totalCount
         */
        public Integer getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private Integer count; 
            private Integer currentPage; 
            private Integer maxResults; 
            private String nextToken; 
            private Integer totalCount; 

            private Builder() {
            } 

            private Builder(PageInfo model) {
                this.count = model.count;
                this.currentPage = model.currentPage;
                this.maxResults = model.maxResults;
                this.nextToken = model.nextToken;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The number of entries on the current page.</p>
             * 
             * <strong>example:</strong>
             * <p>4</p>
             */
            public Builder count(Integer count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The page number of the current page displayed in a paged query when using paging.</p>
             * <blockquote>
             * <p>This parameter is not returned if <strong>UseNextToken</strong> is set to <strong>true</strong>.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder currentPage(Integer currentPage) {
                this.currentPage = currentPage;
                return this;
            }

            /**
             * <p>The number of entries returned per page.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder maxResults(Integer maxResults) {
                this.maxResults = maxResults;
                return this;
            }

            /**
             * <p>The NextToken value returned when the NextToken method is used.</p>
             * <blockquote>
             * <p>This parameter is returned only when the NextToken method is used. If this parameter is empty, no more data is available.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>AAAAAWWsWaKf+JGhJQiSgFAWTx8=</p>
             */
            public Builder nextToken(String nextToken) {
                this.nextToken = nextToken;
                return this;
            }

            /**
             * <p>The total number of entries returned.</p>
             * 
             * <strong>example:</strong>
             * <p>27</p>
             */
            public Builder totalCount(Integer totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public PageInfo build() {
                return new PageInfo(this);
            } 

        } 

    }
}
