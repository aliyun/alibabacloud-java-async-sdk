// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataphin_public20230630.models;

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
 * {@link ListStatPeriodsResponseBody} extends {@link TeaModel}
 *
 * <p>ListStatPeriodsResponseBody</p>
 */
public class ListStatPeriodsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private ListStatPeriodsResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListStatPeriodsResponseBody create() {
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
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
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

    public static final class Builder {
        private String code; 
        private Data data; 
        private Integer httpStatusCode; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(ListStatPeriodsResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The result code of the request. If the request fails, check Message together with this code to troubleshoot parameter, permission, or business validation errors.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The paginated results returned based on the filtering conditions, including TotalCount and Items on the current page.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code of the request. The business success depends on Success and the specific operation result.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The result message of the request. If the request fails, check Code and RequestId together with this message to locate the issue.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The tracking ID of the request. Provide this value when troubleshooting API errors. Do not use it as a model ID or an asynchronous query credential.</p>
         * 
         * <strong>example:</strong>
         * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. If the value is false, check Code and Message. If the value is true, read Data.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public ListStatPeriodsResponseBody build() {
            return new ListStatPeriodsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListStatPeriodsResponseBody} extends {@link TeaModel}
     *
     * <p>ListStatPeriodsResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CalendarCode")
        private String calendarCode;

        @com.aliyun.core.annotation.NameInMap("CalendarName")
        private String calendarName;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("DisplayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("PeriodEnd")
        private String periodEnd;

        @com.aliyun.core.annotation.NameInMap("PeriodStart")
        private String periodStart;

        @com.aliyun.core.annotation.NameInMap("PeriodType")
        private String periodType;

        @com.aliyun.core.annotation.NameInMap("StatPeriodId")
        private Long statPeriodId;

        private Items(Builder builder) {
            this.calendarCode = builder.calendarCode;
            this.calendarName = builder.calendarName;
            this.description = builder.description;
            this.displayName = builder.displayName;
            this.name = builder.name;
            this.periodEnd = builder.periodEnd;
            this.periodStart = builder.periodStart;
            this.periodType = builder.periodType;
            this.statPeriodId = builder.statPeriodId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return calendarCode
         */
        public String getCalendarCode() {
            return this.calendarCode;
        }

        /**
         * @return calendarName
         */
        public String getCalendarName() {
            return this.calendarName;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return periodEnd
         */
        public String getPeriodEnd() {
            return this.periodEnd;
        }

        /**
         * @return periodStart
         */
        public String getPeriodStart() {
            return this.periodStart;
        }

        /**
         * @return periodType
         */
        public String getPeriodType() {
            return this.periodType;
        }

        /**
         * @return statPeriodId
         */
        public Long getStatPeriodId() {
            return this.statPeriodId;
        }

        public static final class Builder {
            private String calendarCode; 
            private String calendarName; 
            private String description; 
            private String displayName; 
            private String name; 
            private String periodEnd; 
            private String periodStart; 
            private String periodType; 
            private Long statPeriodId; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.calendarCode = model.calendarCode;
                this.calendarName = model.calendarName;
                this.description = model.description;
                this.displayName = model.displayName;
                this.name = model.name;
                this.periodEnd = model.periodEnd;
                this.periodStart = model.periodStart;
                this.periodType = model.periodType;
                this.statPeriodId = model.statPeriodId;
            } 

            /**
             * <p>The code of the associated calendar. This can be empty if no calendar is associated. You only need to pass StatPeriodId when creating a derived metric.</p>
             * 
             * <strong>example:</strong>
             * <p>trade_calendar</p>
             */
            public Builder calendarCode(String calendarCode) {
                this.calendarCode = calendarCode;
                return this;
            }

            /**
             * <p>The name of the associated calendar. This can be empty if no calendar is associated.</p>
             * 
             * <strong>example:</strong>
             * <p>Trading calendar</p>
             */
            public Builder calendarName(String calendarName) {
                this.calendarName = calendarName;
                return this;
            }

            /**
             * <p>The business description of the statistical period.</p>
             * 
             * <strong>example:</strong>
             * <p>Last 1 day</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The Chinese name of the statistical period.</p>
             * 
             * <strong>example:</strong>
             * <p>最近1天</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The English name of the statistical period.</p>
             * 
             * <strong>example:</strong>
             * <p>1d</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The end boundary defined for the statistical period. Read this together with PeriodStart and PeriodType.</p>
             * 
             * <strong>example:</strong>
             * <p>&quot;${bizdate}&quot;</p>
             */
            public Builder periodEnd(String periodEnd) {
                this.periodEnd = periodEnd;
                return this;
            }

            /**
             * <p>The start boundary defined for the statistical period. Read this together with PeriodEnd and PeriodType.</p>
             * 
             * <strong>example:</strong>
             * <p>&quot;${bizdate}&quot;</p>
             */
            public Builder periodStart(String periodStart) {
                this.periodStart = periodStart;
                return this;
            }

            /**
             * <p>The time granularity of the statistical period. Valid values: DAY (day), HOUR (hour), and MINUTE (minute).</p>
             * 
             * <strong>example:</strong>
             * <p>DAY</p>
             */
            public Builder periodType(String periodType) {
                this.periodType = periodType;
                return this;
            }

            /**
             * <p>The statistical period ID. Use the same StatPeriodId in GetDerivedIndexOptions and BatchCreateDerivedIndexes.</p>
             * 
             * <strong>example:</strong>
             * <p>120024</p>
             */
            public Builder statPeriodId(Long statPeriodId) {
                this.statPeriodId = statPeriodId;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListStatPeriodsResponseBody} extends {@link TeaModel}
     *
     * <p>ListStatPeriodsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Items")
        private java.util.List<Items> items;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Integer totalCount;

        private Data(Builder builder) {
            this.items = builder.items;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return items
         */
        public java.util.List<Items> getItems() {
            return this.items;
        }

        /**
         * @return totalCount
         */
        public Integer getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private java.util.List<Items> items; 
            private Integer totalCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.items = model.items;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The list of statistical periods on the current page. An empty array is returned if no matching records are found or the last page is exceeded.</p>
             */
            public Builder items(java.util.List<Items> items) {
                this.items = items;
                return this;
            }

            /**
             * <p>The total number of entries that meet the filtering conditions. You can stop pagination when the number of retrieved entries reaches this value.</p>
             * 
             * <strong>example:</strong>
             * <p>13</p>
             */
            public Builder totalCount(Integer totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
