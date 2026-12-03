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
 * {@link GetKnowledgeFileRequest} extends {@link RequestModel}
 *
 * <p>GetKnowledgeFileRequest</p>
 */
public class GetKnowledgeFileRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FileId")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 160, minLength = 1)
    private String fileId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    private GetKnowledgeFileRequest(Builder builder) {
        super(builder);
        this.fileId = builder.fileId;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetKnowledgeFileRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return fileId
     */
    public String getFileId() {
        return this.fileId;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder extends Request.Builder<GetKnowledgeFileRequest, Builder> {
        private String fileId; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(GetKnowledgeFileRequest request) {
            super(request);
            this.fileId = request.fileId;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>领域返回的不透明标识</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>e558484f-2726-5c7c-8d7f-917dec4c80eb</p>
         */
        public Builder fileId(String fileId) {
            this.putQueryParameter("FileId", fileId);
            this.fileId = fileId;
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
        public GetKnowledgeFileRequest build() {
            return new GetKnowledgeFileRequest(this);
        } 

    } 

}
