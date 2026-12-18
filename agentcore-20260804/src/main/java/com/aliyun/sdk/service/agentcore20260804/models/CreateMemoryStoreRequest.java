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
 * {@link CreateMemoryStoreRequest} extends {@link RequestModel}
 *
 * <p>CreateMemoryStoreRequest</p>
 */
public class CreateMemoryStoreRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    @com.aliyun.core.annotation.Validation(required = true)
    private CreateMemoryStoreRequestBody body;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("clientToken")
    private String clientToken;

    private CreateMemoryStoreRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
        this.body = builder.body;
        this.clientToken = builder.clientToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateMemoryStoreRequest create() {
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
     * @return body
     */
    public CreateMemoryStoreRequestBody getBody() {
        return this.body;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    public static final class Builder extends Request.Builder<CreateMemoryStoreRequest, Builder> {
        private String workspaceId; 
        private CreateMemoryStoreRequestBody body; 
        private String clientToken; 

        private Builder() {
            super();
        } 

        private Builder(CreateMemoryStoreRequest request) {
            super(request);
            this.workspaceId = request.workspaceId;
            this.body = request.body;
            this.clientToken = request.clientToken;
        } 

        /**
         * <p>The ID of the AgentCore workspace.</p>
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
         * <p>The request to create a memory store.</p>
         * <p>This parameter is required.</p>
         */
        public Builder body(CreateMemoryStoreRequestBody body) {
            String bodyShrink = shrink(body, "body", "json");
            this.putBodyParameter("body", bodyShrink);
            this.body = body;
            return this;
        }

        /**
         * <p>The client token.</p>
         * 
         * <strong>example:</strong>
         * <p>memory-store-create-20260909-001</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("clientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        @Override
        public CreateMemoryStoreRequest build() {
            return new CreateMemoryStoreRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateMemoryStoreRequest} extends {@link TeaModel}
     *
     * <p>CreateMemoryStoreRequest</p>
     */
    public static class Encryption extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("keyId")
        private String keyId;

        @com.aliyun.core.annotation.NameInMap("mode")
        private String mode;

        private Encryption(Builder builder) {
            this.keyId = builder.keyId;
            this.mode = builder.mode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Encryption create() {
            return builder().build();
        }

        /**
         * @return keyId
         */
        public String getKeyId() {
            return this.keyId;
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        public static final class Builder {
            private String keyId; 
            private String mode; 

            private Builder() {
            } 

            private Builder(Encryption model) {
                this.keyId = model.keyId;
                this.mode = model.mode;
            } 

            /**
             * <p>The customer key ID.</p>
             * 
             * <strong>example:</strong>
             * <p>key-example</p>
             */
            public Builder keyId(String keyId) {
                this.keyId = keyId;
                return this;
            }

            /**
             * <p>The encryption mode.</p>
             * 
             * <strong>example:</strong>
             * <p>NONE</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            public Encryption build() {
                return new Encryption(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateMemoryStoreRequest} extends {@link TeaModel}
     *
     * <p>CreateMemoryStoreRequest</p>
     */
    public static class Resource extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("agentIds")
        private java.util.List<String> agentIds;

        @com.aliyun.core.annotation.NameInMap("agentNames")
        private java.util.List<String> agentNames;

        @com.aliyun.core.annotation.NameInMap("agentSpace")
        private String agentSpace;

        @com.aliyun.core.annotation.NameInMap("beginTime")
        private String beginTime;

        @com.aliyun.core.annotation.NameInMap("minStepCount")
        private Integer minStepCount;

        @com.aliyun.core.annotation.NameInMap("serviceNames")
        private java.util.List<String> serviceNames;

        private Resource(Builder builder) {
            this.agentIds = builder.agentIds;
            this.agentNames = builder.agentNames;
            this.agentSpace = builder.agentSpace;
            this.beginTime = builder.beginTime;
            this.minStepCount = builder.minStepCount;
            this.serviceNames = builder.serviceNames;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Resource create() {
            return builder().build();
        }

        /**
         * @return agentIds
         */
        public java.util.List<String> getAgentIds() {
            return this.agentIds;
        }

        /**
         * @return agentNames
         */
        public java.util.List<String> getAgentNames() {
            return this.agentNames;
        }

        /**
         * @return agentSpace
         */
        public String getAgentSpace() {
            return this.agentSpace;
        }

        /**
         * @return beginTime
         */
        public String getBeginTime() {
            return this.beginTime;
        }

        /**
         * @return minStepCount
         */
        public Integer getMinStepCount() {
            return this.minStepCount;
        }

        /**
         * @return serviceNames
         */
        public java.util.List<String> getServiceNames() {
            return this.serviceNames;
        }

        public static final class Builder {
            private java.util.List<String> agentIds; 
            private java.util.List<String> agentNames; 
            private String agentSpace; 
            private String beginTime; 
            private Integer minStepCount; 
            private java.util.List<String> serviceNames; 

            private Builder() {
            } 

            private Builder(Resource model) {
                this.agentIds = model.agentIds;
                this.agentNames = model.agentNames;
                this.agentSpace = model.agentSpace;
                this.beginTime = model.beginTime;
                this.minStepCount = model.minStepCount;
                this.serviceNames = model.serviceNames;
            } 

            /**
             * <p>Specifies an exact match for the primary agent name. If this parameter is omitted or an empty array is passed, all agents are imported.</p>
             */
            public Builder agentIds(java.util.List<String> agentIds) {
                this.agentIds = agentIds;
                return this;
            }

            /**
             * <p>Matches any agent name in the trajectory. If this parameter is omitted or an empty array is passed, all agents are matched.</p>
             */
            public Builder agentNames(java.util.List<String> agentNames) {
                this.agentNames = agentNames;
                return this;
            }

            /**
             * <p>Required when source is specified. Enter the name of the AgentLoop space to which the source belongs. The space must be in the same region as the workspace to which the memory store belongs. The system resolves the trajectory storage location in the background.</p>
             * 
             * <strong>example:</strong>
             * <p>support-demo</p>
             */
            public Builder agentSpace(String agentSpace) {
                this.agentSpace = agentSpace;
                return this;
            }

            /**
             * <p>The start time for reading trajectories based on the trajectory reception time, in ISO 8601 format. If this parameter is omitted, the import starts from the creation time of the memory store.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-02T06:00:00Z</p>
             */
            public Builder beginTime(String beginTime) {
                this.beginTime = beginTime;
                return this;
            }

            /**
             * <p>A non-negative integer. If this parameter is omitted, no limit is applied.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder minStepCount(Integer minStepCount) {
                this.minStepCount = minStepCount;
                return this;
            }

            /**
             * <p>Matches any service name. A trailing asterisk (*) is supported in the name. If this parameter is omitted or an empty array is passed, all services are matched.</p>
             */
            public Builder serviceNames(java.util.List<String> serviceNames) {
                this.serviceNames = serviceNames;
                return this;
            }

            public Resource build() {
                return new Resource(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateMemoryStoreRequest} extends {@link TeaModel}
     *
     * <p>CreateMemoryStoreRequest</p>
     */
    public static class Source extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("resource")
        private Resource resource;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private Source(Builder builder) {
            this.resource = builder.resource;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Source create() {
            return builder().build();
        }

        /**
         * @return resource
         */
        public Resource getResource() {
            return this.resource;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Resource resource; 
            private String type; 

            private Builder() {
            } 

            private Builder(Source model) {
                this.resource = model.resource;
                this.type = model.type;
            } 

            /**
             * <p>Required when source is specified. Select an AgentLoop AgentSpace and trajectory filter conditions.</p>
             */
            public Builder resource(Resource resource) {
                this.resource = resource;
                return this;
            }

            /**
             * <p>Required when source is specified. Set the value to TRAJECTORY, which indicates that AgentLoop trajectories are imported.</p>
             * 
             * <strong>example:</strong>
             * <p>TRAJECTORY</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Source build() {
                return new Source(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateMemoryStoreRequest} extends {@link TeaModel}
     *
     * <p>CreateMemoryStoreRequest</p>
     */
    public static class CreateMemoryStoreRequestBody extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("encryption")
        private Encryption encryption;

        @com.aliyun.core.annotation.NameInMap("extractInstructions")
        private String extractInstructions;

        @com.aliyun.core.annotation.NameInMap("memoryStoreName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String memoryStoreName;

        @com.aliyun.core.annotation.NameInMap("source")
        private Source source;

        private CreateMemoryStoreRequestBody(Builder builder) {
            this.description = builder.description;
            this.encryption = builder.encryption;
            this.extractInstructions = builder.extractInstructions;
            this.memoryStoreName = builder.memoryStoreName;
            this.source = builder.source;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CreateMemoryStoreRequestBody create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return encryption
         */
        public Encryption getEncryption() {
            return this.encryption;
        }

        /**
         * @return extractInstructions
         */
        public String getExtractInstructions() {
            return this.extractInstructions;
        }

        /**
         * @return memoryStoreName
         */
        public String getMemoryStoreName() {
            return this.memoryStoreName;
        }

        /**
         * @return source
         */
        public Source getSource() {
            return this.source;
        }

        public static final class Builder {
            private String description; 
            private Encryption encryption; 
            private String extractInstructions; 
            private String memoryStoreName; 
            private Source source; 

            private Builder() {
            } 

            private Builder(CreateMemoryStoreRequestBody model) {
                this.description = model.description;
                this.encryption = model.encryption;
                this.extractInstructions = model.extractInstructions;
                this.memoryStoreName = model.memoryStoreName;
                this.source = model.source;
            } 

            /**
             * <p>The description of the memory store. The description can be up to 1,024 characters in length.</p>
             * 
             * <strong>example:</strong>
             * <p>Used to store long-term user preferences</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The data encryption settings.</p>
             */
            public Builder encryption(Encryption encryption) {
                this.encryption = encryption;
                return this;
            }

            /**
             * <p>The custom extraction instructions. The instructions can be up to 4,096 characters in length.</p>
             * 
             * <strong>example:</strong>
             * <p>Extract only long-term preferences explicitly expressed by the user</p>
             */
            public Builder extractInstructions(String extractInstructions) {
                this.extractInstructions = extractInstructions;
                return this;
            }

            /**
             * <p>The name of the memory store. The name must be 1 to 64 characters in length and can contain only lowercase letters, digits, and hyphens (-). The name cannot be modified after creation.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>customer-memory</p>
             */
            public Builder memoryStoreName(String memoryStoreName) {
                this.memoryStoreName = memoryStoreName;
                return this;
            }

            /**
             * <p>Optional. Select an AgentLoop AgentSpace in the same region as the memory store. The system continuously imports trajectories in the background based on the configuration.</p>
             */
            public Builder source(Source source) {
                this.source = source;
                return this;
            }

            public CreateMemoryStoreRequestBody build() {
                return new CreateMemoryStoreRequestBody(this);
            } 

        } 

    }
}
