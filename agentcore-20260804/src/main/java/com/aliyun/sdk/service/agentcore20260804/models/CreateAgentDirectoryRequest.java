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
 * {@link CreateAgentDirectoryRequest} extends {@link RequestModel}
 *
 * <p>CreateAgentDirectoryRequest</p>
 */
public class CreateAgentDirectoryRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("agentId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String agentId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    @com.aliyun.core.annotation.Validation(required = true)
    private CreateAgentDirectoryRequestBody body;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("serviceEndpointId")
    private String serviceEndpointId;

    private CreateAgentDirectoryRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
        this.agentId = builder.agentId;
        this.body = builder.body;
        this.serviceEndpointId = builder.serviceEndpointId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateAgentDirectoryRequest create() {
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
     * @return body
     */
    public CreateAgentDirectoryRequestBody getBody() {
        return this.body;
    }

    /**
     * @return serviceEndpointId
     */
    public String getServiceEndpointId() {
        return this.serviceEndpointId;
    }

    public static final class Builder extends Request.Builder<CreateAgentDirectoryRequest, Builder> {
        private String workspaceId; 
        private String agentId; 
        private CreateAgentDirectoryRequestBody body; 
        private String serviceEndpointId; 

        private Builder() {
            super();
        } 

        private Builder(CreateAgentDirectoryRequest request) {
            super(request);
            this.workspaceId = request.workspaceId;
            this.agentId = request.agentId;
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
         * <p>The request parameters for creating an agent file directory.</p>
         * <p>This parameter is required.</p>
         */
        public Builder body(CreateAgentDirectoryRequestBody body) {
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
        public CreateAgentDirectoryRequest build() {
            return new CreateAgentDirectoryRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateAgentDirectoryRequest} extends {@link TeaModel}
     *
     * <p>CreateAgentDirectoryRequest</p>
     */
    public static class CreateAgentDirectoryRequestBody extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("directory")
        @com.aliyun.core.annotation.Validation(required = true)
        private String directory;

        @com.aliyun.core.annotation.NameInMap("name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        private CreateAgentDirectoryRequestBody(Builder builder) {
            this.directory = builder.directory;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CreateAgentDirectoryRequestBody create() {
            return builder().build();
        }

        /**
         * @return directory
         */
        public String getDirectory() {
            return this.directory;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private String directory; 
            private String name; 

            private Builder() {
            } 

            private Builder(CreateAgentDirectoryRequestBody model) {
                this.directory = model.directory;
                this.name = model.name;
            } 

            /**
             * <p>The path of the parent directory in the selected file space. The root directory is /, and subdirectories end with /.</p>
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
             * <p>The name of the new subdirectory, excluding the parent directory path.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>archive</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public CreateAgentDirectoryRequestBody build() {
                return new CreateAgentDirectoryRequestBody(this);
            } 

        } 

    }
}
