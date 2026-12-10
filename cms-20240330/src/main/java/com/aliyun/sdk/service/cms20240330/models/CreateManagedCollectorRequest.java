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
 * {@link CreateManagedCollectorRequest} extends {@link RequestModel}
 *
 * <p>CreateManagedCollectorRequest</p>
 */
public class CreateManagedCollectorRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("clientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("dryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("spec")
    private Spec spec;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("telemetry")
    private Telemetry telemetry;

    private CreateManagedCollectorRequest(Builder builder) {
        super(builder);
        this.workspace = builder.workspace;
        this.clientToken = builder.clientToken;
        this.dryRun = builder.dryRun;
        this.name = builder.name;
        this.spec = builder.spec;
        this.telemetry = builder.telemetry;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateManagedCollectorRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return spec
     */
    public Spec getSpec() {
        return this.spec;
    }

    /**
     * @return telemetry
     */
    public Telemetry getTelemetry() {
        return this.telemetry;
    }

    public static final class Builder extends Request.Builder<CreateManagedCollectorRequest, Builder> {
        private String workspace; 
        private String clientToken; 
        private Boolean dryRun; 
        private String name; 
        private Spec spec; 
        private Telemetry telemetry; 

        private Builder() {
            super();
        } 

        private Builder(CreateManagedCollectorRequest request) {
            super(request);
            this.workspace = request.workspace;
            this.clientToken = request.clientToken;
            this.dryRun = request.dryRun;
            this.name = request.name;
            this.spec = request.spec;
            this.telemetry = request.telemetry;
        } 

        /**
         * <p>The workspace name. The workspace must already exist under the current account and in the requested region. Set this parameter to default for the default workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        public Builder workspace(String workspace) {
            this.putPathParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        /**
         * <p>The idempotency token. This parameter is required for create and update requests that are not dry runs. The token must be 1 to 64 characters in length and can contain only printable ASCII characters. Use the same token when you retry the same request, and use a new token for different configuration changes.</p>
         * 
         * <strong>example:</strong>
         * <p>collector-create-20261210-001</p>
         */
        public Builder clientToken(String clientToken) {
            this.putBodyParameter("clientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>Specifies whether to perform only a control plane dry run. Valid values:</p>
         * <ul>
         * <li>true: Only the dry run result is returned. The instance is not created or updated.</li>
         * <li>false: The actual changes are processed.
         * Default value: false.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder dryRun(Boolean dryRun) {
            this.putBodyParameter("dryRun", dryRun);
            this.dryRun = dryRun;
            return this;
        }

        /**
         * <p>The name of the managed Collector instance.</p>
         * 
         * <strong>example:</strong>
         * <p>production-otel-collector</p>
         */
        public Builder name(String name) {
            this.putBodyParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The initial runtime version, complete native YAML, and customer network configuration of the instance.</p>
         */
        public Builder spec(Spec spec) {
            this.putBodyParameter("spec", spec);
            this.spec = spec;
            return this;
        }

        /**
         * <p>The configuration or result of delivering Collector self-monitoring logs and metrics to a customer Simple Log Service (SLS) project.</p>
         */
        public Builder telemetry(Telemetry telemetry) {
            this.putBodyParameter("telemetry", telemetry);
            this.telemetry = telemetry;
            return this;
        }

        @Override
        public CreateManagedCollectorRequest build() {
            return new CreateManagedCollectorRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateManagedCollectorRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedCollectorRequest</p>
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
             * <p>The set of enabled OTLP receiver protocols. Valid values include grpc and http, which correspond to ports 4317 and 4318, respectively.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;grpc&quot;, &quot;http&quot;]</p>
             */
            public Builder protocols(java.util.List<String> protocols) {
                this.protocols = protocols;
                return this;
            }

            /**
             * <p>The resource specifications for running the Collector. Currently, only standard is supported. If this parameter is omitted, the platform standard specifications are used.</p>
             * 
             * <strong>example:</strong>
             * <p>standard</p>
             */
            public Builder resourceProfile(String resourceProfile) {
                this.resourceProfile = resourceProfile;
                return this;
            }

            /**
             * <p>The ID of the security group in the customer VPC. The security group must belong to the specified vpcId. Configure appropriate network rules based on the receiver protocols and access sources.</p>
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
             * <p>The ID of the vSwitch in the customer VPC. The vSwitch is used to allocate the IP address of the elastic network interface (ENI) that connects to the customer network. The vSwitch must belong to the specified vpcId.</p>
             * 
             * <strong>example:</strong>
             * <p>vsw-uf6abcdefghijklmnopqr</p>
             */
            public Builder vSwitchId(String vSwitchId) {
                this.vSwitchId = vSwitchId;
                return this;
            }

            /**
             * <p>The ID of the customer VPC. The VPC must be the same as the VPC to which the vSwitch and security group belong, and the region must be the same as the instance region.</p>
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
     * {@link CreateManagedCollectorRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedCollectorRequest</p>
     */
    public static class Spec extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("collectorVersion")
        private String collectorVersion;

        @com.aliyun.core.annotation.NameInMap("configYaml")
        private String configYaml;

        @com.aliyun.core.annotation.NameInMap("network")
        private Network network;

        private Spec(Builder builder) {
            this.collectorVersion = builder.collectorVersion;
            this.configYaml = builder.configYaml;
            this.network = builder.network;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Spec create() {
            return builder().build();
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
         * @return network
         */
        public Network getNetwork() {
            return this.network;
        }

        public static final class Builder {
            private String collectorVersion; 
            private String configYaml; 
            private Network network; 

            private Builder() {
            } 

            private Builder(Spec model) {
                this.collectorVersion = model.collectorVersion;
                this.configYaml = model.configYaml;
                this.network = model.network;
            } 

            /**
             * <p>The open source version number of the Collector. Valid values are returned by the ListManagedCollectorRuntimeVersions operation in the current region. When you switch versions, you must also submit a complete configYaml that matches the target version.</p>
             * 
             * <strong>example:</strong>
             * <p>0.165.0</p>
             */
            public Builder collectorVersion(String collectorVersion) {
                this.collectorVersion = collectorVersion;
                return this;
            }

            /**
             * <p>The complete native YAML string used by this version of the Collector. The UTF-8 encoded string cannot exceed 256 KiB in size. The OTLP receiver protocol must be consistent with the selected protocols. The trace pipeline can reference the platform-injected otlp_grpc or arms exporter.</p>
             * 
             * <strong>example:</strong>
             * <p>receivers:\n  otlp:\n    protocols:\n      grpc: {}\n      http: {}\nprocessors:\n  batch: {}\nservice:\n  pipelines:\n    traces:\n      receivers: [otlp]\n      processors: [batch]\n      exporters: [otlp_grpc/arms]\n</p>
             */
            public Builder configYaml(String configYaml) {
                this.configYaml = configYaml;
                return this;
            }

            /**
             * <p>The customer VPC, vSwitch, security group, OTLP receiver protocols, and TLS credential references used by the instance.</p>
             */
            public Builder network(Network network) {
                this.network = network;
                return this;
            }

            public Spec build() {
                return new Spec(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedCollectorRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedCollectorRequest</p>
     */
    public static class Telemetry extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("project")
        private String project;

        @com.aliyun.core.annotation.NameInMap("regionId")
        private String regionId;

        private Telemetry(Builder builder) {
            this.enabled = builder.enabled;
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
            private String project; 
            private String regionId; 

            private Builder() {
            } 

            private Builder(Telemetry model) {
                this.enabled = model.enabled;
                this.project = model.project;
                this.regionId = model.regionId;
            } 

            /**
             * <p>Specifies whether to deliver Collector self-monitoring logs and metrics to the specified customer SLS project. Valid values:</p>
             * <ul>
             * <li>true: Enabled.</li>
             * <li>false: Disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The name of the destination SLS project for customer self-monitoring logs and metrics. When delivery is enabled, use an existing and authorized project under the current account.</p>
             * 
             * <strong>example:</strong>
             * <p>collector-telemetry-example</p>
             */
            public Builder project(String project) {
                this.project = project;
                return this;
            }

            /**
             * <p>The region ID of the destination SLS project for self-monitoring. The region ID must be the same as the actual region of the specified project.</p>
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
}
