// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ddoscoo20200101.models;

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
 * {@link DescribeNetworkRulesResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeNetworkRulesResponseBody</p>
 */
public class DescribeNetworkRulesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("NetworkRules")
    private java.util.List<NetworkRules> networkRules;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Long totalCount;

    private DescribeNetworkRulesResponseBody(Builder builder) {
        this.networkRules = builder.networkRules;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeNetworkRulesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return networkRules
     */
    public java.util.List<NetworkRules> getNetworkRules() {
        return this.networkRules;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<NetworkRules> networkRules; 
        private String requestId; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(DescribeNetworkRulesResponseBody model) {
            this.networkRules = model.networkRules;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The port forwarding rules.</p>
         */
        public Builder networkRules(java.util.List<NetworkRules> networkRules) {
            this.networkRules = networkRules;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>8597F235-FA5E-4FC7-BAD9-E4C0B01BC771</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of port forwarding rules.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeNetworkRulesResponseBody build() {
            return new DescribeNetworkRulesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeNetworkRulesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeNetworkRulesResponseBody</p>
     */
    public static class NetworkRules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BackendPort")
        private Integer backendPort;

        @com.aliyun.core.annotation.NameInMap("FrontendPort")
        private Integer frontendPort;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("IpMode")
        private String ipMode;

        @com.aliyun.core.annotation.NameInMap("IsAutoCreate")
        private Boolean isAutoCreate;

        @com.aliyun.core.annotation.NameInMap("PayloadRuleEnable")
        private Long payloadRuleEnable;

        @com.aliyun.core.annotation.NameInMap("Protocol")
        private String protocol;

        @com.aliyun.core.annotation.NameInMap("ProxyEnable")
        private Long proxyEnable;

        @com.aliyun.core.annotation.NameInMap("ProxyStatus")
        private String proxyStatus;

        @com.aliyun.core.annotation.NameInMap("RealServers")
        private java.util.List<String> realServers;

        @com.aliyun.core.annotation.NameInMap("Remark")
        private String remark;

        private NetworkRules(Builder builder) {
            this.backendPort = builder.backendPort;
            this.frontendPort = builder.frontendPort;
            this.instanceId = builder.instanceId;
            this.ipMode = builder.ipMode;
            this.isAutoCreate = builder.isAutoCreate;
            this.payloadRuleEnable = builder.payloadRuleEnable;
            this.protocol = builder.protocol;
            this.proxyEnable = builder.proxyEnable;
            this.proxyStatus = builder.proxyStatus;
            this.realServers = builder.realServers;
            this.remark = builder.remark;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NetworkRules create() {
            return builder().build();
        }

        /**
         * @return backendPort
         */
        public Integer getBackendPort() {
            return this.backendPort;
        }

        /**
         * @return frontendPort
         */
        public Integer getFrontendPort() {
            return this.frontendPort;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return ipMode
         */
        public String getIpMode() {
            return this.ipMode;
        }

        /**
         * @return isAutoCreate
         */
        public Boolean getIsAutoCreate() {
            return this.isAutoCreate;
        }

        /**
         * @return payloadRuleEnable
         */
        public Long getPayloadRuleEnable() {
            return this.payloadRuleEnable;
        }

        /**
         * @return protocol
         */
        public String getProtocol() {
            return this.protocol;
        }

        /**
         * @return proxyEnable
         */
        public Long getProxyEnable() {
            return this.proxyEnable;
        }

        /**
         * @return proxyStatus
         */
        public String getProxyStatus() {
            return this.proxyStatus;
        }

        /**
         * @return realServers
         */
        public java.util.List<String> getRealServers() {
            return this.realServers;
        }

        /**
         * @return remark
         */
        public String getRemark() {
            return this.remark;
        }

        public static final class Builder {
            private Integer backendPort; 
            private Integer frontendPort; 
            private String instanceId; 
            private String ipMode; 
            private Boolean isAutoCreate; 
            private Long payloadRuleEnable; 
            private String protocol; 
            private Long proxyEnable; 
            private String proxyStatus; 
            private java.util.List<String> realServers; 
            private String remark; 

            private Builder() {
            } 

            private Builder(NetworkRules model) {
                this.backendPort = model.backendPort;
                this.frontendPort = model.frontendPort;
                this.instanceId = model.instanceId;
                this.ipMode = model.ipMode;
                this.isAutoCreate = model.isAutoCreate;
                this.payloadRuleEnable = model.payloadRuleEnable;
                this.protocol = model.protocol;
                this.proxyEnable = model.proxyEnable;
                this.proxyStatus = model.proxyStatus;
                this.realServers = model.realServers;
                this.remark = model.remark;
            } 

            /**
             * <p>The origin server port.</p>
             * 
             * <strong>example:</strong>
             * <p>80</p>
             */
            public Builder backendPort(Integer backendPort) {
                this.backendPort = backendPort;
                return this;
            }

            /**
             * <p>The redirection port.</p>
             * 
             * <strong>example:</strong>
             * <p>80</p>
             */
            public Builder frontendPort(Integer frontendPort) {
                this.frontendPort = frontendPort;
                return this;
            }

            /**
             * <p>The ID of the Anti-DDoS Pro or Anti-DDoS Premium instance.</p>
             * 
             * <strong>example:</strong>
             * <p>ddoscoo-cn-mp91j1ao****</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The IP forwarding mode. Valid values:</p>
             * <ul>
             * <li><strong>v6tov4</strong>: The IP versions of the origin server and the client are the same. Requests from IPv4 clients are forwarded to IPv4 origin servers, and requests from IPv6 clients are forwarded to IPv6 origin servers.</li>
             * <li><strong>fnat</strong>: Requests from IPv6 clients are forwarded to IPv4 origin servers.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>fnat</p>
             */
            public Builder ipMode(String ipMode) {
                this.ipMode = ipMode;
                return this;
            }

            /**
             * <p>Specifies whether automatic creation is enabled. Valid values:</p>
             * <ul>
             * <li><strong>true</strong>: yes</li>
             * <li><strong>false</strong>: no</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isAutoCreate(Boolean isAutoCreate) {
                this.isAutoCreate = isAutoCreate;
                return this;
            }

            /**
             * <p>The switch for the payload policy module. Valid values:</p>
             * <ul>
             * <li>1: enabled</li>
             * <li>0: disabled</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder payloadRuleEnable(Long payloadRuleEnable) {
                this.payloadRuleEnable = payloadRuleEnable;
                return this;
            }

            /**
             * <p>The forwarding protocol. Valid values:</p>
             * <ul>
             * <li><strong>tcp</strong></li>
             * <li><strong>udp</strong></li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>tcp</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            /**
             * <p>The traffic redirection switch. Valid values:</p>
             * <ul>
             * <li>0: enabled</li>
             * <li>1: disabled</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder proxyEnable(Long proxyEnable) {
                this.proxyEnable = proxyEnable;
                return this;
            }

            /**
             * <p>The traffic redirection status. Valid values:</p>
             * <ul>
             * <li>on: effective</li>
             * <li>off: ineffective</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>on</p>
             */
            public Builder proxyStatus(String proxyStatus) {
                this.proxyStatus = proxyStatus;
                return this;
            }

            /**
             * <p>The IP addresses of the origin servers.</p>
             */
            public Builder realServers(java.util.List<String> realServers) {
                this.realServers = realServers;
                return this;
            }

            /**
             * <p>The remarks for the port forwarding rule.</p>
             * 
             * <strong>example:</strong>
             * <p>Test</p>
             */
            public Builder remark(String remark) {
                this.remark = remark;
                return this;
            }

            public NetworkRules build() {
                return new NetworkRules(this);
            } 

        } 

    }
}
