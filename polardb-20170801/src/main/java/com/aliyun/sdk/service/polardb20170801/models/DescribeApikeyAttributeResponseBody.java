// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.polardb20170801.models;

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
 * {@link DescribeApikeyAttributeResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeApikeyAttributeResponseBody</p>
 */
public class DescribeApikeyAttributeResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Items")
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeApikeyAttributeResponseBody(Builder builder) {
        this.items = builder.items;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeApikeyAttributeResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<Items> items; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeApikeyAttributeResponseBody model) {
            this.items = model.items;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of consumer objects.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;consumer&quot;:{&quot;consumerId&quot;:&quot;c-2ze3x6i1d7g5rto28&quot;,&quot;gwClusterId&quot;:&quot;pg-example&quot;,&quot;name&quot;:&quot;campaign-user-1&quot;,&quot;consumerGroupId&quot;:&quot;cg-example&quot;,&quot;consumerTag&quot;:&quot;campaign-user-1&quot;,&quot;apiKey&quot;:&quot;sk-****&quot;,&quot;status&quot;:&quot;Active&quot;,&quot;gmtCreated&quot;:&quot;2026-12-15 10:00:00&quot;,&quot;gmtModified&quot;:&quot;2026-12-15 10:00:00&quot;,&quot;expireTime&quot;:&quot;2026-12-21T09:42:13Z&quot;,&quot;budgetLimit&quot;:12345,&quot;budgetUsed&quot;:271,&quot;budgetRemaining&quot;:12074},&quot;usageStatistics&quot;:[{&quot;gwClusterId&quot;:&quot;pg-example&quot;,&quot;dimensionType&quot;:&quot;Consumer&quot;,&quot;dimensionRefId&quot;:&quot;c-2ze3x6i1d7g5rto28&quot;,&quot;totalInputToken&quot;:&quot;1200&quot;,&quot;totalOutputToken&quot;:&quot;300&quot;,&quot;totalCacheToken&quot;:&quot;0&quot;,&quot;totalCostPoints&quot;:&quot;271&quot;,&quot;monthlyInputToken&quot;:&quot;1200&quot;,&quot;monthlyOutputToken&quot;:&quot;300&quot;,&quot;monthlyCacheToken&quot;:&quot;0&quot;,&quot;monthlyCostPoints&quot;:&quot;271&quot;,&quot;totalToken&quot;:&quot;1500&quot;,&quot;monthlyToken&quot;:&quot;1500&quot;}]}]</p>
         */
        public Builder items(java.util.List<Items> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>F3322AFE-083E-4D77-A074-421301******</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeApikeyAttributeResponseBody build() {
            return new DescribeApikeyAttributeResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeApikeyAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeApikeyAttributeResponseBody</p>
     */
    public static class Consumer extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ApiKey")
        private String apiKey;

        @com.aliyun.core.annotation.NameInMap("BudgetLimit")
        private Long budgetLimit;

        @com.aliyun.core.annotation.NameInMap("BudgetRemaining")
        private Long budgetRemaining;

        @com.aliyun.core.annotation.NameInMap("BudgetUsed")
        private Long budgetUsed;

        @com.aliyun.core.annotation.NameInMap("ConsumerGroupId")
        private String consumerGroupId;

        @com.aliyun.core.annotation.NameInMap("ConsumerId")
        private String consumerId;

        @com.aliyun.core.annotation.NameInMap("ConsumerTag")
        private String consumerTag;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("ExpireTime")
        private String expireTime;

        @com.aliyun.core.annotation.NameInMap("GwClusterId")
        private String gwClusterId;

        @com.aliyun.core.annotation.NameInMap("ModifyTime")
        private String modifyTime;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private Consumer(Builder builder) {
            this.apiKey = builder.apiKey;
            this.budgetLimit = builder.budgetLimit;
            this.budgetRemaining = builder.budgetRemaining;
            this.budgetUsed = builder.budgetUsed;
            this.consumerGroupId = builder.consumerGroupId;
            this.consumerId = builder.consumerId;
            this.consumerTag = builder.consumerTag;
            this.createTime = builder.createTime;
            this.expireTime = builder.expireTime;
            this.gwClusterId = builder.gwClusterId;
            this.modifyTime = builder.modifyTime;
            this.name = builder.name;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Consumer create() {
            return builder().build();
        }

        /**
         * @return apiKey
         */
        public String getApiKey() {
            return this.apiKey;
        }

        /**
         * @return budgetLimit
         */
        public Long getBudgetLimit() {
            return this.budgetLimit;
        }

        /**
         * @return budgetRemaining
         */
        public Long getBudgetRemaining() {
            return this.budgetRemaining;
        }

        /**
         * @return budgetUsed
         */
        public Long getBudgetUsed() {
            return this.budgetUsed;
        }

        /**
         * @return consumerGroupId
         */
        public String getConsumerGroupId() {
            return this.consumerGroupId;
        }

        /**
         * @return consumerId
         */
        public String getConsumerId() {
            return this.consumerId;
        }

        /**
         * @return consumerTag
         */
        public String getConsumerTag() {
            return this.consumerTag;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return expireTime
         */
        public String getExpireTime() {
            return this.expireTime;
        }

        /**
         * @return gwClusterId
         */
        public String getGwClusterId() {
            return this.gwClusterId;
        }

        /**
         * @return modifyTime
         */
        public String getModifyTime() {
            return this.modifyTime;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String apiKey; 
            private Long budgetLimit; 
            private Long budgetRemaining; 
            private Long budgetUsed; 
            private String consumerGroupId; 
            private String consumerId; 
            private String consumerTag; 
            private String createTime; 
            private String expireTime; 
            private String gwClusterId; 
            private String modifyTime; 
            private String name; 
            private String status; 

            private Builder() {
            } 

            private Builder(Consumer model) {
                this.apiKey = model.apiKey;
                this.budgetLimit = model.budgetLimit;
                this.budgetRemaining = model.budgetRemaining;
                this.budgetUsed = model.budgetUsed;
                this.consumerGroupId = model.consumerGroupId;
                this.consumerId = model.consumerId;
                this.consumerTag = model.consumerTag;
                this.createTime = model.createTime;
                this.expireTime = model.expireTime;
                this.gwClusterId = model.gwClusterId;
                this.modifyTime = model.modifyTime;
                this.name = model.name;
                this.status = model.status;
            } 

            /**
             * <p>The API key.</p>
             * 
             * <strong>example:</strong>
             * <p>6c4b1f0317cd4fd7a5b446d3503d**</p>
             */
            public Builder apiKey(String apiKey) {
                this.apiKey = apiKey;
                return this;
            }

            /**
             * <p>The total quota of the current API key, in points. This parameter is not returned if the API key does not have an independent quota or the quota cannot be queried.</p>
             * 
             * <strong>example:</strong>
             * <p>12345</p>
             */
            public Builder budgetLimit(Long budgetLimit) {
                this.budgetLimit = budgetLimit;
                return this;
            }

            /**
             * <p>The remaining quota of the current API key, in points. The remaining quota is calculated by subtracting the used quota from the total quota, with a minimum value of 0. This parameter is not returned if any quota is unknown.</p>
             * 
             * <strong>example:</strong>
             * <p>12074</p>
             */
            public Builder budgetRemaining(Long budgetRemaining) {
                this.budgetRemaining = budgetRemaining;
                return this;
            }

            /**
             * <p>The used quota of the current API key, in points. Quota control takes effect asynchronously, so the used quota may exceed the total quota. This parameter is not returned if the quota cannot be queried.</p>
             * 
             * <strong>example:</strong>
             * <p>271</p>
             */
            public Builder budgetUsed(Long budgetUsed) {
                this.budgetUsed = budgetUsed;
                return this;
            }

            /**
             * <p>The ID of the consumer group.</p>
             * 
             * <strong>example:</strong>
             * <p>cg-bq6rcdjp02vt</p>
             */
            public Builder consumerGroupId(String consumerGroupId) {
                this.consumerGroupId = consumerGroupId;
                return this;
            }

            /**
             * <p>The consumer ID.</p>
             * 
             * <strong>example:</strong>
             * <p>c-71qh3pscbd3i</p>
             */
            public Builder consumerId(String consumerId) {
                this.consumerId = consumerId;
                return this;
            }

            /**
             * <p>The tag of the consumer.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder consumerTag(String consumerTag) {
                this.consumerTag = consumerTag;
                return this;
            }

            /**
             * <p>The time when the consumer was created. The time follows the ISO 8601 standard in the YYYY-MM-DDTHH:mm:ssZ format. The time is displayed in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2021-07-18T07:32:30Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The expiration time of the prepaid API key. The time follows the ISO 8601 standard and includes the time zone. This parameter is not returned if the expiration time is not set or cannot be queried.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-21T09:42:13Z</p>
             */
            public Builder expireTime(String expireTime) {
                this.expireTime = expireTime;
                return this;
            }

            /**
             * <p>The gateway instance ID.</p>
             * 
             * <strong>example:</strong>
             * <p>pg-2ze5n62ef4s165***</p>
             */
            public Builder gwClusterId(String gwClusterId) {
                this.gwClusterId = gwClusterId;
                return this;
            }

            /**
             * <p>The time when the consumer was last updated. The time follows the ISO 8601 standard in the YYYY-MM-DDTHH:mm:ssZ format. The time is displayed in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-04-10T01:48:25Z</p>
             */
            public Builder modifyTime(String modifyTime) {
                this.modifyTime = modifyTime;
                return this;
            }

            /**
             * <p>The name of the consumer.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The status of the consumer.</p>
             * 
             * <strong>example:</strong>
             * <p>Enabled</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public Consumer build() {
                return new Consumer(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeApikeyAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeApikeyAttributeResponseBody</p>
     */
    public static class UsageStatistics extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DimensionRefId")
        private String dimensionRefId;

        @com.aliyun.core.annotation.NameInMap("DimensionType")
        private String dimensionType;

        @com.aliyun.core.annotation.NameInMap("GwClusterId")
        private String gwClusterId;

        @com.aliyun.core.annotation.NameInMap("MonthlyCacheToken")
        private String monthlyCacheToken;

        @com.aliyun.core.annotation.NameInMap("MonthlyCostPoints")
        private String monthlyCostPoints;

        @com.aliyun.core.annotation.NameInMap("MonthlyInputToken")
        private String monthlyInputToken;

        @com.aliyun.core.annotation.NameInMap("MonthlyOutputToken")
        private String monthlyOutputToken;

        @com.aliyun.core.annotation.NameInMap("MonthlyToken")
        private String monthlyToken;

        @com.aliyun.core.annotation.NameInMap("TotalCacheToken")
        private String totalCacheToken;

        @com.aliyun.core.annotation.NameInMap("TotalCostPoints")
        private String totalCostPoints;

        @com.aliyun.core.annotation.NameInMap("TotalInputToken")
        private String totalInputToken;

        @com.aliyun.core.annotation.NameInMap("TotalOutputToken")
        private String totalOutputToken;

        @com.aliyun.core.annotation.NameInMap("TotalToken")
        private String totalToken;

        private UsageStatistics(Builder builder) {
            this.dimensionRefId = builder.dimensionRefId;
            this.dimensionType = builder.dimensionType;
            this.gwClusterId = builder.gwClusterId;
            this.monthlyCacheToken = builder.monthlyCacheToken;
            this.monthlyCostPoints = builder.monthlyCostPoints;
            this.monthlyInputToken = builder.monthlyInputToken;
            this.monthlyOutputToken = builder.monthlyOutputToken;
            this.monthlyToken = builder.monthlyToken;
            this.totalCacheToken = builder.totalCacheToken;
            this.totalCostPoints = builder.totalCostPoints;
            this.totalInputToken = builder.totalInputToken;
            this.totalOutputToken = builder.totalOutputToken;
            this.totalToken = builder.totalToken;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UsageStatistics create() {
            return builder().build();
        }

        /**
         * @return dimensionRefId
         */
        public String getDimensionRefId() {
            return this.dimensionRefId;
        }

        /**
         * @return dimensionType
         */
        public String getDimensionType() {
            return this.dimensionType;
        }

        /**
         * @return gwClusterId
         */
        public String getGwClusterId() {
            return this.gwClusterId;
        }

        /**
         * @return monthlyCacheToken
         */
        public String getMonthlyCacheToken() {
            return this.monthlyCacheToken;
        }

        /**
         * @return monthlyCostPoints
         */
        public String getMonthlyCostPoints() {
            return this.monthlyCostPoints;
        }

        /**
         * @return monthlyInputToken
         */
        public String getMonthlyInputToken() {
            return this.monthlyInputToken;
        }

        /**
         * @return monthlyOutputToken
         */
        public String getMonthlyOutputToken() {
            return this.monthlyOutputToken;
        }

        /**
         * @return monthlyToken
         */
        public String getMonthlyToken() {
            return this.monthlyToken;
        }

        /**
         * @return totalCacheToken
         */
        public String getTotalCacheToken() {
            return this.totalCacheToken;
        }

        /**
         * @return totalCostPoints
         */
        public String getTotalCostPoints() {
            return this.totalCostPoints;
        }

        /**
         * @return totalInputToken
         */
        public String getTotalInputToken() {
            return this.totalInputToken;
        }

        /**
         * @return totalOutputToken
         */
        public String getTotalOutputToken() {
            return this.totalOutputToken;
        }

        /**
         * @return totalToken
         */
        public String getTotalToken() {
            return this.totalToken;
        }

        public static final class Builder {
            private String dimensionRefId; 
            private String dimensionType; 
            private String gwClusterId; 
            private String monthlyCacheToken; 
            private String monthlyCostPoints; 
            private String monthlyInputToken; 
            private String monthlyOutputToken; 
            private String monthlyToken; 
            private String totalCacheToken; 
            private String totalCostPoints; 
            private String totalInputToken; 
            private String totalOutputToken; 
            private String totalToken; 

            private Builder() {
            } 

            private Builder(UsageStatistics model) {
                this.dimensionRefId = model.dimensionRefId;
                this.dimensionType = model.dimensionType;
                this.gwClusterId = model.gwClusterId;
                this.monthlyCacheToken = model.monthlyCacheToken;
                this.monthlyCostPoints = model.monthlyCostPoints;
                this.monthlyInputToken = model.monthlyInputToken;
                this.monthlyOutputToken = model.monthlyOutputToken;
                this.monthlyToken = model.monthlyToken;
                this.totalCacheToken = model.totalCacheToken;
                this.totalCostPoints = model.totalCostPoints;
                this.totalInputToken = model.totalInputToken;
                this.totalOutputToken = model.totalOutputToken;
                this.totalToken = model.totalToken;
            } 

            /**
             * <p>The dimension reference ID, which is the consumer ID.</p>
             * 
             * <strong>example:</strong>
             * <p>c-xxxxxx</p>
             */
            public Builder dimensionRefId(String dimensionRefId) {
                this.dimensionRefId = dimensionRefId;
                return this;
            }

            /**
             * <p>The statistical dimension, which is typically Consumer.</p>
             * 
             * <strong>example:</strong>
             * <p>Consumer</p>
             */
            public Builder dimensionType(String dimensionType) {
                this.dimensionType = dimensionType;
                return this;
            }

            /**
             * <p>The gateway instance ID.</p>
             * 
             * <strong>example:</strong>
             * <p>pg-bp1ln7w98yrhzz7i2</p>
             */
            public Builder gwClusterId(String gwClusterId) {
                this.gwClusterId = gwClusterId;
                return this;
            }

            /**
             * <p>The number of cached tokens in the current month.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder monthlyCacheToken(String monthlyCacheToken) {
                this.monthlyCacheToken = monthlyCacheToken;
                return this;
            }

            /**
             * <p>The number of consumed points in the current month.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder monthlyCostPoints(String monthlyCostPoints) {
                this.monthlyCostPoints = monthlyCostPoints;
                return this;
            }

            /**
             * <p>The number of input tokens in the current month.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder monthlyInputToken(String monthlyInputToken) {
                this.monthlyInputToken = monthlyInputToken;
                return this;
            }

            /**
             * <p>The number of output tokens in the current month.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder monthlyOutputToken(String monthlyOutputToken) {
                this.monthlyOutputToken = monthlyOutputToken;
                return this;
            }

            /**
             * <p>The number of tokens in the current month.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder monthlyToken(String monthlyToken) {
                this.monthlyToken = monthlyToken;
                return this;
            }

            /**
             * <p>The total number of cached tokens.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder totalCacheToken(String totalCacheToken) {
                this.totalCacheToken = totalCacheToken;
                return this;
            }

            /**
             * <p>The total number of consumed points.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder totalCostPoints(String totalCostPoints) {
                this.totalCostPoints = totalCostPoints;
                return this;
            }

            /**
             * <p>The total number of input tokens.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder totalInputToken(String totalInputToken) {
                this.totalInputToken = totalInputToken;
                return this;
            }

            /**
             * <p>The total number of output tokens.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder totalOutputToken(String totalOutputToken) {
                this.totalOutputToken = totalOutputToken;
                return this;
            }

            /**
             * <p>The total number of tokens.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder totalToken(String totalToken) {
                this.totalToken = totalToken;
                return this;
            }

            public UsageStatistics build() {
                return new UsageStatistics(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeApikeyAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeApikeyAttributeResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Consumer")
        private Consumer consumer;

        @com.aliyun.core.annotation.NameInMap("UsageStatistics")
        private java.util.List<UsageStatistics> usageStatistics;

        private Items(Builder builder) {
            this.consumer = builder.consumer;
            this.usageStatistics = builder.usageStatistics;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return consumer
         */
        public Consumer getConsumer() {
            return this.consumer;
        }

        /**
         * @return usageStatistics
         */
        public java.util.List<UsageStatistics> getUsageStatistics() {
            return this.usageStatistics;
        }

        public static final class Builder {
            private Consumer consumer; 
            private java.util.List<UsageStatistics> usageStatistics; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.consumer = model.consumer;
                this.usageStatistics = model.usageStatistics;
            } 

            /**
             * <p>The consumer information.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;consumerId&quot;:&quot;c-2ze3x6i1d7g5rto28&quot;,&quot;gwClusterId&quot;:&quot;pg-example&quot;,&quot;name&quot;:&quot;campaign-user-1&quot;,&quot;consumerGroupId&quot;:&quot;cg-example&quot;,&quot;consumerTag&quot;:&quot;campaign-user-1&quot;,&quot;apiKey&quot;:&quot;sk-****&quot;,&quot;status&quot;:&quot;Active&quot;,&quot;gmtCreated&quot;:&quot;2026-12-15 10:00:00&quot;,&quot;gmtModified&quot;:&quot;2026-12-15 10:00:00&quot;,&quot;expireTime&quot;:&quot;2026-12-21T09:42:13Z&quot;,&quot;budgetLimit&quot;:12345,&quot;budgetUsed&quot;:271,&quot;budgetRemaining&quot;:12074}</p>
             */
            public Builder consumer(Consumer consumer) {
                this.consumer = consumer;
                return this;
            }

            /**
             * <p>The usage statistics records of the consumer.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;gwClusterId&quot;:&quot;pg-example&quot;,&quot;dimensionType&quot;:&quot;Consumer&quot;,&quot;dimensionRefId&quot;:&quot;c-2ze3x6i1d7g5rto28&quot;,&quot;totalInputToken&quot;:&quot;1200&quot;,&quot;totalOutputToken&quot;:&quot;300&quot;,&quot;totalCacheToken&quot;:&quot;0&quot;,&quot;totalCostPoints&quot;:&quot;271&quot;,&quot;monthlyInputToken&quot;:&quot;1200&quot;,&quot;monthlyOutputToken&quot;:&quot;300&quot;,&quot;monthlyCacheToken&quot;:&quot;0&quot;,&quot;monthlyCostPoints&quot;:&quot;271&quot;,&quot;totalToken&quot;:&quot;1500&quot;,&quot;monthlyToken&quot;:&quot;1500&quot;}]</p>
             */
            public Builder usageStatistics(java.util.List<UsageStatistics> usageStatistics) {
                this.usageStatistics = usageStatistics;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
}
