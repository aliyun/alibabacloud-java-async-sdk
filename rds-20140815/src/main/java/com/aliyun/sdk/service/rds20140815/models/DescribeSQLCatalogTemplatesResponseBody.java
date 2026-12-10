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
 * {@link DescribeSQLCatalogTemplatesResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeSQLCatalogTemplatesResponseBody</p>
 */
public class DescribeSQLCatalogTemplatesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DataCompleteness")
    private DataCompleteness dataCompleteness;

    @com.aliyun.core.annotation.NameInMap("Generation")
    private Long generation;

    @com.aliyun.core.annotation.NameInMap("LatestSourceCompleteThrough")
    private String latestSourceCompleteThrough;

    @com.aliyun.core.annotation.NameInMap("LatestSourceSnapshotId")
    private String latestSourceSnapshotId;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("NormalizerVersion")
    private String normalizerVersion;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("StatisticsWindow")
    private String statisticsWindow;

    @com.aliyun.core.annotation.NameInMap("Templates")
    private java.util.List<Templates> templates;

    @com.aliyun.core.annotation.NameInMap("TimeBucketInterval")
    private String timeBucketInterval;

    @com.aliyun.core.annotation.NameInMap("TrendPoints")
    private java.util.List<TrendPoints> trendPoints;

    @com.aliyun.core.annotation.NameInMap("TrendTemplates")
    private java.util.List<TrendTemplates> trendTemplates;

    @com.aliyun.core.annotation.NameInMap("WindowEndTime")
    private String windowEndTime;

    @com.aliyun.core.annotation.NameInMap("WindowStartTime")
    private String windowStartTime;

    private DescribeSQLCatalogTemplatesResponseBody(Builder builder) {
        this.dataCompleteness = builder.dataCompleteness;
        this.generation = builder.generation;
        this.latestSourceCompleteThrough = builder.latestSourceCompleteThrough;
        this.latestSourceSnapshotId = builder.latestSourceSnapshotId;
        this.nextToken = builder.nextToken;
        this.normalizerVersion = builder.normalizerVersion;
        this.requestId = builder.requestId;
        this.statisticsWindow = builder.statisticsWindow;
        this.templates = builder.templates;
        this.timeBucketInterval = builder.timeBucketInterval;
        this.trendPoints = builder.trendPoints;
        this.trendTemplates = builder.trendTemplates;
        this.windowEndTime = builder.windowEndTime;
        this.windowStartTime = builder.windowStartTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSQLCatalogTemplatesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dataCompleteness
     */
    public DataCompleteness getDataCompleteness() {
        return this.dataCompleteness;
    }

    /**
     * @return generation
     */
    public Long getGeneration() {
        return this.generation;
    }

    /**
     * @return latestSourceCompleteThrough
     */
    public String getLatestSourceCompleteThrough() {
        return this.latestSourceCompleteThrough;
    }

    /**
     * @return latestSourceSnapshotId
     */
    public String getLatestSourceSnapshotId() {
        return this.latestSourceSnapshotId;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return normalizerVersion
     */
    public String getNormalizerVersion() {
        return this.normalizerVersion;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return statisticsWindow
     */
    public String getStatisticsWindow() {
        return this.statisticsWindow;
    }

    /**
     * @return templates
     */
    public java.util.List<Templates> getTemplates() {
        return this.templates;
    }

    /**
     * @return timeBucketInterval
     */
    public String getTimeBucketInterval() {
        return this.timeBucketInterval;
    }

    /**
     * @return trendPoints
     */
    public java.util.List<TrendPoints> getTrendPoints() {
        return this.trendPoints;
    }

    /**
     * @return trendTemplates
     */
    public java.util.List<TrendTemplates> getTrendTemplates() {
        return this.trendTemplates;
    }

    /**
     * @return windowEndTime
     */
    public String getWindowEndTime() {
        return this.windowEndTime;
    }

    /**
     * @return windowStartTime
     */
    public String getWindowStartTime() {
        return this.windowStartTime;
    }

    public static final class Builder {
        private DataCompleteness dataCompleteness; 
        private Long generation; 
        private String latestSourceCompleteThrough; 
        private String latestSourceSnapshotId; 
        private String nextToken; 
        private String normalizerVersion; 
        private String requestId; 
        private String statisticsWindow; 
        private java.util.List<Templates> templates; 
        private String timeBucketInterval; 
        private java.util.List<TrendPoints> trendPoints; 
        private java.util.List<TrendTemplates> trendTemplates; 
        private String windowEndTime; 
        private String windowStartTime; 

        private Builder() {
        } 

        private Builder(DescribeSQLCatalogTemplatesResponseBody model) {
            this.dataCompleteness = model.dataCompleteness;
            this.generation = model.generation;
            this.latestSourceCompleteThrough = model.latestSourceCompleteThrough;
            this.latestSourceSnapshotId = model.latestSourceSnapshotId;
            this.nextToken = model.nextToken;
            this.normalizerVersion = model.normalizerVersion;
            this.requestId = model.requestId;
            this.statisticsWindow = model.statisticsWindow;
            this.templates = model.templates;
            this.timeBucketInterval = model.timeBucketInterval;
            this.trendPoints = model.trendPoints;
            this.trendTemplates = model.trendTemplates;
            this.windowEndTime = model.windowEndTime;
            this.windowStartTime = model.windowStartTime;
        } 

        /**
         * <p>The data watermark and completeness status for this read operation. This only describes the visible commit range and does not prove zero data loss at the source.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Status&quot;:&quot;READY&quot;,&quot;CompleteThrough&quot;:&quot;2026-12-01T00:00:00Z&quot;}</p>
         */
        public Builder dataCompleteness(DataCompleteness dataCompleteness) {
            this.dataCompleteness = dataCompleteness;
            return this;
        }

        /**
         * <p>The catalog release version for this read operation, which is used to interpret the version and pagination consistency of template facts.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder generation(Long generation) {
            this.generation = generation;
            return this;
        }

        /**
         * <p>The source commit watermark for the template facts in ISO 8601 format. This is not a proof of end-to-end zero data loss from the source to the data lake.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        public Builder latestSourceCompleteThrough(String latestSourceCompleteThrough) {
            this.latestSourceCompleteThrough = latestSourceCompleteThrough;
            return this;
        }

        /**
         * <p>The source snapshot identifier corresponding to the currently published template facts. This identifier cannot be parsed by the client.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        public Builder latestSourceSnapshotId(String latestSourceSnapshotId) {
            this.latestSourceSnapshotId = latestSourceSnapshotId;
            return this;
        }

        /**
         * <p>The opaque cursor for the next page. To retrieve the next page, keep all other parameters identical and replace only this value. An empty value indicates that the read view is fully consumed. If the cursor expires, restart the query from the first page.</p>
         * 
         * <strong>example:</strong>
         * <p>opaque-token-from-previous-response</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The SQL template normalization rule version. Template identifiers or text may change after an upgrade.</p>
         * 
         * <strong>example:</strong>
         * <p>normalizer-version-from-response</p>
         */
        public Builder normalizerVersion(String normalizerVersion) {
            this.normalizerVersion = normalizerVersion;
            return this;
        }

        /**
         * <p>The request ID used for troubleshooting. This is not an asynchronous task ID.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-0000-0000-000000000000</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The statistics mode. ROLLING_7_DAYS represents the catalog fact window, and QUERY_RANGE represents the user-specified time window. Do not mix metrics between modes.</p>
         * 
         * <strong>example:</strong>
         * <p>ROLLING_7_DAYS</p>
         */
        public Builder statisticsWindow(String statisticsWindow) {
            this.statisticsWindow = statisticsWindow;
            return this;
        }

        /**
         * <p>The list of SQL template profiles. The list does not return the template text or anomaly evidence.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;TemplateId&quot;:&quot;t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa&quot;,&quot;TemplateSQLSHA256&quot;:&quot;example&quot;,&quot;TemplateSQLFullBytes&quot;:1,&quot;TemplateSQLStoredBytes&quot;:1,&quot;TemplateSQLTruncated&quot;:false,&quot;SQLType&quot;:&quot;SELECT&quot;,&quot;DatabaseName&quot;:&quot;example_db&quot;,&quot;TableNames&quot;:[&quot;example_table&quot;],&quot;ParameterVersion&quot;:&quot;example&quot;,&quot;ParameterHash&quot;:&quot;example&quot;,&quot;ExecutionCountTotal&quot;:1,&quot;ExecutionCount30Days&quot;:1,&quot;UsageWindowStart&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;UsageWindowEnd&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;ErrorCount30Days&quot;:1,&quot;ErrorRate30Days&quot;:&quot;example&quot;,&quot;AverageLatencyMicroseconds30Days&quot;:1,&quot;MaximumLatencyMicroseconds30Days&quot;:1,&quot;P95LatencyMicroseconds30Days&quot;:1,&quot;RowsExamined30Days&quot;:1,&quot;AffectedRows30Days&quot;:1,&quot;FirstSeenAt&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;LastSeenAt&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;AnomalyFlags&quot;:[&quot;example&quot;],&quot;SourceSnapshotId&quot;:&quot;example&quot;,&quot;SourceCompleteThrough&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;UpdatedGeneration&quot;:1,&quot;ExecutionCount7Days&quot;:1,&quot;ErrorCount7Days&quot;:1,&quot;ErrorRate7Days&quot;:&quot;0.0100000000&quot;,&quot;LatencySampleCount7Days&quot;:1,&quot;AverageLatencyMicroseconds7Days&quot;:1,&quot;MaximumLatencyMicroseconds7Days&quot;:1,&quot;P95LatencyMicroseconds7Days&quot;:1,&quot;P99LatencyMicroseconds7Days&quot;:1,&quot;RowsExamined7Days&quot;:1,&quot;AffectedRows7Days&quot;:1,&quot;FactsAsOf&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;CoverageStart&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;CoverageMode&quot;:&quot;coverage-mode-from-response&quot;,&quot;CurrentTop&quot;:true,&quot;ProfileStatus&quot;:&quot;READY&quot;,&quot;ProfileTaskId&quot;:&quot;00000000-0000-0000-0000-000000000001&quot;,&quot;Profile&quot;:{},&quot;ManualProfile&quot;:{},&quot;Tags&quot;:[&quot;example&quot;],&quot;ThrottleRuleReferences&quot;:[{}],&quot;AlertRuleReferences&quot;:[{}],&quot;ProfileVersion&quot;:1,&quot;SQLDigest&quot;:&quot;aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa&quot;,&quot;TemplateSQL&quot;:&quot;SELECT id FROM example_table WHERE id = ?&quot;,&quot;CatalogAvailable&quot;:false,&quot;WindowMetrics&quot;:{&quot;ExecutionCount&quot;:1,&quot;ErrorCount&quot;:1,&quot;AverageLatencyMicroseconds&quot;:1,&quot;MaximumLatencyMicroseconds&quot;:1,&quot;RowsExamined&quot;:1},&quot;TableList&quot;:&quot;example_table&quot;}]</p>
         */
        public Builder templates(java.util.List<Templates> templates) {
            this.templates = templates;
            return this;
        }

        /**
         * <p>The window trend granularity. Valid values: 1m, 5m, 15m, 1h, 6h, and 1d. If this parameter is omitted, the service selects a granularity that meets the data point budget.</p>
         * 
         * <strong>example:</strong>
         * <p>1h</p>
         */
        public Builder timeBucketInterval(String timeBucketInterval) {
            this.timeBucketInterval = timeBucketInterval;
            return this;
        }

        /**
         * <p>The trend time buckets for the template. The standard mode uses existing calendar-day facts, and the window mode uses the specified time window. Missing coverage cannot be filled with zeros.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;TemplateId&quot;:&quot;t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa&quot;,&quot;BucketStart&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;ExecutionCount&quot;:1}]</p>
         */
        public Builder trendPoints(java.util.List<TrendPoints> trendPoints) {
            this.trendPoints = trendPoints;
            return this;
        }

        /**
         * <p>The fixed top 5 members selected by total execution count across the full window, independent of ranking metrics.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;TemplateId&quot;:&quot;t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa&quot;,&quot;TemplateSQLSHA256&quot;:&quot;example&quot;,&quot;TemplateSQLFullBytes&quot;:1,&quot;TemplateSQLStoredBytes&quot;:1,&quot;TemplateSQLTruncated&quot;:false,&quot;SQLType&quot;:&quot;SELECT&quot;,&quot;DatabaseName&quot;:&quot;example_db&quot;,&quot;TableNames&quot;:[&quot;example_table&quot;],&quot;ParameterVersion&quot;:&quot;example&quot;,&quot;ParameterHash&quot;:&quot;example&quot;,&quot;ExecutionCountTotal&quot;:1,&quot;ExecutionCount30Days&quot;:1,&quot;UsageWindowStart&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;UsageWindowEnd&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;ErrorCount30Days&quot;:1,&quot;ErrorRate30Days&quot;:&quot;example&quot;,&quot;AverageLatencyMicroseconds30Days&quot;:1,&quot;MaximumLatencyMicroseconds30Days&quot;:1,&quot;P95LatencyMicroseconds30Days&quot;:1,&quot;RowsExamined30Days&quot;:1,&quot;AffectedRows30Days&quot;:1,&quot;FirstSeenAt&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;LastSeenAt&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;AnomalyFlags&quot;:[&quot;example&quot;],&quot;SourceSnapshotId&quot;:&quot;example&quot;,&quot;SourceCompleteThrough&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;UpdatedGeneration&quot;:1,&quot;ExecutionCount7Days&quot;:1,&quot;ErrorCount7Days&quot;:1,&quot;ErrorRate7Days&quot;:&quot;0.0100000000&quot;,&quot;LatencySampleCount7Days&quot;:1,&quot;AverageLatencyMicroseconds7Days&quot;:1,&quot;MaximumLatencyMicroseconds7Days&quot;:1,&quot;P95LatencyMicroseconds7Days&quot;:1,&quot;P99LatencyMicroseconds7Days&quot;:1,&quot;RowsExamined7Days&quot;:1,&quot;AffectedRows7Days&quot;:1,&quot;FactsAsOf&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;CoverageStart&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;CoverageMode&quot;:&quot;coverage-mode-from-response&quot;,&quot;CurrentTop&quot;:true,&quot;ProfileStatus&quot;:&quot;READY&quot;,&quot;ProfileTaskId&quot;:&quot;00000000-0000-0000-0000-000000000001&quot;,&quot;Profile&quot;:{},&quot;ManualProfile&quot;:{},&quot;Tags&quot;:[&quot;example&quot;],&quot;ThrottleRuleReferences&quot;:[{}],&quot;AlertRuleReferences&quot;:[{}],&quot;ProfileVersion&quot;:1,&quot;SQLDigest&quot;:&quot;aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa&quot;,&quot;CatalogAvailable&quot;:false,&quot;TemplateSQL&quot;:&quot;SELECT id FROM example_table WHERE id = ?&quot;,&quot;WindowMetrics&quot;:{&quot;ExecutionCount&quot;:1,&quot;ErrorCount&quot;:1,&quot;AverageLatencyMicroseconds&quot;:1,&quot;MaximumLatencyMicroseconds&quot;:1,&quot;RowsExamined&quot;:1}}]</p>
         */
        public Builder trendTemplates(java.util.List<TrendTemplates> trendTemplates) {
            this.trendTemplates = trendTemplates;
            return this;
        }

        /**
         * <p>The end time of the current analysis window in ISO 8601 format. This end time is exclusive.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        public Builder windowEndTime(String windowEndTime) {
            this.windowEndTime = windowEndTime;
            return this;
        }

        /**
         * <p>The start time of the current analysis window in ISO 8601 format. This field can be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00Z</p>
         */
        public Builder windowStartTime(String windowStartTime) {
            this.windowStartTime = windowStartTime;
            return this;
        }

        public DescribeSQLCatalogTemplatesResponseBody build() {
            return new DescribeSQLCatalogTemplatesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeSQLCatalogTemplatesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSQLCatalogTemplatesResponseBody</p>
     */
    public static class DataCompleteness extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CompleteThrough")
        private String completeThrough;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private DataCompleteness(Builder builder) {
            this.completeThrough = builder.completeThrough;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataCompleteness create() {
            return builder().build();
        }

        /**
         * @return completeThrough
         */
        public String getCompleteThrough() {
            return this.completeThrough;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String completeThrough; 
            private String status; 

            private Builder() {
            } 

            private Builder(DataCompleteness model) {
                this.completeThrough = model.completeThrough;
                this.status = model.status;
            } 

            /**
             * <p>The data watermark in ISO 8601 format. The entire window cannot be considered complete if this timestamp is earlier than the request end time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T00:00:00Z</p>
             */
            public Builder completeThrough(String completeThrough) {
                this.completeThrough = completeThrough;
                return this;
            }

            /**
             * <p>The current data completeness status. Combine this with CompleteThrough to determine the window coverage. The status itself does not prove end-to-end zero data loss.</p>
             * 
             * <strong>example:</strong>
             * <p>READY</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public DataCompleteness build() {
                return new DataCompleteness(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSQLCatalogTemplatesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSQLCatalogTemplatesResponseBody</p>
     */
    public static class WindowMetrics extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AverageLatencyMicroseconds")
        private Double averageLatencyMicroseconds;

        @com.aliyun.core.annotation.NameInMap("ErrorCount")
        private Long errorCount;

        @com.aliyun.core.annotation.NameInMap("ExecutionCount")
        private Long executionCount;

        @com.aliyun.core.annotation.NameInMap("MaximumLatencyMicroseconds")
        private Long maximumLatencyMicroseconds;

        @com.aliyun.core.annotation.NameInMap("RowsExamined")
        private Long rowsExamined;

        private WindowMetrics(Builder builder) {
            this.averageLatencyMicroseconds = builder.averageLatencyMicroseconds;
            this.errorCount = builder.errorCount;
            this.executionCount = builder.executionCount;
            this.maximumLatencyMicroseconds = builder.maximumLatencyMicroseconds;
            this.rowsExamined = builder.rowsExamined;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static WindowMetrics create() {
            return builder().build();
        }

        /**
         * @return averageLatencyMicroseconds
         */
        public Double getAverageLatencyMicroseconds() {
            return this.averageLatencyMicroseconds;
        }

        /**
         * @return errorCount
         */
        public Long getErrorCount() {
            return this.errorCount;
        }

        /**
         * @return executionCount
         */
        public Long getExecutionCount() {
            return this.executionCount;
        }

        /**
         * @return maximumLatencyMicroseconds
         */
        public Long getMaximumLatencyMicroseconds() {
            return this.maximumLatencyMicroseconds;
        }

        /**
         * @return rowsExamined
         */
        public Long getRowsExamined() {
            return this.rowsExamined;
        }

        public static final class Builder {
            private Double averageLatencyMicroseconds; 
            private Long errorCount; 
            private Long executionCount; 
            private Long maximumLatencyMicroseconds; 
            private Long rowsExamined; 

            private Builder() {
            } 

            private Builder(WindowMetrics model) {
                this.averageLatencyMicroseconds = model.averageLatencyMicroseconds;
                this.errorCount = model.errorCount;
                this.executionCount = model.executionCount;
                this.maximumLatencyMicroseconds = model.maximumLatencyMicroseconds;
                this.rowsExamined = model.rowsExamined;
            } 

            /**
             * <p>The average execution duration in the specified window in microseconds. This value can be a decimal.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder averageLatencyMicroseconds(Double averageLatencyMicroseconds) {
                this.averageLatencyMicroseconds = averageLatencyMicroseconds;
                return this;
            }

            /**
             * <p>The number of failed executions in the specified window.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder errorCount(Long errorCount) {
                this.errorCount = errorCount;
                return this;
            }

            /**
             * <p>The number of executions in the current time bucket or specified window.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder executionCount(Long executionCount) {
                this.executionCount = executionCount;
                return this;
            }

            /**
             * <p>The maximum execution duration in the specified window in microseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder maximumLatencyMicroseconds(Long maximumLatencyMicroseconds) {
                this.maximumLatencyMicroseconds = maximumLatencyMicroseconds;
                return this;
            }

            /**
             * <p>The total number of rows examined in the specified window. This is not an average value.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder rowsExamined(Long rowsExamined) {
                this.rowsExamined = rowsExamined;
                return this;
            }

            public WindowMetrics build() {
                return new WindowMetrics(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSQLCatalogTemplatesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSQLCatalogTemplatesResponseBody</p>
     */
    public static class Templates extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AffectedRows30Days")
        private Long affectedRows30Days;

        @com.aliyun.core.annotation.NameInMap("AffectedRows7Days")
        private Long affectedRows7Days;

        @com.aliyun.core.annotation.NameInMap("AlertRuleReferences")
        private java.util.List<java.util.Map<String, ?>> alertRuleReferences;

        @com.aliyun.core.annotation.NameInMap("AnomalyFlags")
        private java.util.List<String> anomalyFlags;

        @com.aliyun.core.annotation.NameInMap("AverageLatencyMicroseconds30Days")
        private Long averageLatencyMicroseconds30Days;

        @com.aliyun.core.annotation.NameInMap("AverageLatencyMicroseconds7Days")
        private Long averageLatencyMicroseconds7Days;

        @com.aliyun.core.annotation.NameInMap("CatalogAvailable")
        private Boolean catalogAvailable;

        @com.aliyun.core.annotation.NameInMap("CoverageMode")
        private String coverageMode;

        @com.aliyun.core.annotation.NameInMap("CoverageStart")
        private String coverageStart;

        @com.aliyun.core.annotation.NameInMap("CurrentTop")
        private Boolean currentTop;

        @com.aliyun.core.annotation.NameInMap("DatabaseName")
        private String databaseName;

        @com.aliyun.core.annotation.NameInMap("ErrorCount30Days")
        private Long errorCount30Days;

        @com.aliyun.core.annotation.NameInMap("ErrorCount7Days")
        private Long errorCount7Days;

        @com.aliyun.core.annotation.NameInMap("ErrorRate30Days")
        private String errorRate30Days;

        @com.aliyun.core.annotation.NameInMap("ErrorRate7Days")
        private String errorRate7Days;

        @com.aliyun.core.annotation.NameInMap("ExecutionCount30Days")
        private Long executionCount30Days;

        @com.aliyun.core.annotation.NameInMap("ExecutionCount7Days")
        private Long executionCount7Days;

        @com.aliyun.core.annotation.NameInMap("ExecutionCountTotal")
        private Long executionCountTotal;

        @com.aliyun.core.annotation.NameInMap("FactsAsOf")
        private String factsAsOf;

        @com.aliyun.core.annotation.NameInMap("FirstSeenAt")
        private String firstSeenAt;

        @com.aliyun.core.annotation.NameInMap("LastSeenAt")
        private String lastSeenAt;

        @com.aliyun.core.annotation.NameInMap("LatencySampleCount7Days")
        private Long latencySampleCount7Days;

        @com.aliyun.core.annotation.NameInMap("ManualProfile")
        private java.util.Map<String, ?> manualProfile;

        @com.aliyun.core.annotation.NameInMap("MaximumLatencyMicroseconds30Days")
        private Long maximumLatencyMicroseconds30Days;

        @com.aliyun.core.annotation.NameInMap("MaximumLatencyMicroseconds7Days")
        private Long maximumLatencyMicroseconds7Days;

        @com.aliyun.core.annotation.NameInMap("P95LatencyMicroseconds30Days")
        private Long p95LatencyMicroseconds30Days;

        @com.aliyun.core.annotation.NameInMap("P95LatencyMicroseconds7Days")
        private Long p95LatencyMicroseconds7Days;

        @com.aliyun.core.annotation.NameInMap("P99LatencyMicroseconds7Days")
        private Long p99LatencyMicroseconds7Days;

        @com.aliyun.core.annotation.NameInMap("ParameterHash")
        private String parameterHash;

        @com.aliyun.core.annotation.NameInMap("ParameterVersion")
        private String parameterVersion;

        @com.aliyun.core.annotation.NameInMap("Profile")
        private java.util.Map<String, ?> profile;

        @com.aliyun.core.annotation.NameInMap("ProfileStatus")
        private String profileStatus;

        @com.aliyun.core.annotation.NameInMap("ProfileTaskId")
        private String profileTaskId;

        @com.aliyun.core.annotation.NameInMap("ProfileVersion")
        private Long profileVersion;

        @com.aliyun.core.annotation.NameInMap("RowsExamined30Days")
        private Long rowsExamined30Days;

        @com.aliyun.core.annotation.NameInMap("RowsExamined7Days")
        private Long rowsExamined7Days;

        @com.aliyun.core.annotation.NameInMap("SQLDigest")
        private String SQLDigest;

        @com.aliyun.core.annotation.NameInMap("SQLType")
        private String SQLType;

        @com.aliyun.core.annotation.NameInMap("SourceCompleteThrough")
        private String sourceCompleteThrough;

        @com.aliyun.core.annotation.NameInMap("SourceSnapshotId")
        private String sourceSnapshotId;

        @com.aliyun.core.annotation.NameInMap("TableList")
        private String tableList;

        @com.aliyun.core.annotation.NameInMap("TableNames")
        private java.util.List<String> tableNames;

        @com.aliyun.core.annotation.NameInMap("Tags")
        private java.util.List<String> tags;

        @com.aliyun.core.annotation.NameInMap("TemplateId")
        private String templateId;

        @com.aliyun.core.annotation.NameInMap("TemplateSQL")
        private String templateSQL;

        @com.aliyun.core.annotation.NameInMap("TemplateSQLFullBytes")
        private Long templateSQLFullBytes;

        @com.aliyun.core.annotation.NameInMap("TemplateSQLSHA256")
        private String templateSQLSHA256;

        @com.aliyun.core.annotation.NameInMap("TemplateSQLStoredBytes")
        private Long templateSQLStoredBytes;

        @com.aliyun.core.annotation.NameInMap("TemplateSQLTruncated")
        private Boolean templateSQLTruncated;

        @com.aliyun.core.annotation.NameInMap("ThrottleRuleReferences")
        private java.util.List<java.util.Map<String, ?>> throttleRuleReferences;

        @com.aliyun.core.annotation.NameInMap("UpdatedGeneration")
        private Long updatedGeneration;

        @com.aliyun.core.annotation.NameInMap("UsageWindowEnd")
        private String usageWindowEnd;

        @com.aliyun.core.annotation.NameInMap("UsageWindowStart")
        private String usageWindowStart;

        @com.aliyun.core.annotation.NameInMap("WindowMetrics")
        private WindowMetrics windowMetrics;

        private Templates(Builder builder) {
            this.affectedRows30Days = builder.affectedRows30Days;
            this.affectedRows7Days = builder.affectedRows7Days;
            this.alertRuleReferences = builder.alertRuleReferences;
            this.anomalyFlags = builder.anomalyFlags;
            this.averageLatencyMicroseconds30Days = builder.averageLatencyMicroseconds30Days;
            this.averageLatencyMicroseconds7Days = builder.averageLatencyMicroseconds7Days;
            this.catalogAvailable = builder.catalogAvailable;
            this.coverageMode = builder.coverageMode;
            this.coverageStart = builder.coverageStart;
            this.currentTop = builder.currentTop;
            this.databaseName = builder.databaseName;
            this.errorCount30Days = builder.errorCount30Days;
            this.errorCount7Days = builder.errorCount7Days;
            this.errorRate30Days = builder.errorRate30Days;
            this.errorRate7Days = builder.errorRate7Days;
            this.executionCount30Days = builder.executionCount30Days;
            this.executionCount7Days = builder.executionCount7Days;
            this.executionCountTotal = builder.executionCountTotal;
            this.factsAsOf = builder.factsAsOf;
            this.firstSeenAt = builder.firstSeenAt;
            this.lastSeenAt = builder.lastSeenAt;
            this.latencySampleCount7Days = builder.latencySampleCount7Days;
            this.manualProfile = builder.manualProfile;
            this.maximumLatencyMicroseconds30Days = builder.maximumLatencyMicroseconds30Days;
            this.maximumLatencyMicroseconds7Days = builder.maximumLatencyMicroseconds7Days;
            this.p95LatencyMicroseconds30Days = builder.p95LatencyMicroseconds30Days;
            this.p95LatencyMicroseconds7Days = builder.p95LatencyMicroseconds7Days;
            this.p99LatencyMicroseconds7Days = builder.p99LatencyMicroseconds7Days;
            this.parameterHash = builder.parameterHash;
            this.parameterVersion = builder.parameterVersion;
            this.profile = builder.profile;
            this.profileStatus = builder.profileStatus;
            this.profileTaskId = builder.profileTaskId;
            this.profileVersion = builder.profileVersion;
            this.rowsExamined30Days = builder.rowsExamined30Days;
            this.rowsExamined7Days = builder.rowsExamined7Days;
            this.SQLDigest = builder.SQLDigest;
            this.SQLType = builder.SQLType;
            this.sourceCompleteThrough = builder.sourceCompleteThrough;
            this.sourceSnapshotId = builder.sourceSnapshotId;
            this.tableList = builder.tableList;
            this.tableNames = builder.tableNames;
            this.tags = builder.tags;
            this.templateId = builder.templateId;
            this.templateSQL = builder.templateSQL;
            this.templateSQLFullBytes = builder.templateSQLFullBytes;
            this.templateSQLSHA256 = builder.templateSQLSHA256;
            this.templateSQLStoredBytes = builder.templateSQLStoredBytes;
            this.templateSQLTruncated = builder.templateSQLTruncated;
            this.throttleRuleReferences = builder.throttleRuleReferences;
            this.updatedGeneration = builder.updatedGeneration;
            this.usageWindowEnd = builder.usageWindowEnd;
            this.usageWindowStart = builder.usageWindowStart;
            this.windowMetrics = builder.windowMetrics;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Templates create() {
            return builder().build();
        }

        /**
         * @return affectedRows30Days
         */
        public Long getAffectedRows30Days() {
            return this.affectedRows30Days;
        }

        /**
         * @return affectedRows7Days
         */
        public Long getAffectedRows7Days() {
            return this.affectedRows7Days;
        }

        /**
         * @return alertRuleReferences
         */
        public java.util.List<java.util.Map<String, ?>> getAlertRuleReferences() {
            return this.alertRuleReferences;
        }

        /**
         * @return anomalyFlags
         */
        public java.util.List<String> getAnomalyFlags() {
            return this.anomalyFlags;
        }

        /**
         * @return averageLatencyMicroseconds30Days
         */
        public Long getAverageLatencyMicroseconds30Days() {
            return this.averageLatencyMicroseconds30Days;
        }

        /**
         * @return averageLatencyMicroseconds7Days
         */
        public Long getAverageLatencyMicroseconds7Days() {
            return this.averageLatencyMicroseconds7Days;
        }

        /**
         * @return catalogAvailable
         */
        public Boolean getCatalogAvailable() {
            return this.catalogAvailable;
        }

        /**
         * @return coverageMode
         */
        public String getCoverageMode() {
            return this.coverageMode;
        }

        /**
         * @return coverageStart
         */
        public String getCoverageStart() {
            return this.coverageStart;
        }

        /**
         * @return currentTop
         */
        public Boolean getCurrentTop() {
            return this.currentTop;
        }

        /**
         * @return databaseName
         */
        public String getDatabaseName() {
            return this.databaseName;
        }

        /**
         * @return errorCount30Days
         */
        public Long getErrorCount30Days() {
            return this.errorCount30Days;
        }

        /**
         * @return errorCount7Days
         */
        public Long getErrorCount7Days() {
            return this.errorCount7Days;
        }

        /**
         * @return errorRate30Days
         */
        public String getErrorRate30Days() {
            return this.errorRate30Days;
        }

        /**
         * @return errorRate7Days
         */
        public String getErrorRate7Days() {
            return this.errorRate7Days;
        }

        /**
         * @return executionCount30Days
         */
        public Long getExecutionCount30Days() {
            return this.executionCount30Days;
        }

        /**
         * @return executionCount7Days
         */
        public Long getExecutionCount7Days() {
            return this.executionCount7Days;
        }

        /**
         * @return executionCountTotal
         */
        public Long getExecutionCountTotal() {
            return this.executionCountTotal;
        }

        /**
         * @return factsAsOf
         */
        public String getFactsAsOf() {
            return this.factsAsOf;
        }

        /**
         * @return firstSeenAt
         */
        public String getFirstSeenAt() {
            return this.firstSeenAt;
        }

        /**
         * @return lastSeenAt
         */
        public String getLastSeenAt() {
            return this.lastSeenAt;
        }

        /**
         * @return latencySampleCount7Days
         */
        public Long getLatencySampleCount7Days() {
            return this.latencySampleCount7Days;
        }

        /**
         * @return manualProfile
         */
        public java.util.Map<String, ?> getManualProfile() {
            return this.manualProfile;
        }

        /**
         * @return maximumLatencyMicroseconds30Days
         */
        public Long getMaximumLatencyMicroseconds30Days() {
            return this.maximumLatencyMicroseconds30Days;
        }

        /**
         * @return maximumLatencyMicroseconds7Days
         */
        public Long getMaximumLatencyMicroseconds7Days() {
            return this.maximumLatencyMicroseconds7Days;
        }

        /**
         * @return p95LatencyMicroseconds30Days
         */
        public Long getP95LatencyMicroseconds30Days() {
            return this.p95LatencyMicroseconds30Days;
        }

        /**
         * @return p95LatencyMicroseconds7Days
         */
        public Long getP95LatencyMicroseconds7Days() {
            return this.p95LatencyMicroseconds7Days;
        }

        /**
         * @return p99LatencyMicroseconds7Days
         */
        public Long getP99LatencyMicroseconds7Days() {
            return this.p99LatencyMicroseconds7Days;
        }

        /**
         * @return parameterHash
         */
        public String getParameterHash() {
            return this.parameterHash;
        }

        /**
         * @return parameterVersion
         */
        public String getParameterVersion() {
            return this.parameterVersion;
        }

        /**
         * @return profile
         */
        public java.util.Map<String, ?> getProfile() {
            return this.profile;
        }

        /**
         * @return profileStatus
         */
        public String getProfileStatus() {
            return this.profileStatus;
        }

        /**
         * @return profileTaskId
         */
        public String getProfileTaskId() {
            return this.profileTaskId;
        }

        /**
         * @return profileVersion
         */
        public Long getProfileVersion() {
            return this.profileVersion;
        }

        /**
         * @return rowsExamined30Days
         */
        public Long getRowsExamined30Days() {
            return this.rowsExamined30Days;
        }

        /**
         * @return rowsExamined7Days
         */
        public Long getRowsExamined7Days() {
            return this.rowsExamined7Days;
        }

        /**
         * @return SQLDigest
         */
        public String getSQLDigest() {
            return this.SQLDigest;
        }

        /**
         * @return SQLType
         */
        public String getSQLType() {
            return this.SQLType;
        }

        /**
         * @return sourceCompleteThrough
         */
        public String getSourceCompleteThrough() {
            return this.sourceCompleteThrough;
        }

        /**
         * @return sourceSnapshotId
         */
        public String getSourceSnapshotId() {
            return this.sourceSnapshotId;
        }

        /**
         * @return tableList
         */
        public String getTableList() {
            return this.tableList;
        }

        /**
         * @return tableNames
         */
        public java.util.List<String> getTableNames() {
            return this.tableNames;
        }

        /**
         * @return tags
         */
        public java.util.List<String> getTags() {
            return this.tags;
        }

        /**
         * @return templateId
         */
        public String getTemplateId() {
            return this.templateId;
        }

        /**
         * @return templateSQL
         */
        public String getTemplateSQL() {
            return this.templateSQL;
        }

        /**
         * @return templateSQLFullBytes
         */
        public Long getTemplateSQLFullBytes() {
            return this.templateSQLFullBytes;
        }

        /**
         * @return templateSQLSHA256
         */
        public String getTemplateSQLSHA256() {
            return this.templateSQLSHA256;
        }

        /**
         * @return templateSQLStoredBytes
         */
        public Long getTemplateSQLStoredBytes() {
            return this.templateSQLStoredBytes;
        }

        /**
         * @return templateSQLTruncated
         */
        public Boolean getTemplateSQLTruncated() {
            return this.templateSQLTruncated;
        }

        /**
         * @return throttleRuleReferences
         */
        public java.util.List<java.util.Map<String, ?>> getThrottleRuleReferences() {
            return this.throttleRuleReferences;
        }

        /**
         * @return updatedGeneration
         */
        public Long getUpdatedGeneration() {
            return this.updatedGeneration;
        }

        /**
         * @return usageWindowEnd
         */
        public String getUsageWindowEnd() {
            return this.usageWindowEnd;
        }

        /**
         * @return usageWindowStart
         */
        public String getUsageWindowStart() {
            return this.usageWindowStart;
        }

        /**
         * @return windowMetrics
         */
        public WindowMetrics getWindowMetrics() {
            return this.windowMetrics;
        }

        public static final class Builder {
            private Long affectedRows30Days; 
            private Long affectedRows7Days; 
            private java.util.List<java.util.Map<String, ?>> alertRuleReferences; 
            private java.util.List<String> anomalyFlags; 
            private Long averageLatencyMicroseconds30Days; 
            private Long averageLatencyMicroseconds7Days; 
            private Boolean catalogAvailable; 
            private String coverageMode; 
            private String coverageStart; 
            private Boolean currentTop; 
            private String databaseName; 
            private Long errorCount30Days; 
            private Long errorCount7Days; 
            private String errorRate30Days; 
            private String errorRate7Days; 
            private Long executionCount30Days; 
            private Long executionCount7Days; 
            private Long executionCountTotal; 
            private String factsAsOf; 
            private String firstSeenAt; 
            private String lastSeenAt; 
            private Long latencySampleCount7Days; 
            private java.util.Map<String, ?> manualProfile; 
            private Long maximumLatencyMicroseconds30Days; 
            private Long maximumLatencyMicroseconds7Days; 
            private Long p95LatencyMicroseconds30Days; 
            private Long p95LatencyMicroseconds7Days; 
            private Long p99LatencyMicroseconds7Days; 
            private String parameterHash; 
            private String parameterVersion; 
            private java.util.Map<String, ?> profile; 
            private String profileStatus; 
            private String profileTaskId; 
            private Long profileVersion; 
            private Long rowsExamined30Days; 
            private Long rowsExamined7Days; 
            private String SQLDigest; 
            private String SQLType; 
            private String sourceCompleteThrough; 
            private String sourceSnapshotId; 
            private String tableList; 
            private java.util.List<String> tableNames; 
            private java.util.List<String> tags; 
            private String templateId; 
            private String templateSQL; 
            private Long templateSQLFullBytes; 
            private String templateSQLSHA256; 
            private Long templateSQLStoredBytes; 
            private Boolean templateSQLTruncated; 
            private java.util.List<java.util.Map<String, ?>> throttleRuleReferences; 
            private Long updatedGeneration; 
            private String usageWindowEnd; 
            private String usageWindowStart; 
            private WindowMetrics windowMetrics; 

            private Builder() {
            } 

            private Builder(Templates model) {
                this.affectedRows30Days = model.affectedRows30Days;
                this.affectedRows7Days = model.affectedRows7Days;
                this.alertRuleReferences = model.alertRuleReferences;
                this.anomalyFlags = model.anomalyFlags;
                this.averageLatencyMicroseconds30Days = model.averageLatencyMicroseconds30Days;
                this.averageLatencyMicroseconds7Days = model.averageLatencyMicroseconds7Days;
                this.catalogAvailable = model.catalogAvailable;
                this.coverageMode = model.coverageMode;
                this.coverageStart = model.coverageStart;
                this.currentTop = model.currentTop;
                this.databaseName = model.databaseName;
                this.errorCount30Days = model.errorCount30Days;
                this.errorCount7Days = model.errorCount7Days;
                this.errorRate30Days = model.errorRate30Days;
                this.errorRate7Days = model.errorRate7Days;
                this.executionCount30Days = model.executionCount30Days;
                this.executionCount7Days = model.executionCount7Days;
                this.executionCountTotal = model.executionCountTotal;
                this.factsAsOf = model.factsAsOf;
                this.firstSeenAt = model.firstSeenAt;
                this.lastSeenAt = model.lastSeenAt;
                this.latencySampleCount7Days = model.latencySampleCount7Days;
                this.manualProfile = model.manualProfile;
                this.maximumLatencyMicroseconds30Days = model.maximumLatencyMicroseconds30Days;
                this.maximumLatencyMicroseconds7Days = model.maximumLatencyMicroseconds7Days;
                this.p95LatencyMicroseconds30Days = model.p95LatencyMicroseconds30Days;
                this.p95LatencyMicroseconds7Days = model.p95LatencyMicroseconds7Days;
                this.p99LatencyMicroseconds7Days = model.p99LatencyMicroseconds7Days;
                this.parameterHash = model.parameterHash;
                this.parameterVersion = model.parameterVersion;
                this.profile = model.profile;
                this.profileStatus = model.profileStatus;
                this.profileTaskId = model.profileTaskId;
                this.profileVersion = model.profileVersion;
                this.rowsExamined30Days = model.rowsExamined30Days;
                this.rowsExamined7Days = model.rowsExamined7Days;
                this.SQLDigest = model.SQLDigest;
                this.SQLType = model.SQLType;
                this.sourceCompleteThrough = model.sourceCompleteThrough;
                this.sourceSnapshotId = model.sourceSnapshotId;
                this.tableList = model.tableList;
                this.tableNames = model.tableNames;
                this.tags = model.tags;
                this.templateId = model.templateId;
                this.templateSQL = model.templateSQL;
                this.templateSQLFullBytes = model.templateSQLFullBytes;
                this.templateSQLSHA256 = model.templateSQLSHA256;
                this.templateSQLStoredBytes = model.templateSQLStoredBytes;
                this.templateSQLTruncated = model.templateSQLTruncated;
                this.throttleRuleReferences = model.throttleRuleReferences;
                this.updatedGeneration = model.updatedGeneration;
                this.usageWindowEnd = model.usageWindowEnd;
                this.usageWindowStart = model.usageWindowStart;
                this.windowMetrics = model.windowMetrics;
            } 

            /**
             * <p>The reserved 30-day total affected rows field. The current implementation may not return this field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder affectedRows30Days(Long affectedRows30Days) {
                this.affectedRows30Days = affectedRows30Days;
                return this;
            }

            /**
             * <p>The total number of affected rows in the current 7-day window.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder affectedRows7Days(Long affectedRows7Days) {
                this.affectedRows7Days = affectedRows7Days;
                return this;
            }

            /**
             * <p>The references to associated alert rules. The absence of this field or an empty list only indicates that no associated items are returned in this request.</p>
             * 
             * <strong>example:</strong>
             * <p>[{}]</p>
             */
            public Builder alertRuleReferences(java.util.List<java.util.Map<String, ?>> alertRuleReferences) {
                this.alertRuleReferences = alertRuleReferences;
                return this;
            }

            /**
             * <p>The reserved list of template anomaly flags. The absence of this list does not prove that there are no anomalies.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;example&quot;]</p>
             */
            public Builder anomalyFlags(java.util.List<String> anomalyFlags) {
                this.anomalyFlags = anomalyFlags;
                return this;
            }

            /**
             * <p>The reserved 30-day average execution duration field in microseconds. The current implementation may not return this field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder averageLatencyMicroseconds30Days(Long averageLatencyMicroseconds30Days) {
                this.averageLatencyMicroseconds30Days = averageLatencyMicroseconds30Days;
                return this;
            }

            /**
             * <p>The average execution duration in the current 7-day window in microseconds. This field can be empty when there are no duration samples.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder averageLatencyMicroseconds7Days(Long averageLatencyMicroseconds7Days) {
                this.averageLatencyMicroseconds7Days = averageLatencyMicroseconds7Days;
                return this;
            }

            /**
             * <p>Indicates whether catalog metadata is available for the window statistics item. A value of false does not negate the window execution metrics for this item.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder catalogAvailable(Boolean catalogAvailable) {
                this.catalogAvailable = catalogAvailable;
                return this;
            }

            /**
             * <p>The fact coverage mode identifier, which is used to interpret the current data coverage. This does not equate to end-to-end integrity certification.</p>
             * 
             * <strong>example:</strong>
             * <p>coverage-mode-from-response</p>
             */
            public Builder coverageMode(String coverageMode) {
                this.coverageMode = coverageMode;
                return this;
            }

            /**
             * <p>The earliest time actually covered by the current facts. You cannot fill the previously uncovered time with zeros.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T00:00:00Z</p>
             */
            public Builder coverageStart(String coverageStart) {
                this.coverageStart = coverageStart;
                return this;
            }

            /**
             * <p>Indicates whether the template belongs to the top set maintained by the current service. This is not a ranking of all templates in the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder currentTop(Boolean currentTop) {
                this.currentTop = currentTop;
                return this;
            }

            /**
             * <p>The primary database name. The request uses equality filtering. If the returned value is empty, you cannot substitute it with another database.</p>
             * 
             * <strong>example:</strong>
             * <p>example_db</p>
             */
            public Builder databaseName(String databaseName) {
                this.databaseName = databaseName;
                return this;
            }

            /**
             * <p>The reserved 30-day error count field. The current implementation may not return this field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder errorCount30Days(Long errorCount30Days) {
                this.errorCount30Days = errorCount30Days;
                return this;
            }

            /**
             * <p>The number of failed SQL executions within the current 7-day fact window.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder errorCount7Days(Long errorCount7Days) {
                this.errorCount7Days = errorCount7Days;
                return this;
            }

            /**
             * <p>The reserved 30-day error rate field. The current implementation may not return this field.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder errorRate30Days(String errorRate30Days) {
                this.errorRate30Days = errorRate30Days;
                return this;
            }

            /**
             * <p>The decimal string ratio of the error count to the execution count. This is not a percentage. Multiply by 100 to display it as a percentage.</p>
             * 
             * <strong>example:</strong>
             * <p>0.0100000000</p>
             */
            public Builder errorRate7Days(String errorRate7Days) {
                this.errorRate7Days = errorRate7Days;
                return this;
            }

            /**
             * <p>The reserved 30-day execution count field. The current standard catalog relies on the 7-day field and does not treat the absence of this field as 0.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder executionCount30Days(Long executionCount30Days) {
                this.executionCount30Days = executionCount30Days;
                return this;
            }

            /**
             * <p>The number of SQL executions within the current 7-day fact window. For actual coverage, see UsageWindowStart, UsageWindowEnd, CoverageStart, and FactsAsOf.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder executionCount7Days(Long executionCount7Days) {
                this.executionCount7Days = executionCount7Days;
                return this;
            }

            /**
             * <p>The reserved cumulative execution count field. The current standard catalog does not guarantee the return of cumulative values.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder executionCountTotal(Long executionCountTotal) {
                this.executionCountTotal = executionCountTotal;
                return this;
            }

            /**
             * <p>The statistical cutoff time for the current template facts in ISO 8601 format. The absence of this field indicates that the statistical watermark is unknown.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T00:00:00Z</p>
             */
            public Builder factsAsOf(String factsAsOf) {
                this.factsAsOf = factsAsOf;
                return this;
            }

            /**
             * <p>The time when the catalog first observed this template in ISO 8601 format. This is not guaranteed to be the historical first execution time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T00:00:00Z</p>
             */
            public Builder firstSeenAt(String firstSeenAt) {
                this.firstSeenAt = firstSeenAt;
                return this;
            }

            /**
             * <p>The time when the catalog last observed this template in ISO 8601 format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T00:00:00Z</p>
             */
            public Builder lastSeenAt(String lastSeenAt) {
                this.lastSeenAt = lastSeenAt;
                return this;
            }

            /**
             * <p>The number of samples used for latency statistics in the current 7-day window. This does not necessarily equal the total number of executions.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder latencySampleCount7Days(Long latencySampleCount7Days) {
                this.latencySampleCount7Days = latencySampleCount7Days;
                return this;
            }

            /**
             * <p>The user-confirmed or revised profile object. Pass an empty object to clear the manual profile. Dynamic members may be JSON strings, and consumers must process them according to their value types.</p>
             * 
             * <strong>example:</strong>
             * <p>{}</p>
             */
            public Builder manualProfile(java.util.Map<String, ?> manualProfile) {
                this.manualProfile = manualProfile;
                return this;
            }

            /**
             * <p>The reserved 30-day maximum execution duration field in microseconds. The current implementation may not return this field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder maximumLatencyMicroseconds30Days(Long maximumLatencyMicroseconds30Days) {
                this.maximumLatencyMicroseconds30Days = maximumLatencyMicroseconds30Days;
                return this;
            }

            /**
             * <p>The maximum execution duration in the current 7-day window in microseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder maximumLatencyMicroseconds7Days(Long maximumLatencyMicroseconds7Days) {
                this.maximumLatencyMicroseconds7Days = maximumLatencyMicroseconds7Days;
                return this;
            }

            /**
             * <p>The reserved 30-day P95 latency field in microseconds. The current implementation may not return this field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder p95LatencyMicroseconds30Days(Long p95LatencyMicroseconds30Days) {
                this.p95LatencyMicroseconds30Days = p95LatencyMicroseconds30Days;
                return this;
            }

            /**
             * <p>The reserved 7-day P95 latency field in microseconds. This field is empty when there is no valid percentile and is not replaced by the average or maximum value.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder p95LatencyMicroseconds7Days(Long p95LatencyMicroseconds7Days) {
                this.p95LatencyMicroseconds7Days = p95LatencyMicroseconds7Days;
                return this;
            }

            /**
             * <p>The reserved 7-day P99 latency field in microseconds. This field is empty when there is no valid percentile.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder p99LatencyMicroseconds7Days(Long p99LatencyMicroseconds7Days) {
                this.p99LatencyMicroseconds7Days = p99LatencyMicroseconds7Days;
                return this;
            }

            /**
             * <p>The reserved parameter profile digest field. The current implementation may not return this field.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder parameterHash(String parameterHash) {
                this.parameterHash = parameterHash;
                return this;
            }

            /**
             * <p>The reserved parameter profile version field. The current implementation may not return this field.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder parameterVersion(String parameterVersion) {
                this.parameterVersion = parameterVersion;
                return this;
            }

            /**
             * <p>The AI-generated profile object. This field can be empty when no profile is available. The object members have a dynamic structure and must not be treated as verified business or execution plan facts.</p>
             * 
             * <strong>example:</strong>
             * <p>{}</p>
             */
            public Builder profile(java.util.Map<String, ?> profile) {
                this.profile = profile;
                return this;
            }

            /**
             * <p>The profile status, such as NONE, PENDING, PROCESSING, READY, or FAILED. NONE indicates that no profile is available. READY does not mean that the SQL statement is optimized.</p>
             * 
             * <strong>example:</strong>
             * <p>READY</p>
             */
            public Builder profileStatus(String profileStatus) {
                this.profileStatus = profileStatus;
                return this;
            }

            /**
             * <p>The identifier of the currently visible profile task. This field may be empty and does not equate to the instance switch task ID.</p>
             * 
             * <strong>example:</strong>
             * <p>00000000-0000-0000-0000-000000000001</p>
             */
            public Builder profileTaskId(String profileTaskId) {
                this.profileTaskId = profileTaskId;
                return this;
            }

            /**
             * <p>The current version of the profile and user edits. During modifications, use the recently read version as ExpectedProfileVersion.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder profileVersion(Long profileVersion) {
                this.profileVersion = profileVersion;
                return this;
            }

            /**
             * <p>The reserved 30-day total rows examined field. The current implementation may not return this field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder rowsExamined30Days(Long rowsExamined30Days) {
                this.rowsExamined30Days = rowsExamined30Days;
                return this;
            }

            /**
             * <p>The total number of rows examined in the current 7-day window. This is not the average number of rows examined.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder rowsExamined7Days(Long rowsExamined7Days) {
                this.rowsExamined7Days = rowsExamined7Days;
                return this;
            }

            /**
             * <p>The available native SQL digest. This field may be empty. You must not reverse-engineer this value from the TemplateId.</p>
             * 
             * <strong>example:</strong>
             * <p>aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa</p>
             */
            public Builder SQLDigest(String SQLDigest) {
                this.SQLDigest = SQLDigest;
                return this;
            }

            /**
             * <p>The SQL type, such as SELECT. In the standard catalog mode, this is used for equality filtering. The window mode does not accept this filter condition.</p>
             * 
             * <strong>example:</strong>
             * <p>SELECT</p>
             */
            public Builder SQLType(String SQLType) {
                this.SQLType = SQLType;
                return this;
            }

            /**
             * <p>The source watermark for the current template facts in ISO 8601 format. The absence of this field indicates that the watermark is unknown.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T00:00:00Z</p>
             */
            public Builder sourceCompleteThrough(String sourceCompleteThrough) {
                this.sourceCompleteThrough = sourceCompleteThrough;
                return this;
            }

            /**
             * <p>The source snapshot identifier corresponding to the template facts.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder sourceSnapshotId(String sourceSnapshotId) {
                this.sourceSnapshotId = sourceSnapshotId;
                return this;
            }

            /**
             * <p>The native table name text. The original value from the data lake is retained. Completeness is not guaranteed, and the value is not split by commas.</p>
             * 
             * <strong>example:</strong>
             * <p>example_table</p>
             */
            public Builder tableList(String tableList) {
                this.tableList = tableList;
                return this;
            }

            /**
             * <p>The list of table names referenced by historical SQL statements. This does not prove that the tables currently exist, nor is it a complete list of tables in the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;example_table&quot;]</p>
             */
            public Builder tableNames(java.util.List<String> tableNames) {
                this.tableNames = tableNames;
                return this;
            }

            /**
             * <p>The list of user tags. This field must be provided during modifications. A maximum of 20 tags are allowed. Each tag must be 1 to 64 UTF-8 bytes after leading and trailing whitespaces are removed. Pass an empty array to clear the tags.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;example&quot;]</p>
             */
            public Builder tags(java.util.List<String> tags) {
                this.tags = tags;
                return this;
            }

            /**
             * <p>The SQL template identifier, in the format of t2_ followed by 64 lowercase hexadecimal characters. It is obtained from the template list of the current instance.</p>
             * 
             * <strong>example:</strong>
             * <p>t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa</p>
             */
            public Builder templateId(String templateId) {
                this.templateId = templateId;
                return this;
            }

            /**
             * <p>The parameterized SQL template text. This is returned only when IncludeSQL is explicitly enabled in an allowed request mode. This field may contain business-sensitive information.</p>
             * 
             * <strong>example:</strong>
             * <p>SELECT id FROM example_table WHERE id = ?</p>
             */
            public Builder templateSQL(String templateSQL) {
                this.templateSQL = templateSQL;
                return this;
            }

            /**
             * <p>The reserved full template text UTF-8 byte array field. The current implementation may not return this field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder templateSQLFullBytes(Long templateSQLFullBytes) {
                this.templateSQLFullBytes = templateSQLFullBytes;
                return this;
            }

            /**
             * <p>The reserved template text digest field. The current implementation may not return this field. The client must not fabricate this value.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder templateSQLSHA256(String templateSQLSHA256) {
                this.templateSQLSHA256 = templateSQLSHA256;
                return this;
            }

            /**
             * <p>The reserved stored template text UTF-8 byte array field. The current implementation may not return this field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder templateSQLStoredBytes(Long templateSQLStoredBytes) {
                this.templateSQLStoredBytes = templateSQLStoredBytes;
                return this;
            }

            /**
             * <p>The reserved template text truncation flag. The absence of this field does not equate to false.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder templateSQLTruncated(Boolean templateSQLTruncated) {
                this.templateSQLTruncated = templateSQLTruncated;
                return this;
            }

            /**
             * <p>The references to associated SQL throttling rules. The dynamic object is not an authorization or parameter for creating throttling rules.</p>
             * 
             * <strong>example:</strong>
             * <p>[{}]</p>
             */
            public Builder throttleRuleReferences(java.util.List<java.util.Map<String, ?>> throttleRuleReferences) {
                this.throttleRuleReferences = throttleRuleReferences;
                return this;
            }

            /**
             * <p>The reserved template update version field. The current implementation may not return this field. You cannot infer that the template is not updated based on the absence of this field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder updatedGeneration(Long updatedGeneration) {
                this.updatedGeneration = updatedGeneration;
                return this;
            }

            /**
             * <p>The end time of the template statistics fact window in ISO 8601 format. This end time is exclusive.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T00:00:00Z</p>
             */
            public Builder usageWindowEnd(String usageWindowEnd) {
                this.usageWindowEnd = usageWindowEnd;
                return this;
            }

            /**
             * <p>The start time of the template statistics fact window in ISO 8601 format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T00:00:00Z</p>
             */
            public Builder usageWindowStart(String usageWindowStart) {
                this.usageWindowStart = usageWindowStart;
                return this;
            }

            /**
             * <p>The metrics for the user-specified query time window. Interpret these metrics separately from the 7-day catalog fact fields.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;ExecutionCount&quot;:1,&quot;ErrorCount&quot;:1,&quot;AverageLatencyMicroseconds&quot;:1,&quot;MaximumLatencyMicroseconds&quot;:1,&quot;RowsExamined&quot;:1}</p>
             */
            public Builder windowMetrics(WindowMetrics windowMetrics) {
                this.windowMetrics = windowMetrics;
                return this;
            }

            public Templates build() {
                return new Templates(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSQLCatalogTemplatesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSQLCatalogTemplatesResponseBody</p>
     */
    public static class TrendPoints extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BucketStart")
        private String bucketStart;

        @com.aliyun.core.annotation.NameInMap("ExecutionCount")
        private Long executionCount;

        @com.aliyun.core.annotation.NameInMap("TemplateId")
        private String templateId;

        private TrendPoints(Builder builder) {
            this.bucketStart = builder.bucketStart;
            this.executionCount = builder.executionCount;
            this.templateId = builder.templateId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TrendPoints create() {
            return builder().build();
        }

        /**
         * @return bucketStart
         */
        public String getBucketStart() {
            return this.bucketStart;
        }

        /**
         * @return executionCount
         */
        public Long getExecutionCount() {
            return this.executionCount;
        }

        /**
         * @return templateId
         */
        public String getTemplateId() {
            return this.templateId;
        }

        public static final class Builder {
            private String bucketStart; 
            private Long executionCount; 
            private String templateId; 

            private Builder() {
            } 

            private Builder(TrendPoints model) {
                this.bucketStart = model.bucketStart;
                this.executionCount = model.executionCount;
                this.templateId = model.templateId;
            } 

            /**
             * <p>The start time of the current time bucket in ISO 8601 format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T00:00:00Z</p>
             */
            public Builder bucketStart(String bucketStart) {
                this.bucketStart = bucketStart;
                return this;
            }

            /**
             * <p>The number of executions in the current time bucket or specified window.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder executionCount(Long executionCount) {
                this.executionCount = executionCount;
                return this;
            }

            /**
             * <p>The SQL template identifier, in the format of t2_ followed by 64 lowercase hexadecimal characters. It is obtained from the template list of the current instance.</p>
             * 
             * <strong>example:</strong>
             * <p>t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa</p>
             */
            public Builder templateId(String templateId) {
                this.templateId = templateId;
                return this;
            }

            public TrendPoints build() {
                return new TrendPoints(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSQLCatalogTemplatesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSQLCatalogTemplatesResponseBody</p>
     */
    public static class TrendTemplatesWindowMetrics extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AverageLatencyMicroseconds")
        private Double averageLatencyMicroseconds;

        @com.aliyun.core.annotation.NameInMap("ErrorCount")
        private Long errorCount;

        @com.aliyun.core.annotation.NameInMap("ExecutionCount")
        private Long executionCount;

        @com.aliyun.core.annotation.NameInMap("MaximumLatencyMicroseconds")
        private Long maximumLatencyMicroseconds;

        @com.aliyun.core.annotation.NameInMap("RowsExamined")
        private Long rowsExamined;

        private TrendTemplatesWindowMetrics(Builder builder) {
            this.averageLatencyMicroseconds = builder.averageLatencyMicroseconds;
            this.errorCount = builder.errorCount;
            this.executionCount = builder.executionCount;
            this.maximumLatencyMicroseconds = builder.maximumLatencyMicroseconds;
            this.rowsExamined = builder.rowsExamined;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TrendTemplatesWindowMetrics create() {
            return builder().build();
        }

        /**
         * @return averageLatencyMicroseconds
         */
        public Double getAverageLatencyMicroseconds() {
            return this.averageLatencyMicroseconds;
        }

        /**
         * @return errorCount
         */
        public Long getErrorCount() {
            return this.errorCount;
        }

        /**
         * @return executionCount
         */
        public Long getExecutionCount() {
            return this.executionCount;
        }

        /**
         * @return maximumLatencyMicroseconds
         */
        public Long getMaximumLatencyMicroseconds() {
            return this.maximumLatencyMicroseconds;
        }

        /**
         * @return rowsExamined
         */
        public Long getRowsExamined() {
            return this.rowsExamined;
        }

        public static final class Builder {
            private Double averageLatencyMicroseconds; 
            private Long errorCount; 
            private Long executionCount; 
            private Long maximumLatencyMicroseconds; 
            private Long rowsExamined; 

            private Builder() {
            } 

            private Builder(TrendTemplatesWindowMetrics model) {
                this.averageLatencyMicroseconds = model.averageLatencyMicroseconds;
                this.errorCount = model.errorCount;
                this.executionCount = model.executionCount;
                this.maximumLatencyMicroseconds = model.maximumLatencyMicroseconds;
                this.rowsExamined = model.rowsExamined;
            } 

            /**
             * <p>The average latency of executed SQL statements in microseconds for the specified window. The value can be a decimal.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder averageLatencyMicroseconds(Double averageLatencyMicroseconds) {
                this.averageLatencyMicroseconds = averageLatencyMicroseconds;
                return this;
            }

            /**
             * <p>The number of failed executions in the specified window.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder errorCount(Long errorCount) {
                this.errorCount = errorCount;
                return this;
            }

            /**
             * <p>The number of executions in the current time bucket or specified window.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder executionCount(Long executionCount) {
                this.executionCount = executionCount;
                return this;
            }

            /**
             * <p>The maximum latency of executed SQL statements in microseconds for the specified window.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder maximumLatencyMicroseconds(Long maximumLatencyMicroseconds) {
                this.maximumLatencyMicroseconds = maximumLatencyMicroseconds;
                return this;
            }

            /**
             * <p>The total number of rows examined in the specified window. This is not an average value.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder rowsExamined(Long rowsExamined) {
                this.rowsExamined = rowsExamined;
                return this;
            }

            public TrendTemplatesWindowMetrics build() {
                return new TrendTemplatesWindowMetrics(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSQLCatalogTemplatesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSQLCatalogTemplatesResponseBody</p>
     */
    public static class TrendTemplates extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AffectedRows30Days")
        private Long affectedRows30Days;

        @com.aliyun.core.annotation.NameInMap("AffectedRows7Days")
        private Long affectedRows7Days;

        @com.aliyun.core.annotation.NameInMap("AlertRuleReferences")
        private java.util.List<java.util.Map<String, ?>> alertRuleReferences;

        @com.aliyun.core.annotation.NameInMap("AnomalyFlags")
        private java.util.List<String> anomalyFlags;

        @com.aliyun.core.annotation.NameInMap("AverageLatencyMicroseconds30Days")
        private Long averageLatencyMicroseconds30Days;

        @com.aliyun.core.annotation.NameInMap("AverageLatencyMicroseconds7Days")
        private Long averageLatencyMicroseconds7Days;

        @com.aliyun.core.annotation.NameInMap("CatalogAvailable")
        private Boolean catalogAvailable;

        @com.aliyun.core.annotation.NameInMap("CoverageMode")
        private String coverageMode;

        @com.aliyun.core.annotation.NameInMap("CoverageStart")
        private String coverageStart;

        @com.aliyun.core.annotation.NameInMap("CurrentTop")
        private Boolean currentTop;

        @com.aliyun.core.annotation.NameInMap("DatabaseName")
        private String databaseName;

        @com.aliyun.core.annotation.NameInMap("ErrorCount30Days")
        private Long errorCount30Days;

        @com.aliyun.core.annotation.NameInMap("ErrorCount7Days")
        private Long errorCount7Days;

        @com.aliyun.core.annotation.NameInMap("ErrorRate30Days")
        private String errorRate30Days;

        @com.aliyun.core.annotation.NameInMap("ErrorRate7Days")
        private String errorRate7Days;

        @com.aliyun.core.annotation.NameInMap("ExecutionCount30Days")
        private Long executionCount30Days;

        @com.aliyun.core.annotation.NameInMap("ExecutionCount7Days")
        private Long executionCount7Days;

        @com.aliyun.core.annotation.NameInMap("ExecutionCountTotal")
        private Long executionCountTotal;

        @com.aliyun.core.annotation.NameInMap("FactsAsOf")
        private String factsAsOf;

        @com.aliyun.core.annotation.NameInMap("FirstSeenAt")
        private String firstSeenAt;

        @com.aliyun.core.annotation.NameInMap("LastSeenAt")
        private String lastSeenAt;

        @com.aliyun.core.annotation.NameInMap("LatencySampleCount7Days")
        private Long latencySampleCount7Days;

        @com.aliyun.core.annotation.NameInMap("ManualProfile")
        private java.util.Map<String, ?> manualProfile;

        @com.aliyun.core.annotation.NameInMap("MaximumLatencyMicroseconds30Days")
        private Long maximumLatencyMicroseconds30Days;

        @com.aliyun.core.annotation.NameInMap("MaximumLatencyMicroseconds7Days")
        private Long maximumLatencyMicroseconds7Days;

        @com.aliyun.core.annotation.NameInMap("P95LatencyMicroseconds30Days")
        private Long p95LatencyMicroseconds30Days;

        @com.aliyun.core.annotation.NameInMap("P95LatencyMicroseconds7Days")
        private Long p95LatencyMicroseconds7Days;

        @com.aliyun.core.annotation.NameInMap("P99LatencyMicroseconds7Days")
        private Long p99LatencyMicroseconds7Days;

        @com.aliyun.core.annotation.NameInMap("ParameterHash")
        private String parameterHash;

        @com.aliyun.core.annotation.NameInMap("ParameterVersion")
        private String parameterVersion;

        @com.aliyun.core.annotation.NameInMap("Profile")
        private java.util.Map<String, ?> profile;

        @com.aliyun.core.annotation.NameInMap("ProfileStatus")
        private String profileStatus;

        @com.aliyun.core.annotation.NameInMap("ProfileTaskId")
        private String profileTaskId;

        @com.aliyun.core.annotation.NameInMap("ProfileVersion")
        private Long profileVersion;

        @com.aliyun.core.annotation.NameInMap("RowsExamined30Days")
        private Long rowsExamined30Days;

        @com.aliyun.core.annotation.NameInMap("RowsExamined7Days")
        private Long rowsExamined7Days;

        @com.aliyun.core.annotation.NameInMap("SQLDigest")
        private String SQLDigest;

        @com.aliyun.core.annotation.NameInMap("SQLType")
        private String SQLType;

        @com.aliyun.core.annotation.NameInMap("SourceCompleteThrough")
        private String sourceCompleteThrough;

        @com.aliyun.core.annotation.NameInMap("SourceSnapshotId")
        private String sourceSnapshotId;

        @com.aliyun.core.annotation.NameInMap("TableNames")
        private java.util.List<String> tableNames;

        @com.aliyun.core.annotation.NameInMap("Tags")
        private java.util.List<String> tags;

        @com.aliyun.core.annotation.NameInMap("TemplateId")
        private String templateId;

        @com.aliyun.core.annotation.NameInMap("TemplateSQL")
        private String templateSQL;

        @com.aliyun.core.annotation.NameInMap("TemplateSQLFullBytes")
        private Long templateSQLFullBytes;

        @com.aliyun.core.annotation.NameInMap("TemplateSQLSHA256")
        private String templateSQLSHA256;

        @com.aliyun.core.annotation.NameInMap("TemplateSQLStoredBytes")
        private Long templateSQLStoredBytes;

        @com.aliyun.core.annotation.NameInMap("TemplateSQLTruncated")
        private Boolean templateSQLTruncated;

        @com.aliyun.core.annotation.NameInMap("ThrottleRuleReferences")
        private java.util.List<java.util.Map<String, ?>> throttleRuleReferences;

        @com.aliyun.core.annotation.NameInMap("UpdatedGeneration")
        private Long updatedGeneration;

        @com.aliyun.core.annotation.NameInMap("UsageWindowEnd")
        private String usageWindowEnd;

        @com.aliyun.core.annotation.NameInMap("UsageWindowStart")
        private String usageWindowStart;

        @com.aliyun.core.annotation.NameInMap("WindowMetrics")
        private TrendTemplatesWindowMetrics windowMetrics;

        private TrendTemplates(Builder builder) {
            this.affectedRows30Days = builder.affectedRows30Days;
            this.affectedRows7Days = builder.affectedRows7Days;
            this.alertRuleReferences = builder.alertRuleReferences;
            this.anomalyFlags = builder.anomalyFlags;
            this.averageLatencyMicroseconds30Days = builder.averageLatencyMicroseconds30Days;
            this.averageLatencyMicroseconds7Days = builder.averageLatencyMicroseconds7Days;
            this.catalogAvailable = builder.catalogAvailable;
            this.coverageMode = builder.coverageMode;
            this.coverageStart = builder.coverageStart;
            this.currentTop = builder.currentTop;
            this.databaseName = builder.databaseName;
            this.errorCount30Days = builder.errorCount30Days;
            this.errorCount7Days = builder.errorCount7Days;
            this.errorRate30Days = builder.errorRate30Days;
            this.errorRate7Days = builder.errorRate7Days;
            this.executionCount30Days = builder.executionCount30Days;
            this.executionCount7Days = builder.executionCount7Days;
            this.executionCountTotal = builder.executionCountTotal;
            this.factsAsOf = builder.factsAsOf;
            this.firstSeenAt = builder.firstSeenAt;
            this.lastSeenAt = builder.lastSeenAt;
            this.latencySampleCount7Days = builder.latencySampleCount7Days;
            this.manualProfile = builder.manualProfile;
            this.maximumLatencyMicroseconds30Days = builder.maximumLatencyMicroseconds30Days;
            this.maximumLatencyMicroseconds7Days = builder.maximumLatencyMicroseconds7Days;
            this.p95LatencyMicroseconds30Days = builder.p95LatencyMicroseconds30Days;
            this.p95LatencyMicroseconds7Days = builder.p95LatencyMicroseconds7Days;
            this.p99LatencyMicroseconds7Days = builder.p99LatencyMicroseconds7Days;
            this.parameterHash = builder.parameterHash;
            this.parameterVersion = builder.parameterVersion;
            this.profile = builder.profile;
            this.profileStatus = builder.profileStatus;
            this.profileTaskId = builder.profileTaskId;
            this.profileVersion = builder.profileVersion;
            this.rowsExamined30Days = builder.rowsExamined30Days;
            this.rowsExamined7Days = builder.rowsExamined7Days;
            this.SQLDigest = builder.SQLDigest;
            this.SQLType = builder.SQLType;
            this.sourceCompleteThrough = builder.sourceCompleteThrough;
            this.sourceSnapshotId = builder.sourceSnapshotId;
            this.tableNames = builder.tableNames;
            this.tags = builder.tags;
            this.templateId = builder.templateId;
            this.templateSQL = builder.templateSQL;
            this.templateSQLFullBytes = builder.templateSQLFullBytes;
            this.templateSQLSHA256 = builder.templateSQLSHA256;
            this.templateSQLStoredBytes = builder.templateSQLStoredBytes;
            this.templateSQLTruncated = builder.templateSQLTruncated;
            this.throttleRuleReferences = builder.throttleRuleReferences;
            this.updatedGeneration = builder.updatedGeneration;
            this.usageWindowEnd = builder.usageWindowEnd;
            this.usageWindowStart = builder.usageWindowStart;
            this.windowMetrics = builder.windowMetrics;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TrendTemplates create() {
            return builder().build();
        }

        /**
         * @return affectedRows30Days
         */
        public Long getAffectedRows30Days() {
            return this.affectedRows30Days;
        }

        /**
         * @return affectedRows7Days
         */
        public Long getAffectedRows7Days() {
            return this.affectedRows7Days;
        }

        /**
         * @return alertRuleReferences
         */
        public java.util.List<java.util.Map<String, ?>> getAlertRuleReferences() {
            return this.alertRuleReferences;
        }

        /**
         * @return anomalyFlags
         */
        public java.util.List<String> getAnomalyFlags() {
            return this.anomalyFlags;
        }

        /**
         * @return averageLatencyMicroseconds30Days
         */
        public Long getAverageLatencyMicroseconds30Days() {
            return this.averageLatencyMicroseconds30Days;
        }

        /**
         * @return averageLatencyMicroseconds7Days
         */
        public Long getAverageLatencyMicroseconds7Days() {
            return this.averageLatencyMicroseconds7Days;
        }

        /**
         * @return catalogAvailable
         */
        public Boolean getCatalogAvailable() {
            return this.catalogAvailable;
        }

        /**
         * @return coverageMode
         */
        public String getCoverageMode() {
            return this.coverageMode;
        }

        /**
         * @return coverageStart
         */
        public String getCoverageStart() {
            return this.coverageStart;
        }

        /**
         * @return currentTop
         */
        public Boolean getCurrentTop() {
            return this.currentTop;
        }

        /**
         * @return databaseName
         */
        public String getDatabaseName() {
            return this.databaseName;
        }

        /**
         * @return errorCount30Days
         */
        public Long getErrorCount30Days() {
            return this.errorCount30Days;
        }

        /**
         * @return errorCount7Days
         */
        public Long getErrorCount7Days() {
            return this.errorCount7Days;
        }

        /**
         * @return errorRate30Days
         */
        public String getErrorRate30Days() {
            return this.errorRate30Days;
        }

        /**
         * @return errorRate7Days
         */
        public String getErrorRate7Days() {
            return this.errorRate7Days;
        }

        /**
         * @return executionCount30Days
         */
        public Long getExecutionCount30Days() {
            return this.executionCount30Days;
        }

        /**
         * @return executionCount7Days
         */
        public Long getExecutionCount7Days() {
            return this.executionCount7Days;
        }

        /**
         * @return executionCountTotal
         */
        public Long getExecutionCountTotal() {
            return this.executionCountTotal;
        }

        /**
         * @return factsAsOf
         */
        public String getFactsAsOf() {
            return this.factsAsOf;
        }

        /**
         * @return firstSeenAt
         */
        public String getFirstSeenAt() {
            return this.firstSeenAt;
        }

        /**
         * @return lastSeenAt
         */
        public String getLastSeenAt() {
            return this.lastSeenAt;
        }

        /**
         * @return latencySampleCount7Days
         */
        public Long getLatencySampleCount7Days() {
            return this.latencySampleCount7Days;
        }

        /**
         * @return manualProfile
         */
        public java.util.Map<String, ?> getManualProfile() {
            return this.manualProfile;
        }

        /**
         * @return maximumLatencyMicroseconds30Days
         */
        public Long getMaximumLatencyMicroseconds30Days() {
            return this.maximumLatencyMicroseconds30Days;
        }

        /**
         * @return maximumLatencyMicroseconds7Days
         */
        public Long getMaximumLatencyMicroseconds7Days() {
            return this.maximumLatencyMicroseconds7Days;
        }

        /**
         * @return p95LatencyMicroseconds30Days
         */
        public Long getP95LatencyMicroseconds30Days() {
            return this.p95LatencyMicroseconds30Days;
        }

        /**
         * @return p95LatencyMicroseconds7Days
         */
        public Long getP95LatencyMicroseconds7Days() {
            return this.p95LatencyMicroseconds7Days;
        }

        /**
         * @return p99LatencyMicroseconds7Days
         */
        public Long getP99LatencyMicroseconds7Days() {
            return this.p99LatencyMicroseconds7Days;
        }

        /**
         * @return parameterHash
         */
        public String getParameterHash() {
            return this.parameterHash;
        }

        /**
         * @return parameterVersion
         */
        public String getParameterVersion() {
            return this.parameterVersion;
        }

        /**
         * @return profile
         */
        public java.util.Map<String, ?> getProfile() {
            return this.profile;
        }

        /**
         * @return profileStatus
         */
        public String getProfileStatus() {
            return this.profileStatus;
        }

        /**
         * @return profileTaskId
         */
        public String getProfileTaskId() {
            return this.profileTaskId;
        }

        /**
         * @return profileVersion
         */
        public Long getProfileVersion() {
            return this.profileVersion;
        }

        /**
         * @return rowsExamined30Days
         */
        public Long getRowsExamined30Days() {
            return this.rowsExamined30Days;
        }

        /**
         * @return rowsExamined7Days
         */
        public Long getRowsExamined7Days() {
            return this.rowsExamined7Days;
        }

        /**
         * @return SQLDigest
         */
        public String getSQLDigest() {
            return this.SQLDigest;
        }

        /**
         * @return SQLType
         */
        public String getSQLType() {
            return this.SQLType;
        }

        /**
         * @return sourceCompleteThrough
         */
        public String getSourceCompleteThrough() {
            return this.sourceCompleteThrough;
        }

        /**
         * @return sourceSnapshotId
         */
        public String getSourceSnapshotId() {
            return this.sourceSnapshotId;
        }

        /**
         * @return tableNames
         */
        public java.util.List<String> getTableNames() {
            return this.tableNames;
        }

        /**
         * @return tags
         */
        public java.util.List<String> getTags() {
            return this.tags;
        }

        /**
         * @return templateId
         */
        public String getTemplateId() {
            return this.templateId;
        }

        /**
         * @return templateSQL
         */
        public String getTemplateSQL() {
            return this.templateSQL;
        }

        /**
         * @return templateSQLFullBytes
         */
        public Long getTemplateSQLFullBytes() {
            return this.templateSQLFullBytes;
        }

        /**
         * @return templateSQLSHA256
         */
        public String getTemplateSQLSHA256() {
            return this.templateSQLSHA256;
        }

        /**
         * @return templateSQLStoredBytes
         */
        public Long getTemplateSQLStoredBytes() {
            return this.templateSQLStoredBytes;
        }

        /**
         * @return templateSQLTruncated
         */
        public Boolean getTemplateSQLTruncated() {
            return this.templateSQLTruncated;
        }

        /**
         * @return throttleRuleReferences
         */
        public java.util.List<java.util.Map<String, ?>> getThrottleRuleReferences() {
            return this.throttleRuleReferences;
        }

        /**
         * @return updatedGeneration
         */
        public Long getUpdatedGeneration() {
            return this.updatedGeneration;
        }

        /**
         * @return usageWindowEnd
         */
        public String getUsageWindowEnd() {
            return this.usageWindowEnd;
        }

        /**
         * @return usageWindowStart
         */
        public String getUsageWindowStart() {
            return this.usageWindowStart;
        }

        /**
         * @return windowMetrics
         */
        public TrendTemplatesWindowMetrics getWindowMetrics() {
            return this.windowMetrics;
        }

        public static final class Builder {
            private Long affectedRows30Days; 
            private Long affectedRows7Days; 
            private java.util.List<java.util.Map<String, ?>> alertRuleReferences; 
            private java.util.List<String> anomalyFlags; 
            private Long averageLatencyMicroseconds30Days; 
            private Long averageLatencyMicroseconds7Days; 
            private Boolean catalogAvailable; 
            private String coverageMode; 
            private String coverageStart; 
            private Boolean currentTop; 
            private String databaseName; 
            private Long errorCount30Days; 
            private Long errorCount7Days; 
            private String errorRate30Days; 
            private String errorRate7Days; 
            private Long executionCount30Days; 
            private Long executionCount7Days; 
            private Long executionCountTotal; 
            private String factsAsOf; 
            private String firstSeenAt; 
            private String lastSeenAt; 
            private Long latencySampleCount7Days; 
            private java.util.Map<String, ?> manualProfile; 
            private Long maximumLatencyMicroseconds30Days; 
            private Long maximumLatencyMicroseconds7Days; 
            private Long p95LatencyMicroseconds30Days; 
            private Long p95LatencyMicroseconds7Days; 
            private Long p99LatencyMicroseconds7Days; 
            private String parameterHash; 
            private String parameterVersion; 
            private java.util.Map<String, ?> profile; 
            private String profileStatus; 
            private String profileTaskId; 
            private Long profileVersion; 
            private Long rowsExamined30Days; 
            private Long rowsExamined7Days; 
            private String SQLDigest; 
            private String SQLType; 
            private String sourceCompleteThrough; 
            private String sourceSnapshotId; 
            private java.util.List<String> tableNames; 
            private java.util.List<String> tags; 
            private String templateId; 
            private String templateSQL; 
            private Long templateSQLFullBytes; 
            private String templateSQLSHA256; 
            private Long templateSQLStoredBytes; 
            private Boolean templateSQLTruncated; 
            private java.util.List<java.util.Map<String, ?>> throttleRuleReferences; 
            private Long updatedGeneration; 
            private String usageWindowEnd; 
            private String usageWindowStart; 
            private TrendTemplatesWindowMetrics windowMetrics; 

            private Builder() {
            } 

            private Builder(TrendTemplates model) {
                this.affectedRows30Days = model.affectedRows30Days;
                this.affectedRows7Days = model.affectedRows7Days;
                this.alertRuleReferences = model.alertRuleReferences;
                this.anomalyFlags = model.anomalyFlags;
                this.averageLatencyMicroseconds30Days = model.averageLatencyMicroseconds30Days;
                this.averageLatencyMicroseconds7Days = model.averageLatencyMicroseconds7Days;
                this.catalogAvailable = model.catalogAvailable;
                this.coverageMode = model.coverageMode;
                this.coverageStart = model.coverageStart;
                this.currentTop = model.currentTop;
                this.databaseName = model.databaseName;
                this.errorCount30Days = model.errorCount30Days;
                this.errorCount7Days = model.errorCount7Days;
                this.errorRate30Days = model.errorRate30Days;
                this.errorRate7Days = model.errorRate7Days;
                this.executionCount30Days = model.executionCount30Days;
                this.executionCount7Days = model.executionCount7Days;
                this.executionCountTotal = model.executionCountTotal;
                this.factsAsOf = model.factsAsOf;
                this.firstSeenAt = model.firstSeenAt;
                this.lastSeenAt = model.lastSeenAt;
                this.latencySampleCount7Days = model.latencySampleCount7Days;
                this.manualProfile = model.manualProfile;
                this.maximumLatencyMicroseconds30Days = model.maximumLatencyMicroseconds30Days;
                this.maximumLatencyMicroseconds7Days = model.maximumLatencyMicroseconds7Days;
                this.p95LatencyMicroseconds30Days = model.p95LatencyMicroseconds30Days;
                this.p95LatencyMicroseconds7Days = model.p95LatencyMicroseconds7Days;
                this.p99LatencyMicroseconds7Days = model.p99LatencyMicroseconds7Days;
                this.parameterHash = model.parameterHash;
                this.parameterVersion = model.parameterVersion;
                this.profile = model.profile;
                this.profileStatus = model.profileStatus;
                this.profileTaskId = model.profileTaskId;
                this.profileVersion = model.profileVersion;
                this.rowsExamined30Days = model.rowsExamined30Days;
                this.rowsExamined7Days = model.rowsExamined7Days;
                this.SQLDigest = model.SQLDigest;
                this.SQLType = model.SQLType;
                this.sourceCompleteThrough = model.sourceCompleteThrough;
                this.sourceSnapshotId = model.sourceSnapshotId;
                this.tableNames = model.tableNames;
                this.tags = model.tags;
                this.templateId = model.templateId;
                this.templateSQL = model.templateSQL;
                this.templateSQLFullBytes = model.templateSQLFullBytes;
                this.templateSQLSHA256 = model.templateSQLSHA256;
                this.templateSQLStoredBytes = model.templateSQLStoredBytes;
                this.templateSQLTruncated = model.templateSQLTruncated;
                this.throttleRuleReferences = model.throttleRuleReferences;
                this.updatedGeneration = model.updatedGeneration;
                this.usageWindowEnd = model.usageWindowEnd;
                this.usageWindowStart = model.usageWindowStart;
                this.windowMetrics = model.windowMetrics;
            } 

            /**
             * <p>The reserved 30-day total affected rows field. The current implementation may not return this field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder affectedRows30Days(Long affectedRows30Days) {
                this.affectedRows30Days = affectedRows30Days;
                return this;
            }

            /**
             * <p>The total number of affected rows in the current 7-day window.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder affectedRows7Days(Long affectedRows7Days) {
                this.affectedRows7Days = affectedRows7Days;
                return this;
            }

            /**
             * <p>The references to associated alert rules. The absence of this field or an empty list only indicates that no associated items are returned in this request.</p>
             * 
             * <strong>example:</strong>
             * <p>[{}]</p>
             */
            public Builder alertRuleReferences(java.util.List<java.util.Map<String, ?>> alertRuleReferences) {
                this.alertRuleReferences = alertRuleReferences;
                return this;
            }

            /**
             * <p>The reserved list of template anomaly flags. The absence of this list does not prove that there are no anomalies.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;example&quot;]</p>
             */
            public Builder anomalyFlags(java.util.List<String> anomalyFlags) {
                this.anomalyFlags = anomalyFlags;
                return this;
            }

            /**
             * <p>The reserved 30-day average latency of executed SQL statements in microseconds. The current implementation may not return this field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder averageLatencyMicroseconds30Days(Long averageLatencyMicroseconds30Days) {
                this.averageLatencyMicroseconds30Days = averageLatencyMicroseconds30Days;
                return this;
            }

            /**
             * <p>The average latency of executed SQL statements in microseconds for the current 7-calendar-day window. This field can be null if no latency samples are available.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder averageLatencyMicroseconds7Days(Long averageLatencyMicroseconds7Days) {
                this.averageLatencyMicroseconds7Days = averageLatencyMicroseconds7Days;
                return this;
            }

            /**
             * <p>Indicates whether catalog metadata is available for the window statistics item. A value of false does not negate the window execution metrics for this item.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder catalogAvailable(Boolean catalogAvailable) {
                this.catalogAvailable = catalogAvailable;
                return this;
            }

            /**
             * <p>The fact coverage mode identifier, which is used to interpret the current data coverage. This does not equate to end-to-end integrity certification.</p>
             * 
             * <strong>example:</strong>
             * <p>coverage-mode-from-response</p>
             */
            public Builder coverageMode(String coverageMode) {
                this.coverageMode = coverageMode;
                return this;
            }

            /**
             * <p>The earliest time actually covered by the current facts. You cannot fill the previously uncovered time with zeros.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T00:00:00Z</p>
             */
            public Builder coverageStart(String coverageStart) {
                this.coverageStart = coverageStart;
                return this;
            }

            /**
             * <p>Indicates whether the template belongs to the top set maintained by the current service. This is not a ranking of all templates in the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder currentTop(Boolean currentTop) {
                this.currentTop = currentTop;
                return this;
            }

            /**
             * <p>The primary database name. The request uses equality filtering. If the returned value is empty, you cannot substitute it with another database.</p>
             * 
             * <strong>example:</strong>
             * <p>example_db</p>
             */
            public Builder databaseName(String databaseName) {
                this.databaseName = databaseName;
                return this;
            }

            /**
             * <p>The reserved 30-day error count field. The current implementation may not return this field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder errorCount30Days(Long errorCount30Days) {
                this.errorCount30Days = errorCount30Days;
                return this;
            }

            /**
             * <p>The number of failed SQL executions within the current 7-day fact window.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder errorCount7Days(Long errorCount7Days) {
                this.errorCount7Days = errorCount7Days;
                return this;
            }

            /**
             * <p>The reserved 30-day error rate field. The current implementation may not return this field.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder errorRate30Days(String errorRate30Days) {
                this.errorRate30Days = errorRate30Days;
                return this;
            }

            /**
             * <p>The decimal string ratio of the error count to the count of executed SQL statements, not a percentage. Multiply by 100 to display as a percentage.</p>
             * 
             * <strong>example:</strong>
             * <p>0.0100000000</p>
             */
            public Builder errorRate7Days(String errorRate7Days) {
                this.errorRate7Days = errorRate7Days;
                return this;
            }

            /**
             * <p>The reserved 30-day count of executed SQL statements. The current standard catalog relies on the 7-day field and does not treat missing values as zero.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder executionCount30Days(Long executionCount30Days) {
                this.executionCount30Days = executionCount30Days;
                return this;
            }

            /**
             * <p>The number of SQL executions within the current 7-day fact window. For actual coverage, see UsageWindowStart, UsageWindowEnd, CoverageStart, and FactsAsOf.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder executionCount7Days(Long executionCount7Days) {
                this.executionCount7Days = executionCount7Days;
                return this;
            }

            /**
             * <p>The reserved cumulative count of executed SQL statements. The current standard catalog does not guarantee the return of cumulative values.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder executionCountTotal(Long executionCountTotal) {
                this.executionCountTotal = executionCountTotal;
                return this;
            }

            /**
             * <p>The statistical cutoff time for the current template facts in ISO 8601 format. The absence of this field indicates that the statistical watermark is unknown.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T00:00:00Z</p>
             */
            public Builder factsAsOf(String factsAsOf) {
                this.factsAsOf = factsAsOf;
                return this;
            }

            /**
             * <p>The time when the catalog first observed this template in ISO 8601 format. This is not guaranteed to be the historical first execution time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T00:00:00Z</p>
             */
            public Builder firstSeenAt(String firstSeenAt) {
                this.firstSeenAt = firstSeenAt;
                return this;
            }

            /**
             * <p>The time when the catalog last observed this template in ISO 8601 format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T00:00:00Z</p>
             */
            public Builder lastSeenAt(String lastSeenAt) {
                this.lastSeenAt = lastSeenAt;
                return this;
            }

            /**
             * <p>The number of samples used for latency statistics in the current 7-day window. This does not necessarily equal the total number of executions.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder latencySampleCount7Days(Long latencySampleCount7Days) {
                this.latencySampleCount7Days = latencySampleCount7Days;
                return this;
            }

            /**
             * <p>The user-confirmed or revised profile object. Pass an empty object to clear the manual profile. Dynamic members may be JSON strings, and consumers must process them according to their value types.</p>
             * 
             * <strong>example:</strong>
             * <p>{}</p>
             */
            public Builder manualProfile(java.util.Map<String, ?> manualProfile) {
                this.manualProfile = manualProfile;
                return this;
            }

            /**
             * <p>The reserved 30-day maximum latency of executed SQL statements in microseconds. The current implementation may not return this field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder maximumLatencyMicroseconds30Days(Long maximumLatencyMicroseconds30Days) {
                this.maximumLatencyMicroseconds30Days = maximumLatencyMicroseconds30Days;
                return this;
            }

            /**
             * <p>The maximum latency of executed SQL statements in microseconds for the current 7-calendar-day window.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder maximumLatencyMicroseconds7Days(Long maximumLatencyMicroseconds7Days) {
                this.maximumLatencyMicroseconds7Days = maximumLatencyMicroseconds7Days;
                return this;
            }

            /**
             * <p>The reserved 30-day P95 latency field in microseconds. The current implementation may not return this field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder p95LatencyMicroseconds30Days(Long p95LatencyMicroseconds30Days) {
                this.p95LatencyMicroseconds30Days = p95LatencyMicroseconds30Days;
                return this;
            }

            /**
             * <p>The reserved 7-day P95 latency field in microseconds. This field is empty when there is no valid percentile and is not replaced by the average or maximum value.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder p95LatencyMicroseconds7Days(Long p95LatencyMicroseconds7Days) {
                this.p95LatencyMicroseconds7Days = p95LatencyMicroseconds7Days;
                return this;
            }

            /**
             * <p>The reserved 7-day P99 latency field in microseconds. This field is empty when there is no valid percentile.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder p99LatencyMicroseconds7Days(Long p99LatencyMicroseconds7Days) {
                this.p99LatencyMicroseconds7Days = p99LatencyMicroseconds7Days;
                return this;
            }

            /**
             * <p>The reserved parameter profile digest field. The current implementation may not return this field.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder parameterHash(String parameterHash) {
                this.parameterHash = parameterHash;
                return this;
            }

            /**
             * <p>The reserved parameter profile version field. The current implementation may not return this field.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder parameterVersion(String parameterVersion) {
                this.parameterVersion = parameterVersion;
                return this;
            }

            /**
             * <p>The AI-generated profile object. This field can be empty when no profile is available. The object members have a dynamic structure and must not be treated as verified business or execution plan facts.</p>
             * 
             * <strong>example:</strong>
             * <p>{}</p>
             */
            public Builder profile(java.util.Map<String, ?> profile) {
                this.profile = profile;
                return this;
            }

            /**
             * <p>The profile status, such as NONE, PENDING, PROCESSING, READY, or FAILED. NONE indicates that no profile is available. READY does not mean that the SQL statement is optimized.</p>
             * 
             * <strong>example:</strong>
             * <p>READY</p>
             */
            public Builder profileStatus(String profileStatus) {
                this.profileStatus = profileStatus;
                return this;
            }

            /**
             * <p>The identifier of the currently visible profile task. This field may be empty and does not equate to the instance switch task ID.</p>
             * 
             * <strong>example:</strong>
             * <p>00000000-0000-0000-0000-000000000001</p>
             */
            public Builder profileTaskId(String profileTaskId) {
                this.profileTaskId = profileTaskId;
                return this;
            }

            /**
             * <p>The current version of the profile and user edits. During modifications, use the recently read version as ExpectedProfileVersion.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder profileVersion(Long profileVersion) {
                this.profileVersion = profileVersion;
                return this;
            }

            /**
             * <p>The reserved 30-day total rows examined field. The current implementation may not return this field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder rowsExamined30Days(Long rowsExamined30Days) {
                this.rowsExamined30Days = rowsExamined30Days;
                return this;
            }

            /**
             * <p>The total number of rows examined in the current 7-day window. This is not the average number of rows examined.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder rowsExamined7Days(Long rowsExamined7Days) {
                this.rowsExamined7Days = rowsExamined7Days;
                return this;
            }

            /**
             * <p>The available native SQL digest. This field may be empty. You must not reverse-engineer this value from the TemplateId.</p>
             * 
             * <strong>example:</strong>
             * <p>aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa</p>
             */
            public Builder SQLDigest(String SQLDigest) {
                this.SQLDigest = SQLDigest;
                return this;
            }

            /**
             * <p>The SQL type, such as SELECT. In the standard catalog mode, this is used for equality filtering. The window mode does not accept this filter condition.</p>
             * 
             * <strong>example:</strong>
             * <p>SELECT</p>
             */
            public Builder SQLType(String SQLType) {
                this.SQLType = SQLType;
                return this;
            }

            /**
             * <p>The source watermark for the current template facts in ISO 8601 format. The absence of this field indicates that the watermark is unknown.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T00:00:00Z</p>
             */
            public Builder sourceCompleteThrough(String sourceCompleteThrough) {
                this.sourceCompleteThrough = sourceCompleteThrough;
                return this;
            }

            /**
             * <p>The source snapshot identifier corresponding to the template facts.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder sourceSnapshotId(String sourceSnapshotId) {
                this.sourceSnapshotId = sourceSnapshotId;
                return this;
            }

            /**
             * <p>The list of table names referenced by historical SQL statements. This does not prove that the tables currently exist, nor is it a complete list of tables in the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;example_table&quot;]</p>
             */
            public Builder tableNames(java.util.List<String> tableNames) {
                this.tableNames = tableNames;
                return this;
            }

            /**
             * <p>The list of user tags. This field must be provided during modifications. A maximum of 20 tags are allowed. Each tag must be 1 to 64 UTF-8 bytes after leading and trailing whitespaces are removed. Pass an empty array to clear the tags.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;example&quot;]</p>
             */
            public Builder tags(java.util.List<String> tags) {
                this.tags = tags;
                return this;
            }

            /**
             * <p>The SQL template identifier, in the format of t2_ followed by 64 lowercase hexadecimal characters. It is obtained from the template list of the current instance.</p>
             * 
             * <strong>example:</strong>
             * <p>t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa</p>
             */
            public Builder templateId(String templateId) {
                this.templateId = templateId;
                return this;
            }

            /**
             * <p>The parameterized SQL template text. This is returned only when IncludeSQL is explicitly enabled in an allowed request mode. This field may contain business-sensitive information.</p>
             * 
             * <strong>example:</strong>
             * <p>SELECT id FROM example_table WHERE id = ?</p>
             */
            public Builder templateSQL(String templateSQL) {
                this.templateSQL = templateSQL;
                return this;
            }

            /**
             * <p>The reserved full template text UTF-8 byte array field. The current implementation may not return this field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder templateSQLFullBytes(Long templateSQLFullBytes) {
                this.templateSQLFullBytes = templateSQLFullBytes;
                return this;
            }

            /**
             * <p>The reserved template text digest field. The current implementation may not return this field. The client must not fabricate this value.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder templateSQLSHA256(String templateSQLSHA256) {
                this.templateSQLSHA256 = templateSQLSHA256;
                return this;
            }

            /**
             * <p>The reserved stored template text UTF-8 byte array field. The current implementation may not return this field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder templateSQLStoredBytes(Long templateSQLStoredBytes) {
                this.templateSQLStoredBytes = templateSQLStoredBytes;
                return this;
            }

            /**
             * <p>The reserved template text truncation flag. The absence of this field does not equate to false.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder templateSQLTruncated(Boolean templateSQLTruncated) {
                this.templateSQLTruncated = templateSQLTruncated;
                return this;
            }

            /**
             * <p>The references to associated SQL throttling rules. The dynamic object is not an authorization or parameter for creating throttling rules.</p>
             * 
             * <strong>example:</strong>
             * <p>[{}]</p>
             */
            public Builder throttleRuleReferences(java.util.List<java.util.Map<String, ?>> throttleRuleReferences) {
                this.throttleRuleReferences = throttleRuleReferences;
                return this;
            }

            /**
             * <p>The reserved template update version field. The current implementation may not return this field. You cannot infer that the template is not updated based on the absence of this field.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder updatedGeneration(Long updatedGeneration) {
                this.updatedGeneration = updatedGeneration;
                return this;
            }

            /**
             * <p>The end time of the template statistics fact window in ISO 8601 format. This end time is exclusive.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T00:00:00Z</p>
             */
            public Builder usageWindowEnd(String usageWindowEnd) {
                this.usageWindowEnd = usageWindowEnd;
                return this;
            }

            /**
             * <p>The start time of the template statistics fact window in ISO 8601 format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T00:00:00Z</p>
             */
            public Builder usageWindowStart(String usageWindowStart) {
                this.usageWindowStart = usageWindowStart;
                return this;
            }

            /**
             * <p>The metrics for the user-specified query time window. Interpret these metrics separately from the 7-day catalog fact fields.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;ExecutionCount&quot;:1,&quot;ErrorCount&quot;:1,&quot;AverageLatencyMicroseconds&quot;:1,&quot;MaximumLatencyMicroseconds&quot;:1,&quot;RowsExamined&quot;:1}</p>
             */
            public Builder windowMetrics(TrendTemplatesWindowMetrics windowMetrics) {
                this.windowMetrics = windowMetrics;
                return this;
            }

            public TrendTemplates build() {
                return new TrendTemplates(this);
            } 

        } 

    }
}
