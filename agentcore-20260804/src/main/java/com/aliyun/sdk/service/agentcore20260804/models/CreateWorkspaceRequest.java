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
 * {@link CreateWorkspaceRequest} extends {@link RequestModel}
 *
 * <p>CreateWorkspaceRequest</p>
 */
public class CreateWorkspaceRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    private CreateWorkspaceRequestBody body;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("clientToken")
    private String clientToken;

    private CreateWorkspaceRequest(Builder builder) {
        super(builder);
        this.body = builder.body;
        this.clientToken = builder.clientToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateWorkspaceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return body
     */
    public CreateWorkspaceRequestBody getBody() {
        return this.body;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    public static final class Builder extends Request.Builder<CreateWorkspaceRequest, Builder> {
        private CreateWorkspaceRequestBody body; 
        private String clientToken; 

        private Builder() {
            super();
        } 

        private Builder(CreateWorkspaceRequest request) {
            super(request);
            this.body = request.body;
            this.clientToken = request.clientToken;
        } 

        /**
         * <p>The request body for creating a workspace.</p>
         */
        public Builder body(CreateWorkspaceRequestBody body) {
            String bodyShrink = shrink(body, "body", "json");
            this.putBodyParameter("body", bodyShrink);
            this.body = body;
            return this;
        }

        /**
         * <p>The client idempotency token.</p>
         * 
         * <strong>example:</strong>
         * <p>workspace-create-20260805-001</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("clientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        @Override
        public CreateWorkspaceRequest build() {
            return new CreateWorkspaceRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateWorkspaceRequest} extends {@link TeaModel}
     *
     * <p>CreateWorkspaceRequest</p>
     */
    public static class Vpc extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("vSwitchIds")
        private java.util.List<String> vSwitchIds;

        @com.aliyun.core.annotation.NameInMap("vpcId")
        private String vpcId;

        private Vpc(Builder builder) {
            this.enabled = builder.enabled;
            this.vSwitchIds = builder.vSwitchIds;
            this.vpcId = builder.vpcId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Vpc create() {
            return builder().build();
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return vSwitchIds
         */
        public java.util.List<String> getVSwitchIds() {
            return this.vSwitchIds;
        }

        /**
         * @return vpcId
         */
        public String getVpcId() {
            return this.vpcId;
        }

        public static final class Builder {
            private Boolean enabled; 
            private java.util.List<String> vSwitchIds; 
            private String vpcId; 

            private Builder() {
            } 

            private Builder(Vpc model) {
                this.enabled = model.enabled;
                this.vSwitchIds = model.vSwitchIds;
                this.vpcId = model.vpcId;
            } 

            /**
             * <p>Specifies whether to enable the VPC network.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The list of vSwitch IDs. When the VPC network is enabled, at least one vSwitch must be included, and all vSwitches must belong to the VPC specified by VpcId.</p>
             */
            public Builder vSwitchIds(java.util.List<String> vSwitchIds) {
                this.vSwitchIds = vSwitchIds;
                return this;
            }

            /**
             * <p>The ID of the user VPC.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-bp1234567890</p>
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
                return this;
            }

            public Vpc build() {
                return new Vpc(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateWorkspaceRequest} extends {@link TeaModel}
     *
     * <p>CreateWorkspaceRequest</p>
     */
    public static class NetworkConfiguration extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("privateIngressEnabled")
        private Boolean privateIngressEnabled;

        @com.aliyun.core.annotation.NameInMap("publicEgressEnabled")
        private Boolean publicEgressEnabled;

        @com.aliyun.core.annotation.NameInMap("publicIngressEnabled")
        private Boolean publicIngressEnabled;

        @com.aliyun.core.annotation.NameInMap("vpc")
        private Vpc vpc;

        private NetworkConfiguration(Builder builder) {
            this.privateIngressEnabled = builder.privateIngressEnabled;
            this.publicEgressEnabled = builder.publicEgressEnabled;
            this.publicIngressEnabled = builder.publicIngressEnabled;
            this.vpc = builder.vpc;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NetworkConfiguration create() {
            return builder().build();
        }

        /**
         * @return privateIngressEnabled
         */
        public Boolean getPrivateIngressEnabled() {
            return this.privateIngressEnabled;
        }

        /**
         * @return publicEgressEnabled
         */
        public Boolean getPublicEgressEnabled() {
            return this.publicEgressEnabled;
        }

        /**
         * @return publicIngressEnabled
         */
        public Boolean getPublicIngressEnabled() {
            return this.publicIngressEnabled;
        }

        /**
         * @return vpc
         */
        public Vpc getVpc() {
            return this.vpc;
        }

        public static final class Builder {
            private Boolean privateIngressEnabled; 
            private Boolean publicEgressEnabled; 
            private Boolean publicIngressEnabled; 
            private Vpc vpc; 

            private Builder() {
            } 

            private Builder(NetworkConfiguration model) {
                this.privateIngressEnabled = model.privateIngressEnabled;
                this.publicEgressEnabled = model.publicEgressEnabled;
                this.publicIngressEnabled = model.publicIngressEnabled;
                this.vpc = model.vpc;
            } 

            /**
             * <p>Specifies whether to enable private ingress access. If enabled, a VPC must be bound. If not specified, the default value is false.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder privateIngressEnabled(Boolean privateIngressEnabled) {
                this.privateIngressEnabled = privateIngressEnabled;
                return this;
            }

            /**
             * <p>Specifies whether to allow public egress access from the platform. If not specified, the default value is true. This parameter only controls whether the latest versions of managed and custom agents use the platform public egress. It does not control fixed historical versions, model or MCP proxy egress, or the public egress of the user VPC.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder publicEgressEnabled(Boolean publicEgressEnabled) {
                this.publicEgressEnabled = publicEgressEnabled;
                return this;
            }

            /**
             * <p>Specifies whether to allow public ingress access. If not specified, the default value is true. If set to false, the public ingress for all agent endpoints in the workspace is disabled. If set to true again, the original public ingress is restored. INNER_DIRECT and user VPC ingress are not affected. Collaboration and Element Web ingress are not controlled by this parameter. If set to false, the workspace VPC must be enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder publicIngressEnabled(Boolean publicIngressEnabled) {
                this.publicIngressEnabled = publicIngressEnabled;
                return this;
            }

            /**
             * <p>The user VPC network configuration.</p>
             */
            public Builder vpc(Vpc vpc) {
                this.vpc = vpc;
                return this;
            }

            public NetworkConfiguration build() {
                return new NetworkConfiguration(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateWorkspaceRequest} extends {@link TeaModel}
     *
     * <p>CreateWorkspaceRequest</p>
     */
    public static class CreateWorkspaceRequestBody extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("agentSpace")
        private String agentSpace;

        @com.aliyun.core.annotation.NameInMap("cmsWorkspace")
        private String cmsWorkspace;

        @com.aliyun.core.annotation.NameInMap("name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("networkConfiguration")
        private NetworkConfiguration networkConfiguration;

        @com.aliyun.core.annotation.NameInMap("scanPolicy")
        private String scanPolicy;

        @com.aliyun.core.annotation.NameInMap("storageType")
        private String storageType;

        private CreateWorkspaceRequestBody(Builder builder) {
            this.agentSpace = builder.agentSpace;
            this.cmsWorkspace = builder.cmsWorkspace;
            this.name = builder.name;
            this.networkConfiguration = builder.networkConfiguration;
            this.scanPolicy = builder.scanPolicy;
            this.storageType = builder.storageType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CreateWorkspaceRequestBody create() {
            return builder().build();
        }

        /**
         * @return agentSpace
         */
        public String getAgentSpace() {
            return this.agentSpace;
        }

        /**
         * @return cmsWorkspace
         */
        public String getCmsWorkspace() {
            return this.cmsWorkspace;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return networkConfiguration
         */
        public NetworkConfiguration getNetworkConfiguration() {
            return this.networkConfiguration;
        }

        /**
         * @return scanPolicy
         */
        public String getScanPolicy() {
            return this.scanPolicy;
        }

        /**
         * @return storageType
         */
        public String getStorageType() {
            return this.storageType;
        }

        public static final class Builder {
            private String agentSpace; 
            private String cmsWorkspace; 
            private String name; 
            private NetworkConfiguration networkConfiguration; 
            private String scanPolicy; 
            private String storageType; 

            private Builder() {
            } 

            private Builder(CreateWorkspaceRequestBody model) {
                this.agentSpace = model.agentSpace;
                this.cmsWorkspace = model.cmsWorkspace;
                this.name = model.name;
                this.networkConfiguration = model.networkConfiguration;
                this.scanPolicy = model.scanPolicy;
                this.storageType = model.storageType;
            } 

            /**
             * <p>If specified, the workspace is directly bound to this AgentSpace, and a new one is not created. The CMS workspace it belongs to is determined by the server reverse lookup result, and CmsWorkspace validation is not required. When the workspace is deleted, it is only unbound, and the AgentSpace is not deleted. The value must match the current account and region, and the reverse lookup must find the associated CMS workspace. Otherwise, InvalidParameter is returned.</p>
             * 
             * <strong>example:</strong>
             * <p>my-agent-space</p>
             */
            public Builder agentSpace(String agentSpace) {
                this.agentSpace = agentSpace;
                return this;
            }

            /**
             * <p>If specified, the workspace is bound to this CMS workspace, and the platform does not create a new one. When the workspace is deleted, it is only unbound, and the CMS workspace is not deleted. The value must match the current account and region. Otherwise, InvalidParameter is returned.</p>
             * 
             * <strong>example:</strong>
             * <p>my-cms-workspace</p>
             */
            public Builder cmsWorkspace(String cmsWorkspace) {
                this.cmsWorkspace = cmsWorkspace;
                return this;
            }

            /**
             * <p>The name of the workspace.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>production-agents</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The network configuration of the workspace.</p>
             */
            public Builder networkConfiguration(NetworkConfiguration networkConfiguration) {
                this.networkConfiguration = networkConfiguration;
                return this;
            }

            /**
             * <p>The optional JSON string of the workspace skill security scan policy. If omitted, the existing compatibility behavior is maintained.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;enabled&quot;:false,&quot;minBlockRiskLevel&quot;:&quot;medium&quot;,&quot;maxSkipRatio&quot;:0.8}</p>
             */
            public Builder scanPolicy(String scanPolicy) {
                this.scanPolicy = scanPolicy;
                return this;
            }

            /**
             * <p>The workspace storage type. PLATFORM indicates platform-managed storage, and PRIVATE indicates user-owned private OSS storage.</p>
             * 
             * <strong>example:</strong>
             * <p>PRIVATE</p>
             */
            public Builder storageType(String storageType) {
                this.storageType = storageType;
                return this;
            }

            public CreateWorkspaceRequestBody build() {
                return new CreateWorkspaceRequestBody(this);
            } 

        } 

    }
}
