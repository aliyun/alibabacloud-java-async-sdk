// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aideepsign20260511.models;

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
 * {@link GetWatermarkSignTaskResultResponseBody} extends {@link TeaModel}
 *
 * <p>GetWatermarkSignTaskResultResponseBody</p>
 */
public class GetWatermarkSignTaskResultResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("ErrorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("ErrorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("ObjectKey")
    private String objectKey;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SignedFileUrl")
    private String signedFileUrl;

    @com.aliyun.core.annotation.NameInMap("Stage")
    private String stage;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TaskId")
    private String taskId;

    private GetWatermarkSignTaskResultResponseBody(Builder builder) {
        this.code = builder.code;
        this.errorCode = builder.errorCode;
        this.errorMessage = builder.errorMessage;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.objectKey = builder.objectKey;
        this.requestId = builder.requestId;
        this.signedFileUrl = builder.signedFileUrl;
        this.stage = builder.stage;
        this.status = builder.status;
        this.success = builder.success;
        this.taskId = builder.taskId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetWatermarkSignTaskResultResponseBody create() {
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
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return objectKey
     */
    public String getObjectKey() {
        return this.objectKey;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return signedFileUrl
     */
    public String getSignedFileUrl() {
        return this.signedFileUrl;
    }

    /**
     * @return stage
     */
    public String getStage() {
        return this.stage;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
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
        private String code; 
        private String errorCode; 
        private String errorMessage; 
        private Integer httpStatusCode; 
        private String message; 
        private String objectKey; 
        private String requestId; 
        private String signedFileUrl; 
        private String stage; 
        private String status; 
        private Boolean success; 
        private String taskId; 

        private Builder() {
        } 

        private Builder(GetWatermarkSignTaskResultResponseBody model) {
            this.code = model.code;
            this.errorCode = model.errorCode;
            this.errorMessage = model.errorMessage;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.objectKey = model.objectKey;
            this.requestId = model.requestId;
            this.signedFileUrl = model.signedFileUrl;
            this.stage = model.stage;
            this.status = model.status;
            this.success = model.success;
            this.taskId = model.taskId;
        } 

        /**
         * <p>The <strong>business error code</strong>. <code>&quot;OK&quot;</code> is returned when the request succeeds.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The error code of the task. This parameter is returned when Status is FAILED.</p>
         * 
         * <strong>example:</strong>
         * <p>C2PA_CERTIFICATE_SERVICE_UNAVAILABLE</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message of the task. This parameter is returned under the same conditions as ErrorCode.</p>
         * 
         * <strong>example:</strong>
         * <p>the certificate service is temporarily unavailable</p>
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /**
         * <p>The HTTP status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The error message returned when the task fails.</p>
         * 
         * <strong>example:</strong>
         * <p>mediaFakeCheck error: code=4010 message=async poll timeout after 30 retries, uuid:D9390706E5EC263C09825D414601BDE7_33.63.90.51_1784254068.723000_937</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The destination object key returned when the signing result is written to the user&quot;s bucket. This parameter is returned only when the task succeeds.</p>
         * 
         * <strong>example:</strong>
         * <p>ai-deepsign-signed/example_signed.png</p>
         */
        public Builder objectKey(String objectKey) {
            this.objectKey = objectKey;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>A1B2C3D4-E5F6-7890-ABCD-EF1234567890</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The temporary download URL of the signed file. This parameter is returned when the task succeeds in internal bucket mode.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example-bucket.oss-cn-hangzhou.aliyuncs.com/example_signed.png?Expires=1788000000&Signature=">https://example-bucket.oss-cn-hangzhou.aliyuncs.com/example_signed.png?Expires=1788000000&amp;Signature=</a>***</p>
         */
        public Builder signedFileUrl(String signedFileUrl) {
            this.signedFileUrl = signedFileUrl;
            return this;
        }

        /**
         * <p>The current processing stage. Valid values:</p>
         * <ul>
         * <li>WATERMARK: The invisible watermark embedding stage.</li>
         * <li>SIGNING: The C2PA signing stage.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SIGNING</p>
         */
        public Builder stage(String stage) {
            this.stage = stage;
            return this;
        }

        /**
         * <p>The status of the task. Valid values:</p>
         * <ul>
         * <li>PROCESSING: The task is being processed.</li>
         * <li>SUCCEEDED: The task succeeded. This is a terminal state.</li>
         * <li>FAILED: The task failed. This is a terminal state.</li>
         * <li>CANCELED: The task is canceled. This is a terminal state.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SUCCEEDED</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>Indicates whether the request succeeded.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The ID of the combined task.</p>
         * 
         * <strong>example:</strong>
         * <p>f47ac10b-58cc-4372-a567-0e02b2c3d479</p>
         */
        public Builder taskId(String taskId) {
            this.taskId = taskId;
            return this;
        }

        public GetWatermarkSignTaskResultResponseBody build() {
            return new GetWatermarkSignTaskResultResponseBody(this);
        } 

    } 

}
