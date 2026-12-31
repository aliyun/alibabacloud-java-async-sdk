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
 * {@link BeginAssetUploadResponseBody} extends {@link TeaModel}
 *
 * <p>BeginAssetUploadResponseBody</p>
 */
public class BeginAssetUploadResponseBody extends TeaModel {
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

    private BeginAssetUploadResponseBody(Builder builder) {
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

    public static BeginAssetUploadResponseBody create() {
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

        private Builder(BeginAssetUploadResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The stable result code.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The upload information. It includes the assetId, uploadId, actual status, and contentType, as well as the uploadUrl, headers, and expiresAt for a valid UPLOADING session. When a Begin operation with a sourceETag reuses the current upload target, it may return PENDING, PROCESSING, or COMPLETED. In this case, the upload URL is not returned, and no further upload or confirmation is required. Determine whether the upload is complete based on the status. An explicit replay with the same clientToken and no sourceETag in the PENDING state still requires submitting the scheduling through CompleteAssetUpload. After the PUT upload is complete, you must pass this uploadId back to CompleteAssetUpload. The uploadUrl uniformly uses the public endpoint of Object Storage Service (OSS). No fixed upload method or fixed size limit is returned. The expiration of the signature does not indicate that the upload intent is invalid.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The actual HTTP status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The description of the data masking result.</p>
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
         * <p>01A00000-0000-0000-0000-000000000001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public BeginAssetUploadResponseBody build() {
            return new BeginAssetUploadResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link BeginAssetUploadResponseBody} extends {@link TeaModel}
     *
     * <p>BeginAssetUploadResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("assetId")
        private String assetId;

        @com.aliyun.core.annotation.NameInMap("contentType")
        private String contentType;

        @com.aliyun.core.annotation.NameInMap("expiresAt")
        private String expiresAt;

        @com.aliyun.core.annotation.NameInMap("headers")
        private java.util.Map<String, String> headers;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("uploadId")
        private String uploadId;

        @com.aliyun.core.annotation.NameInMap("uploadUrl")
        private String uploadUrl;

        private Data(Builder builder) {
            this.assetId = builder.assetId;
            this.contentType = builder.contentType;
            this.expiresAt = builder.expiresAt;
            this.headers = builder.headers;
            this.status = builder.status;
            this.uploadId = builder.uploadId;
            this.uploadUrl = builder.uploadUrl;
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
         * @return contentType
         */
        public String getContentType() {
            return this.contentType;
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
         * @return uploadUrl
         */
        public String getUploadUrl() {
            return this.uploadUrl;
        }

        public static final class Builder {
            private String assetId; 
            private String contentType; 
            private String expiresAt; 
            private java.util.Map<String, String> headers; 
            private String status; 
            private String uploadId; 
            private String uploadUrl; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.assetId = model.assetId;
                this.contentType = model.contentType;
                this.expiresAt = model.expiresAt;
                this.headers = model.headers;
                this.status = model.status;
                this.uploadId = model.uploadId;
                this.uploadUrl = model.uploadUrl;
            } 

            /**
             * <p>The stable ID of the asset to which this upload belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>asset-001</p>
             */
            public Builder assetId(String assetId) {
                this.assetId = assetId;
                return this;
            }

            /**
             * <p>The MIME type of the original file after platform verification or inference. When the upload signature is returned, it is consistent with the Content-Type in the headers and must be carried as-is during the upload.</p>
             * 
             * <strong>example:</strong>
             * <p>application/pdf</p>
             */
            public Builder contentType(String contentType) {
                this.contentType = contentType;
                return this;
            }

            /**
             * <p>The ISO 8601 UTC time. It is returned only with the uploadUrl of a valid UPLOADING session. You can obtain the refreshed signature when an idempotent replay of the client token (which must be explicitly provided and match the token saved by the most recent Begin operation) or source version deduplication hits a valid upload session. The expiration of the signature does not mean that the upload intent is expired.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-10-27T02:15:00Z</p>
             */
            public Builder expiresAt(String expiresAt) {
                this.expiresAt = expiresAt;
                return this;
            }

            /**
             * <p>The signed request headers that must be carried as-is during the upload. It is returned only with the uploadUrl of a valid UPLOADING session. It includes the Content-Type and the headers required for the non-overwrite constraint. Do not add, modify, or omit the headers that participate in the signature. Old upload URLs must not overwrite existing original file objects.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;Content-Type&quot;:&quot;application/pdf&quot;}</p>
             */
            public Builder headers(java.util.Map<String, String> headers) {
                this.headers = headers;
                return this;
            }

            /**
             * <p>The status of a newly registered upload is UPLOADING. An idempotent replay of the client token (which must be explicitly provided and match the token saved by the most recent Begin operation) or source version deduplication returns the actual status. A URL is issued only when the status is UPLOADING and the upload intent is valid. When a Begin operation with a sourceETag reuses the current upload target, it may return PENDING, PROCESSING, or COMPLETED, and no further upload or confirmation is required. A PENDING status submits the scheduling with the same taskKey without incrementing the processing generation. An explicit replay with the same clientToken and no sourceETag in the PENDING state still requires submitting the scheduling through CompleteAssetUpload. An identical version does not indicate that the processing is complete. If the idempotent match of the client token hits a FAILED status, the failed status is returned. If a new upload intent encounters a FAILED status or an expired upload intent, a new session is created according to the rules.</p>
             * 
             * <strong>example:</strong>
             * <p>UPLOADING</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The stable identifier of this upload session. It is required when you call CompleteAssetUpload after the PUT upload is complete. The current uploadId and processing generation are reused when the clientToken provided by the client matches the token saved by the most recent Begin operation and the canonicalized request is identical, or when a stable assetId and overwrite=true are specified and the sourceETag deduplication condition is met. Source version deduplication does not require a clientToken. Other valid new upload intents generate a new uploadId and internal original file path. If no clientToken is provided, cross-request retry idempotence is not guaranteed.</p>
             * 
             * <strong>example:</strong>
             * <p>upload-001</p>
             */
            public Builder uploadId(String uploadId) {
                this.uploadId = uploadId;
                return this;
            }

            /**
             * <p>The short-term presigned PUT URL exclusively for the original file object of this asset. It uniformly uses the public endpoint of Object Storage Service (OSS) and is returned only when the status is UPLOADING and the upload intent is valid. An idempotent replay of the client token (which must be explicitly provided and match the token saved by the most recent Begin operation) or source version deduplication that hits a valid upload session refreshes the signature for the same object path. It is not used to overwrite an original file that has been confirmed as uploaded. It is not returned for PENDING, PROCESSING, COMPLETED, or FAILED statuses. Do not record it in common logs.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/tenants/1234567890123456/workspaces/ws-001/kb/kb-001/assets/asset-001/original/upload-001/source?signature=REDACTED">https://example.com/tenants/1234567890123456/workspaces/ws-001/kb/kb-001/assets/asset-001/original/upload-001/source?signature=REDACTED</a></p>
             */
            public Builder uploadUrl(String uploadUrl) {
                this.uploadUrl = uploadUrl;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
