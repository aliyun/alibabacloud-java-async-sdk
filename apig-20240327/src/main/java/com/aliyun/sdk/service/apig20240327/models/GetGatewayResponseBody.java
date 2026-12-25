// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.apig20240327.models;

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
 * {@link GetGatewayResponseBody} extends {@link TeaModel}
 *
 * <p>GetGatewayResponseBody</p>
 */
public class GetGatewayResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetGatewayResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetGatewayResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private String message; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetGatewayResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The response status code.</p>
         * 
         * <strong>example:</strong>
         * <p>Ok</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The response data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The response message.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0F138FFC-6E2B-56C1-9BAB-A67462E339D1</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetGatewayResponseBody build() {
            return new GetGatewayResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetGatewayResponseBody} extends {@link TeaModel}
     *
     * <p>GetGatewayResponseBody</p>
     */
    public static class Environments extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("alias")
        private String alias;

        @com.aliyun.core.annotation.NameInMap("environmentId")
        private String environmentId;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        private Environments(Builder builder) {
            this.alias = builder.alias;
            this.environmentId = builder.environmentId;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Environments create() {
            return builder().build();
        }

        /**
         * @return alias
         */
        public String getAlias() {
            return this.alias;
        }

        /**
         * @return environmentId
         */
        public String getEnvironmentId() {
            return this.environmentId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private String alias; 
            private String environmentId; 
            private String name; 

            private Builder() {
            } 

            private Builder(Environments model) {
                this.alias = model.alias;
                this.environmentId = model.environmentId;
                this.name = model.name;
            } 

            /**
             * <p>The environment alias.</p>
             * 
             * <strong>example:</strong>
             * <p>Default environment</p>
             */
            public Builder alias(String alias) {
                this.alias = alias;
                return this;
            }

            /**
             * <p>The environment ID.</p>
             * 
             * <strong>example:</strong>
             * <p>env-cp9uhudlht***</p>
             */
            public Builder environmentId(String environmentId) {
                this.environmentId = environmentId;
                return this;
            }

            /**
             * <p>The environment name.</p>
             * 
             * <strong>example:</strong>
             * <p>default-gw-cp9ugg5***</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public Environments build() {
                return new Environments(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetGatewayResponseBody} extends {@link TeaModel}
     *
     * <p>GetGatewayResponseBody</p>
     */
    public static class GatewayOperation extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enterpriseUpgrading")
        private Boolean enterpriseUpgrading;

        private GatewayOperation(Builder builder) {
            this.enterpriseUpgrading = builder.enterpriseUpgrading;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static GatewayOperation create() {
            return builder().build();
        }

        /**
         * @return enterpriseUpgrading
         */
        public Boolean getEnterpriseUpgrading() {
            return this.enterpriseUpgrading;
        }

        public static final class Builder {
            private Boolean enterpriseUpgrading; 

            private Builder() {
            } 

            private Builder(GatewayOperation model) {
                this.enterpriseUpgrading = model.enterpriseUpgrading;
            } 

            /**
             * <p>Indicates whether the Standard Edition AI gateway is being upgraded to the Enterprise Edition.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enterpriseUpgrading(Boolean enterpriseUpgrading) {
                this.enterpriseUpgrading = enterpriseUpgrading;
                return this;
            }

            public GatewayOperation build() {
                return new GatewayOperation(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetGatewayResponseBody} extends {@link TeaModel}
     *
     * <p>GetGatewayResponseBody</p>
     */
    public static class Ports extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("port")
        private Integer port;

        @com.aliyun.core.annotation.NameInMap("protocol")
        private String protocol;

        private Ports(Builder builder) {
            this.port = builder.port;
            this.protocol = builder.protocol;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Ports create() {
            return builder().build();
        }

        /**
         * @return port
         */
        public Integer getPort() {
            return this.port;
        }

        /**
         * @return protocol
         */
        public String getProtocol() {
            return this.protocol;
        }

        public static final class Builder {
            private Integer port; 
            private String protocol; 

            private Builder() {
            } 

            private Builder(Ports model) {
                this.port = model.port;
                this.protocol = model.protocol;
            } 

            /**
             * <p>The port number.</p>
             * 
             * <strong>example:</strong>
             * <p>443</p>
             */
            public Builder port(Integer port) {
                this.port = port;
                return this;
            }

            /**
             * <p>The protocol. Valid values:</p>
             * <ul>
             * <li>TCP</li>
             * <li>UDP</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>TCP</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            public Ports build() {
                return new Ports(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetGatewayResponseBody} extends {@link TeaModel}
     *
     * <p>GetGatewayResponseBody</p>
     */
    public static class LoadBalancers extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("address")
        private String address;

        @com.aliyun.core.annotation.NameInMap("addressIpVersion")
        private String addressIpVersion;

        @com.aliyun.core.annotation.NameInMap("addressType")
        private String addressType;

        @com.aliyun.core.annotation.NameInMap("gatewayDefault")
        private Boolean gatewayDefault;

        @com.aliyun.core.annotation.NameInMap("ipv4Addresses")
        private java.util.List<String> ipv4Addresses;

        @com.aliyun.core.annotation.NameInMap("ipv6Addresses")
        private java.util.List<String> ipv6Addresses;

        @com.aliyun.core.annotation.NameInMap("loadBalancerId")
        private String loadBalancerId;

        @com.aliyun.core.annotation.NameInMap("mode")
        private String mode;

        @com.aliyun.core.annotation.NameInMap("ports")
        private java.util.List<Ports> ports;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private LoadBalancers(Builder builder) {
            this.address = builder.address;
            this.addressIpVersion = builder.addressIpVersion;
            this.addressType = builder.addressType;
            this.gatewayDefault = builder.gatewayDefault;
            this.ipv4Addresses = builder.ipv4Addresses;
            this.ipv6Addresses = builder.ipv6Addresses;
            this.loadBalancerId = builder.loadBalancerId;
            this.mode = builder.mode;
            this.ports = builder.ports;
            this.status = builder.status;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static LoadBalancers create() {
            return builder().build();
        }

        /**
         * @return address
         */
        public String getAddress() {
            return this.address;
        }

        /**
         * @return addressIpVersion
         */
        public String getAddressIpVersion() {
            return this.addressIpVersion;
        }

        /**
         * @return addressType
         */
        public String getAddressType() {
            return this.addressType;
        }

        /**
         * @return gatewayDefault
         */
        public Boolean getGatewayDefault() {
            return this.gatewayDefault;
        }

        /**
         * @return ipv4Addresses
         */
        public java.util.List<String> getIpv4Addresses() {
            return this.ipv4Addresses;
        }

        /**
         * @return ipv6Addresses
         */
        public java.util.List<String> getIpv6Addresses() {
            return this.ipv6Addresses;
        }

        /**
         * @return loadBalancerId
         */
        public String getLoadBalancerId() {
            return this.loadBalancerId;
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        /**
         * @return ports
         */
        public java.util.List<Ports> getPorts() {
            return this.ports;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String address; 
            private String addressIpVersion; 
            private String addressType; 
            private Boolean gatewayDefault; 
            private java.util.List<String> ipv4Addresses; 
            private java.util.List<String> ipv6Addresses; 
            private String loadBalancerId; 
            private String mode; 
            private java.util.List<Ports> ports; 
            private String status; 
            private String type; 

            private Builder() {
            } 

            private Builder(LoadBalancers model) {
                this.address = model.address;
                this.addressIpVersion = model.addressIpVersion;
                this.addressType = model.addressType;
                this.gatewayDefault = model.gatewayDefault;
                this.ipv4Addresses = model.ipv4Addresses;
                this.ipv6Addresses = model.ipv6Addresses;
                this.loadBalancerId = model.loadBalancerId;
                this.mode = model.mode;
                this.ports = model.ports;
                this.status = model.status;
                this.type = model.type;
            } 

            /**
             * <p>The load balancing address.</p>
             * 
             * <strong>example:</strong>
             * <p>nlb-xoh3pghr***.cn-hangzhou.nlb.aliyuncs.com</p>
             */
            public Builder address(String address) {
                this.address = address;
                return this;
            }

            /**
             * <p>The IP version. Valid values:</p>
             * <ul>
             * <li>ipv4: IPv4.</li>
             * <li>ipv6: IPv6.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ipv4</p>
             */
            public Builder addressIpVersion(String addressIpVersion) {
                this.addressIpVersion = addressIpVersion;
                return this;
            }

            /**
             * <p>The load balancing address type. Valid values:</p>
             * <ul>
             * <li>Internet: Internet.</li>
             * <li>Intranet: Private network.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Internet</p>
             */
            public Builder addressType(String addressType) {
                this.addressType = addressType;
                return this;
            }

            /**
             * <p>Indicates whether the ingress address is the default ingress address of the gateway.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder gatewayDefault(Boolean gatewayDefault) {
                this.gatewayDefault = gatewayDefault;
                return this;
            }

            /**
             * <p>The list of IPv4 addresses.</p>
             */
            public Builder ipv4Addresses(java.util.List<String> ipv4Addresses) {
                this.ipv4Addresses = ipv4Addresses;
                return this;
            }

            /**
             * <p>The list of IPv6 addresses.</p>
             */
            public Builder ipv6Addresses(java.util.List<String> ipv6Addresses) {
                this.ipv6Addresses = ipv6Addresses;
                return this;
            }

            /**
             * <p>The load balancing ID.</p>
             * 
             * <strong>example:</strong>
             * <p>nlb-xoh3pghru7c***</p>
             */
            public Builder loadBalancerId(String loadBalancerId) {
                this.loadBalancerId = loadBalancerId;
                return this;
            }

            /**
             * <p>The load balancing provision mode of the gateway. Valid values:</p>
             * <ul>
             * <li>Managed: Managed by Cloud-native API Gateway.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Managed</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>The list of listener ports.</p>
             */
            public Builder ports(java.util.List<Ports> ports) {
                this.ports = ports;
                return this;
            }

            /**
             * <p>The status of the load balancing. Valid values:</p>
             * <ul>
             * <li>Ready: Active.</li>
             * <li>NotCreate: Not associated with an instance.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Ready</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The load balancing type. Valid values:</p>
             * <ul>
             * <li>NLB: Network Load Balancer (NLB).</li>
             * <li>CLB: Classic Load Balancer (CLB).</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>NLB</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public LoadBalancers build() {
                return new LoadBalancers(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetGatewayResponseBody} extends {@link TeaModel}
     *
     * <p>GetGatewayResponseBody</p>
     */
    public static class MaintenancePeriod extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("endTime")
        private String endTime;

        @com.aliyun.core.annotation.NameInMap("startTime")
        private String startTime;

        private MaintenancePeriod(Builder builder) {
            this.endTime = builder.endTime;
            this.startTime = builder.startTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MaintenancePeriod create() {
            return builder().build();
        }

        /**
         * @return endTime
         */
        public String getEndTime() {
            return this.endTime;
        }

        /**
         * @return startTime
         */
        public String getStartTime() {
            return this.startTime;
        }

        public static final class Builder {
            private String endTime; 
            private String startTime; 

            private Builder() {
            } 

            private Builder(MaintenancePeriod model) {
                this.endTime = model.endTime;
                this.startTime = model.startTime;
            } 

            /**
             * <p>The O&amp;M end time in the HH:mm format.</p>
             * 
             * <strong>example:</strong>
             * <p>06:00</p>
             */
            public Builder endTime(String endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The O&amp;M start time in the HH:mm format.</p>
             * 
             * <strong>example:</strong>
             * <p>02:00</p>
             */
            public Builder startTime(String startTime) {
                this.startTime = startTime;
                return this;
            }

            public MaintenancePeriod build() {
                return new MaintenancePeriod(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetGatewayResponseBody} extends {@link TeaModel}
     *
     * <p>GetGatewayResponseBody</p>
     */
    public static class NetworkAccessConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("endpointSecurityGroupId")
        private String endpointSecurityGroupId;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private NetworkAccessConfig(Builder builder) {
            this.endpointSecurityGroupId = builder.endpointSecurityGroupId;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NetworkAccessConfig create() {
            return builder().build();
        }

        /**
         * @return endpointSecurityGroupId
         */
        public String getEndpointSecurityGroupId() {
            return this.endpointSecurityGroupId;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String endpointSecurityGroupId; 
            private String type; 

            private Builder() {
            } 

            private Builder(NetworkAccessConfig model) {
                this.endpointSecurityGroupId = model.endpointSecurityGroupId;
                this.type = model.type;
            } 

            /**
             * <p>The ID of the security group configured for the private endpoint. The security group belongs to the VPC selected by the user and is an unmanaged security group.</p>
             * 
             * <strong>example:</strong>
             * <p>sg-bp1example123456789</p>
             */
            public Builder endpointSecurityGroupId(String endpointSecurityGroupId) {
                this.endpointSecurityGroupId = endpointSecurityGroupId;
                return this;
            }

            /**
             * <p>The access endpoint type of the gateway. Valid values:</p>
             * <ul>
             * <li>Intranet: private endpoint only</li>
             * <li>InternetAndIntranet: public and private endpoints</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>InternetAndIntranet</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public NetworkAccessConfig build() {
                return new NetworkAccessConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetGatewayResponseBody} extends {@link TeaModel}
     *
     * <p>GetGatewayResponseBody</p>
     */
    public static class Zones extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("zoneId")
        private String zoneId;

        private Zones(Builder builder) {
            this.status = builder.status;
            this.zoneId = builder.zoneId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Zones create() {
            return builder().build();
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        public static final class Builder {
            private String status; 
            private String zoneId; 

            private Builder() {
            } 

            private Builder(Zones model) {
                this.status = model.status;
                this.zoneId = model.zoneId;
            } 

            /**
             * <p>The connection status of the private endpoint in the zone. A value of Connected indicates that the endpoint is connected.</p>
             * 
             * <strong>example:</strong>
             * <p>Connected</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The ID of the zone where the private endpoint resides.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-h</p>
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            public Zones build() {
                return new Zones(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetGatewayResponseBody} extends {@link TeaModel}
     *
     * <p>GetGatewayResponseBody</p>
     */
    public static class PrivateLink extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("connectionStatus")
        private String connectionStatus;

        @com.aliyun.core.annotation.NameInMap("endpointDomain")
        private String endpointDomain;

        @com.aliyun.core.annotation.NameInMap("endpointId")
        private String endpointId;

        @com.aliyun.core.annotation.NameInMap("endpointSecurityGroupId")
        private String endpointSecurityGroupId;

        @com.aliyun.core.annotation.NameInMap("endpointStatus")
        private String endpointStatus;

        @com.aliyun.core.annotation.NameInMap("lastErrorCode")
        private String lastErrorCode;

        @com.aliyun.core.annotation.NameInMap("lastErrorMessage")
        private String lastErrorMessage;

        @com.aliyun.core.annotation.NameInMap("observedAt")
        private String observedAt;

        @com.aliyun.core.annotation.NameInMap("resourceMayBeCharged")
        private Boolean resourceMayBeCharged;

        @com.aliyun.core.annotation.NameInMap("stage")
        private String stage;

        @com.aliyun.core.annotation.NameInMap("zones")
        private java.util.List<Zones> zones;

        private PrivateLink(Builder builder) {
            this.connectionStatus = builder.connectionStatus;
            this.endpointDomain = builder.endpointDomain;
            this.endpointId = builder.endpointId;
            this.endpointSecurityGroupId = builder.endpointSecurityGroupId;
            this.endpointStatus = builder.endpointStatus;
            this.lastErrorCode = builder.lastErrorCode;
            this.lastErrorMessage = builder.lastErrorMessage;
            this.observedAt = builder.observedAt;
            this.resourceMayBeCharged = builder.resourceMayBeCharged;
            this.stage = builder.stage;
            this.zones = builder.zones;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PrivateLink create() {
            return builder().build();
        }

        /**
         * @return connectionStatus
         */
        public String getConnectionStatus() {
            return this.connectionStatus;
        }

        /**
         * @return endpointDomain
         */
        public String getEndpointDomain() {
            return this.endpointDomain;
        }

        /**
         * @return endpointId
         */
        public String getEndpointId() {
            return this.endpointId;
        }

        /**
         * @return endpointSecurityGroupId
         */
        public String getEndpointSecurityGroupId() {
            return this.endpointSecurityGroupId;
        }

        /**
         * @return endpointStatus
         */
        public String getEndpointStatus() {
            return this.endpointStatus;
        }

        /**
         * @return lastErrorCode
         */
        public String getLastErrorCode() {
            return this.lastErrorCode;
        }

        /**
         * @return lastErrorMessage
         */
        public String getLastErrorMessage() {
            return this.lastErrorMessage;
        }

        /**
         * @return observedAt
         */
        public String getObservedAt() {
            return this.observedAt;
        }

        /**
         * @return resourceMayBeCharged
         */
        public Boolean getResourceMayBeCharged() {
            return this.resourceMayBeCharged;
        }

        /**
         * @return stage
         */
        public String getStage() {
            return this.stage;
        }

        /**
         * @return zones
         */
        public java.util.List<Zones> getZones() {
            return this.zones;
        }

        public static final class Builder {
            private String connectionStatus; 
            private String endpointDomain; 
            private String endpointId; 
            private String endpointSecurityGroupId; 
            private String endpointStatus; 
            private String lastErrorCode; 
            private String lastErrorMessage; 
            private String observedAt; 
            private Boolean resourceMayBeCharged; 
            private String stage; 
            private java.util.List<Zones> zones; 

            private Builder() {
            } 

            private Builder(PrivateLink model) {
                this.connectionStatus = model.connectionStatus;
                this.endpointDomain = model.endpointDomain;
                this.endpointId = model.endpointId;
                this.endpointSecurityGroupId = model.endpointSecurityGroupId;
                this.endpointStatus = model.endpointStatus;
                this.lastErrorCode = model.lastErrorCode;
                this.lastErrorMessage = model.lastErrorMessage;
                this.observedAt = model.observedAt;
                this.resourceMayBeCharged = model.resourceMayBeCharged;
                this.stage = model.stage;
                this.zones = model.zones;
            } 

            /**
             * <p>The connection status between the private endpoint and the endpoint service. A value of Connected indicates that the endpoint is connected.</p>
             * 
             * <strong>example:</strong>
             * <p>Connected</p>
             */
            public Builder connectionStatus(String connectionStatus) {
                this.connectionStatus = connectionStatus;
                return this;
            }

            /**
             * <p>The access domain name of the private endpoint, which can be used to access the gateway from the user VPC.</p>
             * 
             * <strong>example:</strong>
             * <p>ep-bp1example123456789.epsrv-bp1example123456789.cn-hangzhou.privatelink.aliyuncs.com</p>
             */
            public Builder endpointDomain(String endpointDomain) {
                this.endpointDomain = endpointDomain;
                return this;
            }

            /**
             * <p>The ID of the private endpoint.</p>
             * 
             * <strong>example:</strong>
             * <p>ep-bp1example123456789</p>
             */
            public Builder endpointId(String endpointId) {
                this.endpointId = endpointId;
                return this;
            }

            /**
             * <p>The ID of the security group configured for the private endpoint.</p>
             * 
             * <strong>example:</strong>
             * <p>sg-bp1example123456789</p>
             */
            public Builder endpointSecurityGroupId(String endpointSecurityGroupId) {
                this.endpointSecurityGroupId = endpointSecurityGroupId;
                return this;
            }

            /**
             * <p>The status of the private endpoint. A value of Active indicates that the endpoint is available.</p>
             * 
             * <strong>example:</strong>
             * <p>Active</p>
             */
            public Builder endpointStatus(String endpointStatus) {
                this.endpointStatus = endpointStatus;
                return this;
            }

            /**
             * <p>The error code of the most recent fault that occurred during the creation or delete procedure of the private network access. This parameter is not returned if no error message is available.</p>
             * 
             * <strong>example:</strong>
             * <p>Forbidden.RAM</p>
             */
            public Builder lastErrorCode(String lastErrorCode) {
                this.lastErrorCode = lastErrorCode;
                return this;
            }

            /**
             * <p>The description of the most recent fault that occurred during the creation or delete procedure of the private network access. You can use this description together with the error code to troubleshoot the issue. This parameter is not returned if no error message is available.</p>
             * 
             * <strong>example:</strong>
             * <p>private ingress CheckProductOpen failed (Forbidden.RAM)</p>
             */
            public Builder lastErrorMessage(String lastErrorMessage) {
                this.lastErrorMessage = lastErrorMessage;
                return this;
            }

            /**
             * <p>The time when the system last obtained the status of the private endpoint. The time is in RFC 3339 format. This parameter is not returned if the status has not been obtained.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-02T10:00:00Z</p>
             */
            public Builder observedAt(String observedAt) {
                this.observedAt = observedAt;
                return this;
            }

            /**
             * <p>Indicates whether the private endpoint may continue to incur charges. A value of true indicates that the endpoint has been created and its release has not been confirmed. A value of false indicates that there is no charge prompt. The actual charges are subject to the bill.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder resourceMayBeCharged(Boolean resourceMayBeCharged) {
                this.resourceMayBeCharged = resourceMayBeCharged;
                return this;
            }

            /**
             * <p>The current processing stage of the private endpoint. A value of Ready indicates that the private endpoint is ready.</p>
             * 
             * <strong>example:</strong>
             * <p>Ready</p>
             */
            public Builder stage(String stage) {
                this.stage = stage;
                return this;
            }

            /**
             * <p>The list of zone information for the private endpoint.</p>
             */
            public Builder zones(java.util.List<Zones> zones) {
                this.zones = zones;
                return this;
            }

            public PrivateLink build() {
                return new PrivateLink(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetGatewayResponseBody} extends {@link TeaModel}
     *
     * <p>GetGatewayResponseBody</p>
     */
    public static class SecurityGroup extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("securityGroupId")
        private String securityGroupId;

        private SecurityGroup(Builder builder) {
            this.name = builder.name;
            this.securityGroupId = builder.securityGroupId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SecurityGroup create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return securityGroupId
         */
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public static final class Builder {
            private String name; 
            private String securityGroupId; 

            private Builder() {
            } 

            private Builder(SecurityGroup model) {
                this.name = model.name;
                this.securityGroupId = model.securityGroupId;
            } 

            /**
             * <p>The security group name.</p>
             * 
             * <strong>example:</strong>
             * <p>APIG-sg-gw-cq7ke5ll***</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The security group ID.</p>
             * 
             * <strong>example:</strong>
             * <p>sg-bp16tafq9***</p>
             */
            public Builder securityGroupId(String securityGroupId) {
                this.securityGroupId = securityGroupId;
                return this;
            }

            public SecurityGroup build() {
                return new SecurityGroup(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetGatewayResponseBody} extends {@link TeaModel}
     *
     * <p>GetGatewayResponseBody</p>
     */
    public static class Tags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("value")
        private String value;

        private Tags(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tags create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String value; 

            private Builder() {
            } 

            private Builder(Tags model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The key of the resource tag.</p>
             * 
             * <strong>example:</strong>
             * <p>owner</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The value of the resource tag.</p>
             * 
             * <strong>example:</strong>
             * <p>zhangsan</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Tags build() {
                return new Tags(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetGatewayResponseBody} extends {@link TeaModel}
     *
     * <p>GetGatewayResponseBody</p>
     */
    public static class VSwitch extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("vSwitchId")
        private String vSwitchId;

        private VSwitch(Builder builder) {
            this.name = builder.name;
            this.vSwitchId = builder.vSwitchId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static VSwitch create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return vSwitchId
         */
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public static final class Builder {
            private String name; 
            private String vSwitchId; 

            private Builder() {
            } 

            private Builder(VSwitch model) {
                this.name = model.name;
                this.vSwitchId = model.vSwitchId;
            } 

            /**
             * <p>The vSwitch name.</p>
             * 
             * <strong>example:</strong>
             * <p>Hangzhou VPC vSwitch</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The vSwitch ID.</p>
             * 
             * <strong>example:</strong>
             * <p>vsw-bp1c7ggkj***</p>
             */
            public Builder vSwitchId(String vSwitchId) {
                this.vSwitchId = vSwitchId;
                return this;
            }

            public VSwitch build() {
                return new VSwitch(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetGatewayResponseBody} extends {@link TeaModel}
     *
     * <p>GetGatewayResponseBody</p>
     */
    public static class Vpc extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("vpcId")
        private String vpcId;

        private Vpc(Builder builder) {
            this.name = builder.name;
            this.vpcId = builder.vpcId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Vpc create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return vpcId
         */
        public String getVpcId() {
            return this.vpcId;
        }

        public static final class Builder {
            private String name; 
            private String vpcId; 

            private Builder() {
            } 

            private Builder(Vpc model) {
                this.name = model.name;
                this.vpcId = model.vpcId;
            } 

            /**
             * <p>The VPC gateway name.</p>
             * 
             * <strong>example:</strong>
             * <p>Hangzhou VPC</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The VPC ID.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-bp1llj52lvj6xc***</p>
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
                return this;
            }

            public Vpc build() {
                return new Vpc(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetGatewayResponseBody} extends {@link TeaModel}
     *
     * <p>GetGatewayResponseBody</p>
     */
    public static class ZonesVSwitch extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("vSwitchId")
        private String vSwitchId;

        private ZonesVSwitch(Builder builder) {
            this.name = builder.name;
            this.vSwitchId = builder.vSwitchId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ZonesVSwitch create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return vSwitchId
         */
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public static final class Builder {
            private String name; 
            private String vSwitchId; 

            private Builder() {
            } 

            private Builder(ZonesVSwitch model) {
                this.name = model.name;
                this.vSwitchId = model.vSwitchId;
            } 

            /**
             * <p>The vSwitch name.</p>
             * 
             * <strong>example:</strong>
             * <p>Hangzhou VPC vSwitch</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The vSwitch ID.</p>
             * 
             * <strong>example:</strong>
             * <p>vsw-bp1c7ggkj***</p>
             */
            public Builder vSwitchId(String vSwitchId) {
                this.vSwitchId = vSwitchId;
                return this;
            }

            public ZonesVSwitch build() {
                return new ZonesVSwitch(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetGatewayResponseBody} extends {@link TeaModel}
     *
     * <p>GetGatewayResponseBody</p>
     */
    public static class DataZones extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("vSwitch")
        private ZonesVSwitch vSwitch;

        @com.aliyun.core.annotation.NameInMap("zoneId")
        private String zoneId;

        private DataZones(Builder builder) {
            this.name = builder.name;
            this.vSwitch = builder.vSwitch;
            this.zoneId = builder.zoneId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataZones create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return vSwitch
         */
        public ZonesVSwitch getVSwitch() {
            return this.vSwitch;
        }

        /**
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        public static final class Builder {
            private String name; 
            private ZonesVSwitch vSwitch; 
            private String zoneId; 

            private Builder() {
            } 

            private Builder(DataZones model) {
                this.name = model.name;
                this.vSwitch = model.vSwitch;
                this.zoneId = model.zoneId;
            } 

            /**
             * <p>The zone name.</p>
             * 
             * <strong>example:</strong>
             * <p>Hangzhou Zone E</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The vSwitch.</p>
             */
            public Builder vSwitch(ZonesVSwitch vSwitch) {
                this.vSwitch = vSwitch;
                return this;
            }

            /**
             * <p>The zone ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-e</p>
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            public DataZones build() {
                return new DataZones(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetGatewayResponseBody} extends {@link TeaModel}
     *
     * <p>GetGatewayResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("chargeType")
        private String chargeType;

        @com.aliyun.core.annotation.NameInMap("createFrom")
        private String createFrom;

        @com.aliyun.core.annotation.NameInMap("createTimestamp")
        private Long createTimestamp;

        @com.aliyun.core.annotation.NameInMap("elasticEnabled")
        private Boolean elasticEnabled;

        @com.aliyun.core.annotation.NameInMap("environments")
        private java.util.List<Environments> environments;

        @com.aliyun.core.annotation.NameInMap("expireTimestamp")
        private Long expireTimestamp;

        @com.aliyun.core.annotation.NameInMap("gatewayEdition")
        private String gatewayEdition;

        @com.aliyun.core.annotation.NameInMap("gatewayId")
        private String gatewayId;

        @com.aliyun.core.annotation.NameInMap("gatewayMode")
        private String gatewayMode;

        @com.aliyun.core.annotation.NameInMap("gatewayOperation")
        private GatewayOperation gatewayOperation;

        @com.aliyun.core.annotation.NameInMap("gatewayType")
        private String gatewayType;

        @com.aliyun.core.annotation.NameInMap("isp")
        private String isp;

        @com.aliyun.core.annotation.NameInMap("loadBalancers")
        private java.util.List<LoadBalancers> loadBalancers;

        @com.aliyun.core.annotation.NameInMap("maintenancePeriod")
        private MaintenancePeriod maintenancePeriod;

        @com.aliyun.core.annotation.NameInMap("modelCardDefaultCurrency")
        private String modelCardDefaultCurrency;

        @com.aliyun.core.annotation.NameInMap("modelCardDualCurrencyPricingEnabled")
        private Boolean modelCardDualCurrencyPricingEnabled;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("networkAccessConfig")
        private NetworkAccessConfig networkAccessConfig;

        @com.aliyun.core.annotation.NameInMap("networkAccessMutationEnabled")
        private Boolean networkAccessMutationEnabled;

        @com.aliyun.core.annotation.NameInMap("networkAccessOperation")
        private GatewayNetworkAccessOperation networkAccessOperation;

        @com.aliyun.core.annotation.NameInMap("privateLink")
        private PrivateLink privateLink;

        @com.aliyun.core.annotation.NameInMap("replicas")
        private String replicas;

        @com.aliyun.core.annotation.NameInMap("resourceGroupId")
        private String resourceGroupId;

        @com.aliyun.core.annotation.NameInMap("securityGroup")
        private SecurityGroup securityGroup;

        @com.aliyun.core.annotation.NameInMap("spec")
        private String spec;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("subDomainInfos")
        private java.util.List<SubDomainInfo> subDomainInfos;

        @com.aliyun.core.annotation.NameInMap("tags")
        private java.util.List<Tags> tags;

        @com.aliyun.core.annotation.NameInMap("targetVersion")
        private String targetVersion;

        @com.aliyun.core.annotation.NameInMap("tenantId")
        private String tenantId;

        @com.aliyun.core.annotation.NameInMap("updateTimestamp")
        private Long updateTimestamp;

        @com.aliyun.core.annotation.NameInMap("vSwitch")
        private VSwitch vSwitch;

        @com.aliyun.core.annotation.NameInMap("version")
        private String version;

        @com.aliyun.core.annotation.NameInMap("vpc")
        private Vpc vpc;

        @com.aliyun.core.annotation.NameInMap("zones")
        private java.util.List<DataZones> zones;

        private Data(Builder builder) {
            this.chargeType = builder.chargeType;
            this.createFrom = builder.createFrom;
            this.createTimestamp = builder.createTimestamp;
            this.elasticEnabled = builder.elasticEnabled;
            this.environments = builder.environments;
            this.expireTimestamp = builder.expireTimestamp;
            this.gatewayEdition = builder.gatewayEdition;
            this.gatewayId = builder.gatewayId;
            this.gatewayMode = builder.gatewayMode;
            this.gatewayOperation = builder.gatewayOperation;
            this.gatewayType = builder.gatewayType;
            this.isp = builder.isp;
            this.loadBalancers = builder.loadBalancers;
            this.maintenancePeriod = builder.maintenancePeriod;
            this.modelCardDefaultCurrency = builder.modelCardDefaultCurrency;
            this.modelCardDualCurrencyPricingEnabled = builder.modelCardDualCurrencyPricingEnabled;
            this.name = builder.name;
            this.networkAccessConfig = builder.networkAccessConfig;
            this.networkAccessMutationEnabled = builder.networkAccessMutationEnabled;
            this.networkAccessOperation = builder.networkAccessOperation;
            this.privateLink = builder.privateLink;
            this.replicas = builder.replicas;
            this.resourceGroupId = builder.resourceGroupId;
            this.securityGroup = builder.securityGroup;
            this.spec = builder.spec;
            this.status = builder.status;
            this.subDomainInfos = builder.subDomainInfos;
            this.tags = builder.tags;
            this.targetVersion = builder.targetVersion;
            this.tenantId = builder.tenantId;
            this.updateTimestamp = builder.updateTimestamp;
            this.vSwitch = builder.vSwitch;
            this.version = builder.version;
            this.vpc = builder.vpc;
            this.zones = builder.zones;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return chargeType
         */
        public String getChargeType() {
            return this.chargeType;
        }

        /**
         * @return createFrom
         */
        public String getCreateFrom() {
            return this.createFrom;
        }

        /**
         * @return createTimestamp
         */
        public Long getCreateTimestamp() {
            return this.createTimestamp;
        }

        /**
         * @return elasticEnabled
         */
        public Boolean getElasticEnabled() {
            return this.elasticEnabled;
        }

        /**
         * @return environments
         */
        public java.util.List<Environments> getEnvironments() {
            return this.environments;
        }

        /**
         * @return expireTimestamp
         */
        public Long getExpireTimestamp() {
            return this.expireTimestamp;
        }

        /**
         * @return gatewayEdition
         */
        public String getGatewayEdition() {
            return this.gatewayEdition;
        }

        /**
         * @return gatewayId
         */
        public String getGatewayId() {
            return this.gatewayId;
        }

        /**
         * @return gatewayMode
         */
        public String getGatewayMode() {
            return this.gatewayMode;
        }

        /**
         * @return gatewayOperation
         */
        public GatewayOperation getGatewayOperation() {
            return this.gatewayOperation;
        }

        /**
         * @return gatewayType
         */
        public String getGatewayType() {
            return this.gatewayType;
        }

        /**
         * @return isp
         */
        public String getIsp() {
            return this.isp;
        }

        /**
         * @return loadBalancers
         */
        public java.util.List<LoadBalancers> getLoadBalancers() {
            return this.loadBalancers;
        }

        /**
         * @return maintenancePeriod
         */
        public MaintenancePeriod getMaintenancePeriod() {
            return this.maintenancePeriod;
        }

        /**
         * @return modelCardDefaultCurrency
         */
        public String getModelCardDefaultCurrency() {
            return this.modelCardDefaultCurrency;
        }

        /**
         * @return modelCardDualCurrencyPricingEnabled
         */
        public Boolean getModelCardDualCurrencyPricingEnabled() {
            return this.modelCardDualCurrencyPricingEnabled;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return networkAccessConfig
         */
        public NetworkAccessConfig getNetworkAccessConfig() {
            return this.networkAccessConfig;
        }

        /**
         * @return networkAccessMutationEnabled
         */
        public Boolean getNetworkAccessMutationEnabled() {
            return this.networkAccessMutationEnabled;
        }

        /**
         * @return networkAccessOperation
         */
        public GatewayNetworkAccessOperation getNetworkAccessOperation() {
            return this.networkAccessOperation;
        }

        /**
         * @return privateLink
         */
        public PrivateLink getPrivateLink() {
            return this.privateLink;
        }

        /**
         * @return replicas
         */
        public String getReplicas() {
            return this.replicas;
        }

        /**
         * @return resourceGroupId
         */
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        /**
         * @return securityGroup
         */
        public SecurityGroup getSecurityGroup() {
            return this.securityGroup;
        }

        /**
         * @return spec
         */
        public String getSpec() {
            return this.spec;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return subDomainInfos
         */
        public java.util.List<SubDomainInfo> getSubDomainInfos() {
            return this.subDomainInfos;
        }

        /**
         * @return tags
         */
        public java.util.List<Tags> getTags() {
            return this.tags;
        }

        /**
         * @return targetVersion
         */
        public String getTargetVersion() {
            return this.targetVersion;
        }

        /**
         * @return tenantId
         */
        public String getTenantId() {
            return this.tenantId;
        }

        /**
         * @return updateTimestamp
         */
        public Long getUpdateTimestamp() {
            return this.updateTimestamp;
        }

        /**
         * @return vSwitch
         */
        public VSwitch getVSwitch() {
            return this.vSwitch;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        /**
         * @return vpc
         */
        public Vpc getVpc() {
            return this.vpc;
        }

        /**
         * @return zones
         */
        public java.util.List<DataZones> getZones() {
            return this.zones;
        }

        public static final class Builder {
            private String chargeType; 
            private String createFrom; 
            private Long createTimestamp; 
            private Boolean elasticEnabled; 
            private java.util.List<Environments> environments; 
            private Long expireTimestamp; 
            private String gatewayEdition; 
            private String gatewayId; 
            private String gatewayMode; 
            private GatewayOperation gatewayOperation; 
            private String gatewayType; 
            private String isp; 
            private java.util.List<LoadBalancers> loadBalancers; 
            private MaintenancePeriod maintenancePeriod; 
            private String modelCardDefaultCurrency; 
            private Boolean modelCardDualCurrencyPricingEnabled; 
            private String name; 
            private NetworkAccessConfig networkAccessConfig; 
            private Boolean networkAccessMutationEnabled; 
            private GatewayNetworkAccessOperation networkAccessOperation; 
            private PrivateLink privateLink; 
            private String replicas; 
            private String resourceGroupId; 
            private SecurityGroup securityGroup; 
            private String spec; 
            private String status; 
            private java.util.List<SubDomainInfo> subDomainInfos; 
            private java.util.List<Tags> tags; 
            private String targetVersion; 
            private String tenantId; 
            private Long updateTimestamp; 
            private VSwitch vSwitch; 
            private String version; 
            private Vpc vpc; 
            private java.util.List<DataZones> zones; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.chargeType = model.chargeType;
                this.createFrom = model.createFrom;
                this.createTimestamp = model.createTimestamp;
                this.elasticEnabled = model.elasticEnabled;
                this.environments = model.environments;
                this.expireTimestamp = model.expireTimestamp;
                this.gatewayEdition = model.gatewayEdition;
                this.gatewayId = model.gatewayId;
                this.gatewayMode = model.gatewayMode;
                this.gatewayOperation = model.gatewayOperation;
                this.gatewayType = model.gatewayType;
                this.isp = model.isp;
                this.loadBalancers = model.loadBalancers;
                this.maintenancePeriod = model.maintenancePeriod;
                this.modelCardDefaultCurrency = model.modelCardDefaultCurrency;
                this.modelCardDualCurrencyPricingEnabled = model.modelCardDualCurrencyPricingEnabled;
                this.name = model.name;
                this.networkAccessConfig = model.networkAccessConfig;
                this.networkAccessMutationEnabled = model.networkAccessMutationEnabled;
                this.networkAccessOperation = model.networkAccessOperation;
                this.privateLink = model.privateLink;
                this.replicas = model.replicas;
                this.resourceGroupId = model.resourceGroupId;
                this.securityGroup = model.securityGroup;
                this.spec = model.spec;
                this.status = model.status;
                this.subDomainInfos = model.subDomainInfos;
                this.tags = model.tags;
                this.targetVersion = model.targetVersion;
                this.tenantId = model.tenantId;
                this.updateTimestamp = model.updateTimestamp;
                this.vSwitch = model.vSwitch;
                this.version = model.version;
                this.vpc = model.vpc;
                this.zones = model.zones;
            } 

            /**
             * <p>The billing method. Valid values:</p>
             * <ul>
             * <li>POSTPAY: pay-as-you-go</li>
             * <li>PREPAY: subscription</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>POSTPAY</p>
             */
            public Builder chargeType(String chargeType) {
                this.chargeType = chargeType;
                return this;
            }

            /**
             * <p>The source from which the gateway was created. Valid values:</p>
             * <ul>
             * <li>Console: Alibaba Cloud Management Console</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Console</p>
             */
            public Builder createFrom(String createFrom) {
                this.createFrom = createFrom;
                return this;
            }

            /**
             * <p>The creation timestamp. Unit: milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1719386834548</p>
             */
            public Builder createTimestamp(Long createTimestamp) {
                this.createTimestamp = createTimestamp;
                return this;
            }

            /**
             * <p>Indicates whether elastic scaling is enabled. A value of true indicates that elastic scaling is enabled. A value of false indicates that elastic scaling is disabled. A value of null or a missing value indicates that the status is unknown. This parameter is for query and display purposes only.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder elasticEnabled(Boolean elasticEnabled) {
                this.elasticEnabled = elasticEnabled;
                return this;
            }

            /**
             * <p>The list of environments associated with the gateway.</p>
             */
            public Builder environments(java.util.List<Environments> environments) {
                this.environments = environments;
                return this;
            }

            /**
             * <p>The expiration timestamp for subscription resources. Unit: milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1719386834548</p>
             */
            public Builder expireTimestamp(Long expireTimestamp) {
                this.expireTimestamp = expireTimestamp;
                return this;
            }

            /**
             * <p>The gateway instance edition:</p>
             * <ul>
             * <li><p>Regular instance: Professional</p>
             * </li>
             * <li><p>Serverless: Serverless</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Serverless</p>
             */
            public Builder gatewayEdition(String gatewayEdition) {
                this.gatewayEdition = gatewayEdition;
                return this;
            }

            /**
             * <p>The ID of the gateway.</p>
             * 
             * <strong>example:</strong>
             * <p>gw-cq2vundlhtg***</p>
             */
            public Builder gatewayId(String gatewayId) {
                this.gatewayId = gatewayId;
                return this;
            }

            /**
             * <p>The AI multi-tenant V2 running mode. Default value: ENTERPRISE. This parameter is only allowed for AI + MultiTenantServerless.</p>
             * 
             * <strong>example:</strong>
             * <p>STANDARD</p>
             */
            public Builder gatewayMode(String gatewayMode) {
                this.gatewayMode = gatewayMode;
                return this;
            }

            /**
             * <p>The gateway operation status.</p>
             */
            public Builder gatewayOperation(GatewayOperation gatewayOperation) {
                this.gatewayOperation = gatewayOperation;
                return this;
            }

            /**
             * <p>The gateway type. Valid values:</p>
             * <ul>
             * <li>API: API gateway</li>
             * <li>AI: AI gateway</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>API</p>
             */
            public Builder gatewayType(String gatewayType) {
                this.gatewayType = gatewayType;
                return this;
            }

            /**
             * <p>The ISP type.</p>
             * 
             * <strong>example:</strong>
             * <p>BGP</p>
             */
            public Builder isp(String isp) {
                this.isp = isp;
                return this;
            }

            /**
             * <p>The list of ingress addresses of the gateway.</p>
             */
            public Builder loadBalancers(java.util.List<LoadBalancers> loadBalancers) {
                this.loadBalancers = loadBalancers;
                return this;
            }

            /**
             * <p>The O&amp;M window.</p>
             */
            public Builder maintenancePeriod(MaintenancePeriod maintenancePeriod) {
                this.maintenancePeriod = maintenancePeriod;
                return this;
            }

            /**
             * <p>The default reference currency for new model cards. Valid values: CNY and USD. This parameter only affects cards created after the setting is applied. This parameter is not returned when the currency cannot be determined.</p>
             * 
             * <strong>example:</strong>
             * <p>CNY</p>
             */
            public Builder modelCardDefaultCurrency(String modelCardDefaultCurrency) {
                this.modelCardDefaultCurrency = modelCardDefaultCurrency;
                return this;
            }

            /**
             * <p>Indicates whether dual-currency model card pricing is enabled in the current region. When this parameter is set to true, the unit price for new cards is displayed in the reference currency of the instance, and the currency can be modified.</p>
             */
            public Builder modelCardDualCurrencyPricingEnabled(Boolean modelCardDualCurrencyPricingEnabled) {
                this.modelCardDualCurrencyPricingEnabled = modelCardDualCurrencyPricingEnabled;
                return this;
            }

            /**
             * <p>The name of the gateway.</p>
             * 
             * <strong>example:</strong>
             * <p>itemcenter-gateway</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The network access configuration of the gateway, including the access endpoint type and the security group used by the private endpoint. This parameter is returned only when a private endpoint is configured for the gateway.</p>
             */
            public Builder networkAccessConfig(NetworkAccessConfig networkAccessConfig) {
                this.networkAccessConfig = networkAccessConfig;
                return this;
            }

            /**
             * <p>Indicates whether new network access changes can be submitted for the current region and instance. If this parameter is not specified or is set to false, new operations are not allowed. Accepted operations can still be queried and restored based on the original identity.</p>
             */
            public Builder networkAccessMutationEnabled(Boolean networkAccessMutationEnabled) {
                this.networkAccessMutationEnabled = networkAccessMutationEnabled;
                return this;
            }

            /**
             * <p>The summary of the current or most recent network access change. This parameter is not returned if no changes have been performed.</p>
             */
            public Builder networkAccessOperation(GatewayNetworkAccessOperation networkAccessOperation) {
                this.networkAccessOperation = networkAccessOperation;
                return this;
            }

            /**
             * <p>The private connection information of the gateway, including the endpoint ID, access domain name, connection status, and zone information.</p>
             */
            public Builder privateLink(PrivateLink privateLink) {
                this.privateLink = privateLink;
                return this;
            }

            /**
             * <p>The number of nodes in the gateway instance.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder replicas(String replicas) {
                this.replicas = replicas;
                return this;
            }

            /**
             * <p>The resource group ID.</p>
             * 
             * <strong>example:</strong>
             * <p>rg-acfm2ij6pwxsvua</p>
             */
            public Builder resourceGroupId(String resourceGroupId) {
                this.resourceGroupId = resourceGroupId;
                return this;
            }

            /**
             * <p>The security group of the gateway.</p>
             */
            public Builder securityGroup(SecurityGroup securityGroup) {
                this.securityGroup = securityGroup;
                return this;
            }

            /**
             * <p>The gateway specifications. Valid values:</p>
             * <ul>
             * <li>apigw.small.x1: small specifications</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>apigw.small.x1</p>
             */
            public Builder spec(String spec) {
                this.spec = spec;
                return this;
            }

            /**
             * <p>The status of the gateway. Valid values:</p>
             * <ul>
             * <li>Running: The gateway is running.</li>
             * <li>Creating: The gateway is being created.</li>
             * <li>CreateFailed: The gateway failed to be created.</li>
             * <li>Upgrading: The gateway is being upgraded.</li>
             * <li>UpgradeFailed: The gateway failed to be upgraded.</li>
             * <li>Restarting: The gateway is being restarted.</li>
             * <li>RestartFailed: The gateway failed to be restarted.</li>
             * <li>Deleting: The gateway is being released.</li>
             * <li>DeleteFailed: The gateway failed to be released.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Running</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The list of default access domain name information of the gateway. This parameter is not returned if no default domain name information is available.</p>
             */
            public Builder subDomainInfos(java.util.List<SubDomainInfo> subDomainInfos) {
                this.subDomainInfos = subDomainInfos;
                return this;
            }

            /**
             * <p>The resource tags.</p>
             */
            public Builder tags(java.util.List<Tags> tags) {
                this.tags = tags;
                return this;
            }

            /**
             * <p>The target version of the gateway. If this value is different from the current version, you can upgrade the gateway.</p>
             * 
             * <strong>example:</strong>
             * <p>2.0.2</p>
             */
            public Builder targetVersion(String targetVersion) {
                this.targetVersion = targetVersion;
                return this;
            }

            /**
             * <p>The tenant ID returned in STANDARD mode.</p>
             * 
             * <strong>example:</strong>
             * <p>pt-xxx</p>
             */
            public Builder tenantId(String tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            /**
             * <p>The update timestamp. Unit: milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1719386834548</p>
             */
            public Builder updateTimestamp(Long updateTimestamp) {
                this.updateTimestamp = updateTimestamp;
                return this;
            }

            /**
             * <p>The vSwitch associated with the gateway.</p>
             */
            public Builder vSwitch(VSwitch vSwitch) {
                this.vSwitch = vSwitch;
                return this;
            }

            /**
             * <p>The gateway version.</p>
             * 
             * <strong>example:</strong>
             * <p>2.0.2</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            /**
             * <p>The VPC associated with the gateway.</p>
             */
            public Builder vpc(Vpc vpc) {
                this.vpc = vpc;
                return this;
            }

            /**
             * <p>The list of zones associated with the gateway.</p>
             */
            public Builder zones(java.util.List<DataZones> zones) {
                this.zones = zones;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
