// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataworks_public20240518.models;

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
 * {@link CreateProcessDefinitionRequest} extends {@link RequestModel}
 *
 * <p>CreateProcessDefinitionRequest</p>
 */
public class CreateProcessDefinitionRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ApprovalNodes")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<ApprovalNodes> approvalNodes;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Description")
    @com.aliyun.core.annotation.Validation(required = true)
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Enabled")
    private Boolean enabled;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("NotificationServices")
    private java.util.List<NotificationServices> notificationServices;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RuleConditions")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<RuleConditions> ruleConditions;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SubType")
    private String subType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Type")
    private String type;

    private CreateProcessDefinitionRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.approvalNodes = builder.approvalNodes;
        this.clientToken = builder.clientToken;
        this.description = builder.description;
        this.enabled = builder.enabled;
        this.name = builder.name;
        this.notificationServices = builder.notificationServices;
        this.ruleConditions = builder.ruleConditions;
        this.subType = builder.subType;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateProcessDefinitionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return approvalNodes
     */
    public java.util.List<ApprovalNodes> getApprovalNodes() {
        return this.approvalNodes;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return enabled
     */
    public Boolean getEnabled() {
        return this.enabled;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return notificationServices
     */
    public java.util.List<NotificationServices> getNotificationServices() {
        return this.notificationServices;
    }

    /**
     * @return ruleConditions
     */
    public java.util.List<RuleConditions> getRuleConditions() {
        return this.ruleConditions;
    }

    /**
     * @return subType
     */
    public String getSubType() {
        return this.subType;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder extends Request.Builder<CreateProcessDefinitionRequest, Builder> {
        private String regionId; 
        private java.util.List<ApprovalNodes> approvalNodes; 
        private String clientToken; 
        private String description; 
        private Boolean enabled; 
        private String name; 
        private java.util.List<NotificationServices> notificationServices; 
        private java.util.List<RuleConditions> ruleConditions; 
        private String subType; 
        private String type; 

        private Builder() {
            super();
        } 

        private Builder(CreateProcessDefinitionRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.approvalNodes = request.approvalNodes;
            this.clientToken = request.clientToken;
            this.description = request.description;
            this.enabled = request.enabled;
            this.name = request.name;
            this.notificationServices = request.notificationServices;
            this.ruleConditions = request.ruleConditions;
            this.subType = request.subType;
            this.type = request.type;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The list of approval nodes.</p>
         * <p>This parameter is required.</p>
         */
        public Builder approvalNodes(java.util.List<ApprovalNodes> approvalNodes) {
            String approvalNodesShrink = shrink(approvalNodes, "ApprovalNodes", "json");
            this.putBodyParameter("ApprovalNodes", approvalNodesShrink);
            this.approvalNodes = approvalNodes;
            return this;
        }

        /**
         * <p>The client token that is used to ensure idempotence. Use a UUID.</p>
         * 
         * <strong>example:</strong>
         * <p>0000-ABCD-EFG****</p>
         */
        public Builder clientToken(String clientToken) {
            this.putBodyParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The description of the process definition.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>This is a sample policy</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>Specifies whether to enable the process definition.</p>
         */
        public Builder enabled(Boolean enabled) {
            this.putBodyParameter("Enabled", enabled);
            this.enabled = enabled;
            return this;
        }

        /**
         * <p>The name of the process definition.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>My approval policy</p>
         */
        public Builder name(String name) {
            this.putBodyParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The notification service declarations.</p>
         */
        public Builder notificationServices(java.util.List<NotificationServices> notificationServices) {
            String notificationServicesShrink = shrink(notificationServices, "NotificationServices", "json");
            this.putBodyParameter("NotificationServices", notificationServicesShrink);
            this.notificationServices = notificationServices;
            return this;
        }

        /**
         * <p>The list of rule conditions.</p>
         * <p>This parameter is required.</p>
         */
        public Builder ruleConditions(java.util.List<RuleConditions> ruleConditions) {
            String ruleConditionsShrink = shrink(ruleConditions, "RuleConditions", "json");
            this.putBodyParameter("RuleConditions", ruleConditionsShrink);
            this.ruleConditions = ruleConditions;
            return this;
        }

        /**
         * <p>The subtype. Valid values:</p>
         * <ul>
         * <li>Table</li>
         * <li>Column</li>
         * <li>Database</li>
         * <li>Schema</li>
         * <li>Default</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Table</p>
         */
        public Builder subType(String subType) {
            this.putBodyParameter("SubType", subType);
            this.subType = subType;
            return this;
        }

        /**
         * <p>The type of the process definition. Valid values:</p>
         * <ol>
         * <li>MaxCompute</li>
         * <li>DataService</li>
         * <li>Extension</li>
         * <li>Hologres</li>
         * </ol>
         * 
         * <strong>example:</strong>
         * <p>Extension</p>
         */
        public Builder type(String type) {
            this.putBodyParameter("Type", type);
            this.type = type;
            return this;
        }

        @Override
        public CreateProcessDefinitionRequest build() {
            return new CreateProcessDefinitionRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateProcessDefinitionRequest} extends {@link TeaModel}
     *
     * <p>CreateProcessDefinitionRequest</p>
     */
    public static class ApprovalNodes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccountType")
        private String accountType;

        @com.aliyun.core.annotation.NameInMap("Assignees")
        private java.util.List<String> assignees;

        @com.aliyun.core.annotation.NameInMap("ExtensionProperties")
        private java.util.Map<String, ?> extensionProperties;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        private ApprovalNodes(Builder builder) {
            this.accountType = builder.accountType;
            this.assignees = builder.assignees;
            this.extensionProperties = builder.extensionProperties;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ApprovalNodes create() {
            return builder().build();
        }

        /**
         * @return accountType
         */
        public String getAccountType() {
            return this.accountType;
        }

        /**
         * @return assignees
         */
        public java.util.List<String> getAssignees() {
            return this.assignees;
        }

        /**
         * @return extensionProperties
         */
        public java.util.Map<String, ?> getExtensionProperties() {
            return this.extensionProperties;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private String accountType; 
            private java.util.List<String> assignees; 
            private java.util.Map<String, ?> extensionProperties; 
            private String name; 

            private Builder() {
            } 

            private Builder(ApprovalNodes model) {
                this.accountType = model.accountType;
                this.assignees = model.assignees;
                this.extensionProperties = model.extensionProperties;
                this.name = model.name;
            } 

            /**
             * <p>The node approver type. Valid values:</p>
             * <ul>
             * <li>DataWorksProjectRole: workspace role</li>
             * <li>DataWorksProjectMember: workspace member</li>
             * <li>TableAdministrator: table owner</li>
             * <li>TableOrProjectAdministrator: table or workspace administrator</li>
             * <li>AliyunResourceOwner: Alibaba Cloud account</li>
             * <li>MaxComputeRole: MaxCompute administrator</li>
             * <li>DLFAdmin: DlfLegacy administrator</li>
             * <li>DLFNextAdmin: DLFNext administrator</li>
             * <li>TenantRole: tenant role</li>
             * <li>EmrAdministrator: EMR administrator</li>
             * <li>LindormAdministrator: Lindorm administrator</li>
             * <li>AliyunRamUser: RAM user</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>TableOrProjectAdministrator</p>
             */
            public Builder accountType(String accountType) {
                this.accountType = accountType;
                return this;
            }

            /**
             * <p>The assignees. The semantics vary based on the value of AccountType:</p>
             * <ul>
             * <li>DataWorksProjectMember: specifies the user ID of the workspace member.</li>
             * <li>DataWorksProjectRole: specifies the code of the workspace role. If a custom workspace role is required, set this parameter to &quot;custom-role&quot; and configure it further in ExtensionProperties.</li>
             * <li>MaxComputeRole: specifies the MaxCompute role.</li>
             * <li>TenantRole: specifies the code of the tenant role.</li>
             * <li>AliyunRamUser: specifies the RAM user ID.</li>
             * </ul>
             */
            public Builder assignees(java.util.List<String> assignees) {
                this.assignees = assignees;
                return this;
            }

            /**
             * <p>The extension properties. Different additional declarations are required based on the value of AccountType:</p>
             * <ul>
             * <li><p>DataWorksProjectMember: You must set the user IDs of different workspace members.</p>
             * <ul>
             * <li>The key is the workspace ID, and the value is the user ID of the workspace member. Separate multiple values with commas (,).</li>
             * </ul>
             * </li>
             * <li><p>DataWorksProjectRole: You must set the codes of different custom workspace roles.</p>
             * <ul>
             * <li>The key is the workspace ID, and the value is the code of the custom workspace role. Separate multiple values with commas (,).</li>
             * </ul>
             * </li>
             * <li><p>MaxComputeRole: You must set the roles under the MaxCompute project.</p>
             * <ul>
             * <li>The key is the MaxCompute project, and the value is the role name in MaxCompute. Separate multiple values with commas (,).</li>
             * </ul>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>{&quot;449656&quot;: &quot;role_project_admin,role_project_pe&quot;}</p>
             */
            public Builder extensionProperties(java.util.Map<String, ?> extensionProperties) {
                this.extensionProperties = extensionProperties;
                return this;
            }

            /**
             * <p>The name of the node.</p>
             * 
             * <strong>example:</strong>
             * <p>default-name</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public ApprovalNodes build() {
                return new ApprovalNodes(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateProcessDefinitionRequest} extends {@link TeaModel}
     *
     * <p>CreateProcessDefinitionRequest</p>
     */
    public static class NotificationServices extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Channel")
        private String channel;

        @com.aliyun.core.annotation.NameInMap("Extension")
        private String extension;

        @com.aliyun.core.annotation.NameInMap("Receiver")
        private String receiver;

        private NotificationServices(Builder builder) {
            this.channel = builder.channel;
            this.extension = builder.extension;
            this.receiver = builder.receiver;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NotificationServices create() {
            return builder().build();
        }

        /**
         * @return channel
         */
        public String getChannel() {
            return this.channel;
        }

        /**
         * @return extension
         */
        public String getExtension() {
            return this.extension;
        }

        /**
         * @return receiver
         */
        public String getReceiver() {
            return this.receiver;
        }

        public static final class Builder {
            private String channel; 
            private String extension; 
            private String receiver; 

            private Builder() {
            } 

            private Builder(NotificationServices model) {
                this.channel = model.channel;
                this.extension = model.extension;
                this.receiver = model.receiver;
            } 

            /**
             * <p>The notification channel. Valid values:</p>
             * <ul>
             * <li>Mail</li>
             * <li>Sms</li>
             * <li>DingRobot</li>
             * <li>Weixin</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>DingRobot</p>
             */
            public Builder channel(String channel) {
                this.channel = channel;
                return this;
            }

            /**
             * <p>The extended information in JSON format. For example, <code>{&quot;atAll&quot;:&quot;true&quot;}</code> specifies whether to mention all members.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;atAll&quot;:&quot;true&quot;}</p>
             */
            public Builder extension(String extension) {
                this.extension = extension;
                return this;
            }

            /**
             * <p>The receiver. When Channel is set to DingRobot or Weixin, you must specify WebhookUrl.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://dingtalk.com">https://dingtalk.com</a></p>
             */
            public Builder receiver(String receiver) {
                this.receiver = receiver;
                return this;
            }

            public NotificationServices build() {
                return new NotificationServices(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateProcessDefinitionRequest} extends {@link TeaModel}
     *
     * <p>CreateProcessDefinitionRequest</p>
     */
    public static class RuleConditions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Expression")
        private String expression;

        @com.aliyun.core.annotation.NameInMap("Scope")
        private String scope;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private RuleConditions(Builder builder) {
            this.expression = builder.expression;
            this.scope = builder.scope;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RuleConditions create() {
            return builder().build();
        }

        /**
         * @return expression
         */
        public String getExpression() {
            return this.expression;
        }

        /**
         * @return scope
         */
        public String getScope() {
            return this.scope;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String expression; 
            private String scope; 
            private String type; 

            private Builder() {
            } 

            private Builder(RuleConditions model) {
                this.expression = model.expression;
                this.scope = model.scope;
                this.type = model.type;
            } 

            /**
             * <p>The conditional expression, in the format of <code>((#type==\&quot;typeValue\&quot;))</code>. Example: <code>((#odpsProject==\&quot;PX_BEIJING_TEST\&quot;))</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>((#odpsProject==&quot;PX_BEIJING_TEST&quot;))</p>
             */
            public Builder expression(String expression) {
                this.expression = expression;
                return this;
            }

            /**
             * <p>The stage in which the rule takes effect. Valid values:</p>
             * <ul>
             * <li><code>Deployment</code>: Used to determine whether the approval policy is matched when an application is submitted.</li>
             * <li><code>Running</code>: Used to determine whether the approval process is exempted from approval during execution. This value is supported only for the MaxCompute type.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Deployment</p>
             */
            public Builder scope(String scope) {
                this.scope = scope;
                return this;
            }

            /**
             * <p>The condition type. Valid values:</p>
             * <ul>
             * <li><code>odpsProject</code> </li>
             * <li><code>hologresInstanceId</code></li>
             * <li><code>sensibleLevel</code> </li>
             * <li><code>tableGuid</code> </li>
             * <li><code>projectId</code></li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>odpsProject</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public RuleConditions build() {
                return new RuleConditions(this);
            } 

        } 

    }
}
