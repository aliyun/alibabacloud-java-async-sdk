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
 * {@link CreateFirewallPolicyRequest} extends {@link RequestModel}
 *
 * <p>CreateFirewallPolicyRequest</p>
 */
public class CreateFirewallPolicyRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FirewallRules")
    private java.util.List<FirewallRules> firewallRules;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    private CreateFirewallPolicyRequest(Builder builder) {
        super(builder);
        this.description = builder.description;
        this.firewallRules = builder.firewallRules;
        this.name = builder.name;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateFirewallPolicyRequest create() {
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

    public static final class Builder extends Request.Builder<CreateFirewallPolicyRequest, Builder> {
        private String description; 
        private java.util.List<FirewallRules> firewallRules; 
        private String name; 

        private Builder() {
            super();
        } 

        private Builder(CreateFirewallPolicyRequest request) {
            super(request);
            this.description = request.description;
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
         * <p>The array of firewall rules.</p>
         */
        public Builder firewallRules(java.util.List<FirewallRules> firewallRules) {
            String firewallRulesShrink = shrink(firewallRules, "FirewallRules", "json");
            this.putQueryParameter("FirewallRules", firewallRulesShrink);
            this.firewallRules = firewallRules;
            return this;
        }

        /**
         * <p>The firewall Policy Name.</p>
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
        public CreateFirewallPolicyRequest build() {
            return new CreateFirewallPolicyRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateFirewallPolicyRequest} extends {@link TeaModel}
     *
     * <p>CreateFirewallPolicyRequest</p>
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
             * <p>The network layer or transport layer protocol.</p>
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
