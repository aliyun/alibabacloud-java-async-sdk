// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.airticketopen20230117.models;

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
 * {@link ValidatePriceResponseBody} extends {@link TeaModel}
 *
 * <p>ValidatePriceResponseBody</p>
 */
public class ValidatePriceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("ErrorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("ErrorMsg")
    private String errorMsg;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TracerId")
    private String tracerId;

    private ValidatePriceResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.tracerId = builder.tracerId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ValidatePriceResponseBody create() {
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
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMsg
     */
    public String getErrorMsg() {
        return this.errorMsg;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return tracerId
     */
    public String getTracerId() {
        return this.tracerId;
    }

    public static final class Builder {
        private Data data; 
        private String errorCode; 
        private String errorMsg; 
        private String requestId; 
        private Boolean success; 
        private String tracerId; 

        private Builder() {
        } 

        private Builder(ValidatePriceResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.requestId = model.requestId;
            this.success = model.success;
            this.tracerId = model.tracerId;
        } 

        /**
         * <p>The business data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>CreateOrderFailed</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>Failed to create the order</p>
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * <p>The unique identifier of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>260E4F99-983D-1919-834C-5C42E98E5B2B</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request was successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>traceId</p>
         * 
         * <strong>example:</strong>
         * <p>traceId</p>
         */
        public Builder tracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }

        public ValidatePriceResponseBody build() {
            return new ValidatePriceResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ValidatePriceResponseBody} extends {@link TeaModel}
     *
     * <p>ValidatePriceResponseBody</p>
     */
    public static class Penalties extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Currency")
        private String currency;

        @com.aliyun.core.annotation.NameInMap("End")
        private Long end;

        @com.aliyun.core.annotation.NameInMap("PenaltyType")
        private String penaltyType;

        @com.aliyun.core.annotation.NameInMap("PenaltyValue")
        private String penaltyValue;

        @com.aliyun.core.annotation.NameInMap("Start")
        private Long start;

        @com.aliyun.core.annotation.NameInMap("TracerId")
        private String tracerId;

        private Penalties(Builder builder) {
            this.currency = builder.currency;
            this.end = builder.end;
            this.penaltyType = builder.penaltyType;
            this.penaltyValue = builder.penaltyValue;
            this.start = builder.start;
            this.tracerId = builder.tracerId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Penalties create() {
            return builder().build();
        }

        /**
         * @return currency
         */
        public String getCurrency() {
            return this.currency;
        }

        /**
         * @return end
         */
        public Long getEnd() {
            return this.end;
        }

        /**
         * @return penaltyType
         */
        public String getPenaltyType() {
            return this.penaltyType;
        }

        /**
         * @return penaltyValue
         */
        public String getPenaltyValue() {
            return this.penaltyValue;
        }

        /**
         * @return start
         */
        public Long getStart() {
            return this.start;
        }

        /**
         * @return tracerId
         */
        public String getTracerId() {
            return this.tracerId;
        }

        public static final class Builder {
            private String currency; 
            private Long end; 
            private String penaltyType; 
            private String penaltyValue; 
            private Long start; 
            private String tracerId; 

            private Builder() {
            } 

            private Builder(Penalties model) {
                this.currency = model.currency;
                this.end = model.end;
                this.penaltyType = model.penaltyType;
                this.penaltyValue = model.penaltyValue;
                this.start = model.start;
                this.tracerId = model.tracerId;
            } 

            /**
             * <p>The currency. This field has a value only when the penalty type is AMOUNT.</p>
             * 
             * <strong>example:</strong>
             * <p>USD</p>
             */
            public Builder currency(String currency) {
                this.currency = currency;
                return this;
            }

            /**
             * <p>The effective end time, expressed as a UTC millisecond timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1672617600000</p>
             */
            public Builder end(Long end) {
                this.end = end;
                return this;
            }

            /**
             * <p>The penalty type.</p>
             * 
             * <strong>example:</strong>
             * <p>PERCENTAGE</p>
             */
            public Builder penaltyType(String penaltyType) {
                this.penaltyType = penaltyType;
                return this;
            }

            /**
             * <p>The penalty value, expressed as a ratio, amount, or number of nights.</p>
             * 
             * <strong>example:</strong>
             * <p>50</p>
             */
            public Builder penaltyValue(String penaltyValue) {
                this.penaltyValue = penaltyValue;
                return this;
            }

            /**
             * <p>The effective start time, expressed as a UTC millisecond timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1672531200000</p>
             */
            public Builder start(Long start) {
                this.start = start;
                return this;
            }

            /**
             * <p>traceId</p>
             * 
             * <strong>example:</strong>
             * <p>traceId</p>
             */
            public Builder tracerId(String tracerId) {
                this.tracerId = tracerId;
                return this;
            }

            public Penalties build() {
                return new Penalties(this);
            } 

        } 

    }
    /**
     * 
     * {@link ValidatePriceResponseBody} extends {@link TeaModel}
     *
     * <p>ValidatePriceResponseBody</p>
     */
    public static class CancellationPolicies extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Penalties")
        private java.util.List<Penalties> penalties;

        @com.aliyun.core.annotation.NameInMap("PolicyType")
        private String policyType;

        @com.aliyun.core.annotation.NameInMap("TracerId")
        private String tracerId;

        private CancellationPolicies(Builder builder) {
            this.penalties = builder.penalties;
            this.policyType = builder.policyType;
            this.tracerId = builder.tracerId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CancellationPolicies create() {
            return builder().build();
        }

        /**
         * @return penalties
         */
        public java.util.List<Penalties> getPenalties() {
            return this.penalties;
        }

        /**
         * @return policyType
         */
        public String getPolicyType() {
            return this.policyType;
        }

        /**
         * @return tracerId
         */
        public String getTracerId() {
            return this.tracerId;
        }

        public static final class Builder {
            private java.util.List<Penalties> penalties; 
            private String policyType; 
            private String tracerId; 

            private Builder() {
            } 

            private Builder(CancellationPolicies model) {
                this.penalties = model.penalties;
                this.policyType = model.policyType;
                this.tracerId = model.tracerId;
            } 

            /**
             * <p>The list of cancellation penalty details.</p>
             */
            public Builder penalties(java.util.List<Penalties> penalties) {
                this.penalties = penalties;
                return this;
            }

            /**
             * <p>The cancellation policy type.</p>
             * 
             * <strong>example:</strong>
             * <p>FREE_CANCELLATION</p>
             */
            public Builder policyType(String policyType) {
                this.policyType = policyType;
                return this;
            }

            /**
             * <p>traceId</p>
             * 
             * <strong>example:</strong>
             * <p>traceId</p>
             */
            public Builder tracerId(String tracerId) {
                this.tracerId = tracerId;
                return this;
            }

            public CancellationPolicies build() {
                return new CancellationPolicies(this);
            } 

        } 

    }
    /**
     * 
     * {@link ValidatePriceResponseBody} extends {@link TeaModel}
     *
     * <p>ValidatePriceResponseBody</p>
     */
    public static class NightlyPrices extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Amount")
        private String amount;

        @com.aliyun.core.annotation.NameInMap("Date")
        private String date;

        @com.aliyun.core.annotation.NameInMap("TracerId")
        private String tracerId;

        private NightlyPrices(Builder builder) {
            this.amount = builder.amount;
            this.date = builder.date;
            this.tracerId = builder.tracerId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NightlyPrices create() {
            return builder().build();
        }

        /**
         * @return amount
         */
        public String getAmount() {
            return this.amount;
        }

        /**
         * @return date
         */
        public String getDate() {
            return this.date;
        }

        /**
         * @return tracerId
         */
        public String getTracerId() {
            return this.tracerId;
        }

        public static final class Builder {
            private String amount; 
            private String date; 
            private String tracerId; 

            private Builder() {
            } 

            private Builder(NightlyPrices model) {
                this.amount = model.amount;
                this.date = model.date;
                this.tracerId = model.tracerId;
            } 

            /**
             * <p>The amount, expressed in the smallest currency unit.</p>
             * 
             * <strong>example:</strong>
             * <p>5000</p>
             */
            public Builder amount(String amount) {
                this.amount = amount;
                return this;
            }

            /**
             * <p>The date in yyyy-MM-dd format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-07-01</p>
             */
            public Builder date(String date) {
                this.date = date;
                return this;
            }

            /**
             * <p>traceId</p>
             * 
             * <strong>example:</strong>
             * <p>traceId</p>
             */
            public Builder tracerId(String tracerId) {
                this.tracerId = tracerId;
                return this;
            }

            public NightlyPrices build() {
                return new NightlyPrices(this);
            } 

        } 

    }
    /**
     * 
     * {@link ValidatePriceResponseBody} extends {@link TeaModel}
     *
     * <p>ValidatePriceResponseBody</p>
     */
    public static class Pricing extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Currency")
        private String currency;

        @com.aliyun.core.annotation.NameInMap("NightlyPrices")
        private java.util.List<NightlyPrices> nightlyPrices;

        @com.aliyun.core.annotation.NameInMap("TotalAmount")
        private String totalAmount;

        @com.aliyun.core.annotation.NameInMap("TracerId")
        private String tracerId;

        private Pricing(Builder builder) {
            this.currency = builder.currency;
            this.nightlyPrices = builder.nightlyPrices;
            this.totalAmount = builder.totalAmount;
            this.tracerId = builder.tracerId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Pricing create() {
            return builder().build();
        }

        /**
         * @return currency
         */
        public String getCurrency() {
            return this.currency;
        }

        /**
         * @return nightlyPrices
         */
        public java.util.List<NightlyPrices> getNightlyPrices() {
            return this.nightlyPrices;
        }

        /**
         * @return totalAmount
         */
        public String getTotalAmount() {
            return this.totalAmount;
        }

        /**
         * @return tracerId
         */
        public String getTracerId() {
            return this.tracerId;
        }

        public static final class Builder {
            private String currency; 
            private java.util.List<NightlyPrices> nightlyPrices; 
            private String totalAmount; 
            private String tracerId; 

            private Builder() {
            } 

            private Builder(Pricing model) {
                this.currency = model.currency;
                this.nightlyPrices = model.nightlyPrices;
                this.totalAmount = model.totalAmount;
                this.tracerId = model.tracerId;
            } 

            /**
             * <p>The currency.</p>
             * 
             * <strong>example:</strong>
             * <p>USD</p>
             */
            public Builder currency(String currency) {
                this.currency = currency;
                return this;
            }

            /**
             * <p>The nightly price breakdown.</p>
             */
            public Builder nightlyPrices(java.util.List<NightlyPrices> nightlyPrices) {
                this.nightlyPrices = nightlyPrices;
                return this;
            }

            /**
             * <p>The total amount, expressed in the smallest currency unit.</p>
             * 
             * <strong>example:</strong>
             * <p>10000</p>
             */
            public Builder totalAmount(String totalAmount) {
                this.totalAmount = totalAmount;
                return this;
            }

            /**
             * <p>traceId</p>
             * 
             * <strong>example:</strong>
             * <p>traceId</p>
             */
            public Builder tracerId(String tracerId) {
                this.tracerId = tracerId;
                return this;
            }

            public Pricing build() {
                return new Pricing(this);
            } 

        } 

    }
    /**
     * 
     * {@link ValidatePriceResponseBody} extends {@link TeaModel}
     *
     * <p>ValidatePriceResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CancellationPolicies")
        private java.util.List<CancellationPolicies> cancellationPolicies;

        @com.aliyun.core.annotation.NameInMap("ItemOfferId")
        private String itemOfferId;

        @com.aliyun.core.annotation.NameInMap("Pricing")
        private Pricing pricing;

        @com.aliyun.core.annotation.NameInMap("TracerId")
        private String tracerId;

        private Data(Builder builder) {
            this.cancellationPolicies = builder.cancellationPolicies;
            this.itemOfferId = builder.itemOfferId;
            this.pricing = builder.pricing;
            this.tracerId = builder.tracerId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return cancellationPolicies
         */
        public java.util.List<CancellationPolicies> getCancellationPolicies() {
            return this.cancellationPolicies;
        }

        /**
         * @return itemOfferId
         */
        public String getItemOfferId() {
            return this.itemOfferId;
        }

        /**
         * @return pricing
         */
        public Pricing getPricing() {
            return this.pricing;
        }

        /**
         * @return tracerId
         */
        public String getTracerId() {
            return this.tracerId;
        }

        public static final class Builder {
            private java.util.List<CancellationPolicies> cancellationPolicies; 
            private String itemOfferId; 
            private Pricing pricing; 
            private String tracerId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.cancellationPolicies = model.cancellationPolicies;
                this.itemOfferId = model.itemOfferId;
                this.pricing = model.pricing;
                this.tracerId = model.tracerId;
            } 

            /**
             * <p>The cancellation policies.</p>
             */
            public Builder cancellationPolicies(java.util.List<CancellationPolicies> cancellationPolicies) {
                this.cancellationPolicies = cancellationPolicies;
                return this;
            }

            /**
             * <p>The price validation result ID, used for subsequent order creation.</p>
             * 
             * <strong>example:</strong>
             * <p>itemOffer_123</p>
             */
            public Builder itemOfferId(String itemOfferId) {
                this.itemOfferId = itemOfferId;
                return this;
            }

            /**
             * <p>The pricing information.</p>
             */
            public Builder pricing(Pricing pricing) {
                this.pricing = pricing;
                return this;
            }

            /**
             * <p>traceId</p>
             * 
             * <strong>example:</strong>
             * <p>traceId</p>
             */
            public Builder tracerId(String tracerId) {
                this.tracerId = tracerId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
