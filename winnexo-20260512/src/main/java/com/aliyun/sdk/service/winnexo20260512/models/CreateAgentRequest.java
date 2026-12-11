// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.winnexo20260512.models;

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
 * {@link CreateAgentRequest} extends {@link RequestModel}
 *
 * <p>CreateAgentRequest</p>
 */
public class CreateAgentRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("appToken")
    private String appToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("avatarUrl")
    private String avatarUrl;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("businessAnalysis")
    private java.util.List<String> businessAnalysis;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("businessLogics")
    private java.util.List<String> businessLogics;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("connectionCodes")
    private java.util.List<String> connectionCodes;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("departmentId")
    private String departmentId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("displayName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String displayName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("graphName")
    private String graphName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("jobDescription")
    private String jobDescription;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("linkedDirectories")
    private java.util.List<String> linkedDirectories;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("operatingObjectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String operatingObjectName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("opsUserCode")
    private String opsUserCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("opsUserId")
    private String opsUserId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("primaryObjectType")
    private String primaryObjectType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("recommendedSkills")
    private java.util.List<String> recommendedSkills;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("relationObjectTypes")
    private java.util.List<String> relationObjectTypes;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("skills")
    private java.util.List<String> skills;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tenantId")
    private String tenantId;

    private CreateAgentRequest(Builder builder) {
        super(builder);
        this.appToken = builder.appToken;
        this.avatarUrl = builder.avatarUrl;
        this.businessAnalysis = builder.businessAnalysis;
        this.businessLogics = builder.businessLogics;
        this.connectionCodes = builder.connectionCodes;
        this.departmentId = builder.departmentId;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.graphName = builder.graphName;
        this.jobDescription = builder.jobDescription;
        this.linkedDirectories = builder.linkedDirectories;
        this.operatingObjectName = builder.operatingObjectName;
        this.opsUserCode = builder.opsUserCode;
        this.opsUserId = builder.opsUserId;
        this.primaryObjectType = builder.primaryObjectType;
        this.recommendedSkills = builder.recommendedSkills;
        this.relationObjectTypes = builder.relationObjectTypes;
        this.skills = builder.skills;
        this.tenantId = builder.tenantId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateAgentRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appToken
     */
    public String getAppToken() {
        return this.appToken;
    }

    /**
     * @return avatarUrl
     */
    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    /**
     * @return businessAnalysis
     */
    public java.util.List<String> getBusinessAnalysis() {
        return this.businessAnalysis;
    }

    /**
     * @return businessLogics
     */
    public java.util.List<String> getBusinessLogics() {
        return this.businessLogics;
    }

    /**
     * @return connectionCodes
     */
    public java.util.List<String> getConnectionCodes() {
        return this.connectionCodes;
    }

    /**
     * @return departmentId
     */
    public String getDepartmentId() {
        return this.departmentId;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return displayName
     */
    public String getDisplayName() {
        return this.displayName;
    }

    /**
     * @return graphName
     */
    public String getGraphName() {
        return this.graphName;
    }

    /**
     * @return jobDescription
     */
    public String getJobDescription() {
        return this.jobDescription;
    }

    /**
     * @return linkedDirectories
     */
    public java.util.List<String> getLinkedDirectories() {
        return this.linkedDirectories;
    }

    /**
     * @return operatingObjectName
     */
    public String getOperatingObjectName() {
        return this.operatingObjectName;
    }

    /**
     * @return opsUserCode
     */
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    /**
     * @return opsUserId
     */
    public String getOpsUserId() {
        return this.opsUserId;
    }

    /**
     * @return primaryObjectType
     */
    public String getPrimaryObjectType() {
        return this.primaryObjectType;
    }

    /**
     * @return recommendedSkills
     */
    public java.util.List<String> getRecommendedSkills() {
        return this.recommendedSkills;
    }

    /**
     * @return relationObjectTypes
     */
    public java.util.List<String> getRelationObjectTypes() {
        return this.relationObjectTypes;
    }

    /**
     * @return skills
     */
    public java.util.List<String> getSkills() {
        return this.skills;
    }

    /**
     * @return tenantId
     */
    public String getTenantId() {
        return this.tenantId;
    }

    public static final class Builder extends Request.Builder<CreateAgentRequest, Builder> {
        private String appToken; 
        private String avatarUrl; 
        private java.util.List<String> businessAnalysis; 
        private java.util.List<String> businessLogics; 
        private java.util.List<String> connectionCodes; 
        private String departmentId; 
        private String description; 
        private String displayName; 
        private String graphName; 
        private String jobDescription; 
        private java.util.List<String> linkedDirectories; 
        private String operatingObjectName; 
        private String opsUserCode; 
        private String opsUserId; 
        private String primaryObjectType; 
        private java.util.List<String> recommendedSkills; 
        private java.util.List<String> relationObjectTypes; 
        private java.util.List<String> skills; 
        private String tenantId; 

        private Builder() {
            super();
        } 

        private Builder(CreateAgentRequest request) {
            super(request);
            this.appToken = request.appToken;
            this.avatarUrl = request.avatarUrl;
            this.businessAnalysis = request.businessAnalysis;
            this.businessLogics = request.businessLogics;
            this.connectionCodes = request.connectionCodes;
            this.departmentId = request.departmentId;
            this.description = request.description;
            this.displayName = request.displayName;
            this.graphName = request.graphName;
            this.jobDescription = request.jobDescription;
            this.linkedDirectories = request.linkedDirectories;
            this.operatingObjectName = request.operatingObjectName;
            this.opsUserCode = request.opsUserCode;
            this.opsUserId = request.opsUserId;
            this.primaryObjectType = request.primaryObjectType;
            this.recommendedSkills = request.recommendedSkills;
            this.relationObjectTypes = request.relationObjectTypes;
            this.skills = request.skills;
            this.tenantId = request.tenantId;
        } 

        /**
         * <p>The platform application token issued by the console. When using the application proxy identity, specify the proxied user through opsUserId or opsUserCode based on the application configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>wn_app_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
         */
        public Builder appToken(String appToken) {
            this.putQueryParameter("appToken", appToken);
            this.appToken = appToken;
            return this;
        }

        /**
         * <p>The custom avatar URL of the digital employee. If omitted, the default avatar is used.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/agent-avatar.png">https://example.com/agent-avatar.png</a></p>
         */
        public Builder avatarUrl(String avatarUrl) {
            this.putBodyParameter("avatarUrl", avatarUrl);
            this.avatarUrl = avatarUrl;
            return this;
        }

        /**
         * <p>The list of business analysis references, such as business.analysis.customer_sales.</p>
         */
        public Builder businessAnalysis(java.util.List<String> businessAnalysis) {
            String businessAnalysisShrink = shrink(businessAnalysis, "businessAnalysis", "json");
            this.putBodyParameter("businessAnalysis", businessAnalysisShrink);
            this.businessAnalysis = businessAnalysis;
            return this;
        }

        /**
         * <p>The list of business logic references, such as business.logic.customer_status.</p>
         */
        public Builder businessLogics(java.util.List<String> businessLogics) {
            String businessLogicsShrink = shrink(businessLogics, "businessLogics", "json");
            this.putBodyParameter("businessLogics", businessLogicsShrink);
            this.businessLogics = businessLogics;
            return this;
        }

        /**
         * <p>The list of application connection codes to be bound. The connections must be within the configurable scope of the current tenant.</p>
         */
        public Builder connectionCodes(java.util.List<String> connectionCodes) {
            String connectionCodesShrink = shrink(connectionCodes, "connectionCodes", "json");
            this.putBodyParameter("connectionCodes", connectionCodesShrink);
            this.connectionCodes = connectionCodes;
            return this;
        }

        /**
         * <p>The ID of a valid department in the current tenant, represented as a decimal string.</p>
         * 
         * <strong>example:</strong>
         * <p>101</p>
         */
        public Builder departmentId(String departmentId) {
            this.putBodyParameter("departmentId", departmentId);
            this.departmentId = departmentId;
            return this;
        }

        /**
         * <p>The business description of the digital employee.</p>
         * 
         * <strong>example:</strong>
         * <p>Compile weekly sales reports</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The unique display name of the digital employee in the tenant, with a maximum of 100 characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Sales Assistant</p>
         */
        public Builder displayName(String displayName) {
            this.putBodyParameter("displayName", displayName);
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>The technical name of the published graph. It can be omitted if no graph is bound, but must be provided when primaryObjectType is specified.</p>
         * 
         * <strong>example:</strong>
         * <p>sales_graph</p>
         */
        public Builder graphName(String graphName) {
            this.putBodyParameter("graphName", graphName);
            this.graphName = graphName;
            return this;
        }

        /**
         * <p>The responsibilities or job description of the digital employee.</p>
         * 
         * <strong>example:</strong>
         * <p>Follow up on sales opportunities</p>
         */
        public Builder jobDescription(String jobDescription) {
            this.putBodyParameter("jobDescription", jobDescription);
            this.jobDescription = jobDescription;
            return this;
        }

        /**
         * <p>The list of root directory IDs of the enterprise knowledge base to be bound. The directories must be within the configurable scope of the current tenant.</p>
         */
        public Builder linkedDirectories(java.util.List<String> linkedDirectories) {
            String linkedDirectoriesShrink = shrink(linkedDirectories, "linkedDirectories", "json");
            this.putBodyParameter("linkedDirectories", linkedDirectoriesShrink);
            this.linkedDirectories = linkedDirectories;
            return this;
        }

        /**
         * <p>The unique technical name of the digital employee in the tenant. It must start with a lowercase letter and can be followed by lowercase letters, digits, underscores, or hyphens, with a maximum of 100 characters. graph_schema_ is a reserved prefix for graphs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>sales_assistant</p>
         */
        public Builder operatingObjectName(String operatingObjectName) {
            this.putBodyParameter("operatingObjectName", operatingObjectName);
            this.operatingObjectName = operatingObjectName;
            return this;
        }

        /**
         * <p>The user code of the proxied user in the tenant. Used only when the proxy identity type of the application is source_uid.</p>
         * 
         * <strong>example:</strong>
         * <p>alice</p>
         */
        public Builder opsUserCode(String opsUserCode) {
            this.putQueryParameter("opsUserCode", opsUserCode);
            this.opsUserCode = opsUserCode;
            return this;
        }

        /**
         * <p>The WinNexo user ID of the proxied user. Used only when the proxy identity type of the application is winnexo_uid.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        public Builder opsUserId(String opsUserId) {
            this.putQueryParameter("opsUserId", opsUserId);
            this.opsUserId = opsUserId;
            return this;
        }

        /**
         * <p>The technical name of the primary object type in the graph. It must be provided when associated object types, business logics, or business analyses are specified.</p>
         * 
         * <strong>example:</strong>
         * <p>customer</p>
         */
        public Builder primaryObjectType(String primaryObjectType) {
            this.putBodyParameter("primaryObjectType", primaryObjectType);
            this.primaryObjectType = primaryObjectType;
            return this;
        }

        /**
         * <p>The list of skill codes recommended for display, with a maximum of 6 items. The skills must be enabled and should be enterprise-public skills or skills already bound to the employee.</p>
         */
        public Builder recommendedSkills(java.util.List<String> recommendedSkills) {
            String recommendedSkillsShrink = shrink(recommendedSkills, "recommendedSkills", "json");
            this.putBodyParameter("recommendedSkills", recommendedSkillsShrink);
            this.recommendedSkills = recommendedSkills;
            return this;
        }

        /**
         * <p>The list of technical names for associated object types. An empty list follows the graph inference rules.</p>
         */
        public Builder relationObjectTypes(java.util.List<String> relationObjectTypes) {
            String relationObjectTypesShrink = shrink(relationObjectTypes, "relationObjectTypes", "json");
            this.putBodyParameter("relationObjectTypes", relationObjectTypesShrink);
            this.relationObjectTypes = relationObjectTypes;
            return this;
        }

        /**
         * <p>The list of skill codes to be bound. The skills must be within the configurable scope of the current tenant.</p>
         */
        public Builder skills(java.util.List<String> skills) {
            String skillsShrink = shrink(skills, "skills", "json");
            this.putBodyParameter("skills", skillsShrink);
            this.skills = skills;
            return this;
        }

        /**
         * <p>The ID of the target tenant. If omitted, the default tenant of the caller is used, and the caller must have access permissions for the tenant.</p>
         * 
         * <strong>example:</strong>
         * <p>10000</p>
         */
        public Builder tenantId(String tenantId) {
            this.putQueryParameter("tenantId", tenantId);
            this.tenantId = tenantId;
            return this;
        }

        @Override
        public CreateAgentRequest build() {
            return new CreateAgentRequest(this);
        } 

    } 

}
