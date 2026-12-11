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
 * {@link GetCollaborationGroupBusinessScopeOptionsRequest} extends {@link RequestModel}
 *
 * <p>GetCollaborationGroupBusinessScopeOptionsRequest</p>
 */
public class GetCollaborationGroupBusinessScopeOptionsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("appToken")
    private String appToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("collaborationGroupId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String collaborationGroupId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("coreObjectType")
    private String coreObjectType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("directRelations")
    private java.util.List<DirectRelations> directRelations;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("graphName")
    private String graphName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("includeAttributeOptions")
    private Boolean includeAttributeOptions;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("opsUserCode")
    private String opsUserCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("opsUserId")
    private String opsUserId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tenantId")
    private String tenantId;

    private GetCollaborationGroupBusinessScopeOptionsRequest(Builder builder) {
        super(builder);
        this.appToken = builder.appToken;
        this.collaborationGroupId = builder.collaborationGroupId;
        this.coreObjectType = builder.coreObjectType;
        this.directRelations = builder.directRelations;
        this.graphName = builder.graphName;
        this.includeAttributeOptions = builder.includeAttributeOptions;
        this.opsUserCode = builder.opsUserCode;
        this.opsUserId = builder.opsUserId;
        this.tenantId = builder.tenantId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetCollaborationGroupBusinessScopeOptionsRequest create() {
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
     * @return coreObjectType
     */
    public String getCoreObjectType() {
        return this.coreObjectType;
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
     * @return includeAttributeOptions
     */
    public Boolean getIncludeAttributeOptions() {
        return this.includeAttributeOptions;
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
     * @return tenantId
     */
    public String getTenantId() {
        return this.tenantId;
    }

    public static final class Builder extends Request.Builder<GetCollaborationGroupBusinessScopeOptionsRequest, Builder> {
        private String appToken; 
        private String collaborationGroupId; 
        private String coreObjectType; 
        private java.util.List<DirectRelations> directRelations; 
        private String graphName; 
        private Boolean includeAttributeOptions; 
        private String opsUserCode; 
        private String opsUserId; 
        private String tenantId; 

        private Builder() {
            super();
        } 

        private Builder(GetCollaborationGroupBusinessScopeOptionsRequest request) {
            super(request);
            this.appToken = request.appToken;
            this.collaborationGroupId = request.collaborationGroupId;
            this.coreObjectType = request.coreObjectType;
            this.directRelations = request.directRelations;
            this.graphName = request.graphName;
            this.includeAttributeOptions = request.includeAttributeOptions;
            this.opsUserCode = request.opsUserCode;
            this.opsUserId = request.opsUserId;
            this.tenantId = request.tenantId;
        } 

        /**
         * <p>The platform application token issued by the console. If specified, the operation is executed as the user identified by opsUserId or opsUserCode.</p>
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
         * <p>The technical name of the core object type for the business scope. If omitted, only core object type candidates are returned.</p>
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
         * <p>The selected direct relations. After submission, the two-hop candidates that can be further expanded and the corresponding attribute whitelist are returned.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;targetObjectType&quot;:&quot;account&quot;,&quot;relationPath&quot;:[&quot;belongs_to&quot;]}]</p>
         */
        public Builder directRelations(java.util.List<DirectRelations> directRelations) {
            String directRelationsShrink = shrink(directRelations, "directRelations", "json");
            this.putBodyParameter("directRelations", directRelationsShrink);
            this.directRelations = directRelations;
            return this;
        }

        /**
         * <p>The technical name of the published semantic graph. If omitted, only configurable graphs are returned.</p>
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
         * <p>Specifies whether to return the attribute candidates for the core object, selected relations, and analysis views at the same time. Default value: true.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder includeAttributeOptions(Boolean includeAttributeOptions) {
            this.putBodyParameter("includeAttributeOptions", includeAttributeOptions);
            this.includeAttributeOptions = includeAttributeOptions;
            return this;
        }

        /**
         * <p>The identifier value of the proxy user, which corresponds to the identifier configured in the application credentials (winnexo_uid, source_uid, or user attribute code). Pass either this parameter or opsUserId. If both are passed, opsUserId takes precedence.</p>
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
         * <p>The identifier value of the proxy user, which corresponds to the identifier configured in the application credentials (winnexo_uid, source_uid, or user attribute code). Pass either this parameter or opsUserCode. If both are passed, opsUserId takes precedence.</p>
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
         * <p>The tenant ID. This is a common parameter. If not specified, the default tenant of the caller is used.</p>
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
        public GetCollaborationGroupBusinessScopeOptionsRequest build() {
            return new GetCollaborationGroupBusinessScopeOptionsRequest(this);
        } 

    } 

    /**
     * 
     * {@link GetCollaborationGroupBusinessScopeOptionsRequest} extends {@link TeaModel}
     *
     * <p>GetCollaborationGroupBusinessScopeOptionsRequest</p>
     */
    public static class DirectRelations extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("relationPath")
        private java.util.List<String> relationPath;

        @com.aliyun.core.annotation.NameInMap("targetObjectType")
        private String targetObjectType;

        private DirectRelations(Builder builder) {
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
            private java.util.List<String> relationPath; 
            private String targetObjectType; 

            private Builder() {
            } 

            private Builder(DirectRelations model) {
                this.relationPath = model.relationPath;
                this.targetObjectType = model.targetObjectType;
            } 

            /**
             * <p>The technical name of the one-hop relation starting from the core object. It must be exactly one hop.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;belongs_to&quot;]</p>
             */
            public Builder relationPath(java.util.List<String> relationPath) {
                this.relationPath = relationPath;
                return this;
            }

            /**
             * <p>The technical name of the directly related object type.</p>
             * 
             * <strong>example:</strong>
             * <p>account</p>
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
}
