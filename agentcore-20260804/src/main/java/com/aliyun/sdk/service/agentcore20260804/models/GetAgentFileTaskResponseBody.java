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
 * {@link GetAgentFileTaskResponseBody} extends {@link TeaModel}
 *
 * <p>GetAgentFileTaskResponseBody</p>
 */
public class GetAgentFileTaskResponseBody extends TeaModel {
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

    private GetAgentFileTaskResponseBody(Builder builder) {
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

    public static GetAgentFileTaskResponseBody create() {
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

        private Builder(GetAgentFileTaskResponseBody model) {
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
         * <p>The business result of querying the agent file task.</p>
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
         * <p>Indicates whether the call was successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetAgentFileTaskResponseBody build() {
            return new GetAgentFileTaskResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetAgentFileTaskResponseBody} extends {@link TeaModel}
     *
     * <p>GetAgentFileTaskResponseBody</p>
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
             * <p>The recommended file name for downloading.</p>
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
     * {@link GetAgentFileTaskResponseBody} extends {@link TeaModel}
     *
     * <p>GetAgentFileTaskResponseBody</p>
     */
    public static class Results extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("failedPaths")
        private java.util.List<String> failedPaths;

        @com.aliyun.core.annotation.NameInMap("path")
        private String path;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        private Results(Builder builder) {
            this.code = builder.code;
            this.failedPaths = builder.failedPaths;
            this.path = builder.path;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Results create() {
            return builder().build();
        }

        /**
         * @return code
         */
        public String getCode() {
            return this.code;
        }

        /**
         * @return failedPaths
         */
        public java.util.List<String> getFailedPaths() {
            return this.failedPaths;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String code; 
            private java.util.List<String> failedPaths; 
            private String path; 
            private String status; 

            private Builder() {
            } 

            private Builder(Results model) {
                this.code = model.code;
                this.failedPaths = model.failedPaths;
                this.path = model.path;
                this.status = model.status;
            } 

            /**
             * <p>The business error code returned when the deletion of the item fails.</p>
             * 
             * <strong>example:</strong>
             * <p>ACCESS_DENIED</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The list of paths that failed to be deleted during recursive deletion.</p>
             */
            public Builder failedPaths(java.util.List<String> failedPaths) {
                this.failedPaths = failedPaths;
                return this;
            }

            /**
             * <p>The path of the item in the selected file space. Directory paths end with a forward slash (/).</p>
             * 
             * <strong>example:</strong>
             * <p>/data/notes.txt</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>The deletion result status of a single item.</p>
             * 
             * <strong>example:</strong>
             * <p>DELETED</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public Results build() {
                return new Results(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAgentFileTaskResponseBody} extends {@link TeaModel}
     *
     * <p>GetAgentFileTaskResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("download")
        private Download download;

        @com.aliyun.core.annotation.NameInMap("errorCode")
        private String errorCode;

        @com.aliyun.core.annotation.NameInMap("publishedBytes")
        private Long publishedBytes;

        @com.aliyun.core.annotation.NameInMap("results")
        private java.util.List<Results> results;

        @com.aliyun.core.annotation.NameInMap("state")
        private String state;

        @com.aliyun.core.annotation.NameInMap("taskId")
        private String taskId;

        @com.aliyun.core.annotation.NameInMap("taskType")
        private String taskType;

        @com.aliyun.core.annotation.NameInMap("totalBytes")
        private Long totalBytes;

        @com.aliyun.core.annotation.NameInMap("uploadId")
        private String uploadId;

        private Data(Builder builder) {
            this.download = builder.download;
            this.errorCode = builder.errorCode;
            this.publishedBytes = builder.publishedBytes;
            this.results = builder.results;
            this.state = builder.state;
            this.taskId = builder.taskId;
            this.taskType = builder.taskType;
            this.totalBytes = builder.totalBytes;
            this.uploadId = builder.uploadId;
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
         * @return errorCode
         */
        public String getErrorCode() {
            return this.errorCode;
        }

        /**
         * @return publishedBytes
         */
        public Long getPublishedBytes() {
            return this.publishedBytes;
        }

        /**
         * @return results
         */
        public java.util.List<Results> getResults() {
            return this.results;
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
         * @return taskType
         */
        public String getTaskType() {
            return this.taskType;
        }

        /**
         * @return totalBytes
         */
        public Long getTotalBytes() {
            return this.totalBytes;
        }

        /**
         * @return uploadId
         */
        public String getUploadId() {
            return this.uploadId;
        }

        public static final class Builder {
            private Download download; 
            private String errorCode; 
            private Long publishedBytes; 
            private java.util.List<Results> results; 
            private String state; 
            private String taskId; 
            private String taskType; 
            private Long totalBytes; 
            private String uploadId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.download = model.download;
                this.errorCode = model.errorCode;
                this.publishedBytes = model.publishedBytes;
                this.results = model.results;
                this.state = model.state;
                this.taskId = model.taskId;
                this.taskType = model.taskType;
                this.totalBytes = model.totalBytes;
                this.uploadId = model.uploadId;
            } 

            /**
             * <p>The information about the downloadable file or archive, including the temporary URL, file name, size, and expiration time.</p>
             */
            public Builder download(Download download) {
                this.download = download;
                return this;
            }

            /**
             * <p>The business error code returned when the task fails.</p>
             * 
             * <strong>example:</strong>
             * <p>ACCESS_DENIED</p>
             */
            public Builder errorCode(String errorCode) {
                this.errorCode = errorCode;
                return this;
            }

            /**
             * <p>The number of bytes published to the destination space. This parameter is empty when the progress is unknown.</p>
             * 
             * <strong>example:</strong>
             * <p>128</p>
             */
            public Builder publishedBytes(Long publishedBytes) {
                this.publishedBytes = publishedBytes;
                return this;
            }

            /**
             * <p>The list of deletion results returned for the selected items.</p>
             */
            public Builder results(java.util.List<Results> results) {
                this.results = results;
                return this;
            }

            /**
             * <p>The execution status of the current task.</p>
             * 
             * <strong>example:</strong>
             * <p>PUBLISHING</p>
             */
            public Builder state(String state) {
                this.state = state;
                return this;
            }

            /**
             * <p>The ID of the asynchronous task. Call GetAgentFileTask in the same file space to query the progress and results.</p>
             * 
             * <strong>example:</strong>
             * <p>tu1</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            /**
             * <p>The task type, which is used to distinguish between file upload, archive download, and recursive deletion.</p>
             * 
             * <strong>example:</strong>
             * <p>UPLOAD</p>
             */
            public Builder taskType(String taskType) {
                this.taskType = taskType;
                return this;
            }

            /**
             * <p>The total number of bytes of the files in the upload task.</p>
             * 
             * <strong>example:</strong>
             * <p>256</p>
             */
            public Builder totalBytes(Long totalBytes) {
                this.totalBytes = totalBytes;
                return this;
            }

            /**
             * <p>The upload session ID of a single file, which is used to commit and publish or stop the upload.</p>
             * 
             * <strong>example:</strong>
             * <p>u1</p>
             */
            public Builder uploadId(String uploadId) {
                this.uploadId = uploadId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
