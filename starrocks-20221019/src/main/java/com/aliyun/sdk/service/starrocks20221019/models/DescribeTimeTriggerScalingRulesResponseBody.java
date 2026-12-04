// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.starrocks20221019.models;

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
 * {@link DescribeTimeTriggerScalingRulesResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeTimeTriggerScalingRulesResponseBody</p>
 */
public class DescribeTimeTriggerScalingRulesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessDeniedDetail")
    private String accessDeniedDetail;

    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("ErrCode")
    private String errCode;

    @com.aliyun.core.annotation.NameInMap("ErrMessage")
    private String errMessage;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("previewWindows")
    private java.util.List<PreviewWindows> previewWindows;

    private DescribeTimeTriggerScalingRulesResponseBody(Builder builder) {
        this.accessDeniedDetail = builder.accessDeniedDetail;
        this.data = builder.data;
        this.errCode = builder.errCode;
        this.errMessage = builder.errMessage;
        this.httpStatusCode = builder.httpStatusCode;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.previewWindows = builder.previewWindows;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeTimeTriggerScalingRulesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessDeniedDetail
     */
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    /**
     * @return data
     */
    public java.util.List<Data> getData() {
        return this.data;
    }

    /**
     * @return errCode
     */
    public String getErrCode() {
        return this.errCode;
    }

    /**
     * @return errMessage
     */
    public String getErrMessage() {
        return this.errMessage;
    }

    /**
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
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
     * @return previewWindows
     */
    public java.util.List<PreviewWindows> getPreviewWindows() {
        return this.previewWindows;
    }

    public static final class Builder {
        private String accessDeniedDetail; 
        private java.util.List<Data> data; 
        private String errCode; 
        private String errMessage; 
        private Integer httpStatusCode; 
        private String requestId; 
        private Boolean success; 
        private java.util.List<PreviewWindows> previewWindows; 

        private Builder() {
        } 

        private Builder(DescribeTimeTriggerScalingRulesResponseBody model) {
            this.accessDeniedDetail = model.accessDeniedDetail;
            this.data = model.data;
            this.errCode = model.errCode;
            this.errMessage = model.errMessage;
            this.httpStatusCode = model.httpStatusCode;
            this.requestId = model.requestId;
            this.success = model.success;
            this.previewWindows = model.previewWindows;
        } 

        /**
         * <p>The details of the permission check failure.</p>
         * 
         * <strong>example:</strong>
         * <p>{     &quot;PolicyType&quot;: &quot;AccountLevelIdentityBasedPolicy&quot;,     &quot;AuthPrincipalOwnerId&quot;: &quot;xxx&quot;,     &quot;EncodedDiagnosticMessage&quot;: &quot;xxx&quot;,     &quot;AuthPrincipalType&quot;: &quot;xxx&quot;,     &quot;AuthPrincipalDisplayName&quot;: &quot;xxx&quot;,     &quot;NoPermissionType&quot;: &quot;ImplicitDeny&quot;,     &quot;AuthAction&quot;: &quot;sr:xxx&quot;   }</p>
         */
        public Builder accessDeniedDetail(String accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
        }

        /**
         * <p>The returned data.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>InvalidParams</p>
         */
        public Builder errCode(String errCode) {
            this.errCode = errCode;
            return this;
        }

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>Invalid params: [instance not exists].</p>
         */
        public Builder errMessage(String errMessage) {
            this.errMessage = errMessage;
            return this;
        }

        /**
         * <p>The HTTP status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>32A44F0D-BFF6-5664-999A-218BBDE7****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The list of preview windows returned in chronological order.</p>
         */
        public Builder previewWindows(java.util.List<PreviewWindows> previewWindows) {
            this.previewWindows = previewWindows;
            return this;
        }

        public DescribeTimeTriggerScalingRulesResponseBody build() {
            return new DescribeTimeTriggerScalingRulesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeTimeTriggerScalingRulesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeTimeTriggerScalingRulesResponseBody</p>
     */
    public static class ScalingInRule extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Day")
        private Integer day;

        @com.aliyun.core.annotation.NameInMap("Hour")
        private Integer hour;

        @com.aliyun.core.annotation.NameInMap("Minute")
        private Integer minute;

        @com.aliyun.core.annotation.NameInMap("Month")
        private Integer month;

        @com.aliyun.core.annotation.NameInMap("RecurrenceInterval")
        private Integer recurrenceInterval;

        @com.aliyun.core.annotation.NameInMap("RecurrenceType")
        private String recurrenceType;

        @com.aliyun.core.annotation.NameInMap("RecurrenceValues")
        private java.util.List<String> recurrenceValues;

        @com.aliyun.core.annotation.NameInMap("Second")
        private Integer second;

        @com.aliyun.core.annotation.NameInMap("Year")
        private Integer year;

        private ScalingInRule(Builder builder) {
            this.day = builder.day;
            this.hour = builder.hour;
            this.minute = builder.minute;
            this.month = builder.month;
            this.recurrenceInterval = builder.recurrenceInterval;
            this.recurrenceType = builder.recurrenceType;
            this.recurrenceValues = builder.recurrenceValues;
            this.second = builder.second;
            this.year = builder.year;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ScalingInRule create() {
            return builder().build();
        }

        /**
         * @return day
         */
        public Integer getDay() {
            return this.day;
        }

        /**
         * @return hour
         */
        public Integer getHour() {
            return this.hour;
        }

        /**
         * @return minute
         */
        public Integer getMinute() {
            return this.minute;
        }

        /**
         * @return month
         */
        public Integer getMonth() {
            return this.month;
        }

        /**
         * @return recurrenceInterval
         */
        public Integer getRecurrenceInterval() {
            return this.recurrenceInterval;
        }

        /**
         * @return recurrenceType
         */
        public String getRecurrenceType() {
            return this.recurrenceType;
        }

        /**
         * @return recurrenceValues
         */
        public java.util.List<String> getRecurrenceValues() {
            return this.recurrenceValues;
        }

        /**
         * @return second
         */
        public Integer getSecond() {
            return this.second;
        }

        /**
         * @return year
         */
        public Integer getYear() {
            return this.year;
        }

        public static final class Builder {
            private Integer day; 
            private Integer hour; 
            private Integer minute; 
            private Integer month; 
            private Integer recurrenceInterval; 
            private String recurrenceType; 
            private java.util.List<String> recurrenceValues; 
            private Integer second; 
            private Integer year; 

            private Builder() {
            } 

            private Builder(ScalingInRule model) {
                this.day = model.day;
                this.hour = model.hour;
                this.minute = model.minute;
                this.month = model.month;
                this.recurrenceInterval = model.recurrenceInterval;
                this.recurrenceType = model.recurrenceType;
                this.recurrenceValues = model.recurrenceValues;
                this.second = model.second;
                this.year = model.year;
            } 

            /**
             * <p>The day of the execution time.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder day(Integer day) {
                this.day = day;
                return this;
            }

            /**
             * <p>The hour of the execution time.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder hour(Integer hour) {
                this.hour = hour;
                return this;
            }

            /**
             * <p>The minute of the execution time.</p>
             * 
             * <strong>example:</strong>
             * <p>24</p>
             */
            public Builder minute(Integer minute) {
                this.minute = minute;
                return this;
            }

            /**
             * <p>The month of the execution time.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder month(Integer month) {
                this.month = month;
                return this;
            }

            /**
             * <p>The trigger interval. The semantics vary based on the RecurrenceType:</p>
             * <ul>
             * <li>DAILY: the execution interval in days</li>
             * <li>WEEKLY: the execution interval in weeks</li>
             * <li>MONTHLY: the execution interval in months</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder recurrenceInterval(Integer recurrenceInterval) {
                this.recurrenceInterval = recurrenceInterval;
                return this;
            }

            /**
             * <p>The trigger method. Valid values:</p>
             * <ul>
             * <li>ONCE: one-time</li>
             * <li>DAILY: daily</li>
             * <li>WEEKLY: weekly</li>
             * <li>MONTHLY: monthly</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ONCE</p>
             */
            public Builder recurrenceType(String recurrenceType) {
                this.recurrenceType = recurrenceType;
                return this;
            }

            /**
             * <p>The trigger values. The semantics vary based on the RecurrenceType:</p>
             * <ul>
             * <li>WEEKLY: the days of the week on which the rule is executed</li>
             * <li>MONTHLY: the days of the month on which the rule is executed</li>
             * </ul>
             */
            public Builder recurrenceValues(java.util.List<String> recurrenceValues) {
                this.recurrenceValues = recurrenceValues;
                return this;
            }

            /**
             * <p>The second of the execution time.</p>
             * 
             * <strong>example:</strong>
             * <p>30</p>
             */
            public Builder second(Integer second) {
                this.second = second;
                return this;
            }

            /**
             * <p>The year of the execution time.</p>
             * 
             * <strong>example:</strong>
             * <p>2025</p>
             */
            public Builder year(Integer year) {
                this.year = year;
                return this;
            }

            public ScalingInRule build() {
                return new ScalingInRule(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeTimeTriggerScalingRulesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeTimeTriggerScalingRulesResponseBody</p>
     */
    public static class ScalingOutRule extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Day")
        private Integer day;

        @com.aliyun.core.annotation.NameInMap("Hour")
        private Integer hour;

        @com.aliyun.core.annotation.NameInMap("Minute")
        private Integer minute;

        @com.aliyun.core.annotation.NameInMap("Month")
        private Integer month;

        @com.aliyun.core.annotation.NameInMap("RecurrenceInterval")
        private Integer recurrenceInterval;

        @com.aliyun.core.annotation.NameInMap("RecurrenceType")
        private String recurrenceType;

        @com.aliyun.core.annotation.NameInMap("RecurrenceValues")
        private java.util.List<String> recurrenceValues;

        @com.aliyun.core.annotation.NameInMap("Second")
        private Integer second;

        @com.aliyun.core.annotation.NameInMap("Year")
        private Integer year;

        private ScalingOutRule(Builder builder) {
            this.day = builder.day;
            this.hour = builder.hour;
            this.minute = builder.minute;
            this.month = builder.month;
            this.recurrenceInterval = builder.recurrenceInterval;
            this.recurrenceType = builder.recurrenceType;
            this.recurrenceValues = builder.recurrenceValues;
            this.second = builder.second;
            this.year = builder.year;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ScalingOutRule create() {
            return builder().build();
        }

        /**
         * @return day
         */
        public Integer getDay() {
            return this.day;
        }

        /**
         * @return hour
         */
        public Integer getHour() {
            return this.hour;
        }

        /**
         * @return minute
         */
        public Integer getMinute() {
            return this.minute;
        }

        /**
         * @return month
         */
        public Integer getMonth() {
            return this.month;
        }

        /**
         * @return recurrenceInterval
         */
        public Integer getRecurrenceInterval() {
            return this.recurrenceInterval;
        }

        /**
         * @return recurrenceType
         */
        public String getRecurrenceType() {
            return this.recurrenceType;
        }

        /**
         * @return recurrenceValues
         */
        public java.util.List<String> getRecurrenceValues() {
            return this.recurrenceValues;
        }

        /**
         * @return second
         */
        public Integer getSecond() {
            return this.second;
        }

        /**
         * @return year
         */
        public Integer getYear() {
            return this.year;
        }

        public static final class Builder {
            private Integer day; 
            private Integer hour; 
            private Integer minute; 
            private Integer month; 
            private Integer recurrenceInterval; 
            private String recurrenceType; 
            private java.util.List<String> recurrenceValues; 
            private Integer second; 
            private Integer year; 

            private Builder() {
            } 

            private Builder(ScalingOutRule model) {
                this.day = model.day;
                this.hour = model.hour;
                this.minute = model.minute;
                this.month = model.month;
                this.recurrenceInterval = model.recurrenceInterval;
                this.recurrenceType = model.recurrenceType;
                this.recurrenceValues = model.recurrenceValues;
                this.second = model.second;
                this.year = model.year;
            } 

            /**
             * <p>The day of the execution time.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder day(Integer day) {
                this.day = day;
                return this;
            }

            /**
             * <p>The hour of the execution time.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder hour(Integer hour) {
                this.hour = hour;
                return this;
            }

            /**
             * <p>The minute of the execution time.</p>
             * 
             * <strong>example:</strong>
             * <p>30</p>
             */
            public Builder minute(Integer minute) {
                this.minute = minute;
                return this;
            }

            /**
             * <p>The month of the execution time.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder month(Integer month) {
                this.month = month;
                return this;
            }

            /**
             * <p>The trigger interval. The semantics vary based on the RecurrenceType:</p>
             * <ul>
             * <li>DAILY: the execution interval in days</li>
             * <li>WEEKLY: the execution interval in weeks</li>
             * <li>MONTHLY: the execution interval in months</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder recurrenceInterval(Integer recurrenceInterval) {
                this.recurrenceInterval = recurrenceInterval;
                return this;
            }

            /**
             * <p>The trigger method. Valid values:</p>
             * <ul>
             * <li>ONCE: one-time</li>
             * <li>DAILY: daily</li>
             * <li>WEEKLY: weekly</li>
             * <li>MONTHLY: monthly</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ONCE</p>
             */
            public Builder recurrenceType(String recurrenceType) {
                this.recurrenceType = recurrenceType;
                return this;
            }

            /**
             * <p>The trigger values. The semantics vary based on the RecurrenceType:</p>
             * <ul>
             * <li>WEEKLY: the days of the week on which the rule is executed</li>
             * <li>MONTHLY: the days of the month on which the rule is executed</li>
             * </ul>
             */
            public Builder recurrenceValues(java.util.List<String> recurrenceValues) {
                this.recurrenceValues = recurrenceValues;
                return this;
            }

            /**
             * <p>The second of the execution time.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder second(Integer second) {
                this.second = second;
                return this;
            }

            /**
             * <p>The year of the execution time.</p>
             * 
             * <strong>example:</strong>
             * <p>2024</p>
             */
            public Builder year(Integer year) {
                this.year = year;
                return this;
            }

            public ScalingOutRule build() {
                return new ScalingOutRule(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeTimeTriggerScalingRulesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeTimeTriggerScalingRulesResponseBody</p>
     */
    public static class Duration extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("unit")
        private String unit;

        @com.aliyun.core.annotation.NameInMap("value")
        private Long value;

        private Duration(Builder builder) {
            this.unit = builder.unit;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Duration create() {
            return builder().build();
        }

        /**
         * @return unit
         */
        public String getUnit() {
            return this.unit;
        }

        /**
         * @return value
         */
        public Long getValue() {
            return this.value;
        }

        public static final class Builder {
            private String unit; 
            private Long value; 

            private Builder() {
            } 

            private Builder(Duration model) {
                this.unit = model.unit;
                this.value = model.value;
            } 

            /**
             * <p>The unit of the duration.</p>
             * 
             * <strong>example:</strong>
             * <p>MINUTE</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            /**
             * <p>The value of the duration.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder value(Long value) {
                this.value = value;
                return this;
            }

            public Duration build() {
                return new Duration(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeTimeTriggerScalingRulesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeTimeTriggerScalingRulesResponseBody</p>
     */
    public static class Start extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("date")
        private String date;

        @com.aliyun.core.annotation.NameInMap("dayOfMonth")
        private Integer dayOfMonth;

        @com.aliyun.core.annotation.NameInMap("daysOfMonth")
        private java.util.List<Integer> daysOfMonth;

        @com.aliyun.core.annotation.NameInMap("fromMonthEnd")
        private Integer fromMonthEnd;

        @com.aliyun.core.annotation.NameInMap("fromMonthEnds")
        private java.util.List<Integer> fromMonthEnds;

        @com.aliyun.core.annotation.NameInMap("offset")
        private String offset;

        @com.aliyun.core.annotation.NameInMap("time")
        private String time;

        @com.aliyun.core.annotation.NameInMap("weekday")
        private Integer weekday;

        @com.aliyun.core.annotation.NameInMap("weekdays")
        private java.util.List<Integer> weekdays;

        private Start(Builder builder) {
            this.date = builder.date;
            this.dayOfMonth = builder.dayOfMonth;
            this.daysOfMonth = builder.daysOfMonth;
            this.fromMonthEnd = builder.fromMonthEnd;
            this.fromMonthEnds = builder.fromMonthEnds;
            this.offset = builder.offset;
            this.time = builder.time;
            this.weekday = builder.weekday;
            this.weekdays = builder.weekdays;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Start create() {
            return builder().build();
        }

        /**
         * @return date
         */
        public String getDate() {
            return this.date;
        }

        /**
         * @return dayOfMonth
         */
        public Integer getDayOfMonth() {
            return this.dayOfMonth;
        }

        /**
         * @return daysOfMonth
         */
        public java.util.List<Integer> getDaysOfMonth() {
            return this.daysOfMonth;
        }

        /**
         * @return fromMonthEnd
         */
        public Integer getFromMonthEnd() {
            return this.fromMonthEnd;
        }

        /**
         * @return fromMonthEnds
         */
        public java.util.List<Integer> getFromMonthEnds() {
            return this.fromMonthEnds;
        }

        /**
         * @return offset
         */
        public String getOffset() {
            return this.offset;
        }

        /**
         * @return time
         */
        public String getTime() {
            return this.time;
        }

        /**
         * @return weekday
         */
        public Integer getWeekday() {
            return this.weekday;
        }

        /**
         * @return weekdays
         */
        public java.util.List<Integer> getWeekdays() {
            return this.weekdays;
        }

        public static final class Builder {
            private String date; 
            private Integer dayOfMonth; 
            private java.util.List<Integer> daysOfMonth; 
            private Integer fromMonthEnd; 
            private java.util.List<Integer> fromMonthEnds; 
            private String offset; 
            private String time; 
            private Integer weekday; 
            private java.util.List<Integer> weekdays; 

            private Builder() {
            } 

            private Builder(Start model) {
                this.date = model.date;
                this.dayOfMonth = model.dayOfMonth;
                this.daysOfMonth = model.daysOfMonth;
                this.fromMonthEnd = model.fromMonthEnd;
                this.fromMonthEnds = model.fromMonthEnds;
                this.offset = model.offset;
                this.time = model.time;
                this.weekday = model.weekday;
                this.weekdays = model.weekdays;
            } 

            /**
             * <p>The local date for one-time execution.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-03</p>
             */
            public Builder date(String date) {
                this.date = date;
                return this;
            }

            /**
             * <p>The day of the month for monthly execution.</p>
             * 
             * <strong>example:</strong>
             * <p>15</p>
             */
            public Builder dayOfMonth(Integer dayOfMonth) {
                this.dayOfMonth = dayOfMonth;
                return this;
            }

            /**
             * <p>The list of days of the month for monthly execution.</p>
             */
            public Builder daysOfMonth(java.util.List<Integer> daysOfMonth) {
                this.daysOfMonth = daysOfMonth;
                return this;
            }

            /**
             * <p>The day counted backwards from the end of the month, where 1 indicates the last day.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder fromMonthEnd(Integer fromMonthEnd) {
                this.fromMonthEnd = fromMonthEnd;
                return this;
            }

            /**
             * <p>The list of days counted backwards from the end of the month.</p>
             */
            public Builder fromMonthEnds(java.util.List<Integer> fromMonthEnds) {
                this.fromMonthEnds = fromMonthEnds;
                return this;
            }

            /**
             * <p>The UTC offset corresponding to the local time.</p>
             * 
             * <strong>example:</strong>
             * <p>+08:00</p>
             */
            public Builder offset(String offset) {
                this.offset = offset;
                return this;
            }

            /**
             * <p>The local start time in the HH:mm format.</p>
             * 
             * <strong>example:</strong>
             * <p>17:00</p>
             */
            public Builder time(String time) {
                this.time = time;
                return this;
            }

            /**
             * <p>The day of the week for weekly execution, where 1 indicates Monday.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder weekday(Integer weekday) {
                this.weekday = weekday;
                return this;
            }

            /**
             * <p>The list of days of the week for weekly execution.</p>
             */
            public Builder weekdays(java.util.List<Integer> weekdays) {
                this.weekdays = weekdays;
                return this;
            }

            public Start build() {
                return new Start(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeTimeTriggerScalingRulesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeTimeTriggerScalingRulesResponseBody</p>
     */
    public static class Schedule extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("duration")
        private Duration duration;

        @com.aliyun.core.annotation.NameInMap("frequency")
        private String frequency;

        @com.aliyun.core.annotation.NameInMap("start")
        private Start start;

        @com.aliyun.core.annotation.NameInMap("timeZone")
        private String timeZone;

        private Schedule(Builder builder) {
            this.duration = builder.duration;
            this.frequency = builder.frequency;
            this.start = builder.start;
            this.timeZone = builder.timeZone;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Schedule create() {
            return builder().build();
        }

        /**
         * @return duration
         */
        public Duration getDuration() {
            return this.duration;
        }

        /**
         * @return frequency
         */
        public String getFrequency() {
            return this.frequency;
        }

        /**
         * @return start
         */
        public Start getStart() {
            return this.start;
        }

        /**
         * @return timeZone
         */
        public String getTimeZone() {
            return this.timeZone;
        }

        public static final class Builder {
            private Duration duration; 
            private String frequency; 
            private Start start; 
            private String timeZone; 

            private Builder() {
            } 

            private Builder(Schedule model) {
                this.duration = model.duration;
                this.frequency = model.frequency;
                this.start = model.start;
                this.timeZone = model.timeZone;
            } 

            /**
             * <p>The duration of the scale-out window.</p>
             */
            public Builder duration(Duration duration) {
                this.duration = duration;
                return this;
            }

            /**
             * <p>The execution frequency of the scheduled rule.</p>
             * 
             * <strong>example:</strong>
             * <p>ONCE</p>
             */
            public Builder frequency(String frequency) {
                this.frequency = frequency;
                return this;
            }

            /**
             * <p>The start condition of the schedule.</p>
             */
            public Builder start(Start start) {
                this.start = start;
                return this;
            }

            /**
             * <p>The IANA time zone used for scheduling.</p>
             * 
             * <strong>example:</strong>
             * <p>Asia/Shanghai</p>
             */
            public Builder timeZone(String timeZone) {
                this.timeZone = timeZone;
                return this;
            }

            public Schedule build() {
                return new Schedule(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeTimeTriggerScalingRulesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeTimeTriggerScalingRulesResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("NodeNumber")
        private String nodeNumber;

        @com.aliyun.core.annotation.NameInMap("ScalingInRule")
        private ScalingInRule scalingInRule;

        @com.aliyun.core.annotation.NameInMap("ScalingOutRule")
        private ScalingOutRule scalingOutRule;

        @com.aliyun.core.annotation.NameInMap("ScalingRuleId")
        private String scalingRuleId;

        @com.aliyun.core.annotation.NameInMap("ScalingRuleName")
        private String scalingRuleName;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("currentWindowEnd")
        private String currentWindowEnd;

        @com.aliyun.core.annotation.NameInMap("currentWindowStart")
        private String currentWindowStart;

        @com.aliyun.core.annotation.NameInMap("nextWindowEnd")
        private String nextWindowEnd;

        @com.aliyun.core.annotation.NameInMap("nextWindowStart")
        private String nextWindowStart;

        @com.aliyun.core.annotation.NameInMap("schedule")
        private Schedule schedule;

        @com.aliyun.core.annotation.NameInMap("schemaVersion")
        private Integer schemaVersion;

        private Data(Builder builder) {
            this.nodeNumber = builder.nodeNumber;
            this.scalingInRule = builder.scalingInRule;
            this.scalingOutRule = builder.scalingOutRule;
            this.scalingRuleId = builder.scalingRuleId;
            this.scalingRuleName = builder.scalingRuleName;
            this.status = builder.status;
            this.currentWindowEnd = builder.currentWindowEnd;
            this.currentWindowStart = builder.currentWindowStart;
            this.nextWindowEnd = builder.nextWindowEnd;
            this.nextWindowStart = builder.nextWindowStart;
            this.schedule = builder.schedule;
            this.schemaVersion = builder.schemaVersion;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return nodeNumber
         */
        public String getNodeNumber() {
            return this.nodeNumber;
        }

        /**
         * @return scalingInRule
         */
        public ScalingInRule getScalingInRule() {
            return this.scalingInRule;
        }

        /**
         * @return scalingOutRule
         */
        public ScalingOutRule getScalingOutRule() {
            return this.scalingOutRule;
        }

        /**
         * @return scalingRuleId
         */
        public String getScalingRuleId() {
            return this.scalingRuleId;
        }

        /**
         * @return scalingRuleName
         */
        public String getScalingRuleName() {
            return this.scalingRuleName;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return currentWindowEnd
         */
        public String getCurrentWindowEnd() {
            return this.currentWindowEnd;
        }

        /**
         * @return currentWindowStart
         */
        public String getCurrentWindowStart() {
            return this.currentWindowStart;
        }

        /**
         * @return nextWindowEnd
         */
        public String getNextWindowEnd() {
            return this.nextWindowEnd;
        }

        /**
         * @return nextWindowStart
         */
        public String getNextWindowStart() {
            return this.nextWindowStart;
        }

        /**
         * @return schedule
         */
        public Schedule getSchedule() {
            return this.schedule;
        }

        /**
         * @return schemaVersion
         */
        public Integer getSchemaVersion() {
            return this.schemaVersion;
        }

        public static final class Builder {
            private String nodeNumber; 
            private ScalingInRule scalingInRule; 
            private ScalingOutRule scalingOutRule; 
            private String scalingRuleId; 
            private String scalingRuleName; 
            private String status; 
            private String currentWindowEnd; 
            private String currentWindowStart; 
            private String nextWindowEnd; 
            private String nextWindowStart; 
            private Schedule schedule; 
            private Integer schemaVersion; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.nodeNumber = model.nodeNumber;
                this.scalingInRule = model.scalingInRule;
                this.scalingOutRule = model.scalingOutRule;
                this.scalingRuleId = model.scalingRuleId;
                this.scalingRuleName = model.scalingRuleName;
                this.status = model.status;
                this.currentWindowEnd = model.currentWindowEnd;
                this.currentWindowStart = model.currentWindowStart;
                this.nextWindowEnd = model.nextWindowEnd;
                this.nextWindowStart = model.nextWindowStart;
                this.schedule = model.schedule;
                this.schemaVersion = model.schemaVersion;
            } 

            /**
             * <p>The number of elastic nodes.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder nodeNumber(String nodeNumber) {
                this.nodeNumber = nodeNumber;
                return this;
            }

            /**
             * <p>The scale-in rule.</p>
             */
            public Builder scalingInRule(ScalingInRule scalingInRule) {
                this.scalingInRule = scalingInRule;
                return this;
            }

            /**
             * <p>The scale-out rule.</p>
             */
            public Builder scalingOutRule(ScalingOutRule scalingOutRule) {
                this.scalingOutRule = scalingOutRule;
                return this;
            }

            /**
             * <p>The ID of the scaling rule.</p>
             * 
             * <strong>example:</strong>
             * <p>r-d1775b776110****</p>
             */
            public Builder scalingRuleId(String scalingRuleId) {
                this.scalingRuleId = scalingRuleId;
                return this;
            }

            /**
             * <p>The elastic scaling policy name.</p>
             * 
             * <strong>example:</strong>
             * <p>scale-test1</p>
             */
            public Builder scalingRuleName(String scalingRuleName) {
                this.scalingRuleName = scalingRuleName;
                return this;
            }

            /**
             * <p>The current status of the rule. Valid values:</p>
             * <ul>
             * <li>INACTIVE: The rule is not triggered.</li>
             * <li>ACTIVE: The rule is triggered.</li>
             * <li>DISABLED: The rule is disabled due to an overdue payment.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>INACTIVE</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The end time of the current scale-out window in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-03T09:10:00Z</p>
             */
            public Builder currentWindowEnd(String currentWindowEnd) {
                this.currentWindowEnd = currentWindowEnd;
                return this;
            }

            /**
             * <p>The start time of the current scale-out window in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-03T09:00:00Z</p>
             */
            public Builder currentWindowStart(String currentWindowStart) {
                this.currentWindowStart = currentWindowStart;
                return this;
            }

            /**
             * <p>The end time of the next scale-out window in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-03T10:10:00Z</p>
             */
            public Builder nextWindowEnd(String nextWindowEnd) {
                this.nextWindowEnd = nextWindowEnd;
                return this;
            }

            /**
             * <p>The start time of the next scale-out window in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-03T10:00:00Z</p>
             */
            public Builder nextWindowStart(String nextWindowStart) {
                this.nextWindowStart = nextWindowStart;
                return this;
            }

            /**
             * <p>The scheduling configuration of the scheduled rule.</p>
             */
            public Builder schedule(Schedule schedule) {
                this.schedule = schedule;
                return this;
            }

            /**
             * <p>The protocol version of the scheduled scaling rule.</p>
             * 
             * <strong>example:</strong>
             * <p>4</p>
             */
            public Builder schemaVersion(Integer schemaVersion) {
                this.schemaVersion = schemaVersion;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeTimeTriggerScalingRulesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeTimeTriggerScalingRulesResponseBody</p>
     */
    public static class PreviewWindows extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("end")
        private String end;

        @com.aliyun.core.annotation.NameInMap("start")
        private String start;

        private PreviewWindows(Builder builder) {
            this.end = builder.end;
            this.start = builder.start;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PreviewWindows create() {
            return builder().build();
        }

        /**
         * @return end
         */
        public String getEnd() {
            return this.end;
        }

        /**
         * @return start
         */
        public String getStart() {
            return this.start;
        }

        public static final class Builder {
            private String end; 
            private String start; 

            private Builder() {
            } 

            private Builder(PreviewWindows model) {
                this.end = model.end;
                this.start = model.start;
            } 

            /**
             * <p>The end time of the preview window in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-03T09:10:00Z</p>
             */
            public Builder end(String end) {
                this.end = end;
                return this;
            }

            /**
             * <p>The start time of the preview window in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-03T09:00:00Z</p>
             */
            public Builder start(String start) {
                this.start = start;
                return this;
            }

            public PreviewWindows build() {
                return new PreviewWindows(this);
            } 

        } 

    }
}
