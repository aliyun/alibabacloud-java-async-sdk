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
 * {@link DescribeFirewallPolicyResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeFirewallPolicyResponseBody</p>
 */
public class DescribeFirewallPolicyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CreateTime")
    private String createTime;

    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("FirewallPolicyId")
    private String firewallPolicyId;

    @com.aliyun.core.annotation.NameInMap("FirewallRules")
    private java.util.List<FirewallRules> firewallRules;

    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("UpdateTime")
    private String updateTime;

    private DescribeFirewallPolicyResponseBody(Builder builder) {
        this.createTime = builder.createTime;
        this.description = builder.description;
        this.firewallPolicyId = builder.firewallPolicyId;
        this.firewallRules = builder.firewallRules;
        this.name = builder.name;
        this.requestId = builder.requestId;
        this.status = builder.status;
        this.updateTime = builder.updateTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeFirewallPolicyResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return createTime
     */
    public String getCreateTime() {
        return this.createTime;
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

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return updateTime
     */
    public String getUpdateTime() {
        return this.updateTime;
    }

    public static final class Builder {
        private String createTime; 
        private String description; 
        private String firewallPolicyId; 
        private java.util.List<FirewallRules> firewallRules; 
        private String name; 
        private String requestId; 
        private String status; 
        private String updateTime; 

        private Builder() {
        } 

        private Builder(DescribeFirewallPolicyResponseBody model) {
            this.createTime = model.createTime;
            this.description = model.description;
            this.firewallPolicyId = model.firewallPolicyId;
            this.firewallRules = model.firewallRules;
            this.name = model.name;
            this.requestId = model.requestId;
            this.status = model.status;
            this.updateTime = model.updateTime;
        } 

        /**
         * <p>The time when the firewall policy was created.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-25 16:25:31</p>
         */
        public Builder createTime(String createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The description of the firewall policy.</p>
         * 
         * <strong>example:</strong>
         * <p>firewall1</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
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
         * <p>The firewall rules.</p>
         */
        public Builder firewallRules(java.util.List<FirewallRules> firewallRules) {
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
            this.name = name;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>896D338C-E4F4-41EC-A154-D605E5DE****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The status of the firewall policy.</p>
         * 
         * <strong>example:</strong>
         * <p>Available</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The time when the firewall policy was updated.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-25 16:25:31</p>
         */
        public Builder updateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }

        public DescribeFirewallPolicyResponseBody build() {
            return new DescribeFirewallPolicyResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeFirewallPolicyResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeFirewallPolicyResponseBody</p>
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
             * <p>rule1</p>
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
