// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.bdrc20230808.models;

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
 * {@link ListCrossAccountsResponseBody} extends {@link TeaModel}
 *
 * <p>ListCrossAccountsResponseBody</p>
 */
public class ListCrossAccountsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListCrossAccountsResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListCrossAccountsResponseBody create() {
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

        private Builder(ListCrossAccountsResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The response data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>5B2F09BF-CEBD-5A7E-AC01-E7F86169A5E5</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListCrossAccountsResponseBody build() {
            return new ListCrossAccountsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListCrossAccountsResponseBody} extends {@link TeaModel}
     *
     * <p>ListCrossAccountsResponseBody</p>
     */
    public static class Content extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreatedTime")
        private Long createdTime;

        @com.aliyun.core.annotation.NameInMap("ManagementMode")
        private String managementMode;

        @com.aliyun.core.annotation.NameInMap("ParentTargetId")
        private String parentTargetId;

        @com.aliyun.core.annotation.NameInMap("TargetId")
        private String targetId;

        @com.aliyun.core.annotation.NameInMap("TargetType")
        private String targetType;

        private Content(Builder builder) {
            this.createdTime = builder.createdTime;
            this.managementMode = builder.managementMode;
            this.parentTargetId = builder.parentTargetId;
            this.targetId = builder.targetId;
            this.targetType = builder.targetType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Content create() {
            return builder().build();
        }

        /**
         * @return createdTime
         */
        public Long getCreatedTime() {
            return this.createdTime;
        }

        /**
         * @return managementMode
         */
        public String getManagementMode() {
            return this.managementMode;
        }

        /**
         * @return parentTargetId
         */
        public String getParentTargetId() {
            return this.parentTargetId;
        }

        /**
         * @return targetId
         */
        public String getTargetId() {
            return this.targetId;
        }

        /**
         * @return targetType
         */
        public String getTargetType() {
            return this.targetType;
        }

        public static final class Builder {
            private Long createdTime; 
            private String managementMode; 
            private String parentTargetId; 
            private String targetId; 
            private String targetType; 

            private Builder() {
            } 

            private Builder(Content model) {
                this.createdTime = model.createdTime;
                this.managementMode = model.managementMode;
                this.parentTargetId = model.parentTargetId;
                this.targetId = model.targetId;
                this.targetType = model.targetType;
            } 

            /**
             * <p>The creation time. The value is a UNIX timestamp in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1773738311</p>
             */
            public Builder createdTime(Long createdTime) {
                this.createdTime = createdTime;
                return this;
            }

            /**
             * <p>The management mode.</p>
             * 
             * <strong>example:</strong>
             * <p>MANUAL</p>
             */
            public Builder managementMode(String managementMode) {
                this.managementMode = managementMode;
                return this;
            }

            /**
             * <p>The ID of the parent target that triggers the automatic management of the current target. This parameter takes effect only when ManagementMode is set to AUTO.</p>
             * 
             * <strong>example:</strong>
             * <p>r-***</p>
             */
            public Builder parentTargetId(String parentTargetId) {
                this.parentTargetId = parentTargetId;
                return this;
            }

            /**
             * <p>The ID of the cross-account management target.</p>
             * 
             * <strong>example:</strong>
             * <p>123***7890</p>
             */
            public Builder targetId(String targetId) {
                this.targetId = targetId;
                return this;
            }

            /**
             * <p>The type of the cross-account management target.</p>
             * 
             * <strong>example:</strong>
             * <p>ACCOUNT</p>
             */
            public Builder targetType(String targetType) {
                this.targetType = targetType;
                return this;
            }

            public Content build() {
                return new Content(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListCrossAccountsResponseBody} extends {@link TeaModel}
     *
     * <p>ListCrossAccountsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Content")
        private java.util.List<Content> content;

        @com.aliyun.core.annotation.NameInMap("MaxResults")
        private Integer maxResults;

        @com.aliyun.core.annotation.NameInMap("NextToken")
        private String nextToken;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Long totalCount;

        private Data(Builder builder) {
            this.content = builder.content;
            this.maxResults = builder.maxResults;
            this.nextToken = builder.nextToken;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return content
         */
        public java.util.List<Content> getContent() {
            return this.content;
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
        public Long getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private java.util.List<Content> content; 
            private Integer maxResults; 
            private String nextToken; 
            private Long totalCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.content = model.content;
                this.maxResults = model.maxResults;
                this.nextToken = model.nextToken;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The response content.</p>
             */
            public Builder content(java.util.List<Content> content) {
                this.content = content;
                return this;
            }

            /**
             * <p>The maximum number of results requested.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder maxResults(Integer maxResults) {
                this.maxResults = maxResults;
                return this;
            }

            /**
             * <p>The pagination token.</p>
             * 
             * <strong>example:</strong>
             * <p>eKDyCM0zFQ5op7jVMWmNNA==</p>
             */
            public Builder nextToken(String nextToken) {
                this.nextToken = nextToken;
                return this;
            }

            /**
             * <p>The total number of results.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder totalCount(Long totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
