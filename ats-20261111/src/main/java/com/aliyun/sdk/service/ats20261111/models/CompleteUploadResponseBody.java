// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ats20261111.models;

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
 * {@link CompleteUploadResponseBody} extends {@link TeaModel}
 *
 * <p>CompleteUploadResponseBody</p>
 */
public class CompleteUploadResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private CompleteUploadResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CompleteUploadResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(CompleteUploadResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>本次操作返回的业务数据，字段含义见下级参数。</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>请求的唯一标识，可用于定位本次调用。</p>
         * 
         * <strong>example:</strong>
         * <p>072a44b4-39bf-52c5-8427-55e9e2636c18</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public CompleteUploadResponseBody build() {
            return new CompleteUploadResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CompleteUploadResponseBody} extends {@link TeaModel}
     *
     * <p>CompleteUploadResponseBody</p>
     */
    public static class Error extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("Message")
        private String message;

        private Error(Builder builder) {
            this.code = builder.code;
            this.message = builder.message;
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

        public static final class Builder {
            private String code; 
            private String message; 

            private Builder() {
            } 

            private Builder(Error model) {
                this.code = model.code;
                this.message = model.message;
            } 

            /**
             * <p>代码。</p>
             * 
             * <strong>example:</strong>
             * <p>ResourceNotFound</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>消息。</p>
             * 
             * <strong>example:</strong>
             * <p>登录用例已完成</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            public Error build() {
                return new Error(this);
            } 

        } 

    }
    /**
     * 
     * {@link CompleteUploadResponseBody} extends {@link TeaModel}
     *
     * <p>CompleteUploadResponseBody</p>
     */
    public static class MaterialRef extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Sha256")
        private String sha256;

        @com.aliyun.core.annotation.NameInMap("SizeBytes")
        private Long sizeBytes;

        @com.aliyun.core.annotation.NameInMap("UploadId")
        private String uploadId;

        private MaterialRef(Builder builder) {
            this.sha256 = builder.sha256;
            this.sizeBytes = builder.sizeBytes;
            this.uploadId = builder.uploadId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MaterialRef create() {
            return builder().build();
        }

        /**
         * @return sha256
         */
        public String getSha256() {
            return this.sha256;
        }

        /**
         * @return sizeBytes
         */
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

        /**
         * @return uploadId
         */
        public String getUploadId() {
            return this.uploadId;
        }

        public static final class Builder {
            private String sha256; 
            private Long sizeBytes; 
            private String uploadId; 

            private Builder() {
            } 

            private Builder(MaterialRef model) {
                this.sha256 = model.sha256;
                this.sizeBytes = model.sizeBytes;
                this.uploadId = model.uploadId;
            } 

            /**
             * <p>文件内容的 SHA-256 摘要，使用十六进制字符串表示。</p>
             * 
             * <strong>example:</strong>
             * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
             */
            public Builder sha256(String sha256) {
                this.sha256 = sha256;
                return this;
            }

            /**
             * <p>内容大小，单位为字节。</p>
             * 
             * <strong>example:</strong>
             * <p>128</p>
             */
            public Builder sizeBytes(Long sizeBytes) {
                this.sizeBytes = sizeBytes;
                return this;
            }

            /**
             * <p>上传 ID。</p>
             * 
             * <strong>example:</strong>
             * <p>62911584-31ea-5300-a449-e1d87f2cb843</p>
             */
            public Builder uploadId(String uploadId) {
                this.uploadId = uploadId;
                return this;
            }

            public MaterialRef build() {
                return new MaterialRef(this);
            } 

        } 

    }
    /**
     * 
     * {@link CompleteUploadResponseBody} extends {@link TeaModel}
     *
     * <p>CompleteUploadResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ActualSizeBytes")
        private Long actualSizeBytes;

        @com.aliyun.core.annotation.NameInMap("Error")
        private Error error;

        @com.aliyun.core.annotation.NameInMap("ExpiresAt")
        private String expiresAt;

        @com.aliyun.core.annotation.NameInMap("FileName")
        private String fileName;

        @com.aliyun.core.annotation.NameInMap("MaterialRef")
        private MaterialRef materialRef;

        @com.aliyun.core.annotation.NameInMap("ParseStatus")
        private String parseStatus;

        @com.aliyun.core.annotation.NameInMap("Purpose")
        private String purpose;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("UploadId")
        private String uploadId;

        @com.aliyun.core.annotation.NameInMap("VerifiedSha256")
        private String verifiedSha256;

        private Data(Builder builder) {
            this.actualSizeBytes = builder.actualSizeBytes;
            this.error = builder.error;
            this.expiresAt = builder.expiresAt;
            this.fileName = builder.fileName;
            this.materialRef = builder.materialRef;
            this.parseStatus = builder.parseStatus;
            this.purpose = builder.purpose;
            this.status = builder.status;
            this.uploadId = builder.uploadId;
            this.verifiedSha256 = builder.verifiedSha256;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return actualSizeBytes
         */
        public Long getActualSizeBytes() {
            return this.actualSizeBytes;
        }

        /**
         * @return error
         */
        public Error getError() {
            return this.error;
        }

        /**
         * @return expiresAt
         */
        public String getExpiresAt() {
            return this.expiresAt;
        }

        /**
         * @return fileName
         */
        public String getFileName() {
            return this.fileName;
        }

        /**
         * @return materialRef
         */
        public MaterialRef getMaterialRef() {
            return this.materialRef;
        }

        /**
         * @return parseStatus
         */
        public String getParseStatus() {
            return this.parseStatus;
        }

        /**
         * @return purpose
         */
        public String getPurpose() {
            return this.purpose;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return uploadId
         */
        public String getUploadId() {
            return this.uploadId;
        }

        /**
         * @return verifiedSha256
         */
        public String getVerifiedSha256() {
            return this.verifiedSha256;
        }

        public static final class Builder {
            private Long actualSizeBytes; 
            private Error error; 
            private String expiresAt; 
            private String fileName; 
            private MaterialRef materialRef; 
            private String parseStatus; 
            private String purpose; 
            private String status; 
            private String uploadId; 
            private String verifiedSha256; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.actualSizeBytes = model.actualSizeBytes;
                this.error = model.error;
                this.expiresAt = model.expiresAt;
                this.fileName = model.fileName;
                this.materialRef = model.materialRef;
                this.parseStatus = model.parseStatus;
                this.purpose = model.purpose;
                this.status = model.status;
                this.uploadId = model.uploadId;
                this.verifiedSha256 = model.verifiedSha256;
            } 

            /**
             * <p>实际文件大小，单位为字节。</p>
             * 
             * <strong>example:</strong>
             * <p>16</p>
             */
            public Builder actualSizeBytes(Long actualSizeBytes) {
                this.actualSizeBytes = actualSizeBytes;
                return this;
            }

            /**
             * <p>错误。</p>
             */
            public Builder error(Error error) {
                this.error = error;
                return this;
            }

            /**
             * <p>过期时刻，示例使用 ISO 8601 格式。</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-12T00:00:00Z</p>
             */
            public Builder expiresAt(String expiresAt) {
                this.expiresAt = expiresAt;
                return this;
            }

            /**
             * <p>文件名称。</p>
             * 
             * <strong>example:</strong>
             * <p>login.md</p>
             */
            public Builder fileName(String fileName) {
                this.fileName = fileName;
                return this;
            }

            /**
             * <p>材料引用。</p>
             */
            public Builder materialRef(MaterialRef materialRef) {
                this.materialRef = materialRef;
                return this;
            }

            /**
             * <p>上传文件解析任务的状态。</p>
             * 
             * <strong>example:</strong>
             * <p>processing</p>
             */
            public Builder parseStatus(String parseStatus) {
                this.parseStatus = parseStatus;
                return this;
            }

            /**
             * <p>用途。</p>
             * 
             * <strong>example:</strong>
             * <p>CHAT_ATTACHMENT</p>
             */
            public Builder purpose(String purpose) {
                this.purpose = purpose;
                return this;
            }

            /**
             * <p>当前资源或操作的处理状态。</p>
             * 
             * <strong>example:</strong>
             * <p>RUNNING</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>上传 ID。</p>
             * 
             * <strong>example:</strong>
             * <p>62911584-31ea-5300-a449-e1d87f2cb843</p>
             */
            public Builder uploadId(String uploadId) {
                this.uploadId = uploadId;
                return this;
            }

            /**
             * <p>服务端核验得到的文件 SHA-256 摘要。</p>
             * 
             * <strong>example:</strong>
             * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
             */
            public Builder verifiedSha256(String verifiedSha256) {
                this.verifiedSha256 = verifiedSha256;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
