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
 * {@link ListConsumeDetailSummaryRequest} extends {@link RequestModel}
 *
 * <p>ListConsumeDetailSummaryRequest</p>
 */
public class ListConsumeDetailSummaryRequest extends Request {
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
    @com.aliyun.core.annotation.NameInMap("Nbid")
    private String nbid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Period")
    @com.aliyun.core.annotation.Validation(required = true)
    private Period period;

    private ListConsumeDetailSummaryRequest(Builder builder) {
        super(builder);
        this.commonFilters = builder.commonFilters;
        this.dimensionType = builder.dimensionType;
        this.ecIdAccountIds = builder.ecIdAccountIds;
        this.maxResults = builder.maxResults;
        this.nbid = builder.nbid;
        this.nextToken = builder.nextToken;
        this.period = builder.period;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListConsumeDetailSummaryRequest create() {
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

    public static final class Builder extends Request.Builder<ListConsumeDetailSummaryRequest, Builder> {
        private java.util.List<CommonFilters> commonFilters; 
        private String dimensionType; 
        private java.util.List<EcIdAccountIds> ecIdAccountIds; 
        private Integer maxResults; 
        private String nbid; 
        private String nextToken; 
        private Period period; 

        private Builder() {
            super();
        } 

        private Builder(ListConsumeDetailSummaryRequest request) {
            super(request);
            this.commonFilters = request.commonFilters;
            this.dimensionType = request.dimensionType;
            this.ecIdAccountIds = request.ecIdAccountIds;
            this.maxResults = request.maxResults;
            this.nbid = request.nbid;
            this.nextToken = request.nextToken;
            this.period = request.period;
        } 

        /**
         * CommonFilters.
         */
        public Builder commonFilters(java.util.List<CommonFilters> commonFilters) {
            String commonFiltersShrink = shrink(commonFilters, "CommonFilters", "json");
            this.putQueryParameter("CommonFilters", commonFiltersShrink);
            this.commonFilters = commonFilters;
            return this;
        }

        /**
         * DimensionType.
         */
        public Builder dimensionType(String dimensionType) {
            this.putQueryParameter("DimensionType", dimensionType);
            this.dimensionType = dimensionType;
            return this;
        }

        /**
         * EcIdAccountIds.
         */
        public Builder ecIdAccountIds(java.util.List<EcIdAccountIds> ecIdAccountIds) {
            String ecIdAccountIdsShrink = shrink(ecIdAccountIds, "EcIdAccountIds", "json");
            this.putQueryParameter("EcIdAccountIds", ecIdAccountIdsShrink);
            this.ecIdAccountIds = ecIdAccountIds;
            return this;
        }

        /**
         * MaxResults.
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("MaxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * Nbid.
         */
        public Builder nbid(String nbid) {
            this.putQueryParameter("Nbid", nbid);
            this.nbid = nbid;
            return this;
        }

        /**
         * NextToken.
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder period(Period period) {
            String periodShrink = shrink(period, "Period", "json");
            this.putQueryParameter("Period", periodShrink);
            this.period = period;
            return this;
        }

        @Override
        public ListConsumeDetailSummaryRequest build() {
            return new ListConsumeDetailSummaryRequest(this);
        } 

    } 

    /**
     * 
     * {@link ListConsumeDetailSummaryRequest} extends {@link TeaModel}
     *
     * <p>ListConsumeDetailSummaryRequest</p>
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
             * FilterField.
             */
            public Builder filterField(String filterField) {
                this.filterField = filterField;
                return this;
            }

            /**
             * Operation.
             */
            public Builder operation(String operation) {
                this.operation = operation;
                return this;
            }

            /**
             * Values.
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
     * {@link ListConsumeDetailSummaryRequest} extends {@link TeaModel}
     *
     * <p>ListConsumeDetailSummaryRequest</p>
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
             * AccountIds.
             */
            public Builder accountIds(java.util.List<Long> accountIds) {
                this.accountIds = accountIds;
                return this;
            }

            /**
             * EcId.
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
     * {@link ListConsumeDetailSummaryRequest} extends {@link TeaModel}
     *
     * <p>ListConsumeDetailSummaryRequest</p>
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
             * EndTime.
             */
            public Builder endTime(String endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * Granularity.
             */
            public Builder granularity(String granularity) {
                this.granularity = granularity;
                return this;
            }

            /**
             * StartTime.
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
