// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link UpdateTenantUserRolesRequest} extends {@link RequestModel}
 *
 * <p>UpdateTenantUserRolesRequest</p>
 */
public class UpdateTenantUserRolesRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("accountId")
    private String accountId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("grant")
    private java.util.List<String> grant;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("revoke")
    private java.util.List<String> revoke;

    private UpdateTenantUserRolesRequest(Builder builder) {
        super(builder);
        this.accountId = builder.accountId;
        this.grant = builder.grant;
        this.revoke = builder.revoke;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateTenantUserRolesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accountId
     */
    public String getAccountId() {
        return this.accountId;
    }

    /**
     * @return grant
     */
    public java.util.List<String> getGrant() {
        return this.grant;
    }

    /**
     * @return revoke
     */
    public java.util.List<String> getRevoke() {
        return this.revoke;
    }

    public static final class Builder extends Request.Builder<UpdateTenantUserRolesRequest, Builder> {
        private String accountId; 
        private java.util.List<String> grant; 
        private java.util.List<String> revoke; 

        private Builder() {
            super();
        } 

        private Builder(UpdateTenantUserRolesRequest request) {
            super(request);
            this.accountId = request.accountId;
            this.grant = request.grant;
            this.revoke = request.revoke;
        } 

        /**
         * <p>The user account ID in the MaxCompute tenant.</p>
         * 
         * <strong>example:</strong>
         * <p>100931896542****</p>
         */
        public Builder accountId(String accountId) {
            this.putBodyParameter("accountId", accountId);
            this.accountId = accountId;
            return this;
        }

        /**
         * <p>The list of tenant role names to be granted to the user.</p>
         */
        public Builder grant(java.util.List<String> grant) {
            this.putBodyParameter("grant", grant);
            this.grant = grant;
            return this;
        }

        /**
         * <p>The list of tenant role names to be revoked from the user.</p>
         */
        public Builder revoke(java.util.List<String> revoke) {
            this.putBodyParameter("revoke", revoke);
            this.revoke = revoke;
            return this;
        }

        @Override
        public UpdateTenantUserRolesRequest build() {
            return new UpdateTenantUserRolesRequest(this);
        } 

    } 

}
