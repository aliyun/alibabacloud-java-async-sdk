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
         * <p>由 Magic 从可信网关调用身份解析 tenantId 并校验工作空间归属；知识库在该租户及工作空间内创建或访问，不能仅凭 knowledgeBaseId 跨租户查询。</p>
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
         * <p>资产所属知识库。</p>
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
         * <p>绑定在当前知识库的原件资产 ID。上传重试复用同一个 ID。</p>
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
         * <p>每片 4 MiB，末片可小于 4 MiB。同一资产 ID 和文件校验值可以乱序上传和重试。</p>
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
             * <p>当前分片原始字节的标准 Base64 编码。</p>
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
             * <p>完整文件原始字节的 SHA-256，64 位小写十六进制。</p>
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
             * <p>解码后的总字节数，范围为 1 至 52428800。</p>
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
             * <p>从 1 开始，最多 13 片。</p>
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
             * <p>本片原始字节的 SHA-256，64 位小写十六进制。</p>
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
