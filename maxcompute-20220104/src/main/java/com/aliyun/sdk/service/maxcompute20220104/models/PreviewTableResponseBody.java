// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link PreviewTableResponseBody} extends {@link TeaModel}
 *
 * <p>PreviewTableResponseBody</p>
 */
public class PreviewTableResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("errorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("errorMsg")
    private String errorMsg;

    @com.aliyun.core.annotation.NameInMap("httpCode")
    private Integer httpCode;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private PreviewTableResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static PreviewTableResponseBody create() {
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
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMsg
     */
    public String getErrorMsg() {
        return this.errorMsg;
    }

    /**
     * @return httpCode
     */
    public Integer getHttpCode() {
        return this.httpCode;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String errorCode; 
        private String errorMsg; 
        private Integer httpCode; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(PreviewTableResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The table preview result, including the table name, column definitions, and data rows.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code returned when the call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>ILLEGAL_ARGUMENT</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message returned when the call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>projectName cannot be empty</p>
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * <p>The HTTP status code returned for an error response. An example is a parameter validation failure.</p>
         * 
         * <strong>example:</strong>
         * <p>400</p>
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * <p>The ID of the request. You can use this ID to query request logs and troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>A9E5C7F4-42AC-4FFA-9019-B6B2B57983EF</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public PreviewTableResponseBody build() {
            return new PreviewTableResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link PreviewTableResponseBody} extends {@link TeaModel}
     *
     * <p>PreviewTableResponseBody</p>
     */
    public static class Rows extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("values")
        private java.util.List<String> values;

        private Rows(Builder builder) {
            this.values = builder.values;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Rows create() {
            return builder().build();
        }

        /**
         * @return values
         */
        public java.util.List<String> getValues() {
            return this.values;
        }

        public static final class Builder {
            private java.util.List<String> values; 

            private Builder() {
            } 

            private Builder(Rows model) {
                this.values = model.values;
            } 

            /**
             * <p>The values in the current row arranged in column order.</p>
             */
            public Builder values(java.util.List<String> values) {
                this.values = values;
                return this;
            }

            public Rows build() {
                return new Rows(this);
            } 

        } 

    }
    /**
     * 
     * {@link PreviewTableResponseBody} extends {@link TeaModel}
     *
     * <p>PreviewTableResponseBody</p>
     */
    public static class TableColumnInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("comment")
        private String comment;

        @com.aliyun.core.annotation.NameInMap("label")
        private String label;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private TableColumnInfo(Builder builder) {
            this.comment = builder.comment;
            this.label = builder.label;
            this.name = builder.name;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TableColumnInfo create() {
            return builder().build();
        }

        /**
         * @return comment
         */
        public String getComment() {
            return this.comment;
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String comment; 
            private String label; 
            private String name; 
            private String type; 

            private Builder() {
            } 

            private Builder(TableColumnInfo model) {
                this.comment = model.comment;
                this.label = model.label;
                this.name = model.name;
                this.type = model.type;
            } 

            /**
             * <p>The comment of the column.</p>
             * 
             * <strong>example:</strong>
             * <p>City name</p>
             */
            public Builder comment(String comment) {
                this.comment = comment;
                return this;
            }

            /**
             * <p>The data security label of the column.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * <p>The name of the column.</p>
             * 
             * <strong>example:</strong>
             * <p>city</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The data type of the column.</p>
             * 
             * <strong>example:</strong>
             * <p>STRING</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public TableColumnInfo build() {
                return new TableColumnInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link PreviewTableResponseBody} extends {@link TeaModel}
     *
     * <p>PreviewTableResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("rows")
        private java.util.List<Rows> rows;

        @com.aliyun.core.annotation.NameInMap("tableColumnInfo")
        private java.util.List<TableColumnInfo> tableColumnInfo;

        private Data(Builder builder) {
            this.name = builder.name;
            this.rows = builder.rows;
            this.tableColumnInfo = builder.tableColumnInfo;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return rows
         */
        public java.util.List<Rows> getRows() {
            return this.rows;
        }

        /**
         * @return tableColumnInfo
         */
        public java.util.List<TableColumnInfo> getTableColumnInfo() {
            return this.tableColumnInfo;
        }

        public static final class Builder {
            private String name; 
            private java.util.List<Rows> rows; 
            private java.util.List<TableColumnInfo> tableColumnInfo; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.name = model.name;
                this.rows = model.rows;
                this.tableColumnInfo = model.tableColumnInfo;
            } 

            /**
             * <p>The name of the target table.</p>
             * 
             * <strong>example:</strong>
             * <p>example_table</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The data rows returned for this preview.</p>
             */
            public Builder rows(java.util.List<Rows> rows) {
                this.rows = rows;
                return this;
            }

            /**
             * <p>The column definitions returned in the order they appear in the table.</p>
             */
            public Builder tableColumnInfo(java.util.List<TableColumnInfo> tableColumnInfo) {
                this.tableColumnInfo = tableColumnInfo;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
