// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms_enterprise20181101.models;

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
 * {@link GetMetaTableDetailInfoResponseBody} extends {@link TeaModel}
 *
 * <p>GetMetaTableDetailInfoResponseBody</p>
 */
public class GetMetaTableDetailInfoResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DetailInfo")
    private DetailInfo detailInfo;

    @com.aliyun.core.annotation.NameInMap("ErrorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("ErrorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private GetMetaTableDetailInfoResponseBody(Builder builder) {
        this.detailInfo = builder.detailInfo;
        this.errorCode = builder.errorCode;
        this.errorMessage = builder.errorMessage;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetMetaTableDetailInfoResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return detailInfo
     */
    public DetailInfo getDetailInfo() {
        return this.detailInfo;
    }

    /**
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMessage
     */
    public String getErrorMessage() {
        return this.errorMessage;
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
        private DetailInfo detailInfo; 
        private String errorCode; 
        private String errorMessage; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetMetaTableDetailInfoResponseBody model) {
            this.detailInfo = model.detailInfo;
            this.errorCode = model.errorCode;
            this.errorMessage = model.errorMessage;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The table details.</p>
         */
        public Builder detailInfo(DetailInfo detailInfo) {
            this.detailInfo = detailInfo;
            return this;
        }

        /**
         * <p>The error code that is returned when an error occurs.</p>
         * 
         * <strong>example:</strong>
         * <p>UnknownError</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message that is returned when an error occurs.</p>
         * 
         * <strong>example:</strong>
         * <p>UnknownError</p>
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>E881CB2F-DE42-42E5-90EB-8B3173DCB9B9</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Specifies whether the request was successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetMetaTableDetailInfoResponseBody build() {
            return new GetMetaTableDetailInfoResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetMetaTableDetailInfoResponseBody} extends {@link TeaModel}
     *
     * <p>GetMetaTableDetailInfoResponseBody</p>
     */
    public static class ColumnList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AutoIncrement")
        private Boolean autoIncrement;

        @com.aliyun.core.annotation.NameInMap("ColumnId")
        private String columnId;

        @com.aliyun.core.annotation.NameInMap("ColumnName")
        private String columnName;

        @com.aliyun.core.annotation.NameInMap("ColumnType")
        private String columnType;

        @com.aliyun.core.annotation.NameInMap("DataLength")
        private Long dataLength;

        @com.aliyun.core.annotation.NameInMap("DataPrecision")
        private Integer dataPrecision;

        @com.aliyun.core.annotation.NameInMap("DataScale")
        private Integer dataScale;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Nullable")
        private Boolean nullable;

        @com.aliyun.core.annotation.NameInMap("Position")
        private String position;

        private ColumnList(Builder builder) {
            this.autoIncrement = builder.autoIncrement;
            this.columnId = builder.columnId;
            this.columnName = builder.columnName;
            this.columnType = builder.columnType;
            this.dataLength = builder.dataLength;
            this.dataPrecision = builder.dataPrecision;
            this.dataScale = builder.dataScale;
            this.description = builder.description;
            this.nullable = builder.nullable;
            this.position = builder.position;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ColumnList create() {
            return builder().build();
        }

        /**
         * @return autoIncrement
         */
        public Boolean getAutoIncrement() {
            return this.autoIncrement;
        }

        /**
         * @return columnId
         */
        public String getColumnId() {
            return this.columnId;
        }

        /**
         * @return columnName
         */
        public String getColumnName() {
            return this.columnName;
        }

        /**
         * @return columnType
         */
        public String getColumnType() {
            return this.columnType;
        }

        /**
         * @return dataLength
         */
        public Long getDataLength() {
            return this.dataLength;
        }

        /**
         * @return dataPrecision
         */
        public Integer getDataPrecision() {
            return this.dataPrecision;
        }

        /**
         * @return dataScale
         */
        public Integer getDataScale() {
            return this.dataScale;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return nullable
         */
        public Boolean getNullable() {
            return this.nullable;
        }

        /**
         * @return position
         */
        public String getPosition() {
            return this.position;
        }

        public static final class Builder {
            private Boolean autoIncrement; 
            private String columnId; 
            private String columnName; 
            private String columnType; 
            private Long dataLength; 
            private Integer dataPrecision; 
            private Integer dataScale; 
            private String description; 
            private Boolean nullable; 
            private String position; 

            private Builder() {
            } 

            private Builder(ColumnList model) {
                this.autoIncrement = model.autoIncrement;
                this.columnId = model.columnId;
                this.columnName = model.columnName;
                this.columnType = model.columnType;
                this.dataLength = model.dataLength;
                this.dataPrecision = model.dataPrecision;
                this.dataScale = model.dataScale;
                this.description = model.description;
                this.nullable = model.nullable;
                this.position = model.position;
            } 

            /**
             * <p>Specifies whether the column auto-increments. Valid values:</p>
             * <ul>
             * <li><p><code>true</code>: The column auto-increments.</p>
             * </li>
             * <li><p><code>false</code>: The column does not auto-increment.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder autoIncrement(Boolean autoIncrement) {
                this.autoIncrement = autoIncrement;
                return this;
            }

            /**
             * <p>The column ID.</p>
             * 
             * <strong>example:</strong>
             * <p>191234849</p>
             */
            public Builder columnId(String columnId) {
                this.columnId = columnId;
                return this;
            }

            /**
             * <p>The column name.</p>
             * 
             * <strong>example:</strong>
             * <p>id</p>
             */
            public Builder columnName(String columnName) {
                this.columnName = columnName;
                return this;
            }

            /**
             * <p>The data type of the column, such as <code>Bigint</code>, <code>Int</code>, or <code>Varchar</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>bigint(20) unsigned</p>
             */
            public Builder columnType(String columnType) {
                this.columnType = columnType;
                return this;
            }

            /**
             * <p>The length of the data in the column.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder dataLength(Long dataLength) {
                this.dataLength = dataLength;
                return this;
            }

            /**
             * <p>The precision of the column, which is the total number of digits in a numeric value.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder dataPrecision(Integer dataPrecision) {
                this.dataPrecision = dataPrecision;
                return this;
            }

            /**
             * <p>The scale of the column, which is the number of digits to the right of the decimal point.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder dataScale(Integer dataScale) {
                this.dataScale = dataScale;
                return this;
            }

            /**
             * <p>The column description.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>Specifies whether the column can contain null values. Valid values:</p>
             * <ul>
             * <li><p><code>true</code>: The column can contain null values.</p>
             * </li>
             * <li><p><code>false</code>: The column cannot contain null values.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder nullable(Boolean nullable) {
                this.nullable = nullable;
                return this;
            }

            /**
             * <p>The position of the column in the table.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder position(String position) {
                this.position = position;
                return this;
            }

            public ColumnList build() {
                return new ColumnList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetMetaTableDetailInfoResponseBody} extends {@link TeaModel}
     *
     * <p>GetMetaTableDetailInfoResponseBody</p>
     */
    public static class IndexList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("IndexColumns")
        private java.util.List<String> indexColumns;

        @com.aliyun.core.annotation.NameInMap("IndexId")
        private String indexId;

        @com.aliyun.core.annotation.NameInMap("IndexName")
        private String indexName;

        @com.aliyun.core.annotation.NameInMap("IndexType")
        private String indexType;

        @com.aliyun.core.annotation.NameInMap("Unique")
        private Boolean unique;

        private IndexList(Builder builder) {
            this.indexColumns = builder.indexColumns;
            this.indexId = builder.indexId;
            this.indexName = builder.indexName;
            this.indexType = builder.indexType;
            this.unique = builder.unique;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static IndexList create() {
            return builder().build();
        }

        /**
         * @return indexColumns
         */
        public java.util.List<String> getIndexColumns() {
            return this.indexColumns;
        }

        /**
         * @return indexId
         */
        public String getIndexId() {
            return this.indexId;
        }

        /**
         * @return indexName
         */
        public String getIndexName() {
            return this.indexName;
        }

        /**
         * @return indexType
         */
        public String getIndexType() {
            return this.indexType;
        }

        /**
         * @return unique
         */
        public Boolean getUnique() {
            return this.unique;
        }

        public static final class Builder {
            private java.util.List<String> indexColumns; 
            private String indexId; 
            private String indexName; 
            private String indexType; 
            private Boolean unique; 

            private Builder() {
            } 

            private Builder(IndexList model) {
                this.indexColumns = model.indexColumns;
                this.indexId = model.indexId;
                this.indexName = model.indexName;
                this.indexType = model.indexType;
                this.unique = model.unique;
            } 

            /**
             * <p>A list of index columns.</p>
             */
            public Builder indexColumns(java.util.List<String> indexColumns) {
                this.indexColumns = indexColumns;
                return this;
            }

            /**
             * <p>The index ID.</p>
             * 
             * <strong>example:</strong>
             * <p>123</p>
             */
            public Builder indexId(String indexId) {
                this.indexId = indexId;
                return this;
            }

            /**
             * <p>The index name.</p>
             * 
             * <strong>example:</strong>
             * <p>PRIMARY</p>
             */
            public Builder indexName(String indexName) {
                this.indexName = indexName;
                return this;
            }

            /**
             * <p>The type of index, such as <code>Primary</code>, <code>Unique</code>, or <code>Normal</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>Primary</p>
             */
            public Builder indexType(String indexType) {
                this.indexType = indexType;
                return this;
            }

            /**
             * <p>Specifies whether the index is unique. Valid values:</p>
             * <ul>
             * <li><p><code>true</code>: The index is unique.</p>
             * </li>
             * <li><p><code>false</code>: The index is not unique.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder unique(Boolean unique) {
                this.unique = unique;
                return this;
            }

            public IndexList build() {
                return new IndexList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetMetaTableDetailInfoResponseBody} extends {@link TeaModel}
     *
     * <p>GetMetaTableDetailInfoResponseBody</p>
     */
    public static class DetailInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ColumnList")
        private java.util.List<ColumnList> columnList;

        @com.aliyun.core.annotation.NameInMap("IndexList")
        private java.util.List<IndexList> indexList;

        private DetailInfo(Builder builder) {
            this.columnList = builder.columnList;
            this.indexList = builder.indexList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DetailInfo create() {
            return builder().build();
        }

        /**
         * @return columnList
         */
        public java.util.List<ColumnList> getColumnList() {
            return this.columnList;
        }

        /**
         * @return indexList
         */
        public java.util.List<IndexList> getIndexList() {
            return this.indexList;
        }

        public static final class Builder {
            private java.util.List<ColumnList> columnList; 
            private java.util.List<IndexList> indexList; 

            private Builder() {
            } 

            private Builder(DetailInfo model) {
                this.columnList = model.columnList;
                this.indexList = model.indexList;
            } 

            /**
             * <p>The column list.</p>
             */
            public Builder columnList(java.util.List<ColumnList> columnList) {
                this.columnList = columnList;
                return this;
            }

            /**
             * <p>The index list.</p>
             */
            public Builder indexList(java.util.List<IndexList> indexList) {
                this.indexList = indexList;
                return this;
            }

            public DetailInfo build() {
                return new DetailInfo(this);
            } 

        } 

    }
}
