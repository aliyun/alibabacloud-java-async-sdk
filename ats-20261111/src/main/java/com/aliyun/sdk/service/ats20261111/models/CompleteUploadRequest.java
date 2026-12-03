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
 * {@link CompleteUploadRequest} extends {@link RequestModel}
 *
 * <p>CompleteUploadRequest</p>
 */
public class CompleteUploadRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 128, minLength = 1)
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UploadId")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 160, minLength = 1)
    private String uploadId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    private CompleteUploadRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.uploadId = builder.uploadId;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CompleteUploadRequest create() {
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

    public static final class Builder extends Request.Builder<CompleteUploadRequest, Builder> {
        private String clientToken; 
        private String uploadId; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(CompleteUploadRequest request) {
            super(request);
            this.clientToken = request.clientToken;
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
        public CompleteUploadRequest build() {
            return new CompleteUploadRequest(this);
        } 

    } 

}
