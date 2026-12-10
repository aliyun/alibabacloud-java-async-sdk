// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ats20261111.models;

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
 * {@link ListFeatureTestingReferencesResponseBody} extends {@link TeaModel}
 *
 * <p>ListFeatureTestingReferencesResponseBody</p>
 */
public class ListFeatureTestingReferencesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    @com.aliyun.core.annotation.Validation(required = true)
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    private ListFeatureTestingReferencesResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListFeatureTestingReferencesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListFeatureTestingReferencesResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListFeatureTestingReferencesResponseBody build() {
            return new ListFeatureTestingReferencesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListFeatureTestingReferencesResponseBody} extends {@link TeaModel}
     *
     * <p>ListFeatureTestingReferencesResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConversationId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String conversationId;

        @com.aliyun.core.annotation.NameInMap("ExecutionId")
        private String executionId;

        @com.aliyun.core.annotation.NameInMap("FeatureId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String featureId;

        @com.aliyun.core.annotation.NameInMap("FeatureRevision")
        private Long featureRevision;

        @com.aliyun.core.annotation.NameInMap("ReferenceType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String referenceType;

        @com.aliyun.core.annotation.NameInMap("ReportId")
        private String reportId;

        @com.aliyun.core.annotation.NameInMap("ReportRevision")
        private Long reportRevision;

        @com.aliyun.core.annotation.NameInMap("TaskId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String taskId;

        private Items(Builder builder) {
            this.conversationId = builder.conversationId;
            this.executionId = builder.executionId;
            this.featureId = builder.featureId;
            this.featureRevision = builder.featureRevision;
            this.referenceType = builder.referenceType;
            this.reportId = builder.reportId;
            this.reportRevision = builder.reportRevision;
            this.taskId = builder.taskId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return conversationId
         */
        public String getConversationId() {
            return this.conversationId;
        }

        /**
         * @return executionId
         */
        public String getExecutionId() {
            return this.executionId;
        }

        /**
         * @return featureId
         */
        public String getFeatureId() {
            return this.featureId;
        }

        /**
         * @return featureRevision
         */
        public Long getFeatureRevision() {
            return this.featureRevision;
        }

        /**
         * @return referenceType
         */
        public String getReferenceType() {
            return this.referenceType;
        }

        /**
         * @return reportId
         */
        public String getReportId() {
            return this.reportId;
        }

        /**
         * @return reportRevision
         */
        public Long getReportRevision() {
            return this.reportRevision;
        }

        /**
         * @return taskId
         */
        public String getTaskId() {
            return this.taskId;
        }

        public static final class Builder {
            private String conversationId; 
            private String executionId; 
            private String featureId; 
            private Long featureRevision; 
            private String referenceType; 
            private String reportId; 
            private Long reportRevision; 
            private String taskId; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.conversationId = model.conversationId;
                this.executionId = model.executionId;
                this.featureId = model.featureId;
                this.featureRevision = model.featureRevision;
                this.referenceType = model.referenceType;
                this.reportId = model.reportId;
                this.reportRevision = model.reportRevision;
                this.taskId = model.taskId;
            } 

            /**
             * <p>This parameter is required.</p>
             */
            public Builder conversationId(String conversationId) {
                this.conversationId = conversationId;
                return this;
            }

            /**
             * ExecutionId.
             */
            public Builder executionId(String executionId) {
                this.executionId = executionId;
                return this;
            }

            /**
             * <p>功能目录中的真实功能 UUID。</p>
             * <p>This parameter is required.</p>
             */
            public Builder featureId(String featureId) {
                this.featureId = featureId;
                return this;
            }

            /**
             * <p>确认任务时保存的功能修订。</p>
             */
            public Builder featureRevision(Long featureRevision) {
                this.featureRevision = featureRevision;
                return this;
            }

            /**
             * <p>task_scope 读取已确认任务，execution 读取已持久化执行范围中的引用。</p>
             * <p>This parameter is required.</p>
             */
            public Builder referenceType(String referenceType) {
                this.referenceType = referenceType;
                return this;
            }

            /**
             * ReportId.
             */
            public Builder reportId(String reportId) {
                this.reportId = reportId;
                return this;
            }

            /**
             * <p>执行报告当前的修订号。</p>
             */
            public Builder reportRevision(Long reportRevision) {
                this.reportRevision = reportRevision;
                return this;
            }

            /**
             * <p>已确认的会话任务 ID。</p>
             * <p>This parameter is required.</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListFeatureTestingReferencesResponseBody} extends {@link TeaModel}
     *
     * <p>ListFeatureTestingReferencesResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("HasMore")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean hasMore;

        @com.aliyun.core.annotation.NameInMap("Items")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<Items> items;

        @com.aliyun.core.annotation.NameInMap("MaxResults")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer maxResults;

        @com.aliyun.core.annotation.NameInMap("NextToken")
        private String nextToken;

        private Data(Builder builder) {
            this.hasMore = builder.hasMore;
            this.items = builder.items;
            this.maxResults = builder.maxResults;
            this.nextToken = builder.nextToken;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return hasMore
         */
        public Boolean getHasMore() {
            return this.hasMore;
        }

        /**
         * @return items
         */
        public java.util.List<Items> getItems() {
            return this.items;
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

        public static final class Builder {
            private Boolean hasMore; 
            private java.util.List<Items> items; 
            private Integer maxResults; 
            private String nextToken; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.hasMore = model.hasMore;
                this.items = model.items;
                this.maxResults = model.maxResults;
                this.nextToken = model.nextToken;
            } 

            /**
             * <p>This parameter is required.</p>
             */
            public Builder hasMore(Boolean hasMore) {
                this.hasMore = hasMore;
                return this;
            }

            /**
             * <p>This parameter is required.</p>
             */
            public Builder items(java.util.List<Items> items) {
                this.items = items;
                return this;
            }

            /**
             * <p>本页最多返回的条数，默认 20。</p>
             * <p>This parameter is required.</p>
             */
            public Builder maxResults(Integer maxResults) {
                this.maxResults = maxResults;
                return this;
            }

            /**
             * <p>同一 Action 和筛选条件下上一页返回的游标。</p>
             */
            public Builder nextToken(String nextToken) {
                this.nextToken = nextToken;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
