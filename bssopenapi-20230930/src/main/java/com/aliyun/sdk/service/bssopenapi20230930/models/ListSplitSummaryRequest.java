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
 * {@link ListSplitSummaryRequest} extends {@link RequestModel}
 *
 * <p>ListSplitSummaryRequest</p>
 */
public class ListSplitSummaryRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CommonFilters")
    private java.util.List<CommonFilters> commonFilters;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CostCategoriesFilters")
    private java.util.List<CostCategoriesFilters> costCategoriesFilters;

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

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TagFilters")
    private java.util.List<TagFilters> tagFilters;

    private ListSplitSummaryRequest(Builder builder) {
        super(builder);
        this.commonFilters = builder.commonFilters;
        this.costCategoriesFilters = builder.costCategoriesFilters;
        this.ecIdAccountIds = builder.ecIdAccountIds;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.period = builder.period;
        this.tagFilters = builder.tagFilters;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListSplitSummaryRequest create() {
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
     * @return costCategoriesFilters
     */
    public java.util.List<CostCategoriesFilters> getCostCategoriesFilters() {
        return this.costCategoriesFilters;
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

    /**
     * @return tagFilters
     */
    public java.util.List<TagFilters> getTagFilters() {
        return this.tagFilters;
    }

    public static final class Builder extends Request.Builder<ListSplitSummaryRequest, Builder> {
        private java.util.List<CommonFilters> commonFilters; 
        private java.util.List<CostCategoriesFilters> costCategoriesFilters; 
        private java.util.List<EcIdAccountIds> ecIdAccountIds; 
        private Integer maxResults; 
        private String nextToken; 
        private Period period; 
        private java.util.List<TagFilters> tagFilters; 

        private Builder() {
            super();
        } 

        private Builder(ListSplitSummaryRequest request) {
            super(request);
            this.commonFilters = request.commonFilters;
            this.costCategoriesFilters = request.costCategoriesFilters;
            this.ecIdAccountIds = request.ecIdAccountIds;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.period = request.period;
            this.tagFilters = request.tagFilters;
        } 

        /**
         * <p>The common filter conditions. Supports filtering by product, commodity, region, billing item, fee type, resource, account, financial unit, resource group, and split item. Different fields are combined by using the AND operator. Pass only one object for the same field. For more information, see the supplementary description of request parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;FilterField&quot;:&quot;SplitItemId&quot;,&quot;Operation&quot;:&quot;IN&quot;,&quot;Values&quot;:[&quot;example-bucket&quot;]}]</p>
         */
        public Builder commonFilters(java.util.List<CommonFilters> commonFilters) {
            String commonFiltersShrink = shrink(commonFilters, "CommonFilters", "json");
            this.putQueryParameter("CommonFilters", commonFiltersShrink);
            this.commonFilters = commonFilters;
            return this;
        }

        /**
         * <p>The cost category filter conditions. Different objects in the list and multiple values of the same cost category are matched by using the OR operator. The cost category filters are combined with the tag filters and CommonFilters by using the AND operator.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;CostCategoriesKey&quot;:&quot;business&quot;,&quot;CostCategoriesValues&quot;:[&quot;commerce&quot;]}]</p>
         */
        public Builder costCategoriesFilters(java.util.List<CostCategoriesFilters> costCategoriesFilters) {
            String costCategoriesFiltersShrink = shrink(costCategoriesFilters, "CostCategoriesFilters", "json");
            this.putQueryParameter("CostCategoriesFilters", costCategoriesFiltersShrink);
            this.costCategoriesFilters = costCategoriesFilters;
            return this;
        }

        /**
         * <p>The query scope for enterprises and accounts. If this parameter is not specified, the billing scope of the current account is queried. Specify only one enterprise object per request. The actual accessible scope is limited by permissions.</p>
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
         * <p>The maximum number of records expected to return per page. This parameter is used together with <code>NextToken</code>. Pass a positive integer. Explicitly set this parameter and keep it unchanged during pagination. The actual number of returned records may be less than this value.</p>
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
         * <p>The token for querying the next page. Do not specify this parameter for the first query. For subsequent queries, pass the <code>NextToken</code> value returned in the previous response. The query ends when the token is empty or no longer returned. Do not construct or parse the token yourself. Keep <code>Period</code>, account scope, all filter conditions, and <code>MaxResults</code> consistent during pagination.</p>
         * 
         * <strong>example:</strong>
         * <p>opaque-token-example</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The query time range. This parameter is required for business logic and includes Granularity, StartTime, and EndTime. You can query only one billing month per request. If specified, this parameter overrides the legacy flat time parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Granularity&quot;:&quot;DAILY&quot;,&quot;StartTime&quot;:&quot;2026-09-01&quot;,&quot;EndTime&quot;:&quot;2026-09-07&quot;}</p>
         */
        public Builder period(Period period) {
            String periodShrink = shrink(period, "Period", "json");
            this.putQueryParameter("Period", periodShrink);
            this.period = period;
            return this;
        }

        /**
         * <p>The resource tag filter conditions. Different objects in the list and multiple values of the same tag key are matched by using the OR operator. The tag filters are combined with the cost category filters and CommonFilters by using the AND operator.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;TagKey&quot;:&quot;env&quot;,&quot;TagValues&quot;:[&quot;prod&quot;]}]</p>
         */
        public Builder tagFilters(java.util.List<TagFilters> tagFilters) {
            String tagFiltersShrink = shrink(tagFilters, "TagFilters", "json");
            this.putQueryParameter("TagFilters", tagFiltersShrink);
            this.tagFilters = tagFilters;
            return this;
        }

        @Override
        public ListSplitSummaryRequest build() {
            return new ListSplitSummaryRequest(this);
        } 

    } 

    /**
     * 
     * {@link ListSplitSummaryRequest} extends {@link TeaModel}
     *
     * <p>ListSplitSummaryRequest</p>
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
             * <p>The name of the filter field. This parameter is required when setting conditions. For supported fields and matching rules, see the supplementary description of request parameters.</p>
             * 
             * <strong>example:</strong>
             * <p>SplitItemId</p>
             */
            public Builder filterField(String filterField) {
                this.filterField = filterField;
                return this;
            }

            /**
             * <p>The matching method, which is case-insensitive. If this parameter is not specified or is empty, the default value is IN. Valid values: IN (includes), NOT (excludes), and PREFIX (literal prefix match). For the supported scope of each field, see the supplementary description of request parameters.</p>
             * 
             * <strong>example:</strong>
             * <p>IN</p>
             */
            public Builder operation(String operation) {
                this.operation = operation;
                return this;
            }

            /**
             * <p>The filter values. This parameter is always a string array. Use an array even for a single value, a Boolean value, or an account ID.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;example-bucket&quot;]</p>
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
     * {@link ListSplitSummaryRequest} extends {@link TeaModel}
     *
     * <p>ListSplitSummaryRequest</p>
     */
    public static class CostCategoriesFilters extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CostCategoriesKey")
        @com.aliyun.core.annotation.Validation(required = true)
        private String costCategoriesKey;

        @com.aliyun.core.annotation.NameInMap("CostCategoriesValues")
        private java.util.List<String> costCategoriesValues;

        private CostCategoriesFilters(Builder builder) {
            this.costCategoriesKey = builder.costCategoriesKey;
            this.costCategoriesValues = builder.costCategoriesValues;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CostCategoriesFilters create() {
            return builder().build();
        }

        /**
         * @return costCategoriesKey
         */
        public String getCostCategoriesKey() {
            return this.costCategoriesKey;
        }

        /**
         * @return costCategoriesValues
         */
        public java.util.List<String> getCostCategoriesValues() {
            return this.costCategoriesValues;
        }

        public static final class Builder {
            private String costCategoriesKey; 
            private java.util.List<String> costCategoriesValues; 

            private Builder() {
            } 

            private Builder(CostCategoriesFilters model) {
                this.costCategoriesKey = model.costCategoriesKey;
                this.costCategoriesValues = model.costCategoriesValues;
            } 

            /**
             * <p>The cost category name. It cannot be empty or contain only whitespace characters.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>business</p>
             */
            public Builder costCategoriesKey(String costCategoriesKey) {
                this.costCategoriesKey = costCategoriesKey;
                return this;
            }

            /**
             * <p>The list of cost category values. The system matches any given value under the specified cost category. If this parameter is not specified or an empty array is passed, only the existence of the cost category is required.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;commerce&quot;]</p>
             */
            public Builder costCategoriesValues(java.util.List<String> costCategoriesValues) {
                this.costCategoriesValues = costCategoriesValues;
                return this;
            }

            public CostCategoriesFilters build() {
                return new CostCategoriesFilters(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListSplitSummaryRequest} extends {@link TeaModel}
     *
     * <p>ListSplitSummaryRequest</p>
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
             * <p>The list of account IDs to access. If this parameter is empty, all accounts under the current enterprise entity are selected. The actual scope is limited by permissions.</p>
             * 
             * <strong>example:</strong>
             * <p>[1234567890123456]</p>
             */
            public Builder accountIds(java.util.List<Long> accountIds) {
                this.accountIds = accountIds;
                return this;
            }

            /**
             * <p>The enterprise entity ID.</p>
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
     * {@link ListSplitSummaryRequest} extends {@link TeaModel}
     *
     * <p>ListSplitSummaryRequest</p>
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
             * <p>The end time, which is inclusive. This parameter is required for <code>DAILY</code> and must be in the <code>yyyy-MM-dd</code> format. It cannot be earlier than <code>StartTime</code> and must be in the same month as <code>StartTime</code>. For <code>MONTHLY</code>, this parameter is optional. If specified, it must be the same as <code>StartTime</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-09-07</p>
             */
            public Builder endTime(String endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The time granularity. This parameter is required for business logic and is case-insensitive. Valid values: DAILY (aggregates by day) and MONTHLY (aggregates by month).</p>
             * 
             * <strong>example:</strong>
             * <p>DAILY</p>
             */
            public Builder granularity(String granularity) {
                this.granularity = granularity;
                return this;
            }

            /**
             * <p>The start time. This parameter is required for business logic and is inclusive. The format is yyyy-MM for MONTHLY and yyyy-MM-dd for DAILY.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-09-01</p>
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
    /**
     * 
     * {@link ListSplitSummaryRequest} extends {@link TeaModel}
     *
     * <p>ListSplitSummaryRequest</p>
     */
    public static class TagFilters extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TagKey")
        @com.aliyun.core.annotation.Validation(required = true)
        private String tagKey;

        @com.aliyun.core.annotation.NameInMap("TagValues")
        private java.util.List<String> tagValues;

        private TagFilters(Builder builder) {
            this.tagKey = builder.tagKey;
            this.tagValues = builder.tagValues;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TagFilters create() {
            return builder().build();
        }

        /**
         * @return tagKey
         */
        public String getTagKey() {
            return this.tagKey;
        }

        /**
         * @return tagValues
         */
        public java.util.List<String> getTagValues() {
            return this.tagValues;
        }

        public static final class Builder {
            private String tagKey; 
            private java.util.List<String> tagValues; 

            private Builder() {
            } 

            private Builder(TagFilters model) {
                this.tagKey = model.tagKey;
                this.tagValues = model.tagValues;
            } 

            /**
             * <p>The tag key. It cannot be empty or contain only whitespace characters.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>env</p>
             */
            public Builder tagKey(String tagKey) {
                this.tagKey = tagKey;
                return this;
            }

            /**
             * <p>The list of tag values. The system matches any given value under the specified tag key. If this parameter is not specified or an empty array is passed, only the existence of the tag key is required.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;prod&quot;]</p>
             */
            public Builder tagValues(java.util.List<String> tagValues) {
                this.tagValues = tagValues;
                return this;
            }

            public TagFilters build() {
                return new TagFilters(this);
            } 

        } 

    }
}
