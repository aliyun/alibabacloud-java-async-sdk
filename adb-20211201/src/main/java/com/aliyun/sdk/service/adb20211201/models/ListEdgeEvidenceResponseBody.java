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
 * {@link ListEdgeEvidenceResponseBody} extends {@link TeaModel}
 *
 * <p>ListEdgeEvidenceResponseBody</p>
 */
public class ListEdgeEvidenceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListEdgeEvidenceResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListEdgeEvidenceResponseBody create() {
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

        private Builder(ListEdgeEvidenceResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The lineage evidence and pagination cursor between the specified source object and target object.</p>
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

        public ListEdgeEvidenceResponseBody build() {
            return new ListEdgeEvidenceResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListEdgeEvidenceResponseBody} extends {@link TeaModel}
     *
     * <p>ListEdgeEvidenceResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Confidence")
        private String confidence;

        @com.aliyun.core.annotation.NameInMap("EdgeType")
        private String edgeType;

        @com.aliyun.core.annotation.NameInMap("EventTime")
        private String eventTime;

        @com.aliyun.core.annotation.NameInMap("ProcessId")
        private String processId;

        @com.aliyun.core.annotation.NameInMap("SqlOperation")
        private String sqlOperation;

        @com.aliyun.core.annotation.NameInMap("UpdateTime")
        private Long updateTime;

        private Items(Builder builder) {
            this.confidence = builder.confidence;
            this.edgeType = builder.edgeType;
            this.eventTime = builder.eventTime;
            this.processId = builder.processId;
            this.sqlOperation = builder.sqlOperation;
            this.updateTime = builder.updateTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return confidence
         */
        public String getConfidence() {
            return this.confidence;
        }

        /**
         * @return edgeType
         */
        public String getEdgeType() {
            return this.edgeType;
        }

        /**
         * @return eventTime
         */
        public String getEventTime() {
            return this.eventTime;
        }

        /**
         * @return processId
         */
        public String getProcessId() {
            return this.processId;
        }

        /**
         * @return sqlOperation
         */
        public String getSqlOperation() {
            return this.sqlOperation;
        }

        /**
         * @return updateTime
         */
        public Long getUpdateTime() {
            return this.updateTime;
        }

        public static final class Builder {
            private String confidence; 
            private String edgeType; 
            private String eventTime; 
            private String processId; 
            private String sqlOperation; 
            private Long updateTime; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.confidence = model.confidence;
                this.edgeType = model.edgeType;
                this.eventTime = model.eventTime;
                this.processId = model.processId;
                this.sqlOperation = model.sqlOperation;
                this.updateTime = model.updateTime;
            } 

            /**
             * <p>The inference confidence of the lineage relationship. HIGH indicates high confidence, and LOW indicates low confidence.</p>
             * 
             * <strong>example:</strong>
             * <p>HIGH</p>
             */
            public Builder confidence(String confidence) {
                this.confidence = confidence;
                return this;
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
             * <p>The time when the evidence was generated. The format is yyyy-MM-dd HH:mm:ss.SSS, accurate to milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-08-06 12:34:56.789</p>
             */
            public Builder eventTime(String eventTime) {
                this.eventTime = eventTime;
                return this;
            }

            /**
             * <p>The process ID of the lineage evidence. You can use this ID to call GetLineageEvidence to query the original SQL statement.</p>
             * 
             * <strong>example:</strong>
             * <p>202608061234567890</p>
             */
            public Builder processId(String processId) {
                this.processId = processId;
                return this;
            }

            /**
             * <p>The type of SQL operation that generated the lineage relationship. For example, INSERT_SELECT indicates that query results are written to the target table.</p>
             * 
             * <strong>example:</strong>
             * <p>INSERT_SELECT</p>
             */
            public Builder sqlOperation(String sqlOperation) {
                this.sqlOperation = sqlOperation;
                return this;
            }

            /**
             * <p>The time when the record was last written. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1785990900000</p>
             */
            public Builder updateTime(Long updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListEdgeEvidenceResponseBody} extends {@link TeaModel}
     *
     * <p>ListEdgeEvidenceResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Items")
        private java.util.List<Items> items;

        @com.aliyun.core.annotation.NameInMap("NextProcessId")
        private String nextProcessId;

        @com.aliyun.core.annotation.NameInMap("SourceObjectName")
        private String sourceObjectName;

        @com.aliyun.core.annotation.NameInMap("TargetObjectName")
        private String targetObjectName;

        private Data(Builder builder) {
            this.items = builder.items;
            this.nextProcessId = builder.nextProcessId;
            this.sourceObjectName = builder.sourceObjectName;
            this.targetObjectName = builder.targetObjectName;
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
         * @return nextProcessId
         */
        public String getNextProcessId() {
            return this.nextProcessId;
        }

        /**
         * @return sourceObjectName
         */
        public String getSourceObjectName() {
            return this.sourceObjectName;
        }

        /**
         * @return targetObjectName
         */
        public String getTargetObjectName() {
            return this.targetObjectName;
        }

        public static final class Builder {
            private java.util.List<Items> items; 
            private String nextProcessId; 
            private String sourceObjectName; 
            private String targetObjectName; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.items = model.items;
                this.nextProcessId = model.nextProcessId;
                this.sourceObjectName = model.sourceObjectName;
                this.targetObjectName = model.targetObjectName;
            } 

            /**
             * <p>The list of evidence records on the current page, sorted in descending lexicographical order of ProcessId.</p>
             */
            public Builder items(java.util.List<Items> items) {
                this.items = items;
                return this;
            }

            /**
             * <p>The cursor for the next page. Pass this value to AfterProcessId to continue the query. This field is empty when no more pages are available.</p>
             * 
             * <strong>example:</strong>
             * <p>202608061200000001</p>
             */
            public Builder nextProcessId(String nextProcessId) {
                this.nextProcessId = nextProcessId;
                return this;
            }

            /**
             * <p>The canonical physical identifier of the source object.</p>
             * 
             * <strong>example:</strong>
             * <p>TABLE.adb.123456</p>
             */
            public Builder sourceObjectName(String sourceObjectName) {
                this.sourceObjectName = sourceObjectName;
                return this;
            }

            /**
             * <p>The canonical physical identifier of the target object.</p>
             * 
             * <strong>example:</strong>
             * <p>TABLE.adb.654321</p>
             */
            public Builder targetObjectName(String targetObjectName) {
                this.targetObjectName = targetObjectName;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
