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
 * {@link DescribeAuditLogSchemaResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeAuditLogSchemaResponseBody</p>
 */
public class DescribeAuditLogSchemaResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CapabilityVersion")
    private String capabilityVersion;

    @com.aliyun.core.annotation.NameInMap("Columns")
    private java.util.List<Columns> columns;

    @com.aliyun.core.annotation.NameInMap("LogicalTable")
    private String logicalTable;

    @com.aliyun.core.annotation.NameInMap("MaxAggregateMeasures")
    private Integer maxAggregateMeasures;

    @com.aliyun.core.annotation.NameInMap("MaxAggregateRows")
    private Integer maxAggregateRows;

    @com.aliyun.core.annotation.NameInMap("MaxFilterDepth")
    private Integer maxFilterDepth;

    @com.aliyun.core.annotation.NameInMap("MaxFilterNodes")
    private Integer maxFilterNodes;

    @com.aliyun.core.annotation.NameInMap("MaxInValues")
    private Integer maxInValues;

    @com.aliyun.core.annotation.NameInMap("MaxPageSize")
    private Integer maxPageSize;

    @com.aliyun.core.annotation.NameInMap("MaxQueryRangeDays")
    private Integer maxQueryRangeDays;

    @com.aliyun.core.annotation.NameInMap("MaxQueryRangeSeconds")
    private Long maxQueryRangeSeconds;

    @com.aliyun.core.annotation.NameInMap("NodeQuerySemantics")
    private String nodeQuerySemantics;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SchemaVersion")
    private String schemaVersion;

    @com.aliyun.core.annotation.NameInMap("SupportedAggregateFunctions")
    private java.util.List<String> supportedAggregateFunctions;

    @com.aliyun.core.annotation.NameInMap("SupportedFilteredAggregateFunctions")
    private java.util.List<String> supportedFilteredAggregateFunctions;

    @com.aliyun.core.annotation.NameInMap("SupportedTimeBuckets")
    private java.util.List<String> supportedTimeBuckets;

    @com.aliyun.core.annotation.NameInMap("SupportsDryRun")
    private Boolean supportsDryRun;

    @com.aliyun.core.annotation.NameInMap("SupportsNodeId")
    private Boolean supportsNodeId;

    private DescribeAuditLogSchemaResponseBody(Builder builder) {
        this.capabilityVersion = builder.capabilityVersion;
        this.columns = builder.columns;
        this.logicalTable = builder.logicalTable;
        this.maxAggregateMeasures = builder.maxAggregateMeasures;
        this.maxAggregateRows = builder.maxAggregateRows;
        this.maxFilterDepth = builder.maxFilterDepth;
        this.maxFilterNodes = builder.maxFilterNodes;
        this.maxInValues = builder.maxInValues;
        this.maxPageSize = builder.maxPageSize;
        this.maxQueryRangeDays = builder.maxQueryRangeDays;
        this.maxQueryRangeSeconds = builder.maxQueryRangeSeconds;
        this.nodeQuerySemantics = builder.nodeQuerySemantics;
        this.requestId = builder.requestId;
        this.schemaVersion = builder.schemaVersion;
        this.supportedAggregateFunctions = builder.supportedAggregateFunctions;
        this.supportedFilteredAggregateFunctions = builder.supportedFilteredAggregateFunctions;
        this.supportedTimeBuckets = builder.supportedTimeBuckets;
        this.supportsDryRun = builder.supportsDryRun;
        this.supportsNodeId = builder.supportsNodeId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAuditLogSchemaResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return capabilityVersion
     */
    public String getCapabilityVersion() {
        return this.capabilityVersion;
    }

    /**
     * @return columns
     */
    public java.util.List<Columns> getColumns() {
        return this.columns;
    }

    /**
     * @return logicalTable
     */
    public String getLogicalTable() {
        return this.logicalTable;
    }

    /**
     * @return maxAggregateMeasures
     */
    public Integer getMaxAggregateMeasures() {
        return this.maxAggregateMeasures;
    }

    /**
     * @return maxAggregateRows
     */
    public Integer getMaxAggregateRows() {
        return this.maxAggregateRows;
    }

    /**
     * @return maxFilterDepth
     */
    public Integer getMaxFilterDepth() {
        return this.maxFilterDepth;
    }

    /**
     * @return maxFilterNodes
     */
    public Integer getMaxFilterNodes() {
        return this.maxFilterNodes;
    }

    /**
     * @return maxInValues
     */
    public Integer getMaxInValues() {
        return this.maxInValues;
    }

    /**
     * @return maxPageSize
     */
    public Integer getMaxPageSize() {
        return this.maxPageSize;
    }

    /**
     * @return maxQueryRangeDays
     */
    public Integer getMaxQueryRangeDays() {
        return this.maxQueryRangeDays;
    }

    /**
     * @return maxQueryRangeSeconds
     */
    public Long getMaxQueryRangeSeconds() {
        return this.maxQueryRangeSeconds;
    }

    /**
     * @return nodeQuerySemantics
     */
    public String getNodeQuerySemantics() {
        return this.nodeQuerySemantics;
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
     * @return supportedAggregateFunctions
     */
    public java.util.List<String> getSupportedAggregateFunctions() {
        return this.supportedAggregateFunctions;
    }

    /**
     * @return supportedFilteredAggregateFunctions
     */
    public java.util.List<String> getSupportedFilteredAggregateFunctions() {
        return this.supportedFilteredAggregateFunctions;
    }

    /**
     * @return supportedTimeBuckets
     */
    public java.util.List<String> getSupportedTimeBuckets() {
        return this.supportedTimeBuckets;
    }

    /**
     * @return supportsDryRun
     */
    public Boolean getSupportsDryRun() {
        return this.supportsDryRun;
    }

    /**
     * @return supportsNodeId
     */
    public Boolean getSupportsNodeId() {
        return this.supportsNodeId;
    }

    public static final class Builder {
        private String capabilityVersion; 
        private java.util.List<Columns> columns; 
        private String logicalTable; 
        private Integer maxAggregateMeasures; 
        private Integer maxAggregateRows; 
        private Integer maxFilterDepth; 
        private Integer maxFilterNodes; 
        private Integer maxInValues; 
        private Integer maxPageSize; 
        private Integer maxQueryRangeDays; 
        private Long maxQueryRangeSeconds; 
        private String nodeQuerySemantics; 
        private String requestId; 
        private String schemaVersion; 
        private java.util.List<String> supportedAggregateFunctions; 
        private java.util.List<String> supportedFilteredAggregateFunctions; 
        private java.util.List<String> supportedTimeBuckets; 
        private Boolean supportsDryRun; 
        private Boolean supportsNodeId; 

        private Builder() {
        } 

        private Builder(DescribeAuditLogSchemaResponseBody model) {
            this.capabilityVersion = model.capabilityVersion;
            this.columns = model.columns;
            this.logicalTable = model.logicalTable;
            this.maxAggregateMeasures = model.maxAggregateMeasures;
            this.maxAggregateRows = model.maxAggregateRows;
            this.maxFilterDepth = model.maxFilterDepth;
            this.maxFilterNodes = model.maxFilterNodes;
            this.maxInValues = model.maxInValues;
            this.maxPageSize = model.maxPageSize;
            this.maxQueryRangeDays = model.maxQueryRangeDays;
            this.maxQueryRangeSeconds = model.maxQueryRangeSeconds;
            this.nodeQuerySemantics = model.nodeQuerySemantics;
            this.requestId = model.requestId;
            this.schemaVersion = model.schemaVersion;
            this.supportedAggregateFunctions = model.supportedAggregateFunctions;
            this.supportedFilteredAggregateFunctions = model.supportedFilteredAggregateFunctions;
            this.supportedTimeBuckets = model.supportedTimeBuckets;
            this.supportsDryRun = model.supportsDryRun;
            this.supportsNodeId = model.supportsNodeId;
        } 

        /**
         * <p>The summary of the service field policy and the current data lake capability version. Re-obtain this value after it changes.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        public Builder capabilityVersion(String capabilityVersion) {
            this.capabilityVersion = capabilityVersion;
            return this;
        }

        /**
         * <p>The list of audit fields.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;Name&quot;:&quot;account&quot;,&quot;Type&quot;:&quot;string&quot;}]</p>
         */
        public Builder columns(java.util.List<Columns> columns) {
            this.columns = columns;
            return this;
        }

        /**
         * <p>The logical table name for SQL analysis details.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        public Builder logicalTable(String logicalTable) {
            this.logicalTable = logicalTable;
            return this;
        }

        /**
         * <p>The maximum number of aggregate measures.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder maxAggregateMeasures(Integer maxAggregateMeasures) {
            this.maxAggregateMeasures = maxAggregateMeasures;
            return this;
        }

        /**
         * <p>The maximum number of aggregate result rows.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder maxAggregateRows(Integer maxAggregateRows) {
            this.maxAggregateRows = maxAggregateRows;
            return this;
        }

        /**
         * <p>The maximum depth of the filter tree.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder maxFilterDepth(Integer maxFilterDepth) {
            this.maxFilterDepth = maxFilterDepth;
            return this;
        }

        /**
         * <p>The maximum number of nodes in the filter tree.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder maxFilterNodes(Integer maxFilterNodes) {
            this.maxFilterNodes = maxFilterNodes;
            return this;
        }

        /**
         * <p>The maximum total number of filter values in the IN list for the entire request.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder maxInValues(Integer maxInValues) {
            this.maxInValues = maxInValues;
            return this;
        }

        /**
         * <p>The maximum page size.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder maxPageSize(Integer maxPageSize) {
            this.maxPageSize = maxPageSize;
            return this;
        }

        /**
         * <p>The maximum query time span in days.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder maxQueryRangeDays(Integer maxQueryRangeDays) {
            this.maxQueryRangeDays = maxQueryRangeDays;
            return this;
        }

        /**
         * <p>The maximum query time span in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder maxQueryRangeSeconds(Long maxQueryRangeSeconds) {
            this.maxQueryRangeSeconds = maxQueryRangeSeconds;
            return this;
        }

        /**
         * <p>The node attribution time and historical unknown semantics.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        public Builder nodeQuerySemantics(String nodeQuerySemantics) {
            this.nodeQuerySemantics = nodeQuerySemantics;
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
         * <p>The list of supported aggregate functions.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;example&quot;]</p>
         */
        public Builder supportedAggregateFunctions(java.util.List<String> supportedAggregateFunctions) {
            this.supportedAggregateFunctions = supportedAggregateFunctions;
            return this;
        }

        /**
         * <p>The aggregate functions that allow an attached filter.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;example&quot;]</p>
         */
        public Builder supportedFilteredAggregateFunctions(java.util.List<String> supportedFilteredAggregateFunctions) {
            this.supportedFilteredAggregateFunctions = supportedFilteredAggregateFunctions;
            return this;
        }

        /**
         * <p>The list of supported time bucket granularities.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;example&quot;]</p>
         */
        public Builder supportedTimeBuckets(java.util.List<String> supportedTimeBuckets) {
            this.supportedTimeBuckets = supportedTimeBuckets;
            return this;
        }

        /**
         * <p>Indicates whether dry-run query estimation is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder supportsDryRun(Boolean supportsDryRun) {
            this.supportsDryRun = supportsDryRun;
            return this;
        }

        /**
         * <p>Indicates whether the source fields required for MySQL cluster NodeId queries are available. This applies only to QueryAuditLogs and AggregateAuditLogs.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder supportsNodeId(Boolean supportsNodeId) {
            this.supportsNodeId = supportsNodeId;
            return this;
        }

        public DescribeAuditLogSchemaResponseBody build() {
            return new DescribeAuditLogSchemaResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeAuditLogSchemaResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAuditLogSchemaResponseBody</p>
     */
    public static class Columns extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Aggregatable")
        private Boolean aggregatable;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Filterable")
        private Boolean filterable;

        @com.aliyun.core.annotation.NameInMap("Groupable")
        private Boolean groupable;

        @com.aliyun.core.annotation.NameInMap("MaxKeywordBytes")
        private Integer maxKeywordBytes;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Nullable")
        private Boolean nullable;

        @com.aliyun.core.annotation.NameInMap("Selectable")
        private Boolean selectable;

        @com.aliyun.core.annotation.NameInMap("Sensitive")
        private Boolean sensitive;

        @com.aliyun.core.annotation.NameInMap("Sortable")
        private Boolean sortable;

        @com.aliyun.core.annotation.NameInMap("SupportedAggregateFunctions")
        private java.util.List<String> supportedAggregateFunctions;

        @com.aliyun.core.annotation.NameInMap("SupportedOperators")
        private java.util.List<String> supportedOperators;

        @com.aliyun.core.annotation.NameInMap("TextMatchMode")
        private String textMatchMode;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private Columns(Builder builder) {
            this.aggregatable = builder.aggregatable;
            this.description = builder.description;
            this.filterable = builder.filterable;
            this.groupable = builder.groupable;
            this.maxKeywordBytes = builder.maxKeywordBytes;
            this.name = builder.name;
            this.nullable = builder.nullable;
            this.selectable = builder.selectable;
            this.sensitive = builder.sensitive;
            this.sortable = builder.sortable;
            this.supportedAggregateFunctions = builder.supportedAggregateFunctions;
            this.supportedOperators = builder.supportedOperators;
            this.textMatchMode = builder.textMatchMode;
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
         * @return groupable
         */
        public Boolean getGroupable() {
            return this.groupable;
        }

        /**
         * @return maxKeywordBytes
         */
        public Integer getMaxKeywordBytes() {
            return this.maxKeywordBytes;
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
         * @return selectable
         */
        public Boolean getSelectable() {
            return this.selectable;
        }

        /**
         * @return sensitive
         */
        public Boolean getSensitive() {
            return this.sensitive;
        }

        /**
         * @return sortable
         */
        public Boolean getSortable() {
            return this.sortable;
        }

        /**
         * @return supportedAggregateFunctions
         */
        public java.util.List<String> getSupportedAggregateFunctions() {
            return this.supportedAggregateFunctions;
        }

        /**
         * @return supportedOperators
         */
        public java.util.List<String> getSupportedOperators() {
            return this.supportedOperators;
        }

        /**
         * @return textMatchMode
         */
        public String getTextMatchMode() {
            return this.textMatchMode;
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
            private Boolean groupable; 
            private Integer maxKeywordBytes; 
            private String name; 
            private Boolean nullable; 
            private Boolean selectable; 
            private Boolean sensitive; 
            private Boolean sortable; 
            private java.util.List<String> supportedAggregateFunctions; 
            private java.util.List<String> supportedOperators; 
            private String textMatchMode; 
            private String type; 

            private Builder() {
            } 

            private Builder(Columns model) {
                this.aggregatable = model.aggregatable;
                this.description = model.description;
                this.filterable = model.filterable;
                this.groupable = model.groupable;
                this.maxKeywordBytes = model.maxKeywordBytes;
                this.name = model.name;
                this.nullable = model.nullable;
                this.selectable = model.selectable;
                this.sensitive = model.sensitive;
                this.sortable = model.sortable;
                this.supportedAggregateFunctions = model.supportedAggregateFunctions;
                this.supportedOperators = model.supportedOperators;
                this.textMatchMode = model.textMatchMode;
                this.type = model.type;
            } 

            /**
             * <p>The historical aggregation capability marker. For grouping, refer to Groupable. For aggregate functions, refer to the SupportedAggregateFunctions of the column.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder aggregatable(Boolean aggregatable) {
                this.aggregatable = aggregatable;
                return this;
            }

            /**
             * <p>The description of the field meaning.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>Indicates whether the column can be used as a filter field. This is also subject to the limits of SupportedOperators.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder filterable(Boolean filterable) {
                this.filterable = filterable;
                return this;
            }

            /**
             * <p>Indicates whether the column can be used as a grouping dimension. You cannot infer this from Aggregatable.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder groupable(Boolean groupable) {
                this.groupable = groupable;
                return this;
            }

            /**
             * <p>The maximum number of UTF-8 bytes for a single text keyword.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder maxKeywordBytes(Integer maxKeywordBytes) {
                this.maxKeywordBytes = maxKeywordBytes;
                return this;
            }

            /**
             * <p>The field name. Use the original name returned by the current schema when querying.</p>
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
             * <p>Indicates whether detail selection and export are allowed.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder selectable(Boolean selectable) {
                this.selectable = selectable;
                return this;
            }

            /**
             * <p>Indicates whether the field contains sensitive content.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder sensitive(Boolean sensitive) {
                this.sensitive = sensitive;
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
             * <p>The aggregate functions allowed for the field. You cannot infer this from the global function list.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;example&quot;]</p>
             */
            public Builder supportedAggregateFunctions(java.util.List<String> supportedAggregateFunctions) {
                this.supportedAggregateFunctions = supportedAggregateFunctions;
                return this;
            }

            /**
             * <p>The filter operators supported by the field. You cannot use arbitrary operators just because the field is readable.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;EQ&quot;]</p>
             */
            public Builder supportedOperators(java.util.List<String> supportedOperators) {
                this.supportedOperators = supportedOperators;
                return this;
            }

            /**
             * <p>The text match semantics.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder textMatchMode(String textMatchMode) {
                this.textMatchMode = textMatchMode;
                return this;
            }

            /**
             * <p>The logical type of the field. Process numeric, Boolean, time, and null values based on the type.</p>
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
}
