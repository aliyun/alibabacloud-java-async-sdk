// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rds20140815.models;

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
 * {@link AggregateAuditLogsRequest} extends {@link RequestModel}
 *
 * <p>AggregateAuditLogsRequest</p>
 */
public class AggregateAuditLogsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBInstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String DBInstanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private String endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Filter")
    private Filter filter;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GroupBy")
    private java.util.List<String> groupBy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Limit")
    private Integer limit;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Measures")
    private java.util.List<Measures> measures;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NodeId")
    private String nodeId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OrderBy")
    private java.util.List<OrderBy> orderBy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RequireCommitted")
    private Boolean requireCommitted;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private String startTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TimeBucket")
    private TimeBucket timeBucket;

    private AggregateAuditLogsRequest(Builder builder) {
        super(builder);
        this.DBInstanceId = builder.DBInstanceId;
        this.dryRun = builder.dryRun;
        this.endTime = builder.endTime;
        this.filter = builder.filter;
        this.groupBy = builder.groupBy;
        this.limit = builder.limit;
        this.measures = builder.measures;
        this.nextToken = builder.nextToken;
        this.nodeId = builder.nodeId;
        this.orderBy = builder.orderBy;
        this.regionId = builder.regionId;
        this.requireCommitted = builder.requireCommitted;
        this.startTime = builder.startTime;
        this.timeBucket = builder.timeBucket;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AggregateAuditLogsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return DBInstanceId
     */
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    /**
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    /**
     * @return endTime
     */
    public String getEndTime() {
        return this.endTime;
    }

    /**
     * @return filter
     */
    public Filter getFilter() {
        return this.filter;
    }

    /**
     * @return groupBy
     */
    public java.util.List<String> getGroupBy() {
        return this.groupBy;
    }

    /**
     * @return limit
     */
    public Integer getLimit() {
        return this.limit;
    }

    /**
     * @return measures
     */
    public java.util.List<Measures> getMeasures() {
        return this.measures;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return nodeId
     */
    public String getNodeId() {
        return this.nodeId;
    }

    /**
     * @return orderBy
     */
    public java.util.List<OrderBy> getOrderBy() {
        return this.orderBy;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return requireCommitted
     */
    public Boolean getRequireCommitted() {
        return this.requireCommitted;
    }

    /**
     * @return startTime
     */
    public String getStartTime() {
        return this.startTime;
    }

    /**
     * @return timeBucket
     */
    public TimeBucket getTimeBucket() {
        return this.timeBucket;
    }

    public static final class Builder extends Request.Builder<AggregateAuditLogsRequest, Builder> {
        private String DBInstanceId; 
        private Boolean dryRun; 
        private String endTime; 
        private Filter filter; 
        private java.util.List<String> groupBy; 
        private Integer limit; 
        private java.util.List<Measures> measures; 
        private String nextToken; 
        private String nodeId; 
        private java.util.List<OrderBy> orderBy; 
        private String regionId; 
        private Boolean requireCommitted; 
        private String startTime; 
        private TimeBucket timeBucket; 

        private Builder() {
            super();
        } 

        private Builder(AggregateAuditLogsRequest request) {
            super(request);
            this.DBInstanceId = request.DBInstanceId;
            this.dryRun = request.dryRun;
            this.endTime = request.endTime;
            this.filter = request.filter;
            this.groupBy = request.groupBy;
            this.limit = request.limit;
            this.measures = request.measures;
            this.nextToken = request.nextToken;
            this.nodeId = request.nodeId;
            this.orderBy = request.orderBy;
            this.regionId = request.regionId;
            this.requireCommitted = request.requireCommitted;
            this.startTime = request.startTime;
            this.timeBucket = request.timeBucket;
        } 

        /**
         * <p>The instance ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ra-supabase-7kox9010itfcn1</p>
         */
        public Builder DBInstanceId(String DBInstanceId) {
            this.putQueryParameter("DBInstanceId", DBInstanceId);
            this.DBInstanceId = DBInstanceId;
            return this;
        }

        /**
         * <p>Specifies whether to perform only validation and scan volume estimation without actual execution.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder dryRun(Boolean dryRun) {
            this.putQueryParameter("DryRun", dryRun);
            this.dryRun = dryRun;
            return this;
        }

        /**
         * <p>The end time of the query in ISO 8601 format.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-07-21T00:00:00Z</p>
         */
        public Builder endTime(String endTime) {
            this.putQueryParameter("EndTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The filter conditions. A single condition supports all operators. AND, OR, and NOT support one level of scalar subconditions. Split complex expressions into multiple structured QueryAuditLogs or AggregateAuditLogs requests.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Operator&quot;:&quot;EQ&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Value&quot;:&quot;example_user&quot;,&quot;Filters&quot;:[{&quot;Operator&quot;:&quot;EQ&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Value&quot;:&quot;example_user&quot;}],&quot;Values&quot;:[&quot;example_user&quot;]}</p>
         */
        public Builder filter(Filter filter) {
            String filterShrink = shrink(filter, "Filter", "json");
            this.putQueryParameter("Filter", filterShrink);
            this.filter = filter;
            return this;
        }

        /**
         * <p>The list of dimensions for aggregation grouping.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;account&quot;]</p>
         */
        public Builder groupBy(java.util.List<String> groupBy) {
            String groupByShrink = shrink(groupBy, "GroupBy", "json");
            this.putQueryParameter("GroupBy", groupByShrink);
            this.groupBy = groupBy;
            return this;
        }

        /**
         * <p>The maximum number of aggregation results to return.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder limit(Integer limit) {
            this.putQueryParameter("Limit", limit);
            this.limit = limit;
            return this;
        }

        /**
         * <p>The list of measure definitions for aggregation.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;Function&quot;:&quot;COUNT&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Alias&quot;:&quot;execution_count&quot;,&quot;Percentile&quot;:95,&quot;Filter&quot;:{&quot;Operator&quot;:&quot;EQ&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Value&quot;:&quot;example_user&quot;,&quot;Filters&quot;:[{&quot;Operator&quot;:&quot;EQ&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Value&quot;:&quot;example_user&quot;}],&quot;Values&quot;:[&quot;example_user&quot;]}}]</p>
         */
        public Builder measures(java.util.List<Measures> measures) {
            String measuresShrink = shrink(measures, "Measures", "json");
            this.putQueryParameter("Measures", measuresShrink);
            this.measures = measures;
            return this;
        }

        /**
         * <p>The cursor for the next page. This token is bound to the fixed snapshot selected in the initial request, along with its filter, group by, measure, and order by conditions. These conditions must remain unchanged during pagination.</p>
         * 
         * <strong>example:</strong>
         * <p>opaque-token-from-previous-response</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The client-facing node of the MySQL cluster, such as rn-xxx. Filters events within filtered query time window based on the host and port of the current node, without tracing historical node ownership. If omitted, filtered query remains at the instance level.</p>
         * 
         * <strong>example:</strong>
         * <p>rn-example</p>
         */
        public Builder nodeId(String nodeId) {
            this.putQueryParameter("NodeId", nodeId);
            this.nodeId = nodeId;
            return this;
        }

        /**
         * <p>The list of sorting rules.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;Field&quot;:&quot;account&quot;,&quot;Direction&quot;:&quot;DESC&quot;}]</p>
         */
        public Builder orderBy(java.util.List<OrderBy> orderBy) {
            String orderByShrink = shrink(orderBy, "OrderBy", "json");
            this.putQueryParameter("OrderBy", orderByShrink);
            this.orderBy = orderBy;
            return this;
        }

        /**
         * <p>The ID of the region where the instance resides. The request uses the ApsaraDB RDS endpoint of this region.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>Specifies whether to read only committed and stable data. Set this parameter to true for tasks that require complete pagination, such as directory building.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder requireCommitted(Boolean requireCommitted) {
            this.putQueryParameter("RequireCommitted", requireCommitted);
            this.requireCommitted = requireCommitted;
            return this;
        }

        /**
         * <p>The start time of the query in ISO 8601 format.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-07-20T00:00:00Z</p>
         */
        public Builder startTime(String startTime) {
            this.putQueryParameter("StartTime", startTime);
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The configuration for time bucket aggregation.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Field&quot;:&quot;account&quot;,&quot;Interval&quot;:&quot;1h&quot;,&quot;Alias&quot;:&quot;execution_count&quot;}</p>
         */
        public Builder timeBucket(TimeBucket timeBucket) {
            String timeBucketShrink = shrink(timeBucket, "TimeBucket", "json");
            this.putQueryParameter("TimeBucket", timeBucketShrink);
            this.timeBucket = timeBucket;
            return this;
        }

        @Override
        public AggregateAuditLogsRequest build() {
            return new AggregateAuditLogsRequest(this);
        } 

    } 

    /**
     * 
     * {@link AggregateAuditLogsRequest} extends {@link TeaModel}
     *
     * <p>AggregateAuditLogsRequest</p>
     */
    public static class Filters extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Field")
        private String field;

        @com.aliyun.core.annotation.NameInMap("Operator")
        private String operator;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Filters(Builder builder) {
            this.field = builder.field;
            this.operator = builder.operator;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Filters create() {
            return builder().build();
        }

        /**
         * @return field
         */
        public String getField() {
            return this.field;
        }

        /**
         * @return operator
         */
        public String getOperator() {
            return this.operator;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String field; 
            private String operator; 
            private String value; 

            private Builder() {
            } 

            private Builder(Filters model) {
                this.field = model.field;
                this.operator = model.operator;
                this.value = model.value;
            } 

            /**
             * <p>The field name allowed by the current schema. This field is not used for logical Filter operators.</p>
             * 
             * <strong>example:</strong>
             * <p>account</p>
             */
            public Builder field(String field) {
                this.field = field;
                return this;
            }

            /**
             * <p>The filter operator. Use the SupportedOperators of the field in the current schema. Logical conditions support only one level of scalar subconditions.</p>
             * 
             * <strong>example:</strong>
             * <p>EQ</p>
             */
            public Builder operator(String operator) {
                this.operator = operator;
                return this;
            }

            /**
             * <p>The value used for single-value filtering, encoded as a string based on the field type. This is not used for IN, NOT_IN, or BETWEEN.</p>
             * 
             * <strong>example:</strong>
             * <p>example_user</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Filters build() {
                return new Filters(this);
            } 

        } 

    }
    /**
     * 
     * {@link AggregateAuditLogsRequest} extends {@link TeaModel}
     *
     * <p>AggregateAuditLogsRequest</p>
     */
    public static class Filter extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Field")
        private String field;

        @com.aliyun.core.annotation.NameInMap("Filters")
        private java.util.List<Filters> filters;

        @com.aliyun.core.annotation.NameInMap("Operator")
        private String operator;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        @com.aliyun.core.annotation.NameInMap("Values")
        private java.util.List<String> values;

        private Filter(Builder builder) {
            this.field = builder.field;
            this.filters = builder.filters;
            this.operator = builder.operator;
            this.value = builder.value;
            this.values = builder.values;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Filter create() {
            return builder().build();
        }

        /**
         * @return field
         */
        public String getField() {
            return this.field;
        }

        /**
         * @return filters
         */
        public java.util.List<Filters> getFilters() {
            return this.filters;
        }

        /**
         * @return operator
         */
        public String getOperator() {
            return this.operator;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        /**
         * @return values
         */
        public java.util.List<String> getValues() {
            return this.values;
        }

        public static final class Builder {
            private String field; 
            private java.util.List<Filters> filters; 
            private String operator; 
            private String value; 
            private java.util.List<String> values; 

            private Builder() {
            } 

            private Builder(Filter model) {
                this.field = model.field;
                this.filters = model.filters;
                this.operator = model.operator;
                this.value = model.value;
                this.values = model.values;
            } 

            /**
             * <p>The name of the filter field. This field is not used for logical operators.</p>
             * 
             * <strong>example:</strong>
             * <p>account</p>
             */
            public Builder field(String field) {
                this.field = field;
                return this;
            }

            /**
             * <p>The list of sub-filter conditions used for AND, OR, and NOT operators. Subconditions support scalar operators and do not nest Values or Filters.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;Operator&quot;:&quot;EQ&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Value&quot;:&quot;example_user&quot;}]</p>
             */
            public Builder filters(java.util.List<Filters> filters) {
                this.filters = filters;
                return this;
            }

            /**
             * <p>The operator. Valid values: EQ, NE, GT, GTE, LT, LTE, IN, NOT_IN, LIKE, PREFIX, IS_NULL, IS_NOT_NULL, BETWEEN, AND, OR, and NOT.</p>
             * 
             * <strong>example:</strong>
             * <p>EQ</p>
             */
            public Builder operator(String operator) {
                this.operator = operator;
                return this;
            }

            /**
             * <p>The filter value used for single-value operators.</p>
             * 
             * <strong>example:</strong>
             * <p>example_user</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            /**
             * <p>The list of filter values used for IN, NOT_IN, and BETWEEN operators.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;example_user&quot;]</p>
             */
            public Builder values(java.util.List<String> values) {
                this.values = values;
                return this;
            }

            public Filter build() {
                return new Filter(this);
            } 

        } 

    }
    /**
     * 
     * {@link AggregateAuditLogsRequest} extends {@link TeaModel}
     *
     * <p>AggregateAuditLogsRequest</p>
     */
    public static class FilterFilters extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Field")
        private String field;

        @com.aliyun.core.annotation.NameInMap("Operator")
        private String operator;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private FilterFilters(Builder builder) {
            this.field = builder.field;
            this.operator = builder.operator;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FilterFilters create() {
            return builder().build();
        }

        /**
         * @return field
         */
        public String getField() {
            return this.field;
        }

        /**
         * @return operator
         */
        public String getOperator() {
            return this.operator;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String field; 
            private String operator; 
            private String value; 

            private Builder() {
            } 

            private Builder(FilterFilters model) {
                this.field = model.field;
                this.operator = model.operator;
                this.value = model.value;
            } 

            /**
             * <p>The field name allowed by the current schema. This field is not used for logical Filter operators.</p>
             * 
             * <strong>example:</strong>
             * <p>account</p>
             */
            public Builder field(String field) {
                this.field = field;
                return this;
            }

            /**
             * <p>The filter operator. Use the SupportedOperators of the field in the current schema. Logical conditions support only one level of scalar subconditions.</p>
             * 
             * <strong>example:</strong>
             * <p>EQ</p>
             */
            public Builder operator(String operator) {
                this.operator = operator;
                return this;
            }

            /**
             * <p>The value used for single-value filtering, encoded as a string based on the field type. This is not used for IN, NOT_IN, or BETWEEN.</p>
             * 
             * <strong>example:</strong>
             * <p>example_user</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public FilterFilters build() {
                return new FilterFilters(this);
            } 

        } 

    }
    /**
     * 
     * {@link AggregateAuditLogsRequest} extends {@link TeaModel}
     *
     * <p>AggregateAuditLogsRequest</p>
     */
    public static class MeasuresFilter extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Field")
        private String field;

        @com.aliyun.core.annotation.NameInMap("Filters")
        private java.util.List<FilterFilters> filters;

        @com.aliyun.core.annotation.NameInMap("Operator")
        private String operator;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        @com.aliyun.core.annotation.NameInMap("Values")
        private java.util.List<String> values;

        private MeasuresFilter(Builder builder) {
            this.field = builder.field;
            this.filters = builder.filters;
            this.operator = builder.operator;
            this.value = builder.value;
            this.values = builder.values;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MeasuresFilter create() {
            return builder().build();
        }

        /**
         * @return field
         */
        public String getField() {
            return this.field;
        }

        /**
         * @return filters
         */
        public java.util.List<FilterFilters> getFilters() {
            return this.filters;
        }

        /**
         * @return operator
         */
        public String getOperator() {
            return this.operator;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        /**
         * @return values
         */
        public java.util.List<String> getValues() {
            return this.values;
        }

        public static final class Builder {
            private String field; 
            private java.util.List<FilterFilters> filters; 
            private String operator; 
            private String value; 
            private java.util.List<String> values; 

            private Builder() {
            } 

            private Builder(MeasuresFilter model) {
                this.field = model.field;
                this.filters = model.filters;
                this.operator = model.operator;
                this.value = model.value;
                this.values = model.values;
            } 

            /**
             * <p>The name of the filter field. This field is not used for logical operators.</p>
             * 
             * <strong>example:</strong>
             * <p>account</p>
             */
            public Builder field(String field) {
                this.field = field;
                return this;
            }

            /**
             * <p>The list of sub-filter conditions used for AND, OR, and NOT operators. Subconditions support scalar operators and do not nest Values or Filters.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;Operator&quot;:&quot;EQ&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Value&quot;:&quot;example_user&quot;}]</p>
             */
            public Builder filters(java.util.List<FilterFilters> filters) {
                this.filters = filters;
                return this;
            }

            /**
             * <p>The operator. Valid values: EQ, NE, GT, GTE, LT, LTE, IN, NOT_IN, LIKE, PREFIX, IS_NULL, IS_NOT_NULL, BETWEEN, AND, OR, and NOT.</p>
             * 
             * <strong>example:</strong>
             * <p>EQ</p>
             */
            public Builder operator(String operator) {
                this.operator = operator;
                return this;
            }

            /**
             * <p>The filter value used for single-value operators.</p>
             * 
             * <strong>example:</strong>
             * <p>example_user</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            /**
             * <p>The list of filter values used for IN, NOT_IN, and BETWEEN operators.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;example_user&quot;]</p>
             */
            public Builder values(java.util.List<String> values) {
                this.values = values;
                return this;
            }

            public MeasuresFilter build() {
                return new MeasuresFilter(this);
            } 

        } 

    }
    /**
     * 
     * {@link AggregateAuditLogsRequest} extends {@link TeaModel}
     *
     * <p>AggregateAuditLogsRequest</p>
     */
    public static class Measures extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Alias")
        private String alias;

        @com.aliyun.core.annotation.NameInMap("Field")
        private String field;

        @com.aliyun.core.annotation.NameInMap("Filter")
        private MeasuresFilter filter;

        @com.aliyun.core.annotation.NameInMap("Function")
        private String function;

        @com.aliyun.core.annotation.NameInMap("Percentile")
        private Double percentile;

        private Measures(Builder builder) {
            this.alias = builder.alias;
            this.field = builder.field;
            this.filter = builder.filter;
            this.function = builder.function;
            this.percentile = builder.percentile;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Measures create() {
            return builder().build();
        }

        /**
         * @return alias
         */
        public String getAlias() {
            return this.alias;
        }

        /**
         * @return field
         */
        public String getField() {
            return this.field;
        }

        /**
         * @return filter
         */
        public MeasuresFilter getFilter() {
            return this.filter;
        }

        /**
         * @return function
         */
        public String getFunction() {
            return this.function;
        }

        /**
         * @return percentile
         */
        public Double getPercentile() {
            return this.percentile;
        }

        public static final class Builder {
            private String alias; 
            private String field; 
            private MeasuresFilter filter; 
            private String function; 
            private Double percentile; 

            private Builder() {
            } 

            private Builder(Measures model) {
                this.alias = model.alias;
                this.field = model.field;
                this.filter = model.filter;
                this.function = model.function;
                this.percentile = model.percentile;
            } 

            /**
             * <p>The alias for the result.</p>
             * 
             * <strong>example:</strong>
             * <p>execution_count</p>
             */
            public Builder alias(String alias) {
                this.alias = alias;
                return this;
            }

            /**
             * <p>The field to aggregate.</p>
             * 
             * <strong>example:</strong>
             * <p>account</p>
             */
            public Builder field(String field) {
                this.field = field;
                return this;
            }

            /**
             * <p>The filter condition for the current measure. In the first phase, only COUNT is supported, which is used to calculate the total number of executions and the number of errors simultaneously within the same group.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;Operator&quot;:&quot;EQ&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Value&quot;:&quot;example_user&quot;,&quot;Filters&quot;:[{&quot;Operator&quot;:&quot;EQ&quot;,&quot;Field&quot;:&quot;account&quot;,&quot;Value&quot;:&quot;example_user&quot;}],&quot;Values&quot;:[&quot;example_user&quot;]}</p>
             */
            public Builder filter(MeasuresFilter filter) {
                this.filter = filter;
                return this;
            }

            /**
             * <p>The aggregation functions, such as count, sum, avg, max, min, and percentile.</p>
             * 
             * <strong>example:</strong>
             * <p>COUNT</p>
             */
            public Builder function(String function) {
                this.function = function;
                return this;
            }

            /**
             * <p>The percentile value used for the percentile function. The value must be greater than 0 and less than 100. For example, 95 indicates P95.</p>
             * 
             * <strong>example:</strong>
             * <p>95</p>
             */
            public Builder percentile(Double percentile) {
                this.percentile = percentile;
                return this;
            }

            public Measures build() {
                return new Measures(this);
            } 

        } 

    }
    /**
     * 
     * {@link AggregateAuditLogsRequest} extends {@link TeaModel}
     *
     * <p>AggregateAuditLogsRequest</p>
     */
    public static class OrderBy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Direction")
        private String direction;

        @com.aliyun.core.annotation.NameInMap("Field")
        private String field;

        private OrderBy(Builder builder) {
            this.direction = builder.direction;
            this.field = builder.field;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OrderBy create() {
            return builder().build();
        }

        /**
         * @return direction
         */
        public String getDirection() {
            return this.direction;
        }

        /**
         * @return field
         */
        public String getField() {
            return this.field;
        }

        public static final class Builder {
            private String direction; 
            private String field; 

            private Builder() {
            } 

            private Builder(OrderBy model) {
                this.direction = model.direction;
                this.field = model.field;
            } 

            /**
             * <p>The sort direction. Valid values: asc and desc.</p>
             * 
             * <strong>example:</strong>
             * <p>DESC</p>
             */
            public Builder direction(String direction) {
                this.direction = direction;
                return this;
            }

            /**
             * <p>The field to sort by.</p>
             * 
             * <strong>example:</strong>
             * <p>account</p>
             */
            public Builder field(String field) {
                this.field = field;
                return this;
            }

            public OrderBy build() {
                return new OrderBy(this);
            } 

        } 

    }
    /**
     * 
     * {@link AggregateAuditLogsRequest} extends {@link TeaModel}
     *
     * <p>AggregateAuditLogsRequest</p>
     */
    public static class TimeBucket extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Alias")
        private String alias;

        @com.aliyun.core.annotation.NameInMap("Field")
        private String field;

        @com.aliyun.core.annotation.NameInMap("Interval")
        private String interval;

        private TimeBucket(Builder builder) {
            this.alias = builder.alias;
            this.field = builder.field;
            this.interval = builder.interval;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TimeBucket create() {
            return builder().build();
        }

        /**
         * @return alias
         */
        public String getAlias() {
            return this.alias;
        }

        /**
         * @return field
         */
        public String getField() {
            return this.field;
        }

        /**
         * @return interval
         */
        public String getInterval() {
            return this.interval;
        }

        public static final class Builder {
            private String alias; 
            private String field; 
            private String interval; 

            private Builder() {
            } 

            private Builder(TimeBucket model) {
                this.alias = model.alias;
                this.field = model.field;
                this.interval = model.interval;
            } 

            /**
             * <p>The alias for the time bucket result. Default value: time_bucket.</p>
             * 
             * <strong>example:</strong>
             * <p>execution_count</p>
             */
            public Builder alias(String alias) {
                this.alias = alias;
                return this;
            }

            /**
             * <p>The time bucket field. Default value: event_time.</p>
             * 
             * <strong>example:</strong>
             * <p>account</p>
             */
            public Builder field(String field) {
                this.field = field;
                return this;
            }

            /**
             * <p>The time bucket interval. Valid values: 1m, 5m, 15m, 1h, 6h, and 1d.</p>
             * 
             * <strong>example:</strong>
             * <p>1h</p>
             */
            public Builder interval(String interval) {
                this.interval = interval;
                return this;
            }

            public TimeBucket build() {
                return new TimeBucket(this);
            } 

        } 

    }
}
