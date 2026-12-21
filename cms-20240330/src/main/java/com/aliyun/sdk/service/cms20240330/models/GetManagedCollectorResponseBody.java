// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link GetManagedCollectorResponseBody} extends {@link TeaModel}
 *
 * <p>GetManagedCollectorResponseBody</p>
 */
public class GetManagedCollectorResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("collector")
    private Collector collector;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetManagedCollectorResponseBody(Builder builder) {
        this.collector = builder.collector;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetManagedCollectorResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return collector
     */
    public Collector getCollector() {
        return this.collector;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Collector collector; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetManagedCollectorResponseBody model) {
            this.collector = model.collector;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The running status, effective configuration, and private network access information of the specified instance.</p>
         */
        public Builder collector(Collector collector) {
            this.collector = collector;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which is used to locate server-side requests and troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetManagedCollectorResponseBody build() {
            return new GetManagedCollectorResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetManagedCollectorResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedCollectorResponseBody</p>
     */
    public static class Endpoint extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("host")
        private String host;

        @com.aliyun.core.annotation.NameInMap("ports")
        private java.util.Map<String, Long> ports;

        @com.aliyun.core.annotation.NameInMap("tlsServerName")
        private String tlsServerName;

        private Endpoint(Builder builder) {
            this.host = builder.host;
            this.ports = builder.ports;
            this.tlsServerName = builder.tlsServerName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Endpoint create() {
            return builder().build();
        }

        /**
         * @return host
         */
        public String getHost() {
            return this.host;
        }

        /**
         * @return ports
         */
        public java.util.Map<String, Long> getPorts() {
            return this.ports;
        }

        /**
         * @return tlsServerName
         */
        public String getTlsServerName() {
            return this.tlsServerName;
        }

        public static final class Builder {
            private String host; 
            private java.util.Map<String, Long> ports; 
            private String tlsServerName; 

            private Builder() {
            } 

            private Builder(Endpoint model) {
                this.host = model.host;
                this.ports = model.ports;
                this.tlsServerName = model.tlsServerName;
            } 

            /**
             * <p>The private OTLP access address of the instance, which can be a private IP address or a domain name. The client uses this return value and the protocol ports in ports to connect. The actual address is subject to the instance return value.</p>
             * 
             * <strong>example:</strong>
             * <p>10.0.1.10</p>
             */
            public Builder host(String host) {
                this.host = host;
                return this;
            }

            /**
             * <p>The mapping from enabled OTLP protocols to TCP port numbers. grpc corresponds to 4317, and http corresponds to 4318.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;grpc&quot;:4317,&quot;http&quot;:4318}</p>
             */
            public Builder ports(java.util.Map<String, Long> ports) {
                this.ports = ports;
                return this;
            }

            /**
             * <p>The server name used by the client to validate the receiver TLS certificate. It is used in conjunction with the private access address.</p>
             * 
             * <strong>example:</strong>
             * <p>collector.example.com</p>
             */
            public Builder tlsServerName(String tlsServerName) {
                this.tlsServerName = tlsServerName;
                return this;
            }

            public Endpoint build() {
                return new Endpoint(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedCollectorResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedCollectorResponseBody</p>
     */
    public static class LastChange extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("reason")
        private String reason;

        @com.aliyun.core.annotation.NameInMap("result")
        private String result;

        @com.aliyun.core.annotation.NameInMap("revision")
        private Long revision;

        private LastChange(Builder builder) {
            this.reason = builder.reason;
            this.result = builder.result;
            this.revision = builder.revision;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static LastChange create() {
            return builder().build();
        }

        /**
         * @return reason
         */
        public String getReason() {
            return this.reason;
        }

        /**
         * @return result
         */
        public String getResult() {
            return this.result;
        }

        /**
         * @return revision
         */
        public Long getRevision() {
            return this.revision;
        }

        public static final class Builder {
            private String reason; 
            private String result; 
            private Long revision; 

            private Builder() {
            } 

            private Builder(LastChange model) {
                this.reason = model.reason;
                this.result = model.result;
                this.revision = model.revision;
            } 

            /**
             * <p>The reason for the result or the desensitized diagnostic information. This parameter can be empty if there is no diagnostic reason.</p>
             * 
             * <strong>example:</strong>
             * <p>ConfigurationRestored</p>
             */
            public Builder reason(String reason) {
                this.reason = reason;
                return this;
            }

            /**
             * <p>The result of the latest runtime configuration change. Valid values: Pending, Succeeded, and Failed. If the instance has rolled back to the previous version and continues to run, the result of the failed change remains Failed.</p>
             * 
             * <strong>example:</strong>
             * <p>Succeeded</p>
             */
            public Builder result(String result) {
                this.result = result;
                return this;
            }

            /**
             * <p>The instance revision number, which indicates the instance change revision accepted by the control plane. Pass the current value obtained from the query to expectedVersion during an update.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder revision(Long revision) {
                this.revision = revision;
                return this;
            }

            public LastChange build() {
                return new LastChange(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedCollectorResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedCollectorResponseBody</p>
     */
    public static class Network extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("protocols")
        private java.util.List<String> protocols;

        @com.aliyun.core.annotation.NameInMap("resourceProfile")
        private String resourceProfile;

        @com.aliyun.core.annotation.NameInMap("securityGroupId")
        private String securityGroupId;

        @com.aliyun.core.annotation.NameInMap("tlsSecretRef")
        private String tlsSecretRef;

        @com.aliyun.core.annotation.NameInMap("vSwitchId")
        private String vSwitchId;

        @com.aliyun.core.annotation.NameInMap("vpcId")
        private String vpcId;

        private Network(Builder builder) {
            this.protocols = builder.protocols;
            this.resourceProfile = builder.resourceProfile;
            this.securityGroupId = builder.securityGroupId;
            this.tlsSecretRef = builder.tlsSecretRef;
            this.vSwitchId = builder.vSwitchId;
            this.vpcId = builder.vpcId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Network create() {
            return builder().build();
        }

        /**
         * @return protocols
         */
        public java.util.List<String> getProtocols() {
            return this.protocols;
        }

        /**
         * @return resourceProfile
         */
        public String getResourceProfile() {
            return this.resourceProfile;
        }

        /**
         * @return securityGroupId
         */
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        /**
         * @return tlsSecretRef
         */
        public String getTlsSecretRef() {
            return this.tlsSecretRef;
        }

        /**
         * @return vSwitchId
         */
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        /**
         * @return vpcId
         */
        public String getVpcId() {
            return this.vpcId;
        }

        public static final class Builder {
            private java.util.List<String> protocols; 
            private String resourceProfile; 
            private String securityGroupId; 
            private String tlsSecretRef; 
            private String vSwitchId; 
            private String vpcId; 

            private Builder() {
            } 

            private Builder(Network model) {
                this.protocols = model.protocols;
                this.resourceProfile = model.resourceProfile;
                this.securityGroupId = model.securityGroupId;
                this.tlsSecretRef = model.tlsSecretRef;
                this.vSwitchId = model.vSwitchId;
                this.vpcId = model.vpcId;
            } 

            /**
             * <p>The enabled OTLP receiving protocols. The collection can include grpc and http, which correspond to ports 4317 and 4318 respectively.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;grpc&quot;, &quot;http&quot;]</p>
             */
            public Builder protocols(java.util.List<String> protocols) {
                this.protocols = protocols;
                return this;
            }

            /**
             * <p>The resource specifications for running the collector. Currently, standard is supported. If omitted, the platform standard specifications are used.</p>
             * 
             * <strong>example:</strong>
             * <p>standard</p>
             */
            public Builder resourceProfile(String resourceProfile) {
                this.resourceProfile = resourceProfile;
                return this;
            }

            /**
             * <p>The ID of the security group in the customer VPC. The security group must belong to the specified VPC and have corresponding network rules configured based on the receiving protocols and access sources.</p>
             * 
             * <strong>example:</strong>
             * <p>sg-uf6abcdefghijklmnopqr</p>
             */
            public Builder securityGroupId(String securityGroupId) {
                this.securityGroupId = securityGroupId;
                return this;
            }

            /**
             * <p>The reference name of the authorized mutual TLS credentials for the OTLP receiver. Use a reference that can be resolved by the platform. Do not submit the certificate or private key content in this parameter.</p>
             * 
             * <strong>example:</strong>
             * <p>collector-tls</p>
             */
            public Builder tlsSecretRef(String tlsSecretRef) {
                this.tlsSecretRef = tlsSecretRef;
                return this;
            }

            /**
             * <p>The ID of the vSwitch in the customer VPC, which is used to allocate the ENI address for accessing the customer network. The vSwitch must belong to the specified VPC.</p>
             * 
             * <strong>example:</strong>
             * <p>vsw-uf6abcdefghijklmnopqr</p>
             */
            public Builder vSwitchId(String vSwitchId) {
                this.vSwitchId = vSwitchId;
                return this;
            }

            /**
             * <p>The ID of the customer VPC. The VPC must be the same as the vSwitch and security group, and the region must be the same as the instance region.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-uf6abcdefghijklmnopqr</p>
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
                return this;
            }

            public Network build() {
                return new Network(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedCollectorResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedCollectorResponseBody</p>
     */
    public static class Logs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("deliveryStatus")
        private String deliveryStatus;

        @com.aliyun.core.annotation.NameInMap("lastDeliveredAt")
        private String lastDeliveredAt;

        @com.aliyun.core.annotation.NameInMap("reason")
        private String reason;

        @com.aliyun.core.annotation.NameInMap("store")
        private String store;

        private Logs(Builder builder) {
            this.deliveryStatus = builder.deliveryStatus;
            this.lastDeliveredAt = builder.lastDeliveredAt;
            this.reason = builder.reason;
            this.store = builder.store;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Logs create() {
            return builder().build();
        }

        /**
         * @return deliveryStatus
         */
        public String getDeliveryStatus() {
            return this.deliveryStatus;
        }

        /**
         * @return lastDeliveredAt
         */
        public String getLastDeliveredAt() {
            return this.lastDeliveredAt;
        }

        /**
         * @return reason
         */
        public String getReason() {
            return this.reason;
        }

        /**
         * @return store
         */
        public String getStore() {
            return this.store;
        }

        public static final class Builder {
            private String deliveryStatus; 
            private String lastDeliveredAt; 
            private String reason; 
            private String store; 

            private Builder() {
            } 

            private Builder(Logs model) {
                this.deliveryStatus = model.deliveryStatus;
                this.lastDeliveredAt = model.lastDeliveredAt;
                this.reason = model.reason;
                this.store = model.store;
            } 

            /**
             * <p>The self-monitoring delivery status. Valid values: Disabled, Pending, Active, and Failed. The latest successful delivery time is separately indicated by lastDeliveredAt.</p>
             * 
             * <strong>example:</strong>
             * <p>Active</p>
             */
            public Builder deliveryStatus(String deliveryStatus) {
                this.deliveryStatus = deliveryStatus;
                return this;
            }

            /**
             * <p>The time when data was last successfully delivered, in UTC ISO 8601 format, such as 2026-12-10T02:00:00Z. This parameter can be empty if no successful delivery has been observed.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-10T02:00:00Z</p>
             */
            public Builder lastDeliveredAt(String lastDeliveredAt) {
                this.lastDeliveredAt = lastDeliveredAt;
                return this;
            }

            /**
             * <p>The desensitized reason why the self-monitoring delivery has not succeeded or failed. This parameter can be empty during normal delivery.</p>
             * 
             * <strong>example:</strong>
             * <p>WaitingForLogSample</p>
             */
            public Builder reason(String reason) {
                this.reason = reason;
                return this;
            }

            /**
             * <p>The name of the target storage maintained by the platform in the specified customer project. The storage is a Logstore for logs and a Metricstore for metrics. The actual return value prevails.</p>
             * 
             * <strong>example:</strong>
             * <p>managed-collector-logs-0123456789abcdef</p>
             */
            public Builder store(String store) {
                this.store = store;
                return this;
            }

            public Logs build() {
                return new Logs(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedCollectorResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedCollectorResponseBody</p>
     */
    public static class Metrics extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("deliveryStatus")
        private String deliveryStatus;

        @com.aliyun.core.annotation.NameInMap("lastDeliveredAt")
        private String lastDeliveredAt;

        @com.aliyun.core.annotation.NameInMap("reason")
        private String reason;

        @com.aliyun.core.annotation.NameInMap("store")
        private String store;

        private Metrics(Builder builder) {
            this.deliveryStatus = builder.deliveryStatus;
            this.lastDeliveredAt = builder.lastDeliveredAt;
            this.reason = builder.reason;
            this.store = builder.store;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Metrics create() {
            return builder().build();
        }

        /**
         * @return deliveryStatus
         */
        public String getDeliveryStatus() {
            return this.deliveryStatus;
        }

        /**
         * @return lastDeliveredAt
         */
        public String getLastDeliveredAt() {
            return this.lastDeliveredAt;
        }

        /**
         * @return reason
         */
        public String getReason() {
            return this.reason;
        }

        /**
         * @return store
         */
        public String getStore() {
            return this.store;
        }

        public static final class Builder {
            private String deliveryStatus; 
            private String lastDeliveredAt; 
            private String reason; 
            private String store; 

            private Builder() {
            } 

            private Builder(Metrics model) {
                this.deliveryStatus = model.deliveryStatus;
                this.lastDeliveredAt = model.lastDeliveredAt;
                this.reason = model.reason;
                this.store = model.store;
            } 

            /**
             * <p>The self-monitoring delivery status. Valid values: Disabled, Pending, Active, and Failed. The latest successful delivery time is separately indicated by lastDeliveredAt.</p>
             * 
             * <strong>example:</strong>
             * <p>Active</p>
             */
            public Builder deliveryStatus(String deliveryStatus) {
                this.deliveryStatus = deliveryStatus;
                return this;
            }

            /**
             * <p>The time when data was last successfully delivered, in UTC ISO 8601 format, such as 2026-12-10T02:00:00Z. This parameter can be empty if no successful delivery has been observed.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-10T02:00:00Z</p>
             */
            public Builder lastDeliveredAt(String lastDeliveredAt) {
                this.lastDeliveredAt = lastDeliveredAt;
                return this;
            }

            /**
             * <p>The desensitized reason why the self-monitoring delivery has not succeeded or failed. This parameter can be empty during normal delivery.</p>
             * 
             * <strong>example:</strong>
             * <p>WaitingForLogSample</p>
             */
            public Builder reason(String reason) {
                this.reason = reason;
                return this;
            }

            /**
             * <p>The name of the target storage maintained by the platform in the specified customer project. The storage is a Logstore for logs and a Metricstore for metrics. The actual return value prevails.</p>
             * 
             * <strong>example:</strong>
             * <p>managed-collector-logs-0123456789abcdef</p>
             */
            public Builder store(String store) {
                this.store = store;
                return this;
            }

            public Metrics build() {
                return new Metrics(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedCollectorResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedCollectorResponseBody</p>
     */
    public static class Telemetry extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("logs")
        private Logs logs;

        @com.aliyun.core.annotation.NameInMap("metrics")
        private Metrics metrics;

        @com.aliyun.core.annotation.NameInMap("project")
        private String project;

        @com.aliyun.core.annotation.NameInMap("regionId")
        private String regionId;

        private Telemetry(Builder builder) {
            this.enabled = builder.enabled;
            this.logs = builder.logs;
            this.metrics = builder.metrics;
            this.project = builder.project;
            this.regionId = builder.regionId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Telemetry create() {
            return builder().build();
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return logs
         */
        public Logs getLogs() {
            return this.logs;
        }

        /**
         * @return metrics
         */
        public Metrics getMetrics() {
            return this.metrics;
        }

        /**
         * @return project
         */
        public String getProject() {
            return this.project;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        public static final class Builder {
            private Boolean enabled; 
            private Logs logs; 
            private Metrics metrics; 
            private String project; 
            private String regionId; 

            private Builder() {
            } 

            private Builder(Telemetry model) {
                this.enabled = model.enabled;
                this.logs = model.logs;
                this.metrics = model.metrics;
                this.project = model.project;
                this.regionId = model.regionId;
            } 

            /**
             * <p>Specifies whether to deliver collector self-monitoring logs and metrics to the specified customer Simple Log Service project. A value of true indicates that the delivery is enabled. A value of false indicates that the delivery is disabled.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The target storage, status, success time, and diagnostic reason for self-monitoring log delivery.</p>
             */
            public Builder logs(Logs logs) {
                this.logs = logs;
                return this;
            }

            /**
             * <p>The target storage, status, success time, and diagnostic reason for self-monitoring metrics delivery.</p>
             */
            public Builder metrics(Metrics metrics) {
                this.metrics = metrics;
                return this;
            }

            /**
             * <p>The name of the target Simple Log Service project for customer self-monitoring logs and metrics. When delivery is enabled, use an existing and authorized project under the current account.</p>
             * 
             * <strong>example:</strong>
             * <p>collector-telemetry-example</p>
             */
            public Builder project(String project) {
                this.project = project;
                return this;
            }

            /**
             * <p>The region ID of the target Simple Log Service project for self-monitoring. The region ID must be the same as the actual region of the specified project.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-shanghai</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            public Telemetry build() {
                return new Telemetry(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedCollectorResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedCollectorResponseBody</p>
     */
    public static class Collector extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("armsExportEnabled")
        private Boolean armsExportEnabled;

        @com.aliyun.core.annotation.NameInMap("collectorId")
        private String collectorId;

        @com.aliyun.core.annotation.NameInMap("collectorVersion")
        private String collectorVersion;

        @com.aliyun.core.annotation.NameInMap("configYaml")
        private String configYaml;

        @com.aliyun.core.annotation.NameInMap("endpoint")
        private Endpoint endpoint;

        @com.aliyun.core.annotation.NameInMap("lastChange")
        private LastChange lastChange;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("network")
        private Network network;

        @com.aliyun.core.annotation.NameInMap("regionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("revision")
        private Long revision;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("telemetry")
        private Telemetry telemetry;

        @com.aliyun.core.annotation.NameInMap("vpcId")
        private String vpcId;

        @com.aliyun.core.annotation.NameInMap("workspace")
        private String workspace;

        private Collector(Builder builder) {
            this.armsExportEnabled = builder.armsExportEnabled;
            this.collectorId = builder.collectorId;
            this.collectorVersion = builder.collectorVersion;
            this.configYaml = builder.configYaml;
            this.endpoint = builder.endpoint;
            this.lastChange = builder.lastChange;
            this.name = builder.name;
            this.network = builder.network;
            this.regionId = builder.regionId;
            this.revision = builder.revision;
            this.status = builder.status;
            this.telemetry = builder.telemetry;
            this.vpcId = builder.vpcId;
            this.workspace = builder.workspace;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Collector create() {
            return builder().build();
        }

        /**
         * @return armsExportEnabled
         */
        public Boolean getArmsExportEnabled() {
            return this.armsExportEnabled;
        }

        /**
         * @return collectorId
         */
        public String getCollectorId() {
            return this.collectorId;
        }

        /**
         * @return collectorVersion
         */
        public String getCollectorVersion() {
            return this.collectorVersion;
        }

        /**
         * @return configYaml
         */
        public String getConfigYaml() {
            return this.configYaml;
        }

        /**
         * @return endpoint
         */
        public Endpoint getEndpoint() {
            return this.endpoint;
        }

        /**
         * @return lastChange
         */
        public LastChange getLastChange() {
            return this.lastChange;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return network
         */
        public Network getNetwork() {
            return this.network;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return revision
         */
        public Long getRevision() {
            return this.revision;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return telemetry
         */
        public Telemetry getTelemetry() {
            return this.telemetry;
        }

        /**
         * @return vpcId
         */
        public String getVpcId() {
            return this.vpcId;
        }

        /**
         * @return workspace
         */
        public String getWorkspace() {
            return this.workspace;
        }

        public static final class Builder {
            private Boolean armsExportEnabled; 
            private String collectorId; 
            private String collectorVersion; 
            private String configYaml; 
            private Endpoint endpoint; 
            private LastChange lastChange; 
            private String name; 
            private Network network; 
            private String regionId; 
            private Long revision; 
            private String status; 
            private Telemetry telemetry; 
            private String vpcId; 
            private String workspace; 

            private Builder() {
            } 

            private Builder(Collector model) {
                this.armsExportEnabled = model.armsExportEnabled;
                this.collectorId = model.collectorId;
                this.collectorVersion = model.collectorVersion;
                this.configYaml = model.configYaml;
                this.endpoint = model.endpoint;
                this.lastChange = model.lastChange;
                this.name = model.name;
                this.network = model.network;
                this.regionId = model.regionId;
                this.revision = model.revision;
                this.status = model.status;
                this.telemetry = model.telemetry;
                this.vpcId = model.vpcId;
                this.workspace = model.workspace;
            } 

            /**
             * <p>Indicates whether the current effective configuration references and enables the platform ARMS trace exporter. A value of true indicates that the exporter is enabled. A value of false indicates that the exporter is disabled. This value does not indicate that the target workspace has successfully received and stored the data.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder armsExportEnabled(Boolean armsExportEnabled) {
                this.armsExportEnabled = armsExportEnabled;
                return this;
            }

            /**
             * <p>The instance identity of the managed collector. This value is returned by the create operation. Use the same instance identity for query, update, and delete operations.</p>
             * 
             * <strong>example:</strong>
             * <p>mc-0123456789abcdef0123456789abcdef</p>
             */
            public Builder collectorId(String collectorId) {
                this.collectorId = collectorId;
                return this;
            }

            /**
             * <p>The open-source version number of the collector. Valid values are returned by ListManagedCollectorRuntimeVersions in the current region. When switching versions, submit the complete configYaml that matches the target version at the same time.</p>
             * 
             * <strong>example:</strong>
             * <p>0.165.0</p>
             */
            public Builder collectorVersion(String collectorVersion) {
                this.collectorVersion = collectorVersion;
                return this;
            }

            /**
             * <p>The effective native YAML of the customer. This is returned only by GetManagedCollector when includeConfig is set to true and an effective configuration exists. List queries do not return the configuration content.</p>
             * 
             * <strong>example:</strong>
             * <p>receivers:\n  otlp:\n    protocols:\n      grpc: {}\n      http: {}\nprocessors:\n  batch: {}\nservice:\n  pipelines:\n    traces:\n      receivers: [otlp]\n      processors: [batch]\n      exporters: [otlp_grpc/arms]\n</p>
             */
            public Builder configYaml(String configYaml) {
                this.configYaml = configYaml;
                return this;
            }

            /**
             * <p>The private access address, protocol ports, and TLS server name provided by the instance to the customer VPC.</p>
             */
            public Builder endpoint(Endpoint endpoint) {
                this.endpoint = endpoint;
                return this;
            }

            /**
             * <p>The accepted revision, processing result, and desensitized reason of the latest runtime configuration change.</p>
             */
            public Builder lastChange(LastChange lastChange) {
                this.lastChange = lastChange;
                return this;
            }

            /**
             * <p>The name of the managed collector instance.</p>
             * 
             * <strong>example:</strong>
             * <p>production-otel-collector</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The customer VPC, vSwitch, security group, OTLP receiving protocols, and TLS credential references used by the instance.</p>
             */
            public Builder network(Network network) {
                this.network = network;
                return this;
            }

            /**
             * <p>The Alibaba Cloud region ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-shanghai</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The instance revision number, which indicates the instance change revision accepted by the control plane. Pass the current value obtained from the query to expectedVersion during an update.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder revision(Long revision) {
                this.revision = revision;
                return this;
            }

            /**
             * <p>The instance status. Valid values: Creating, Running, Updating, Failed, Deleting, and Deleted. The status after an operation is accepted does not indicate that the asynchronous deployment or cleanup is complete.</p>
             * 
             * <strong>example:</strong>
             * <p>Running</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The configuration or result of delivering collector self-monitoring logs and metrics to the customer Simple Log Service project.</p>
             */
            public Builder telemetry(Telemetry telemetry) {
                this.telemetry = telemetry;
                return this;
            }

            /**
             * <p>The ID of the customer VPC. The VPC must be the same as the vSwitch and security group, and the region must be the same as the instance region.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-uf6abcdefghijklmnopqr</p>
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
                return this;
            }

            /**
             * <p>The name of the workspace. The workspace must exist in the current account and the requested region. Set this parameter to default to use the default workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>default</p>
             */
            public Builder workspace(String workspace) {
                this.workspace = workspace;
                return this;
            }

            public Collector build() {
                return new Collector(this);
            } 

        } 

    }
}
