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

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("resourceGroupId")
    private String resourceGroupId;

    private CreateWorkspaceRequest(Builder builder) {
        super(builder);
        this.body = builder.body;
        this.clientToken = builder.clientToken;
        this.regionId = builder.regionId;
        this.resourceGroupId = builder.resourceGroupId;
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

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public static final class Builder extends Request.Builder<CreateWorkspaceRequest, Builder> {
        private CreateWorkspaceRequestBody body; 
        private String clientToken; 
        private String regionId; 
        private String resourceGroupId; 

        private Builder() {
            super();
        } 

        private Builder(CreateWorkspaceRequest request) {
            super(request);
            this.body = request.body;
            this.clientToken = request.clientToken;
            this.regionId = request.regionId;
            this.resourceGroupId = request.resourceGroupId;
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

        /**
         * <p>The ID of the region where the workspace is located.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("regionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>Specifies the resource group to which the workspace belongs when it is created. If this parameter is omitted, the default resource group of the account is used.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfm1234567890</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.putQueryParameter("resourceGroupId", resourceGroupId);
            this.resourceGroupId = resourceGroupId;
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
        @com.aliyun.core.annotation.NameInMap("egressSecurityGroupId")
        private String egressSecurityGroupId;

        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("ingressSecurityGroupId")
        private String ingressSecurityGroupId;

        @com.aliyun.core.annotation.NameInMap("vSwitchIds")
        private java.util.List<String> vSwitchIds;

        @com.aliyun.core.annotation.NameInMap("vpcId")
        private String vpcId;

        private Vpc(Builder builder) {
            this.egressSecurityGroupId = builder.egressSecurityGroupId;
            this.enabled = builder.enabled;
            this.ingressSecurityGroupId = builder.ingressSecurityGroupId;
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
         * @return egressSecurityGroupId
         */
        public String getEgressSecurityGroupId() {
            return this.egressSecurityGroupId;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return ingressSecurityGroupId
         */
        public String getIngressSecurityGroupId() {
            return this.ingressSecurityGroupId;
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
            private String egressSecurityGroupId; 
            private Boolean enabled; 
            private String ingressSecurityGroupId; 
            private java.util.List<String> vSwitchIds; 
            private String vpcId; 

            private Builder() {
            } 

            private Builder(Vpc model) {
                this.egressSecurityGroupId = model.egressSecurityGroupId;
                this.enabled = model.enabled;
                this.ingressSecurityGroupId = model.ingressSecurityGroupId;
                this.vSwitchIds = model.vSwitchIds;
                this.vpcId = model.vpcId;
            } 

            /**
             * <p>The ID of the security group bound to the egress direction of the user VPC. If this parameter is omitted, the platform creates an exclusive common egress security group for the workspace in the VPC. If this parameter is specified, the system verifies that the security group exists and matches the tenant, region, and VPC of the workspace. Otherwise, InvalidParameter is returned. The ingress and egress directions are independent of each other, and the same security group ID can be specified for both directions.</p>
             * 
             * <strong>example:</strong>
             * <p>sg-bp1234567890</p>
             */
            public Builder egressSecurityGroupId(String egressSecurityGroupId) {
                this.egressSecurityGroupId = egressSecurityGroupId;
                return this;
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
             * <p>The ID of the security group bound to the ingress direction of the user VPC. If this parameter is omitted, the platform creates an exclusive common ingress security group for the workspace, which is bound to the dedicated endpoint of the workspace when the VPC ingress is enabled. If this parameter is specified, the system verifies that the security group exists and matches the tenant, region, and VPC of the workspace. Otherwise, InvalidParameter is returned. If the workspace is bound to a VPC but the ingress is not enabled, you can save the ingress security group selection first, and the endpoint is allocated when the ingress is enabled. The ingress and egress directions are independent of each other, and the same security group ID can be specified for both directions.</p>
             * 
             * <strong>example:</strong>
             * <p>sg-bp1234567890</p>
             */
            public Builder ingressSecurityGroupId(String ingressSecurityGroupId) {
                this.ingressSecurityGroupId = ingressSecurityGroupId;
                return this;
            }

            /**
             * <p>The list of vSwitch IDs. When the VPC network is enabled, the list must contain at least one vSwitch, and all vSwitches must belong to the VPC specified by VpcId.</p>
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
             * <p>Specifies whether to enable private network ingress access. If this parameter is set to true, a VPC must be bound. If this parameter is not specified, the default value is false.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder privateIngressEnabled(Boolean privateIngressEnabled) {
                this.privateIngressEnabled = privateIngressEnabled;
                return this;
            }

            /**
             * <p>Specifies whether to allow public network egress access from the platform. If this parameter is not specified, the default value is true. This parameter only controls whether the latest versions of managed and custom agents use the public network egress of the platform. It does not control fixed historical versions, model or MCP proxy egress, or the public network egress of the user VPC.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder publicEgressEnabled(Boolean publicEgressEnabled) {
                this.publicEgressEnabled = publicEgressEnabled;
                return this;
            }

            /**
             * <p>Specifies whether to allow public network ingress access. If this parameter is not specified, the default value is true. If this parameter is set to false, the public network entrances of all agent endpoints in the workspace are closed. If this parameter is set to true again, the original public network entrances are restored. INNER_DIRECT and user VPC entrances are not affected. Collaboration and Element Web entrances are not controlled by this parameter. If this parameter is set to false, the workspace VPC must be enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder publicIngressEnabled(Boolean publicIngressEnabled) {
                this.publicIngressEnabled = publicIngressEnabled;
                return this;
            }

            /**
             * <p>The VPC network configuration of the user.</p>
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
             * <p>The name of the existing AgentSpace of the user. If this parameter is specified, the workspace is directly bound to the AgentSpace without creating a new one. The CloudMonitor workspace to which the AgentSpace belongs is subject to the server-side reverse lookup result, and the CmsWorkspace parameter does not need to be verified. When the workspace is deleted, it is only unbound, and the AgentSpace is not deleted. The AgentSpace must match the current account and region, and the associated CloudMonitor workspace must be obtained through reverse lookup. Otherwise, InvalidParameter is returned.</p>
             * 
             * <strong>example:</strong>
             * <p>my-agent-space</p>
             */
            public Builder agentSpace(String agentSpace) {
                this.agentSpace = agentSpace;
                return this;
            }

            /**
             * <p>The name of the existing CloudMonitor workspace of the user. If this parameter is specified, the workspace is bound to the CloudMonitor workspace, and the platform does not create a new one. When the workspace is deleted, it is only unbound, and the CloudMonitor workspace is not deleted. The CloudMonitor workspace must match the current account and region. Otherwise, InvalidParameter is returned.</p>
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
             * <p>The optional JSON string of the workspace skill security scan policy. If this parameter is omitted, the existing compatibility behavior is maintained.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;enabled&quot;:false,&quot;minBlockRiskLevel&quot;:&quot;medium&quot;,&quot;maxSkipRatio&quot;:0.8}</p>
             */
            public Builder scanPolicy(String scanPolicy) {
                this.scanPolicy = scanPolicy;
                return this;
            }

            /**
             * <p>The storage type of the workspace. PLATFORM indicates platform-managed storage, and PRIVATE indicates user-owned private Object Storage Service (OSS) storage.</p>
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
