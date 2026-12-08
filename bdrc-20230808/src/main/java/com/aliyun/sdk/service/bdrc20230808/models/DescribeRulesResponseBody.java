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
 * {@link DescribeRulesResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeRulesResponseBody</p>
 */
public class DescribeRulesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeRulesResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeRulesResponseBody create() {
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

        private Builder(DescribeRulesResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The returned data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The unique identifier of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>86DEBAC9-AB6A-59AB-9E5C-A540E579ECC9</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeRulesResponseBody build() {
            return new DescribeRulesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeRulesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeRulesResponseBody</p>
     */
    public static class Content extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CheckFailedResourceCount")
        private Long checkFailedResourceCount;

        @com.aliyun.core.annotation.NameInMap("CheckStatus")
        private String checkStatus;

        @com.aliyun.core.annotation.NameInMap("CheckTime")
        private Long checkTime;

        @com.aliyun.core.annotation.NameInMap("ProductType")
        private String productType;

        @com.aliyun.core.annotation.NameInMap("ResourceType")
        private String resourceType;

        @com.aliyun.core.annotation.NameInMap("RiskyResourceCount")
        private Long riskyResourceCount;

        @com.aliyun.core.annotation.NameInMap("RuleId")
        private String ruleId;

        @com.aliyun.core.annotation.NameInMap("RuleTemplate")
        private String ruleTemplate;

        @com.aliyun.core.annotation.NameInMap("TotalResourceCount")
        private Long totalResourceCount;

        private Content(Builder builder) {
            this.checkFailedResourceCount = builder.checkFailedResourceCount;
            this.checkStatus = builder.checkStatus;
            this.checkTime = builder.checkTime;
            this.productType = builder.productType;
            this.resourceType = builder.resourceType;
            this.riskyResourceCount = builder.riskyResourceCount;
            this.ruleId = builder.ruleId;
            this.ruleTemplate = builder.ruleTemplate;
            this.totalResourceCount = builder.totalResourceCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Content create() {
            return builder().build();
        }

        /**
         * @return checkFailedResourceCount
         */
        public Long getCheckFailedResourceCount() {
            return this.checkFailedResourceCount;
        }

        /**
         * @return checkStatus
         */
        public String getCheckStatus() {
            return this.checkStatus;
        }

        /**
         * @return checkTime
         */
        public Long getCheckTime() {
            return this.checkTime;
        }

        /**
         * @return productType
         */
        public String getProductType() {
            return this.productType;
        }

        /**
         * @return resourceType
         */
        public String getResourceType() {
            return this.resourceType;
        }

        /**
         * @return riskyResourceCount
         */
        public Long getRiskyResourceCount() {
            return this.riskyResourceCount;
        }

        /**
         * @return ruleId
         */
        public String getRuleId() {
            return this.ruleId;
        }

        /**
         * @return ruleTemplate
         */
        public String getRuleTemplate() {
            return this.ruleTemplate;
        }

        /**
         * @return totalResourceCount
         */
        public Long getTotalResourceCount() {
            return this.totalResourceCount;
        }

        public static final class Builder {
            private Long checkFailedResourceCount; 
            private String checkStatus; 
            private Long checkTime; 
            private String productType; 
            private String resourceType; 
            private Long riskyResourceCount; 
            private String ruleId; 
            private String ruleTemplate; 
            private Long totalResourceCount; 

            private Builder() {
            } 

            private Builder(Content model) {
                this.checkFailedResourceCount = model.checkFailedResourceCount;
                this.checkStatus = model.checkStatus;
                this.checkTime = model.checkTime;
                this.productType = model.productType;
                this.resourceType = model.resourceType;
                this.riskyResourceCount = model.riskyResourceCount;
                this.ruleId = model.ruleId;
                this.ruleTemplate = model.ruleTemplate;
                this.totalResourceCount = model.totalResourceCount;
            } 

            /**
             * <p>The number of resources that failed the check.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder checkFailedResourceCount(Long checkFailedResourceCount) {
                this.checkFailedResourceCount = checkFailedResourceCount;
                return this;
            }

            /**
             * <p>The check status. Valid values: NOT_CHECKED: not checked. PASSED: passed. FAILED: failed. CHECKING: checking. CHECK_FAILED: check failed.</p>
             * 
             * <strong>example:</strong>
             * <p>PASSED</p>
             */
            public Builder checkStatus(String checkStatus) {
                this.checkStatus = checkStatus;
                return this;
            }

            /**
             * <p>The check time. This value is a UNIX timestamp in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1704157635</p>
             */
            public Builder checkTime(Long checkTime) {
                this.checkTime = checkTime;
                return this;
            }

            /**
             * <p>The applicable product type.</p>
             * 
             * <strong>example:</strong>
             * <p>ecs</p>
             */
            public Builder productType(String productType) {
                this.productType = productType;
                return this;
            }

            /**
             * <p>The applicable resource type.</p>
             * 
             * <strong>example:</strong>
             * <p>ACS::ECS::Instance</p>
             */
            public Builder resourceType(String resourceType) {
                this.resourceType = resourceType;
                return this;
            }

            /**
             * <p>The number of risky resources.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder riskyResourceCount(Long riskyResourceCount) {
                this.riskyResourceCount = riskyResourceCount;
                return this;
            }

            /**
             * <p>The unique identifier of the rule.</p>
             * 
             * <strong>example:</strong>
             * <p>rule-bp11ggd8wr762</p>
             */
            public Builder ruleId(String ruleId) {
                this.ruleId = ruleId;
                return this;
            }

            /**
             * <p>The rule template.</p>
             * 
             * <strong>example:</strong>
             * <p>ecs-backup</p>
             */
            public Builder ruleTemplate(String ruleTemplate) {
                this.ruleTemplate = ruleTemplate;
                return this;
            }

            /**
             * <p>The total number of checked resources.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder totalResourceCount(Long totalResourceCount) {
                this.totalResourceCount = totalResourceCount;
                return this;
            }

            public Content build() {
                return new Content(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeRulesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeRulesResponseBody</p>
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
             * <p>The collection of records returned in this request.</p>
             */
            public Builder content(java.util.List<Content> content) {
                this.content = content;
                return this;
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
             * <p>The position from which the current call starts to read. An empty value indicates that all data has been read.</p>
             * 
             * <strong>example:</strong>
             * <p>0975951c75d7b41464c8d08ae17043ca</p>
             */
            public Builder nextToken(String nextToken) {
                this.nextToken = nextToken;
                return this;
            }

            /**
             * <p>The total number of records that match the request conditions. This parameter is optional and may not be returned by default.</p>
             * 
             * <strong>example:</strong>
             * <p>42</p>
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
