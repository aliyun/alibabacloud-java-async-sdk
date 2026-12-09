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
 * {@link ListSplitDetailSummaryRequest} extends {@link RequestModel}
 *
 * <p>ListSplitDetailSummaryRequest</p>
 */
public class ListSplitDetailSummaryRequest extends Request {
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
    @com.aliyun.core.annotation.NameInMap("Nbid")
    private String nbid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Period")
    @com.aliyun.core.annotation.Validation(required = true)
    private Period period;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TagFilters")
    private java.util.List<TagFilters> tagFilters;

    private ListSplitDetailSummaryRequest(Builder builder) {
        super(builder);
        this.commonFilters = builder.commonFilters;
        this.costCategoriesFilters = builder.costCategoriesFilters;
        this.ecIdAccountIds = builder.ecIdAccountIds;
        this.maxResults = builder.maxResults;
        this.nbid = builder.nbid;
        this.nextToken = builder.nextToken;
        this.period = builder.period;
        this.tagFilters = builder.tagFilters;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListSplitDetailSummaryRequest create() {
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
     * @return nbid
     */
    public String getNbid() {
        return this.nbid;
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

    public static final class Builder extends Request.Builder<ListSplitDetailSummaryRequest, Builder> {
        private java.util.List<CommonFilters> commonFilters; 
        private java.util.List<CostCategoriesFilters> costCategoriesFilters; 
        private java.util.List<EcIdAccountIds> ecIdAccountIds; 
        private Integer maxResults; 
        private String nbid; 
        private String nextToken; 
        private Period period; 
        private java.util.List<TagFilters> tagFilters; 

        private Builder() {
            super();
        } 

        private Builder(ListSplitDetailSummaryRequest request) {
            super(request);
            this.commonFilters = request.commonFilters;
            this.costCategoriesFilters = request.costCategoriesFilters;
            this.ecIdAccountIds = request.ecIdAccountIds;
            this.maxResults = request.maxResults;
            this.nbid = request.nbid;
            this.nextToken = request.nextToken;
            this.period = request.period;
            this.tagFilters = request.tagFilters;
        } 

        /**
         * <p>The list of common filter conditions. Each item specifies the filter field, matching operation, and values through FilterField, Operation, and Values. For supported combinations, refer to the supplementary description of request parameters below.</p>
         */
        public Builder commonFilters(java.util.List<CommonFilters> commonFilters) {
            String commonFiltersShrink = shrink(commonFilters, "CommonFilters", "json");
            this.putQueryParameter("CommonFilters", commonFiltersShrink);
            this.commonFilters = commonFilters;
            return this;
        }

        /**
         * <p>Filters results by cost category. Each condition specifies a cost category name and the category values to match.</p>
         */
        public Builder costCategoriesFilters(java.util.List<CostCategoriesFilters> costCategoriesFilters) {
            String costCategoriesFiltersShrink = shrink(costCategoriesFilters, "CostCategoriesFilters", "json");
            this.putQueryParameter("CostCategoriesFilters", costCategoriesFiltersShrink);
            this.costCategoriesFilters = costCategoriesFilters;
            return this;
        }

        /**
         * <p>The list of enterprises and accounts. If this parameter is empty, the current account is queried.</p>
         */
        public Builder ecIdAccountIds(java.util.List<EcIdAccountIds> ecIdAccountIds) {
            String ecIdAccountIdsShrink = shrink(ecIdAccountIds, "EcIdAccountIds", "json");
            this.putQueryParameter("EcIdAccountIds", ecIdAccountIdsShrink);
            this.ecIdAccountIds = ecIdAccountIds;
            return this;
        }

        /**
         * <p>The maximum number of split bill summary records returned per page.</p>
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
         * <p>The ID of the primary sales site. If this parameter is empty, the ID of the sales site to which the current user belongs is used by default.</p>
         * 
         * <strong>example:</strong>
         * <p>26842</p>
         */
        public Builder nbid(String nbid) {
            this.putQueryParameter("Nbid", nbid);
            this.nbid = nbid;
            return this;
        }

        /**
         * <p>The pagination cursor. Omit this parameter for the first query. To query the next page, pass the NextToken returned from the previous page as is, and keep the billing cycle and filter conditions consistent.</p>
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
         * <p>The billing cycle and time granularity for the query. For daily queries, specify a date range within the same billing month. For monthly queries, specify a single billing month.</p>
         * <p>This parameter is required.</p>
         */
        public Builder period(Period period) {
            String periodShrink = shrink(period, "Period", "json");
            this.putQueryParameter("Period", periodShrink);
            this.period = period;
            return this;
        }

        /**
         * <p>Filters results by custom tags on cloud resources. Each condition specifies a tag key and the values to match.</p>
         */
        public Builder tagFilters(java.util.List<TagFilters> tagFilters) {
            String tagFiltersShrink = shrink(tagFilters, "TagFilters", "json");
            this.putQueryParameter("TagFilters", tagFiltersShrink);
            this.tagFilters = tagFilters;
            return this;
        }

        @Override
        public ListSplitDetailSummaryRequest build() {
            return new ListSplitDetailSummaryRequest(this);
        } 

    } 

    /**
     * 
     * {@link ListSplitDetailSummaryRequest} extends {@link TeaModel}
     *
     * <p>ListSplitDetailSummaryRequest</p>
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
             * <p>The name of the field used for filtering. For example, ProductCode represents the product code, and FinanceUnitId represents the financial unit ID.</p>
             * 
             * <strong>example:</strong>
             * <p>ProductCode</p>
             */
            public Builder filterField(String filterField) {
                this.filterField = filterField;
                return this;
            }

            /**
             * <p>The matching operation. IN matches the given values. NOT excludes the given values. PREFIX matches by literal prefix. If omitted, IN is used. For the operations supported by each field, refer to the description below.</p>
             * 
             * <strong>example:</strong>
             * <p>IN</p>
             */
            public Builder operation(String operation) {
                this.operation = operation;
                return this;
            }

            /**
             * <p>The list of string values to match with the FilterField. For example, to query Elastic Compute Service (ECS) by ProductCode, pass <code>[&quot;ecs&quot;]</code>.</p>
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
     * {@link ListSplitDetailSummaryRequest} extends {@link TeaModel}
     *
     * <p>ListSplitDetailSummaryRequest</p>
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
             * <p>The cost category name used for filtering.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>Business line</p>
             */
            public Builder costCategoriesKey(String costCategoriesKey) {
                this.costCategoriesKey = costCategoriesKey;
                return this;
            }

            /**
             * <p>The list of cost category values to match. If this parameter is omitted or an empty array is passed, records are filtered by the CostCategoriesKey, matching all records that have this cost category.</p>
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
     * {@link ListSplitDetailSummaryRequest} extends {@link TeaModel}
     *
     * <p>ListSplitDetailSummaryRequest</p>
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
             * <p>The list of account IDs to access. If this parameter is empty, all accounts under the current entity ID are selected.</p>
             */
            public Builder accountIds(java.util.List<Long> accountIds) {
                this.accountIds = accountIds;
                return this;
            }

            /**
             * <p>The ID of the enterprise entity.</p>
             * 
             * <strong>example:</strong>
             * <p>100001</p>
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
     * {@link ListSplitDetailSummaryRequest} extends {@link TeaModel}
     *
     * <p>ListSplitDetailSummaryRequest</p>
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
             * <p>Required for daily aggregation. Specify the end date in the YYYY-MM-DD format. The end date can be the same as the start date, but it must fall within the same billing month and cannot be earlier than the start date. For monthly aggregation, this parameter is optional. If specified, it must be the same as StartTime.</p>
             * 
             * <strong>example:</strong>
             * <p>2025-08-06</p>
             */
            public Builder endTime(String endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The aggregation granularity. DAILY aggregates data by billing date. MONTHLY aggregates data by billing month.</p>
             * 
             * <strong>example:</strong>
             * <p>DAILY</p>
             */
            public Builder granularity(String granularity) {
                this.granularity = granularity;
                return this;
            }

            /**
             * <p>Required. For daily aggregation, specify the start date in the YYYY-MM-DD format. For monthly aggregation, specify the billing month in the YYYY-MM format.</p>
             * 
             * <strong>example:</strong>
             * <p>2025-08-06</p>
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
     * {@link ListSplitDetailSummaryRequest} extends {@link TeaModel}
     *
     * <p>ListSplitDetailSummaryRequest</p>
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
             * <p>The resource tag key used for filtering.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>department</p>
             */
            public Builder tagKey(String tagKey) {
                this.tagKey = tagKey;
                return this;
            }

            /**
             * <p>The list of tag values to match. If this parameter is omitted or an empty array is passed, resources are filtered by the TagKey, matching all resources that have this tag key.</p>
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
