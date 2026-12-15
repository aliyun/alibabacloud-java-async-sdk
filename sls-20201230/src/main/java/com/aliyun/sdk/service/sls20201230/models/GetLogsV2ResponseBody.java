// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link GetLogsV2ResponseBody} extends {@link TeaModel}
 *
 * <p>GetLogsV2ResponseBody</p>
 */
public class GetLogsV2ResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private java.util.List<java.util.Map<String, String>> data;

    @com.aliyun.core.annotation.NameInMap("meta")
    private Meta meta;

    private GetLogsV2ResponseBody(Builder builder) {
        this.data = builder.data;
        this.meta = builder.meta;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetLogsV2ResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public java.util.List<java.util.Map<String, String>> getData() {
        return this.data;
    }

    /**
     * @return meta
     */
    public Meta getMeta() {
        return this.meta;
    }

    public static final class Builder {
        private java.util.List<java.util.Map<String, String>> data; 
        private Meta meta; 

        private Builder() {
        } 

        private Builder(GetLogsV2ResponseBody model) {
            this.data = model.data;
            this.meta = model.meta;
        } 

        /**
         * <p>The returned result.</p>
         * 
         * <strong>example:</strong>
         * <p>[{
         *     &quot;remote_addr&quot;: &quot;198.51.XXX.XXX&quot;,
         *     &quot;pv&quot;: &quot;1&quot;,
         *     &quot;<strong>source</strong>&quot;: &quot;&quot;,
         *     &quot;<strong>time</strong>&quot;: &quot;1649902984&quot;
         * }]</p>
         */
        public Builder data(java.util.List<java.util.Map<String, String>> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The metadata of the response data.</p>
         */
        public Builder meta(Meta meta) {
            this.meta = meta;
            return this;
        }

        public GetLogsV2ResponseBody build() {
            return new GetLogsV2ResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetLogsV2ResponseBody} extends {@link TeaModel}
     *
     * <p>GetLogsV2ResponseBody</p>
     */
    public static class PhraseQueryInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("beginOffset")
        private Long beginOffset;

        @com.aliyun.core.annotation.NameInMap("endOffset")
        private Long endOffset;

        @com.aliyun.core.annotation.NameInMap("endTime")
        private Long endTime;

        @com.aliyun.core.annotation.NameInMap("scanAll")
        private Boolean scanAll;

        private PhraseQueryInfo(Builder builder) {
            this.beginOffset = builder.beginOffset;
            this.endOffset = builder.endOffset;
            this.endTime = builder.endTime;
            this.scanAll = builder.scanAll;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PhraseQueryInfo create() {
            return builder().build();
        }

        /**
         * @return beginOffset
         */
        public Long getBeginOffset() {
            return this.beginOffset;
        }

        /**
         * @return endOffset
         */
        public Long getEndOffset() {
            return this.endOffset;
        }

        /**
         * @return endTime
         */
        public Long getEndTime() {
            return this.endTime;
        }

        /**
         * @return scanAll
         */
        public Boolean getScanAll() {
            return this.scanAll;
        }

        public static final class Builder {
            private Long beginOffset; 
            private Long endOffset; 
            private Long endTime; 
            private Boolean scanAll; 

            private Builder() {
            } 

            private Builder(PhraseQueryInfo model) {
                this.beginOffset = model.beginOffset;
                this.endOffset = model.endOffset;
                this.endTime = model.endTime;
                this.scanAll = model.scanAll;
            } 

            /**
             * <p>The start offset after index filtering for the current scan result.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder beginOffset(Long beginOffset) {
                this.beginOffset = beginOffset;
                return this;
            }

            /**
             * <p>The end offset after index filtering for the current scan result.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder endOffset(Long endOffset) {
                this.endOffset = endOffset;
                return this;
            }

            /**
             * <p>The end time after index filtering for the current scan result.</p>
             * <p>The time is a UNIX timestamp in milliseconds representing the number of milliseconds that have elapsed since 00:00:00 UTC on January 1, 1970.</p>
             * 
             * <strong>example:</strong>
             * <p>1760530000000</p>
             */
            public Builder endTime(Long endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>Indicates whether all logs have been scanned.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder scanAll(Boolean scanAll) {
                this.scanAll = scanAll;
                return this;
            }

            public PhraseQueryInfo build() {
                return new PhraseQueryInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetLogsV2ResponseBody} extends {@link TeaModel}
     *
     * <p>GetLogsV2ResponseBody</p>
     */
    public static class Meta extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("aggQuery")
        private String aggQuery;

        @com.aliyun.core.annotation.NameInMap("columnTypes")
        private java.util.List<String> columnTypes;

        @com.aliyun.core.annotation.NameInMap("count")
        private Integer count;

        @com.aliyun.core.annotation.NameInMap("cpuCores")
        private Integer cpuCores;

        @com.aliyun.core.annotation.NameInMap("cpuSec")
        private Double cpuSec;

        @com.aliyun.core.annotation.NameInMap("elapsedMillisecond")
        private Long elapsedMillisecond;

        @com.aliyun.core.annotation.NameInMap("hasSQL")
        private Boolean hasSQL;

        @com.aliyun.core.annotation.NameInMap("highlights")
        private java.util.List<java.util.Map<String, ?>> highlights;

        @com.aliyun.core.annotation.NameInMap("isAccurate")
        private Boolean isAccurate;

        @com.aliyun.core.annotation.NameInMap("keys")
        private java.util.List<String> keys;

        @com.aliyun.core.annotation.NameInMap("limited")
        private Integer limited;

        @com.aliyun.core.annotation.NameInMap("mode")
        private Integer mode;

        @com.aliyun.core.annotation.NameInMap("phraseQueryInfo")
        private PhraseQueryInfo phraseQueryInfo;

        @com.aliyun.core.annotation.NameInMap("processedBytes")
        private Long processedBytes;

        @com.aliyun.core.annotation.NameInMap("processedRows")
        private Long processedRows;

        @com.aliyun.core.annotation.NameInMap("progress")
        private String progress;

        @com.aliyun.core.annotation.NameInMap("scanBytes")
        private Long scanBytes;

        @com.aliyun.core.annotation.NameInMap("telementryType")
        private String telementryType;

        @com.aliyun.core.annotation.NameInMap("terms")
        private java.util.List<java.util.Map<String, ?>> terms;

        @com.aliyun.core.annotation.NameInMap("whereQuery")
        private String whereQuery;

        private Meta(Builder builder) {
            this.aggQuery = builder.aggQuery;
            this.columnTypes = builder.columnTypes;
            this.count = builder.count;
            this.cpuCores = builder.cpuCores;
            this.cpuSec = builder.cpuSec;
            this.elapsedMillisecond = builder.elapsedMillisecond;
            this.hasSQL = builder.hasSQL;
            this.highlights = builder.highlights;
            this.isAccurate = builder.isAccurate;
            this.keys = builder.keys;
            this.limited = builder.limited;
            this.mode = builder.mode;
            this.phraseQueryInfo = builder.phraseQueryInfo;
            this.processedBytes = builder.processedBytes;
            this.processedRows = builder.processedRows;
            this.progress = builder.progress;
            this.scanBytes = builder.scanBytes;
            this.telementryType = builder.telementryType;
            this.terms = builder.terms;
            this.whereQuery = builder.whereQuery;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Meta create() {
            return builder().build();
        }

        /**
         * @return aggQuery
         */
        public String getAggQuery() {
            return this.aggQuery;
        }

        /**
         * @return columnTypes
         */
        public java.util.List<String> getColumnTypes() {
            return this.columnTypes;
        }

        /**
         * @return count
         */
        public Integer getCount() {
            return this.count;
        }

        /**
         * @return cpuCores
         */
        public Integer getCpuCores() {
            return this.cpuCores;
        }

        /**
         * @return cpuSec
         */
        public Double getCpuSec() {
            return this.cpuSec;
        }

        /**
         * @return elapsedMillisecond
         */
        public Long getElapsedMillisecond() {
            return this.elapsedMillisecond;
        }

        /**
         * @return hasSQL
         */
        public Boolean getHasSQL() {
            return this.hasSQL;
        }

        /**
         * @return highlights
         */
        public java.util.List<java.util.Map<String, ?>> getHighlights() {
            return this.highlights;
        }

        /**
         * @return isAccurate
         */
        public Boolean getIsAccurate() {
            return this.isAccurate;
        }

        /**
         * @return keys
         */
        public java.util.List<String> getKeys() {
            return this.keys;
        }

        /**
         * @return limited
         */
        public Integer getLimited() {
            return this.limited;
        }

        /**
         * @return mode
         */
        public Integer getMode() {
            return this.mode;
        }

        /**
         * @return phraseQueryInfo
         */
        public PhraseQueryInfo getPhraseQueryInfo() {
            return this.phraseQueryInfo;
        }

        /**
         * @return processedBytes
         */
        public Long getProcessedBytes() {
            return this.processedBytes;
        }

        /**
         * @return processedRows
         */
        public Long getProcessedRows() {
            return this.processedRows;
        }

        /**
         * @return progress
         */
        public String getProgress() {
            return this.progress;
        }

        /**
         * @return scanBytes
         */
        public Long getScanBytes() {
            return this.scanBytes;
        }

        /**
         * @return telementryType
         */
        public String getTelementryType() {
            return this.telementryType;
        }

        /**
         * @return terms
         */
        public java.util.List<java.util.Map<String, ?>> getTerms() {
            return this.terms;
        }

        /**
         * @return whereQuery
         */
        public String getWhereQuery() {
            return this.whereQuery;
        }

        public static final class Builder {
            private String aggQuery; 
            private java.util.List<String> columnTypes; 
            private Integer count; 
            private Integer cpuCores; 
            private Double cpuSec; 
            private Long elapsedMillisecond; 
            private Boolean hasSQL; 
            private java.util.List<java.util.Map<String, ?>> highlights; 
            private Boolean isAccurate; 
            private java.util.List<String> keys; 
            private Integer limited; 
            private Integer mode; 
            private PhraseQueryInfo phraseQueryInfo; 
            private Long processedBytes; 
            private Long processedRows; 
            private String progress; 
            private Long scanBytes; 
            private String telementryType; 
            private java.util.List<java.util.Map<String, ?>> terms; 
            private String whereQuery; 

            private Builder() {
            } 

            private Builder(Meta model) {
                this.aggQuery = model.aggQuery;
                this.columnTypes = model.columnTypes;
                this.count = model.count;
                this.cpuCores = model.cpuCores;
                this.cpuSec = model.cpuSec;
                this.elapsedMillisecond = model.elapsedMillisecond;
                this.hasSQL = model.hasSQL;
                this.highlights = model.highlights;
                this.isAccurate = model.isAccurate;
                this.keys = model.keys;
                this.limited = model.limited;
                this.mode = model.mode;
                this.phraseQueryInfo = model.phraseQueryInfo;
                this.processedBytes = model.processedBytes;
                this.processedRows = model.processedRows;
                this.progress = model.progress;
                this.scanBytes = model.scanBytes;
                this.telementryType = model.telementryType;
                this.terms = model.terms;
                this.whereQuery = model.whereQuery;
            } 

            /**
             * <p>The SQL part after the vertical bar (|) in the query statement.</p>
             * 
             * <strong>example:</strong>
             * <p>select *</p>
             */
            public Builder aggQuery(String aggQuery) {
                this.aggQuery = aggQuery;
                return this;
            }

            /**
             * <p>The column types.</p>
             */
            public Builder columnTypes(java.util.List<String> columnTypes) {
                this.columnTypes = columnTypes;
                return this;
            }

            /**
             * <p>The number of log lines returned by this query request.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder count(Integer count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The number of CPU cores used.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder cpuCores(Integer cpuCores) {
                this.cpuCores = cpuCores;
                return this;
            }

            /**
             * <p>The core-hours consumed by Dedicated SQL.</p>
             * 
             * <strong>example:</strong>
             * <p>0.002</p>
             */
            public Builder cpuSec(Double cpuSec) {
                this.cpuSec = cpuSec;
                return this;
            }

            /**
             * <p>The time consumed by this query, in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder elapsedMillisecond(Long elapsedMillisecond) {
                this.elapsedMillisecond = elapsedMillisecond;
                return this;
            }

            /**
             * <p>Indicates whether the query is an SQL query.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder hasSQL(Boolean hasSQL) {
                this.hasSQL = hasSQL;
                return this;
            }

            /**
             * <p>The highlighted content.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;remote_addr&quot;:&quot;<em>198.51.XXX.XXX</em>&quot;,&quot;request_method&quot;:&quot;<em>GET</em>&quot;,&quot;status&quot;:&quot;<em>500</em>&quot;}]</p>
             */
            public Builder highlights(java.util.List<java.util.Map<String, ?>> highlights) {
                this.highlights = highlights;
                return this;
            }

            /**
             * <p>Specifies whether to enable nanosecond-level ordering.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isAccurate(Boolean isAccurate) {
                this.isAccurate = isAccurate;
                return this;
            }

            /**
             * <p>All keys in the query result.</p>
             */
            public Builder keys(java.util.List<String> keys) {
                this.keys = keys;
                return this;
            }

            /**
             * <p>The limit on the number of entries. This parameter is returned if the SQL statement does not contain a LIMIT clause.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder limited(Integer limited) {
                this.limited = limited;
                return this;
            }

            /**
             * <p>The query mode. Valid values:</p>
             * <ul>
             * <li>0: Standard query, including SQL queries.</li>
             * <li>1: Phrase query.</li>
             * <li>2: Scan.</li>
             * <li>3: Scan SQL.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder mode(Integer mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>The phrase query information.</p>
             */
            public Builder phraseQueryInfo(PhraseQueryInfo phraseQueryInfo) {
                this.phraseQueryInfo = phraseQueryInfo;
                return this;
            }

            /**
             * <p>The volume of logs processed by the query.</p>
             * 
             * <strong>example:</strong>
             * <p>10000</p>
             */
            public Builder processedBytes(Long processedBytes) {
                this.processedBytes = processedBytes;
                return this;
            }

            /**
             * <p>The number of rows processed in this query.</p>
             * 
             * <strong>example:</strong>
             * <p>10000</p>
             */
            public Builder processedRows(Long processedRows) {
                this.processedRows = processedRows;
                return this;
            }

            /**
             * <p>Indicates whether the query result is complete. Valid values:</p>
             * <ul>
             * <li>Complete: The query is complete and the returned result is complete.</li>
             * <li>Incomplete: The query is complete but the returned result is incomplete. You must repeat the request to obtain the complete result.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Complete</p>
             */
            public Builder progress(String progress) {
                this.progress = progress;
                return this;
            }

            /**
             * <p>The amount of scanned data returned during a scan, in bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder scanBytes(Long scanBytes) {
                this.scanBytes = scanBytes;
                return this;
            }

            /**
             * <p>The observable data type.</p>
             * 
             * <strong>example:</strong>
             * <p>None</p>
             */
            public Builder telementryType(String telementryType) {
                this.telementryType = telementryType;
                return this;
            }

            /**
             * <p>All terms in the query statement.</p>
             */
            public Builder terms(java.util.List<java.util.Map<String, ?>> terms) {
                this.terms = terms;
                return this;
            }

            /**
             * <p>The part before the vertical bar (|) in the query statement.</p>
             * 
             * <strong>example:</strong>
             * <p>status: 200 and request_method: GET</p>
             */
            public Builder whereQuery(String whereQuery) {
                this.whereQuery = whereQuery;
                return this;
            }

            public Meta build() {
                return new Meta(this);
            } 

        } 

    }
}
