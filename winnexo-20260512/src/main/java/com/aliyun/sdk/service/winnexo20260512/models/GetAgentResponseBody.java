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
 * {@link GetAgentResponseBody} extends {@link TeaModel}
 *
 * <p>GetAgentResponseBody</p>
 */
public class GetAgentResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("agentId")
    private String agentId;

    @com.aliyun.core.annotation.NameInMap("authMode")
    private String authMode;

    @com.aliyun.core.annotation.NameInMap("avatarUrl")
    private String avatarUrl;

    @com.aliyun.core.annotation.NameInMap("businessAnalysis")
    private java.util.List<String> businessAnalysis;

    @com.aliyun.core.annotation.NameInMap("businessLogics")
    private java.util.List<String> businessLogics;

    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("connectionCodes")
    private java.util.List<String> connectionCodes;

    @com.aliyun.core.annotation.NameInMap("departmentId")
    private String departmentId;

    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("displayName")
    private String displayName;

    @com.aliyun.core.annotation.NameInMap("gmtCreate")
    private String gmtCreate;

    @com.aliyun.core.annotation.NameInMap("gmtModified")
    private String gmtModified;

    @com.aliyun.core.annotation.NameInMap("graphName")
    private String graphName;

    @com.aliyun.core.annotation.NameInMap("isActive")
    private Boolean isActive;

    @com.aliyun.core.annotation.NameInMap("jobDescription")
    private String jobDescription;

    @com.aliyun.core.annotation.NameInMap("linkedDirectories")
    private java.util.List<String> linkedDirectories;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("operatingObjectName")
    private String operatingObjectName;

    @com.aliyun.core.annotation.NameInMap("primaryObjectType")
    private String primaryObjectType;

    @com.aliyun.core.annotation.NameInMap("recommendedSkills")
    private java.util.List<String> recommendedSkills;

    @com.aliyun.core.annotation.NameInMap("relationObjectTypes")
    private java.util.List<String> relationObjectTypes;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("skills")
    private java.util.List<String> skills;

    private GetAgentResponseBody(Builder builder) {
        this.agentId = builder.agentId;
        this.authMode = builder.authMode;
        this.avatarUrl = builder.avatarUrl;
        this.businessAnalysis = builder.businessAnalysis;
        this.businessLogics = builder.businessLogics;
        this.code = builder.code;
        this.connectionCodes = builder.connectionCodes;
        this.departmentId = builder.departmentId;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.gmtCreate = builder.gmtCreate;
        this.gmtModified = builder.gmtModified;
        this.graphName = builder.graphName;
        this.isActive = builder.isActive;
        this.jobDescription = builder.jobDescription;
        this.linkedDirectories = builder.linkedDirectories;
        this.message = builder.message;
        this.operatingObjectName = builder.operatingObjectName;
        this.primaryObjectType = builder.primaryObjectType;
        this.recommendedSkills = builder.recommendedSkills;
        this.relationObjectTypes = builder.relationObjectTypes;
        this.requestId = builder.requestId;
        this.skills = builder.skills;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAgentResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentId
     */
    public String getAgentId() {
        return this.agentId;
    }

    /**
     * @return authMode
     */
    public String getAuthMode() {
        return this.authMode;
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
     * @return code
     */
    public String getCode() {
        return this.code;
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
     * @return gmtCreate
     */
    public String getGmtCreate() {
        return this.gmtCreate;
    }

    /**
     * @return gmtModified
     */
    public String getGmtModified() {
        return this.gmtModified;
    }

    /**
     * @return graphName
     */
    public String getGraphName() {
        return this.graphName;
    }

    /**
     * @return isActive
     */
    public Boolean getIsActive() {
        return this.isActive;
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
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return operatingObjectName
     */
    public String getOperatingObjectName() {
        return this.operatingObjectName;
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
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return skills
     */
    public java.util.List<String> getSkills() {
        return this.skills;
    }

    public static final class Builder {
        private String agentId; 
        private String authMode; 
        private String avatarUrl; 
        private java.util.List<String> businessAnalysis; 
        private java.util.List<String> businessLogics; 
        private String code; 
        private java.util.List<String> connectionCodes; 
        private String departmentId; 
        private String description; 
        private String displayName; 
        private String gmtCreate; 
        private String gmtModified; 
        private String graphName; 
        private Boolean isActive; 
        private String jobDescription; 
        private java.util.List<String> linkedDirectories; 
        private String message; 
        private String operatingObjectName; 
        private String primaryObjectType; 
        private java.util.List<String> recommendedSkills; 
        private java.util.List<String> relationObjectTypes; 
        private String requestId; 
        private java.util.List<String> skills; 

        private Builder() {
        } 

        private Builder(GetAgentResponseBody model) {
            this.agentId = model.agentId;
            this.authMode = model.authMode;
            this.avatarUrl = model.avatarUrl;
            this.businessAnalysis = model.businessAnalysis;
            this.businessLogics = model.businessLogics;
            this.code = model.code;
            this.connectionCodes = model.connectionCodes;
            this.departmentId = model.departmentId;
            this.description = model.description;
            this.displayName = model.displayName;
            this.gmtCreate = model.gmtCreate;
            this.gmtModified = model.gmtModified;
            this.graphName = model.graphName;
            this.isActive = model.isActive;
            this.jobDescription = model.jobDescription;
            this.linkedDirectories = model.linkedDirectories;
            this.message = model.message;
            this.operatingObjectName = model.operatingObjectName;
            this.primaryObjectType = model.primaryObjectType;
            this.recommendedSkills = model.recommendedSkills;
            this.relationObjectTypes = model.relationObjectTypes;
            this.requestId = model.requestId;
            this.skills = model.skills;
        } 

        /**
         * <p>The ID of the digital worker, represented as a decimal string.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        public Builder agentId(String agentId) {
            this.agentId = agentId;
            return this;
        }

        /**
         * <p>The authorization mode for using the worker. SPECIFIED_USERS indicates specified users, and ALL_USERS indicates all users.</p>
         * 
         * <strong>example:</strong>
         * <p>SPECIFIED_USERS</p>
         */
        public Builder authMode(String authMode) {
            this.authMode = authMode;
            return this;
        }

        /**
         * <p>The avatar URL of the digital worker. This field is an empty string if no custom avatar is set.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/agent-avatar.png">https://example.com/agent-avatar.png</a></p>
         */
        public Builder avatarUrl(String avatarUrl) {
            this.avatarUrl = avatarUrl;
            return this;
        }

        /**
         * <p>The list of configured business analysis references.</p>
         */
        public Builder businessAnalysis(java.util.List<String> businessAnalysis) {
            this.businessAnalysis = businessAnalysis;
            return this;
        }

        /**
         * <p>The list of configured business logic references.</p>
         */
        public Builder businessLogics(java.util.List<String> businessLogics) {
            this.businessLogics = businessLogics;
            return this;
        }

        /**
         * <p>The business execution status code. The value is 200 if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The list of codes of associated application connections. If the name bindings of historical workers with the same name cannot be distinguished, this list does not return valid binding values.</p>
         */
        public Builder connectionCodes(java.util.List<String> connectionCodes) {
            this.connectionCodes = connectionCodes;
            return this;
        }

        /**
         * <p>The ID of the valid position department to which the worker belongs, represented as a decimal string. This field is empty if the worker does not belong to a valid department.</p>
         * 
         * <strong>example:</strong>
         * <p>101</p>
         */
        public Builder departmentId(String departmentId) {
            this.departmentId = departmentId;
            return this;
        }

        /**
         * <p>The business description of the digital worker.</p>
         * 
         * <strong>example:</strong>
         * <p>Compile weekly sales reports</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The display name of the digital worker.</p>
         * 
         * <strong>example:</strong>
         * <p>Sales Assistant</p>
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>The creation time of the digital worker, in RFC 3339 format in the UTC time zone, ending with Z.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-24T04:30:00Z</p>
         */
        public Builder gmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }

        /**
         * <p>The time when the digital worker was last modified, in RFC 3339 format in the UTC time zone, ending with Z.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-24T04:40:00Z</p>
         */
        public Builder gmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }

        /**
         * <p>The technical name of the graph bound to the worker. This field is empty if no graph is bound.</p>
         * 
         * <strong>example:</strong>
         * <p>sales_graph</p>
         */
        public Builder graphName(String graphName) {
            this.graphName = graphName;
            return this;
        }

        /**
         * <p>Indicates whether the digital worker is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder isActive(Boolean isActive) {
            this.isActive = isActive;
            return this;
        }

        /**
         * <p>The responsibility or job description of the digital worker.</p>
         * 
         * <strong>example:</strong>
         * <p>Follow up on sales opportunities</p>
         */
        public Builder jobDescription(String jobDescription) {
            this.jobDescription = jobDescription;
            return this;
        }

        /**
         * <p>The list of root directory IDs of the enterprise knowledge base explicitly bound to the worker.</p>
         */
        public Builder linkedDirectories(java.util.List<String> linkedDirectories) {
            this.linkedDirectories = linkedDirectories;
            return this;
        }

        /**
         * <p>The business result description.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The technical name of the digital worker.</p>
         * 
         * <strong>example:</strong>
         * <p>sales_assistant</p>
         */
        public Builder operatingObjectName(String operatingObjectName) {
            this.operatingObjectName = operatingObjectName;
            return this;
        }

        /**
         * <p>The technical name of the configured primary object type.</p>
         * 
         * <strong>example:</strong>
         * <p>customer</p>
         */
        public Builder primaryObjectType(String primaryObjectType) {
            this.primaryObjectType = primaryObjectType;
            return this;
        }

        /**
         * <p>The list of codes of skills recommended for display. If the name bindings of historical workers with the same name cannot be distinguished, this list does not return valid binding values.</p>
         */
        public Builder recommendedSkills(java.util.List<String> recommendedSkills) {
            this.recommendedSkills = recommendedSkills;
            return this;
        }

        /**
         * <p>The list of technical names of associated object types.</p>
         */
        public Builder relationObjectTypes(java.util.List<String> relationObjectTypes) {
            this.relationObjectTypes = relationObjectTypes;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which can be used for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>01900000-0000-7000-8000-000000000001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of codes of associated skills. If the name bindings of historical workers with the same name cannot be distinguished, this list does not return valid binding values.</p>
         */
        public Builder skills(java.util.List<String> skills) {
            this.skills = skills;
            return this;
        }

        public GetAgentResponseBody build() {
            return new GetAgentResponseBody(this);
        } 

    } 

}
