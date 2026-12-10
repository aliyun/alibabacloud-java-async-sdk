// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20190101.models;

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
 * {@link DescribeHybridMonitorTaskListResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeHybridMonitorTaskListResponseBody</p>
 */
public class DescribeHybridMonitorTaskListResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private String success;

    @com.aliyun.core.annotation.NameInMap("TaskList")
    private java.util.List<TaskList> taskList;

    @com.aliyun.core.annotation.NameInMap("Total")
    private Integer total;

    private DescribeHybridMonitorTaskListResponseBody(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.taskList = builder.taskList;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeHybridMonitorTaskListResponseBody create() {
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
     * @return message
     */
    public String getMessage() {
        return this.message;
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
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public String getSuccess() {
        return this.success;
    }

    /**
     * @return taskList
     */
    public java.util.List<TaskList> getTaskList() {
        return this.taskList;
    }

    /**
     * @return total
     */
    public Integer getTotal() {
        return this.total;
    }

    public static final class Builder {
        private String code; 
        private String message; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private String success; 
        private java.util.List<TaskList> taskList; 
        private Integer total; 

        private Builder() {
        } 

        private Builder(DescribeHybridMonitorTaskListResponseBody model) {
            this.code = model.code;
            this.message = model.message;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.success = model.success;
            this.taskList = model.taskList;
            this.total = model.total;
        } 

        /**
         * <p>The HTTP status code.</p>
         * <blockquote>
         * <p>A status code of 200 indicates that the operation was successful.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The returned message.</p>
         * <ul>
         * <li>If the operation is successful, success is returned.</li>
         * <li>If the operation fails, an error message is returned.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries returned per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>11145B76-566A-5D80-A8A3-FAD98D310079</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the operation was successful. Valid values:</p>
         * <ul>
         * <li><p>true: The operation was successful.</p>
         * </li>
         * <li><p>false: The operation failed.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(String success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The list of monitoring tasks.</p>
         */
        public Builder taskList(java.util.List<TaskList> taskList) {
            this.taskList = taskList;
            return this;
        }

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder total(Integer total) {
            this.total = total;
            return this;
        }

        public DescribeHybridMonitorTaskListResponseBody build() {
            return new DescribeHybridMonitorTaskListResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeHybridMonitorTaskListResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeHybridMonitorTaskListResponseBody</p>
     */
    public static class AttachLabels extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private AttachLabels(Builder builder) {
            this.name = builder.name;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AttachLabels create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String name; 
            private String value; 

            private Builder() {
            } 

            private Builder(AttachLabels model) {
                this.name = model.name;
                this.value = model.value;
            } 

            /**
             * <p>The tag key.</p>
             * 
             * <strong>example:</strong>
             * <p>key1</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The tag value.</p>
             * 
             * <strong>example:</strong>
             * <p>value1</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public AttachLabels build() {
                return new AttachLabels(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeHybridMonitorTaskListResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeHybridMonitorTaskListResponseBody</p>
     */
    public static class MatchExpress extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Function")
        private String function;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private MatchExpress(Builder builder) {
            this.function = builder.function;
            this.name = builder.name;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MatchExpress create() {
            return builder().build();
        }

        /**
         * @return function
         */
        public String getFunction() {
            return this.function;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String function; 
            private String name; 
            private String value; 

            private Builder() {
            } 

            private Builder(MatchExpress model) {
                this.function = model.function;
                this.name = model.name;
                this.value = model.value;
            } 

            /**
             * <p>The matching method for the instance name. Valid values:</p>
             * <ul>
             * <li>startWith: prefix match.</li>
             * <li>endWith: suffix match.</li>
             * <li>all: matches all.</li>
             * <li>equals: exact match.</li>
             * <li>contains: includes.</li>
             * <li>notContains: does not include.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>all</p>
             */
            public Builder function(String function) {
                this.function = function;
                return this;
            }

            /**
             * <p>The name of the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>name</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The value of the instance name.</p>
             * 
             * <strong>example:</strong>
             * <p>ECS_instance1</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public MatchExpress build() {
                return new MatchExpress(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeHybridMonitorTaskListResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeHybridMonitorTaskListResponseBody</p>
     */
    public static class Express extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Alias")
        private String alias;

        @com.aliyun.core.annotation.NameInMap("Express")
        private String express;

        private Express(Builder builder) {
            this.alias = builder.alias;
            this.express = builder.express;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Express create() {
            return builder().build();
        }

        /**
         * @return alias
         */
        public String getAlias() {
            return this.alias;
        }

        /**
         * @return express
         */
        public String getExpress() {
            return this.express;
        }

        public static final class Builder {
            private String alias; 
            private String express; 

            private Builder() {
            } 

            private Builder(Express model) {
                this.alias = model.alias;
                this.express = model.express;
            } 

            /**
             * <p>The alias of the arithmetic operation result of the extended fields in the SLS log statistical results.</p>
             * 
             * <strong>example:</strong>
             * <p>SuccRate</p>
             */
            public Builder alias(String alias) {
                this.alias = alias;
                return this;
            }

            /**
             * <p>The arithmetic operation result of the extended fields in the SLS log statistical results.</p>
             * 
             * <strong>example:</strong>
             * <p>success_count</p>
             */
            public Builder express(String express) {
                this.express = express;
                return this;
            }

            public Express build() {
                return new Express(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeHybridMonitorTaskListResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeHybridMonitorTaskListResponseBody</p>
     */
    public static class Filters extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Operator")
        private String operator;

        @com.aliyun.core.annotation.NameInMap("SLSKeyName")
        private String SLSKeyName;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Filters(Builder builder) {
            this.operator = builder.operator;
            this.SLSKeyName = builder.SLSKeyName;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Filters create() {
            return builder().build();
        }

        /**
         * @return operator
         */
        public String getOperator() {
            return this.operator;
        }

        /**
         * @return SLSKeyName
         */
        public String getSLSKeyName() {
            return this.SLSKeyName;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String operator; 
            private String SLSKeyName; 
            private String value; 

            private Builder() {
            } 

            private Builder(Filters model) {
                this.operator = model.operator;
                this.SLSKeyName = model.SLSKeyName;
                this.value = model.value;
            } 

            /**
             * <p>The filtering method for the parameter value in SLS logs. Valid values:</p>
             * <ul>
             * <li>contain: includes.</li>
             * <li>notContain: does not include.</li>
             * <li><blockquote>
             * <p>: greater than.</p>
             * </blockquote>
             * </li>
             * <li>&lt;: less than.</li>
             * <li>=: equal to.</li>
             * <li>!=: not equal to.</li>
             * <li><blockquote>
             * <p>=: greater than or equal to.</p>
             * </blockquote>
             * </li>
             * <li>&lt;=: less than or equal to.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>=</p>
             */
            public Builder operator(String operator) {
                this.operator = operator;
                return this;
            }

            /**
             * <p>The name of the parameter to be filtered in SLS logs.</p>
             * 
             * <strong>example:</strong>
             * <p>host</p>
             */
            public Builder SLSKeyName(String SLSKeyName) {
                this.SLSKeyName = SLSKeyName;
                return this;
            }

            /**
             * <p>The filtering value of the parameter in SLS logs.</p>
             * 
             * <strong>example:</strong>
             * <p>200</p>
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
     * {@link DescribeHybridMonitorTaskListResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeHybridMonitorTaskListResponseBody</p>
     */
    public static class Filter extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Filters")
        private java.util.List<Filters> filters;

        @com.aliyun.core.annotation.NameInMap("Relation")
        private String relation;

        private Filter(Builder builder) {
            this.filters = builder.filters;
            this.relation = builder.relation;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Filter create() {
            return builder().build();
        }

        /**
         * @return filters
         */
        public java.util.List<Filters> getFilters() {
            return this.filters;
        }

        /**
         * @return relation
         */
        public String getRelation() {
            return this.relation;
        }

        public static final class Builder {
            private java.util.List<Filters> filters; 
            private String relation; 

            private Builder() {
            } 

            private Builder(Filter model) {
                this.filters = model.filters;
                this.relation = model.relation;
            } 

            /**
             * <p>The filtering conditions for parameters in SLS logs.</p>
             */
            public Builder filters(java.util.List<Filters> filters) {
                this.filters = filters;
                return this;
            }

            /**
             * <p>The logical relationship between multiple parameter filtering conditions. Valid values:</p>
             * <ul>
             * <li>and: Logs are processed only when all filtering conditions are met. This is the default value.</li>
             * <li>or: Logs are processed when any filtering condition is met.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>and</p>
             */
            public Builder relation(String relation) {
                this.relation = relation;
                return this;
            }

            public Filter build() {
                return new Filter(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeHybridMonitorTaskListResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeHybridMonitorTaskListResponseBody</p>
     */
    public static class GroupBy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Alias")
        private String alias;

        @com.aliyun.core.annotation.NameInMap("SLSKeyName")
        private String SLSKeyName;

        private GroupBy(Builder builder) {
            this.alias = builder.alias;
            this.SLSKeyName = builder.SLSKeyName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static GroupBy create() {
            return builder().build();
        }

        /**
         * @return alias
         */
        public String getAlias() {
            return this.alias;
        }

        /**
         * @return SLSKeyName
         */
        public String getSLSKeyName() {
            return this.SLSKeyName;
        }

        public static final class Builder {
            private String alias; 
            private String SLSKeyName; 

            private Builder() {
            } 

            private Builder(GroupBy model) {
                this.alias = model.alias;
                this.SLSKeyName = model.SLSKeyName;
            } 

            /**
             * <p>The alias of the SLS log statistical result.</p>
             * 
             * <strong>example:</strong>
             * <p>ApiResult</p>
             */
            public Builder alias(String alias) {
                this.alias = alias;
                return this;
            }

            /**
             * <p>The name of the parameter for SLS log statistics.</p>
             * 
             * <strong>example:</strong>
             * <p>code</p>
             */
            public Builder SLSKeyName(String SLSKeyName) {
                this.SLSKeyName = SLSKeyName;
                return this;
            }

            public GroupBy build() {
                return new GroupBy(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeHybridMonitorTaskListResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeHybridMonitorTaskListResponseBody</p>
     */
    public static class Statistics extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Alias")
        private String alias;

        @com.aliyun.core.annotation.NameInMap("Function")
        private String function;

        @com.aliyun.core.annotation.NameInMap("Parameter1")
        private String parameter1;

        @com.aliyun.core.annotation.NameInMap("Parameter2")
        private String parameter2;

        @com.aliyun.core.annotation.NameInMap("SLSKeyName")
        private String SLSKeyName;

        private Statistics(Builder builder) {
            this.alias = builder.alias;
            this.function = builder.function;
            this.parameter1 = builder.parameter1;
            this.parameter2 = builder.parameter2;
            this.SLSKeyName = builder.SLSKeyName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Statistics create() {
            return builder().build();
        }

        /**
         * @return alias
         */
        public String getAlias() {
            return this.alias;
        }

        /**
         * @return function
         */
        public String getFunction() {
            return this.function;
        }

        /**
         * @return parameter1
         */
        public String getParameter1() {
            return this.parameter1;
        }

        /**
         * @return parameter2
         */
        public String getParameter2() {
            return this.parameter2;
        }

        /**
         * @return SLSKeyName
         */
        public String getSLSKeyName() {
            return this.SLSKeyName;
        }

        public static final class Builder {
            private String alias; 
            private String function; 
            private String parameter1; 
            private String parameter2; 
            private String SLSKeyName; 

            private Builder() {
            } 

            private Builder(Statistics model) {
                this.alias = model.alias;
                this.function = model.function;
                this.parameter1 = model.parameter1;
                this.parameter2 = model.parameter2;
                this.SLSKeyName = model.SLSKeyName;
            } 

            /**
             * <p>The alias of the SLS log statistical result.</p>
             * 
             * <strong>example:</strong>
             * <p>level_count</p>
             */
            public Builder alias(String alias) {
                this.alias = alias;
                return this;
            }

            /**
             * <p>The aggregation method used to process log data based on the selected statistical method within the calculation period. Valid values:</p>
             * <ul>
             * <li>count: counts the occurrences.</li>
             * <li>sum: calculates the sum.</li>
             * <li>avg: calculates the average value.</li>
             * <li>max: calculates the maximum value.</li>
             * <li>min: calculates the minimum value.</li>
             * <li>value: samples data within the period.</li>
             * <li>countps: calculates the average number of occurrences per second for a specified field within the statistical period.</li>
             * <li>sumps: calculates the average sum per second for a specified field within the statistical period.</li>
             * <li>distinct: counts the number of times a specified field appears after deduplication within the statistical period.</li>
             * <li>distribution: calculates the number of times a field value falls within a specific range.</li>
             * <li>percentile: calculates the percentile of a field value, such as P50.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>count</p>
             */
            public Builder function(String function) {
                this.function = function;
                return this;
            }

            /**
             * <p>The statistical value of SLS logs.</p>
             * <ul>
             * <li><p>If Function is distribution, this parameter specifies the lower limit of the statistical range. For example, to count the number of 2XX HTTP status codes, enter 200.</p>
             * </li>
             * <li><p>If Function is percentile, this parameter specifies the percentile of the statistical distribution. For example, 0.5 represents P50.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>200</p>
             */
            public Builder parameter1(String parameter1) {
                this.parameter1 = parameter1;
                return this;
            }

            /**
             * <p>The statistical value of SLS logs.</p>
             * <blockquote>
             * <p>This parameter is required only when Function is distribution. It specifies the upper limit of the statistical range. For example, to count the number of 2XX HTTP status codes, enter 299.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>299</p>
             */
            public Builder parameter2(String parameter2) {
                this.parameter2 = parameter2;
                return this;
            }

            /**
             * <p>The name of the parameter for SLS log statistics.</p>
             * 
             * <strong>example:</strong>
             * <p>name</p>
             */
            public Builder SLSKeyName(String SLSKeyName) {
                this.SLSKeyName = SLSKeyName;
                return this;
            }

            public Statistics build() {
                return new Statistics(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeHybridMonitorTaskListResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeHybridMonitorTaskListResponseBody</p>
     */
    public static class SLSProcessConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Express")
        private java.util.List<Express> express;

        @com.aliyun.core.annotation.NameInMap("Filter")
        private Filter filter;

        @com.aliyun.core.annotation.NameInMap("GroupBy")
        private java.util.List<GroupBy> groupBy;

        @com.aliyun.core.annotation.NameInMap("Statistics")
        private java.util.List<Statistics> statistics;

        private SLSProcessConfig(Builder builder) {
            this.express = builder.express;
            this.filter = builder.filter;
            this.groupBy = builder.groupBy;
            this.statistics = builder.statistics;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SLSProcessConfig create() {
            return builder().build();
        }

        /**
         * @return express
         */
        public java.util.List<Express> getExpress() {
            return this.express;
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
        public java.util.List<GroupBy> getGroupBy() {
            return this.groupBy;
        }

        /**
         * @return statistics
         */
        public java.util.List<Statistics> getStatistics() {
            return this.statistics;
        }

        public static final class Builder {
            private java.util.List<Express> express; 
            private Filter filter; 
            private java.util.List<GroupBy> groupBy; 
            private java.util.List<Statistics> statistics; 

            private Builder() {
            } 

            private Builder(SLSProcessConfig model) {
                this.express = model.express;
                this.filter = model.filter;
                this.groupBy = model.groupBy;
                this.statistics = model.statistics;
            } 

            /**
             * <p>The arithmetic operation result of the extended fields in the SLS log statistical results.</p>
             */
            public Builder express(java.util.List<Express> express) {
                this.express = express;
                return this;
            }

            /**
             * <p>The filtering conditions for parameters in SLS logs.</p>
             */
            public Builder filter(Filter filter) {
                this.filter = filter;
                return this;
            }

            /**
             * <p>Aggregates data by dimension, which is equivalent to the GROUP BY clause in SQL.</p>
             */
            public Builder groupBy(java.util.List<GroupBy> groupBy) {
                this.groupBy = groupBy;
                return this;
            }

            /**
             * <p>The statistical method for SLS logs.</p>
             */
            public Builder statistics(java.util.List<Statistics> statistics) {
                this.statistics = statistics;
                return this;
            }

            public SLSProcessConfig build() {
                return new SLSProcessConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeHybridMonitorTaskListResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeHybridMonitorTaskListResponseBody</p>
     */
    public static class TaskList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AttachLabels")
        private java.util.List<AttachLabels> attachLabels;

        @com.aliyun.core.annotation.NameInMap("CollectInterval")
        private Integer collectInterval;

        @com.aliyun.core.annotation.NameInMap("CollectTargetEndpoint")
        private String collectTargetEndpoint;

        @com.aliyun.core.annotation.NameInMap("CollectTargetPath")
        private String collectTargetPath;

        @com.aliyun.core.annotation.NameInMap("CollectTargetType")
        private String collectTargetType;

        @com.aliyun.core.annotation.NameInMap("CollectTimout")
        private Integer collectTimout;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("ExtraInfo")
        private String extraInfo;

        @com.aliyun.core.annotation.NameInMap("GroupId")
        private String groupId;

        @com.aliyun.core.annotation.NameInMap("Instances")
        private java.util.List<String> instances;

        @com.aliyun.core.annotation.NameInMap("LogFilePath")
        private String logFilePath;

        @com.aliyun.core.annotation.NameInMap("LogProcess")
        private String logProcess;

        @com.aliyun.core.annotation.NameInMap("LogSample")
        private String logSample;

        @com.aliyun.core.annotation.NameInMap("LogSplit")
        private String logSplit;

        @com.aliyun.core.annotation.NameInMap("MatchExpress")
        private java.util.List<MatchExpress> matchExpress;

        @com.aliyun.core.annotation.NameInMap("MatchExpressRelation")
        private String matchExpressRelation;

        @com.aliyun.core.annotation.NameInMap("Namespace")
        private String namespace;

        @com.aliyun.core.annotation.NameInMap("NetworkType")
        private String networkType;

        @com.aliyun.core.annotation.NameInMap("SLSProcess")
        private String SLSProcess;

        @com.aliyun.core.annotation.NameInMap("SLSProcessConfig")
        private SLSProcessConfig SLSProcessConfig;

        @com.aliyun.core.annotation.NameInMap("TargetUserId")
        private String targetUserId;

        @com.aliyun.core.annotation.NameInMap("TaskId")
        private String taskId;

        @com.aliyun.core.annotation.NameInMap("TaskName")
        private String taskName;

        @com.aliyun.core.annotation.NameInMap("TaskType")
        private String taskType;

        @com.aliyun.core.annotation.NameInMap("UploadRegion")
        private String uploadRegion;

        @com.aliyun.core.annotation.NameInMap("YARMConfig")
        private String YARMConfig;

        private TaskList(Builder builder) {
            this.attachLabels = builder.attachLabels;
            this.collectInterval = builder.collectInterval;
            this.collectTargetEndpoint = builder.collectTargetEndpoint;
            this.collectTargetPath = builder.collectTargetPath;
            this.collectTargetType = builder.collectTargetType;
            this.collectTimout = builder.collectTimout;
            this.createTime = builder.createTime;
            this.description = builder.description;
            this.extraInfo = builder.extraInfo;
            this.groupId = builder.groupId;
            this.instances = builder.instances;
            this.logFilePath = builder.logFilePath;
            this.logProcess = builder.logProcess;
            this.logSample = builder.logSample;
            this.logSplit = builder.logSplit;
            this.matchExpress = builder.matchExpress;
            this.matchExpressRelation = builder.matchExpressRelation;
            this.namespace = builder.namespace;
            this.networkType = builder.networkType;
            this.SLSProcess = builder.SLSProcess;
            this.SLSProcessConfig = builder.SLSProcessConfig;
            this.targetUserId = builder.targetUserId;
            this.taskId = builder.taskId;
            this.taskName = builder.taskName;
            this.taskType = builder.taskType;
            this.uploadRegion = builder.uploadRegion;
            this.YARMConfig = builder.YARMConfig;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TaskList create() {
            return builder().build();
        }

        /**
         * @return attachLabels
         */
        public java.util.List<AttachLabels> getAttachLabels() {
            return this.attachLabels;
        }

        /**
         * @return collectInterval
         */
        public Integer getCollectInterval() {
            return this.collectInterval;
        }

        /**
         * @return collectTargetEndpoint
         */
        public String getCollectTargetEndpoint() {
            return this.collectTargetEndpoint;
        }

        /**
         * @return collectTargetPath
         */
        public String getCollectTargetPath() {
            return this.collectTargetPath;
        }

        /**
         * @return collectTargetType
         */
        public String getCollectTargetType() {
            return this.collectTargetType;
        }

        /**
         * @return collectTimout
         */
        public Integer getCollectTimout() {
            return this.collectTimout;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return extraInfo
         */
        public String getExtraInfo() {
            return this.extraInfo;
        }

        /**
         * @return groupId
         */
        public String getGroupId() {
            return this.groupId;
        }

        /**
         * @return instances
         */
        public java.util.List<String> getInstances() {
            return this.instances;
        }

        /**
         * @return logFilePath
         */
        public String getLogFilePath() {
            return this.logFilePath;
        }

        /**
         * @return logProcess
         */
        public String getLogProcess() {
            return this.logProcess;
        }

        /**
         * @return logSample
         */
        public String getLogSample() {
            return this.logSample;
        }

        /**
         * @return logSplit
         */
        public String getLogSplit() {
            return this.logSplit;
        }

        /**
         * @return matchExpress
         */
        public java.util.List<MatchExpress> getMatchExpress() {
            return this.matchExpress;
        }

        /**
         * @return matchExpressRelation
         */
        public String getMatchExpressRelation() {
            return this.matchExpressRelation;
        }

        /**
         * @return namespace
         */
        public String getNamespace() {
            return this.namespace;
        }

        /**
         * @return networkType
         */
        public String getNetworkType() {
            return this.networkType;
        }

        /**
         * @return SLSProcess
         */
        public String getSLSProcess() {
            return this.SLSProcess;
        }

        /**
         * @return SLSProcessConfig
         */
        public SLSProcessConfig getSLSProcessConfig() {
            return this.SLSProcessConfig;
        }

        /**
         * @return targetUserId
         */
        public String getTargetUserId() {
            return this.targetUserId;
        }

        /**
         * @return taskId
         */
        public String getTaskId() {
            return this.taskId;
        }

        /**
         * @return taskName
         */
        public String getTaskName() {
            return this.taskName;
        }

        /**
         * @return taskType
         */
        public String getTaskType() {
            return this.taskType;
        }

        /**
         * @return uploadRegion
         */
        public String getUploadRegion() {
            return this.uploadRegion;
        }

        /**
         * @return YARMConfig
         */
        public String getYARMConfig() {
            return this.YARMConfig;
        }

        public static final class Builder {
            private java.util.List<AttachLabels> attachLabels; 
            private Integer collectInterval; 
            private String collectTargetEndpoint; 
            private String collectTargetPath; 
            private String collectTargetType; 
            private Integer collectTimout; 
            private String createTime; 
            private String description; 
            private String extraInfo; 
            private String groupId; 
            private java.util.List<String> instances; 
            private String logFilePath; 
            private String logProcess; 
            private String logSample; 
            private String logSplit; 
            private java.util.List<MatchExpress> matchExpress; 
            private String matchExpressRelation; 
            private String namespace; 
            private String networkType; 
            private String SLSProcess; 
            private SLSProcessConfig SLSProcessConfig; 
            private String targetUserId; 
            private String taskId; 
            private String taskName; 
            private String taskType; 
            private String uploadRegion; 
            private String YARMConfig; 

            private Builder() {
            } 

            private Builder(TaskList model) {
                this.attachLabels = model.attachLabels;
                this.collectInterval = model.collectInterval;
                this.collectTargetEndpoint = model.collectTargetEndpoint;
                this.collectTargetPath = model.collectTargetPath;
                this.collectTargetType = model.collectTargetType;
                this.collectTimout = model.collectTimout;
                this.createTime = model.createTime;
                this.description = model.description;
                this.extraInfo = model.extraInfo;
                this.groupId = model.groupId;
                this.instances = model.instances;
                this.logFilePath = model.logFilePath;
                this.logProcess = model.logProcess;
                this.logSample = model.logSample;
                this.logSplit = model.logSplit;
                this.matchExpress = model.matchExpress;
                this.matchExpressRelation = model.matchExpressRelation;
                this.namespace = model.namespace;
                this.networkType = model.networkType;
                this.SLSProcess = model.SLSProcess;
                this.SLSProcessConfig = model.SLSProcessConfig;
                this.targetUserId = model.targetUserId;
                this.taskId = model.taskId;
                this.taskName = model.taskName;
                this.taskType = model.taskType;
                this.uploadRegion = model.uploadRegion;
                this.YARMConfig = model.YARMConfig;
            } 

            /**
             * <p>The tags of the monitoring task.</p>
             */
            public Builder attachLabels(java.util.List<AttachLabels> attachLabels) {
                this.attachLabels = attachLabels;
                return this;
            }

            /**
             * <p>The interval at which the CloudMonitor agent collects host monitoring data. Valid values:</p>
             * <ul>
             * <li>15</li>
             * <li>30</li>
             * <li>60</li>
             * </ul>
             * <p>Unit: seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>60</p>
             */
            public Builder collectInterval(Integer collectInterval) {
                this.collectInterval = collectInterval;
                return this;
            }

            /**
             * <p>The endpoint from which the CloudMonitor agent collects host monitoring data.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="http://localhost">http://localhost</a></p>
             */
            public Builder collectTargetEndpoint(String collectTargetEndpoint) {
                this.collectTargetEndpoint = collectTargetEndpoint;
                return this;
            }

            /**
             * <p>The relative path used by the CloudMonitor agent for data collection.</p>
             * 
             * <strong>example:</strong>
             * <p>/metrics</p>
             */
            public Builder collectTargetPath(String collectTargetPath) {
                this.collectTargetPath = collectTargetPath;
                return this;
            }

            /**
             * <p>The type of the collection target, such as Spring, Tomcat, Nginx, Tengine, JVM, Redis, and MySQL.</p>
             * 
             * <strong>example:</strong>
             * <p>nginx</p>
             */
            public Builder collectTargetType(String collectTargetType) {
                this.collectTargetType = collectTargetType;
                return this;
            }

            /**
             * <p>The timeout period for the CloudMonitor agent to collect host monitoring data. Valid values:</p>
             * <ul>
             * <li>0</li>
             * <li>15</li>
             * <li>30</li>
             * <li>60</li>
             * </ul>
             * <p>Unit: seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>15</p>
             */
            public Builder collectTimout(Integer collectTimout) {
                this.collectTimout = collectTimout;
                return this;
            }

            /**
             * <p>The timestamp when the monitoring task was created.</p>
             * <p>Unit: milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1639382496000</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The description of the monitoring task.</p>
             * 
             * <strong>example:</strong>
             * <p>aliyun</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The additional information of the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder extraInfo(String extraInfo) {
                this.extraInfo = extraInfo;
                return this;
            }

            /**
             * <p>The ID of the application group.</p>
             * 
             * <strong>example:</strong>
             * <p>3607****</p>
             */
            public Builder groupId(String groupId) {
                this.groupId = groupId;
                return this;
            }

            /**
             * <p>The list of instances from which monitoring data is collected in batches.</p>
             */
            public Builder instances(java.util.List<String> instances) {
                this.instances = instances;
                return this;
            }

            /**
             * LogFilePath.
             */
            public Builder logFilePath(String logFilePath) {
                this.logFilePath = logFilePath;
                return this;
            }

            /**
             * <p>The calculation method for local log monitoring.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;metric&quot;: &quot;metric1&quot;,&quot;filters&quot;: [{&quot;column&quot;: &quot;filed2&quot;,&quot;type&quot;: &quot;include&quot;,&quot;values&quot;: [&quot;222222&quot;]}],&quot;groupBys&quot;: [{&quot;column&quot;: &quot;filed3&quot;,&quot;name&quot;: &quot;filed3&quot;}],&quot;calculates&quot;: [{&quot;column&quot;: &quot;field1&quot;,&quot;name&quot;: &quot;avg&quot;,&quot;type&quot;: &quot;avg&quot;}]},{&quot;metric&quot;: &quot;metric2&quot;,&quot;filters&quot;: [{&quot;column&quot;: &quot;field1&quot;,&quot;type&quot;: &quot;include&quot;,&quot;values&quot;: [&quot;11111&quot;]}],&quot;groupBys&quot;: [{&quot;column&quot;: &quot;filed2&quot;,&quot;name&quot;: &quot;filed2&quot;}],&quot;calculates&quot;: [{&quot;column&quot;: &quot;field1&quot;,&quot;name&quot;: &quot;avg&quot;,&quot;type&quot;: &quot;avg&quot;}]}]</p>
             */
            public Builder logProcess(String logProcess) {
                this.logProcess = logProcess;
                return this;
            }

            /**
             * <p>The sample of local log data.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;logContent&quot;:&quot;100.116.134.26 1119 - [13/Aug/2019:16:55:46 +0800] POST metrichub-cn-hongkong.aliyun.com /agent/metrics/putLines 200 0 &quot;-&quot; &quot;127.0.0.1:7001&quot; &quot;Go-http-client/1.1&quot; &quot;-&quot; &quot;-&quot; &quot;0a98a21a15656865460656276e&quot;&quot;,&quot;addData&quot;:{&quot;field1&quot;:[&quot;1119&quot;,&quot;1119&quot;],&quot;filed2&quot;:[&quot;POSTx&quot;,&quot;POST&quot;],&quot;filed3&quot;:[&quot;true&quot;,&quot;200&quot;]}}</p>
             */
            public Builder logSample(String logSample) {
                this.logSample = logSample;
                return this;
            }

            /**
             * <p>The splitting results of binary log data based on different matching modes.</p>
             * <blockquote>
             * <p>The matching modes for binary log data include the full regex mode, delimiter mode, and JSON mode.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>{&quot;type&quot;: &quot;regex&quot;,&quot;regex&quot;: &quot;\d+\.\d+\.\d+\.\d+\s+(\d+)\s+\S+\s+[\d+/\S+/\d+:\d+:\d+:\d+\s+\+\d+\]\s+(\S+)\s+\S+\s+/\S+/\S+/\S+\s+(\d+)&quot;,&quot;columns&quot;: [{&quot;name&quot;: &quot;field1&quot;},{&quot;name&quot;: &quot;filed2&quot;,&quot;translate&quot;: {&quot;default&quot;: &quot;-&quot;,&quot;mappings&quot;: [{&quot;from&quot;: &quot;(\w+)&quot;,&quot;to&quot;: &quot;$1x&quot;,&quot;type&quot;: &quot;regex&quot;}]}},{&quot;name&quot;: &quot;filed3&quot;,&quot;translate&quot;: {&quot;default&quot;: &quot;-&quot;,&quot;mappings&quot;: [{&quot;from&quot;: &quot;NumberRange(100,300)&quot;,&quot;to&quot;: &quot;true&quot;,&quot;type&quot;: &quot;function&quot;}]}}]}</p>
             */
            public Builder logSplit(String logSplit) {
                this.logSplit = logSplit;
                return this;
            }

            /**
             * <p>The matching conditions for instances in the application group.</p>
             */
            public Builder matchExpress(java.util.List<MatchExpress> matchExpress) {
                this.matchExpress = matchExpress;
                return this;
            }

            /**
             * <p>The logical relationship between the instance filtering conditions of the monitoring task. Valid values:</p>
             * <ul>
             * <li>or: OR.</li>
             * <li>and: AND.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>or</p>
             */
            public Builder matchExpressRelation(String matchExpressRelation) {
                this.matchExpressRelation = matchExpressRelation;
                return this;
            }

            /**
             * <p>The namespace to which the host belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>aliyun</p>
             */
            public Builder namespace(String namespace) {
                this.namespace = namespace;
                return this;
            }

            /**
             * <p>The network type of the host. Valid values:</p>
             * <ul>
             * <li>vpc: Virtual Private Cloud (VPC).</li>
             * <li>Internet: Internet.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>vpc</p>
             */
            public Builder networkType(String networkType) {
                this.networkType = networkType;
                return this;
            }

            /**
             * <p>The configuration information of Simple Log Service (SLS) log data.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;express&quot;: [],&quot;filter&quot;: {&quot;filters&quot;: [{&quot;key&quot;: &quot;task_type&quot;,&quot;operator&quot;: &quot;=&quot;,&quot;value&quot;: &quot;1&quot;}]},&quot;groupby&quot;: [{&quot;alias&quot;: &quot;isp&quot;,&quot;key&quot;: &quot;isp&quot;,&quot;sqlKey&quot;: &quot;t.<code>isp</code>&quot;,&quot;valueKey&quot;: &quot;isp&quot;}],&quot;interval&quot;: 60,&quot;labels&quot;: [{&quot;name&quot;: &quot;<strong>cms_app</strong>&quot;,&quot;type&quot;: 0,&quot;value&quot;: &quot;sitemonitor&quot;}],&quot;statistics&quot;: [{&quot;alias&quot;: &quot;http_dns_time_avg&quot;,&quot;function&quot;: &quot;avg&quot;,&quot;key&quot;: &quot;http_dns_time&quot;}]}</p>
             */
            public Builder SLSProcess(String SLSProcess) {
                this.SLSProcess = SLSProcess;
                return this;
            }

            /**
             * <p>The SLS log configuration.</p>
             * <blockquote>
             * <p>This parameter is returned only when TaskType is aliyun_sls.</p>
             * </blockquote>
             */
            public Builder SLSProcessConfig(SLSProcessConfig SLSProcessConfig) {
                this.SLSProcessConfig = SLSProcessConfig;
                return this;
            }

            /**
             * <p>The ID of the member.</p>
             * <blockquote>
             * <p>This parameter is returned only when you use a management account to call this operation.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>120886317861****</p>
             */
            public Builder targetUserId(String targetUserId) {
                this.targetUserId = targetUserId;
                return this;
            }

            /**
             * <p>The ID of the monitoring task.</p>
             * 
             * <strong>example:</strong>
             * <p>36****</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            /**
             * <p>The name of the monitoring task.</p>
             * 
             * <strong>example:</strong>
             * <p>aliyun_task</p>
             */
            public Builder taskName(String taskName) {
                this.taskName = taskName;
                return this;
            }

            /**
             * <p>The type of the monitoring task. Valid values:</p>
             * <ul>
             * <li>aliyun_fc: data import tasks for Alibaba Cloud services.</li>
             * <li>aliyun_sls: metrics for Simple Log Service (SLS) logs.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>aliyun_sls</p>
             */
            public Builder taskType(String taskType) {
                this.taskType = taskType;
                return this;
            }

            /**
             * <p>The region to which the host belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder uploadRegion(String uploadRegion) {
                this.uploadRegion = uploadRegion;
                return this;
            }

            /**
             * <p>The configuration file of the Alibaba Cloud service that is connected to Hybrid Cloud Monitoring.</p>
             * <ul>
             * <li>namespace: the namespace of the Alibaba Cloud service.</li>
             * <li>metric_list: the metrics of the Alibaba Cloud service.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>products:- namespace: acs_ecs_dashboard metric_info: - metric_list: - cpu_total</p>
             */
            public Builder YARMConfig(String YARMConfig) {
                this.YARMConfig = YARMConfig;
                return this;
            }

            public TaskList build() {
                return new TaskList(this);
            } 

        } 

    }
}
