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
 * {@link CreateCollaborationGroupRequest} extends {@link RequestModel}
 *
 * <p>CreateCollaborationGroupRequest</p>
 */
public class CreateCollaborationGroupRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("agentNames")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> agentNames;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("appToken")
    private String appToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("goal")
    private String goal;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("memberUserIds")
    private java.util.List<String> memberUserIds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("opsUserCode")
    private String opsUserCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("opsUserId")
    private String opsUserId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tenantId")
    private String tenantId;

    private CreateCollaborationGroupRequest(Builder builder) {
        super(builder);
        this.agentNames = builder.agentNames;
        this.appToken = builder.appToken;
        this.goal = builder.goal;
        this.memberUserIds = builder.memberUserIds;
        this.name = builder.name;
        this.opsUserCode = builder.opsUserCode;
        this.opsUserId = builder.opsUserId;
        this.tenantId = builder.tenantId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateCollaborationGroupRequest create() {
        return builder().build();
    }

@Override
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
     * @return appToken
     */
    public String getAppToken() {
        return this.appToken;
    }

    /**
     * @return goal
     */
    public String getGoal() {
        return this.goal;
    }

    /**
     * @return memberUserIds
     */
    public java.util.List<String> getMemberUserIds() {
        return this.memberUserIds;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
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

    public static final class Builder extends Request.Builder<CreateCollaborationGroupRequest, Builder> {
        private java.util.List<String> agentNames; 
        private String appToken; 
        private String goal; 
        private java.util.List<String> memberUserIds; 
        private String name; 
        private String opsUserCode; 
        private String opsUserId; 
        private String tenantId; 

        private Builder() {
            super();
        } 

        private Builder(CreateCollaborationGroupRequest request) {
            super(request);
            this.agentNames = request.agentNames;
            this.appToken = request.appToken;
            this.goal = request.goal;
            this.memberUserIds = request.memberUserIds;
            this.name = request.name;
            this.opsUserCode = request.opsUserCode;
            this.opsUserId = request.opsUserId;
            this.tenantId = request.tenantId;
        } 

        /**
         * <p>The technical names of the digital employees to bind. Submit 1 to 10 items.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;sales_assistant&quot;]</p>
         */
        public Builder agentNames(java.util.List<String> agentNames) {
            String agentNamesShrink = shrink(agentNames, "agentNames", "json");
            this.putBodyParameter("agentNames", agentNamesShrink);
            this.agentNames = agentNames;
            return this;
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
         * <p>The workspace goal. If omitted, no goal is set.</p>
         * 
         * <strong>example:</strong>
         * <p>Follow up on key opportunities weekly</p>
         */
        public Builder goal(String goal) {
            this.putBodyParameter("goal", goal);
            this.goal = goal;
            return this;
        }

        /**
         * <p>The platform user IDs of additional human members.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;10101&quot;,&quot;10102&quot;]</p>
         */
        public Builder memberUserIds(java.util.List<String> memberUserIds) {
            String memberUserIdsShrink = shrink(memberUserIds, "memberUserIds", "json");
            this.putBodyParameter("memberUserIds", memberUserIdsShrink);
            this.memberUserIds = memberUserIds;
            return this;
        }

        /**
         * <p>The workspace name. The length must be 1 to 128 characters after leading and trailing whitespaces are removed.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Sales collaboration workspace</p>
         */
        public Builder name(String name) {
            this.putBodyParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The user code of the proxied user within the tenant. Use this parameter only when the application is configured to proxy by external user code.</p>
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
         * <p>The WinNexo platform user ID of the proxied user. Use this parameter only when the application is configured to proxy by platform user ID.</p>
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
         * <p>The ID of the target tenant. The caller must have access permissions for the target tenant. If omitted, a valid tenant is resolved based on existing identity rules.</p>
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
        public CreateCollaborationGroupRequest build() {
            return new CreateCollaborationGroupRequest(this);
        } 

    } 

}
