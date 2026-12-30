// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.adb20211201.models;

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
 * {@link GetLineageEdgesResponseBody} extends {@link TeaModel}
 *
 * <p>GetLineageEdgesResponseBody</p>
 */
public class GetLineageEdgesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetLineageEdgesResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetLineageEdgesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetLineageEdgesResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The lineage relationships of the current object and its direct upstream and downstream objects.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1AD222E9-E606-4A42-BF6D-8A4442913CEF</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetLineageEdgesResponseBody build() {
            return new GetLineageEdgesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetLineageEdgesResponseBody} extends {@link TeaModel}
     *
     * <p>GetLineageEdgesResponseBody</p>
     */
    public static class Downstream extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EdgeType")
        private String edgeType;

        @com.aliyun.core.annotation.NameInMap("EvidenceCount")
        private Long evidenceCount;

        @com.aliyun.core.annotation.NameInMap("LastEventTime")
        private String lastEventTime;

        @com.aliyun.core.annotation.NameInMap("SourceCatalog")
        private String sourceCatalog;

        @com.aliyun.core.annotation.NameInMap("SourceObjectName")
        private String sourceObjectName;

        @com.aliyun.core.annotation.NameInMap("SourceSchema")
        private String sourceSchema;

        @com.aliyun.core.annotation.NameInMap("SourceTable")
        private String sourceTable;

        @com.aliyun.core.annotation.NameInMap("TargetCatalog")
        private String targetCatalog;

        @com.aliyun.core.annotation.NameInMap("TargetObjectName")
        private String targetObjectName;

        @com.aliyun.core.annotation.NameInMap("TargetSchema")
        private String targetSchema;

        @com.aliyun.core.annotation.NameInMap("TargetTable")
        private String targetTable;

        @com.aliyun.core.annotation.NameInMap("UpdateTime")
        private Long updateTime;

        private Downstream(Builder builder) {
            this.edgeType = builder.edgeType;
            this.evidenceCount = builder.evidenceCount;
            this.lastEventTime = builder.lastEventTime;
            this.sourceCatalog = builder.sourceCatalog;
            this.sourceObjectName = builder.sourceObjectName;
            this.sourceSchema = builder.sourceSchema;
            this.sourceTable = builder.sourceTable;
            this.targetCatalog = builder.targetCatalog;
            this.targetObjectName = builder.targetObjectName;
            this.targetSchema = builder.targetSchema;
            this.targetTable = builder.targetTable;
            this.updateTime = builder.updateTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Downstream create() {
            return builder().build();
        }

        /**
         * @return edgeType
         */
        public String getEdgeType() {
            return this.edgeType;
        }

        /**
         * @return evidenceCount
         */
        public Long getEvidenceCount() {
            return this.evidenceCount;
        }

        /**
         * @return lastEventTime
         */
        public String getLastEventTime() {
            return this.lastEventTime;
        }

        /**
         * @return sourceCatalog
         */
        public String getSourceCatalog() {
            return this.sourceCatalog;
        }

        /**
         * @return sourceObjectName
         */
        public String getSourceObjectName() {
            return this.sourceObjectName;
        }

        /**
         * @return sourceSchema
         */
        public String getSourceSchema() {
            return this.sourceSchema;
        }

        /**
         * @return sourceTable
         */
        public String getSourceTable() {
            return this.sourceTable;
        }

        /**
         * @return targetCatalog
         */
        public String getTargetCatalog() {
            return this.targetCatalog;
        }

        /**
         * @return targetObjectName
         */
        public String getTargetObjectName() {
            return this.targetObjectName;
        }

        /**
         * @return targetSchema
         */
        public String getTargetSchema() {
            return this.targetSchema;
        }

        /**
         * @return targetTable
         */
        public String getTargetTable() {
            return this.targetTable;
        }

        /**
         * @return updateTime
         */
        public Long getUpdateTime() {
            return this.updateTime;
        }

        public static final class Builder {
            private String edgeType; 
            private Long evidenceCount; 
            private String lastEventTime; 
            private String sourceCatalog; 
            private String sourceObjectName; 
            private String sourceSchema; 
            private String sourceTable; 
            private String targetCatalog; 
            private String targetObjectName; 
            private String targetSchema; 
            private String targetTable; 
            private Long updateTime; 

            private Builder() {
            } 

            private Builder(Downstream model) {
                this.edgeType = model.edgeType;
                this.evidenceCount = model.evidenceCount;
                this.lastEventTime = model.lastEventTime;
                this.sourceCatalog = model.sourceCatalog;
                this.sourceObjectName = model.sourceObjectName;
                this.sourceSchema = model.sourceSchema;
                this.sourceTable = model.sourceTable;
                this.targetCatalog = model.targetCatalog;
                this.targetObjectName = model.targetObjectName;
                this.targetSchema = model.targetSchema;
                this.targetTable = model.targetTable;
                this.updateTime = model.updateTime;
            } 

            /**
             * <p>The level of the lineage relationship. TABLE indicates the table level, and COLUMN indicates the column level.</p>
             * 
             * <strong>example:</strong>
             * <p>TABLE</p>
             */
            public Builder edgeType(String edgeType) {
                this.edgeType = edgeType;
                return this;
            }

            /**
             * <p>The estimated cumulative number of historical evidence records for the relationship. Retries or replays may cause duplicate counting. The RecentSeconds parameter does not affect this value.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder evidenceCount(Long evidenceCount) {
                this.evidenceCount = evidenceCount;
                return this;
            }

            /**
             * <p>The time when the last lineage event occurred for the relationship. The time is in the yyyy-MM-dd HH:mm:ss.SSS format, accurate to milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-08-06 12:34:56.789</p>
             */
            public Builder lastEventTime(String lastEventTime) {
                this.lastEventTime = lastEventTime;
                return this;
            }

            /**
             * <p>The name of the catalog to which the source object belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>adb</p>
             */
            public Builder sourceCatalog(String sourceCatalog) {
                this.sourceCatalog = sourceCatalog;
                return this;
            }

            /**
             * <p>The canonical physical identifier of the source object. This value can be used as the SourceObjectName parameter in the ListEdgeEvidence operation.</p>
             * 
             * <strong>example:</strong>
             * <p>TABLE.adb.123456</p>
             */
            public Builder sourceObjectName(String sourceObjectName) {
                this.sourceObjectName = sourceObjectName;
                return this;
            }

            /**
             * <p>The name of the database to which the source object belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>sales</p>
             */
            public Builder sourceSchema(String sourceSchema) {
                this.sourceSchema = sourceSchema;
                return this;
            }

            /**
             * <p>The name of the table or view corresponding to the source object.</p>
             * 
             * <strong>example:</strong>
             * <p>orders</p>
             */
            public Builder sourceTable(String sourceTable) {
                this.sourceTable = sourceTable;
                return this;
            }

            /**
             * <p>The name of the catalog to which the target object belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>adb</p>
             */
            public Builder targetCatalog(String targetCatalog) {
                this.targetCatalog = targetCatalog;
                return this;
            }

            /**
             * <p>The canonical physical identifier of the target object. This value can be used as the TargetObjectName parameter in the ListEdgeEvidence operation.</p>
             * 
             * <strong>example:</strong>
             * <p>TABLE.adb.654321</p>
             */
            public Builder targetObjectName(String targetObjectName) {
                this.targetObjectName = targetObjectName;
                return this;
            }

            /**
             * <p>The name of the database to which the target object belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>sales</p>
             */
            public Builder targetSchema(String targetSchema) {
                this.targetSchema = targetSchema;
                return this;
            }

            /**
             * <p>The name of the table or view corresponding to the target object.</p>
             * 
             * <strong>example:</strong>
             * <p>order_summary</p>
             */
            public Builder targetTable(String targetTable) {
                this.targetTable = targetTable;
                return this;
            }

            /**
             * <p>The time when the record was last written. The time is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1785990900000</p>
             */
            public Builder updateTime(Long updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            public Downstream build() {
                return new Downstream(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetLineageEdgesResponseBody} extends {@link TeaModel}
     *
     * <p>GetLineageEdgesResponseBody</p>
     */
    public static class Upstream extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EdgeType")
        private String edgeType;

        @com.aliyun.core.annotation.NameInMap("EvidenceCount")
        private Long evidenceCount;

        @com.aliyun.core.annotation.NameInMap("LastEventTime")
        private String lastEventTime;

        @com.aliyun.core.annotation.NameInMap("SourceCatalog")
        private String sourceCatalog;

        @com.aliyun.core.annotation.NameInMap("SourceObjectName")
        private String sourceObjectName;

        @com.aliyun.core.annotation.NameInMap("SourceSchema")
        private String sourceSchema;

        @com.aliyun.core.annotation.NameInMap("SourceTable")
        private String sourceTable;

        @com.aliyun.core.annotation.NameInMap("TargetCatalog")
        private String targetCatalog;

        @com.aliyun.core.annotation.NameInMap("TargetObjectName")
        private String targetObjectName;

        @com.aliyun.core.annotation.NameInMap("TargetSchema")
        private String targetSchema;

        @com.aliyun.core.annotation.NameInMap("TargetTable")
        private String targetTable;

        @com.aliyun.core.annotation.NameInMap("UpdateTime")
        private Long updateTime;

        private Upstream(Builder builder) {
            this.edgeType = builder.edgeType;
            this.evidenceCount = builder.evidenceCount;
            this.lastEventTime = builder.lastEventTime;
            this.sourceCatalog = builder.sourceCatalog;
            this.sourceObjectName = builder.sourceObjectName;
            this.sourceSchema = builder.sourceSchema;
            this.sourceTable = builder.sourceTable;
            this.targetCatalog = builder.targetCatalog;
            this.targetObjectName = builder.targetObjectName;
            this.targetSchema = builder.targetSchema;
            this.targetTable = builder.targetTable;
            this.updateTime = builder.updateTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Upstream create() {
            return builder().build();
        }

        /**
         * @return edgeType
         */
        public String getEdgeType() {
            return this.edgeType;
        }

        /**
         * @return evidenceCount
         */
        public Long getEvidenceCount() {
            return this.evidenceCount;
        }

        /**
         * @return lastEventTime
         */
        public String getLastEventTime() {
            return this.lastEventTime;
        }

        /**
         * @return sourceCatalog
         */
        public String getSourceCatalog() {
            return this.sourceCatalog;
        }

        /**
         * @return sourceObjectName
         */
        public String getSourceObjectName() {
            return this.sourceObjectName;
        }

        /**
         * @return sourceSchema
         */
        public String getSourceSchema() {
            return this.sourceSchema;
        }

        /**
         * @return sourceTable
         */
        public String getSourceTable() {
            return this.sourceTable;
        }

        /**
         * @return targetCatalog
         */
        public String getTargetCatalog() {
            return this.targetCatalog;
        }

        /**
         * @return targetObjectName
         */
        public String getTargetObjectName() {
            return this.targetObjectName;
        }

        /**
         * @return targetSchema
         */
        public String getTargetSchema() {
            return this.targetSchema;
        }

        /**
         * @return targetTable
         */
        public String getTargetTable() {
            return this.targetTable;
        }

        /**
         * @return updateTime
         */
        public Long getUpdateTime() {
            return this.updateTime;
        }

        public static final class Builder {
            private String edgeType; 
            private Long evidenceCount; 
            private String lastEventTime; 
            private String sourceCatalog; 
            private String sourceObjectName; 
            private String sourceSchema; 
            private String sourceTable; 
            private String targetCatalog; 
            private String targetObjectName; 
            private String targetSchema; 
            private String targetTable; 
            private Long updateTime; 

            private Builder() {
            } 

            private Builder(Upstream model) {
                this.edgeType = model.edgeType;
                this.evidenceCount = model.evidenceCount;
                this.lastEventTime = model.lastEventTime;
                this.sourceCatalog = model.sourceCatalog;
                this.sourceObjectName = model.sourceObjectName;
                this.sourceSchema = model.sourceSchema;
                this.sourceTable = model.sourceTable;
                this.targetCatalog = model.targetCatalog;
                this.targetObjectName = model.targetObjectName;
                this.targetSchema = model.targetSchema;
                this.targetTable = model.targetTable;
                this.updateTime = model.updateTime;
            } 

            /**
             * <p>The level of the lineage relationship. TABLE indicates the table level, and COLUMN indicates the column level.</p>
             * 
             * <strong>example:</strong>
             * <p>TABLE</p>
             */
            public Builder edgeType(String edgeType) {
                this.edgeType = edgeType;
                return this;
            }

            /**
             * <p>The estimated cumulative number of historical evidence records for the relationship. Retries or replays may cause duplicate counting. The RecentSeconds parameter does not affect this value.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
             */
            public Builder evidenceCount(Long evidenceCount) {
                this.evidenceCount = evidenceCount;
                return this;
            }

            /**
             * <p>The time when the last lineage event occurred for the relationship. The time is in the yyyy-MM-dd HH:mm:ss.SSS format, accurate to milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-08-06 12:34:56.789</p>
             */
            public Builder lastEventTime(String lastEventTime) {
                this.lastEventTime = lastEventTime;
                return this;
            }

            /**
             * <p>The name of the catalog to which the source object belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>adb</p>
             */
            public Builder sourceCatalog(String sourceCatalog) {
                this.sourceCatalog = sourceCatalog;
                return this;
            }

            /**
             * <p>The canonical physical identifier of the source object. This value can be used as the SourceObjectName parameter in the ListEdgeEvidence operation.</p>
             * 
             * <strong>example:</strong>
             * <p>TABLE.adb.100001</p>
             */
            public Builder sourceObjectName(String sourceObjectName) {
                this.sourceObjectName = sourceObjectName;
                return this;
            }

            /**
             * <p>The name of the database to which the source object belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>sales</p>
             */
            public Builder sourceSchema(String sourceSchema) {
                this.sourceSchema = sourceSchema;
                return this;
            }

            /**
             * <p>The name of the table or view corresponding to the source object.</p>
             * 
             * <strong>example:</strong>
             * <p>order_events</p>
             */
            public Builder sourceTable(String sourceTable) {
                this.sourceTable = sourceTable;
                return this;
            }

            /**
             * <p>The name of the catalog to which the target object belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>adb</p>
             */
            public Builder targetCatalog(String targetCatalog) {
                this.targetCatalog = targetCatalog;
                return this;
            }

            /**
             * <p>The canonical physical identifier of the target object. This value can be used as the TargetObjectName parameter in the ListEdgeEvidence operation.</p>
             * 
             * <strong>example:</strong>
             * <p>TABLE.adb.123456</p>
             */
            public Builder targetObjectName(String targetObjectName) {
                this.targetObjectName = targetObjectName;
                return this;
            }

            /**
             * <p>The name of the database to which the target object belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>sales</p>
             */
            public Builder targetSchema(String targetSchema) {
                this.targetSchema = targetSchema;
                return this;
            }

            /**
             * <p>The name of the table or view corresponding to the target object.</p>
             * 
             * <strong>example:</strong>
             * <p>orders</p>
             */
            public Builder targetTable(String targetTable) {
                this.targetTable = targetTable;
                return this;
            }

            /**
             * <p>The time when the record was last written. The time is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1785990900000</p>
             */
            public Builder updateTime(Long updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            public Upstream build() {
                return new Upstream(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetLineageEdgesResponseBody} extends {@link TeaModel}
     *
     * <p>GetLineageEdgesResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Downstream")
        private java.util.List<Downstream> downstream;

        @com.aliyun.core.annotation.NameInMap("ObjectName")
        private String objectName;

        @com.aliyun.core.annotation.NameInMap("ObjectType")
        private String objectType;

        @com.aliyun.core.annotation.NameInMap("Upstream")
        private java.util.List<Upstream> upstream;

        private Data(Builder builder) {
            this.downstream = builder.downstream;
            this.objectName = builder.objectName;
            this.objectType = builder.objectType;
            this.upstream = builder.upstream;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return downstream
         */
        public java.util.List<Downstream> getDownstream() {
            return this.downstream;
        }

        /**
         * @return objectName
         */
        public String getObjectName() {
            return this.objectName;
        }

        /**
         * @return objectType
         */
        public String getObjectType() {
            return this.objectType;
        }

        /**
         * @return upstream
         */
        public java.util.List<Upstream> getUpstream() {
            return this.upstream;
        }

        public static final class Builder {
            private java.util.List<Downstream> downstream; 
            private String objectName; 
            private String objectType; 
            private java.util.List<Upstream> upstream; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.downstream = model.downstream;
                this.objectName = model.objectName;
                this.objectType = model.objectType;
                this.upstream = model.upstream;
            } 

            /**
             * <p>The list of direct downstream relationships. The source object of each relationship is the object queried in this request.</p>
             */
            public Builder downstream(java.util.List<Downstream> downstream) {
                this.downstream = downstream;
                return this;
            }

            /**
             * <p>The canonical physical identifier of the lineage object queried in this request.</p>
             * 
             * <strong>example:</strong>
             * <p>TABLE.adb.123456</p>
             */
            public Builder objectName(String objectName) {
                this.objectName = objectName;
                return this;
            }

            /**
             * <p>The object type. TABLE indicates a table, TABLE_COLUMN indicates a column in a table, VIEW indicates a view, and VIEW_COLUMN indicates a column in a view.</p>
             * 
             * <strong>example:</strong>
             * <p>TABLE</p>
             */
            public Builder objectType(String objectType) {
                this.objectType = objectType;
                return this;
            }

            /**
             * <p>The list of direct upstream relationships. The target object of each relationship is the object queried in this request.</p>
             */
            public Builder upstream(java.util.List<Upstream> upstream) {
                this.upstream = upstream;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
