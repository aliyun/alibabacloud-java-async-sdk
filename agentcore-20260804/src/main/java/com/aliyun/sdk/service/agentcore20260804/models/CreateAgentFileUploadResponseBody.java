// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentcore20260804.models;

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
 * {@link CreateAgentFileUploadResponseBody} extends {@link TeaModel}
 *
 * <p>CreateAgentFileUploadResponseBody</p>
 */
public class CreateAgentFileUploadResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("httpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("success")
    private Boolean success;

    private CreateAgentFileUploadResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateAgentFileUploadResponseBody create() {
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
     * @return data
     */
    public Data getData() {
        return this.data;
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
        private String code; 
        private Data data; 
        private Integer httpStatusCode; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(CreateAgentFileUploadResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The business result code.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The business result of the agent file upload request.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code returned by the operation.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The result message of the call.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which can be used to locate the call record.</p>
         * 
         * <strong>example:</strong>
         * <p>req-example</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the call is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public CreateAgentFileUploadResponseBody build() {
            return new CreateAgentFileUploadResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CreateAgentFileUploadResponseBody} extends {@link TeaModel}
     *
     * <p>CreateAgentFileUploadResponseBody</p>
     */
    public static class Staging extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("channel")
        private String channel;

        @com.aliyun.core.annotation.NameInMap("expiresAt")
        private String expiresAt;

        @com.aliyun.core.annotation.NameInMap("headers")
        private java.util.Map<String, String> headers;

        @com.aliyun.core.annotation.NameInMap("maxSize")
        private Long maxSize;

        @com.aliyun.core.annotation.NameInMap("receipt")
        private String receipt;

        @com.aliyun.core.annotation.NameInMap("uploadMethod")
        private String uploadMethod;

        @com.aliyun.core.annotation.NameInMap("uploadUrl")
        private String uploadUrl;

        private Staging(Builder builder) {
            this.channel = builder.channel;
            this.expiresAt = builder.expiresAt;
            this.headers = builder.headers;
            this.maxSize = builder.maxSize;
            this.receipt = builder.receipt;
            this.uploadMethod = builder.uploadMethod;
            this.uploadUrl = builder.uploadUrl;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Staging create() {
            return builder().build();
        }

        /**
         * @return channel
         */
        public String getChannel() {
            return this.channel;
        }

        /**
         * @return expiresAt
         */
        public String getExpiresAt() {
            return this.expiresAt;
        }

        /**
         * @return headers
         */
        public java.util.Map<String, String> getHeaders() {
            return this.headers;
        }

        /**
         * @return maxSize
         */
        public Long getMaxSize() {
            return this.maxSize;
        }

        /**
         * @return receipt
         */
        public String getReceipt() {
            return this.receipt;
        }

        /**
         * @return uploadMethod
         */
        public String getUploadMethod() {
            return this.uploadMethod;
        }

        /**
         * @return uploadUrl
         */
        public String getUploadUrl() {
            return this.uploadUrl;
        }

        public static final class Builder {
            private String channel; 
            private String expiresAt; 
            private java.util.Map<String, String> headers; 
            private Long maxSize; 
            private String receipt; 
            private String uploadMethod; 
            private String uploadUrl; 

            private Builder() {
            } 

            private Builder(Staging model) {
                this.channel = model.channel;
                this.expiresAt = model.expiresAt;
                this.headers = model.headers;
                this.maxSize = model.maxSize;
                this.receipt = model.receipt;
                this.uploadMethod = model.uploadMethod;
                this.uploadUrl = model.uploadUrl;
            } 

            /**
             * <p>The channel identifier used for staging upload.</p>
             * 
             * <strong>example:</strong>
             * <p>OSS_STAGING</p>
             */
            public Builder channel(String channel) {
                this.channel = channel;
                return this;
            }

            /**
             * <p>The expiration time of the session or temporary address, in RFC 3339 format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-30T02:30:00Z</p>
             */
            public Builder expiresAt(String expiresAt) {
                this.expiresAt = expiresAt;
                return this;
            }

            /**
             * <p>The request header key-value pairs that must be carried as-is during direct upload.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;Content-Type&quot;:&quot;application/octet-stream&quot;}</p>
             */
            public Builder headers(java.util.Map<String, String> headers) {
                this.headers = headers;
                return this;
            }

            /**
             * <p>The maximum number of bytes allowed for this staging upload.</p>
             * 
             * <strong>example:</strong>
             * <p>256</p>
             */
            public Builder maxSize(Long maxSize) {
                this.maxSize = maxSize;
                return this;
            }

            /**
             * <p>The staging credential for the current upload session. Pass it back as-is when submitting for publication after the file is directly uploaded.</p>
             * 
             * <strong>example:</strong>
             * <p>ref-u1</p>
             */
            public Builder receipt(String receipt) {
                this.receipt = receipt;
                return this;
            }

            /**
             * <p>The HTTP method used for direct upload, subject to the return value of this session.</p>
             * 
             * <strong>example:</strong>
             * <p>PUT</p>
             */
            public Builder uploadMethod(String uploadMethod) {
                this.uploadMethod = uploadMethod;
                return this;
            }

            /**
             * <p>The short-term upload URL for the current file, which must be used before expiration.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://upload.example.invalid/staging/f1">https://upload.example.invalid/staging/f1</a></p>
             */
            public Builder uploadUrl(String uploadUrl) {
                this.uploadUrl = uploadUrl;
                return this;
            }

            public Staging build() {
                return new Staging(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateAgentFileUploadResponseBody} extends {@link TeaModel}
     *
     * <p>CreateAgentFileUploadResponseBody</p>
     */
    public static class Files extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("clientFileId")
        private String clientFileId;

        @com.aliyun.core.annotation.NameInMap("expiresAt")
        private String expiresAt;

        @com.aliyun.core.annotation.NameInMap("staging")
        private Staging staging;

        @com.aliyun.core.annotation.NameInMap("state")
        private String state;

        @com.aliyun.core.annotation.NameInMap("taskId")
        private String taskId;

        @com.aliyun.core.annotation.NameInMap("uploadId")
        private String uploadId;

        private Files(Builder builder) {
            this.clientFileId = builder.clientFileId;
            this.expiresAt = builder.expiresAt;
            this.staging = builder.staging;
            this.state = builder.state;
            this.taskId = builder.taskId;
            this.uploadId = builder.uploadId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Files create() {
            return builder().build();
        }

        /**
         * @return clientFileId
         */
        public String getClientFileId() {
            return this.clientFileId;
        }

        /**
         * @return expiresAt
         */
        public String getExpiresAt() {
            return this.expiresAt;
        }

        /**
         * @return staging
         */
        public Staging getStaging() {
            return this.staging;
        }

        /**
         * @return state
         */
        public String getState() {
            return this.state;
        }

        /**
         * @return taskId
         */
        public String getTaskId() {
            return this.taskId;
        }

        /**
         * @return uploadId
         */
        public String getUploadId() {
            return this.uploadId;
        }

        public static final class Builder {
            private String clientFileId; 
            private String expiresAt; 
            private Staging staging; 
            private String state; 
            private String taskId; 
            private String uploadId; 

            private Builder() {
            } 

            private Builder(Files model) {
                this.clientFileId = model.clientFileId;
                this.expiresAt = model.expiresAt;
                this.staging = model.staging;
                this.state = model.state;
                this.taskId = model.taskId;
                this.uploadId = model.uploadId;
            } 

            /**
             * <p>The unique identifier assigned to the file by the caller in this batch upload, used to match the returned upload session.</p>
             * 
             * <strong>example:</strong>
             * <p>f1</p>
             */
            public Builder clientFileId(String clientFileId) {
                this.clientFileId = clientFileId;
                return this;
            }

            /**
             * <p>The expiration time of the session or temporary address, in RFC 3339 format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-30T02:30:00Z</p>
             */
            public Builder expiresAt(String expiresAt) {
                this.expiresAt = expiresAt;
                return this;
            }

            /**
             * <p>The temporary direct upload information for the current file, including the address, request method, request headers, and commit credentials.</p>
             */
            public Builder staging(Staging staging) {
                this.staging = staging;
                return this;
            }

            /**
             * <p>The state of the current file upload session.</p>
             * 
             * <strong>example:</strong>
             * <p>STAGING</p>
             */
            public Builder state(String state) {
                this.state = state;
                return this;
            }

            /**
             * <p>The asynchronous task ID. Call GetAgentFileTask in the same file space to query the progress and result.</p>
             * 
             * <strong>example:</strong>
             * <p>tu1</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            /**
             * <p>The upload session ID of a single file, which is used to submit, publish, or stop the upload.</p>
             * 
             * <strong>example:</strong>
             * <p>u1</p>
             */
            public Builder uploadId(String uploadId) {
                this.uploadId = uploadId;
                return this;
            }

            public Files build() {
                return new Files(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateAgentFileUploadResponseBody} extends {@link TeaModel}
     *
     * <p>CreateAgentFileUploadResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("files")
        private java.util.List<Files> files;

        private Data(Builder builder) {
            this.files = builder.files;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return files
         */
        public java.util.List<Files> getFiles() {
            return this.files;
        }

        public static final class Builder {
            private java.util.List<Files> files; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.files = model.files;
            } 

            /**
             * <p>The upload sessions returned for each file, corresponding to the clientFileId in the request.</p>
             */
            public Builder files(java.util.List<Files> files) {
                this.files = files;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
