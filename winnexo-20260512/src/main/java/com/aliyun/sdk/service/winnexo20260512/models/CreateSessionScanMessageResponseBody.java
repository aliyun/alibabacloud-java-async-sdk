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
 * {@link CreateSessionScanMessageResponseBody} extends {@link TeaModel}
 *
 * <p>CreateSessionScanMessageResponseBody</p>
 */
public class CreateSessionScanMessageResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("assistantMessageId")
    private String assistantMessageId;

    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("generationId")
    private String generationId;

    @com.aliyun.core.annotation.NameInMap("generationStatus")
    private String generationStatus;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("phase")
    private String phase;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("submitStatus")
    private String submitStatus;

    @com.aliyun.core.annotation.NameInMap("taskKey")
    private String taskKey;

    private CreateSessionScanMessageResponseBody(Builder builder) {
        this.assistantMessageId = builder.assistantMessageId;
        this.code = builder.code;
        this.generationId = builder.generationId;
        this.generationStatus = builder.generationStatus;
        this.message = builder.message;
        this.phase = builder.phase;
        this.requestId = builder.requestId;
        this.submitStatus = builder.submitStatus;
        this.taskKey = builder.taskKey;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSessionScanMessageResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return assistantMessageId
     */
    public String getAssistantMessageId() {
        return this.assistantMessageId;
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return generationId
     */
    public String getGenerationId() {
        return this.generationId;
    }

    /**
     * @return generationStatus
     */
    public String getGenerationStatus() {
        return this.generationStatus;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return phase
     */
    public String getPhase() {
        return this.phase;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return submitStatus
     */
    public String getSubmitStatus() {
        return this.submitStatus;
    }

    /**
     * @return taskKey
     */
    public String getTaskKey() {
        return this.taskKey;
    }

    public static final class Builder {
        private String assistantMessageId; 
        private String code; 
        private String generationId; 
        private String generationStatus; 
        private String message; 
        private String phase; 
        private String requestId; 
        private String submitStatus; 
        private String taskKey; 

        private Builder() {
        } 

        private Builder(CreateSessionScanMessageResponseBody model) {
            this.assistantMessageId = model.assistantMessageId;
            this.code = model.code;
            this.generationId = model.generationId;
            this.generationStatus = model.generationStatus;
            this.message = model.message;
            this.phase = model.phase;
            this.requestId = model.requestId;
            this.submitStatus = model.submitStatus;
            this.taskKey = model.taskKey;
        } 

        /**
         * <p>The message ID of the assistant response for the current turn.</p>
         * 
         * <strong>example:</strong>
         * <p>msg-22</p>
         */
        public Builder assistantMessageId(String assistantMessageId) {
            this.assistantMessageId = assistantMessageId;
            return this;
        }

        /**
         * <p>The business status code. A value of 200 indicates success. A backend error code (ERR.* or InvalidParameter.*) indicates failure.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The turn ID of the custom analysis, which is used to locate the response within the same execution.</p>
         * 
         * <strong>example:</strong>
         * <p>gen-01</p>
         */
        public Builder generationId(String generationId) {
            this.generationId = generationId;
            return this;
        }

        /**
         * <p>The generation status. Valid values: QUEUED: Queued. RUNNING: Generating. SUCCESS: Successful. FAILED: Failed. CANCELLED: Canceled.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder generationStatus(String generationStatus) {
            this.generationStatus = generationStatus;
            return this;
        }

        /**
         * <p>The error description. This parameter is empty if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The processing phase of the generation for the current turn.</p>
         * 
         * <strong>example:</strong>
         * <p>PREPARING</p>
         */
        public Builder phase(String phase) {
            this.phase = phase;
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
         * <p>The acceptance status of the generation request. Valid values: PENDING: Pending. ACCEPTED: Accepted.</p>
         * 
         * <strong>example:</strong>
         * <p>ACCEPTED</p>
         */
        public Builder submitStatus(String submitStatus) {
            this.submitStatus = submitStatus;
            return this;
        }

        /**
         * <p>The execution ID of a scan, which is returned by the run operation or the execution record list.</p>
         * 
         * <strong>example:</strong>
         * <p>SCAN-20261214-0123456789ab</p>
         */
        public Builder taskKey(String taskKey) {
            this.taskKey = taskKey;
            return this;
        }

        public CreateSessionScanMessageResponseBody build() {
            return new CreateSessionScanMessageResponseBody(this);
        } 

    } 

}
