// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.pvtz20180101.models;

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
 * {@link UpdateResolverRuleRequest} extends {@link RequestModel}
 *
 * <p>UpdateResolverRuleRequest</p>
 */
public class UpdateResolverRuleRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndpointId")
    private String endpointId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ForwardIp")
    private java.util.List<ForwardIp> forwardIp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PriorityForwardConfigs")
    private java.util.List<PriorityForwardConfigs> priorityForwardConfigs;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RuleId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String ruleId;

    private UpdateResolverRuleRequest(Builder builder) {
        super(builder);
        this.endpointId = builder.endpointId;
        this.forwardIp = builder.forwardIp;
        this.lang = builder.lang;
        this.name = builder.name;
        this.priorityForwardConfigs = builder.priorityForwardConfigs;
        this.ruleId = builder.ruleId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateResolverRuleRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return endpointId
     */
    public String getEndpointId() {
        return this.endpointId;
    }

    /**
     * @return forwardIp
     */
    public java.util.List<ForwardIp> getForwardIp() {
        return this.forwardIp;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return priorityForwardConfigs
     */
    public java.util.List<PriorityForwardConfigs> getPriorityForwardConfigs() {
        return this.priorityForwardConfigs;
    }

    /**
     * @return ruleId
     */
    public String getRuleId() {
        return this.ruleId;
    }

    public static final class Builder extends Request.Builder<UpdateResolverRuleRequest, Builder> {
        private String endpointId; 
        private java.util.List<ForwardIp> forwardIp; 
        private String lang; 
        private String name; 
        private java.util.List<PriorityForwardConfigs> priorityForwardConfigs; 
        private String ruleId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateResolverRuleRequest request) {
            super(request);
            this.endpointId = request.endpointId;
            this.forwardIp = request.forwardIp;
            this.lang = request.lang;
            this.name = request.name;
            this.priorityForwardConfigs = request.priorityForwardConfigs;
            this.ruleId = request.ruleId;
        } 

        /**
         * <p>The ID of the endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>hr****</p>
         */
        public Builder endpointId(String endpointId) {
            this.putQueryParameter("EndpointId", endpointId);
            this.endpointId = endpointId;
            return this;
        }

        /**
         * <p>The list of IP addresses and ports of external DNS servers. These are the IP addresses and ports of the destination servers to which DNS query traffic is forwarded. You can specify up to six destination servers. Both private and public IP addresses are supported.</p>
         * <blockquote>
         * <p>If the specified external DNS server uses a public IP address and the ECS instances in the VPC of your outbound endpoint are not assigned public IP addresses, activate NAT Gateway and create and manage SNAT entries for the VPC NAT gateway.</p>
         * </blockquote>
         */
        public Builder forwardIp(java.util.List<ForwardIp> forwardIp) {
            this.putQueryParameter("ForwardIp", forwardIp);
            this.forwardIp = forwardIp;
            return this;
        }

        /**
         * <p>The language of the response. Valid values:</p>
         * <ul>
         * <li>zh: Chinese.</li>
         * <li>en: English.
         * Default value: en.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>en</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The name of the forwarding rule.</p>
         * 
         * <strong>example:</strong>
         * <p>ForwardingRule-test</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The list of priority forwarding configurations.</p>
         */
        public Builder priorityForwardConfigs(java.util.List<PriorityForwardConfigs> priorityForwardConfigs) {
            this.putQueryParameter("PriorityForwardConfigs", priorityForwardConfigs);
            this.priorityForwardConfigs = priorityForwardConfigs;
            return this;
        }

        /**
         * <p>The ID of the forwarding rule.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>hr****</p>
         */
        public Builder ruleId(String ruleId) {
            this.putQueryParameter("RuleId", ruleId);
            this.ruleId = ruleId;
            return this;
        }

        @Override
        public UpdateResolverRuleRequest build() {
            return new UpdateResolverRuleRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateResolverRuleRequest} extends {@link TeaModel}
     *
     * <p>UpdateResolverRuleRequest</p>
     */
    public static class ForwardIp extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Ip")
        private String ip;

        @com.aliyun.core.annotation.NameInMap("Port")
        private Integer port;

        private ForwardIp(Builder builder) {
            this.ip = builder.ip;
            this.port = builder.port;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ForwardIp create() {
            return builder().build();
        }

        /**
         * @return ip
         */
        public String getIp() {
            return this.ip;
        }

        /**
         * @return port
         */
        public Integer getPort() {
            return this.port;
        }

        public static final class Builder {
            private String ip; 
            private Integer port; 

            private Builder() {
            } 

            private Builder(ForwardIp model) {
                this.ip = model.ip;
                this.port = model.port;
            } 

            /**
             * <p>The destination IP address for forwarding.</p>
             * <blockquote>
             * <p>IP addresses in the following ranges are reserved for the system and cannot be configured as IP addresses of the external DNS system:
             *  100.100.2.136-100.100.2.138
             *  100.100.2.116-100.100.2.118</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>172.16.XX.XX</p>
             */
            public Builder ip(String ip) {
                this.ip = ip;
                return this;
            }

            /**
             * <p>The port number of the destination IP address for forwarding.</p>
             * 
             * <strong>example:</strong>
             * <p>8080</p>
             */
            public Builder port(Integer port) {
                this.port = port;
                return this;
            }

            public ForwardIp build() {
                return new ForwardIp(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateResolverRuleRequest} extends {@link TeaModel}
     *
     * <p>UpdateResolverRuleRequest</p>
     */
    public static class PriorityForwardConfigs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AlidnsServiceAddresses")
        private java.util.List<String> alidnsServiceAddresses;

        @com.aliyun.core.annotation.NameInMap("CustomAddresses")
        private java.util.List<String> customAddresses;

        @com.aliyun.core.annotation.NameInMap("EnableStatus")
        private String enableStatus;

        @com.aliyun.core.annotation.NameInMap("Priority")
        private Integer priority;

        @com.aliyun.core.annotation.NameInMap("Protocol")
        private String protocol;

        private PriorityForwardConfigs(Builder builder) {
            this.alidnsServiceAddresses = builder.alidnsServiceAddresses;
            this.customAddresses = builder.customAddresses;
            this.enableStatus = builder.enableStatus;
            this.priority = builder.priority;
            this.protocol = builder.protocol;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PriorityForwardConfigs create() {
            return builder().build();
        }

        /**
         * @return alidnsServiceAddresses
         */
        public java.util.List<String> getAlidnsServiceAddresses() {
            return this.alidnsServiceAddresses;
        }

        /**
         * @return customAddresses
         */
        public java.util.List<String> getCustomAddresses() {
            return this.customAddresses;
        }

        /**
         * @return enableStatus
         */
        public String getEnableStatus() {
            return this.enableStatus;
        }

        /**
         * @return priority
         */
        public Integer getPriority() {
            return this.priority;
        }

        /**
         * @return protocol
         */
        public String getProtocol() {
            return this.protocol;
        }

        public static final class Builder {
            private java.util.List<String> alidnsServiceAddresses; 
            private java.util.List<String> customAddresses; 
            private String enableStatus; 
            private Integer priority; 
            private String protocol; 

            private Builder() {
            } 

            private Builder(PriorityForwardConfigs model) {
                this.alidnsServiceAddresses = model.alidnsServiceAddresses;
                this.customAddresses = model.customAddresses;
                this.enableStatus = model.enableStatus;
                this.priority = model.priority;
                this.protocol = model.protocol;
            } 

            /**
             * <p>The list of DNS over HTTPS (DoH) service addresses provided by Alibaba Cloud DNS.</p>
             */
            public Builder alidnsServiceAddresses(java.util.List<String> alidnsServiceAddresses) {
                this.alidnsServiceAddresses = alidnsServiceAddresses;
                return this;
            }

            /**
             * <p>The list of custom DoH service addresses.</p>
             */
            public Builder customAddresses(java.util.List<String> customAddresses) {
                this.customAddresses = customAddresses;
                return this;
            }

            /**
             * <p>The enabling status of the priority forwarding configuration. Valid values:</p>
             * <ul>
             * <li>enable: Enabled.</li>
             * <li>disable: Disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>enable</p>
             */
            public Builder enableStatus(String enableStatus) {
                this.enableStatus = enableStatus;
                return this;
            }

            /**
             * <p>The priority of the priority forwarding configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder priority(Integer priority) {
                this.priority = priority;
                return this;
            }

            /**
             * <p>The protocol used for priority forwarding.</p>
             * 
             * <strong>example:</strong>
             * <p>doh</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            public PriorityForwardConfigs build() {
                return new PriorityForwardConfigs(this);
            } 

        } 

    }
}
