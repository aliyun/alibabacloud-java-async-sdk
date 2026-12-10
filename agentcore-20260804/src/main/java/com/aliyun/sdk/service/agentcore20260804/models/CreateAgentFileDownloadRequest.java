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
 * {@link CreateAgentFileDownloadRequest} extends {@link RequestModel}
 *
 * <p>CreateAgentFileDownloadRequest</p>
 */
public class CreateAgentFileDownloadRequest extends Request {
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
    private CreateAgentFileDownloadRequestBody body;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("serviceEndpointId")
    private String serviceEndpointId;

    private CreateAgentFileDownloadRequest(Builder builder) {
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

    public static CreateAgentFileDownloadRequest create() {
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
    public CreateAgentFileDownloadRequestBody getBody() {
        return this.body;
    }

    /**
     * @return serviceEndpointId
     */
    public String getServiceEndpointId() {
        return this.serviceEndpointId;
    }

    public static final class Builder extends Request.Builder<CreateAgentFileDownloadRequest, Builder> {
        private String workspaceId; 
        private String agentId; 
        private String idempotencyKey; 
        private CreateAgentFileDownloadRequestBody body; 
        private String serviceEndpointId; 

        private Builder() {
            super();
        } 

        private Builder(CreateAgentFileDownloadRequest request) {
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
         * <p>The ID of the agent whose files are to be managed.</p>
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
         * <p>The idempotency key for the operation. To retry a timed-out request, reuse the original key and parameters.</p>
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
         * <p>The request parameters for requesting the download of agent files.</p>
         * <p>This parameter is required.</p>
         */
        public Builder body(CreateAgentFileDownloadRequestBody body) {
            String bodyShrink = shrink(body, "body", "json");
            this.putBodyParameter("body", bodyShrink);
            this.body = body;
            return this;
        }

        /**
         * <p>The optional service endpoint ID. If omitted, the workspace of the current agent is selected. If specified, the file space of the endpoint is selected.</p>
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
        public CreateAgentFileDownloadRequest build() {
            return new CreateAgentFileDownloadRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateAgentFileDownloadRequest} extends {@link TeaModel}
     *
     * <p>CreateAgentFileDownloadRequest</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("kind")
        @com.aliyun.core.annotation.Validation(required = true)
        private String kind;

        @com.aliyun.core.annotation.NameInMap("path")
        @com.aliyun.core.annotation.Validation(required = true)
        private String path;

        private Items(Builder builder) {
            this.kind = builder.kind;
            this.path = builder.path;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return kind
         */
        public String getKind() {
            return this.kind;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        public static final class Builder {
            private String kind; 
            private String path; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.kind = model.kind;
                this.path = model.path;
            } 

            /**
             * <p>The type of the item. FILE indicates a file, and DIRECTORY indicates a directory.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>FILE</p>
             */
            public Builder kind(String kind) {
                this.kind = kind;
                return this;
            }

            /**
             * <p>The path of the item in the selected file space. Directory paths must end with a forward slash (/).</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>/data/notes.txt</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateAgentFileDownloadRequest} extends {@link TeaModel}
     *
     * <p>CreateAgentFileDownloadRequest</p>
     */
    public static class CreateAgentFileDownloadRequestBody extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("items")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<Items> items;

        private CreateAgentFileDownloadRequestBody(Builder builder) {
            this.items = builder.items;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CreateAgentFileDownloadRequestBody create() {
            return builder().build();
        }

        /**
         * @return items
         */
        public java.util.List<Items> getItems() {
            return this.items;
        }

        public static final class Builder {
            private java.util.List<Items> items; 

            private Builder() {
            } 

            private Builder(CreateAgentFileDownloadRequestBody model) {
                this.items = model.items;
            } 

            /**
             * <p>The items selected for this operation. At least one item is required. If a directory is selected, all its descendants are included.</p>
             * <p>This parameter is required.</p>
             */
            public Builder items(java.util.List<Items> items) {
                this.items = items;
                return this;
            }

            public CreateAgentFileDownloadRequestBody build() {
                return new CreateAgentFileDownloadRequestBody(this);
            } 

        } 

    }
}
