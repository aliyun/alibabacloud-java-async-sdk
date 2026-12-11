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
 * {@link SetCollaborationGroupBusinessScopeRequest} extends {@link RequestModel}
 *
 * <p>SetCollaborationGroupBusinessScopeRequest</p>
 */
public class SetCollaborationGroupBusinessScopeRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("appToken")
    private String appToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("collaborationGroupId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String collaborationGroupId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("coreAttributeNames")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> coreAttributeNames;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("coreObjectIds")
    private java.util.List<String> coreObjectIds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("coreObjectType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String coreObjectType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("directAnalysisViews")
    private java.util.List<DirectAnalysisViews> directAnalysisViews;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("directRelations")
    private java.util.List<DirectRelations> directRelations;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("expectedScopeVersion")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long expectedScopeVersion;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("graphName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String graphName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("indirectRelations")
    private java.util.List<IndirectRelations> indirectRelations;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("opsUserCode")
    private String opsUserCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("opsUserId")
    private String opsUserId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("scopeMode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String scopeMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tenantId")
    private String tenantId;

    private SetCollaborationGroupBusinessScopeRequest(Builder builder) {
        super(builder);
        this.appToken = builder.appToken;
        this.collaborationGroupId = builder.collaborationGroupId;
        this.coreAttributeNames = builder.coreAttributeNames;
        this.coreObjectIds = builder.coreObjectIds;
        this.coreObjectType = builder.coreObjectType;
        this.directAnalysisViews = builder.directAnalysisViews;
        this.directRelations = builder.directRelations;
        this.expectedScopeVersion = builder.expectedScopeVersion;
        this.graphName = builder.graphName;
        this.indirectRelations = builder.indirectRelations;
        this.opsUserCode = builder.opsUserCode;
        this.opsUserId = builder.opsUserId;
        this.scopeMode = builder.scopeMode;
        this.tenantId = builder.tenantId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SetCollaborationGroupBusinessScopeRequest create() {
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
     * @return collaborationGroupId
     */
    public String getCollaborationGroupId() {
        return this.collaborationGroupId;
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
     * @return expectedScopeVersion
     */
    public Long getExpectedScopeVersion() {
        return this.expectedScopeVersion;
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
     * @return scopeMode
     */
    public String getScopeMode() {
        return this.scopeMode;
    }

    /**
     * @return tenantId
     */
    public String getTenantId() {
        return this.tenantId;
    }

    public static final class Builder extends Request.Builder<SetCollaborationGroupBusinessScopeRequest, Builder> {
        private String appToken; 
        private String collaborationGroupId; 
        private java.util.List<String> coreAttributeNames; 
        private java.util.List<String> coreObjectIds; 
        private String coreObjectType; 
        private java.util.List<DirectAnalysisViews> directAnalysisViews; 
        private java.util.List<DirectRelations> directRelations; 
        private Long expectedScopeVersion; 
        private String graphName; 
        private java.util.List<IndirectRelations> indirectRelations; 
        private String opsUserCode; 
        private String opsUserId; 
        private String scopeMode; 
        private String tenantId; 

        private Builder() {
            super();
        } 

        private Builder(SetCollaborationGroupBusinessScopeRequest request) {
            super(request);
            this.appToken = request.appToken;
            this.collaborationGroupId = request.collaborationGroupId;
            this.coreAttributeNames = request.coreAttributeNames;
            this.coreObjectIds = request.coreObjectIds;
            this.coreObjectType = request.coreObjectType;
            this.directAnalysisViews = request.directAnalysisViews;
            this.directRelations = request.directRelations;
            this.expectedScopeVersion = request.expectedScopeVersion;
            this.graphName = request.graphName;
            this.indirectRelations = request.indirectRelations;
            this.opsUserCode = request.opsUserCode;
            this.opsUserId = request.opsUserId;
            this.scopeMode = request.scopeMode;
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
         * <p>The ID of the collaboration space, such as cg_123456.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cg_123456</p>
         */
        public Builder collaborationGroupId(String collaborationGroupId) {
            this.putBodyParameter("collaborationGroupId", collaborationGroupId);
            this.collaborationGroupId = collaborationGroupId;
            return this;
        }

        /**
         * <p>The whitelist of technical names for the attributes of the core object.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;name&quot;,&quot;stage&quot;]</p>
         */
        public Builder coreAttributeNames(java.util.List<String> coreAttributeNames) {
            String coreAttributeNamesShrink = shrink(coreAttributeNames, "coreAttributeNames", "json");
            this.putBodyParameter("coreAttributeNames", coreAttributeNamesShrink);
            this.coreAttributeNames = coreAttributeNames;
            return this;
        }

        /**
         * <p>For the specified mode, pass 1 to 200 distinct core object IDs. For the ALL mode, pass an empty array or omit this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;opp_1001&quot;]</p>
         */
        public Builder coreObjectIds(java.util.List<String> coreObjectIds) {
            String coreObjectIdsShrink = shrink(coreObjectIds, "coreObjectIds", "json");
            this.putBodyParameter("coreObjectIds", coreObjectIdsShrink);
            this.coreObjectIds = coreObjectIds;
            return this;
        }

        /**
         * <p>The technical name of the core object type for the business scope.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>opportunity</p>
         */
        public Builder coreObjectType(String coreObjectType) {
            this.putBodyParameter("coreObjectType", coreObjectType);
            this.coreObjectType = coreObjectType;
            return this;
        }

        /**
         * <p>The directly associated analysis views. If omitted, this is processed as an empty list.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;analysisName&quot;:&quot;opportunity_summary&quot;,&quot;relationPath&quot;:[&quot;summarized_by&quot;],&quot;attributeNames&quot;:[&quot;name&quot;]}]</p>
         */
        public Builder directAnalysisViews(java.util.List<DirectAnalysisViews> directAnalysisViews) {
            String directAnalysisViewsShrink = shrink(directAnalysisViews, "directAnalysisViews", "json");
            this.putBodyParameter("directAnalysisViews", directAnalysisViewsShrink);
            this.directAnalysisViews = directAnalysisViews;
            return this;
        }

        /**
         * <p>The direct association configurations. If omitted, this is processed as an empty list.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;targetObjectType&quot;:&quot;account&quot;,&quot;relationPath&quot;:[&quot;belongs_to&quot;],&quot;attributeNames&quot;:[&quot;name&quot;]}]</p>
         */
        public Builder directRelations(java.util.List<DirectRelations> directRelations) {
            String directRelationsShrink = shrink(directRelations, "directRelations", "json");
            this.putBodyParameter("directRelations", directRelationsShrink);
            this.directRelations = directRelations;
            return this;
        }

        /**
         * <p>The current scope version. Pass 0 for the initial setup.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder expectedScopeVersion(Long expectedScopeVersion) {
            this.putBodyParameter("expectedScopeVersion", expectedScopeVersion);
            this.expectedScopeVersion = expectedScopeVersion;
            return this;
        }

        /**
         * <p>The technical name of the published semantic graph.</p>
         * <p>This parameter is required.</p>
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
         * <p>The indirect association configurations. If omitted, this is processed as an empty list.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;targetObjectType&quot;:&quot;customer&quot;,&quot;viaObjectType&quot;:&quot;account&quot;,&quot;relationPath&quot;:[&quot;belongs_to&quot;,&quot;managed_by&quot;],&quot;attributeNames&quot;:[&quot;name&quot;]}]</p>
         */
        public Builder indirectRelations(java.util.List<IndirectRelations> indirectRelations) {
            String indirectRelationsShrink = shrink(indirectRelations, "indirectRelations", "json");
            this.putBodyParameter("indirectRelations", indirectRelationsShrink);
            this.indirectRelations = indirectRelations;
            return this;
        }

        /**
         * <p>The user code of the proxied user within the tenant. Used only when the application is configured to proxy by external user code.</p>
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
         * <p>The WinNexo platform user ID of the proxied user. Used only when the application is configured to proxy by platform user ID.</p>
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
         * <p>The scope mode. Valid values:</p>
         * <ul>
         * <li>SPECIFIED: specified objects.</li>
         * <li>ALL: all objects dynamically selected.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>SPECIFIED</p>
         */
        public Builder scopeMode(String scopeMode) {
            this.putBodyParameter("scopeMode", scopeMode);
            this.scopeMode = scopeMode;
            return this;
        }

        /**
         * <p>The ID of the target tenant. The caller must have access permissions for the target tenant. If omitted, the valid tenant is resolved based on existing identity rules.</p>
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
        public SetCollaborationGroupBusinessScopeRequest build() {
            return new SetCollaborationGroupBusinessScopeRequest(this);
        } 

    } 

    /**
     * 
     * {@link SetCollaborationGroupBusinessScopeRequest} extends {@link TeaModel}
     *
     * <p>SetCollaborationGroupBusinessScopeRequest</p>
     */
    public static class DirectAnalysisViews extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("analysisName")
        private String analysisName;

        @com.aliyun.core.annotation.NameInMap("attributeNames")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<String> attributeNames;

        @com.aliyun.core.annotation.NameInMap("relationPath")
        @com.aliyun.core.annotation.Validation(required = true)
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
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;name&quot;]</p>
             */
            public Builder attributeNames(java.util.List<String> attributeNames) {
                this.attributeNames = attributeNames;
                return this;
            }

            /**
             * <p>The technical name of the one-hop relation path from the core object to the analysis view.</p>
             * <p>This parameter is required.</p>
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
     * {@link SetCollaborationGroupBusinessScopeRequest} extends {@link TeaModel}
     *
     * <p>SetCollaborationGroupBusinessScopeRequest</p>
     */
    public static class DirectRelations extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("attributeNames")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<String> attributeNames;

        @com.aliyun.core.annotation.NameInMap("relationPath")
        @com.aliyun.core.annotation.Validation(required = true)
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
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;name&quot;]</p>
             */
            public Builder attributeNames(java.util.List<String> attributeNames) {
                this.attributeNames = attributeNames;
                return this;
            }

            /**
             * <p>The technical name of the one-hop relation starting from the core object.</p>
             * <p>This parameter is required.</p>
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
     * {@link SetCollaborationGroupBusinessScopeRequest} extends {@link TeaModel}
     *
     * <p>SetCollaborationGroupBusinessScopeRequest</p>
     */
    public static class IndirectRelations extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("attributeNames")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<String> attributeNames;

        @com.aliyun.core.annotation.NameInMap("relationPath")
        @com.aliyun.core.annotation.Validation(required = true)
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
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;name&quot;]</p>
             */
            public Builder attributeNames(java.util.List<String> attributeNames) {
                this.attributeNames = attributeNames;
                return this;
            }

            /**
             * <p>The technical name of the two-hop relation starting from the core object and passing through an intermediate object.</p>
             * <p>This parameter is required.</p>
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
             * <p>The technical name of the intermediate object type that is selected for direct association.</p>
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
}
