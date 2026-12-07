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
 * {@link CreateAgentFileUploadRequest} extends {@link RequestModel}
 *
 * <p>CreateAgentFileUploadRequest</p>
 */
public class CreateAgentFileUploadRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("agentId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String agentId;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("Idempotency-Key")
    @com.aliyun.core.annotation.Validation(required = true)
    private String idempotencyKey;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    @com.aliyun.core.annotation.Validation(required = true)
    private CreateAgentFileUploadRequestBody body;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("serviceEndpointId")
    private String serviceEndpointId;

    private CreateAgentFileUploadRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
        this.agentId = builder.agentId;
        this.idempotencyKey = builder.idempotencyKey;
        this.body = builder.body;
        this.serviceEndpointId = builder.serviceEndpointId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateAgentFileUploadRequest create() {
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
     * @return idempotencyKey
     */
    public String getIdempotencyKey() {
        return this.idempotencyKey;
    }

    /**
     * @return body
     */
    public CreateAgentFileUploadRequestBody getBody() {
        return this.body;
    }

    /**
     * @return serviceEndpointId
     */
    public String getServiceEndpointId() {
        return this.serviceEndpointId;
    }

    public static final class Builder extends Request.Builder<CreateAgentFileUploadRequest, Builder> {
        private String workspaceId; 
        private String agentId; 
        private String idempotencyKey; 
        private CreateAgentFileUploadRequestBody body; 
        private String serviceEndpointId; 

        private Builder() {
            super();
        } 

        private Builder(CreateAgentFileUploadRequest request) {
            super(request);
            this.workspaceId = request.workspaceId;
            this.agentId = request.agentId;
            this.idempotencyKey = request.idempotencyKey;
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
         * <p>The ID of the agent that manages the files.</p>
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
         * <p>The idempotency key for this operation. When retrying a timed-out request, reuse the original key and parameters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>file-op-01</p>
         */
        public Builder idempotencyKey(String idempotencyKey) {
            this.putHeaderParameter("Idempotency-Key", idempotencyKey);
            this.idempotencyKey = idempotencyKey;
            return this;
        }

        /**
         * <p>The request parameters for initiating an agent file upload.</p>
         * <p>This parameter is required.</p>
         */
        public Builder body(CreateAgentFileUploadRequestBody body) {
            String bodyShrink = shrink(body, "body", "json");
            this.putBodyParameter("body", bodyShrink);
            this.body = body;
            return this;
        }

        /**
         * <p>The optional service endpoint ID. If omitted, the workspace of the current agent is selected. If provided, the file space of the specified endpoint is selected.</p>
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
        public CreateAgentFileUploadRequest build() {
            return new CreateAgentFileUploadRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateAgentFileUploadRequest} extends {@link TeaModel}
     *
     * <p>CreateAgentFileUploadRequest</p>
     */
    public static class Files extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("clientFileId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String clientFileId;

        @com.aliyun.core.annotation.NameInMap("name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("sizeBytes")
        @com.aliyun.core.annotation.Validation(required = true, maximum = 5000000000D)
        private Long sizeBytes;

        private Files(Builder builder) {
            this.clientFileId = builder.clientFileId;
            this.name = builder.name;
            this.sizeBytes = builder.sizeBytes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Files create() {
            return builder().build();
        }

        /**
         * @return clientFileId
         */
        public String getClientFileId() {
            return this.clientFileId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return sizeBytes
         */
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

        public static final class Builder {
            private String clientFileId; 
            private String name; 
            private Long sizeBytes; 

            private Builder() {
            } 

            private Builder(Files model) {
                this.clientFileId = model.clientFileId;
                this.name = model.name;
                this.sizeBytes = model.sizeBytes;
            } 

            /**
             * <p>The unique identifier assigned to the file by the caller in this upload batch. This ID is used to match the returned upload session.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>f1</p>
             */
            public Builder clientFileId(String clientFileId) {
                this.clientFileId = clientFileId;
                return this;
            }

            /**
             * <p>The name of the file to upload.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>notes.txt</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The size of the file in bytes. A single file can be 0 to 5,000,000,000 bytes.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>256</p>
             */
            public Builder sizeBytes(Long sizeBytes) {
                this.sizeBytes = sizeBytes;
                return this;
            }

            public Files build() {
                return new Files(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateAgentFileUploadRequest} extends {@link TeaModel}
     *
     * <p>CreateAgentFileUploadRequest</p>
     */
    public static class CreateAgentFileUploadRequestBody extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("directory")
        @com.aliyun.core.annotation.Validation(required = true)
        private String directory;

        @com.aliyun.core.annotation.NameInMap("files")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<Files> files;

        private CreateAgentFileUploadRequestBody(Builder builder) {
            this.directory = builder.directory;
            this.files = builder.files;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CreateAgentFileUploadRequestBody create() {
            return builder().build();
        }

        /**
         * @return directory
         */
        public String getDirectory() {
            return this.directory;
        }

        /**
         * @return files
         */
        public java.util.List<Files> getFiles() {
            return this.files;
        }

        public static final class Builder {
            private String directory; 
            private java.util.List<Files> files; 

            private Builder() {
            } 

            private Builder(CreateAgentFileUploadRequestBody model) {
                this.directory = model.directory;
                this.files = model.files;
            } 

            /**
             * <p>The path of the parent directory in the selected file space. The root directory is /, and subdirectories must end with /.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>/data/</p>
             */
            public Builder directory(String directory) {
                this.directory = directory;
                return this;
            }

            /**
             * <p>The list of files to upload. Specify one item for a single file or multiple items for batch upload.</p>
             * <p>This parameter is required.</p>
             */
            public Builder files(java.util.List<Files> files) {
                this.files = files;
                return this;
            }

            public CreateAgentFileUploadRequestBody build() {
                return new CreateAgentFileUploadRequestBody(this);
            } 

        } 

    }
}
