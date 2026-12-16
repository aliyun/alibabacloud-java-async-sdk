// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.pai_dlc20201203.models;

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
 * {@link AccessDeniedDetail} extends {@link TeaModel}
 *
 * <p>AccessDeniedDetail</p>
 */
public class AccessDeniedDetail extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AuthAction")
    private String authAction;

    @com.aliyun.core.annotation.NameInMap("AuthPrincipalDisplayName")
    private String authPrincipalDisplayName;

    @com.aliyun.core.annotation.NameInMap("AuthPrincipalOwnerId")
    private String authPrincipalOwnerId;

    @com.aliyun.core.annotation.NameInMap("AuthPrincipalType")
    private String authPrincipalType;

    @com.aliyun.core.annotation.NameInMap("EncodedDiagnosticMessage")
    private String encodedDiagnosticMessage;

    @com.aliyun.core.annotation.NameInMap("NoPermissionType")
    private String noPermissionType;

    @com.aliyun.core.annotation.NameInMap("PolicyType")
    private String policyType;

    private AccessDeniedDetail(Builder builder) {
        this.authAction = builder.authAction;
        this.authPrincipalDisplayName = builder.authPrincipalDisplayName;
        this.authPrincipalOwnerId = builder.authPrincipalOwnerId;
        this.authPrincipalType = builder.authPrincipalType;
        this.encodedDiagnosticMessage = builder.encodedDiagnosticMessage;
        this.noPermissionType = builder.noPermissionType;
        this.policyType = builder.policyType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AccessDeniedDetail create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return authAction
     */
    public String getAuthAction() {
        return this.authAction;
    }

    /**
     * @return authPrincipalDisplayName
     */
    public String getAuthPrincipalDisplayName() {
        return this.authPrincipalDisplayName;
    }

    /**
     * @return authPrincipalOwnerId
     */
    public String getAuthPrincipalOwnerId() {
        return this.authPrincipalOwnerId;
    }

    /**
     * @return authPrincipalType
     */
    public String getAuthPrincipalType() {
        return this.authPrincipalType;
    }

    /**
     * @return encodedDiagnosticMessage
     */
    public String getEncodedDiagnosticMessage() {
        return this.encodedDiagnosticMessage;
    }

    /**
     * @return noPermissionType
     */
    public String getNoPermissionType() {
        return this.noPermissionType;
    }

    /**
     * @return policyType
     */
    public String getPolicyType() {
        return this.policyType;
    }

    public static final class Builder {
        private String authAction; 
        private String authPrincipalDisplayName; 
        private String authPrincipalOwnerId; 
        private String authPrincipalType; 
        private String encodedDiagnosticMessage; 
        private String noPermissionType; 
        private String policyType; 

        private Builder() {
        } 

        private Builder(AccessDeniedDetail model) {
            this.authAction = model.authAction;
            this.authPrincipalDisplayName = model.authPrincipalDisplayName;
            this.authPrincipalOwnerId = model.authPrincipalOwnerId;
            this.authPrincipalType = model.authPrincipalType;
            this.encodedDiagnosticMessage = model.encodedDiagnosticMessage;
            this.noPermissionType = model.noPermissionType;
            this.policyType = model.policyType;
        } 

        /**
         * <p>The denied RAM action.</p>
         * 
         * <strong>example:</strong>
         * <p>paidlc:GetPaiDashboard</p>
         */
        public Builder authAction(String authAction) {
            this.authAction = authAction;
            return this;
        }

        /**
         * <p>The display name of the authentication principal.</p>
         * 
         * <strong>example:</strong>
         * <p>201432896739125508</p>
         */
        public Builder authPrincipalDisplayName(String authPrincipalDisplayName) {
            this.authPrincipalDisplayName = authPrincipalDisplayName;
            return this;
        }

        /**
         * <p>The Alibaba Cloud account ID of the authentication principal.</p>
         * 
         * <strong>example:</strong>
         * <p>1204093482560110</p>
         */
        public Builder authPrincipalOwnerId(String authPrincipalOwnerId) {
            this.authPrincipalOwnerId = authPrincipalOwnerId;
            return this;
        }

        /**
         * <p>The authentication principal type.</p>
         * 
         * <strong>example:</strong>
         * <p>SubUser</p>
         */
        public Builder authPrincipalType(String authPrincipalType) {
            this.authPrincipalType = authPrincipalType;
            return this;
        }

        /**
         * <p>The encoded diagnostic message.</p>
         * 
         * <strong>example:</strong>
         * <p>AQIBIAAA</p>
         */
        public Builder encodedDiagnosticMessage(String encodedDiagnosticMessage) {
            this.encodedDiagnosticMessage = encodedDiagnosticMessage;
            return this;
        }

        /**
         * <p>The permission denial type.</p>
         * 
         * <strong>example:</strong>
         * <p>ImplicitDeny</p>
         */
        public Builder noPermissionType(String noPermissionType) {
            this.noPermissionType = noPermissionType;
            return this;
        }

        /**
         * <p>The hit policy type.</p>
         * 
         * <strong>example:</strong>
         * <p>AccountLevelIdentityBasedPolicy</p>
         */
        public Builder policyType(String policyType) {
            this.policyType = policyType;
            return this;
        }

        public AccessDeniedDetail build() {
            return new AccessDeniedDetail(this);
        } 

    } 

}
