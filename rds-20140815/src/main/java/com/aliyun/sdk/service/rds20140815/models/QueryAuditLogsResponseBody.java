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
 * {@link QueryAuditLogsResponseBody} extends {@link TeaModel}
 *
 * <p>QueryAuditLogsResponseBody</p>
 */
public class QueryAuditLogsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Columns")
    private java.util.List<Columns> columns;

    @com.aliyun.core.annotation.NameInMap("DataCompleteness")
    private DataCompleteness dataCompleteness;

    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.NameInMap("EstimatedScannedBytes")
    private Long estimatedScannedBytes;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("QueryId")
    private String queryId;

    @com.aliyun.core.annotation.NameInMap("Records")
    private java.util.List<java.util.Map<String, ?>> records;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SchemaVersion")
    private String schemaVersion;

    @com.aliyun.core.annotation.NameInMap("SnapshotId")
    private String snapshotId;

    @com.aliyun.core.annotation.NameInMap("Statistics")
    private Statistics statistics;

    @com.aliyun.core.annotation.NameInMap("Truncated")
    private Boolean truncated;

    @com.aliyun.core.annotation.NameInMap("Warnings")
    private java.util.List<String> warnings;

    private QueryAuditLogsResponseBody(Builder builder) {
        this.columns = builder.columns;
        this.dataCompleteness = builder.dataCompleteness;
        this.dryRun = builder.dryRun;
        this.estimatedScannedBytes = builder.estimatedScannedBytes;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.queryId = builder.queryId;
        this.records = builder.records;
        this.requestId = builder.requestId;
        this.schemaVersion = builder.schemaVersion;
        this.snapshotId = builder.snapshotId;
        this.statistics = builder.statistics;
        this.truncated = builder.truncated;
        this.warnings = builder.warnings;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryAuditLogsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return columns
     */
    public java.util.List<Columns> getColumns() {
        return this.columns;
    }

    /**
     * @return dataCompleteness
     */
    public DataCompleteness getDataCompleteness() {
        return this.dataCompleteness;
    }

    /**
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    /**
     * @return estimatedScannedBytes
     */
    public Long getEstimatedScannedBytes() {
        return this.estimatedScannedBytes;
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
     * @return queryId
     */
    public String getQueryId() {
        return this.queryId;
    }

    /**
     * @return records
     */
    public java.util.List<java.util.Map<String, ?>> getRecords() {
        return this.records;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return schemaVersion
     */
    public String getSchemaVersion() {
        return this.schemaVersion;
    }

    /**
     * @return snapshotId
     */
    public String getSnapshotId() {
        return this.snapshotId;
    }

    /**
     * @return statistics
     */
    public Statistics getStatistics() {
        return this.statistics;
    }

    /**
     * @return truncated
     */
    public Boolean getTruncated() {
        return this.truncated;
    }

    /**
     * @return warnings
     */
    public java.util.List<String> getWarnings() {
        return this.warnings;
    }

    public static final class Builder {
        private java.util.List<Columns> columns; 
        private DataCompleteness dataCompleteness; 
        private Boolean dryRun; 
        private Long estimatedScannedBytes; 
        private Integer maxResults; 
        private String nextToken; 
        private String queryId; 
        private java.util.List<java.util.Map<String, ?>> records; 
        private String requestId; 
        private String schemaVersion; 
        private String snapshotId; 
        private Statistics statistics; 
        private Boolean truncated; 
        private java.util.List<String> warnings; 

        private Builder() {
        } 

        private Builder(QueryAuditLogsResponseBody model) {
            this.columns = model.columns;
            this.dataCompleteness = model.dataCompleteness;
            this.dryRun = model.dryRun;
            this.estimatedScannedBytes = model.estimatedScannedBytes;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.queryId = model.queryId;
            this.records = model.records;
            this.requestId = model.requestId;
            this.schemaVersion = model.schemaVersion;
            this.snapshotId = model.snapshotId;
            this.statistics = model.statistics;
            this.truncated = model.truncated;
            this.warnings = model.warnings;
        } 

        /**
         * <p>The returned column definitions.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;Name&quot;:&quot;account&quot;,&quot;Type&quot;:&quot;string&quot;}]</p>
         */
        public Builder columns(java.util.List<Columns> columns) {
            this.columns = columns;
            return this;
        }

        /**
         * <p>The data integrity information.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Status&quot;:&quot;READY&quot;,&quot;CompleteThrough&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;LatestEventTime&quot;:&quot;2026-12-01T00:00:00Z&quot;,&quot;IngestionLagSeconds&quot;:1}</p>
         */
        public Builder dataCompleteness(DataCompleteness dataCompleteness) {
            this.dataCompleteness = dataCompleteness;
            return this;
        }

        /**
         * <p>Indicates whether the result is from a dry run.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder dryRun(Boolean dryRun) {
            this.dryRun = dryRun;
            return this;
        }

        /**
         * <p>The estimated number of bytes to be scanned. This is returned during a dry run.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder estimatedScannedBytes(Long estimatedScannedBytes) {
            this.estimatedScannedBytes = estimatedScannedBytes;
            return this;
        }

        /**
         * <p>The maximum number of records to return for this query.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The cursor for the next page. An empty value indicates that no more data is available.</p>
         * 
         * <strong>example:</strong>
         * <p>opaque-token-from-previous-response</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The query ID.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        public Builder queryId(String queryId) {
            this.queryId = queryId;
            return this;
        }

        /**
         * <p>The list of SQL asset detail records. Each record is a dynamic key-value structure, and the field types are defined by the columns with the same names in Columns.</p>
         * 
         * <strong>example:</strong>
         * <p>[{}]</p>
         */
        public Builder records(java.util.List<java.util.Map<String, ?>> records) {
            this.records = records;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-0000-0000-000000000000</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The schema version.</p>
         * 
         * <strong>example:</strong>
         * <p>schema-version-from-response</p>
         */
        public Builder schemaVersion(String schemaVersion) {
            this.schemaVersion = schemaVersion;
            return this;
        }

        /**
         * <p>The snapshot ID used for the detail pagination chain in this request. Subsequent pages maintain the same snapshot ID.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        public Builder snapshotId(String snapshotId) {
            this.snapshotId = snapshotId;
            return this;
        }

        /**
         * <p>The query statistics information.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;ScannedBytes&quot;:1,&quot;ScannedRows&quot;:1,&quot;ReturnedRows&quot;:1,&quot;ElapsedMillis&quot;:1}</p>
         */
        public Builder statistics(Statistics statistics) {
            this.statistics = statistics;
            return this;
        }

        /**
         * <p>Indicates whether the result is truncated.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder truncated(Boolean truncated) {
            this.truncated = truncated;
            return this;
        }

        /**
         * <p>The list of warning messages.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;example&quot;]</p>
         */
        public Builder warnings(java.util.List<String> warnings) {
            this.warnings = warnings;
            return this;
        }

        public QueryAuditLogsResponseBody build() {
            return new QueryAuditLogsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link QueryAuditLogsResponseBody} extends {@link TeaModel}
     *
     * <p>QueryAuditLogsResponseBody</p>
     */
    public static class Columns extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Aggregatable")
        private Boolean aggregatable;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Filterable")
        private Boolean filterable;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Nullable")
        private Boolean nullable;

        @com.aliyun.core.annotation.NameInMap("Sortable")
        private Boolean sortable;

        @com.aliyun.core.annotation.NameInMap("SupportedOperators")
        private java.util.List<String> supportedOperators;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private Columns(Builder builder) {
            this.aggregatable = builder.aggregatable;
            this.description = builder.description;
            this.filterable = builder.filterable;
            this.name = builder.name;
            this.nullable = builder.nullable;
            this.sortable = builder.sortable;
            this.supportedOperators = builder.supportedOperators;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Columns create() {
            return builder().build();
        }

        /**
         * @return aggregatable
         */
        public Boolean getAggregatable() {
            return this.aggregatable;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return filterable
         */
        public Boolean getFilterable() {
            return this.filterable;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return nullable
         */
        public Boolean getNullable() {
            return this.nullable;
        }

        /**
         * @return sortable
         */
        public Boolean getSortable() {
            return this.sortable;
        }

        /**
         * @return supportedOperators
         */
        public java.util.List<String> getSupportedOperators() {
            return this.supportedOperators;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Boolean aggregatable; 
            private String description; 
            private Boolean filterable; 
            private String name; 
            private Boolean nullable; 
            private Boolean sortable; 
            private java.util.List<String> supportedOperators; 
            private String type; 

            private Builder() {
            } 

            private Builder(Columns model) {
                this.aggregatable = model.aggregatable;
                this.description = model.description;
                this.filterable = model.filterable;
                this.name = model.name;
                this.nullable = model.nullable;
                this.sortable = model.sortable;
                this.supportedOperators = model.supportedOperators;
                this.type = model.type;
            } 

            /**
             * <p>The historical aggregation capability flag. Grouping is subject to Groupable, and aggregate functions are subject to the SupportedAggregateFunctions of the column.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder aggregatable(Boolean aggregatable) {
                this.aggregatable = aggregatable;
                return this;
            }

            /**
             * <p>The description of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>Indicates whether the column can be used as a filter field. This is also subject to the limitations of SupportedOperators.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder filterable(Boolean filterable) {
                this.filterable = filterable;
                return this;
            }

            /**
             * <p>The name of the field. The original name returned by the current schema is used during the query.</p>
             * 
             * <strong>example:</strong>
             * <p>account</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>Indicates whether the column allows null values. Missing values cannot be forcibly converted to zero or empty strings.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder nullable(Boolean nullable) {
                this.nullable = nullable;
                return this;
            }

            /**
             * <p>Indicates whether the column can be used as an OrderBy field.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder sortable(Boolean sortable) {
                this.sortable = sortable;
                return this;
            }

            /**
             * <p>The filter operators supported by the field. Arbitrary operators cannot be used simply because the field is readable.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;EQ&quot;]</p>
             */
            public Builder supportedOperators(java.util.List<String> supportedOperators) {
                this.supportedOperators = supportedOperators;
                return this;
            }

            /**
             * <p>The logical type of the field. Values such as numbers, booleans, timestamps, and nulls are processed based on this type.</p>
             * 
             * <strong>example:</strong>
             * <p>string</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Columns build() {
                return new Columns(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryAuditLogsResponseBody} extends {@link TeaModel}
     *
     * <p>QueryAuditLogsResponseBody</p>
     */
    public static class DataCompleteness extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CompleteThrough")
        private String completeThrough;

        @com.aliyun.core.annotation.NameInMap("IngestionLagSeconds")
        private Long ingestionLagSeconds;

        @com.aliyun.core.annotation.NameInMap("LatestEventTime")
        private String latestEventTime;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private DataCompleteness(Builder builder) {
            this.completeThrough = builder.completeThrough;
            this.ingestionLagSeconds = builder.ingestionLagSeconds;
            this.latestEventTime = builder.latestEventTime;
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
         * @return ingestionLagSeconds
         */
        public Long getIngestionLagSeconds() {
            return this.ingestionLagSeconds;
        }

        /**
         * @return latestEventTime
         */
        public String getLatestEventTime() {
            return this.latestEventTime;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String completeThrough; 
            private Long ingestionLagSeconds; 
            private String latestEventTime; 
            private String status; 

            private Builder() {
            } 

            private Builder(DataCompleteness model) {
                this.completeThrough = model.completeThrough;
                this.ingestionLagSeconds = model.ingestionLagSeconds;
                this.latestEventTime = model.latestEventTime;
                this.status = model.status;
            } 

            /**
             * <p>The committed data watermark in ISO 8601 format. If this is earlier than the request end time, the entire window cannot be claimed as complete.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T00:00:00Z</p>
             */
            public Builder completeThrough(String completeThrough) {
                this.completeThrough = completeThrough;
                return this;
            }

            /**
             * <p>The estimated data ingestion lag in seconds. A missing value indicates that the lag is unknown and is not defaulted to 0.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder ingestionLagSeconds(Long ingestionLagSeconds) {
                this.ingestionLagSeconds = ingestionLagSeconds;
                return this;
            }

            /**
             * <p>The time of the most recent event in the currently visible data, in ISO 8601 format. This value may be empty.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T00:00:00Z</p>
             */
            public Builder latestEventTime(String latestEventTime) {
                this.latestEventTime = latestEventTime;
                return this;
            }

            /**
             * <p>The current data completeness status. Combine this with CompleteThrough to determine window coverage. The status itself does not prove end-to-end zero loss.</p>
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
     * {@link QueryAuditLogsResponseBody} extends {@link TeaModel}
     *
     * <p>QueryAuditLogsResponseBody</p>
     */
    public static class Statistics extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ElapsedMillis")
        private Long elapsedMillis;

        @com.aliyun.core.annotation.NameInMap("ReturnedRows")
        private Long returnedRows;

        @com.aliyun.core.annotation.NameInMap("ScannedBytes")
        private Long scannedBytes;

        @com.aliyun.core.annotation.NameInMap("ScannedRows")
        private Long scannedRows;

        private Statistics(Builder builder) {
            this.elapsedMillis = builder.elapsedMillis;
            this.returnedRows = builder.returnedRows;
            this.scannedBytes = builder.scannedBytes;
            this.scannedRows = builder.scannedRows;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Statistics create() {
            return builder().build();
        }

        /**
         * @return elapsedMillis
         */
        public Long getElapsedMillis() {
            return this.elapsedMillis;
        }

        /**
         * @return returnedRows
         */
        public Long getReturnedRows() {
            return this.returnedRows;
        }

        /**
         * @return scannedBytes
         */
        public Long getScannedBytes() {
            return this.scannedBytes;
        }

        /**
         * @return scannedRows
         */
        public Long getScannedRows() {
            return this.scannedRows;
        }

        public static final class Builder {
            private Long elapsedMillis; 
            private Long returnedRows; 
            private Long scannedBytes; 
            private Long scannedRows; 

            private Builder() {
            } 

            private Builder(Statistics model) {
                this.elapsedMillis = model.elapsedMillis;
                this.returnedRows = model.returnedRows;
                this.scannedBytes = model.scannedBytes;
                this.scannedRows = model.scannedRows;
            } 

            /**
             * <p>The query duration reported by the service for this request, in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder elapsedMillis(Long elapsedMillis) {
                this.elapsedMillis = elapsedMillis;
                return this;
            }

            /**
             * <p>The number of rows returned in this response. This is not the total number of rows for the entire query or instance.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder returnedRows(Long returnedRows) {
                this.returnedRows = returnedRows;
                return this;
            }

            /**
             * <p>The number of bytes scanned by this query. This is not equal to the number of bytes returned or downloaded.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder scannedBytes(Long scannedBytes) {
                this.scannedBytes = scannedBytes;
                return this;
            }

            /**
             * <p>The number of rows scanned by this query. This is not equal to the number of rows returned.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder scannedRows(Long scannedRows) {
                this.scannedRows = scannedRows;
                return this;
            }

            public Statistics build() {
                return new Statistics(this);
            } 

        } 

    }
}
