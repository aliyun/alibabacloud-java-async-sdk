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
 * {@link CreateFirewallPolicyResponseBody} extends {@link TeaModel}
 *
 * <p>CreateFirewallPolicyResponseBody</p>
 */
public class CreateFirewallPolicyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("FirewallPolicyId")
    private String firewallPolicyId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private CreateFirewallPolicyResponseBody(Builder builder) {
        this.firewallPolicyId = builder.firewallPolicyId;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateFirewallPolicyResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return firewallPolicyId
     */
    public String getFirewallPolicyId() {
        return this.firewallPolicyId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String firewallPolicyId; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(CreateFirewallPolicyResponseBody model) {
            this.firewallPolicyId = model.firewallPolicyId;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The ID of the firewall policy.</p>
         * 
         * <strong>example:</strong>
         * <p>fw-xxx</p>
         */
        public Builder firewallPolicyId(String firewallPolicyId) {
            this.firewallPolicyId = firewallPolicyId;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>04F0F334-1335-436C-A1D7-6C044FE7****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public CreateFirewallPolicyResponseBody build() {
            return new CreateFirewallPolicyResponseBody(this);
        } 

    } 

}
