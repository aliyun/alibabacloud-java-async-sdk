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
 * {@link SubmitEmbodiedOperatorTaskResponseBody} extends {@link TeaModel}
 *
 * <p>SubmitEmbodiedOperatorTaskResponseBody</p>
 */
public class SubmitEmbodiedOperatorTaskResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CreatedAt")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long createdAt;

    @com.aliyun.core.annotation.NameInMap("OperatorId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String operatorId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("ResolvedVersion")
    @com.aliyun.core.annotation.Validation(required = true)
    private String resolvedVersion;

    @com.aliyun.core.annotation.NameInMap("State")
    @com.aliyun.core.annotation.Validation(required = true)
    private String state;

    @com.aliyun.core.annotation.NameInMap("Success")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TaskId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String taskId;

    private SubmitEmbodiedOperatorTaskResponseBody(Builder builder) {
        this.createdAt = builder.createdAt;
        this.operatorId = builder.operatorId;
        this.requestId = builder.requestId;
        this.resolvedVersion = builder.resolvedVersion;
        this.state = builder.state;
        this.success = builder.success;
        this.taskId = builder.taskId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitEmbodiedOperatorTaskResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return createdAt
     */
    public Long getCreatedAt() {
        return this.createdAt;
    }

    /**
     * @return operatorId
     */
    public String getOperatorId() {
        return this.operatorId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return resolvedVersion
     */
    public String getResolvedVersion() {
        return this.resolvedVersion;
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
        private Long createdAt; 
        private String operatorId; 
        private String requestId; 
        private String resolvedVersion; 
        private String state; 
        private Boolean success; 
        private String taskId; 

        private Builder() {
        } 

        private Builder(SubmitEmbodiedOperatorTaskResponseBody model) {
            this.createdAt = model.createdAt;
            this.operatorId = model.operatorId;
            this.requestId = model.requestId;
            this.resolvedVersion = model.resolvedVersion;
            this.state = model.state;
            this.success = model.success;
            this.taskId = model.taskId;
        } 

        /**
         * <p>The acceptance time of the task. The value is a UNIX timestamp in milliseconds.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1797590000000</p>
         */
        public Builder createdAt(Long createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <p>The unique identifier of the operator used by the task.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>embodied_precheck_mc</p>
         */
        public Builder operatorId(String operatorId) {
            this.operatorId = operatorId;
            return this;
        }

        /**
         * <p>The request ID, which is used for Tracing Analysis and troubleshooting.</p>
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
         * <p>The operator version fixed upon acceptance.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>v1.0.0</p>
         */
        public Builder resolvedVersion(String resolvedVersion) {
            this.resolvedVersion = resolvedVersion;
            return this;
        }

        /**
         * <p>The current execution status of the task. Valid values: <code>accepted</code>, <code>submitting</code>, <code>queued</code>, <code>running</code>, <code>cancelling</code>, <code>succeeded</code>, <code>failed</code>, <code>cancelled</code>, and <code>unknown</code>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>accepted</p>
         */
        public Builder state(String state) {
            this.state = state;
            return this;
        }

        /**
         * <p>Indicates whether the operation is successful. A success response returns <code>true</code>, which only indicates successful acceptance and does not mean that remote execution is complete. An error response is returned upon failure.</p>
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
         * <p>The unique identifier of the created task. The format is <code>opt_</code> followed by 32 lowercase hexadecimal characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>opt_0123456789abcdef0123456789abcdef</p>
         */
        public Builder taskId(String taskId) {
            this.taskId = taskId;
            return this;
        }

        public SubmitEmbodiedOperatorTaskResponseBody build() {
            return new SubmitEmbodiedOperatorTaskResponseBody(this);
        } 

    } 

}
