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
         * <p>Magic resolves the tenant ID from the trusted gateway and verifies workspace ownership. Knowledge bases are created or accessed within this tenant and workspace. Cross-tenant queries cannot be performed by using only knowledgeBaseId.</p>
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
         * <p>The knowledge base to which the asset belongs.</p>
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
         * <p>The ID of the original document asset bound to the current knowledge base. The same ID is reused for upload retries.</p>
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
         * <p>The content is transmitted in Base64 encoding. The decoded original file size ranges from 1 byte to 8 MiB.</p>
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
             * <p>The standard Base64 encoding of the original bytes of the file.</p>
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

            public UploadProtectedOriginalRequestBody build() {
                return new UploadProtectedOriginalRequestBody(this);
            } 

        } 

    }
}
