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
 * {@link AsyncSqlResponseData} extends {@link TeaModel}
 *
 * <p>AsyncSqlResponseData</p>
 */
public class AsyncSqlResponseData extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AsyncSqlMetaPB")
    private AsyncSqlMetaPB asyncSqlMetaPB;

    @com.aliyun.core.annotation.NameInMap("error_code")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("error_message")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("id")
    @com.aliyun.core.annotation.Validation(required = true)
    private String id;

    @com.aliyun.core.annotation.NameInMap("rows")
    private java.util.List<java.util.List<String>> rows;

    @com.aliyun.core.annotation.NameInMap("state")
    @com.aliyun.core.annotation.Validation(required = true)
    private String state;

    private AsyncSqlResponseData(Builder builder) {
        this.asyncSqlMetaPB = builder.asyncSqlMetaPB;
        this.errorCode = builder.errorCode;
        this.errorMessage = builder.errorMessage;
        this.id = builder.id;
        this.rows = builder.rows;
        this.state = builder.state;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AsyncSqlResponseData create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return asyncSqlMetaPB
     */
    public AsyncSqlMetaPB getAsyncSqlMetaPB() {
        return this.asyncSqlMetaPB;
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
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return rows
     */
    public java.util.List<java.util.List<String>> getRows() {
        return this.rows;
    }

    /**
     * @return state
     */
    public String getState() {
        return this.state;
    }

    public static final class Builder {
        private AsyncSqlMetaPB asyncSqlMetaPB; 
        private String errorCode; 
        private String errorMessage; 
        private String id; 
        private java.util.List<java.util.List<String>> rows; 
        private String state; 

        private Builder() {
        } 

        private Builder(AsyncSqlResponseData model) {
            this.asyncSqlMetaPB = model.asyncSqlMetaPB;
            this.errorCode = model.errorCode;
            this.errorMessage = model.errorMessage;
            this.id = model.id;
            this.rows = model.rows;
            this.state = model.state;
        } 

        /**
         * <p>The metadata of the SQL query.</p>
         */
        public Builder asyncSqlMetaPB(AsyncSqlMetaPB asyncSqlMetaPB) {
            this.asyncSqlMetaPB = asyncSqlMetaPB;
            return this;
        }

        /**
         * <p>If the SQL query fails to execute, this parameter contains the specific error code.</p>
         * 
         * <strong>example:</strong>
         * <p>InvalidQuery</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>If the SQL query fails to execute, this parameter contains the specific error message.</p>
         * 
         * <strong>example:</strong>
         * <p>line 37:14: Column &quot;xyz&quot; cannot be resolved</p>
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /**
         * <p>The ID of the asynchronous SQL query.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>690C4F2A16FBD65C40000484_14</p>
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * <p>The SQL result. Each element in the array is also an array that corresponds to a specific row of the result.</p>
         */
        public Builder rows(java.util.List<java.util.List<String>> rows) {
            this.rows = rows;
            return this;
        }

        /**
         * <p>The current execution state of the asynchronous SQL query. Valid values are:</p>
         * <ul>
         * <li><p>RUNNING</p>
         * </li>
         * <li><p>FINISHED</p>
         * </li>
         * <li><p>FAILED</p>
         * </li>
         * <li><p>CANCELLED</p>
         * </li>
         * </ul>
         * <p>RUNNING is a temporary state that indicates the SQL query is still running. You can read the results only when the state is FINISHED. The error_code and error_message parameters are valid only when the state is FAILED.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>FINISHED</p>
         */
        public Builder state(String state) {
            this.state = state;
            return this;
        }

        public AsyncSqlResponseData build() {
            return new AsyncSqlResponseData(this);
        } 

    } 

    /**
     * 
     * {@link AsyncSqlResponseData} extends {@link TeaModel}
     *
     * <p>AsyncSqlResponseData</p>
     */
    public static class AsyncSqlMetaPB extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cpu_cores")
        private Integer cpuCores;

        @com.aliyun.core.annotation.NameInMap("cpu_sec")
        private Double cpuSec;

        @com.aliyun.core.annotation.NameInMap("elapsed_milli")
        private Long elapsedMilli;

        @com.aliyun.core.annotation.NameInMap("keys")
        private java.util.List<String> keys;

        @com.aliyun.core.annotation.NameInMap("processed_rows")
        private Long processedRows;

        @com.aliyun.core.annotation.NameInMap("progress")
        private String progress;

        @com.aliyun.core.annotation.NameInMap("result_rows")
        private Integer resultRows;

        private AsyncSqlMetaPB(Builder builder) {
            this.cpuCores = builder.cpuCores;
            this.cpuSec = builder.cpuSec;
            this.elapsedMilli = builder.elapsedMilli;
            this.keys = builder.keys;
            this.processedRows = builder.processedRows;
            this.progress = builder.progress;
            this.resultRows = builder.resultRows;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AsyncSqlMetaPB create() {
            return builder().build();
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
         * @return elapsedMilli
         */
        public Long getElapsedMilli() {
            return this.elapsedMilli;
        }

        /**
         * @return keys
         */
        public java.util.List<String> getKeys() {
            return this.keys;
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
         * @return resultRows
         */
        public Integer getResultRows() {
            return this.resultRows;
        }

        public static final class Builder {
            private Integer cpuCores; 
            private Double cpuSec; 
            private Long elapsedMilli; 
            private java.util.List<String> keys; 
            private Long processedRows; 
            private String progress; 
            private Integer resultRows; 

            private Builder() {
            } 

            private Builder(AsyncSqlMetaPB model) {
                this.cpuCores = model.cpuCores;
                this.cpuSec = model.cpuSec;
                this.elapsedMilli = model.elapsedMilli;
                this.keys = model.keys;
                this.processedRows = model.processedRows;
                this.progress = model.progress;
                this.resultRows = model.resultRows;
            } 

            /**
             * <p>The number of CPU cores used.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder cpuCores(Integer cpuCores) {
                this.cpuCores = cpuCores;
                return this;
            }

            /**
             * <p>The total CPU time consumed in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>0.2</p>
             */
            public Builder cpuSec(Double cpuSec) {
                this.cpuSec = cpuSec;
                return this;
            }

            /**
             * <p>The SQL query running time in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>30000</p>
             */
            public Builder elapsedMilli(Long elapsedMilli) {
                this.elapsedMilli = elapsedMilli;
                return this;
            }

            /**
             * <p>The names of the columns in the SQL result. The keys correspond one-to-one with the fields in the SELECT statement.</p>
             */
            public Builder keys(java.util.List<String> keys) {
                this.keys = keys;
                return this;
            }

            /**
             * <p>The number of raw data rows processed.</p>
             * 
             * <strong>example:</strong>
             * <p>10000000</p>
             */
            public Builder processedRows(Long processedRows) {
                this.processedRows = processedRows;
                return this;
            }

            /**
             * <p>Indicates whether the SQL result is accurate. Valid values are:</p>
             * <ul>
             * <li><p>Complete: The result is accurate.</p>
             * </li>
             * <li><p>Incomplete: The result is not accurate.</p>
             * </li>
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
             * <p>The total number of rows in the result. When you read the results, the offset value must not exceed this value.</p>
             * 
             * <strong>example:</strong>
             * <p>12000</p>
             */
            public Builder resultRows(Integer resultRows) {
                this.resultRows = resultRows;
                return this;
            }

            public AsyncSqlMetaPB build() {
                return new AsyncSqlMetaPB(this);
            } 

        } 

    }
}
