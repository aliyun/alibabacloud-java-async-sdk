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
 * {@link UploadProtectedOriginalRequest} extends {@link RequestModel}
 *
 * <p>UploadProtectedOriginalRequest</p>
 */
public class UploadProtectedOriginalRequest extends Request {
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
    private UploadProtectedOriginalRequestBody body;

    private UploadProtectedOriginalRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
        this.knowledgeBaseId = builder.knowledgeBaseId;
        this.assetId = builder.assetId;
        this.body = builder.body;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UploadProtectedOriginalRequest create() {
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
    public UploadProtectedOriginalRequestBody getBody() {
        return this.body;
    }

    public static final class Builder extends Request.Builder<UploadProtectedOriginalRequest, Builder> {
        private String workspaceId; 
        private String knowledgeBaseId; 
        private String assetId; 
        private UploadProtectedOriginalRequestBody body; 

        private Builder() {
            super();
        } 

        private Builder(UploadProtectedOriginalRequest request) {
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
         * <p>传输使用 Base64，解码后的原始文件为 1 字节至 50 MiB。</p>
         * <p>This parameter is required.</p>
         */
        public Builder body(UploadProtectedOriginalRequestBody body) {
            String bodyShrink = shrink(body, "body", "json");
            this.putBodyParameter("body", bodyShrink);
            this.body = body;
            return this;
        }

        @Override
        public UploadProtectedOriginalRequest build() {
            return new UploadProtectedOriginalRequest(this);
        } 

    } 

    /**
     * 
     * {@link UploadProtectedOriginalRequest} extends {@link TeaModel}
     *
     * <p>UploadProtectedOriginalRequest</p>
     */
    public static class UploadProtectedOriginalRequestBody extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("contentBase64")
        @com.aliyun.core.annotation.Validation(required = true, maxLength = 69905068)
        private String contentBase64;

        @com.aliyun.core.annotation.NameInMap("fileName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String fileName;

        private UploadProtectedOriginalRequestBody(Builder builder) {
            this.contentBase64 = builder.contentBase64;
            this.fileName = builder.fileName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UploadProtectedOriginalRequestBody create() {
            return builder().build();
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

        public static final class Builder {
            private String contentBase64; 
            private String fileName; 

            private Builder() {
            } 

            private Builder(UploadProtectedOriginalRequestBody model) {
                this.contentBase64 = model.contentBase64;
                this.fileName = model.fileName;
            } 

            /**
             * <p>文件原始字节的标准 Base64 编码。</p>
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
             * <p>原件名称及受支持的扩展名。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>guide.txt</p>
             */
            public Builder fileName(String fileName) {
                this.fileName = fileName;
                return this;
            }

            public UploadProtectedOriginalRequestBody build() {
                return new UploadProtectedOriginalRequestBody(this);
            } 

        } 

    }
}
