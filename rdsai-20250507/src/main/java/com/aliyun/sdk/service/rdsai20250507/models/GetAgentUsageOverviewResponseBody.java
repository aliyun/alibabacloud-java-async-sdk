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
 * {@link GetAgentUsageOverviewResponseBody} extends {@link TeaModel}
 *
 * <p>GetAgentUsageOverviewResponseBody</p>
 */
public class GetAgentUsageOverviewResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetAgentUsageOverviewResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAgentUsageOverviewResponseBody create() {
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

        private Builder(GetAgentUsageOverviewResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The total settled Credit usage and daily trends for the specified month. Credit values are returned as strings with one decimal place.</p>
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

        public GetAgentUsageOverviewResponseBody build() {
            return new GetAgentUsageOverviewResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetAgentUsageOverviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetAgentUsageOverviewResponseBody</p>
     */
    public static class Series extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Credits")
        private String credits;

        @com.aliyun.core.annotation.NameInMap("Day")
        private String day;

        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        private Series(Builder builder) {
            this.credits = builder.credits;
            this.day = builder.day;
            this.key = builder.key;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Series create() {
            return builder().build();
        }

        /**
         * @return credits
         */
        public String getCredits() {
            return this.credits;
        }

        /**
         * @return day
         */
        public String getDay() {
            return this.day;
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        public static final class Builder {
            private String credits; 
            private String day; 
            private String key; 

            private Builder() {
            } 

            private Builder(Series model) {
                this.credits = model.credits;
                this.day = model.day;
                this.key = model.key;
            } 

            /**
             * <p>The settled usage for the grouping item on the specified day, measured in Credits.</p>
             * 
             * <strong>example:</strong>
             * <p>48.5</p>
             */
            public Builder credits(String credits) {
                this.credits = credits;
                return this;
            }

            /**
             * <p>The date to which the usage belongs in YYYY-MM-DD format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-02</p>
             */
            public Builder day(String day) {
                this.day = day;
                return this;
            }

            /**
             * <p>The grouping item. The value is determined by GroupBy. For example, when grouped by source, chat indicates a regular conversation.</p>
             * 
             * <strong>example:</strong>
             * <p>chat</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            public Series build() {
                return new Series(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAgentUsageOverviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetAgentUsageOverviewResponseBody</p>
     */
    public static class Totals extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Free")
        private String free;

        @com.aliyun.core.annotation.NameInMap("Included")
        private String included;

        @com.aliyun.core.annotation.NameInMap("Postpay")
        private String postpay;

        private Totals(Builder builder) {
            this.free = builder.free;
            this.included = builder.included;
            this.postpay = builder.postpay;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Totals create() {
            return builder().build();
        }

        /**
         * @return free
         */
        public String getFree() {
            return this.free;
        }

        /**
         * @return included
         */
        public String getIncluded() {
            return this.included;
        }

        /**
         * @return postpay
         */
        public String getPostpay() {
            return this.postpay;
        }

        public static final class Builder {
            private String free; 
            private String included; 
            private String postpay; 

            private Builder() {
            } 

            private Builder(Totals model) {
                this.free = model.free;
                this.included = model.included;
                this.postpay = model.postpay;
            } 

            /**
             * <p>The free quota deducted for the specified month, measured in Credits.</p>
             * 
             * <strong>example:</strong>
             * <p>162.4</p>
             */
            public Builder free(String free) {
                this.free = free;
                return this;
            }

            /**
             * <p>The settled plan-included usage for the specified month, measured in Credits.</p>
             * 
             * <strong>example:</strong>
             * <p>0.0</p>
             */
            public Builder included(String included) {
                this.included = included;
                return this;
            }

            /**
             * <p>The settled pay-as-you-go usage for the specified month, measured in Credits.</p>
             * 
             * <strong>example:</strong>
             * <p>86.4</p>
             */
            public Builder postpay(String postpay) {
                this.postpay = postpay;
                return this;
            }

            public Totals build() {
                return new Totals(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAgentUsageOverviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetAgentUsageOverviewResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("GroupBy")
        private String groupBy;

        @com.aliyun.core.annotation.NameInMap("Month")
        private String month;

        @com.aliyun.core.annotation.NameInMap("Series")
        private java.util.List<Series> series;

        @com.aliyun.core.annotation.NameInMap("TotalCredits")
        private String totalCredits;

        @com.aliyun.core.annotation.NameInMap("Totals")
        private Totals totals;

        private Data(Builder builder) {
            this.groupBy = builder.groupBy;
            this.month = builder.month;
            this.series = builder.series;
            this.totalCredits = builder.totalCredits;
            this.totals = builder.totals;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return groupBy
         */
        public String getGroupBy() {
            return this.groupBy;
        }

        /**
         * @return month
         */
        public String getMonth() {
            return this.month;
        }

        /**
         * @return series
         */
        public java.util.List<Series> getSeries() {
            return this.series;
        }

        /**
         * @return totalCredits
         */
        public String getTotalCredits() {
            return this.totalCredits;
        }

        /**
         * @return totals
         */
        public Totals getTotals() {
            return this.totals;
        }

        public static final class Builder {
            private String groupBy; 
            private String month; 
            private java.util.List<Series> series; 
            private String totalCredits; 
            private Totals totals; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.groupBy = model.groupBy;
                this.month = model.month;
                this.series = model.series;
                this.totalCredits = model.totalCredits;
                this.totals = model.totals;
            } 

            /**
             * <p>The grouping dimension for usage trends. Valid values: source (source), model (model), or usage_type (usage type).</p>
             * 
             * <strong>example:</strong>
             * <p>source</p>
             */
            public Builder groupBy(String groupBy) {
                this.groupBy = groupBy;
                return this;
            }

            /**
             * <p>The month to which the usage belongs in YYYY-MM format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12</p>
             */
            public Builder month(String month) {
                this.month = month;
                return this;
            }

            /**
             * <p>The usage records grouped by day and the specified dimension.</p>
             */
            public Builder series(java.util.List<Series> series) {
                this.series = series;
                return this;
            }

            /**
             * <p>The sum of free, pay-as-you-go, and plan-included usage for the specified month, measured in Credits.</p>
             * 
             * <strong>example:</strong>
             * <p>248.8</p>
             */
            public Builder totalCredits(String totalCredits) {
                this.totalCredits = totalCredits;
                return this;
            }

            /**
             * <p>The Credits aggregated by usage type for the specified month.</p>
             */
            public Builder totals(Totals totals) {
                this.totals = totals;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
