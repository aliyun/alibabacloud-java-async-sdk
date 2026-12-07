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
 * {@link CommitAgentFileUploadRequest} extends {@link RequestModel}
 *
 * <p>CommitAgentFileUploadRequest</p>
 */
public class CommitAgentFileUploadRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("agentId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String agentId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("uploadId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String uploadId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    @com.aliyun.core.annotation.Validation(required = true)
    private CommitAgentFileUploadRequestBody body;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("serviceEndpointId")
    private String serviceEndpointId;

    private CommitAgentFileUploadRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
        this.agentId = builder.agentId;
        this.uploadId = builder.uploadId;
        this.body = builder.body;
        this.serviceEndpointId = builder.serviceEndpointId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CommitAgentFileUploadRequest create() {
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
     * @return agentId
     */
    public String getAgentId() {
        return this.agentId;
    }

    /**
     * @return uploadId
     */
    public String getUploadId() {
        return this.uploadId;
    }

    /**
     * @return body
     */
    public CommitAgentFileUploadRequestBody getBody() {
        return this.body;
    }

    /**
     * @return serviceEndpointId
     */
    public String getServiceEndpointId() {
        return this.serviceEndpointId;
    }

    public static final class Builder extends Request.Builder<CommitAgentFileUploadRequest, Builder> {
        private String workspaceId; 
        private String agentId; 
        private String uploadId; 
        private CommitAgentFileUploadRequestBody body; 
        private String serviceEndpointId; 

        private Builder() {
            super();
        } 

        private Builder(CommitAgentFileUploadRequest request) {
            super(request);
            this.workspaceId = request.workspaceId;
            this.agentId = request.agentId;
            this.uploadId = request.uploadId;
            this.body = request.body;
            this.serviceEndpointId = request.serviceEndpointId;
        } 

        /**
         * <p>The ID of the workspace to which the agent belongs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-01</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putPathParameter("workspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        /**
         * <p>The ID of the agent for which to manage files.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>agent-01</p>
         */
        public Builder agentId(String agentId) {
            this.putPathParameter("agentId", agentId);
            this.agentId = agentId;
            return this;
        }

        /**
         * <p>The upload session ID of a single file, used to submit the publish request or stop the upload.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>u1</p>
         */
        public Builder uploadId(String uploadId) {
            this.putPathParameter("uploadId", uploadId);
            this.uploadId = uploadId;
            return this;
        }

        /**
         * <p>The request parameters for submitting an agent file upload.</p>
         * <p>This parameter is required.</p>
         */
        public Builder body(CommitAgentFileUploadRequestBody body) {
            String bodyShrink = shrink(body, "body", "json");
            this.putBodyParameter("body", bodyShrink);
            this.body = body;
            return this;
        }

        /**
         * <p>The optional service endpoint ID. If omitted, the workspace of the current agent is selected. If specified, the file space of the endpoint is selected. The space used during submission is the same as the one used when the upload session was created.</p>
         * 
         * <strong>example:</strong>
         * <p>se-example</p>
         */
        public Builder serviceEndpointId(String serviceEndpointId) {
            this.putQueryParameter("serviceEndpointId", serviceEndpointId);
            this.serviceEndpointId = serviceEndpointId;
            return this;
        }

        @Override
        public CommitAgentFileUploadRequest build() {
            return new CommitAgentFileUploadRequest(this);
        } 

    } 

    /**
     * 
     * {@link CommitAgentFileUploadRequest} extends {@link TeaModel}
     *
     * <p>CommitAgentFileUploadRequest</p>
     */
    public static class CommitAgentFileUploadRequestBody extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("receipt")
        @com.aliyun.core.annotation.Validation(required = true)
        private String receipt;

        private CommitAgentFileUploadRequestBody(Builder builder) {
            this.receipt = builder.receipt;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CommitAgentFileUploadRequestBody create() {
            return builder().build();
        }

        /**
         * @return receipt
         */
        public String getReceipt() {
            return this.receipt;
        }

        public static final class Builder {
            private String receipt; 

            private Builder() {
            } 

            private Builder(CommitAgentFileUploadRequestBody model) {
                this.receipt = model.receipt;
            } 

            /**
             * <p>The staging credential of the current upload session. Pass it back as is when submitting the publish request after a direct file upload.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>ref-u1</p>
             */
            public Builder receipt(String receipt) {
                this.receipt = receipt;
                return this;
            }

            public CommitAgentFileUploadRequestBody build() {
                return new CommitAgentFileUploadRequestBody(this);
            } 

        } 

    }
}
