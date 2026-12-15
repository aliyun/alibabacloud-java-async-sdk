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
 * {@link DownloadProtectedOriginalPartResponseBody} extends {@link TeaModel}
 *
 * <p>DownloadProtectedOriginalPartResponseBody</p>
 */
public class DownloadProtectedOriginalPartResponseBody extends TeaModel {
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

    private DownloadProtectedOriginalPartResponseBody(Builder builder) {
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

    public static DownloadProtectedOriginalPartResponseBody create() {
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

        private Builder(DownloadProtectedOriginalPartResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>Returns SUCCESS if the request succeeds, or the corresponding error code if the request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The bytes unsealed after the current authentication. Do not cache responses for original files.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code returned for the request.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The processing result of the request. If the request fails, you can check the cause based on the code.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The unique identifier of the request. Provide this ID when you troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>A4B61D85-7B55-4CE2-A1AC-117D60F34026</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public DownloadProtectedOriginalPartResponseBody build() {
            return new DownloadProtectedOriginalPartResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DownloadProtectedOriginalPartResponseBody} extends {@link TeaModel}
     *
     * <p>DownloadProtectedOriginalPartResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("assetId")
        private String assetId;

        @com.aliyun.core.annotation.NameInMap("contentBase64")
        private String contentBase64;

        @com.aliyun.core.annotation.NameInMap("fileName")
        private String fileName;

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
            this.assetId = builder.assetId;
            this.contentBase64 = builder.contentBase64;
            this.fileName = builder.fileName;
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
         * @return assetId
         */
        public String getAssetId() {
            return this.assetId;
        }

        /**
         * @return contentBase64
         */
        public String getContentBase64() {
            return this.contentBase64;
        }

        /**
         * @return fileName
         */
        public String getFileName() {
            return this.fileName;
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
            private String assetId; 
            private String contentBase64; 
            private String fileName; 
            private String fileSha256; 
            private Long fileSize; 
            private Integer partCount; 
            private Integer partNumber; 
            private String partSha256; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.assetId = model.assetId;
                this.contentBase64 = model.contentBase64;
                this.fileName = model.fileName;
                this.fileSha256 = model.fileSha256;
                this.fileSize = model.fileSize;
                this.partCount = model.partCount;
                this.partNumber = model.partNumber;
                this.partSha256 = model.partSha256;
            } 

            /**
             * <p>The ID of the asset read in this request.</p>
             * 
             * <strong>example:</strong>
             * <p>asset-001</p>
             */
            public Builder assetId(String assetId) {
                this.assetId = assetId;
                return this;
            }

            /**
             * <p>The standard Base64 encoding of the original bytes of the current part.</p>
             * 
             * <strong>example:</strong>
             * <p>dGVzdA==</p>
             */
            public Builder contentBase64(String contentBase64) {
                this.contentBase64 = contentBase64;
                return this;
            }

            /**
             * <p>The file name used by the caller when saving the file.</p>
             * 
             * <strong>example:</strong>
             * <p>guide.txt</p>
             */
            public Builder fileName(String fileName) {
                this.fileName = fileName;
                return this;
            }

            /**
             * <p>The SHA-256 hash of the original bytes of the complete file, represented as a 64-character lowercase hexadecimal string.</p>
             * 
             * <strong>example:</strong>
             * <p>9f86d081884c7d659a2feaa0c55ad015a3bf4f1b2b0b822cd15d6c15b0f00a08</p>
             */
            public Builder fileSha256(String fileSha256) {
                this.fileSha256 = fileSha256;
                return this;
            }

            /**
             * <p>The total number of bytes after decoding. Valid values: 1 to 52428800.</p>
             * 
             * <strong>example:</strong>
             * <p>4</p>
             */
            public Builder fileSize(Long fileSize) {
                this.fileSize = fileSize;
                return this;
            }

            /**
             * <p>The total number of parts calculated based on 4 MiB per part. The last part can be smaller.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder partCount(Integer partCount) {
                this.partCount = partCount;
                return this;
            }

            /**
             * <p>The sequence number of the part. Valid values: 1 to 13.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder partNumber(Integer partNumber) {
                this.partNumber = partNumber;
                return this;
            }

            /**
             * <p>The SHA-256 hash of the original bytes of the current part, represented as a 64-character lowercase hexadecimal string.</p>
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
