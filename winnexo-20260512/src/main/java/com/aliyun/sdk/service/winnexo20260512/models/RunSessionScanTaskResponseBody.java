// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.winnexo20260512.models;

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
 * {@link RunSessionScanTaskResponseBody} extends {@link TeaModel}
 *
 * <p>RunSessionScanTaskResponseBody</p>
 */
public class RunSessionScanTaskResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("definitionId")
    private String definitionId;

    @com.aliyun.core.annotation.NameInMap("dispatchStatus")
    private String dispatchStatus;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("taskKey")
    private String taskKey;

    private RunSessionScanTaskResponseBody(Builder builder) {
        this.code = builder.code;
        this.definitionId = builder.definitionId;
        this.dispatchStatus = builder.dispatchStatus;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.status = builder.status;
        this.taskKey = builder.taskKey;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RunSessionScanTaskResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return definitionId
     */
    public String getDefinitionId() {
        return this.definitionId;
    }

    /**
     * @return dispatchStatus
     */
    public String getDispatchStatus() {
        return this.dispatchStatus;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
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
     * @return taskKey
     */
    public String getTaskKey() {
        return this.taskKey;
    }

    public static final class Builder {
        private String code; 
        private String definitionId; 
        private String dispatchStatus; 
        private String message; 
        private String requestId; 
        private String status; 
        private String taskKey; 

        private Builder() {
        } 

        private Builder(RunSessionScanTaskResponseBody model) {
            this.code = model.code;
            this.definitionId = model.definitionId;
            this.dispatchStatus = model.dispatchStatus;
            this.message = model.message;
            this.requestId = model.requestId;
            this.status = model.status;
            this.taskKey = model.taskKey;
        } 

        /**
         * <p>The business status code. A value of 200 indicates success. A backend error code, such as ERR.* or InvalidParameter.*, indicates failure.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The task definition ID, which is returned by the create or list task operation. The value must be a positive integer in string format.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        public Builder definitionId(String definitionId) {
            this.definitionId = definitionId;
            return this;
        }

        /**
         * <p>The scheduling and delivery status. The status changes asynchronously after the request is accepted.</p>
         * 
         * <strong>example:</strong>
         * <p>SUBMITTED</p>
         */
        public Builder dispatchStatus(String dispatchStatus) {
            this.dispatchStatus = dispatchStatus;
            return this;
        }

        /**
         * <p>The error description. This field is empty if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request tracking ID.</p>
         * 
         * <strong>example:</strong>
         * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The scan status. Valid values:</p>
         * <ul>
         * <li>QUEUED: Queued.</li>
         * <li>RUNNING: Running.</li>
         * <li>SUCCESS: Successful.</li>
         * <li>FAILED: Failed.</li>
         * <li>CANCELLED: Canceled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The execution ID of the scan, which is returned by the run operation or the execution record list.</p>
         * 
         * <strong>example:</strong>
         * <p>SCAN-20261214-0123456789ab</p>
         */
        public Builder taskKey(String taskKey) {
            this.taskKey = taskKey;
            return this;
        }

        public RunSessionScanTaskResponseBody build() {
            return new RunSessionScanTaskResponseBody(this);
        } 

    } 

}
