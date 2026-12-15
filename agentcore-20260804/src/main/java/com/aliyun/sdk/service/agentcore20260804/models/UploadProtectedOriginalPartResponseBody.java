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
 * {@link UploadProtectedOriginalPartResponseBody} extends {@link TeaModel}
 *
 * <p>UploadProtectedOriginalPartResponseBody</p>
 */
public class UploadProtectedOriginalPartResponseBody extends TeaModel {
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

    private UploadProtectedOriginalPartResponseBody(Builder builder) {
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

    public static UploadProtectedOriginalPartResponseBody create() {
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

        private Builder(UploadProtectedOriginalPartResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>请求成功时返回 SUCCESS，失败时返回对应的错误码。</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>只确认本片已保存。全部分片上传后再提交原件。</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>本次请求返回的 HTTP 状态码。</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>请求的处理结果。请求失败时，可结合 code 查看原因。</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>本次请求的唯一标识。排查问题时，请提供此 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>A4B61D85-7B55-4CE2-A1AC-117D60F34026</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>返回 true 表示当前分片已保存。全部分片上传成功后，请调用 CompleteProtectedOriginalUpload 合并原件。</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public UploadProtectedOriginalPartResponseBody build() {
            return new UploadProtectedOriginalPartResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link UploadProtectedOriginalPartResponseBody} extends {@link TeaModel}
     *
     * <p>UploadProtectedOriginalPartResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("fileSha256")
        private String fileSha256;

        @com.aliyun.core.annotation.NameInMap("fileSize")
        private Long fileSize;

        @com.aliyun.core.annotation.NameInMap("partCount")
        private Integer partCount;

        @com.aliyun.core.annotation.NameInMap("partNumber")
        private Integer partNumber;

        @com.aliyun.core.annotation.NameInMap("partSha256")
        private String partSha256;

        private Data(Builder builder) {
            this.fileSha256 = builder.fileSha256;
            this.fileSize = builder.fileSize;
            this.partCount = builder.partCount;
            this.partNumber = builder.partNumber;
            this.partSha256 = builder.partSha256;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return fileSha256
         */
        public String getFileSha256() {
            return this.fileSha256;
        }

        /**
         * @return fileSize
         */
        public Long getFileSize() {
            return this.fileSize;
        }

        /**
         * @return partCount
         */
        public Integer getPartCount() {
            return this.partCount;
        }

        /**
         * @return partNumber
         */
        public Integer getPartNumber() {
            return this.partNumber;
        }

        /**
         * @return partSha256
         */
        public String getPartSha256() {
            return this.partSha256;
        }

        public static final class Builder {
            private String fileSha256; 
            private Long fileSize; 
            private Integer partCount; 
            private Integer partNumber; 
            private String partSha256; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.fileSha256 = model.fileSha256;
                this.fileSize = model.fileSize;
                this.partCount = model.partCount;
                this.partNumber = model.partNumber;
                this.partSha256 = model.partSha256;
            } 

            /**
             * <p>完整文件原始字节的 SHA-256，64 位小写十六进制。</p>
             * 
             * <strong>example:</strong>
             * <p>9f86d081884c7d659a2feaa0c55ad015a3bf4f1b2b0b822cd15d6c15b0f00a08</p>
             */
            public Builder fileSha256(String fileSha256) {
                this.fileSha256 = fileSha256;
                return this;
            }

            /**
             * <p>解码后的总字节数，范围为 1 至 52428800。</p>
             * 
             * <strong>example:</strong>
             * <p>4</p>
             */
            public Builder fileSize(Long fileSize) {
                this.fileSize = fileSize;
                return this;
            }

            /**
             * <p>按 4 MiB 计算，末片可以更小。</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder partCount(Integer partCount) {
                this.partCount = partCount;
                return this;
            }

            /**
             * <p>从 1 开始，最多 13 片。</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder partNumber(Integer partNumber) {
                this.partNumber = partNumber;
                return this;
            }

            /**
             * <p>本片原始字节的 SHA-256，64 位小写十六进制。</p>
             * 
             * <strong>example:</strong>
             * <p>9f86d081884c7d659a2feaa0c55ad015a3bf4f1b2b0b822cd15d6c15b0f00a08</p>
             */
            public Builder partSha256(String partSha256) {
                this.partSha256 = partSha256;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
