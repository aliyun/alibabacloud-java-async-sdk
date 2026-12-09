// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.bssopenapi20230930.models;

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
 * {@link ListConsumeSummaryRequest} extends {@link RequestModel}
 *
 * <p>ListConsumeSummaryRequest</p>
 */
public class ListConsumeSummaryRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CommonFilters")
    private java.util.List<CommonFilters> commonFilters;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DimensionType")
    private String dimensionType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EcIdAccountIds")
    private java.util.List<EcIdAccountIds> ecIdAccountIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Period")
    private Period period;

    private ListConsumeSummaryRequest(Builder builder) {
        super(builder);
        this.commonFilters = builder.commonFilters;
        this.dimensionType = builder.dimensionType;
        this.ecIdAccountIds = builder.ecIdAccountIds;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.period = builder.period;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListConsumeSummaryRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return commonFilters
     */
    public java.util.List<CommonFilters> getCommonFilters() {
        return this.commonFilters;
    }

    /**
     * @return dimensionType
     */
    public String getDimensionType() {
        return this.dimensionType;
    }

    /**
     * @return ecIdAccountIds
     */
    public java.util.List<EcIdAccountIds> getEcIdAccountIds() {
        return this.ecIdAccountIds;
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
     * @return period
     */
    public Period getPeriod() {
        return this.period;
    }

    public static final class Builder extends Request.Builder<ListConsumeSummaryRequest, Builder> {
        private java.util.List<CommonFilters> commonFilters; 
        private String dimensionType; 
        private java.util.List<EcIdAccountIds> ecIdAccountIds; 
        private Integer maxResults; 
        private String nextToken; 
        private Period period; 

        private Builder() {
            super();
        } 

        private Builder(ListConsumeSummaryRequest request) {
            super(request);
            this.commonFilters = request.commonFilters;
            this.dimensionType = request.dimensionType;
            this.ecIdAccountIds = request.ecIdAccountIds;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.period = request.period;
        } 

        /**
         * <p>The common filter conditions. Valid conditions for different fields take effect simultaneously. For supported fields and operations, see &quot;Common filtering&quot; in the supplementary description of request parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;FilterField&quot;:&quot;ProductCode&quot;,&quot;Operation&quot;:&quot;IN&quot;,&quot;Values&quot;:[&quot;ecs&quot;]}]</p>
         */
        public Builder commonFilters(java.util.List<CommonFilters> commonFilters) {
            String commonFiltersShrink = shrink(commonFilters, "CommonFilters", "json");
            this.putQueryParameter("CommonFilters", commonFiltersShrink);
            this.commonFilters = commonFilters;
            return this;
        }

        /**
         * <p>The aggregation dimension. Valid values:</p>
         * <ul>
         * <li><code>BILLING_ITEM</code>: Aggregates data by billing item. This is the default value.</li>
         * <li><code>RESOURCE</code>: Aggregates data by resource.</li>
         * <li><code>PRODUCT</code>: Aggregates data by product.</li>
         * <li><code>ACCOUNT</code>: Aggregates data by account.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>BILLING_ITEM</p>
         */
        public Builder dimensionType(String dimensionType) {
            this.putQueryParameter("DimensionType", dimensionType);
            this.dimensionType = dimensionType;
            return this;
        }

        /**
         * <p>The query scope for enterprises and accounts. If this parameter is not specified, the default billing scope of the current calling account is used. You can specify only one enterprise object in a single request, and the actual scope is limited by permissions.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;EcId&quot;:&quot;123456&quot;,&quot;AccountIds&quot;:[1234567890123456]}]</p>
         */
        public Builder ecIdAccountIds(java.util.List<EcIdAccountIds> ecIdAccountIds) {
            String ecIdAccountIdsShrink = shrink(ecIdAccountIds, "EcIdAccountIds", "json");
            this.putQueryParameter("EcIdAccountIds", ecIdAccountIdsShrink);
            this.ecIdAccountIds = ecIdAccountIds;
            return this;
        }

        /**
         * <p>The maximum number of records expected to be returned for a single query. We recommend that you explicitly pass a positive integer. Keep this value unchanged during pagination. The actual number of returned records may be less than this value.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("MaxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The token for the next page query. Do not specify this parameter for the first query. For subsequent queries, pass the value returned in the previous response.</p>
         * 
         * <strong>example:</strong>
         * <p>example-next-token</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The query time range, which specifies the time granularity, start time, and end time.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Granularity&quot;:&quot;DAILY&quot;,&quot;StartTime&quot;:&quot;2026-10-01&quot;,&quot;EndTime&quot;:&quot;2026-10-07&quot;}</p>
         */
        public Builder period(Period period) {
            String periodShrink = shrink(period, "Period", "json");
            this.putQueryParameter("Period", periodShrink);
            this.period = period;
            return this;
        }

        @Override
        public ListConsumeSummaryRequest build() {
            return new ListConsumeSummaryRequest(this);
        } 

    } 

    /**
     * 
     * {@link ListConsumeSummaryRequest} extends {@link TeaModel}
     *
     * <p>ListConsumeSummaryRequest</p>
     */
    public static class CommonFilters extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FilterField")
        private String filterField;

        @com.aliyun.core.annotation.NameInMap("Operation")
        private String operation;

        @com.aliyun.core.annotation.NameInMap("Values")
        private java.util.List<String> values;

        private CommonFilters(Builder builder) {
            this.filterField = builder.filterField;
            this.operation = builder.operation;
            this.values = builder.values;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CommonFilters create() {
            return builder().build();
        }

        /**
         * @return filterField
         */
        public String getFilterField() {
            return this.filterField;
        }

        /**
         * @return operation
         */
        public String getOperation() {
            return this.operation;
        }

        /**
         * @return values
         */
        public java.util.List<String> getValues() {
            return this.values;
        }

        public static final class Builder {
            private String filterField; 
            private String operation; 
            private java.util.List<String> values; 

            private Builder() {
            } 

            private Builder(CommonFilters model) {
                this.filterField = model.filterField;
                this.operation = model.operation;
                this.values = model.values;
            } 

            /**
             * <p>The name of the filter field. For supported fields and operations, see &quot;Common filtering&quot; in the supplementary description of request parameters.</p>
             * 
             * <strong>example:</strong>
             * <p>ProductCode</p>
             */
            public Builder filterField(String filterField) {
                this.filterField = filterField;
                return this;
            }

            /**
             * <p>The operator. Default value: <code>IN</code>. <code>IN</code> indicates inclusion or exact match, <code>NOT</code> indicates exclusion, and <code>PREFIX</code> indicates prefix match. For the specific support scope, see &quot;Common filtering&quot; in the supplementary description of request parameters.</p>
             * 
             * <strong>example:</strong>
             * <p>IN</p>
             */
            public Builder operation(String operation) {
                this.operation = operation;
                return this;
            }

            /**
             * <p>The filter values. String arrays are always used, even for single values, Boolean values, and account IDs.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;ecs&quot;]</p>
             */
            public Builder values(java.util.List<String> values) {
                this.values = values;
                return this;
            }

            public CommonFilters build() {
                return new CommonFilters(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListConsumeSummaryRequest} extends {@link TeaModel}
     *
     * <p>ListConsumeSummaryRequest</p>
     */
    public static class EcIdAccountIds extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccountIds")
        private java.util.List<Long> accountIds;

        @com.aliyun.core.annotation.NameInMap("EcId")
        private String ecId;

        private EcIdAccountIds(Builder builder) {
            this.accountIds = builder.accountIds;
            this.ecId = builder.ecId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EcIdAccountIds create() {
            return builder().build();
        }

        /**
         * @return accountIds
         */
        public java.util.List<Long> getAccountIds() {
            return this.accountIds;
        }

        /**
         * @return ecId
         */
        public String getEcId() {
            return this.ecId;
        }

        public static final class Builder {
            private java.util.List<Long> accountIds; 
            private String ecId; 

            private Builder() {
            } 

            private Builder(EcIdAccountIds model) {
                this.accountIds = model.accountIds;
                this.ecId = model.ecId;
            } 

            /**
             * <p>The list of account IDs to query. This parameter is required when an enterprise object is passed. If the entire EcIdAccountIds parameter is omitted, the data of the current calling account is queried by default.</p>
             * 
             * <strong>example:</strong>
             * <p>[1234567890123456]</p>
             */
            public Builder accountIds(java.util.List<Long> accountIds) {
                this.accountIds = accountIds;
                return this;
            }

            /**
             * <p>The ID of the enterprise entity.</p>
             * 
             * <strong>example:</strong>
             * <p>123456</p>
             */
            public Builder ecId(String ecId) {
                this.ecId = ecId;
                return this;
            }

            public EcIdAccountIds build() {
                return new EcIdAccountIds(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListConsumeSummaryRequest} extends {@link TeaModel}
     *
     * <p>ListConsumeSummaryRequest</p>
     */
    public static class Period extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EndTime")
        private String endTime;

        @com.aliyun.core.annotation.NameInMap("Granularity")
        private String granularity;

        @com.aliyun.core.annotation.NameInMap("StartTime")
        private String startTime;

        private Period(Builder builder) {
            this.endTime = builder.endTime;
            this.granularity = builder.granularity;
            this.startTime = builder.startTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Period create() {
            return builder().build();
        }

        /**
         * @return endTime
         */
        public String getEndTime() {
            return this.endTime;
        }

        /**
         * @return granularity
         */
        public String getGranularity() {
            return this.granularity;
        }

        /**
         * @return startTime
         */
        public String getStartTime() {
            return this.startTime;
        }

        public static final class Builder {
            private String endTime; 
            private String granularity; 
            private String startTime; 

            private Builder() {
            } 

            private Builder(Period model) {
                this.endTime = model.endTime;
                this.granularity = model.granularity;
                this.startTime = model.startTime;
            } 

            /**
             * <p>The end time. For monthly queries, only one month is supported at a time. The value must be the same as the start month and formatted as <code>yyyy-MM</code>. For daily queries, this parameter is required and formatted as <code>yyyy-MM-dd</code>. The end date cannot be earlier than the start date, and both dates must be in the same month.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-10-07</p>
             */
            public Builder endTime(String endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The time granularity. Valid values:</p>
             * <ul>
             * <li><code>MONTHLY</code>: Aggregates data by month.</li>
             * <li><code>DAILY</code>: Aggregates data by day.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>DAILY</p>
             */
            public Builder granularity(String granularity) {
                this.granularity = granularity;
                return this;
            }

            /**
             * <p>The start time. The format is <code>yyyy-MM</code> for monthly queries and <code>yyyy-MM-dd</code> for daily queries.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-10-01</p>
             */
            public Builder startTime(String startTime) {
                this.startTime = startTime;
                return this;
            }

            public Period build() {
                return new Period(this);
            } 

        } 

    }
}
