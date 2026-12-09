// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ehpcinstant20230701.models;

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
 * {@link DeleteFirewallPolicyRequest} extends {@link RequestModel}
 *
 * <p>DeleteFirewallPolicyRequest</p>
 */
public class DeleteFirewallPolicyRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FirewallPolicyId")
    private String firewallPolicyId;

    private DeleteFirewallPolicyRequest(Builder builder) {
        super(builder);
        this.firewallPolicyId = builder.firewallPolicyId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteFirewallPolicyRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return firewallPolicyId
     */
    public String getFirewallPolicyId() {
        return this.firewallPolicyId;
    }

    public static final class Builder extends Request.Builder<DeleteFirewallPolicyRequest, Builder> {
        private String firewallPolicyId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteFirewallPolicyRequest request) {
            super(request);
            this.firewallPolicyId = request.firewallPolicyId;
        } 

        /**
         * <p>The ID of the firewall policy.</p>
         * 
         * <strong>example:</strong>
         * <p>fw-xxx</p>
         */
        public Builder firewallPolicyId(String firewallPolicyId) {
            this.putQueryParameter("FirewallPolicyId", firewallPolicyId);
            this.firewallPolicyId = firewallPolicyId;
            return this;
        }

        @Override
        public DeleteFirewallPolicyRequest build() {
            return new DeleteFirewallPolicyRequest(this);
        } 

    } 

}
