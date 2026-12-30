// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.apig20240327.models;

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
 * {@link GetGatewayQuotaRuleSubjectUsageResponseBody} extends {@link TeaModel}
 *
 * <p>GetGatewayQuotaRuleSubjectUsageResponseBody</p>
 */
public class GetGatewayQuotaRuleSubjectUsageResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetGatewayQuotaRuleSubjectUsageResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetGatewayQuotaRuleSubjectUsageResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private String message; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetGatewayQuotaRuleSubjectUsageResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The response data.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;usedAmount&quot;:500}</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The response message.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetGatewayQuotaRuleSubjectUsageResponseBody build() {
            return new GetGatewayQuotaRuleSubjectUsageResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetGatewayQuotaRuleSubjectUsageResponseBody} extends {@link TeaModel}
     *
     * <p>GetGatewayQuotaRuleSubjectUsageResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cachedAmount")
        private Long cachedAmount;

        @com.aliyun.core.annotation.NameInMap("cachedAmountDecimal")
        private Double cachedAmountDecimal;

        @com.aliyun.core.annotation.NameInMap("consumer")
        private String consumer;

        @com.aliyun.core.annotation.NameInMap("inputAmount")
        private Long inputAmount;

        @com.aliyun.core.annotation.NameInMap("inputAmountDecimal")
        private Double inputAmountDecimal;

        @com.aliyun.core.annotation.NameInMap("model")
        private String model;

        @com.aliyun.core.annotation.NameInMap("modelCardId")
        private String modelCardId;

        @com.aliyun.core.annotation.NameInMap("modelSourceId")
        private String modelSourceId;

        @com.aliyun.core.annotation.NameInMap("modelSourceName")
        private String modelSourceName;

        @com.aliyun.core.annotation.NameInMap("outputAmount")
        private Long outputAmount;

        @com.aliyun.core.annotation.NameInMap("outputAmountDecimal")
        private Double outputAmountDecimal;

        @com.aliyun.core.annotation.NameInMap("requestId")
        private String requestId;

        @com.aliyun.core.annotation.NameInMap("serviceId")
        private String serviceId;

        @com.aliyun.core.annotation.NameInMap("startTime")
        private String startTime;

        @com.aliyun.core.annotation.NameInMap("usedAmount")
        private Long usedAmount;

        @com.aliyun.core.annotation.NameInMap("usedAmountDecimal")
        private Double usedAmountDecimal;

        private Items(Builder builder) {
            this.cachedAmount = builder.cachedAmount;
            this.cachedAmountDecimal = builder.cachedAmountDecimal;
            this.consumer = builder.consumer;
            this.inputAmount = builder.inputAmount;
            this.inputAmountDecimal = builder.inputAmountDecimal;
            this.model = builder.model;
            this.modelCardId = builder.modelCardId;
            this.modelSourceId = builder.modelSourceId;
            this.modelSourceName = builder.modelSourceName;
            this.outputAmount = builder.outputAmount;
            this.outputAmountDecimal = builder.outputAmountDecimal;
            this.requestId = builder.requestId;
            this.serviceId = builder.serviceId;
            this.startTime = builder.startTime;
            this.usedAmount = builder.usedAmount;
            this.usedAmountDecimal = builder.usedAmountDecimal;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return cachedAmount
         */
        public Long getCachedAmount() {
            return this.cachedAmount;
        }

        /**
         * @return cachedAmountDecimal
         */
        public Double getCachedAmountDecimal() {
            return this.cachedAmountDecimal;
        }

        /**
         * @return consumer
         */
        public String getConsumer() {
            return this.consumer;
        }

        /**
         * @return inputAmount
         */
        public Long getInputAmount() {
            return this.inputAmount;
        }

        /**
         * @return inputAmountDecimal
         */
        public Double getInputAmountDecimal() {
            return this.inputAmountDecimal;
        }

        /**
         * @return model
         */
        public String getModel() {
            return this.model;
        }

        /**
         * @return modelCardId
         */
        public String getModelCardId() {
            return this.modelCardId;
        }

        /**
         * @return modelSourceId
         */
        public String getModelSourceId() {
            return this.modelSourceId;
        }

        /**
         * @return modelSourceName
         */
        public String getModelSourceName() {
            return this.modelSourceName;
        }

        /**
         * @return outputAmount
         */
        public Long getOutputAmount() {
            return this.outputAmount;
        }

        /**
         * @return outputAmountDecimal
         */
        public Double getOutputAmountDecimal() {
            return this.outputAmountDecimal;
        }

        /**
         * @return requestId
         */
        public String getRequestId() {
            return this.requestId;
        }

        /**
         * @return serviceId
         */
        public String getServiceId() {
            return this.serviceId;
        }

        /**
         * @return startTime
         */
        public String getStartTime() {
            return this.startTime;
        }

        /**
         * @return usedAmount
         */
        public Long getUsedAmount() {
            return this.usedAmount;
        }

        /**
         * @return usedAmountDecimal
         */
        public Double getUsedAmountDecimal() {
            return this.usedAmountDecimal;
        }

        public static final class Builder {
            private Long cachedAmount; 
            private Double cachedAmountDecimal; 
            private String consumer; 
            private Long inputAmount; 
            private Double inputAmountDecimal; 
            private String model; 
            private String modelCardId; 
            private String modelSourceId; 
            private String modelSourceName; 
            private Long outputAmount; 
            private Double outputAmountDecimal; 
            private String requestId; 
            private String serviceId; 
            private String startTime; 
            private Long usedAmount; 
            private Double usedAmountDecimal; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.cachedAmount = model.cachedAmount;
                this.cachedAmountDecimal = model.cachedAmountDecimal;
                this.consumer = model.consumer;
                this.inputAmount = model.inputAmount;
                this.inputAmountDecimal = model.inputAmountDecimal;
                this.model = model.model;
                this.modelCardId = model.modelCardId;
                this.modelSourceId = model.modelSourceId;
                this.modelSourceName = model.modelSourceName;
                this.outputAmount = model.outputAmount;
                this.outputAmountDecimal = model.outputAmountDecimal;
                this.requestId = model.requestId;
                this.serviceId = model.serviceId;
                this.startTime = model.startTime;
                this.usedAmount = model.usedAmount;
                this.usedAmountDecimal = model.usedAmountDecimal;
            } 

            /**
             * <p>The consumption of cached tokens.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder cachedAmount(Long cachedAmount) {
                this.cachedAmount = cachedAmount;
                return this;
            }

            /**
             * <p>The exact consumption of cached tokens. Decimals are supported in credit scenarios.</p>
             * 
             * <strong>example:</strong>
             * <p>10.5</p>
             */
            public Builder cachedAmountDecimal(Double cachedAmountDecimal) {
                this.cachedAmountDecimal = cachedAmountDecimal;
                return this;
            }

            /**
             * <p>The name of the consumer.</p>
             * 
             * <strong>example:</strong>
             * <p>consumer-a</p>
             */
            public Builder consumer(String consumer) {
                this.consumer = consumer;
                return this;
            }

            /**
             * <p>The consumption of input tokens.</p>
             * 
             * <strong>example:</strong>
             * <p>120</p>
             */
            public Builder inputAmount(Long inputAmount) {
                this.inputAmount = inputAmount;
                return this;
            }

            /**
             * <p>The exact consumption of input tokens. Decimals are supported in credit scenarios.</p>
             * 
             * <strong>example:</strong>
             * <p>120.5</p>
             */
            public Builder inputAmountDecimal(Double inputAmountDecimal) {
                this.inputAmountDecimal = inputAmountDecimal;
                return this;
            }

            /**
             * <p>The name of the model.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen-plus</p>
             */
            public Builder model(String model) {
                this.model = model;
                return this;
            }

            /**
             * <p>The ID of the executed model card.</p>
             * 
             * <strong>example:</strong>
             * <p>msc-d00000000000000000000</p>
             */
            public Builder modelCardId(String modelCardId) {
                this.modelCardId = modelCardId;
                return this;
            }

            /**
             * <p>The ID of the model source during execution. This field is empty for legacy records.</p>
             * 
             * <strong>example:</strong>
             * <p>ms-d00000000000000000000</p>
             */
            public Builder modelSourceId(String modelSourceId) {
                this.modelSourceId = modelSourceId;
                return this;
            }

            /**
             * <p>The snapshot of the model source name during execution.</p>
             * 
             * <strong>example:</strong>
             * <p>Model Studio model source</p>
             */
            public Builder modelSourceName(String modelSourceName) {
                this.modelSourceName = modelSourceName;
                return this;
            }

            /**
             * <p>The consumption of output tokens.</p>
             * 
             * <strong>example:</strong>
             * <p>80</p>
             */
            public Builder outputAmount(Long outputAmount) {
                this.outputAmount = outputAmount;
                return this;
            }

            /**
             * <p>The exact consumption of output tokens. Decimals are supported in credit scenarios.</p>
             * 
             * <strong>example:</strong>
             * <p>80.5</p>
             */
            public Builder outputAmountDecimal(Double outputAmountDecimal) {
                this.outputAmountDecimal = outputAmountDecimal;
                return this;
            }

            /**
             * <p>The request ID.</p>
             * 
             * <strong>example:</strong>
             * <p>req-123456</p>
             */
            public Builder requestId(String requestId) {
                this.requestId = requestId;
                return this;
            }

            /**
             * <p>The ID of the executed service.</p>
             * 
             * <strong>example:</strong>
             * <p>svc-d00000000000000000000</p>
             */
            public Builder serviceId(String serviceId) {
                this.serviceId = serviceId;
                return this;
            }

            /**
             * <p>The consumption or request time in YYYY-MM-DD format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-06-05</p>
             */
            public Builder startTime(String startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The total consumption.</p>
             * 
             * <strong>example:</strong>
             * <p>210</p>
             */
            public Builder usedAmount(Long usedAmount) {
                this.usedAmount = usedAmount;
                return this;
            }

            /**
             * <p>The exact total consumption. Decimals are supported in credit scenarios.</p>
             * 
             * <strong>example:</strong>
             * <p>210.5</p>
             */
            public Builder usedAmountDecimal(Double usedAmountDecimal) {
                this.usedAmountDecimal = usedAmountDecimal;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetGatewayQuotaRuleSubjectUsageResponseBody} extends {@link TeaModel}
     *
     * <p>GetGatewayQuotaRuleSubjectUsageResponseBody</p>
     */
    public static class Details extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("items")
        private java.util.List<Items> items;

        @com.aliyun.core.annotation.NameInMap("pageNumber")
        private Integer pageNumber;

        @com.aliyun.core.annotation.NameInMap("pageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("totalSize")
        private Integer totalSize;

        private Details(Builder builder) {
            this.items = builder.items;
            this.pageNumber = builder.pageNumber;
            this.pageSize = builder.pageSize;
            this.totalSize = builder.totalSize;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Details create() {
            return builder().build();
        }

        /**
         * @return items
         */
        public java.util.List<Items> getItems() {
            return this.items;
        }

        /**
         * @return pageNumber
         */
        public Integer getPageNumber() {
            return this.pageNumber;
        }

        /**
         * @return pageSize
         */
        public Integer getPageSize() {
            return this.pageSize;
        }

        /**
         * @return totalSize
         */
        public Integer getTotalSize() {
            return this.totalSize;
        }

        public static final class Builder {
            private java.util.List<Items> items; 
            private Integer pageNumber; 
            private Integer pageSize; 
            private Integer totalSize; 

            private Builder() {
            } 

            private Builder(Details model) {
                this.items = model.items;
                this.pageNumber = model.pageNumber;
                this.pageSize = model.pageSize;
                this.totalSize = model.totalSize;
            } 

            /**
             * <p>The list of usage details.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;model&quot;:&quot;qwen-plus&quot;,&quot;usedAmount&quot;:210}]</p>
             */
            public Builder items(java.util.List<Items> items) {
                this.items = items;
                return this;
            }

            /**
             * <p>The current page number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageNumber(Integer pageNumber) {
                this.pageNumber = pageNumber;
                return this;
            }

            /**
             * <p>The current page size.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of entries.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder totalSize(Integer totalSize) {
                this.totalSize = totalSize;
                return this;
            }

            public Details build() {
                return new Details(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetGatewayQuotaRuleSubjectUsageResponseBody} extends {@link TeaModel}
     *
     * <p>GetGatewayQuotaRuleSubjectUsageResponseBody</p>
     */
    public static class Base extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("overage")
        private String overage;

        @com.aliyun.core.annotation.NameInMap("quota")
        private String quota;

        @com.aliyun.core.annotation.NameInMap("remaining")
        private String remaining;

        @com.aliyun.core.annotation.NameInMap("used")
        private String used;

        private Base(Builder builder) {
            this.overage = builder.overage;
            this.quota = builder.quota;
            this.remaining = builder.remaining;
            this.used = builder.used;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Base create() {
            return builder().build();
        }

        /**
         * @return overage
         */
        public String getOverage() {
            return this.overage;
        }

        /**
         * @return quota
         */
        public String getQuota() {
            return this.quota;
        }

        /**
         * @return remaining
         */
        public String getRemaining() {
            return this.remaining;
        }

        /**
         * @return used
         */
        public String getUsed() {
            return this.used;
        }

        public static final class Builder {
            private String overage; 
            private String quota; 
            private String remaining; 
            private String used; 

            private Builder() {
            } 

            private Builder(Base model) {
                this.overage = model.overage;
                this.quota = model.quota;
                this.remaining = model.remaining;
                this.used = model.used;
            } 

            /**
             * <p>The amount by which the base usage exceeds the base quota, in credits. The value is 0 if there is no overage.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder overage(String overage) {
                this.overage = overage;
                return this;
            }

            /**
             * <p>The base quota configured for the period rule, in credits, excluding the top-up package quota.</p>
             * 
             * <strong>example:</strong>
             * <p>50</p>
             */
            public Builder quota(String quota) {
                this.quota = quota;
                return this;
            }

            /**
             * <p>The remaining amount of the base quota, in credits. The value is 0 if the quota is exhausted or exceeded.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder remaining(String remaining) {
                this.remaining = remaining;
                return this;
            }

            /**
             * <p>The actual credit usage covered by the base quota in the current period, including the overage of the base quota.</p>
             * 
             * <strong>example:</strong>
             * <p>50</p>
             */
            public Builder used(String used) {
                this.used = used;
                return this;
            }

            public Base build() {
                return new Base(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetGatewayQuotaRuleSubjectUsageResponseBody} extends {@link TeaModel}
     *
     * <p>GetGatewayQuotaRuleSubjectUsageResponseBody</p>
     */
    public static class PackageBalance extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("configuredQuota")
        private String configuredQuota;

        @com.aliyun.core.annotation.NameInMap("overage")
        private String overage;

        @com.aliyun.core.annotation.NameInMap("quota")
        private String quota;

        @com.aliyun.core.annotation.NameInMap("remaining")
        private String remaining;

        @com.aliyun.core.annotation.NameInMap("startTime")
        private Long startTime;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("used")
        private String used;

        private PackageBalance(Builder builder) {
            this.configuredQuota = builder.configuredQuota;
            this.overage = builder.overage;
            this.quota = builder.quota;
            this.remaining = builder.remaining;
            this.startTime = builder.startTime;
            this.status = builder.status;
            this.used = builder.used;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PackageBalance create() {
            return builder().build();
        }

        /**
         * @return configuredQuota
         */
        public String getConfiguredQuota() {
            return this.configuredQuota;
        }

        /**
         * @return overage
         */
        public String getOverage() {
            return this.overage;
        }

        /**
         * @return quota
         */
        public String getQuota() {
            return this.quota;
        }

        /**
         * @return remaining
         */
        public String getRemaining() {
            return this.remaining;
        }

        /**
         * @return startTime
         */
        public Long getStartTime() {
            return this.startTime;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return used
         */
        public String getUsed() {
            return this.used;
        }

        public static final class Builder {
            private String configuredQuota; 
            private String overage; 
            private String quota; 
            private String remaining; 
            private Long startTime; 
            private String status; 
            private String used; 

            private Builder() {
            } 

            private Builder(PackageBalance model) {
                this.configuredQuota = model.configuredQuota;
                this.overage = model.overage;
                this.quota = model.quota;
                this.remaining = model.remaining;
                this.startTime = model.startTime;
                this.status = model.status;
                this.used = model.used;
            } 

            /**
             * <p>The cumulative configured quota of the top-up package that has been accepted, which may include top-ups that have not yet been confirmed and delivered.</p>
             * 
             * <strong>example:</strong>
             * <p>70</p>
             */
            public Builder configuredQuota(String configuredQuota) {
                this.configuredQuota = configuredQuota;
                return this;
            }

            /**
             * <p>The amount by which the top-up package usage exceeds the confirmed quota, in credits. The value is 0 if there is no overage.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder overage(String overage) {
                this.overage = overage;
                return this;
            }

            /**
             * <p>The confirmed and delivered quota of the top-up package, in credits. When a renewal top-up is pending confirmation, the previously confirmed quota is still displayed. This field may not be returned if the initial top-up or reset has not been confirmed.</p>
             * 
             * <strong>example:</strong>
             * <p>50</p>
             */
            public Builder quota(String quota) {
                this.quota = quota;
                return this;
            }

            /**
             * <p>The remaining quota of the top-up package, in credits. The value is 0 if the quota is exhausted or exceeded.</p>
             * 
             * <strong>example:</strong>
             * <p>11.6</p>
             */
            public Builder remaining(String remaining) {
                this.remaining = remaining;
                return this;
            }

            /**
             * <p>The start time of the top-up package. It is a UNIX timestamp in seconds. It is recorded during the initial top-up, remains unchanged during renewal top-ups, and is updated to the reset time when the period is reset and switched.</p>
             * 
             * <strong>example:</strong>
             * <p>1797314400</p>
             */
            public Builder startTime(Long startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The delivery status of the top-up package configuration. Pending indicates to be delivered, Unknown indicates the result is to be verified, and Effective indicates confirmed and delivered.</p>
             * 
             * <strong>example:</strong>
             * <p>Pending</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The actual credit usage covered by the top-up package in the current period, including the amount that exceeds the top-up package quota.</p>
             * 
             * <strong>example:</strong>
             * <p>38.4</p>
             */
            public Builder used(String used) {
                this.used = used;
                return this;
            }

            public PackageBalance build() {
                return new PackageBalance(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetGatewayQuotaRuleSubjectUsageResponseBody} extends {@link TeaModel}
     *
     * <p>GetGatewayQuotaRuleSubjectUsageResponseBody</p>
     */
    public static class PeriodCredit extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("available")
        private String available;

        @com.aliyun.core.annotation.NameInMap("base")
        private Base base;

        @com.aliyun.core.annotation.NameInMap("canRecharge")
        private Boolean canRecharge;

        @com.aliyun.core.annotation.NameInMap("packageBalance")
        private PackageBalance packageBalance;

        @com.aliyun.core.annotation.NameInMap("pendingRecharge")
        private Boolean pendingRecharge;

        @com.aliyun.core.annotation.NameInMap("periodType")
        private String periodType;

        @com.aliyun.core.annotation.NameInMap("rechargeContext")
        private String rechargeContext;

        @com.aliyun.core.annotation.NameInMap("timezone")
        private String timezone;

        @com.aliyun.core.annotation.NameInMap("totalUsed")
        private String totalUsed;

        @com.aliyun.core.annotation.NameInMap("usageStatus")
        private String usageStatus;

        @com.aliyun.core.annotation.NameInMap("windowAlignment")
        private String windowAlignment;

        @com.aliyun.core.annotation.NameInMap("windowEnd")
        private Long windowEnd;

        @com.aliyun.core.annotation.NameInMap("windowStart")
        private Long windowStart;

        private PeriodCredit(Builder builder) {
            this.available = builder.available;
            this.base = builder.base;
            this.canRecharge = builder.canRecharge;
            this.packageBalance = builder.packageBalance;
            this.pendingRecharge = builder.pendingRecharge;
            this.periodType = builder.periodType;
            this.rechargeContext = builder.rechargeContext;
            this.timezone = builder.timezone;
            this.totalUsed = builder.totalUsed;
            this.usageStatus = builder.usageStatus;
            this.windowAlignment = builder.windowAlignment;
            this.windowEnd = builder.windowEnd;
            this.windowStart = builder.windowStart;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PeriodCredit create() {
            return builder().build();
        }

        /**
         * @return available
         */
        public String getAvailable() {
            return this.available;
        }

        /**
         * @return base
         */
        public Base getBase() {
            return this.base;
        }

        /**
         * @return canRecharge
         */
        public Boolean getCanRecharge() {
            return this.canRecharge;
        }

        /**
         * @return packageBalance
         */
        public PackageBalance getPackageBalance() {
            return this.packageBalance;
        }

        /**
         * @return pendingRecharge
         */
        public Boolean getPendingRecharge() {
            return this.pendingRecharge;
        }

        /**
         * @return periodType
         */
        public String getPeriodType() {
            return this.periodType;
        }

        /**
         * @return rechargeContext
         */
        public String getRechargeContext() {
            return this.rechargeContext;
        }

        /**
         * @return timezone
         */
        public String getTimezone() {
            return this.timezone;
        }

        /**
         * @return totalUsed
         */
        public String getTotalUsed() {
            return this.totalUsed;
        }

        /**
         * @return usageStatus
         */
        public String getUsageStatus() {
            return this.usageStatus;
        }

        /**
         * @return windowAlignment
         */
        public String getWindowAlignment() {
            return this.windowAlignment;
        }

        /**
         * @return windowEnd
         */
        public Long getWindowEnd() {
            return this.windowEnd;
        }

        /**
         * @return windowStart
         */
        public Long getWindowStart() {
            return this.windowStart;
        }

        public static final class Builder {
            private String available; 
            private Base base; 
            private Boolean canRecharge; 
            private PackageBalance packageBalance; 
            private Boolean pendingRecharge; 
            private String periodType; 
            private String rechargeContext; 
            private String timezone; 
            private String totalUsed; 
            private String usageStatus; 
            private String windowAlignment; 
            private Long windowEnd; 
            private Long windowStart; 

            private Builder() {
            } 

            private Builder(PeriodCredit model) {
                this.available = model.available;
                this.base = model.base;
                this.canRecharge = model.canRecharge;
                this.packageBalance = model.packageBalance;
                this.pendingRecharge = model.pendingRecharge;
                this.periodType = model.periodType;
                this.rechargeContext = model.rechargeContext;
                this.timezone = model.timezone;
                this.totalUsed = model.totalUsed;
                this.usageStatus = model.usageStatus;
                this.windowAlignment = model.windowAlignment;
                this.windowEnd = model.windowEnd;
                this.windowStart = model.windowStart;
            } 

            /**
             * <p>The sum of the remaining base quota and the remaining top-up package quota for this rule, in credits. This field is not returned when it cannot be confirmed. A missing value does not indicate 0.</p>
             * 
             * <strong>example:</strong>
             * <p>11.6</p>
             */
            public Builder available(String available) {
                this.available = available;
                return this;
            }

            /**
             * <p>The base quota and its usage for the current period, excluding the usage covered by the top-up package.</p>
             */
            public Builder base(Base base) {
                this.base = base;
                return this;
            }

            /**
             * <p>Indicates whether the current gateway and binding are eligible for a top-up.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder canRecharge(Boolean canRecharge) {
                this.canRecharge = canRecharge;
                return this;
            }

            /**
             * <p>The configuration and usage of the top-up package for the current period. This field is not returned when there is no active package.</p>
             */
            public Builder packageBalance(PackageBalance packageBalance) {
                this.packageBalance = packageBalance;
                return this;
            }

            /**
             * <p>Indicates whether the current top-up package has an accepted but unconfirmed top-up operation.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder pendingRecharge(Boolean pendingRecharge) {
                this.pendingRecharge = pendingRecharge;
                return this;
            }

            /**
             * <p>The period type. Valid values: day, week, and month.</p>
             * 
             * <strong>example:</strong>
             * <p>day</p>
             */
            public Builder periodType(String periodType) {
                this.periodType = periodType;
                return this;
            }

            /**
             * <p>The verification value that identifies the current binding and metering period. Pass this value as is in the top-up request to lock the top-up target.</p>
             * 
             * <strong>example:</strong>
             * <p>opaque-window-context</p>
             */
            public Builder rechargeContext(String rechargeContext) {
                this.rechargeContext = rechargeContext;
                return this;
            }

            /**
             * <p>The time zone used by the rule.</p>
             * 
             * <strong>example:</strong>
             * <p>UTC+8</p>
             */
            public Builder timezone(String timezone) {
                this.timezone = timezone;
                return this;
            }

            /**
             * <p>The total amount of credits actually consumed in the current period, including the usage covered by the base quota and the top-up package, as well as the overage.</p>
             * 
             * <strong>example:</strong>
             * <p>88.4</p>
             */
            public Builder totalUsed(String totalUsed) {
                this.totalUsed = totalUsed;
                return this;
            }

            /**
             * <p>The usage status. If the usage data is abnormal, such as a format error, Invalid is returned. In this case, available is not returned, and canRecharge is false. This field is not returned when the usage is normal.</p>
             * 
             * <strong>example:</strong>
             * <p>Invalid</p>
             */
            public Builder usageStatus(String usageStatus) {
                this.usageStatus = usageStatus;
                return this;
            }

            /**
             * <p>The window alignment method. Valid values: calendar (natural period), epoch (custom period).</p>
             * 
             * <strong>example:</strong>
             * <p>calendar</p>
             */
            public Builder windowAlignment(String windowAlignment) {
                this.windowAlignment = windowAlignment;
                return this;
            }

            /**
             * <p>The end time of the metering period. It is a UNIX timestamp in seconds. The top-up package expires at this time.</p>
             * 
             * <strong>example:</strong>
             * <p>1797350400</p>
             */
            public Builder windowEnd(Long windowEnd) {
                this.windowEnd = windowEnd;
                return this;
            }

            /**
             * <p>The start time of the metering period. It is a UNIX timestamp in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1797264000</p>
             */
            public Builder windowStart(Long windowStart) {
                this.windowStart = windowStart;
                return this;
            }

            public PeriodCredit build() {
                return new PeriodCredit(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetGatewayQuotaRuleSubjectUsageResponseBody} extends {@link TeaModel}
     *
     * <p>GetGatewayQuotaRuleSubjectUsageResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cachedAmount")
        private Long cachedAmount;

        @com.aliyun.core.annotation.NameInMap("cachedAmountDecimal")
        private Double cachedAmountDecimal;

        @com.aliyun.core.annotation.NameInMap("details")
        private Details details;

        @com.aliyun.core.annotation.NameInMap("inputAmount")
        private Long inputAmount;

        @com.aliyun.core.annotation.NameInMap("inputAmountDecimal")
        private Double inputAmountDecimal;

        @com.aliyun.core.annotation.NameInMap("outputAmount")
        private Long outputAmount;

        @com.aliyun.core.annotation.NameInMap("outputAmountDecimal")
        private Double outputAmountDecimal;

        @com.aliyun.core.annotation.NameInMap("overLimit")
        private Boolean overLimit;

        @com.aliyun.core.annotation.NameInMap("periodCredit")
        private PeriodCredit periodCredit;

        @com.aliyun.core.annotation.NameInMap("quotaDimension")
        private String quotaDimension;

        @com.aliyun.core.annotation.NameInMap("subjectType")
        private String subjectType;

        @com.aliyun.core.annotation.NameInMap("totalQuota")
        private Long totalQuota;

        @com.aliyun.core.annotation.NameInMap("usedAmount")
        private Long usedAmount;

        @com.aliyun.core.annotation.NameInMap("usedAmountDecimal")
        private Double usedAmountDecimal;

        private Data(Builder builder) {
            this.cachedAmount = builder.cachedAmount;
            this.cachedAmountDecimal = builder.cachedAmountDecimal;
            this.details = builder.details;
            this.inputAmount = builder.inputAmount;
            this.inputAmountDecimal = builder.inputAmountDecimal;
            this.outputAmount = builder.outputAmount;
            this.outputAmountDecimal = builder.outputAmountDecimal;
            this.overLimit = builder.overLimit;
            this.periodCredit = builder.periodCredit;
            this.quotaDimension = builder.quotaDimension;
            this.subjectType = builder.subjectType;
            this.totalQuota = builder.totalQuota;
            this.usedAmount = builder.usedAmount;
            this.usedAmountDecimal = builder.usedAmountDecimal;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return cachedAmount
         */
        public Long getCachedAmount() {
            return this.cachedAmount;
        }

        /**
         * @return cachedAmountDecimal
         */
        public Double getCachedAmountDecimal() {
            return this.cachedAmountDecimal;
        }

        /**
         * @return details
         */
        public Details getDetails() {
            return this.details;
        }

        /**
         * @return inputAmount
         */
        public Long getInputAmount() {
            return this.inputAmount;
        }

        /**
         * @return inputAmountDecimal
         */
        public Double getInputAmountDecimal() {
            return this.inputAmountDecimal;
        }

        /**
         * @return outputAmount
         */
        public Long getOutputAmount() {
            return this.outputAmount;
        }

        /**
         * @return outputAmountDecimal
         */
        public Double getOutputAmountDecimal() {
            return this.outputAmountDecimal;
        }

        /**
         * @return overLimit
         */
        public Boolean getOverLimit() {
            return this.overLimit;
        }

        /**
         * @return periodCredit
         */
        public PeriodCredit getPeriodCredit() {
            return this.periodCredit;
        }

        /**
         * @return quotaDimension
         */
        public String getQuotaDimension() {
            return this.quotaDimension;
        }

        /**
         * @return subjectType
         */
        public String getSubjectType() {
            return this.subjectType;
        }

        /**
         * @return totalQuota
         */
        public Long getTotalQuota() {
            return this.totalQuota;
        }

        /**
         * @return usedAmount
         */
        public Long getUsedAmount() {
            return this.usedAmount;
        }

        /**
         * @return usedAmountDecimal
         */
        public Double getUsedAmountDecimal() {
            return this.usedAmountDecimal;
        }

        public static final class Builder {
            private Long cachedAmount; 
            private Double cachedAmountDecimal; 
            private Details details; 
            private Long inputAmount; 
            private Double inputAmountDecimal; 
            private Long outputAmount; 
            private Double outputAmountDecimal; 
            private Boolean overLimit; 
            private PeriodCredit periodCredit; 
            private String quotaDimension; 
            private String subjectType; 
            private Long totalQuota; 
            private Long usedAmount; 
            private Double usedAmountDecimal; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.cachedAmount = model.cachedAmount;
                this.cachedAmountDecimal = model.cachedAmountDecimal;
                this.details = model.details;
                this.inputAmount = model.inputAmount;
                this.inputAmountDecimal = model.inputAmountDecimal;
                this.outputAmount = model.outputAmount;
                this.outputAmountDecimal = model.outputAmountDecimal;
                this.overLimit = model.overLimit;
                this.periodCredit = model.periodCredit;
                this.quotaDimension = model.quotaDimension;
                this.subjectType = model.subjectType;
                this.totalQuota = model.totalQuota;
                this.usedAmount = model.usedAmount;
                this.usedAmountDecimal = model.usedAmountDecimal;
            } 

            /**
             * <p>The total consumption of cached tokens.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder cachedAmount(Long cachedAmount) {
                this.cachedAmount = cachedAmount;
                return this;
            }

            /**
             * <p>The exact total consumption of cached tokens. Decimals are supported in credit scenarios.</p>
             * 
             * <strong>example:</strong>
             * <p>20.5</p>
             */
            public Builder cachedAmountDecimal(Double cachedAmountDecimal) {
                this.cachedAmountDecimal = cachedAmountDecimal;
                return this;
            }

            /**
             * <p>The pagination of usage details.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;totalSize&quot;:100}</p>
             */
            public Builder details(Details details) {
                this.details = details;
                return this;
            }

            /**
             * <p>The total consumption of input tokens.</p>
             * 
             * <strong>example:</strong>
             * <p>300</p>
             */
            public Builder inputAmount(Long inputAmount) {
                this.inputAmount = inputAmount;
                return this;
            }

            /**
             * <p>The exact total consumption of input tokens. Decimals are supported in credit scenarios.</p>
             * 
             * <strong>example:</strong>
             * <p>300.5</p>
             */
            public Builder inputAmountDecimal(Double inputAmountDecimal) {
                this.inputAmountDecimal = inputAmountDecimal;
                return this;
            }

            /**
             * <p>The total consumption of output tokens.</p>
             * 
             * <strong>example:</strong>
             * <p>180</p>
             */
            public Builder outputAmount(Long outputAmount) {
                this.outputAmount = outputAmount;
                return this;
            }

            /**
             * <p>The exact total consumption of output tokens. Decimals are supported in credit scenarios.</p>
             * 
             * <strong>example:</strong>
             * <p>180.5</p>
             */
            public Builder outputAmountDecimal(Double outputAmountDecimal) {
                this.outputAmountDecimal = outputAmountDecimal;
                return this;
            }

            /**
             * <p>Indicates whether the limit is exceeded.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder overLimit(Boolean overLimit) {
                this.overLimit = overLimit;
                return this;
            }

            /**
             * <p>The current bound period credit usage and one-time top-up conditions. This field is not returned for token rules.</p>
             */
            public Builder periodCredit(PeriodCredit periodCredit) {
                this.periodCredit = periodCredit;
                return this;
            }

            /**
             * <p>The quota dimension. Valid values: token, credit.</p>
             * 
             * <strong>example:</strong>
             * <p>token</p>
             */
            public Builder quotaDimension(String quotaDimension) {
                this.quotaDimension = quotaDimension;
                return this;
            }

            /**
             * <p>The subject type. Valid values: consumer, consumer_group.</p>
             * 
             * <strong>example:</strong>
             * <p>consumer_group</p>
             */
            public Builder subjectType(String subjectType) {
                this.subjectType = subjectType;
                return this;
            }

            /**
             * <p>The total quota of the subject.</p>
             * 
             * <strong>example:</strong>
             * <p>1000</p>
             */
            public Builder totalQuota(Long totalQuota) {
                this.totalQuota = totalQuota;
                return this;
            }

            /**
             * <p>The total used quota of the subject.</p>
             * 
             * <strong>example:</strong>
             * <p>500</p>
             */
            public Builder usedAmount(Long usedAmount) {
                this.usedAmount = usedAmount;
                return this;
            }

            /**
             * <p>The exact total used quota of the subject. Decimals are supported in credit scenarios.</p>
             * 
             * <strong>example:</strong>
             * <p>500.5</p>
             */
            public Builder usedAmountDecimal(Double usedAmountDecimal) {
                this.usedAmountDecimal = usedAmountDecimal;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
