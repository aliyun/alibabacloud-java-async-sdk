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
 * {@link GetCollaborationGroupResponseBody} extends {@link TeaModel}
 *
 * <p>GetCollaborationGroupResponseBody</p>
 */
public class GetCollaborationGroupResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("agentNames")
    private java.util.List<String> agentNames;

    @com.aliyun.core.annotation.NameInMap("businessScope")
    private BusinessScope businessScope;

    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("collaborationGroupId")
    private String collaborationGroupId;

    @com.aliyun.core.annotation.NameInMap("goal")
    private String goal;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("scopeVersion")
    private Long scopeVersion;

    @com.aliyun.core.annotation.NameInMap("version")
    private Long version;

    private GetCollaborationGroupResponseBody(Builder builder) {
        this.agentNames = builder.agentNames;
        this.businessScope = builder.businessScope;
        this.code = builder.code;
        this.collaborationGroupId = builder.collaborationGroupId;
        this.goal = builder.goal;
        this.message = builder.message;
        this.name = builder.name;
        this.requestId = builder.requestId;
        this.scopeVersion = builder.scopeVersion;
        this.version = builder.version;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetCollaborationGroupResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentNames
     */
    public java.util.List<String> getAgentNames() {
        return this.agentNames;
    }

    /**
     * @return businessScope
     */
    public BusinessScope getBusinessScope() {
        return this.businessScope;
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return collaborationGroupId
     */
    public String getCollaborationGroupId() {
        return this.collaborationGroupId;
    }

    /**
     * @return goal
     */
    public String getGoal() {
        return this.goal;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return scopeVersion
     */
    public Long getScopeVersion() {
        return this.scopeVersion;
    }

    /**
     * @return version
     */
    public Long getVersion() {
        return this.version;
    }

    public static final class Builder {
        private java.util.List<String> agentNames; 
        private BusinessScope businessScope; 
        private String code; 
        private String collaborationGroupId; 
        private String goal; 
        private String message; 
        private String name; 
        private String requestId; 
        private Long scopeVersion; 
        private Long version; 

        private Builder() {
        } 

        private Builder(GetCollaborationGroupResponseBody model) {
            this.agentNames = model.agentNames;
            this.businessScope = model.businessScope;
            this.code = model.code;
            this.collaborationGroupId = model.collaborationGroupId;
            this.goal = model.goal;
            this.message = model.message;
            this.name = model.name;
            this.requestId = model.requestId;
            this.scopeVersion = model.scopeVersion;
            this.version = model.version;
        } 

        /**
         * <p>The complete list of technical names of digital workers in the current workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;sales_assistant&quot;]</p>
         */
        public Builder agentNames(java.util.List<String> agentNames) {
            this.agentNames = agentNames;
            return this;
        }

        /**
         * <p>The visible business scope configuration. This value is null if the scope is not configured.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;graphName&quot;:&quot;sales_graph&quot;,&quot;coreObjectType&quot;:&quot;opportunity&quot;,&quot;scopeMode&quot;:&quot;SPECIFIED&quot;,&quot;coreObjectIds&quot;:[&quot;opp_1001&quot;],&quot;coreAttributeNames&quot;:[&quot;name&quot;,&quot;stage&quot;],&quot;directRelations&quot;:[{&quot;targetObjectType&quot;:&quot;account&quot;,&quot;relationPath&quot;:[&quot;belongs_to&quot;],&quot;attributeNames&quot;:[&quot;name&quot;]}],&quot;indirectRelations&quot;:[{&quot;targetObjectType&quot;:&quot;customer&quot;,&quot;viaObjectType&quot;:&quot;account&quot;,&quot;relationPath&quot;:[&quot;belongs_to&quot;,&quot;managed_by&quot;],&quot;attributeNames&quot;:[&quot;name&quot;]}],&quot;directAnalysisViews&quot;:[{&quot;analysisName&quot;:&quot;opportunity_summary&quot;,&quot;relationPath&quot;:[&quot;summarized_by&quot;],&quot;attributeNames&quot;:[&quot;name&quot;]}],&quot;mappingStatus&quot;:&quot;MAPPED&quot;,&quot;isComplete&quot;:true}</p>
         */
        public Builder businessScope(BusinessScope businessScope) {
            this.businessScope = businessScope;
            return this;
        }

        /**
         * <p>The business status code. A string value of 200 is returned upon success. For failures, use the error code to identify the cause.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The ID of the collaboration workspace, such as cg_123456.</p>
         * 
         * <strong>example:</strong>
         * <p>cg_123456</p>
         */
        public Builder collaborationGroupId(String collaborationGroupId) {
            this.collaborationGroupId = collaborationGroupId;
            return this;
        }

        /**
         * <p>The goal of the current workspace. This value is empty if the goal is not set.</p>
         * 
         * <strong>example:</strong>
         * <p>Follow up on key opportunities weekly</p>
         */
        public Builder goal(String goal) {
            this.goal = goal;
            return this;
        }

        /**
         * <p>The description of the business execution result. In case of failure, it includes a description to help the caller locate the cause.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The name of the current workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>Sales collaboration workspace</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The tracking ID of the request, which is used to troubleshoot call issues.</p>
         * 
         * <strong>example:</strong>
         * <p>01900000-0000-7000-8000-000000000001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The current version of the scope configuration. The value is 0 if the scope is not configured.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder scopeVersion(Long scopeVersion) {
            this.scopeVersion = scopeVersion;
            return this;
        }

        /**
         * <p>The optimistic lock version of the workspace main table.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder version(Long version) {
            this.version = version;
            return this;
        }

        public GetCollaborationGroupResponseBody build() {
            return new GetCollaborationGroupResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetCollaborationGroupResponseBody} extends {@link TeaModel}
     *
     * <p>GetCollaborationGroupResponseBody</p>
     */
    public static class DirectAnalysisViews extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("analysisName")
        private String analysisName;

        @com.aliyun.core.annotation.NameInMap("attributeNames")
        private java.util.List<String> attributeNames;

        @com.aliyun.core.annotation.NameInMap("relationPath")
        private java.util.List<String> relationPath;

        private DirectAnalysisViews(Builder builder) {
            this.analysisName = builder.analysisName;
            this.attributeNames = builder.attributeNames;
            this.relationPath = builder.relationPath;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DirectAnalysisViews create() {
            return builder().build();
        }

        /**
         * @return analysisName
         */
        public String getAnalysisName() {
            return this.analysisName;
        }

        /**
         * @return attributeNames
         */
        public java.util.List<String> getAttributeNames() {
            return this.attributeNames;
        }

        /**
         * @return relationPath
         */
        public java.util.List<String> getRelationPath() {
            return this.relationPath;
        }

        public static final class Builder {
            private String analysisName; 
            private java.util.List<String> attributeNames; 
            private java.util.List<String> relationPath; 

            private Builder() {
            } 

            private Builder(DirectAnalysisViews model) {
                this.analysisName = model.analysisName;
                this.attributeNames = model.attributeNames;
                this.relationPath = model.relationPath;
            } 

            /**
             * <p>The technical name of the directly associated analysis view.</p>
             * 
             * <strong>example:</strong>
             * <p>opportunity_summary</p>
             */
            public Builder analysisName(String analysisName) {
                this.analysisName = analysisName;
                return this;
            }

            /**
             * <p>The technical names of the attributes that are allowed to be accessed in this analysis view.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;name&quot;]</p>
             */
            public Builder attributeNames(java.util.List<String> attributeNames) {
                this.attributeNames = attributeNames;
                return this;
            }

            /**
             * <p>The technical name of the one-hop relationship from the core object to the analysis view.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;summarized_by&quot;]</p>
             */
            public Builder relationPath(java.util.List<String> relationPath) {
                this.relationPath = relationPath;
                return this;
            }

            public DirectAnalysisViews build() {
                return new DirectAnalysisViews(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetCollaborationGroupResponseBody} extends {@link TeaModel}
     *
     * <p>GetCollaborationGroupResponseBody</p>
     */
    public static class DirectRelations extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("attributeNames")
        private java.util.List<String> attributeNames;

        @com.aliyun.core.annotation.NameInMap("relationPath")
        private java.util.List<String> relationPath;

        @com.aliyun.core.annotation.NameInMap("targetObjectType")
        private String targetObjectType;

        private DirectRelations(Builder builder) {
            this.attributeNames = builder.attributeNames;
            this.relationPath = builder.relationPath;
            this.targetObjectType = builder.targetObjectType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DirectRelations create() {
            return builder().build();
        }

        /**
         * @return attributeNames
         */
        public java.util.List<String> getAttributeNames() {
            return this.attributeNames;
        }

        /**
         * @return relationPath
         */
        public java.util.List<String> getRelationPath() {
            return this.relationPath;
        }

        /**
         * @return targetObjectType
         */
        public String getTargetObjectType() {
            return this.targetObjectType;
        }

        public static final class Builder {
            private java.util.List<String> attributeNames; 
            private java.util.List<String> relationPath; 
            private String targetObjectType; 

            private Builder() {
            } 

            private Builder(DirectRelations model) {
                this.attributeNames = model.attributeNames;
                this.relationPath = model.relationPath;
                this.targetObjectType = model.targetObjectType;
            } 

            /**
             * <p>The technical names of the attributes that are allowed to be accessed for this target.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;name&quot;]</p>
             */
            public Builder attributeNames(java.util.List<String> attributeNames) {
                this.attributeNames = attributeNames;
                return this;
            }

            /**
             * <p>The technical name of the one-hop relationship starting from the core object.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;belongs_to&quot;]</p>
             */
            public Builder relationPath(java.util.List<String> relationPath) {
                this.relationPath = relationPath;
                return this;
            }

            /**
             * <p>The technical name of the directly associated object type.</p>
             * 
             * <strong>example:</strong>
             * <p>customer</p>
             */
            public Builder targetObjectType(String targetObjectType) {
                this.targetObjectType = targetObjectType;
                return this;
            }

            public DirectRelations build() {
                return new DirectRelations(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetCollaborationGroupResponseBody} extends {@link TeaModel}
     *
     * <p>GetCollaborationGroupResponseBody</p>
     */
    public static class IndirectRelations extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("attributeNames")
        private java.util.List<String> attributeNames;

        @com.aliyun.core.annotation.NameInMap("relationPath")
        private java.util.List<String> relationPath;

        @com.aliyun.core.annotation.NameInMap("targetObjectType")
        private String targetObjectType;

        @com.aliyun.core.annotation.NameInMap("viaObjectType")
        private String viaObjectType;

        private IndirectRelations(Builder builder) {
            this.attributeNames = builder.attributeNames;
            this.relationPath = builder.relationPath;
            this.targetObjectType = builder.targetObjectType;
            this.viaObjectType = builder.viaObjectType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static IndirectRelations create() {
            return builder().build();
        }

        /**
         * @return attributeNames
         */
        public java.util.List<String> getAttributeNames() {
            return this.attributeNames;
        }

        /**
         * @return relationPath
         */
        public java.util.List<String> getRelationPath() {
            return this.relationPath;
        }

        /**
         * @return targetObjectType
         */
        public String getTargetObjectType() {
            return this.targetObjectType;
        }

        /**
         * @return viaObjectType
         */
        public String getViaObjectType() {
            return this.viaObjectType;
        }

        public static final class Builder {
            private java.util.List<String> attributeNames; 
            private java.util.List<String> relationPath; 
            private String targetObjectType; 
            private String viaObjectType; 

            private Builder() {
            } 

            private Builder(IndirectRelations model) {
                this.attributeNames = model.attributeNames;
                this.relationPath = model.relationPath;
                this.targetObjectType = model.targetObjectType;
                this.viaObjectType = model.viaObjectType;
            } 

            /**
             * <p>The technical names of the attributes that are allowed to be accessed for this target.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;name&quot;]</p>
             */
            public Builder attributeNames(java.util.List<String> attributeNames) {
                this.attributeNames = attributeNames;
                return this;
            }

            /**
             * <p>The technical name of the two-hop relationship starting from the core object and passing through an intermediate object.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;belongs_to&quot;,&quot;managed_by&quot;]</p>
             */
            public Builder relationPath(java.util.List<String> relationPath) {
                this.relationPath = relationPath;
                return this;
            }

            /**
             * <p>The technical name of the indirectly associated object type.</p>
             * 
             * <strong>example:</strong>
             * <p>customer</p>
             */
            public Builder targetObjectType(String targetObjectType) {
                this.targetObjectType = targetObjectType;
                return this;
            }

            /**
             * <p>The technical name of the intermediate object type that has been selected for direct association.</p>
             * 
             * <strong>example:</strong>
             * <p>account</p>
             */
            public Builder viaObjectType(String viaObjectType) {
                this.viaObjectType = viaObjectType;
                return this;
            }

            public IndirectRelations build() {
                return new IndirectRelations(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetCollaborationGroupResponseBody} extends {@link TeaModel}
     *
     * <p>GetCollaborationGroupResponseBody</p>
     */
    public static class BusinessScope extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("coreAttributeNames")
        private java.util.List<String> coreAttributeNames;

        @com.aliyun.core.annotation.NameInMap("coreObjectIds")
        private java.util.List<String> coreObjectIds;

        @com.aliyun.core.annotation.NameInMap("coreObjectType")
        private String coreObjectType;

        @com.aliyun.core.annotation.NameInMap("directAnalysisViews")
        private java.util.List<DirectAnalysisViews> directAnalysisViews;

        @com.aliyun.core.annotation.NameInMap("directRelations")
        private java.util.List<DirectRelations> directRelations;

        @com.aliyun.core.annotation.NameInMap("graphName")
        private String graphName;

        @com.aliyun.core.annotation.NameInMap("indirectRelations")
        private java.util.List<IndirectRelations> indirectRelations;

        @com.aliyun.core.annotation.NameInMap("isComplete")
        private Boolean isComplete;

        @com.aliyun.core.annotation.NameInMap("mappingStatus")
        private String mappingStatus;

        @com.aliyun.core.annotation.NameInMap("scopeMode")
        private String scopeMode;

        private BusinessScope(Builder builder) {
            this.coreAttributeNames = builder.coreAttributeNames;
            this.coreObjectIds = builder.coreObjectIds;
            this.coreObjectType = builder.coreObjectType;
            this.directAnalysisViews = builder.directAnalysisViews;
            this.directRelations = builder.directRelations;
            this.graphName = builder.graphName;
            this.indirectRelations = builder.indirectRelations;
            this.isComplete = builder.isComplete;
            this.mappingStatus = builder.mappingStatus;
            this.scopeMode = builder.scopeMode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BusinessScope create() {
            return builder().build();
        }

        /**
         * @return coreAttributeNames
         */
        public java.util.List<String> getCoreAttributeNames() {
            return this.coreAttributeNames;
        }

        /**
         * @return coreObjectIds
         */
        public java.util.List<String> getCoreObjectIds() {
            return this.coreObjectIds;
        }

        /**
         * @return coreObjectType
         */
        public String getCoreObjectType() {
            return this.coreObjectType;
        }

        /**
         * @return directAnalysisViews
         */
        public java.util.List<DirectAnalysisViews> getDirectAnalysisViews() {
            return this.directAnalysisViews;
        }

        /**
         * @return directRelations
         */
        public java.util.List<DirectRelations> getDirectRelations() {
            return this.directRelations;
        }

        /**
         * @return graphName
         */
        public String getGraphName() {
            return this.graphName;
        }

        /**
         * @return indirectRelations
         */
        public java.util.List<IndirectRelations> getIndirectRelations() {
            return this.indirectRelations;
        }

        /**
         * @return isComplete
         */
        public Boolean getIsComplete() {
            return this.isComplete;
        }

        /**
         * @return mappingStatus
         */
        public String getMappingStatus() {
            return this.mappingStatus;
        }

        /**
         * @return scopeMode
         */
        public String getScopeMode() {
            return this.scopeMode;
        }

        public static final class Builder {
            private java.util.List<String> coreAttributeNames; 
            private java.util.List<String> coreObjectIds; 
            private String coreObjectType; 
            private java.util.List<DirectAnalysisViews> directAnalysisViews; 
            private java.util.List<DirectRelations> directRelations; 
            private String graphName; 
            private java.util.List<IndirectRelations> indirectRelations; 
            private Boolean isComplete; 
            private String mappingStatus; 
            private String scopeMode; 

            private Builder() {
            } 

            private Builder(BusinessScope model) {
                this.coreAttributeNames = model.coreAttributeNames;
                this.coreObjectIds = model.coreObjectIds;
                this.coreObjectType = model.coreObjectType;
                this.directAnalysisViews = model.directAnalysisViews;
                this.directRelations = model.directRelations;
                this.graphName = model.graphName;
                this.indirectRelations = model.indirectRelations;
                this.isComplete = model.isComplete;
                this.mappingStatus = model.mappingStatus;
                this.scopeMode = model.scopeMode;
            } 

            /**
             * <p>The whitelist of technical names for the attributes of the core object.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;name&quot;,&quot;stage&quot;]</p>
             */
            public Builder coreAttributeNames(java.util.List<String> coreAttributeNames) {
                this.coreAttributeNames = coreAttributeNames;
                return this;
            }

            /**
             * <p>In SPECIFIED mode, pass 1 to 200 distinct core object IDs. In ALL mode, pass an empty array or omit this parameter.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;opp_1001&quot;]</p>
             */
            public Builder coreObjectIds(java.util.List<String> coreObjectIds) {
                this.coreObjectIds = coreObjectIds;
                return this;
            }

            /**
             * <p>The technical name of the core object type for the business scope.</p>
             * 
             * <strong>example:</strong>
             * <p>opportunity</p>
             */
            public Builder coreObjectType(String coreObjectType) {
                this.coreObjectType = coreObjectType;
                return this;
            }

            /**
             * <p>The directly associated analysis views. If omitted, it is treated as an empty list.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;analysisName&quot;:&quot;opportunity_summary&quot;,&quot;relationPath&quot;:[&quot;summarized_by&quot;],&quot;attributeNames&quot;:[&quot;name&quot;]}]</p>
             */
            public Builder directAnalysisViews(java.util.List<DirectAnalysisViews> directAnalysisViews) {
                this.directAnalysisViews = directAnalysisViews;
                return this;
            }

            /**
             * <p>The direct association configuration. If omitted, it is treated as an empty list.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;targetObjectType&quot;:&quot;account&quot;,&quot;relationPath&quot;:[&quot;belongs_to&quot;],&quot;attributeNames&quot;:[&quot;name&quot;]}]</p>
             */
            public Builder directRelations(java.util.List<DirectRelations> directRelations) {
                this.directRelations = directRelations;
                return this;
            }

            /**
             * <p>The technical name of the published semantic graph.</p>
             * 
             * <strong>example:</strong>
             * <p>sales_graph</p>
             */
            public Builder graphName(String graphName) {
                this.graphName = graphName;
                return this;
            }

            /**
             * <p>The indirect association configuration. If omitted, it is treated as an empty list.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;targetObjectType&quot;:&quot;customer&quot;,&quot;viaObjectType&quot;:&quot;account&quot;,&quot;relationPath&quot;:[&quot;belongs_to&quot;,&quot;managed_by&quot;],&quot;attributeNames&quot;:[&quot;name&quot;]}]</p>
             */
            public Builder indirectRelations(java.util.List<IndirectRelations> indirectRelations) {
                this.indirectRelations = indirectRelations;
                return this;
            }

            /**
             * <p>Indicates whether the scope can be fully read back. This can be used to construct a full save request.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isComplete(Boolean isComplete) {
                this.isComplete = isComplete;
                return this;
            }

            /**
             * <p>The permission mapping status of the current configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>MAPPED</p>
             */
            public Builder mappingStatus(String mappingStatus) {
                this.mappingStatus = mappingStatus;
                return this;
            }

            /**
             * <p>The scope mode. SPECIFIED indicates specified objects, and ALL indicates dynamically selecting all objects.</p>
             * 
             * <strong>example:</strong>
             * <p>SPECIFIED</p>
             */
            public Builder scopeMode(String scopeMode) {
                this.scopeMode = scopeMode;
                return this;
            }

            public BusinessScope build() {
                return new BusinessScope(this);
            } 

        } 

    }
}
