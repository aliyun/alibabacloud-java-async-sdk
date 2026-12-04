// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rdsai20250507.models;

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
 * {@link GetAgentUsageEntitlementResponseBody} extends {@link TeaModel}
 *
 * <p>GetAgentUsageEntitlementResponseBody</p>
 */
public class GetAgentUsageEntitlementResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetAgentUsageEntitlementResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAgentUsageEntitlementResponseBody create() {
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

        private Builder(GetAgentUsageEntitlementResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The current plan, free quota, and pay-as-you-go instances. If a subscription plan is active, the plan edition is returned. Otherwise, the free quota for the current month and available pay-as-you-go instances are returned. The credit value is returned as a string with one decimal place.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>20B57C06-AB61-4A87-9F43-D3AD4399319F</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetAgentUsageEntitlementResponseBody build() {
            return new GetAgentUsageEntitlementResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetAgentUsageEntitlementResponseBody} extends {@link TeaModel}
     *
     * <p>GetAgentUsageEntitlementResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DeductedCredits")
        private String deductedCredits;

        @com.aliyun.core.annotation.NameInMap("InstanceIds")
        private java.util.List<String> instanceIds;

        @com.aliyun.core.annotation.NameInMap("Period")
        private String period;

        @com.aliyun.core.annotation.NameInMap("Plan")
        private String plan;

        @com.aliyun.core.annotation.NameInMap("PostpayAvailable")
        private Boolean postpayAvailable;

        @com.aliyun.core.annotation.NameInMap("RemainingCredits")
        private String remainingCredits;

        @com.aliyun.core.annotation.NameInMap("ResetDate")
        private String resetDate;

        @com.aliyun.core.annotation.NameInMap("Timezone")
        private String timezone;

        @com.aliyun.core.annotation.NameInMap("TotalCredits")
        private String totalCredits;

        private Data(Builder builder) {
            this.deductedCredits = builder.deductedCredits;
            this.instanceIds = builder.instanceIds;
            this.period = builder.period;
            this.plan = builder.plan;
            this.postpayAvailable = builder.postpayAvailable;
            this.remainingCredits = builder.remainingCredits;
            this.resetDate = builder.resetDate;
            this.timezone = builder.timezone;
            this.totalCredits = builder.totalCredits;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return deductedCredits
         */
        public String getDeductedCredits() {
            return this.deductedCredits;
        }

        /**
         * @return instanceIds
         */
        public java.util.List<String> getInstanceIds() {
            return this.instanceIds;
        }

        /**
         * @return period
         */
        public String getPeriod() {
            return this.period;
        }

        /**
         * @return plan
         */
        public String getPlan() {
            return this.plan;
        }

        /**
         * @return postpayAvailable
         */
        public Boolean getPostpayAvailable() {
            return this.postpayAvailable;
        }

        /**
         * @return remainingCredits
         */
        public String getRemainingCredits() {
            return this.remainingCredits;
        }

        /**
         * @return resetDate
         */
        public String getResetDate() {
            return this.resetDate;
        }

        /**
         * @return timezone
         */
        public String getTimezone() {
            return this.timezone;
        }

        /**
         * @return totalCredits
         */
        public String getTotalCredits() {
            return this.totalCredits;
        }

        public static final class Builder {
            private String deductedCredits; 
            private java.util.List<String> instanceIds; 
            private String period; 
            private String plan; 
            private Boolean postpayAvailable; 
            private String remainingCredits; 
            private String resetDate; 
            private String timezone; 
            private String totalCredits; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.deductedCredits = model.deductedCredits;
                this.instanceIds = model.instanceIds;
                this.period = model.period;
                this.plan = model.plan;
                this.postpayAvailable = model.postpayAvailable;
                this.remainingCredits = model.remainingCredits;
                this.resetDate = model.resetDate;
                this.timezone = model.timezone;
                this.totalCredits = model.totalCredits;
            } 

            /**
             * <p>The deducted free quota for the current month, in credits.</p>
             * 
             * <strong>example:</strong>
             * <p>162.4</p>
             */
            public Builder deductedCredits(String deductedCredits) {
                this.deductedCredits = deductedCredits;
                return this;
            }

            /**
             * <p>The list of available pay-as-you-go instance IDs.</p>
             */
            public Builder instanceIds(java.util.List<String> instanceIds) {
                this.instanceIds = instanceIds;
                return this;
            }

            /**
             * <p>The month to which the free quota belongs, in YYYY-MM format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12</p>
             */
            public Builder period(String period) {
                this.period = period;
                return this;
            }

            /**
             * <p>The edition of the currently active subscription plan. For example, PRO indicates the Professional Edition.</p>
             * 
             * <strong>example:</strong>
             * <p>PRO</p>
             */
            public Builder plan(String plan) {
                this.plan = plan;
                return this;
            }

            /**
             * <p>Indicates whether available pay-as-you-go instances exist.</p>
             */
            public Builder postpayAvailable(Boolean postpayAvailable) {
                this.postpayAvailable = postpayAvailable;
                return this;
            }

            /**
             * <p>The remaining available free quota for the current month, in credits.</p>
             * 
             * <strong>example:</strong>
             * <p>837.6</p>
             */
            public Builder remainingCredits(String remainingCredits) {
                this.remainingCredits = remainingCredits;
                return this;
            }

            /**
             * <p>The date when the free quota is next reset, in YYYY-MM-DD format, calculated based on the time zone specified by Timezone.</p>
             * 
             * <strong>example:</strong>
             * <p>2027-01-01</p>
             */
            public Builder resetDate(String resetDate) {
                this.resetDate = resetDate;
                return this;
            }

            /**
             * <p>The time zone used to calculate the free quota cycle.</p>
             * 
             * <strong>example:</strong>
             * <p>Asia/Shanghai</p>
             */
            public Builder timezone(String timezone) {
                this.timezone = timezone;
                return this;
            }

            /**
             * <p>The maximum free quota for the current month, in credits.</p>
             * 
             * <strong>example:</strong>
             * <p>1000.0</p>
             */
            public Builder totalCredits(String totalCredits) {
                this.totalCredits = totalCredits;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
