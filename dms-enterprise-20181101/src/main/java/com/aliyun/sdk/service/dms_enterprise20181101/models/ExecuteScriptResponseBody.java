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
 * {@link ExecuteScriptResponseBody} extends {@link TeaModel}
 *
 * <p>ExecuteScriptResponseBody</p>
 */
public class ExecuteScriptResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ErrorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("ErrorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Results")
    private java.util.List<Results> results;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private ExecuteScriptResponseBody(Builder builder) {
        this.errorCode = builder.errorCode;
        this.errorMessage = builder.errorMessage;
        this.requestId = builder.requestId;
        this.results = builder.results;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ExecuteScriptResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
     * @return results
     */
    public java.util.List<Results> getResults() {
        return this.results;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String errorCode; 
        private String errorMessage; 
        private String requestId; 
        private java.util.List<Results> results; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(ExecuteScriptResponseBody model) {
            this.errorCode = model.errorCode;
            this.errorMessage = model.errorMessage;
            this.requestId = model.requestId;
            this.results = model.results;
            this.success = model.success;
        } 

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>UnknownError</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message.</p>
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
         * <p>FE8EE2F1-4880-46BC-A704-5CF63EAF9A04</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of script execution results. Each item in the list corresponds to a script execution result.</p>
         */
        public Builder results(java.util.List<Results> results) {
            this.results = results;
            return this;
        }

        /**
         * <p>Indicates whether the request was successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public ExecuteScriptResponseBody build() {
            return new ExecuteScriptResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ExecuteScriptResponseBody} extends {@link TeaModel}
     *
     * <p>ExecuteScriptResponseBody</p>
     */
    public static class Results extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ColumnNames")
        private java.util.List<String> columnNames;

        @com.aliyun.core.annotation.NameInMap("Message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("RowCount")
        private Long rowCount;

        @com.aliyun.core.annotation.NameInMap("Rows")
        private java.util.List<java.util.Map<String, ?>> rows;

        @com.aliyun.core.annotation.NameInMap("Success")
        private Boolean success;

        private Results(Builder builder) {
            this.columnNames = builder.columnNames;
            this.message = builder.message;
            this.rowCount = builder.rowCount;
            this.rows = builder.rows;
            this.success = builder.success;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Results create() {
            return builder().build();
        }

        /**
         * @return columnNames
         */
        public java.util.List<String> getColumnNames() {
            return this.columnNames;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return rowCount
         */
        public Long getRowCount() {
            return this.rowCount;
        }

        /**
         * @return rows
         */
        public java.util.List<java.util.Map<String, ?>> getRows() {
            return this.rows;
        }

        /**
         * @return success
         */
        public Boolean getSuccess() {
            return this.success;
        }

        public static final class Builder {
            private java.util.List<String> columnNames; 
            private String message; 
            private Long rowCount; 
            private java.util.List<java.util.Map<String, ?>> rows; 
            private Boolean success; 

            private Builder() {
            } 

            private Builder(Results model) {
                this.columnNames = model.columnNames;
                this.message = model.message;
                this.rowCount = model.rowCount;
                this.rows = model.rows;
                this.success = model.success;
            } 

            /**
             * <p>The list of fields in the result set returned when a query script is executed.</p>
             */
            public Builder columnNames(java.util.List<String> columnNames) {
                this.columnNames = columnNames;
                return this;
            }

            /**
             * <p>The error message returned when the execution fails.</p>
             * 
             * <strong>example:</strong>
             * <p>UnknownError</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>The number of records returned in the result.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder rowCount(Long rowCount) {
                this.rowCount = rowCount;
                return this;
            }

            /**
             * <p>The data rows in the result returned when a query script is executed.</p>
             */
            public Builder rows(java.util.List<java.util.Map<String, ?>> rows) {
                this.rows = rows;
                return this;
            }

            /**
             * <p>Indicates whether the individual script execution was successful.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder success(Boolean success) {
                this.success = success;
                return this;
            }

            public Results build() {
                return new Results(this);
            } 

        } 

    }
}
