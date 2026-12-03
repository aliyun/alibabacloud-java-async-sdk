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
 * {@link CreateKnowledgeFileRequest} extends {@link RequestModel}
 *
 * <p>CreateKnowledgeFileRequest</p>
 */
public class CreateKnowledgeFileRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 128, minLength = 1)
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("KnowledgeBaseId")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 160, minLength = 1)
    private String knowledgeBaseId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RelativePath")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 1024, minLength = 1)
    private String relativePath;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UploadId")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 160, minLength = 1)
    private String uploadId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    private CreateKnowledgeFileRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.knowledgeBaseId = builder.knowledgeBaseId;
        this.relativePath = builder.relativePath;
        this.uploadId = builder.uploadId;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateKnowledgeFileRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return knowledgeBaseId
     */
    public String getKnowledgeBaseId() {
        return this.knowledgeBaseId;
    }

    /**
     * @return relativePath
     */
    public String getRelativePath() {
        return this.relativePath;
    }

    /**
     * @return uploadId
     */
    public String getUploadId() {
        return this.uploadId;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder extends Request.Builder<CreateKnowledgeFileRequest, Builder> {
        private String clientToken; 
        private String knowledgeBaseId; 
        private String relativePath; 
        private String uploadId; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(CreateKnowledgeFileRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.knowledgeBaseId = request.knowledgeBaseId;
            this.relativePath = request.relativePath;
            this.uploadId = request.uploadId;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>同一逻辑请求重试保持不变</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>login-regression-001</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>领域返回的不透明标识</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>bb8ffd40-5fad-5833-872b-13cd89778b3e</p>
         */
        public Builder knowledgeBaseId(String knowledgeBaseId) {
            this.putQueryParameter("KnowledgeBaseId", knowledgeBaseId);
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }

        /**
         * <p>库内相对路径</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>regression/login.md</p>
         */
        public Builder relativePath(String relativePath) {
            this.putQueryParameter("RelativePath", relativePath);
            this.relativePath = relativePath;
            return this;
        }

        /**
         * <p>领域返回的不透明标识</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>62911584-31ea-5300-a449-e1d87f2cb843</p>
         */
        public Builder uploadId(String uploadId) {
            this.putQueryParameter("UploadId", uploadId);
            this.uploadId = uploadId;
            return this;
        }

        /**
         * <p>UUID 标识</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>de608ced-5ecb-5e84-bb6a-ce3147af80f9</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putQueryParameter("WorkspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        @Override
        public CreateKnowledgeFileRequest build() {
            return new CreateKnowledgeFileRequest(this);
        } 

    } 

}
