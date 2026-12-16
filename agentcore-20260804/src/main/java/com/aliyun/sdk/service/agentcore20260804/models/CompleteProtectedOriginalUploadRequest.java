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
 * {@link CompleteProtectedOriginalUploadRequest} extends {@link RequestModel}
 *
 * <p>CompleteProtectedOriginalUploadRequest</p>
 */
public class CompleteProtectedOriginalUploadRequest extends Request {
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
    private CompleteProtectedOriginalUploadRequestBody body;

    private CompleteProtectedOriginalUploadRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
        this.knowledgeBaseId = builder.knowledgeBaseId;
        this.assetId = builder.assetId;
        this.body = builder.body;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CompleteProtectedOriginalUploadRequest create() {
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
    public CompleteProtectedOriginalUploadRequestBody getBody() {
        return this.body;
    }

    public static final class Builder extends Request.Builder<CompleteProtectedOriginalUploadRequest, Builder> {
        private String workspaceId; 
        private String knowledgeBaseId; 
        private String assetId; 
        private CompleteProtectedOriginalUploadRequestBody body; 

        private Builder() {
            super();
        } 

        private Builder(CompleteProtectedOriginalUploadRequest request) {
            super(request);
            this.workspaceId = request.workspaceId;
            this.knowledgeBaseId = request.knowledgeBaseId;
            this.assetId = request.assetId;
            this.body = request.body;
        } 

        /**
         * <p>The ID of the workspace. Magic resolves the tenant ID from the trusted gateway to verify workspace ownership. Knowledge bases are created or accessed within this tenant and workspace. You cannot perform cross-tenant queries by using only the knowledge base ID.</p>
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
         * <p>The ID of the original document asset bound to the current knowledge base. Reuse the same ID for upload retries.</p>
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
         * <p>The original document information. You must use the same asset ID, file size, and checksum as those used when uploading the chunks.</p>
         * <p>This parameter is required.</p>
         */
        public Builder body(CompleteProtectedOriginalUploadRequestBody body) {
            String bodyShrink = shrink(body, "body", "json");
            this.putBodyParameter("body", bodyShrink);
            this.body = body;
            return this;
        }

        @Override
        public CompleteProtectedOriginalUploadRequest build() {
            return new CompleteProtectedOriginalUploadRequest(this);
        } 

    } 

    /**
     * 
     * {@link CompleteProtectedOriginalUploadRequest} extends {@link TeaModel}
     *
     * <p>CompleteProtectedOriginalUploadRequest</p>
     */
    public static class CompleteProtectedOriginalUploadRequestBody extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("fileName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String fileName;

        @com.aliyun.core.annotation.NameInMap("fileSha256")
        @com.aliyun.core.annotation.Validation(required = true)
        private String fileSha256;

        @com.aliyun.core.annotation.NameInMap("fileSize")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long fileSize;

        private CompleteProtectedOriginalUploadRequestBody(Builder builder) {
            this.fileName = builder.fileName;
            this.fileSha256 = builder.fileSha256;
            this.fileSize = builder.fileSize;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CompleteProtectedOriginalUploadRequestBody create() {
            return builder().build();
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

        public static final class Builder {
            private String fileName; 
            private String fileSha256; 
            private Long fileSize; 

            private Builder() {
            } 

            private Builder(CompleteProtectedOriginalUploadRequestBody model) {
                this.fileName = model.fileName;
                this.fileSha256 = model.fileSha256;
                this.fileSize = model.fileSize;
            } 

            /**
             * <p>The name and supported extension of the original document.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>guide.txt</p>
             */
            public Builder fileName(String fileName) {
                this.fileName = fileName;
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

            public CompleteProtectedOriginalUploadRequestBody build() {
                return new CompleteProtectedOriginalUploadRequestBody(this);
            } 

        } 

    }
}
