// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ada20260701.models;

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
 * {@link GetDashboardExecutionResponseBody} extends {@link TeaModel}
 *
 * <p>GetDashboardExecutionResponseBody</p>
 */
public class GetDashboardExecutionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AutoPinStatus")
    private String autoPinStatus;

    @com.aliyun.core.annotation.NameInMap("DeadlineAt")
    private Long deadlineAt;

    @com.aliyun.core.annotation.NameInMap("Error")
    private Error error;

    @com.aliyun.core.annotation.NameInMap("ExecutionId")
    private String executionId;

    @com.aliyun.core.annotation.NameInMap("FinishedAt")
    private Long finishedAt;

    @com.aliyun.core.annotation.NameInMap("GmtCreate")
    private Long gmtCreate;

    @com.aliyun.core.annotation.NameInMap("QueryId")
    private String queryId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("Version")
    private String version;

    private GetDashboardExecutionResponseBody(Builder builder) {
        this.autoPinStatus = builder.autoPinStatus;
        this.deadlineAt = builder.deadlineAt;
        this.error = builder.error;
        this.executionId = builder.executionId;
        this.finishedAt = builder.finishedAt;
        this.gmtCreate = builder.gmtCreate;
        this.queryId = builder.queryId;
        this.requestId = builder.requestId;
        this.status = builder.status;
        this.version = builder.version;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetDashboardExecutionResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return autoPinStatus
     */
    public String getAutoPinStatus() {
        return this.autoPinStatus;
    }

    /**
     * @return deadlineAt
     */
    public Long getDeadlineAt() {
        return this.deadlineAt;
    }

    /**
     * @return error
     */
    public Error getError() {
        return this.error;
    }

    /**
     * @return executionId
     */
    public String getExecutionId() {
        return this.executionId;
    }

    /**
     * @return finishedAt
     */
    public Long getFinishedAt() {
        return this.finishedAt;
    }

    /**
     * @return gmtCreate
     */
    public Long getGmtCreate() {
        return this.gmtCreate;
    }

    /**
     * @return queryId
     */
    public String getQueryId() {
        return this.queryId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return version
     */
    public String getVersion() {
        return this.version;
    }

    public static final class Builder {
        private String autoPinStatus; 
        private Long deadlineAt; 
        private Error error; 
        private String executionId; 
        private Long finishedAt; 
        private Long gmtCreate; 
        private String queryId; 
        private String requestId; 
        private String status; 
        private String version; 

        private Builder() {
        } 

        private Builder(GetDashboardExecutionResponseBody model) {
            this.autoPinStatus = model.autoPinStatus;
            this.deadlineAt = model.deadlineAt;
            this.error = model.error;
            this.executionId = model.executionId;
            this.finishedAt = model.finishedAt;
            this.gmtCreate = model.gmtCreate;
            this.queryId = model.queryId;
            this.requestId = model.requestId;
            this.status = model.status;
            this.version = model.version;
        } 

        /**
         * <p>This parameter is returned only when the execution is submitted with <code>AutoPin=true</code> (strictly read-only computation). Valid values: <code>PENDING</code>, <code>PINNED</code>, <code>SUPERSEDED</code>, and <code>FAILED</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>PINNED</p>
         */
        public Builder autoPinStatus(String autoPinStatus) {
            this.autoPinStatus = autoPinStatus;
            return this;
        }

        /**
         * <p>The latest time by which the execution must be completed. The value is a UNIX timestamp in milliseconds. If the execution is not completed within this time limit, the status is <code>EXPIRED</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>1795140540000</p>
         */
        public Builder deadlineAt(Long deadlineAt) {
            this.deadlineAt = deadlineAt;
            return this;
        }

        /**
         * <p>The error details when the execution fails, is canceled, or times out. This parameter is empty or not returned if no error occurs.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Code&quot;:&quot;EXECUTION_EXPIRED&quot;,&quot;Message&quot;:&quot;Dashboard Result execution deadline exceeded; run again to create a new Result&quot;,&quot;Retryable&quot;:false}</p>
         */
        public Builder error(Error error) {
            this.error = error;
            return this;
        }

        /**
         * <p>The unique identifier of the query execution.</p>
         * 
         * <strong>example:</strong>
         * <p>dqe_exampleOpaqueExecutionToken01</p>
         */
        public Builder executionId(String executionId) {
            this.executionId = executionId;
            return this;
        }

        /**
         * <p>The time when the execution reaches a terminal state. The value is a UNIX timestamp in milliseconds. This parameter is empty or not returned if the execution is not completed.</p>
         * 
         * <strong>example:</strong>
         * <p>1795140270000</p>
         */
        public Builder finishedAt(Long finishedAt) {
            this.finishedAt = finishedAt;
            return this;
        }

        /**
         * <p>The time when the execution record was created. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1795140240000</p>
         */
        public Builder gmtCreate(Long gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }

        /**
         * <p>The ID of the logical query that corresponds to the execution.</p>
         * 
         * <strong>example:</strong>
         * <p>q_revenue_daily</p>
         */
        public Builder queryId(String queryId) {
            this.queryId = queryId;
            return this;
        }

        /**
         * <p>The unique identity of the request. It is used for Tracing Analysis and troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The current execution status. Valid values: <code>QUEUED</code>, <code>RUNNING</code>, <code>SUCCEEDED</code>, <code>FAILED</code>, <code>CANCELLED</code>, and <code>EXPIRED</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCEEDED</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The dashboard version number specified when the execution was submitted.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder version(String version) {
            this.version = version;
            return this;
        }

        public GetDashboardExecutionResponseBody build() {
            return new GetDashboardExecutionResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetDashboardExecutionResponseBody} extends {@link TeaModel}
     *
     * <p>GetDashboardExecutionResponseBody</p>
     */
    public static class Error extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("Message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("Retryable")
        private Boolean retryable;

        @com.aliyun.core.annotation.NameInMap("UpstreamCode")
        private String upstreamCode;

        private Error(Builder builder) {
            this.code = builder.code;
            this.message = builder.message;
            this.retryable = builder.retryable;
            this.upstreamCode = builder.upstreamCode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Error create() {
            return builder().build();
        }

        /**
         * @return code
         */
        public String getCode() {
            return this.code;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return retryable
         */
        public Boolean getRetryable() {
            return this.retryable;
        }

        /**
         * @return upstreamCode
         */
        public String getUpstreamCode() {
            return this.upstreamCode;
        }

        public static final class Builder {
            private String code; 
            private String message; 
            private Boolean retryable; 
            private String upstreamCode; 

            private Builder() {
            } 

            private Builder(Error model) {
                this.code = model.code;
                this.message = model.message;
                this.retryable = model.retryable;
                this.upstreamCode = model.upstreamCode;
            } 

            /**
             * <p>The normalized diagnostic error code for the query execution failure. Valid values: <code>EXECUTION_EXPIRED</code>, <code>EXECUTION_CANCELLED</code>, <code>CONNECTOR_THROTTLED</code>, <code>CONNECTOR_TIMEOUT</code>, <code>CONNECTOR_ERROR</code>, <code>RESULT_SCHEMA_MISMATCH</code>, <code>RESULT_BUDGET_EXCEEDED</code>, and <code>EXECUTION_FAILED</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>EXECUTION_EXPIRED</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The human-readable description of the failure cause.</p>
             * 
             * <strong>example:</strong>
             * <p>Dashboard Result execution deadline exceeded; run again to create a new Result</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>Indicates whether the error is a retryable fault. A value of <code>true</code> indicates that the error is retryable. A value of <code>false</code> indicates that you must modify the query or configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder retryable(Boolean retryable) {
                this.retryable = retryable;
                return this;
            }

            /**
             * <p>The raw error code from the upstream service.</p>
             * 
             * <strong>example:</strong>
             * <p>CONNECTOR_QUERY_TIMEOUT</p>
             */
            public Builder upstreamCode(String upstreamCode) {
                this.upstreamCode = upstreamCode;
                return this;
            }

            public Error build() {
                return new Error(this);
            } 

        } 

    }
}
