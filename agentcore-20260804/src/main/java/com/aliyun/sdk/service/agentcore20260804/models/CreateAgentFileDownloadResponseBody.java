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
 * {@link CreateAgentFileDownloadResponseBody} extends {@link TeaModel}
 *
 * <p>CreateAgentFileDownloadResponseBody</p>
 */
public class CreateAgentFileDownloadResponseBody extends TeaModel {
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

    private CreateAgentFileDownloadResponseBody(Builder builder) {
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

    public static CreateAgentFileDownloadResponseBody create() {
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

        private Builder(CreateAgentFileDownloadResponseBody model) {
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
         * <p>The business result of the agent file download request.</p>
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
         * <p>The result description of the call.</p>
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
         * <p>Indicates whether the call was successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public CreateAgentFileDownloadResponseBody build() {
            return new CreateAgentFileDownloadResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CreateAgentFileDownloadResponseBody} extends {@link TeaModel}
     *
     * <p>CreateAgentFileDownloadResponseBody</p>
     */
    public static class Download extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("expiresAt")
        private String expiresAt;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("sizeBytes")
        private Long sizeBytes;

        @com.aliyun.core.annotation.NameInMap("url")
        private String url;

        private Download(Builder builder) {
            this.expiresAt = builder.expiresAt;
            this.name = builder.name;
            this.sizeBytes = builder.sizeBytes;
            this.url = builder.url;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Download create() {
            return builder().build();
        }

        /**
         * @return expiresAt
         */
        public String getExpiresAt() {
            return this.expiresAt;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return sizeBytes
         */
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        public static final class Builder {
            private String expiresAt; 
            private String name; 
            private Long sizeBytes; 
            private String url; 

            private Builder() {
            } 

            private Builder(Download model) {
                this.expiresAt = model.expiresAt;
                this.name = model.name;
                this.sizeBytes = model.sizeBytes;
                this.url = model.url;
            } 

            /**
             * <p>The expiration time of the session or temporary URL, in RFC 3339 format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-30T02:30:00Z</p>
             */
            public Builder expiresAt(String expiresAt) {
                this.expiresAt = expiresAt;
                return this;
            }

            /**
             * <p>The recommended file name for the download.</p>
             * 
             * <strong>example:</strong>
             * <p>notes.txt</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The size of the file, in bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>256</p>
             */
            public Builder sizeBytes(Long sizeBytes) {
                this.sizeBytes = sizeBytes;
                return this;
            }

            /**
             * <p>The short-term download URL of the file or archive.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://files.example.invalid/d/f1">https://files.example.invalid/d/f1</a></p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            public Download build() {
                return new Download(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateAgentFileDownloadResponseBody} extends {@link TeaModel}
     *
     * <p>CreateAgentFileDownloadResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("download")
        private Download download;

        @com.aliyun.core.annotation.NameInMap("mode")
        private String mode;

        @com.aliyun.core.annotation.NameInMap("taskId")
        private String taskId;

        private Data(Builder builder) {
            this.download = builder.download;
            this.mode = builder.mode;
            this.taskId = builder.taskId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return download
         */
        public Download getDownload() {
            return this.download;
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        /**
         * @return taskId
         */
        public String getTaskId() {
            return this.taskId;
        }

        public static final class Builder {
            private Download download; 
            private String mode; 
            private String taskId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.download = model.download;
                this.mode = model.mode;
                this.taskId = model.taskId;
            } 

            /**
             * <p>The information about the downloadable file or archive, including the temporary URL, file name, size, and expiration time.</p>
             */
            public Builder download(Download download) {
                this.download = download;
                return this;
            }

            /**
             * <p>The download mode. DIRECT indicates that the download URL is returned directly for a single file. TASK indicates that an archive task is returned for packaged downloads.</p>
             * 
             * <strong>example:</strong>
             * <p>DIRECT</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>The ID of the asynchronous task. You can call the GetAgentFileTask operation in the same file space to query the progress and result.</p>
             * 
             * <strong>example:</strong>
             * <p>ta1</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
