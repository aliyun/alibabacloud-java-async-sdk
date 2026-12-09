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
 * {@link UpdateFirewallPolicyRequest} extends {@link RequestModel}
 *
 * <p>UpdateFirewallPolicyRequest</p>
 */
public class UpdateFirewallPolicyRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FirewallPolicyId")
    private String firewallPolicyId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FirewallRules")
    private java.util.List<FirewallRules> firewallRules;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    private UpdateFirewallPolicyRequest(Builder builder) {
        super(builder);
        this.description = builder.description;
        this.firewallPolicyId = builder.firewallPolicyId;
        this.firewallRules = builder.firewallRules;
        this.name = builder.name;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateFirewallPolicyRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return firewallPolicyId
     */
    public String getFirewallPolicyId() {
        return this.firewallPolicyId;
    }

    /**
     * @return firewallRules
     */
    public java.util.List<FirewallRules> getFirewallRules() {
        return this.firewallRules;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    public static final class Builder extends Request.Builder<UpdateFirewallPolicyRequest, Builder> {
        private String description; 
        private String firewallPolicyId; 
        private java.util.List<FirewallRules> firewallRules; 
        private String name; 

        private Builder() {
            super();
        } 

        private Builder(UpdateFirewallPolicyRequest request) {
            super(request);
            this.description = request.description;
            this.firewallPolicyId = request.firewallPolicyId;
            this.firewallRules = request.firewallRules;
            this.name = request.name;
        } 

        /**
         * <p>The description of the firewall policy.</p>
         * 
         * <strong>example:</strong>
         * <p>firewall1</p>
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The firewall policy ID.</p>
         * 
         * <strong>example:</strong>
         * <p>fw-xxx</p>
         */
        public Builder firewallPolicyId(String firewallPolicyId) {
            this.putQueryParameter("FirewallPolicyId", firewallPolicyId);
            this.firewallPolicyId = firewallPolicyId;
            return this;
        }

        /**
         * <p>The array of firewall policy rules.</p>
         */
        public Builder firewallRules(java.util.List<FirewallRules> firewallRules) {
            String firewallRulesShrink = shrink(firewallRules, "FirewallRules", "json");
            this.putQueryParameter("FirewallRules", firewallRulesShrink);
            this.firewallRules = firewallRules;
            return this;
        }

        /**
         * <p>The firewall policy name.</p>
         * 
         * <strong>example:</strong>
         * <p>firewall1</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
            return this;
        }

        @Override
        public UpdateFirewallPolicyRequest build() {
            return new UpdateFirewallPolicyRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateFirewallPolicyRequest} extends {@link TeaModel}
     *
     * <p>UpdateFirewallPolicyRequest</p>
     */
    public static class FirewallRules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("IpProtocol")
        private String ipProtocol;

        @com.aliyun.core.annotation.NameInMap("PortRange")
        private String portRange;

        @com.aliyun.core.annotation.NameInMap("SourceCidrIp")
        private String sourceCidrIp;

        private FirewallRules(Builder builder) {
            this.description = builder.description;
            this.ipProtocol = builder.ipProtocol;
            this.portRange = builder.portRange;
            this.sourceCidrIp = builder.sourceCidrIp;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FirewallRules create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return ipProtocol
         */
        public String getIpProtocol() {
            return this.ipProtocol;
        }

        /**
         * @return portRange
         */
        public String getPortRange() {
            return this.portRange;
        }

        /**
         * @return sourceCidrIp
         */
        public String getSourceCidrIp() {
            return this.sourceCidrIp;
        }

        public static final class Builder {
            private String description; 
            private String ipProtocol; 
            private String portRange; 
            private String sourceCidrIp; 

            private Builder() {
            } 

            private Builder(FirewallRules model) {
                this.description = model.description;
                this.ipProtocol = model.ipProtocol;
                this.portRange = model.portRange;
                this.sourceCidrIp = model.sourceCidrIp;
            } 

            /**
             * <p>The description of the rule.</p>
             * 
             * <strong>example:</strong>
             * <p>Rule1</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The network or transport layer protocol.</p>
             * 
             * <strong>example:</strong>
             * <p>TCP</p>
             */
            public Builder ipProtocol(String ipProtocol) {
                this.ipProtocol = ipProtocol;
                return this;
            }

            /**
             * <p>The port range.</p>
             * 
             * <strong>example:</strong>
             * <p>22/22</p>
             */
            public Builder portRange(String portRange) {
                this.portRange = portRange;
                return this;
            }

            /**
             * <p>The source CIDR block.</p>
             * 
             * <strong>example:</strong>
             * <p>10.0.0.0/8</p>
             */
            public Builder sourceCidrIp(String sourceCidrIp) {
                this.sourceCidrIp = sourceCidrIp;
                return this;
            }

            public FirewallRules build() {
                return new FirewallRules(this);
            } 

        } 

    }
}
