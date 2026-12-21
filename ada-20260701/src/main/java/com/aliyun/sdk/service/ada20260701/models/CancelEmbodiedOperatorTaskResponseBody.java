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
 * {@link CancelEmbodiedOperatorTaskResponseBody} extends {@link TeaModel}
 *
 * <p>CancelEmbodiedOperatorTaskResponseBody</p>
 */
public class CancelEmbodiedOperatorTaskResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CancelRequested")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean cancelRequested;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("State")
    @com.aliyun.core.annotation.Validation(required = true)
    private String state;

    @com.aliyun.core.annotation.NameInMap("Success")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TaskId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String taskId;

    private CancelEmbodiedOperatorTaskResponseBody(Builder builder) {
        this.cancelRequested = builder.cancelRequested;
        this.requestId = builder.requestId;
        this.state = builder.state;
        this.success = builder.success;
        this.taskId = builder.taskId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CancelEmbodiedOperatorTaskResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return cancelRequested
     */
    public Boolean getCancelRequested() {
        return this.cancelRequested;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return state
     */
    public String getState() {
        return this.state;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
    }

    public static final class Builder {
        private Boolean cancelRequested; 
        private String requestId; 
        private String state; 
        private Boolean success; 
        private String taskId; 

        private Builder() {
        } 

        private Builder(CancelEmbodiedOperatorTaskResponseBody model) {
            this.cancelRequested = model.cancelRequested;
            this.requestId = model.requestId;
            this.state = model.state;
            this.success = model.success;
            this.taskId = model.taskId;
        } 

        /**
         * <p>Indicates whether the cancellation request is accepted. A value of <code>true</code> does not mean that the remote execution has stopped.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder cancelRequested(Boolean cancelRequested) {
            this.cancelRequested = cancelRequested;
            return this;
        }

        /**
         * <p>The request ID, used for Tracing Analysis and troubleshooting.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The current execution status of the task. Valid values: <code>accepted</code>, <code>submitting</code>, <code>queued</code>, <code>running</code>, <code>cancelling</code>, <code>succeeded</code>, <code>failed</code>, <code>cancelled</code>, and <code>unknown</code>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cancelling</p>
         */
        public Builder state(String state) {
            this.state = state;
            return this;
        }

        /**
         * <p>Indicates whether the operation is successful. A successful response returns <code>true</code>, which only indicates that the cancellation request is accepted. If the operation fails, an error response is returned.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The unique identifier of the task. The format is <code>opt_</code> followed by 32 lowercase hexadecimal characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>opt_0123456789abcdef0123456789abcdef</p>
         */
        public Builder taskId(String taskId) {
            this.taskId = taskId;
            return this;
        }

        public CancelEmbodiedOperatorTaskResponseBody build() {
            return new CancelEmbodiedOperatorTaskResponseBody(this);
        } 

    } 

}
