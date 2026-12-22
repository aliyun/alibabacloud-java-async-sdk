// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.emr20210320.models;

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
 * {@link ListDoctorHBaseTablesResponseBody} extends {@link TeaModel}
 *
 * <p>ListDoctorHBaseTablesResponseBody</p>
 */
public class ListDoctorHBaseTablesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private ListDoctorHBaseTablesResponseBody(Builder builder) {
        this.data = builder.data;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListDoctorHBaseTablesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public java.util.List<Data> getData() {
        return this.data;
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
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<Data> data; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListDoctorHBaseTablesResponseBody model) {
            this.data = model.data;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The response data.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The maximum number of records returned for the current request.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The position of the returned data.</p>
         * 
         * <strong>example:</strong>
         * <p>DD6B1B2A-5837-5237-ABE4-FF0C89568980</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>DD6B1B2A-5837-5237-ABE4-FF0C8944****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of records that meet the request conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListDoctorHBaseTablesResponseBody build() {
            return new ListDoctorHBaseTablesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListDoctorHBaseTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorHBaseTablesResponseBody</p>
     */
    public static class Analysis extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ReadRequestHotspotRegionList")
        private java.util.List<String> readRequestHotspotRegionList;

        @com.aliyun.core.annotation.NameInMap("ReadRequestUnbalanceSuggestion")
        private String readRequestUnbalanceSuggestion;

        @com.aliyun.core.annotation.NameInMap("RequestHotspotRegionList")
        private java.util.List<String> requestHotspotRegionList;

        @com.aliyun.core.annotation.NameInMap("RequestUnbalanceSuggestion")
        private String requestUnbalanceSuggestion;

        @com.aliyun.core.annotation.NameInMap("TableScore")
        private Integer tableScore;

        @com.aliyun.core.annotation.NameInMap("WriteRequestHotspotRegionList")
        private java.util.List<String> writeRequestHotspotRegionList;

        @com.aliyun.core.annotation.NameInMap("WriteRequestUnbalanceSuggestion")
        private String writeRequestUnbalanceSuggestion;

        private Analysis(Builder builder) {
            this.readRequestHotspotRegionList = builder.readRequestHotspotRegionList;
            this.readRequestUnbalanceSuggestion = builder.readRequestUnbalanceSuggestion;
            this.requestHotspotRegionList = builder.requestHotspotRegionList;
            this.requestUnbalanceSuggestion = builder.requestUnbalanceSuggestion;
            this.tableScore = builder.tableScore;
            this.writeRequestHotspotRegionList = builder.writeRequestHotspotRegionList;
            this.writeRequestUnbalanceSuggestion = builder.writeRequestUnbalanceSuggestion;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Analysis create() {
            return builder().build();
        }

        /**
         * @return readRequestHotspotRegionList
         */
        public java.util.List<String> getReadRequestHotspotRegionList() {
            return this.readRequestHotspotRegionList;
        }

        /**
         * @return readRequestUnbalanceSuggestion
         */
        public String getReadRequestUnbalanceSuggestion() {
            return this.readRequestUnbalanceSuggestion;
        }

        /**
         * @return requestHotspotRegionList
         */
        public java.util.List<String> getRequestHotspotRegionList() {
            return this.requestHotspotRegionList;
        }

        /**
         * @return requestUnbalanceSuggestion
         */
        public String getRequestUnbalanceSuggestion() {
            return this.requestUnbalanceSuggestion;
        }

        /**
         * @return tableScore
         */
        public Integer getTableScore() {
            return this.tableScore;
        }

        /**
         * @return writeRequestHotspotRegionList
         */
        public java.util.List<String> getWriteRequestHotspotRegionList() {
            return this.writeRequestHotspotRegionList;
        }

        /**
         * @return writeRequestUnbalanceSuggestion
         */
        public String getWriteRequestUnbalanceSuggestion() {
            return this.writeRequestUnbalanceSuggestion;
        }

        public static final class Builder {
            private java.util.List<String> readRequestHotspotRegionList; 
            private String readRequestUnbalanceSuggestion; 
            private java.util.List<String> requestHotspotRegionList; 
            private String requestUnbalanceSuggestion; 
            private Integer tableScore; 
            private java.util.List<String> writeRequestHotspotRegionList; 
            private String writeRequestUnbalanceSuggestion; 

            private Builder() {
            } 

            private Builder(Analysis model) {
                this.readRequestHotspotRegionList = model.readRequestHotspotRegionList;
                this.readRequestUnbalanceSuggestion = model.readRequestUnbalanceSuggestion;
                this.requestHotspotRegionList = model.requestHotspotRegionList;
                this.requestUnbalanceSuggestion = model.requestUnbalanceSuggestion;
                this.tableScore = model.tableScore;
                this.writeRequestHotspotRegionList = model.writeRequestHotspotRegionList;
                this.writeRequestUnbalanceSuggestion = model.writeRequestUnbalanceSuggestion;
            } 

            /**
             * <p>The list of read hotspot regions.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;5f019e8cf7c16be9768634cb99ccbe05&quot;]</p>
             */
            public Builder readRequestHotspotRegionList(java.util.List<String> readRequestHotspotRegionList) {
                this.readRequestHotspotRegionList = readRequestHotspotRegionList;
                return this;
            }

            /**
             * <p>The description of the read request imbalance.</p>
             * 
             * <strong>example:</strong>
             * <p>Read request unbalance is &lt;p class=&quot;report-detail-topic&quot;&gt;The total number of table partitions is 15, and the average number of read requests per partition is 764361. The following partitions have read request hotspots:</p>&lt;ul class=&quot;report-detail-ul&quot;&gt;&lt;li class=&quot;.report-detail-li&quot;&gt;RegionServer: emr-worker-2 Region Id: f1c922d41529785e21b61cf4c672b98a Number of read requests: 1543919</li>&lt;li class=&quot;.report-detail-li&quot;&gt;RegionServer: emr-worker-2 Region Id: 5f019e8cf7c16be9768634cb99ccbe05 Number of read requests: 1512817</li>&lt;li class=&quot;.report-detail-li&quot;&gt;RegionServer: emr-worker-2 Region Id: d113992fea3a457f60b8b8aa5d6fa037 Number of read requests: 1504293</li></ul>&lt;p style=&quot;line-height: 16px; font-size: 16px; margin: 0 auto&quot;&gt;&nbsp;</p></p>
             */
            public Builder readRequestUnbalanceSuggestion(String readRequestUnbalanceSuggestion) {
                this.readRequestUnbalanceSuggestion = readRequestUnbalanceSuggestion;
                return this;
            }

            /**
             * <p>The list of read and write hotspot regions.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;5f019e8cf7c16be9768634cb99ccbe05&quot;]</p>
             */
            public Builder requestHotspotRegionList(java.util.List<String> requestHotspotRegionList) {
                this.requestHotspotRegionList = requestHotspotRegionList;
                return this;
            }

            /**
             * <p>The description of the read and write request imbalance.</p>
             * 
             * <strong>example:</strong>
             * <p>Read request unbalance is &lt;p class=&quot;report-detail-topic&quot;&gt;The total number of table partitions is 15, and the average number of read requests per partition is 764361. The following partitions have read request hotspots:</p>&lt;ul class=&quot;report-detail-ul&quot;&gt;&lt;li class=&quot;.report-detail-li&quot;&gt;RegionServer: emr-worker-2 Region Id: f1c922d41529785e21b61cf4c672b98a Number of read requests: 1543919</li>&lt;li class=&quot;.report-detail-li&quot;&gt;RegionServer: emr-worker-2 Region Id: 5f019e8cf7c16be9768634cb99ccbe05 Number of read requests: 1512817</li>&lt;li class=&quot;.report-detail-li&quot;&gt;RegionServer: emr-worker-2 Region Id: d113992fea3a457f60b8b8aa5d6fa037 Number of read requests: 1504293</li></ul>&lt;p style=&quot;line-height: 16px; font-size: 16px; margin: 0 auto&quot;&gt;&nbsp;</p></p>
             */
            public Builder requestUnbalanceSuggestion(String requestUnbalanceSuggestion) {
                this.requestUnbalanceSuggestion = requestUnbalanceSuggestion;
                return this;
            }

            /**
             * <p>The table score.</p>
             * 
             * <strong>example:</strong>
             * <p>67</p>
             */
            public Builder tableScore(Integer tableScore) {
                this.tableScore = tableScore;
                return this;
            }

            /**
             * <p>The list of write hotspot regions.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;5f019e8cf7c16be9768634cb99ccbe05&quot;]</p>
             */
            public Builder writeRequestHotspotRegionList(java.util.List<String> writeRequestHotspotRegionList) {
                this.writeRequestHotspotRegionList = writeRequestHotspotRegionList;
                return this;
            }

            /**
             * <p>The description of the write request imbalance.</p>
             * 
             * <strong>example:</strong>
             * <p>Write request unbalance is &lt;p class=&quot;report-detail-topic&quot;&gt;The total number of table partitions is 15, and the average number of write requests per partition is 786142. The following partitions have write request hotspots:</p>&lt;ul class=&quot;report-detail-ul&quot;&gt;&lt;li class=&quot;.report-detail-li&quot;&gt;RegionServer: emr-worker-2 Region Id: f1c922d41529785e21b61cf4c672b98a Number of write requests: 1588305</li>&lt;li class=&quot;.report-detail-li&quot;&gt;RegionServer: emr-worker-2 Region Id: 5f019e8cf7c16be9768634cb99ccbe05 Number of write requests: 1556984</li>&lt;li class=&quot;.report-detail-li&quot;&gt;RegionServer: emr-worker-2 Region Id: d113992fea3a457f60b8b8aa5d6fa037 Number of write requests: 1548764</li></ul>&lt;p style=&quot;line-height: 16px; font-size: 16px; margin: 0 auto&quot;&gt;&nbsp;</p></p>
             */
            public Builder writeRequestUnbalanceSuggestion(String writeRequestUnbalanceSuggestion) {
                this.writeRequestUnbalanceSuggestion = writeRequestUnbalanceSuggestion;
                return this;
            }

            public Analysis build() {
                return new Analysis(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDoctorHBaseTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorHBaseTablesResponseBody</p>
     */
    public static class ColdAccessDay extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Unit")
        private String unit;

        @com.aliyun.core.annotation.NameInMap("Value")
        private Long value;

        private ColdAccessDay(Builder builder) {
            this.description = builder.description;
            this.name = builder.name;
            this.unit = builder.unit;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ColdAccessDay create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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
            private String description; 
            private String name; 
            private String unit; 
            private Long value; 

            private Builder() {
            } 

            private Builder(ColdAccessDay model) {
                this.description = model.description;
                this.name = model.name;
                this.unit = model.unit;
                this.value = model.value;
            } 

            /**
             * <p>The description of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>Cold access day</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>coldAccessDay</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The unit of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>day</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            /**
             * <p>The value of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder value(Long value) {
                this.value = value;
                return this;
            }

            public ColdAccessDay build() {
                return new ColdAccessDay(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDoctorHBaseTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorHBaseTablesResponseBody</p>
     */
    public static class ColdConfigDay extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Unit")
        private String unit;

        @com.aliyun.core.annotation.NameInMap("Value")
        private Long value;

        private ColdConfigDay(Builder builder) {
            this.description = builder.description;
            this.name = builder.name;
            this.unit = builder.unit;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ColdConfigDay create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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
            private String description; 
            private String name; 
            private String unit; 
            private Long value; 

            private Builder() {
            } 

            private Builder(ColdConfigDay model) {
                this.description = model.description;
                this.name = model.name;
                this.unit = model.unit;
                this.value = model.value;
            } 

            /**
             * <p>The description of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>Cold config day</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>coldConfigDay</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The unit of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>day</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            /**
             * <p>The value of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder value(Long value) {
                this.value = value;
                return this;
            }

            public ColdConfigDay build() {
                return new ColdConfigDay(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDoctorHBaseTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorHBaseTablesResponseBody</p>
     */
    public static class ColdDataSize extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Unit")
        private String unit;

        @com.aliyun.core.annotation.NameInMap("Value")
        private Long value;

        private ColdDataSize(Builder builder) {
            this.description = builder.description;
            this.name = builder.name;
            this.unit = builder.unit;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ColdDataSize create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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
            private String description; 
            private String name; 
            private String unit; 
            private Long value; 

            private Builder() {
            } 

            private Builder(ColdDataSize model) {
                this.description = model.description;
                this.name = model.name;
                this.unit = model.unit;
                this.value = model.value;
            } 

            /**
             * <p>The description of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>Size of the cold data size</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>coldDataSize</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The unit of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>MB</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            /**
             * <p>The value of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder value(Long value) {
                this.value = value;
                return this;
            }

            public ColdDataSize build() {
                return new ColdDataSize(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDoctorHBaseTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorHBaseTablesResponseBody</p>
     */
    public static class DailyReadRequest extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Unit")
        private String unit;

        @com.aliyun.core.annotation.NameInMap("Value")
        private Long value;

        private DailyReadRequest(Builder builder) {
            this.description = builder.description;
            this.name = builder.name;
            this.unit = builder.unit;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DailyReadRequest create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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
            private String description; 
            private String name; 
            private String unit; 
            private Long value; 

            private Builder() {
            } 

            private Builder(DailyReadRequest model) {
                this.description = model.description;
                this.name = model.name;
                this.unit = model.unit;
                this.value = model.value;
            } 

            /**
             * <p>The description of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>Number of read requests per day</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>dailyReadRequest</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The unit of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>“”</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            /**
             * <p>The value of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>1000</p>
             */
            public Builder value(Long value) {
                this.value = value;
                return this;
            }

            public DailyReadRequest build() {
                return new DailyReadRequest(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDoctorHBaseTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorHBaseTablesResponseBody</p>
     */
    public static class DailyReadRequestDayGrowthRatio extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Unit")
        private String unit;

        @com.aliyun.core.annotation.NameInMap("Value")
        private Float value;

        private DailyReadRequestDayGrowthRatio(Builder builder) {
            this.description = builder.description;
            this.name = builder.name;
            this.unit = builder.unit;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DailyReadRequestDayGrowthRatio create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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
        public Float getValue() {
            return this.value;
        }

        public static final class Builder {
            private String description; 
            private String name; 
            private String unit; 
            private Float value; 

            private Builder() {
            } 

            private Builder(DailyReadRequestDayGrowthRatio model) {
                this.description = model.description;
                this.name = model.name;
                this.unit = model.unit;
                this.value = model.value;
            } 

            /**
             * <p>The description of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>Day growth ratio of read requests</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>dailyReadRequestDayGrowthRatio</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The unit of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>&quot;&quot;</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            /**
             * <p>The value of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>0.8</p>
             */
            public Builder value(Float value) {
                this.value = value;
                return this;
            }

            public DailyReadRequestDayGrowthRatio build() {
                return new DailyReadRequestDayGrowthRatio(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDoctorHBaseTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorHBaseTablesResponseBody</p>
     */
    public static class DailyWriteRequest extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Unit")
        private String unit;

        @com.aliyun.core.annotation.NameInMap("Value")
        private Long value;

        private DailyWriteRequest(Builder builder) {
            this.description = builder.description;
            this.name = builder.name;
            this.unit = builder.unit;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DailyWriteRequest create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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
            private String description; 
            private String name; 
            private String unit; 
            private Long value; 

            private Builder() {
            } 

            private Builder(DailyWriteRequest model) {
                this.description = model.description;
                this.name = model.name;
                this.unit = model.unit;
                this.value = model.value;
            } 

            /**
             * <p>The description of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>Number of write requests per day</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>dailyWriteRequest</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The unit of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>“”</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            /**
             * <p>The value of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>1000</p>
             */
            public Builder value(Long value) {
                this.value = value;
                return this;
            }

            public DailyWriteRequest build() {
                return new DailyWriteRequest(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDoctorHBaseTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorHBaseTablesResponseBody</p>
     */
    public static class DailyWriteRequestDayGrowthRatio extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Unit")
        private String unit;

        @com.aliyun.core.annotation.NameInMap("Value")
        private Float value;

        private DailyWriteRequestDayGrowthRatio(Builder builder) {
            this.description = builder.description;
            this.name = builder.name;
            this.unit = builder.unit;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DailyWriteRequestDayGrowthRatio create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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
        public Float getValue() {
            return this.value;
        }

        public static final class Builder {
            private String description; 
            private String name; 
            private String unit; 
            private Float value; 

            private Builder() {
            } 

            private Builder(DailyWriteRequestDayGrowthRatio model) {
                this.description = model.description;
                this.name = model.name;
                this.unit = model.unit;
                this.value = model.value;
            } 

            /**
             * <p>The description of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>The balance of distributing requests</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>dailyWriteRequestDayGrowthRatio</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The unit of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>&quot;&quot;</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            /**
             * <p>The value of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>0.8</p>
             */
            public Builder value(Float value) {
                this.value = value;
                return this;
            }

            public DailyWriteRequestDayGrowthRatio build() {
                return new DailyWriteRequestDayGrowthRatio(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDoctorHBaseTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorHBaseTablesResponseBody</p>
     */
    public static class FreezeConfigDay extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Unit")
        private String unit;

        @com.aliyun.core.annotation.NameInMap("Value")
        private Long value;

        private FreezeConfigDay(Builder builder) {
            this.description = builder.description;
            this.name = builder.name;
            this.unit = builder.unit;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FreezeConfigDay create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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
            private String description; 
            private String name; 
            private String unit; 
            private Long value; 

            private Builder() {
            } 

            private Builder(FreezeConfigDay model) {
                this.description = model.description;
                this.name = model.name;
                this.unit = model.unit;
                this.value = model.value;
            } 

            /**
             * <p>The description of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>Freeze config day</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>freezeConfigDay</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The unit of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>day</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            /**
             * <p>The value of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder value(Long value) {
                this.value = value;
                return this;
            }

            public FreezeConfigDay build() {
                return new FreezeConfigDay(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDoctorHBaseTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorHBaseTablesResponseBody</p>
     */
    public static class FreezeDataSize extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Unit")
        private String unit;

        @com.aliyun.core.annotation.NameInMap("Value")
        private Long value;

        private FreezeDataSize(Builder builder) {
            this.description = builder.description;
            this.name = builder.name;
            this.unit = builder.unit;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FreezeDataSize create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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
            private String description; 
            private String name; 
            private String unit; 
            private Long value; 

            private Builder() {
            } 

            private Builder(FreezeDataSize model) {
                this.description = model.description;
                this.name = model.name;
                this.unit = model.unit;
                this.value = model.value;
            } 

            /**
             * <p>The description of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>Size of the freeze data size</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>freezeDataSize</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The unit of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>MB</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            /**
             * <p>The value of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder value(Long value) {
                this.value = value;
                return this;
            }

            public FreezeDataSize build() {
                return new FreezeDataSize(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDoctorHBaseTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorHBaseTablesResponseBody</p>
     */
    public static class HotDataSize extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Unit")
        private String unit;

        @com.aliyun.core.annotation.NameInMap("Value")
        private Long value;

        private HotDataSize(Builder builder) {
            this.description = builder.description;
            this.name = builder.name;
            this.unit = builder.unit;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static HotDataSize create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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
            private String description; 
            private String name; 
            private String unit; 
            private Long value; 

            private Builder() {
            } 

            private Builder(HotDataSize model) {
                this.description = model.description;
                this.name = model.name;
                this.unit = model.unit;
                this.value = model.value;
            } 

            /**
             * <p>The description of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>Size of the hot data size</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>hotDataSize</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The unit of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>MB</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            /**
             * <p>The value of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder value(Long value) {
                this.value = value;
                return this;
            }

            public HotDataSize build() {
                return new HotDataSize(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDoctorHBaseTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorHBaseTablesResponseBody</p>
     */
    public static class Locality extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Unit")
        private String unit;

        @com.aliyun.core.annotation.NameInMap("Value")
        private Float value;

        private Locality(Builder builder) {
            this.description = builder.description;
            this.name = builder.name;
            this.unit = builder.unit;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Locality create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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
        public Float getValue() {
            return this.value;
        }

        public static final class Builder {
            private String description; 
            private String name; 
            private String unit; 
            private Float value; 

            private Builder() {
            } 

            private Builder(Locality model) {
                this.description = model.description;
                this.name = model.name;
                this.unit = model.unit;
                this.value = model.value;
            } 

            /**
             * <p>The description of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>The locality of data</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>locality</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The unit of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>&quot;&quot;</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            /**
             * <p>The value of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder value(Float value) {
                this.value = value;
                return this;
            }

            public Locality build() {
                return new Locality(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDoctorHBaseTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorHBaseTablesResponseBody</p>
     */
    public static class ReadRequestBalance extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Unit")
        private String unit;

        @com.aliyun.core.annotation.NameInMap("Value")
        private Float value;

        private ReadRequestBalance(Builder builder) {
            this.description = builder.description;
            this.name = builder.name;
            this.unit = builder.unit;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ReadRequestBalance create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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
        public Float getValue() {
            return this.value;
        }

        public static final class Builder {
            private String description; 
            private String name; 
            private String unit; 
            private Float value; 

            private Builder() {
            } 

            private Builder(ReadRequestBalance model) {
                this.description = model.description;
                this.name = model.name;
                this.unit = model.unit;
                this.value = model.value;
            } 

            /**
             * <p>The description of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>The balance of distributing read requests</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>readRequestBalance</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The unit of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>&quot;&quot;</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            /**
             * <p>The value of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>1.0</p>
             */
            public Builder value(Float value) {
                this.value = value;
                return this;
            }

            public ReadRequestBalance build() {
                return new ReadRequestBalance(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDoctorHBaseTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorHBaseTablesResponseBody</p>
     */
    public static class RegionBalance extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Unit")
        private String unit;

        @com.aliyun.core.annotation.NameInMap("Value")
        private Float value;

        private RegionBalance(Builder builder) {
            this.description = builder.description;
            this.name = builder.name;
            this.unit = builder.unit;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RegionBalance create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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
        public Float getValue() {
            return this.value;
        }

        public static final class Builder {
            private String description; 
            private String name; 
            private String unit; 
            private Float value; 

            private Builder() {
            } 

            private Builder(RegionBalance model) {
                this.description = model.description;
                this.name = model.name;
                this.unit = model.unit;
                this.value = model.value;
            } 

            /**
             * <p>The description of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>The ability to evenly distribute Regions on different RegionServer nodes</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>regionBalance</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The unit of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>“”</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            /**
             * <p>The value of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>1.0</p>
             */
            public Builder value(Float value) {
                this.value = value;
                return this;
            }

            public RegionBalance build() {
                return new RegionBalance(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDoctorHBaseTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorHBaseTablesResponseBody</p>
     */
    public static class RegionCount extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Unit")
        private String unit;

        @com.aliyun.core.annotation.NameInMap("Value")
        private Long value;

        private RegionCount(Builder builder) {
            this.description = builder.description;
            this.name = builder.name;
            this.unit = builder.unit;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RegionCount create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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
            private String description; 
            private String name; 
            private String unit; 
            private Long value; 

            private Builder() {
            } 

            private Builder(RegionCount model) {
                this.description = model.description;
                this.name = model.name;
                this.unit = model.unit;
                this.value = model.value;
            } 

            /**
             * <p>The description of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>Number of regions count</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>regionCount</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The unit of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>&quot;&quot;</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            /**
             * <p>The value of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder value(Long value) {
                this.value = value;
                return this;
            }

            public RegionCount build() {
                return new RegionCount(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDoctorHBaseTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorHBaseTablesResponseBody</p>
     */
    public static class RegionCountDayGrowthRatio extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Unit")
        private String unit;

        @com.aliyun.core.annotation.NameInMap("Value")
        private Float value;

        private RegionCountDayGrowthRatio(Builder builder) {
            this.description = builder.description;
            this.name = builder.name;
            this.unit = builder.unit;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RegionCountDayGrowthRatio create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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
        public Float getValue() {
            return this.value;
        }

        public static final class Builder {
            private String description; 
            private String name; 
            private String unit; 
            private Float value; 

            private Builder() {
            } 

            private Builder(RegionCountDayGrowthRatio model) {
                this.description = model.description;
                this.name = model.name;
                this.unit = model.unit;
                this.value = model.value;
            } 

            /**
             * <p>The description of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>Day growth ratio of region count</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>regionCountDayGrowthRatio</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The unit of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>&quot;&quot;</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            /**
             * <p>The value of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>1.0</p>
             */
            public Builder value(Float value) {
                this.value = value;
                return this;
            }

            public RegionCountDayGrowthRatio build() {
                return new RegionCountDayGrowthRatio(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDoctorHBaseTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorHBaseTablesResponseBody</p>
     */
    public static class RegionServerCount extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Unit")
        private String unit;

        @com.aliyun.core.annotation.NameInMap("Value")
        private Long value;

        private RegionServerCount(Builder builder) {
            this.description = builder.description;
            this.name = builder.name;
            this.unit = builder.unit;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RegionServerCount create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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
            private String description; 
            private String name; 
            private String unit; 
            private Long value; 

            private Builder() {
            } 

            private Builder(RegionServerCount model) {
                this.description = model.description;
                this.name = model.name;
                this.unit = model.unit;
                this.value = model.value;
            } 

            /**
             * <p>The description of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>Number of region servers count</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>regionServerCount</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The unit of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>&quot;&quot;</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            /**
             * <p>The value of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder value(Long value) {
                this.value = value;
                return this;
            }

            public RegionServerCount build() {
                return new RegionServerCount(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDoctorHBaseTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorHBaseTablesResponseBody</p>
     */
    public static class RequestBalance extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Unit")
        private String unit;

        @com.aliyun.core.annotation.NameInMap("Value")
        private Float value;

        private RequestBalance(Builder builder) {
            this.description = builder.description;
            this.name = builder.name;
            this.unit = builder.unit;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RequestBalance create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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
        public Float getValue() {
            return this.value;
        }

        public static final class Builder {
            private String description; 
            private String name; 
            private String unit; 
            private Float value; 

            private Builder() {
            } 

            private Builder(RequestBalance model) {
                this.description = model.description;
                this.name = model.name;
                this.unit = model.unit;
                this.value = model.value;
            } 

            /**
             * <p>The description of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>The balance of distributing requests</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>requestBalance</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The unit of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>“”</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            /**
             * <p>The value of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>0.9</p>
             */
            public Builder value(Float value) {
                this.value = value;
                return this;
            }

            public RequestBalance build() {
                return new RequestBalance(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDoctorHBaseTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorHBaseTablesResponseBody</p>
     */
    public static class StoreFileCount extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Unit")
        private String unit;

        @com.aliyun.core.annotation.NameInMap("Value")
        private Long value;

        private StoreFileCount(Builder builder) {
            this.description = builder.description;
            this.name = builder.name;
            this.unit = builder.unit;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static StoreFileCount create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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
            private String description; 
            private String name; 
            private String unit; 
            private Long value; 

            private Builder() {
            } 

            private Builder(StoreFileCount model) {
                this.description = model.description;
                this.name = model.name;
                this.unit = model.unit;
                this.value = model.value;
            } 

            /**
             * <p>The description of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>Number of store files</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>storeFileCount</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The unit of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>&quot;&quot;</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            /**
             * <p>The value of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>36</p>
             */
            public Builder value(Long value) {
                this.value = value;
                return this;
            }

            public StoreFileCount build() {
                return new StoreFileCount(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDoctorHBaseTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorHBaseTablesResponseBody</p>
     */
    public static class StoreFileCountDayGrowthRatio extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Unit")
        private String unit;

        @com.aliyun.core.annotation.NameInMap("Value")
        private Float value;

        private StoreFileCountDayGrowthRatio(Builder builder) {
            this.description = builder.description;
            this.name = builder.name;
            this.unit = builder.unit;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static StoreFileCountDayGrowthRatio create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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
        public Float getValue() {
            return this.value;
        }

        public static final class Builder {
            private String description; 
            private String name; 
            private String unit; 
            private Float value; 

            private Builder() {
            } 

            private Builder(StoreFileCountDayGrowthRatio model) {
                this.description = model.description;
                this.name = model.name;
                this.unit = model.unit;
                this.value = model.value;
            } 

            /**
             * <p>The description of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>Day growth ratio of store file count</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>storeFileCountDayGrowthRatio</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The unit of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>&quot;&quot;</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            /**
             * <p>The value of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>0.7</p>
             */
            public Builder value(Float value) {
                this.value = value;
                return this;
            }

            public StoreFileCountDayGrowthRatio build() {
                return new StoreFileCountDayGrowthRatio(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDoctorHBaseTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorHBaseTablesResponseBody</p>
     */
    public static class TableSize extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Unit")
        private String unit;

        @com.aliyun.core.annotation.NameInMap("Value")
        private Long value;

        private TableSize(Builder builder) {
            this.description = builder.description;
            this.name = builder.name;
            this.unit = builder.unit;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TableSize create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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
            private String description; 
            private String name; 
            private String unit; 
            private Long value; 

            private Builder() {
            } 

            private Builder(TableSize model) {
                this.description = model.description;
                this.name = model.name;
                this.unit = model.unit;
                this.value = model.value;
            } 

            /**
             * <p>The description of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>Size of the table</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>tableSize</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The unit of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>MB</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            /**
             * <p>The value of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>678</p>
             */
            public Builder value(Long value) {
                this.value = value;
                return this;
            }

            public TableSize build() {
                return new TableSize(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDoctorHBaseTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorHBaseTablesResponseBody</p>
     */
    public static class TableSizeDayGrowthRatio extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Unit")
        private String unit;

        @com.aliyun.core.annotation.NameInMap("Value")
        private Float value;

        private TableSizeDayGrowthRatio(Builder builder) {
            this.description = builder.description;
            this.name = builder.name;
            this.unit = builder.unit;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TableSizeDayGrowthRatio create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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
        public Float getValue() {
            return this.value;
        }

        public static final class Builder {
            private String description; 
            private String name; 
            private String unit; 
            private Float value; 

            private Builder() {
            } 

            private Builder(TableSizeDayGrowthRatio model) {
                this.description = model.description;
                this.name = model.name;
                this.unit = model.unit;
                this.value = model.value;
            } 

            /**
             * <p>The description of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>Day growth ratio of table size</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>tableSizeDayGrowthRatio</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The unit of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>&quot;&quot;</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            /**
             * <p>The value of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>1.0</p>
             */
            public Builder value(Float value) {
                this.value = value;
                return this;
            }

            public TableSizeDayGrowthRatio build() {
                return new TableSizeDayGrowthRatio(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDoctorHBaseTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorHBaseTablesResponseBody</p>
     */
    public static class WarmConfigDay extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Unit")
        private String unit;

        @com.aliyun.core.annotation.NameInMap("Value")
        private Long value;

        private WarmConfigDay(Builder builder) {
            this.description = builder.description;
            this.name = builder.name;
            this.unit = builder.unit;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static WarmConfigDay create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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
            private String description; 
            private String name; 
            private String unit; 
            private Long value; 

            private Builder() {
            } 

            private Builder(WarmConfigDay model) {
                this.description = model.description;
                this.name = model.name;
                this.unit = model.unit;
                this.value = model.value;
            } 

            /**
             * <p>The description of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>Warm config day</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>warmConfigDay</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The unit of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>day</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            /**
             * <p>The value of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder value(Long value) {
                this.value = value;
                return this;
            }

            public WarmConfigDay build() {
                return new WarmConfigDay(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDoctorHBaseTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorHBaseTablesResponseBody</p>
     */
    public static class WarmDataSize extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Unit")
        private String unit;

        @com.aliyun.core.annotation.NameInMap("Value")
        private Long value;

        private WarmDataSize(Builder builder) {
            this.description = builder.description;
            this.name = builder.name;
            this.unit = builder.unit;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static WarmDataSize create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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
            private String description; 
            private String name; 
            private String unit; 
            private Long value; 

            private Builder() {
            } 

            private Builder(WarmDataSize model) {
                this.description = model.description;
                this.name = model.name;
                this.unit = model.unit;
                this.value = model.value;
            } 

            /**
             * <p>The description of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>Size of the warm data size</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>warmDataSize</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The unit of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>MB</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            /**
             * <p>The value of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder value(Long value) {
                this.value = value;
                return this;
            }

            public WarmDataSize build() {
                return new WarmDataSize(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDoctorHBaseTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorHBaseTablesResponseBody</p>
     */
    public static class WriteRequestBalance extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Unit")
        private String unit;

        @com.aliyun.core.annotation.NameInMap("Value")
        private Float value;

        private WriteRequestBalance(Builder builder) {
            this.description = builder.description;
            this.name = builder.name;
            this.unit = builder.unit;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static WriteRequestBalance create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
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
        public Float getValue() {
            return this.value;
        }

        public static final class Builder {
            private String description; 
            private String name; 
            private String unit; 
            private Float value; 

            private Builder() {
            } 

            private Builder(WriteRequestBalance model) {
                this.description = model.description;
                this.name = model.name;
                this.unit = model.unit;
                this.value = model.value;
            } 

            /**
             * <p>The metric description.</p>
             * 
             * <strong>example:</strong>
             * <p>The balance of distributing write requests</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>writeRequestBalance</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The unit of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>&quot;&quot;</p>
             */
            public Builder unit(String unit) {
                this.unit = unit;
                return this;
            }

            /**
             * <p>The value of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>1.0</p>
             */
            public Builder value(Float value) {
                this.value = value;
                return this;
            }

            public WriteRequestBalance build() {
                return new WriteRequestBalance(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDoctorHBaseTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorHBaseTablesResponseBody</p>
     */
    public static class Metrics extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ColdAccessDay")
        private ColdAccessDay coldAccessDay;

        @com.aliyun.core.annotation.NameInMap("ColdConfigDay")
        private ColdConfigDay coldConfigDay;

        @com.aliyun.core.annotation.NameInMap("ColdDataSize")
        private ColdDataSize coldDataSize;

        @com.aliyun.core.annotation.NameInMap("DailyReadRequest")
        private DailyReadRequest dailyReadRequest;

        @com.aliyun.core.annotation.NameInMap("DailyReadRequestDayGrowthRatio")
        private DailyReadRequestDayGrowthRatio dailyReadRequestDayGrowthRatio;

        @com.aliyun.core.annotation.NameInMap("DailyWriteRequest")
        private DailyWriteRequest dailyWriteRequest;

        @com.aliyun.core.annotation.NameInMap("DailyWriteRequestDayGrowthRatio")
        private DailyWriteRequestDayGrowthRatio dailyWriteRequestDayGrowthRatio;

        @com.aliyun.core.annotation.NameInMap("FreezeConfigDay")
        private FreezeConfigDay freezeConfigDay;

        @com.aliyun.core.annotation.NameInMap("FreezeDataSize")
        private FreezeDataSize freezeDataSize;

        @com.aliyun.core.annotation.NameInMap("HotDataSize")
        private HotDataSize hotDataSize;

        @com.aliyun.core.annotation.NameInMap("Locality")
        private Locality locality;

        @com.aliyun.core.annotation.NameInMap("ReadRequestBalance")
        private ReadRequestBalance readRequestBalance;

        @com.aliyun.core.annotation.NameInMap("RegionBalance")
        private RegionBalance regionBalance;

        @com.aliyun.core.annotation.NameInMap("RegionCount")
        private RegionCount regionCount;

        @com.aliyun.core.annotation.NameInMap("RegionCountDayGrowthRatio")
        private RegionCountDayGrowthRatio regionCountDayGrowthRatio;

        @com.aliyun.core.annotation.NameInMap("RegionServerCount")
        private RegionServerCount regionServerCount;

        @com.aliyun.core.annotation.NameInMap("RequestBalance")
        private RequestBalance requestBalance;

        @com.aliyun.core.annotation.NameInMap("StoreFileCount")
        private StoreFileCount storeFileCount;

        @com.aliyun.core.annotation.NameInMap("StoreFileCountDayGrowthRatio")
        private StoreFileCountDayGrowthRatio storeFileCountDayGrowthRatio;

        @com.aliyun.core.annotation.NameInMap("TableSize")
        private TableSize tableSize;

        @com.aliyun.core.annotation.NameInMap("TableSizeDayGrowthRatio")
        private TableSizeDayGrowthRatio tableSizeDayGrowthRatio;

        @com.aliyun.core.annotation.NameInMap("WarmConfigDay")
        private WarmConfigDay warmConfigDay;

        @com.aliyun.core.annotation.NameInMap("WarmDataSize")
        private WarmDataSize warmDataSize;

        @com.aliyun.core.annotation.NameInMap("WriteRequestBalance")
        private WriteRequestBalance writeRequestBalance;

        private Metrics(Builder builder) {
            this.coldAccessDay = builder.coldAccessDay;
            this.coldConfigDay = builder.coldConfigDay;
            this.coldDataSize = builder.coldDataSize;
            this.dailyReadRequest = builder.dailyReadRequest;
            this.dailyReadRequestDayGrowthRatio = builder.dailyReadRequestDayGrowthRatio;
            this.dailyWriteRequest = builder.dailyWriteRequest;
            this.dailyWriteRequestDayGrowthRatio = builder.dailyWriteRequestDayGrowthRatio;
            this.freezeConfigDay = builder.freezeConfigDay;
            this.freezeDataSize = builder.freezeDataSize;
            this.hotDataSize = builder.hotDataSize;
            this.locality = builder.locality;
            this.readRequestBalance = builder.readRequestBalance;
            this.regionBalance = builder.regionBalance;
            this.regionCount = builder.regionCount;
            this.regionCountDayGrowthRatio = builder.regionCountDayGrowthRatio;
            this.regionServerCount = builder.regionServerCount;
            this.requestBalance = builder.requestBalance;
            this.storeFileCount = builder.storeFileCount;
            this.storeFileCountDayGrowthRatio = builder.storeFileCountDayGrowthRatio;
            this.tableSize = builder.tableSize;
            this.tableSizeDayGrowthRatio = builder.tableSizeDayGrowthRatio;
            this.warmConfigDay = builder.warmConfigDay;
            this.warmDataSize = builder.warmDataSize;
            this.writeRequestBalance = builder.writeRequestBalance;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Metrics create() {
            return builder().build();
        }

        /**
         * @return coldAccessDay
         */
        public ColdAccessDay getColdAccessDay() {
            return this.coldAccessDay;
        }

        /**
         * @return coldConfigDay
         */
        public ColdConfigDay getColdConfigDay() {
            return this.coldConfigDay;
        }

        /**
         * @return coldDataSize
         */
        public ColdDataSize getColdDataSize() {
            return this.coldDataSize;
        }

        /**
         * @return dailyReadRequest
         */
        public DailyReadRequest getDailyReadRequest() {
            return this.dailyReadRequest;
        }

        /**
         * @return dailyReadRequestDayGrowthRatio
         */
        public DailyReadRequestDayGrowthRatio getDailyReadRequestDayGrowthRatio() {
            return this.dailyReadRequestDayGrowthRatio;
        }

        /**
         * @return dailyWriteRequest
         */
        public DailyWriteRequest getDailyWriteRequest() {
            return this.dailyWriteRequest;
        }

        /**
         * @return dailyWriteRequestDayGrowthRatio
         */
        public DailyWriteRequestDayGrowthRatio getDailyWriteRequestDayGrowthRatio() {
            return this.dailyWriteRequestDayGrowthRatio;
        }

        /**
         * @return freezeConfigDay
         */
        public FreezeConfigDay getFreezeConfigDay() {
            return this.freezeConfigDay;
        }

        /**
         * @return freezeDataSize
         */
        public FreezeDataSize getFreezeDataSize() {
            return this.freezeDataSize;
        }

        /**
         * @return hotDataSize
         */
        public HotDataSize getHotDataSize() {
            return this.hotDataSize;
        }

        /**
         * @return locality
         */
        public Locality getLocality() {
            return this.locality;
        }

        /**
         * @return readRequestBalance
         */
        public ReadRequestBalance getReadRequestBalance() {
            return this.readRequestBalance;
        }

        /**
         * @return regionBalance
         */
        public RegionBalance getRegionBalance() {
            return this.regionBalance;
        }

        /**
         * @return regionCount
         */
        public RegionCount getRegionCount() {
            return this.regionCount;
        }

        /**
         * @return regionCountDayGrowthRatio
         */
        public RegionCountDayGrowthRatio getRegionCountDayGrowthRatio() {
            return this.regionCountDayGrowthRatio;
        }

        /**
         * @return regionServerCount
         */
        public RegionServerCount getRegionServerCount() {
            return this.regionServerCount;
        }

        /**
         * @return requestBalance
         */
        public RequestBalance getRequestBalance() {
            return this.requestBalance;
        }

        /**
         * @return storeFileCount
         */
        public StoreFileCount getStoreFileCount() {
            return this.storeFileCount;
        }

        /**
         * @return storeFileCountDayGrowthRatio
         */
        public StoreFileCountDayGrowthRatio getStoreFileCountDayGrowthRatio() {
            return this.storeFileCountDayGrowthRatio;
        }

        /**
         * @return tableSize
         */
        public TableSize getTableSize() {
            return this.tableSize;
        }

        /**
         * @return tableSizeDayGrowthRatio
         */
        public TableSizeDayGrowthRatio getTableSizeDayGrowthRatio() {
            return this.tableSizeDayGrowthRatio;
        }

        /**
         * @return warmConfigDay
         */
        public WarmConfigDay getWarmConfigDay() {
            return this.warmConfigDay;
        }

        /**
         * @return warmDataSize
         */
        public WarmDataSize getWarmDataSize() {
            return this.warmDataSize;
        }

        /**
         * @return writeRequestBalance
         */
        public WriteRequestBalance getWriteRequestBalance() {
            return this.writeRequestBalance;
        }

        public static final class Builder {
            private ColdAccessDay coldAccessDay; 
            private ColdConfigDay coldConfigDay; 
            private ColdDataSize coldDataSize; 
            private DailyReadRequest dailyReadRequest; 
            private DailyReadRequestDayGrowthRatio dailyReadRequestDayGrowthRatio; 
            private DailyWriteRequest dailyWriteRequest; 
            private DailyWriteRequestDayGrowthRatio dailyWriteRequestDayGrowthRatio; 
            private FreezeConfigDay freezeConfigDay; 
            private FreezeDataSize freezeDataSize; 
            private HotDataSize hotDataSize; 
            private Locality locality; 
            private ReadRequestBalance readRequestBalance; 
            private RegionBalance regionBalance; 
            private RegionCount regionCount; 
            private RegionCountDayGrowthRatio regionCountDayGrowthRatio; 
            private RegionServerCount regionServerCount; 
            private RequestBalance requestBalance; 
            private StoreFileCount storeFileCount; 
            private StoreFileCountDayGrowthRatio storeFileCountDayGrowthRatio; 
            private TableSize tableSize; 
            private TableSizeDayGrowthRatio tableSizeDayGrowthRatio; 
            private WarmConfigDay warmConfigDay; 
            private WarmDataSize warmDataSize; 
            private WriteRequestBalance writeRequestBalance; 

            private Builder() {
            } 

            private Builder(Metrics model) {
                this.coldAccessDay = model.coldAccessDay;
                this.coldConfigDay = model.coldConfigDay;
                this.coldDataSize = model.coldDataSize;
                this.dailyReadRequest = model.dailyReadRequest;
                this.dailyReadRequestDayGrowthRatio = model.dailyReadRequestDayGrowthRatio;
                this.dailyWriteRequest = model.dailyWriteRequest;
                this.dailyWriteRequestDayGrowthRatio = model.dailyWriteRequestDayGrowthRatio;
                this.freezeConfigDay = model.freezeConfigDay;
                this.freezeDataSize = model.freezeDataSize;
                this.hotDataSize = model.hotDataSize;
                this.locality = model.locality;
                this.readRequestBalance = model.readRequestBalance;
                this.regionBalance = model.regionBalance;
                this.regionCount = model.regionCount;
                this.regionCountDayGrowthRatio = model.regionCountDayGrowthRatio;
                this.regionServerCount = model.regionServerCount;
                this.requestBalance = model.requestBalance;
                this.storeFileCount = model.storeFileCount;
                this.storeFileCountDayGrowthRatio = model.storeFileCountDayGrowthRatio;
                this.tableSize = model.tableSize;
                this.tableSizeDayGrowthRatio = model.tableSizeDayGrowthRatio;
                this.warmConfigDay = model.warmConfigDay;
                this.warmDataSize = model.warmDataSize;
                this.writeRequestBalance = model.writeRequestBalance;
            } 

            /**
             * <p>The number of days the table has not been accessed.</p>
             */
            public Builder coldAccessDay(ColdAccessDay coldAccessDay) {
                this.coldAccessDay = coldAccessDay;
                return this;
            }

            /**
             * <p>The configured number of access days for cold data.</p>
             */
            public Builder coldConfigDay(ColdConfigDay coldConfigDay) {
                this.coldConfigDay = coldConfigDay;
                return this;
            }

            /**
             * <p>The size of cold data.</p>
             */
            public Builder coldDataSize(ColdDataSize coldDataSize) {
                this.coldDataSize = coldDataSize;
                return this;
            }

            /**
             * <p>The total number of daily read requests for the table.</p>
             */
            public Builder dailyReadRequest(DailyReadRequest dailyReadRequest) {
                this.dailyReadRequest = dailyReadRequest;
                return this;
            }

            /**
             * <p>The daily growth ratio of the daily read request count.</p>
             */
            public Builder dailyReadRequestDayGrowthRatio(DailyReadRequestDayGrowthRatio dailyReadRequestDayGrowthRatio) {
                this.dailyReadRequestDayGrowthRatio = dailyReadRequestDayGrowthRatio;
                return this;
            }

            /**
             * <p>The total number of daily write requests for the table.</p>
             */
            public Builder dailyWriteRequest(DailyWriteRequest dailyWriteRequest) {
                this.dailyWriteRequest = dailyWriteRequest;
                return this;
            }

            /**
             * <p>The daily growth ratio of the daily write request count.</p>
             */
            public Builder dailyWriteRequestDayGrowthRatio(DailyWriteRequestDayGrowthRatio dailyWriteRequestDayGrowthRatio) {
                this.dailyWriteRequestDayGrowthRatio = dailyWriteRequestDayGrowthRatio;
                return this;
            }

            /**
             * <p>The configured number of access days for frozen data.</p>
             */
            public Builder freezeConfigDay(FreezeConfigDay freezeConfigDay) {
                this.freezeConfigDay = freezeConfigDay;
                return this;
            }

            /**
             * <p>The size of frozen data.</p>
             */
            public Builder freezeDataSize(FreezeDataSize freezeDataSize) {
                this.freezeDataSize = freezeDataSize;
                return this;
            }

            /**
             * <p>The size of hot data.</p>
             */
            public Builder hotDataSize(HotDataSize hotDataSize) {
                this.hotDataSize = hotDataSize;
                return this;
            }

            /**
             * <p>The locality rate.</p>
             */
            public Builder locality(Locality locality) {
                this.locality = locality;
                return this;
            }

            /**
             * <p>The read request balance.</p>
             */
            public Builder readRequestBalance(ReadRequestBalance readRequestBalance) {
                this.readRequestBalance = readRequestBalance;
                return this;
            }

            /**
             * <p>The region balance.</p>
             */
            public Builder regionBalance(RegionBalance regionBalance) {
                this.regionBalance = regionBalance;
                return this;
            }

            /**
             * <p>The number of regions that host the table.</p>
             */
            public Builder regionCount(RegionCount regionCount) {
                this.regionCount = regionCount;
                return this;
            }

            /**
             * <p>The daily growth ratio of the region count.</p>
             */
            public Builder regionCountDayGrowthRatio(RegionCountDayGrowthRatio regionCountDayGrowthRatio) {
                this.regionCountDayGrowthRatio = regionCountDayGrowthRatio;
                return this;
            }

            /**
             * <p>The number of region servers that host the table.</p>
             */
            public Builder regionServerCount(RegionServerCount regionServerCount) {
                this.regionServerCount = regionServerCount;
                return this;
            }

            /**
             * <p>The request balance.</p>
             */
            public Builder requestBalance(RequestBalance requestBalance) {
                this.requestBalance = requestBalance;
                return this;
            }

            /**
             * <p>The number of store files.</p>
             */
            public Builder storeFileCount(StoreFileCount storeFileCount) {
                this.storeFileCount = storeFileCount;
                return this;
            }

            /**
             * <p>The daily growth ratio of the store file count.</p>
             */
            public Builder storeFileCountDayGrowthRatio(StoreFileCountDayGrowthRatio storeFileCountDayGrowthRatio) {
                this.storeFileCountDayGrowthRatio = storeFileCountDayGrowthRatio;
                return this;
            }

            /**
             * <p>The size of the table.</p>
             */
            public Builder tableSize(TableSize tableSize) {
                this.tableSize = tableSize;
                return this;
            }

            /**
             * <p>The daily growth ratio of the table size.</p>
             */
            public Builder tableSizeDayGrowthRatio(TableSizeDayGrowthRatio tableSizeDayGrowthRatio) {
                this.tableSizeDayGrowthRatio = tableSizeDayGrowthRatio;
                return this;
            }

            /**
             * <p>The configured number of access days for warm data.</p>
             */
            public Builder warmConfigDay(WarmConfigDay warmConfigDay) {
                this.warmConfigDay = warmConfigDay;
                return this;
            }

            /**
             * <p>The size of warm data.</p>
             */
            public Builder warmDataSize(WarmDataSize warmDataSize) {
                this.warmDataSize = warmDataSize;
                return this;
            }

            /**
             * <p>The write request balance.</p>
             */
            public Builder writeRequestBalance(WriteRequestBalance writeRequestBalance) {
                this.writeRequestBalance = writeRequestBalance;
                return this;
            }

            public Metrics build() {
                return new Metrics(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDoctorHBaseTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorHBaseTablesResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Analysis")
        private Analysis analysis;

        @com.aliyun.core.annotation.NameInMap("Metrics")
        private Metrics metrics;

        @com.aliyun.core.annotation.NameInMap("TableName")
        private String tableName;

        private Data(Builder builder) {
            this.analysis = builder.analysis;
            this.metrics = builder.metrics;
            this.tableName = builder.tableName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return analysis
         */
        public Analysis getAnalysis() {
            return this.analysis;
        }

        /**
         * @return metrics
         */
        public Metrics getMetrics() {
            return this.metrics;
        }

        /**
         * @return tableName
         */
        public String getTableName() {
            return this.tableName;
        }

        public static final class Builder {
            private Analysis analysis; 
            private Metrics metrics; 
            private String tableName; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.analysis = model.analysis;
                this.metrics = model.metrics;
                this.tableName = model.tableName;
            } 

            /**
             * <p>The diagnostic result.</p>
             */
            public Builder analysis(Analysis analysis) {
                this.analysis = analysis;
                return this;
            }

            /**
             * <p>The metric information.</p>
             */
            public Builder metrics(Metrics metrics) {
                this.metrics = metrics;
                return this;
            }

            /**
             * <p>The name of the table.</p>
             * 
             * <strong>example:</strong>
             * <p>tb_item</p>
             */
            public Builder tableName(String tableName) {
                this.tableName = tableName;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
