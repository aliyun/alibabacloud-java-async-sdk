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
 * {@link UploadProtectedOriginalPartRequest} extends {@link RequestModel}
 *
 * <p>UploadProtectedOriginalPartRequest</p>
 */
public class UploadProtectedOriginalPartRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("knowledgeBaseId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String knowledgeBaseId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("assetId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String assetId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    @com.aliyun.core.annotation.Validation(required = true)
    private UploadProtectedOriginalPartRequestBody body;

    private UploadProtectedOriginalPartRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
        this.knowledgeBaseId = builder.knowledgeBaseId;
        this.assetId = builder.assetId;
        this.body = builder.body;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UploadProtectedOriginalPartRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    /**
     * @return knowledgeBaseId
     */
    public String getKnowledgeBaseId() {
        return this.knowledgeBaseId;
    }

    /**
     * @return assetId
     */
    public String getAssetId() {
        return this.assetId;
    }

    /**
     * @return body
     */
    public UploadProtectedOriginalPartRequestBody getBody() {
        return this.body;
    }

    public static final class Builder extends Request.Builder<UploadProtectedOriginalPartRequest, Builder> {
        private String workspaceId; 
        private String knowledgeBaseId; 
        private String assetId; 
        private UploadProtectedOriginalPartRequestBody body; 

        private Builder() {
            super();
        } 

        private Builder(UploadProtectedOriginalPartRequest request) {
            super(request);
            this.workspaceId = request.workspaceId;
            this.knowledgeBaseId = request.knowledgeBaseId;
            this.assetId = request.assetId;
            this.body = request.body;
        } 

        /**
         * <p>Magic resolves the tenant ID and verifies workspace ownership by calling the identity service from a trusted gateway. The knowledge base is created or accessed within this tenant and workspace. You cannot perform cross-tenant queries by using only the knowledge base ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-2f5f9c5a8d0e4c3b</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putPathParameter("workspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        /**
         * <p>The ID of the knowledge base to which the asset belongs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-2f5f9c5a8d0e4c3b</p>
         */
        public Builder knowledgeBaseId(String knowledgeBaseId) {
            this.putPathParameter("knowledgeBaseId", knowledgeBaseId);
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }

        /**
         * <p>The ID of the original file asset bound to the current knowledge base. The same ID is reused for upload retries.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>asset-001</p>
         */
        public Builder assetId(String assetId) {
            this.putPathParameter("assetId", assetId);
            this.assetId = assetId;
            return this;
        }

        /**
         * <p>Each part is 4 MiB in size, except for the last part, which can be smaller than 4 MiB. Parts with the same asset ID and file checksum can be uploaded out of order and retried.</p>
         * <p>This parameter is required.</p>
         */
        public Builder body(UploadProtectedOriginalPartRequestBody body) {
            String bodyShrink = shrink(body, "body", "json");
            this.putBodyParameter("body", bodyShrink);
            this.body = body;
            return this;
        }

        @Override
        public UploadProtectedOriginalPartRequest build() {
            return new UploadProtectedOriginalPartRequest(this);
        } 

    } 

    /**
     * 
     * {@link UploadProtectedOriginalPartRequest} extends {@link TeaModel}
     *
     * <p>UploadProtectedOriginalPartRequest</p>
     */
    public static class UploadProtectedOriginalPartRequestBody extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("contentBase64")
        @com.aliyun.core.annotation.Validation(required = true, maxLength = 5592408)
        private String contentBase64;

        @com.aliyun.core.annotation.NameInMap("fileSha256")
        @com.aliyun.core.annotation.Validation(required = true)
        private String fileSha256;

        @com.aliyun.core.annotation.NameInMap("fileSize")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long fileSize;

        @com.aliyun.core.annotation.NameInMap("partNumber")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer partNumber;

        @com.aliyun.core.annotation.NameInMap("partSha256")
        @com.aliyun.core.annotation.Validation(required = true)
        private String partSha256;

        private UploadProtectedOriginalPartRequestBody(Builder builder) {
            this.contentBase64 = builder.contentBase64;
            this.fileSha256 = builder.fileSha256;
            this.fileSize = builder.fileSize;
            this.partNumber = builder.partNumber;
            this.partSha256 = builder.partSha256;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UploadProtectedOriginalPartRequestBody create() {
            return builder().build();
        }

        /**
         * @return contentBase64
         */
        public String getContentBase64() {
            return this.contentBase64;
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
            private String contentBase64; 
            private String fileSha256; 
            private Long fileSize; 
            private Integer partNumber; 
            private String partSha256; 

            private Builder() {
            } 

            private Builder(UploadProtectedOriginalPartRequestBody model) {
                this.contentBase64 = model.contentBase64;
                this.fileSha256 = model.fileSha256;
                this.fileSize = model.fileSize;
                this.partNumber = model.partNumber;
                this.partSha256 = model.partSha256;
            } 

            /**
             * <p>The standard Base64-encoded string of the raw bytes of the current part.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>dGVzdA==</p>
             */
            public Builder contentBase64(String contentBase64) {
                this.contentBase64 = contentBase64;
                return this;
            }

            /**
             * <p>The SHA-256 hash of the raw bytes of the complete file, represented as a 64-character lowercase hexadecimal string.</p>
             * <p>This parameter is required.</p>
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
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>4</p>
             */
            public Builder fileSize(Long fileSize) {
                this.fileSize = fileSize;
                return this;
            }

            /**
             * <p>The sequence number of the part, starting from 1. A maximum of 13 parts are supported.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder partNumber(Integer partNumber) {
                this.partNumber = partNumber;
                return this;
            }

            /**
             * <p>The SHA-256 hash of the raw bytes of the current part, represented as a 64-character lowercase hexadecimal string.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>9f86d081884c7d659a2feaa0c55ad015a3bf4f1b2b0b822cd15d6c15b0f00a08</p>
             */
            public Builder partSha256(String partSha256) {
                this.partSha256 = partSha256;
                return this;
            }

            public UploadProtectedOriginalPartRequestBody build() {
                return new UploadProtectedOriginalPartRequestBody(this);
            } 

        } 

    }
}
